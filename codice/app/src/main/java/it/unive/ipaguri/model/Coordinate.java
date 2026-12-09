package it.unive.ipaguri.model;

/** Coordinata geografica (tipo Coordinate del D5). */
public class Coordinate {
    private double latitudine;
    private double longitudine;

    public Coordinate() {
    }

    public Coordinate(double latitudine, double longitudine) {
        this.latitudine = latitudine;
        this.longitudine = longitudine;
    }

    public double getLatitudine() {
        return latitudine;
    }

    public double getLongitudine() {
        return longitudine;
    }
}
