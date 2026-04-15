package strategy;

import model.Carta;
import model.StatoPartita;
import java.util.List;

/**
 * Interfaccia che definisce il contratto per le strategie di gioco dell'intelligenza artificiale (IA).
 * <p>
 * Seguendo il pattern Strategy, questa interfaccia disaccoppia la classe {@link model.GiocatoreAI}
 * dall'algoritmo specifico utilizzato per prendere le decisioni di gioco. Ciò consente di
 * creare e scambiare diverse logiche di IA (es. semplice, avanzata, difensiva)
 * in modo flessibile, senza dover modificare la classe del giocatore.
 */
public interface StrategiaAI {

    /**
     * Sceglie una carta dalla mano del giocatore AI in base alla logica della strategia implementata.
     *
     * @param mano  La lista di {@link model.Carta} attualmente nella mano del giocatore AI.
     *              La strategia non deve modificare direttamente questa lista.
     * @param stato Lo {@link model.StatoPartita} attuale, che fornisce il contesto completo
     *              per una decisione informata (carte sul tavolo, seme di mano, punteggi, ecc.).
     * @return La {@link model.Carta} che la strategia ha deciso di giocare.
     *         Può restituire {@code null} se la mano è vuota o in altre condizioni eccezionali.
     */
    Carta scegliCarta(List<Carta> mano, StatoPartita stato);
}