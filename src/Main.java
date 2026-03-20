import javax.swing.*;

/**
 * Main.java
 * ──────────────────────────────────────────────
 * Entry point of the Keyboard Piano application.
 * This is the ONLY file with a main() method.
 *
 * Run this to start the app:
 *   javac *.java
 *   java Main
 * ──────────────────────────────────────────────
 */
public class Main {

    public static void main(String[] args) {

        // Use system look and feel for better native rendering
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // Always create Swing UI on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.show();
        });
    }
}
