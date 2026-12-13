package it.unive.ipaguri.model;

/** Stati di SchedaRilevamento (D5, diagramma di stato; RF-09, RF-10, RF-12). TODO: regole di transizione. */
public enum StatoScheda {
    BOZZA("Bozza"),
    IN_COMPILAZIONE("In compilazione"),
    IN_ATTESA_DI_SINCRONIZZAZIONE("In attesa di sincronizzazione"),
    SINCRONIZZATA("Sincronizzata"),
    IN_MODIFICA("In modifica");

    private final String etichetta;

    StatoScheda(String etichetta) {
        this.etichetta = etichetta;
    }

    public String getEtichetta() {
        return etichetta;
    }
}
