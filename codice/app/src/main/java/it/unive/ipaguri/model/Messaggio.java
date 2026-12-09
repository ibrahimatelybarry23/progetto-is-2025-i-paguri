package it.unive.ipaguri.model;

import java.util.Date;

/** Messaggio di chat (RF-27, UC15). */
public class Messaggio {
    private String testo;
    private Date dataOra;
    private StatoMessaggio stato;
    private Utente mittente;

    public Messaggio() {
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }

    public Date getDataOra() {
        return dataOra;
    }

    public void setDataOra(Date dataOra) {
        this.dataOra = dataOra;
    }

    public StatoMessaggio getStato() {
        return stato;
    }

    public void setStato(StatoMessaggio stato) {
        this.stato = stato;
    }

    public Utente getMittente() {
        return mittente;
    }

    public void setMittente(Utente mittente) {
        this.mittente = mittente;
    }
}
