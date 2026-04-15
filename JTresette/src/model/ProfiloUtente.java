package model;

/**
 * Rappresenta il profilo di un utente del gioco.
 * <p>
 * Questa classe agisce come un Plain Old Java Object (POJO) o JavaBean,
 * incapsulando i dati relativi a un giocatore, come il nickname, il percorso
 * dell'avatar e le statistiche di gioco (partite giocate, vinte, perse e livello).
 * Fornisce getter e setter per ogni sua proprietà, consentendo una facile
 * manipolazione e persistenza dei dati.
 */
public class ProfiloUtente {
    private String nickname;
    private String percorsoAvatar;
    private int partiteGiocate;
    private int partiteVinte;
    private int partitePerse;
    private int livello;

    /**
     * Costruisce un nuovo profilo utente con i dati iniziali.
     * Le statistiche di gioco vengono inizializzate a zero e il livello a 1.
     *
     * @param nickname       Il nome scelto dall'utente.
     * @param percorsoAvatar Il percorso relativo al file dell'immagine avatar.
     */
    public ProfiloUtente(String nickname, String percorsoAvatar) {
        this.nickname = nickname;
        this.percorsoAvatar = percorsoAvatar;
        this.partiteGiocate = 0;
        this.partiteVinte = 0;
        this.partitePerse = 0;
        this.livello = 1;
    }

    // --- Metodi Getter ---

    /** @return Il nickname dell'utente. */
    public String getNickname() { return nickname; }
    /** @return Il percorso del file avatar. */
    public String getPercorsoAvatar() { return percorsoAvatar; }
    /** @return Il numero totale di partite giocate. */
    public int getPartiteGiocate() { return partiteGiocate; }
    /** @return Il numero di partite vinte. */
    public int getPartiteVinte() { return partiteVinte; }
    /** @return Il numero di partite perse. */
    public int getPartitePerse() { return partitePerse; }
    /** @return Il livello attuale dell'utente. */
    public int getLivello() { return livello; }
    
    // --- Metodi Setter ---

    /** @param nickname Il nuovo nickname da impostare. */
    public void setNickname(String nickname) { this.nickname = nickname; }
    /** @param percorsoAvatar Il nuovo percorso avatar da impostare. */
    public void setPercorsoAvatar(String percorsoAvatar) { this.percorsoAvatar = percorsoAvatar; }
    /** @param partiteGiocate Il nuovo valore per le partite giocate. */
    public void setPartiteGiocate(int partiteGiocate) { this.partiteGiocate = partiteGiocate; }
    /** @param partiteVinte Il nuovo valore per le partite vinte. */
    public void setPartiteVinte(int partiteVinte) { this.partiteVinte = partiteVinte; }
    /** @param partitePerse Il nuovo valore per le partite perse. */
    public void setPartitePerse(int partitePerse) { this.partitePerse = partitePerse; }
    /** @param livello Il nuovo livello da impostare. */
    public void setLivello(int livello) { this.livello = livello; }

    /**
     * Aggiorna le statistiche del profilo al termine di una partita.
     * Incrementa il contatore delle partite giocate e, a seconda dell'esito,
     * aggiorna il contatore delle vittorie o delle sconfitte.
     *
     * @param vinta {@code true} se la partita è stata vinta, {@code false} se è stata persa.
     */
    public void aggiungiPartita(boolean vinta) {
        this.partiteGiocate++;
        if (vinta) {
            this.partiteVinte++;
        } else {
            this.partitePerse++;
        }
    }
}