package it.unive.ipaguri.model;

/**
 * Rappresenta l'esito positivo di un'autenticazione, identificando l'utente
 * tramite ID e ruolo senza memorizzarne la password.
 */
public class RisultatoLogin {
    private String idUtente;
    private Ruolo ruolo;
    public RisultatoLogin(String idUtente, Ruolo ruolo) {
        this.idUtente = idUtente;
        this.ruolo = ruolo;
    }

    public String getIdUtente() {
        return idUtente;
    }

    public Ruolo getRuolo() {
        return ruolo;
    }
}
