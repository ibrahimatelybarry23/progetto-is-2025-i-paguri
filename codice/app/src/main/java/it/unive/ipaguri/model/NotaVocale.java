package it.unive.ipaguri.model;

/** Nota vocale (RF-22, UC08). fileAudio e' il percorso del file. */
public class NotaVocale extends Contenuto {
    private String fileAudio;

    public NotaVocale() {
    }

    public String getFileAudio() {
        return fileAudio;
    }

    public void setFileAudio(String fileAudio) {
        this.fileAudio = fileAudio;
    }
}
