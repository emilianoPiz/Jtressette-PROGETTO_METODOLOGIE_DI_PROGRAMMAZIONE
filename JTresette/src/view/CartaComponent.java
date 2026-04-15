package view;

import model.Carta;
import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Componente grafico Swing che rappresenta una singola carta da gioco.
 * <p>
 * Estende {@link javax.swing.JComponent} per creare un elemento UI personalizzato
 * in grado di visualizzare un'immagine della carta o, in sua assenza, una
 * rappresentazione testuale di fallback. Può essere configurato come "cliccabile"
 * per indicare visivamente all'utente (con un bordo evidenziato e un cursore a mano)
 * che può interagire con essa.
 */
public class CartaComponent extends JComponent {
    private Carta carta;
    private Image immagine;
    private boolean isCliccabile;

    /** Larghezza predefinita del componente carta in pixel. */
    public static final int LARGHEZZA_CARTA = 80;
    /** Altezza predefinita del componente carta in pixel. */
    public static final int ALTEZZA_CARTA = 120;

    /**
     * Costruisce un nuovo componente grafico per una carta.
     *
     * @param carta        L'oggetto {@link model.Carta} da rappresentare.
     * @param immagine     L'{@link java.awt.Image} da disegnare. Se nullo, verrà usata una rappresentazione di fallback.
     * @param isCliccabile Un booleano che indica se la carta deve essere visualizzata come interattiva.
     */
    public CartaComponent(Carta carta, Image immagine, boolean isCliccabile) {
        this.carta = carta;
        this.immagine = immagine;
        this.isCliccabile = isCliccabile;

        setPreferredSize(new Dimension(LARGHEZZA_CARTA, ALTEZZA_CARTA));
        setMinimumSize(new Dimension(LARGHEZZA_CARTA, ALTEZZA_CARTA));
        setMaximumSize(new Dimension(LARGHEZZA_CARTA, ALTEZZA_CARTA));

        setCliccabile(isCliccabile); 
        
    }

    /**
     * Esegue il rendering del componente.
     * <p>
     * Se un'immagine è disponibile, viene disegnata per riempire l'area del componente.
     * Altrimenti, viene disegnato un rettangolo grigio con il nome della carta.
     * Se il componente è marcato come cliccabile, viene aggiunto un bordo giallo di evidenziazione.
     *
     * @param g L'oggetto {@link Graphics} fornito dal sistema di rendering di Swing.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        if (immagine != null) {
            g2d.drawImage(immagine, 0, 0, getWidth(), getHeight(), this);
        } else {
            // Logica di fallback se l'immagine non è disponibile.
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.fillRect(0, 0, getWidth(), getHeight());
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(2));
            g2d.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
            g2d.drawString(carta.toString(), 10, getHeight() / 2);
        }

        if (isCliccabile) {
            // Aggiunge un bordo di evidenziazione se la carta è interattiva.
            g2d.setColor(Color.YELLOW);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
        }
    }

    /**
     * Restituisce l'oggetto {@link Carta} associato a questo componente.
     *
     * @return Il modello dati della carta.
     */
    public Carta getCarta() {
        return carta;
    }

    /**
     * Verifica se il componente è attualmente configurato come cliccabile.
     *
     * @return {@code true} se la carta è interattiva, {@code false} altrimenti.
     */
    public boolean isCliccabile() {
        return isCliccabile;
    }

    /**
     * Imposta lo stato di interattività della carta.
     * <p>
     * Modifica lo stato interno, cambia il cursore del mouse (mano per cliccabile,
     * default altrimenti) e richiede un ridisegno del componente per aggiornare
     * l'eventuale bordo di evidenziazione.
     *
     * @param cliccabile Il nuovo stato di interattività.
     */
    public void setCliccabile(boolean cliccabile) {
        this.isCliccabile = cliccabile;
        if (cliccabile) {
            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        } else {
            setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        }
        repaint();
    }

    /**
     * Metodo per assicurare che il componente sia visibile e venga ridisegnato.
     * Imposta la visibilità a {@code true} e forza un aggiornamento grafico.
     */
    public void visualizzaDati() {
        setVisible(true);
        repaint();
    }
}