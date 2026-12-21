package it.unive.ipaguri.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface UscitaDAO {
    // come per i gruppi inserisci() e aggiorna() senza REPLACE per non cancellare gli stop
    // per modificare si usa solo update
    @Insert
    void inserisci(UscitaEntity uscita);

    @Update
    void aggiorna(UscitaEntity uscita);

    @Query("SELECT * FROM Uscita ORDER BY data")
    List<UscitaEntity> tutte();

    @Query("SELECT * FROM Uscita WHERE id = :id")
    UscitaEntity trovaPerId(String id);

    @Query("DELETE FROM Uscita WHERE id = :id")
    void elimina(String id);

    @Query("DELETE FROM Stop WHERE idUscita = :idUscita")
    void eliminaStopDellUscita(String idUscita);
    @Query("DELETE FROM StopGruppi WHERE idStop = :idStop")
    void rimuoviAssegnazioniStop(String idStop);

    @Insert
    void inserisciStop(StopEntity stop);

    @Query("SELECT * FROM Stop WHERE idUscita = :idUscita ORDER BY ordine")
    List<StopEntity> stopDellUscita(String idUscita);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void assegnaStopAGruppo(StopGruppoEntity assegnazione);

    @Query("SELECT idGruppo FROM StopGruppi WHERE idStop = :idStop")
    List<String> gruppiDelloStop(String idStop);

    // query che selezioni gli stop di un'uscita che spettano a un gruppo (RF-05, TC-16)
    @Query("SELECT s.* FROM Stop s JOIN StopGruppi sg ON s.id = sg.idStop "
            + "WHERE s.idUscita = :idUscita AND sg.idGruppo = :idGruppo ORDER BY s.ordine")
    List<StopEntity> stopDelGruppoNellUscita(String idUscita, String idGruppo);
}