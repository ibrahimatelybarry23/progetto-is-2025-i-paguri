package it.unive.ipaguri.comunicazione;

import it.unive.ipaguri.model.*;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/** Implementazione stub: server non raggiungibile (modalita' offline). TODO: client REST/JSON su HTTPS. */
public class ServerCentraleStub implements ServerCentrale {
    @Override public boolean salvaGruppo(Gruppo datiGruppo) { return false; }
    @Override public boolean salvaUscita(Uscita datiUscita) { return false; }
    @Override public boolean salvaMaterialiUscita(String idUscita, Materiale file, List<ListaTassonomica> liste, List<String> variabili) { return false; }
    @Override public List<Materiale> richiediMaterialiEsistenti(String idUscita) { return new ArrayList<>(); }
    @Override public List<SchedaRilevamento> scaricaDatiStorici(String criteri) { return new ArrayList<>(); }
    @Override public boolean registraDati(List<ElementoCodaSincronizzazione> dati) { return false; }
    @Override public List<ElementoCodaSincronizzazione> richiediModifiche(Date ultimaSync) { return new ArrayList<>(); }
    @Override public boolean inviaAvviso(Coordinate coord) { return false; }
    @Override public boolean inviaMessaggio(String testo) { return false; }

    //l’implementazione dovrà verificare le credenziali online e restituire ID e ruolo.
    @Override public RisultatoLogin inviaCredenziali(String email, String pw) { return null; }

    @Override public void rendiDisponibileAiGruppi(String idUscita) { }
    @Override public void gestisciConflitto() { }
}
