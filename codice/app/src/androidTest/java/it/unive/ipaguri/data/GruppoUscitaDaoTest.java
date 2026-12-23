package it.unive.ipaguri.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import android.content.Context;
import androidx.room.Room;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

// test strumentato Room: gruppi, uscite e stop (RF-03, RF-05; TC-08, TC-10, TC-16)
@RunWith(AndroidJUnit4.class)
public class GruppoUscitaDaoTest {
    private AppDatabase db;

    @Before
    public void apri() {
        Context c = InstrumentationRegistry.getInstrumentation().getTargetContext();
        db = Room.inMemoryDatabaseBuilder(c, AppDatabase.class).allowMainThreadQueries().build();
    }

    @After
    public void chiudi() {
        db.close();
    }

    private GruppoEntity gruppo(String id, String nome) {
        GruppoEntity g = new GruppoEntity();
        g.id = id;
        g.nome = nome;
        g.disciplina = "botanica";
        return g;
    }

    private GruppoStudenteEntity membro(String idGruppo, int idStudente) {
        GruppoStudenteEntity m = new GruppoStudenteEntity();
        m.idGruppo = idGruppo;
        m.idStudente = idStudente;
        return m;
    }

    private UscitaEntity uscita(String id) {
        UscitaEntity u = new UscitaEntity();
        u.id = id;
        u.area = "Dolomiti";
        return u;
    }

    private StopEntity stop(String id, String idUscita, int ordine) {
        StopEntity s = new StopEntity();
        s.id = id;
        s.idUscita = idUscita;
        s.ordine = ordine;
        return s;
    }

    private StopGruppoEntity assegna(String idStop, String idGruppo) {
        StopGruppoEntity a = new StopGruppoEntity();
        a.idStop = idStop;
        a.idGruppo = idGruppo;
        return a;
    }

    @Test
    public void gruppoConMembriSiLegge() { // TC-08
        db.gruppoDao().inserisci(gruppo("g1", "Gruppo A"));
        db.gruppoDao().inserisciMembro(membro("g1", 1));
        db.gruppoDao().inserisciMembro(membro("g1", 2));
        db.gruppoDao().inserisciMembro(membro("g1", 3));
        assertEquals(3, db.gruppoDao().idStudentiDelGruppo("g1").size());
    }

    @Test
    public void modificareIlGruppoNonPerdeIMembri() { // TC-10
        GruppoEntity g = gruppo("g1", "Gruppo A");
        db.gruppoDao().inserisci(g);
        db.gruppoDao().inserisciMembro(membro("g1", 1));
        g.nome = "Gruppo B";
        db.gruppoDao().aggiorna(g);
        assertEquals("Gruppo B", db.gruppoDao().trovaPerId("g1").nome);
        assertEquals(1, db.gruppoDao().idStudentiDelGruppo("g1").size());
    }

    @Test
    public void eliminareUscitaEliminaGliStop() {
        db.uscitaDao().inserisci(uscita("u1"));
        db.uscitaDao().inserisciStop(stop("s1", "u1", 1));
        db.uscitaDao().elimina("u1");
        assertTrue(db.uscitaDao().stopDellUscita("u1").isEmpty());
    }

    @Test
    public void ilGruppoVedeSoloIPropriStop() { // TC-16
        db.gruppoDao().inserisci(gruppo("g1", "Gruppo A"));
        db.gruppoDao().inserisci(gruppo("g2", "Gruppo B"));
        db.uscitaDao().inserisci(uscita("u1"));
        db.uscitaDao().inserisciStop(stop("s1", "u1", 1));
        db.uscitaDao().inserisciStop(stop("s2", "u1", 2));
        db.uscitaDao().assegnaStopAGruppo(assegna("s1", "g1"));
        db.uscitaDao().assegnaStopAGruppo(assegna("s2", "g2"));
        List<StopEntity> stopDiG1 = db.uscitaDao().stopDelGruppoNellUscita("u1", "g1");
        assertEquals(1, stopDiG1.size());
        assertEquals("s1", stopDiG1.get(0).id);
    }
}