package it.unive.ipaguri.consultazione;

import it.unive.ipaguri.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Consultazione (RF-07, RF-13, UC13).
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class GestoreConsultazione {

    public void scegliSezione(String sezione) {
        // RF-07 / UC13
        // TODO
    }

    public List<SchedaRilevamento> caricaContenutiLocali(String sezione) {
        // RF-08 / UC13
        // TODO
        return new ArrayList<>();
    }

    public List<SchedaRilevamento> richiediStorico(String criteri) {
        // RF-07 / UC13
        // TODO
        return new ArrayList<>();
    }

    public SchedaRilevamento leggiDettagli(String selezione) {
        // RF-07 / UC13
        // TODO
        return null;
    }
}
