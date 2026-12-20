package it.unive.ipaguri.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import it.unive.ipaguri.data.PuntoGeograficoEntity;
import java.util.Date;
import org.junit.Test;

/** Test sul modello PuntoGeografico e sulla conversione verso Room (RF-16, TC-43, TC-44). */
public class PuntoGeograficoTest {

    @Test
    public void creazioneGeneraIdEData() {
        Coordinate coord = new Coordinate(45.4371, 12.3326);
        PuntoGeografico punto = new PuntoGeografico(null, coord, null, "Stazione laguna");

        assertNotNull(punto.getId());
        assertNotNull(punto.getData());
        assertEquals(45.4371, punto.getLatitudine(), 0.00001);
        assertEquals(12.3326, punto.getLongitudine(), 0.00001);
        assertEquals("Stazione laguna", punto.getOsservazioni());
    }

    @Test
    public void conversioneEntityMantieneTuttiICampi() {
        Date data = new Date(1700000000000L);
        PuntoGeografico originale = new PuntoGeografico(
                "punto-1", new Coordinate(45.43, 12.33), data, "Canale");

        PuntoGeograficoEntity entita = originale.toEntity();
        PuntoGeografico ricostruito = PuntoGeografico.daEntity(entita);

        assertNotNull(ricostruito);
        assertEquals("punto-1", ricostruito.getId());
        assertEquals(45.43, ricostruito.getLatitudine(), 0.00001);
        assertEquals(12.33, ricostruito.getLongitudine(), 0.00001);
        assertEquals(data.getTime(), ricostruito.getData().getTime());
        assertEquals("Canale", ricostruito.getOsservazioni());
    }

    @Test(expected = IllegalArgumentException.class)
    public void rifiutaCoordinateNonValide() {
        new PuntoGeografico("p1", new Coordinate(91.0, 12.0), new Date(), "Errore");
    }

    @Test
    public void daEntityNullRestituisceNull() {
        assertNull(PuntoGeografico.daEntity(null));
    }
}
