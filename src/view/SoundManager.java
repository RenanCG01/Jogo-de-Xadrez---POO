package view;

import javax.sound.sampled.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private static boolean muted = false;
    private static Clip menuMusicClip = null;
    private static final Map<String, String> sounds = new HashMap<>();

    static {
        sounds.put("move", "sounds/move.wav");
        sounds.put("capture", "sounds/capture.wav");
        sounds.put("check", "sounds/check.wav");
        sounds.put("checkmate", "sounds/checkmate.wav");
        sounds.put("select", "sounds/select.wav");
        sounds.put("menu", "sounds/menu_music.wav");
    }

    public static void play(String key) {
        if (muted) return;
        String path = sounds.get(key);
        if (path == null) return;
        try {
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(new File(path));
            Clip clip = AudioSystem.getClip();
            clip.open(audioIn);
            clip.start();
        } catch (Exception ignored) {}
    }

    public static void playMenuMusic() {
        if (muted) return;
        try {
            if (menuMusicClip != null && menuMusicClip.isRunning()) return;
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(new File(sounds.get("menu")));
            menuMusicClip = AudioSystem.getClip();
            menuMusicClip.open(audioIn);
            menuMusicClip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception ignored) {}
    }

    public static void stopMenuMusic() {
        if (menuMusicClip != null) {
            menuMusicClip.stop();
            menuMusicClip.close();
            menuMusicClip = null;
        }
    }

    public static void setMuted(boolean m) {
        muted = m;
        if (muted) {
            stopMenuMusic();
        }
        // Não toca a música do menu ao desmutar
    }

    public static boolean isMuted() {
        return muted;
    }

    public static void playSound(String soundFile) {
        try {
            java.net.URL soundURL = SoundManager.class.getResource("/" + soundFile);
            if (soundURL != null) {
                AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundURL);
                Clip clip = AudioSystem.getClip();
                clip.open(audioIn);
                clip.start();
            } else {
                System.err.println("Som não encontrado: " + soundFile);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}