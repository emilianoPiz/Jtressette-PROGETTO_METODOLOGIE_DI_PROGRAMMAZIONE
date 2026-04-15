package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Implementazione concreta di una {@link Partita} per la modalità a squadre 2 contro 2.
 * <p>
 * Questa classe definisce le regole specifiche per una partita a quattro giocatori divisi in due squadre.
 * Le caratteristiche principali di questa modalità sono:
 * <ul>
 *   <li>I giocatori della stessa squadra sono seduti in posizioni opposte.</li>
 *   <li>Tutte le 40 carte del mazzo vengono distribuite all'inizio (10 per giocatore).</li>
 *   <li>Non c'è una fase di pesca; la partita termina dopo 10 mani.</li>
 *   <li>I punti guadagnati da un giocatore vengono accumulati nel punteggio della sua squadra.</li>
 * </ul>
 */
public class Partita2v2 extends Partita {

    private final List<Squadra> squadre;

    /**
     * Costruisce una nuova partita in modalità 2 contro 2.
     *
     * @param squadre Una lista contenente esattamente due squadre.
     * @throws IllegalArgumentException se la lista non contiene due squadre.
     */
    public Partita2v2(List<Squadra> squadre) {
        // L'ordine di gioco viene creato alternando i giocatori delle due squadre.
        super(creaOrdineDiGioco(squadre), squadre);
        this.squadre = squadre;
    }

    /**
     * Metodo helper statico per creare l'ordine di gioco corretto per la modalità 2v2.
     * L'ordine è alternato: GiocatoreA1, GiocatoreB1, GiocatoreA2, GiocatoreB2.
     *
     * @param squadre La lista delle due squadre.
     * @return Una lista di {@link Giocatore} nell'ordine di gioco corretto.
     */
    private static List<Giocatore> creaOrdineDiGioco(List<Squadra> squadre) {
        if (squadre == null || squadre.size() != 2) {
            throw new IllegalArgumentException("La modalità a squadre richiede esattamente 2 squadre.");
        }
        List<Giocatore> ordine = new ArrayList<>(4);
        Squadra squadra1 = squadre.get(0);
        Squadra squadra2 = squadre.get(1);
        
        ordine.add(squadra1.getGiocatori().get(0)); // Giocatore 1, Squadra 1
        ordine.add(squadra2.getGiocatori().get(0)); // Giocatore 1, Squadra 2
        ordine.add(squadra1.getGiocatori().get(1)); // Giocatore 2, Squadra 1
        ordine.add(squadra2.getGiocatori().get(1)); // Giocatore 2, Squadra 2
        
        return ordine;
    }

    /**
     * Distribuisce tutte le carte del mazzo ai quattro giocatori.
     * Ciascun giocatore riceve 10 carte.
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
        System.out.println("Distribuite 10 carte a ogni giocatore per la modalità 2v2.");
    }

    /**
     * Gestisce la logica di conclusione di una mano (presa) per la modalità 2v2.
     * <p>
     * Questo metodo si occupa di:
     * <ol>
     *   <li>Determinare il vincitore della mano e calcolare i punti ottenuti.</li>
     *   <li>Assegnare i punti alla <b>squadra</b> del giocatore vincitore.</li>
     *   <li>Controllare la condizione di fine smazzata (mani dei giocatori vuote).</li>
     *   <li>Se la smazzata non è finita, impostare il turno successivo al vincitore della mano.</li>
     * </ol>
     */
    @Override
    protected void gestisciFineMano() {
        // 1. Calcola vincitore e punti
        Map.Entry<Giocatore, Carta> vincitoreManoEntry = calcolaVincitoreMano();
        Giocatore vincitoreMano = vincitoreManoEntry.getKey();
        double puntiMano = stato.getCarteSulTavolo().values().stream().mapToDouble(Carta::getPunti).sum();
        
        // 2. Assegna punti alla squadra del vincitore
        Squadra squadraVincitrice = getSquadraDiGiocatore(vincitoreMano);
        squadraVincitrice.aggiungiPunti(puntiMano);
        stato.setVincitoreUltimaMano(vincitoreMano);

        // 3. Controlla se la smazzata è finita (tutte le 10 mani sono state giocate)
        if (vincitoreMano.getMano().isEmpty()) {
            squadraVincitrice.aggiungiPunti(1); // Assegna il punto bonus per l'ultima presa.
            stato.setPartitaFinita(true);
            System.out.println("Smazzata terminata! Tutte le carte sono state giocate.");
        } else {
            // 4. Se non è finita, il vincitore della mano inizia il turno successivo.
            giocatoreDiTurnoIdx = ordineDiGioco.indexOf(vincitoreMano);
            stato.setGiocatoreDiTurno(vincitoreMano);
            stato.resetCarteSulTavolo();
        }
    }
    
    /**
     * Trova la squadra a cui appartiene un dato giocatore.
     *
     * @param giocatore Il giocatore da cercare.
     * @return La {@link Squadra} del giocatore, o {@code null} se non trovato (caso anomalo).
     */
    private Squadra getSquadraDiGiocatore(Giocatore giocatore) {
        return squadre.stream()
                      .filter(s -> s.contieneGiocatore(giocatore))
                      .findFirst()
                      .orElse(null);
    }
}