package it.unive.ipaguri;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import it.unive.ipaguri.model.RisultatoLogin;
import it.unive.ipaguri.ui.LoginActivity;
import it.unive.ipaguri.data.MemoriaLocale;
import it.unive.ipaguri.model.Ruolo;
import it.unive.ipaguri.auth.GestorePermessi;
import it.unive.ipaguri.ui.GruppiActivity;

/** Schermata principale: navigazione per ruolo e barra inferiore a quattro sezioni (D5, Sez. 5; RF-02). */
public class MainActivity extends AppCompatActivity {
    private static final String TAG = MainActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String ruoloRicevuto = getIntent().getStringExtra(LoginActivity.EXTRA_RUOLO);
        String idRicevuto = getIntent().getStringExtra(LoginActivity.EXTRA_ID_UTENTE);
        Ruolo ruolo = null;

        if(Ruolo.STUDENTE.name().equals(ruoloRicevuto)){
            ruolo = Ruolo.STUDENTE;
        } else if(Ruolo.DOCENTE.name().equals(ruoloRicevuto)){
            ruolo = Ruolo.DOCENTE;
        } else if(ruoloRicevuto != null){
            Log.w(TAG, "Ruolo ricevuto dall'Intent non valido");
        }

        if(ruolo == null) {
            RisultatoLogin risultatoLogin = new MemoriaLocale(this).leggiSessione();
            if(risultatoLogin != null && risultatoLogin.getRuolo() != null){
                ruolo = risultatoLogin.getRuolo();
                idRicevuto = risultatoLogin.getIdUtente();
            } else {
                Log.w(TAG, "Nessuna sessione valida trovata");
                startActivity(new android.content.Intent(this, LoginActivity.class));
                finish();
                return;
            }
        }

        GestorePermessi gestorePermessi = new GestorePermessi(ruolo, idRicevuto);

        setContentView(R.layout.activity_main);

        BottomNavigationView barra = findViewById(R.id.barra_navigazione);
        barra.inflateMenu(
                ruolo == Ruolo.DOCENTE ? R.menu.menu_docente : R.menu.menu_studente
        );
        barra.setOnItemSelectedListener(item -> {
            String sezione = null;
            int itemId = item.getItemId();
            if (itemId == R.id.menu_studente_sezione_rilevamento) {
                sezione = "rilevamento";
            } else if (itemId == R.id.menu_studente_sezione_consultazione
                    || itemId == R.id.menu_docente_sezione_consultazione) {
                sezione = "consultazione";
            } else if (itemId == R.id.menu_studente_sezione_mappa
                    || itemId == R.id.menu_docente_sezione_mappa) {
                sezione = "mappa";
            } else if (itemId == R.id.menu_studente_sezione_comunicazione
                    || itemId == R.id.menu_docente_sezione_comunicazione) {
                sezione = "comunicazione";
            } else if (itemId == R.id.menu_docente_sezione_uscite) {
                sezione = "uscite";
            }
            if(sezione != null && gestorePermessi.verificaPermessi(sezione)){
                ((android.widget.TextView) findViewById(R.id.testo_sezione))
                        .setText(item.getTitle());
                if (itemId == R.id.menu_docente_sezione_uscite) {
                    startActivity(GruppiActivity.apri(this)); // per ora la sezione "Uscite" apre i gruppi
                }
                return true;
            }
            return false;
        });
        ((android.widget.TextView) findViewById(R.id.testo_sezione)).setText(
                ruolo == Ruolo.DOCENTE ? R.string.area_docente : R.string.area_studente
        );
    }
}
