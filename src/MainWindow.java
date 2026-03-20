import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * MainWindow.java
 * ──────────────────────────────────────────────
 * Builds the full JFrame window.
 * Assembles all panels together:
 *   Header  →  title + note label + count + sound toggle
 *   Center  →  KeyboardPanel + recent keys bar
 *   Footer  →  status bar + file path
 *
 * Also wires up the KeyHandler to the frame.
 * ──────────────────────────────────────────────
 */
public class MainWindow {

    private JFrame frame;

    // Labels we need to pass around
    private JLabel noteLabel;
    private JLabel countLabel;
    private JLabel statusLabel;
    private JLabel soundToggleLabel;
    private JPanel recentPanel;

    // Sound state — array so lambda can modify it
    private final boolean[] soundEnabled = {true};

    public MainWindow() {
        buildWindow();
    }

    /** Show the window */
    public void show() {
        frame.setVisible(true);
        frame.requestFocusInWindow();
    }

    // ── BUILD ────────────────────────────────────────────────────────────────

    private void buildWindow() {
        frame = new JFrame(Config.WINDOW_TITLE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setBackground(Config.BG_DARK);

        // Root panel
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(Config.BG_DARK);

        // Build keyboard panel first (so we can get keyMap)
        KeyboardPanel keyboardPanel = new KeyboardPanel();

        // Build UI updater
        noteLabel   = makeLabel("— waiting —",       Config.GOLD,         14, Font.BOLD);
        countLabel  = makeLabel("♪ 0 played",         Config.ACCENT,       12, Font.BOLD);
        statusLabel = makeLabel("🟢  Ready — press any mapped key", Config.TEXT_MUTED, 12, Font.PLAIN);
        soundToggleLabel = makeLabel("🔊 Sound ON",   Config.GREEN,        12, Font.BOLD);

        recentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        recentPanel.setOpaque(false);

        UIUpdater updater = new UIUpdater(noteLabel, countLabel, statusLabel, recentPanel);
        AudioPlayer.setStatusLabel(statusLabel);

        // Wire key handler
        KeyHandler keyHandler = new KeyHandler(keyboardPanel.getKeyMap(), updater, soundEnabled);
        frame.addKeyListener(keyHandler);
        frame.setFocusable(true);

        // Assemble
        root.add(buildHeader(),                 BorderLayout.NORTH);
        root.add(buildCenter(keyboardPanel),    BorderLayout.CENTER);
        root.add(buildFooter(),                 BorderLayout.SOUTH);

        frame.setContentPane(root);
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    // ── HEADER ──────────────────────────────────────────────────────────────

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Config.BG_PANEL);
        header.setBorder(new EmptyBorder(18, 28, 14, 28));

        // Left: app title
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        left.setOpaque(false);

        JLabel icon = new JLabel("🎹");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));

        JPanel textStack = new JPanel(new GridLayout(2, 1, 0, 0));
        textStack.setOpaque(false);

        JLabel title = new JLabel("  Keyboard Piano");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Config.TEXT_PRIMARY);

        JLabel sub = new JLabel("  Press any key to play a sound");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(Config.TEXT_MUTED);

        textStack.add(title);
        textStack.add(sub);
        left.add(icon);
        left.add(textStack);

        // Right: chips row
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        right.setOpaque(false);

        // Style note label as chip
        noteLabel.setBorder(new EmptyBorder(5, 14, 5, 14));
        noteLabel.setPreferredSize(new Dimension(160, 28));
        noteLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Sound toggle click
        soundToggleLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        soundToggleLabel.setBorder(new EmptyBorder(5, 14, 5, 14));
        soundToggleLabel.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { toggleSound(); }
        });

        countLabel.setBorder(new EmptyBorder(5, 14, 5, 14));

        right.add(noteLabel);
        right.add(countLabel);
        right.add(soundToggleLabel);

        header.add(left,  BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);

        // Bottom divider line
        JPanel divider = new JPanel();
        divider.setPreferredSize(new Dimension(1, 1));
        divider.setBackground(new Color(40, 50, 80));
        header.add(divider, BorderLayout.SOUTH);

        return header;
    }

    // ── CENTER ──────────────────────────────────────────────────────────────

    private JPanel buildCenter(KeyboardPanel keyboardPanel) {
        JPanel center = new JPanel(new BorderLayout(0, 0));
        center.setBackground(Config.BG_DARK);

        center.add(keyboardPanel, BorderLayout.CENTER);
        center.add(buildRecentBar(), BorderLayout.SOUTH);

        return center;
    }

    private JPanel buildRecentBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bar.setBackground(Config.BG_DARK);
        bar.setBorder(new EmptyBorder(12, 20, 8, 20));

        JLabel lbl = new JLabel("Recently played: ");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(Config.TEXT_MUTED);

        bar.add(lbl);
        bar.add(recentPanel);
        return bar;
    }

    // ── FOOTER ──────────────────────────────────────────────────────────────

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Config.BG_PANEL);
        footer.setBorder(new EmptyBorder(10, 28, 12, 28));

        JLabel path = new JLabel("📁 " + Config.BASE_PATH);
        path.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        path.setForeground(new Color(60, 80, 110));

        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(path,        BorderLayout.EAST);
        return footer;
    }

    // ── HELPERS ─────────────────────────────────────────────────────────────

    private JLabel makeLabel(String text, Color color, int size, int style) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", style, size));
        l.setForeground(color);
        return l;
    }

    private void toggleSound() {
        soundEnabled[0] = !soundEnabled[0];
        if (soundEnabled[0]) {
            soundToggleLabel.setText("🔊 Sound ON");
            soundToggleLabel.setForeground(Config.GREEN);
        } else {
            soundToggleLabel.setText("🔇 Sound OFF");
            soundToggleLabel.setForeground(Config.RED);
        }
        soundToggleLabel.repaint();
    }
}
