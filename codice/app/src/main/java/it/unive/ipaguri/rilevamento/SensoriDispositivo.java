package it.unive.ipaguri.rilevamento;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import it.unive.ipaguri.model.Coordinate;

/**
 * Accesso ai sensori del dispositivo: GPS (RF-16, UC06), bussola/clinometro (RF-18) e media (RF-22, RF-23).
 * Se i permessi sono negati o il GPS e' spento, restituisce null lasciando possibile l'inserimento manuale (D2, R5).
 */
public class SensoriDispositivo {

    public interface AscoltatorePosizione {
        void suPosizioneRicevuta(Coordinate coordinate);
        void suErrore(String motivo);
    }

    private final Context contesto;
    private final LocationManager locationManager;
    private LocationListener listenerAttivo;

    public SensoriDispositivo() {
        this.contesto = null;
        this.locationManager = null;
    }

    public SensoriDispositivo(Context contesto) {
        this.contesto = contesto != null ? contesto.getApplicationContext() : null;
        this.locationManager = this.contesto != null
                ? (LocationManager) this.contesto.getSystemService(Context.LOCATION_SERVICE)
                : null;
    }

    public boolean haPermessoPosizione() {
        if (contesto == null) {
            return false;
        }
        return ContextCompat.checkSelfPermission(contesto, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED
                || ContextCompat.checkSelfPermission(contesto, Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
    }

    public boolean isGpsAttivo() {
        if (locationManager == null) {
            return false;
        }
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
                || locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }

    /**
     * Legge l'ultima posizione nota dal GPS (o dalla rete come ripiego).
     * Restituisce null se mancano i permessi, i provider sono spenti o non c'e' ancora una posizione.
     */
    @SuppressLint("MissingPermission")
    public Coordinate leggiPosizione() {
        if (locationManager == null || !haPermessoPosizione()) {
            return null;
        }
        Location migliore = null;
        if (locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            migliore = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
        }
        if (migliore == null && locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
            migliore = locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER);
        }
        if (migliore == null) {
            return null;
        }
        double lat = migliore.getLatitude();
        double lon = migliore.getLongitude();
        return Coordinate.sonoValide(lat, lon) ? new Coordinate(lat, lon) : null;
    }

    /** Richiede un singolo aggiornamento di posizione asincrono dal GPS. */
    @SuppressLint("MissingPermission")
    public void richiediAggiornamentoPosizione(AscoltatorePosizione ascoltatore) {
        if (ascoltatore == null) {
            return;
        }
        if (locationManager == null || !haPermessoPosizione()) {
            ascoltatore.suErrore("Permesso di posizione non concesso");
            return;
        }
        if (!isGpsAttivo()) {
            ascoltatore.suErrore("GPS disattivato sul dispositivo");
            return;
        }
        fermaAggiornamenti();

        String provider = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
                ? LocationManager.GPS_PROVIDER
                : LocationManager.NETWORK_PROVIDER;

        listenerAttivo = new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location location) {
                fermaAggiornamenti();
                double lat = location.getLatitude();
                double lon = location.getLongitude();
                if (Coordinate.sonoValide(lat, lon)) {
                    ascoltatore.suPosizioneRicevuta(new Coordinate(lat, lon));
                } else {
                    ascoltatore.suErrore("Coordinate GPS non valide");
                }
            }

            @Override
            public void onStatusChanged(String provider, int status, Bundle extras) {
            }

            @Override
            public void onProviderDisabled(@NonNull String provider) {
                fermaAggiornamenti();
                ascoltatore.suErrore("GPS disattivato");
            }
        };

        locationManager.requestLocationUpdates(provider, 0L, 0f, listenerAttivo, Looper.getMainLooper());
    }

    @SuppressLint("MissingPermission")
    public void fermaAggiornamenti() {
        if (locationManager != null && listenerAttivo != null) {
            locationManager.removeUpdates(listenerAttivo);
            listenerAttivo = null;
        }
    }

    public void attivaBussolaEClinometro() {
        // RF-18 / UC07 (gestito con GestoreMisure)
    }

    public void richiediMedia() {
        // RF-22, RF-23 / UC08 (delegato a RegistratoreAudio e ScattoFoto)
    }
}
