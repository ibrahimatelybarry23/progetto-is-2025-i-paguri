package it.unive.ipaguri.auth;

import android.content.Context;
import it.unive.ipaguri.comunicazione.ServerCentrale;
import it.unive.ipaguri.data.MemoriaLocale;
import it.unive.ipaguri.model.RisultatoLogin;

/**
 * Legge la sessione corrente, composta dall'ID utente e dal ruolo.
 *
 * @return la sessione salvata, oppure null se manca o non è valida
 */
public class GestoreAuth {

    private final ServerCentrale serverCentrale;
    private final MemoriaLocale memoriaLocale;

    public GestoreAuth(Context context, ServerCentrale serverCentrale) {
        this.serverCentrale = serverCentrale;
        this.memoriaLocale = new MemoriaLocale(context);
    }

    public RisultatoLogin faiLogin(String email, String pw) {
        // RF-01 / UC01
        RisultatoLogin risultatoLogin = verificaCredenziali(email, pw);

        if(risultatoLogin != null) memoriaLocale.salvaSessione(risultatoLogin);
        return risultatoLogin;
    }

    public RisultatoLogin verificaCredenziali(String email, String pw) {
        return serverCentrale.inviaCredenziali(email, pw);
    }
}
