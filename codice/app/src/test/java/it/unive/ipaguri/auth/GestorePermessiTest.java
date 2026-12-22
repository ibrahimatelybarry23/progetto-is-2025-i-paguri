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
        new GestorePermessi(null, null);
    }

    @Test
    public void studenteAccedeAlleSezioniConsentite() {
        GestorePermessi gestore = new GestorePermessi(Ruolo.STUDENTE, "824138");

        assertTrue(gestore.verificaPermessi("rilevamento"));
        assertFalse(gestore.verificaPermessi("uscite"));
    }

    @Test
    public void docenteAccedeAlleSezioniConsentite() {
        GestorePermessi gestore = new GestorePermessi(Ruolo.DOCENTE, "nome.cognome@unive.it");

        assertTrue(gestore.verificaPermessi("uscite"));
        assertFalse(gestore.verificaPermessi("rilevamento"));
    }

    @Test
    public void entrambiIRuoliAccedonoAlleSezioniCondivise() {
        for (Ruolo ruolo : Ruolo.values()) {
            GestorePermessi gestore;
            if(ruolo == Ruolo.STUDENTE) {
                gestore = new GestorePermessi(ruolo, "824138");
            } else if (ruolo == Ruolo.DOCENTE){
                gestore = new GestorePermessi(ruolo, "nome.cognome@unive.it");
            } else {
                throw new IllegalArgumentException("Ruolo non supportato");
            }


            assertTrue(gestore.verificaPermessi("consultazione"));
            assertTrue(gestore.verificaPermessi("mappa"));
            assertTrue(gestore.verificaPermessi("comunicazione"));
        }
    }

    @Test
    public void rifiutaSezioniNulleOSconosciute() {
        GestorePermessi gestore = new GestorePermessi(Ruolo.STUDENTE, "824138");

        assertFalse(gestore.verificaPermessi(null));
        assertFalse(gestore.verificaPermessi("sezione-sconosciuta"));
    }

    @Test
    public void entrambiIRuoliPossonoEsportare() {
        for (Ruolo ruolo : Ruolo.values()) {
            if(ruolo == Ruolo.STUDENTE) {
                GestorePermessi gestore = new GestorePermessi(ruolo, "824138");
                assertTrue(gestore.verificaPermessoEsportazione());
            } else if (ruolo == Ruolo.DOCENTE){
                GestorePermessi gestore = new GestorePermessi(ruolo, "nome.cognome@unive.it");
                assertTrue(gestore.verificaPermessoEsportazione());
            } else {
                throw new IllegalArgumentException("Ruolo non supportato");
            }


        }
    }
}