package it.unive.ipaguri.model;

/** Misura di giacitura (RF-19, UC07). */
public class Giacitura {
    private double direzione;
    private double inclinazione;
    private Modalita modalita;

    public Giacitura() {
    }

    public double getDirezione() {
        return direzione;
    }

    public void setDirezione(double direzione) {
        this.direzione = direzione;
    }

    public double getInclinazione() {
        return inclinazione;
    }

    public void setInclinazione(double inclinazione) {
        this.inclinazione = inclinazione;
    }

    public Modalita getModalita() {
        return modalita;
    }

    public void setModalita(Modalita modalita) {
        this.modalita = modalita;
    }
}
