# Slide 2026_IS_08 (1).pdf (+ 2026_IS_01-1.pdf sl. 14, 15, 23) — cosa chiede il docente per D4

Nota: il PDF IS_08 ha 46 slide. Il D4 non è descritto in IS_01 (sl. 14-15 parlano di D0 e D1).

## Struttura richiesta del documento
Slide 46, "Il Piano di Testing. Il documento deve descrivere:"
1. Le tecniche di testing che si vogliono usare
2. I criteri che saranno utilizzati per la scelta dei casi di test
3. Modalità di verifica dei singoli requisiti
4. Schedule del testing: tempo e risorse allocate
5. Procedure di registrazione dei test
6. Requisiti hardware e software per questa attività
7. Vincoli che condizionano il testing

Regole generali (IS_01):
- sl. 14: "Questo (e tutti gli altri deliverables) dovranno essere consegnati sia in pdf che nel formato sorgente (.docx, .tex,…)". "Utilizzate il format per le consegne che trovate su Moodle." "E' sufficiente che la consegna sia fatta da un unico membro del team (sempre lo stesso!)".
- sl. 15 (riferito a D1, stessa logica): "Il deliverable dovrà essere conforme al format fornito ed essere consegnato sia in pdf che in formato sorgente".
- sl. 23 (AI nei deliverables): "Siete incoraggiati ad utilizzare strumenti di AI come Chat-GPT, Claude, NotebookLM, ma a farlo in modo corretto, ovvero: a) identificando prima gli obiettivi e le modalità di utilizzo di tali strumenti; b) riportando nei documenti di progetto sia l'informazione estratta che i risultati della vostra revisione critica e della individuazione e correzione di errori (in particolare le «allucinazioni» identificate e corrette)".

## Contenuti per sezione

### Introduzione / definizioni (materiale teorico utile, non richiesto come sezione)
- Errore (umano): "incomprensione umana nel tentativo di comprendere o risolvere un problema, o nell'uso di strumenti" (sl. 4). La causa.
- Difetto (fault o bug): "Manifestazione nel software di un errore umano, e causa del fallimento del sistema nell'eseguire la funzione richiesta" (sl. 4). Il luogo.
- Malfunzionamento (failure): "incapacità del software di comportarsi secondo le aspettative o le specifiche"; "ha una natura dinamica: accade in un certo istante di tempo e può essere osservato solo mediante esecuzione" (sl. 4). L'evento. Esempio raddoppia() con y = x*x (sl. 5).
- Obiettivo (sl. 6): "scoprire e localizzare i difetti", "provocando" malfunzionamenti; "Il testing serve a dimostrare la presenza di difetti per poterli correggere, ma non può dimostrare l'assenza di difetti!"
- Testing esaustivo impossibile: esempio 5^20 esecuzioni, 1 ms/test = 3.170 anni (sl. 7).
- Dati di test: "L'insieme di input che devono essere definiti per testare il sistema". Casi di test: "L'insieme di input per testare il sistema e gli output attesi in corrispondenza di questi input". Esempio somma: dati {(0,0),(1,3),(2,2)}; casi {<(0,0),0>,<(1,3),10>,<(2,2),8>} (sl. 8).
- Modello a V: corrispondenza tra progettazione/sviluppo e testing/validazione; dal documento dei requisiti si possono già determinare le procedure di collaudo (acceptance testing); stessa corrispondenza per progettazione architetturale e dei singoli moduli (sl. 3).
- Scopo/numeri (sl. 2): Black-box "50% dei difetti"; White-box "fino al 80% dei difetti legati alla logica".

### 1. Tecniche di testing
- Due strategie (sl. 11): Black-box (funzionalità esterne, tester senza accesso al codice, valuta comportamento funzionale) e White-box (codice sorgente e logica interna, piena visibilità, copertura del codice).
- Black-box: principi (sl. 12): indipendenza dalla struttura interna; focus su input/output; casi di test basati sui requisiti funzionali; rilevamento errori; massimizzazione copertura scenari. Schema sl. 13.
- Strategie Black-box (sl. 14): Equivalence Partitioning ("Dividere l'input in classi di equivalenza", "Ridurre il numero di casi di test"); Boundary Value Analysis ("Testare i valori limite", comportamento ai limiti dei range); Pairwise Testing (la slide scrive "Testare tutte le possibili combinazioni di input").
- Esempio Equivalence partitioning su procedure Search (sl. 15-18): criteri di partizione (array un solo elemento / almeno due; chiave presente / assente) -> tabella ARRAY/CHIAVE (un solo elemento presente/assente; più elementi primo/ultimo/in mezzo/assente) -> casi di test con colonne ARRAY, CHIAVE, OUTPUT (es. [17], 17, (Found,0)).
- Metodi/strumenti (sl. 19): Testing Funzionale e Non Funzionale; strumenti Selenium (web), Postman (API), JMeter (prestazioni), SoapUI (SOAP/REST); approccio collaborativo (stakeholder, team di sviluppo).
- Vantaggi/limiti Black-box (sl. 20-21): dipende dalla qualità dei requisiti, non vede difetti di logica, scenari complessi difficili.
- White-box (sl. 22): analisi codice sorgente, copertura dei comandi, testing delle condizioni, percorsi di esecuzione.
- Coperture con esempio (programma x,y: if x>0 then x:=x+10; y:=y/x) :
  - Copertura delle istruzioni, sl. 23: S = {(x=20, y=30)} "soddisfa il criterio".
  - Copertura delle decisioni, sl. 24: S = {(x=20,y=30),(x=-3,y=100)}.
  - Copertura dei valori critici (condizioni delle istruzioni condizionali), sl. 25: S = {(20,30),(-3,100),(x=0,y=-5)} "soddisfa il criterio e rileva l'errore".
  - Copertura dei cammini, sl. 26-27: S={(10,5),(0,-3),(5,0)} copre comandi, decisioni e valori ma non il cammino "then...then" (10,0) che genera il malfunzionamento. "Il criterio di scelta dei test cases deve quindi avere almeno un test per ogni cammino possibile nel diagramma di flusso del programma".
- Vantaggi/limiti White-box (sl. 28-29), differenze Black vs White (sl. 30).
- Test di regressione (sl. 31): verifica che le modifiche "non abbiano introdotto nuovi difetti o causato regressioni"; riesecuzione dei test, manuale o automatica; strategie: selezione dei casi più critici, automatizzazione dei test ripetitivi, testing continuo nello sviluppo agile.
- Verifica statica (sl. 32): "verificare la corrispondenza tra un sistema software e la sua specifica senza eseguire il codice"; analisi automatica o manuale dei listati; >60% errori con ispezione informale, >90% con tecniche formali; scopre errori presto.
- Inspection (sl. 33): lettura mirata del codice; attori diversi da chi ha sviluppato; strategia error guessing; codice e documentazione forniti prima al team; team di "almeno 4 persone": autore, lettore, ispettore, moderatore (prende nota degli errori). Checklist d'esempio Java (sl. 34-35): 10 categorie (Variable and Constant Declaration VC, Function Definition FD, Class Definition CD, Computation/Numeric CN, Comparison/Relational CR, Control Flow CF, Input-Output IO, Module Interface MI, Comment CM, Packaging LP), 49 domande.
- Walk-Through (sl. 36): "lettura critica", gruppi misti ispettori/sviluppatori, percorrere il codice simulandone l'esecuzione.
- Inspection vs Walk-through (sl. 37): affinità (desk-test, contrapposizione programmatori/verificatori, documentazione formale); Inspection basata su errori presupposti (checklist) e più rapida; Walkthrough basato sull'esperienza dei verificatori e più collaborativo.
- Requisiti non funzionali (sl. 38-44):
  - Usabilità (38): valutazione heuristic, test con utenti, eye tracking; metriche: tempo di completamento, tasso di successo, errori utente; strumenti: registrazione sessioni, questionari di soddisfazione, heatmaps.
  - Sicurezza (39): tool di analisi statica del codice, penetration testing, test di autenticazione e autorizzazione.
  - Interoperabilità (40): sistemi operativi, browser (web app), versioni dispositivi mobile, risoluzioni schermo, configurazioni hardware.
  - Robustezza (41): test di sovraccarico, di saturazione; obiettivi stress test; strumenti JMeter, LoadRunner, StressStimulus; metriche: tempo di risposta, tasso di errori, utilizzo risorse.
  - Affidabilità (42): vari ambienti operativi, condizioni d'uso, compatibilità, monitorare le prestazioni nel tempo, test di regressione.
  - Scalabilità (43): limiti, max utenti, transazioni, colli di bottiglia, metriche (tempo di risposta, throughput), criteri di accettazione, test di carico e stress.
  - Globalizzazione (44): localizzazione linguistica, adattabilità culturale, formattazione (date, numeri, valute), simulazione ambienti globali.

### 2. Criteri di scelta dei casi di test
- "Come selezionare i dati di test? Serve un criterio!" (sl. 9). Criterio C affidabile: "i test selezionati da C producono lo stesso risultato". Criterio C valido: "qualora il programma non sia corretto, esiste un test T selezionato dal criterio C che ha successo (ovvero fa emergere un'anomalia del programma)". Esempi su raddoppia: {0,2} affidabile non valido; coppie in {0..4} valido non affidabile; triple valido e affidabile.
- Goodenough-Gerhart (sl. 10): se esiste C affidabile e valido e T selezionata da C non ha successo, P è corretto. Dijkstra: per programmi non triviali non esiste un criterio sia affidabile che valido; "dobbiamo puntare a questi due obiettivi sapendo di non poter raggiungerli".
- Criteri concreti citati: equivalence partitioning, boundary value (sl. 14); coperture istruzioni/decisioni/valori critici/cammini (sl. 23-27); regressione: "Selezione dei casi di test più critici" (sl. 31); error guessing/checklist (sl. 33).

### 3. Modalità di verifica dei singoli requisiti
- Nessuna slide dedicata. Materiale correlato: Black-box "casi di test creati in base ai requisiti funzionali" (sl. 12); requisiti non funzionali con metodi e metriche (sl. 38-44); verifica statica (sl. 32-37); acceptance testing derivabile dai requisiti (sl. 3).

### 4. Schedule del testing
- Solo il titolo (sl. 46): "tempo e risorse allocate". Nessun dettaglio.

### 5. Procedure di registrazione dei test
- Slide 45 (solo immagine, vista): "Ogni caso di test, indipendentemente dalla sua tipologia, dovrebbe essere descritto quanto meno dai seguenti campi":
  - Numero Identificativo
  - Descrizione (può indicare anche la funzionalità che si va testando)
  - Precondizioni (asserzioni che devono essere verificate affinché il test possa essere eseguito)
  - Valori di Input
  - Asserzioni di Output Attese (indicati dall'oracolo; nei casi più semplici consistono di valori di output attesi)
  - Postcondizioni Attese (asserzioni assimilabili agli output ma verificabili su risorse: db/file/altri device/etc)
- "All'atto dell'esecuzione del test, verranno aggiunti i seguenti campi": Output riscontrati; Postcondizioni riscontrate; Esito: "Positivo - successo (cioè malfunzionamento - fail rilevato) se almeno un'asserzione relativa ad output o postcondizioni non è riscontrato"; "Negativo altrimenti".
- Tabella a intestazione (sl. 45): TC | Precond | Input | Output Attesi | Output Riscontrato | PostCond | Esito | Priorità.

### 6. Requisiti HW/SW
- Nessuna slide dedicata. Solo titolo (sl. 46). Spunti: strumenti citati (sl. 19, 38, 41); configurazioni hardware/OS/browser/dispositivi per interoperabilità (sl. 40).

### 7. Vincoli
- Solo titolo (sl. 46): "Vincoli che condizionano il testing". Nessun dettaglio. Spunto: il testing esaustivo non è praticabile (sl. 7).

## Convenzioni e definizioni da rispettare alla lettera
- "Un'attività di test ha successo se porta il programma ad esibire i possibili malfunzionamenti (se non li trova, è inutile!)" (sl. 6).
- "Un test ha successo SE permette di rilevare un errore." (sl. 6)
- Esito positivo = fail rilevato (sl. 45): coerente con la definizione di successo; la colonna Priorità è nella tabella (sl. 45).
- Consegna in pdf + sorgente, format Moodle (IS_01 sl. 14); uso AI dichiarato e revisionato (IS_01 sl. 23).

## Punti che le slide citano senza spiegare
- Schedule (tempo e risorse), requisiti HW/SW, vincoli, modalità di verifica dei singoli requisiti (sl. 46): solo elenco.
- Pairwise Testing (sl. 14): una riga, nessun esempio.
- "Procedure di registrazione dei test" (sl. 46): spiegata solo dal formato del caso di test (sl. 45); oracolo, priorità (scala) non definiti.
- Il significato delle fonti statistiche (50%, 80%, 60%, 90%) non è motivato (sl. 2, 32).

Riepilogo: slide lette 46 (IS_08) + 3 (IS_01: 14, 15, 23). Slide solo immagine/poco testo in IS_08: 4, 23, 24, 25, 34, 35, 45 (più 3, 5 con diagrammi e 26-27 con codice, non renderizzate perché il testo bastava): 7 guardate. Di IS_01 ho guardato la 23.
