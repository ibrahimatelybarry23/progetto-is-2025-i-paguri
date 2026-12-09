package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/** Punto geografico salvato in locale (RF-16). */
@Entity(tableName = "punti_geografici")
public class PuntoGeograficoEntity {
    @PrimaryKey
    @NonNull
    public String id = "";
    public double latitudine;
    public double longitudine;
    public long data;
    public String osservazioni;
}
