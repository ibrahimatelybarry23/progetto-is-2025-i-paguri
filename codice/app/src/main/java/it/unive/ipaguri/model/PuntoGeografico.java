package it.unive.ipaguri.model;

import it.unive.ipaguri.data.PuntoGeograficoEntity;
import java.util.Date;
import java.util.UUID;

/** Punto geografico registrato (RF-16, UC06). L'id univoco e' generato sul client. */
public class PuntoGeografico {
    private String id;
    private double latitudine;
    private double longitudine;
    private Date data;
    private String osservazioni;

    public PuntoGeografico() {
    }

    public PuntoGeografico(String id, Coordinate coordinate, Date data, String osservazioni) {
        if (coordinate == null || !coordinate.isValida()) {
            throw new IllegalArgumentException("Coordinate non valide");
        }
        this.id = (id == null || id.trim().isEmpty()) ? UUID.randomUUID().toString() : id;
        this.latitudine = coordinate.getLatitudine();
        this.longitudine = coordinate.getLongitudine();
        this.data = data != null ? data : new Date();
        this.osservazioni = osservazioni;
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

    public Coordinate getCoordinate() {
        return new Coordinate(latitudine, longitudine);
    }

    public void setCoordinate(Coordinate coordinate) {
        if (coordinate == null || !coordinate.isValida()) {
            throw new IllegalArgumentException("Coordinate non valide");
        }
        this.latitudine = coordinate.getLatitudine();
        this.longitudine = coordinate.getLongitudine();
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

    public PuntoGeograficoEntity toEntity() {
        PuntoGeograficoEntity e = new PuntoGeograficoEntity();
        e.id = (id == null || id.trim().isEmpty()) ? UUID.randomUUID().toString() : id;
        e.latitudine = latitudine;
        e.longitudine = longitudine;
        e.data = data != null ? data.getTime() : System.currentTimeMillis();
        e.osservazioni = osservazioni;
        return e;
    }

    public static PuntoGeografico daEntity(PuntoGeograficoEntity e) {
        if (e == null) {
            return null;
        }
        PuntoGeografico p = new PuntoGeografico();
        p.setId(e.id);
        p.setLatitudine(e.latitudine);
        p.setLongitudine(e.longitudine);
        p.setData(new Date(e.data));
        p.setOsservazioni(e.osservazioni);
        return p;
    }
}
