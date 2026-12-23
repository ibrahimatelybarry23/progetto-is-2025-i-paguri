package it.unive.ipaguri.sincronizzazione;

import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import it.unive.ipaguri.data.ElementoCodaSincronizzazioneDao;
import java.util.ArrayList;
import java.util.List;

public class FakeDao implements ElementoCodaSincronizzazioneDao {
    private final List<ElementoCodaSincronizzazione> elementi = new ArrayList<>();

    @Override
    public void inserisci(ElementoCodaSincronizzazione elemento) {
        elementi.add(elemento);
    }

    @Override
    public List<ElementoCodaSincronizzazione> tutti() {
        return elementi;
    }

    @Override
    public void rimuovi(ElementoCodaSincronizzazione e){
        elementi.remove(e);
    }
}