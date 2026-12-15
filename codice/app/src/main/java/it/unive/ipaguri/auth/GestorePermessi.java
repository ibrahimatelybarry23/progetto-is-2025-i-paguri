package it.unive.ipaguri.auth;

import it.unive.ipaguri.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestisce i controlli di autorizzazione in base al ruolo e alle regole di accesso ai dati
 * (RF-02, RF-03, RF-04, RF-30).
 */
public class GestorePermessi {
    private final Ruolo ruolo;
    public GestorePermessi(Ruolo ruolo) {
        if(ruolo == null) throw new IllegalArgumentException("ruolo non valido");
        this.ruolo = ruolo;
    }
    public boolean verificaPermessi(String sezione) {
        // RF-02 / UC01
        if(sezione == null) return false;
        switch (sezione){
            case "rilevamento":
                return ruolo == Ruolo.STUDENTE;
            case "uscite":
                return ruolo == Ruolo.DOCENTE;
            case "consultazione":
            case "mappa":
            case "comunicazione" :
                return true;
            default:
                return false;
        }
    }

    public boolean verificaPermessoEsportazione() {
        // RF-30 / UC13
        return true;
        //if (ruolo == Ruolo.DOCENTE || ruolo == Ruolo.STUDENTE) return true;
        //else return false;
    }

    public List<SchedaRilevamento> filtraPerPermessi(Utente utente) {
        // RF-04 / UC13
        // TODO
        return new ArrayList<>();
    }

    public boolean verificaPermessiModifica(String id) {
        // RF-03, RF-12 / UC10
        // TODO
        return false;
    }
}
