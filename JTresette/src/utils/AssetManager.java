package utils;

import model.Carta;
import model.Seme;
import model.Valore;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

/**
 * Gestisce il caricamento e la fornitura delle risorse grafiche (asset) del gioco.
 * <p>
 * Implementa il pattern Singleton per garantire che le immagini vengano caricate
 * una sola volta in memoria e che esista un'unica istanza di gestione per tutta
 * l'applicazione. Si occupa di caricare le immagini delle carte, gli sfondi,
 * gli avatar e i loghi dai percorsi predefiniti nel file system.
 */
public class AssetManager {
    private static AssetManager instance;

    private Map<String, Image> immaginiCarte;
    private BufferedImage immagineSfondoTavolo;
    private BufferedImage immagineRetroCarta;
    private BufferedImage gameLogo;
    // Valori hard-codati, sarebbe meglio non inserirli direttamente nella classe ma di creare un config file dal quale leggerli.
    // Tuttavia in questo progetto non è necessario avere diversi insiemi di asset per la sua natura stand-alone.
    private final String PATH_BASE = "assets/";
    private final String PATH_IMMAGINI_CARTE = PATH_BASE + "cards/";
    private final String PATH_BACKGROUND = PATH_BASE + "bg/";
    private final String PATH_AVATARS = PATH_BASE + "avatars/";
    private final String PATH_LOGO = PATH_BASE + "logo/";
    private final String NOME_SFONDO_TAVOLO = "tavolo.png";
    private final String NOME_RETRO_CARTA = "card-back-big.png";

    /**
     * Costruttore privato per implementare il pattern Singleton.
     * Avvia il caricamento di tutte le risorse grafiche necessarie.
     */
    private AssetManager() {
        immaginiCarte = new HashMap<>();
        caricaImmaginiCarte();
        caricaImmagineSfondoTavolo();
        caricaImmagineRetroCarta();
        caricaGameLogo();
    }

    /**
     * Restituisce l'unica istanza di {@code AssetManager}.
     * Se l'istanza non esiste, viene creata.
     *
     * @return L'istanza singleton di {@code AssetManager}.
     */
    public static AssetManager getInstance() {
        if (instance == null) {
            instance = new AssetManager();
        }
        return instance;
    }

    /**
     * Carica in memoria le immagini delle 40 carte da gioco.
     * Le immagini sono mappate in base al loro seme e valore.
     * Gestisce gli errori nel caso in cui un file immagine non venga trovato.
     */
    private void caricaImmaginiCarte() {
        Map<Valore, Integer> valoreToNumero = new HashMap<>();
        valoreToNumero.put(Valore.ASSO, 1);
        valoreToNumero.put(Valore.DUE, 2);
        valoreToNumero.put(Valore.TRE, 3);
        valoreToNumero.put(Valore.QUATTRO, 4);
        valoreToNumero.put(Valore.CINQUE, 5);
        valoreToNumero.put(Valore.SEI, 6);
        valoreToNumero.put(Valore.SETTE, 7);
        valoreToNumero.put(Valore.FANTE, 8);
        valoreToNumero.put(Valore.CAVALLO, 9);
        valoreToNumero.put(Valore.RE, 10);
        
        for (Seme seme : Seme.values()) {
            for (Valore valore : Valore.values()) {
                String nomeSemeFile = seme.name().toLowerCase();
                Integer numeroValore = valoreToNumero.get(valore);
                if(numeroValore == null) {
                    System.err.println("Mappatura Valore a numero non trovata per: " + valore.name());
                    continue;
                }
                String nomeFile = nomeSemeFile + numeroValore + ".png";
                String percorsoCompleto = PATH_IMMAGINI_CARTE + nomeFile;
                
                try {
                    File imgFile = new File(percorsoCompleto);
                    if (!imgFile.exists()) {
                        System.err.println("File immagine carta non trovato: " + percorsoCompleto);
                        continue;
                    }
                    Image img = ImageIO.read(imgFile);
                    if (img != null) {
                        immaginiCarte.put(valore.name() + "_" + seme.name(), img);
                    } else {
                        System.err.println("Immagine carta non caricabile: " + percorsoCompleto);
                    }
                } catch (IOException e) {
                    System.err.println("Errore I/O caricamento immagine carta: " + percorsoCompleto + " - " + e.getMessage());
                }
            }
        }
        System.out.println("Caricate " + immaginiCarte.size() + " immagini di carte.");
    }

    /** Carica in memoria l'immagine di sfondo per il tavolo da gioco. */
    private void caricaImmagineSfondoTavolo() {
        String percorsoCompleto = PATH_BACKGROUND + NOME_SFONDO_TAVOLO;
        try {
            File imgFile = new File(percorsoCompleto);
            if (!imgFile.exists()) {
                 System.err.println("File immagine di sfondo tavolo non trovato: " + percorsoCompleto);
                 return;
            }
            immagineSfondoTavolo = ImageIO.read(imgFile);
            if (immagineSfondoTavolo == null) {
                System.err.println("Immagine di sfondo tavolo non caricabile: " + percorsoCompleto);
            } else {
                System.out.println("Immagine di sfondo tavolo caricata: " + percorsoCompleto);
            }
        } catch (IOException e) {
            System.err.println("Errore I/O caricamento immagine di sfondo tavolo: " + percorsoCompleto + " - " + e.getMessage());
        }
    }

    /** Carica in memoria l'immagine del dorso delle carte. */
    private void caricaImmagineRetroCarta() {
        String percorsoCompleto = PATH_BACKGROUND + NOME_RETRO_CARTA;
        try {
            File imgFile = new File(percorsoCompleto);
            if (!imgFile.exists()) {
                 System.err.println("File immagine retro carta non trovato: " + percorsoCompleto);
                 return;
            }
            immagineRetroCarta = ImageIO.read(imgFile);
            if (immagineRetroCarta == null) {
                System.err.println("Immagine retro carta non caricabile: " + percorsoCompleto);
            } else {
                System.out.println("Immagine retro carta caricata: " + percorsoCompleto);
            }
        } catch (IOException e) {
            System.err.println("Errore I/O caricamento immagine retro carta: " + percorsoCompleto + " - " + e.getMessage());
        }
    }
    
    /** Carica in memoria l'immagine del logo del gioco. */
    private void caricaGameLogo() {
        String percorsoCompleto = PATH_LOGO + "game-logo.png";
        try {
            File imgFile = new File(percorsoCompleto);
            if (!imgFile.exists()) {
                System.err.println("File immagine logo non trovato: " + percorsoCompleto);
                return;
            }
            gameLogo = ImageIO.read(imgFile);
            if (gameLogo == null) {
                System.err.println("Immagine logo non caricabile: " + percorsoCompleto);
            } else {
                System.out.println("Immagine logo caricata: " + percorsoCompleto);
            }
        } catch (IOException e) {
            System.err.println("Errore I/O caricamento immagine logo: " + percorsoCompleto + " - " + e.getMessage());
        }
    }

    /**
     * Restituisce l'immagine di una specifica carta.
     *
     * @param c L'oggetto {@link model.Carta} di cui si desidera l'immagine.
     * @return L'{@link java.awt.Image} della carta, o {@code null} se non trovata.
     */
    public Image getImmagineCarta(Carta c) {
        if (c == null) return null;
        String key = c.getValore().name() + "_" + c.getSeme().name();
        return immaginiCarte.get(key);
    }

    /**
     * Carica e restituisce l'immagine di un avatar dato il suo nome file.
     * A differenza delle altre risorse, gli avatar vengono caricati su richiesta.
     *
     * @param nomeFileAvatar Il nome del file dell'avatar (es. "avatar1.png").
     * @return L'{@link java.awt.Image} dell'avatar, o {@code null} se non trovato o in caso di errore.
     */
    public Image getImmagineAvatar(String nomeFileAvatar) {
        if (nomeFileAvatar == null || nomeFileAvatar.isEmpty()) return null;
        try {
            // Nota: il percorso dell'avatar salvato nel profilo potrebbe essere assoluto o relativo.
            // Qui si assume che sia solo il nome del file da cercare nella cartella avatars.
            String fullPath = PATH_AVATARS + new File(nomeFileAvatar).getName();
            File imgFile = new File(fullPath);
            if (!imgFile.exists()) {
                 System.err.println("Immagine avatar non trovata o non caricabile: " + fullPath);
                 return null;
            }
            Image img = ImageIO.read(imgFile);
            if (img == null) {
                 System.err.println("Immagine avatar non caricabile: " + fullPath);
            }
            return img;
        } catch (IOException e) {
            System.err.println("Errore I/O caricamento immagine avatar: " + nomeFileAvatar + " - " + e.getMessage());
            return null;
        }
    }

    /** @return L'immagine di sfondo del tavolo, come {@link java.awt.image.BufferedImage}. */
    public Image getImmagineSfondoTavolo() {
        return immagineSfondoTavolo;
    }

    /** @return L'immagine del dorso delle carte, come {@link java.awt.image.BufferedImage}. */
    public Image getImmagineRetroCarta() {
        return immagineRetroCarta;
    }
    
    /**
     * Restituisce l'immagine del logo del gioco.
     *
     * @param filename Il nome del file del logo (attualmente non utilizzato, restituisce sempre il logo precaricato).
     * @return L'immagine del logo, come {@link java.awt.image.BufferedImage}.
     */
    public BufferedImage getImmagineLogo(String filename) {
        return gameLogo;
    }
}