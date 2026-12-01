# Revisione D4 — Sezioni 1-8 (Piano di Testing) — giro 1

Esito: DA CORREGGERE

Compilazione: il PDF di 22 pagine è generato senza errori. Non ci sono overfull né riferimenti indefiniti. Nel PDF le tabelle restano nei margini e hanno stile uniforme. Il log segnala solo Font Warning sui simboli matematici di `03_criteri.tex`. Non sono segnalate le decisioni già prese dal team (RF-04 e RF-07 Alta, nessuna persona nominata nelle sezioni 2 e 6, TC nella sezione 4).

Nota sui nomi dei file: i sorgenti `07_`, `08_` e `09_` sono le sezioni 6, 7 e 8 del PDF. Le righe sotto sono quelle dei file sorgente.

## Bloccanti

- [informazioni.tex:29, frontespizio.tex, storico.tex:13] Data di consegna e data di emissione ancora `gg/mm/2026`. → Compilarle alla consegna (formato gg/mm/aaaa, secondo `stile.md`).
- [08_requisiti_hw_sw.tex:2-4, 20, 23, 25] Marcatori `TODO` ancora presenti (modelli dei telefoni, specifiche dei PC, server reale). → Risolverli o convertirli in `% DA VERIFICARE` e rimuovere il commento "Punto 6" e il TODO di riga 3.
- [08_requisiti_hw_sw.tex:20] "tre con Android 16 o 17" non è in D1-D3. Il D1 (05_tecnica.tex:22) prevede un solo dispositivo fisico. 08 afferma anche PC "sia Windows che macOS", senza fonte. → Allineare al D1 o confermare con il team e marcare `% DA VERIFICARE`.
- [01_introduzione.tex:44-56] Il paragrafo sull'AI (slide 23) è incompleto. Resta il `DA VERIFICARE` sullo strumento e non è nominato alcuno strumento. Gli obiettivi sono generici ("alcune sezioni"). La "revisione critica" è un elenco di modifiche editoriali. Mancano le allucinazioni vere, cioè informazione estratta, errore individuato e correzione, che la slide chiede esplicitamente. Le voci elencate non sono verificabili. → Indicare strumento e uso per sezione. Riportare 3-4 errori reali con la forma "l'AI aveva scritto X, il controllo su D3/D2 ha mostrato Y, corretto in Z". Sono utilizzabili gli errori trovati in questa revisione: RNF-11 con "disciplina" o "connessione", scenari associati a RNF non pertinenti, soglie di copertura 80/85% non presenti nel D3, rimandi di sezione sbagliati.
- [07_registrazione.tex:7 e 04_verifica_requisiti.tex:3] Il formato del caso di test non copre la slide 45. Nella sezione 4 ogni TC è una frase "condizione, allora esito atteso". Non ci sono campi separati per Precondizioni, Valori di input, Output attesi e Postcondizioni attese. La priorità per TC compare solo come intervalli in `03_criteri.tex:49-50`. Il registro della sezione 6 ha le colonne TC, Requisito, Output riscontrato, Esito, Priorità. Manca "Postcondizioni riscontrate". Non è detto dove e in che file sta il registro. → (a) Dichiarare nella sezione 4 che precondizione e input stanno prima della virgola e output e postcondizioni dopo. (b) Aggiungere la colonna Priorità per TC, oppure rimandare esplicitamente a `03_criteri.tex` per l'elenco TC→priorità. (c) Nella sezione 6 aggiungere "Postcondizioni riscontrate" e indicare il file o il foglio del repository che contiene il registro.
- [05_schedule_del_testing.tex:55-59] Ruoli di test ("Responsabile QA", "Test hardware", "Test interfaccia", "Test logica e dati", "Test di accettazione") e ore (45 h in totale, ripartite per persona) non sono in D1-D3. Il D2 (02_organizzazione.tex:20-21) attribuisce solo a Taj Uddin "testing e Quality Assurance" e dichiara una struttura paritetica. → Togliere i ruoli e assegnare le aree senza titoli. Oppure marcare ore e assegnazioni come `% DA VERIFICARE` e confrontarle con la stima del D2 (Sezione 5).
- [05_schedule_del_testing.tex:67] "Tutti i test di regressione devono dare esito positivo" contraddice la convenzione del documento. Nella sezione 1 (`01_introduzione.tex:35`) e nella sezione 6 (`07_registrazione.tex:11`) l'esito positivo significa malfunzionamento rilevato. → "tutti i test di regressione devono risultare superati (esito negativo)".

## Importanti

- [03_criteri.tex:31, 43] "Sezione~1" come rimando alle tecniche (JUnit/JaCoCo; ispezione a 4 ruoli). → Sezione~2.
- [03_criteri.tex:47] "ripresa nella Sezione~3" è un autoriferimento. → Sezione~4 (classificazione dei requisiti per priorità).
- [02_tecniche.tex:64] "pull request (D2, Sezione~3)". Le pull request sono in D2 Sezione 4 (04_tecnici.tex:61, 72). → D2, Sezione~4.
- [02_tecniche.tex:34] "JUnit ... (D2, Sezione~4)". Il D2 non nomina JUnit. → Togliere il rimando, oppure scrivere "strumento scelto dal team per questo piano".
- [08_requisiti_hw_sw.tex:45-48] La colonna Riferimento dice "Sezione~2" per JUnit, JaCoCo ed Espresso. Espresso non compare nella sezione 2. → Aggiungerlo alla sezione 2 (test di integrazione), oppure cambiare il rimando in Sezione~2 solo per JUnit e JaCoCo.
- [08_requisiti_hw_sw.tex:53] Git e GitHub rimanda a "Sezione~7", che è questa stessa sezione. → "D2, Sezione~4" o "Sezione~6".
- [03_criteri.tex:36 e 02_tecniche.tex:58] RNF-11 è descritto in modo diverso. 03 scrive "ruolo, gruppo e connessione". 02 scrive "ruolo, gruppo e disciplina". Il D3 dice solo ruolo e gruppo. → Usare "ruolo e gruppo" in entrambi (la disciplina riguarda RF-04).
- [03_criteri.tex:42] Gli scenari sono associati a RNF non pertinenti. La perdita del segnale GPS non è RNF-08 (autonomia). La rotazione dello schermo non è RNF-10 (leggibilità al sole). La revoca dei permessi Android non è RNF-11 (accesso per ruolo e gruppo). → Eliminare i codici RNF dagli scenari, oppure associarli ai requisiti giusti (RNF-07 per la chiusura forzata, RF-16 e RF-08 per il GPS).
- [03_criteri.tex:34-35, 49-50; 05_schedule_del_testing.tex:9, 66] Le soglie 80% decisioni, 85% istruzioni, 100% P1 e 90% P2 non sono in D1-D3. Sono scelte di progetto non marcate. Inoltre "zero difetti aperti" (03) e "nessun bug bloccante" (05) sono criteri diversi per la stessa release. → Marcarle come obiettivi scelti dal team (`% DA VERIFICARE`) e rendere uniformi i due criteri.
- [03_criteri.tex:22, 04_verifica_requisiti.tex:36] RF-16 nel D3 è acquisizione automatica da GPS. L'inserimento manuale di coordinate (TC-44, TC-45) e il BVA su latitudine e longitudine non derivano dal D3. Anche gli intervalli 0-90°, 0-360° e il pH 0-14 non sono nel D3 (RF-19 dice "direzione e inclinazione"; il termine "pendenza" in 03 non coincide). → Citare la fonte (D3, RF-11 o RF-19) o marcare i limiti come ipotesi. Usare la parola "inclinazione".
- [05_schedule_del_testing.tex:30] T2 "Progettazione test case black-box (TC-01 -- TC-76)" con periodo 01/12-07/12 e consegna D5. I TC-01..76 sono già in questo D4. Anche la Fase 1 cita il D5 senza scadenza nota. → Riformulare T2 come "scrittura dei dati di test e del registro a partire dai TC del D4", oppure togliere la parola "progettazione". Marcare la scadenza D5 `% DA VERIFICARE`. T1 ha periodo 25/11-30/11 e consegna D4 senza data nota.
- [02_tecniche.tex:19, 47; 03_criteri.tex:26] Il pairwise è dichiarato per RF-04 e RF-10 (ruolo × rete × disciplina, 24 combinazioni). Nella sezione 4 però RF-04 ha 3 TC (TC-12/13/14) e nessun TC varia la rete. RF-10 ha 3 TC. La tecnica non è applicata. → Aggiungere TC o una tabella con i casi pairwise scelti (12 righe al minimo 4×3), oppure limitare il pairwise a ciò che è davvero coperto.
- [02_tecniche.tex:21, 54-58] La tecnica è "copertura delle condizioni". La slide 25 parla di "copertura dei valori critici", che è un criterio diverso. Non c'è un esempio concreto del progetto per l'`if` composto. → Aggiungere il riferimento alla slide 25 o un esempio (ruolo ∧ gruppo in RF-04).
- [02_tecniche.tex:36, 08_requisiti_hw_sw.tex:28] "test di sistema ... fino all'esportazione dei dati". RF-30 è verificato in sezione 4, ma "esportazione CSV, PDF" in 02:95 sono formati non indicati dal D3 per RNF-19, che dice solo "formati standard". → Verificare nel D3 (RF-30) o scrivere "formati standard".
- [Slide 31, 33, 44] Tecniche delle slide non trattate: error guessing (slide 33), globalizzazione (slide 44) e la strategia di selezione per la regressione (slide 31). Le ultime due non sono giustificate. → Una riga che motivi l'esclusione della globalizzazione (app in italiano) e che citi l'error guessing nell'inspection.
- [09_vincoli.tex:18] "Non è possibile eseguire un testing esaustivo" è attribuito al calendario. La slide 7 lo fa derivare dal numero di combinazioni (5^20 esecuzioni). → Spostare la frase nel contesto giusto o riformularla ("il calendario riduce ulteriormente i test eseguibili").
- [09_vincoli.tex:20 e 08:20] Il vincolo "solo smartphone personali" è in tensione con "tre telefoni Android 16/17" e con il D1 ("un dispositivo fisico"). → Unificare i numeri dopo la conferma del team.

## Minori

- [03_criteri.tex, 05_schedule_del_testing.tex] Si usa la prima persona plurale ("definiamo", "abbiamo stabilito", "puntiamo"). Le altre sezioni usano la terza persona. → Terza persona ("il team").
- [03_criteri.tex:3, 15, 37] Formule da testo generato: "Per questo motivo abbiamo stabilito dei criteri precisi", "indispensabile per essere certi". Il termine "teorema di Goodenough-Gerhart e Dijkstra" è impreciso: spiegare in una frase che nessun criterio può essere sia affidabile sia valido. Manca un esempio dal progetto per affidabile/valido. → Riformulare e aggiungere un esempio (RF-11).
- [03_criteri.tex:15] Sezione lunga e ridondante con la sezione 2 (classi di equivalenza, BVA, pairwise, copertura ripetuti). → Rimandare alla sezione 2 e dire solo il criterio di scelta, non la tecnica.
- [01_introduzione.tex:5] Dice che il piano verifica "da RF-01 a RF-32", ma 5 RF sono esclusi (sezione 4). → "27 dei 32 RF (esclusi i cinque a priorità Bassa)".
- [01_introduzione.tex:26] Il titolo "Tecniche di Testing nel Software" della slide non è verificato. → Controllare il titolo reale del PDF IS_08.
- [08_requisiti_hw_sw.tex:5-6] Manca la riga vuota tra il paragrafo e `\subsection`. Righe spezzate in celle (Espresso, Network Inspector). → Sistemare.
- [informazioni.tex:34] Il ruolo è "Team Leader", ma il D2 (Sezione 2) usa "Referente di Progetto" (incoerenza interna al D2). → Scegliere un termine e allinearlo ai deliverable precedenti.
- [06_pianificazione.tex] File orfano non incluso da `main.tex`. → Rimuoverlo prima della consegna.
- [05_schedule_del_testing.tex:41] "Per evitare che chi scrive il codice sia influenzato nel testarlo" non è coerente con il D2, dove la revisione è già "un membro diverso dall'autore". → Rimandare al D2 (04_tecnici.tex:61).

## Copertura delle slide

| Punto (slide) | Dove nel documento | Stato |
|---|---|---|
| 46.1 Tecniche di testing (sl. 11-44) | Sez. 2 (black-box, white-box, regressione, statica, RNF), parziale in 3 | Presente. Mancano globalizzazione, error guessing e riferimento ai "valori critici" (sl. 25, 33, 44) |
| 46.2 Criteri di scelta dei casi di test (sl. 9-10, 14, 23-27, 31) | Sez. 3 | Presente (affidabile/valido, Goodenough-Gerhart, Dijkstra, coperture). Rimandi errati, soglie non fondate, nessun esempio concreto per affidabile/valido |
| 46.3 Modalità di verifica dei singoli requisiti | Sez. 4 (27 RF con TC-01..76, 19 RNF con soglia) | Presente. Tracciabilità RF→TC completa. Formato TC non separa i campi richiesti |
| 46.4 Schedule: tempo e risorse | Sez. 5 (fasi, calendario, ore, criteri di uscita) | Presente. Ruoli e ore non verificabili. Esito positivo usato in senso inverso. T2 incoerente |
| 46.5 Registrazione dei test (sl. 45) | Sez. 6 | Parziale. Manca "Postcondizioni riscontrate"; priorità per TC non presente; luogo del registro non indicato |
| 46.6 Requisiti HW/SW | Sez. 7 | Presente ma con TODO e dati non verificabili |
| 46.7 Vincoli | Sez. 8 | Presente (calendario, risorse, dispositivi, campo, carico, privacy). Un punto da riformulare |
| Formato TC (sl. 45): Output riscontrato, Esito, Priorità | Sez. 6 (registro), 3 (priorità per intervalli) | Parziale. Output riscontrato ed Esito sì. Priorità per TC solo in 03. Postcondizioni riscontrate no |
| Uso dell'AI (IS_01 sl. 23) | Sez. 1.4 | Parziale. Strumento non indicato, allucinazioni non documentate |
| Consegna in pdf e sorgente (IS_01 sl. 14) | main.tex e PDF | OK. Date da compilare |
