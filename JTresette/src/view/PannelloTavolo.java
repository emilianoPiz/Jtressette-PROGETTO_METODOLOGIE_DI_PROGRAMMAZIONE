package view;

import controller.GameController;
import model.*;
import utils.AssetManager;
import utils.UIConstants;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Map;

/**
 * Pannello che visualizza il tavolo da gioco con una UI migliorata, stabile e chiara.
 * Fornisce feedback visivi essenziali per una comprensione immediata dello stato della partita.
 * <p>
 * Questa classe è responsabile del rendering grafico di tutti gli elementi di una partita in corso:
 * le mani dei giocatori, le carte giocate al centro del tavolo e le informazioni di stato
 * come i punteggi e il giocatore di turno. È organizzato in diverse aree (Nord, Sud, Ovest, Est, Centro)
 * per rappresentare le posizioni dei giocatori e il tavolo.
 * Riceve gli aggiornamenti di stato dal {@link controller.GameController} e ridisegna l'interfaccia di conseguenza.
 */
public class PannelloTavolo extends JPanel {

    private final GameController controller;
    private final Image sfondo;

    // Pannelli per le aree di gioco
    private final JPanel pnlGiocatoreSud, pnlGiocatoreNord, pnlGiocatoreOvest, pnlGiocatoreEst;
    private final JPanel pnlTavoloCentrale;

    // Etichette per le informazioni di gioco
    private final JLabel lblPunteggi;
    private final JLabel lblGiocatoreDiTurno;
    private final JLabel lblSemeDiMano;

    /**
     * Costruisce il pannello del tavolo da gioco.
     * <p>
     * Inizializza tutti i sotto-pannelli per le aree dei giocatori e il tavolo centrale,
     * le etichette per le informazioni e imposta il layout principale.
     *
     * @param controller Il {@link GameController} per gestire le interazioni dell'utente (es. click su una carta).
     */
    public PannelloTavolo(GameController controller) {
        this.controller = controller;
        this.sfondo = AssetManager.getInstance().getImmagineSfondoTavolo();
        setLayout(new BorderLayout(10, 10));

        JPanel pnlInfo = new JPanel(new GridLayout(3, 1));
        pnlInfo.setOpaque(false);
        pnlInfo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lblPunteggi = createInfoLabel(UIConstants.FONT_SUB_TITLE);
        lblGiocatoreDiTurno = createInfoLabel(UIConstants.FONT_REGULAR);
        lblSemeDiMano = createInfoLabel(UIConstants.FONT_REGULAR);

        pnlInfo.add(lblPunteggi);
        pnlInfo.add(lblGiocatoreDiTurno);
        pnlInfo.add(lblSemeDiMano);

        pnlGiocatoreSud = createPlayerPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        pnlGiocatoreNord = createPlayerPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));

        pnlGiocatoreOvest = new JPanel();
        pnlGiocatoreOvest.setLayout(new BoxLayout(pnlGiocatoreOvest, BoxLayout.Y_AXIS));
        pnlGiocatoreOvest.setOpaque(false);

        pnlGiocatoreEst = new JPanel();
        pnlGiocatoreEst.setLayout(new BoxLayout(pnlGiocatoreEst, BoxLayout.Y_AXIS));
        pnlGiocatoreEst.setOpaque(false);
        
        pnlTavoloCentrale = createPlayerPanel(new GridBagLayout());

        // --- Composizione Layout Principale ---
        add(pnlInfo, BorderLayout.NORTH);
        add(pnlGiocatoreSud, BorderLayout.SOUTH);
        add(pnlGiocatoreOvest, BorderLayout.WEST);
        add(pnlGiocatoreEst, BorderLayout.EAST);
        add(pnlTavoloCentrale, BorderLayout.CENTER);
    }

    /**
     * Metodo helper per creare un pannello giocatore trasparente con un layout specifico.
     * @param layout Il LayoutManager da utilizzare.
     * @return Un JPanel configurato.
     */
    private JPanel createPlayerPanel(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setOpaque(false);
        return panel;
    }

    /**
     * Metodo helper per creare un'etichetta di informazioni standardizzata.
     * @param font Il font da applicare all'etichetta.
     * @return Una JLabel configurata.
     */
    private JLabel createInfoLabel(Font font) {
        JLabel label = new JLabel(" ", SwingConstants.CENTER);
        label.setFont(font);
        label.setForeground(UIConstants.TEXT_COLOR);
        return label;
    }

    /**
     * Metodo pubblico per aggiornare l'intera vista del tavolo da gioco.
     * @param stato Lo stato attuale della partita da visualizzare.
     */
    public void disegnaStatoPartita(StatoPartita stato) {
        pnlGiocatoreSud.removeAll();
        pnlGiocatoreNord.removeAll();
        pnlGiocatoreOvest.removeAll();
        pnlGiocatoreEst.removeAll();
        pnlTavoloCentrale.removeAll();

        disegnaInfo(stato);
        disegnaMani(stato);
        disegnaCarteSulTavolo(stato);
        
        revalidate();
        repaint();
    }
    
    /** Aggiorna le etichette informative. */
    private void disegnaInfo(StatoPartita stato) {
        if (stato.getSquadre() != null) {
            lblPunteggi.setText(String.format("Noi: %d  |  Loro: %d", stato.getSquadre().get(0).getPuntiTotali(), stato.getSquadre().get(1).getPuntiTotali()));
        } else if (stato.getOrdineDiGioco().size() == 2) {
             lblPunteggi.setText(String.format("Tu: %d  |  CPU: %d", stato.getOrdineDiGioco().get(0).getPunti(), stato.getOrdineDiGioco().get(1).getPunti()));
        }

        lblGiocatoreDiTurno.setText("Turno di: " + (stato.getGiocatoreDiTurno() != null ? stato.getGiocatoreDiTurno().getName() : "N/D"));

        if (stato.getSemeDiMano() != null) {
            lblSemeDiMano.setText("Seme di Mano: " + stato.getSemeDiMano().name());
            lblSemeDiMano.setForeground(UIConstants.ACCENT_COLOR);
        } else {
            lblSemeDiMano.setText(" ");
        }
    }
    
    /** Disegna le mani per tutti i giocatori. */
    private void disegnaMani(StatoPartita stato) {
        List<Giocatore> ordineGioco = stato.getOrdineDiGioco();
        if (ordineGioco.size() == 4) {
            disegnaManoGiocatore(ordineGioco.get(0), pnlGiocatoreSud, stato);
            disegnaManoGiocatore(ordineGioco.get(1), pnlGiocatoreOvest, stato);
            disegnaManoGiocatore(ordineGioco.get(2), pnlGiocatoreNord, stato);
            disegnaManoGiocatore(ordineGioco.get(3), pnlGiocatoreEst, stato);
        } else {
            disegnaManoGiocatore(ordineGioco.get(0), pnlGiocatoreSud, stato);
            if (ordineGioco.size() > 1) disegnaManoGiocatore(ordineGioco.get(1), pnlGiocatoreNord, stato);
        }
    }

    /** Disegna la mano di un singolo giocatore. */
    private void disegnaManoGiocatore(Giocatore giocatore, JPanel panel, StatoPartita stato) {
        boolean isTurno = giocatore.equals(stato.getGiocatoreDiTurno());
        
        TitledBorder border = BorderFactory.createTitledBorder(
            isTurno ? BorderFactory.createLineBorder(Color.YELLOW, 3) : BorderFactory.createLineBorder(UIConstants.ACCENT_COLOR, 1),
            giocatore.getName()
        );
        border.setTitleColor(isTurno ? Color.YELLOW : UIConstants.TEXT_COLOR);
        border.setTitleFont(UIConstants.FONT_REGULAR);
        panel.setBorder(border);
        
        boolean isUmano = giocatore instanceof GiocatoreUmano;
        for (Carta carta : giocatore.getMano()) {
            Image img = isUmano ? AssetManager.getInstance().getImmagineCarta(carta) : AssetManager.getInstance().getImmagineRetroCarta();
            CartaComponent cartaComp = new CartaComponent(carta, img, isUmano && isTurno);
            
            if (isUmano && isTurno) {
                cartaComp.addMouseListener(new MouseAdapter() {
                    @Override public void mouseClicked(MouseEvent e) {
                        controller.giocaCartaUmano(cartaComp.getCarta());
                    }
                });
            }
            panel.add(cartaComp);
        }
    }

    /** Disegna le carte giocate al centro del tavolo. */
    private void disegnaCarteSulTavolo(StatoPartita stato) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        List<Giocatore> ordineGioco = stato.getOrdineDiGioco();
        Map<Giocatore, Carta> carteTavolo = stato.getCarteSulTavolo();
        
        if (carteTavolo.isEmpty()) return;

        Giocatore vincitoreMano = null;
        if (carteTavolo.size() == ordineGioco.size()) {
            vincitoreMano = stato.getVincitoreUltimaMano();
        }

        if (ordineGioco.size() == 4) {
            posizionaCarta(ordineGioco.get(0), carteTavolo, 0, 1, gbc, vincitoreMano); // Sud
            posizionaCarta(ordineGioco.get(1), carteTavolo, -1, 0, gbc, vincitoreMano); // Ovest
            posizionaCarta(ordineGioco.get(2), carteTavolo, 0, -1, gbc, vincitoreMano); // Nord
            posizionaCarta(ordineGioco.get(3), carteTavolo, 1, 0, gbc, vincitoreMano); // Est
        } else if (ordineGioco.size() == 2) {
            posizionaCarta(ordineGioco.get(0), carteTavolo, 0, 1, gbc, vincitoreMano); // Sud
            posizionaCarta(ordineGioco.get(1), carteTavolo, 0, -1, gbc, vincitoreMano); // Nord
        }
    }

    /** Helper per creare e posizionare un componente carta sul tavolo. */
    private void posizionaCarta(Giocatore giocatore, Map<Giocatore, Carta> carteTavolo, int gridx, int gridy, GridBagConstraints gbc, Giocatore vincitoreMano) {
        Carta carta = carteTavolo.get(giocatore);
        if (carta == null) return;
        
        gbc.gridx = gridx;
        gbc.gridy = gridy;
        Image img = AssetManager.getInstance().getImmagineCarta(carta);
        CartaComponent cc = new CartaComponent(carta, img, false);

        if (vincitoreMano != null && giocatore.equals(vincitoreMano)) {
            cc.setBorder(BorderFactory.createLineBorder(Color.CYAN, 4));
        }
        pnlTavoloCentrale.add(cc, gbc);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (sfondo != null) {
            g.drawImage(sfondo, 0, 0, getWidth(), getHeight(), this);
        }
    }
}