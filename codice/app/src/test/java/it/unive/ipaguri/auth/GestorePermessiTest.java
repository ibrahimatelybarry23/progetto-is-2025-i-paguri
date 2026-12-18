package it.unive.ipaguri.auth;

import it.unive.ipaguri.model.Ruolo;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Verifica i permessi di accesso alle sezioni in base al ruolo dell'utente.
 */
public class GestorePermessiTest {

    @Test(expected = IllegalArgumentException.class)
    public void costruttoreRifiutaRuoloNullo() {
        new GestorePermessi(null);
    }

    @Test
    public void studenteAccedeAlleSezioniConsentite() {
        GestorePermessi gestore = new GestorePermessi(Ruolo.STUDENTE);

        assertTrue(gestore.verificaPermessi("rilevamento"));
        assertFalse(gestore.verificaPermessi("uscite"));
    }

    @Test
    public void docenteAccedeAlleSezioniConsentite() {
        GestorePermessi gestore = new GestorePermessi(Ruolo.DOCENTE);

        assertTrue(gestore.verificaPermessi("uscite"));
        assertFalse(gestore.verificaPermessi("rilevamento"));
    }

    @Test
    public void entrambiIRuoliAccedonoAlleSezioniCondivise() {
        for (Ruolo ruolo : Ruolo.values()) {
            GestorePermessi gestore = new GestorePermessi(ruolo);

            assertTrue(gestore.verificaPermessi("consultazione"));
            assertTrue(gestore.verificaPermessi("mappa"));
            assertTrue(gestore.verificaPermessi("comunicazione"));
        }
    }

    @Test
    public void rifiutaSezioniNulleOSconosciute() {
        GestorePermessi gestore = new GestorePermessi(Ruolo.STUDENTE);

        assertFalse(gestore.verificaPermessi(null));
        assertFalse(gestore.verificaPermessi("sezione-sconosciuta"));
    }

    @Test
    public void entrambiIRuoliPossonoEsportare() {
        for (Ruolo ruolo : Ruolo.values()) {
            GestorePermessi gestore = new GestorePermessi(ruolo);

            assertTrue(gestore.verificaPermessoEsportazione());
        }
    }
}