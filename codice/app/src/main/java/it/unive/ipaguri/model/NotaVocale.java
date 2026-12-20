package it.unive.ipaguri.model;

/** Nota vocale (RF-22, UC08). fileAudio e' il percorso del file. */
public class NotaVocale extends Contenuto {
    private String fileAudio;
    private long durataMs;

    public NotaVocale() {
    }

    public NotaVocale(String fileAudio) {
        this.fileAudio = fileAudio;
    }

    public String getFileAudio() {
        return fileAudio;
    }

    public void setFileAudio(String fileAudio) {
        this.fileAudio = fileAudio;
    }

    public long getDurataMs() {
        return durataMs;
    }

    public void setDurataMs(long durataMs) {
        this.durataMs = durataMs;
    }

    public boolean isValida() {
        return fileAudio != null && !fileAudio.trim().isEmpty();
    }
}
