package view;

import controller.GameController;
import model.StatoPartita;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import utils.UIConstants;

/**
 * La finestra principale ({@link javax.swing.JFrame}) dell'applicazione.
 * <p>
 * Funge da contenitore di primo livello per tutti gli altri pannelli dell'interfaccia
 * grafica, come il menu principale, il tavolo da gioco, la schermata del profilo, ecc.
 * Gestisce la navigazione tra questi pannelli, mostrando quello appropriato in base
 * allo stato dell'applicazione e alle azioni dell'utente, orchestrate dal
 * {@link controller.GameController}.
 */
public class FinestraPrincipale extends JFrame {
    private PannelloTavolo pannelloTavolo;
    private PannelloMenu pannelloMenu;
    private PannelloProfilo pannelloProfilo;
    private PannelloClassifica pannelloClassifica;
    private PannelloIntro pannelloIntro;

    private GameController controller;

    /**
     * Costruisce la finestra principale dell'applicazione.
     * <p>
     * Inizializza le impostazioni base del frame (titolo, dimensioni, comportamento alla chiusura)
     * e crea le istanze di tutti i pannelli (viste parziali) che potranno essere
     * visualizzati al suo interno. Inizia mostrando il pannello introduttivo.
     *
     * @param controller Il {@link GameController} che gestirà la logica e la navigazione.
     */
    public FinestraPrincipale(GameController controller) {
        this.controller = controller;

        setTitle("JTressette - Il Gioco di Carte");
        setSize(1280, 800);
        setMinimumSize(new Dimension(1024, 768));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la finestra sullo schermo
        setBackground(UIConstants.BACKGROUND_DARK);

        // Inizializza tutti i pannelli, passando il riferimento al controller.
        this.pannelloTavolo = new PannelloTavolo(controller);
        this.pannelloMenu = new PannelloMenu(controller);
        this.pannelloProfilo = new PannelloProfilo(controller);
        this.pannelloClassifica = new PannelloClassifica(controller);
        this.pannelloIntro = new PannelloIntro(controller);

        setLayout(new BorderLayout());
        add(pannelloIntro, BorderLayout.CENTER); // Il primo pannello mostrato è l'intro.

        setVisible(true);
    }
    
    /**
     * Sostituisce il contenuto corrente della finestra con il pannello del tavolo da gioco.
     */
    public void mostraTavola() {
        cambiaPannello(pannelloTavolo);
        System.out.println("Mostrato PannelloTavolo.");
    }

    /**
     * Sostituisce il contenuto corrente della finestra con il pannello del menu principale.
     */
    public void mostraMenu() {
        cambiaPannello(pannelloMenu);
        System.out.println("Mostrato PannelloMenu.");
    }

    /**
     * Sostituisce il contenuto corrente della finestra con il pannello del profilo utente.
     */
    public void mostraProfilo() {
        cambiaPannello(pannelloProfilo);
        System.out.println("Mostrato PannelloProfilo.");
    }
    
    /**
     * Sostituisce il contenuto corrente della finestra con il pannello della classifica.
     */
    public void mostraClassifica() {
        cambiaPannello(pannelloClassifica);
        System.out.println("Mostrato PannelloClassifica.");
    }

    /**
     * Metodo di utilità per cambiare il pannello visualizzato all'interno del frame.
     * Rimuove tutti i componenti esistenti e aggiunge il nuovo pannello,
     * aggiornando poi l'interfaccia.
     *
     * @param panel Il {@link JPanel} da visualizzare.
     */
    private void cambiaPannello(JPanel panel) {
        getContentPane().removeAll();
        add(panel, BorderLayout.CENTER);
        revalidate(); // Ricalcola il layout
        repaint();    // Ridisegna la finestra
    }
    
    /**
     * Aggiorna la vista della partita.
     * <p>
     * Questo metodo viene invocato dal {@code GameController} quando riceve una notifica
     * di cambiamento dal modello. La sua responsabilità è delegare l'aggiornamento
     * grafico al {@link PannelloTavolo}, che è il componente specifico per il disegno
     * dello stato di gioco.
     *
     * @param stato Lo {@link model.StatoPartita} aggiornato da visualizzare.
     */
    public void aggiorna(StatoPartita stato) {
        if (pannelloTavolo != null) {
            pannelloTavolo.disegnaStatoPartita(stato);
        }
    }

    // --- Metodi Getter per accedere ai singoli pannelli ---
    
    /** @return L'istanza del pannello del tavolo da gioco. */
    public PannelloTavolo getPannelloTavolo() { return pannelloTavolo; }
    /** @return L'istanza del pannello del menu principale. */
    public PannelloMenu getPannelloMenu() { return pannelloMenu; }
    /** @return L'istanza del pannello del profilo utente. */
    public PannelloProfilo getPannelloProfilo() { return pannelloProfilo; }
    /** @return L'istanza del pannello della classifica. */
    public PannelloClassifica getPannelloClassifica() { return pannelloClassifica; }
    /** @return L'istanza del pannello introduttivo. */
    public PannelloIntro getPannelloIntro() { return pannelloIntro; }
}