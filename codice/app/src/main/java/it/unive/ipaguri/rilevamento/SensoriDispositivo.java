package it.unive.ipaguri.rilevamento;

import it.unive.ipaguri.model.*;

/**
 * GPS, bussola, clinometro, fotocamera, microfono (RF-16, RF-18, RF-22, RF-23). TODO R5 (D2): gestire sensori assenti e permessi negati, lasciando l'inserimento manuale.
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class SensoriDispositivo {

    public Coordinate leggiPosizione() {
        // RF-16 / UC06
        // TODO
        return null;
    }

    public void attivaBussolaEClinometro() {
        // RF-18 / UC07
        // TODO
    }

    public void richiediMedia() {
        // RF-22, RF-23 / UC08
        // TODO
    }
}
