package model;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Observable;

/**
 * Classe astratta che definisce la struttura e il comportamento fondamentale di una partita di Tressette.
 * <p>
 * Implementa la logica di gioco comune a tutte le modalità (es. 1v1, 2v2), come la gestione
 * dei turni, la validazione delle mosse e il calcolo del vincitore di una mano. Le logiche
 * specifiche, come la distribuzione iniziale delle carte e la gestione della fine di una mano,
 * sono demandate alle sottoclassi concrete ({@link Partita1v1}, {@link Partita2v2}).
 * <p>
 * Questa classe estende {@link java.util.Observable} per notificare i cambiamenti di stato
 * al {@link controller.GameController} (il suo Observer), seguendo il pattern Observer.
 */
public abstract class Partita extends Observable {

    protected final List<Giocatore> ordineDiGioco;
    protected final StatoPartita stato;
    protected Mazzo mazzo;
    protected int giocatoreDiTurnoIdx;

    /**
     * Costruttore protetto destinato alle sottoclassi.
     * Inizializza le strutture dati principali della partita.
     *
     * @param ordineDiGioco La lista dei giocatori, ordinata secondo il loro turno di gioco.
     * @param squadre       La lista delle squadre (può essere {@code null} per le modalità non a squadre).
     */
    protected Partita(List<Giocatore> ordineDiGioco, List<Squadra> squadre) {
        this.ordineDiGioco = ordineDiGioco;
        this.stato = new StatoPartita(ordineDiGioco, squadre);
        iniziaNuovaPartita();
    }

    /**
     * Inizializza o reimposta le condizioni per una nuova smazzata.
     * Crea e mescola un nuovo mazzo, svuota le mani dei giocatori,
     * azzera i loro punti parziali e resetta lo stato della partita.
     */
    protected void iniziaNuovaPartita() {
        this.mazzo = new Mazzo();
        this.mazzo.mescola();

        ordineDiGioco.forEach(g -> {
            g.getMano().clear();
            g.puntiAccumulati = 0;
        });
        
        stato.resetPerNuovaSmazzata();
        distribuisciCarteIniziali();
        
        this.giocatoreDiTurnoIdx = 0; // Il primo giocatore dell'ordine inizia
        stato.setGiocatoreDiTurno(this.ordineDiGioco.get(this.giocatoreDiTurnoIdx));
    }

    /**
     * Avvia formalmente la partita, notificando gli osservatori dello stato iniziale
     * per consentire alla vista di renderizzare il tavolo da gioco.
     */
    public void avviaPartita() {
        System.out.println("Partita avviata. Giocatore di turno: " + stato.getGiocatoreDiTurno().getName());
        notificaOsservatori();
    }

    /**
     * Gestisce la logica principale della giocata di una carta da parte di un giocatore.
     * Verifica la validità della mossa, aggiorna lo stato del gioco e, se la mano è
     * completa, ne gestisce la conclusione.
     *
     * @param giocatore Il giocatore che sta effettuando la mossa.
     * @param carta     La carta giocata.
     * @return {@code true} se la mossa è stata accettata ed eseguita, {@code false} altrimenti.
     */
    public boolean giocaCarta(Giocatore giocatore, Carta carta) {
        if (giocatore != stato.getGiocatoreDiTurno() || !isMossaValida(giocatore, carta)) {
            return false;
        }

        giocatore.rimuoviCarta(carta);
        stato.aggiungiCartaSulTavolo(giocatore, carta);

        // Se tutti i giocatori hanno giocato una carta, la mano è terminata.
        if (stato.getCarteSulTavolo().size() == ordineDiGioco.size()) {
            gestisciFineMano();
        } else {
            avanzaTurno();
        }

        notificaOsservatori();
        return true;
    }

    /**
     * Metodo astratto per la distribuzione delle carte all'inizio della smazzata.
     * Le sottoclassi implementeranno la logica specifica per la loro modalità.
     */
    protected abstract void distribuisciCarteIniziali();

    /**
     * Metodo astratto per la gestione della fine di una mano (presa).
     * Le sottoclassi implementeranno la logica per l'assegnazione dei punti,
     * l'eventuale pesca di nuove carte e la determinazione del prossimo giocatore.
     */
    protected abstract void gestisciFineMano();

    /**
     * Verifica se la giocata di una carta è valida secondo le regole del Tressette.
     * La regola principale è "rispondere al seme": se un giocatore possiede carte
     * del seme di mano, è obbligato a giocarne una.
     *
     * @param giocatore Il giocatore che effettua la mossa.
     * @param carta     La carta che si intende giocare.
     * @return {@code true} se la mossa è valida, {@code false} altrimenti.
     */
    protected boolean isMossaValida(Giocatore giocatore, Carta carta) {
        Seme semeDiMano = stato.getSemeDiMano();
        // Se c'è un seme di mano e la carta giocata è di un altro seme...
        if (semeDiMano != null && carta.getSeme() != semeDiMano) {
            // ...la mossa è valida solo se il giocatore non ha carte del seme di mano.
            return !giocatore.getMano().stream().anyMatch(c -> c.getSeme() == semeDiMano);
        }
        // La mossa è sempre valida se si è i primi a giocare o se si risponde al seme.
        return true;
    }
    
    /**
     * Passa il turno al giocatore successivo nell'ordine di gioco.
     * L'indice del giocatore viene gestito in modo circolare.
     */
    protected void avanzaTurno() {
        giocatoreDiTurnoIdx = (giocatoreDiTurnoIdx + 1) % ordineDiGioco.size();
        stato.setGiocatoreDiTurno(ordineDiGioco.get(giocatoreDiTurnoIdx));
    }

    /**
     * Determina il vincitore della mano corrente (presa).
     * Il vincitore è il giocatore che ha giocato la carta di maggior valore
     * nel seme di mano. Le carte di altri semi non hanno valore di presa.
     *
     * @return Una {@link Map.Entry} contenente il giocatore vincitore e la carta vincente.
     */
    protected Map.Entry<Giocatore, Carta> calcolaVincitoreMano() {
        Seme semeDiMano = stato.getSemeDiMano();
        return Collections.max(
            stato.getCarteSulTavolo().entrySet(),
            Comparator.comparingInt(entry -> 
                // Assegna l'ordine di presa solo alle carte del seme di mano,
                // e un valore negativo (minimo) a tutte le altre.
                entry.getValue().getSeme() == semeDiMano ? entry.getValue().getValore().getOrdinePresa() : -1
            )
        );
    }

    /**
     * Notifica gli osservatori (il {@code GameController}) che lo stato della partita
     * è cambiato, passando l'oggetto {@link StatoPartita} aggiornato.
     */
    public void notificaOsservatori() {
        setChanged(); // Metodo di Observable per marcare l'oggetto come cambiato.
        notifyObservers(stato);
    }

    /**
     * Restituisce l'oggetto che incapsula lo stato corrente della partita.
     *
     * @return Lo {@link StatoPartita} attuale.
     */
    public StatoPartita getStatoPartita() {
        return stato;
    }
}