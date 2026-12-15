package it.unive.ipaguri;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import it.unive.ipaguri.ui.LoginActivity;
import it.unive.ipaguri.data.MemoriaLocale;
import it.unive.ipaguri.model.Ruolo;

/** Schermata principale: navigazione per ruolo e barra inferiore a quattro sezioni (D5, Sez. 5; RF-02). */
public class MainActivity extends AppCompatActivity {
    private static final String TAG = MainActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String ruoloRicevuto = getIntent().getStringExtra(LoginActivity.EXTRA_RUOLO);
        Ruolo ruolo = null;

        if(Ruolo.STUDENTE.name().equals(ruoloRicevuto)){
            ruolo = Ruolo.STUDENTE;
        } else if(Ruolo.DOCENTE.name().equals(ruoloRicevuto)){
            ruolo = Ruolo.DOCENTE;
        } else if(ruoloRicevuto != null){
            Log.w(TAG, "Ruolo ricevuto dall'Intent non valido");
        }

        if(ruolo == null) {
            Ruolo lettura = new MemoriaLocale(this).leggiSessione();
        }
        if (ruolo == null) {
            startActivity(new android.content.Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        BottomNavigationView barra = findViewById(R.id.barra_navigazione);
        barra.inflateMenu(
                ruolo == Ruolo.DOCENTE ? R.menu.menu_docente : R.menu.menu_studente
        );
        barra.setOnItemSelectedListener(item -> {
            // TODO: sostituire con i Fragment delle sezioni
            ((android.widget.TextView) findViewById(R.id.testo_sezione)).setText(item.getTitle());
            return true;
        });
        ((android.widget.TextView) findViewById(R.id.testo_sezione)).setText(
                ruolo == Ruolo.DOCENTE ? R.string.area_docente : R.string.area_studente
        );
    }
}
