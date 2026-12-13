package it.unive.ipaguri.model;

import java.util.Date;

/** Punto geografico registrato (RF-16, UC06). L'id univoco e' generato sul client. */
public class PuntoGeografico {
    private String id;
    private double latitudine;
    private double longitudine;
    private Date data;
    private String osservazioni;

    public PuntoGeografico() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getLatitudine() {
        return latitudine;
    }

    public void setLatitudine(double latitudine) {
        this.latitudine = latitudine;
    }

    public double getLongitudine() {
        return longitudine;
    }

    public void setLongitudine(double longitudine) {
        this.longitudine = longitudine;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getOsservazioni() {
        return osservazioni;
    }

    public void setOsservazioni(String osservazioni) {
        this.osservazioni = osservazioni;
    }
}
