# Progetto JTressette

Questo repository contiene il codice sorgente di JTressette, un'implementazione digitale del tradizionale gioco di carte italiano del Tressette. Il software è stato sviluppato con l'obiettivo di offrire un'esperienza di gioco completa, supportando sia partite per un singolo giocatore contro l'intelligenza artificiale (1 contro 1), sia modalità a squadre (2 contro 2).

Lo scopo primario del progetto è dimostrare una rigorosa applicazione dell'ingegneria del software, evidenziando la scomposizione del sistema in componenti indipendenti tramite l'uso strutturato di design pattern e dei principi della programmazione orientata agli oggetti.

## Architettura del Sistema

L'intera applicazione è fondata sul pattern architetturale **Model-View-Controller (MVC)**. Questa scelta garantisce una netta separazione delle responsabilità, favorendo la manutenibilità e la testabilità del codice:

* **Model (`model`)**: Incapsula la pura logica di dominio (le regole del gioco, lo stato della smazzata, le entità dei giocatori e delle carte). Questa componente è priva di qualsiasi dipendenza dall'interfaccia grafica.
* **View (`view`)**: Raggruppa tutti i componenti Java Swing delegati esclusivamente alla presentazione visiva e alla cattura degli input.
* **Controller (`controller`)**: Agisce da mediatore. Riceve gli eventi generati dalla View, applica le variazioni necessarie al Model e coordina i conseguenti aggiornamenti dell'interfaccia.

## Design Pattern Implementati

Per risolvere in modo estensibile specifici problemi di progettazione, l'architettura integra i seguenti design pattern:

### 1. Pattern Observer
Utilizzato per gestire la comunicazione tra il Model e il Controller. Il Model notifica attivamente (tramite un meccanismo push) i propri osservatori ogni volta che il suo stato interno subisce una variazione in seguito a una mossa. Questo approccio elimina la necessità di costanti interrogazioni di stato (polling) da parte del Controller, garantendo efficienza e una reattività immediata dell'interfaccia.

### 2. Pattern Strategy
Applicato per la gestione dell'Intelligenza Artificiale all'interno del package `strategy`. Invece di concentrare una complessa logica decisionale all'interno della classe del giocatore virtuale, i vari algoritmi sono stati isolati in classi separate che implementano l'interfaccia comune `StrategiaAI`. Ciò permette di introdurre nuovi livelli di difficoltà o comportamenti avanzati senza alterare il codice preesistente, in pieno rispetto del principio Open/Closed.

### 3. Pattern Singleton
Impiegato nel package `utils` per la gestione centralizzata delle risorse globali, ottimizzando le performance e garantendo accessi sicuri:

* **`AssetManager`**: Mantiene in memoria una cache univoca delle immagini per evitare costose e ripetute operazioni di I/O su disco.
* **`AudioManager`**: Fornisce un punto di controllo centralizzato per i canali audio, prevenendo conflitti nella riproduzione sonora.
* **`GestoreProfili`**: Assicura che le operazioni di lettura e scrittura sul file di salvataggio delle statistiche utente avvengano in modo serializzato e senza concorrenza.

### 4. Pattern Template Method
Utilizzato per strutturare la gerarchia delle partite. La classe astratta `Partita` definisce lo scheletro invariante dell'algoritmo di gioco (gestione dei turni, validazione della mossa, avanzamento dello stato). I dettagli implementativi specifici, come le modalità di distribuzione iniziale delle carte e i criteri di assegnazione dei punti a fine mano, sono delegati alle sottoclassi concrete `Partita1v1` e `Partita2v2` tramite l'implementazione di metodi astratti.

## Tecnologie e Funzionalità Linguistiche

* **Stream API**: Impiegata per sostituire cicli imperativi con pipeline di operazioni dichiarative. Questo ha migliorato la concisione logica in aree critiche come la validazione delle mosse legali e il calcolo della carta vincente.
* **Generics**: Utilizzati in modo sistematico in congiunzione con il Java Collections Framework per imporre la sicurezza dei tipi a tempo di compilazione, prevenendo errori imprevisti a runtime e migliorando l'espressività del codice.

## Struttura del Codice Sorgente

Il progetto è suddiviso in package logici volti a mantenere alta coesione e basso accoppiamento:

* `src/launcher/`: Punto di ingresso principale dell'applicazione.
* `src/model/`: Logica di business e regole del Tressette.
* `src/view/`: Struttura e componenti dell'interfaccia grafica.
* `src/controller/`: Coordinamento del flusso informativo.
* `src/strategy/`: Implementazioni intercambiabili per l'IA.
* `src/utils/`: Gestione risorse, salvataggi e classi di servizio.

## Istruzioni per l'Installazione e l'Esecuzione

Il progetto è stato sviluppato come un'applicazione Java nativa basata sulle librerie standard (Swing/AWT) e non richiede l'installazione di framework esterni o dipendenze di terze parti. Di seguito sono riportati i passaggi necessari per configurare l'ambiente ed avviare una partita.

### Prerequisiti

* **Java Development Kit (JDK)**: È strettamente necessario avere installato sul proprio sistema operativo un JDK (si raccomanda la versione 8 o superiore).
* **Ambiente di Sviluppo Integrato (IDE)**: Per una fruizione ottimale, si consiglia l'utilizzo di un IDE come Eclipse, IntelliJ IDEA o Visual Studio Code. Il repository è già provvisto dei file di configurazione nativi per Eclipse (`.project` e `.classpath`), rendendo l'importazione in questo ambiente immediata.

### Esecuzione tramite IDE (Procedura Consigliata)

1. **Acquisizione del codice**: Clonare il repository sul proprio computer locale tramite Git, oppure scaricare l'archivio ZIP ed estrarne il contenuto.
2. **Importazione**: Aprire il proprio IDE di riferimento e importare la cartella principale del progetto come progetto Java esistente (es. su Eclipse: `File` > `Import` > `Existing Projects into Workspace`).
3. **Avvio dell'Applicazione**: All'interno dell'albero dei sorgenti (`src`), navigare fino al package denominato `launcher`.
4. **Esecuzione**: Individuare la classe principale `JTressette.java`. Eseguire questa classe (tipicamente tramite click destro > `Run As` > `Java Application`). L'applicazione verrà inizializzata e l'interfaccia grafica verrà mostrata a schermo.

### Esecuzione da Riga di Comando

Qualora si preferisca operare direttamente da terminale, è possibile compilare ed eseguire il codice sorgente manualmente:

1. Aprire il terminale (o prompt dei comandi) e posizionarsi all'interno della root del progetto.
2. Compilare le classi Java indirizzando l'output in una cartella dedicata (es. `bin`):
   `javac -d bin src/**/*.java` *(la sintassi esatta può variare in base al sistema operativo)*.
3. Eseguire l'applicazione richiamando la classe Main e specificando il classpath:
   `java -cp bin launcher.JTressette`
