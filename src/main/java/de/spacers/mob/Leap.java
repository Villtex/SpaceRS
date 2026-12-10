package de.spacers.mob;

/** Leap arithmetic of the Phobos leapers ({@link PhobosMob}), pure math so JUnit can test it. */
final class Leap {
    private Leap() {}

    /**
     * Horizontal speed of a leap that takes off with vertical speed {@code vy} and comes down {@code dy} above its start,
     * covering {@code dist} blocks. Vertical motion as in LivingEntity#travel (move, then v = (v - g) * 0.98); the flight
     * time follows from it and the speed is distance / time, as the leap cancels the horizontal air drag (PhobosMob.Leaper).
     * A target above the top of the arc counts as level: the leap comes down on its own height (or hits the slope first).
     */
    static double speed(double dist, double dy, double vy, double gravity) {
        double peak = 0;
        for (double v = vy; v >= 0; v = (v - gravity) * 0.98) peak += v;
        dy = Math.clamp(dy, -8, 1.5);
        if (dy > peak) dy = 0;
        double y = 0, v = vy;
        int ticks = 0;
        do {
            y += v;
            v = (v - gravity) * 0.98;
            ticks++;
        } while ((v >= 0 || y > dy) && ticks < 400);
        return dist / ticks;
    }
}
