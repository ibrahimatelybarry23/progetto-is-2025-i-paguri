package it.unive.ipaguri.model;

import java.util.Date;
import java.util.List;

/** Uscita organizzata dal docente (RF-05, UC03). L'attributo id non e' nel diagramma ma serve ai riferimenti idUscita dei messaggi. */
public class Uscita {
    private String id;
    private Date data;
    private String area;
    private boolean pubblicata;
    private ImpostazioniUscita impostazioni;
    private Itinerario itinerario;
    private List<Stop> stop;
    private List<Materiale> materiali;
    private List<ListaTassonomica> liste;

    public Uscita() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public boolean isPubblicata() {
        return pubblicata;
    }

    public void setPubblicata(boolean pubblicata) {
        this.pubblicata = pubblicata;
    }

    public ImpostazioniUscita getImpostazioni() {
        return impostazioni;
    }

    public void setImpostazioni(ImpostazioniUscita impostazioni) {
        this.impostazioni = impostazioni;
    }

    public Itinerario getItinerario() {
        return itinerario;
    }

    public void setItinerario(Itinerario itinerario) {
        this.itinerario = itinerario;
    }

    public List<Stop> getStop() {
        return stop;
    }

    public void setStop(List<Stop> stop) {
        this.stop = stop;
    }

    public List<Materiale> getMateriali() {
        return materiali;
    }

    public void setMateriali(List<Materiale> materiali) {
        this.materiali = materiali;
    }

    public List<ListaTassonomica> getListe() {
        return liste;
    }

    public void setListe(List<ListaTassonomica> liste) {
        this.liste = liste;
    }
}
