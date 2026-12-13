package it.unive.ipaguri.data;

import androidx.room.TypeConverter;
import it.unive.ipaguri.model.StatoAvviso;
import it.unive.ipaguri.model.StatoScheda;

/** Convertitori Room per gli enum di stato. */
public class Convertitori {
    @TypeConverter public static String daStatoScheda(StatoScheda s) { return s == null ? null : s.name(); }
    @TypeConverter public static StatoScheda aStatoScheda(String v) { return v == null ? null : StatoScheda.valueOf(v); }
    @TypeConverter public static String daStatoAvviso(StatoAvviso s) { return s == null ? null : s.name(); }
    @TypeConverter public static StatoAvviso aStatoAvviso(String v) { return v == null ? null : StatoAvviso.valueOf(v); }
}
