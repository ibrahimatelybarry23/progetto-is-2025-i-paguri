# Responso Esperto Android — D6 (v1.0)

Controllo eseguito il 22/12/2026 sull'intera versione 1.0 del codice in `codice/` e sulla coerenza con la relazione D6 (`consegna/D6_I_paguri/`). Nessun file sorgente o `.tex` è stato modificato durante la revisione.

---

## 1. Esito reale di build, test e Lint

- **`:app:assembleDebug`** e **`:app:compileDebugAndroidTestJavaWithJavac`**: **riusciti** senza errori.
- **`:app:testDebugUnitTest`**: **72/72 test passati** (0 falliti, 0 saltati).
- **`:app:lintDebug`**: **0 errori, 16 warning** (nessun errore di permessi, API level o risorse; solo warning minori su `Autofill`, `PluralsCandidate`, `UnusedResources`, `TypographyDashes`, `MonochromeLauncherIcon` e aggiornamenti versioni dipendenze/AGP/targetSdk).
- **Conformità ai requisiti tecnici**:
  - **RNF-14 (100% Java)**: rispettato — 79/79 file `.java` in `codice/app/src/main/java/`, zero file Kotlin.
  - **RNF-13 (Android 8+)**: rispettato — `minSdk = 26`, `compileSdk = 36`, `targetSdk = 36`, Java 11; controllo `Build.VERSION.SDK_INT >= Build.VERSION_CODES.S` presente in `RegistratoreAudio.java:58-60`.
  - **Rischio R5 (sensori assenti / offline)**: rispettato in `codice/app/src/main/AndroidManifest.xml:12-16` (`uses-feature` tutte con `android:required="false"`).
  - **Stato rispetto alla revisione precedente (`appunti/D6/revisione_android.md`)**: i bloccanti B1–B2 e i principali rilievi I1–I4 e I6 su `GestoreSchede` / `SchedaActivity` risultano risolti (`synchronized`, ripristino stato nel `catch`, blocco UI durante I/O, controllo esito `boolean`, regex numerica con virgola decimale).

---

## 2. Bloccanti / Crash potenziali a runtime

### B1. Login sul main thread e possibile `NullPointerException` su ruolo nullo
- **Dove**: `codice/app/src/main/java/it/unive/ipaguri/ui/LoginActivity.java:61-79`
- **Problema**:
  - `gestoreAuth.faiLogin(email, password)` viene eseguito direttamente sul main thread dentro l'`OnClickListener`. Oggi non crasha solo perché usa `ServerCentraleStub`, ma con un client HTTP/HTTPS reale genererà `NetworkOnMainThreadException`.
  - `apri(RisultatoLogin)` (riga 78) chiama `risultatoLogin.getRuolo().name()` senza verificare `risultatoLogin.getRuolo() != null` (controllo invece presente in `MainActivity.java:35`).
- **Correzione**: eseguire `faiLogin` su un `ExecutorService` e validare `risultatoLogin.getRuolo() != null` prima di avviare `MainActivity`.

### B2. Callback asincrone e `AlertDialog` senza controllo `isFinishing() || isDestroyed()`
- **Dove**: `codice/app/src/main/java/it/unive/ipaguri/ui/MappaActivity.java:150-246`, `codice/app/src/main/java/it/unive/ipaguri/ui/SchedaActivity.java:174-179`
- **Problema**: in `MappaActivity` (`suPosizioneRicevuta`, `suErrore`, `salvaPunto`, `caricaPuntiSalvati`) e in `SchedaActivity` (`mostraVersioni` e `runOnUiThread`) vengono aperti `AlertDialog` o aggiornate viste senza verificare `!isFinishing() && !isDestroyed()`. Se l'Activity viene chiusa mentre il task o il GPS termina, `dialog.show()` lancia `WindowManager.BadTokenException`.
- **Correzione**: aggiungere `if (isFinishing() || isDestroyed()) return;` in tutte le callback eseguite sul thread UI.

### B3. Doppio invio, perdita stato alla rotazione e possibile `IndexOutOfBoundsException` sui gruppi
- **Dove**: `codice/app/src/main/java/it/unive/ipaguri/ui/GruppiActivity.java:93-124`, `codice/app/src/main/AndroidManifest.xml:42`
- **Problema**:
  - Il pulsante `crea` non viene disabilitato durante il salvataggio asincrono su Room: un doppio tocco rapido inserisce gruppi duplicati.
  - Alla riga 99, `GestoreSchede.DISCIPLINE.get(campoDisciplina.getSelectedItemPosition())` non controlla `AdapterView.INVALID_POSITION` (`-1`).
  - `GruppiActivity` non implementa `onSaveInstanceState` e non dichiara `configChanges` nel manifest: ruotando lo schermo la lista `studentiScelti` viene azzerata.
- **Correzione**: disabilitare il pulsante durante il task, validare la posizione dello Spinner e preservare `studentiScelti` nei cambi di configurazione.

### B4. `fallbackToDestructiveMigration()` in contrasto con RNF-07
- **Dove**: `codice/app/src/main/java/it/unive/ipaguri/data/AppDatabase.java:16-31`
- **Problema**: `exportSchema = false` e `.fallbackToDestructiveMigration()` sono ancora attivi. Un futuro aggiornamento dello schema su dispositivo cancellerebbe tutti i dati locali non sincronizzati (violazione di RNF-07).
- **Nota**: limite già documentato nella relazione D6 (`sezioni/04_persistenza_dati.tex` e `sezioni/07_scelte_e_deviazioni.tex`) da risolvere con migrazioni esplicite prima del rilascio finale (D7).

---

## 3. Importanti (logica, Room, sensori e coerenza D6)

### I1. Disallineamento codici RF nella relazione D6
- **Dove**: `consegna/D6_I_paguri/sezioni/03_moduli_implementati.tex:19-21`
- **Problema**:
  - Nella tabella della Sezione 3, `ScattoFoto` indica **`RF-21`**, ma nel codice (`ScattoFoto.java:18`, `Foto.java:6`) le foto corrispondono a **`RF-23`** (`RF-21` è `NotaTestuale`).
  - Alla riga 21, `comunicazione.*` indica `(RF-28..RF-32)`, mentre in `ServerCentrale.java:21-22` la chat è `RF-27` e l'SOS è `RF-28` (`RF-32` riguarda i materiali esistenti).
- **Correzione**: aggiornare la tabella in `03_moduli_implementati.tex` e ricompilare `main.pdf` prima della consegna D6.

### I2. Operazioni multi-tabella non atomiche (rischio dati incoerenti, RNF-07)
- **Dove**:
  - `codice/app/src/main/java/it/unive/ipaguri/rilevamento/GestoreSchede.java:223-240` (`salvaNuovaVersione`)
  - `codice/app/src/main/java/it/unive/ipaguri/uscite/GestoreGruppi.java:118-120` (`modificaMembri`)
  - `codice/app/src/main/java/it/unive/ipaguri/uscite/GestoreUscite.java:157-182` (`tracciaItinerarioEStop`)
- **Problema**: sequenze di cancellazioni e inserimenti su più tabelle vengono eseguite senza transazione Room (`@Transaction` o `runInTransaction`). Se un'eccezione o una chiusura improvvisa avviene a metà, il database resta in uno stato parziale (es. versioni orfane in `versioni_scheda`, membri o stop persi).
- **Correzione**: racchiudere le scritture multi-tabella in una transazione Room.

### I3. Parsing percorso fragile e coordinate non validate in `GestoreUscite`
- **Dove**: `codice/app/src/main/java/it/unive/ipaguri/uscite/GestoreUscite.java:101-110, 161-175`
- **Problema**:
  - `decodificaPercorso` assume sempre `parti.length == 2` e richiama `Double.parseDouble` senza protezioni da record corrotti.
  - `tracciaItinerarioEStop` non verifica `s.getPosizione().isValida()` prima di salvare latitudine e longitudine.
- **Correzione**: validare `parti.length == 2`, gestire `NumberFormatException` e verificare `Coordinate.isValida()`.

### I4. GPS asincrono senza timeout e configurazione `osmdroid` / Material 3
- **Dove**: `codice/app/src/main/java/it/unive/ipaguri/rilevamento/SensoriDispositivo.java:83-127`, `codice/app/src/main/java/it/unive/ipaguri/ui/MappaActivity.java:71-74`, `codice/app/src/main/res/layout/activity_mappa.xml:12`
- **Problema**:
  - `richiediAggiornamentoPosizione` non ha un timeout: al chiuso o senza fix GPS la UI resta su `"Ricerca posizione GPS…"` senza proporre automaticamente l'inserimento manuale.
  - In `MappaActivity` conviene impostare esplicitamente `osmdroidBasePath` e `osmdroidTileCache` dentro `getCacheDir()` per piena compatibilità con scoped storage (API 29+).
  - `activity_mappa.xml:12` usa `ThemeOverlay.MaterialComponents.Dark.ActionBar` (Material 2) dentro un'app con tema `Theme.Material3.DayNight.NoActionBar`.

### I5. Integrazione parziale della coda di sincronizzazione e dei form disciplinari
- **Dove**: `GestoreSchede.java:190, 241`, `MappaActivity.java:207-222`, `GestoreSchede.java:149-155`
- **Problema**:
  - `GestoreSchede` mantiene ancora `// TODO: accodaPerSincronizzazione(...)` nonostante `CodaSincronizzazione` sia già presente; `MappaActivity` salva `PuntoGeografico` senza accodarlo per la sincronizzazione.
  - Restano da definire con il team i campi obbligatori per disciplina (TC-29/TC-30) e i menu a tendina nei form (RF-06/TC-19).

### I6. Copertura dei test da estendere (D4)
- **Dove**: `codice/app/src/test/`, `codice/app/src/androidTest/java/it/unive/ipaguri/data/SchedaRilevamentoDaoTest.java:22`
- **Problema**:
  - Mancano test unitari per `GestoreGruppi`, `GestoreAuth`, `MemoriaLocale`, `SensoriDispositivo`, `RegistratoreAudio` e `ScattoFoto`.
  - `SchedaRilevamentoDaoTest` usa `inMemoryDatabaseBuilder` (non prova ancora la persistenza al riavvio di TC-23 né le tabelle e Foreign Key di v4).

---

## 4. Minori (qualità, convenzioni RNF-15 e pulizia)

- **Javadoc incoerenti / refusi**:
  - `GestoreAuth.java:8-12`: Javadoc copiato da `leggiSessione` con `@return` a livello di classe.
  - `AppDatabase.java:9`: cita `"versione 3"` mentre `@Database` dichiara `version = 4`.
  - `CodaSincronizzazione.java:8`: indica ancora `"Scheletro D6: nessuna logica"`; `LoginActivity.java:16` indica `"Stub: nessuna autenticazione"`.
  - `codice/README.md`: descrive ancora lo "scheletro" con AGP `9.4.0` (nel progetto è `9.4.1`).
- **Naming e codice morto**:
  - Convenzione mista nei DAO (`GruppoDAO`, `UsciteDAO` vs `*Dao`) e nei nomi delle tabelle Room (`Gruppo`, `Uscita`, `Stop` vs `schede_rilevamento`, `punti_geografici`).
  - `GestorePermessi.java:13-78`: campo `idUtente` inutilizzato e blocco commentato in `verificaPermessoEsportazione()`.
  - `CodaSincronizzazioneTest.java:34-38`: commento `//3° test: accodare piu elementi` lasciato in fondo al file.
- **Stringhe hardcoded e warning Android Lint**:
  - Messaggi `Toast` hardcoded in `LoginActivity.java:45-63` e messaggi di errore hardcoded in `SensoriDispositivo.java:89-122`.
  - `strings.xml:94`: `gruppi_dettaglio` usa `%2$d studenti` invece di `<plurals>` (warning `PluralsCandidate`).
  - `activity_login.xml:7-12`: mancano `autofillHints` (warning `Autofill`) e usa widget base invece dei componenti Material 3.
  - `colors.xml:3-4`: `black` e `white` inutilizzati (warning `UnusedResources`).
