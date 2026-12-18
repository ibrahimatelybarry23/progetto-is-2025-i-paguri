package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;

// uno studente che fa parte di un gruppo (RF-03)
// se il gruppo viene eliminato spariscono anche i suoi membri
@Entity(tableName = "GruppoStudenti",
        primaryKeys = {"idGruppo", "idStudente"},
        foreignKeys = @ForeignKey(entity = GruppoEntity.class,
                parentColumns = "id", childColumns = "idGruppo",
                onDelete = ForeignKey.CASCADE))
public class GruppoStudenteEntity {
    @NonNull
    public String idGruppo = "";
    // come l'id dell'utente (int)
    public int idStudente;
}