# Contesto verificato per la relazione D6

## 1. Dati amministrativi e formato
- Progetto: App Laboratorio in Campo — gruppo "I paguri", Corso di Ingegneria del Software 2026/2027, Università Ca' Foscari Venezia.
- Scadenza D6: 23/12/2026 (`references/calendario.md`).
- Formato LaTeX: copia identica del modello in `consegna/D5_I_paguri/` (`preambolo.tex`, `latexmkrc`, `indice.tex`, `img/logo_unive.png`, tabelle `longtblr` con intestazioni e linee `arancio`).
- Referente di Progetto: Ibrahima Tely Barry (892315@stud.unive.it). Team: Damiano Scarpa, Claudia Cogoni, Nicola Sossai, Taj Uddin (`consegna/D5_I_paguri/informazioni.tex`).

## 2. Configurazione tecnica (`codice/`)
- Package e `applicationId`: `it.unive.ipaguri` (`codice/app/build.gradle:6,10`).
- SDK: `minSdk = 26` (Android 8, RNF-13), `compileSdk = 36`, `targetSdk = 36`, `versionCode = 1`, `versionName = "1.0"` (`codice/app/build.gradle:7-14`).
- Java: `JavaVersion.VERSION_11` (`codice/app/build.gradle:30-31`). Lingua sorgente: Java 100% (RNF-14).
- Plugin/dipendenze (`codice/gradle/libs.versions.toml`):
  - AGP `9.4.1` (nota: `appunti/D6/scheletro.md` riporta AGP `9.5.3` e `codice/README.md` riporta `9.4.0`; la fonte autorevole nel repository è `libs.versions.toml`: `9.4.1`).
  - `appcompat` `1.7.1`, `material` `1.13.0`, `activity` `1.12.4`, `constraintlayout` `2.2.1`.
  - `room-runtime` e `room-compiler` `2.8.5`.
  - `osmdroid-android` `6.1.20` (DA VERIFICARE: scelta `osmdroid` vs `MapLibre`).
  - Test: `junit` `4.13.2`, `androidx.test.ext:junit` `1.3.0`, `espresso-core` `3.7.0`.
- Copertura JaCoCo: `enableUnitTestCoverage = true` nel build type `debug` (`codice/app/build.gradle:22`).

## 3. Manifest (`codice/app/src/main/AndroidManifest.xml`)
- Permessi: `INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`, `CAMERA`, `RECORD_AUDIO`.
- `uses-feature` con `android:required="false"`: `location.gps`, `camera`, `microphone`, `sensor.compass`, `sensor.accelerometer` (gestione R5 di D2: l'inserimento manuale resta sempre disponibile).
- Activity registrate: `LoginActivity` (launcher, `exported="true"`), `MainActivity`, `SchedaActivity`, `ElencoSchedeActivity`, `MappaActivity`, `GruppiActivity`.
- `SchedaActivity`, `ElencoSchedeActivity`, `MappaActivity` dichiarano `configChanges="orientation|screenSize|smallestScreenSize|screenLayout|keyboardHidden|uiMode"`.
- `FileProvider` configurato con `${applicationId}.fileprovider` e `res/xml/file_paths.xml`.

## 4. Struttura dei package (`codice/app/src/main/java/it/unive/ipaguri/`)
Totale classi sorgente principali: **79** file `.java`.
- `(radice)` (`ipaguri`): 1 classe (`MainActivity`).
- `auth`: 2 classi (`GestoreAuth`, `GestorePermessi`).
- `comunicazione`: 4 classi (`GestoreChat`, `GestoreSOS`, `ServerCentrale`, `ServerCentraleStub`).
- `consultazione`: 3 classi (`AssistenteLLMLocale`, `GestoreConsultazione`, `GestoreReport`).
- `data`: 20 classi (`AppDatabase`, `Convertitori`, `MemoriaLocale`, DAO ed Entity Room).
- `model`: 32 classi ed enum del dominio.
- `rilevamento`: 7 classi (`GestoreSchede`, `GestoreContenuti`, `GestoreMisure`, `RegistratoreAudio`, `ScattoFoto`, `SensoriDispositivo`, `ServizioMeteo`).
- `sincronizzazione`: 2 classi (`CodaSincronizzazione`, `GestoreSincronizzazione`).
- `ui`: 5 classi (`LoginActivity`, `GruppiActivity`, `ElencoSchedeActivity`, `SchedaActivity`, `MappaActivity`).
- `uscite`: 3 classi (`GestoreUscite`, `GestoreGruppi`, `GestoreMateriali`).

## 5. Stato di implementazione (da lettura diretta dei sorgenti)
- **Implementati / parzialmente implementati:**
  - `auth`: `GestoreAuth` (`faiLogin`, `verificaCredenziali`), `GestorePermessi` (`verificaPermessi` per ruolo e sezione; `filtraPerPermessi` e `verificaPermessiModifica` ancora stub; `verificaPermessoEsportazione` restituisce `true` con logica commentata).
  - `uscite`: `GestoreUscite` (creazione uscita, itinerario/stop, assegnazione stop a gruppi, impostazioni GPS/mappa, pubblicazione su stub), `GestoreGruppi` (implementato con un `// TODO` residuo alla riga 134).
  - `rilevamento`: `GestoreSchede` (nuovo rilevamento, scelta disciplina, metadati, compilazione, bozza, validazione, salvataggio, modifica con versionamento e ricerca; `synchronized`; TODO accodamento sync); `SensoriDispositivo`, `RegistratoreAudio`, `ScattoFoto` (vedi `appunti/D6/raccolta_sul_campo.md`).
  - `sincronizzazione`: `CodaSincronizzazione` (`accodaPerSincronizzazione` su DAO con controllo `null`).
  - `data`: `AppDatabase` versione `4` (`exportSchema = false`, `fallbackToDestructiveMigration()`), 10 entità Room registrate (`SchedaRilevamentoEntity`, `PuntoGeograficoEntity`, `AvvisoSOSEntity`, `ElementoCodaSincronizzazione`, `GruppoEntity`, `GruppoStudenteEntity`, `UscitaEntity`, `StopEntity`, `StopGruppoEntity`, `VersioneSchedaEntity`), 7 DAO (`SchedaRilevamentoDao`, `VersioneSchedaDao`, `PuntoGeograficoDao`, `AvvisoSOSDao`, `ElementoCodaSincronizzazioneDao`, `GruppoDAO`, `UsciteDAO`), `Convertitori`, `MemoriaLocale`.
  - `ui`: `LoginActivity`, `MainActivity`, `GruppiActivity`, `ElencoSchedeActivity`, `SchedaActivity`, `MappaActivity`.
- **Ancora stub (`// TODO`):**
  - `comunicazione`: `GestoreChat`, `GestoreSOS`, `ServerCentraleStub`.
  - `consultazione`: `GestoreConsultazione`, `GestoreReport` (e interfaccia `AssistenteLLMLocale`).
  - `rilevamento`: `GestoreContenuti`, `GestoreMisure`, `ServizioMeteo`.
  - `sincronizzazione`: `GestoreSincronizzazione`.
  - `uscite`: `GestoreMateriali`.

## 6. Test presenti (`codice/app/src/test` e `androidTest`)
Totale test unitari JUnit: **72** metodi `@Test`.
- `ExampleUnitTest.java`: 1
- `GestorePermessiTest.java`: 6
- `ContenutoRaccoltaTest.java`: 4 (`TC-54`)
- `CoordinateTest.java`: 6 (`TC-45`)
- `PuntoGeograficoTest.java`: 4 (`TC-43`, `TC-44`)
- `StatoSchedaTest.java`: 9 (`TC-24` e transizioni)
- `GestoreSchedeTest.java`: 33
- `CodaSincronizzazioneTest.java`: 2
- `GestoreUsciteTest.java`: 7 (`TC-15`, `TC-16`, `TC-40`, `TC-41`, `TC-42`)
Totale test strumentati (`androidTest`): **2** metodi `@Test`.
- `ExampleInstrumentedTest.java`: 1
- `SchedaRilevamentoDaoTest.java`: 1 (`inMemoryDatabaseBuilder`; verifica inserimento e lettura `SchedaRilevamentoEntity`).

## 7. Punti `DA VERIFICARE` e deviazioni principali rispetto a D5
- `AppDatabase.java` ha `version = 4` (il commento Javadoc indica ancora "versione 3"), `exportSchema = false` e `fallbackToDestructiveMigration()` (in contrasto con RNF-07 in produzione; da sostituire con migrazioni).
- `osmdroid` vs `MapLibre` (`build.gradle`, `libs.versions.toml`).
- Chiavi dei campi di `SchedaRilevamento` e campi obbligatori/menu a tendina per ciascuna delle 4 discipline (non definiti in D1–D5).
- Estremi inclusi per giacitura (0–360°, 0–90°).
- Valori di `StatoMessaggio` non elencati in D5.
- Password in `Utente` (in D5 presente come attributo; sul client non va memorizzata in chiaro).
- Gestione offline del server: `ServerCentraleStub` simula server non raggiungibile; client REST/JSON su HTTPS (RNF-12) e worker di sincronizzazione in background non ancora implementati.
- Disallineamento documentazione interna: `codice/README.md` riporta ancora stato "scheletro" e AGP `9.4.0`, mentre `appunti/D6/scheletro.md` riporta AGP `9.5.3` e `libs.versions.toml` usa AGP `9.4.1`.
