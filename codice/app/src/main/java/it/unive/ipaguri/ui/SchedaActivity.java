package it.unive.ipaguri.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputLayout;
import it.unive.ipaguri.R;
import it.unive.ipaguri.data.AppDatabase;
import it.unive.ipaguri.model.SchedaRilevamento;
import it.unive.ipaguri.model.VersioneScheda;
import it.unive.ipaguri.rilevamento.GestoreSchede;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Scheda di rilevamento (RF-06, RF-09, RF-11; UC05): sceglie la disciplina, mostra i campi di quella
 * disciplina, salva la scheda o la mette tra le bozze. Aperta con una scheda sincronizzata la modifica
 * e salva una nuova versione (RF-12; UC10), con lo storico delle versioni.
 * Ogni campo e' un TextInputLayout il cui tag e' la chiave salvata in SchedaRilevamento.getCampi().
 *
 * Thread: le scritture e le letture sul database girano sull'executor. Mentre una di esse e' in corso
 * (salvataggio, caricamento di una bozza) campi e pulsanti sono bloccati, cosi' la scheda non viene
 * toccata da due thread insieme e un secondo tocco su Salva non parte.
 */
public class SchedaActivity extends AppCompatActivity {
    private static final String TAG = "SchedaActivity";

    public static final String EXTRA_STOP = "it.unive.ipaguri.STOP";
    public static final String EXTRA_GRUPPO = "it.unive.ipaguri.GRUPPO";
    public static final String EXTRA_AUTORE = "it.unive.ipaguri.AUTORE";
    public static final String EXTRA_ID_BOZZA = "it.unive.ipaguri.ID_BOZZA";
    public static final String EXTRA_ID_MODIFICA = "it.unive.ipaguri.ID_MODIFICA";

    /** Stesso ordine di GestoreSchede.DISCIPLINE e di discipline_etichette. */
    private static final int[] LAYOUT_DISCIPLINE = {
            R.layout.scheda_botanica, R.layout.scheda_biologia,
            R.layout.scheda_geologia, R.layout.scheda_chimica};

    private final ExecutorService esecutore = Executors.newSingleThreadExecutor();
    private GestoreSchede gestore;
    private TextView testoMetadati;
    private TextView testoErrore;
    private TextInputLayout campoDisciplina;
    private MaterialAutoCompleteTextView menuDisciplina;
    private ViewGroup contenitoreCampi;
    private MaterialButton pulsanteSalva;
    private MaterialButton pulsanteSalvaBozza;
    private MaterialButton pulsanteVersioni;
    /** True se la scheda aperta e' una scheda sincronizzata in modifica (UC10). */
    private boolean inModifica;
    private String autore;
    /** Indice della disciplina gia' applicata ai campi a video, -1 se non ne e' stata scelta nessuna. */
    private int indiceApplicato = -1;

    /** Nuovo rilevamento in uno stop (UC05). */
    public static Intent nuovoRilevamento(Context contesto, String stop, String gruppo, String autore) {
        return new Intent(contesto, SchedaActivity.class)
                .putExtra(EXTRA_STOP, stop)
                .putExtra(EXTRA_GRUPPO, gruppo)
                .putExtra(EXTRA_AUTORE, autore);
    }

    /** Riprende una bozza dall'elenco delle bozze (RF-09). */
    public static Intent riprendiBozza(Context contesto, String idBozza, String autore) {
        return new Intent(contesto, SchedaActivity.class)
                .putExtra(EXTRA_ID_BOZZA, idBozza)
                .putExtra(EXTRA_AUTORE, autore);
    }

    /** Modifica una scheda sincronizzata e salva una nuova versione (RF-12, UC10). */
    public static Intent modificaScheda(Context contesto, String idScheda, String autore) {
        return new Intent(contesto, SchedaActivity.class)
                .putExtra(EXTRA_ID_MODIFICA, idScheda)
                .putExtra(EXTRA_AUTORE, autore);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scheda);
        testoMetadati = findViewById(R.id.testo_metadati);
        testoErrore = findViewById(R.id.testo_errore);
        campoDisciplina = findViewById(R.id.campo_disciplina);
        menuDisciplina = findViewById(R.id.menu_disciplina);
        contenitoreCampi = findViewById(R.id.contenitore_campi);
        pulsanteSalva = findViewById(R.id.pulsante_salva);
        pulsanteSalvaBozza = findViewById(R.id.pulsante_salva_bozza);
        pulsanteVersioni = findViewById(R.id.pulsante_versioni);

        AppDatabase db = AppDatabase.getInstance(this);
        gestore = new GestoreSchede(db.schedaRilevamentoDao(), db.versioneSchedaDao());
        autore = getIntent().getStringExtra(EXTRA_AUTORE);
        gestore.impostaAutore(autore);

        preparaMenuDisciplina();
        pulsanteSalva.setOnClickListener(v -> salva(false));
        pulsanteSalvaBozza.setOnClickListener(v -> salva(true));

        String idModifica = getIntent().getStringExtra(EXTRA_ID_MODIFICA);
        String idBozza = getIntent().getStringExtra(EXTRA_ID_BOZZA);
        if (idModifica != null) {
            apriInModifica(idModifica);
        } else if (idBozza == null) {
            String stop = getIntent().getStringExtra(EXTRA_STOP);
            gestore.selezionaNuovoRilevamento(stop);
            Date adesso = new Date();
            gestore.precompilaMetadati(adesso, adesso, getIntent().getStringExtra(EXTRA_GRUPPO), stop);
            mostraMetadati();
        } else {
            bloccaModifiche(true); // finche' la bozza non e' caricata non c'e' una scheda su cui lavorare
            esecutore.execute(() -> {
                try {
                    gestore.apriBozza(idBozza);
                    runOnUiThread(this::mostraSchedaCorrente);
                } catch (IllegalArgumentException e) {
                    runOnUiThread(() -> {
                        Toast.makeText(this, R.string.scheda_bozza_non_trovata, Toast.LENGTH_LONG).show();
                        finish();
                    });
                }
            });
        }
    }

    /** UC10: carica la scheda sincronizzata e passa alla modifica. */
    private void apriInModifica(String id) {
        inModifica = true;
        pulsanteSalva.setText(R.string.scheda_salva_versione);
        pulsanteSalvaBozza.setVisibility(View.GONE);
        pulsanteVersioni.setVisibility(View.VISIBLE);
        pulsanteVersioni.setOnClickListener(v -> mostraVersioni(id));
        bloccaModifiche(true);
        esecutore.execute(() -> {
            try {
                gestore.selezionaERichiediModifica(id);
                runOnUiThread(this::mostraSchedaCorrente);
            } catch (IllegalArgumentException | IllegalStateException e) {
                Log.w(TAG, "Scheda non modificabile", e);
                runOnUiThread(() -> {
                    Toast.makeText(this, R.string.scheda_non_modificabile, Toast.LENGTH_LONG).show();
                    finish();
                });
            }
        });
    }

    /** Storico delle versioni (UC10): numero, autore e data di ciascuna. */
    private void mostraVersioni(String id) {
        esecutore.execute(() -> {
            List<VersioneScheda> storico = gestore.richiediStoricoVersioni(id);
            StringBuilder testo = new StringBuilder();
            DateFormat formato = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT);
            for (VersioneScheda v : storico) {
                if (testo.length() > 0) {
                    testo.append('\n');
                }
                testo.append(getString(R.string.scheda_versione_riga, v.getNumero(),
                        v.getAutore() == null ? "-" : v.getAutore(), formato.format(v.getData())));
            }
            String contenuto = storico.isEmpty() ? getString(R.string.scheda_nessuna_versione) : testo.toString();
            runOnUiThread(() -> new AlertDialog.Builder(this)
                    .setTitle(R.string.scheda_versioni)
                    .setMessage(contenuto)
                    .setPositiveButton(android.R.string.ok, null)
                    .show());
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        esecutore.shutdown();
    }

    private void preparaMenuDisciplina() {
        ArrayAdapter<String> adattatore = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,
                getResources().getStringArray(R.array.discipline_etichette));
        menuDisciplina.setAdapter(adattatore);
        menuDisciplina.setOnItemClickListener(
                (genitore, vista, posizione, id) -> disciplinaScelta(posizione));
    }

    /** L'indice segue GestoreSchede.DISCIPLINE e discipline_etichette. */
    private void disciplinaScelta(int indice) {
        if (indice == indiceApplicato || gestore.getSchedaCorrente() == null) {
            return; // i campi a video sono gia' quelli giusti
        }
        indiceApplicato = indice;
        campoDisciplina.setError(null);
        testoErrore.setVisibility(View.GONE);
        contenitoreCampi.removeAllViews();
        gestore.scegliDisciplina(GestoreSchede.DISCIPLINE.get(indice));
        getLayoutInflater().inflate(LAYOUT_DISCIPLINE[indice], contenitoreCampi, true);
    }

    private void mostraMetadati() {
        SchedaRilevamento s = gestore.getSchedaCorrente();
        String data = s.getData() == null ? "-"
                : DateFormat.getDateInstance(DateFormat.MEDIUM).format(s.getData());
        String ora = s.getOra() == null ? "-"
                : DateFormat.getTimeInstance(DateFormat.SHORT).format(s.getOra());
        testoMetadati.setText(getString(R.string.scheda_metadati, data, ora,
                s.getGruppo() == null ? "-" : s.getGruppo(),
                s.getStop() == null ? "-" : s.getStop()));
    }

    /** Mostra la bozza appena aperta: disciplina, campi e valori. */
    private void mostraSchedaCorrente() {
        SchedaRilevamento s = gestore.getSchedaCorrente();
        mostraMetadati();
        int indice = GestoreSchede.DISCIPLINE.indexOf(s.getDisciplina());
        if (indice >= 0) {
            contenitoreCampi.removeAllViews();
            getLayoutInflater().inflate(LAYOUT_DISCIPLINE[indice], contenitoreCampi, true);
            for (Map.Entry<String, String> voce : s.getCampi().entrySet()) {
                TextInputLayout campo = trovaCampo(voce.getKey());
                if (campo != null && campo.getEditText() != null) {
                    campo.getEditText().setText(voce.getValue());
                }
            }
            indiceApplicato = indice;
            // false: il testo non filtra l'elenco, il menu mostra sempre tutte le discipline
            menuDisciplina.setText(getResources().getStringArray(R.array.discipline_etichette)[indice], false);
        }
        bloccaModifiche(false);
    }

    /** Blocca o sblocca pulsanti, disciplina e campi mentre il database e' in uso. */
    private void bloccaModifiche(boolean bloccato) {
        boolean attivo = !bloccato;
        pulsanteSalva.setEnabled(attivo);
        pulsanteSalvaBozza.setEnabled(attivo);
        campoDisciplina.setEnabled(attivo && !inModifica); // in modifica la disciplina non cambia
        for (TextInputLayout campo : campiAVideo()) {
            campo.setEnabled(attivo);
        }
    }

    /** Campi della disciplina a video: contenitore -> layout della disciplina -> un TextInputLayout per campo. */
    private List<TextInputLayout> campiAVideo() {
        List<TextInputLayout> campi = new ArrayList<>();
        if (contenitoreCampi.getChildCount() == 0) {
            return campi;
        }
        ViewGroup radice = (ViewGroup) contenitoreCampi.getChildAt(0);
        for (int i = 0; i < radice.getChildCount(); i++) {
            View figlio = radice.getChildAt(i);
            if (figlio instanceof TextInputLayout && figlio.getTag() instanceof String) {
                campi.add((TextInputLayout) figlio);
            }
        }
        return campi;
    }

    private TextInputLayout trovaCampo(String chiave) {
        for (TextInputLayout campo : campiAVideo()) {
            if (chiave.equals(campo.getTag())) {
                return campo;
            }
        }
        return null;
    }

    private Map<String, String> leggiCampi() {
        Map<String, String> valori = new LinkedHashMap<>();
        for (TextInputLayout campo : campiAVideo()) {
            if (campo.getEditText() != null) {
                String testo = campo.getEditText().getText().toString().trim();
                if (!testo.isEmpty()) {
                    valori.put((String) campo.getTag(), testo);
                }
            }
        }
        return valori;
    }

    private void salva(boolean comeBozza) {
        if (gestore.getSchedaCorrente() == null) {
            return; // la bozza non e' ancora stata caricata
        }
        campoDisciplina.setError(null);
        for (TextInputLayout campo : campiAVideo()) {
            campo.setError(null);
        }
        testoErrore.setVisibility(View.GONE);
        if (inModifica) {
            gestore.modificaCampi(leggiCampi());
        } else {
            gestore.compilaCampi(leggiCampi());
        }

        if (!comeBozza) {
            List<String> errori = gestore.erroriValidazione();
            if (!errori.isEmpty()) {
                mostraErrori(errori);
                return;
            }
        }
        bloccaModifiche(true);
        esecutore.execute(() -> eseguiSalvataggio(comeBozza));
    }

    /** Scrive sul database, quindi va fuori dal thread principale; conferma e chiude la schermata. */
    private void eseguiSalvataggio(boolean comeBozza) {
        try {
            boolean riuscito;
            if (comeBozza) {
                gestore.salvaComeBozza();
                riuscito = true;
            } else if (inModifica) {
                riuscito = gestore.salvaNuovaVersione(autore, new Date());
            } else {
                riuscito = gestore.salva();
            }
            final boolean esito = riuscito;
            runOnUiThread(() -> {
                if (esito) {
                    Toast.makeText(this,
                            comeBozza ? R.string.scheda_bozza_salvata
                                    : inModifica ? R.string.scheda_versione_salvata : R.string.scheda_salvata,
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    bloccaModifiche(false);
                    mostraErrori(gestore.erroriValidazione());
                }
            });
        } catch (RuntimeException e) {
            Log.e(TAG, "Salvataggio della scheda non riuscito", e);
            runOnUiThread(() -> {
                bloccaModifiche(false);
                mostraMessaggio(getString(R.string.scheda_errore_salvataggio));
            });
        }
    }

    /** Evidenzia i campi sbagliati vicino all'input; gli errori generali vanno sopra i pulsanti. */
    private void mostraErrori(List<String> errori) {
        StringBuilder generale = new StringBuilder();
        boolean focoDato = false;
        for (String nome : errori) {
            TextInputLayout campo = trovaCampo(nome);
            if (campo != null) {
                campo.setError(getString(messaggioCampo(nome)));
                if (!focoDato && campo.getEditText() != null) {
                    campo.getEditText().requestFocus();
                    focoDato = true;
                }
            } else if ("disciplina".equals(nome)) {
                campoDisciplina.setError(getString(R.string.errore_disciplina));
            } else {
                aggiungiRiga(generale, getString(R.string.errore_dati_stop));
            }
        }
        if (generale.length() > 0) {
            mostraMessaggio(generale.toString());
        }
    }

    private static int messaggioCampo(String nome) {
        if (GestoreSchede.CAMPO_DIREZIONE.equals(nome)) {
            return R.string.errore_direzione;
        }
        if (GestoreSchede.CAMPO_INCLINAZIONE.equals(nome)) {
            return R.string.errore_inclinazione;
        }
        return R.string.errore_campo;
    }

    private static void aggiungiRiga(StringBuilder sb, String riga) {
        if (sb.indexOf(riga) < 0) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(riga);
        }
    }

    private void mostraMessaggio(String testo) {
        testoErrore.setText(testo);
        testoErrore.setVisibility(View.VISIBLE);
    }
}
