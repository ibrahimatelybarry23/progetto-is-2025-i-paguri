package it.unive.ipaguri.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface VersioneSchedaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void inserisci(VersioneSchedaEntity versione);

    /** Versioni di una scheda dalla più vecchia alla più recente. */
    @Query("SELECT * FROM versioni_scheda WHERE idScheda = :idScheda ORDER BY numero")
    List<VersioneSchedaEntity> perScheda(String idScheda);
}
