package it.unive.ipaguri.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import it.unive.ipaguri.R;
import it.unive.ipaguri.MainActivity;
import it.unive.ipaguri.auth.GestoreAuth;
import it.unive.ipaguri.comunicazione.ServerCentraleStub;
import it.unive.ipaguri.model.RisultatoLogin;
import it.unive.ipaguri.data.MemoriaLocale;
import android.widget.EditText;
import android.widget.Toast;
import android.util.Patterns;

/** Schermata di accesso (UC01, RF-01). Stub: nessuna autenticazione. */
public class LoginActivity extends AppCompatActivity {
    public static final String EXTRA_RUOLO = "ruolo";
    public static final String EXTRA_ID_UTENTE = "id_utente";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        RisultatoLogin letturaSessione = new MemoriaLocale(this).leggiSessione();
        if(letturaSessione != null) {
            apri(letturaSessione);
            return;
        }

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

            if(email.isEmpty() && password.isEmpty()){
                Toast.makeText(this, "Inserire email e password", Toast.LENGTH_SHORT).show();
                return;
            }
            if(email.isEmpty() ){
                Toast.makeText(this, "Inserire email", Toast.LENGTH_SHORT).show();
                return;
            }
            if(password.isEmpty()){
                Toast.makeText(this, "Inserire password", Toast.LENGTH_SHORT).show();
                return;
            }
            if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(this, "Email non valida", Toast.LENGTH_SHORT).show();
                return;
            }

            RisultatoLogin risultatoLogin = gestoreAuth.faiLogin(email, password);
            if(risultatoLogin == null){
                Toast.makeText(this, "Credenziali errate", Toast.LENGTH_SHORT).show();
                return;
            }
            apri(risultatoLogin);
        });
        findViewById(R.id.pulsante_studente).setOnClickListener(v -> apri("STUDENTE"));
        findViewById(R.id.pulsante_docente).setOnClickListener(v -> apri("DOCENTE"));
    }

    private void apri(String ruolo) {
        startActivity(new Intent(this, MainActivity.class).putExtra(EXTRA_RUOLO, ruolo));
        finish();
    }

    private void apri(RisultatoLogin risultatoLogin) {
        Intent intent = new Intent(this, MainActivity.class)
                .putExtra(EXTRA_RUOLO, risultatoLogin.getRuolo().name())
                .putExtra(EXTRA_ID_UTENTE, risultatoLogin.getIdUtente());
        startActivity(intent);
        finish();
    }
}
