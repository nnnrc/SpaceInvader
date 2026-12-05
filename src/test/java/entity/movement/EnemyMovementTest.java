package entity.movement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EnemyMovementTest {

    @Test
    void zigzagStaysWithinItsAmplitudeWhileFalling() {
        ZigzagMovement zigzag = new ZigzagMovement(1);
        int x = 0;
        int y = 0;
        for (int frame = 0; frame < 200; frame++) {
            EnemyMovement.Step step = zigzag.next(0);
            x += step.dx();
            y += step.dy();
            assertTrue(Math.abs(x) <= ZigzagMovement.AMPLITUDE);
        }
        assertTrue(y > 0);
    }

    @Test
    void diveFallsStraightAndFasterThanZigzag() {
        DiveMovement dive = new DiveMovement(2);
        ZigzagMovement zigzag = new ZigzagMovement(2);
        int diveY = 0;
        int zigzagY = 0;
        for (int frame = 0; frame < 60; frame++) {
            EnemyMovement.Step step = dive.next(0);
            assertEquals(0, step.dx());
            diveY += step.dy();
            zigzagY += zigzag.next(0).dy();
        }
        assertTrue(diveY > zigzagY);
    }

    @Test
    void hoverStopsFiresThenKeepsFalling() {
        HoverMovement hover = new HoverMovement(3);
        int fallen = 0;
        while (fallen < HoverMovement.HOVER_DISTANCE) {
            assertFalse(hover.isShotFrame());
            fallen += hover.next(0).dy();
            assertFalse(hover.isHovering());
        }

        int shots = 0;
        for (int frame = 0; frame < HoverMovement.HOVER_FRAMES; frame++) {
            assertEquals(new EnemyMovement.Step(0, 0), hover.next(0));
            assertTrue(hover.isHovering());
            if (hover.isShotFrame()) {
                shots++;
            }
        }
        assertEquals(HoverMovement.HOVER_FRAMES / HoverMovement.FIRE_INTERVAL, shots);

        assertTrue(hover.next(0).dy() > 0);
        assertFalse(hover.isHovering());
        assertFalse(hover.isShotFrame());
    }

    @Test
    void diveSteersTowardsThePlayerOnlyWhileHighUp() {
        DiveMovement dive = new DiveMovement(2);
        int fallen = 0;
        while (fallen < DiveMovement.AIM_DISTANCE) {
            EnemyMovement.Step step = dive.next(50);
            assertEquals(1, step.dx());
            fallen += step.dy();
        }
        assertEquals(0, dive.next(50).dx());
    }

    @Test
    void hoverSlidesTowardsThePlayerOnlyWhileStopped() {
        HoverMovement hover = new HoverMovement(3);
        int fallen = 0;
        while (fallen < HoverMovement.HOVER_DISTANCE) {
            EnemyMovement.Step step = hover.next(50);
            assertEquals(0, step.dx());
            fallen += step.dy();
        }
        assertEquals(new EnemyMovement.Step(1, 0), hover.next(50));
        assertEquals(new EnemyMovement.Step(-1, 0), hover.next(-50));
    }
}
