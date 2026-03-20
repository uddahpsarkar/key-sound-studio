import java.awt.Color;

/**
 * Config.java
 *
 * All constants, colors, and settings in one place.
 *
 */
public class Config {

    // AUDIO PATH
    public static final String BASE_PATH =
        "U:\\Pino_sound\\Keyboard-piano\\pino_Sound\\caps\\";

    // WINDOW SETTINGS
    public static final String WINDOW_TITLE = "🎹  Keyboard Piano";
    public static final int    MAX_RECENT_KEYS = 10;   // how many recent keys to show
    public static final int    GLOW_FADE_DELAY  = 16;  // ms per glow frame
    public static final float  GLOW_FADE_STEP   = 0.05f;
    public static final int    NOTE_RESET_MS    = 800; // ms before note label resets

    // All the COLORS
    public static final Color BG_DARK        = new Color(23, 47, 74);
    public static final Color BG_PANEL       = new Color(31, 67, 90);
    public static final Color BG_CARD        = new Color(48, 83, 189);
    public static final Color ACCENT         = new Color(99,  179, 237);
    public static final Color GOLD           = new Color(36, 164, 211);
    public static final Color TEXT_PRIMARY   = new Color(220, 230, 255);
    public static final Color TEXT_MUTED     = new Color(100, 120, 160);
    public static final Color GREEN          = new Color(19, 39, 62);
    public static final Color RED            = new Color(220, 80,  80);
    public static final Color KEY_BG         = new Color(32,  40,  62);
    public static final Color KEY_BG_DARK    = new Color(74, 135, 220);
    public static final Color KEY_PRESSED    = new Color(99,  179, 237);
    public static final Color KEY_BORDER     = new Color(50,  65,  100);
    public static final Color SHADOW_COLOR   = new Color(0,   0,   0,  60);
    public static final Color TOP_HIGHLIGHT  = new Color(80,  100, 150, 80);

    // KEY ROWS
    public static final String[] ROW_NUMBERS = {"1","2","3","4","5","6","7","8","9","0"};
    public static final String[] ROW_SYMBOLS = {"`","-","=","[","]",";","'",",","."};
    public static final String[] ROW_QWERTY  = {"Q","W","E","R","T","Y","U","I","O","P"};
    public static final String[] ROW_ASDF    = {"A","S","D","F","G","H","J","K","L"};
    public static final String[] ROW_ZXCV    = {"Z","X","C","V","B","N","M"};

    //  SIZE OF THE KEY
    public static final int KEY_WIDTH  = 52;
    public static final int KEY_HEIGHT = 52;
    public static final int KEY_ARC    = 10;
    public static final int KEY_GAP    = 3;
}
