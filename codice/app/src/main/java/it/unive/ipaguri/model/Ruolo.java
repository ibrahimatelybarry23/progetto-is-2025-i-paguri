package it.unive.ipaguri.model;

/** Ruolo dell'utente (RF-02): determina l'area dell'app. */
public enum Ruolo {
    STUDENTE("Studente"),
    DOCENTE("Docente");

    private final String etichetta;

    Ruolo(String etichetta) {
        this.etichetta = etichetta;
    }

    /** Etichetta testuale mostrata all'utente (RNF-10: mai solo il colore). */
    public String getEtichetta() {
        return etichetta;
    }
}
