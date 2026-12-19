package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import it.unive.ipaguri.model.StatoScheda;

/** Scheda salvata in locale (RF-08, RF-09, RF-10, RF-12). */
@Entity(tableName = "schede_rilevamento")
public class SchedaRilevamentoEntity {
    /** Identificativo univoco generato sul client (RF-10), es. UUID. */
    @PrimaryKey
    @NonNull
    public String id = "";
    public String disciplina;
    /** Data del rilevamento, in millisecondi. */
    public long dataOra;
    /** Ora del rilevamento, in millisecondi. */
    public long ora;
    public StatoScheda stato;
    public String nomeSpecie;
    public String gruppo;
    public String stop;
    public String autore;
    /** Valori specifici della disciplina, come chiave=valore separati da &, con i valori codificati URL. */
    public String campi;
}
