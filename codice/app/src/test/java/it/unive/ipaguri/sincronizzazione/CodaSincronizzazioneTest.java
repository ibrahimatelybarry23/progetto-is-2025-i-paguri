package it.unive.ipaguri.sincronizzazione;

import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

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
    public void accodaElemNullo(){}//Secondo test: null viene rifiutato. Prepari DAO e coda come prima, chiami il metodo con null e dici al test che ti aspetti l'eccezione che hai scelto tu nella classe.
}
