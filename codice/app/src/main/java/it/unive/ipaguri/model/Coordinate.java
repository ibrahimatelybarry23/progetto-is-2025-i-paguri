package it.unive.ipaguri.model;

import java.util.Locale;
import java.util.Objects;

/** Coordinata geografica (tipo Coordinate del D5; RF-16, TC-45). */
public class Coordinate {
    public static final double LAT_MIN = -90.0;
    public static final double LAT_MAX = 90.0;
    public static final double LON_MIN = -180.0;
    public static final double LON_MAX = 180.0;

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

    public void setLatitudine(double latitudine) {
        this.latitudine = latitudine;
    }

    public double getLongitudine() {
        return longitudine;
    }

    public void setLongitudine(double longitudine) {
        this.longitudine = longitudine;
    }

    /** Verifica che latitudine sia in [-90, 90] e longitudine in [-180, 180] (TC-45). */
    public static boolean sonoValide(double latitudine, double longitudine) {
        if (Double.isNaN(latitudine) || Double.isInfinite(latitudine)
                || Double.isNaN(longitudine) || Double.isInfinite(longitudine)) {
            return false;
        }
        return latitudine >= LAT_MIN && latitudine <= LAT_MAX
                && longitudine >= LON_MIN && longitudine <= LON_MAX;
    }

    public boolean isValida() {
        return sonoValide(latitudine, longitudine);
    }

    /** Converte due stringhe (con punto o virgola decimale) in Coordinate valide. */
    public static Coordinate parse(String latStr, String lonStr) {
        if (latStr == null || lonStr == null) {
            throw new IllegalArgumentException("Coordinate mancanti");
        }
        String latNorm = latStr.trim().replace(',', '.');
        String lonNorm = lonStr.trim().replace(',', '.');
        if (latNorm.isEmpty() || lonNorm.isEmpty()) {
            throw new IllegalArgumentException("Coordinate vuote");
        }
        double lat;
        double lon;
        try {
            lat = Double.parseDouble(latNorm);
            lon = Double.parseDouble(lonNorm);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Formato coordinate non valido", e);
        }
        if (!sonoValide(lat, lon)) {
            throw new IllegalArgumentException("Coordinate fuori intervallo (-90..90, -180..180)");
        }
        return new Coordinate(lat, lon);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordinate)) return false;
        Coordinate that = (Coordinate) o;
        return Double.compare(that.latitudine, latitudine) == 0
                && Double.compare(that.longitudine, longitudine) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(latitudine, longitudine);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%.6f, %.6f", latitudine, longitudine);
    }
}
