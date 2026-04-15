package view;

import controller.GameController;
import model.ProfiloUtente;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import utils.UIConstants;
import utils.UIFactory;
/**
 * Pannello Swing che visualizza la classifica dei giocatori.
 * <p>
 * Questo pannello presenta i dati dei profili utente in un formato tabellare
 * di solo testo, mostrando statistiche come partite giocate, vinte, perse e livello.
 * Include un pulsante per consentire all'utente di tornare al menu principale.
 */
public class PannelloClassifica extends JPanel {
    private GameController controller;
    private JTextArea classificaArea;
    private JButton backButton;

    /**
     * Costruisce il pannello della classifica.
     * <p>
     * Inizializza i componenti grafici (area di testo per la classifica,
     * pulsante di ritorno) e ne definisce lo stile e il layout.
     *
     * @param controller Il {@link GameController} a cui notificare l'azione del pulsante di ritorno.
     */
    public PannelloClassifica(GameController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());
        setBackground(UIConstants.BACKGROUND_PANEL);
        setBorder(BorderFactory.createLineBorder(UIConstants.ACCENT_COLOR, 1));

        classificaArea = new JTextArea(15, 30);
        classificaArea.setEditable(false);
        classificaArea.setFont(UIConstants.FONT_MONOSPACE);
        classificaArea.setBackground(UIConstants.BACKGROUND_DARK);
        classificaArea.setForeground(UIConstants.TEXT_COLOR);
        classificaArea.setCaretColor(UIConstants.TEXT_COLOR);
        
        JScrollPane scrollPane = new JScrollPane(classificaArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);

        backButton = new JButton("Torna al Menu");
        UIFactory.applyButtonStyle(backButton);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);
        
        JLabel titleLabel = new JLabel("Classifica Generale");
        titleLabel.setFont(UIConstants.FONT_SUB_TITLE);
        titleLabel.setForeground(UIConstants.ACCENT_COLOR);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Aggiunge un listener al pulsante per tornare al menu principale.
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.mostraSchermataMenu();
            }
        });
    }

    /**
     * Popola l'area di testo con i dati della classifica.
     * <p>
     * Riceve una lista di profili utente, la formatta in una stringa tabellare
     * e la visualizza. Se la lista è vuota o nulla, mostra un messaggio informativo.
     *
     * @param classifica Una {@link List} di {@link model.ProfiloUtente} da visualizzare.
     */
    public void mostraClassifica(List<ProfiloUtente> classifica) {
        classificaArea.setText("");
        if (classifica == null || classifica.isEmpty()) {
            classificaArea.append("Nessun dato di classifica disponibile.\n");
            return;
        }

        StringBuilder sb = new StringBuilder("Pos. | Nickname       | Giocate | Vinte | Perse | Livello\n");
        sb.append("-----------------------------------------------------------\n");
        int pos = 1;
        for (ProfiloUtente p : classifica) {
            sb.append(String.format("%-4d | %-14s | %-7d | %-5d | %-5d | %-7d\n",
                pos++, p.getNickname(), p.getPartiteGiocate(), p.getPartiteVinte(), p.getPartitePerse(), p.getLivello()));
        }
        classificaArea.setText(sb.toString());
    }

}