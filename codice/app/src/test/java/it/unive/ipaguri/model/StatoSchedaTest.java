package it.unive.ipaguri.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Test di unita' sui nomi degli stati del D5 (TC-24: scheda incompleta salvata come bozza; RF-09, RF-10). */
public class StatoSchedaTest {
    @Test
    public void etichetteStatiSchedaCoincidonoConD5() {
        assertEquals("Bozza", StatoScheda.BOZZA.getEtichetta());
        assertEquals("In compilazione", StatoScheda.IN_COMPILAZIONE.getEtichetta());
        assertEquals("In attesa di sincronizzazione", StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE.getEtichetta());
        assertEquals("Sincronizzata", StatoScheda.SINCRONIZZATA.getEtichetta());
        assertEquals("In modifica", StatoScheda.IN_MODIFICA.getEtichetta());
    }

    @Test
    public void compilazionePuoDiventareBozza() { // TC-24
        assertTrue(StatoScheda.IN_COMPILAZIONE.puoPassareA(StatoScheda.BOZZA));
    }

    @Test
    public void bozzaPuoTornareInCompilazione() { // TC-25 (solo la parte sullo stato)
        assertTrue(StatoScheda.BOZZA.puoPassareA(StatoScheda.IN_COMPILAZIONE));
    }

    @Test
    public void compilazioneValidaVaInAttesaDiSincronizzazione() {
        assertTrue(StatoScheda.IN_COMPILAZIONE.puoPassareA(StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE));
    }

    @Test
    public void attesaDiSincronizzazioneDiventaSincronizzata() {
        assertTrue(StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE.puoPassareA(StatoScheda.SINCRONIZZATA));
    }

    @Test
    public void sincronizzataPuoEssereModificata() {
        assertTrue(StatoScheda.SINCRONIZZATA.puoPassareA(StatoScheda.IN_MODIFICA));
    }

    @Test
    public void modificaSalvataTornaInAttesaDiSincronizzazione() {
        assertTrue(StatoScheda.IN_MODIFICA.puoPassareA(StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE));
    }

    @Test
    public void bozzaNonEntraInCodaDiSincronizzazione() {
        assertFalse(StatoScheda.BOZZA.puoPassareA(StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE));
    }

    @Test
    public void transizioniNonPrevisteSonoVietate() {
        assertFalse(StatoScheda.BOZZA.puoPassareA(StatoScheda.SINCRONIZZATA));
        assertFalse(StatoScheda.SINCRONIZZATA.puoPassareA(StatoScheda.BOZZA));
    }
}
