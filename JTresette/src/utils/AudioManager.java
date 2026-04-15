package utils;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Gestore avanzato per la riproduzione di file audio.
 * <p>
 * Implementa il pattern Singleton per fornire un punto di accesso globale e unico
 * alla gestione dell'audio. Distingue due tipi di suoni:
 * <ul>
 *   <li><b>Musica di sottofondo:</b> gestita su un canale dedicato ({@code musicClip}),
 *       può essere riprodotta in loop e una nuova traccia sostituisce sempre la precedente.</li>
 *   <li><b>Effetti sonori (SFX):</b> gestiti su canali multipli e temporanei,
 *       possono sovrapporsi alla musica e tra di loro senza interrompersi a vicenda.
 *       Le risorse per gli SFX vengono rilasciate automaticamente al termine della riproduzione.</li>
 * </ul>
 */
public class AudioManager {
    private static AudioManager instance;

    private Clip musicClip; // Canale dedicato alla musica
    private final List<Clip> sfxClips; // Lista di canali attivi per gli effetti sonori

    /**
     * Costruttore privato per il pattern Singleton.
     * Inizializza la lista per i canali degli effetti sonori.
     */
    private AudioManager() {
        // Usa una lista thread-safe per evitare ConcurrentModificationException
        // quando il LineListener rimuove un clip mentre se ne sta aggiungendo un altro.
        this.sfxClips = new CopyOnWriteArrayList<>();
    }

    /**
     * Restituisce l'unica istanza di {@code AudioManager}.
     * Se non esiste, la crea (inizializzazione lazy).
     *
     * @return L'istanza singleton di {@code AudioManager}.
     */
    public static AudioManager getInstance() {
        if (instance == null) {
            instance = new AudioManager();
        }
        return instance;
    }

    /**
     * Riproduce una traccia musicale di sottofondo.
     * Se una traccia musicale è già in esecuzione, viene fermata e sostituita dalla nuova.
     *
     * @param filePath Il percorso del file audio (es. "assets/sounds/music/main.wav").
     * @param loop     {@code true} per riprodurre la traccia in loop continuo, {@code false} per una singola riproduzione.
     */
    public void playMusic(String filePath, boolean loop) {
        // Ferma e rilascia le risorse della musica precedente, se presente.
        if (musicClip != null) {
            musicClip.stop();
            musicClip.close();
        }

        try {
            AudioInputStream audioStream = getAudioStream(filePath);
            musicClip = AudioSystem.getClip();
            musicClip.open(audioStream);

            if (loop) {
                musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                musicClip.start();
            }
            System.out.println("Musica avviata: " + filePath);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Errore durante la riproduzione della musica: " + filePath + " - " + e.getMessage());
        }
    }
    
    /**
     * Riproduce un effetto sonoro (SFX) su un canale temporaneo.
     * Questa operazione non interferisce con la musica di sottofondo.
     *
     * @param filePath Il percorso del file SFX (es. "assets/sounds/sfx/card.wav").
     */
    public void playSfx(String filePath) {
        try {
            AudioInputStream audioStream = getAudioStream(filePath);
            Clip sfxClip = AudioSystem.getClip();
            
            // Aggiunge un listener che chiude e rimuove il clip dalla lista quando
            // la riproduzione termina, per liberare le risorse di sistema.
            sfxClip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    event.getLine().close();
                    sfxClips.remove((Clip)event.getLine());
                }
            });

            sfxClip.open(audioStream);
            sfxClip.start();
            sfxClips.add(sfxClip); // Aggiunge il clip alla lista dei canali attivi.
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Errore durante la riproduzione dell'SFX: " + filePath + " - " + e.getMessage());
        }
    }
    
    /**
     * Metodo di utilità per ottenere un {@link AudioInputStream} da un percorso file.
     *
     * @param filePath Il percorso del file audio.
     * @return L'AudioInputStream corrispondente.
     * @throws IOException se il file non viene trovato.
     * @throws UnsupportedAudioFileException se il formato audio non è supportato.
     */
    private AudioInputStream getAudioStream(String filePath) throws IOException, UnsupportedAudioFileException {
        File audioFile = new File(filePath);
        if (!audioFile.exists()) {
            throw new IOException("File audio non trovato: " + filePath);
        }
        return AudioSystem.getAudioInputStream(audioFile);
    }

    /**
     * Ferma tutta la riproduzione audio, sia la musica che tutti gli effetti sonori attivi.
     * Utile per chiudere l'applicazione in modo pulito.
     */
    public void stopAllAudio() {
        if (musicClip != null) {
            musicClip.stop();
            musicClip.close();
        }
        // Itera su tutti i clip SFX attivi e li ferma.
        for (Clip clip : sfxClips) {
            clip.stop();
            clip.close();
        }
        sfxClips.clear();
        System.out.println("Tutto l'audio è stato fermato.");
    }
    
    /**
     * Ferma e rilascia le risorse solo per la musica di sottofondo,
     * lasciando inalterati gli effetti sonori in corso.
     */
    public void stopMusic() {
        if (musicClip != null && musicClip.isRunning()) {
            musicClip.stop();
            musicClip.close();
            musicClip = null; // Rimuove il riferimento
        }
    }
}