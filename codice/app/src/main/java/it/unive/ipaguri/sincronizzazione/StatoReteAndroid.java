package it.unive.ipaguri.sincronizzazione;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

public class StatoReteAndroid implements Statorete {
    private final ConnectivityManager gestoreConnettivita;

    public StatoReteAndroid(Context context) {
        if (context == null)
            throw new IllegalArgumentException("il contesto non puo essere nullo");
        this.gestoreConnettivita = (ConnectivityManager)
                context.getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE);
    }

    @Override
    public boolean isOnline() {
        if (gestoreConnettivita == null) {
            return false;
        }
        Network rete = gestoreConnettivita.getActiveNetwork();
        if (rete == null) {
            return false;
        }
        NetworkCapabilities capacita = gestoreConnettivita.getNetworkCapabilities(rete);
        return capacita != null
                && capacita.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
                && capacita.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
    }
}
