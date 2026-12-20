package it.unive.ipaguri.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Test sui modelli di raccolta multimediale: note testuali, vocali, foto e annotazioni (RF-21..24, TC-54). */
public class ContenutoRaccoltaTest {

    @Test
    public void notaTestualeVuotaOSoloSpaziNonValida() {
        assertFalse(new NotaTestuale(null).isValida());
        assertFalse(new NotaTestuale("").isValida());
        assertFalse(new NotaTestuale("   \n\t ").isValida());
    }

    @Test
    public void notaTestualeLungaValida() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 500; i++) {
            sb.append("osservazione ");
        }
        NotaTestuale nota = new NotaTestuale(sb.toString());
        assertTrue(nota.isValida());
        assertEquals(sb.toString(), nota.getTesto());
    }

    @Test
    public void notaVocaleRichiedePercorsoFile() {
        assertFalse(new NotaVocale(null).isValida());
        assertFalse(new NotaVocale("  ").isValida());
        NotaVocale vocale = new NotaVocale("/data/audio/nota_1.m4a");
        vocale.setDurataMs(4200L);
        assertTrue(vocale.isValida());
        assertEquals(4200L, vocale.getDurataMs());
    }

    @Test
    public void fotoIgnoraAnnotazioniVuoteONull() {
        Foto foto = new Foto("/data/foto/img_1.jpg");
        assertTrue(foto.isValida());

        foto.aggiungiAnnotazione(null);
        foto.aggiungiAnnotazione(new Annotazione("  ", ""));
        assertEquals(0, foto.getAnnotazioni().size());

        foto.aggiungiAnnotazione(new Annotazione("Specie rara", null));
        assertEquals(1, foto.getAnnotazioni().size());
        assertEquals("Specie rara", foto.getAnnotazioni().get(0).getScritte());
    }
}
