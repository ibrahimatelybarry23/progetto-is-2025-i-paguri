package it.unive.ipaguri.sincronizzazione;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import java.util.Date;
import java.util.Collections;
import org.junit.Before;
import org.junit.Test;

/** Lettura, rimozione, duplicati e data dell'ultima sincronizzazione della coda. */
public class CodaSincronizzazioneGestioneTest {
    private FakeDao dao;
    private CodaSincronizzazione coda;

    @Before
    public void prepara() {
        dao = new FakeDao();
        coda = new CodaSincronizzazione(dao);
    }

    private ElementoCodaSincronizzazione elemento(String tipo, String idRiferimento) {
        ElementoCodaSincronizzazione e = new ElementoCodaSincronizzazione();
        e.tipo = tipo;
        e.idRiferimento = idRiferimento;
        return e;
    }

    @Test
    public void elementiInAttesaMantieneLOrdineDiInserimento() {
        ElementoCodaSincronizzazione primo = elemento("uscita", "u1");
        ElementoCodaSincronizzazione secondo = elemento("gruppo", "g1");
        coda.accodaPerSincronizzazione(primo);
        coda.accodaPerSincronizzazione(secondo);

        assertEquals(2, coda.elementiInAttesa().size());
        assertSame(primo, coda.elementiInAttesa().get(0));
        assertSame(secondo, coda.elementiInAttesa().get(1));
    }

    @Test
    public void stessoTipoEStessoRiferimentoNonVieneAccodatoDueVolte() {
        coda.accodaPerSincronizzazione(elemento("scheda", "s1"));
        coda.accodaPerSincronizzazione(elemento("scheda", "s1"));

        assertEquals(1, coda.elementiInAttesa().size());
    }

    @Test
    public void stessoRiferimentoMaTipoDiversoSiAccodano() {
        coda.accodaPerSincronizzazione(elemento("scheda", "x1"));
        coda.accodaPerSincronizzazione(elemento("foto", "x1"));

        assertEquals(2, coda.elementiInAttesa().size());
    }

    @Test
    public void rimuoviToglieSoloGliElementiIndicati() {
        ElementoCodaSincronizzazione primo = elemento("uscita", "u1");
        ElementoCodaSincronizzazione secondo = elemento("gruppo", "g1");
        coda.accodaPerSincronizzazione(primo);
        coda.accodaPerSincronizzazione(secondo);

        coda.rimuovi(Collections.singletonList(primo));

        assertEquals(1, coda.elementiInAttesa().size());
        assertSame(secondo, coda.elementiInAttesa().get(0));
    }

    @Test
    public void rimuoviListaNullaLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> coda.rimuovi(null));
    }

    @Test
    public void laDataDellUltimaSyncPartedaNullEPoiSiImposta() {
        assertNull(coda.getDataUltimaSync());
        Date adesso = new Date();
        coda.impostaDataUltimaSync(adesso);
        assertSame(adesso, coda.getDataUltimaSync());
    }

    @Test
    public void dataNullaLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> coda.impostaDataUltimaSync(null));
    }

    @Test
    public void costruttoreRifiutaDaoNullo() {
        assertThrows(IllegalArgumentException.class, () -> new CodaSincronizzazione(null));
    }
}
