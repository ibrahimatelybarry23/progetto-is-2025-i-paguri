package it.unive.ipaguri.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

/** Database locale SQLite (Room), versione 2: la scheda ha gruppo, stop, autore e campi (RF-08, RNF-07). */
@Database(entities = {SchedaRilevamentoEntity.class, PuntoGeograficoEntity.class,
        AvvisoSOSEntity.class, ElementoCodaSincronizzazione.class}, version = 2, exportSchema = false)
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
    public abstract PuntoGeograficoDao puntoGeograficoDao();
    public abstract AvvisoSOSDao avvisoSOSDao();
    public abstract ElementoCodaSincronizzazioneDao elementoCodaSincronizzazioneDao();
}
