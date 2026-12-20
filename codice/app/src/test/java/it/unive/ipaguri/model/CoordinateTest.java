package it.unive.ipaguri.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Test sui valori limite e sul parsing delle coordinate geografiche (RF-16, TC-45). */
public class CoordinateTest {

    @Test
    public void valoriLimiteAccettati() {
        assertTrue(Coordinate.sonoValide(90.0, 180.0));
        assertTrue(Coordinate.sonoValide(-90.0, -180.0));
        assertTrue(Coordinate.sonoValide(0.0, 0.0));
        assertTrue(new Coordinate(45.4371, 12.3326).isValida());
    }

    @Test
    public void valoriFuoriIntervalloRifiutati() {
        assertFalse(Coordinate.sonoValide(90.1, 0.0));
        assertFalse(Coordinate.sonoValide(-90.1, 0.0));
        assertFalse(Coordinate.sonoValide(0.0, 180.1));
        assertFalse(Coordinate.sonoValide(0.0, -180.1));
        assertFalse(Coordinate.sonoValide(Double.NaN, 12.0));
        assertFalse(Coordinate.sonoValide(45.0, Double.POSITIVE_INFINITY));
        assertFalse(Coordinate.sonoValide(Double.NEGATIVE_INFINITY, 12.0));
    }

    @Test
    public void parseAccettaPuntoEVirgola() {
        Coordinate c = Coordinate.parse(" 45,4371 ", "12.3326");
        assertEquals(45.4371, c.getLatitudine(), 0.00001);
        assertEquals(12.3326, c.getLongitudine(), 0.00001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void parseRifiutaLatitudineOltreLimite() {
        Coordinate.parse("90.1", "12.0");
    }

    @Test(expected = IllegalArgumentException.class)
    public void parseRifiutaTestoNonNumerico() {
        Coordinate.parse("abc", "12.0");
    }

    @Test(expected = IllegalArgumentException.class)
    public void parseRifiutaStringheVuote() {
        Coordinate.parse("", "12.0");
    }
}
