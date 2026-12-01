---
name: deliverable-is
description: Scrive, completa o revisiona un deliverable (D1–D7) o una sua sezione del progetto di Ingegneria del Software "I paguri" (app Android per il Laboratorio in Campo). Segue un flusso a passi (slide, contesto dai deliverable precedenti, stesura in LaTeX, humanizer, revisione) così che ogni sezione corrisponda a ciò che chiedono le slide del docente e sia coerente con D1–D3. Usala quando ti chiedono di fare, scrivere, completare, controllare o migliorare un deliverable o una sezione, o di verificare che "corrisponda alle slide".
---

# Deliverable IS (versione per Gemini / Antigravity)

Il progetto è una serie di documenti LaTeX consegnati al docente (D0–D7, vedi
`references/calendario.md`). Ogni documento deve **corrispondere a ciò che
chiedono le slide** e **restare coerente con i deliverable già consegnati**.
Gli errori più frequenti sono scrivere da un riassunto invece che dalle slide e
inventare fatti (strumenti, numeri, ruoli) che non sono in D1–D3.

Questa è la versione portabile della skill usata con Claude Code. Non usa
sub-agenti: i "ruoli" sono passi che esegui uno dopo l'altro, e se il tuo
ambiente permette di delegare a più agenti puoi assegnare un ruolo a ciascuno.

Contesto del progetto (team, calendario, decisioni già prese, punti aperti):
`appunti/contesto_e_skill_gemini.md`. Leggilo prima di cominciare.

## Passi

### 0. Inquadra la richiesta
Stabilisci quale deliverable (Dx), quali sezioni, quale file di slide
(`~/Downloads/2026_IS_*.pdf`, tabella in `references/calendario.md`). Se chi
chiede lavora solo su alcune sezioni, limita tutto il lavoro a quelle. Crea
`appunti/Dx/` se manca. Non toccare i file di sezioni scritte da altri senza
dirlo.

### 1. Ruolo "lettore delle slide"
Leggi il PDF delle slide e scrivi `appunti/Dx/slide.md`: una checklist fedele di
ciò che il docente chiede per le sezioni richieste, con il numero di ogni slide.
Riporta definizioni e convenzioni del docente (hanno la precedenza sulla
conoscenza generale). Se un punto non sai a quale sezione assegnarlo, chiedi a
chi ti ha incaricato invece di indovinare.

### 2. Ruolo "estrattore del contesto"
Leggi i deliverable precedenti in `consegna/` (le cartelle con " 2" nel nome sono
copie di lavoro, ignorale) e scrivi `appunti/Dx/contesto.md`: i fatti che
servono (RF, RNF, UC, soglie, ruoli, strumenti, date), ciascuno con file e riga
di origine. Segnala incoerenze e mancanze. Se il file esiste già e non è cambiato,
riusalo.

### 3. Ruolo "esperto di dominio" (stesura)
Scrivi la sezione in LaTeX nel file `sezioni/NN_nome.tex` del deliverable,
seguendo `references/stile.md`. Usa solo fatti di `slide.md`, `contesto.md` o
della richiesta. Se il file contiene già testo scritto dal gruppo, miglioralo e
completalo, non buttarlo. Una scelta senza fonte (uno strumento, una soglia, un
ruolo) è ammessa solo se serve, e va marcata con `% DA VERIFICARE: motivo` e
detta a chi ti ha incaricato.

### 4. Humanizer
Prima di dare il testo per finito riscrivilo togliendo i tratti da testo
generato (elenco in `appunti/contesto_e_skill_gemini.md`, sezione 6): contrasti
"non X ma Y", chiusure che ripetono, triadi forzate, trattini lunghi, grassetto
sparso, parole gonfie, aperture da chatbot, prima persona plurale. Cambia solo la
prosa: codici RF/RNF/TC/UC, soglie, numeri, comandi LaTeX e commenti restano
identici. Poi controlla che nessun fatto sia cambiato.

### 5. Ruolo "revisore"
Rileggi la sezione contro `slide.md` e `contesto.md` e scrivi
`appunti/Dx/revisione.md` con i problemi per gravità (bloccanti, importanti,
minori), ciascuno con file:riga, problema e correzione proposta. Controlla:
correttezza tecnica, rimandi "Sezione~N", codici esistenti, soglie uguali a D3,
fatti inventati non marcati, qualità dell'italiano. Quando fai da revisore non
modificare i `.tex`. Al massimo due giri: se dopo il secondo restano problemi,
riportali invece di continuare.

### 6. Compilazione e consegna
Dalla cartella del deliverable: `latexmk -silent main.tex` (XeLaTeX). Controlla
`main.log`: nessuna riga che inizia con `!` e nessun riferimento indefinito.
Poi rispondi in italiano con: cosa hai scritto e a quali slide corrisponde, le
scelte senza fonte (`% DA VERIFICARE`), i problemi rimasti. Non fare commit né
push senza che il gruppo lo chieda.

## Modalità rapide
- **"Controlla se corrisponde alle slide"**: solo i passi 1, 2 e 5. Nessuna
  modifica ai `.tex`.
- **Correzione puntuale**: salta il passo 2 se `contesto.md` non è cambiato.

## Regole sempre valide
- **Fonte o niente**: ogni contenuto viene dalle slide, da D0–D3 o da una
  decisione scritta del gruppo.
- **Codici stabili**: RF-01–RF-32, RNF-01–RNF-19, UC01–UC15, TC-xx. Non si
  rinumera e non si cita un codice che non esiste nel D3.
- **Le slide prevalgono**: se il docente usa una convenzione (un test ha
  successo se rileva un errore, quindi esito positivo significa malfunzionamento
  rilevato), si usa quella.
- **Un solo LLM per il gruppo** (Gemini, da D5). Chi lo usa annota gli errori
  dell'AI mentre li trova in `appunti/Dx/errori_ai.md`: sezione, cosa aveva
  scritto l'AI, cosa risultava dal controllo, correzione. Il paragrafo
  sull'AI nell'introduzione riporta solo errori annotati e verificati
  (slide 23 di IS_01). Claude è revisore terzo.
- I file in `appunti/` sono materiale di lavoro: non vanno nello zip di
  consegna. Prima dell'invio si tolgono dallo zip i commenti `DA VERIFICARE` e
  `TODO`.
