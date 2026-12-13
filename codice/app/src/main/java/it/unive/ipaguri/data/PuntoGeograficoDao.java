package it.unive.ipaguri.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface PuntoGeograficoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void inserisci(PuntoGeograficoEntity elemento);

    @Query("SELECT * FROM punti_geografici")
    List<PuntoGeograficoEntity> tutti();
}
