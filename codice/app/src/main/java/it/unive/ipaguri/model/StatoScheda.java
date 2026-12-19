package it.unive.ipaguri.model;

/** Stati di SchedaRilevamento (D5, diagramma di stato; RF-09, RF-10, RF-12). */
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

    public boolean puoPassareA(StatoScheda prossimo) {
        switch (this) {
            case IN_COMPILAZIONE:
                return prossimo == BOZZA || prossimo == IN_ATTESA_DI_SINCRONIZZAZIONE;
            case BOZZA:
                return prossimo == IN_COMPILAZIONE;
            case IN_ATTESA_DI_SINCRONIZZAZIONE:

                return prossimo == SINCRONIZZATA;
            case SINCRONIZZATA:
                return prossimo == IN_MODIFICA;
            case IN_MODIFICA:
                return prossimo == IN_ATTESA_DI_SINCRONIZZAZIONE;
            default:
                return false;
        }
    }
}
