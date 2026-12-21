package it.unive.ipaguri.uscite;

import it.unive.ipaguri.comunicazione.ServerCentrale;
import it.unive.ipaguri.data.ElementoCodaSincronizzazione;
import it.unive.ipaguri.data.ElementoCodaSincronizzazioneDao;
import it.unive.ipaguri.data.GruppoDAO;
import it.unive.ipaguri.data.StopEntity;
import it.unive.ipaguri.data.StopGruppoEntity;
import it.unive.ipaguri.data.UscitaEntity;
import it.unive.ipaguri.data.UsciteDAO;
import it.unive.ipaguri.model.Coordinate;
import it.unive.ipaguri.model.ImpostazioniUscita;
import it.unive.ipaguri.model.Itinerario;
import it.unive.ipaguri.model.Stop;
import it.unive.ipaguri.model.Uscita;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Uscite (RF-05, RF-15, UC03).
 * l'uscita viene salvata sempre sul dispositivo, se il server non risponde resta non pubblicata
 * e finisce nella coda di sincronizzazione (RF-08, RF-10)
 * ssa Room che va chiamato da un thread in background, non dal thread principale
 */
public class GestoreUscite {

    private static final String TIPO_CODA = "uscita";
    private final UsciteDAO uscitaDao;
    private final GruppoDAO gruppoDao;
    private final ElementoCodaSincronizzazioneDao coda;
    private final ServerCentrale serverCentrale;

    // uscita su cui lavora il docente in quel momento
    private Uscita uscitaCorrente;

    public GestoreUscite(UsciteDAO uscitaDao, GruppoDAO gruppoDao,
                         ElementoCodaSincronizzazioneDao coda, ServerCentrale serverCentrale) {
        this.uscitaDao = uscitaDao;
        this.gruppoDao = gruppoDao;
        this.coda = coda;
        this.serverCentrale = serverCentrale;
    }

    // METODI DI APPOGGIO

    private boolean stopDellUscitaCorrente(String idStop) {
        for (Stop s : uscitaCorrente.getStop()) {
            if (idStop.equals(s.getId())) {
                return true;
            }
        }
        return false;
    }

    private void accoda(String idUscita) {
        ElementoCodaSincronizzazione elemento = new ElementoCodaSincronizzazione();
        elemento.tipo = TIPO_CODA;
        elemento.idRiferimento = idUscita;
        coda.inserisci(elemento);
    }

    private Uscita daEntita(UscitaEntity e) {
        Uscita uscita = new Uscita();
        uscita.setId(e.id);
        uscita.setData(new Date(e.data));
        uscita.setArea(e.area);
        uscita.setPubblicata(e.pubblicata);
        ImpostazioniUscita impostazioni = new ImpostazioniUscita();
        impostazioni.setMappaAttiva(e.mappaAttiva);
        impostazioni.setLimitazioniGPS(e.limitazioniGPS);
        uscita.setImpostazioni(impostazioni);
        Itinerario itinerario = new Itinerario();
        itinerario.setPercorso(decodificaPercorso(e.percorso));
        uscita.setItinerario(itinerario);
        List<Stop> stop = new ArrayList<>();
        for (StopEntity se : uscitaDao.stopDellUscita(e.id)) {
            Stop s = new Stop();
            s.setId(se.id);
            s.setPosizione(new Coordinate(se.latitudine, se.longitudine));
            s.setOrdine(se.ordine);
            stop.add(s);
        }
        uscita.setStop(stop);
        return uscita;
    }

    // trasforma il percorso in testo: "lat,lon;lat,lon"
    private static String codificaPercorso(List<Coordinate> percorso) {
        if (percorso == null || percorso.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Coordinate c : percorso) {
            if (sb.length() > 0) {
                sb.append(';');
            }
            sb.append(c.getLatitudine()).append(',').append(c.getLongitudine());
        }
        return sb.toString();
    }

    // fa il contrario di quello sopra
    private static List<Coordinate> decodificaPercorso(String testo) {
        List<Coordinate> percorso = new ArrayList<>();
        if (testo == null || testo.isEmpty()) {
            return percorso;
        }
        for (String punto : testo.split(";")) {
            String[] parti = punto.split(",");
            percorso.add(new Coordinate(Double.parseDouble(parti[0]), Double.parseDouble(parti[1])));
        }
        return percorso;
    }

    // METODI REAL

    // elenco uscite salvate per la schermata (RF-05)
    public List<Uscita> elencoUscite() {
        List<Uscita> risultato = new ArrayList<>();
        for (UscitaEntity e : uscitaDao.tutte()) {
            risultato.add(daEntita(e));
        }
        return risultato;
    }

    // crea una nuova uscita e restituisce null se data o area mancano
    public Uscita creaUscita(Date data, String area) {
        public Uscita creaUscita(Date data, String area) {
            if (data == null || area == null || area.trim().isEmpty()) {
                return null;
            }
            Uscita uscita = new Uscita();
            uscita.setId(UUID.randomUUID().toString());
            uscita.setData(data);
            uscita.setArea(area.trim());
            uscita.setPubblicata(false);
            ImpostazioniUscita impostazioni = new ImpostazioniUscita();
            impostazioni.setMappaAttiva(true);
            impostazioni.setLimitazioniGPS("");
            uscita.setImpostazioni(impostazioni);
            Itinerario itinerario = new Itinerario();
            itinerario.setPercorso(new ArrayList<Coordinate>());
            uscita.setItinerario(itinerario);
            uscita.setStop(new ArrayList<Stop>());
            uscitaCorrente = uscita;
            conservaSulDispositivo(uscita);
            return uscita;
        }
    }

    // riapre un'uscita già salvata per modificarla (UC03, passo 1a) e restituisce null se non esiste
    public void selezionaUscitaPubblicata(String idUscita) {
        UscitaEntity e = uscitaDao.trovaPerId(idUscita);
        if (e == null) {
            return null;
        }
        uscitaCorrente = daEntita(e);
        return uscitaCorrente;
    }

    // salva l'itinerario e gli stop dell'uscita corrente, gli stop hanno l'ordine della lista
    // se si rifanno gli stop vanno riassegnati ai gruppi
    public void tracciaItinerarioEStop(Itinerario itinerario, List<Stop> stop) {
        if (uscitaCorrente == null || stop == null) {
            return;
        }
        uscitaDao.eliminaStopDellUscita(uscitaCorrente.getId());
        List<Stop> salvati = new ArrayList<>();
        int ordine = 1;
        for (Stop s : stop) {
            if (s.getPosizione() == null) {
                continue; // uno stop senza posizione non si può salvare
            }
            if (s.getId() == null) {
                s.setId(UUID.randomUUID().toString());
            }
            s.setOrdine(ordine++);
            StopEntity e = new StopEntity();
            e.id = s.getId();
            e.idUscita = uscitaCorrente.getId();
            e.latitudine = s.getPosizione().getLatitudine();
            e.longitudine = s.getPosizione().getLongitudine();
            e.ordine = s.getOrdine();
            uscitaDao.inserisciStop(e);
            salvati.add(s);
        }
        uscitaCorrente.setStop(salvati);
        if (itinerario == null) {
            itinerario = new Itinerario();
            itinerario.setPercorso(new ArrayList<Coordinate>());
        }
        uscitaCorrente.setItinerario(itinerario);
        conservaSulDispositivo(uscitaCorrente);
    }

    // assegna uno stop ai gruppi indicati ignorando quelli sconosiuti
    public void assegnaStopAGruppi(Stop stop, List<String> idGruppi) {
        if (uscitaCorrente == null || stop == null || stop.getId() == null || idGruppi == null) {
            return;
        }
        if (!stopDellUscitaCorrente(stop.getId())) {
            return;
        }
        uscitaDao.rimuoviAssegnazioniStop(stop.getId());
        for (String idGruppo : idGruppi) {
            if (gruppoDao.trovaPerId(idGruppo) == null) {
                continue;
            }
            StopGruppoEntity a = new StopGruppoEntity();
            a.idStop = stop.getId();
            a.idGruppo = idGruppo;
            uscitaDao.assegnaStopAGruppo(a);
        }
    }

    // imposta mappa attiva/disattivata e limiti degli aiuti GPS (RF-15, TC-40, TC-41, TC-42)
    public void impostaRegoleGPS(boolean mappa, String limitazioni) {
        if (uscitaCorrente == null) {
            return;
        }
        ImpostazioniUscita impostazioni = new ImpostazioniUscita();
        impostazioni.setMappaAttiva(mappa);
        impostazioni.setLimitazioniGPS(limitazioni == null ? "" : limitazioni);
        uscitaCorrente.setImpostazioni(impostazioni);
        conservaSulDispositivo(uscitaCorrente);
    }

    // prova a pubblicare l'uscita sul server e restituisce true se è stata pubblicata
    // se il server non risponde l'uscita resta salvata sul telefono non pubblicata e va in coda (UC03, 8a)
    public boolean pubblicaUscita() {
        if (uscitaCorrente == null) {
            return false;
        }
        boolean pubblicata = serverCentrale.salvaUscita(uscitaCorrente);
        if (pubblicata) {
            serverCentrale.rendiDisponibileAiGruppi(uscitaCorrente.getId());
        } else {
            accoda(uscitaCorrente.getId());
        }
        uscitaCorrente.setPubblicata(pubblicata);
        conservaSulDispositivo(uscitaCorrente);
        return pubblicata;
    }

    // salva o aggiorna l'uscita nel database del telefono (RF-08)
    public void conservaSulDispositivo(Uscita datiUscita) {
        UscitaEntity e = new UscitaEntity();
        e.id = datiUscita.getId();
        e.data = datiUscita.getData() == null ? 0 : datiUscita.getData().getTime();
        e.area = datiUscita.getArea();
        e.pubblicata = datiUscita.isPubblicata();
        boolean mappaAttiva = true;
        String limitazioni = "";
        ImpostazioniUscita impostazioni = datiUscita.getImpostazioni();
        if (impostazioni != null) {
            if (impostazioni.getMappaAttiva() != null) {
                mappaAttiva = impostazioni.getMappaAttiva();
            }
            if (impostazioni.getLimitazioniGPS() != null) {
                limitazioni = impostazioni.getLimitazioniGPS();
            }
        }
        e.mappaAttiva = mappaAttiva;
        e.limitazioniGPS = limitazioni;
        Itinerario itinerario = datiUscita.getItinerario();
        e.percorso = codificaPercorso(itinerario == null ? null : itinerario.getPercorso());
        if (uscitaDao.trovaPerId(e.id) == null) {
            uscitaDao.inserisci(e);
        } else {
            uscitaDao.aggiorna(e);
        }
    }
}
