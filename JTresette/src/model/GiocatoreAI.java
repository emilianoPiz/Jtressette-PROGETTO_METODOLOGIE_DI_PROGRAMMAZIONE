package model;

import strategy.StrategiaAI;

/**
 * Rappresenta un giocatore controllato dall'intelligenza artificiale (IA).
 * <p>
 * Questa classe estende {@link Giocatore} e implementa il comportamento di gioco
 * delegando la logica di scelta della carta a un oggetto {@link strategy.StrategiaAI}.
 * L'utilizzo del pattern Strategy consente di variare il comportamento e la
 * "intelligenza" del giocatore (es. da una strategia semplice a una avanzata)
 * in modo flessibile, senza modificare questa classe.
 */
public class GiocatoreAI extends Giocatore {
    private StrategiaAI strategia;

    /**
     * Costruisce un nuovo giocatore controllato dall'IA con un nome e una strategia specifici.
     *
     * @param nome      Il nome del giocatore AI (es. "Computer", "Compagno").
     * @param strategia L'istanza di {@link StrategiaAI} che definirà il suo comportamento di gioco.
     *                  Non può essere nulla.
     */
    public GiocatoreAI(String nome, StrategiaAI strategia) {
        super(nome);
        if (strategia == null) {
            throw new IllegalArgumentException("La strategia non può essere nulla.");
        }
        this.strategia = strategia;
    }

    /**
     * Esegue il turno del giocatore AI.
     * <p>
     * La decisione su quale carta giocare viene completamente delegata al metodo
     * {@code scegliCarta} dell'oggetto {@link StrategiaAI} associato.
     * Questa implementazione si limita a invocare la strategia e a restituire la carta scelta.
     * La rimozione effettiva della carta dalla mano del giocatore è gestita dalla classe {@link Partita}.
     *
     * @param stato Lo {@link StatoPartita} corrente, fornito alla strategia per
     *              permetterle di compiere una scelta informata.
     * @return La {@link Carta} selezionata dalla strategia.
     */
    @Override
    public Carta giocaTurno(StatoPartita stato) {
        Carta cartaScelta = strategia.scegliCarta(this.mano, stato);
        if (cartaScelta != null) {
            System.out.println(nome + " ha scelto di giocare: " + cartaScelta);
        } else {
            // Questo caso può verificarsi se la mano è vuota o la strategia ha un bug.
            System.err.println(nome + ": La strategia non ha scelto alcuna carta valida.");
        }
        return cartaScelta;
    }

    /**
     * Consente di modificare dinamicamente la strategia di gioco dell'IA.
     * <p>
     * Questo metodo può essere utile per cambiare il livello di difficoltà del giocatore
     * durante l'esecuzione del programma.
     *
     * @param strategia La nuova {@link StrategiaAI} da assegnare a questo giocatore.
     */
    public void setStrategia(StrategiaAI strategia) {
        if (strategia == null) {
            throw new IllegalArgumentException("La strategia non può essere nulla.");
        }
        this.strategia = strategia;
    }
}