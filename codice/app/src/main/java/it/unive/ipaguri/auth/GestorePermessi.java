package it.unive.ipaguri.auth;

import it.unive.ipaguri.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Permessi per ruolo, gruppo e disciplina (RF-02, RF-03, RF-04).
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class GestorePermessi {

    public boolean verificaPermessi(String sezione) {
        // RF-02 / UC01
        // TODO
        return false;
    }

    public boolean verificaPermessoEsportazione() {
        // RF-30 / UC13
        // TODO
        return false;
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
