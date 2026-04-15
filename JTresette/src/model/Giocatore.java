package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe astratta che rappresenta un giocatore generico nel gioco del Tressette.
 * <p>
 * Fornisce la struttura di base e le funzionalità comuni a tutti i tipi di giocatori,
 * come la gestione di un nome, di una mano di carte e dei punti accumulati.
 * Implementa l'interfaccia {@link Giocabile}, richiedendo alle sottoclassi concrete
 * di definire la logica specifica per l'esecuzione di un turno.
 */
public abstract class Giocatore implements Giocabile {
    protected String nome;
    protected List<Carta> mano;
    protected int puntiAccumulati;

    /**
     * Costruttore per un nuovo giocatore.
     * Inizializza il nome e le strutture dati interne per la mano e i punti.
     *
     * @param nome Il nome identificativo del giocatore.
     */
    public Giocatore(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome del giocatore non può essere nullo o vuoto.");
        }
        this.nome = nome;
        this.mano = new ArrayList<>();
        this.puntiAccumulati = 0;
    }

    /**
     * Restituisce il nome del giocatore.
     *
     * @return La stringa contenente il nome del giocatore.
     */
    public String getName() {
        return nome;
    }

    /**
     * Restituisce una copia della lista di carte presenti nella mano del giocatore.
     *
     * @return Una {@link List} di oggetti {@link Carta} che rappresentano la mano del giocatore.
     */
    public List<Carta> getMano() {
        return mano;
    }

    /**
     * Aggiunge una carta alla mano del giocatore.
     *
     * @param c La {@link Carta} da aggiungere. Se nulla, l'operazione viene ignorata.
     */
    public void aggiungiCarta(Carta c) {
        if (c != null) {
            mano.add(c);
        }
    }

    /**
     * Rimuove una carta specifica dalla mano del giocatore.
     *
     * @param c La {@link Carta} da rimuovere.
     * @return {@code true} se la carta era presente ed è stata rimossa, {@code false} altrimenti.
     */
    public boolean rimuoviCarta(Carta c) {
        return mano.remove(c);
    }

    /**
     * Restituisce il totale dei punti accumulati dal giocatore durante la smazzata corrente.
     *
     * @return I punti accumulati dal giocatore.
     */
    public int getPunti() {
        return puntiAccumulati;
    }

    /**
     * Aggiunge un certo ammontare di punti al totale del giocatore.
     *
     * @param p I punti da aggiungere (valore double per gestire i "terzi di punto").
     *          L'arrotondamento a intero è gestito dal tipo di dato {@code puntiAccumulati}.
     */
    public void aggiungiPunti(double p) {
        if (p > 0) {
            this.puntiAccumulati += p;
        }
    }

    /**
     * Metodo astratto che definisce come un giocatore sceglie la carta da giocare.
     * Le sottoclassi dovranno fornire un'implementazione concreta di questa logica.
     *
     * @param stato Lo {@link StatoPartita} corrente, necessario per le decisioni di gioco.
     * @return La {@link Carta} giocata.
     */
    @Override
    public abstract Carta giocaTurno(StatoPartita stato);
}