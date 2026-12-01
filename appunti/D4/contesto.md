# Contesto per D4 — fatti da D1–D3 (estratti da `estrattore-contesto`, sintesi)

Elenchi completi RF/RNF/UC: da leggere direttamente in
`consegna/D3_I_paguri/sezioni/03_requisiti_funzionali.tex` (RF, priorità),
`04_requisiti_non_funzionali.tex` (RNF, soglie), `02_modelli.tex` (UC).
D2: `consegna/D2_I_paguri/sezioni/` (02 organizzazione, 03 rischi R1–R7, 04 strumenti e configurazione).

## Fatti verificati
- D3: 32 RF (18 Alta, 9 Media, 5 Bassa: RF-17, 20, 24, 27, 31), 19 RNF, 15 UC.
- D4 verifica 27 RF (esclude i 5 Bassa, dichiarato) e tutti i 19 RNF. TC-01..76 contigui, tutti presenti.
- Soglie e codici degli RNF nella tabella D4 coincidono con D3.
- Priorità D4 = D3 tranne RF-04 e RF-07 (Alta in D4, Media in D3 e D1). **Voluto dal team, da allineare in seguito nel D3: non segnalare come errore nuovo.**
- D2: 5 membri; "Taj Uddin" ha "testing e Quality Assurance"; struttura paritetica senza ruoli rigidi (02_organizzazione.tex:7).
- D2 usa "Referente di Progetto" (Sez. 2) e "Team Leader" (Sez. 4): incoerenza interna al D2.
- Questionario D1: 7 risposte (5 studenti, 2 docenti). D4 `09_vincoli.tex` dice 7: OK.
- Rischi D2: R2 poca esperienza Android, R5 sensori, R7 scarso coinvolgimento utenti (7 risposte): rimandi D4 corretti.

## Rimandi del D4 trovati errati o imprecisi
- `02_tecniche.tex:64` "pull request (D2, Sezione 3)": le pull request sono in D2 Sez. 4.
- `02_tecniche.tex:34` "JUnit (D2, Sezione 4)": D2 non nomina JUnit.
- `03_criteri.tex:31` e `:43` "Sezione 1": deve essere Sez. 2 (tecniche).
- `03_criteri.tex:47` "Sezione 3" è un autoriferimento (probabilmente Sez. 4).
- `08_requisiti_hw_sw.tex` "Sezione 7" per Git/GitHub è un autoriferimento (probabilmente Sez. 6 o D2 Sez. 4); Espresso citato come "Sezione 2": verificare se è davvero in Sez. 2.

## Incoerenze
- RNF-11: `02_tecniche.tex:58` "ruolo, gruppo e disciplina" vs `03_criteri.tex:36` "ruolo, gruppo e connessione"; D3 dice ruolo e gruppo.
- `03_criteri.tex:42` associa scenari a RNF non pertinenti (perdita segnale GPS→RNF-08 che è autonomia batteria; rotazione schermo→RNF-10 che è leggibilità al sole; revoca permessi Android→RNF-11 che è accesso per ruolo/gruppo).
- `05_schedule_del_testing.tex:55-59` assegna ruoli di test ai membri; il D2 non assegna ruoli (solo Taj Uddin ha testing/QA). L'inspection a 4 ruoli non è nel D2.
- Valori di test non nel D3: inclinazione 0–90°, direzione 0–360°, pH 0–14, lat ±90, 24 combinazioni.
- Soglie di copertura (80% decisioni, 85% istruzioni) e strumenti (JUnit, JaCoCo, Espresso, Postman, JMeter, Lint, Network Inspector) non sono in D1–D3.
- Date: D6 23/12/2026 e D7 20/01/2027 (anno del D7 troncato nelle slide); "demo finale a gennaio 2027" non è in nessuna fonte (già marcato DA VERIFICARE in `09_vincoli.tex`).
- Telefoni "tre con Android 16 o 17" (08) non verificabile; D1 dice un solo dispositivo fisico.

## Marcatori aperti nei sorgenti
- `01_introduzione.tex`: DA VERIFICARE su strumento AI; `08_requisiti_hw_sw.tex`: TODO righe 2–4, 20, 23, 25; `09_vincoli.tex:5`: DA VERIFICARE calendario.
- `informazioni.tex:29`: data di consegna ancora `gg/mm/2026`.
- `06_pianificazione.tex`: file orfano (non incluso da main.tex).
