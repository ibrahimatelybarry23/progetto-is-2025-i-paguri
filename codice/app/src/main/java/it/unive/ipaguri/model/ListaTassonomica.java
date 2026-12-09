package it.unive.ipaguri.model;

import java.util.List;

/** Lista tassonomica caricata dal docente (RF-25, UC04). */
public class ListaTassonomica {
    private String nome;
    private String tipo;
    private List<Specie> specie;

    public ListaTassonomica() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Specie> getSpecie() {
        return specie;
    }

    public void setSpecie(List<Specie> specie) {
        this.specie = specie;
    }
}
