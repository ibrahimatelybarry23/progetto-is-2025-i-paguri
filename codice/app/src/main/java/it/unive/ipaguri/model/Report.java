package it.unive.ipaguri.model;

import java.util.Date;
import java.util.List;

/** Report di uscita (RF-29, UC13). */
public class Report {
    private List<String> contenuti;
    private String sintesi;
    private String formato;
    private Date dataUltimaSync;

    public Report() {
    }

    public List<String> getContenuti() {
        return contenuti;
    }

    public void setContenuti(List<String> contenuti) {
        this.contenuti = contenuti;
    }

    public String getSintesi() {
        return sintesi;
    }

    public void setSintesi(String sintesi) {
        this.sintesi = sintesi;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public Date getDataUltimaSync() {
        return dataUltimaSync;
    }

    public void setDataUltimaSync(Date dataUltimaSync) {
        this.dataUltimaSync = dataUltimaSync;
    }
}
