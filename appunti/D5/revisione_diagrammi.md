# Revisione diagrammi UML D5 (sezione 4) rispetto a D3

File: `consegna/D5_I_paguri/sezioni/04_modelli_uml.tex`. Riferimenti D3: `02_modelli.tex` (UC a riga 115-338) e `03_requisiti_funzionali.tex`.
Non e stato modificato alcun .tex. Non e stata eseguita la compilazione.

## Sintesi

| Diagramma | Righe .tex | Esito |
|---|---|---|
| UC01 | 12-70 | da correggere (lifeline e metodi) |
| UC02 | 73-110 | da correggere (metodi) |
| UC03 | 113-177 | OK (solo allineamento metodi) |
| UC04 | 181-233 | OK |
| UC05 | 236-329 | da correggere (lieve) |
| UC06 | 332-389 | OK |
| UC07 | 392-464 | OK |
| UC08 | 467-544 | da correggere |
| UC09 | 547-596 | OK |
| UC10 | 599-676 | da correggere (lieve) |
| UC11 | 679-754 | OK |
| UC12 | 757-829 | da correggere |
| UC13 | 832-913 | da correggere (lieve) |
| UC14 | 916-988 | da correggere (lieve) |
| UC15 | 991-1047 | da correggere (lieve) |
| Classi dominio | 1080-1143 | da correggere (lieve) |
| Classi gestori 1/2 e 2/2 | 1146-1201 | da correggere |
| Stato SchedaRilevamento | 1220-1246 | da correggere |
| Stato AvvisoSOS | 1250-1268 | da correggere (lieve) |
| Component Diagram | 1296-1339 | da correggere (lieve) |
| Deployment Diagram | 1343-1370 | OK |

In totale: 7 OK, 14 da correggere (di cui 3 con problemi di sostanza: UC12, stato SchedaRilevamento, coerenza lifeline/gestori).

Gli scenari principali di UC03-UC15 sono completi e nell'ordine giusto. Anche tutte le alternative del D3 sono presenti, e il comportamento offline coincide con il D3. I problemi sono quasi tutti di nomi e di coerenza con le classi.

## Problemi trasversali (coerenza dei nomi)

T1. **Lifeline `:AppClient` e `:Server` non sono classi.** Il diagramma delle classi non ha `AppClient`, ma ha gestori (`GestoreSchede`, ...) e `ServerCentrale`. Tutti i messaggi a se stessi di `:AppClient` sono assegnati ai gestori (legenda riga 1173). Il collegamento resta implicito.
→ Aggiungere alla riga 7 (o alla legenda) una frase del tipo: ":AppClient indica l'insieme dei gestori dell'app; i messaggi a se stesso sono operazioni del gestore indicato nel diagramma delle classi; :Server e un'istanza di ServerCentrale". Oppure rinominare `:Server` in `:ServerCentrale`, che e gia il nome in classi, component e deployment. UC01 usa invece `:GestoreAuth` e `:SchermataLogin`, quindi lo stile e misto (vedi UC01).

T2. **Lifeline dei sensori con nomi diversi dalla classe `SensoriDispositivo`** (riga 1186):
- `:SensoriGPS` (UC06 riga 347, UC14 riga 933)
- `:Sensori (Mag/Acc)` (UC07 riga 407)
- `:Sensori (Cam/Mic/GPS)` (UC08 riga 482)

→ Usare `:SensoriDispositivo` in tutti e quattro, eventualmente con una nota "GPS" ecc.

T3. **Accodamento in coda di sincronizzazione.** UC05/06/08/10 usano `accodaPerSincronizzazione(...)` (classe `CodaSincronizzazione`). UC14 usa `accodaAvviso(coord)` (riga 972) e UC15 `accodaMessaggio(messaggio)` (riga 1031), e le classi `GestoreSOS` e `GestoreChat` hanno queste operazioni proprie. La legenda (riga 1173) dice invece che "tutti i gestori che salvano dati offline usano `CodaSincronizzazione`". Nei diagrammi delle classi non ci sono frecce di dipendenza verso `CodaSincronizzazione` ne verso `GestorePermessi`, benche la legenda li citi.
→ O si uniformano i nomi (`accodaPerSincronizzazione(avviso)` / `(messaggio)`), oppure si toglie la frase dalla legenda. In ogni caso aggiungere le frecce `dep` da `GestoreSchede`, `GestoreContenuti`, `GestoreMisure`, `GestoreSOS`, `GestoreChat` verso `CodaSincronizzazione`, e da `GestoreSchede`, `GestoreConsultazione`, `GestoreReport`, `GestoreChat` verso `GestorePermessi`.

T4. **Messaggi delle sequenze assenti dalle operazioni dei gestori**, mentre la legenda (riga 1173) afferma che le operazioni "sono ricavate dai messaggi dei diagrammi di sequenza". Mancanti (non esaustivo):
- `GestoreSchede` (riga 1182): `precompilaMetadati`, `salvaInElencoBozze`, `apriBozza`, `procediSenzaParametri`, `selezionaERichiediModifica(id)`, `modificaCampi`, `salva`, `apriElencoRilevamentiGruppo`, `cercaFiltraOrdinaElenco(criteri)`, `conservaVersioniPrecedenti`.
- `GestoreContenuti`: `inserisciNotaEInfo`, `salvaConservandoOriginale`.
- `GestoreSOS`: `confermaInvio`, `annulla`.
- `GestoreChat`: `scriviEInvia`.
- `GestoreGruppi`: `apriGestioneGruppi`, `selezionaStudenti`, `modificaMembri`.
- `GestoreUscite`: `selezionaNuovaUscita`, `inserisciDataEArea`.
- `GestoreMisure`: `verificaSensori`, `inserisciGiacitura`, `scegliInserimentoManuale`.
- `ServerCentrale`: `inviaCredenziali`, `consegnaMessaggio`, `notificaSOS`, `rendiDisponibileAiGruppi`, `gestisciConflitto` (se resta sul server, vedi UC12).

→ O si aggiungono, o si corregge la legenda in "le principali operazioni". Questo e il difetto piu diffuso: conviene correggere la frase della legenda e aggiungere almeno le operazioni usate dai diagrammi di stato.

T5. **Parametri diversi per la stessa operazione:**
- `salvaSessione(sessione)` (sequenza, riga 49) contro `salvaSessione(token)` (classe, riga 1154).
- `impostaRegoleGPS(mappaAttiva, limitazioniGPS)` (riga 152) contro `impostaRegoleGPS(mappa, limitazioni)` (riga 1153).
- `creaGruppo(nome, disciplina)` (riga 94) contro `creaGruppo(nome, disciplina, studenti)` (riga 1152).
- `validaDati(campi, formati, unita)` (UC10, riga 643) contro `validaCampi(obbligatori, formati, unita)` (riga 1182).
- `generaSintesi()` (riga 880) contro `generaSintesi(datiReport)` (riga 1161).
- `restituisciCoordinate()` (UC08, riga 513) contro `restituisciCoordinate(lat, lon)` (UC06, UC14).

## Diagrammi di sequenza

### UC01 - da correggere (D3 riga 125-126)
Scenario principale 1-6, 1a, 4a, 4b: presenti, ordine corretto, offline coerente (1a apre senza connessione; 4b chiede connessione).
- Riga 26-27: lifeline `:SchermataLogin` non esiste nel diagramma delle classi. Gli altri diagrammi usano `:AppClient`. → Sostituire `:SchermataLogin` con `:AppClient` (la schermata e un dettaglio dell'interfaccia, Sezione 5) e lasciare `:GestoreAuth`. In alternativa aggiungere la classe di confine al diagramma delle classi.
- Riga 45-46, 1151: `GestoreAuth` ha `faiLogin(email, pw)` che non compare mai. Il messaggio 3 `inserisciCredenziali` va a `SchermataLogin` e il 4 `verificaCredenziali` e inviato da questa. → Rinominare il messaggio 3 in `faiLogin(email, pw)` (verso `:GestoreAuth`) e tenere `verificaCredenziali` come messaggio a se stesso.
- Riga 47 `inviaCredenziali` e riga 1155: l'operazione manca in `ServerCentrale`, e manca la freccia `dep` `GestoreAuth` -> `ServerCentrale` (riga 1162 ha solo `gau -> mem`). → Aggiungere `+inviaCredenziali(email, pw)` al server e la freccia.
- Riga 55 `leggiSessione()` manca in `MemoriaLocale` (riga 1154). → Aggiungere `+leggiSessione()`.
- Riga 50 `esitoLogin(successo)` e un ritorno, ma in `GestoreAuth` e operazione (riga 1151). Coerente, solo da dichiarare come callback; nessuna modifica obbligatoria.

### UC02 - da correggere (D3 riga 140-141)
Passi 1-6, 3a, 5a presenti; offline coerente.
- Riga 92-95: i messaggi `apriGestioneGruppi`, `selezionaStudenti`, `modificaMembri` non sono operazioni di `GestoreGruppi` (riga 1152, che ha `creaGruppo(nome, disciplina, studenti)` e `mostraGruppoCreato()`). Vedi T4, T5. → Rinominare `mostraGruppo(membri)` (riga 104) in `mostraGruppoCreato()` o viceversa, e allineare `creaGruppo`.
- Riga 96: la 3a e un riquadro di nota, non un frammento. Accettabile; per uniformita con UC03 usare un `alt`.
- Riga 97 e 106: il messaggio `salvaGruppo` al server e disegnato prima dell'`alt` anche nel ramo 5a (senza connessione non viene inviato). → Spostare il passo 5 dentro il ramo "Connessione disponibile".

### UC03 - OK (D3 riga 155-156)
1-9, 1a (prosegue dal passo 4: coerente con riga 139-149) e 8a presenti nell'ordine giusto; offline: `conservaSulDispositivo` + avviso, come il D3. Solo allineamento nomi: `creaUscita(data, area)` (riga 1153) non compare nelle sequenze, che usano `selezionaNuovaUscita`, `richiediDataEArea`, `inserisciDataEArea`. → Usare `creaUscita(data, area)` al posto di `inserisciDataEArea` (riga 145) oppure togliere `creaUscita` dalla classe. T5 per `impostaRegoleGPS`.

### UC04 - OK (D3 riga 170-171)
1-6 e 4a presenti; il D3 non prevede alternative offline (precondizione: connesso) e il diagramma non ne inventa. `scartaFile` (riga 222) non e in `GestoreMateriali`: aggiungerlo, oppure rinominarlo in azione interna.

### UC05 - da correggere (lieve) (D3 riga 185-186)
1-10, 5a, 7a, 8a presenti; estensioni UC07/UC08/UC09 al passo 5 giuste; offline coerente (salvataggio locale + coda).
- Riga 270-274: il blocco `opt` ha solo testo; manca l'indicazione che lo studente puo anche proseguire senza estensioni. Accettabile.
- Riga 262-263: `precompilaMetadati` e riga 283-284 `salvaInElencoBozze` non sono in `GestoreSchede` (T4), ma sono usati dal diagramma di stato (righe 1228, 1233). → Aggiungerli alla classe.
- Riga 305-317: il frammento 8/8a e annidato nel ramo "Campi validi", corretto. L'evento `richiediParametriAmbientali` (riga 311) senza connessione non e raggiungibile: il D3 (8a) lo tratta come "nessuna fonte disponibile", e il diagramma fa lo stesso. OK.
- Riga 316-317: `procediSenzaParametri()` non esiste come operazione; sostituirlo con una nota o con `salvaSenzaParametri()` aggiunta a `GestoreSchede`.

### UC06 - OK (D3 riga 200-201)
1-6 e 2a presenti; ordine corretto (il passo 3 `mostraCoordinateSuMappa` dopo l'`alt` vale per entrambi i rami). Offline: `accodaPerSincronizzazione`, come il D3. La nota riga 388 ("richiamato da UC08") non e rispettata nel diagramma UC08 (vedi UC08).

### UC07 - OK (D3 riga 215-216)
1-5, 2a, 3a presenti. Nota: `verificaSensori()` (riga 417) e `inserisciGiacitura` non sono operazioni di `GestoreMisure` (T4). Riga 452: `appoggiaDispositivo()` e un'azione fisica ma e disegnata come messaggio verso `:AppClient`: va bene con la dicitura "(azione fisica)". Lifeline sensori: T2.

### UC08 - da correggere (D3 riga 230-231)
1-7, 2a, 5a presenti nell'ordine giusto.
- Riga 512 `leggiPosizioneStop() <<include UC06>>` e inviato direttamente a `:Sensori`. Ma UC06 prevede lo scenario completo (osservazioni, conferma) e `GestoreMisure.richiediRegistrazionePosizione()` (riga 1184), e la nota di UC06 (riga 388) dice "il messaggio 1 puo anche essere richiamato da UC08". Inoltre il nome `leggiPosizioneStop()` non esiste in `SensoriDispositivo` (`leggiPosizione()`, riga 1186). → Sostituire con `4. richiediRegistrazionePosizione() <<include UC06>>` verso il proprio gestore e, internamente, `leggiPosizione()` verso i sensori. Se si preferisce la versione semplice, rinominare in `leggiPosizione()`, e cambiare la nota di UC06.
- Riga 498-503: il frammento `alt` 2a vale solo per foto/nota vocale (la nota testuale non richiede permessi). Il D3 precondizione lo dice. Aggiungere al guard "(foto o nota vocale)".
- Riga 492 `verificaPermessi()` in conflitto di nome con `GestorePermessi.verificaPermessi(sezione)` (riga 1160), semantica diversa (permessi Android, non ruoli). → Rinominare in `verificaPermessiDispositivo()`.
- Riga 514-515 `associaMetadati(coord, data, ora)`: ok (in `GestoreContenuti`). `salvaConservandoOriginale()` e `inserisciNotaEInfo` assenti dalle classi (T4).
- Riga 482: T2.

### UC09 - OK (D3 riga 245-246)
1-4 e 2a presenti. Solo un attore, come nel D3. Nota riga 595: "solo due attori sono coinvolti" e impreciso: c'e un solo attore (Studente) e un solo oggetto di sistema. → "in questo caso il diagramma ha un solo attore e l'app, perche la ricerca e locale".

### UC10 - da correggere (lieve) (D3 riga 260-261)
1-8, 3a, 8a presenti; il D3 non prevede un ramo offline, il diagramma salva localmente e accoda: coerente con RF-10.
- Riga 643: `validaDati(campi, formati, unita)`; il D3 dice "come nel passo 7 di UC05", quindi usare `validaCampi(obbligatori, formati, unita)`.
- Riga 621: `cercaFiltraOrdinaElenco(criteri)` (RF-13) non e in nessun gestore. → Aggiungerlo a `GestoreSchede` (o a `GestoreConsultazione`).
- Riga 625: `verificaPermessiModifica(id)` ok (in `GestorePermessi`). `conservaVersioniPrecedenti()` (riga 660) e `salvaNuovaVersione` (ok): il primo non e in classe; il D3 dice un solo passo ("salva la nuova versione e conserva le precedenti"): fonderli in `salvaNuovaVersione(autore, data)`.
- Il frammento opt 8a e disegnato dopo la conferma: coerente col D3 ("8a. consulta lo storico").

### UC11 - OK (D3 riga 275-276)
1-4, 2a, 2b presenti; offline: `segnalaConnessioneNecessaria()` come D3; la consultazione usa dati locali (`caricaContenutiLocali`). Dettaglio: il guard 2b (riga 710) "Mappa disattivata... (utente studente)" dovrebbe precisare "se la sezione scelta e la mappa". `filtraOrdinaOSeleziona(criteri)` (riga 746) manca in `GestoreConsultazione` (T4).

### UC12 - da correggere (D3 riga 290-291, RF-10)
Passi 1-5, 2a, 3a presenti.
- Riga 803-804 e 1189: `gestisciConflitto()` e disegnato come messaggio a se stesso del `:Server`, ma in classe appartiene a `GestoreSincronizzazione` (client). Il D3 (3a) non dice dove. → Scegliere: o spostare il messaggio su `:AppClient` (coerente con le classi), o aggiungere `gestisciConflitto()` a `ServerCentrale` e toglierlo dal gestore.
- Riga 810 `registraDati` ok. Riga 805 `rendiDisponibileAiGruppi`/`registraDati` ok in server solo con T4.
- Riga 824: `mostraEsito("Dati allineati")` all'Utente non e nel D3 (la sincronizzazione parte da un evento automatico; RF-10 dice "automaticamente"); l'Utente non invia nessun messaggio. → Togliere la lifeline `:Utente` e il messaggio, oppure marcare come `% DA VERIFICARE` che l'app avvisi l'utente. Il D3 elenca l'Utente come attore primario, quindi, se si tiene, motivare con "visibile nello stato dei dati".
- Riga 1189 e riga 819-821 `aggiornaStatoDati()`, `aggiornaDataUltimaSync()` ok.

### UC13 - da correggere (lieve) (D3 riga 305-306)
1-6, 3a, 3b, 4a presenti. Solo `:Utente` e `:AppClient`, come il D3 (nessun attore secondario).
- Riga 880-884: `generaSintesi()` e `integraNelReport` sono messaggi a se stesso di `:AppClient`, ma `generaSintesi` appartiene a `AssistenteLLMLocale` (riga 1161), una classe/componente a parte (component diagram riga 1321). → Aggiungere la lifeline `:AssistenteLLMLocale` con `generaSintesi(datiReport)` e `restituisciBozza(testo)`.
- Riga 862 `generaReportLocale()` non esiste in `GestoreReport`: usare `generaReport()` con la nota "solo dati locali" oppure aggiungere l'operazione.
- Riga 907 `usaAppDelDispositivo(file)` non e in `GestoreReport`. Non essenziale.
- Riga 888: la verifica del permesso e posta dopo 3b; il D3 (4a) la lega al passo 4. Va bene.

### UC14 - da correggere (lieve) (D3 riga 320-321, RF-28)
1-6, 3a, 5a presenti nell'ordine giusto; senza connessione: `accodaAvviso` + stato "In attesa", come il D3.
- Riga 933-935: colori invertiti rispetto agli altri diagrammi (`:Server` grigio, `:Docente` arancione). Inoltre il D3 elenca come attori solo Studente e Docente: il GPS e un attore secondario in UC06 ma non in UC14. → Aggiungere "Sensori del dispositivo (GPS)" come attore secondario in D3 UC14, oppure togliere la lifeline (non preferibile). Se si modifica il D3 serve una nota di coerenza. Per T2, usare `:SensoriDispositivo`.
- Riga 971-973: nel ramo 5a manca l'invio successivo ("appena possibile", D3). La nota riga 987 lo dice solo a parole. → Aggiungere in fondo al ramo 5a `inviaAvviso(coord)` al ritorno della connessione e `mostraStato("Inviato")`, in coerenza con il diagramma di stato (transizione `when(connessione disponibile)`, riga 1263).
- T3: `accodaAvviso` (non in `CodaSincronizzazione`).
- `confermaInvio`, `annulla`, `richiediConferma` assenti da `GestoreSOS` (T4).

### UC15 - da correggere (lieve) (D3 riga 335-336, RF-27)
1-5 e 5a presenti; offline coerente (messaggio in attesa).
- Riga 1008: lifeline `:Destinatari` non e una classe. Gli utenti sono `Utente` (riga 1100). → Rinominarla `:Utente (destinatario)`.
- Riga 1031: T3.
- Riga 1039 `consegnaMessaggio` e `inviaMessaggio` (riga 1037): `inviaMessaggio(testo)` e in `ServerCentrale`; `consegnaMessaggio` no (T4).
- `scriviEInvia(testo)` (riga 1022) assente da `GestoreChat`.

## Diagrammi delle classi

### Entita del dominio (righe 1080-1143) - da correggere (lieve)
- Riga 1095: `SchedaRilevamento.stato: StatoScheda`. I valori dovrebbero coincidere con gli stati del diagramma di stato (Bozza, In compilazione, In attesa di sincronizzazione, Sincronizzata, In modifica) e con la Sezione 2 (riga 15: solo Bozza / In attesa / Sincronizzata). → Citare i valori in nota o rendere esplicito che `In compilazione` e `In modifica` sono stati transitori non persistiti.
- Riga 1096: `AvvisoSOS.stato: StatoAvviso` con valori In attesa / Inviato / Ricevuto: coerente col D3 (UC14 passo 6) e con il diagramma di stato.
- Riga 1126: relazione `doc - usc` "organizza" ok (UC03). Manca una relazione `Studente - Gruppo - Scheda` ok. La relazione `Messaggio -> Utente` "mittente" ok; manca `Messaggio -> Utente` destinatari (sono nella `Conversazione` via `ute - con`). OK.
- Nessuna classe per `Bozza` o `CodaSincronizzazione` nel dominio: `CodaSincronizzazione` e solo nei gestori. Accettabile, ma va menzionata la relazione `CodaSincronizzazione` -> elementi (scheda, punto, avviso, messaggio) per T3.

### Gestori 1/2 e 2/2 - da correggere
- T3, T4, T5 sopra.
- Riga 1162: manca `GestoreAuth -> ServerCentrale`; mancano `GestoreSchede -> MemoriaLocale` e le dipendenze di `GestoreSchede`, `GestoreContenuti`, `GestoreMisure` verso `MemoriaLocale` (le operazioni `salvaSchedaSulDispositivo`, `salvaInScheda` salvano in locale).
- Riga 1197: unica associazione con molteplicita (`GestoreSincronizzazione`-`CodaSincronizzazione`), le altre sono `dep`. Va bene.
- `ServerCentrale` e duplicata in due diagrammi (dichiarato nella legenda riga 1201): ok.
- Riga 1189 `gestisciConflitto()`: vedi UC12.

## Diagrammi di stato

### SchedaRilevamento (righe 1220-1246) - da correggere
Confronto con RF-09, RF-10, RF-12, RF-13 e UC05/UC10/UC12.
- RF-09 (bozze): presente (In compilazione <-> Bozza, `salvaComeBozza()`/`apriBozza()`). La 7a del D3 ("salva come bozza" dopo campi errati) e coperta dallo stato di partenza. OK. Ambiguo: la bozza non va in coda di sincronizzazione (`entry / salvaInElencoBozze(scheda)` senza `accodaPerSincronizzazione`), mentre RF-10 dice "dati locali". → Aggiungere una nota "le bozze restano sul dispositivo" e mettere `% DA VERIFICARE` con il docente, perche il D3 non lo specifica.
- RF-10 e UC12: la transizione `att -> syn` ha evento `inviaDatiInCoda(dati) [connessione attiva]` (riga 1239). Ma il D3 (UC12 passi 2-3, alternativa 2a) fa passare a "sincronizzata" solo dopo la conferma del server (`confermaRicezione`): i dati non confermati restano in coda. → Cambiare in `confermaRicezione() / aggiornaStatoDati(), aggiornaDataUltimaSync()` e lasciare l'autoloop `inviaDatiInCoda [connessione interrotta]`. La 3a (conflitto) non e modellata: aggiungere nota "conflitto: da definire (RF-10)".
- RF-12 / UC10: manca la modifica di una scheda ancora "In attesa" (non sincronizzata). Nel diagramma `In modifica` e raggiungibile solo da `Sincronizzata`. Il D3 UC10 non impone che il rilevamento sia sincronizzato (precondizione: appartiene al gruppo). → Aggiungere transizione `att -> mod` con `selezionaERichiediModifica(id) [modificabile]`, oppure dichiarare in nota il vincolo.
- In `In modifica` manca l'uscita senza salvare (annulla): aggiungere `annulla()` verso lo stato precedente, oppure nota. Il D3 non lo prevede: minore.
- RF-13: gli stati usati per filtrare (stato di revisione e di sincronizzazione) corrispondono agli stati del diagramma: ok. Manca "stato di revisione", assente anche in D3 UC10 e nelle entita: da non inventare.
- Riga 1233: l'evento iniziale `selezionaNuovoRilevamento(idStop)` ok con UC05 passi 1-4.
- Riga 1241: `salva()` [dati validi] / `salvaNuovaVersione` ok con UC10 passi 6-8; ma la transizione porta ad `att`, e la nuova versione e in coda (D3 postcondizione): coerente.

### AvvisoSOS (righe 1250-1268) - da correggere (lieve)
Confronto con RF-28 e UC14.
- Gli stati In attesa / Inviato / Ricevuto e le transizioni corrispondono al D3 (passi 5-6, 5a) e al sequence UC14. OK.
- Riga 1261-1262: dallo pseudostato iniziale partono due transizioni con evento `confermaInvio()` e guardia. In UML lo pseudostato iniziale ha una sola transizione, senza evento. → Aggiungere uno stato `Creato` / `Confermato` (o un pseudostato di scelta) con le due uscite con guardia [connessione disponibile] / [connessione assente].
- Manca il caso "annullato" (3a): corretto, perche in tal caso nessun avviso esiste. Aggiungere una nota.
- Non c'e stato finale: scrivere nella legenda "Ricevuto e lo stato conclusivo".

## Component Diagram e Deployment Diagram

### Component Diagram (righe 1296-1339) - da correggere (lieve)
- Riga 1283: il macro `\cmp` stampa `<< >>` vuoto (`\guillemotleft \guillemotright`). → Scrivere `\guillemotleft component\guillemotright`.
- I gestori elencati coincidono con quelli del diagramma delle classi (Rilevamento, Comunicazione, Consultazione e report, Autenticazione e permessi, Uscite/gruppi/materiali, Sincronizzazione): OK. `AssistenteLLMLocale`, `ServizioMeteo`, `SensoriDispositivo` e `MemoriaLocale` ci sono.
- Riga 1325-1334: manca la dipendenza `Rilevamento` -> `Libreria mappe` (UC06 mostra le coordinate sulla mappa) e `Comunicazione` -> `Server centrale` (segnalata solo dal package). Minore.
- Riga 1314 "MemoriaLocale (SQLite)" ma il deployment dice "Room / SQLite" (riga 1354): uniformare in "Room / SQLite".
- La classe `GestorePermessi` e nel componente "Autenticazione e permessi": coerente con UC11, UC13, UC15.

### Deployment Diagram (righe 1343-1370) - OK
Coerente con Sezione 2 (Java, Room/SQLite, mappe offline OpenStreetMap, server con autenticazione, sincronizzazione, messaggi e avvisi, DB centralizzato; molteplicita 1..* / 1). Solo da verificare "Gemma": compare in D1/D3 ma non in `appunti/D5/contesto.md`. Aggiungere `% DA VERIFICARE` se non confermato.

## Correzioni da fare per priorita

1. UC12: decidere dove vive `gestisciConflitto()` e togliere `:Utente`/`mostraEsito` o motivarli.
2. Stato SchedaRilevamento: evento di transizione verso Sincronizzata (`confermaRicezione`), modifica da "In attesa", nota sulle bozze.
3. UC01: sostituire `:SchermataLogin` con `:AppClient`, usare `faiLogin`, aggiungere `inviaCredenziali`/`leggiSessione` e le frecce `dep`.
4. UC08: usare `richiediRegistrazionePosizione()` / `leggiPosizione()` invece di `leggiPosizioneStop()`, rinominare `verificaPermessi` del dispositivo.
5. T1-T5: frase di raccordo per `:AppClient`/`:Server`, `:SensoriDispositivo`, unificazione di `accoda...`, legenda sulle operazioni, parametri.
6. AvvisoSOS: stato intermedio dopo `confermaInvio`; UC14 aggiungere l'invio dopo 5a.
7. Component Diagram: stereotipo `<<component>>`.
