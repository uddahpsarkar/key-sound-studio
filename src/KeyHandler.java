import java.awt.event.*;
import java.util.Map;
import javax.swing.*;

/**
 * KeyHandler.java
 * ──────────────────────────────────────────────
 * Listens for keyboard key presses and releases.
 * When a key is pressed:
 *   1. Finds the matching KeyButton and animates it
 *   2. Plays the sound via AudioPlayer
 *   3. Updates the UI labels (note, count, status)
 *   4. Updates the recent keys bar
 * ──────────────────────────────────────────────
 */
public class KeyHandler extends KeyAdapter {

    // References to UI components we need to update
    private final Map<String, KeyButton> keyMap;
    private final UIUpdater uiUpdater;
    private final boolean[] soundEnabled; // array so lambda can modify it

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

        // Animate the key button
        KeyButton btn = keyMap.get(key);
        if (btn != null) btn.setPressed(true);

        // Play sound in background thread
        if (soundEnabled[0]) {
            AudioPlayer.play(key);
        }

        // Update all UI
        uiUpdater.onKeyPressed(key);

        // Reset note label after delay
        Timer resetTimer = new Timer(Config.NOTE_RESET_MS, ev -> uiUpdater.onKeyReset());
        resetTimer.setRepeats(false);
        resetTimer.start();
    }

    @Override
    public void keyReleased(KeyEvent e) {
        String key = resolveKey(e.getKeyChar());
        if (key == null) return;

        // Release the key button animation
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
