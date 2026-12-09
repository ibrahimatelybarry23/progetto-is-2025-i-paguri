package it.unive.ipaguri.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/** Elemento della coda di sincronizzazione (RF-10). */
@Entity(tableName = "coda_sincronizzazione")
public class ElementoCodaSincronizzazione {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String tipo;
    public String idRiferimento;
}
