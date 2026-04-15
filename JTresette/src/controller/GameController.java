package controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import model.*;
import strategy.StrategiaSemplice;
import utils.AudioManager;
import utils.GestoreProfili;
import view.FinestraPrincipale;

/**
 * Il Controller principale dell'applicazione, implementato secondo il pattern MVC.
 * <p>
 * Questa classe agisce come mediatore tra il modello ({@code model}) e la vista
 * ({@code view}). Gestisce il flusso logico del gioco, risponde alle interazioni
 * dell'utente provenienti dalla vista e aggiorna la vista in base ai cambiamenti
 * di stato del modello. Implementa l'interfaccia {@link java.util.Observer} per
 * essere notificato delle modifiche dalla classe {@link model.Partita}.
 */
public class GameController implements Observer {

    private Partita partita;
    private final FinestraPrincipale view;
    private ProfiloUtente profiloUtente;
    private final GestoreProfili gestoreProfili;
    private final AudioManager audioManager;

    /**
     * Costruisce il GameController, inizializzando i componenti principali dell'applicazione.
     * <p>
     * Nel costruttore vengono istanziati i gestori singleton per profili e audio,
     * viene creata la finestra principale ({@link view.FinestraPrincipale}), caricato il
     * profilo utente di default e avviata la sequenza introduttiva.
     */
    public GameController() {
        this.gestoreProfili = GestoreProfili.getInstance();
        this.audioManager = AudioManager.getInstance();
        this.view = new FinestraPrincipale(this);
        caricaProfiloDefault();
        audioManager.playMusic("assets/sounds/music/intro-logo.wav", false);
        view.getPannelloIntro().startIntro();
    }
    
    /**
     * Metodo di callback invocato al termine della sequenza introduttiva.
     * Effettua la transizione dalla schermata di intro al menu principale.
     */
    public void onIntroFinished() {
        mostraSchermataMenu();
    }

    /**
     * Carica il profilo utente salvato. Se non esiste alcun profilo,
     * ne crea uno nuovo con valori di default e lo salva.
     */
    private void caricaProfiloDefault() {
        this.profiloUtente = gestoreProfili.caricaProfilo();
        if (this.profiloUtente == null) {
            System.out.println("Nessun profilo trovato, ne creo uno di default.");
            this.profiloUtente = new ProfiloUtente("Giocatore", "assets/avatars/avatar1.png"); 
            gestoreProfili.salvaProfilo(this.profiloUtente);
        }
    }

    /**
     * Prepara e avvia una nuova partita in modalità 1 contro 1.
     * Crea un giocatore umano e un giocatore controllato dall'IA,
     * quindi avvia la logica di gioco.
     */
    public void avviaNuovaPartita1v1() {
        List<Giocatore> giocatori = new ArrayList<>();
        giocatori.add(new GiocatoreUmano(profiloUtente.getNickname()));
        giocatori.add(new GiocatoreAI("Computer", new StrategiaSemplice()));
        this.partita = new Partita1v1(giocatori);
        avviaLogicaPartita();
    }
    
    /**
     * Prepara e avvia una nuova partita in modalità a squadre (2 vs 2).
     * Crea una squadra composta da un giocatore umano e un partner IA,
     * e una squadra avversaria composta da due giocatori IA.
     */
    public void avviaPartita2v2() {
        Giocatore umano = new GiocatoreUmano(profiloUtente.getNickname());
        Giocatore partnerAI = new GiocatoreAI("Compagno", new StrategiaSemplice());
        Giocatore avversario1 = new GiocatoreAI("Avversario 1", new StrategiaSemplice());
        Giocatore avversario2 = new GiocatoreAI("Avversario 2", new StrategiaSemplice());
        Squadra squadraUmano = new Squadra(umano, partnerAI);
        Squadra squadraAvversaria = new Squadra(avversario1, avversario2);
        this.partita = new Partita2v2(List.of(squadraUmano, squadraAvversaria));
        avviaLogicaPartita();
    }

    /**
     * Esegue le operazioni comuni per l'avvio di una partita, indipendentemente
     * dalla modalità. Imposta la musica di sottofondo, registra il controller
     * come osservatore del modello, visualizza il tavolo da gioco e avvia la partita.
     */
    private void avviaLogicaPartita() {
        audioManager.playMusic("assets/sounds/music/background1.wav", true);
        this.partita.addObserver(this);
        view.mostraTavola();
        partita.avviaPartita();
    }

    /**
     * Gestisce l'azione del giocatore umano che gioca una carta.
     * Se la partita è in corso e è il turno del giocatore umano,
     * inoltra la mossa al modello {@link Partita}.
     *
     * @param carta La carta che l'utente ha scelto di giocare.
     */
    public void giocaCartaUmano(Carta carta) {
        if (partita != null && partita.getStatoPartita().getGiocatoreDiTurno() instanceof GiocatoreUmano) {
            audioManager.playSfx("assets/sounds/sfx/card-played.wav");
            partita.giocaCarta(partita.getStatoPartita().getGiocatoreDiTurno(), carta);
        }
    }

    /**
     * Metodo chiamato dal modello ({@code Partita}) ogni volta che il suo stato cambia.
     *
     * @param o L'oggetto osservato (la {@link Partita}).
     * @param arg L'oggetto notificato, che in questo caso è lo {@link StatoPartita}.
     */
    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof StatoPartita) {
            StatoPartita stato = (StatoPartita) arg;
            view.aggiorna(stato);
            
            if (stato.isPartitaFinita()) {
                // Avvia un timer per mostrare i risultati dopo una breve pausa,
                // permettendo al giocatore di vedere l'ultima mano.
                Timer timer = new Timer(1500, e -> mostraRisultatiFinali(stato));
                timer.setRepeats(false);
                timer.start();
            } else if (stato.getGiocatoreDiTurno() instanceof GiocatoreAI) {
                // Se è il turno di un giocatore IA, esegue la sua mossa in un thread separato
                // per non bloccare l'interfaccia utente (EDT).
                new Thread(() -> {
                    try {
                        Thread.sleep(1000); // Pausa per simulare il pensiero dell'IA.
                        GiocatoreAI ai = (GiocatoreAI) stato.getGiocatoreDiTurno();
                        Carta cartaScelta = ai.giocaTurno(stato);
                        audioManager.playSfx("assets/sounds/sfx/card-played-alt.wav");
                        // La mossa viene eseguita sull'EDT per garantire la thread-safety di Swing.
                        javax.swing.SwingUtilities.invokeLater(() -> partita.giocaCarta(ai, cartaScelta));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }).start();
            }
        }
    }

    /**
     * Gestisce la visualizzazione dei risultati a fine partita.
     * Determina il vincitore, costruisce un messaggio, aggiorna e salva
     * le statistiche del profilo utente, e mostra un dialogo informativo.
     *
     * @param stato Lo stato finale della partita.
     */
    private void mostraRisultatiFinali(StatoPartita stato) {
        audioManager.playSfx("assets/sounds/sfx/player-wins.wav");
        
        String messaggio;
        boolean vittoriaUmano = false;
        
        if (stato.getSquadre() != null) { // Modalità 2v2
            Squadra s1 = stato.getSquadre().get(0);
            Squadra s2 = stato.getSquadre().get(1);
            if (s1.getPuntiTotali() > s2.getPuntiTotali()) {
                messaggio = String.format("Complimenti! La tua squadra ha vinto %d a %d!", s1.getPuntiTotali(), s2.getPuntiTotali());
                vittoriaUmano = true;
            } else if (s2.getPuntiTotali() > s1.getPuntiTotali()) {
                messaggio = String.format("Peccato! La squadra avversaria ha vinto %d a %d.", s2.getPuntiTotali(), s1.getPuntiTotali());
            } else {
                messaggio = "Pareggio! " + s1.getPuntiTotali() + " a " + s1.getPuntiTotali() + ".";
            }
        } else { // Modalità 1v1
            Giocatore g1 = stato.getOrdineDiGioco().get(0);
            Giocatore g2 = stato.getOrdineDiGioco().get(1);
            if (g1.getPunti() > g2.getPunti()) {
                messaggio = String.format("Complimenti, hai vinto %d a %d!", g1.getPunti(), g2.getPunti());
                vittoriaUmano = true;
            } else if (g2.getPunti() > g1.getPunti()) {
                messaggio = String.format("Hai perso! %s ha vinto %d a %d.", g2.getName(), g2.getPunti(), g1.getPunti());
            } else {
                 messaggio = "Pareggio! " + g1.getPunti() + " a " + g1.getPunti() + ".";
            }
        }
        
        profiloUtente.aggiungiPartita(vittoriaUmano);
        gestoreProfili.salvaProfilo(profiloUtente);
        
        JOptionPane.showMessageDialog(view, messaggio, "Fine Partita", JOptionPane.INFORMATION_MESSAGE);
        mostraSchermataMenu();
    }
    
    // --- Metodi per la navigazione tra le schermate ---

    /**
     * Richiede alla vista di mostrare il pannello del menu principale.
     * Gestisce anche la transizione della musica di sottofondo.
     */
    public void mostraSchermataMenu() {
        audioManager.playMusic("assets/sounds/music/background-main.wav", true);
        view.mostraMenu();
    }

    /**
     * Richiede alla vista di mostrare il pannello del profilo utente.
     */
    public void mostraSchermataProfilo() { 
        audioManager.stopMusic();
        view.mostraProfilo();
        view.getPannelloProfilo().mostraProfile(profiloUtente);
    }

    /**
     * Richiede alla vista di mostrare il pannello della classifica.
     * Carica i dati della classifica tramite il {@link GestoreProfili}.
     */
    public void mostraSchermataClassifica() {
        audioManager.playMusic("assets/sounds/music/records-music.wav", true);
        view.mostraClassifica();
        view.getPannelloClassifica().mostraClassifica(gestoreProfili.getClassifica());
    }
    
    /**
     * Avvia il processo di modifica del profilo utente corrente.
     * Chiede all'utente un nuovo nickname e un nuovo avatar tramite dialoghi.
     * Se l'utente conferma, aggiorna il profilo, lo salva e ricarica la vista.
     */
    public void avviaModificaProfilo() {
        String nuovoNickname = JOptionPane.showInputDialog(view, "Inserisci il nuovo nickname:", profiloUtente.getNickname());
        
        if (nuovoNickname != null && !nuovoNickname.trim().isEmpty()) {
            // L'utente ha inserito un nickname e premuto OK
            
            String percorsoAvatarScelto = scegliAvatar();
            if (percorsoAvatarScelto != null) {
                // L'utente ha scelto un avatar
                profiloUtente.setNickname(nuovoNickname.trim());
                profiloUtente.setPercorsoAvatar(percorsoAvatarScelto);
                
                gestoreProfili.salvaProfilo(profiloUtente);
                view.getPannelloProfilo().mostraProfile(profiloUtente);
                
                JOptionPane.showMessageDialog(view, "Profilo aggiornato con successo!", "Successo", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    /**
     * Avvia il processo di creazione e caricamento di un nuovo profilo.
     * Le statistiche del nuovo profilo verranno azzerate.
     * Chiede all'utente un nickname e un avatar. Se confermato, il nuovo profilo
     * sostituisce quello corrente e viene salvato.
     */
    public void avviaCambioProfilo() {
        String nuovoNickname = JOptionPane.showInputDialog(view, "Inserisci il nickname per il nuovo profilo:", "Nuovo Profilo");
        
        if (nuovoNickname != null && !nuovoNickname.trim().isEmpty()) {
            
            String percorsoAvatarScelto = scegliAvatar();
            if (percorsoAvatarScelto != null) {
                // Crea un nuovo profilo utente, azzerando le statistiche
                this.profiloUtente = new ProfiloUtente(nuovoNickname.trim(), percorsoAvatarScelto);
                
                gestoreProfili.salvaProfilo(this.profiloUtente);
                view.getPannelloProfilo().mostraProfile(profiloUtente);
                
                JOptionPane.showMessageDialog(view, "Nuovo profilo creato e caricato!", "Successo", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    /**
     * Mostra un dialogo di scelta per l'avatar.
     * @return Il percorso del file dell'avatar scelto, o null se l'utente annulla.
     */
    private String scegliAvatar() {
        Object[] opzioniAvatar = {"Avatar 1", "Avatar 2", "Avatar 3"};
        String[] percorsiAvatar = {
            "assets/avatars/avatar1.jpg", 
            "assets/avatars/avatar2.jpg", 
            "assets/avatars/avatar3.jpg"
        };
        
        int scelta = JOptionPane.showOptionDialog(view, 
            "Scegli un nuovo avatar:", 
            "Selezione Avatar", 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.PLAIN_MESSAGE,
            null, 
            opzioniAvatar, 
            opzioniAvatar[0]);
            
        if (scelta != JOptionPane.CLOSED_OPTION) {
            return percorsiAvatar[scelta];
        }
        
        return null; // L'utente ha chiuso il dialogo
    }
}