package model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Rappresenta lo stato corrente di una partita in un dato istante.
 * <p>
 * Questa classe agisce come un Data Transfer Object (DTO) o un "contenitore" di stato.
 * Incapsula tutte le informazioni necessarie per descrivere la situazione di gioco,
 * come le carte giocate sul tavolo, il giocatore di turno, il seme di mano e lo stato
 * di conclusione della partita.
 * <p>
 * Un'istanza di {@code StatoPartita} viene creata dalla classe {@link Partita} e passata
 * al {@link controller.GameController} (e da lì alla vista) ad ogni aggiornamento,
 * garantendo che tutti i componenti abbiano una visione coerente e aggiornata del gioco.
 */
public class StatoPartita {
    private Map<Giocatore, Carta> carteSulTavolo;
    private Seme semeDiMano;
    private Giocatore giocatoreDiTurno;
    private boolean isPartitaFinita;
    private Giocatore vincitoreUltimaMano;
    
    // Riferimenti immutabili all'ordine di gioco e alle squadre per la durata della partita.
    private final List<Giocatore> ordineDiGioco;
    private final List<Squadra> squadre; // Può essere null se non si gioca a squadre.

    /**
     * Costruisce un nuovo oggetto StatoPartita.
     *
     * @param ordineDiGioco La lista ordinata dei giocatori che partecipano alla partita.
     * @param squadre       La lista delle squadre (può essere {@code null} per partite non a squadre).
     */
    public StatoPartita(List<Giocatore> ordineDiGioco, List<Squadra> squadre) {
        this.ordineDiGioco = ordineDiGioco;
        this.squadre = squadre;
        this.carteSulTavolo = new HashMap<>();
        // Inizializzazioni di default per un nuovo stato.
        this.semeDiMano = null;
        this.giocatoreDiTurno = null;
        this.isPartitaFinita = false;
        this.vincitoreUltimaMano = null;
    }

    /**
     * Resetta lo stato delle carte sul tavolo, tipicamente all'inizio di una nuova mano (presa).
     * Svuota la mappa delle carte giocate e azzera il seme di mano.
     */
    public void resetCarteSulTavolo() {
        this.carteSulTavolo.clear();
        this.semeDiMano = null;
    }
    
    /**
     * Resetta lo stato per l'inizio di una nuova smazzata.
     * Mantiene i punteggi totali ma reimposta le condizioni di gioco (carte sul tavolo, stato di fine partita, ecc.).
     */
    public void resetPerNuovaSmazzata() {
        resetCarteSulTavolo();
        this.isPartitaFinita = false;
        this.vincitoreUltimaMano = null;
    }

    /**
     * Aggiunge una carta giocata sul tavolo, associandola al giocatore che l'ha giocata.
     * Se è la prima carta della mano, imposta anche il {@code semeDiMano}.
     *
     * @param giocatore Il giocatore che ha giocato la carta.
     * @param carta     La carta giocata.
     */
    public void aggiungiCartaSulTavolo(Giocatore giocatore, Carta carta) {
        if (carteSulTavolo.isEmpty()) {
            this.semeDiMano = carta.getSeme();
        }
        carteSulTavolo.put(giocatore, carta);
    }
    
    // --- Metodi Getter ---
    
    /** @return Una copia della mappa delle carte attualmente sul tavolo. */
    public Map<Giocatore, Carta> getCarteSulTavolo() { return new HashMap<>(carteSulTavolo); }
    /** @return Il seme della prima carta giocata nella mano corrente. */
    public Seme getSemeDiMano() { return semeDiMano; }
    /** @return Il giocatore il cui turno è attualmente in corso. */
    public Giocatore getGiocatoreDiTurno() { return giocatoreDiTurno; }
    /** @return {@code true} se la smazzata è terminata, {@code false} altrimenti. */
    public boolean isPartitaFinita() { return isPartitaFinita; }
    /** @return Il giocatore che ha vinto l'ultima mano completata. */
    public Giocatore getVincitoreUltimaMano() { return vincitoreUltimaMano; }
    /** @return La lista ordinata dei giocatori. */
    public List<Giocatore> getOrdineDiGioco() { return ordineDiGioco; }
    /** @return La lista delle squadre (può essere {@code null}). */
    public List<Squadra> getSquadre() { return squadre; }

    // --- Metodi Setter ---
    
    /** @param giocatoreDiTurno Il giocatore da impostare come prossimo a giocare. */
    public void setGiocatoreDiTurno(Giocatore giocatoreDiTurno) { this.giocatoreDiTurno = giocatoreDiTurno; }
    /** @param isPartitaFinita Imposta lo stato di fine partita. */
    public void setPartitaFinita(boolean isPartitaFinita) { this.isPartitaFinita = isPartitaFinita; }
    /** @param vincitoreUltimaMano Imposta il vincitore dell'ultima presa. */
    public void setVincitoreUltimaMano(Giocatore vincitoreUltimaMano) { this.vincitoreUltimaMano = vincitoreUltimaMano; }
}