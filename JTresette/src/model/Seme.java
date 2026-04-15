package model;

/**
 * Rappresenta i quattro semi delle carte in un mazzo da gioco italiano.
 * <p>
 * Questa enumerazione definisce un tipo sicuro per i semi, evitando l'uso
 * di stringhe o interi "magici" e migliorando la leggibilità e la manutenibilità
 * del codice. I semi definiti sono quelli tradizionali usati nel gioco del Tressette.
 * <p>
 * I valori possibili sono:
 * <ul>
 *   <li>{@code COPPE}</li>
 *   <li>{@code SPADE}</li>
 *   <li>{@code DENARI}</li>
 *   <li>{@code BASTONI}</li>
 * </ul>
 */
public enum Seme {
    /** Il seme di Coppe. */
    COPPE,
    
    /** Il seme di Spade. */
    SPADE,
    
    /** Il seme di Denari. */
    DENARI,
    
    /** Il seme di Bastoni. */
    BASTONI
}