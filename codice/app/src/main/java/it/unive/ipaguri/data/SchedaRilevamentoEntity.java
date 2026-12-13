package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import it.unive.ipaguri.model.StatoScheda;

/** Scheda salvata in locale (RF-08, RF-09, RF-10). */
@Entity(tableName = "schede_rilevamento")
public class SchedaRilevamentoEntity {
    /** Identificativo univoco generato sul client (RF-10), es. UUID. */
    @PrimaryKey
    @NonNull
    public String id = "";
    public String disciplina;
    public long dataOra;
    public StatoScheda stato;
    public String nomeSpecie;
}
