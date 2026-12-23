package it.unive.ipaguri.sincronizzazione;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import it.unive.ipaguri.comunicazione.ServerCentraleStub;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import it.unive.ipaguri.data.SchedaRilevamentoDao;
import it.unive.ipaguri.data.SchedaRilevamentoEntity;
import it.unive.ipaguri.model.StatoScheda;
import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

/** RF-10 / UC12: TC-26 (invio riuscito) e TC-28 (rete o server che cadono, nessuna perdita ne' duplicato). */
public class GestoreSincronizzazioneTest {

    /** Rete finta: online o offline a scelta del test. */
    private static class ReteFinta implements Statorete {
        boolean online;
        ReteFinta(boolean online) { this.online = online; }
        @Override public boolean isOnline() { return online; }
    }

    /** DAO delle schede finto: tiene le schede in una lista. */
    private static class SchedaDaoFinto implements SchedaRilevamentoDao {
        final List<SchedaRilevamentoEntity> schede = new ArrayList<>();
        @Override public void inserisci(SchedaRilevamentoEntity e) {
            schede.removeIf(s -> s.id.equals(e.id));
            schede.add(e);
        }
        @Override public List<SchedaRilevamentoEntity> tutti() { return schede; }
        @Override public SchedaRilevamentoEntity trovaPerId(String id) {
            for (SchedaRilevamentoEntity s : schede) {
                if (s.id.equals(id)) return s;
            }
            return null;
        }
        @Override public List<SchedaRilevamentoEntity> perStato(StatoScheda stato) {
            List<SchedaRilevamentoEntity> out = new ArrayList<>();
            for (SchedaRilevamentoEntity s : schede) {
                if (s.stato == stato) out.add(s);
            }
            return out;
        }
    }

    private FakeDao daoCoda;
    private CodaSincronizzazione coda;
    private ServerCentraleStub server;
    private ReteFinta rete;
    private SchedaDaoFinto schedeDao;
    private GestoreSincronizzazione gestore;

    @Before
    public void prepara() {
        daoCoda = new FakeDao();
        coda = new CodaSincronizzazione(daoCoda);
        server = new ServerCentraleStub();
        rete = new ReteFinta(true);
        schedeDao = new SchedaDaoFinto();
        gestore = new GestoreSincronizzazione(server, coda, rete, schedeDao);
    }

    private ElementoCodaSincronizzazione elemento(long id, String tipo, String idRiferimento) {
        ElementoCodaSincronizzazione e = new ElementoCodaSincronizzazione();
        e.id = id;
        e.tipo = tipo;
        e.idRiferimento = idRiferimento;
        return e;
    }

    @Test(expected = IllegalArgumentException.class)
    public void costruttoreRifiutaDipendenzeNulle() {
        new GestoreSincronizzazione(null, coda, rete, schedeDao);
    }

    @Test
    public void rilevaConnessioneRiflettelaRete() {
        assertTrue(gestore.rilevaConnessione());
        rete.online = false;
        assertFalse(gestore.rilevaConnessione());
    }

    @Test
    public void senzaReteNonInviaNienteEMantieneLaCoda() {
        rete.online = false;
        server.impostaOnline(true);
        coda.accodaPerSincronizzazione(elemento(1, "uscita", "u1"));

        assertFalse(gestore.sincronizza());

        assertEquals(0, server.getRicevuti().size());
        assertEquals(1, coda.elementiInAttesa().size());
        assertNull(coda.getDataUltimaSync());
    }

    @Test
    public void conReteInviaTuttoESvuotaLaCoda_TC26() {
        server.impostaOnline(true);
        coda.accodaPerSincronizzazione(elemento(1, "uscita", "u1"));
        coda.accodaPerSincronizzazione(elemento(2, "gruppo", "g1"));

        assertTrue(gestore.sincronizza());

        assertEquals(2, server.getRicevuti().size());
        assertEquals(0, coda.elementiInAttesa().size());
        assertNotNull(coda.getDataUltimaSync());
    }

    @Test
    public void serverCheRifiutaLasciaLaCodaIntatta_TC28() {
        // server non raggiungibile (default dello stub), ma la rete del telefono c'e'
        coda.accodaPerSincronizzazione(elemento(1, "uscita", "u1"));

        assertFalse(gestore.sincronizza());

        assertEquals(1, coda.elementiInAttesa().size());
        assertNull(coda.getDataUltimaSync());
    }

    @Test
    public void dopoIlFallimentoIlRitentativoInviaUnaSolaVolta_TC28() {
        coda.accodaPerSincronizzazione(elemento(1, "uscita", "u1"));
        assertFalse(gestore.sincronizza());

        server.impostaOnline(true);
        assertTrue(gestore.sincronizza());
        assertTrue(gestore.sincronizza()); // coda vuota: non deve reinviare nulla

        assertEquals(1, server.getRicevuti().size());
        assertEquals(0, coda.elementiInAttesa().size());
    }

    @Test
    public void connessioneCheCadeDuranteLInvioNonPerdeDati_TC28() {
        ServerCentraleStub serverCheCade = new ServerCentraleStub() {
            @Override
            public boolean registraDati(List<ElementoCodaSincronizzazione> dati) {
                throw new RuntimeException("connessione interrotta");
            }
        };
        GestoreSincronizzazione g = new GestoreSincronizzazione(serverCheCade, coda, rete, schedeDao);
        coda.accodaPerSincronizzazione(elemento(1, "uscita", "u1"));

        assertFalse(g.sincronizza());

        assertEquals(1, coda.elementiInAttesa().size());
    }

    @Test
    public void codaVuotaERetePresenteNonFaNulla() {
        assertTrue(gestore.sincronizza());
        assertEquals(0, server.getRicevuti().size());
    }

    @Test
    public void schedaInviataDiventaSincronizzata() {
        SchedaRilevamentoEntity scheda = new SchedaRilevamentoEntity();
        scheda.id = "s1";
        scheda.stato = StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE;
        schedeDao.inserisci(scheda);
        server.impostaOnline(true);
        coda.accodaPerSincronizzazione(elemento(1, GestoreSincronizzazione.TIPO_SCHEDA, "s1"));

        assertTrue(gestore.sincronizza());

        assertEquals(StatoScheda.SINCRONIZZATA, schedeDao.trovaPerId("s1").stato);
    }

    @Test
    public void schedaNonInAttesaNonCambiaStato() {
        SchedaRilevamentoEntity scheda = new SchedaRilevamentoEntity();
        scheda.id = "s2";
        scheda.stato = StatoScheda.BOZZA;
        schedeDao.inserisci(scheda);
        server.impostaOnline(true);
        coda.accodaPerSincronizzazione(elemento(1, GestoreSincronizzazione.TIPO_SCHEDA, "s2"));

        assertTrue(gestore.sincronizza());

        assertEquals(StatoScheda.BOZZA, schedeDao.trovaPerId("s2").stato);
    }

    @Test
    public void schedaCheNonRisultaFallisceSenzaRompereLaSincronizzazione() {
        server.impostaOnline(true);
        coda.accodaPerSincronizzazione(elemento(1, GestoreSincronizzazione.TIPO_SCHEDA, "inesistente"));

        assertTrue(gestore.sincronizza());

        assertEquals(0, coda.elementiInAttesa().size());
    }
}
