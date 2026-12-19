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
    }//Secondo test: null viene rifiutato. Prepari DAO e coda come prima, chiami il metodo con null e dici al test che ti aspetti l'eccezione che hai scelto tu nella classe.

}

//3° test: accodare piu elementi