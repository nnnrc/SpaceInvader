package entity.firing;

import entity.movement.HoverMovement;

/**
 * While the enemy hovers, fires only the shots it schedules, so one hover is
 * always the same number of shots. Otherwise uses another firing.
 */
public final class HoverFiring implements EnemyFiring {

    private final HoverMovement hover;
    private final EnemyFiring otherFiring;

    /**
     * @param hover       Movement of the same enemy, which schedules the shots.
     * @param otherFiring Firing used while the enemy is not hovering.
     */
    public HoverFiring(final HoverMovement hover,
                       final EnemyFiring otherFiring) {
        this.hover = hover;
        this.otherFiring = otherFiring;
    }

    @Override
    public boolean shouldFire() {
        if (this.hover.isHovering()) {
            return this.hover.isShotFrame();
        }
        return this.otherFiring.shouldFire();
    }
}
