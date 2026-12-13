# I paguri - app Android (D6, versione 1.0, scheletro)

App Android (100% Java, RNF-14) per il Laboratorio in Campo. Questo e' lo **scheletro**: struttura del D5, stub e nessuna logica.

## Come aprirlo
1. Android Studio (testato il build con AGP 9.4.0 / Gradle 9.9.3): File > Open > cartella `codice/`.
2. Al primo sync Android Studio crea `local.properties` (sdk.dir) e, se serve, scarica la piattaforma Android 36.
3. Esecuzione: `./gradlew assembleDebug`, test: `./gradlew test`, copertura JaCoCo (D4): `./gradlew createDebugUnitTestCoverageReport`.
Il Gradle wrapper (gradlew, gradlew.bat, gradle/wrapper) e' incluso; richiede un JDK 17+ (quello di Android Studio va bene).

## Scelte
applicationId/package `it.unive.ipaguri`; minSdk 26 (RNF-13); compileSdk/targetSdk 36; Room (SQLite); osmdroid (DA VERIFICARE: osmdroid vs MapLibre, D1 Sez. 5). Comunicazione col server: interfaccia `ServerCentrale` con `ServerCentraleStub` (nessun Retrofit). Le icone di lancio sono solo adaptive icon XML (nessun PNG).

## Mappa classi D5 -> package (`app/src/main/java/it/unive/ipaguri`)
| Package | Classi |
|---|---|
| (radice) | MainActivity (navigazione per ruolo, barra a quattro sezioni) |
| auth | GestoreAuth, GestorePermessi |
| rilevamento | GestoreSchede, GestoreContenuti, GestoreMisure, SensoriDispositivo, ServizioMeteo |
| uscite | GestoreUscite, GestoreGruppi, GestoreMateriali |
| consultazione | GestoreConsultazione, GestoreReport, AssistenteLLMLocale (interfaccia, opzionale) |
| comunicazione | GestoreChat, GestoreSOS, ServerCentrale (interfaccia), ServerCentraleStub |
| sincronizzazione | GestoreSincronizzazione, CodaSincronizzazione |
| data | AppDatabase, entity (SchedaRilevamento, PuntoGeografico, AvvisoSOS, ElementoCodaSincronizzazione), DAO, Convertitori, MemoriaLocale |
| model | entita' del dominio del D5 (Utente, Studente, Docente, Gruppo, Uscita, Stop, SchedaRilevamento, PuntoGeografico, Contenuto/Foto/NotaVocale/NotaTestuale, Annotazione, AvvisoSOS, Messaggio, Conversazione, ...) ed enum StatoScheda, StatoAvviso, StatoMessaggio, Modalita, Ruolo |
| ui | LoginActivity (UC01, stub) |

## Stato
Tutti i gestori sono stub con `// RF-xx / UCxx` e `// TODO`. Il login ha pulsanti "solo sviluppo" per aprire le aree Studente/Docente: da rimuovere con GestoreAuth. Le quattro sezioni della barra hanno nomi neutri (DA VERIFICARE: il D5 non li elenca). Permessi, sensori assenti e offline (R5): da implementare (inserimento manuale sempre disponibile).
