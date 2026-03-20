import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * UIUpdater.java
 * ──────────────────────────────────────────────
 * Handles all live UI updates when a key is pressed:
 *   - Note label (top right — shows current key playing)
 *   - Count label (how many keys played)
 *   - Status bar (bottom — shows file info or errors)
 *   - Recent keys panel (last 10 keys played)
 * ──────────────────────────────────────────────
 */
public class UIUpdater {

    private final JLabel noteLabel;
    private final JLabel countLabel;
    private final JLabel statusLabel;
    private final JPanel recentPanel;

    private int playCount = 0;
    private final List<String> recentKeys = new ArrayList<>();

    /**
     * @param noteLabel    label that shows "▶ A playing"
     * @param countLabel   label that shows "♪ 5 played"
     * @param statusLabel  label at the bottom showing status
     * @param recentPanel  panel showing recent key chips
     */
    public UIUpdater(JLabel noteLabel, JLabel countLabel,
                     JLabel statusLabel, JPanel recentPanel) {
        this.noteLabel   = noteLabel;
        this.countLabel  = countLabel;
        this.statusLabel = statusLabel;
        this.recentPanel = recentPanel;
    }

    /**
     * Call this when a key is pressed.
     * Updates all labels and the recent keys panel.
     */
    public void onKeyPressed(String key) {
        SwingUtilities.invokeLater(() -> {
            playCount++;
            noteLabel.setText("▶  " + key + "  playing");
            countLabel.setText("♪ " + playCount + " played");
            statusLabel.setText("🎵  Playing: " + key + ".wav");
            updateRecentKeys(key);
        });
    }

    /**
     * Call this after the delay timer fires.
     * Resets note label and status back to idle.
     */
    public void onKeyReset() {
        SwingUtilities.invokeLater(() -> {
            noteLabel.setText("— waiting —");
            statusLabel.setText("🟢  Ready — press any mapped key to play a piano sound");
        });
    }

    /**
     * Updates the recent keys panel with the newest key at the front.
     * Keeps max Config.MAX_RECENT_KEYS items.
     */
    private void updateRecentKeys(String key) {
        recentKeys.add(0, key);
        if (recentKeys.size() > Config.MAX_RECENT_KEYS) {
            recentKeys.remove(recentKeys.size() - 1);
        }

        recentPanel.removeAll();

        for (int i = 0; i < recentKeys.size(); i++) {
            String k = recentKeys.get(i);
            boolean isNewest = (i == 0);

            JLabel chip = new JLabel(k);
            chip.setFont(new Font("Segoe UI", Font.BOLD, 12));
            chip.setForeground(isNewest ? Config.GOLD : Config.TEXT_MUTED);
            chip.setOpaque(true);
            chip.setBackground(isNewest
                ? new Color(246, 194, 62, 30)
                : new Color(30, 38, 60));
            chip.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    isNewest ? Config.GOLD : new Color(40, 52, 80), 1, true),
                new EmptyBorder(3, 10, 3, 10)
            ));
            recentPanel.add(chip);
        }

        recentPanel.revalidate();
        recentPanel.repaint();
    }

    /** Returns the status label so AudioPlayer can write errors to it */
    public JLabel getStatusLabel() {
        return statusLabel;
    }
}
