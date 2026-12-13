import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// gruppo di lavoro salvato in locale (RF-03).
@Entity(tableName = "gruppi")
public class GruppoEntity {
    @PrimaryKey
    @NonNull
    public String id = "";
    public String nome;
    public String disciplina;
}