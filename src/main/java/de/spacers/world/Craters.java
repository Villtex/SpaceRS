package de.spacers.world;

/**
 * Moon craters as a height offset in blocks (docs/planeten/mond.md): three layers of cells, each cell holding at most
 * one crater at a random spot. Pure math, so it is testable without Minecraft classes.
 */
public final class Craters {
    /** Per layer: cell size, chance of a crater, smallest and largest radius. A radius stays at most half a cell, so a crater's reach (2 r) never passes the neighbouring cells. */
    private static final double[][] LAYERS = {{48, 0.5, 3, 12}, {160, 0.4, 12, 40}, {640, 0.35, 40, 150}};
    static final double DEPTH = 0.3, RIM = 0.12, FLOOR = 0.75;
    /** Lowest and highest possible offset, for {@link CraterDensity#range()}: up to 9 overlapping craters per layer. */
    public static final float MIN = (float) -(9 * DEPTH * FLOOR * (12 + 40 + 150)), MAX = (float) (9 * RIM * (12 + 40 + 150));

    private Craters() {}

    /** Height of a crater of radius 1 at distance {@code t}: flat floor, bowl, raised rim at 1, falling to 0 at 2. */
    static double profile(double t) {
        if (t >= 2) return 0;
        if (t >= 1) return RIM * (2 - t) * (2 - t);
        return Math.max(DEPTH * (t * t - 1), -DEPTH * FLOOR) + RIM * t * t * t * t;
    }

    /** Sum of all craters at block {@code x}/{@code z}; {@code salt} comes from the world seed. */
    public static double height(int x, int z, long salt) {
        double h = 0;
        for (int layer = 0; layer < LAYERS.length; layer++) {
            double[] l = LAYERS[layer];
            double cell = l[0];
            int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
            for (int i = cx - 1; i <= cx + 1; i++) {
                for (int k = cz - 1; k <= cz + 1; k++) {
                    long s = mix(salt ^ i * 0x9E3779B97F4A7C15L ^ k * 0xC2B2AE3D27D4EB4FL ^ layer);
                    if (unit(s) >= l[1]) continue;
                    double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell;
                    double r = l[2] + (l[3] - l[2]) * Math.pow(unit(mix(s)), 2); // small ones more often
                    h += r * profile(Math.hypot(x - px, z - pz) / r);
                }
            }
        }
        return h;
    }

    /** SplitMix64 finaliser. */
    private static long mix(long z) {
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    private static double unit(long s) {
        return (s >>> 11) * 0x1.0p-53;
    }
}
