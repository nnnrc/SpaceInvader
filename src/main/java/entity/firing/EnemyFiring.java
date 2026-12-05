package entity.firing;

/** Decides on which frames an Endless Mode enemy fires. */
public interface EnemyFiring {

    /**
     * Whether the enemy fires this frame. Called once per frame, after the
     * enemy moved.
     *
     * @return True if the enemy should fire now.
     */
    boolean shouldFire();
}
