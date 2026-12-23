package it.unive.ipaguri.consultazione;

import it.unive.ipaguri.auth.GestorePermessi;
import it.unive.ipaguri.model.*;
import it.unive.ipaguri.rilevamento.GestoreSchede;
import it.unive.ipaguri.sincronizzazione.CodaSincronizzazione;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Report (RF-29, RF-30, UC13).
 * Usa i dati locali: chiamare fuori dal thread principale.
 */
public class GestoreReport {

    /** Condivisione del file con le app del dispositivo (RF-30). */
    public interface Condivisore {
        void condividi(File file);
    }

    private final GestoreSchede schede;
    private final GestorePermessi permessi;
    private final CodaSincronizzazione coda;
    private final File cartella;
    private final Condivisore condivisore;

    private String gruppo;
    private String disciplina;
    private Report ultimoReport;

    public GestoreReport(GestoreSchede schede, GestorePermessi permessi, CodaSincronizzazione coda,
                         File cartella, Condivisore condivisore) {
        this.schede = schede;
        this.permessi = permessi;
        this.coda = coda;
        this.cartella = cartella;
        this.condivisore = condivisore;
    }


    public void seleziona(String gruppo, String disciplina) {
        this.gruppo = gruppo;
        this.disciplina = disciplina;
    }

    /** RF-29: la prima riga e' l'intestazione, poi una riga per scheda. Le bozze sono escluse. */
    public Report generaReport() {
        List<String> righe = new ArrayList<>();
        righe.add("id;data;disciplina;gruppo;stop;autore;specie;dati");
        SimpleDateFormat formatoData = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.ITALY);

        for (SchedaRilevamento s : schede.cercaFiltraOrdinaElenco("", disciplina)) {
            if (s.getStato() == StatoScheda.BOZZA) {
                continue;
            }
            if (gruppo != null && !gruppo.equals(s.getGruppo())) {
                continue;
            }
            StringBuilder dati = new StringBuilder();
            for (Map.Entry<String, String> campo : s.getCampi().entrySet()) {
                if (dati.length() > 0) {
                    dati.append(", ");
                }
                dati.append(campo.getKey()).append('=').append(campo.getValue());
            }
            String data = s.getData() == null ? "" : formatoData.format(s.getData());
            righe.add(String.join(";",
                    csv(s.getId()), csv(data), csv(s.getDisciplina()), csv(s.getGruppo()),
                    csv(s.getStop()), csv(s.getAutore()), csv(s.getNomeSpecie()),
                    csv(dati.toString())));
        }

        Report report = new Report();
        report.setContenuti(righe);
        report.setDataUltimaSync(coda.getDataUltimaSync());
        ultimoReport = report;
        return report;
    }

    /** Aggiunge un testo di sintesi all'ultimo report generato. */
    public void integraNelReport(String testo) {
        if (ultimoReport == null) {
            throw new IllegalStateException("Nessun report generato");
        }
        ultimoReport.setSintesi(testo);
    }

    /** RF-30: per ora solo CSV. */
    public File creaFile(Report report, String formato) {
        if (!permessi.verificaPermessoEsportazione()) {
            throw new SecurityException("Esportazione non consentita");
        }
        if (report == null || report.getContenuti() == null) {
            throw new IllegalArgumentException("Report non valido");
        }
        if (!"CSV".equalsIgnoreCase(formato)) {
            throw new IllegalArgumentException("Formato non supportato: " + formato);
        }
        if (!cartella.isDirectory() && !cartella.mkdirs()) {
            throw new IllegalStateException("Impossibile creare la cartella dei report");
        }
        File file = new File(cartella, "report_" + System.currentTimeMillis() + ".csv");
        try (Writer out = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
            out.write('\uFEFF'); // fa leggere bene gli accenti a Excel
            for (String riga : report.getContenuti()) {
                out.write(riga + "\r\n");
            }
            if (report.getSintesi() != null) {
                out.write(csv("Sintesi") + ";" + csv(report.getSintesi()) + "\r\n");
            }
            if (report.getDataUltimaSync() != null) {
                SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.ITALY);
                out.write("Ultima sincronizzazione;" + f.format(report.getDataUltimaSync()) + "\r\n");
            } else {
                out.write("Ultima sincronizzazione;mai\r\n");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Scrittura del report fallita", e);
        }
        report.setFormato("CSV");
        return file;
    }

    public void salvaOCondividi(File file) {
        if (file == null || !file.isFile()) {
            throw new IllegalArgumentException("File non valido");
        }
        condivisore.condividi(file);
    }

    private static String csv(String valore) {
        if (valore == null) {
            return "";
        }
        if (valore.contains(";") || valore.contains("\"")
                || valore.contains("\n") || valore.contains("\r")) {
            return "\"" + valore.replace("\"", "\"\"") + "\"";
        }
        return valore;
    }
}