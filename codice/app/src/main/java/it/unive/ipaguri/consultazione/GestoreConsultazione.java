package it.unive.ipaguri.consultazione;

import it.unive.ipaguri.auth.GestorePermessi;
import it.unive.ipaguri.comunicazione.ServerCentrale;
import it.unive.ipaguri.model.*;
import it.unive.ipaguri.rilevamento.GestoreSchede;
import java.util.ArrayList;
import java.util.List;


public class GestoreConsultazione {

    private final GestoreSchede schede;
    private final ServerCentrale server;
    private final GestorePermessi permessi;
    private String sezioneCorrente;

    public GestoreConsultazione(GestoreSchede schede, ServerCentrale server, GestorePermessi permessi) {
        this.schede = schede;
        this.server = server;
        this.permessi = permessi;
    }

    public void scegliSezione(String sezione) {
        if (!permessi.verificaPermessi("consultazione")) {
            throw new SecurityException("Consultazione non consentita");
        }
        if (sezione != null && !GestoreSchede.DISCIPLINE.contains(sezione)) {
            throw new IllegalArgumentException("Sezione non valida: " + sezione);
        }
        sezioneCorrente = sezione;
    }

    /** Schede salvate sul dispositivo, dalla piu' recente, senza le bozze. */
    public List<SchedaRilevamento> caricaContenutiLocali(String sezione) {
        scegliSezione(sezione);
        List<SchedaRilevamento> risultato = new ArrayList<>();
        for (SchedaRilevamento s : schede.cercaFiltraOrdinaElenco("", sezioneCorrente)) {
            if (s.getStato() != StatoScheda.BOZZA) {
                risultato.add(s);
            }
        }
        return risultato;
    }

    /** Dati storici dal server (RF-07); lista vuota se il server non ne fornisce. */
    public List<SchedaRilevamento> richiediStorico(String criteri) {
        List<SchedaRilevamento> storico = server.scaricaDatiStorici(criteri);
        return storico == null ? new ArrayList<>() : storico;
    }

    /** selezione e' l'id della scheda; null se non esiste. */
    public SchedaRilevamento leggiDettagli(String selezione) {
        for (SchedaRilevamento s : schede.cercaFiltraOrdinaElenco("")) {
            if (s.getId().equals(selezione)) {
                return s;
            }
        }
        return null;
    }
}