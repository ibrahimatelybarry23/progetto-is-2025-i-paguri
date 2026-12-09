package it.unive.ipaguri.uscite;

import it.unive.ipaguri.model.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Uscite (RF-05, RF-15, UC03).
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class GestoreUscite {

    public Uscita creaUscita(Date data, String area) {
        // RF-05 / UC03
        // TODO
        return null;
    }

    public void selezionaUscitaPubblicata(String idUscita) {
        // RF-05 / UC03
        // TODO
    }

    public void tracciaItinerarioEStop(Itinerario itinerario, List<Stop> stop) {
        // RF-05 / UC03
        // TODO
    }

    public void assegnaStopAGruppi(Stop stop, List<String> idGruppi) {
        // RF-05 / UC03
        // TODO
    }

    public void impostaRegoleGPS(boolean mappa, String limitazioni) {
        // RF-15 / UC03
        // TODO
    }

    public boolean pubblicaUscita() {
        // RF-05 / UC03
        // TODO
        return false;
    }

    public void conservaSulDispositivo(Uscita datiUscita) {
        // RF-08 / UC03
        // TODO
    }
}
