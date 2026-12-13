# Revisione D5 — intero documento — giro 3

Esito: DA CORREGGERE. Non pronto per la consegna (scadenza 02/12/2026, oggi 07/12/2026).

Stato in breve: la Sezione 3 è ancora vuota (8 righe di commento). Le Sezioni 6 e 7, vuote nel giro 2, ora hanno testo. Le Sezioni 4 e 5 sono migliorate solo nella forma (titolo della 4 corretto, pagine verticali). La 1, la 2 e la 5 hanno ancora quasi tutti i problemi del giro 2. Non ho ricompilato: ho letto `main.log`, il PDF (31 pagine) e le pagine 22 e 26 come immagine.

## Pagine del PDF (31): giustificate?

- 1-3: frontespizio, informazioni, indice.
- 4-7: Sezioni 1, 2 e 4 (testo).
- 8-21: 14 pagine di diagrammi di sequenza (UC01 è a fine p. 7).
- 22-28: 7 pagine di diagrammi UML (classi dominio, gestori 1/2 e 2/2, due stati, Component, Deployment).
- 29-31: Sezioni 6 e 7.

Le pagine in più rispetto al giro 2 (28 → 31) sono giustificate: sono le Sezioni 6 e 7 appena scritte e la divisione dei gestori in due pagine. Non ci sono `\begin{landscape}` residui nel file 05 (grep). Restano il pacchetto `pdflscape` nel preambolo, ora inutile, e `sezioni/05_modelli_uml.orizzontale.tex` nello scratchpad, fuori dalla consegna.

## Bloccanti

1. **[sezioni/03_architettura_software.tex:1-8] Sezione 3 vuota.** Mancano punti richiesti dalle slide e "Visti oggi" (attività 2):
   - definizioni di sottosistema e modulo (sl. 14);
   - scomposizione in sottosistemi e moduli con diagramma gerarchico e a blocchi (sl. 14-16). Il Component Diagram è a 05:1323 ma non è richiamato da nessuna parte;
   - strategia top-down o bottom-up (sl. 17-18);
   - scomposizione funzionale oppure object-oriented (sl. 36-41). Il diagramma delle classi suggerisce OO, ma non è dichiarato;
   - eventuale architettura di riferimento (sl. 42-44, facoltativa).
   → Scrivere la sezione: definizioni di sl. 14, tabella sottosistemi/moduli (i Gestori già presenti nelle classi), rimando al Component Diagram come diagramma a blocchi, una frase sulla strategia con motivazione, una sulla scelta OO con riferimento al diagramma delle classi.

2. **[01_introduzione.tex:19-27 vs main.tex:13-19] La struttura annunciata non coincide con il documento.**
   - L'introduzione annuncia sei capitoli (1 Introduzione, 2 Architettura del Sistema, 3 Modello dei Dati e del Controllo, 4 Modelli UML, 5 Progettazione dell'Interfaccia Utente, 6 Glossario).
   - `main.tex` ha sette sezioni: 3 Architettura software, 4 Modello dei dati e del controllo, 5 Modelli UML dei sottosistemi, 6 Progettazione dell'interfaccia utente, 7 Qualità della progettazione.
   - Quindi il "Capitolo 3" è la Sezione 4, il "Capitolo 4" è la 5, il "Capitolo 5" è la 6; il "Capitolo 6 Glossario" non esiste. La Sezione 3 e la 7 non sono annunciate. Si usa "Capitolo" per delle `\section`.
   → Correzione minima, senza imporre una scelta: sostituire in 1.3 la frase "Seguendo le indicazioni del corso, il deliverable è organizzato in sei capitoli:" con "Il documento è organizzato in sette sezioni:" e riscrivere l'elenco come: Sezione 1 Introduzione; Sezione 2 Architettura del sistema (ripartizione hardware e software); Sezione 3 Architettura software (sottosistemi, moduli, strategia); Sezione 4 Modello dei dati e del controllo; Sezione 5 Modelli UML dei sottosistemi; Sezione 6 Progettazione dell'interfaccia utente; Sezione 7 Qualità della progettazione (coesione e accoppiamento). Togliere la voce Glossario, oppure aggiungere la sezione (le slide non la chiedono). In alternativa, se si vuole tenere la struttura a sei capitoli, vanno unite 3 con 2 e 7 con 4 in `main.tex`: la scelta è del gruppo.

3. **[01_introduzione.tex:22-25 vs contenuto] Promesse non mantenute.**
   - Il "Capitolo 2" "scompone l'app nei suoi sottosistemi principali": la Sezione 2 non lo fa e la Sezione 3 è vuota.
   - Il "Capitolo 3" tratta "strutture dati locali e remote, schema relazionale, versionamento": la Sezione 4 contiene solo il modello dei dati e del controllo, senza schema relazionale.
   - Il "Capitolo 5" mostra "wireframe e percorsi di navigazione": nella Sezione 6 non c'è nessun wireframe, e in 06:29 c'è il segnaposto `% TODO: inserire la figura TikZ fig:navigazione-ruoli`. Il testo di 06:27-28 annuncia una navigazione per ruolo senza figura.
   - 01:4 elenca "le strutture dati" e "le schermate".
   → Riformulare le descrizioni delle sezioni in base a ciò che contengono (es. Sezione 4: "scelta del modello di gestione dei dati (repository, distribuito, macchina astratta) e del modello di controllo"). Per le schermate: o si inseriscono i wireframe, o si scrive "i principi e l'architettura di navigazione". Dato che le attività 4 e 5 sono "Next", l'una e l'altra scelta è accettabile se coerente.

4. **[04_modello_dati_controllo.tex:5 vs 05_modelli_uml.tex:13, 1343] Il modello di gestione dei dati è ancora contraddittorio.**
   - 4.1: "il sistema adotta un modello distribuito".
   - 05:13: "la struttura di scambio dati è un modello a Repository e il sistema è centralizzato".
   - Deployment (05:1343): "Database centralizzato, dati di tutti gli anni" sul server, e sul client ci sono le repliche locali Room.
   - Cosa è incoerente: le tre affermazioni non possono essere vere insieme. Il progetto reale è un ibrido (archivio centrale sul server più repliche locali con sincronizzazione), che le slide 23-24 definiscono "distribuito" solo se ogni sottosistema ha il proprio database. Qui i sottosistemi sono client e server, e il server ha un repository per tutti i gruppi e gli anni (RF-07, RF-03, RF-04).
   - Correzione minima senza imporre una scelta: o (a) in 05:13 sostituire la frase con "i diagrammi di sequenza mostrano l'interazione tra gli attori, l'applicazione client e il server centrale, come descritto nella Sezione~4", e nella 4.1 aggiungere una frase che dica che il server ospita l'archivio centrale (RF-07) e i dispositivi ne tengono una replica locale; oppure (b) cambiare 4.1 in modello a repository con cache locale. In ogni caso togliere da 05 la parola "centralizzato" riferita al sistema.

5. **[04_modello_dati_controllo.tex:14 vs diagrammi di sequenza] Modello di controllo non mostrato nei diagrammi.**
   - 4.2 dichiara controllo a eventi di tipo broadcast per GPS, sensori e rete. I 15 diagrammi di sequenza mostrano chiamate dirette da `:AppClient` (o `:AppUI`) al server e ai sensori: è controllo call-return.
   - L'ultimo capoverso di 4.2 ("call-return" per le operazioni sequenziali) concilia solo in parte, perché non dice quali diagrammi mostrano un evento.
   → Aggiungere in 4.2 una frase che dica quali diagrammi mostrano un evento (UC12, ritorno della rete; UC06, GPS; UC14, SOS), oppure dichiarare che nel progetto il controllo è prevalentemente call-return con eventi solo per sensori e rete, e che i sequence mostrano solo la parte call-return. L'affermazione "interrupt-driven pensato per sistemi real-time critici e più complesso da validare" (04:14) non è nelle slide riassunte: rimuoverla o verificarla sulle slide 33-34.

6. **[01_introduzione.tex:29-37, appunti/D5/errori_ai.md] La dichiarazione sull'uso dell'AI non soddisfa ancora la slide 23 di IS_01.**
   - `errori_ai.md` contiene ancora una sola riga: "Nessun errore registrato finora". Gli errori nel testo ci sono (vedi Importanti 3, 4, 7 e 8).
   - 1.4 non riporta nessun errore trovato né informazioni estratte.
   - 01:33 dice che nella Sezione 1 "la verifica ... non ha rilevato difformità": non è vero, perché la Sezione 1 ha ancora 6 capitoli annunciati contro 7 reali.
   - 01:31 contiene "Il team da questo punto in poi  adotta Gemini" (doppio spazio, frase interna) e "controllo di coerenza da parte di Claude come revisore terzo".
   - Nessuna dichiarazione per la Sezione 5 (diagrammi) né per le Sezioni 6 e 7 su quale strumento le ha prodotte.
   → Compilare `errori_ai.md` con almeno gli errori elencati in questo rapporto e in `revisione_2.md` (sezione "Giudizio sull'uso dell'AI"). Riportare in 1.4 una tabella "sezione / strumento / informazione estratta / errore o allucinazione / correzione". Togliere "da questo punto in poi" e togliere la frase sulla Sezione 1 finché non è vera.

7. **[05_modelli_uml.tex:11] Rimando al D3 sbagliato.** "con riferimento alla sezione 2.2 del documento D3": nel D3 la 2.2 è il Diagramma dei casi d'uso, mentre le descrizioni testuali dei UC01-UC15 che i sequence seguono sono nella 2.3 (verificato: `D3/sezioni/02_modelli.tex`, `\subsection{Descrizione dei casi d'uso}`). → "(D3, Sezione~2.3)". Non risolto dal giro 2.

## Importanti

1. **[05_modelli_uml.tex:10-20] Testo introduttivo della Sezione 5 ancora di lavoro.** Restano `% 4 diagrammi:`, `(fondamentale!!)`, la teoria copiata ("descrivono la logica di uno scenario...", "La prima cosa da fare è individuare..."), "indentifica" (refuso) e "Sezione Utenti:" isolato (riga 19). I diagrammi sono 15, non 4. → Una frase su cosa c'è in ogni sottosezione, con riferimento a D3, Sezione~2.3.
2. **[05_modelli_uml.tex: struttura] Una sola sottosezione.** 5.1 Diagrammi di Sequenza è l'unica `\subsection`. Classi, stati, Component e Deployment sono titoli in grassetto con `\noindent\textbf{}` (righe 1062, 1128, 1159, 1202, 1232, 1278, 1325) e non compaiono nell'indice. Nessuna `\caption`, nessun `\label`, nessun rimando dal testo (grep: 0). → 5.2 Classi, 5.3 Stati, 5.4 Componenti, 5.5 Deployment; una didascalia e un rimando per figura; due righe all'inizio di ogni sottosezione che dicano cosa si vede e perché (per gli stati: perché `SchedaRilevamento` e `AvvisoSOS`).
3. **[02_architettura_di_sistema.tex:18] Rimando sbagliato.** "Come già stabilito nel D1 e nel D4" per Android 8.0 (API 26): il D1 non lo cita (grep su D1: nessuna occorrenza). Il D3 ha RNF-13 "Android 8"; "API 26" non compare in nessun deliverable. → "Come da RNF-13 (D3)" e marcare "(API 26)" con `% DA VERIFICARE`, o toglierlo.
4. **[02_architettura_di_sistema.tex:15,23] Fatti tecnici senza fonte e non marcati.** "servizi RESTful", "JSON", "worker in background", "LocationManager e SensorManager". Room, SQLite, osmdroid e MapLibre sono in D1 e D2 (ok). In D1-D4 non c'è né REST né JSON; il D3 chiede solo comunicazioni protette. → Marcare con `% DA VERIFICARE` o attribuire alle scelte del gruppo. Stessa cosa per 04:9 (schema JSON, marcato nel giro 2 ma ora senza il commento).
5. **[02:15, 06:23 vs 05:1214-1219] Stati dei dati ancora incoerenti.** 02:15 e 06:23 usano "Bozza, In coda, Sincronizzato". Il diagramma di stato di `SchedaRilevamento` usa "Bozza, In compilazione, In attesa di sincronizzazione, Sincronizzata, In modifica". "In coda" non è in D3. → Usare gli stessi nomi in tutto il documento.
6. **[05_modelli_uml.tex: UC01, UC02] Sequence non coerenti con il D3.** UC01 non ha il Server (D3 UC01 passo 4) e manca la 4a (credenziali errate); UC02 ha il ramo "Connessione assente: Salvato solo in locale" mentre il D3 UC02 ha la 5a "il gruppo non può essere salvato"; UC02 usa `:AppUI` e gli altri `:AppClient`. Non risolto.
7. **[05_modelli_uml.tex: sequence vs classi] Nomi diversi.** I lifeline `:AppClient`, `:Server`, `:SensoriGPS` non corrispondono alle classi (`ServerCentrale`, `SensoriDispositivo`, 15 Gestori non nominati nei sequence); metodi di UI (`faiLogin`, `mostraStato`, `premiPulsanteSOS`) nei Gestori. Le legende affermano che le operazioni sono "ricavate dai messaggi" di `:AppClient`. Non risolto.
8. **[05_modelli_uml.tex, UC13, UC15, classi, deployment vs 01:6] Requisiti dichiarati fuori ambito ma modellati.** 01:6 lascia fuori `RF-17`, `RF-20`, `RF-24`, `RF-27`, `RF-31`. La Sezione 5 modella `Conversazione`, `Messaggio`, `GestoreChat` (UC15, RF-27), `ServizioMeteo` e `ParametriAmbientali` (RF-20), `Annotazione` (RF-24), `AssistenteLLMLocale` (RF-31; deployment: "Servizio meteo" a 05:1325+). La 06 cita anche `RF-26`, ok. → Una nota o uno stereotipo `«opzionale»` sugli elementi, o una frase in 01 che dica che sono modellati ma non implementati. Non risolto.
9. **[07_qualita_della_progettazione.tex:7-22] Sezione 7: esempi parziali, non per modulo.**
   - La coesione cita tre livelli (funzionale, sequenziale, di comunicazione) con esempi presi dal progetto: bene. Ma gli esempi sono nomi generici ("il modulo di acquisizione delle coordinate GPS", "modulo dedicato alla gestione degli allegati") e non i nomi dei moduli del diagramma delle classi (`GestoreRilevamento`, `GestoreMateriali`, `GestoreSincronizzazione`, ecc.). Il modulo "ricerca locale delle specie" non ha un gestore corrispondente nel diagramma? (verificare: se non c'è, l'esempio non è riconducibile al modello).
   - L'accoppiamento (07:14-22) è descritto solo in astratto: "decentralizzazione degli stati" e "passaggio di parametri ed eventi" senza un esempio di coppia di moduli lasca e uno di coppia stretta. Il riferimento alle slide 52-55 va bene, ma manca l'applicazione. Il legame con 4.2 è solo "eventi broadcast", che vedi sopra (Bloccante 5).
   → Una tabella "modulo / livello di coesione / accoppiamento" con 5-6 moduli presi dal diagramma delle classi, ad esempio `GestoreSincronizzazione` (funzionale), `GestoreSchede` verso `ServizioMeteo` (accoppiamento da giustificare).
10. **[06_interfaccia_utente.tex:7,23, 29] Fatti non verificabili e segnaposto.**
    - "7 ± 2 unità", "circa l'8% degli uomini e lo 0,5% delle donne" (daltonismo), "barra di navigazione ... quattro sezioni" e "tutorial interattivo": non sono in slide né D1-D4 (D3 ha RNF-09 per il tutorial, ma non per il formato). I numeri sono noti dalla letteratura ma vanno marcati `% DA VERIFICARE` o con la fonte. La "barra con quattro sezioni" non si vede da nessuna parte.
    - 06:29: `% TODO` per la figura di navigazione e nessuna schermata per studente e docente. La Sezione 6 è "Next" per le slide, quindi non è bloccante, ma l'introduzione la annuncia con wireframe.
    - La slide 56 non spiega l'interfaccia utente. Il blocco 6.1 sembra un riuso di lezioni di usabilità non presenti in `slide.md`. Va dichiarata la fonte.
11. **[main.tex, storico.tex] Document History.** Da verificare: stato "Draft", data 02/12/2026, scadenza passata. La versione consegnata va datata e marcata come finale.

## Minori

1. [01_introduzione.tex:4, 6] Frase di apertura vuota ("Il lavoro traduce in soluzioni concrete le specifiche") e chiusura senza contenuto ("permette al docente di esaminare e valutare"). 01:6 non cita che RF-04 e RF-07 sono Alta solo nel D4.
2. [01_introduzione.tex:10-15, 21-26] Etichette in grassetto negli elenchi; D0 chiamato "Definizione dei gruppi di lavoro" mentre il D2 lo chiama "Proposta di progetto"; D2 chiamato "Piano di Progetto" (verificare il titolo nel D2); `2026\_IS\_10` e `2026\_IS\_11` non hanno appunti riassuntivi (controllare che esistano).
3. [01_introduzione.tex:34-37] Quattro righe di commento `TODO` e `DA VERIFICARE` da togliere prima dello zip. Idem 03:2-8, 06:29, 05:2-5.
4. [02_architettura_di_sistema.tex:4] Registro colloquiale: "senza problemi", "una situazione del tutto normale". → "pensata per funzionare anche senza rete".
5. [02_architettura_di_sistema.tex:4, 15] Frasi lunghe (oltre 60 parole). Il capoverso di 02:15 è unico, con 5 frasi.
6. [02_architettura_di_sistema.tex:20-21] Overfull hbox di 32 pt (`main.log:1002`): riga con `\texttt{SensorManager}`. → riformulare o `\sloppy`.
7. [02_architettura_di_sistema.tex:15] `RF-14` citato per mappe e `RF-09` per Room: RF-09 sono le bozze. → "(RF-08, RF-09)".
8. [02, 04, 06] Grassetto sparso (`\textbf{Client--Server}`, `\textbf{Room}`, `\textbf{distribuito}`, `\textbf{broadcast}`). Lo stile lo vieta fuori dalle definizioni.
9. [04_modello_dati_controllo.tex:7] "i due svantaggi principali del modello distribuito" non sono nominati nel testo (le regole dopo sì: contratto comune ed identificativi univoci). → Nominarli prima. Righe 11-12: manca la riga vuota tra l'elenco e `\subsection`.
10. [main.log:1046] `Overfull \vbox (18.4 pt)` vicino a pagina 18-19 (UC12/UC13): una figura sfora l'altezza di circa 6 mm. Non è visibile ma è da risolvere con un `max totalheight`.
11. [05_modelli_uml.tex: pagina 26] Il diagramma di stato di `AvvisoSOS` occupa metà pagina: p. 26 è quasi vuota per metà. Pagina 8 contiene solo UC02. Accettabile; si può accorpare i due stati in una pagina riducendo `max totalheight` di `SchedaRilevamento` da 0.78 a 0.5.
12. [preambolo.tex:61-71, 123] Il footer ha solo logo e "Ingegneria del Software 2026/2027 – docente: prof. Agostino Cortesi": nessun numero di pagina, in nessuna pagina (ora tutte verticali, quindi il problema della rotazione è risolto). L'indice dà numeri a pagine non numerate. Verificare se il format lo richiede: in caso contrario, aggiungere `\fancyfoot[R]{\thepage}`.
13. [preambolo.tex:123] `pdflscape` non serve più (nessun `landscape` in 05). Rimuoverlo.
14. [05_modelli_uml.tex:6-8, 1042-1057, 1268-1281] Macro `\providecommand`, `\cls`, `\rel`, `\cmp` dentro la sezione: spostarle nel preambolo.
15. [05_modelli_uml.tex: titoli] Trattini diversi (`–` e `--`), titoli UC con `\noindent\textbf{}` invece di `\subsubsection*`, UC02 in `center` e gli altri in `figure[H]`.
16. [05_modelli_uml.tex: UC14] Colori dei lifeline diversi dagli altri sequence.
17. [05_modelli_uml.tex: classi, pag. 22] Con 4 colonne il diagramma delle classi del dominio è leggibile a schermo, ma il testo è molto piccolo in stampa A4 (come i sequence ridotti con `\resizebox`).

## Tabella: punti di revisione_2.md

| Punto del giro 2 | Risolto? | Note |
|---|---|---|
| B1 Sezioni 3, 6, 7 vuote | Parziale | 6 e 7 scritte; 3 ancora vuota. In 6: manca la figura di navigazione (TODO) |
| B2 Struttura dichiarata ≠ reale | No | Ancora sei capitoli, glossario inesistente, Sezioni 3 e 7 non annunciate |
| B3 Promesse non mantenute | No | Schema relazionale, wireframe, sottosistemi ancora promessi e assenti |
| B4 Contraddizione repository/distribuito | No | 4.1 distribuito, 05:13 repository e centralizzato, deployment con database centrale |
| B5 Requisiti a priorità Bassa modellati | No | Nessuna nota o stereotipo |
| B6 AI e `errori_ai.md` | No | Registro vuoto, frasi interne ancora presenti |
| I1 Sequence UC01/UC02 vs D3 | No | |
| I2 Nomi sequence vs classi | No | |
| I3 Fatti senza fonte nella Sezione 2 | No | Android 8 attribuito a D1 ancora errato |
| I4 Stati dei dati incoerenti | No | Ora anche in 06:23 |
| I5 Sezione 4 senza strutture dati | Parziale | Titolo cambiato in "Modello dei dati e del controllo", ora coerente con le slide 20-26 (tabelle Room non richieste). Restano Bloccanti 4 e 5 |
| I6 Rimando "sezione 2.2 del D3" e testo di lavoro | No | |
| I7 Una sola sottosezione, niente didascalie | No | |
| I8 Leggibilità dei diagrammi, pagine orizzontali | Sì (in gran parte) | Pagine verticali, classi su 4 colonne, gestori in 2 pagine, niente landscape. Resta p. 26 mezza vuota |
| I9 Dettagli di modello (`nomeSpecie`, password, ecc.) | No | Non ricontrollato nei dettagli |
| I10 Riferimenti scorretti nell'introduzione | No | Ancora "Seguendo le indicazioni del corso", D0, `IS_10`/`IS_11` |
| I11 Document History | Non verificato | |
| Nuovo: Sezione 7 senza esempi per modulo | Nuovo | Importante 9 |
| Nuovo: Sezione 6 con fatti non verificabili e TODO | Nuovo | Importante 10 |

## Tabella: sezione, stato, cosa manca

| Sezione | Stato | Cosa manca |
|---|---|---|
| 1 Introduzione | Da correggere | Struttura a 6 capitoli contro 7 sezioni; glossario inesistente; promesse non mantenute; 1.4 senza errori; `errori_ai.md` vuoto |
| 2 Architettura del sistema | Da correggere (quasi ok) | Fonti di REST/JSON/worker/API 26; rimando D1; stati dei dati; stile e overfull |
| 3 Architettura software | Vuota | Definizioni (sl. 14), sottosistemi e moduli, diagramma gerarchico e a blocchi, strategia (17-18), OO o funzionale (36-41) |
| 4 Modello dei dati e del controllo | Da correggere | Contraddizione con 05 e deployment; broadcast non mostrato; affermazioni su interrupt non verificate |
| 5 Modelli UML | Da correggere | Sottosezioni, didascalie, rimandi, rimando D3 2.3, testo di lavoro, UC01/UC02, nomi, requisiti Bassa |
| 6 Interfaccia utente | Parziale (è "Next") | Figura di navigazione e schermate; fatti non verificabili |
| 7 Qualità della progettazione | Parziale | Tabella per modulo con nomi del diagramma delle classi; esempi di accoppiamento |

## Copertura delle slide

| Punto (slide) | Dove nel documento | Stato |
|---|---|---|
| 1. Architettura di sistema hw/sw (8, 56) | 2.1 | Presente, da correggere (fonti) |
| 2. Sottosistemi e moduli, definizioni (14) | Sezione 3 | Mancante |
| 2. Diagramma gerarchico e a blocchi (15-16) | Component Diagram 05:1323, non richiamato | Parziale |
| 2. Strategia top-down o bottom-up (17-18) | — | Mancante |
| 2. Modello di condivisione dei dati (20-26) | 4.1 | Presente, contraddittorio con 05 |
| 2. Modello di controllo (27-35) | 4.2 | Presente, non coerente con i sequence |
| 2. Funzionale o OO (36-41) | — | Mancante |
| 2. Architetture domain-specific (42-44) | — | Mancante (facoltativa) |
| 3. Strutture dati (sl. 20-26 della lezione) | Sezione 4 | Coperto dal modello dei dati; Room e JSON facoltativi |
| 4. UML (Next) | Sezione 5 | Presente, da rifinire |
| 5. Interfaccia utente (Next) | Sezione 6 | Presente senza figure |
| Coesione (45-51) | 7, Coesione dei moduli | 3 livelli su 5 con esempi generici |
| Accoppiamento (52-55) | 7, Accoppiamento | Solo in astratto |
| Uso dell'AI (IS_01 sl. 23) | 1.4 e `errori_ai.md` | Incompleto |

## Fatti e codici

I codici citati in 06 e 07 (RF-06, RF-09, RF-11, RF-12, RF-13, RF-16, RF-19, RF-22, RF-23, RF-26, RF-28, RF-32; RNF-02, RNF-03, RNF-09, RNF-10, RNF-17, RNF-18) esistono nel D3 con significato coerente; RNF-02 ≤ 2 secondi e RNF-03 offline corrispondono. Nessun nuovo codice inventato. Room, SQLite, osmdroid e MapLibre sono in D1 e D2.

## Giudizio finale

Il documento non è consegnabile. Resta vuota una sezione richiesta dalle slide (3), la struttura annunciata contraddice quella reale, il modello dei dati è raccontato in tre modi diversi e l'uso dell'AI non è documentato. Le correzioni di forma (pagine verticali, titolo della Sezione 4) vanno bene. Le Sezioni 6 e 7 sono un buon inizio ma vanno agganciate al progetto. Per passare a ACCETTABILE bastano le azioni 1-3 sotto, più la correzione dei rimandi.

## Le cinque azioni in ordine di priorità

1. Scrivere la Sezione 3 (definizioni di sl. 14, tabella sottosistemi/moduli ricavata dai Gestori, rimando al Component Diagram, strategia, scelta OO).
2. Riallineare 1.3 alle sette sezioni reali (testo proposto nel Bloccante 2), togliere il glossario e correggere le promesse di 1.1 e 1.3.
3. Rendere coerenti 4.1, 4.2, 05:13 e il deployment (archivio centrale con repliche locali; dire in quali diagrammi compaiono gli eventi) e correggere il rimando "D3, Sezione~2.3".
4. Compilare `errori_ai.md` e la sottosezione 1.4 con gli errori reali, rimuovere "da questo punto in poi" e la frase sulla Sezione 1 senza difformità.
5. Rifinire la Sezione 5 (sottosezioni, didascalie, rimandi, testo introduttivo, UC01/UC02, requisiti a priorità Bassa) e la 7 (tabella per modulo con nomi del diagramma delle classi); poi togliere tutti i `TODO` e `DA VERIFICARE` e rimuovere `pdflscape`.
