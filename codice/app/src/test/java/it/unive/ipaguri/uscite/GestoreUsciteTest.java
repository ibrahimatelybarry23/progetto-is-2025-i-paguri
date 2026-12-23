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
import it.unive.ipaguri.data.StopEntity;
import it.unive.ipaguri.data.StopGruppoEntity;
import it.unive.ipaguri.data.UscitaEntity;
import it.unive.ipaguri.data.UsciteDAO;
import it.unive.ipaguri.model.Coordinate;
import it.unive.ipaguri.model.Itinerario;
import it.unive.ipaguri.model.Stop;
import it.unive.ipaguri.model.Uscita;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.Before;
import org.junit.Test;

// Test di GestoreUscite (RF-05, RF-15; TC-15, TC-16, TC-40, TC-41, TC-42)
public class GestoreUsciteTest {

    // DAO finto delle uscite: dati in memoria, senza database
    static class UsciteDaoFinto implements UsciteDAO {
        Map<String, UscitaEntity> uscite = new LinkedHashMap<>();
        List<StopEntity> stop = new ArrayList<>();
        List<StopGruppoEntity> assegnazioni = new ArrayList<>();

        @Override public void inserisci(UscitaEntity u) { uscite.put(u.id, u); }
        @Override public void aggiorna(UscitaEntity u) { uscite.put(u.id, u); }
        @Override public List<UscitaEntity> tutte() { return new ArrayList<>(uscite.values()); }
        @Override public UscitaEntity trovaPerId(String id) { return uscite.get(id); }
        @Override public void elimina(String id) { uscite.remove(id); eliminaStopDellUscita(id); }
        @Override public void inserisciStop(StopEntity s) { stop.add(s); }
        @Override public List<StopEntity> stopDellUscita(String idUscita) {
            List<StopEntity> r = new ArrayList<>();
            for (StopEntity s : stop) {
                if (s.idUscita.equals(idUscita)) { r.add(s); }
            }
            return r;
        }
        @Override public void assegnaStopAGruppo(StopGruppoEntity a) { assegnazioni.add(a); }
        @Override public List<String> gruppiDelloStop(String idStop) {
            List<String> r = new ArrayList<>();
            for (StopGruppoEntity a : assegnazioni) {
                if (a.idStop.equals(idStop)) { r.add(a.idGruppo); }
            }
            return r;
        }
        @Override public List<StopEntity> stopDelGruppoNellUscita(String idUscita, String idGruppo) {
            List<StopEntity> r = new ArrayList<>();
            for (StopEntity s : stopDellUscita(idUscita)) {
                if (gruppiDelloStop(s.id).contains(idGruppo)) { r.add(s); }
            }
            return r;
        }
        @Override public void eliminaStopDellUscita(String idUscita) {
            for (StopEntity s : stopDellUscita(idUscita)) {
                rimuoviAssegnazioniStop(s.id);
            }
            stop.removeAll(stopDellUscita(idUscita));
        }
        @Override public void rimuoviAssegnazioniStop(String idStop) {
            for (String g : gruppiDelloStop(idStop)) {
                for (int i = assegnazioni.size() - 1; i >= 0; i--) {
                    StopGruppoEntity a = assegnazioni.get(i);
                    if (a.idStop.equals(idStop) && a.idGruppo.equals(g)) { assegnazioni.remove(i); }
                }
            }
        }
    }

    // DAO finto dei gruppi: serve solo a sapere quali gruppi esistono
    static class GruppoDaoFinto implements GruppoDAO {
        Map<String, GruppoEntity> gruppi = new LinkedHashMap<>();
        @Override public void inserisci(GruppoEntity g) { gruppi.put(g.id, g); }
        @Override public void aggiorna(GruppoEntity g) { gruppi.put(g.id, g); }
        @Override public void inserisciMembro(GruppoStudenteEntity m) { }
        @Override public List<GruppoEntity> tutti() { return new ArrayList<>(gruppi.values()); }
        @Override public GruppoEntity trovaPerId(String id) { return gruppi.get(id); }
        @Override public List<Integer> idStudentiDelGruppo(String id) { return new ArrayList<Integer>(); }
        @Override public void rimuoviMembri(String id) { }
        @Override public void elimina(String id) { gruppi.remove(id); }
    }

    static class CodaFinta implements ElementoCodaSincronizzazioneDao {
        List<ElementoCodaSincronizzazione> elementi = new ArrayList<>();
        @Override public void inserisci(ElementoCodaSincronizzazione e) { elementi.add(e); }
        @Override public List<ElementoCodaSincronizzazione> tutti() { return elementi; }
        @Override public void rimuovi(ElementoCodaSincronizzazione e) {elementi.remove(e); }
    }

    private UsciteDaoFinto uscitaDao;
    private GruppoDaoFinto gruppoDao;
    private CodaFinta coda;
    private GestoreUscite gestore;

    @Before
    public void prepara() {
        uscitaDao = new UsciteDaoFinto();
        gruppoDao = new GruppoDaoFinto();
        coda = new CodaFinta();
        gestore = new GestoreUscite(uscitaDao, gruppoDao, coda, new ServerCentraleStub());
    }

    private Stop stop(double lat, double lon) {
        Stop s = new Stop();
        s.setPosizione(new Coordinate(lat, lon));
        return s;
    }

    private void aggiungiGruppo(String id) {
        GruppoEntity g = new GruppoEntity();
        g.id = id;
        g.nome = id;
        g.disciplina = "botanica";
        gruppoDao.inserisci(g);
    }

    @Test
    public void creaUscitaValida() { // TC-15
        Uscita u = gestore.creaUscita(new Date(), "Dolomiti");
        assertNotNull(u);
        assertFalse(u.isPubblicata());
        assertEquals("Dolomiti", uscitaDao.trovaPerId(u.getId()).area);
        assertEquals(1, gestore.elencoUscite().size());
    }

    @Test
    public void dataOAreaMancantiNonCreanoLUscita() {
        assertNull(gestore.creaUscita(null, "Dolomiti"));
        assertNull(gestore.creaUscita(new Date(), "  "));
        assertTrue(uscitaDao.tutte().isEmpty());
    }

    @Test
    public void ogniGruppoVedeSoloIPropriStop() { // TC-16
        aggiungiGruppo("g1");
        aggiungiGruppo("g2");
        Uscita u = gestore.creaUscita(new Date(), "Dolomiti");
        Stop s1 = stop(46.0, 11.0);
        Stop s2 = stop(46.1, 11.1);
        gestore.tracciaItinerarioEStop(new Itinerario(), Arrays.asList(s1, s2));
        gestore.assegnaStopAGruppi(s1, Arrays.asList("g1"));
        gestore.assegnaStopAGruppi(s2, Arrays.asList("g2", "gruppoCheNonEsiste"));
        assertEquals(1, uscitaDao.stopDelGruppoNellUscita(u.getId(), "g1").size());
        assertEquals(s1.getId(), uscitaDao.stopDelGruppoNellUscita(u.getId(), "g1").get(0).id);
        assertEquals(1, uscitaDao.gruppiDelloStop(s2.getId()).size()); // il gruppo sconosciuto è ignorato
    }

    @Test
    public void gliStopPrendonoLOrdineDellaLista() {
        gestore.creaUscita(new Date(), "Dolomiti");
        Stop s1 = stop(46.0, 11.0);
        Stop s2 = stop(46.1, 11.1);
        gestore.tracciaItinerarioEStop(new Itinerario(), Arrays.asList(s1, s2));
        assertEquals(1, s1.getOrdine());
        assertEquals(2, s2.getOrdine());
    }

    @Test
    public void impostazioniDellaMappaSiSalvano() { // TC-40, TC-41, TC-42
        Uscita u = gestore.creaUscita(new Date(), "Dolomiti");
        assertTrue(uscitaDao.trovaPerId(u.getId()).mappaAttiva);
        gestore.impostaRegoleGPS(false, "solo coordinate");
        assertFalse(uscitaDao.trovaPerId(u.getId()).mappaAttiva);
        assertEquals("solo coordinate", uscitaDao.trovaPerId(u.getId()).limitazioniGPS);
    }

    @Test
    public void serverNonRaggiungibileLasciaLUscitaNonPubblicata() { // UC03, 8a
        Uscita u = gestore.creaUscita(new Date(), "Dolomiti");
        assertFalse(gestore.pubblicaUscita());
        assertFalse(uscitaDao.trovaPerId(u.getId()).pubblicata);
        assertEquals(1, coda.elementi.size());
        assertEquals("uscita", coda.elementi.get(0).tipo);
    }

    @Test
    public void ripristinaItinerarioEStopDopoLaRiapertura() {
        Uscita u = gestore.creaUscita(new Date(), "Dolomiti");
        Itinerario it = new Itinerario();
        it.setPercorso(Arrays.asList(new Coordinate(46.0, 11.0), new Coordinate(46.1, 11.1), new Coordinate(46.2, 11.2)));
        gestore.tracciaItinerarioEStop(it, Arrays.asList(stop(46.0, 11.0), stop(46.2, 11.2)));
        Uscita riaperta = gestore.selezionaUscitaPubblicata(u.getId());
        assertEquals(3, riaperta.getItinerario().getPercorso().size());
        assertEquals(2, riaperta.getStop().size());
    }
}