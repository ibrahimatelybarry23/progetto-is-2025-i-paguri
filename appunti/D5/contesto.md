# Contesto per D5 — fatti verificati da D1–D4 (e struttura D5)

## Progetto, team e consegna D5
- Progetto: App Laboratorio in Campo, acronimo "I paguri" (`consegna/D5_I_paguri/informazioni.tex:15`).
- Deliverable D5: Documento di Progettazione, data di consegna `02/12/2026`, versione `1.0` (`consegna/D5_I_paguri/frontespizio.tex:20-25`, `consegna/D5_I_paguri/informazioni.tex:22,29`).
- Referente di Progetto: Ibrahima Tely Barry (`892315@stud.unive.it`); Team members: Damiano Scarpa, Claudia Cogoni, Nicola Sossai, Taj Uddin (`consegna/D5_I_paguri/informazioni.tex:35,41`).

## Fatti verificati da D1
- Sezioni (`consegna/D1_I_paguri/main.tex:13-18`):
  - Sezione 1: Introduzione (`01_introduzione.tex`)
  - Sezione 2: Contesto e obiettivi (`02_contesto.tex`)
  - Sezione 3: Coinvolgimento degli stakeholder e requisiti (`03_requisiti.tex`)
  - Sezione 4: Analisi dei competitor e dei mock-up (`04_soluzioni.tex`)
  - Sezione 5: Strumenti di sviluppo (`05_tecnica.tex`)
  - Sezione 6: Conclusioni (`06_conclusioni.tex`)
- Stack tecnologico proposto (`consegna/D1_I_paguri/sezioni/05_tecnica.tex:9-15,21-22`):
  - Android Studio con Java (accesso diretto a GPS, fotocamera e sensori);
  - OpenStreetMap con libreria (es. `osmdroid` o `MapLibre`) con mappe scaricabili offline;
  - SQLite tramite Room (Java) per salvataggio persistente di rilievi e bozze sul telefono;
  - Esportazione CSV/PDF o servizio backend;
  - Git e GitHub, WhatsApp, LaTeX, PC personali dei membri e un dispositivo Android fisico.

## Fatti verificati da D2
- Sezioni (`consegna/D2_I_paguri/main.tex:13-18`):
  - Sezione 1: Introduzione (`01_introduzione.tex`)
  - Sezione 2: Organizzazione del progetto (`02_organizzazione.tex`)
  - Sezione 3: Processi gestionali (`03_gestionali.tex`)
  - Sezione 4: Processi tecnici (`04_tecnici.tex`)
  - Sezione 5: Pianificazione delle attività e delle risorse (`05_pianificazione.tex`)
  - Appendici (`06_appendici.tex`)
- Modello di processo e organizzazione (`consegna/D2_I_paguri/sezioni/02_organizzazione.tex:4,7,16-21`):
  - Modello ibrido Waterfall (per allinearsi alle 7 scadenze D1–D7) + Agile (sviluppo e test per moduli successivi).
  - Struttura orizzontale e paritetica tra i 5 membri; rotazione dei compiti tra deliverable, pur indicando aree di presidio nella tabella di D2 (UI/UX, software/data layer, architettura, testing/QA).
- Processi tecnici (`consegna/D2_I_paguri/sezioni/04_tecnici.tex:12-36,69-75`):
  - Strumenti: Android Studio, smartphone Android ed emulatore, OpenStreetMap (`osmdroid` o `MapLibre`), SQLite tramite Room, Git e GitHub, WhatsApp, LaTeX (XeLaTeX).
  - Linguaggi: Java (app Android), SQL (SQLite tramite Room), XML (layout Android), LaTeX (documentazione).
  - Standard di codice e modelli: *UpperCamelCase* per classi, *lowerCamelCase* per metodi e variabili, costanti in maiuscolo, nessuna duplicazione; linee guida Material Design; notazione UML per modelli di analisi e progettazione.
  - Gestione configurazione: Git/GitHub con ramo `main` stabile, sviluppo su rami separati, integrazione tramite pull request approvata da almeno un altro membro, tag per rilasci/deliverable.

## Fatti verificati da D3
- Sezioni (`consegna/D3_I_paguri/main.tex:13-18`):
  - Sezione 1: Introduzione (`01_introduzione.tex`)
  - Sezione 2: Modelli del sistema (`02_modelli.tex`)
  - Sezione 3: Definizione dei requisiti funzionali (`03_requisiti_funzionali.tex`)
  - Sezione 4: Definizione dei requisiti non funzionali (`04_requisiti_non_funzionali.tex`)
  - Sezione 5: Specifica dei requisiti funzionali (`05_specifica.tex`)
  - Sezione 6: Tabella di tracciabilità (`06_tracciabilita.tex`)
- Architettura logica generale (`consegna/D3_I_paguri/sezioni/01_introduzione.tex:6-13`):
  - App mobile per raccolta e gestione dati nelle discipline di botanica, biologia, geologia e chimica.
  - Tre parti: Hardware client (smartphone Android con GPS, fotocamera, microfono, magnetometro e accelerometro), Software client (app Android funzionante anche offline), Software server (autenticazione, archiviazione dati pluriennale, sincronizzazione).
- Casi d'uso (`consegna/D3_I_paguri/sezioni/02_modelli.tex:62-93,115-325`): 15 casi d'uso `UC01`–`UC15`.
- Requisiti funzionali (`consegna/D3_I_paguri/sezioni/03_requisiti_funzionali.tex:5,21-60`): 32 requisiti `RF-01`–`RF-32`.
  - Nel D3: 18 Alta, 9 Media, 5 Bassa (`RF-17`, `RF-20`, `RF-24`, `RF-27`, `RF-31` raccolti in Sezione 3.2 "Possibili evoluzioni del sistema").
  - Nota di coerenza con D4 (`appunti/contesto_e_skill_gemini.md:42`, `consegna/D4_I_paguri/sezioni/04_verifica_requisiti.tex:24`): `RF-04` e `RF-07` sono stati elevati a priorità Alta dal gruppo nel D4 (il D3 va riallineato in seguito); i requisiti attivi restano comunque 27 (esclusi i 5 a priorità Bassa).
- Requisiti non funzionali (`consegna/D3_I_paguri/sezioni/04_requisiti_non_funzionali.tex:12-79`): 19 requisiti `RNF-01`–`RNF-19`, tra cui:
  - `RNF-01` avvio $\le 5$ s; `RNF-02` salvataggio locale $\le 2$ s; `RNF-03` suggerimenti offline su almeno 5.000 specie $\le 1$ s; `RNF-04` $\ge 70$ utenti contemporanei; `RNF-05` sincronizzazione $\le 5$ minuti;
  - `RNF-06` 100% funzioni raccolta a priorità Alta utilizzabili offline; `RNF-07` 0 rilevamenti/bozze persi; `RNF-08` autonomia intera giornata con GPS attivo;
  - `RNF-09` tutorial/usabilità; `RNF-10` leggibilità alla luce diretta del sole;
  - `RNF-11` accesso per ruolo e gruppo (0 accessi non consentiti); `RNF-12` 100% comunicazioni protette in trasmissione;
  - `RNF-13` versione minima Android 8; `RNF-14` 100% codice Java in Android Studio; `RNF-15` 0 violazioni convenzioni Java (D2, Sez. 4); `RNF-16` consegna 100% nei tempi e formati;
  - `RNF-17` conformità GDPR; `RNF-18` salvataggio posizione solo su rilevamento o SOS; `RNF-19` esportazione in formati standard (RF-30).

## Fatti verificati da D4
- Sezioni (`consegna/D4_I_paguri/main.tex:13-20`):
  - Sezione 1: Introduzione (`01_introduzione.tex`)
  - Sezione 2: Tecniche di testing (`02_tecniche.tex`)
  - Sezione 3: Criteri per la scelta dei casi di test (`03_criteri.tex`)
  - Sezione 4: Modalità di verifica dei requisiti (`04_verifica_requisiti.tex`, casi di test `TC-01`–`TC-76`)
  - Sezione 5: Schedule del testing: tempo e risorse allocate (`05_schedule_del_testing.tex`)
  - Sezione 6: Procedure di registrazione dei test (`06_registrazione.tex`)
  - Sezione 7: Requisiti hardware e software per il testing (`07_requisiti_hw_sw.tex`)
  - Sezione 8: Vincoli (`08_vincoli.tex`)
- Ambito verificato in D4 (`consegna/D4_I_paguri/sezioni/01_introduzione.tex:5`): 27 dei 32 RF (esclusi i 5 Bassa) e tutti i 19 RNF.
- Risorse HW/SW citate in D4 (`consegna/D4_I_paguri/sezioni/07_requisiti_hw_sw.tex:18-51`): dispositivi fisici Android e AVD (Android 8 API 26 e versione recente), server raggiungibile via HTTPS, Android Studio/Gradle, JUnit, Espresso, JaCoCo, Postman, JMeter, Network Inspector, Git/GitHub.

## Struttura predisposta per D5
- Sezioni (`consegna/D5_I_paguri/main.tex:13-19`):
  1. Introduzione (`01_introduzione.tex`)
  2. Architettura di sistema (`02_architettura_di_sistema.tex`)
  3. Architettura software (`03_architettura_software.tex`)
  4. Progettazione delle strutture dati (`04_strutture_dati.tex`)
  5. Modelli UML dei sottosistemi (`05_modelli_uml.tex`)
  6. Progettazione dell'interfaccia utente (`06_interfaccia_utente.tex`)
  7. Qualità della progettazione (`07_qualita_della_progettazione.tex`)
- Nota: l'elenco delle sezioni 2–7 è provvisorio e da confermare con il gruppo o il docente (`consegna/D5_I_paguri/sezioni/01_introduzione.tex:2-4`, `appunti/contesto_e_skill_gemini.md:39`).
