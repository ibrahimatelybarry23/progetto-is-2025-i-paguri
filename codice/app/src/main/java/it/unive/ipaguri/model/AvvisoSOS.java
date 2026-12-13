package it.unive.ipaguri.model;

import java.util.Date;

/** Avviso SOS (RF-28, UC14). */
public class AvvisoSOS {
    private String id;
    private Coordinate coordinate;
    private Date dataOra;
    private StatoAvviso stato;

    public AvvisoSOS() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }

    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    public Date getDataOra() {
        return dataOra;
    }

    public void setDataOra(Date dataOra) {
        this.dataOra = dataOra;
    }

    public StatoAvviso getStato() {
        return stato;
    }

    public void setStato(StatoAvviso stato) {
        this.stato = stato;
    }
}
