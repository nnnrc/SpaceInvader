package screen;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import engine.GameSettings;
import engine.GameState;

/** Checks for wave list validation. */
public final class GameScreenWavesTest {
    @Test
    void waveListPreservesOrderAndRejectsInvalidInputs() {
        final GameState state = new GameState(1, 0, 3, 0, 0);
        final GameSettings first = new GameSettings(1, 1, 60, 2000);
        final GameSettings second = new GameSettings(2, 1, 60, 2000);

        List<GameSettings> input = new ArrayList<GameSettings>(
                Arrays.asList(first, second));
        new GameScreen(state, input, false, 448, 520, 60);
        new GameScreen(state, first, false, 448, 520, 60);

        List<GameSettings> copy = GameScreen.copyWaves(input);
        input.clear();
        assertTrue(copy.size() == 2 && copy.get(0) == first && copy.get(1) == second,
                "Wave order or input isolation was not preserved");

        expectInvalid(new Runnable() {
            public void run() {
                new GameScreen(state, (List<GameSettings>) null, false,
                        448, 520, 60);
            }
        });
        expectInvalid(new Runnable() {
            public void run() {
                new GameScreen(state, new ArrayList<GameSettings>(), false,
                        448, 520, 60);
            }
        });
        expectInvalid(new Runnable() {
            public void run() {
                new GameScreen(state, Arrays.asList(first, null), false,
                        448, 520, 60);
            }
        });
        expectInvalid(new Runnable() {
            public void run() {
                new GameScreen(state, (GameSettings) null, false,
                        448, 520, 60);
            }
        });
    }

    private static void expectInvalid(final Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Invalid wave list was accepted");
    }

}
