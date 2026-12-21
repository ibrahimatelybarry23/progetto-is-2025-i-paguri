package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Uscita sul campo salvata in locale (RF-05, RF-15)
@Entity(tableName = "Uscita")
public class UscitaEntity {
    @PrimaryKey
    @NonNull
    public String id = "";
    // Data in millisecondi, come dataOra nelle schede
    public long data;
    public String area;
    public boolean pubblicata;
    // Impostazioni della mappa (RF-15)
    public boolean mappaAttiva;
    public String limitazioniGPS;
    public String percorso;
}