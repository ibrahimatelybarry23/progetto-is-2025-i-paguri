package it.unive.ipaguri.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface GruppoDAO {
    // niente replace sul gruppo perchè sostituire una riga la cancellerebbe e con on delete cascade cancellerebbe anche i suoi membri
    @Insert
    void inserisci(GruppoEntity gruppo);

    @Update
    void aggiorna(GruppoEntity gruppo);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void inserisciMembro(GruppoStudenteEntity membro);

    @Query("SELECT * FROM Gruppo")
    List<GruppoEntity> tutti();

    @Query("SELECT * FROM Gruppo WHERE id = :id")
    GruppoEntity trovaPerId(String id);

    @Query("SELECT idStudente FROM GruppoStudenti WHERE idGruppo = :idGruppo")
    List<Integer> idStudentiDelGruppo(String idGruppo);

    @Query("DELETE FROM GruppoStudenti WHERE idGruppo = :idGruppo")
    void rimuoviMembri(String idGruppo);

    @Query("DELETE FROM Gruppo WHERE id = :id")
    void elimina(String id);
}