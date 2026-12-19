package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;

/** Una versione di una scheda sincronizzata, con chi l'ha scritta e quando (RF-12, UC10). */
@Entity(tableName = "versioni_scheda", primaryKeys = {"idScheda", "numero"})
public class VersioneSchedaEntity {
    @NonNull
    public String idScheda = "";
    public int numero;
    public String autore;
    /** Data di scrittura della versione, in millisecondi. */
    public long data;
    /** Valori dei campi della disciplina, come chiave=valore separati da &, con i valori codificati URL. */
    public String dati;
}
