package it.unive.ipaguri.rilevamento;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import it.unive.ipaguri.data.SchedaRilevamentoDao;
import it.unive.ipaguri.data.SchedaRilevamentoEntity;
import it.unive.ipaguri.data.VersioneSchedaDao;
import it.unive.ipaguri.data.VersioneSchedaEntity;
import it.unive.ipaguri.model.VersioneScheda;
import it.unive.ipaguri.model.SchedaRilevamento;
import it.unive.ipaguri.model.StatoScheda;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.Before;
import org.junit.Test;

/** Test di unita' di GestoreSchede con un DAO in memoria (RF-06, RF-09, RF-11; UC05). */
public class GestoreSchedeTest {

    /** DAO finto: tiene le schede in una mappa, senza Room. */
    private static class DaoInMemoria implements SchedaRilevamentoDao {
        final Map<String, SchedaRilevamentoEntity> righe = new LinkedHashMap<>();
        /** Se true, la scrittura fallisce come con il disco pieno. */
        boolean fallisci = false;

        @Override
        public void inserisci(SchedaRilevamentoEntity elemento) {
            if (fallisci) {
                throw new IllegalStateException("scrittura rifiutata");
            }
            righe.put(elemento.id, elemento);
        }

        @Override
        public List<SchedaRilevamentoEntity> tutti() {
            return new ArrayList<>(righe.values());
        }

        @Override
        public SchedaRilevamentoEntity trovaPerId(String id) {
            return righe.get(id);
        }

        @Override
        public List<SchedaRilevamentoEntity> perStato(StatoScheda stato) {
            List<SchedaRilevamentoEntity> risultato = new ArrayList<>();
            for (SchedaRilevamentoEntity e : righe.values()) {
                if (e.stato == stato) {
                    risultato.add(e);
                }
            }
            return risultato;
        }
    }

    /** DAO finto delle versioni. */
    private static class VersioniInMemoria implements VersioneSchedaDao {
        final List<VersioneSchedaEntity> righe = new ArrayList<>();

        @Override
        public void inserisci(VersioneSchedaEntity versione) {
            righe.add(versione);
        }

        @Override
        public List<VersioneSchedaEntity> perScheda(String idScheda) {
            List<VersioneSchedaEntity> risultato = new ArrayList<>();
            for (VersioneSchedaEntity v : righe) {
                if (v.idScheda.equals(idScheda)) {
                    risultato.add(v);
                }
            }
            return risultato;
        }
    }

    private DaoInMemoria dao;
    private VersioniInMemoria versioni;
    private GestoreSchede gestore;

    @Before
    public void preparaGestore() {
        dao = new DaoInMemoria();
        versioni = new VersioniInMemoria();
        gestore = new GestoreSchede(dao, versioni);
        gestore.impostaAutore("studente-1");
    }

    /** Scheda con disciplina e campi preimpostati, pronta per essere compilata. */
    private void nuovaScheda(String disciplina) {
        gestore.selezionaNuovoRilevamento("stop-1");
        gestore.scegliDisciplina(disciplina);
        gestore.precompilaMetadati(new Date(86400000L), new Date(3600000L), "gruppo-1", "stop-1");
    }

    private Map<String, String> campi(String... coppie) {
        Map<String, String> m = new HashMap<>();
        for (int i = 0; i < coppie.length; i += 2) {
            m.put(coppie[i], coppie[i + 1]);
        }
        return m;
    }

    @Test
    public void nuovoRilevamentoParteInCompilazione() {
        gestore.selezionaNuovoRilevamento("stop-1");
        SchedaRilevamento s = gestore.getSchedaCorrente();
        assertEquals(StatoScheda.IN_COMPILAZIONE, s.getStato());
        assertEquals("stop-1", s.getStop());
        assertEquals("studente-1", s.getAutore());
        assertNotNull(s.getId());
    }

    @Test(expected = IllegalArgumentException.class)
    public void disciplinaNonValidaVieneRifiutata() {
        gestore.selezionaNuovoRilevamento("stop-1");
        gestore.scegliDisciplina("astronomia");
    }

    @Test
    public void schedaIncompletaSalvataComeBozza() { // TC-24
        nuovaScheda("botanica");
        gestore.salvaComeBozza();
        String id = gestore.getSchedaCorrente().getId();
        assertEquals(StatoScheda.BOZZA, dao.trovaPerId(id).stato);
        assertEquals(1, gestore.elencoBozze().size());
    }

    @Test
    public void bozzaRiapertaTornaInCompilazioneEPuoEssereCompletata() { // TC-25
        nuovaScheda("botanica");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_NOME_SPECIE, "Quercus ilex"));
        gestore.salvaComeBozza();
        String id = gestore.getSchedaCorrente().getId();

        gestore.apriBozza(id);
        assertEquals(StatoScheda.IN_COMPILAZIONE, gestore.getSchedaCorrente().getStato());
        assertEquals("Quercus ilex", gestore.getSchedaCorrente().getNomeSpecie());

        assertTrue(gestore.salva());
        assertEquals(StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE, dao.trovaPerId(id).stato);
        assertTrue(gestore.elencoBozze().isEmpty());
    }

    @Test
    public void valoriConCaratteriSpecialiSopravvivonoAlSalvataggio() {
        nuovaScheda("chimica");
        gestore.compilaCampi(campi("note", "pH=7 & T=20,5 gradi"));
        gestore.salvaComeBozza();
        gestore.apriBozza(gestore.getSchedaCorrente().getId());
        assertEquals("pH=7 & T=20,5 gradi", gestore.getSchedaCorrente().getCampi().get("note"));
    }

    @Test
    public void schedaValidaSalvataInAttesaDiSincronizzazione() { // TC-29
        nuovaScheda("botanica");
        assertTrue(gestore.validaCampi());
        assertTrue(gestore.salva());
        SchedaRilevamentoEntity salvata = dao.trovaPerId(gestore.getSchedaCorrente().getId());
        assertEquals(StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE, salvata.stato);
        assertEquals("gruppo-1", salvata.gruppo);
        assertEquals("studente-1", salvata.autore);
    }

    @Test
    public void campiMancantiVengonoSegnalatiENonSalvati() { // TC-30
        gestore.selezionaNuovoRilevamento("stop-1");
        gestore.scegliDisciplina("botanica");
        List<String> errori = gestore.erroriValidazione();
        assertTrue(errori.contains("data"));
        assertTrue(errori.contains("ora"));
        assertTrue(errori.contains("gruppo"));
        assertFalse(gestore.salva());
        assertTrue(dao.tutti().isEmpty());
        assertEquals(StatoScheda.IN_COMPILAZIONE, gestore.getSchedaCorrente().getStato());
    }

    @Test
    public void giacituraFuoriIntervalloVieneRifiutata() { // TC-31
        nuovaScheda("geologia");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "361",
                GestoreSchede.CAMPO_INCLINAZIONE, "91"));
        List<String> errori = gestore.erroriValidazione();
        assertTrue(errori.contains(GestoreSchede.CAMPO_DIREZIONE));
        assertTrue(errori.contains(GestoreSchede.CAMPO_INCLINAZIONE));
        assertFalse(gestore.salva());
    }

    @Test
    public void giacituraInIntervalloVieneAccettata() {
        nuovaScheda("geologia");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "120",
                GestoreSchede.CAMPO_INCLINAZIONE, "45"));
        assertTrue(gestore.salva());
    }

    @Test
    public void giacituraNonNumericaVieneRifiutata() {
        nuovaScheda("geologia");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "nord"));
        assertTrue(gestore.erroriValidazione().contains(GestoreSchede.CAMPO_DIREZIONE));
    }

    @Test(expected = IllegalStateException.class)
    public void senzaSchedaCorrenteNonSiPuoSalvare() {
        gestore.salva();
    }

    @Test
    public void bozzaFallitaPuoEssereRiprovata() { // RNF-07
        nuovaScheda("botanica");
        dao.fallisci = true;
        try {
            gestore.salvaComeBozza();
            fail("atteso un errore di scrittura");
        } catch (IllegalStateException atteso) {
            // il DAO ha rifiutato la scrittura
        }
        assertEquals(StatoScheda.IN_COMPILAZIONE, gestore.getSchedaCorrente().getStato());
        dao.fallisci = false;
        gestore.salvaComeBozza();
        assertEquals(StatoScheda.BOZZA, dao.trovaPerId(gestore.getSchedaCorrente().getId()).stato);
    }

    @Test
    public void salvataggioDefinitivoFallitoPuoEssereRipetuto() { // RNF-07
        nuovaScheda("botanica");
        dao.fallisci = true;
        try {
            gestore.salva();
            fail("atteso un errore di scrittura");
        } catch (IllegalStateException atteso) {
            // il DAO ha rifiutato la scrittura
        }
        assertEquals(StatoScheda.IN_COMPILAZIONE, gestore.getSchedaCorrente().getStato());
        dao.fallisci = false;
        assertTrue(gestore.salva());
    }

    @Test
    public void campoSvuotatoVieneTolto() {
        nuovaScheda("geologia");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "400"));
        assertTrue(gestore.erroriValidazione().contains(GestoreSchede.CAMPO_DIREZIONE));
        gestore.compilaCampi(new HashMap<String, String>());
        assertTrue(gestore.getSchedaCorrente().getCampi().isEmpty());
        assertFalse(gestore.erroriValidazione().contains(GestoreSchede.CAMPO_DIREZIONE));
    }

    @Test
    public void cambiandoDisciplinaSiScartanoIValoriPrecedenti() {
        nuovaScheda("botanica");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_NOME_SPECIE, "Quercus ilex"));
        gestore.scegliDisciplina("geologia");
        assertNull(gestore.getSchedaCorrente().getNomeSpecie());
        assertTrue(gestore.getSchedaCorrente().getCampi().isEmpty());
    }

    @Test
    public void senzaDisciplinaLaSchedaNonESalvabile() {
        nuovaScheda("botanica");
        gestore.scegliDisciplina(null);
        assertNull(gestore.getSchedaCorrente().getDisciplina());
        assertTrue(gestore.erroriValidazione().contains("disciplina"));
    }

    @Test
    public void estremiDellIntervalloSonoAccettati() { // DA VERIFICARE: estremi inclusi
        nuovaScheda("geologia");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "0",
                GestoreSchede.CAMPO_INCLINAZIONE, "0"));
        assertTrue(gestore.erroriValidazione().isEmpty());
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "360",
                GestoreSchede.CAMPO_INCLINAZIONE, "90"));
        assertTrue(gestore.erroriValidazione().isEmpty());
    }

    @Test
    public void valoriAppenaFuoriIntervalloSonoRifiutati() { // TC-31
        nuovaScheda("geologia");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "-1"));
        assertTrue(gestore.erroriValidazione().contains(GestoreSchede.CAMPO_DIREZIONE));
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "360.1"));
        assertTrue(gestore.erroriValidazione().contains(GestoreSchede.CAMPO_DIREZIONE));
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_INCLINAZIONE, "90.1"));
        assertTrue(gestore.erroriValidazione().contains(GestoreSchede.CAMPO_INCLINAZIONE));
    }

    @Test
    public void virgolaDecimaleEAccettata() {
        nuovaScheda("geologia");
        gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, "120,5"));
        assertTrue(gestore.erroriValidazione().isEmpty());
    }

    @Test
    public void valoriNonNumericiSonoRifiutati() {
        nuovaScheda("geologia");
        for (String valore : new String[]{"NaN", "Infinity", "1e2", "120d", "nord"}) {
            gestore.compilaCampi(campi(GestoreSchede.CAMPO_DIREZIONE, valore));
            assertTrue(valore, gestore.erroriValidazione().contains(GestoreSchede.CAMPO_DIREZIONE));
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void apriBozzaConIdInesistenteVieneRifiutata() {
        gestore.apriBozza("non-esiste");
    }

    @Test(expected = IllegalArgumentException.class)
    public void apriBozzaDiUnaSchedaGiaSalvataVieneRifiutata() {
        nuovaScheda("botanica");
        assertTrue(gestore.salva());
        gestore.apriBozza(gestore.getSchedaCorrente().getId());
    }

    // ---- UC10, RF-12: modifica e versioni; RF-13: ricerca ----

    /** Inserisce direttamente una scheda già sincronizzata, come arriverebbe dal server. */
    private void inserisciSincronizzata(String id, String disciplina, String campi, long data) {
        SchedaRilevamentoEntity e = new SchedaRilevamentoEntity();
        e.id = id;
        e.disciplina = disciplina;
        e.dataOra = data;
        e.ora = data;
        e.stato = StatoScheda.SINCRONIZZATA;
        e.gruppo = "g1";
        e.stop = "stop-1";
        e.autore = "studente-1";
        e.campi = campi;
        dao.inserisci(e);
    }

    @Test
    public void modificaDiUnaSchedaSincronizzataLaPortaInModifica() {
        inserisciSincronizzata("s1", "geologia", "direzione=90", 1000);
        gestore.selezionaERichiediModifica("s1");
        assertEquals(StatoScheda.IN_MODIFICA, gestore.getSchedaCorrente().getStato());
    }

    @Test
    public void unaSchedaNonSincronizzataNonSiModifica() {
        nuovaScheda("botanica");
        gestore.salvaComeBozza();
        String id = gestore.getSchedaCorrente().getId();
        try {
            gestore.selezionaERichiediModifica(id);
            fail("una bozza non si modifica");
        } catch (IllegalStateException atteso) {
            assertEquals(StatoScheda.BOZZA, dao.righe.get(id).stato);
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void modificaDiUnaSchedaInesistenteVieneRifiutata() {
        gestore.selezionaERichiediModifica("non-esiste");
    }

    @Test
    public void nuovaVersioneRegistraLaVersioneUnoELaDue() {
        inserisciSincronizzata("s1", "geologia", "direzione=90&inclinazione=30", 1000);
        gestore.selezionaERichiediModifica("s1");
        Map<String, String> nuovi = new LinkedHashMap<>();
        nuovi.put("direzione", "120");
        nuovi.put("inclinazione", "30");
        gestore.modificaCampi(nuovi);

        assertTrue(gestore.salvaNuovaVersione("docente-1", new Date(5000)));

        List<VersioneScheda> storico = gestore.richiediStoricoVersioni("s1");
        assertEquals(2, storico.size());
        assertEquals(1, storico.get(0).getNumero());
        assertEquals("studente-1", storico.get(0).getAutore());
        assertTrue(storico.get(0).getDati().contains("direzione=90"));
        assertEquals(2, storico.get(1).getNumero());
        assertEquals("docente-1", storico.get(1).getAutore());
        assertEquals(5000, storico.get(1).getData().getTime());
        assertTrue(storico.get(1).getDati().contains("direzione=120"));
        assertEquals(StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE, dao.righe.get("s1").stato);
    }

    @Test
    public void unaSecondaModificaAggiungeLaVersioneTre() {
        inserisciSincronizzata("s1", "botanica", "nomeSpecie=Quercus", 1000);
        gestore.selezionaERichiediModifica("s1");
        gestore.modificaCampi(java.util.Collections.singletonMap("nomeSpecie", "Fagus"));
        gestore.salvaNuovaVersione("studente-1", new Date(2000));
        dao.righe.get("s1").stato = StatoScheda.SINCRONIZZATA; // il server ha confermato
        gestore.selezionaERichiediModifica("s1");
        gestore.modificaCampi(java.util.Collections.singletonMap("nomeSpecie", "Abies"));
        gestore.salvaNuovaVersione("studente-1", new Date(3000));

        assertEquals(3, gestore.richiediStoricoVersioni("s1").size());
    }

    @Test
    public void nuovaVersioneConValoreFuoriLimiteNonSalvaNiente() {
        inserisciSincronizzata("s1", "geologia", "direzione=90", 1000);
        gestore.selezionaERichiediModifica("s1");
        gestore.modificaCampi(java.util.Collections.singletonMap("direzione", "400"));

        assertFalse(gestore.salvaNuovaVersione("docente-1", new Date(5000)));

        assertTrue(gestore.richiediStoricoVersioni("s1").isEmpty());
        assertEquals(StatoScheda.SINCRONIZZATA, dao.righe.get("s1").stato);
        assertEquals(StatoScheda.IN_MODIFICA, gestore.getSchedaCorrente().getStato());
    }

    @Test
    public void nuovaVersioneChePerdeIlSalvataggioLasciaLaSchedaInModifica() {
        inserisciSincronizzata("s1", "botanica", "nomeSpecie=Quercus", 1000);
        gestore.selezionaERichiediModifica("s1");
        gestore.modificaCampi(java.util.Collections.singletonMap("nomeSpecie", "Fagus"));
        dao.fallisci = true;
        try {
            gestore.salvaNuovaVersione("studente-1", new Date(2000));
            fail("il salvataggio doveva fallire");
        } catch (IllegalStateException atteso) {
            assertEquals(StatoScheda.IN_MODIFICA, gestore.getSchedaCorrente().getStato());
        }
    }

    @Test(expected = IllegalStateException.class)
    public void modificaCampiSenzaAverApertoLaModificaVieneRifiutata() {
        nuovaScheda("botanica");
        gestore.modificaCampi(new LinkedHashMap<String, String>());
    }

    @Test
    public void ricercaTrovaPerTestoSenzaBadareAlleMaiuscole() {
        inserisciSincronizzata("s1", "botanica", "nomeSpecie=Quercus", 1000);
        dao.righe.get("s1").nomeSpecie = "Quercus robur";
        inserisciSincronizzata("s2", "geologia", "direzione=90", 2000);

        List<SchedaRilevamento> trovate = gestore.cercaFiltraOrdinaElenco("QUERCUS");

        assertEquals(1, trovate.size());
        assertEquals("s1", trovate.get(0).getId());
    }

    @Test
    public void ricercaFiltraPerDisciplina() {
        inserisciSincronizzata("s1", "botanica", "", 1000);
        inserisciSincronizzata("s2", "geologia", "", 2000);

        List<SchedaRilevamento> trovate = gestore.cercaFiltraOrdinaElenco("", "geologia");

        assertEquals(1, trovate.size());
        assertEquals("s2", trovate.get(0).getId());
    }

    @Test
    public void ricercaOrdinaDallaPiuRecente() {
        inserisciSincronizzata("vecchia", "botanica", "", 1000);
        inserisciSincronizzata("nuova", "botanica", "", 9000);
        inserisciSincronizzata("media", "botanica", "", 5000);

        List<SchedaRilevamento> trovate = gestore.cercaFiltraOrdinaElenco(null);

        assertEquals("nuova", trovate.get(0).getId());
        assertEquals("media", trovate.get(1).getId());
        assertEquals("vecchia", trovate.get(2).getId());
    }
}
