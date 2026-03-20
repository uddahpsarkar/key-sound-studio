import java.io.File;
import javax.sound.sampled.*;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 * AudioPlayer.java
 * ──────────────────────────────────────────────
 * Handles everything related to playing .wav sounds.
 * Just call AudioPlayer.play("A") to play A.wav
 * ──────────────────────────────────────────────
 */
public class AudioPlayer {

    // Reference to status bar so we can show errors there
    private static JLabel statusLabel;

    /**
     * Set the status label so AudioPlayer can update it
     * with error messages when a file is missing or broken.
     */
    public static void setStatusLabel(JLabel label) {
        statusLabel = label;
    }

    /**
     * Play the .wav file for the given key.
     * Runs in a new Thread so the GUI never freezes.
     * Example: AudioPlayer.play("A") → plays A.wav
     */
    public static void play(String key) {
        String filePath = Config.BASE_PATH + key + ".wav";
        new Thread(() -> playFile(filePath)).start();
    }

    /**
     * Internal method — opens and plays the audio file.
     * Converts PCM_FLOAT to PCM_SIGNED if needed
     * (some .wav files are float format — this handles that).
     */
    private static void playFile(String filePath) {
        try {
            File soundFile = new File(filePath);

            // Check file exists
            if (!soundFile.exists()) {
                setStatus("⚠  File not found: " + soundFile.getName());
                return;
            }

            // Open audio stream
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            AudioFormat baseFormat = audioStream.getFormat();

            // Convert to PCM_SIGNED 16-bit if needed
            AudioFormat targetFormat = new AudioFormat(
                AudioFormat.Encoding.PCM_SIGNED,
                baseFormat.getSampleRate(),
                16,                              // 16-bit
                baseFormat.getChannels(),
                baseFormat.getChannels() * 2,    // frame size
                baseFormat.getSampleRate(),
                false                            // little-endian
            );

            AudioInputStream convertedStream =
                AudioSystem.getAudioInputStream(targetFormat, audioStream);

            // Open clip and play
            Clip clip = AudioSystem.getClip();
            clip.open(convertedStream);
            clip.start();

            // Close resources cleanly after sound finishes
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                    try {
                        convertedStream.close();
                        audioStream.close();
                    } catch (Exception ex) {
                        System.out.println("Stream close error: " + ex.getMessage());
                    }
                }
            });

        } catch (UnsupportedAudioFileException e) {
            setStatus("⚠  Unsupported audio format: " + e.getMessage());
        } catch (Exception e) {
            setStatus("⚠  Audio error: " + e.getMessage());
        }
    }

    // Helper — safely update status label from any thread
    private static void setStatus(String msg) {
        if (statusLabel != null) {
            SwingUtilities.invokeLater(() -> statusLabel.setText(msg));
        }
        System.out.println(msg);
    }
}
