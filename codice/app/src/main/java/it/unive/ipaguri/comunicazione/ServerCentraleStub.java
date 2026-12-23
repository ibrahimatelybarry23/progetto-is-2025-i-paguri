package it.unive.ipaguri.comunicazione;

import it.unive.ipaguri.model.*;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Implementazione stub: per default il server non e' raggiungibile.
 * Con {@link #impostaOnline(boolean)} si simula un server che accetta i dati.
 */
public class ServerCentraleStub implements ServerCentrale {
    private boolean online = false;
    private final List<ElementoCodaSincronizzazione> ricevuti = new ArrayList<>();

    /** Simula la presenza (true) o l'assenza (false) del server. Default: assente. */
    public void impostaOnline(boolean online) {
        this.online = online;
    }

    /** Elementi che il server finto ha accettato finora, utile per i test. */
    public List<ElementoCodaSincronizzazione> getRicevuti() {
        return new ArrayList<>(ricevuti);
    }

    @Override public boolean salvaGruppo(Gruppo datiGruppo) { return false; }
    @Override public boolean salvaUscita(Uscita datiUscita) { return false; }
    @Override public boolean salvaMaterialiUscita(String idUscita, Materiale file, List<ListaTassonomica> liste, List<String> variabili) { return false; }
    @Override public List<Materiale> richiediMaterialiEsistenti(String idUscita) { return new ArrayList<>(); }
    @Override public List<SchedaRilevamento> scaricaDatiStorici(String criteri) { return new ArrayList<>(); }
    @Override public boolean registraDati(List<ElementoCodaSincronizzazione> dati) {
        if (!online || dati == null) {
            return false;
        }
        ricevuti.addAll(dati);
        return true;
    }
    @Override public List<ElementoCodaSincronizzazione> richiediModifiche(Date ultimaSync) { return new ArrayList<>(); }
    @Override public boolean inviaAvviso(Coordinate coord) { return false; }
    @Override public boolean inviaMessaggio(String testo) { return false; }

    //l’implementazione dovrà verificare le credenziali online e restituire ID e ruolo.
    @Override public RisultatoLogin inviaCredenziali(String email, String pw) { return null; }

    @Override public void rendiDisponibileAiGruppi(String idUscita) { }
    @Override public void gestisciConflitto() { }
}
