# Revisione consistenza D4 — sezioni 2, 6 e sottosezione 1.4 — giro 2

Esito: ACCETTABILE (nessun bloccante, nessun importante; restano rilievi minori)

Verifiche sui sorgenti (compilazione già fatta dal richiedente: exit 0).

## Bloccanti
Nessuno.

## Importanti
Nessuno.

## Minori
- [02_tecniche.tex:43] "dai casi d'uso in cui compare (D3, Sezione~5)": in D3 la Sezione 5 è la specifica degli RF; i casi d'uso sono nella Sezione 2 (e la 05 rimanda alla Sezione 2). → "dalla sua specifica (D3, Sezione~5) e dai casi d'uso in cui compare (D3, Sezione~2)".
- [06_registrazione.tex:3,14,24 vs 06:8] Il testo afferma che il materiale, il verbale e lo storico sono nel repository/cronologia commit, mentre il commento a riga 8 lascia aperta la scelta "file nel repository o foglio condiviso". Il duplicato di riga 7 è stato tolto, ma restano tre affermazioni. Coerente con 07 (Git e GitHub: "verbali"), quindi non è un errore se la decisione è repository. → Se il formato resta aperto, ammorbidire riga 14 ("lo storico resta nella cronologia dei commit") o accettarla come scelta già presa.
- [06_registrazione.tex:7] "Descrizione, precondizioni, ... sono quelli del caso di test descritto in Sezione~4": in 04:3 il caso è nel formato "condizione, allora esito" e non ha un campo "descrizione" separato. → Togliere "Descrizione," oppure "(la descrizione è la condizione)".
- [04_verifica_requisiti.tex:38 (TC-50)] Intervalli 0-360° e 0-90° senza l'avvertenza "scelti dal piano" che 02:47 dichiara (già segnalato al giro 1, non applicato; fuori dalle sezioni in esame). → Aggiungere l'avvertenza o accettare.
- [01_introduzione.tex:44] Riga che inizia con uno spazio; "alcune sezioni" è vago. → Togliere lo spazio; indicare quali sezioni.
- [01_introduzione.tex:46-52] L'elenco "queste correzioni" non cita le correzioni del giro 1 (transizione di stato in 02, regressione P1/P2, formati export, RNF-07 "prima, durante e dopo", registro per test di accettazione). La slide 23 chiede di riportare le correzioni; l'elenco resta vero ma incompleto. → Facoltativo: aggiungere una voce sintetica sulla transizione di stato e sulla regressione.

## Tabella correzione -> ok

| Correzione del giro 1 | Ok | Note |
|---|---|---|
| 01:44 frase introduttiva completa | sì | Frase completa e senza riferimento vuoto; non cita più la slide 23 (non serve). Vedi minore sullo spazio iniziale. |
| 02 Sicurezza "dati di altri gruppi e a funzioni di altri ruoli" | sì | 02:96, coerente con D3 RNF-11 e 04:76. |
| Voce 1.4 su RNF-11 vera | sì | RNF-11 è "ruolo e gruppo" in 02:22,52,60,96, 03:36, 04:76, 07 (Postman). La disciplina compare solo con RF-04 (02:60). |
| Transizione di stato in tabella ed elenco black-box (02) coerente con 03 | sì | 02:20,49,59 e 03:27: stessa catena Bozza, Salvataggio locale, Coda di invio, Sincronizzato; stessi RF-08/09/10. 04 ha TC per RF-08/09/10; nessun TC cita esplicitamente l'interruzione a metà (non richiesto). |
| Regressione "manuali Alta e, per la 1.1, Media" | sì | 02:66; coerente con 05:66-67 (v1.0 P1, v1.1 P1 e P2) e 03:47-52. |
| Formati export "ad esempio CSV, PDF, Excel" | sì | 02:97; TC-72 PDF, TC-73 CSV ed Excel. |
| RNF-07 "prima, durante e dopo" | sì | 02:94 = 04:72. |
| Soglie Sezione~3 citate | sì | 02:56; 03:34-35 (80% decisioni, 85% istruzioni). |
| Inspection "almeno 4 persone" | sì | 02:71 (autore + lettore, ispettore, moderatore) = slide 33 e 03:43 "4 ruoli". |
| Network Inspector nominato | sì | 02:96; 07:51 (RNF-12). |
| Commento % DA VERIFICARE sugli strumenti | sì | 02:103; elenca JUnit, Espresso, JaCoCo, Lint, Network Inspector, gruppo di 4. Postman/JMeter esclusi per decisione. |
| 06 richiamo ai campi del caso di test (Sezione~4) | sì, con minore | 06:7; vedi minore su "Descrizione". |
| 06 riga test di accettazione | sì | 06:10, coerente con 02:38. |
| 06 paragrafo separato per il verbale | sì | 06:22 e 06:24 distinti. |
| 06 commento % DA VERIFICARE su etichetta bug e gravità | sì | 06:30, a riga propria dopo il paragrafo, non assorbe testo. |
| 06 rimosso duplicato "conservato nel repository" | sì | Ora in 06:3 e 06:24 (non più in 06:7); vedi minore. |
| Voci elenco 1.4 tutte vere | sì | Pairwise solo RF-13/TC-36 (02:19,48; 03:26); RNF-11 ruolo e gruppo; pull request in D2 Sez. 4 (02:35,66; 06:3); intervalli dichiarati scelte del piano (02:47); registro con priorità e postcondizioni riscontrate (06:7). |

## Regressioni cercate
- Rimandi "Sezione~N": D2 Sez. 2 (moduli successivi) e Sez. 4 (qualità, pull request: test di unità "chi sviluppa la funzione, durante lo sviluppo") esistono e parlano di quello; D3 Sez. 4 (RNF) corretta; D3 Sez. 5 vedi minore. Sezione~3 e Sezione~4 del D4 corrette.
- Codici RF/RNF/UC: RF-01..32, RNF-01..19, UC01..UC15 esistono (formato UC01 senza trattino, coerente). TC-36, TC-72/73 corretti.
- Commenti LaTeX: 06:8, 06:30, 02:103 sono su riga propria, senza assorbire testo. Nessuna frase spezzata né residuo di testo generato nelle sezioni controllate.
- Convenzione esito (positivo = malfunzionamento rilevato) uguale in 01:11, 05:67, 06:14,29.
