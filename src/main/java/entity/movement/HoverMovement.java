package entity.movement;

/**
 * Falls a set distance, stops and slides towards the player for a while,
 * then keeps falling. Counts frames instead of time, so pausing the game also
 * pauses the hover. Also tells on which hover frames the enemy should fire.
 */
public final class HoverMovement implements EnemyMovement {

    /** Distance, in pixels, fallen before the enemy stops. */
    static final int HOVER_DISTANCE = 120;
    /** Frames the enemy stays still (2 seconds at 60 fps). */
    static final int HOVER_FRAMES = 120;
    /** Frames between two shots while hovering. */
    static final int FIRE_INTERVAL = 40;
    private static final double FALL_SPEED_SCALE = 0.8;

    private final double fallSpeed;
    private final FallStep fallStep = new FallStep();
    private int fallen;
    private int hoverFrame;
    private boolean hovering;
    private boolean shotFrame;

    public HoverMovement(final int fallSpeed) {
        this.fallSpeed = fallSpeed * FALL_SPEED_SCALE;
    }

    @Override
    public Step next(final int targetOffsetX) {
        this.hovering = this.fallen >= HOVER_DISTANCE
                && this.hoverFrame < HOVER_FRAMES;
        if (this.hovering) {
            this.hoverFrame++;
            this.shotFrame = this.hoverFrame % FIRE_INTERVAL == 0;
            return new Step(Integer.signum(targetOffsetX), 0);
        }
        this.shotFrame = false;
        int dy = this.fallStep.next(this.fallSpeed);
        this.fallen += dy;
        return new Step(0, dy);
    }

    /**
     * Whether the enemy was stopped on the frame just moved.
     *
     * @return True while hovering.
     */
    public boolean isHovering() {
        return this.hovering;
    }

    /**
     * Whether the frame just moved is one of the scheduled hover shots.
     *
     * @return True on a shot frame.
     */
    public boolean isShotFrame() {
        return this.shotFrame;
    }
}
