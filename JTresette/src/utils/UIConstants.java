package utils;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

/**
 * Classe di utilità che definisce costanti statiche per lo stile dell'interfaccia utente.
 * <p>
 * Centralizzare colori, font e bordi in questa classe garantisce un aspetto grafico
 * coerente in tutta l'applicazione e facilita la modifica del tema visivo.
 * I valori sono stati scelti per riflettere una palette di colori e uno stile
 * che richiamano l'eleganza e la tradizione associate ai giochi di carte.
 */
public final class UIConstants {

    // Impedisce l'istanziazione della classe di utilità.
    private UIConstants() {}

    // =================================================================
    //  COLORI (Palette basata su bordeaux, oro e verde scuro)
    // =================================================================

    /** Colore di sfondo principale per le finestre, un bordeaux scuro. */
    public static final Color BACKGROUND_DARK = new Color(82, 0, 20);

    /** Colore di sfondo per i pannelli principali, leggermente più chiaro per creare contrasto. */
    public static final Color BACKGROUND_PANEL = new Color(102, 20, 40);

    /** Colore d'accento (oro smorzato) per elementi importanti, testi e bordi. */
    public static final Color ACCENT_COLOR = new Color(197, 179, 88);

    /** Colore principale per il testo, un bianco crema per una leggibilità più morbida. */
    public static final Color TEXT_COLOR = new Color(230, 225, 210);

    /** Colore di sfondo per la superficie del tavolo da gioco, un verde bosco. */
    public static final Color TABLE_BACKGROUND_COLOR = new Color(1, 50, 32);

    /** Colore standard per i pulsanti. */
    public static final Color BUTTON_COLOR = new Color(140, 120, 50);

    /** Colore dei pulsanti quando il cursore del mouse è sopra di essi (effetto hover). */
    public static final Color BUTTON_HOVER_COLOR = new Color(160, 140, 60);


    // =================================================================
    //  FONT (Caratteri tipografici classici con grazie)
    // =================================================================

    /** Font per i titoli principali dell'applicazione. */
    public static final Font FONT_MAIN_TITLE = new Font("Georgia", Font.BOLD, 36);

    /** Font per i sotto-titoli, come quelli dei pannelli. */
    public static final Font FONT_SUB_TITLE = new Font("Georgia", Font.BOLD, 24);

    /** Font standard per il testo normale, etichette e descrizioni. */
    public static final Font FONT_REGULAR = new Font("Georgia", Font.PLAIN, 16);

    /** Font a spaziatura fissa (monospaced), ideale per dati tabellari come le classifiche. */
    public static final Font FONT_MONOSPACE = new Font("Monospaced", Font.PLAIN, 14);


    // =================================================================
    //  BORDI
    // =================================================================

    /** Un bordo semplice con linea e angoli arrotondati, che utilizza il colore d'accento. */
    public static final Border BORDER_ROUNDED = BorderFactory.createLineBorder(ACCENT_COLOR, 2, true);

    /** Un bordo decorativo con titolo, da utilizzare per incorniciare i pannelli principali. */
    public static final Border BORDER_TITLE_PANEL = BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(ACCENT_COLOR, 1), "", 
        javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
        javax.swing.border.TitledBorder.DEFAULT_POSITION, 
        FONT_SUB_TITLE, ACCENT_COLOR
    );
}