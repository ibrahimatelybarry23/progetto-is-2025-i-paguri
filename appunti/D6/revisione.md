# Revisione interna — D6 Relazione del Codice Sorgente

Verifiche effettuate sui file in `consegna/D6_I_paguri/sezioni/*.tex` rispetto a `appunti/D6/slide.md`, `appunti/D6/contesto.md` e ai sorgenti reali in `codice/`.

## Bloccanti
- Nessuno sul contenuto o sulla struttura LaTeX (tutti gli ambienti `\begin`/`\end` e le graffe `{`/`}` risultano bilanciati).

## Importanti
- I commenti `% DA VERIFICARE` presenti in `02_struttura_progetto.tex`, `04_persistenza_dati.tex` e `07_scelte_e_deviazioni.tex` vanno rimossi dallo zip finale dopo la conferma del team.

## Compilazione
- Compilato con successo tramite `latexmk -silent main.tex` (MiKTeX 25.12 + XeLaTeX + Strawberry Perl 5.42.3.2): `main.pdf` generato (364.875 byte), 0 errori (`!`), 0 riferimenti indefiniti, 0 caratteri mancanti.

## Minori
- La Sezione 1.2 dichiara che la redazione è stata assistita da Gemini e che i dati sono stati verificati direttamente sui sorgenti in `codice/`. Aggiornare il paragrafo se verranno trovati e corretti ulteriori errori AI in `appunti/D6/errori_ai.md`.
- Controllare il posizionamento grafico della tabella in `03_moduli_implementati.tex` (alcune celle contengono elenchi di classi con `\_`) una volta generato il PDF.
