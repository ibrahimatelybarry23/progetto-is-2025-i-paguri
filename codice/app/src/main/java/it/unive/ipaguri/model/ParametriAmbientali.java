package it.unive.ipaguri.model;

import java.util.Date;
import java.util.List;

/** Parametri ambientali associati alla scheda (RF-20, UC05). */
public class ParametriAmbientali {
    private List<String> valori;
    private String fonte;
    private Date orario;

    public ParametriAmbientali() {
    }

    public List<String> getValori() {
        return valori;
    }

    public void setValori(List<String> valori) {
        this.valori = valori;
    }

    public String getFonte() {
        return fonte;
    }

    public void setFonte(String fonte) {
        this.fonte = fonte;
    }

    public Date getOrario() {
        return orario;
    }

    public void setOrario(Date orario) {
        this.orario = orario;
    }
}
