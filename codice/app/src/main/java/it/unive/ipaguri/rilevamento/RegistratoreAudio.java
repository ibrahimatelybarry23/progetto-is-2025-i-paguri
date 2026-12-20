package it.unive.ipaguri.rilevamento;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Log;
import androidx.core.content.ContextCompat;
import it.unive.ipaguri.model.Coordinate;
import it.unive.ipaguri.model.NotaVocale;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.UUID;

/**
 * Registrazione e riproduzione offline delle note vocali (RF-22, UC08, TC-55..TC-57).
 */
public class RegistratoreAudio {
    private static final String TAG = "RegistratoreAudio";

    private final Context contesto;
    private MediaRecorder registratore;
    private MediaPlayer riproduttore;
    private File fileCorrente;
    private long inizioMs;
    private boolean inRegistrazione;

    public RegistratoreAudio(Context contesto) {
        this.contesto = contesto.getApplicationContext();
    }

    public boolean haPermessoMicrofono() {
        return ContextCompat.checkSelfPermission(contesto, Manifest.permission.RECORD_AUDIO)
                == PackageManager.PERMISSION_GRANTED;
    }

    public boolean isInRegistrazione() {
        return inRegistrazione;
    }

    /**
     * Avvia la registrazione su file locale in formato M4A.
     * Restituisce false se manca il permesso o l'hardware audio non e' disponibile (TC-57).
     */
    public boolean avviaRegistrazione() {
        if (inRegistrazione || !haPermessoMicrofono()) {
            return false;
        }
        File cartella = new File(contesto.getFilesDir(), "audio");
        if (!cartella.exists() && !cartella.mkdirs()) {
            Log.e(TAG, "Impossibile creare la cartella audio");
            return false;
        }
        fileCorrente = new File(cartella, "nota_" + UUID.randomUUID().toString() + ".m4a");

        registratore = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                ? new MediaRecorder(contesto)
                : new MediaRecorder();

        try {
            registratore.setAudioSource(MediaRecorder.AudioSource.MIC);
            registratore.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
            registratore.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
            registratore.setOutputFile(fileCorrente.getAbsolutePath());
            registratore.prepare();
            registratore.start();
            inizioMs = System.currentTimeMillis();
            inRegistrazione = true;
            return true;
        } catch (IOException | RuntimeException e) {
            Log.e(TAG, "Errore avvio registrazione audio", e);
            pulisciRegistratore();
            eliminaFileCorrente();
            return false;
        }
    }

    /**
     * Ferma la registrazione e restituisce la NotaVocale con coordinate, data e autore (TC-55).
     * Restituisce null se la registrazione non era attiva o e' fallita.
     */
    public NotaVocale fermaRegistrazione(Coordinate coordinate, String autore) {
        if (!inRegistrazione || registratore == null) {
            return null;
        }
        long durata = Math.max(0L, System.currentTimeMillis() - inizioMs);
        try {
            registratore.stop();
        } catch (RuntimeException e) {
            Log.e(TAG, "Errore arresto registrazione audio", e);
            pulisciRegistratore();
            eliminaFileCorrente();
            inRegistrazione = false;
            return null;
        }
        pulisciRegistratore();
        inRegistrazione = false;

        if (fileCorrente == null || !fileCorrente.exists() || fileCorrente.length() == 0) {
            return null;
        }
        NotaVocale nota = new NotaVocale(fileCorrente.getAbsolutePath());
        nota.setDurataMs(durata);
        Date adesso = new Date();
        nota.setData(adesso);
        nota.setOra(adesso);
        nota.setCoordinate(coordinate);
        nota.setAutore(autore);
        fileCorrente = null;
        return nota;
    }

    /** Riproduce offline una nota vocale gia' salvata (TC-56). */
    public boolean riproduci(String percorsoFile, Runnable alTermine) {
        if (percorsoFile == null || percorsoFile.trim().isEmpty()) {
            return false;
        }
        File f = new File(percorsoFile);
        if (!f.exists()) {
            return false;
        }
        fermaRiproduzione();
        riproduttore = new MediaPlayer();
        try {
            riproduttore.setDataSource(percorsoFile);
            riproduttore.prepare();
            riproduttore.setOnCompletionListener(mp -> {
                fermaRiproduzione();
                if (alTermine != null) {
                    alTermine.run();
                }
            });
            riproduttore.start();
            return true;
        } catch (IOException | RuntimeException e) {
            Log.e(TAG, "Errore riproduzione audio", e);
            fermaRiproduzione();
            return false;
        }
    }

    public void fermaRiproduzione() {
        if (riproduttore != null) {
            try {
                if (riproduttore.isPlaying()) {
                    riproduttore.stop();
                }
            } catch (IllegalStateException ignored) {
            }
            riproduttore.release();
            riproduttore = null;
        }
    }

    public void rilascia() {
        if (inRegistrazione) {
            pulisciRegistratore();
            eliminaFileCorrente();
            inRegistrazione = false;
        }
        fermaRiproduzione();
    }

    private void pulisciRegistratore() {
        if (registratore != null) {
            registratore.release();
            registratore = null;
        }
    }

    private void eliminaFileCorrente() {
        if (fileCorrente != null && fileCorrente.exists()) {
            //noinspection ResultOfMethodCallIgnored
            fileCorrente.delete();
        }
        fileCorrente = null;
    }
}
