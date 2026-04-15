package model;

import java.util.List;
import java.util.Objects;

/**
 * Rappresenta una squadra nella modalità di gioco 2 contro 2 del Tressette.
 * <p>
 * Una squadra è un'entità che raggruppa due giocatori e gestisce un punteggio
 * collettivo. I punti guadagnati da ciascun membro durante una smazzata
 * contribuiscono al totale della squadra.
 */
public class Squadra {

    private final List<Giocatore> giocatori;
    private int puntiTotali;

    /**
     * Costruisce una nuova squadra composta da due giocatori specifici.
     *
     * @param giocatore1 Il primo giocatore della squadra.
     * @param giocatore2 Il secondo giocatore della squadra.
     * @throws IllegalArgumentException se uno dei giocatori è nullo o se viene
     *                                  passato lo stesso giocatore due volte.
     */
    public Squadra(Giocatore giocatore1, Giocatore giocatore2) {
        if (giocatore1 == null || giocatore2 == null) {
            throw new IllegalArgumentException("I giocatori di una squadra non possono essere nulli.");
        }
        if (giocatore1.equals(giocatore2)) {
            throw new IllegalArgumentException("Una squadra deve essere composta da due giocatori distinti.");
        }
        this.giocatori = List.of(giocatore1, giocatore2);
        this.puntiTotali = 0;
    }

    /**
     * Restituisce la lista dei giocatori che compongono la squadra.
     *
     * @return Una lista (immutabile) contenente i due giocatori della squadra.
     */
    public List<Giocatore> getGiocatori() {
        return giocatori;
    }

    /**
     * Aggiunge un dato ammontare di punti al punteggio totale della squadra.
     * I punti vengono sommati al totale esistente.
     *
     * @param punti I punti da aggiungere. Vengono sommati solo se maggiori di zero.
     */
    public void aggiungiPunti(double punti) {
        if (punti > 0) {
            // L'arrotondamento a intero è gestito dalla conversione implicita (casting).
            this.puntiTotali += punti;
        }
    }

    /**
     * Restituisce il punteggio totale accumulato dalla squadra.
     *
     * @return Il punteggio totale della squadra come valore intero.
     */
    public int getPuntiTotali() {
        return puntiTotali;
    }
    
    /**
     * Verifica se un determinato giocatore è membro di questa squadra.
     *
     * @param giocatore Il giocatore da controllare.
     * @return {@code true} se il giocatore appartiene alla squadra, {@code false} altrimenti.
     */
    public boolean contieneGiocatore(Giocatore giocatore) {
        return giocatori.contains(giocatore);
    }
    
    /**
     * Fornisce una rappresentazione testuale della squadra, elencando i nomi dei suoi membri.
     *
     * @return Una stringa nel formato "NomeGiocatore1 & NomeGiocatore2".
     */
    @Override
    public String toString() {
        return giocatori.get(0).getName() + " & " + giocatori.get(1).getName();
    }

    /**
     * Confronta questa squadra con un altro oggetto per verificarne l'uguaglianza.
     * Due squadre sono considerate uguali se contengono gli stessi due giocatori,
     * indipendentemente dal loro ordine di inserimento.
     *
     * @param o L'oggetto da confrontare.
     * @return {@code true} se le squadre sono uguali, {@code false} altrimenti.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Squadra squadra = (Squadra) o;
        // Confronta le squadre basandosi sulla presenza reciproca dei giocatori,
        // rendendo il controllo indipendente dall'ordine.
        return (giocatori.containsAll(squadra.giocatori) && squadra.giocatori.containsAll(this.giocatori));
    }

    /**
     * Calcola un codice hash per la squadra.
     * L'hash code è calcolato in modo da essere indipendente dall'ordine dei giocatori,
     * garantendo che due squadre uguali (secondo {@code equals}) abbiano lo stesso hash code.
     *
     * @return Il codice hash della squadra.
     */
    @Override
    public int hashCode() {
        // La somma degli hash code è commutativa, quindi indipendente dall'ordine.
        return Objects.hash(giocatori.get(0)) + Objects.hash(giocatori.get(1));
    }
}