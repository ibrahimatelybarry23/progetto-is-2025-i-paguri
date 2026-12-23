package it.unive.ipaguri.comunicazione;

import it.unive.ipaguri.model.*;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import java.util.Date;
import java.util.List;

/**
 * Interfaccia verso il server centrale (D5: ServerCentrale).
 * DA VERIFICARE: REST/JSON su HTTPS e' una scelta di progetto del D5 (RNF-12).
 */
public interface ServerCentrale {
    boolean salvaGruppo(Gruppo datiGruppo);                       // RF-03 / UC02
    boolean salvaUscita(Uscita datiUscita);                       // RF-05 / UC03
    boolean salvaMaterialiUscita(String idUscita, Materiale file,
                                 List<ListaTassonomica> liste, List<String> variabili); // RF-25 / UC04
    List<Materiale> richiediMaterialiEsistenti(String idUscita);  // RF-32 / UC04
    List<SchedaRilevamento> scaricaDatiStorici(String criteri);   // RF-07 / UC13
    boolean registraDati(List<ElementoCodaSincronizzazione> dati);// RF-10 / UC12
    List<ElementoCodaSincronizzazione> richiediModifiche(Date ultimaSync); // RF-10 / UC12
    boolean inviaAvviso(Coordinate coord);                        // RF-28 / UC14
    boolean inviaMessaggio(String testo);                         // RF-27 / UC15
    RisultatoLogin inviaCredenziali(String email, String pw);              // RF-01 / UC01
    void rendiDisponibileAiGruppi(String idUscita);               // RF-05 / UC03
    void gestisciConflitto();                                     // RF-10 / UC12 (DA VERIFICARE, D5)
}
