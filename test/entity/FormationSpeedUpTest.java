package entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;

import org.junit.jupiter.api.Test;

import engine.GameSettings;
import screen.Screen;

/**
 * Checks how the formation speeds up as enemies are defeated (SCRUM-15).
 *
 * The speed-up used to be inversely proportional to the square of the share
 * of enemies left, so after about half of a stage every kill made the rest
 * noticeably faster, up to seven times the starting pace. It now grows
 * evenly with each kill up to {@link EnemyShipFormation#MAX_SPEED_UP}, and a
 * full formation keeps the starting step it always had for its stage.
 */
class FormationSpeedUpTest {

    /** Base speed of every Campaign stage, from CampaignStageData. */
    private static final int[] STAGE_BASE_SPEEDS = { 60, 50, 40, 30, 20, 10, 2 };
    /** Starting step of each stage before this change (2 * 70 / (base + 10)). */
    private static final int[] STAGE_STARTING_STEPS = { 2, 2, 2, 3, 4, 7, 11 };
    /** Base step of the classic and wave patterns. */
    private static final int BASE_STEP = 2;

    @Test
    void fullFormationKeepsItsStartingStepOnEveryStage() throws Exception {
        for (int stage = 0; stage < STAGE_BASE_SPEEDS.length; stage++) {
            EnemyShipFormation formation = formation(STAGE_BASE_SPEEDS[stage]);
            formation.update();

            assertEquals(STAGE_STARTING_STEPS[stage],
                    scaledStep(formation, BASE_STEP),
                    "stage " + (stage + 1));
        }
    }

    @Test
    void speedUpGrowsByTheSameAmountWithEachKill() throws Exception {
        EnemyShipFormation formation = formation(60);
        int total = formation.getTotalCount();
        double perKill = (EnemyShipFormation.MAX_SPEED_UP - 1.0) / total;

        formation.update();
        double previous = speedUp(formation);
        assertEquals(1.0, previous, 1e-9);

        for (int killed = 1; killed < total; killed++) {
            formation.destroy(firstAlive(formation));
            formation.update();
            double current = speedUp(formation);

            assertEquals(perKill, current - previous, 1e-9,
                    "kill " + killed + " of " + total);
            previous = current;
        }
        assertTrue(previous <= EnemyShipFormation.MAX_SPEED_UP);
    }

    @Test
    void halfAFormationIsHalfwayToTheMaximumSpeedUp() throws Exception {
        EnemyShipFormation formation = formation(60);
        int total = formation.getTotalCount();
        for (int killed = 0; killed < total / 2; killed++)
            formation.destroy(firstAlive(formation));
        formation.update();

        assertEquals(1.0 + (EnemyShipFormation.MAX_SPEED_UP - 1.0) / 2,
                speedUp(formation), 1e-9);
    }

    /**
     * Positions are whole pixels, so the fraction of a pixel left over is
     * carried into the next step instead of being dropped.
     */
    @Test
    void stepsAverageTheExactFractionalPace() throws Exception {
        EnemyShipFormation formation = formation(60);
        setSpeedUp(formation, 1.3);

        int steps = 1000;
        int travelled = 0;
        for (int i = 0; i < steps; i++)
            travelled += scaledStep(formation, BASE_STEP);

        assertEquals(BASE_STEP * 1.3, (double) travelled / steps, 0.01);
    }

    @Test
    void stepNeverStopsAndNeverJumpsPastTheCap() throws Exception {
        EnemyShipFormation formation = formation(2);
        setSpeedUp(formation, EnemyShipFormation.MAX_SPEED_UP);
        for (int i = 0; i < 100; i++) {
            int step = scaledStep(formation, BASE_STEP);
            assertTrue(step >= 1 && step <= 16, "step " + step);
        }
    }

    private static EnemyShipFormation formation(final int baseSpeed) {
        EnemyShipFormation formation = new EnemyShipFormation(
                new GameSettings(5, 4, baseSpeed, 2000));
        formation.attach(new Screen(448, 520, 60));
        return formation;
    }

    private static EnemyShip firstAlive(final EnemyShipFormation formation) {
        for (Iterator<EnemyShip> it = formation.iterator(); it.hasNext();) {
            EnemyShip ship = it.next();
            if (!ship.isDestroyed())
                return ship;
        }
        throw new AssertionError("no enemy left");
    }

    private static int scaledStep(final EnemyShipFormation formation,
            final int baseStep) throws Exception {
        Method method = EnemyShipFormation.class
                .getDeclaredMethod("scaledStep", int.class);
        method.setAccessible(true);
        return (int) method.invoke(formation, baseStep);
    }

    private static double speedUp(final EnemyShipFormation formation)
            throws Exception {
        return (double) speedUpField().get(formation);
    }

    private static void setSpeedUp(final EnemyShipFormation formation,
            final double value) throws Exception {
        speedUpField().set(formation, value);
    }

    private static Field speedUpField() throws Exception {
        Field field = EnemyShipFormation.class.getDeclaredField("speedUp");
        field.setAccessible(true);
        return field;
    }
}
