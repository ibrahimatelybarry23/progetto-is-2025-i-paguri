package it.unive.ipaguri.model;

/** Annotazione su una foto (RF-24, UC08). disegni e' il percorso dell'immagine. */
public class Annotazione {
    private String scritte;
    private String disegni;

    public Annotazione() {
    }

    public Annotazione(String scritte, String disegni) {
        this.scritte = scritte;
        this.disegni = disegni;
    }

    public String getScritte() {
        return scritte;
    }

    public void setScritte(String scritte) {
        this.scritte = scritte;
    }

    public String getDisegni() {
        return disegni;
    }

    public void setDisegni(String disegni) {
        this.disegni = disegni;
    }

    public boolean isVuota() {
        boolean senzaScritte = scritte == null || scritte.trim().isEmpty();
        boolean senzaDisegni = disegni == null || disegni.trim().isEmpty();
        return senzaScritte && senzaDisegni;
    }
}
