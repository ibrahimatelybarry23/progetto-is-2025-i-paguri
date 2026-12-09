package it.unive.ipaguri.model;

/** Materiale didattico di un'uscita (RF-32, UC04). */
public class Materiale {
    private String nomeFile;
    private String formato;

    public Materiale() {
    }

    public String getNomeFile() {
        return nomeFile;
    }

    public void setNomeFile(String nomeFile) {
        this.nomeFile = nomeFile;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }
}
