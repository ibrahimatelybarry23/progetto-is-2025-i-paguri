package it.unive.ipaguri.sincronizzazione;

import it.unive.ipaguri.comunicazione.ServerCentrale;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import it.unive.ipaguri.data.SchedaRilevamentoDao;
import it.unive.ipaguri.data.SchedaRilevamentoEntity;
import it.unive.ipaguri.model.StatoScheda;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class GestoreSincronizzazione {
    // Valore di ElementoCodaSincronizzazione.tipo per le schede di rilevamento.
    public static final String TIPO_SCHEDA = "scheda";

    private final ServerCentrale server;
    private final CodaSincronizzazione coda;
    private final Statorete rete;
    private final SchedaRilevamentoDao schedeDao;

    public GestoreSincronizzazione(ServerCentrale server, CodaSincronizzazione coda,
                                   Statorete rete, SchedaRilevamentoDao schedeDao) {
        if (server == null || coda == null || rete == null || schedeDao == null)
            throw new IllegalArgumentException("le dipendenze non possono essere nulle");
        this.server = server;
        this.coda = coda;
        this.rete = rete;
        this.schedeDao = schedeDao;
    }

    /**
     * UC12: prova a inviare tutta la coda. Da chiamare fuori dal main thread.
     * Restituisce true se non resta niente da inviare, false se non c'e' rete o l'invio e' fallito.
     */
    public synchronized boolean sincronizza() {
        if (!rilevaConnessione()) {
            return false;
        }
        List<ElementoCodaSincronizzazione> inAttesa = coda.elementiInAttesa();
        if (inAttesa.isEmpty()) {
            return true;
        }
        if (!inviaDatiInCoda(inAttesa)) {
            mantieniInCoda(inAttesa);
            return false;
        }
        // Prima si aggiornano gli stati e solo dopo si svuota la coda: se l'app si chiude nel mezzo,
        // al peggio un elemento viene reinviato, ma non se ne perde nessuno.
        aggiornaStatoDati(inAttesa);
        coda.rimuovi(inAttesa);
        aggiornaDataUltimaSync();
        return true;
    }

    /** C'e' rete? */
    public boolean rilevaConnessione() {
        return rete.isOnline();
    }

    // Invia gli elementi al server. True solo se il server ne conferma la ricezione.
    public boolean inviaDatiInCoda(List<ElementoCodaSincronizzazione> dati) {
        if (dati == null)
            throw new IllegalArgumentException("i dati da inviare non possono essere nulli");
        try {
            return server.registraDati(new ArrayList<>(dati));
        } catch (RuntimeException e) {
            // connessione caduta durante l'invio, quindi i dati restano in coda
            return false;
        }
    }

    public void mantieniInCoda(List<ElementoCodaSincronizzazione> dati) {
        // non c'è niente da cancellare, bisogna ritentare l'invio
    }

    // Le schede appena inviate passano da "In attesa di sincronizzazione" a "Sincronizzata"
    public void aggiornaStatoDati(List<ElementoCodaSincronizzazione> inviati) {
        if (inviati == null)
            throw new IllegalArgumentException("gli elementi inviati non possono essere nulli");
        for (ElementoCodaSincronizzazione elemento : inviati) {
            if (!TIPO_SCHEDA.equals(elemento.tipo)) {
                continue;
            }
            SchedaRilevamentoEntity scheda = schedeDao.trovaPerId(elemento.idRiferimento);
            if (scheda != null && scheda.stato != null
                    && scheda.stato.puoPassareA(StatoScheda.SINCRONIZZATA)) {
                scheda.stato = StatoScheda.SINCRONIZZATA;
                schedeDao.inserisci(scheda);
            }
        }
    }

    public void aggiornaDataUltimaSync() {
        coda.impostaDataUltimaSync(new Date());
    }
}
