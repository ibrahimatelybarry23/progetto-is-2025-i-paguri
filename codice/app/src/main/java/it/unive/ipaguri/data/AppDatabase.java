package it.unive.ipaguri.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

/**
 * Database locale SQLite (Room), versione 3 (RF-08, RF-12, RNF-07): la scheda ha gruppo, stop, autore e campi,
 * e sono registrate le tabelle di gruppi, uscite e stop.
 */
@Database(entities = {SchedaRilevamentoEntity.class, PuntoGeograficoEntity.class,
        AvvisoSOSEntity.class, ElementoCodaSincronizzazione.class,
        GruppoEntity.class, GruppoStudenteEntity.class,
        UscitaEntity.class, StopEntity.class, StopGruppoEntity.class,
        VersioneSchedaEntity.class},
        version = 4, exportSchema = false)
@TypeConverters(Convertitori.class)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase istanza;

    /** Unica istanza del database locale. Le query vanno fatte fuori dal thread principale. */
    public static AppDatabase getInstance(Context contesto) {
        if (istanza == null) {
            synchronized (AppDatabase.class) {
                if (istanza == null) {
                    // DA VERIFICARE: la ricostruzione del database va bene solo in sviluppo;
                    // per la consegna servono le migrazioni (RNF-07: nessuna perdita di dati)
                    istanza = Room.databaseBuilder(contesto.getApplicationContext(),
                                    AppDatabase.class, "ipaguri.db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return istanza;
    }

    public abstract SchedaRilevamentoDao schedaRilevamentoDao();
    public abstract VersioneSchedaDao versioneSchedaDao();
    public abstract PuntoGeograficoDao puntoGeograficoDao();
    public abstract AvvisoSOSDao avvisoSOSDao();
    public abstract ElementoCodaSincronizzazioneDao elementoCodaSincronizzazioneDao();

    public abstract GruppoDAO gruppoDao();

    public abstract UsciteDAO uscitaDao();

}
