package it.unive.ipaguri.rilevamento;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import it.unive.ipaguri.model.Coordinate;
import it.unive.ipaguri.model.Foto;
import java.io.File;
import java.util.Date;
import java.util.UUID;

/**
 * Gestione dello scatto fotografico con salvataggio locale e metadati (RF-23, UC08, TC-58..TC-60).
 */
public class ScattoFoto {
    private static final String TAG = "ScattoFoto";

    private final Context contesto;
    private File fileTemporaneo;

    public ScattoFoto(Context contesto) {
        this.contesto = contesto.getApplicationContext();
    }

    public boolean haPermessoFotocamera() {
        return ContextCompat.checkSelfPermission(contesto, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED;
    }

    /**
     * Prepara il file locale per lo scatto e restituisce l'Uri tramite FileProvider.
     * Restituisce null se manca il permesso della fotocamera (TC-60).
     */
    public Uri preparaFileFoto() {
        if (!haPermessoFotocamera()) {
            return null;
        }
        File cartella = new File(contesto.getFilesDir(), "foto");
        if (!cartella.exists() && !cartella.mkdirs()) {
            Log.e(TAG, "Impossibile creare la cartella foto");
            return null;
        }
        fileTemporaneo = new File(cartella, "foto_" + UUID.randomUUID().toString() + ".jpg");
        String authority = contesto.getPackageName() + ".fileprovider";
        return FileProvider.getUriForFile(contesto, authority, fileTemporaneo);
    }

    /**
     * Conferma lo scatto e restituisce l'oggetto Foto con coordinate, data e autore (TC-58).
     */
    public Foto confermaScatto(Coordinate coordinate, String autore) {
        if (fileTemporaneo == null || !fileTemporaneo.exists() || fileTemporaneo.length() == 0) {
            return null;
        }
        Foto foto = new Foto(fileTemporaneo.getAbsolutePath());
        Date adesso = new Date();
        foto.setData(adesso);
        foto.setOra(adesso);
        foto.setCoordinate(coordinate);
        foto.setAutore(autore);
        fileTemporaneo = null;
        return foto;
    }

    /** Scarta lo scatto annullato o rifiutato in anteprima eliminando il file temporaneo (TC-59). */
    public void scartaScatto() {
        if (fileTemporaneo != null && fileTemporaneo.exists()) {
            //noinspection ResultOfMethodCallIgnored
            fileTemporaneo.delete();
        }
        fileTemporaneo = null;
    }

    public String getPercorsoTemporaneo() {
        return fileTemporaneo != null ? fileTemporaneo.getAbsolutePath() : null;
    }
}
