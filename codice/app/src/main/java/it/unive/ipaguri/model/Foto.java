package it.unive.ipaguri.model;

import java.util.ArrayList;
import java.util.List;

/** Foto (RF-23, UC08). file e' il percorso dell'immagine. */
public class Foto extends Contenuto {
    private String file;
    private List<Annotazione> annotazioni;

    public Foto() {
        this.annotazioni = new ArrayList<>();
    }

    public Foto(String file) {
        this();
        this.file = file;
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public List<Annotazione> getAnnotazioni() {
        return annotazioni;
    }

    public void setAnnotazioni(List<Annotazione> annotazioni) {
        this.annotazioni = annotazioni != null ? annotazioni : new ArrayList<>();
    }

    public void aggiungiAnnotazione(Annotazione annotazione) {
        if (annotazione == null || annotazione.isVuota()) {
            return;
        }
        if (this.annotazioni == null) {
            this.annotazioni = new ArrayList<>();
        }
        this.annotazioni.add(annotazione);
    }

    public boolean isValida() {
        return file != null && !file.trim().isEmpty();
    }
}
