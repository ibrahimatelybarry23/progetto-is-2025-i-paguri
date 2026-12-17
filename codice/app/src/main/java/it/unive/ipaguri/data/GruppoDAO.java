package it.unive.ipaguri.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface GruppoDao {
    // niente replace sul gruppo perchè sostituire una riga la cancellerebbe e con on delete cascade cancellerebbe anche i suoi membri
    @Insert
    void inserisci(GruppoEntity gruppo);

    @Update
    void aggiorna(GruppoEntity gruppo);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void inserisciMembro(GruppoStudenteEntity membro);

    @Query("SELECT * FROM gruppi")
    List<GruppoEntity> tutti();

    @Query("SELECT * FROM gruppi WHERE id = :id")
    GruppoEntity trovaPerId(String id);

    @Query("SELECT idStudente FROM gruppi_studenti WHERE idGruppo = :idGruppo")
    List<Integer> idStudentiDelGruppo(String idGruppo);

    @Query("DELETE FROM gruppi_studenti WHERE idGruppo = :idGruppo")
    void rimuoviMembri(String idGruppo);

    @Query("DELETE FROM gruppi WHERE id = :id")
    void elimina(String id);
}