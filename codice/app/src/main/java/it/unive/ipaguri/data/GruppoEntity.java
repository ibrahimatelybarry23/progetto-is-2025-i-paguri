package it.unive.ipaguri.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// gruppo di lavoro salvato in locale (RF-03).
@Entity(tableName = "Gruppo")
public class GruppoEntity {
    @PrimaryKey
    @NonNull
    public String id = "";
    public String nome;
    public String disciplina;
}