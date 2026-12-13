package it.unive.ipaguri.uscite;

import it.unive.ipaguri.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Materiali e liste tassonomiche (RF-25, RF-26, RF-32, UC04, UC09).
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class GestoreMateriali {

    public List<Materiale> apriSezioneMateriali(String idUscita) {
        // RF-32 / UC04
        // TODO
        return new ArrayList<>();
    }

    public void caricaFile(java.io.File file) {
        // RF-25, RF-32 / UC04
        // TODO
    }

    public boolean verificaFormato(java.io.File file) {
        // RF-25, RF-32 / UC04
        // TODO
        return false;
    }

    public void selezionaListeEVariabili(List<ListaTassonomica> liste, List<String> variabili) {
        // RF-25 / UC04
        // TODO
    }

    public List<Specie> cercaNelleListeLocali(String prefisso) {
        // RF-26 / UC09
        // TODO
        return new ArrayList<>();
    }

    public void inserisciNomeInScheda(String nome) {
        // RF-26 / UC09
        // TODO
    }
}
