package entity;

import engine.DrawManager.SpriteType;
import entity.firing.EnemyFiring;
import entity.movement.EnemyMovement;
import entity.movement.ZigzagMovement;

/**
 * Enemy ship of the infinite mode. It moves and fires the way it is given;
 * {@link EndlessEnemyFactory} picks both for each enemy type.
 */
public class ZigzagEnemyShip extends EnemyShip {

    private final EnemyMovement movement;
    private final EnemyFiring firing;

    /**
     * Constructor, establishes the ship's properties.
     *
     * @param positionX
     *            Initial position of the ship in the X axis.
     * @param positionY
     *            Initial position of the ship in the Y axis.
     * @param spriteType
     *            Sprite type of the ship.
     * @param movement
     *            How the ship moves each frame.
     * @param firing
     *            On which frames the ship fires.
     */
    ZigzagEnemyShip(final int positionX, final int positionY,
            final SpriteType spriteType, final EnemyMovement movement,
            final EnemyFiring firing) {
        super(positionX, positionY, spriteType);

        this.movement = movement;
        this.firing = firing;
    }

    /**
     * Advances the ship one frame along its movement.
     *
     * @param targetX
     *            Center X of the player's ship, which some movements follow.
     */
    public final void moveOneFrame(final int targetX) {
        int centerX = this.positionX + this.width / 2;
        EnemyMovement.Step step = this.movement.next(targetX - centerX);
        move(step.dx(), step.dy());
    }

    /**
     * Whether the ship fires on the frame just moved.
     *
     * @return True if the ship should fire now.
     */
    public final boolean shouldFire() {
        return this.firing.shouldFire();
    }

    /** @return How the ship moves; used by tests. */
    EnemyMovement getMovement() {
        return this.movement;
    }

    /** @return How the ship fires; used by tests. */
    EnemyFiring getFiring() {
        return this.firing;
    }

    /**
     * Getter for the amplitude of the zigzag.
     *
     * @return Sideways distance the ship covers from its center.
     */
    public static int getZigzagAmplitude() {
        return ZigzagMovement.AMPLITUDE;
    }
}
