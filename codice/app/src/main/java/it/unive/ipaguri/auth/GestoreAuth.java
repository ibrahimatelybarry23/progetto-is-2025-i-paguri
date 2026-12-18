package it.unive.ipaguri.auth;

import android.content.Context;
import it.unive.ipaguri.comunicazione.ServerCentrale;
import it.unive.ipaguri.data.MemoriaLocale;
import it.unive.ipaguri.model.Ruolo;

/**
 * Gestisce l'autenticazione dell'utente (RF-01, UC01).
 *  Verifica le credenziali tramite il server centrale e, in caso di successo,
 *  salva localmente il ruolo dell'utente.
 */
public class GestoreAuth {

    private final ServerCentrale serverCentrale;
    private final MemoriaLocale memoriaLocale;

    public GestoreAuth(Context context, ServerCentrale serverCentrale) {
        this.serverCentrale = serverCentrale;
        this.memoriaLocale = new MemoriaLocale(context);
    }

    public Ruolo faiLogin(String email, String pw) {
        // RF-01 / UC01
        Ruolo ruolo = verificaCredenziali(email, pw);

        if(ruolo != null) memoriaLocale.salvaSessione(ruolo);
        return ruolo;
    }

    public Ruolo verificaCredenziali(String email, String pw) {
        return serverCentrale.inviaCredenziali(email, pw);
    }
}
