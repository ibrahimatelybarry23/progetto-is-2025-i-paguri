package it.unive.ipaguri.model;

import java.util.List;

/** Itinerario di un'uscita (RF-05). */
public class Itinerario {
    private List<Coordinate> percorso;

    public Itinerario() {
    }

    public List<Coordinate> getPercorso() {
        return percorso;
    }

    public void setPercorso(List<Coordinate> percorso) {
        this.percorso = percorso;
    }
}
