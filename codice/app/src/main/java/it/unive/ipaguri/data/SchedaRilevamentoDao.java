package it.unive.ipaguri.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface SchedaRilevamentoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void inserisci(SchedaRilevamentoEntity elemento);

    @Query("SELECT * FROM schede_rilevamento")
    List<SchedaRilevamentoEntity> tutti();

    @Query("SELECT * FROM schede_rilevamento WHERE id = :id")
    SchedaRilevamentoEntity trovaPerId(String id);
}
