package entity.movement;

/**
 * How an Endless Mode enemy moves each frame. Each implementation decides its
 * own path; the code that creates the enemy picks which one it uses.
 */
public interface EnemyMovement {

    /** Distance an enemy moves in one frame, in pixels. */
    record Step(int dx, int dy) {
    }

    /**
     * Returns how far the enemy moves this frame.
     *
     * @param targetOffsetX Player's center X minus the enemy's center X.
     * @return Distance to move this frame.
     */
    Step next(int targetOffsetX);
}
