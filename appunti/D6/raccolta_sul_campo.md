# Stato avanzamento D6 — Persona 4 (Raccolta sul campo)

Riepilogo delle classi implementate e verificate per la raccolta dati sul campo (`RF-14`, `RF-16`, `RF-21`, `RF-22`, `RF-23`, `RF-24`; `UC06`, `UC08`).

## Modelli e persistenza (`model/`, `data/`)
- `Coordinate`: validazione dell'intervallo geografico (`[-90, 90]` latitudine, `[-180, 180]` longitudine), esclusione di `NaN`/`Infinity` e parsing tollerante al separatore decimale (`.` e `,`).
- `PuntoGeografico` e `PuntoGeograficoDao`: generazione automatica dell'UUID sul client, conversione `toEntity()` / `daEntity()`, query Room per ordinamento cronologico, ricerca per id, eliminazione e conteggio.
- `NotaTestuale`, `NotaVocale`, `Foto`, `Annotazione`: controlli di validità (rifiuto di note testuali vuote o di soli spazi), durata audio in millisecondi e gestione sicura della lista annotazioni.

## Sensori e acquisizione media (`rilevamento/`)
- `SensoriDispositivo`: lettura posizione da `LocationManager` (`GPS_PROVIDER` con ripiego su `NETWORK_PROVIDER`), controllo permessi a runtime e stato GPS, aggiornamento asincrono con `AscoltatorePosizione` e ritorno `null` in assenza di permessi/segnale per consentire l'inserimento manuale.
- `RegistratoreAudio`: registrazione locale in formato `.m4a` (`MediaRecorder`) nella directory privata dell'app e riproduzione offline (`MediaPlayer`).
- `ScattoFoto`: preparazione del file `.jpg` tramite `FileProvider` (`res/xml/file_paths.xml`), associazione di coordinate, data e autore alla conferma, eliminazione del file temporaneo se lo scatto viene scartato.

## Interfaccia mappa (`ui/MappaActivity`)
- Mappa OpenStreetMap tramite `osmdroid` con switch **Solo offline** (`setUseDataConnection(false)`).
- Caricamento asincrono dei punti salvati su Room come marker sulla mappa.
- Registrazione di nuovi punti da GPS (con richiesta permessi) oppure tramite inserimento manuale di ripiego (`dialog_punto_geografico.xml`).

## Test unitari (`app/src/test/.../model/`)
- `CoordinateTest` (6 test): valori limite e parsing (`TC-45`).
- `PuntoGeograficoTest` (4 test): generazione id/data e roundtrip con `PuntoGeograficoEntity` (`TC-43`, `TC-44`).
- `ContenutoRaccoltaTest` (4 test): validazione note testuali, vocali, foto e annotazioni (`TC-54`).
