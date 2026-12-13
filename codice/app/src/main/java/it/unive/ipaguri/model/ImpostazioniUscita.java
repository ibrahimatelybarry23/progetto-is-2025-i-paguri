package it.unive.ipaguri.model;

/** Impostazioni della mappa di un'uscita (RF-15, UC03). */
public class ImpostazioniUscita {
    private Boolean mappaAttiva;
    private String limitazioniGPS;

    public ImpostazioniUscita() {
    }

    public Boolean getMappaAttiva() {
        return mappaAttiva;
    }

    public void setMappaAttiva(Boolean mappaAttiva) {
        this.mappaAttiva = mappaAttiva;
    }

    public String getLimitazioniGPS() {
        return limitazioniGPS;
    }

    public void setLimitazioniGPS(String limitazioniGPS) {
        this.limitazioniGPS = limitazioniGPS;
    }
}
