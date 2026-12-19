package it.unive.ipaguri.uscite;

import it.unive.ipaguri.comunicazione.ServerCentrale;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import it.unive.ipaguri.data.ElementoCodaSincronizzazioneDao;
import it.unive.ipaguri.data.GruppoDao;
import it.unive.ipaguri.data.GruppoEntity;
import it.unive.ipaguri.data.GruppoStudenteEntity;
import it.unive.ipaguri.model.Gruppo;
import it.unive.ipaguri.model.Studente;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Gruppi (RF-03, UC02).
 * ll gruppo viene salvato sempre sul dispositivo e se il server non risponde resta in locale
 * e finisce nella coda di sincronizzazione (RF-08, RF-10).
 * ssa Room: va chiamato da un thread in background, non dal thread principale
 */
public class GestoreGruppi {

    private static final String TIPO_CODA = "gruppo";

    private final GruppoDao gruppoDao;
    private final ElementoCodaSincronizzazioneDao coda;
    private final ServerCentrale serverCentrale;

    // studenti scelti con selezionaStudenti() e poi inseriti in creaGruppo()
    private List<Integer> studentiSelezionati = new ArrayList<>();

    // serve a dire se è stato salvato solo in locale
    private boolean salvatoSulServer;

    // METODI DI APPOGGIO
    private void salvaMembri(String idGruppo, List<Integer> idStudenti) {
        for (int idStudente : idStudenti) {
            GruppoStudenteEntity m = new GruppoStudenteEntity();
            m.idGruppo = idGruppo;
            m.idStudente = idStudente;
            gruppoDao.inserisciMembro(m);
        }
    }

    private void sincronizza(Gruppo gruppo) {
        salvatoSulServer = serverCentrale.salvaGruppo(gruppo);
        if (!salvatoSulServer) {
            ElementoCodaSincronizzazione elemento = new ElementoCodaSincronizzazione();
            elemento.tipo = TIPO_CODA;
            elemento.idRiferimento = gruppo.getId();
            coda.inserisci(elemento);
        }
    }

    private Gruppo aGruppo(GruppoEntity e, List<Integer> idStudenti) {
        Gruppo gruppo = new Gruppo();
        gruppo.setId(e.id);
        gruppo.setNome(e.nome);
        gruppo.setDisciplina(e.disciplina);
        List<Studente> studenti = new ArrayList<>();
        for (int idStudente : idStudenti) {
            Studente s = new Studente();
            s.setId(idStudente);
            studenti.add(s);
        }
        gruppo.setStudenti(studenti);
        return gruppo;
    }

    private boolean vuoto(String testo) {
        return testo == null || testo.trim().isEmpty();
    }

    public GestoreGruppi(GruppoDao gruppoDao, ElementoCodaSincronizzazioneDao coda, ServerCentrale serverCentrale) {
        this.gruppoDao = gruppoDao;
        this.coda = coda;
        this.serverCentrale = serverCentrale;
    }

    // elenco dei gruppi salvati per la schermata di gestione (RF-03 / UC02)
    public List<Gruppo> apriGestioneGruppi() {
        List<Gruppo> risultato = new ArrayList<>();
        for (GruppoEntity e : gruppoDao.tutti()) {
            risultato.add(aGruppo(e, gruppoDao.idStudentiDelGruppo(e.id)));
        }
        return risultato;
    }


    public void apriGestioneGruppi() {
        // RF-03 / UC02
        // TODO
    }

    // crea il gruppo con gli studenti scelti prima e restituisce null se nome o disciplina mancano (TC-09)
    public Gruppo creaGruppo(String nome, String disciplina) {
        if (vuoto(nome) || vuoto(disciplina)) {
            return null;
        }

        GruppoEntity e = new GruppoEntity();
        e.id = UUID.randomUUID().toString();
        e.nome = nome.trim();
        e.disciplina = disciplina.trim();
        gruppoDao.inserisci(e);
        salvaMembri(e.id, studentiSelezionati);

        Gruppo gruppo = aGruppo(e, studentiSelezionati);
        studentiSelezionati = new ArrayList<>();
        sincronizza(gruppo);
        return gruppo;
    }

    // sceglie gli studenti che entreranno nel prossimo gruppo creato
    public void selezionaStudenti(List<Integer> idStudenti) {
        studentiSelezionati = new ArrayList<>();
        if (idStudenti != null) {
            studentiSelezionati.addAll(idStudenti);
        }
    }

    // cambia i membri di un gruppo, i dati già raccolti dal gruppo non vengono toccati (TC-10)
    public void modificaMembri(String idGruppo, List<Integer> studenti) {
        GruppoEntity e = gruppoDao.trovaPerId(idGruppo);
        if (e == null || studenti == null) {
            return;
        }
        gruppoDao.rimuoviMembri(idGruppo);
        salvaMembri(idGruppo, studenti);
        sincronizza(aGruppo(e, studenti));
    }

    // true se l'ultimo salvataggio è arrivato anche al server
    public boolean isSalvatoSulServer() {
        return salvatoSulServer;
    }

    public void mostraGruppoCreato() {
        // RF-03 / UC02
        // TODO
    }
}
