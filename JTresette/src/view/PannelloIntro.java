package view;

import controller.GameController;
import utils.AssetManager;
import utils.UIConstants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;

/**
 * Pannello per la schermata introduttiva (splash screen) dell'applicazione.
 * <p>
 * Questo pannello visualizza il logo del gioco per un periodo di tempo predefinito
 * all'avvio dell'applicazione. Al termine del timer, notifica il
 * {@link controller.GameController} per procedere alla schermata successiva,
 * tipicamente il menu principale.
 */
public class PannelloIntro extends JPanel {
    private GameController controller;
    private BufferedImage gameLogo;

    /** Durata in millisecondi per cui la schermata di intro rimane visibile. */
    private final int INTRO_DURATION_MS = 6000; // 6 secondi

    /**
     * Costruisce il pannello introduttivo.
     * <p>
     * Inizializza il layout, il colore di sfondo e carica l'immagine del logo
     * tramite l'{@link utils.AssetManager}.
     *
     * @param controller Il {@link GameController} da notificare al termine dell'intro.
     */
    public PannelloIntro(GameController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());
        setBackground(UIConstants.BACKGROUND_DARK);

        // Carica l'immagine del logo del gioco.
        gameLogo = (BufferedImage) AssetManager.getInstance().getImmagineLogo("game-logo.png");
    }

    /**
     * Avvia la sequenza della schermata introduttiva.
     * <p>
     * Imposta un {@link javax.swing.Timer} che, dopo la durata specificata,
     * invoca il metodo di callback {@code onIntroFinished} sul controller per
     * segnalare la fine della sequenza.
     */
    public void startIntro() {
        // Un timer che si attiva una sola volta dopo la durata definita.
        Timer transitionTimer = new Timer(INTRO_DURATION_MS, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Notifica al controller che l'intro è terminata.
                if (controller != null) {
                    controller.onIntroFinished();
                }
            }
        });
        
        transitionTimer.setRepeats(false); // Assicura che il timer si attivi una sola volta.
        transitionTimer.start();           // Avvia il conto alla rovescia.
    }

    /**
     * Disegna il componente, in particolare il logo del gioco.
     * <p>
     * Se il logo è stato caricato correttamente, viene disegnato al centro del pannello.
     *
     * @param g L'oggetto {@link Graphics} fornito dal sistema di rendering di Swing.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (gameLogo != null) {
            // Calcola le coordinate per centrare l'immagine nel pannello.
            int x = (getWidth() - gameLogo.getWidth()) / 2;
            int y = (getHeight() - gameLogo.getHeight()) / 2;
            
            // Disegna l'immagine.
            g.drawImage(gameLogo, x, y, this);
        }
    }
}