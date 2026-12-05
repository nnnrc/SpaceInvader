package screen;

import java.awt.event.KeyEvent;

import audio.AudioManager;
import engine.Cooldown;
import engine.Core;

/**
 * Campaign menu: start from Stage 1, or continue from the highest reached
 * stage when there is one.
 */
public class CampaignModeScreen extends Screen {

    static final int NEW_GAME = 0;
    static final int CONTINUE = 1;
    static final int BACK = 2;
    private static final int OPTION_COUNT = 3;
    private static final int SELECTION_TIME = 200;

    /** Core screen code of the campaign run. */
    private static final int CAMPAIGN_CODE = 2;
    /** Core screen code of the game mode menu. */
    private static final int GAME_MODE_CODE = 14;

    /** Stage Continue starts from, or 0 when Continue is disabled. */
    private final int continueStage;
    private final Cooldown selectionCooldown;
    private int selected;
    private int startStage = 1;

    public CampaignModeScreen(final int width, final int height, final int fps,
                              final int continueStage) {
        super(width, height, fps);
        this.continueStage = continueStage;
        this.selected = initialSelection(continueStage > 0);
        this.returnCode = GAME_MODE_CODE;
        this.selectionCooldown = Core.getCooldown(SELECTION_TIME);
        this.selectionCooldown.reset();
    }

    public final int run() {
        super.run();
        return this.returnCode;
    }

    protected final void update() {
        super.update();
        draw();
        if (!this.selectionCooldown.checkFinished()
                || !this.inputDelay.checkFinished())
            return;

        if (inputManager.isKeyDown(KeyEvent.VK_UP)
                || inputManager.isKeyDown(KeyEvent.VK_W))
            moveSelection(-1);
        else if (inputManager.isKeyDown(KeyEvent.VK_DOWN)
                || inputManager.isKeyDown(KeyEvent.VK_S))
            moveSelection(1);
        else if (inputManager.isKeyDown(KeyEvent.VK_SPACE))
            choose();
        else if (inputManager.isKeyDown(KeyEvent.VK_ESCAPE))
            close(GAME_MODE_CODE, "audio/sfx/menu_back.wav");
    }

    /** Stage the campaign starts from; read by Core after the screen closes. */
    public final int getStartStage() {
        return this.startStage;
    }

    /** Starts on Continue when it is available, since that is the usual choice. */
    static int initialSelection(final boolean continueEnabled) {
        return continueEnabled ? CONTINUE : NEW_GAME;
    }

    /** Moves one step, wrapping around and skipping Continue when it is disabled. */
    static int move(final int selected, final int step,
                    final boolean continueEnabled) {
        int next = Math.floorMod(selected + step, OPTION_COUNT);
        if (next == CONTINUE && !continueEnabled)
            next = Math.floorMod(next + step, OPTION_COUNT);
        return next;
    }

    private void moveSelection(final int step) {
        this.selected = move(this.selected, step, this.continueStage > 0);
        this.selectionCooldown.reset();
        AudioManager.playSFX("audio/sfx/menu_move.wav");
    }

    private void choose() {
        if (this.selected == BACK) {
            close(GAME_MODE_CODE, "audio/sfx/menu_back.wav");
            return;
        }
        // A disabled Continue can never be selected, see move().
        this.startStage = this.selected == CONTINUE ? this.continueStage : 1;
        close(CAMPAIGN_CODE, "audio/sfx/menu_select.wav");
    }

    private void close(final int code, final String sound) {
        this.returnCode = code;
        this.isRunning = false;
        AudioManager.playSFX(sound);
    }

    private void draw() {
        drawManager.initDrawing(this);
        drawManager.drawCampaignModeMenu(this, this.selected, this.continueStage);
        drawManager.completeDrawing(this);
    }
}
