package view;

import controller.GameController;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import utils.UIConstants;
import utils.UIFactory;

/**
 * Pannello Swing che rappresenta il menu principale del gioco.
 * <p>
 * Questo pannello fornisce all'utente le opzioni principali, presentate come
 * una serie di pulsanti. Le azioni disponibili includono l'avvio di una nuova
 * partita in diverse modalità (1v1, 2v2), l'accesso alla schermata del profilo,
 * la visualizzazione della classifica e l'uscita dall'applicazione.
 * Ogni pulsante è collegato a un metodo specifico del {@link controller.GameController}.
 */
public class PannelloMenu extends JPanel {

    private final GameController controller;

    /**
     * Costruisce il pannello del menu principale.
     * <p>
     * Inizializza e dispone i pulsanti delle varie opzioni utilizzando un
     * {@link java.awt.GridBagLayout} per centrarli verticalmente.
     * Associa a ciascun pulsante l'azione corrispondente sul controller.
     *
     * @param controller Il {@link GameController} che gestirà le azioni dei pulsanti.
     */
    public PannelloMenu(GameController controller) {
        this.controller = controller;
        setLayout(new GridBagLayout());
        setBackground(UIConstants.BACKGROUND_DARK);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(10, 0, 10, 0); // Spaziatura verticale tra i pulsanti
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Pulsante per avviare una partita 1 contro 1
        JButton btnNuovaPartita1v1 = new JButton("Nuova Partita (1 vs 1)");
        UIFactory.applyButtonStyle(btnNuovaPartita1v1);
        btnNuovaPartita1v1.addActionListener(e -> controller.avviaNuovaPartita1v1());
        
        // Pulsante per avviare una partita 2 contro 2
        JButton btnNuovaPartita2v2 = new JButton("Nuova Partita (2 vs 2)");
        UIFactory.applyButtonStyle(btnNuovaPartita2v2);
        btnNuovaPartita2v2.addActionListener(e -> controller.avviaPartita2v2());

        // Pulsante per visualizzare il profilo utente
        JButton btnProfilo = new JButton("Profilo");
        UIFactory.applyButtonStyle(btnProfilo);
        btnProfilo.addActionListener(e -> controller.mostraSchermataProfilo());

        // Pulsante per visualizzare la classifica
        JButton btnClassifica = new JButton("Classifica");
        UIFactory.applyButtonStyle(btnClassifica);
        btnClassifica.addActionListener(e -> controller.mostraSchermataClassifica());

        // Pulsante per chiudere l'applicazione
        JButton btnEsci = new JButton("Esci");
        UIFactory.applyButtonStyle(btnEsci);
        btnEsci.addActionListener(e -> System.exit(0));
        
        // Aggiunge i pulsanti al pannello con i vincoli di layout specificati
        add(btnNuovaPartita1v1, gbc);
        add(btnNuovaPartita2v2, gbc);
        add(btnProfilo, gbc);
        add(btnClassifica, gbc);
        add(btnEsci, gbc);
    }
    
}