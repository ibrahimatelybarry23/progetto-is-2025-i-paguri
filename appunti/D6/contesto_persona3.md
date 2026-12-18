# Contesto D6 – Persona 3: scheda di rilevamento (v1.0)

Percorsi abbreviati: D1=consegna/D1_I_paguri/sezioni, D2=consegna/D2_I_paguri/sezioni, D3=consegna/D3_I_paguri/sezioni, D4=consegna/D4_I_paguri/sezioni, D5=consegna/D5_I_paguri/sezioni, COD=codice/app/src/main/java/it/unive/ipaguri.

## 1. Requisiti (testo D3 Sez.3, tabella; specifica D3 Sez.5)
- RF-06 (Alta) "Schede per quattro discipline: L'app offre moduli strutturati e campi preimpostati (come menu a tendina su touchscreen) specifici per ciascuna disciplina." — D3/03_requisiti_funzionali.tex:25
  - Spec: studente sceglie disciplina (botanica, biologia, geologia o chimica) e compila la scheda; campi e unità specifici; campi preimpostati (data, ora, gruppo, stop). Input: disciplina, valori, stop. Destinazione: DB locale; server alla sync (RF-10). Pre: studente autenticato in un gruppo con uscita attiva. Post: scheda salvata e associata a gruppo, disciplina, stop, data e autore. Effetti: scheda in coda di sync; dati controllati (RF-11) — D3/05_specifica.tex:85-99
- RF-08 (Alta) "Raccolta dati offline: Il software consente compilazione, lettura e salvataggio persistente di schede, mappe e allegati direttamente nella memoria locale del dispositivo hardware." — D3/03_requisiti_funzionali.tex:26
  - Spec: salva tutto sul dispositivo e "segnala quali dati non sono ancora stati sincronizzati"; output "marcati come non sincronizzati"; post: dati disponibili dopo chiusura app; effetto: messi in coda (RF-10) — D3/05_specifica.tex:117-131
- RF-09 (Alta) "Salvataggio delle bozze: L'app salva localmente su storage interno anche rilevamenti incompleti come bozze per riprenderli in un secondo momento." — D3/03_requisiti_funzionali.tex:27
  - Spec: le bozze compaiono "in un elenco dedicato"; completata e confermata "la bozza diventa una scheda definitiva"; effetti collaterali: nessuno — D3/05_specifica.tex:133-147
- RF-12 (Alta) "Modifica e versionamento: Il sistema permette di correggere o integrare rilevamenti, conservando lo storico delle versioni precedenti con autore, data e ora." — D3/03_requisiti_funzionali.tex:29
  - Spec: modifica -> nuova versione, precedenti conservate "indicando per ciascuna autore e data"; storico consultabile; autore e data da sessione e dispositivo; pre: utente con permesso di modifica; effetto: modifica in coda di sync — D3/05_specifica.tex:181-195
- Correlati: RF-11 (Media) "verifica formati, campi obbligatori, unità di misura e range di ammissibilità prima dell'invio definitivo" D3/03_requisiti_funzionali.tex:41; spec: errori evidenziati, "consente comunque di salvare la scheda come bozza", scheda definitiva salvata solo se supera il controllo D3/05_specifica.tex:165-179. RF-13 (Media) filtri/ordinamento "per disciplina, data/ora, gruppo o stato di revisione e sincronizzazione" D3/03_requisiti_funzionali.tex:42. RF-10 sync D3/03:28. RF-19 giacitura D3/03:45. RF-20 (Bassa, evoluzione) D3/03:57. RF-26 autocompletamento D3/03:36. RF-04 permessi per disciplina D3/03:39 (D1: "per chimica può visualizzare quelli degli altri gruppi in sola lettura" D1/03_requisiti.tex:75).
- RF-20 (Bassa, "Possibili evoluzioni", NON verificato da D4: D4/04_verifica_requisiti.tex:7): "Registrazione automatica di temperatura, pressione, meteo e quota tramite sensori del dispositivo o servizi meteo online" — D3/03_requisiti_funzionali.tex:57; spec D3/05_specifica.tex:309-323.

## RNF rilevanti (D3/04_requisiti_non_funzionali.tex)
| ID | Requisito / soglia | Riga |
|---|---|---|
| RNF-02 | Salvataggio rilevamento: tempo tra tocco "Salva" e conferma <= 2 secondi | 13 |
| RNF-03 | Suggerimenti specie offline, lista >= 5.000 specie, <= 1 secondo | 14 |
| RNF-05 | Sync al ritorno connessione <= 5 minuti | 16 |
| RNF-06 | Funzioni raccolta dati priorità Alta disponibili in modalità aereo: 100% | 25 |
| RNF-07 | Rilevamenti/bozze persi dopo chiusura forzata o spegnimento: 0 | 26 |
| RNF-09 | Nuovo utente registra rilevamento senza assistenza dopo breve tutorial | 36 |
| RNF-10 | Testi leggibili alla luce diretta del sole | 37 |
| RNF-13 | Versione minima Android supportata: Android 8 (codice: minSdk 26, codice/app/build.gradle:11) | 56 |
| RNF-14 | 100% del codice in Java, progetto Android Studio | 66 |
| RNF-15 | Convenzioni Java (D2 Sez.4), 0 violazioni | 67 |
| RNF-18 | Posizione salvata solo con rilevamento (punto, foto, nota) o SOS | 78 |
- Convenzioni D2: classi UpperCamelCase, metodi/variabili lowerCamelCase, costanti maiuscolo — D2/04_tecnici.tex:32. Room/SQLite: D2/04_tecnici.tex:15. Revisione PR da altro membro: D2/04_tecnici.tex:61.
- D5: stati non affidati al solo colore, sempre icona + etichetta testuale (RNF-10) — D5/05_interfaccia_utente.tex:23; conferma entro 2 s (RNF-02) D5/05:13; campi in singola colonna verticale, blocchi brevi D5/05_interfaccia_utente.tex:7; conferma esplicita per eliminazione bozza/allegato D5/05:20; errore evidenziato "con un messaggio vicino all'input" D5/05:20; tutorial al primo avvio D5/05:20.

## 2. Casi d'uso (D3/02_modelli.tex)
- UC05 Compilare una scheda di rilevamento (righe 175-188). Attori: Studente, Servizio meteo. Requisiti RF-06, RF-08, RF-09, RF-11, RF-20. Esteso da UC07, UC08, UC09 (punto di estensione passo 5). Pre: autenticato (UC01), in gruppo con uscita attiva. Trigger: nuovo rilevamento in uno stop.
  - Principale: 1 sceglie stop e crea nuovo rilevamento; 2 sistema chiede disciplina; 3 sceglie; 4 mostra scheda con campi della disciplina e precompila data, ora, gruppo, stop; 5 compila; 6 "Salva"; 7 controlla obbligatori, formati, unità; 8 acquisisce, se disponibili, parametri ambientali con fonte e orario; 9 salva sul dispositivo e conferma; 10 mette in coda di sync.
  - Alternative: 5a salva come bozza (ripresa dall'elenco bozze); 7a campi mancanti/errati evidenziati, corregge (passo 5) oppure bozza; 8a nessuna fonte ambientale -> scheda salvata senza parametri. Post: salvata, associata a gruppo, disciplina, stop, data, autore, in attesa di sync.
- UC10 Modificare un rilevamento (righe 250-263). RF-12, RF-13. Pre: autenticato, rilevamento del suo gruppo. Principale: 1 apre elenco rilevamenti del gruppo; 2 cerca/filtra/ordina; 3 seleziona e chiede modifica; 4 mostra scheda con valori attuali; 5 modifica; 6 salva; 7 controlla come UC05 passo 7; 8 salva nuova versione con autore e data, conserva le precedenti. Alt: 3a rilevamento in sola lettura (es. chimica di altro gruppo) -> modifica non consentita; 8a consulta storico versioni. Post: aggiornato, precedenti consultabili, modifica in coda.
- UC07 Misurare la giacitura (205-218): estende UC05 (scheda geologia, passo 5); RF-18, RF-19; 2a senza sensori -> solo inserimento manuale; 3a manuale indicandolo; post: giacitura salvata con modalità (sensori o manuale).
- UC09 Cercare nome specie (235-248): estende UC05 (botanica e biologia); RF-26.
- UC08 Aggiungere foto e note (220-233): estende UC05 passo 5, include UC06; RF-21..24.
- UC12 Sincronizzare (280-): RF-10.
- Nota: UC05/UC10 non definiscono i campi delle schede; D3 RF-06 dice solo "campi e unità di misura specifici della disciplina" (D3/05_specifica.tex:89).

## 3. Discipline e campi delle schede
- Le 4 discipline (esattamente come scritte): "botanica, biologia, geologia e chimica" — D1/03_requisiti.tex:77; D3/01_introduzione.tex:6; D4/04_verifica_requisiti.tex:26 (TC-18); D5/07_glossario.tex:57. Codice di test usa disciplina = "botanica" (codice/app/src/androidTest/java/it/unive/ipaguri/data/SchedaRilevamentoDaoTest.java:36). SchedaRilevamento.disciplina è String (COD/model/SchedaRilevamento.java:9; D5/04_modelli_uml.tex:1095).
- Campi preimpostati comuni (D3): data, ora, gruppo, stop — D3/05_specifica.tex:89; D5 UML precompilaMetadati(data, ora, gruppo, stop) D5/04_modelli_uml.tex:1186.
- Campi per disciplina documentati (unici indizi, NON un elenco di campi):
  - Botanica/biologia: nome scientifico della specie con autocompletamento (UC09, RF-26, D3/05_specifica.tex:414; attributo nomeSpecie D5/04_modelli_uml.tex:1095). Mock-up D1 botanica: "Indici di biodiversità", "codifica Braun-Blanquet in pillole", "dropdown e GPS nel form", "tabella fitosociologica" (D1/04_soluzioni.tex:80).
  - Geologia: giacitura direzione (0-360°) e inclinazione (0-90°) + modalità manuale/sensori (RF-19; D4/04_verifica_requisiti.tex:38 TC-50; D3/05_specifica.tex:293-307; D5 Giacitura D5/04_modelli_uml.tex:1097). D1:90 "L'accuratezza richiesta è da verificare".
  - Chimica: "unità di misura esplicite", "tastierino numerico", "badge di calibrazione", siti di campionamento per squadra (D1/04_soluzioni.tex:81); "variabili chimiche" caricate dal docente (D3/03:35 RF-25; D3/02_modelli.tex:170).
- DA VERIFICARE: nessun documento elenca i campi, i menu a tendina, le unità o gli intervalli di ammissibilità per disciplina (eccetto giacitura 0-360 / 0-90). I contenuti dei 4 layout vanno decisi dal team.

## 4. Stati e versioni
- Stati D5 (diagramma di stato, D5/04_modelli_uml.tex:1228-1254): In compilazione (entry mostraScheda(campi, metadati); do compilaCampi(dati)); Bozza (entry salvaInElencoBozze(scheda)); In attesa di sincronizzazione (entry accodaPerSincronizzazione(scheda)); Sincronizzata (entry aggiornaStatoDati(); aggiornaDataUltimaSync()); In modifica (entry mostraScheda(valoriAttuali); do modificaCampi(nuoviDati)). Stato iniziale -> In compilazione con selezionaNuovoRilevamento(idStop)/precompilaMetadati. Nessuno stato finale.
- Transizioni (D5/04_modelli_uml.tex:1243-1252):
  - In compilazione --premiSalva() [campi mancanti o errati] / evidenziaErrori()--> In compilazione
  - In compilazione --salvaComeBozza()--> Bozza; Bozza --apriBozza()--> In compilazione
  - In compilazione --premiSalva() [campi validi] / salvaSchedaSulDispositivo(scheda)--> In attesa di sincronizzazione
  - In attesa --inviaDatiInCoda [connessione interrotta] / mantieniInCoda--> se stessa; --[connessione attiva] / confermaRicezione()--> Sincronizzata
  - Sincronizzata --selezionaERichiediModifica(id) [rilevamento modificabile]--> In modifica
  - In modifica --salva() [dati validi] / salvaNuovaVersione(autore, data)--> In attesa; --salva() [dati mancanti o errati] / evidenziaErrori()--> In modifica
  - Legenda D5:1254: le bozze non entrano nella coda di sync; anche una scheda In attesa può essere modificata (UC10) ma la transizione non è disegnata; conflitto di sync non modellato.
- Codice: StatoScheda enum BOZZA, IN_COMPILAZIONE, IN_ATTESA_DI_SINCRONIZZAZIONE, SINCRONIZZATA, IN_MODIFICA con etichette D5, "TODO: regole di transizione" (COD/model/StatoScheda.java:3-9). Convertitori Room da/a String via name() (COD/data/Convertitori.java:9-10). Test etichette: codice/app/src/test/java/it/unive/ipaguri/model/StatoSchedaTest.java:10-16.
- Versionamento: classe VersioneScheda D5: numero:Int, autore:String, data:Date, dati:Lista (D5/04_modelli_uml.tex:1102); composizione SchedaRilevamento 1 — 1..* VersioneScheda (D5:1128 "rel[comp]{sch}{ver}{1}{1..*}"). Codice: VersioneScheda numero, autore, data, List<String> dati (COD/model/VersioneScheda.java:8-11). D5 03_modello_dati_controllo.tex:10: id univoco generato sul client, marca temporale e storico versioni (RF-12). Glossario "Versionamento" D5/07_glossario.tex:72.
- Regole di modifica/blocco ricavabili: modifica solo se rilevamento "del proprio gruppo" e con permesso (UC10 pre, D3/02_modelli.tex:258; D5 sequenza UC10 verificaPermessiModifica(id) -> negaModifica("Sola lettura") per chimica altri gruppi; GestorePermessi.verificaPermessiModifica(String id), stub, COD/auth/GestorePermessi.java:31). TC-34: utente senza permesso -> modifica non consentita.
- Bozza: "diventa scheda definitiva" quando completata e confermata (D3/05_specifica.tex:137). Non esiste "blocco" esplicito né stato "bloccata".

## 5. Parametri ambientali e misure
- ParametriAmbientali (D5 diagramma entità, D5/04_modelli_uml.tex:1099): valori: Lista, fonte: String, orario: Time; composizione SchedaRilevamento 1 — 0..1 (D5:1130). Codice: List<String> valori, String fonte, Date orario (COD/model/ParametriAmbientali.java:8-10).
- Quali parametri: "meteo, temperatura e pressione" (D1/03_requisiti.tex:91, D3/05_specifica.tex:313); RF-20 aggiunge "quota" (D3/03_requisiti_funzionali.tex:57). Fonti: "Sensori del dispositivo (es. barometro) o servizio meteo esterno" (D3/05_specifica.tex:315). Conservano fonte e orario, distinti dalle misure sul campione (D3/05:313,320). Se nessuna fonte -> salvataggio senza parametri (UC05 8a). Richiede posizione del rilevamento (RF-16) D3/05:318.
- Unità, sensori specifici, formato di valori: DA VERIFICARE (nessun documento li dà). D3/03:57 motiva: "non tutti gli smartphone hanno sensori dedicati e in campo spesso non c'è rete". 
- Sequenza UC05 passo 8: GestoreSchede -> ServizioMeteo.richiediParametriAmbientali(coord) -> restituisciParametri(dati, fonte, orario); 8a procediSenzaParametri() (D5/04_modelli_uml.tex:310-316). Codice ServizioMeteo restituisce null se nessuna fonte (COD/rilevamento/ServizioMeteo.java:6,11).
- Giacitura (GestoreMisure, RF-18/RF-19/UC07): Giacitura direzione:Real, inclinazione:Real, modalita:Modalita (D5:1097); enum Modalita MANUALE/SENSORI (COD/model/Modalita.java:4-6); composizione scheda 1 — 0..1 (D5:1129). Inserimento manuale: direzione 0-360°, inclinazione 0-90° (D4 TC-50, 04_verifica_requisiti.tex:38). RF-18 bussola/clinometro con magnetometro e accelerometro/giroscopio (D3/03:44). Sensori assenti: TC-49, R5 (D2/03_gestionali.tex:30), manifest uses-feature required=false (codice/app/src/main/AndroidManifest.xml:12-16).
- Sequenza UC07 (D5/04_modelli_uml.tex:395-462): selezionaMisuraGiacitura() -> verificaSensori(); 2a abilitaSoloInserimentoManuale(); inserisciGiacitura(dir, incl) -> salvaInScheda(modalità=manuale); 2: attivaBussolaEClinometro() su SensoriDispositivo -> streamValori(direzione, inclinazione) -> mostraValoriTempoReale(); 3a scegliInserimentoManuale; 3 appoggiaDispositivo(); aggiornaLettura(direzione, inclinazione); 4 confermaMisura(); 5 salvaInScheda(modalità=sensori); mostraGiacituraInScheda().

## 6. Classi D5 (diagramma classi gestori 2/2, D5/04_modelli_uml.tex:1183-1218)
- GestoreSchede (:1186): +selezionaNuovoRilevamento(idStop), +compilaCampi(dati), +salvaComeBozza(), +validaCampi(obbligatori, formati, unità), +salvaSchedaSulDispositivo(scheda), +salvaNuovaVersione(autore, data), +richiediStoricoVersioni(id), +precompilaMetadati(data, ora, gruppo, stop), +salvaInElencoBozze(scheda), +apriBozza(), +selezionaERichiediModifica(id), +modificaCampi(nuoviDati), +cercaFiltraOrdinaElenco(criteri). Dipendenze: -> ServizioMeteo (:1201), -> CodaSincronizzazione (:1205); -> GestorePermessi (nota D5:1177; freccia non disegnata nel diagramma 2/2, vedi incoerenze). Nessuna dipendenza esplicita verso MemoriaLocale/AppDatabase/GestoreContenuti/SensoriDispositivo.
- GestoreMisure (:1188): +richiediRegistrazionePosizione(), +salvaPunto(coord, data, gruppo, oss.), +selezionaMisuraGiacitura(), +salvaInScheda(dir, incl, modalità). Dipendenze: -> SensoriDispositivo (:1203), -> CodaSincronizzazione (:1207).
- GestoreContenuti (:1187): scegliTipoContenuto, acquisisciContenuto, associaMetadati(coord,data,ora), aggiungiAnnotazioni, salvaEAssociaARilevamento(contenuto). -> SensoriDispositivo, -> CodaSincronizzazione. Composizione SchedaRilevamento 1 — 0..* Contenuto (D5:1131).
- SensoriDispositivo (:1190): +leggiPosizione(), +attivaBussolaEClinometro(), +richiediMedia(). ServizioMeteo (:1189): +richiediParametriAmbientali(coord).
- CodaSincronizzazione (:1192): -elementi: Lista, -dataUltimaSync: Date, +accodaPerSincronizzazione(dato); associazione 1-1 con GestoreSincronizzazione (:1210). Codice: accodaPerSincronizzazione(ElementoCodaSincronizzazione) stub (COD/sincronizzazione/CodaSincronizzazione.java:12).
- MemoriaLocale in D5 ha SOLO salvaSessione(sessione)/leggiSessione() (:1154); nel componente "Database locale: MemoriaLocale (Room / SQLite)" (:1324). Codice MemoriaLocale: salvaSessione(Ruolo)/leggiSessione() stub (COD/data/MemoriaLocale.java:11-16).
- SchedaRilevamento (D5:1095): disciplina:String, data:Date, ora:Time, stato:StatoScheda, nomeSpecie:String; relazioni: gruppo 1—0..* scheda, stop 1—0..* scheda (:1138-1139); compone VersioneScheda 1..*, ParametriAmbientali 0..1, Giacitura 0..1, Contenuto 0..*. Codice aggiunge id:String (generato sul client, D5 03:10) e getter/setter (COD/model/SchedaRilevamento.java:8-17).
- Sequenza UC05 (D5/04_modelli_uml.tex:235-327): messaggi 1 selezionaNuovoRilevamento(idStop); 2 richiediDisciplina(); 3 scegliDisciplina(disciplina); precompilaMetadati; 4 mostraScheda(campiDisciplina, metadati); 5 compilaCampi(dati); opt estensioni UC07/08/09; 5a salvaComeBozza() -> salvaInElencoBozze(scheda) -> confermaBozzaSalvata(); 6 premiSalva(); 7 validaCampi; 7a evidenziaErrori(); 8 richiediParametriAmbientali(coord) (alt 8a procediSenzaParametri()); 9 salvaSchedaSulDispositivo(scheda) -> confermaSalvataggio(); 10 accodaPerSincronizzazione(scheda). Nota: nel diagramma gli oggetti sono ":AppClient" (utente) ma l'implementazione D6 è in GestoreSchede.
- Sequenza UC10 (D5:620-665): cercaFiltraOrdinaElenco(criteri) -> aggiornaElenco(listaFiltrata); selezionaERichiediModifica(id) -> verificaPermessiModifica(id) (alt 3a negaModifica("Sola lettura")); mostraScheda(valoriAttuali); modificaCampi(nuoviDati); salva(); validaCampi; evidenziaErrori(); salvaNuovaVersione(autore, data); conservaVersioniPrecedenti(); accodaPerSincronizzazione(modifica); confermaAggiornamento(). (storico 8a: richiediStoricoVersioni(id) è in classe, vedi D5:1186.)
- Persistenza codice (scheletro): SchedaRilevamentoEntity @Entity "schede_rilevamento": id (PK, String, UUID client), disciplina, long dataOra, StatoScheda stato, nomeSpecie (COD/data/SchedaRilevamentoEntity.java:9-18). SchedaRilevamentoDao: inserisci (REPLACE), tutti(), trovaPerId(String) (COD/data/SchedaRilevamentoDao.java:10-18). AppDatabase Room version 1, exportSchema=false, entità Scheda/PuntoGeografico/AvvisoSOS/ElementoCodaSincronizzazione, @TypeConverters(Convertitori) (COD/data/AppDatabase.java:8-15). ElementoCodaSincronizzazione: id autoGenerate, tipo, idRiferimento (COD/data/ElementoCodaSincronizzazione.java:7-12). Non esistono entità/DAO per VersioneScheda, ParametriAmbientali, Giacitura, Contenuto.
- UI codice: esiste solo ui/LoginActivity (COD/ui/LoginActivity.java; passa EXTRA_RUOLO "STUDENTE"/"DOCENTE" a MainActivity), layout solo activity_login.xml e activity_main.xml; ElencoSchedeActivity, SchedaActivity e i 4 layout NON esistono; manifest dichiara solo LoginActivity e MainActivity (codice/app/src/main/AndroidManifest.xml:27-33) -> vanno registrate le nuove Activity. strings.xml in codice/app/src/main/res/values/. Dipendenze build: appcompat, material, activity, constraintlayout, room runtime/compiler (annotationProcessor, Java 11), junit (codice/app/build.gradle:35-49). compileSdk 36, targetSdk 36, Java 11 (build.gradle:7,30-31).
- D5 UI (05_interfaccia_utente.tex): stati rilevamenti mostrati con icona + etichetta; elenco campioni filtrabile/ordinabile (RF-13) :16; non contiene mock-up o wireframe delle schede (DA VERIFICARE: eventuali figure non lette).

## 7. Casi di test D4 (D4/04_verifica_requisiti.tex)
- TC-18 apertura scheda di ciascuna disciplina (botanica, biologia, geologia, chimica) -> compaiono i campi preimpostati (RF-06) riga 26
- TC-19 compilazione con valori dai menu e salvataggio -> salvata con i valori scelti (RF-06) :26
- TC-22 modalità aereo, compilazione e salvataggio scheda con allegato -> salvata sul dispositivo (RF-08) :28 (test strumentato esistente: SchedaRilevamentoDaoTest.java:16)
- TC-23 riavvio app senza rete -> dati ancora presenti (RF-08) :28
- TC-24 scheda incompleta -> salvata come bozza (RF-09) :29 (StatoSchedaTest.java:7)
- TC-25 chiusura/riapertura app, apertura bozza e completamento -> scheda completa salvata (RF-09) :29
- TC-26..28 sync (RF-10) :30 (rete interrotta: dati restano in coda, no perdite né duplicati)
- TC-29 campi obbligatori/formato/unità validi -> salvata come definitiva; TC-30 mancante/errato -> campi evidenziati, resta bozza; TC-31 limiti intervallo (RF-11) :31
- TC-32 modifica con permesso -> nuova versione; TC-33 storico: versioni precedenti con autore, data e ora; TC-34 senza permesso -> modifica non consentita (RF-12) :32
- TC-35..37 ricerca/filtri pairwise (disciplina, gruppo, data, stop)/ordinamento (RF-13) :33
- TC-47..49 bussola/clinometro/sensori assenti (RF-18) :37; TC-50 giacitura manuale (0-360°, 0-90°), TC-51 acquisizione da sensori, TC-52 la scheda indica manuale/sensori (RF-19) :38
- TC-64..66 autocompletamento (RF-26) :43
- RF-20: nessun TC (evoluzione, D4/04:7).
- Prestazioni: RNF-02 test <=2 s (04_verifica_requisiti.tex:67), RNF-06 :71, RNF-07 :72 (forzare chiusura prima/durante/dopo salvataggio), RNF-13 :78.
- Priorità: P1 TC-01..TC-28, TC-32.. ; P2 TC-29-31, TC-35-37, TC-47-52 (D4/03_criteri.tex:49-50). Copertura: branch >= 80% su validazione (RF-11), permessi, versionamento (RF-12) :34; statement >= 85% classi principali e DAO Room :35. D4 02_tecniche.tex:49,56 (transizione di stato Bozza->Salvataggio locale->Coda->Sincronizzato; JUnit + JaCoCo). Rotazione schermo durante compilazione scheda (RF-06) D4/03_criteri.tex:42. Test form: D4/05_schedule_del_testing.tex:57 (D. Scarpa).

## Incoerenze
1. Stati: D5 elenca 5 stati (D5:1234-1238); D5 architettura cita solo 3 (Bozza, In attesa, Sincronizzata) (D5/02_architettura_di_sistema.tex:15 e D5/05_interfaccia_utente.tex:23). "In compilazione" e "In modifica" sono stati transitori UI; salvarli nel DB (SchedaRilevamentoEntity.stato) non è chiarito. DA VERIFICARE.
2. D3 UC05 dice che il salvataggio "mette la scheda in coda di sincronizzazione" (D3/02:185 passo 10), D3 RF-09 non lo dice per le bozze; D5 legenda (D5:1254) dice le bozze non entrano in coda; D3 non lo specifica (commento DA VERIFICARE in D5:1254).
3. D3 RF-08 "segnala quali dati non sono ancora stati sincronizzati" ma il DB/Entity ha solo stato; coerente solo se stato = IN_ATTESA_DI_SINCRONIZZAZIONE.
4. D3 UC10 postcondizione "modifica in coda di sync"; D5 stato diagramma: In modifica -> In attesa (anche da Sincronizzata); modifica di una scheda Bozza non modellata (bozza si riapre con apriBozza() verso In compilazione, non In modifica).
5. D5 nota :1177 dice che GestorePermessi è usato da GestoreSchede, ma nel diagramma 2/2 non c'è la freccia gsc->GestorePermessi (solo gsc->met, gsc->cod). Nello scheletro nessuna dipendenza iniettata.
6. D5 classi: ParametriAmbientali.valori: Lista, orario: Time (D5:1099); codice usa List<String>/Date. SchedaRilevamento.ora: Time (D5:1095) vs Date (COD); VersioneScheda.dati: Lista vs List<String> (COD). Entity: dataOra long unico invece di data+ora separati (COD/data/SchedaRilevamentoEntity.java:16); manca giacitura/parametri/versioni/contenuti nella Entity.
7. D5 diagramma entità: Giacitura 0..1 nella scheda, ma D3 RF-19 la prevede solo per geologia; nomeSpecie solo botanica/biologia (RF-26) — il modello non distingue sottotipi per disciplina.
8. D3 definisce RF-20 "Bassa/evoluzione" non verificato da D4, mentre UC05 (passi 8, 8a) e D5 sequenza UC05 lo includono nello scenario principale e il codice scheletro ha ServizioMeteo/ParametriAmbientali. Priorità ambigua per v1.0.
9. D1 usa codici RF04/RF06 senza trattino (D1/03_requisiti.tex:75-77) vs D3 RF-04/RF-06; D1 RF04 chimica sola lettura, D3 RF-04 testo generico "differenziate in base alla materia".
10. D2 "2" diverge da D2: solo 01_introduzione.tex (testo abbreviato). D4 "2" diverge da D4 in 02_tecniche, 06, 07, 08 (non analizzato nel dettaglio; fatti qui riportati da D4 originale). Fonte da ritenere: D4_I_paguri.
11. Scheletro: GestoreSchede.compilaCampi(String dati), validaCampi(String obbligatori, String formati, String unita) ritornano stub (false/lista vuota): firme con String (da D5, non adatte a dati strutturati). salvaNuovaVersione(String autore, Date data) senza id scheda (D5 identico). apriBozza() senza parametro. Firme invariate rispetto a D5; per implementare servirà stato interno in GestoreSchede o modifiche di firma (decisione da prendere).
12. MemoriaLocale (D5 e codice) gestisce solo sessione; la persistenza schede è prevista via AppDatabase/DAO, ma D5 non assegna operazioni di salvataggio schede a MemoriaLocale. D6 task cita "MemoriaLocale" come interfaccia: DA VERIFICARE.
13. Test esistenti: SchedaRilevamentoDaoTest cita TC-22/TC-23, StatoSchedaTest cita TC-24: corrispondono a D4.
14. Disciplina: D5 attributo String, D5 "Gruppo.disciplina: String" (D5:1096); nessun enum Disciplina nel codice né in D5.

## Mancanze (DA VERIFICARE)
- Elenco campi, menu a tendina, unità e intervalli per ciascuna delle 4 discipline (nessun deliverable). Valori di intervallo solo per giacitura.
- Elenco parametri ambientali esatti, unità, sensore (barometro citato come esempio), servizio meteo scelto/API (D1/D2 non lo nominano; ServizioMeteo senza URL/provider). Quota: solo in RF-20 testo.
- Regole di blocco/versionamento: se una scheda "definitiva" sia modificabile in qualunque stato, formato di VersioneScheda.dati (List<String>), numerazione (1..n?), snapshot vs diff; chi può modificare (stesso gruppo vs autore) — D3 dice "gruppo", D5 "del proprio gruppo".
- Conflitti di sync e gestione modifiche concorrenti "da definire" (D3/05_specifica.tex:161).
- Come gestire id (UUID client), uscita/stop/autore corrente: sessione (Ruolo in MemoriaLocale) e Uscita attiva non accessibili da GestoreSchede nello scheletro.
- Wireframe/layout delle schede, ElencoSchedeActivity, SchedaActivity: nessun mock-up in D5 (non verificate eventuali figure oltre il testo letto); D1 ha solo analisi di mock-up di BallMap/Field Lab (D1/04_soluzioni.tex:79-82).
- Strumenti di test: JUnit, JaCoCo, JMeter (RNF-04), Espresso presente in build.gradle (androidTestImplementation); nessun Mockito in dipendenze.
- Unità di conferma "entro 2 secondi" (RNF-02): misura su emulatore/dispositivo non specificata.
