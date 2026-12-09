package it.unive.ipaguri.rilevamento;

import it.unive.ipaguri.model.*;
import java.util.Date;

/**
 * Punti geografici e giacitura (RF-16, RF-18, RF-19).
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class GestoreMisure {

    public void richiediRegistrazionePosizione() {
        // RF-16 / UC06
        // TODO
    }

    public void salvaPunto(Coordinate coord, Date data, String gruppo, String osservazioni) {
        // RF-16 / UC06
        // TODO
    }

    public void selezionaMisuraGiacitura() {
        // RF-18, RF-19 / UC07
        // TODO
    }

    public void salvaInScheda(double direzione, double inclinazione, Modalita modalita) {
        // RF-19 / UC07
        // TODO
    }
}
