package it.unive.ipaguri.model;

/** Stati di Messaggio. // DA VERIFICARE: il D5 indica solo il tipo StatoMessaggio senza i valori; qui si usano gli stessi di AvvisoSOS. */
public enum StatoMessaggio {
    IN_ATTESA("In attesa"),
    INVIATO("Inviato"),
    RICEVUTO("Ricevuto");

    private final String etichetta;

    StatoMessaggio(String etichetta) {
        this.etichetta = etichetta;
    }

    /** Etichetta testuale mostrata all'utente (RNF-10: mai solo il colore). */
    public String getEtichetta() {
        return etichetta;
    }
}
