package it.unive.ipaguri.uscite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import it.unive.ipaguri.comunicazione.ServerCentraleStub;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import it.unive.ipaguri.data.ElementoCodaSincronizzazioneDao;
import it.unive.ipaguri.data.GruppoDAO;
import it.unive.ipaguri.data.GruppoEntity;
import it.unive.ipaguri.data.GruppoStudenteEntity;
import it.unive.ipaguri.model.Gruppo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.Before;
import org.junit.Test;

// test di GestoreGruppi (RF-03; TC-08, TC-09, TC-10)
public class GestoreGruppiTest {

    // DAO finto, tiene i dati in memoria senza database
    static class GruppoDaoFinto implements GruppoDAO {
        Map<String, GruppoEntity> gruppi = new LinkedHashMap<>();
        Map<String, List<Integer>> membri = new HashMap<>();

        @Override public void inserisci(GruppoEntity g) { gruppi.put(g.id, g); }
        @Override public void aggiorna(GruppoEntity g) { gruppi.put(g.id, g); }
        @Override public void inserisciMembro(GruppoStudenteEntity m) {
            if (!membri.containsKey(m.idGruppo)) {
                membri.put(m.idGruppo, new ArrayList<Integer>());
            }
            membri.get(m.idGruppo).add(m.idStudente);
        }
        @Override public List<GruppoEntity> tutti() { return new ArrayList<>(gruppi.values()); }
        @Override public GruppoEntity trovaPerId(String id) { return gruppi.get(id); }
        @Override public List<Integer> idStudentiDelGruppo(String id) {
            List<Integer> lista = membri.get(id);
            return lista == null ? new ArrayList<Integer>() : lista;
        }
        @Override public void rimuoviMembri(String id) { membri.remove(id); }
        @Override public void elimina(String id) { gruppi.remove(id); membri.remove(id); }
    }

    static class CodaFinta implements ElementoCodaSincronizzazioneDao {
        List<ElementoCodaSincronizzazione> elementi = new ArrayList<>();
        @Override public void inserisci(ElementoCodaSincronizzazione e) { elementi.add(e); }
        @Override public List<ElementoCodaSincronizzazione> tutti() { return elementi; }
        @Override public void rimuovi(ElementoCodaSincronizzazione e) { elementi.remove(e); }
    }

    private GruppoDaoFinto dao;
    private CodaFinta coda;
    private GestoreGruppi gestore;

    @Before
    public void prepara() {
        dao = new GruppoDaoFinto();
        coda = new CodaFinta();
        gestore = new GestoreGruppi(dao, coda, new ServerCentraleStub());
    }

    @Test
    public void creaGruppoConStudenti() { // TC-08
        gestore.selezionaStudenti(Arrays.asList(1, 2, 3));
        Gruppo g = gestore.creaGruppo("Gruppo A", "botanica");
        assertNotNull(g);
        assertEquals(3, dao.idStudentiDelGruppo(g.getId()).size());
        assertEquals(1, gestore.apriGestioneGruppi().size());
    }

    @Test
    public void datiMancantiNonCreanoIlGruppo() { // TC-09
        assertNull(gestore.creaGruppo("", "botanica"));
        assertNull(gestore.creaGruppo("Gruppo A", null));
        assertTrue(dao.tutti().isEmpty());
    }

    @Test
    public void modificareIMembriNonCambiaIlGruppo() { // TC-10
        gestore.selezionaStudenti(Arrays.asList(1, 2));
        Gruppo g = gestore.creaGruppo("Gruppo A", "botanica");
        gestore.modificaMembri(g.getId(), Arrays.asList(2, 3, 4));
        assertEquals(3, dao.idStudentiDelGruppo(g.getId()).size());
        assertEquals("Gruppo A", dao.trovaPerId(g.getId()).nome);
    }

    @Test
    public void serverNonRaggiungibileMetteIlGruppoInCoda() {
        gestore.creaGruppo("Gruppo A", "botanica");
        assertFalse(gestore.isSalvatoSulServer());
        assertEquals(1, coda.elementi.size());
        assertEquals("gruppo", coda.elementi.get(0).tipo);
    }
}