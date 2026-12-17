package it.unive.ipaguri.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface UscitaDao {
    // come per i gruppi inserisci() e aggiorna() senza REPLACE per non cancellare gli stop
    // per modificare si usa solo update
    @Insert
    void inserisci(UscitaEntity uscita);

    @Update
    void aggiorna(UscitaEntity uscita);

    @Query("SELECT * FROM uscite ORDER BY data")
    List<UscitaEntity> tutte();

    @Query("SELECT * FROM uscite WHERE id = :id")
    UscitaEntity trovaPerId(String id);

    @Query("DELETE FROM uscite WHERE id = :id")
    void elimina(String id);

    @Insert
    void inserisciStop(StopEntity stop);

    @Query("SELECT * FROM stop_uscita WHERE idUscita = :idUscita ORDER BY ordine")
    List<StopEntity> stopDellUscita(String idUscita);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void assegnaStopAGruppo(StopGruppoEntity assegnazione);

    @Query("SELECT idGruppo FROM stop_gruppi WHERE idStop = :idStop")
    List<String> gruppiDelloStop(String idStop);

    // query che selezioni gli stop di un'uscita che spettano a un gruppo (RF-05, TC-16)
    @Query("SELECT s.* FROM stop_uscita s JOIN stop_gruppi sg ON s.id = sg.idStop "
            + "WHERE s.idUscita = :idUscita AND sg.idGruppo = :idGruppo ORDER BY s.ordine")
    List<StopEntity> stopDelGruppoNellUscita(String idUscita, String idGruppo);
}