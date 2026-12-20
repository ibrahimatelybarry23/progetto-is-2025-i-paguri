package it.unive.ipaguri.model;

/** Nota testuale (RF-21, UC08). */
public class NotaTestuale extends Contenuto {
    private String testo;

    public NotaTestuale() {
    }

    public NotaTestuale(String testo) {
        this.testo = testo;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }

    /** Una nota vuota o fatta solo di spazi non e' valida (TC-54). */
    public boolean isValida() {
        return testo != null && !testo.trim().isEmpty();
    }
}
