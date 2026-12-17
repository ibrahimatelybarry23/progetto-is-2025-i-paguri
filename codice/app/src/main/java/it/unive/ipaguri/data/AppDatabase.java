package it.unive.ipaguri.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

/** Database locale SQLite (Room), versione 1 (RF-08, RNF-07). */
@Database(entities = {SchedaRilevamentoEntity.class, PuntoGeograficoEntity.class,
        AvvisoSOSEntity.class, ElementoCodaSincronizzazione.class,
        GruppoEntity.class, GruppoStudenteEntity.class,
        UscitaEntity.class, StopEntity.class, StopGruppoEntity.class},
        version = 1, exportSchema = false)
@TypeConverters(Convertitori.class)
public abstract class AppDatabase extends RoomDatabase {
    public abstract SchedaRilevamentoDao schedaRilevamentoDao();
    public abstract PuntoGeograficoDao puntoGeograficoDao();
    public abstract AvvisoSOSDao avvisoSOSDao();
    public abstract ElementoCodaSincronizzazioneDao elementoCodaSincronizzazioneDao();

    public abstract GruppoDao gruppoDao();

    public abstract UscitaDao uscitaDao();

}
