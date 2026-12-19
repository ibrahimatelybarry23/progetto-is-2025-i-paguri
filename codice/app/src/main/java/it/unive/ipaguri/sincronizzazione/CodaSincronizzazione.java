package it.unive.ipaguri.sincronizzazione;

import it.unive.ipaguri.data.ElementoCodaSincronizzazioneDao;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import it.unive.ipaguri.model.*;
/**
 * Coda dei dati in attesa (RF-10). Attributi D5: elementi, dataUltimaSync.
 * Scheletro D6: nessuna logica. TODO: dipendenze del D5 (diagramma delle classi) da iniettare.
 */
public class CodaSincronizzazione {
    private final ElementoCodaSincronizzazioneDao dao;

    public CodaSincronizzazione(ElementoCodaSincronizzazioneDao dao){
        this.dao=dao;
    }

    public void accodaPerSincronizzazione(ElementoCodaSincronizzazione ultimo) {

        if(ultimo == null)
            throw new IllegalArgumentException("l'elemento da accodare non puo essere nullo");

        dao.inserisci(ultimo);

    }
}
