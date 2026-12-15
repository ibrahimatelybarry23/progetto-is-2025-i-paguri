package it.unive.ipaguri.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import it.unive.ipaguri.R;
import it.unive.ipaguri.MainActivity;
import it.unive.ipaguri.auth.GestoreAuth;
import it.unive.ipaguri.comunicazione.ServerCentraleStub;
import it.unive.ipaguri.model.Ruolo;
import android.widget.EditText;
import android.widget.Toast;


/** Schermata di accesso (UC01, RF-01). Stub: nessuna autenticazione. */
public class LoginActivity extends AppCompatActivity {
    public static final String EXTRA_RUOLO = "ruolo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText campoEmail = findViewById(R.id.campo_email);
        EditText campoPassword = findViewById(R.id.campo_password);
        GestoreAuth gestoreAuth = new GestoreAuth(
                getApplicationContext(),
                new ServerCentraleStub()
        );

        findViewById(R.id.pulsante_accedi).setOnClickListener(v -> {
            String email = campoEmail.getText().toString().trim();
            String password = campoPassword.getText().toString();

            Ruolo ruolo = gestoreAuth.faiLogin(email, password);
            if(ruolo == null){
                Toast.makeText(this, "Credenziali errate", Toast.LENGTH_SHORT).show();
                return;
            }
            apri(ruolo.name());
        });
        findViewById(R.id.pulsante_studente).setOnClickListener(v -> apri("STUDENTE"));
        findViewById(R.id.pulsante_docente).setOnClickListener(v -> apri("DOCENTE"));
    }

    private void apri(String ruolo) {
        startActivity(new Intent(this, MainActivity.class).putExtra(EXTRA_RUOLO, ruolo));
        finish();
    }
}
