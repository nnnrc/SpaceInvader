package screen;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Canvas;
import java.awt.event.KeyEvent;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import audio.AudioManager;
import engine.Core;

/**
 * Checks that the settings menu goes back only on a new Esc press, so an Esc
 * held while leaving Audio or Controls does not also close the settings.
 */
class SettingsScreenTest {

    /** Component used as the source of the simulated key events. */
    private static final Canvas KEY_SOURCE = new Canvas();

    /** Mute state before the test, restored afterwards. */
    private boolean oldMute;

    @BeforeEach
    void muteAudio() {
        this.oldMute = AudioManager.isMuted();
        AudioManager.setMuted(true);
    }

    @AfterEach
    void releaseKeysAndRestoreAudio() {
        key(KeyEvent.VK_ESCAPE, false);
        AudioManager.setMuted(this.oldMute);
    }

    /**
     * Creates a running settings menu, as opened from the pause menu, that
     * accepts input at once.
     *
     * @return The settings menu.
     */
    private static SettingsScreen settings() {
        SettingsScreen screen = new SettingsScreen(448, 520, 60, true);
        screen.initialize();
        screen.inputDelay = Core.getCooldown(0);
        screen.isRunning = true;
        return screen;
    }

    /**
     * Sends a key event to the game input.
     *
     * @param code
     *            Key code.
     * @param pressed
     *            Whether the key is pressed or released.
     */
    private static void key(final int code, final boolean pressed) {
        KeyEvent event = new KeyEvent(KEY_SOURCE,
                        pressed ? KeyEvent.KEY_PRESSED : KeyEvent.KEY_RELEASED,
                        System.currentTimeMillis(), 0, code, KeyEvent.CHAR_UNDEFINED);
        if (pressed)
            Core.getInputManager().keyPressed(event);
        else
            Core.getInputManager().keyReleased(event);
    }

    @Test
    void escHeldWhenTheMenuOpensDoesNotCloseIt() {
        key(KeyEvent.VK_ESCAPE, true);
        SettingsScreen screen = settings();
        screen.update();
        screen.update();
        assertTrue(screen.isRunning);

        key(KeyEvent.VK_ESCAPE, false);
        screen.update();
        assertTrue(screen.isRunning);
    }

    @Test
    void newEscPressClosesTheMenu() {
        SettingsScreen screen = settings();
        screen.update();
        key(KeyEvent.VK_ESCAPE, true);
        screen.update();
        assertFalse(screen.isRunning);
        assertEquals(1, screen.returnCode);
    }

    @Test
    void escPressedAgainAfterBeingHeldClosesTheMenu() {
        key(KeyEvent.VK_ESCAPE, true);
        SettingsScreen screen = settings();
        screen.update();
        key(KeyEvent.VK_ESCAPE, false);
        screen.update();
        key(KeyEvent.VK_ESCAPE, true);
        screen.update();
        assertFalse(screen.isRunning);
        assertEquals(1, screen.returnCode);
    }
}
