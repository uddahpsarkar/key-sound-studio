import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * KeyboardPanel.java
 * ──────────────────────────────────────────────
 * Builds and holds the grid of KeyButton objects.
 * One panel = the entire keyboard layout shown on screen.
 *
 * After building, call getKeyMap() to get the
 * map of key string → KeyButton for the KeyHandler.
 * ──────────────────────────────────────────────
 */
public class KeyboardPanel extends JPanel {

    // Maps key string (e.g. "A") → its KeyButton on screen
    private final Map<String, KeyButton> keyMap = new HashMap<>();

    public KeyboardPanel() {
        setBackground(Config.BG_DARK);
        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(20, 20, 10, 20));
        buildRows();
    }

    /**
     * Build all rows of keys using Config key arrays.
     * Each row has a label above it.
     */
    private void buildRows() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(Config.KEY_GAP, Config.KEY_GAP,
                                Config.KEY_GAP, Config.KEY_GAP);

        int row = 0;

        // Numbers row  →  1 2 3 4 5 6 7 8 9 0
        row = addRowWithLabel("Numbers", Config.ROW_NUMBERS, row, gbc);

        // Symbols row  →  ` - = [ ] ; ' , .
        row = addRowWithLabel("Symbols", Config.ROW_SYMBOLS, row, gbc);

        // Q – P row
        row = addRowWithLabel("Q  –  P", Config.ROW_QWERTY, row, gbc);

        // A – L row
        row = addRowWithLabel("A  –  L", Config.ROW_ASDF, row, gbc);

        // Z – M row
        addRowWithLabel("Z  –  M", Config.ROW_ZXCV, row, gbc);
    }

    /**
     * Adds a section label and then a row of key buttons.
     * Returns the next available row index.
     */
    private int addRowWithLabel(String labelText, String[] keys,
                                 int startRow, GridBagConstraints gbc) {
        // Section label
        gbc.gridx = 0;
        gbc.gridy = startRow;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.insets = new Insets(8, 0, 2, 0);
        add(makeSectionLabel(labelText), gbc);

        // Key buttons
        gbc.gridwidth = 1;
        gbc.insets = new Insets(Config.KEY_GAP, Config.KEY_GAP,
                                Config.KEY_GAP, Config.KEY_GAP);
        int keyRow = startRow + 1;
        for (int i = 0; i < keys.length; i++) {
            gbc.gridx = i;
            gbc.gridy = keyRow;
            KeyButton btn = new KeyButton(keys[i]);
            add(btn, gbc);

            // Register both lowercase and uppercase so both resolve to same button
            keyMap.put(keys[i].toLowerCase(), btn);
            keyMap.put(keys[i].toUpperCase(), btn);
        }

        return keyRow + 1; // next available row
    }

    /** Small grey label above each row */
    private JLabel makeSectionLabel(String text) {
        JLabel l = new JLabel("  " + text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 10));
        l.setForeground(Config.TEXT_MUTED);
        return l;
    }

    /**
     * Returns the key map so KeyHandler can look up
     * buttons by key string and animate them.
     */
    public Map<String, KeyButton> getKeyMap() {
        return keyMap;
    }
}
