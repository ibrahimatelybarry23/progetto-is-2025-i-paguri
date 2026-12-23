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
    private final String idUtente;
    public GestorePermessi(Ruolo ruolo, String idUtente) {
        if(ruolo == null) throw new IllegalArgumentException("ruolo non valido");
        this.ruolo = ruolo;
        this.idUtente = idUtente;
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

    public boolean verificaPermessoEsportazione(
            /*
            Utente utente,
            SchedaRilevamento scheda,
            Gruppo gruppoStudente,
            String materiaDocente
            */
            ) {
        return true;
        /*
        if (utente == null || scheda == null) {
            return false;
        }

        if (ruolo == Ruolo.STUDENTE && utente instanceof Studente) {
            if (gruppoStudente == null
                    || gruppoStudente.getId() == null
                    || gruppoStudente.getStudenti() == null
                    || scheda.getGruppo() == null) {
                return false;
            }

            boolean appartieneAlGruppo = false;
            for (Studente membro : gruppoStudente.getStudenti()) {
                if (membro != null && membro.getId() == utente.getId()) {
                    appartieneAlGruppo = true;
                    break;
                }
            }

            return appartieneAlGruppo
                    && gruppoStudente.getId().equals(scheda.getGruppo());
        }

        if (ruolo == Ruolo.DOCENTE && utente instanceof Docente) {
            return materiaDocente != null
                    && materiaDocente.equals(scheda.getDisciplina());
        }

        return false;
        */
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
