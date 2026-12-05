package entity.firing;

/** Fires with the same small chance on every frame. */
public final class RandomFiring implements EnemyFiring {

    private final double chancePerFrame;

    /**
     * @param chancePerFrame Chance, from 0 to 1, of firing on one frame.
     */
    public RandomFiring(final double chancePerFrame) {
        this.chancePerFrame = chancePerFrame;
    }

    @Override
    public boolean shouldFire() {
        return Math.random() < this.chancePerFrame;
    }
}
