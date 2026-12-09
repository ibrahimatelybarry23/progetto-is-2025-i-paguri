package it.unive.ipaguri.model;

import static org.junit.Assert.assertEquals;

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
    // TODO: test della transizione Bozza -> In attesa di sincronizzazione quando GestoreSchede sara' implementato.
}
