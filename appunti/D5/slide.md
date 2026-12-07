# Slide 2026_IS_09.pdf (+ 2026_IS_01-1.pdf sl. 10, 14, 23) — cosa chiede il docente per D5

Nota: il PDF `2026_IS_09.pdf` ha 56 slide (*Progettazione del Software* / *UML per la Progettazione del Software*). Non contiene un indice ufficiale delle sezioni richieste per il D5.

## Struttura del documento (bozza basata sulle slide)
La struttura predisposta in `consegna/D5_I_paguri/main.tex` (Sezioni 2–7) deriva dalle 5 attività di progettazione (sl. 8 e 56) e dagli attributi di qualità della progettazione (sl. 45–55):

Slide 8 e 56, "Progettazione: Attività":
1. **Architettura di sistema**: decidere cosa sarà realizzato a livello hardware e cosa a livello software (sl. 8)
2. **Architettura software**: include la divisione del sistema in sottosistemi e la decisione su come i sottosistemi interagiranno (sl. 8, 56 — "Visti oggi")
3. **Progettazione delle strutture dati** (sl. 8, 56 — "Visti oggi": nella lezione corrisponde ai modelli di gestione dei dati, sl. 20–26)
4. **Modelli UML per la progettazione dei singoli sottosistemi** (sl. 8, 56 — "Next")
5. **Progettazione dell'interfaccia utente** (sl. 8, 56 — "Next")

A queste si aggiunge una sezione dedicata agli **attributi di qualità della progettazione** (coesione e accoppiamento, sl. 45–55).

## Regole generali (`2026_IS_01-1.pdf`)
- **sl. 10**: Calendario delle consegne — `D5: Documento di Progettazione (2/12/2026)`.
- **sl. 14**: Tutti i deliverable devono essere consegnati sia in PDF sia nel formato sorgente (`.tex`), usando il format per le consegne su Moodle; è sufficiente che la consegna sia fatta da un unico membro del team (sempre lo stesso).
- **sl. 23**: Uso di Generative AI nei deliverable — incoraggiato se usato in modo corretto:
  - a) identificando prima gli obiettivi e le modalità di utilizzo di tali strumenti;
  - b) riportando nei documenti di progetto sia l'informazione estratta che i risultati della revisione critica e della individuazione e correzione di errori (in particolare le «allucinazioni» identificate e corrette).

## Contenuti di `2026_IS_09.pdf` rilevanti per l'Introduzione e il documento

### Ruolo, obiettivi e modellazione (sl. 2–7)
- **Dai requisiti al codice (sl. 2)**:
  - *Documento dei requisiti* = **CHE COSA** deve fare il sistema (punto di vista di utente e cliente, linguaggio naturale spesso ambiguo e incompleto).
  - *Progettazione* = **COME, nelle grandi linee** (decide come organizzare la soluzione: componenti, dati, interazioni, stati; modelli verificabili prima di scrivere codice).
  - *Implementazione* = **COME, nel dettaglio** (realizza la soluzione in un linguaggio; migliaia di dettagli tecnici; cambiare idea a questo punto costa caro).
  - Scrivere codice senza progettare porta a decisioni implicite, un pezzo alla volta, senza visione d'insieme.
- **Obiettivo della Progettazione e iteratività (sl. 3)**:
  - Individuare una soluzione del sistema che soddisfi i requisiti e che: possa essere implementata; sia il più semplice possibile da comprendere, verificare e mantenere; resista bene ai cambiamenti; abbia componenti riutilizzabili.
  - L'attività di progettazione è inerentemente iterativa: il feedback dall'implementazione fornisce conoscenze preziose. L'equilibrio appropriato si ottiene intrecciando progettazione e implementazione in iterazioni relativamente brevi.
- **Modellare (sl. 4–5)**: un modello è una rappresentazione semplificata di qualcosa, costruita per uno scopo preciso; astrarre significa mettere a fuoco alcuni aspetti tralasciandone altri consapevolmente. Più punti di vista sullo stesso oggetto (ogni vista è corretta ma parziale; solo mettendole insieme si comprende l'oggetto).
- **Sintassi e semantica di un modello (sl. 6)**: un modello è un linguaggio. *Sintassi*: insieme dei simboli ammessi e regole per combinarli in un diagramma ben formato. *Semantica*: significato di ogni simbolo e combinazione (che cosa afferma il diagramma sul sistema modellato); senza semantica condivisa il disegno è ambiguo.
- **Perché progettare con i modelli conviene (sl. 7)**:
  - Gestire la complessità (affrontare un aspetto alla volta);
  - Comunicare (notazione condivisa tra cliente, progettisti e sviluppatori);
  - Scoprire gli errori presto (quando il costo di correzione è basso rispetto a codice/test/esercizio);
  - Dividere il lavoro e mantenere (interfacce chiare tra componenti consentono lavoro in parallelo; il progetto resta come documentazione).

### Concetti chiave: Modularità, Astrazione, Specializzazione, Naming (sl. 9–13)
- **Modularità (sl. 9 — *Divide et impera*)**:
  - Scomposizione del sistema complesso in sistemi più semplici, che combinati costituiscono la soluzione desiderata.
  - *Moduli*: ogni modulo è un sistema ben definito che può essere riutilizzato; ciascun modulo ha singoli obiettivi specifici; i moduli sono più facili da usare che da costruire e più semplici dall'esterno che dall'interno.
  - *Indipendenza funzionale*: si ottiene sviluppando componenti che svolgono solo un tipo di compito e non interagiscono eccessivamente con gli altri moduli. I moduli indipendenti sono più facili da mantenere e testare, riducono la propagazione di errori e possono essere riutilizzati nello stesso sistema o in altri progetti.
- **Astrazione (sl. 10–11)**: strumento principale per far fronte alla complessità. Creare astrazioni di livello superiore specifiche del dominio (organizzazione, eventi, dati, servizi/procedure), poi implementate in termini di astrazioni di basso livello.
- **Specializzazione (sl. 12)**: operazione opposta rispetto all'astrazione (istanziare i parametri dalla soluzione generica). Nel modello orientato agli oggetti, l'astrazione corrisponde alla costruzione di una gerarchia di classi e la specializzazione all'*overriding* di campi e metodi.
- **Naming (sl. 13)**: dare identificatori che trasmettano chiaramente funzione o scopo di ciò che si astrae. Nomi di classi e variabili (astrazione dei dati) = sostantivi; nomi di metodi (astrazione dei servizi) = verbi; nomi di eventi = participi passati.

### Architettura, sottosistemi e moduli (sl. 14–44)
- **Definizioni architetturali (sl. 14)**:
  - Obiettivo dell'architettura: stabilire la struttura globale di un sistema software in sottosistemi e moduli.
  - **Sottosistema**: un sistema di per sé; le sue operazioni sono indipendenti dai servizi offerti dagli altri sottosistemi.
  - **Modulo**: una componente del sistema che offre servizi ad altre componenti, ma non può essere considerato un sistema a sé stante.
  - Rappresentazione: diagrammi gerarchici (suddivisione in sottocomponenti, es. sl. 15) e diagrammi a blocchi (interazioni tra componenti, es. sl. 16).
- **Strategie architetturali (sl. 17–18)**: *top-down* (dai componenti principali ai sottocomponenti dettagliati) e *bottom-up* (dai dettagli e componenti più basse verso l'alto, adatta al riuso di componenti esistenti).
- **Processo di progettazione architetturale (sl. 19)**:
  1. Modello della condivisione dei dati (sl. 20–26): *Repository* (database centrale condiviso, sl. 20–22), *Distribuito* (ogni sottosistema ha il proprio database e passa i dati esplicitamente, sl. 23–24), *Macchina Astratta* (livelli che comunicano solo con livello sottostante o sovrastante, sl. 25–26).
  2. Modellazione del controllo (sl. 27–35): *Controllo centralizzato* (modalità *call-return* per sistemi sequenziali sl. 28–29; modalità *manager* per sistemi concorrenti sl. 30–31) e *Controllo basato sugli eventi* (modello *broadcast* sl. 33; modello *interrupt-driven* sl. 34).
  3. Scomposizione modulare e strategie di progettazione (sl. 36–41): *Progettazione funzionale* (stato centralizzato e condiviso tra funzioni) vs *Progettazione Object-Oriented* (collezione di oggetti con stato decentralizzato che comunicano tramite metodi).
- **Architetture domain-specific (sl. 42–44)**: *Modelli generici* (astrazioni da sistemi reali, tipicamente bottom-up) e *Modelli di riferimento* (modelli idealizzati, tipicamente top-down).

### Attributi di qualità della progettazione (sl. 45–55)
- **Coesione (sl. 45–51)**: misura di quanto le parti di un componente «stanno bene assieme». Proprietà interna al singolo componente (funzionalità vicine nello stesso componente); permette di rendere i cambiamenti locali a un singolo componente. Cinque livelli (sl. 47–51):
  1. *Coesione temporale* (debole): componenti attivate assieme.
  2. *Coesione procedurale* (media): componenti che fanno riferimento allo stesso servizio.
  3. *Coesione di comunicazione* (media): elementi operano sullo stesso input o producono sullo stesso canale di output.
  4. *Coesione sequenziale* (forte): funzioni eseguite sempre in sequenza.
  5. *Coesione funzionale* (forte): ogni parte è necessaria solo per l'esecuzione di una funzione della componente.
- **Accoppiamento / Coupling (sl. 45, 52–55)**: proprietà globale che misura quanto i componenti «si usano» a vicenda.
  - *Loose coupling* (accoppiamento lasco): cambiamenti di una componente non hanno forti effetti sul comportamento delle altre; si ottiene decentralizzando gli stati e comunicando con passaggio di parametri (sl. 52, 55).
  - *Tight coupling* (accoppiamento stretto): presenza di variabili condivise o scambio di informazione di controllo (sl. 52, 55).
  - Con $M$ moduli/componenti: massimo accoppiamento $U = M \times M$, minimo accoppiamento $U = \emptyset$ (sl. 53).

## Punti aperti / non definiti nelle slide
- Nessun indice ufficiale del D5 è presente in `2026_IS_09.pdf`.
- Nella slide 56 le attività 2 (*Architettura software*) e 3 (*Progettazione delle strutture dati*) sono "Visti oggi". Le attività 4 (*Modelli UML per la progettazione dei singoli sottosistemi*) e 5 (*Progettazione dell'interfaccia utente*) sono indicate come **Next**: i relativi dettagli dipendono da slide successive non ancora disponibili. L'attività 1 (*Architettura di sistema*) non ha l'etichetta.
