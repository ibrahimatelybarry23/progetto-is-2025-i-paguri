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

    @Query("SELECT * FROM punti_geografici ORDER BY data DESC")
    List<PuntoGeograficoEntity> tuttiOrdinati();

    @Query("SELECT * FROM punti_geografici WHERE id = :id LIMIT 1")
    PuntoGeograficoEntity trovaPerId(String id);

    @Query("DELETE FROM punti_geografici WHERE id = :id")
    void eliminaPerId(String id);

    @Query("SELECT COUNT(*) FROM punti_geografici")
    int conta();
}
