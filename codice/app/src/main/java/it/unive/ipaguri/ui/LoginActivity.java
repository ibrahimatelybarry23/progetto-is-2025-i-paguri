package it.unive.ipaguri.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import it.unive.ipaguri.R;
import it.unive.ipaguri.MainActivity;

/** Schermata di accesso (UC01, RF-01). Stub: nessuna autenticazione. */
public class LoginActivity extends AppCompatActivity {
    public static final String EXTRA_RUOLO = "ruolo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        // TODO: collegare GestoreAuth.faiLogin(email, pw) (UC01)
        // Accesso di sviluppo, da rimuovere con la vera autenticazione.
        findViewById(R.id.pulsante_studente).setOnClickListener(v -> apri("STUDENTE"));
        findViewById(R.id.pulsante_docente).setOnClickListener(v -> apri("DOCENTE"));
    }

    private void apri(String ruolo) {
        startActivity(new Intent(this, MainActivity.class).putExtra(EXTRA_RUOLO, ruolo));
        finish();
    }
}
