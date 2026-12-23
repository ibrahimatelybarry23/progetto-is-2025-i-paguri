package it.unive.ipaguri.ui;

import android.app.DatePickerDialog;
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
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import it.unive.ipaguri.R;
import it.unive.ipaguri.comunicazione.ServerCentraleStub;
import it.unive.ipaguri.data.AppDatabase;
import it.unive.ipaguri.model.ImpostazioniUscita;
import it.unive.ipaguri.model.Uscita;
import it.unive.ipaguri.uscite.GestoreUscite;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * uscite (RF-05, RF-15, UC03): il docente crea un'uscita con data e area la pubblica
 * e attiva o disattiva la mappa e l'editor di itinerario e stop sulla mappa
 * Thread: Room non si usa dal thread principale quindi ogni operazione passa dall'esecutore.
 */
public class UsciteActivity extends AppCompatActivity {
    private static final String TAG = "UsciteActivity";

    private final ExecutorService esecutore = Executors.newSingleThreadExecutor();
    private final DateFormat formatoData = DateFormat.getDateInstance(DateFormat.MEDIUM);
    private final Calendar dataScelta = Calendar.getInstance();
    private GestoreUscite gestore;
    private TextInputEditText campoArea;
    private Button pulsanteData;
    private TextView testoVuoto;
    private UsciteAdapter adattatore;

    public static Intent apri(Context contesto) {
        return new Intent(contesto, UsciteActivity.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uscite);
        campoArea = findViewById(R.id.uscite_area);
        pulsanteData = findViewById(R.id.uscite_data);
        testoVuoto = findViewById(R.id.uscite_vuoto);
        ListView lista = findViewById(R.id.uscite_elenco);
        Button crea = findViewById(R.id.uscite_crea);
        Button vaiAiGruppi = findViewById(R.id.uscite_vai_gruppi);

        AppDatabase db = AppDatabase.getInstance(this);
        gestore = new GestoreUscite(db.uscitaDao(), db.gruppoDao(),
                db.elementoCodaSincronizzazioneDao(), new ServerCentraleStub());

        adattatore = new UsciteAdapter(this, formatoData);
        lista.setAdapter(adattatore);
        lista.setOnItemClickListener((genitore, vista, posizione, id) ->
                scegliAzione(adattatore.getItem(posizione)));

        pulsanteData.setOnClickListener(v -> scegliData());
        crea.setOnClickListener(v -> creaUscita());
        vaiAiGruppi.setOnClickListener(v -> startActivity(GruppiActivity.apri(this)));
        aggiornaTestoData();
        caricaElenco();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        esecutore.shutdown();
    }

    // ---------- data ----------

    private void scegliData() {
        new DatePickerDialog(this, (vista, anno, mese, giorno) -> {
            dataScelta.set(anno, mese, giorno);
            aggiornaTestoData();
        }, dataScelta.get(Calendar.YEAR), dataScelta.get(Calendar.MONTH),
                dataScelta.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void aggiornaTestoData() {
        pulsanteData.setText(getString(R.string.uscite_data, formatoData.format(dataScelta.getTime())));
    }

    // ---------- creazione ----------

    private void creaUscita() {
        String area = campoArea.getText() == null ? "" : campoArea.getText().toString().trim();
        if (area.isEmpty()) {
            Toast.makeText(this, R.string.uscite_area_mancante, Toast.LENGTH_SHORT).show();
            return;
        }
        final String areaUscita = area;
        final java.util.Date data = dataScelta.getTime();
        esecutore.execute(() -> {
            try {
                Uscita uscita = gestore.creaUscita(data, areaUscita);
                List<Uscita> elenco = gestore.elencoUscite();
                runOnUiThread(() -> {
                    if (isFinishing()) {
                        return;
                    }
                    if (uscita == null) {
                        Toast.makeText(this, R.string.uscite_area_mancante, Toast.LENGTH_SHORT).show();
                        return;
                    }
                    campoArea.setText("");
                    mostra(elenco);
                    Toast.makeText(this, R.string.uscite_creata, Toast.LENGTH_SHORT).show();
                });
            } catch (RuntimeException e) {
                errore(e);
            }
        });
    }

    // ---------- azioni su un'uscita ----------

    private void scegliAzione(Uscita uscita) {
        if (uscita == null) {
            return;
        }
        final String idUscita = uscita.getId();
        String[] azioni = {
                getString(R.string.uscite_azione_pubblica),
                getString(R.string.uscite_azione_mappa)};
        new AlertDialog.Builder(this)
                .setTitle(R.string.uscite_scegli_azione)
                .setItems(azioni, (dialogo, quale) -> {
                    if (quale == 0) {
                        pubblica(idUscita);
                    } else {
                        cambiaMappa(idUscita);
                    }
                })
                .show();
    }

    // UC03: se il server non risponde l'uscita resta salvata sul telefono e non pubblicata
    private void pubblica(String idUscita) {
        esecutore.execute(() -> {
            try {
                gestore.selezionaUscitaPubblicata(idUscita);
                boolean pubblicata = gestore.pubblicaUscita();
                List<Uscita> elenco = gestore.elencoUscite();
                runOnUiThread(() -> {
                    if (isFinishing()) {
                        return;
                    }
                    mostra(elenco);
                    Toast.makeText(this,
                            pubblicata ? R.string.uscite_pubblicata_ok : R.string.uscite_pubblicata_no,
                            Toast.LENGTH_LONG).show();
                });
            } catch (RuntimeException e) {
                errore(e);
            }
        });
    }

    // RF-15: attiva o disattiva la mappa per l'uscita lasciando i limiti GPS come sono
    private void cambiaMappa(String idUscita) {
        esecutore.execute(() -> {
            try {
                Uscita uscita = gestore.selezionaUscitaPubblicata(idUscita);
                if (uscita == null) {
                    return;
                }
                ImpostazioniUscita impostazioni = uscita.getImpostazioni();
                boolean eraAttiva = impostazioni == null
                        || impostazioni.getMappaAttiva() == null
                        || impostazioni.getMappaAttiva();
                String limitazioni = impostazioni == null ? "" : impostazioni.getLimitazioniGPS();
                gestore.impostaRegoleGPS(!eraAttiva, limitazioni);
                runOnUiThread(() -> {
                    if (!isFinishing()) {
                        Toast.makeText(this,
                                eraAttiva ? R.string.uscite_mappa_disattivata : R.string.uscite_mappa_attiva,
                                Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (RuntimeException e) {
                errore(e);
            }
        });
    }

    // ---------- elenco ----------

    private void caricaElenco() {
        esecutore.execute(() -> {
            try {
                List<Uscita> elenco = gestore.elencoUscite();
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

    private void mostra(List<Uscita> uscite) {
        adattatore.clear();
        adattatore.addAll(uscite);
        testoVuoto.setVisibility(uscite.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void errore(RuntimeException e) {
        Log.e(TAG, "Operazione sulle uscite non riuscita", e);
        runOnUiThread(() -> {
            if (!isFinishing()) {
                Toast.makeText(this, R.string.uscite_errore, Toast.LENGTH_LONG).show();
            }
        });
    }

    // una riga per uscita area data numero di stop e stato
    private static class UsciteAdapter extends ArrayAdapter<Uscita> {
        private final DateFormat formatoData;

        UsciteAdapter(Context contesto, DateFormat formatoData) {
            super(contesto, 0, new ArrayList<>());
            this.formatoData = formatoData;
        }

        @NonNull
        @Override
        public View getView(int posizione, View riciclata, @NonNull ViewGroup genitore) {
            View riga = riciclata;
            if (riga == null) {
                riga = LayoutInflater.from(getContext())
                        .inflate(android.R.layout.simple_list_item_2, genitore, false);
            }
            Uscita u = getItem(posizione);
            String stato = getContext().getString(u.isPubblicata()
                    ? R.string.uscite_stato_pubblicata : R.string.uscite_stato_non_pubblicata);
            ((TextView) riga.findViewById(android.R.id.text1)).setText(u.getArea());
            ((TextView) riga.findViewById(android.R.id.text2)).setText(getContext().getString(
                    R.string.uscite_dettaglio, formatoData.format(u.getData()), u.getStop().size(), stato));
            return riga;
        }
    }
}