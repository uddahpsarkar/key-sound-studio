import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * KeyButton.java
 * ──────────────────────────────────────────────
 * One single key button on the piano keyboard.
 * Draws itself with gradient, glow, and press animation.
 * Each key on screen is one KeyButton object.
 * ──────────────────────────────────────────────
 */
public class KeyButton extends JPanel {

    private final String label;   // text shown on the key e.g. "A"
    private boolean pressed = false;
    private float glowAlpha = 0f; // for the glow fade-out animation
    private Timer glowTimer;

    /**
     * Create a key with the given label.
     * e.g. new KeyButton("A")
     */
    public KeyButton(String label) {
        this.label = label;
        setPreferredSize(new Dimension(Config.KEY_WIDTH, Config.KEY_HEIGHT));
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Allow clicking with mouse too
        addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e)  { setPressed(true);  }
            @Override public void mouseReleased(MouseEvent e) { setPressed(false); }
        });
    }

    /**
     * Call this to press or release the key visually.
     * Called from KeyHandler when a keyboard key is pressed/released.
     */
    public void setPressed(boolean isPressed) {
        this.pressed = isPressed;

        if (isPressed) {
            // Start glow animation
            glowAlpha = 1f;
            if (glowTimer != null) glowTimer.stop();

            glowTimer = new Timer(Config.GLOW_FADE_DELAY, ev -> {
                glowAlpha -= Config.GLOW_FADE_STEP;
                if (glowAlpha <= 0f) {
                    glowAlpha = 0f;
                    ((Timer) ev.getSource()).stop();
                }
                repaint();
            });
            glowTimer.start();
        }

        repaint();
    }

    /** Returns which key label this button represents */
    public String getLabel() {
        return label;
    }

    // ── DRAWING ─────────────────────────────────────────────────────────────

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Smooth rendering
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w   = getWidth();
        int h   = getHeight();
        int arc = Config.KEY_ARC;

        drawGlow(g2, w, h, arc);
        drawShadow(g2, w, h, arc);
        drawBackground(g2, w, h, arc);
        drawBorder(g2, w, h, arc);
        drawTopHighlight(g2, w);
        drawLabel(g2, w, h);
        drawPressedDot(g2, w, h);

        g2.dispose();
    }

    private void drawGlow(Graphics2D g2, int w, int h, int arc) {
        if (glowAlpha > 0) {
            Color glow = new Color(
                Config.ACCENT.getRed(),
                Config.ACCENT.getGreen(),
                Config.ACCENT.getBlue(),
                (int)(glowAlpha * 80)
            );
            g2.setColor(glow);
            g2.fillRoundRect(-4, -4, w + 8, h + 8, arc + 4, arc + 4);
        }
    }

    private void drawShadow(Graphics2D g2, int w, int h, int arc) {
        g2.setColor(Config.SHADOW_COLOR);
        g2.fillRoundRect(2, 4, w - 2, h - 2, arc, arc);
    }

    private void drawBackground(Graphics2D g2, int w, int h, int arc) {
        if (pressed) {
            // Blue when pressed
            GradientPaint gp = new GradientPaint(
                0, 0, Config.KEY_PRESSED,
                0, h, Config.KEY_PRESSED.darker()
            );
            g2.setPaint(gp);
        } else {
            // Dark blue-grey normally
            GradientPaint gp = new GradientPaint(
                0, 0, Config.KEY_BG,
                0, h, Config.KEY_BG_DARK
            );
            g2.setPaint(gp);
        }
        g2.fillRoundRect(0, 0, w - 2, h - 2, arc, arc);
    }

    private void drawBorder(Graphics2D g2, int w, int h, int arc) {
        if (pressed) {
            g2.setColor(Config.ACCENT);
            g2.setStroke(new BasicStroke(1.5f));
        } else {
            g2.setColor(Config.KEY_BORDER);
            g2.setStroke(new BasicStroke(1f));
        }
        g2.drawRoundRect(0, 0, w - 3, h - 3, arc, arc);
    }

    private void drawTopHighlight(Graphics2D g2, int w) {
        // Subtle highlight line at top when not pressed
        if (!pressed) {
            g2.setColor(Config.TOP_HIGHLIGHT);
            g2.setStroke(new BasicStroke(1f));
            g2.drawLine(6, 1, w - 8, 1);
        }
    }

    private void drawLabel(Graphics2D g2, int w, int h) {
        g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        FontMetrics fm = g2.getFontMetrics();
        int tx = (w - 2 - fm.stringWidth(label)) / 2;
        int ty = (h - 2 - fm.getHeight()) / 2 + fm.getAscent();
        g2.setColor(pressed ? Color.WHITE : Config.TEXT_PRIMARY);
        g2.drawString(label, tx, ty + (pressed ? 1 : 0));
    }

    private void drawPressedDot(Graphics2D g2, int w, int h) {
        // Small white dot at bottom when pressed
        if (pressed) {
            g2.setColor(Color.WHITE);
            g2.fillOval(w / 2 - 3, h - 10, 6, 6);
        }
    }
}
