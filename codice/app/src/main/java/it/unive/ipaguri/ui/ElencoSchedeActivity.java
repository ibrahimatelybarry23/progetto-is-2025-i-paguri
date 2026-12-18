package it.unive.ipaguri.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.textfield.TextInputEditText;
import it.unive.ipaguri.R;
import it.unive.ipaguri.data.AppDatabase;
import it.unive.ipaguri.model.SchedaRilevamento;
import it.unive.ipaguri.model.StatoScheda;
import it.unive.ipaguri.rilevamento.GestoreSchede;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Elenco delle schede con ricerca per testo e filtro per disciplina (RF-13, UC10).
 * Un tocco su una bozza la riprende (RF-09), su una scheda sincronizzata la apre in modifica (RF-12).
 *
 * Thread: la ricerca interroga il database sull'executor. Ogni ricerca ha un numero progressivo e solo
 * l'ultima aggiorna la lista, così una risposta lenta non copre una più recente.
 */
public class ElencoSchedeActivity extends AppCompatActivity {
    private static final String TAG = "ElencoSchedeActivity";

    public static final String EXTRA_AUTORE = "it.unive.ipaguri.AUTORE";

    private final ExecutorService esecutore = Executors.newSingleThreadExecutor();
    private GestoreSchede gestore;
    private String autore;
    private TextView testoVuoto;
    private TextInputEditText testoRicerca;
    private ChipGroup filtri;
    private SchedeAdapter adattatore;
    /** Numero dell'ultima ricerca avviata; solo quella aggiorna la lista. */
    private int ultimaRicerca;

    public static Intent apri(Context contesto, String autore) {
        return new Intent(contesto, ElencoSchedeActivity.class).putExtra(EXTRA_AUTORE, autore);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elenco_schede);
        ListView lista = findViewById(R.id.elenco_schede);
        testoVuoto = findViewById(R.id.testo_vuoto);
        testoRicerca = findViewById(R.id.testo_ricerca);
        filtri = findViewById(R.id.filtri_disciplina);

        AppDatabase db = AppDatabase.getInstance(this);
        gestore = new GestoreSchede(db.schedaRilevamentoDao(), db.versioneSchedaDao());
        autore = getIntent().getStringExtra(EXTRA_AUTORE);

        adattatore = new SchedeAdapter(this);
        lista.setAdapter(adattatore);
        lista.setOnItemClickListener((genitore, vista, posizione, id) -> apriScheda(adattatore.getItem(posizione)));

        creaFiltri();
        testoRicerca.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                cerca();
            }
        });
        filtri.setOnCheckedStateChangeListener((gruppo, ids) -> cerca());
    }

    @Override
    protected void onResume() {
        super.onResume();
        cerca(); // al ritorno da una modifica lo stato delle schede può essere cambiato
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        esecutore.shutdown();
    }

    /** Un chip "Tutte" e uno per disciplina, nello stesso ordine di GestoreSchede.DISCIPLINE. */
    private void creaFiltri() {
        LayoutInflater inflater = getLayoutInflater();
        Chip tutte = (Chip) inflater.inflate(R.layout.chip_filtro, filtri, false);
        tutte.setId(View.generateViewId());
        tutte.setText(R.string.elenco_tutte);
        filtri.addView(tutte);
        String[] etichette = getResources().getStringArray(R.array.discipline_etichette);
        for (int i = 0; i < etichette.length; i++) {
            Chip chip = (Chip) inflater.inflate(R.layout.chip_filtro, filtri, false);
            chip.setId(View.generateViewId());
            chip.setText(etichette[i]);
            chip.setTag(GestoreSchede.DISCIPLINE.get(i));
            filtri.addView(chip);
        }
        filtri.check(tutte.getId());
    }

    /** Disciplina del chip scelto, null per "Tutte". */
    private String disciplinaScelta() {
        Chip scelto = filtri.findViewById(filtri.getCheckedChipId());
        return scelto == null ? null : (String) scelto.getTag();
    }

    private void cerca() {
        final int numero = ++ultimaRicerca;
        final String testo = testoRicerca.getText() == null ? "" : testoRicerca.getText().toString();
        final String disciplina = disciplinaScelta();
        esecutore.execute(() -> {
            try {
                List<SchedaRilevamento> trovate = gestore.cercaFiltraOrdinaElenco(testo, disciplina);
                runOnUiThread(() -> {
                    if (numero == ultimaRicerca && !isFinishing()) {
                        mostra(trovate);
                    }
                });
            } catch (RuntimeException e) {
                Log.e(TAG, "Ricerca delle schede non riuscita", e);
                runOnUiThread(() -> {
                    if (!isFinishing()) {
                        Toast.makeText(this, R.string.elenco_errore, Toast.LENGTH_LONG).show();
                    }
                });
            }
        });
    }

    private void mostra(List<SchedaRilevamento> schede) {
        adattatore.clear();
        adattatore.addAll(schede);
        testoVuoto.setVisibility(schede.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void apriScheda(SchedaRilevamento scheda) {
        if (scheda == null || scheda.getStato() == null) {
            return;
        }
        switch (scheda.getStato()) {
            case BOZZA:
                startActivity(SchedaActivity.riprendiBozza(this, scheda.getId(), autore));
                break;
            case SINCRONIZZATA:
                startActivity(SchedaActivity.modificaScheda(this, scheda.getId(), autore));
                break;
            default:
                Toast.makeText(this, R.string.elenco_in_attesa, Toast.LENGTH_SHORT).show();
        }
    }

    private static int etichettaStato(StatoScheda stato) {
        switch (stato) {
            case BOZZA:
                return R.string.stato_bozza;
            case IN_COMPILAZIONE:
                return R.string.stato_in_compilazione;
            case IN_ATTESA_DI_SINCRONIZZAZIONE:
                return R.string.stato_in_attesa;
            case SINCRONIZZATA:
                return R.string.stato_sincronizzata;
            default:
                return R.string.stato_in_modifica;
        }
    }

    /** Una riga per scheda: nome della specie, dettagli del rilevamento e stato con il suo pallino. */
    private static class SchedeAdapter extends ArrayAdapter<SchedaRilevamento> {
        private final DateFormat formatoData = DateFormat.getDateInstance(DateFormat.MEDIUM);

        SchedeAdapter(Context contesto) {
            super(contesto, 0, new ArrayList<>());
        }

        @NonNull
        @Override
        public View getView(int posizione, View vista, @NonNull ViewGroup genitore) {
            if (vista == null) {
                vista = LayoutInflater.from(getContext()).inflate(R.layout.item_scheda, genitore, false);
            }
            SchedaRilevamento s = getItem(posizione);
            Context c = getContext();
            String[] etichette = c.getResources().getStringArray(R.array.discipline_etichette);
            int indice = GestoreSchede.DISCIPLINE.indexOf(s.getDisciplina());
            String disciplina = indice >= 0 ? etichette[indice] : "-";
            TextView titolo = vista.findViewById(R.id.riga_titolo);
            titolo.setText(s.getNomeSpecie() == null || s.getNomeSpecie().isEmpty()
                    ? c.getString(R.string.elenco_senza_specie, disciplina) : s.getNomeSpecie());
            TextView dettaglio = vista.findViewById(R.id.riga_dettaglio);
            String data = s.getData() == null ? "-" : formatoData.format(s.getData());
            dettaglio.setText(c.getString(R.string.elenco_dettaglio, data,
                    s.getGruppo() == null ? "-" : s.getGruppo(), s.getStop() == null ? "-" : s.getStop()));
            TextView stato = vista.findViewById(R.id.riga_stato);
            stato.setText(etichettaStato(s.getStato()));
            // il pallino di stato: colore primario del tema per una scheda sincronizzata, grigio per le altre
            Drawable punto = ContextCompat.getDrawable(c, R.drawable.punto_stato).mutate();
            int colore = s.getStato() == StatoScheda.SINCRONIZZATA
                    ? MaterialColors.getColor(vista, androidx.appcompat.R.attr.colorPrimary)
                    : ContextCompat.getColor(c, R.color.bordo);
            punto.setTintList(ColorStateList.valueOf(colore));
            stato.setCompoundDrawablesRelativeWithIntrinsicBounds(punto, null, null, null);
            return vista;
        }
    }
}
