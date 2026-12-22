package it.unive.ipaguri.data;

import android.content.SharedPreferences;
import android.content.Context;

import it.unive.ipaguri.model.RisultatoLogin;
import it.unive.ipaguri.model.Ruolo;

/**
 * Memoria locale della sessione (RF-01, UC01).
 */
public class MemoriaLocale {

    /** Riferimento alla memoria */
    private final SharedPreferences preferences;
    private static final String KEY_RUOLO = "ruolo";
    private static final String KEY_ID = "id";

    public MemoriaLocale (Context context){
        this.preferences = context.getSharedPreferences("memoria_locale", Context.MODE_PRIVATE);
    }

    /**
     * Salva la sessione corrente
     * @param risultatoLogin il risultato della login
     */
    public void salvaSessione(RisultatoLogin risultatoLogin) {
        if(risultatoLogin == null) throw new IllegalArgumentException("sessione non valida");
        if(risultatoLogin.getRuolo() == null || risultatoLogin.getIdUtente() == null || risultatoLogin.getIdUtente().trim().isEmpty() )
            throw new IllegalArgumentException("risultato login non valido");

        SharedPreferences.Editor editor = preferences.edit(); //crea l'editor per scrivere nella memoria
        editor.putString(KEY_RUOLO, risultatoLogin.getRuolo().name()); //prepara il salvataggio di una stringa: qui la chiave è KEY_RUOLO e il valore è il nome del ruolo, ottenuto con sessione.name()
        editor.putString(KEY_ID, risultatoLogin.getIdUtente());
        editor.apply(); //applica la modifica e la selva nelle preferenze
    }


    /**
     * Legge il ruolo della sessione corrente
     * @return il ruolo della sessione corrente, null se non esiste
     */
    public RisultatoLogin leggiSessione() {
        String letturaRuolo = preferences.getString(KEY_RUOLO, null);
        String letturaId = preferences.getString(KEY_ID, null);


        if(letturaRuolo == null || letturaRuolo.trim().isEmpty()
                || letturaId == null || letturaId.trim().isEmpty())
            return null;
        try {
            Ruolo ruolo = Ruolo.valueOf(letturaRuolo);
            return new RisultatoLogin(letturaId, ruolo);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Cancella la sessione corrente
     */
    public void cancellaSessione(){
        SharedPreferences.Editor editor = preferences.edit();
        editor.remove(KEY_RUOLO);
        editor.remove(KEY_ID);
        editor.apply();
    }
}
