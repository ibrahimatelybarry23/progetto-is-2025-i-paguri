# Revisione D5 — intero documento (stato attuale) — giro 2

Esito: DA CORREGGERE. Non è pronto per la consegna.

Contesto: la scadenza nel calendario era il 02/12/2026 e oggi è il 07/12/2026. Il PDF compilato ha 28 pagine, ma 21 sono diagrammi della Sezione 5. Il testo vero è circa tre pagine (Sezioni 1, 2 e 4). Le Sezioni 3, 6 e 7 sono segnaposto di un rigo di commenti. Non ho ricompilato; ho letto `main.log` e il PDF già prodotto.

Il rapporto precedente (`revisione.md`, "conforme") riguardava solo la Sezione 1 e oggi è superato. Cita righe (44, 58) che nel file attuale non esistono, e la Sezione 1 è stata riscritta.

## Bloccanti

1. **[sezioni/03_architettura_software.tex:1-8, 06_interfaccia_utente.tex:1-3, 07_qualita_della_progettazione.tex:1-4] Tre delle sette sezioni sono vuote.** Mancano punti richiesti dalle slide:
   - Slide 14: definizioni di sottosistema e modulo.
   - Slide 14-16: scomposizione in sottosistemi e moduli, con diagramma gerarchico e diagramma a blocchi.
   - Slide 17-18: strategia top-down o bottom-up.
   - Slide 36-41: progettazione funzionale oppure object-oriented.
   - Slide 42-44: eventuale architettura di riferimento.
   - Slide 8: progettazione dell'interfaccia utente (schermate studente e docente, uso sul campo con RNF-09 e RNF-10).
   - Slide 45-55: coesione e accoppiamento. Oggi c'è una sola frase in 04_strutture_dati.tex:21.

   → Scrivere le tre sezioni. Per la Sezione 3 si può riusare il Component Diagram della Sezione 5 come diagramma a blocchi (slide 16). Va poi aggiunta la tabella dei sottosistemi con i moduli (i Gestori del diagramma delle classi) e la definizione di sottosistema e modulo di slide 14. Per la Sezione 7 serve una tabella con una riga per modulo: livello di coesione (slide 47-51) con esempio, e accoppiamento lasco o stretto (slide 52-55). Gli esempi vanno presi dal progetto, ad esempio `GestoreSincronizzazione`/`CodaSincronizzazione` (coesione funzionale) e `GestoreSchede` che dipende da `ServizioMeteo`. Per la Sezione 6 servono le schermate principali per studente e docente. Se non esistono wireframe, vanno prodotti.

2. **[01_introduzione.tex:19-27 vs main.tex:13-19] La struttura dichiarata non coincide con quella reale.**
   - L'introduzione descrive 6 capitoli: 1 Introduzione, 2 Architettura del Sistema, 3 Modello dei Dati e del Controllo, 4 Modelli UML, 5 Interfaccia Utente, 6 Glossario.
   - Il documento ha 7 sezioni: 1 Introduzione, 2 Architettura del Sistema, 3 Architettura software, 4 Progettazione delle strutture dati, 5 Modelli UML dei sottosistemi, 6 Progettazione dell'interfaccia utente, 7 Qualità della progettazione.
   - Quindi "Capitolo 3" corrisponde alla Sezione 4, "Capitolo 4" alla 5 e "Capitolo 5" alla 6, tutti con titolo diverso.
   - Il "Capitolo 6 Glossario" non esiste.
   - La Sezione 3 (Architettura software) e la Sezione 7 (Qualità) non sono descritte.
   - Si usa "Capitolo" mentre il documento ha `\section`.

   → Riscrivere 1.3 con le sette sezioni reali e il loro numero. Tolgere il glossario oppure aggiungere la sezione. Sulle slide non c'è un glossario e il D3 ha già i suoi termini.

3. **[01_introduzione.tex:23 vs 02/04] L'introduzione promette contenuti che non ci sono.**
   - Il "Capitolo 2" dovrebbe "scomporre l'app nei suoi sottosistemi principali". La Sezione 2 non lo fa e la Sezione 3 è vuota.
   - Il "Capitolo 3" dovrebbe trattare "strutture dati locali e remote, schema relazionale, versionamento". La 4.1 accenna solo a campi comuni e identificativi. Non c'è nessuno schema delle tabelle Room né dello schema JSON.
   - Il "Capitolo 5" promette wireframe e percorsi di navigazione, che mancano.
   - Il testo di 1.1 elenca "le schermate dell'applicazione".

   → Allineare l'introduzione a ciò che il documento contiene alla consegna, oppure completare le sezioni.

4. **[05_modelli_uml.tex:12 vs 04_strutture_dati.tex:5] Contraddizione sul modello di condivisione dei dati.**
   - La Sezione 5 dice: "la struttura di scambio dati è un modello a Repository e il sistema è centralizzato".
   - La Sezione 4.1 dice: "il sistema adotta un modello distribuito".
   - Il deployment (05, riga 1346) e RF-07 prevedono un "Database centralizzato" sul server.
   - Il modello di controllo in 4.2 è basato sugli eventi (broadcast). Nessun diagramma di sequenza mostra eventi in broadcast: tutti mostrano un `:AppClient` che chiama il server, quindi controllo centralizzato di tipo call-return.

   La realtà del progetto è un ibrido: archivio centrale sul server (repository) più repliche locali Room con sincronizzazione. → Decidere un solo modello, motivarlo contro le alternative di slide 20-26 (repository, distribuito, macchina astratta) e riallineare 4.1, la frase in 05:12 e il deployment. Per il controllo: o si mostra dove avviene il broadcast (ritorno rete, GPS) oppure si dichiara che il controllo è centralizzato con eventi solo sui sensori e sulla rete.

5. **[05_modelli_uml.tex: UC13, UC15, classi, componenti, deployment] I diagrammi modellano requisiti che l'introduzione esclude.**
   - L'introduzione (01:6) lascia fuori `RF-17`, `RF-20`, `RF-24`, `RF-27`, `RF-31` come sviluppi futuri.
   - La Sezione 5 modella la chat (`Conversazione`, `Messaggio`, `GestoreChat`, UC15, RF-27), il servizio meteo (`ServizioMeteo`, `ParametriAmbientali`, RF-20), l'assistente LLM (`AssistenteLLMLocale`, `Gemma`, RF-31) e le annotazioni sulle foto (`Annotazione`, RF-24).
   - I casi d'uso UC13 e UC15 sono nel D3, ma i diagrammi non dicono che sono funzioni a priorità Bassa o opzionali.

   → Scegliere: o si tolgono dai modelli, o l'introduzione dichiara che UC13 e UC15 sono modellati comunque e quali elementi sono opzionali. Nei diagrammi va indicato l'elemento fuori ambito (stereotipo o nota).

6. **[01_introduzione.tex:29-37 e errori_ai.md] La dichiarazione sull'uso dell'AI non soddisfa la slide 23 di IS_01.**
   - La slide chiede di riportare l'informazione estratta e i risultati della revisione critica, in particolare le allucinazioni individuate e corrette.
   - `errori_ai.md` contiene solo "Nessun errore registrato finora". Non c'è nulla da supportare.
   - Però gli errori nel testo ci sono (vedi Importanti 2, 3, 4, 7). Per esempio, "Come già stabilito nel D1" è sbagliato, "Seguendo le indicazioni del corso" è falso, "In coda" e "worker" sono inventati.
   - Il testo dice che la Sezione 1 "non ha rilevato difformità", ma il giro 1 aveva trovato un'imprecisione sulla slide 12.
   - Il registro non dice quali sezioni sono state scritte con quale strumento. La Sezione 5 non ha nessuna dichiarazione (lo segnala la stessa claudia610 nel commit c71c3a1).
   - Non è chiaro se la Sezione 5 sia stata scritta con Gemini o con un altro strumento.
   - Il testo contiene una frase interna: "Il team da questo punto in poi adotta Gemini". Nel documento consegnato non ha senso.

   → Compilare `errori_ai.md` con gli errori trovati davvero (almeno quelli elencati qui), poi riportare in 1.4 una tabella "sezione / strumento / informazione estratta / errore trovato / correzione". Aggiungere la dichiarazione per la Sezione 5 con lo strumento realmente usato. Togliere le frasi su "da questo punto in poi" e sul revisore terzo, oppure riformularle in modo neutro. I commenti `TODO` e `DA VERIFICARE` vanno tolti dallo zip.

## Importanti

1. **[05_modelli_uml.tex:48-52, 55-92 vs D3 UC01/UC02] Diagrammi di sequenza non coerenti con i casi d'uso del D3.**
   - UC01: il diagramma non ha il Server (attore secondario in D3). `GestoreAuth` verifica le credenziali, mentre D3 UC01 passo 4 dice che le verifica il server. Mancano l'alternativa 4a (credenziali errate) e la 1a (sessione già salvata). Il messaggio `esitoLogin(successo)` è l'unico esito.
   - UC02: il ramo "Connessione assente: Salvato solo in locale" (05:83-85) contraddice D3 UC02, che ha come precondizione "dispositivo connesso" e alternativa 5a "il gruppo non può essere salvato". → Il ramo deve dire che il salvataggio non è possibile e i dati inseriti restano.
   - UC02 usa `:AppUI` mentre gli altri usano `:AppClient`.

2. **[05_modelli_uml.tex:1186, 1060-1190] Diagramma di sequenza e diagramma delle classi non usano gli stessi nomi.**
   - Le legende dicono che le operazioni dei gestori "sono ricavate dai messaggi" di `:AppClient`. Ma `:AppClient` non compare mai come classe. Il diagramma delle classi ha 15 Gestori che i diagrammi di sequenza non nominano (solo UC01 usa `:GestoreAuth`).
   - I lifeline `:SensoriGPS`, `:Server`, `:Docente`, `:Destinatari` corrispondono a classi con nome diverso (`SensoriDispositivo`, `ServerCentrale`) o assenti.
   - Il diagramma delle classi mescola metodi di UI (`faiLogin`, `mostraGruppoCreato`, `premiPulsanteSOS`, `mostraStato`) e metodi di logica.
   → Scegliere una convenzione unica. Esempio: nei sequence usare `:GestoreSchede`, `:ServerCentrale`, `:SensoriDispositivo`; tenere nelle classi solo i metodi di logica e spostare quelli di UI in classi schermata.

3. **[02_architettura_di_sistema.tex:15, 18] Fatti tecnici senza fonte e non marcati `% DA VERIFICARE`.**
   - "servizi RESTful", "JSON" (02:23; in 04:12 il JSON è marcato, qui no), "LocationManager e SensorManager", "worker in background".
   - La frase "Come già stabilito nel D1 e nel D4" per Android 8.0 (API 26) è sbagliata: D1 non lo cita. La fonte è D3 (RNF-13) e D4 (Sezione 7).
   - D3 e D4 chiedono solo comunicazioni protette (RNF-12) e HTTPS. La tecnologia del server non è decisa in nessun deliverable; "server applicativo" resta generico.
   → Marcare tutto con `% DA VERIFICARE` o toglierlo. Correggere il rimando a D3/D4.

4. **[02_architettura_di_sistema.tex:15 vs 05:1214-1219] Stati dei dati incoerenti.**
   - La Sezione 2 dice che ogni elemento ha stato "Bozza, In coda, Sincronizzato". Il diagramma di stato di `SchedaRilevamento` ha "Bozza, In compilazione, In attesa di sincronizzazione, Sincronizzata, In modifica". Il diagramma delle classi ha `StatoScheda`. Lo stato "In coda" non compare in D3.
   → Usare gli stessi nomi dappertutto (quelli del diagramma di stato).

5. **[04_strutture_dati.tex:1-21] La Sezione 4 non contiene le strutture dati.**
   - Il titolo è "Progettazione delle strutture dati", ma 4.1 è il modello di condivisione dei dati e 4.2 è il modello di controllo. Entrambi sono parte della progettazione architetturale (slide 19-35).
   - Nessuna tabella o schema: entità persistenti Room, campi, chiavi, identificativi. Il diagramma delle classi della Sezione 5 è l'unico materiale utilizzabile, ma non è collegato.
   - 4.1: "Per gestire i due svantaggi principali del modello distribuito" non dice quali sono (le slide 23-24 non sono riassunte in `slide.md`). 4.2: l'affermazione che interrupt-driven sia "più complesso da validare" e pensato per sistemi real-time critici non ha fonte nelle slide riassunte.
   → Spostare 4.1 e 4.2 nella Sezione 3. Riempire la 4 con: entità persistenti, tabelle Room con chiavi e campi, schema JSON di scambio, strategia di versionamento (RF-12) e conflitti (UC12: "da definire"). Aggiungere un rimando al diagramma delle classi. Verificare l'affermazione sulle slide 33-34.

6. **[05_modelli_uml.tex:11, 15-20] Riferimento al D3 impreciso e testo di lavoro nel documento.**
   - "con riferimento alla sezione 2.2 del documento D3": la 2.2 del D3 è il diagramma dei casi d'uso, la 2.3 sono le descrizioni testuali che i sequence seguono. → "(D3, Sezione~2.3)".
   - Il testo introduttivo copia la teoria ("descrivono la logica di uno scenario...", `% 4 diagrammi:`, `(fondamentale!!)` nel commento, "La prima cosa da fare è individuare..." che è un'istruzione, non una descrizione del progetto). Ci sono 15 sequence ma il commento dice "4 diagrammi".
   → Una frase che spiega che c'è un diagramma per UC01-UC15, con riferimento alla Sezione 2.3 del D3, e perché lo scenario principale e le alternative sono nello stesso diagramma.

7. **[05_modelli_uml.tex: intestazioni, 1061, 1139, 1209, 1238, 1284, 1332] Struttura della Sezione 5 non conforme al resto del documento.**
   - C'è una sola sottosezione (5.1 Diagrammi di Sequenza). Classi, stati, componenti e deployment sono titoli in grassetto, quindi non appaiono nell'indice.
   - Nessuna `\caption`, nessuna numerazione di figura, nessun `\label` e nessun rimando dal testo ai diagrammi.
   - Titoli con trattini diversi (`–` negli UC, `--` negli altri) e con maiuscole diverse da quelle degli altri titoli.
   - Le 15 figure di sequenza sono a pagina verticale con `\resizebox{\textwidth}`: alcune hanno il testo molto piccolo.
   - Niente testo che spieghi cosa modella ciascun diagramma, in che relazione sta con i sottosistemi o con gli UC.
   → Sottosezioni 5.1 Sequenza, 5.2 Classi, 5.3 Stati, 5.4 Componenti, 5.5 Deployment. Una didascalia e un riferimento per ogni figura. Un paragrafo di 2-3 frasi all'inizio di ogni sottosezione. Per gli stati vale il caso: perché proprio `SchedaRilevamento` e `AvvisoSOS` (slide di UML sui diagrammi di stato).

8. **[05_modelli_uml.tex:1060, 1138, 1208, 1283, 1331] Leggibilità dei diagrammi.**
   - Il diagramma delle classi del dominio ha 5 colonne e 30 classi in una pagina A4 orizzontale: il testo è a `\scriptsize` ridotto da `adjustbox`. A 100% di zoom sul PDF le firme sono quasi illeggibili (visto nella pagina 22).
   - Pagina 24: la legenda del diagramma dei gestori finisce da sola su una pagina orizzontale (una riga di testo). → Accorciare la legenda o ridurre `max totalheight`.
   - Il footer di Sezione 5 (logo e "Ingegneria del Software 2026/2027...") nelle pagine orizzontali compare ruotato lungo il bordo. Nessuna pagina mostra il numero di pagina (il footer del format non lo prevede), quindi l'indice dà numeri a pagine non numerate. Verificare se il format lo richiede.
   → Dividere il diagramma delle classi in due o tre viste per sottosistema.

9. **[05_modelli_uml.tex:1030-1190] Dettagli di modello da correggere.**
   - `SchedaRilevamento.nomeSpecie: String` e la classe `Specie` non sono collegate da un'associazione.
   - `Report.dataUltimaSync` (e di nuovo in `CodaSincronizzazione`): attributo ripetuto, il significato nel report è quello del D3 UC13 3a, ma la proprietà appartiene alla sincronizzazione.
   - `Docente` e `Studente` sono classi vuote e `Utente` ha `password: String` (conservare la password sul client contraddice RNF-12 e RNF-17? Va almeno discusso).
   - `ServizioMeteo` compare sia come lifeline di UC05 sia come classe.
   - I diagrammi non mostrano le interfacce tra sottosistemi.

10. **[01_introduzione.tex:19, 6] Riferimenti scorretti nell'introduzione.**
    - "Seguendo le indicazioni del corso, il deliverable è organizzato in sei capitoli": le slide non danno un indice per il D5 (lo dice `slide.md`). L'organizzazione l'ha scelta il gruppo. → "Il documento è organizzato in sette sezioni."
    - 1.2: D0 è chiamato "Definizione dei gruppi di lavoro", nel D2 è "Proposta di progetto". → Usare il nome del D2.
    - 1.2 cita `2026_IS_10` e `2026_IS_11`: nessun file di appunti le riassume. Verificare che esistano.

11. **[main.tex:13-19, storico.tex] Stato del documento.** La Document History dice "Draft, Prima emissione, Tutto il team", data 02/12/2026. La scadenza è passata; la versione da consegnare va datata e marcata come finale.

## Minori

1. [01_introduzione.tex:10-14,21-26] Elenchi con etichetta in grassetto (`\textbf{D0 -- ...:}`, `\textbf{Capitolo 1 -- ...:}`) e grassetto in 02:4,6,17-23 (`\textbf{Client--Server}`, `\textbf{hardware}`, `\textbf{Room}`). Lo stile vieta il grassetto sparso. → Togliere il grassetto nei casi non di definizione.
2. [01_introduzione.tex:6] "Il lavoro traduce in soluzioni concrete le specifiche del Documento dei Requisiti": frase di apertura vuota. "il documento permette al docente di esaminare e valutare l'impostazione tecnica" è una chiusura senza contenuto. → Cancellare.
3. [02_architettura_di_sistema.tex:4] "pensata per lavorare senza problemi", "una situazione del tutto normale" sono registro colloquiale. → "pensata per funzionare anche senza rete".
4. [02_architettura_di_sistema.tex:4, 15] Frasi lunghe (la seconda frase di 2.1 supera le 70 parole, il terzo paragrafo ne ha cinque in un solo capoverso). → Spezzare.
5. [02_architettura_di_sistema.tex:20] Overfull hbox di 32 pt (`main.log:1002`): la riga con `\texttt{SensorManager}` esce dal margine. → `\sloppy` locale o riformulare.
6. [02_architettura_di_sistema.tex:9] Mancano riferimenti a "RF-19" per la giacitura: va bene; ma `RF-14` e `RF-09` sono usati come fonte del database Room: RF-09 parla di bozze, non di Room. → "(RF-08, RF-09)".
7. [04_strutture_dati.tex:19, 21] "Questa scelta riduce le dipendenze dirette tra componenti e favorisce l'accoppiamento lasco" è l'unica menzione della qualità, senza esempio; stesso vale per `RNF-01--RNF-03, RNF-05` messi in blocco senza dire quale soglia giustifica il broadcast.
8. [04_strutture_dati.tex:12-15] Commenti `TODO` e `DA VERIFICARE` residui; vanno tolti dallo zip prima dell'invio.
9. [05_modelli_uml.tex:13-20, 22] Refusi: "indentifica" (→ identifica), "Sezione Utenti:" isolato, "sezione 2.2" in minuscolo (→ "Sezione~2.3").
10. [05_modelli_uml.tex:22, 55, 94...] Titoli UC in grassetto con `\noindent\textbf{}` invece di `\subsubsection*`, e un diagramma (UC02) è in `center` mentre gli altri sono in `figure[H]`. → Uniformare.
11. [05_modelli_uml.tex: UC14] Colori dei lifeline incoerenti con gli altri diagrammi (`:SensoriGPS` e `:Server` grigi, `:Docente` arancione, mentre altrove arancione = Server e blu = attore).
12. [05_modelli_uml.tex:6-8, 1042-1057, 1268-1281] Macro e `\newcommand` definite dentro la sezione (`\providecommand`, `\cls`, `\rel`, `\cmp`, `\nodoD`). → Spostarle in `preambolo.tex`.
13. [preambolo.tex:46,122-123] Le librerie TikZ e i pacchetti `float` e `pdflscape` sono stati aggiunti nel preambolo condiviso. Va bene, ma controllare che D1-D4 che copiano lo stesso preambolo non ne abbiano bisogno.
14. [01_introduzione.tex:29-33] "Il team da questo punto in poi  adotta" (doppio spazio) e "sottoposta a controllo di coerenza da parte di Claude come revisore terzo": il nome dello strumento di revisione è un fatto dichiarato; va tenuto solo se il gruppo lo conferma e va riportato nella tabella degli errori.

## Tabella sezione, stato, cosa manca

| Sezione | Stato | Cosa manca |
|---|---|---|
| 1 Introduzione | Da correggere | Numerazione e struttura incoerenti con main.tex; promesse non mantenute; tabella degli errori AI vuota; riferimenti a D0, D1 e IS_10/IS_11 da sistemare; stile (grassetti, frasi di apertura) |
| 2 Architettura del Sistema | Da correggere (parziale) | Hardware e software ok e con codici RF/RNF esistenti. Mancano fonti o marcatura DA VERIFICARE per RESTful, JSON, API Android, worker; stati diversi dal diagramma; manca la scomposizione in sottosistemi promessa dall'introduzione; fonte Android 8 sbagliata |
| 3 Architettura software | Vuota | Sottosistemi e moduli (slide 14), strategia (17-18), diagramma gerarchico e a blocchi (15-16), modello dei dati e di controllo (20-35), funzionale o OO (36-41), architettura di riferimento (42-44) |
| 4 Strutture dati | Da correggere | Contiene il modello di condivisione e di controllo, non le strutture dati. Mancano entità e tabelle Room, schema JSON, chiavi e versionamento, collegamento al diagramma delle classi; contraddice la Sezione 5 (distribuito o repository) |
| 5 Modelli UML | Da correggere (la più completa) | 15 sequence, classi, 2 stati, componenti e deployment esistono e sono ben fatti. Mancano sottosezioni, didascalie, riferimenti, testo; incoerenze con D3 (UC01, UC02) e con l'introduzione (requisiti Bassa); nomi diversi tra sequence e classi; classi illeggibili; pagina quasi vuota; dichiarazione AI |
| 6 Interfaccia utente | Vuota | Schermate o wireframe di studente e docente, navigazione, RNF-09 e RNF-10 |
| 7 Qualità della progettazione | Vuota | Coesione (5 livelli) e accoppiamento per modulo con esempi del progetto |

## Copertura delle slide

| Punto (slide) | Dove nel documento | Stato |
|---|---|---|
| Architettura di sistema hw/sw (8, 56) | 2.1 | Presente, da correggere (fonti) |
| Architettura software: sottosistemi e moduli, definizioni (14) | Sezione 3 | Mancante |
| Diagramma gerarchico e a blocchi (15-16) | Component Diagram, 05:1283 (non collegato) | Parziale |
| Strategia top-down o bottom-up (17-18) | Sezione 3 | Mancante |
| Modello di condivisione dei dati (20-26) | 4.1 e 05:12 | Presente ma contraddittorio |
| Modello di controllo (27-35) | 4.2 | Presente, non coerente con i sequence |
| Scomposizione modulare, funzionale o OO (36-41) | Sezione 3 | Mancante |
| Architetture domain-specific (42-44) | Sezione 3 | Mancante (facoltativa) |
| Strutture dati (8, 56) | Sezione 4 | Mancante (solo diagramma classi in Sezione 5) |
| Modelli UML per i sottosistemi (8, 56) | Sezione 5 | Presente, da rifinire |
| Interfaccia utente (8, 56) | Sezione 6 | Mancante |
| Coesione e accoppiamento (45-55) | Sezione 7; una frase in 4.2 | Mancante |
| Uso dell'AI con revisione critica (IS_01 sl. 23) | 1.4, errori_ai.md | Incompleto |

## Giudizio sull'uso dell'AI (domanda 6)

Il registro `errori_ai.md` non supporta la dichiarazione di 1.4: è vuoto. Va compilato adesso, perché gli errori ci sono e il docente li cerca. Elenco già pronto, dalla lettura di questo giro:
- Sezione 1: "Seguendo le indicazioni del corso" (non esiste un indice del corso); D0 con nome diverso dal D2; sei capitoli invece di sette.
- Sezione 2: Android 8.0 attribuito a D1; stati "In coda"; RESTful, JSON, worker senza fonte.
- Sezione 4: modello distribuito contraddetto dalla Sezione 5 e da RF-07.
- Sezione 5: UC02 con salvataggio in locale contro D3 5a; UC01 senza server; modellati requisiti a priorità Bassa non dichiarati.

## Coerenza dei requisiti citati (domanda 3)

I codici `RF-01..RF-32`, `RNF-01..RNF-19` e `UC01..UC15` citati esistono nel D3. Nomi e uso sono corretti nei casi controllati: RF-01 autenticazione, RF-03 e RF-04 gruppi e permessi, RF-07 archivio, RF-08 offline, RF-09 bozze, RF-10 sincronizzazione, RF-11 controllo dati, RF-12 versionamento, RF-14 mappa offline, RF-16 GPS, RF-18 e RF-19 sensori, RF-22 e RF-23 note vocali e foto, RF-28 SOS; RNF-04 con almeno 70 utenti (D3 e D4). I titoli UC01-UC15 nella Sezione 5 coincidono con quelli del D3. Il conteggio "27 RF e 19 RNF" è coerente con D3 e D4. Il testo di 01:6 non spiega che RF-04 e RF-07 sono Alta solo nel D4 (nota nel `contesto.md`): non è un errore, ma va allineato al D3.

## Giudizio sintetico per sezione

- Sezione 1: da correggere.
- Sezione 2: da correggere (quasi ok).
- Sezione 3: vuota.
- Sezione 4: da correggere (contenuto fuori posto, strutture dati assenti).
- Sezione 5: da correggere (la più avanzata).
- Sezione 6: vuota.
- Sezione 7: vuota.

## Le cinque azioni in ordine di priorità

1. Scrivere le Sezioni 3, 6 e 7, che sono vuote. Sono tre dei sette punti richiesti dalle slide. Per la 3: definizioni, sottosistemi e moduli, strategia, diagramma a blocchi (riuso del Component Diagram), spostando qui 4.1 e 4.2. Per la 7: tabella coesione e accoppiamento per modulo con esempi del progetto. Per la 6: schermate studente e docente.
2. Decidere il modello dei dati (repository con repliche locali, oppure distribuito) e il modello di controllo, e riallineare 4.1, 4.2, la frase della Sezione 5 e i diagrammi. Riscrivere poi la Sezione 4 con le vere strutture dati (tabelle Room, schema JSON, chiavi, versionamento).
3. Correggere la struttura e l'introduzione: sette sezioni reali, numeri giusti, tolti il glossario inesistente e "Seguendo le indicazioni del corso", promesse allineate al contenuto.
4. Rifinire la Sezione 5: sottosezioni, didascalie e rimandi; UC01 e UC02 allineati al D3; stessi nomi di classi nei sequence e nelle classi; dichiarare o togliere i requisiti a priorità Bassa; diagramma delle classi in più viste leggibili; eliminare la pagina 24 quasi vuota e le macro dentro la sezione.
5. Compilare `errori_ai.md` e 1.4 con gli errori trovati, la dichiarazione per la Sezione 5 con lo strumento realmente usato, la marcatura `DA VERIFICARE` per i fatti senza fonte, poi togliere tutti i commenti `TODO` e `DA VERIFICARE` dallo zip e aggiornare la Document History.
