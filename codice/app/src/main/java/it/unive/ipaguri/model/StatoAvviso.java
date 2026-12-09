package it.unive.ipaguri.model;

/** Stati di AvvisoSOS (D5, diagramma di stato AvvisoSOS). */
public enum StatoAvviso {
    IN_ATTESA("In attesa"),
    INVIATO("Inviato"),
    RICEVUTO("Ricevuto");

    private final String etichetta;

    StatoAvviso(String etichetta) {
        this.etichetta = etichetta;
    }

    /** Etichetta testuale mostrata all'utente (RNF-10: mai solo il colore). */
    public String getEtichetta() {
        return etichetta;
    }
}
