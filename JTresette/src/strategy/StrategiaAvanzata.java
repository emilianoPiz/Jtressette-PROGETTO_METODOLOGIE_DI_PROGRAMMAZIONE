package strategy;

import model.Carta;
import model.StatoPartita;
import java.util.List;

/**
 * Implementazione di una strategia AI avanzata (placeholder) per il gioco del Tressette.
 * <p>
 * Questa classe è intesa come un'estensione futura del progetto. Attualmente,
 * la sua logica è un semplice placeholder che gioca la prima carta disponibile,
 * ma è progettata per ospitare un algoritmo più complesso.
 * <p>
 * Una vera strategia avanzata potrebbe includere considerazioni come:
 * <ul>
 *   <li><b>Conto dei punti:</b> Tenere traccia dei punti già presi per valutare
 *       se vale la pena vincere una mano.</li>
 *   <li><b>Memorizzazione delle carte uscite:</b> Ricordare quali carte sono già
 *       state giocate per fare previsioni sulle mani degli avversari.</li>
 *   <li><b>Gestione dei carichi (Tre e Due):</b> Giocare i carichi in modo strategico
 *       per massimizzare i punti.</li>
 *   <li><b>Comunicazione con il compagno (in 2v2):</b> Adottare convenzioni di gioco
 *       per segnalare informazioni al proprio partner.</li>
 * </ul>
 */
public class StrategiaAvanzata implements StrategiaAI {

    /**
     * Sceglie una carta dalla mano del giocatore AI.
     * <p>
     * <b>Attenzione:</b> L'implementazione attuale è un placeholder e non contiene
     * una logica avanzata. Si limita a giocare la prima carta disponibile nella mano.
     * Questo metodo dovrà essere sviluppato per implementare le tattiche desiderate.
     *
     * @param mano  La lista di {@link model.Carta} nella mano del giocatore AI.
     * @param stato Lo {@link model.StatoPartita} attuale.
     * @return La carta scelta. Attualmente, la prima carta della mano, o {@code null} se la mano è vuota.
     */
    @Override
    public Carta scegliCarta(List<Carta> mano, StatoPartita stato) {
        // TODO: Implementare la logica avanzata per la scelta della carta.
        // Esempi di miglioramenti:
        // - Scegliere la carta più bassa se non si può rispondere al seme.
        // - Scegliere la carta più alta dello stesso seme per tentare di vincere la presa.
        // - Evitare di giocare un Asso se la presa ha pochi punti.

        if (mano != null && !mano.isEmpty()) {
            // Logica di fallback/placeholder attuale.
            return mano.get(0);
        }
        return null; // Nessuna carta da giocare.
    }
}