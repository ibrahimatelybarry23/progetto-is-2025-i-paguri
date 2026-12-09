package it.unive.ipaguri.rilevamento;

import it.unive.ipaguri.model.*;
import java.util.Date;

/**
 * Foto e note (RF-21, RF-22, RF-23, RF-24).
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class GestoreContenuti {

    public void scegliTipoContenuto(String tipo) {
        // RF-21..RF-23 / UC08
        // TODO
    }

    public Contenuto acquisisciContenuto(String tipo) {
        // RF-22, RF-23 / UC08
        // TODO
        return null;
    }

    public void associaMetadati(Coordinate coord, Date data, Date ora) {
        // RF-23 / UC08
        // TODO
    }

    public void aggiungiAnnotazioni(String scritte, String disegni) {
        // RF-24 / UC08
        // TODO
    }

    public void salvaEAssociaARilevamento(Contenuto contenuto) {
        // RF-21..RF-23 / UC08
        // TODO
    }
}
