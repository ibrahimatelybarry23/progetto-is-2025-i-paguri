package it.unive.ipaguri.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;
import androidx.room.Room;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import it.unive.ipaguri.model.StatoScheda;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

/** Test strumentato Room: inserimento di una scheda (TC-22, TC-23; RF-08). */
@RunWith(AndroidJUnit4.class)
public class SchedaRilevamentoDaoTest {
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

    @Test
    public void inserisciSchedaEPoiLeggila() {
        SchedaRilevamentoEntity s = new SchedaRilevamentoEntity();
        s.id = "scheda-1";
        s.disciplina = "botanica";
        s.stato = StatoScheda.BOZZA;
        db.schedaRilevamentoDao().inserisci(s);
        SchedaRilevamentoEntity letta = db.schedaRilevamentoDao().trovaPerId("scheda-1");
        assertNotNull(letta);
        assertEquals(StatoScheda.BOZZA, letta.stato);
    }
}
