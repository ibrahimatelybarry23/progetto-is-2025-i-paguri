package it.unive.ipaguri.model;

/** Modalita' di acquisizione della giacitura (D5: Giacitura.modalita; RF-19, UC07). Valori ricavati da 'modalita=manuale|sensori' dei diagrammi di sequenza. */
public enum Modalita {
    MANUALE("Manuale"),
    SENSORI("Sensori");

    private final String etichetta;

    Modalita(String etichetta) {
        this.etichetta = etichetta;
    }

    /** Etichetta testuale mostrata all'utente (RNF-10: mai solo il colore). */
    public String getEtichetta() {
        return etichetta;
    }
}
