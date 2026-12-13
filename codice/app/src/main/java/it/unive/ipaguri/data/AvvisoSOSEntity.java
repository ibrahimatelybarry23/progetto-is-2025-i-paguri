package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import it.unive.ipaguri.model.StatoAvviso;

/** Avviso SOS salvato in locale (RF-28). */
@Entity(tableName = "avvisi_sos")
public class AvvisoSOSEntity {
    @PrimaryKey
    @NonNull
    public String id = "";
    public double latitudine;
    public double longitudine;
    public long dataOra;
    public StatoAvviso stato;
}
