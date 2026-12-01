package entity.firing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import entity.movement.HoverMovement;
import org.junit.jupiter.api.Test;

class HoverFiringTest {

    /** Frames to run: enough to fall, hover and fall again. */
    private static final int FRAMES = 400;

    @Test
    void firesThreeScheduledShotsDuringOneHover() {
        HoverMovement hover = new HoverMovement(3);
        HoverFiring firing = new HoverFiring(hover, () -> false);

        int hoverShots = 0;
        for (int frame = 0; frame < FRAMES; frame++) {
            hover.next(0);
            if (firing.shouldFire()) {
                hoverShots++;
            }
        }
        assertEquals(3, hoverShots);
    }

    @Test
    void otherFiringNeverAddsShotsWhileHovering() {
        HoverMovement hover = new HoverMovement(3);
        HoverFiring firing = new HoverFiring(hover, () -> true);

        int hoverShots = 0;
        int fallingShots = 0;
        int fallingFrames = 0;
        for (int frame = 0; frame < FRAMES; frame++) {
            hover.next(0);
            boolean fires = firing.shouldFire();
            if (hover.isHovering()) {
                if (fires) {
                    hoverShots++;
                }
            } else {
                fallingFrames++;
                if (fires) {
                    fallingShots++;
                }
            }
        }
        assertEquals(3, hoverShots);
        assertEquals(fallingFrames, fallingShots);
    }
}
