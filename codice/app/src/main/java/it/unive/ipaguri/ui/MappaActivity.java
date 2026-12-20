package it.unive.ipaguri.ui;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import it.unive.ipaguri.R;
import it.unive.ipaguri.data.AppDatabase;
import it.unive.ipaguri.data.PuntoGeograficoDao;
import it.unive.ipaguri.data.PuntoGeograficoEntity;
import it.unive.ipaguri.model.Coordinate;
import it.unive.ipaguri.model.PuntoGeografico;
import it.unive.ipaguri.rilevamento.SensoriDispositivo;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

/**
 * Mappa offline con osmdroid e registrazione dei punti geografici (RF-14, RF-16, UC06).
 * Consente l'acquisizione tramite GPS o l'inserimento manuale come ripiego (TC-43..TC-46).
 */
public class MappaActivity extends AppCompatActivity {
    private static final String TAG = "MappaActivity";
    private static final GeoPoint CENTRO_PREDEFINITO = new GeoPoint(45.4371, 12.3326); // Venezia
    private static final double ZOOM_PREDEFINITO = 13.0;

    private final ExecutorService esecutore = Executors.newSingleThreadExecutor();
    private MapView mappa;
    private TextView testoStatoGps;
    private SensoriDispositivo sensori;
    private PuntoGeograficoDao puntoDao;
    private final List<Marker> markerPunti = new ArrayList<>();

    private final ActivityResultLauncher<String[]> richiestaPermessiPosizione =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), esiti -> {
                if (sensori.haPermessoPosizione()) {
                    acquisisciPuntoDaGps();
                } else {
                    testoStatoGps.setText(R.string.mappa_permesso_negato);
                    Toast.makeText(this, R.string.mappa_permesso_negato, Toast.LENGTH_LONG).show();
                    mostraDialogoPunto(null, true);
                }
            });

    public static Intent nuovoIntent(Context contesto) {
        return new Intent(contesto, MappaActivity.class);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Configuration.getInstance().load(
                getApplicationContext(),
                getSharedPreferences("osmdroid", MODE_PRIVATE));
        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_mappa);

        sensori = new SensoriDispositivo(this);
        puntoDao = AppDatabase.getInstance(this).puntoGeograficoDao();

        mappa = findViewById(R.id.mappa_osmdroid);
        testoStatoGps = findViewById(R.id.testo_stato_gps);
        MaterialSwitch switchOffline = findViewById(R.id.switch_offline);
        MaterialButton pulsanteGps = findViewById(R.id.pulsante_punto_gps);
        MaterialButton pulsanteManuale = findViewById(R.id.pulsante_punto_manuale);

        mappa.setTileSource(TileSourceFactory.MAPNIK);
        mappa.setMultiTouchControls(true);
        mappa.getController().setZoom(ZOOM_PREDEFINITO);
        mappa.getController().setCenter(CENTRO_PREDEFINITO);

        switchOffline.setOnCheckedChangeListener((buttonView, isChecked) -> {
            mappa.setUseDataConnection(!isChecked);
        });

        pulsanteGps.setOnClickListener(v -> avviaRegistrazioneGps());
        pulsanteManuale.setOnClickListener(v -> mostraDialogoPunto(null, true));

        caricaPuntiSalvati();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mappa != null) {
            mappa.onResume();
        }
    }

    @Override
    protected void onPause() {
        if (sensori != null) {
            sensori.fermaAggiornamenti();
        }
        if (mappa != null) {
            mappa.onPause();
        }
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (sensori != null) {
            sensori.fermaAggiornamenti();
        }
        esecutore.shutdown();
        super.onDestroy();
    }

    private void avviaRegistrazioneGps() {
        if (!sensori.haPermessoPosizione()) {
            richiestaPermessiPosizione.launch(new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
            });
            return;
        }
        acquisisciPuntoDaGps();
    }

    private void acquisisciPuntoDaGps() {
        if (!sensori.isGpsAttivo()) {
            testoStatoGps.setText(R.string.mappa_gps_non_disponibile);
            Toast.makeText(this, R.string.mappa_gps_non_disponibile, Toast.LENGTH_LONG).show();
            mostraDialogoPunto(null, true);
            return;
        }

        Coordinate ultima = sensori.leggiPosizione();
        if (ultima != null) {
            testoStatoGps.setText(R.string.mappa_gps_pronto);
            centraMappa(ultima);
            mostraDialogoPunto(ultima, false);
            return;
        }

        testoStatoGps.setText(R.string.mappa_gps_ricerca);
        sensori.richiediAggiornamentoPosizione(new SensoriDispositivo.AscoltatorePosizione() {
            @Override
            public void suPosizioneRicevuta(Coordinate coordinate) {
                testoStatoGps.setText(R.string.mappa_gps_pronto);
                centraMappa(coordinate);
                mostraDialogoPunto(coordinate, false);
            }

            @Override
            public void suErrore(String motivo) {
                testoStatoGps.setText(R.string.mappa_gps_non_disponibile);
                Toast.makeText(MappaActivity.this, motivo, Toast.LENGTH_LONG).show();
                mostraDialogoPunto(null, true);
            }
        });
    }

    private void mostraDialogoPunto(Coordinate coordinateIniziali, boolean modificaManuale) {
        View vista = LayoutInflater.from(this).inflate(R.layout.dialog_punto_geografico, null);
        TextInputLayout layoutLat = vista.findViewById(R.id.layout_latitudine);
        TextInputLayout layoutLon = vista.findViewById(R.id.layout_longitudine);
        TextInputEditText inputLat = vista.findViewById(R.id.input_latitudine);
        TextInputEditText inputLon = vista.findViewById(R.id.input_longitudine);
        TextInputEditText inputOsservazioni = vista.findViewById(R.id.input_osservazioni);

        if (coordinateIniziali != null) {
            inputLat.setText(String.format(Locale.US, "%.6f", coordinateIniziali.getLatitudine()));
            inputLon.setText(String.format(Locale.US, "%.6f", coordinateIniziali.getLongitudine()));
        }
        inputLat.setEnabled(modificaManuale);
        inputLon.setEnabled(modificaManuale);

        AlertDialog dialogo = new AlertDialog.Builder(this)
                .setTitle(R.string.mappa_nuovo_punto)
                .setView(vista)
                .setPositiveButton(R.string.mappa_salva_punto, null)
                .setNegativeButton(R.string.mappa_annulla, null)
                .create();

        dialogo.setOnShowListener(d -> dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            layoutLat.setError(null);
            layoutLon.setError(null);
            String latStr = inputLat.getText() != null ? inputLat.getText().toString() : "";
            String lonStr = inputLon.getText() != null ? inputLon.getText().toString() : "";
            String oss = inputOsservazioni.getText() != null ? inputOsservazioni.getText().toString().trim() : "";

            Coordinate coord;
            try {
                coord = Coordinate.parse(latStr, lonStr);
            } catch (IllegalArgumentException e) {
                layoutLat.setError(getString(R.string.punto_coordinate_non_valide));
                layoutLon.setError(getString(R.string.punto_coordinate_non_valide));
                return;
            }

            PuntoGeografico punto = new PuntoGeografico(null, coord, new Date(), oss);
            salvaPunto(punto);
            dialogo.dismiss();
        }));

        dialogo.show();
    }

    private void salvaPunto(PuntoGeografico punto) {
        esecutore.execute(() -> {
            try {
                puntoDao.inserisci(punto.toEntity());
                runOnUiThread(() -> {
                    aggiungiMarker(punto);
                    centraMappa(punto.getCoordinate());
                    mappa.invalidate();
                    Toast.makeText(this, R.string.mappa_punto_salvato, Toast.LENGTH_SHORT).show();
                });
            } catch (RuntimeException e) {
                Log.e(TAG, "Errore salvataggio punto geografico", e);
                runOnUiThread(() -> Toast.makeText(
                        this, R.string.mappa_errore_salvataggio, Toast.LENGTH_LONG).show());
            }
        });
    }

    private void caricaPuntiSalvati() {
        esecutore.execute(() -> {
            try {
                List<PuntoGeograficoEntity> entita = puntoDao.tuttiOrdinati();
                List<PuntoGeografico> punti = new ArrayList<>();
                for (PuntoGeograficoEntity e : entita) {
                    punti.add(PuntoGeografico.daEntity(e));
                }
                runOnUiThread(() -> {
                    for (Marker m : markerPunti) {
                        mappa.getOverlays().remove(m);
                    }
                    markerPunti.clear();
                    for (PuntoGeografico p : punti) {
                        aggiungiMarker(p);
                    }
                    if (!punti.isEmpty()) {
                        centraMappa(punti.get(0).getCoordinate());
                    }
                    mappa.invalidate();
                });
            } catch (RuntimeException e) {
                Log.e(TAG, "Errore caricamento punti geografici", e);
            }
        });
    }

    private void aggiungiMarker(PuntoGeografico punto) {
        Marker marker = new Marker(mappa);
        marker.setPosition(new GeoPoint(punto.getLatitudine(), punto.getLongitudine()));
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        String titolo = (punto.getOsservazioni() != null && !punto.getOsservazioni().isEmpty())
                ? punto.getOsservazioni()
                : punto.getCoordinate().toString();
        marker.setTitle(titolo);
        if (punto.getData() != null) {
            marker.setSnippet(DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
                    .format(punto.getData()));
        }
        mappa.getOverlays().add(marker);
        markerPunti.add(marker);
    }

    private void centraMappa(Coordinate coordinate) {
        if (mappa != null && coordinate != null && coordinate.isValida()) {
            mappa.getController().setCenter(
                    new GeoPoint(coordinate.getLatitudine(), coordinate.getLongitudine()));
        }
    }
}
