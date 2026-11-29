package entity;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.awt.Color;

/**
 * Checks for {@link FloatingText} movement, alpha fade-out, and
 * expiration lifecycle.
 */
public final class FloatingTextTest {

    private static boolean approxEqual(final double a, final double b,
                                       final double eps) {
        return Math.abs(a - b) <= eps;
    }

    @Test
    void checkDefaultConstructor() {
        FloatingText popup = new FloatingText(120.0, 240.0, "+100", Color.YELLOW);

        assertTrue(approxEqual(popup.getX(), 120.0, 0.001),
                "Initial X should match constructor argument");
        assertTrue(approxEqual(popup.getY(), 240.0, 0.001),
                "Initial Y should match constructor argument");
        assertTrue("+100".equals(popup.getText()),
                "Text should match constructor argument");
        assertTrue(Color.YELLOW.equals(popup.getColor()),
                "Color should match constructor argument");
        assertTrue(approxEqual(popup.getRemainingTime(), 0.9, 0.001),
                "Default duration should be 0.9s");
        assertTrue(approxEqual(popup.getAlpha(), 1.0, 0.001),
                "Initial alpha should be 1.0");
        assertTrue(!popup.isExpired(),
                "Popup should not be expired initially");
    }

    @Test
    void checkCustomConstructorAndUpdate() {
        // upwardSpeed = 40.0, durationSeconds = 1.0 -> after 0.25s:
        // y drops by 40 * 0.25 = 10.0 (from 200.0 to 190.0), remainingTime = 0.75, alpha = 0.75
        FloatingText popup = new FloatingText(50.0, 200.0, "SHIELD!", Color.CYAN,
                1.0, 40.0);

        popup.update(0.25);

        assertTrue(approxEqual(popup.getY(), 190.0, 0.001),
                "Y should decrease by upwardSpeed * deltaSeconds");
        assertTrue(approxEqual(popup.getRemainingTime(), 0.75, 0.001),
                "Remaining time should decrease by deltaSeconds");
        assertTrue(approxEqual(popup.getAlpha(), 0.75, 0.001),
                "Alpha should match remainingTime / totalDuration");
        assertTrue(!popup.isExpired(),
                "Popup should still be active before duration ends");
    }

    @Test
    void checkNonPositiveDeltaAndExpiration() {
        FloatingText popup = new FloatingText(10.0, 100.0, "+50", Color.WHITE,
                0.5, 20.0);

        popup.update(0.0);
        popup.update(-0.5);
        assertTrue(approxEqual(popup.getY(), 100.0, 0.001),
                "Non-positive delta should not move popup");
        assertTrue(approxEqual(popup.getRemainingTime(), 0.5, 0.001),
                "Non-positive delta should not reduce remainingTime");
        assertTrue(!popup.isExpired(),
                "Popup should not expire on non-positive delta");

        popup.update(0.6);
        assertTrue(popup.isExpired(),
                "Popup should be expired after elapsed duration");
        assertTrue(approxEqual(popup.getRemainingTime(), 0.0, 0.001),
                "Remaining time should clamp at 0.0");
        assertTrue(approxEqual(popup.getAlpha(), 0.0, 0.001),
                "Alpha should be 0.0 when expired");

        // Further updates once expired should have no effect.
        double yAfterExpiry = popup.getY();
        popup.update(0.2);
        assertTrue(approxEqual(popup.getY(), yAfterExpiry, 0.001),
                "Expired popup should not keep moving");
    }

    @Test
    void checkZeroOrNegativeDurationAlpha() {
        FloatingText instant = new FloatingText(0.0, 0.0, "TEST", Color.RED,
                0.0, 10.0);
        assertTrue(approxEqual(instant.getAlpha(), 0.0, 0.001),
                "Alpha should be 0.0 when totalDuration <= 0");
        assertTrue(instant.isExpired(),
                "Popup with 0 duration should be expired");
    }
}
