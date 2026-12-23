package it.unive.ipaguri.uscite;

import it.unive.ipaguri.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Materiali e liste tassonomiche (RF-25, RF-26, RF-32, UC04, UC09).
 */
public class GestoreMateriali {
    private final List<ListaTassonomica> listeLocali = new ArrayList<>();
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
        listeLocali.clear();
        if (liste != null) {
            listeLocali.addAll(liste);
        }
    }

    public List<Specie> cercaNelleListeLocali(String prefisso) {
        // RF-26 / UC09: senza badare alle maiuscole, senza doppioni
        List<Specie> risultato = new ArrayList<>();
        if (prefisso == null || prefisso.trim().isEmpty()) {
            return risultato;
        }
        String cercato = prefisso.trim().toLowerCase(java.util.Locale.ROOT);
        java.util.Set<String> visti = new java.util.HashSet<>();
        for (ListaTassonomica lista : listeLocali) {
            if (lista == null || lista.getSpecie() == null) {
                continue;
            }
            for (Specie specie : lista.getSpecie()) {
                String nome = specie == null ? null : specie.getNomeScientifico();
                if (nome != null && nome.toLowerCase(java.util.Locale.ROOT).startsWith(cercato)
                        && visti.add(nome.toLowerCase(java.util.Locale.ROOT))) {
                    risultato.add(specie);
                }
            }
        }
        return risultato;
    }

    public void inserisciNomeInScheda(String nome) {
        // RF-26 / UC09
        // TODO
    }
}
