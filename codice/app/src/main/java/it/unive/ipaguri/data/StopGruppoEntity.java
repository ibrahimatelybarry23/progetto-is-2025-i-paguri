package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

// uno stop può avere più gruppi e un gruppo più stop, vengono assegnati gli stop ai gruppi
@Entity(tableName = "stop_gruppi",
        primaryKeys = {"idStop", "idGruppo"},
        foreignKeys = {
                @ForeignKey(entity = StopEntity.class,
                        parentColumns = "id", childColumns = "idStop",
                        onDelete = ForeignKey.CASCADE),
                @ForeignKey(entity = GruppoEntity.class,
                        parentColumns = "id", childColumns = "idGruppo",
                        onDelete = ForeignKey.CASCADE)},
        indices = @Index("idGruppo"))
public class StopGruppoEntity {
    @NonNull
    public String idStop = "";
    @NonNull
    public String idGruppo = "";
}