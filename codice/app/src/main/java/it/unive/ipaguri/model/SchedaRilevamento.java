package it.unive.ipaguri.model;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Scheda di rilevamento (RF-06, RF-08, RF-09, RF-10, UC05). L'id e' generato sul client (RF-10). */
public class SchedaRilevamento {
    private String id;
    private String disciplina;
    private Date data;
    private Date ora;
    private StatoScheda stato;
    private String nomeSpecie;
    private Giacitura giacitura;
    private ParametriAmbientali parametri;
    private List<Contenuto> contenuti;
    private List<VersioneScheda> versioni;
    private String gruppo;
    private String stop;
    private String autore;
    private Map<String, String> campi = new LinkedHashMap<>();

    public SchedaRilevamento() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Date getOra() {
        return ora;
    }

    public void setOra(Date ora) {
        this.ora = ora;
    }

    public StatoScheda getStato() {
        return stato;
    }

    public void setStato(StatoScheda stato) {
        this.stato = stato;
    }

    public String getNomeSpecie() {
        return nomeSpecie;
    }

    public void setNomeSpecie(String nomeSpecie) {
        this.nomeSpecie = nomeSpecie;
    }

    public Giacitura getGiacitura() {
        return giacitura;
    }

    public void setGiacitura(Giacitura giacitura) {
        this.giacitura = giacitura;
    }

    public ParametriAmbientali getParametri() {
        return parametri;
    }

    public void setParametri(ParametriAmbientali parametri) {
        this.parametri = parametri;
    }

    public List<Contenuto> getContenuti() {
        return contenuti;
    }

    public void setContenuti(List<Contenuto> contenuti) {
        this.contenuti = contenuti;
    }

    public List<VersioneScheda> getVersioni() {
        return versioni;
    }

    public void setVersioni(List<VersioneScheda> versioni) {
        this.versioni = versioni;
    }

    public String getGruppo() {
        return gruppo;
    }

    public void setGruppo(String gruppo) {
        this.gruppo = gruppo;
    }

    public String getStop() {
        return stop;
    }

    public void setStop(String stop) {
        this.stop = stop;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    /** Valori specifici della disciplina (es. direzione e inclinazione per la geologia). */
    public Map<String, String> getCampi() {
        return campi;
    }

    public void setCampi(Map<String, String> campi) {
        this.campi = campi;
    }
}
