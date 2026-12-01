package entity.firing;

import entity.movement.HoverMovement;

/** Fires the shots a hovering enemy schedules, on top of another firing. */
public final class HoverFiring implements EnemyFiring {

    private final HoverMovement hover;
    private final EnemyFiring otherFiring;

    /**
     * @param hover       Movement of the same enemy, which schedules the shots.
     * @param otherFiring Firing the enemy also uses.
     */
    public HoverFiring(final HoverMovement hover,
                       final EnemyFiring otherFiring) {
        this.hover = hover;
        this.otherFiring = otherFiring;
    }

    @Override
    public boolean shouldFire() {
        return this.hover.isShotFrame() || this.otherFiring.shouldFire();
    }
}
