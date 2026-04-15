package model;

/**
 * Rappresenta un giocatore controllato da un utente umano.
 * <p>
 * Questa classe estende {@link Giocatore}, ma a differenza di {@link GiocatoreAI},
 * la sua logica di gioco non è automatizzata. Il metodo {@code giocaTurno} è
 * progettato per non eseguire alcuna azione, poiché la scelta della carta
 * viene gestita esternamente dal {@link controller.GameController} in risposta
 * a un input diretto dell'utente tramite l'interfaccia grafica.
 */
public class GiocatoreUmano extends Giocatore {

    /**
     * Costruisce un nuovo giocatore umano con il nome specificato.
     *
     * @param nome Il nome del giocatore, tipicamente inserito dall'utente.
     */
    public GiocatoreUmano(String nome) {
        super(nome);
    }

    /**
     * Implementazione del metodo per eseguire un turno.
     * <p>
     * Per un giocatore umano, questo metodo non contiene logica decisionale,
     * poiché la selezione della carta avviene attraverso l'interazione con
     * la vista ({@code view}) e viene gestita dal {@code GameController}.
     * Pertanto, questo metodo restituisce {@code null}, indicando che la
     * responsabilità della scelta è demandata a un altro componente
     * dell'architettura MVC.
     *
     * @param stato Lo {@link StatoPartita} corrente (non utilizzato in questa implementazione).
     * @return {@code null} in ogni caso, poiché la mossa è guidata dall'input utente.
     */
    @Override
    public Carta giocaTurno(StatoPartita stato) {
        // La logica di gioco per l'umano è gestita dal Controller,
        // che attende un input dalla View. Questo metodo non viene
        // utilizzato attivamente per decidere una mossa.
        return null;
    }
}