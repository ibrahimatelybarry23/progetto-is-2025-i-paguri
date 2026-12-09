package it.unive.ipaguri.model;

import java.util.Date;

/** Contenuto allegato a una scheda (classe astratta nel D5). */
public abstract class Contenuto {
    private Date data;
    private Date ora;
    private Coordinate coordinate;
    private String autore;

    public Contenuto() {
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Date getOra() {
        return ora;
    }

    public void setOra(Date ora) {
        this.ora = ora;
    }

    public Coordinate getCoordinate() {
        return coordinate;
    }

    public void setCoordinate(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }
}
