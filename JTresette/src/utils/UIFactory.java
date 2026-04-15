package utils;

import javax.swing.JButton;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Classe di utilità per la creazione e la stilizzazione di componenti della UI.
 * Centralizza la logica di stile per garantire coerenza e aderenza al principio DRY.
 */
public final class UIFactory {

    // Costruttore privato per impedire l'istanziazione
    private UIFactory() {}

    /**
     * Applica uno stile grafico standard e coerente a un pulsante.
     * Imposta font, colori, bordo ed effetti hover.
     *
     * @param button Il JButton a cui applicare lo stile.
     */
    public static void applyButtonStyle(JButton button) {
        button.setFont(UIConstants.FONT_REGULAR); // O FONT_SUB_TITLE a seconda del contesto
        button.setBackground(UIConstants.BUTTON_COLOR);
        button.setForeground(UIConstants.TEXT_COLOR);
        button.setBorder(UIConstants.BORDER_ROUNDED);
        button.setFocusPainted(false);
        button.setPreferredSize(new java.awt.Dimension(200, 50));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(UIConstants.BUTTON_HOVER_COLOR);
            }

            @Override
            public void mouseExited(MouseEvent evt) {
                button.setBackground(UIConstants.BUTTON_COLOR);
            }
        });
    }
    
}