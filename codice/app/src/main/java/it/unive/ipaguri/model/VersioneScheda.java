package it.unive.ipaguri.model;

import java.util.Date;
import java.util.List;

/** Versione di una scheda (RF-12, UC10). */
public class VersioneScheda {
    private int numero;
    private String autore;
    private Date data;
    private List<String> dati;

    public VersioneScheda() {
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public List<String> getDati() {
        return dati;
    }

    public void setDati(List<String> dati) {
        this.dati = dati;
    }
}
