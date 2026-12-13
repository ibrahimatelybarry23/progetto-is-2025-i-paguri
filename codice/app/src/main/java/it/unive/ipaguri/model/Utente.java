package it.unive.ipaguri.model;

/** Utente generico (classe astratta nel D5). // DA VERIFICARE: il D5 elenca l'attributo password; sul client non va memorizzata in chiaro. */
public abstract class Utente {
    private int id;
    private String nome;
    private String email;
    private String password;

    public Utente() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
