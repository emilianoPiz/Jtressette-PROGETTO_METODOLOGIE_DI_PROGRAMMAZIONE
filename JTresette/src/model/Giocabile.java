package model;

/**
 * Interfaccia funzionale che definisce il comportamento di un'entità capace di eseguire una mossa di gioco.
 * <p>
 * Questo contratto è implementato da tutte le classi che rappresentano un giocatore,
 * sia esso controllato da un umano ({@link GiocatoreUmano}) o da un'intelligenza
 * artificiale ({@link GiocatoreAI}). L'uso di questa interfaccia consente di trattare
 * in modo uniforme i diversi tipi di giocatori all'interno della logica di gioco,
 * promuovendo il polimorfismo e la flessibilità del design.
 */
public interface Giocabile {

    /**
     * Esegue l'azione di gioco per il turno corrente.
     * <p>
     * L'implementazione di questo metodo determinerà la carta da giocare basandosi
     * sullo stato attuale della partita e sulla logica specifica del giocatore
     * (input dell'utente o algoritmo di una strategia).
     *
     * @param stato Lo {@link StatoPartita} corrente, che fornisce al giocatore
     *              tutte le informazioni necessarie per prendere una decisione
     *              (carte in tavola, seme di mano, ecc.).
     * @return La {@link Carta} che il giocatore ha deciso di giocare.
     */
    Carta giocaTurno(StatoPartita stato);
}