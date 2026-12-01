# Revisione consistenza D4 — sezioni 2, 6 e sottosezione 1.4

Esito: DA CORREGGERE

Nota: non ho compilato il documento (latexmk avrebbe riscritto file della consegna, non permesso). Le verifiche sono solo sui sorgenti. Rimandi D2/D3 controllati: D2 Sez. 2 = organizzazione (per moduli successivi), Sez. 3 = rischi, Sez. 4 = strumenti, pull request, qualità; D3 Sez. 2 = UC, 3 = RF, 4 = RNF, 5 = specifica. I rimandi "Sezione~N" in 02 e 06 sono tutti corretti. Gli RNF, le soglie (5 s, 2 s, 1 s, 70 utenti, 5 min, Android 8, 5.000 specie) e i codici RF/RNF/TC citati in 02 e 06 esistono in D3 e in 04 e coincidono.

## Bloccanti

- [01_introduzione.tex:44] "Come richiesto dal , si dichiara..." Il riferimento è mancante (resta uno spazio vuoto prima della virgola). → Completare con la fonte reale, ad esempio "dalle slide del corso (2026\_IS\_01, sl. 23)", come dice slide.md.
- [01_introduzione.tex:49 vs 02_tecniche.tex:94] La voce 1.4 su RNF-11 dice che il testo ora riporta solo "ruolo e gruppo", ma la riga Sicurezza della tabella 2 parla di "dati di altri gruppi, ruoli o discipline". La voce non è vera, e D3 e 04 (RNF-11) non nominano la disciplina. → In 02:94 scrivere "a dati di altri gruppi e a funzioni di altri ruoli", come in 04:76.

## Importanti

- [06_registrazione.tex:7 vs slide 45 e 04:3] Il registro ha solo le colonne TC, Requisito, Priorità, Output riscontrato, Postcondizioni riscontrate ed Esito. Mancano o non sono richiamati i campi del formato TC della slide 45: descrizione, precondizioni, input, output attesi, postcondizioni attese. In 04 compaiono fusi nel formato "condizione, allora esito". → Aggiungere una frase: "descrizione, precondizioni, valori di input, output attesi e postcondizioni attese sono quelli del caso di test in Sezione~4 (la parte prima della virgola e quella dopo)", oppure aggiungere le colonne. Questo completa il punto 5 della slide 46. La voce 1.4 sulla colonna aggiunta è vera, ma il registro resta incompleto.
- [02_tecniche.tex:17-27 vs 03_criteri.tex:27] La tabella e la sottosezione black-box di 02 non citano la tecnica della transizione di stato, che 03 applica a RF-08, RF-09 e RF-10. → Aggiungere in 02 una riga "Transizione di stato, Mirato, offline e sincronizzazione (RF-08, RF-09, RF-10)" con un punto nell'elenco black-box, oppure toglierla da 03.
- [02_tecniche.tex:64 vs 05:67 e 03:50-52] Regressione. In 02 prima del rilascio si ripetono i manuali a priorità Alta, mentre il criterio di uscita v1.1 di 05 chiede tutti i test di regressione P1 e P2 superati. 04:3 dice che la priorità serve a scegliere i test di regressione. → Allineare: in 02 "i casi manuali P1 e, per la v1.1, anche i P2", oppure correggere 05:67.
- [02_tecniche.tex:11,35,54,73,91,94 e 06:16,20 vs fonti] Strumenti e valori non presenti in slide e D1-D3 e non marcati: JUnit, Espresso, JaCoCo, Lint, Network Inspector (Postman e JMeter sono già accettati, in slide 19), l'inspection a 4 persone con lettore/ispettore/moderatore, il gruppo "di 4 persone" (la slide dice "almeno 4"). Nota: 02 non nomina Network Inspector, che invece compare in 07:51. → Mettere un `% DA VERIFICARE` oppure una frase unica in 07 ("scelte del team per questo piano"), usare "almeno 4 persone" in 02:69 e nominare Network Inspector in 02:94 o toglierlo da 07.
- [06_registrazione.tex:7-8, 21, 25] Percorso e formato del registro non decisi (marcatore presente, giusto) ma il testo li afferma già: "conservato nel repository", "lo storico resta nella cronologia dei commit", verbale "nel repository". Inoltre sono inventati senza marcatore l'etichetta `bug` e la scala di gravità (bloccante, alta, media, bassa); D2 usa le issue solo per modifiche ai requisiti. → Marcare `% DA VERIFICARE` oppure dichiararli scelte del piano; togliere la ripetizione di "conservato nel repository" (riga 3 e 7).
- [02_tecniche.tex:95 vs 04:78-84] Formati esportati: 02 dice "(CSV, PDF)", D3 RF-30 dice "CSV, PDF, ..." e 04 TC-73 aggiunge Excel. → Scrivere "(ad esempio CSV, PDF, Excel)" in 02.
- [01_introduzione.tex:46-52] Le voci pairwise, pull request e intervalli sono vere (vedi tabella); la voce 1.4 sul pairwise e la prima del RNF-11 non sono verificabili nella forma "era previsto per RF-04 e RF-10" perché la versione precedente non è nei file (accettabile come cronaca). → Nessuna azione, salvo mantenere la voce RNF-11 solo dopo la correzione del bloccante.

## Minori

- [06_registrazione.tex:20-21] Mancano righe vuote tra la registrazione dei test non funzionali e il verbale di inspection/walk-through: le due frasi sono un unico paragrafo. → Separare in due paragrafi, oppure aggiungere una sottosezione "verifica statica".
- [06_registrazione.tex] Nessuna indicazione su come si registrano i test di accettazione con i docenti (02:37). → Una riga: "come i casi di test manuali, con sessione e ambiente".
- [02_tecniche.tex:92 vs 04:72] RNF-07: 02 dice "durante il salvataggio", 04 dice "prima, durante e dopo". → Uniformare a "prima, durante e dopo".
- [02_tecniche.tex:54 vs 03:33-35] Le classi white-box in 02 includono RF-26 e RF-03; le soglie di copertura in 03 (80% decisioni, 85% istruzioni) valgono per altre classi. 02 non cita le soglie. → Aggiungere "con le soglie della Sezione~3".
- [02_tecniche.tex:46] Intervalli dichiarati come scelta del piano in 02, ma non in 04 (TC-50: direzione 0-360, inclinazione 0-90 senza avvertenza; TC-45 invece la ha). → Aggiungere in 04 TC-50 "(intervalli scelti dal piano)".
- [02_tecniche.tex:3,58,69] Frasi lunghe (righe 58 e 69: più di 60 parole). → Spezzare dopo "visibilità," e prima di "la checklist raccoglie".
- [02_tecniche.tex:99] Il paragrafo sulla globalizzazione compare come frase isolata a fine sezione. → Spostarla in apertura della sottosezione "Test dei requisiti non funzionali" o lasciarla (non è un errore).
- Residui di testo generato: nessuna formula tipica nelle sezioni 2 e 6; unico residuo il commento `% DA VERIFICARE` (06:8) e il TODO di 07:2-4, fuori dall'ambito.

## Coerenza con le slide (punti 1 e 5 della slide 46)

- Punto 1 (tecniche): black-box (classi di equivalenza, valori limite, pairwise), white-box (istruzioni, decisioni, condizioni, cammini), regressione, inspection, walk-through, non funzionali: tutti presenti. Manca la transizione di stato (vedi Importanti).
- Punto 5 (registrazione): esito positivo = malfunzionamento rilevato, negativo altrimenti, output e postcondizioni riscontrate presenti; precondizioni, input, output attesi e postcondizioni attese non richiamati (vedi Importanti).
- Convenzione dell'esito: uguale in 01:35, 05:67 e 06:12,25 (03 non la menziona). 04 usa "Superato", coerente.

## Tabella voci 1.4

| Voce 1.4 | Verificata | Note |
|---|---|---|
| Pairwise limitato a RF-13 / TC-36 | sì | 02:19,47; 03:26; 04:33 (TC-36). Nessun altro pairwise nei file. |
| RNF-11 descritto solo come ruolo e gruppo in tutte le sezioni | no | Vero in 02:58, 03:36, 04:76 e 07; falso in 02:94 ("ruoli o discipline"). |
| Pull request nella Sezione 4 del D2 | sì | 02:64 e 06:3 rimandano a D2 Sez. 4, che ne parla (04_tecnici.tex:61,72). |
| Intervalli numerici dichiarati scelte del piano | sì (in 02) | 02:46; in 04 TC-50 non lo dice. |
| Registro con colonne priorità e postcondizioni riscontrate | sì | 06:7. Mancano però i campi attesi (vedi Importanti). |
| Frase introduttiva sulla richiesta del docente | no | 01:44 incompleta ("dal ,"). |
