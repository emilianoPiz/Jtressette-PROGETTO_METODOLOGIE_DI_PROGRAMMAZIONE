package model;

import java.util.List;
import java.util.Map;

/**
 * Implementazione concreta di una {@link Partita} per la modalità 1 contro 1.
 * <p>
 * Questa classe definisce le regole specifiche per una partita a due giocatori.
 * Le caratteristiche principali di questa modalità sono:
 * <ul>
 *   <li>Vengono distribuite inizialmente 10 carte per giocatore.</li>
 *   <li>Dopo ogni mano (presa), i giocatori pescano una nuova carta dal mazzo
 *       fino al suo esaurimento.</li>
 *   <li>La partita termina quando i giocatori hanno esaurito sia le carte in mano
 *       che quelle nel mazzo.</li>
 * </ul>
 */
public class Partita1v1 extends Partita {

    /**
     * Costruisce una nuova partita in modalità 1 contro 1.
     *
     * @param giocatori Una lista contenente esattamente due giocatori.
     * @throws IllegalArgumentException se la lista non contiene due giocatori.
     */
    public Partita1v1(List<Giocatore> giocatori) {
        super(giocatori, null); // La modalità 1v1 non ha squadre, quindi il secondo parametro è null.
        if (giocatori == null || giocatori.size() != 2) {
            throw new IllegalArgumentException("La modalità 1v1 richiede esattamente 2 giocatori.");
        }
    }

    /**
     * Distribuisce le carte iniziali per la modalità 1v1.
     * A ciascuno dei due giocatori vengono date 10 carte dal mazzo.
     */
    @Override
    protected void distribuisciCarteIniziali() {
        for (int i = 0; i < 10; i++) {
            for (Giocatore g : ordineDiGioco) {
                if (!mazzo.isEmpty()) {
                    g.aggiungiCarta(mazzo.pesca());
                }
            }
        }
        System.out.println("Distribuite 10 carte a ogni giocatore per la modalità 1v1.");
    }

    /**
     * Gestisce la logica di conclusione di una mano (presa) per la modalità 1v1.
     * <p>
     * Questo metodo si occupa di:
     * <ol>
     *   <li>Determinare il vincitore della mano e calcolare i punti ottenuti.</li>
     *   <li>Assegnare i punti al giocatore vincitore.</li>
     *   <li>Controllare la condizione di fine partita (mazzo e mani esaurite).</li>
     *   <li>Se la partita non è finita, gestire la fase di pesca e impostare
     *       il turno successivo al vincitore della mano.</li>
     * </ol>
     */
    @Override
    protected void gestisciFineMano() {
        // 1. Calcola vincitore e punti
        Map.Entry<Giocatore, Carta> vincitoreManoEntry = calcolaVincitoreMano();
        Giocatore vincitoreMano = vincitoreManoEntry.getKey();
        double puntiMano = stato.getCarteSulTavolo().values().stream().mapToDouble(Carta::getPunti).sum();
        
        // 2. Assegna punti al giocatore
        vincitoreMano.aggiungiPunti(puntiMano);
        stato.setVincitoreUltimaMano(vincitoreMano);

        // 3. Controlla se la partita è finita (mani e mazzo vuoti)
        if (mazzo.isEmpty() && vincitoreMano.getMano().isEmpty()) {
            vincitoreMano.aggiungiPunti(1); // Assegna il punto bonus per l'ultima presa.
            stato.setPartitaFinita(true);
            System.out.println("Partita terminata! Mani e mazzo sono vuoti.");
        } else {
            // 4. Se non è finita, pesca e imposta il prossimo turno
            if (!mazzo.isEmpty()) {
                faseDiPesca(vincitoreMano);
            }
            // Il vincitore della mano inizia il turno successivo.
            giocatoreDiTurnoIdx = ordineDiGioco.indexOf(vincitoreMano);
            stato.setGiocatoreDiTurno(vincitoreMano);
            stato.resetCarteSulTavolo();
        }
    }
    
    /**
     * Gestisce la fase di pesca delle carte al termine di una mano.
     * Il vincitore della mano pesca per primo, seguito dall'altro giocatore.
     * Questo processo continua finché ci sono carte nel mazzo.
     *
     * @param vincitoreMano Il giocatore che ha vinto la mano e che deve pescare per primo.
     */
    private void faseDiPesca(Giocatore vincitoreMano) {
        int winnerIndex = ordineDiGioco.indexOf(vincitoreMano);
        // Itera sui giocatori partendo dal vincitore
        for (int i = 0; i < ordineDiGioco.size(); i++) {
            Giocatore currentPlayer = ordineDiGioco.get((winnerIndex + i) % ordineDiGioco.size());
            if (!mazzo.isEmpty()) {
                currentPlayer.aggiungiCarta(mazzo.pesca());
            } else {
                // Interrompe il ciclo se il mazzo si esaurisce durante la pesca.
                break; 
            }
        }
    }
}