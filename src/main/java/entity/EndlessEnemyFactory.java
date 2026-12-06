package entity;

import engine.DrawManager.SpriteType;
import entity.firing.EnemyFiring;
import entity.firing.HoverFiring;
import entity.firing.RandomFiring;
import entity.movement.DiveMovement;
import entity.movement.HoverMovement;
import entity.movement.ZigzagMovement;

/**
 * Creates Endless Mode enemies and decides how each type moves and fires:
 * A zigzags, B aims and dives, C hovers and fires while stopped.
 */
public final class EndlessEnemyFactory {

    /** Chance per frame that an enemy fires a random shot. */
    static final double RANDOM_FIRE_CHANCE = 0.003;

    private EndlessEnemyFactory() {
    }

    /**
     * Creates one enemy.
     *
     * @param positionX
     *            Initial position of the ship in the X axis.
     * @param positionY
     *            Initial position of the ship in the Y axis.
     * @param spriteType
     *            Sprite type, which also decides how the ship moves and fires.
     * @param fallSpeed
     *            Base downwards speed, in pixels per frame.
     * @return A new enemy.
     */
    public static ZigzagEnemyShip create(final int positionX,
            final int positionY, final SpriteType spriteType,
            final int fallSpeed) {
        EnemyFiring randomFiring = new RandomFiring(RANDOM_FIRE_CHANCE);
        switch (spriteType) {
            case EnemyShipB1 :
            case EnemyShipB2 :
                return new ZigzagEnemyShip(positionX, positionY, spriteType,
                        new DiveMovement(fallSpeed), randomFiring);
            case EnemyShipC1 :
            case EnemyShipC2 : {
                    HoverMovement hover = new HoverMovement(fallSpeed);
                    return new ZigzagEnemyShip(positionX, positionY, spriteType,
                            hover, new HoverFiring(hover, randomFiring));
                }
            default :
                return new ZigzagEnemyShip(positionX, positionY, spriteType,
                        new ZigzagMovement(fallSpeed), randomFiring);
        }
    }
}
