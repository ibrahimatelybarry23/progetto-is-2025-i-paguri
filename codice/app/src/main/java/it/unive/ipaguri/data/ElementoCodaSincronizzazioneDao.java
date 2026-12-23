package it.unive.ipaguri.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface ElementoCodaSincronizzazioneDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void inserisci(ElementoCodaSincronizzazione elemento);

    @Query("SELECT * FROM coda_sincronizzazione")
    List<ElementoCodaSincronizzazione> tutti();

    @Delete
    void rimuovi(ElementoCodaSincronizzazione elemento);
}
