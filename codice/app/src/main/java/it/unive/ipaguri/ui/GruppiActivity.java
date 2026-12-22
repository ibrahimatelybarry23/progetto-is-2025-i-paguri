package it.unive.ipaguri.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import it.unive.ipaguri.R;
import it.unive.ipaguri.comunicazione.ServerCentraleStub;
import it.unive.ipaguri.data.AppDatabase;
import it.unive.ipaguri.model.Gruppo;
import it.unive.ipaguri.model.Studente;
import it.unive.ipaguri.rilevamento.GestoreSchede;
import it.unive.ipaguri.uscite.GestoreGruppi;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * gruppi di lavoro (RF-03, UC02): il docente crea un gruppo e sceglie gli studeni e toccando un gruppo ne cambia i membri (TC-10).
 * thread Room non si usa dal thread principale quindi ogni operazione passa dall'esecutore
 */
public class GruppiActivity extends AppCompatActivity {
    private static final String TAG = "GruppiActivity";

    /**
     * elenco di prova: nel progetto non esiste ancora l'elenco degli studenti iscritti, gli id sono gli Utente.id
     */
    private static final int NUMERO_STUDENTI_DI_PROVA = 12;

    private final ExecutorService esecutore = Executors.newSingleThreadExecutor();
    private GestoreGruppi gestore;
    private TextInputEditText campoNome;
    private Spinner campoDisciplina;
    private Button pulsanteStudenti;
    private TextView testoVuoto;
    private GruppiAdapter adattatore;

    // id degli studenti scelti per il prossimo gruppo
    private final List<Integer> studentiScelti = new ArrayList<>();

    public static Intent apri(Context contesto) {
        return new Intent(contesto, GruppiActivity.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gruppi);
        campoNome = findViewById(R.id.gruppi_nome);
        campoDisciplina = findViewById(R.id.gruppi_disciplina);
        pulsanteStudenti = findViewById(R.id.gruppi_scegli_studenti);
        testoVuoto = findViewById(R.id.gruppi_vuoto);
        ListView lista = findViewById(R.id.gruppi_elenco);
        Button crea = findViewById(R.id.gruppi_crea);

        AppDatabase db = AppDatabase.getInstance(this);
        gestore = new GestoreGruppi(db.gruppoDao(), db.elementoCodaSincronizzazioneDao(),
                new ServerCentraleStub());

        ArrayAdapter<CharSequence> discipline = ArrayAdapter.createFromResource(
                this, R.array.discipline_etichette, android.R.layout.simple_spinner_item);
        discipline.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        campoDisciplina.setAdapter(discipline);

        adattatore = new GruppiAdapter(this);
        lista.setAdapter(adattatore);
        lista.setOnItemClickListener((genitore, vista, posizione, id) ->
                scegliMembri(adattatore.getItem(posizione)));

        pulsanteStudenti.setOnClickListener(v -> scegliStudentiNuovoGruppo());
        crea.setOnClickListener(v -> creaGruppo());
        aggiornaTestoStudenti();
        caricaElenco();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        esecutore.shutdown();
    }

    private void creaGruppo() {
        String nome = campoNome.getText() == null ? "" : campoNome.getText().toString().trim();
        if (nome.isEmpty()) {
            Toast.makeText(this, R.string.gruppi_dati_mancanti, Toast.LENGTH_SHORT).show();
            return;
        }
        final String disciplina = GestoreSchede.DISCIPLINE.get(campoDisciplina.getSelectedItemPosition());
        final List<Integer> studenti = new ArrayList<>(studentiScelti);
        final String nomeGruppo = nome;
        esecutore.execute(() -> {
            try {
                gestore.selezionaStudenti(studenti);
                Gruppo gruppo = gestore.creaGruppo(nomeGruppo, disciplina);
                boolean sulServer = gestore.isSalvatoSulServer();
                List<Gruppo> elenco = gestore.apriGestioneGruppi();
                runOnUiThread(() -> {
                    if (isFinishing()) {
                        return;
                    }
                    if (gruppo == null) {
                        Toast.makeText(this, R.string.gruppi_dati_mancanti, Toast.LENGTH_SHORT).show();
                        return;
                    }
                    campoNome.setText("");
                    studentiScelti.clear();
                    aggiornaTestoStudenti();
                    mostra(elenco);
                    Toast.makeText(this,
                            sulServer ? R.string.gruppi_creato : R.string.gruppi_solo_locale,
                            Toast.LENGTH_LONG).show();
                });
            } catch (RuntimeException e) {
                errore(e);
            }
        });
    }


    private String[] nomiStudentiDiProva() {
        String[] nomi = new String[NUMERO_STUDENTI_DI_PROVA];
        for (int i = 0; i < nomi.length; i++) {
            nomi[i] = "Studente " + (i + 1);
        }
        return nomi;
    }

    // dialogo con le caselle
    private void mostraDialogoStudenti(List<Integer> selezioneIniziale, SceltaStudenti dopo) {
        final boolean[] spuntati = new boolean[NUMERO_STUDENTI_DI_PROVA];
        for (int id : selezioneIniziale) {
            if (id >= 1 && id <= NUMERO_STUDENTI_DI_PROVA) {
                spuntati[id - 1] = true;
            }
        }
        new AlertDialog.Builder(this)
                .setTitle(R.string.gruppi_membri_titolo)
                .setMultiChoiceItems(nomiStudentiDiProva(), spuntati,
                        (dialogo, posizione, scelto) -> spuntati[posizione] = scelto)
                .setPositiveButton(R.string.gruppi_ok, (dialogo, quale) -> {
                    List<Integer> scelti = new ArrayList<>();
                    for (int i = 0; i < spuntati.length; i++) {
                        if (spuntati[i]) {
                            scelti.add(i + 1);
                        }
                    }
                    dopo.scelti(scelti);
                })
                .setNegativeButton(R.string.gruppi_annulla, null)
                .show();
    }

    private void scegliStudentiNuovoGruppo() {
        mostraDialogoStudenti(studentiScelti, scelti -> {
            studentiScelti.clear();
            studentiScelti.addAll(scelti);
            aggiornaTestoStudenti();
        });
    }

    // Tocco su un gruppo e cambia i suoi membri (TC-10)
    private void scegliMembri(Gruppo gruppo) {
        if (gruppo == null) {
            return;
        }
        List<Integer> attuali = new ArrayList<>();
        for (Studente s : gruppo.getStudenti()) {
            attuali.add(s.getId());
        }
        final String idGruppo = gruppo.getId();
        mostraDialogoStudenti(attuali, scelti -> esecutore.execute(() -> {
            try {
                gestore.modificaMembri(idGruppo, scelti);
                List<Gruppo> elenco = gestore.apriGestioneGruppi();
                runOnUiThread(() -> {
                    if (!isFinishing()) {
                        mostra(elenco);
                    }
                });
            } catch (RuntimeException e) {
                errore(e);
            }
        }));
    }

    private void aggiornaTestoStudenti() {
        pulsanteStudenti.setText(getString(R.string.gruppi_studenti_scelti, studentiScelti.size()));
    }

    private void caricaElenco() {
        esecutore.execute(() -> {
            try {
                List<Gruppo> elenco = gestore.apriGestioneGruppi();
                runOnUiThread(() -> {
                    if (!isFinishing()) {
                        mostra(elenco);
                    }
                });
            } catch (RuntimeException e) {
                errore(e);
            }
        });
    }

    private void mostra(List<Gruppo> gruppi) {
        adattatore.clear();
        adattatore.addAll(gruppi);
        testoVuoto.setVisibility(gruppi.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void errore(RuntimeException e) {
        Log.e(TAG, "Operazione sui gruppi non riuscita", e);
        runOnUiThread(() -> {
            if (!isFinishing()) {
                Toast.makeText(this, R.string.gruppi_errore, Toast.LENGTH_LONG).show();
            }
        });
    }

    private interface SceltaStudenti {
        void scelti(List<Integer> idStudenti);
    }

    // una riga per gruppo nome e sotto disciplina e numero di studenti
    private static class GruppiAdapter extends ArrayAdapter<Gruppo> {
        GruppiAdapter(Context contesto) {
            super(contesto, 0, new ArrayList<>());
        }

        @NonNull
        @Override
        public View getView(int posizione, View riciclata, @NonNull ViewGroup genitore) {
            View riga = riciclata;
            if (riga == null) {
                riga = LayoutInflater.from(getContext())
                        .inflate(android.R.layout.simple_list_item_2, genitore, false);
            }
            Gruppo g = getItem(posizione);
            ((TextView) riga.findViewById(android.R.id.text1)).setText(g.getNome());
            ((TextView) riga.findViewById(android.R.id.text2)).setText(getContext().getString(
                    R.string.gruppi_dettaglio, g.getDisciplina(), g.getStudenti().size()));
            return riga;
        }
    }
}