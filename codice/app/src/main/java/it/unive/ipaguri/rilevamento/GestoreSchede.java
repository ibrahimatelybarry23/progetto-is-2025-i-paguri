package it.unive.ipaguri.rilevamento;

import it.unive.ipaguri.data.SchedaRilevamentoDao;
import it.unive.ipaguri.data.SchedaRilevamentoEntity;
import it.unive.ipaguri.data.VersioneSchedaDao;
import it.unive.ipaguri.data.VersioneSchedaEntity;
import it.unive.ipaguri.model.*;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Schede di rilevamento (RF-06, RF-08..RF-13).
 * Lavora su una scheda alla volta, la scheda corrente, e la salva tramite il DAO ricevuto dal costruttore.
 * Fatti: nuovo rilevamento, compilazione, bozza, validazione e salvataggio (UC05).
 * Fatti anche: modifica con versionamento e ricerca (UC10, RF-12, RF-13).
 * Da fare: accodamento alla sincronizzazione.
 *
 * Thread: i metodi che toccano il DAO (salvaComeBozza, salva, salvaSchedaSulDispositivo, elencoBozze,
 * apriBozza) vanno chiamati fuori dal thread principale. I metodi pubblici sono synchronized: la scheda
 * corrente non viene mai letta e modificata da due thread nello stesso momento.
 */
public class GestoreSchede {

    /** Le quattro discipline (D1, D3). */
    public static final List<String> DISCIPLINE =
            Collections.unmodifiableList(Arrays.asList("botanica", "biologia", "geologia", "chimica"));

    // DA VERIFICARE: le chiavi dei campi non sono definite in D1-D5 (D5 ha solo nomeSpecie e Giacitura)
    public static final String CAMPO_NOME_SPECIE = "nomeSpecie";
    public static final String CAMPO_DIREZIONE = "direzione";
    public static final String CAMPO_INCLINAZIONE = "inclinazione";

    private final SchedaRilevamentoDao dao;
    private final VersioneSchedaDao versioniDao;
    private SchedaRilevamento schedaCorrente;
    private String autoreCorrente;

    public GestoreSchede(SchedaRilevamentoDao dao, VersioneSchedaDao versioniDao) {
        this.dao = dao;
        this.versioniDao = versioniDao;
    }

    /** Autore preso dalla sessione (RF-12); da collegare al login. */
    public synchronized void impostaAutore(String autore) {
        this.autoreCorrente = autore;
    }

    public synchronized SchedaRilevamento getSchedaCorrente() {
        return schedaCorrente;
    }

    /** UC05 passo 1: nuovo rilevamento in uno stop. */
    public synchronized void selezionaNuovoRilevamento(String idStop) {
        SchedaRilevamento s = new SchedaRilevamento();
        s.setId(UUID.randomUUID().toString());
        s.setStop(idStop);
        s.setAutore(autoreCorrente);
        s.setStato(StatoScheda.IN_COMPILAZIONE);
        schedaCorrente = s;
    }

    /**
     * UC05 passi 2-3: la disciplina scelta dallo studente. Con null torna a "nessuna disciplina".
     * Se la disciplina cambia, i valori dei campi della disciplina precedente vengono scartati.
     */
    public synchronized void scegliDisciplina(String disciplina) {
        SchedaRilevamento s = richiediSchedaCorrente();
        if (disciplina != null && !DISCIPLINE.contains(disciplina)) {
            throw new IllegalArgumentException("Disciplina non valida: " + disciplina);
        }
        if (!Objects.equals(disciplina, s.getDisciplina())) {
            s.getCampi().clear();
            s.setNomeSpecie(null);
        }
        s.setDisciplina(disciplina);
    }

    /** UC05 passo 4: campi preimpostati (RF-06). */
    public synchronized void precompilaMetadati(Date data, Date ora, String gruppo, String stop) {
        SchedaRilevamento s = richiediSchedaCorrente();
        s.setData(data);
        s.setOra(ora);
        s.setGruppo(gruppo);
        s.setStop(stop);
    }

    /**
     * UC05 passo 5: valori inseriti dallo studente. La mappa e' l'intero contenuto dei campi a video:
     * sostituisce quello precedente, quindi un campo svuotato viene tolto dalla scheda.
     */
    public synchronized void compilaCampi(Map<String, String> dati) {
        SchedaRilevamento s = richiediSchedaCorrente();
        s.getCampi().clear();
        s.getCampi().putAll(dati);
        s.setNomeSpecie(dati.get(CAMPO_NOME_SPECIE));
    }

    /** UC05 passo 5a: salva la scheda incompleta come bozza (RF-09). Da chiamare fuori dal main thread. */
    public synchronized void salvaComeBozza() {
        SchedaRilevamento s = richiediSchedaCorrente();
        StatoScheda prima = s.getStato();
        cambiaStato(s, StatoScheda.BOZZA);
        try {
            salvaInElencoBozze(s);
        } catch (RuntimeException e) {
            s.setStato(prima); // il salvataggio e' fallito: si puo' riprovare
            throw e;
        }
    }

    /** Scrive la bozza sul dispositivo. Le bozze non vanno nella coda di sincronizzazione (D5). */
    public synchronized void salvaInElencoBozze(SchedaRilevamento scheda) {
        dao.inserisci(aEntita(scheda));
    }

    /** Elenco dedicato delle bozze (RF-09). Da chiamare fuori dal main thread. */
    public synchronized List<SchedaRilevamento> elencoBozze() {
        List<SchedaRilevamento> bozze = new ArrayList<>();
        for (SchedaRilevamentoEntity e : dao.perStato(StatoScheda.BOZZA)) {
            bozze.add(daEntita(e));
        }
        return bozze;
    }

    /** Riprende una bozza e la rimette in compilazione (RF-09). Da chiamare fuori dal main thread. */
    public synchronized void apriBozza(String id) {
        SchedaRilevamentoEntity e = dao.trovaPerId(id);
        if (e == null || e.stato != StatoScheda.BOZZA) {
            throw new IllegalArgumentException("Bozza non trovata: " + id);
        }
        SchedaRilevamento s = daEntita(e);
        cambiaStato(s, StatoScheda.IN_COMPILAZIONE);
        schedaCorrente = s;
    }

    /** Nomi dei campi non validi, da evidenziare nella scheda (RF-11, UC05 passo 7a). */
    public synchronized List<String> erroriValidazione() {
        SchedaRilevamento s = richiediSchedaCorrente();
        List<String> errori = new ArrayList<>();
        if (s.getDisciplina() == null || !DISCIPLINE.contains(s.getDisciplina())) {
            errori.add("disciplina");
        }
        if (s.getData() == null) {
            errori.add("data");
        }
        if (s.getOra() == null) {
            errori.add("ora");
        }
        if (vuoto(s.getGruppo())) {
            errori.add("gruppo");
        }
        if (vuoto(s.getStop())) {
            errori.add("stop");
        }
        if ("geologia".equals(s.getDisciplina())) {
            // DA VERIFICARE: estremi inclusi? D4 (TC-50) dice solo 0-360 e 0-90
            controllaIntervallo(s.getCampi(), CAMPO_DIREZIONE, 0, 360, errori);
            controllaIntervallo(s.getCampi(), CAMPO_INCLINAZIONE, 0, 90, errori);
        }
        // DA VERIFICARE: i campi obbligatori delle discipline non sono definiti in D1-D5
        return errori;
    }

    public synchronized boolean validaCampi() {
        return erroriValidazione().isEmpty();
    }

    /**
     * UC05 passi 6-9: se la scheda e' valida la salva sul dispositivo e restituisce true; altrimenti
     * non cambia nulla e restituisce false. Da chiamare fuori dal main thread.
     */
    public synchronized boolean salva() {
        SchedaRilevamento s = richiediSchedaCorrente();
        if (!validaCampi()) {
            return false;
        }
        salvaSchedaSulDispositivo(s);
        return true;
    }

    /** Salva la scheda definitiva in attesa di sincronizzazione (RF-08). Da chiamare fuori dal main thread. */
    public synchronized void salvaSchedaSulDispositivo(SchedaRilevamento scheda) {
        StatoScheda prima = scheda.getStato();
        cambiaStato(scheda, StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE);
        try {
            dao.inserisci(aEntita(scheda));
        } catch (RuntimeException e) {
            scheda.setStato(prima); // il salvataggio e' fallito: si puo' riprovare
            throw e;
        }
        // TODO: accodaPerSincronizzazione(scheda) quando CodaSincronizzazione sara' implementata (RF-10)
    }

    /**
     * UC10 passo 1: apre per la modifica una scheda sincronizzata (RF-12). Da chiamare fuori dal main thread.
     * DA VERIFICARE: chi può modificare una scheda non è definito (GestorePermessi.verificaPermessiModifica
     * è ancora da scrivere), qui non c'è nessun controllo sull'autore.
     */
    public synchronized void selezionaERichiediModifica(String id) {
        SchedaRilevamentoEntity e = dao.trovaPerId(id);
        if (e == null) {
            throw new IllegalArgumentException("Scheda non trovata: " + id);
        }
        SchedaRilevamento s = daEntita(e);
        cambiaStato(s, StatoScheda.IN_MODIFICA); // solo una scheda sincronizzata si può modificare
        schedaCorrente = s;
    }

    /** UC10 passo 2: sostituisce i valori dei campi della scheda in modifica. */
    public synchronized void modificaCampi(Map<String, String> nuoviDati) {
        SchedaRilevamento s = richiediSchedaCorrente();
        if (s.getStato() != StatoScheda.IN_MODIFICA) {
            throw new IllegalStateException("La scheda non è in modifica");
        }
        compilaCampi(nuoviDati);
    }

    /**
     * UC10 passi 3-5: se i campi sono validi registra la versione, rimette la scheda in attesa di
     * sincronizzazione e restituisce true; altrimenti non cambia nulla e restituisce false.
     * La prima volta registra anche la versione 1, cioè la scheda com'era prima della modifica.
     * Da chiamare fuori dal main thread.
     */
    public synchronized boolean salvaNuovaVersione(String autore, Date data) {
        SchedaRilevamento s = richiediSchedaCorrente();
        if (s.getStato() != StatoScheda.IN_MODIFICA) {
            throw new IllegalStateException("La scheda non è in modifica");
        }
        if (!validaCampi()) {
            return false;
        }
        List<VersioneSchedaEntity> esistenti = versioniDao.perScheda(s.getId());
        if (esistenti.isEmpty()) {
            SchedaRilevamentoEntity originale = dao.trovaPerId(s.getId());
            if (originale != null) {
                versioniDao.inserisci(aVersione(s.getId(), 1, originale.autore,
                        new Date(originale.dataOra), originale.campi));
            }
            esistenti = versioniDao.perScheda(s.getId());
        }
        int numero = esistenti.size() + 1;
        StatoScheda prima = s.getStato();
        cambiaStato(s, StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE);
        try {
            versioniDao.inserisci(aVersione(s.getId(), numero, autore, data, codifica(s.getCampi())));
            dao.inserisci(aEntita(s));
        } catch (RuntimeException e) {
            s.setStato(prima); // il salvataggio è fallito: si può riprovare
            throw e;
        }
        // TODO: accodaPerSincronizzazione(scheda) quando CodaSincronizzazione sarà implementata (RF-10)
        return true;
    }

    /** UC10: versioni di una scheda dalla più vecchia alla più recente. Da chiamare fuori dal main thread. */
    public synchronized List<VersioneScheda> richiediStoricoVersioni(String id) {
        List<VersioneScheda> storico = new ArrayList<>();
        for (VersioneSchedaEntity e : versioniDao.perScheda(id)) {
            VersioneScheda v = new VersioneScheda();
            v.setNumero(e.numero);
            v.setAutore(e.autore);
            v.setData(new Date(e.data));
            List<String> dati = new ArrayList<>();
            for (Map.Entry<String, String> voce : decodifica(e.dati).entrySet()) {
                dati.add(voce.getKey() + "=" + voce.getValue());
            }
            v.setDati(dati);
            storico.add(v);
        }
        return storico;
    }

    /** RF-13: tutte le schede, dalla più recente. */
    public synchronized List<SchedaRilevamento> cercaFiltraOrdinaElenco(String criteri) {
        return cercaFiltraOrdinaElenco(criteri, null);
    }

    /**
     * RF-13: schede il cui testo compare, senza badare alle maiuscole, nel nome della specie, nel
     * gruppo, nello stop, nell'autore o nella disciplina, dalla più recente. Con una disciplina
     * restano solo le schede di quella disciplina. Da chiamare fuori dal main thread.
     * DA VERIFICARE: D3 (RF-13) non dice su quali campi si cerca né l'ordine.
     */
    public synchronized List<SchedaRilevamento> cercaFiltraOrdinaElenco(String criteri, String disciplina) {
        String cercato = criteri == null ? "" : criteri.trim().toLowerCase(Locale.ROOT);
        List<SchedaRilevamento> risultato = new ArrayList<>();
        for (SchedaRilevamentoEntity e : dao.tutti()) {
            if (disciplina != null && !disciplina.equals(e.disciplina)) {
                continue;
            }
            if (cercato.isEmpty() || contiene(cercato, e.nomeSpecie, e.gruppo, e.stop, e.autore, e.disciplina)) {
                risultato.add(daEntita(e));
            }
        }
        Collections.sort(risultato, (a, b) -> Long.compare(tempo(b), tempo(a)));
        return risultato;
    }

    // ---- interni ----

    private SchedaRilevamento richiediSchedaCorrente() {
        if (schedaCorrente == null) {
            throw new IllegalStateException("Nessuna scheda in compilazione");
        }
        return schedaCorrente;
    }

    private void cambiaStato(SchedaRilevamento scheda, StatoScheda nuovo) {
        if (!scheda.getStato().puoPassareA(nuovo)) {
            throw new IllegalStateException(
                    "Transizione non ammessa: " + scheda.getStato() + " -> " + nuovo);
        }
        scheda.setStato(nuovo);
    }

    private static boolean contiene(String cercato, String... testi) {
        for (String testo : testi) {
            if (testo != null && testo.toLowerCase(Locale.ROOT).contains(cercato)) {
                return true;
            }
        }
        return false;
    }

    private static long tempo(SchedaRilevamento s) {
        return s.getData() == null ? 0 : s.getData().getTime();
    }

    private static VersioneSchedaEntity aVersione(String idScheda, int numero, String autore,
                                                  Date data, String dati) {
        VersioneSchedaEntity v = new VersioneSchedaEntity();
        v.idScheda = idScheda;
        v.numero = numero;
        v.autore = autore;
        v.data = data == null ? 0 : data.getTime();
        v.dati = dati;
        return v;
    }

    private static boolean vuoto(String testo) {
        return testo == null || testo.trim().isEmpty();
    }

    /** Accetta solo numeri semplici (anche con la virgola decimale): niente NaN, Infinity o esponenti. */
    private static void controllaIntervallo(Map<String, String> campi, String nome,
                                            double minimo, double massimo, List<String> errori) {
        String valore = campi.get(nome);
        if (valore == null) {
            return;
        }
        String normalizzato = valore.trim().replace(',', '.');
        if (!normalizzato.matches("-?\\d+(\\.\\d+)?")) {
            errori.add(nome);
            return;
        }
        double numero = Double.parseDouble(normalizzato);
        if (numero < minimo || numero > massimo) {
            errori.add(nome);
        }
    }

    private static SchedaRilevamentoEntity aEntita(SchedaRilevamento s) {
        SchedaRilevamentoEntity e = new SchedaRilevamentoEntity();
        e.id = s.getId();
        e.disciplina = s.getDisciplina();
        e.dataOra = s.getData() == null ? 0 : s.getData().getTime();
        e.ora = s.getOra() == null ? 0 : s.getOra().getTime();
        e.stato = s.getStato();
        e.nomeSpecie = s.getNomeSpecie();
        e.gruppo = s.getGruppo();
        e.stop = s.getStop();
        e.autore = s.getAutore();
        e.campi = codifica(s.getCampi());
        return e;
    }

    private static SchedaRilevamento daEntita(SchedaRilevamentoEntity e) {
        SchedaRilevamento s = new SchedaRilevamento();
        s.setId(e.id);
        s.setDisciplina(e.disciplina);
        s.setData(e.dataOra == 0 ? null : new Date(e.dataOra));
        s.setOra(e.ora == 0 ? null : new Date(e.ora));
        s.setStato(e.stato);
        s.setNomeSpecie(e.nomeSpecie);
        s.setGruppo(e.gruppo);
        s.setStop(e.stop);
        s.setAutore(e.autore);
        s.setCampi(decodifica(e.campi));
        return s;
    }

    private static String codifica(Map<String, String> campi) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> voce : campi.entrySet()) {
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(url(voce.getKey())).append('=').append(url(voce.getValue()));
        }
        return sb.toString();
    }

    private static Map<String, String> decodifica(String testo) {
        Map<String, String> campi = new LinkedHashMap<>();
        if (testo == null || testo.isEmpty()) {
            return campi;
        }
        for (String coppia : testo.split("&")) {
            int uguale = coppia.indexOf('=');
            if (uguale > 0) {
                campi.put(deUrl(coppia.substring(0, uguale)), deUrl(coppia.substring(uguale + 1)));
            }
        }
        return campi;
    }

    private static String url(String valore) {
        try {
            return URLEncoder.encode(valore == null ? "" : valore, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String deUrl(String valore) {
        try {
            return URLDecoder.decode(valore, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }
}
