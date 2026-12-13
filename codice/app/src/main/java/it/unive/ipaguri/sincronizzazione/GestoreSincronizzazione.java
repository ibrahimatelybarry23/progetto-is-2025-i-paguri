package it.unive.ipaguri.sincronizzazione;

import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import it.unive.ipaguri.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Sincronizzazione (RF-10, UC12). DA VERIFICARE: il worker in background e' una scelta di progetto del D5, non ancora aggiunta.
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class GestoreSincronizzazione {

    public boolean rilevaConnessione() {
        // RF-10 / UC12
        // TODO
        return false;
    }

    public void inviaDatiInCoda(List<ElementoCodaSincronizzazione> dati) {
        // RF-10 / UC12
        // TODO
    }

    public void mantieniInCoda(List<ElementoCodaSincronizzazione> dati) {
        // RF-10 / UC12
        // TODO
    }

    public void aggiornaStatoDati() {
        // RF-10 / UC12
        // TODO
    }

    public void aggiornaDataUltimaSync() {
        // RF-10 / UC12
        // TODO
    }
}
