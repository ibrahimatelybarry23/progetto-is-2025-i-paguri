package it.unive.ipaguri.model;

/** Stop di un'uscita (RF-05). L'attributo id non e' nel diagramma ma serve ai riferimenti idStop dei messaggi (UC05). */
public class Stop {
    private String id;
    private Coordinate posizione;
    private int ordine;

    public Stop() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Coordinate getPosizione() {
        return posizione;
    }

    public void setPosizione(Coordinate posizione) {
        this.posizione = posizione;
    }

    public int getOrdine() {
        return ordine;
    }

    public void setOrdine(int ordine) {
        this.ordine = ordine;
    }
}
