package it.unive.ipaguri.data;

import android.content.SharedPreferences;
import android.content.Context;
import it.unive.ipaguri.model.Ruolo;

/**
 * Memoria locale della sessione (RF-01, UC01).
 */
public class MemoriaLocale {

    /** Riferimento alla memoria */
    private final SharedPreferences preferences;
    private static final String KEY_RUOLO = "ruolo";

    public MemoriaLocale (Context context){
        this.preferences = context.getSharedPreferences("memoria_locale", Context.MODE_PRIVATE);
    }

    /**
     * Salva il ruolo, senza memorizzare la password
     * @param sessione il ruolo da salvare
     */
    public void salvaSessione(Ruolo sessione) {
        if(sessione == null) throw new IllegalArgumentException("sessione non valida");
        SharedPreferences.Editor editor = preferences.edit(); //crea l'editor per scrivere nella memoria
        editor.putString(KEY_RUOLO, sessione.name()); //prepara il salvataggio di una stringa: qui la chiave è KEY_RUOLO e il valore è il nome del ruolo, ottenuto con sessione.name()
        editor.apply(); //applica la modifica e la selva nelle preferenze
    }


    /**
     * Restituisce il ruolo salvato, oppure null se la sessione manca o non è valida
     * @return il ruolo salvato, oppure null se la sessione manca o non è valida
     */
    public Ruolo leggiSessione() {
        String lettura = preferences.getString(KEY_RUOLO, null);
        if(lettura == null) return null;
        try {
            return Ruolo.valueOf(lettura);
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
        editor.apply();
    }
}
