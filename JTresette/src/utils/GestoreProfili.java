package utils;

import model.ProfiloUtente;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Gestisce la persistenza dei profili utente su file di testo.
 * <p>
 * Implementa il pattern Singleton per fornire un punto di accesso centralizzato
 * per il salvataggio e il caricamento dei dati di {@link model.ProfiloUtente}.
 * Utilizza un formato di file di testo semplice (chiave:valore) per memorizzare
 * le informazioni del profilo, rendendole facilmente leggibili e modificabili.
 * Si occupa anche di fornire dati per la schermata della classifica.
 */
public class GestoreProfili {
    private static GestoreProfili instance;
    private static final String PROFILO_DEFAULT_FILE = "profilo.txt";

    /**
     * Costruttore privato per implementare il pattern Singleton.
     */
    private GestoreProfili() {}

    /**
     * Restituisce l'unica istanza di {@code GestoreProfili}.
     * Se l'istanza non esiste, viene creata.
     *
     * @return L'istanza singleton di {@code GestoreProfili}.
     */
    public static GestoreProfili getInstance() {
        if (instance == null) {
            instance = new GestoreProfili();
        }
        return instance;
    }

    /**
     * Salva i dati di un profilo utente nel file di default.
     * <p>
     * Scrive le proprietà del profilo, una per riga, nel formato "chiave:valore".
     * Sovrascrive il file esistente con i nuovi dati.
     *
     * @param profilo Il {@link ProfiloUtente} da salvare.
     * @return {@code true} se il salvataggio è andato a buon fine, {@code false} in caso di errore.
     */
    public boolean salvaProfilo(ProfiloUtente profilo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PROFILO_DEFAULT_FILE))) {
            writer.write("nickname:" + profilo.getNickname());
            writer.newLine();
            writer.write("avatar:" + profilo.getPercorsoAvatar());
            writer.newLine();
            writer.write("partite_giocate:" + profilo.getPartiteGiocate());
            writer.newLine();
            writer.write("partite_vinte:" + profilo.getPartiteVinte());
            writer.newLine();
            writer.write("partite_perse:" + profilo.getPartitePerse());
            writer.newLine();
            writer.write("livello:" + profilo.getLivello());
            writer.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("Errore durante il salvataggio del profilo: " + e.getMessage());
            return false;
        }
    }

    /**
     * Carica un profilo utente dal file di default.
     * <p>
     * Legge il file riga per riga, interpretando i dati nel formato "chiave:valore".
     * È robusto rispetto a file incompleti o corrotti, utilizzando valori di fallback
     * per i dati mancanti o malformati.
     *
     * @return Un'istanza di {@link ProfiloUtente} con i dati caricati, o {@code null}
     *         se il file non esiste o si verifica un errore critico durante la lettura.
     */
    public ProfiloUtente caricaProfilo() {
        File file = new File(PROFILO_DEFAULT_FILE);
        if (!file.exists()) {
            return null; // Indica che non esiste un profilo salvato.
        }

        // Valori di default da usare se una chiave non è presente nel file.
        String nickname = "Giocatore";
        String percorsoAvatar = "assets/avatars/avatar1.png"; 
        int partiteGiocate = 0;
        int partiteVinte = 0;
        int partitePerse = 0;
        int livello = 1;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    try {
                        switch (key) {
                            case "nickname": nickname = value; break;
                            case "avatar": percorsoAvatar = value; break;
                            case "partite_giocate": partiteGiocate = Integer.parseInt(value); break;
                            case "partite_vinte": partiteVinte = Integer.parseInt(value); break;
                            case "partite_perse": partitePerse = Integer.parseInt(value); break;
                            case "livello": livello = Integer.parseInt(value); break;
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Valore non numerico per la chiave '" + key + "': " + value);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Errore durante il caricamento del profilo: " + e.getMessage());
            return null; // Restituisce null in caso di errore I/O.
        }
        
        ProfiloUtente profilo = new ProfiloUtente(nickname, percorsoAvatar);
        profilo.setPartiteGiocate(partiteGiocate);
        profilo.setPartiteVinte(partiteVinte);
        profilo.setPartitePerse(partitePerse);
        profilo.setLivello(livello);
        
        System.out.println("Profilo caricato con successo da: " + PROFILO_DEFAULT_FILE);
        return profilo;
    }
    
    /**
     * Aggiorna i dati del profilo nella classifica.
     * In questa implementazione semplice, che gestisce un solo profilo,
     * questo metodo si limita a salvare il profilo aggiornato.
     *
     * @param profiloDaAggiornare Il profilo con le statistiche aggiornate.
     */
    public void aggiornaClassifica(ProfiloUtente profiloDaAggiornare) {
        salvaProfilo(profiloDaAggiornare);
    }

    /**
     * Restituisce una lista di profili per la visualizzazione nella classifica.
     * <p>
     * In questa implementazione, la classifica è composta unicamente dal profilo
     * di default caricato dal file. In un'evoluzione futura, questo metodo potrebbe
     * leggere più profili da un database o da una cartella dedicata.
     *
     * @return Una lista contenente il profilo utente principale, ordinata (in questo caso, trivialmente).
     */
    public List<ProfiloUtente> getClassifica() {
        List<ProfiloUtente> classifica = new ArrayList<>();
        ProfiloUtente defaultProfile = caricaProfilo();
        if (defaultProfile != null) {
            classifica.add(defaultProfile);
        }
        // L'ordinamento è presente per futura espandibilità con più profili.
        classifica.sort((p1, p2) -> Integer.compare(p2.getPartiteVinte(), p1.getPartiteVinte()));
        return classifica;
    }
}