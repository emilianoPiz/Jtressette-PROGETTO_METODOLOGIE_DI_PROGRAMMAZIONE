package strategy;

import model.Carta;
import model.Seme;
import model.StatoPartita;
import java.util.List;
import java.util.Optional;

/**
 * Implementazione di una strategia di gioco molto basilare per un giocatore IA.
 * <p>
 * La logica di questa strategia si attiene alle regole minime del Tressette,
 * senza alcuna considerazione tattica o predittiva:
 * <ul>
 *   <li>Se è il primo giocatore della mano, gioca la prima carta che ha.</li>
 *   <li>Se deve rispondere a un seme, cerca una carta dello stesso seme. Se la trova,
 *       gioca la prima che individua.</li>
 *   <li>Se deve rispondere ma non ha carte del seme richiesto ("striscio"),
 *       gioca la prima carta disponibile nella sua mano (taglio).</li>
 * </ul>
 * Questa strategia non tenta di vincere la mano, di salvare punti, o di fare altre valutazioni complesse.
 */
public class StrategiaSemplice implements StrategiaAI {

    /**
     * Sceglie una carta dalla mano del giocatore utilizzando una logica elementare.
     *
     * @param mano  La lista di carte disponibili per il giocatore AI.
     * @param stato Lo stato attuale della partita, usato per determinare il seme di mano.
     * @return La carta scelta secondo la strategia. Restituisce {@code null} se la mano è vuota o la partita è terminata.
     */
    @Override
    public Carta scegliCarta(List<Carta> mano, StatoPartita stato) {
        if (stato.isPartitaFinita() || mano.isEmpty()) {
            return null; // Non effettuare scelte se non ci sono carte o la partita è conclusa.
        }

        Seme semeDiMano = stato.getSemeDiMano();

        // Caso 1: L'IA deve rispondere a un seme già giocato.
        if (semeDiMano != null) {
            // Cerca una qualsiasi carta dello stesso seme.
            Optional<Carta> cartaDaSeguire = mano.stream()
                                                .filter(c -> c.getSeme() == semeDiMano)
                                                .findFirst();

            if (cartaDaSeguire.isPresent()) {
                // Se ha il seme, gioca la prima carta trovata di quel seme.
                System.out.println("AI: Rispondo al seme di " + semeDiMano);
                return cartaDaSeguire.get();
            } else {
                // Se non ha il seme, gioca la prima carta che ha (taglia).
                System.out.println("AI: Non ho il seme di " + semeDiMano + ", buco con " + mano.get(0));
                return mano.get(0);
            }
        } else {
            // Caso 2: L'IA è il primo giocatore della mano, gioca semplicemente la prima carta.
            System.out.println("AI: Sono il primo a giocare la mano, gioco " + mano.get(0));
            return mano.get(0);
        }
    }
}