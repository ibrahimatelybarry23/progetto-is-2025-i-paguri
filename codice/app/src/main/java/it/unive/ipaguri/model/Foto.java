package it.unive.ipaguri.model;

import java.util.List;

/** Foto (RF-23, UC08). file e' il percorso dell'immagine. */
public class Foto extends Contenuto {
    private String file;
    private List<Annotazione> annotazioni;

    public Foto() {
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
        this.annotazioni = annotazioni;
    }
}
