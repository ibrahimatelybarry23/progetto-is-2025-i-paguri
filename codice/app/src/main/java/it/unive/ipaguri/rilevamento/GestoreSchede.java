package it.unive.ipaguri.rilevamento;

import it.unive.ipaguri.model.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Schede di rilevamento (RF-06, RF-08..RF-13).
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class GestoreSchede {

    public void selezionaNuovoRilevamento(String idStop) {
        // RF-06 / UC05
        // TODO
    }

    public void compilaCampi(String dati) {
        // RF-06 / UC05
        // TODO
    }

    public void salvaComeBozza() {
        // RF-09 / UC05
        // TODO
    }

    public boolean validaCampi(String obbligatori, String formati, String unita) {
        // RF-11 / UC05
        // TODO
        return false;
    }

    public void salvaSchedaSulDispositivo(SchedaRilevamento scheda) {
        // RF-08 / UC05
        // TODO
    }

    public void salvaNuovaVersione(String autore, Date data) {
        // RF-12 / UC10
        // TODO
    }

    public List<VersioneScheda> richiediStoricoVersioni(String id) {
        // RF-12 / UC10
        // TODO
        return new ArrayList<>();
    }

    public void precompilaMetadati(Date data, Date ora, String gruppo, String stop) {
        // RF-06 / UC05
        // TODO
    }

    public void salvaInElencoBozze(SchedaRilevamento scheda) {
        // RF-09 / UC05
        // TODO
    }

    public void apriBozza() {
        // RF-09 / UC05
        // TODO
    }

    public void selezionaERichiediModifica(String id) {
        // RF-12 / UC10
        // TODO
    }

    public void modificaCampi(String nuoviDati) {
        // RF-12 / UC10
        // TODO
    }

    public List<SchedaRilevamento> cercaFiltraOrdinaElenco(String criteri) {
        // RF-13 / UC10
        // TODO
        return new ArrayList<>();
    }
}
