package launcher;

import controller.GameController;

/**
 * Classe principale per l'avvio dell'applicazione del gioco JTressette.
 * Questa classe contiene il metodo {@code main}, che funge da punto di ingresso
 * per l'esecuzione del programma.
 */
public class JTressette {

    /**
     * Il metodo main è il punto di ingresso dell'applicazione.
     * <p>
     * Si occupa di istanziare il {@link controller.GameController}, che a sua volta
     * inizializza il modello, la vista e la logica di gioco. L'intera
     * inizializzazione dell'interfaccia grafica viene eseguita
     * sull'Event Dispatch Thread (EDT) di Swing per garantire la coerenza e
     * la sicurezza nell'accesso ai componenti UI (thread-safety).
     *
     * @param args Argomenti passati dalla riga di comando (non utilizzati in questa applicazione).
     */
    public static void main(String[] args) {
        // L'invocazione tramite SwingUtilities.invokeLater assicura che il codice
        // che crea e interagisce con i componenti Swing venga eseguito sull'Event
        // Dispatch Thread (EDT). Questa è la pratica standard per tutte le
        // applicazioni Swing per evitare problemi di concorrenza.
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // La creazione di una nuova istanza di GameController dà il via
                // a tutta l'applicazione, poiché il costruttore del controller
                // si occupa di inizializzare la finestra principale e gli altri
                // componenti necessari.
                new GameController();
            }
        });
        System.out.println("Applicazione Tressette avviata.");
    }
}