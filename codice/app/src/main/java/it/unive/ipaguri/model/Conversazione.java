package it.unive.ipaguri.model;

import java.util.List;

/** Conversazione di chat (RF-27, UC15). */
public class Conversazione {
    private int id;
    private List<Utente> partecipanti;
    private List<Messaggio> messaggi;

    public Conversazione() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Utente> getPartecipanti() {
        return partecipanti;
    }

    public void setPartecipanti(List<Utente> partecipanti) {
        this.partecipanti = partecipanti;
    }

    public List<Messaggio> getMessaggi() {
        return messaggi;
    }

    public void setMessaggi(List<Messaggio> messaggi) {
        this.messaggi = messaggi;
    }
}
