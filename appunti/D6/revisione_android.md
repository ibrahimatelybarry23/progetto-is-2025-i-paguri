# Revisione Android: parte 3 di D6 (scheda di rilevamento)

Percorsi: COD = codice/app/src/main/java/it/unive/ipaguri, RES = codice/app/src/main/res. Nessun file del progetto e' stato modificato. Build e test non rilanciati (come richiesto).

## Bloccante

**B1. Salvataggio fallito: la scheda resta nello stato sbagliato e ogni riprova fallisce.**
- COD/rilevamento/GestoreSchede.java:91-92 e 163-165. `cambiaStato(...)` modifica la scheda in memoria PRIMA di `dao.inserisci(...)`. Se l'insert lancia (disco pieno, DB chiuso), la scheda resta in BOZZA o IN_ATTESA.
- Il tentativo successivo chiama `cambiaStato` da BOZZA a BOZZA (o IN_ATTESA a IN_ATTESA). `puoPassareA` risponde false (StatoScheda.java:24-39), quindi lancia IllegalStateException. L'Activity la cattura (SchedaActivity.java:254) e mostra "Salvataggio non riuscito" per sempre. Una bozza salvata male e poi salvata come definitiva fallisce allo stesso modo (BOZZA a IN_ATTESA non ammesso).
- Perche': RNF-07 (nessun dato perso) e RF-08/RF-09. Lo studente in campo non puo' piu' salvare e deve ricompilare la scheda.
- Correzione: scrivere sul DAO una copia o un'entita' gia' con il nuovo stato, e fare `setStato` solo dopo che l'insert e' riuscita. In alternativa, ripristinare lo stato precedente in un `catch` e rilanciare.

**B2. Crash toccando Salva o Salva come bozza mentre la bozza si sta ancora caricando.**
- COD/ui/SchedaActivity.java:92-102 e 221-226. Nel percorso `idBozza != null`, `schedaCorrente` e' null fino al termine del task sull'executor.
- Se prima di allora lo studente tocca un pulsante, `salva()` chiama `gestore.compilaCampi` (GestoreSchede.java:81) sul main thread. Lancia IllegalStateException non catturata e l'app si chiude.
- Perche': RNF-07; D4 03_criteri.tex:42 chiede robustezza durante la compilazione.
- Correzione: tenere disabilitati i pulsanti e i campi fino al termine di `apriBozza`. In alternativa, in `salva` uscire se `getSchedaCorrente() == null`.

## Importante

**I1. Esito ignorato di `salva()`: possibile "Scheda salvata" senza nulla scritto.**
- SchedaActivity.java:246-252. `gestore.salva()` restituisce boolean, ma `eseguiSalvataggio` lo scarta e mostra comunque il toast e fa `finish()`.
- `salva()` rivalida sul thread dell'executor (GestoreSchede.java:155). Se nel frattempo il main thread ha cambiato la scheda (cambio disciplina, che fa `getCampi().clear()`, vedi I3), torna false. Lo studente vede "Scheda salvata" e la scheda e' persa.
- Perche': RNF-07; D4 03_criteri.tex:43 vieta eccezioni ignorate; per analogia vale anche per gli esiti.
- Correzione: leggere il boolean. Se false, tornare sul main thread e mostrare gli errori.

**I2. Doppio tocco su Salva: secondo salvataggio con errore spurio.**
- SchedaActivity.java:229 e 237. I pulsanti non vengono disabilitati e l'executor e' a singolo thread, quindi il secondo task parte dopo il primo.
- Il secondo task trova lo stato gia' cambiato (IN_ATTESA a IN_ATTESA o BOZZA a BOZZA, vedi B1) e lancia. Compare "Salvataggio non riuscito" su una schermata che si sta chiudendo.
- Correzione: `setEnabled(false)` sui due pulsanti all'avvio del salvataggio, riabilitati solo in caso di errore.

**I3. Accesso concorrente alla scheda da due thread, nessuna sincronizzazione.**
- SchedaActivity.java:143-146, 226 e 241-247; GestoreSchede.java:80-86 e 263-271.
- Il main thread modifica la scheda (`compilaCampi`, `getCampi().clear()`, `setDisciplina`). Nello stesso momento l'executor itera `getCampi()` in `codifica()`. Una `LinkedHashMap` modificata durante l'iterazione lancia ConcurrentModificationException (RuntimeException, quindi "Salvataggio non riuscito").
- `GestoreSchede` non e' thread-safe e non lo dichiara. `disciplinaScelta` bypassa il gestore e modifica direttamente il modello (`scheda.getCampi().clear()`, `scheda.setDisciplina(null)`).
- Correzione: gli unici due modi accettabili sono (a) copiare la scheda sul main thread e passare la copia all'executor, oppure (b) rendere `synchronized` i metodi pubblici di `GestoreSchede` e spostare in essi `clear` e `setDisciplina(null)` (nuovo metodo `cambiaDisciplina`). Annotare la scelta in Javadoc.

**I4. Svuotare un campo non lo cancella dalla scheda; `nomeSpecie` e' riportato tra discipline.**
- SchedaActivity.java:208-218 e GestoreSchede.java:80-86. `leggiCampi` omette i campi vuoti e `compilaCampi` fa solo `putAll`. Il vecchio valore resta.
- Esempio: bozza geologia con direzione "400". L'utente svuota il campo e salva. Il valore "400" e' ancora nella mappa, la validazione fallisce su un campo vuoto e non si puo' correggere.
- `nomeSpecie` non viene mai azzerato, ne' svuotando il campo ne' passando da botanica a geologia. Viene salvato nell'entita' (GestoreSchede.java:240).
- Correzione: in `compilaCampi`, fare `clear()` e poi `putAll` (la mappa passata e' l'intero contenuto a video). Impostare `nomeSpecie` a `dati.get(CAMPO_NOME_SPECIE)` senza `containsKey`.

**I5. Perdita di stato diversa dalla rotazione: `configChanges` e' una scorciatoia incompleta.**
- AndroidManifest.xml:34-36. Copre `orientation|screenSize|keyboardHidden`. Il requisito di D4 03_criteri.tex:42 (rotazione durante la compilazione di una scheda, RF-06) e' soddisfatto per la rotazione.
- Non copre: ridimensionamento in multi-finestra o pieghevoli (mancano `smallestScreenSize|screenLayout`), cambio tema scuro (`uiMode`), lingua, dimensione carattere. In questi casi l'Activity e' ricreata. `onCreate` crea una nuova scheda con un nuovo UUID e i dati digitati sono persi. Per una bozza riaperta, si ricarica la versione salvata.
- Non copre la chiusura del processo (memoria insufficiente, app in background durante una chiamata). Non c'e' `onSaveInstanceState`, i campi non hanno id e non ripristinano lo stato.
- Il testo di D4 sulla "chiusura forzata" riguarda "mentre si scrive su DB" (RNF-07). Una scheda mai salvata non e' coperta da RNF-07 come scritto. Quindi la scorciatoia e' accettabile solo per il test di rotazione di D4.
- Correzione: aggiungere almeno `smallestScreenSize|screenLayout|uiMode` e dichiarare il limite. Meglio: salvare `id`, disciplina e campi in `onSaveInstanceState` oppure salvare automaticamente come bozza in `onStop`. DA VERIFICARE con il team se un salvataggio automatico e' desiderato (D3 RF-09 dice "anche rilevamenti incompleti", non dice "automatico").

**I6. Validazione numerica: `Double.parseDouble` accetta valori che non sono gradi.**
- GestoreSchede.java:224-226. `parseDouble("NaN")` restituisce NaN. Il confronto `numero < minimo || numero > massimo` e' falso per NaN, quindi "NaN" supera il controllo di 0-360. Anche "Infinity" e' rifiutato solo per caso (e' maggiore del massimo). "120d" e "1e2" sono accettati come numeri.
- Il layout usa `numberDecimal` (scheda_geologia.xml). Su Android 8+ con lingua italiana la tastiera puo' produrre la virgola ("120,5") e `parseDouble` lancia NumberFormatException: un valore legittimo viene segnalato errato. DA VERIFICARE su dispositivo e tastiera reali.
- Perche': TC-31 e RF-11 (formati validi).
- Correzione: scartare `isNaN`/`isInfinite`; normalizzare la virgola in punto prima del parse; usare una regex semplice (cifre, un separatore, nessun suffisso).

**I7. Nessun campo obbligatorio per disciplina: una scheda vuota e' "valida".**
- GestoreSchede.java:139-145. Per botanica, biologia e chimica non si controlla nulla; per geologia direzione e inclinazione sono facoltative. Il test `schedaValidaSalvataInAttesaDiSincronizzazione` (GestoreSchedeTest) lo rende esplicito: una botanica senza campi e' salvata come definitiva.
- Perche': TC-29/TC-30 parlano di "campi obbligatori"; RF-11 di D3 (campi obbligatori) cita il controllo prima dell'invio definitivo. Il commento nel codice marca gia' la questione DA VERIFICARE, ma la scelta attuale e' la piu' permissiva e non coincide con l'aspettativa di TC-30.
- Correzione: far decidere al team l'elenco minimo (es. `nomeSpecie` in botanica/biologia, direzione e inclinazione in geologia, valore e unita' in chimica) e tenerlo in una costante unica, documentata come DA VERIFICARE.

**I8. TC-19 non realizzabile: non ci sono menu a tendina nei campi.**
- RES/layout/scheda_*.xml. Tutti i campi sono testo libero, a parte il Spinner della disciplina.
- Perche': D3 RF-06 (D3/03_requisiti_funzionali.tex:25) parla di "campi preimpostati (come menu a tendina)" e D4 TC-19 di "valori scelti dai menu". Chimica ha "Unita' di misura" in testo libero (scheda_chimica.xml:42-47), quindi anche il controllo "unita' valide" di TC-29 non e' verificabile.
- Correzione: almeno un menu per i campi con valori finiti (copertura Braun-Blanquet, unita'). Valori e liste sono DA VERIFICARE con il team (nessun documento li dà).

**I9. `fallbackToDestructiveMigration` contraddice RNF-07.**
- COD/data/AppDatabase.java:23-27. Versione 1 a 2 cancella l'intero DB (schede, punti, SOS, coda di sync). Qualunque futuro cambio di schema fa lo stesso su un telefono con dati non sincronizzati.
- E' gia' marcato DA VERIFICARE nel commento, ma il commento non basta come garanzia per la consegna. Vale anche per i downgrade. `exportSchema = false` impedisce di scrivere e testare migrazioni.
- Correzione: prima del rilascio, `exportSchema = true`, una `Migration(1, 2)` con `ALTER TABLE ... ADD COLUMN` e rimozione del fallback. Se nessun dispositivo ha ancora la v1, annotarlo.

**I10. Test: copertura dichiarata non coincide con quella reale.**
- GestoreSchedeTest usa `DaoInMemoria`, non Room. La query `perStato`, il TypeConverter di `StatoScheda` e la colonna `campi` non sono mai provati su Room. SchedaRilevamentoDaoTest (androidTest) e' ancora coerente con la nuova entita' (compila, `id` e `stato` bastano), ma:
  - usa `inMemoryDatabaseBuilder`, quindi non prova TC-23 (riavvio) ne' TC-22 (modalita' aereo) citati nel commento;
  - non copre `perStato`, la ricostruzione di data/ora, la colonna `campi`.
- TC-31 chiede il limite e "appena fuori". GestoreSchedeTest usa solo 361/91 e valori interni (120/45). Mancano 0, 360, 90, -1, 360.1, 90.1. Gli estremi inclusi sono la scelta marcata DA VERIFICARE nel codice (GestoreSchede.java:140), ma nessun test la fissa.
- Mancano: salvataggio fallito (B1), doppio salva (I2), campo svuotato (I4), NaN/virgola (I6), `apriBozza` con id inesistente o scheda non bozza (IllegalArgumentException), `scegliDisciplina(null)`.
- TC-18 e TC-19 non sono automatizzati; nessun test su SchedaActivity (nessun Espresso, nessun Robolectric). Nessun test di rotazione (D4 03_criteri.tex:42).
- Correzione: aggiungere un test strumentato con DB su file (TC-23), uno per `perStato` e i test unitari sopra; segnare TC-18/19 come manuali nel piano D4 se non si automatizzano.

## Minore

**M1. Firme cambiate rispetto a D5 (per D7).** Elenco e giudizio:

| D5 (04_modelli_uml.tex:1186) | Codice | Giustificato? |
|---|---|---|
| costruttore senza dipendenze DAO | `GestoreSchede(SchedaRilevamentoDao)` | Si' per testabilita'. D5 assegna a MemoriaLocale solo sessione (:1154), quindi la persistenza delle schede non ha una classe in D5: va documentata in D7. DA VERIFICARE se `data.*` va nel diagramma. |
| `compilaCampi(dati)` | `compilaCampi(Map<String,String>)` | Si': i campi variano per disciplina. D5 non dice il tipo. |
| `modificaCampi(nuoviDati)` | `modificaCampi(Map<String,String>)` | Si', stesso motivo (ancora stub). |
| `validaCampi(obbligatori, formati, unita)` | `validaCampi()` senza parametri + `erroriValidazione()` | Si': le regole stanno nel gestore e l'Activity ha bisogno dei nomi dei campi errati (UC05 passo 7a). |
| `apriBozza()` | `apriBozza(String id)` | Si': senza id non si sa quale. |
| non in D5 | `scegliDisciplina`, `impostaAutore`, `getSchedaCorrente`, `salva`, `elencoBozze`, `CAMPO_*`, `DISCIPLINE` | Aggiunte; vanno nel diagramma delle classi di D5. `salva` corrisponde a premiSalva() del diagramma di stato. |

Invariate: `salvaComeBozza`, `salvaSchedaSulDispositivo`, `salvaInElencoBozze`, `precompilaMetadati`, `selezionaNuovoRilevamento`.

**M2. "resta bozza" (D4 TC-30) vs "resta In compilazione" (D5 diagramma di stato).** Il codice segue D5: se la validazione fallisce non salva nulla, la scheda resta IN_COMPILAZIONE e il pulsante Salva come bozza e' disponibile. D4 dice "la scheda resta bozza". Incoerenza tra D4 e D5: da allineare in D7.

**M3. Messaggio generico per errori di metadati.**
- SchedaActivity.java:266-270. Se mancano `data`, `ora` o `gruppo`, compare "Mancano i dati dello stop". Se lo stop e' null (EXTRA_STOP assente) lo studente non puo' inserirlo e puo' solo salvare come bozza. Nessun chiamante di `SchedaActivity` esiste ancora nel codice (grep: solo il manifest).
- Correzione: un messaggio per campo ("data", "ora", "gruppo", "stop") oppure "Mancano i dati del rilevamento (...)".

**M4. Errore sul campo non visibile in una schermata che scorre.** SchedaActivity.java:263-265 imposta `setError` ma non porta la vista sul primo errore. Con tastiera aperta sul telefono, l'errore puo' essere fuori schermo. D5/05_interfaccia_utente.tex:20 chiede il messaggio vicino all'input. Correzione: `requestFocus()` sul primo campo errato. Il testo "Valore non valido" non dice l'intervallo (0-360, 0-90): usare un messaggio per campo.

**M5. Accessibilita' (RNF-10, area 48dp).**
- RES/layout/activity_scheda.xml:23-29. Lo Spinner non ha etichetta per TalkBack e il titolo non ha `accessibilityHeading`. `testo_errore` non ha `accessibilityLiveRegion="polite"`.
- Il 48 dp e' garantito per Spinner (minHeight) e per i campi di testo (altezza Material). Per i MaterialButton e' garantito dal tema. DA VERIFICARE su dispositivo.
- La leggibilita' alla luce del sole (RNF-10) non e' verificata: colori e contrasto sono quelli del tema predefinito, senza controllo sul rapporto di contrasto. Campi in colonna singola (D5/05:7): rispettato.

**M6. Cambio disciplina cancella i valori senza avviso.** SchedaActivity.java:143-144. Cambiare per errore disciplina azzera i campi digitati. D5/05:20 chiede conferma esplicita per l'eliminazione di bozze e allegati, non per questo caso: DA VERIFICARE se serve.

**M7. `Locale.ITALY` fisso.** SchedaActivity.java:156 e 158. Usare `Locale.getDefault()` o il formato del sistema. Fonte: nessun requisito impone la lingua; scelta senza fonte.

**M8. Convenzioni Java (D2/04_tecnici.tex:32).** Nomi di classi, metodi e costanti conformi (`EXTRA_*`, `CAMPO_*`, `DISCIPLINE`, `LAYOUT_DISCIPLINE`). Rilievi:
- GestoreSchede.java:5 usa l'import con asterisco `it.unive.ipaguri.model.*`. D2 non lo vieta; DA VERIFICARE se si segue lo stile Google.
- StatoScheda.java:36: riga vuota dopo `case IN_ATTESA_DI_SINCRONIZZAZIONE:`.
- D4 03_criteri.tex:43 vieta le eccezioni ignorate: `catch (RuntimeException e)` in SchedaActivity.java:254 non registra l'eccezione (nessun `Log`) e nasconde bug come B1.
- Il codice e' Java, XML e Gradle: RNF-14 rispettato. Android 8: nessuna API oltre il livello 26 (`URLEncoder.encode(String, String)` e' del livello 1): RNF-13 rispettato.

**M9. `SchedaRilevamentoEntity.dataOra` contiene solo la data.** SchedaRilevamentoEntity.java:17. Il nome fa pensare a data e ora, mentre l'ora e' in `ora`. Il valore 0 e' usato come "null" (GestoreSchede.java:237, 252). Rinominare `data` o documentare; richiede una migrazione (vedi I9).

**M10. Transizioni di stato non modellate.** StatoScheda.puoPassareA vieta IN_ATTESA a IN_MODIFICA e le auto-transizioni (IN_COMPILAZIONE a IN_COMPILAZIONE, IN_ATTESA a IN_ATTESA di "mantieniInCoda"). D5 :1254 e D3 UC10 dicono che anche una scheda In attesa puo' essere modificata. Coerente con il diagramma, ma da aggiornare quando si implementa UC10.

**M11. Persistenza dello stato IN_COMPILAZIONE e IN_MODIFICA.** L'entita' ha un solo campo `stato`, ma il codice salva solo BOZZA e IN_ATTESA. Coerente con la bozza D5, ma D5 non dice se gli stati transitori vadano nel DB (incoerenza 1 del contesto). DA VERIFICARE.

**M12. Thread: elenco bozze e DAO.** `elencoBozze()` (GestoreSchede.java:101-106) e `apriBozza` toccano il DAO: dalla Activity vengono chiamati solo sull'executor (corretto). `erroriValidazione`, `compilaCampi`, `scegliDisciplina`, `precompilaMetadati` e `selezionaNuovoRilevamento` non toccano il DAO (verificato). Nessuna protezione se un futuro chiamante usa `elencoBozze` dal main thread: Room lancia IllegalStateException. Aggiungere una frase Javadoc "da chiamare fuori dal main thread".

## Fatti inventati o non fondati (stato del marcatore DA VERIFICARE nel codice)

| Elemento | Fonte | Marcato nel codice? |
|---|---|---|
| Botanica: campo `copertura` (Braun-Blanquet) | D1/04_soluzioni.tex:80 cita Braun-Blanquet come analisi di mock-up, non come requisito | Si', scheda_botanica.xml:2 e strings.xml:38. |
| Biologia: `numeroIndividui` | Nessuna ("e' una proposta") | Si', scheda_biologia.xml:2. |
| Chimica: `sito`, `valore`, `unita` | D1:81 (siti, unita' esplicite); D3 RF-25 (variabili del docente) | Si', scheda_chimica.xml:2. |
| Geologia: 0-360 e 0-90 | D4 TC-50 | Fonte c'e'. Gli estremi inclusi (0, 90, 360) sono marcati DA VERIFICARE solo in GestoreSchede.java:140; non nel layout ne' in strings.xml (`campo_direzione`, `campo_inclinazione`). |
| `fallbackToDestructiveMigration` | Nessuna (e contraddice RNF-07) | Si', AppDatabase.java:21-22. |
| Chiavi di `campi` (`nomeSpecie`, `direzione`, `inclinazione`, `copertura`, `numeroIndividui`, `sito`, `valore`, `unita`) | D5 ha solo `nomeSpecie` e `Giacitura(direzione, inclinazione)` | Solo in modo indiretto (commenti nei layout). Le chiavi non sono marcate in GestoreSchede. |
| Formato di `campi` (chiave=valore con `&` e URL-encoding) | Nessuna | No. Non c'e' un commento DA VERIFICARE sull'entita' (SchedaRilevamentoEntity.java:22); va indicato che sostituisce VersioneScheda.dati/Giacitura di D5. |
| Geologia con direzione e inclinazione in `campi` invece di `Giacitura` (D5:1097) | D5 | No: nessun commento che avvisi che la giacitura della scheda non usa `Giacitura` e che `modalita` (manuale/sensori, TC-52) manca. |
| `Locale.ITALY`, `DateFormat.MEDIUM/SHORT` | Nessuna | No. |

## Cose a posto

1. Nessun accesso a Room sul main thread: ogni chiamata al DAO (salva, salvaComeBozza, apriBozza) passa dall'`ExecutorService`; `getInstance` non apre il DB finche' non c'e' la prima query.
2. Il caso offline e' gestito per costruzione: la scheda si salva solo nel DB locale e nessun permesso o sensore e' richiesto; l'inserimento manuale della giacitura e' sempre disponibile (R5 di D2). `uses-feature` e' `required=false` nel manifest.
3. Il listener dello Spinner e' protetto contro la selezione fatta da codice: `mostraSchedaCorrente` imposta la posizione dopo aver costruito i campi e il controllo `Objects.equals` e `getChildCount() > 0` evita di ricostruirli.
4. Gli stati e le transizioni coincidono con il diagramma di D5 per il percorso UC05 (IN_COMPILAZIONE, BOZZA, IN_ATTESA); le bozze non entrano nella coda (D5:1254). Codifica e decodifica dei campi sono provate con caratteri speciali (`&`, `=`, virgola).
5. Layout in colonna singola con campi etichettati (D5/05:7), errore sul campo con `setError` (D5/05:20), Spinner con `minHeight` 48dp, conferma tramite Toast subito dopo il salvataggio (RNF-02 non misurato, ma nessuna operazione lenta sul main thread).

## Da verificare con il team

- Elenco dei campi obbligatori e dei campi per disciplina, menu e unita' (nessun documento li definisce).
- Estremi 0, 90 e 360 inclusi o no (D4 TC-50, TC-31).
- Se `modalita` (manuale/sensori, TC-52) e `Giacitura` di D5 vadano usate al posto delle chiavi in `campi`.
- Salvataggio automatico come bozza in `onStop` o `onSaveInstanceState`: RNF-07 non lo richiede per una scheda mai salvata.
- Migrazioni Room (exportSchema, Migration 1 a 2) oppure dichiarare che nessun dispositivo ha la v1.
- Comportamento di TC-30: "resta bozza" (D4) o "resta In compilazione" (D5).
- Se la virgola decimale dell'italiano deve essere accettata nei campi numerici (verifica su dispositivo).
- Se D5 deve mostrare la dipendenza di GestoreSchede dal DAO (e `Entity` nel package `rilevamento`) oppure un'interfaccia di persistenza.
- Chi apre SchedaActivity (nessun chiamante nel codice), da dove arrivano `stop`, `gruppo` e `autore` (sessione in MemoriaLocale e uscita attiva).
