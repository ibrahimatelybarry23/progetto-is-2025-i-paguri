package it.unive.ipaguri.sincronizzazione;

import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

public class CodaSincronizzazioneTest {


    @Test
    public void accodaElementoCorrettamente(){
        FakeDao fake=new FakeDao();
        CodaSincronizzazione coda =new CodaSincronizzazione(fake);
        ElementoCodaSincronizzazione elem=new ElementoCodaSincronizzazione();
        elem.id=1;
        elem.tipo="foto";
        elem.idRiferimento="foto_001";
        coda.accodaPerSincronizzazione(elem);
        assertEquals(1, fake.tutti().size());
        assertSame(elem, fake.tutti().get(0));
    }

    @Test
    public void accodaElemNullo(){
        FakeDao fake1=new FakeDao();
        CodaSincronizzazione coda =new CodaSincronizzazione(fake1);
        assertThrows(IllegalArgumentException.class, ( )->{
            coda.accodaPerSincronizzazione(null);
        } );

        assertEquals(0, fake1.tutti().size());
    }
    @Test
    public void accodaPiuElem(){
        FakeDao fake2=new FakeDao();
        CodaSincronizzazione coda =new CodaSincronizzazione(fake2);
        ElementoCodaSincronizzazione elem1=new ElementoCodaSincronizzazione();
        elem1.id=1;
        elem1.tipo="foto";
        elem1.idRiferimento="foto_001";
        ElementoCodaSincronizzazione elem2=new ElementoCodaSincronizzazione();
        elem2.id=2;
        elem2.tipo="foto";
        elem2.idRiferimento="foto_002";
        coda.accodaPerSincronizzazione(elem1);
        coda.accodaPerSincronizzazione(elem2);
        assertEquals(2, fake2.tutti().size());
        assertSame(elem1, fake2.tutti().get(0));
        assertSame(elem2, fake2.tutti().get(1));
    }
}
