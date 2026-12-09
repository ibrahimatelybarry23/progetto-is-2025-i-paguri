package it.unive.ipaguri;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import it.unive.ipaguri.ui.LoginActivity;

/** Schermata principale: navigazione per ruolo e barra inferiore a quattro sezioni (D5, Sez. 5; RF-02). */
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String ruolo = getIntent().getStringExtra(LoginActivity.EXTRA_RUOLO);
        if (ruolo == null) { // TODO: leggere la sessione da MemoriaLocale (RF-01)
            startActivity(new android.content.Intent(this, LoginActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_main);
        BottomNavigationView barra = findViewById(R.id.barra_navigazione);
        barra.inflateMenu("DOCENTE".equals(ruolo) ? R.menu.menu_docente : R.menu.menu_studente);
        barra.setOnItemSelectedListener(item -> {
            // TODO: sostituire con i Fragment delle sezioni
            ((android.widget.TextView) findViewById(R.id.testo_sezione)).setText(item.getTitle());
            return true;
        });
        ((android.widget.TextView) findViewById(R.id.testo_sezione)).setText(
                "DOCENTE".equals(ruolo) ? R.string.area_docente : R.string.area_studente);
    }
}
