package it.unive.ipaguri.model;

import java.util.List;

/** Gruppo di lavoro (RF-03, UC02). L'attributo id non e' nel diagramma ma serve ai riferimenti idGruppo dei messaggi. */
public class Gruppo {
    private String id;
    private String nome;
    private String disciplina;
    private List<Studente> studenti;

    public Gruppo() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public List<Studente> getStudenti() {
        return studenti;
    }

    public void setStudenti(List<Studente> studenti) {
        this.studenti = studenti;
    }
}
