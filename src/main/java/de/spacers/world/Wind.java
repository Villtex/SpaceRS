package de.spacers.world;

/**
 * Mars wind (docs/planeten/mars.md): an east wind (towards -x, the yardangs are cut by it) with gusts, worked out from
 * the game time alone, so server (ships) and client (dust) agree without sending it. Pure maths, no Minecraft classes.
 */
public final class Wind {
    private Wind() {}

    /** Gust strength at game tick {@code t}: overlapping slow and quick waves, 0.35 to 1.65, mean 1. */
    public static double gust(double t) {
        return 1 + 0.3 * Math.sin(t / 61) + 0.2 * Math.sin(t / 17.3 + 1) + 0.15 * Math.sin(t / 5.7 + 2);
    }

    /** Wind along x at tick {@code t}, as a share of full strength: always westward, scaled by the gust. */
    public static double x(double t) {
        return -gust(t) * Math.cos(swing(t));
    }

    /** Wind along z: the direction swings up to 25° north and south. */
    public static double z(double t) {
        return gust(t) * Math.sin(swing(t));
    }

    private static double swing(double t) {
        return Math.toRadians(25) * Math.sin(t / 233);
    }
}
