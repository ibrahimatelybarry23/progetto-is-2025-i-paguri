# Contesto del progetto e skill per scrivere i deliverable

Documento da incollare all'inizio di una chat con l'LLM scelto dal gruppo (Gemini).
Aggiornato al 01/12/2026. Il revisore terzo è Claude (vedi la sezione 7).

## 1. Il progetto

- Corso di Ingegneria del Software 2026/2027, Università Ca' Foscari Venezia.
- Gruppo "I paguri". App Android in Java per il Laboratorio in Campo: studenti e docenti raccolgono rilevamenti all'aperto (GPS, foto, note vocali, giacitura con i sensori), anche senza rete, e li sincronizzano con un server.
- Team: Ibrahima Tely Barry (Referente di Progetto, su GitHub "ibra"), Damiano Scarpa (GitHub damIaPo), Claudia Cogoni (GitHub claudia610), Nicola Sossai, Taj Uddin (nel D2 ha "testing e Quality Assurance"). Il D2 descrive una struttura paritetica, senza ruoli rigidi.
- Ogni deliverable è un documento LaTeX in `consegna/Dx_I_paguri/`, consegnato su Moodle come PDF più sorgenti (zip).
- Cartella di lavoro locale: `/Users/ibrabarry/Desktop/Format_Progetto_IS_2025`. Il repository è su GitHub, ramo `main`.

## 2. Calendario

| Dx | Documento | Scadenza |
|---|---|---|
| D0 | Gruppi di lavoro | 08/10/2026 |
| D1 | Studio di fattibilità | 16/10/2026 |
| D2 | Piano di Progetto | 23/10/2026 |
| D3 | Documento dei Requisiti | 13/11/2026 |
| D4 | Piano di Testing | 20/11/2026 (da verificare su Moodle se c'è stata una proroga) |
| D5 | Documento di Progettazione | 02/12/2026 |
| D6 | Codice v1.0 | 23/12/2026 |
| D7 | Codice v1.1 e documentazione allineata | 20/01/2027 (l'anno è troncato nelle slide: 2027 dedotto) |

Slide del corso (in `~/Downloads/2026_IS_*.pdf`): 01 progetto e regole di consegna, 05 project management, 07 casi d'uso e requisiti, 08 testing, 09 progettazione.

## 3. Fatti che non si discutono (da D1–D3)

- D3: 32 requisiti funzionali (RF-01–RF-32: 18 Alta, 9 Media, 5 Bassa, cioè RF-17, 20, 24, 27, 31), 19 requisiti non funzionali (RNF-01–RNF-19), 15 casi d'uso (UC01–UC15).
- Codici stabili: non si rinumerano e non si cita mai un codice che non esiste nel D3.
- Dove leggere i dettagli: `consegna/D3_I_paguri/sezioni/03_requisiti_funzionali.tex` (RF e priorità), `04_requisiti_non_funzionali.tex` (RNF e soglie), `02_modelli.tex` (casi d'uso), `05_specifica.tex` (specifica degli RF). D2: `02_organizzazione.tex`, `03` rischi R1–R7, `04` strumenti, pull request e configurazione.
- Questionario del D1: 7 risposte (5 studenti, 2 docenti). Rischi del D2 usati finora: R2 (poca esperienza Android), R5 (sensori), R7 (poco coinvolgimento degli utenti).

## 4. Stato dei deliverable

- **D4 Piano di Testing:** completo, in `consegna/D4_I_paguri/` (8 sezioni, 22 pagine), con zip e PDF in `consegna/`. Struttura: 1 Introduzione, 2 Tecniche, 3 Criteri, 4 Verifica dei requisiti (TC-01..TC-76 e soglie degli RNF), 5 Schedule, 6 Registrazione, 7 Requisiti HW/SW, 8 Vincoli. I file `sezioni/0N_*.tex` hanno lo stesso numero della sezione.
- **D5 Documento di Progettazione:** cartella creata in `consegna/D5_I_paguri/` con 7 sezioni vuote (introduzione, architettura di sistema, architettura software, strutture dati, modelli UML, interfaccia utente, qualità della progettazione). L'elenco delle sezioni è ricavato dalle slide 8, 45–55 e 56 di IS_09 e non è confermato.

Decisioni già prese dal gruppo sul D4:
- RF-04 e RF-07 sono a priorità Alta nel D4. Nel D3 e nel D1 sono Media: il D3 va allineato in seguito.
- Nelle sezioni 2 e 6 del D4 non è indicata nessuna persona come moderatore o responsabile.
- Postman e JMeter sono inclusi perché sono nelle slide.
- Gli intervalli numerici dei test (inclinazione 0–90°, direzione 0–360°, pH 0–14) e l'inserimento manuale delle coordinate sono scelte di test, dichiarate come tali.

Punti ancora aperti nel D4 (non confermati dal gruppo): ruoli di test e ore della sezione 5, dispositivi e PC della sezione 7, soglie di copertura (80% e 85%) e criteri di uscita, quale strumento AI usano gli altri componenti.

## 5. Regole per scrivere un deliverable

1. **Fonte o niente.** Ogni contenuto viene dalle slide, da D0–D3 o da una decisione scritta del gruppo. Una scelta senza fonte (uno strumento, una soglia, un ruolo) è ammessa solo se serve, e va marcata nel file con un commento `% DA VERIFICARE: motivo` e detta al gruppo. I commenti `DA VERIFICARE` e `TODO` si tolgono dallo zip prima dell'invio.
2. **Le slide prevalgono** sulla conoscenza generale. Esempio: un test ha successo se rileva un malfunzionamento, quindi esito "positivo" significa che il malfunzionamento c'è.
3. **Un file per sezione** in `sezioni/NN_nome.tex`, che inizia con `\section{...}`. Si parte copiando preambolo, frontespizio, informazioni, storico, indice, `latexmkrc` e `img/logo_unive.png` dal deliverable precedente.
4. **Stile:** italiano tecnico universitario, terza persona ("il team", "il sistema"), frasi brevi, una idea per frase. Esempi concreti presi dal progetto (un RF, un caso d'uso, un sensore). Riferimenti nella forma "(D3, Sezione~5)". Termini inglesi in corsivo alla prima occorrenza.
5. **LaTeX:** XeLaTeX con `latexmk -silent main.tex` dalla cartella del deliverable. Tabelle `longtblr` con `label=none, entry=none`, `width=\linewidth`, `rowhead=1`, intestazione `bg=arancio`, linee `fg=arancio`. Non definire colori nuovi e non aggiungere pacchetti senza controllare `preambolo.tex`.
6. **Dopo ogni modifica** si compila e si controlla che `main.log` non abbia righe che iniziano con `!` e che i riferimenti siano risolti.
7. **Non fare commit né push** senza che il gruppo lo decida. Prima di toccare il file di un altro componente, lo si avvisa.

## 6. Scrivere con humanizer

Ogni testo scritto con l'AI si riscrive prima di darlo per finito. In Claude Code basta `/humanizer:humanizer` sul file. In Gemini, che non ha il plugin, si fa a mano con questo elenco. Si cambia solo la prosa: codici, soglie, numeri, comandi LaTeX e commenti restano identici.

Da togliere o riscrivere:
- Contrasti "non X ma Y", "non solo X, ma anche Y": dire direttamente Y.
- Frasi di chiusura che ripetono il paragrafo ("In conclusione", "Questo dimostra l'importanza di").
- Liste di tre elementi messe solo per far suonare completo il periodo.
- Trattini lunghi usati come connettore: meglio punto, virgola, due punti.
- Grassetto sparso e liste con etichetta in grassetto su ogni voce.
- Parole gonfie: fondamentale, cruciale, essenziale, robusto, panorama, ruolo chiave, "giocare un ruolo".
- Aperture e chiusure da chatbot ("Ecco una bozza", "Spero sia utile").
- Frasi che parlano del documento invece che del progetto ("questa sezione illustra", "come mostrato di seguito").
- Qualificatori accumulati ("potrebbe eventualmente forse") e prima persona plurale ("definiamo", "abbiamo stabilito").
- Collegamenti vaghi ("legato a", "connesso a") senza dire in che modo.

Dopo la riscrittura si ricontrolla che nessun fatto, numero o codice sia cambiato.

## 7. Uso dell'AI e revisore terzo

- Da D5 tutto il gruppo usa lo stesso LLM (Gemini). Chi lo usa annota **mentre li trova** gli errori in `appunti/Dx/errori_ai.md`, una riga per errore: sezione, cosa aveva scritto l'AI, cosa risultava dal controllo (slide o D1–D3), correzione.
- La sezione "Uso di strumenti di intelligenza artificiale" dell'introduzione dichiara lo strumento, come è stato usato e, solo se annotati e verificati, gli errori trovati (slide 23 di IS_01: obiettivi e modalità prima, poi informazione estratta e revisione critica con le "allucinazioni" corrette).
- Il revisore terzo è Claude: legge le sezioni, le confronta con le slide (`appunti/Dx/slide.md`) e con D1–D3 (`appunti/Dx/contesto.md`) e scrive `appunti/Dx/revisione.md` con problemi per gravità (bloccanti, importanti, minori). Non modifica i `.tex`. Il gruppo corregge e ripassa il revisore, al massimo due giri.

## 8. Come lavorare con Gemini, passo per passo

1. Incolla questo file e le slide del deliverable (PDF) nella chat.
2. Chiedi una checklist di ciò che le slide richiedono per le sezioni che scrivi, con il numero di slide. Salvala in `appunti/Dx/slide.md`.
3. Passa i file di D1–D3 che servono (requisiti, casi d'uso, ruoli, strumenti) e chiedi un elenco di fatti con file e riga. Salvalo in `appunti/Dx/contesto.md`.
4. Chiedi la bozza della sezione in LaTeX, rispettando le regole della sezione 5.
5. Passa la bozza dall'elenco della sezione 6 (humanizer) e annota gli errori dell'AI in `errori_ai.md`.
6. Compila, poi chiedi la revisione a Claude e correggi i punti bloccanti e importanti.
7. Prima dell'invio: togli i commenti `DA VERIFICARE` e `TODO` dallo zip, controlla la scadenza su Moodle, carica PDF e zip.

Prompt di avvio per Gemini:

> Sei l'assistente di scrittura del gruppo "I paguri". Leggi il contesto allegato. Scrivi solo sezioni in LaTeX per il deliverable che ti indico, usando solo fatti che trovi nelle slide o in D1–D3 che ti passo. Se ti serve un dato che non hai, chiedimelo oppure scrivi `% DA VERIFICARE: motivo` e non inventarlo. Italiano tecnico, terza persona, frasi brevi, esempi presi dal progetto. Niente trattini lunghi, niente grassetto decorativo, niente frasi di chiusura che ripetono.
