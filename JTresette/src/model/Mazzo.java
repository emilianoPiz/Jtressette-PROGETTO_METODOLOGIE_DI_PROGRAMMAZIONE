package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Rappresenta un mazzo di carte da gioco italiane, tipicamente composto da 40 carte.
 * <p>
 * Questa classe gestisce la creazione di un mazzo standard, la sua mescolatura
 * e la distribuzione delle carte. Un mazzo viene inizializzato con tutte le 40
 * combinazioni di {@link Seme} e {@link Valore} definite nel gioco.
 */
public class Mazzo {

    private final List<Carta> carte;

    /**
     * Costruisce un nuovo mazzo standard di 40 carte.
     * <p>
     * Il mazzo viene popolato iterando su tutti i semi e i valori disponibili,
     * creando una {@link Carta} per ogni combinazione. Inizialmente, le carte
     * sono ordinate secondo l'ordine di definizione degli enum. Per renderle casuali,
     * è necessario invocare il metodo {@link #mescola()}.
     */
    public Mazzo() {
        this.carte = new ArrayList<>(40);
        for (Seme seme : Seme.values()) {
            for (Valore valore : Valore.values()) {
                carte.add(new Carta(seme, valore));
            }
        }
    }

    /**
     * Mescola le carte nel mazzo in modo casuale.
     * <p>
     * Utilizza l'algoritmo di shuffle fornito dalla libreria standard di Java
     * ({@link java.util.Collections#shuffle(List)}), che garantisce una
     * permutazione efficiente e uniforme degli elementi.
     */
    public void mescola() {
        Collections.shuffle(carte);
    }

    /**
     * Pesca una singola carta dalla cima del mazzo.
     * <p>
     * La "cima" del mazzo è convenzionalmente rappresentata come l'ultimo elemento
     * della lista. La carta pescata viene rimossa dal mazzo e restituita.
     *
     * @return La {@link Carta} pescata, oppure {@code null} se il mazzo è vuoto.
     */
    public Carta pesca() {
        if (isEmpty()) {
            return null;
        }
        // Rimuovere l'ultimo elemento è un'operazione efficiente per un ArrayList.
        return carte.remove(carte.size() - 1);
    }

    /**
     * Controlla se il mazzo è esaurito.
     *
     * @return {@code true} se non ci sono più carte nel mazzo, {@code false} altrimenti.
     */
    public boolean isEmpty() {
        return carte.isEmpty();
    }

    /**
     * Restituisce il numero di carte attualmente presenti nel mazzo.
     *
     * @return Il numero intero di carte rimanenti.
     */
    public int carteRimanenti() {
        return carte.size();
    }
}