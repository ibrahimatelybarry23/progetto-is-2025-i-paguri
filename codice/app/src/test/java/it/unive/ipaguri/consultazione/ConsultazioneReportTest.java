package it.unive.ipaguri.consultazione;

import static org.junit.Assert.*;

import it.unive.ipaguri.auth.GestorePermessi;
import it.unive.ipaguri.comunicazione.ServerCentraleStub;
import it.unive.ipaguri.data.*;
import it.unive.ipaguri.model.*;
import it.unive.ipaguri.rilevamento.GestoreSchede;
import it.unive.ipaguri.sincronizzazione.CodaSincronizzazione;
import it.unive.ipaguri.uscite.GestoreMateriali;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;
import org.junit.Before;
import org.junit.Test;

// test di consultazione, report e autocompletamento (TC-64, TC-69, TC-70, TC-73, TC-74)
public class ConsultazioneReportTest {

    static class SchedeFinte implements SchedaRilevamentoDao {
        Map<String, SchedaRilevamentoEntity> righe = new LinkedHashMap<>();
        @Override public void inserisci(SchedaRilevamentoEntity e) { righe.put(e.id, e); }
        @Override public List<SchedaRilevamentoEntity> tutti() { return new ArrayList<>(righe.values()); }
        @Override public SchedaRilevamentoEntity trovaPerId(String id) { return righe.get(id); }
        @Override public List<SchedaRilevamentoEntity> perStato(StatoScheda stato) { return new ArrayList<>(); }
    }

    static class VersioniFinte implements VersioneSchedaDao {
        @Override public void inserisci(VersioneSchedaEntity v) { }
        @Override public List<VersioneSchedaEntity> perScheda(String id) { return new ArrayList<>(); }
    }

    static class CodaFinta implements ElementoCodaSincronizzazioneDao {
        List<ElementoCodaSincronizzazione> elementi = new ArrayList<>();
        @Override public void inserisci(ElementoCodaSincronizzazione e) { elementi.add(e); }
        @Override public List<ElementoCodaSincronizzazione> tutti() { return elementi; }
        @Override public void rimuovi(ElementoCodaSincronizzazione e) { elementi.remove(e); }
    }

    private SchedeFinte dao;
    private GestoreSchede schede;
    private CodaSincronizzazione coda;
    private File cartella;
    private File condiviso;
    private GestorePermessi permessi;

    @Before
    public void prepara() throws IOException {
        dao = new SchedeFinte();
        aggiungi("1", "botanica", "A", StatoScheda.SINCRONIZZATA);
        aggiungi("2", "geologia", "B", StatoScheda.IN_ATTESA_DI_SINCRONIZZAZIONE);
        aggiungi("3", "botanica", "A", StatoScheda.BOZZA);
        schede = new GestoreSchede(dao, new VersioniFinte());
        coda = new CodaSincronizzazione(new CodaFinta());
        cartella = Files.createTempDirectory("report").toFile();
        permessi = new GestorePermessi(Ruolo.STUDENTE, "1");
    }

    private void aggiungi(String id, String disciplina, String gruppo, StatoScheda stato) {
        SchedaRilevamentoEntity e = new SchedaRilevamentoEntity();
        e.id = id;
        e.disciplina = disciplina;
        e.gruppo = gruppo;
        e.stato = stato;
        e.nomeSpecie = "Quercus; ilex";
        dao.inserisci(e);
    }

    private GestoreReport report(GestorePermessi p) {
        return new GestoreReport(schede, p, coda, cartella, f -> condiviso = f);
    }

    @Test
    public void consultazioneLocaleSenzaBozze() {
        GestoreConsultazione g = new GestoreConsultazione(schede, new ServerCentraleStub(), permessi);
        assertEquals(2, g.caricaContenutiLocali(null).size());
        assertEquals(1, g.caricaContenutiLocali("botanica").size());
        assertEquals("B", g.leggiDettagli("2").getGruppo());
        assertNull(g.leggiDettagli("99"));
        assertTrue(g.richiediStorico("2025").isEmpty());
    }

    @Test
    public void reportFiltratoPerGruppoEDisciplina() { // TC-69 (senza foto)
        GestoreReport g = report(permessi);
        g.seleziona("A", "botanica");
        assertEquals(2, g.generaReport().getContenuti().size()); // intestazione + 1 scheda
    }

    @Test
    public void reportOfflineRiportaUltimaSync() { // TC-70
        Date data = new Date();
        coda.impostaDataUltimaSync(data);
        assertEquals(data, report(permessi).generaReport().getDataUltimaSync());
    }

    @Test
    public void esportaECondivideCsv() throws IOException { // TC-73 (CSV), TC-74
        GestoreReport g = report(permessi);
        File file = g.creaFile(g.generaReport(), "csv");
        String testo = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
        assertTrue(testo.contains("\"Quercus; ilex\""));
        g.salvaOCondividi(file);
        assertEquals(file, condiviso);
    }

    @Test(expected = SecurityException.class)
    public void senzaPermessoNonEsporta() { // TC-74
        GestorePermessi negato = new GestorePermessi(Ruolo.STUDENTE, "1") {
            @Override public boolean verificaPermessoEsportazione() { return false; }
        };
        GestoreReport g = report(negato);
        g.creaFile(g.generaReport(), "CSV");
    }

    @Test(expected = IllegalArgumentException.class)
    public void pdfNonSupportato() { // PDF non realizzato
        GestoreReport g = report(permessi);
        g.creaFile(g.generaReport(), "PDF");
    }

    @Test
    public void suggerimentiPerPrefisso() { // TC-64, TC-66
        Specie specie = new Specie();
        specie.setNomeScientifico("Quercus ilex");
        ListaTassonomica lista = new ListaTassonomica();
        lista.setSpecie(Arrays.asList(specie));
        GestoreMateriali g = new GestoreMateriali();
        g.selezionaListeEVariabili(Arrays.asList(lista), null);
        assertEquals(1, g.cercaNelleListeLocali("que").size());
        assertTrue(g.cercaNelleListeLocali("pinus").isEmpty());
    }
}