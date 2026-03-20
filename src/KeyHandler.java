import java.awt.event.*;
import java.util.Map;
import javax.swing.*;

/**
 * KeyHandler.java
 * Listens for keyboard key presses and releases.
 */
public class KeyHandler extends KeyAdapter {

    private final Map<String, KeyButton> keyMap;
    private final UIUpdater uiUpdater;
    private final boolean[] soundEnabled;

    /**
     * @param keyMap      map of key string → KeyButton (from KeyboardPanel)
     * @param uiUpdater   handles updating all the UI labels
     * @param soundEnabled single-element boolean array; index 0 = sound on/off
     */
    public KeyHandler(Map<String, KeyButton> keyMap,
                      UIUpdater uiUpdater,
                      boolean[] soundEnabled) {
        this.keyMap      = keyMap;
        this.uiUpdater   = uiUpdater;
        this.soundEnabled = soundEnabled;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        String key = resolveKey(e.getKeyChar());
        if (key == null) return;

        KeyButton btn = keyMap.get(key);
        if (btn != null) btn.setPressed(true);

        if (soundEnabled[0]) {
            AudioPlayer.play(key);
        }

         uiUpdater.onKeyPressed(key);

        Timer resetTimer = new Timer(Config.NOTE_RESET_MS, ev -> uiUpdater.onKeyReset());
        resetTimer.setRepeats(false);
        resetTimer.start();
    }

    @Override
    public void keyReleased(KeyEvent e) {
        String key = resolveKey(e.getKeyChar());
        if (key == null) return;

        KeyButton btn = keyMap.get(key);
        if (btn != null) btn.setPressed(false);
    }

    /**
     * Converts a raw KeyEvent char into the key string
     * that matches our filename and keyMap.
     * Returns null if the key is not a supported key.
     *
     * Examples:
     *   'a' → "A"
     *   'A' → "A"
     *   '5' → "5"
     *   ',' → ","
     *   ESC → null  (not supported)
     */
    public static String resolveKey(char kc) {
        if (kc >= 'a' && kc <= 'z')      return String.valueOf(kc).toUpperCase();
        if (kc >= 'A' && kc <= 'Z')      return String.valueOf(kc);
        if (kc >= '0' && kc <= '9')      return String.valueOf(kc);

        switch (kc) {
            case '`':  return "`";
            case '-':  return "-";
            case '=':  return "=";
            case '[':  return "[";
            case ']':  return "]";
            case ';':  return ";";
            case '\'': return "'";
            case ',':  return ",";
            case '.':  return ".";
            default:   return null;
        }
    }
}

/**
 * When a key is pressed:
 *   1. Finds the matching KeyButton and animates it
 *   2. Plays the sound via AudioPlayer
 *   3. Updates the UI labels (note, count, status)
 *   4. Updates the recent keys bar
 */
