package it.unive.ipaguri.sincronizzazione;

import it.unive.ipaguri.data.ElementoCodaSincronizzazioneDao;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;


public class CodaSincronizzazione {
    private final ElementoCodaSincronizzazioneDao dao;
    /** Data dell'ultima sincronizzazione riuscita, null se non e' mai avvenuta. Solo in memoria. */
    private Date dataUltimaSync;

    public CodaSincronizzazione(ElementoCodaSincronizzazioneDao dao){
        if (dao == null)
            throw new IllegalArgumentException("il DAO della coda non puo essere nullo");
        this.dao=dao;
    }

    /**
     * Mette un elemento in coda. Se in coda c'e' gia' un elemento con lo stesso tipo e lo stesso
     * idRiferimento non lo aggiunge di nuovo: all'invio il server riceve i dati correnti, quindi una
     * sola voce basta anche se l'oggetto e' stato salvato piu' volte offline.
     */
    public void accodaPerSincronizzazione(ElementoCodaSincronizzazione ultimo) {

        if(ultimo == null)
            throw new IllegalArgumentException("l'elemento da accodare non puo essere nullo");

        for (ElementoCodaSincronizzazione presente : dao.tutti()) {
            if (Objects.equals(presente.tipo, ultimo.tipo)
                    && Objects.equals(presente.idRiferimento, ultimo.idRiferimento)) {
                return;
            }
        }

        dao.inserisci(ultimo);

    }

    /** Elementi ancora da inviare, nell'ordine in cui sono stati accodati. */
    public List<ElementoCodaSincronizzazione> elementiInAttesa() {
        return new ArrayList<>(dao.tutti());
    }

    /** Toglie dalla coda gli elementi indicati. Va chiamato solo dopo la conferma del server. */
    public void rimuovi(List<ElementoCodaSincronizzazione> elementi) {
        if (elementi == null)
            throw new IllegalArgumentException("la lista degli elementi non puo essere nulla");
        for (ElementoCodaSincronizzazione e : elementi) {
            dao.rimuovi(e);
        }
    }

    /** Data dell'ultima sincronizzazione riuscita, oppure null se non e' mai avvenuta. */
    public Date getDataUltimaSync() {
        return dataUltimaSync;
    }

    public void impostaDataUltimaSync(Date data) {
        if (data == null)
            throw new IllegalArgumentException("la data non puo essere nulla");
        this.dataUltimaSync = data;
    }
}
