package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

// stop di un'uscita (RF-05) se l'uscita viene eliminata, spariscono anche i suoi stop
@Entity(tableName = "Stop",
        foreignKeys = @ForeignKey(entity = UscitaEntity.class,
                parentColumns = "id", childColumns = "idUscita",
                onDelete = ForeignKey.CASCADE),
        indices = @Index("idUscita"))
public class StopEntity {
    @PrimaryKey
    @NonNull
    public String id = "";
    @NonNull
    public String idUscita = ""; // chiave esterna per le entità Uscita-Stop
    public double latitudine; // sono per le coordinate (non so come fare il tipo di dato in coordinata senno)
    public double longitudine; // idem qua sotto, serve per posizione
    public int ordine;
}