package de.spacers.world;

/**
 * Moon craters as a height offset in blocks (docs/planeten/mond.md): three layers of cells, each cell holding at most
 * one crater at a random spot. In the polar regions (|z| beyond {@link #POLE}) craters are denser and deeper, and some big
 * ones carry a high massif on their rim (the lunar south pole: Shackleton, Malapert). Pure math, so it is testable
 * without Minecraft classes.
 */
public final class Craters {
    /** Per layer: cell size, chance of a crater, smallest and largest radius. A radius stays at most half a cell, so a crater's reach (2 r) never passes the neighbouring cells. */
    private static final double[][] LAYERS = {{48, 0.5, 3, 12}, {160, 0.4, 12, 40}, {640, 0.35, 40, 150}};
    static final double DEPTH = 0.3, RIM = 0.12, FLOOR = 0.75;
    /** Polar region from this |z| (docs/planeten/mond.md), fully polar {@link #POLE_RAMP} blocks further. */
    public static final int POLE = 7_500, POLE_RAMP = 500;
    /** In the polar region: depth factor (rim to floor about a fifth of the diameter), extra crater chance, massif chance and height (share of r). */
    static final double POLAR_DEPTH = 1.3, POLAR_CHANCE = 0.8, MASSIF_CHANCE = 0.4, MASSIF = 0.45;
    /** Lowest and highest possible offset, for {@link CraterDensity#range()}: up to 9 overlapping craters per layer. */
    public static final float MIN = (float) -(9 * POLAR_DEPTH * DEPTH * FLOOR * (12 + 40 + 150)),
            MAX = (float) (9 * RIM * (12 + 40 + 150) + 9 * MASSIF * 150);

    private Craters() {}

    /** Height of a crater of radius 1 at distance {@code t}: flat floor, bowl, raised rim at 1, falling to 0 at 2. */
    static double profile(double t) {
        if (t >= 2) return 0;
        if (t >= 1) return RIM * (2 - t) * (2 - t);
        return Math.max(DEPTH * (t * t - 1), -DEPTH * FLOOR) + RIM * t * t * t * t;
    }

    /** 0 outside the polar regions, 1 inside, rising over {@link #POLE_RAMP} blocks. */
    public static double pole(int z) {
        return Math.clamp((Math.abs(z) - POLE) / (double) POLE_RAMP, 0, 1);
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
                    double chance = unit(s), px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell;
                    // how polar at the crater's centre, so a crater near the edge of the polar region stays whole
                    double polar = pole((int) pz), depth = 1 + (POLAR_DEPTH - 1) * polar;
                    if (chance >= l[1] * (1 + POLAR_CHANCE * polar)) continue;
                    double r = l[2] + (l[3] - l[2]) * Math.pow(unit(s = mix(s)), 2); // small ones more often
                    double p = profile(Math.hypot(x - px, z - pz) / r);
                    h += r * (p < 0 ? depth * p : p);
                    if (layer == LAYERS.length - 1 && polar > 0 && unit(s = mix(s)) < MASSIF_CHANCE) {
                        // a massif centred on the rim, reaching 1.8 r from the crater's centre (inside the neighbour cells)
                        double a = 2 * Math.PI * unit(mix(s)), u = Math.hypot(x - px - r * Math.cos(a), z - pz - r * Math.sin(a)) / (0.8 * r);
                        if (u < 1) h += polar * MASSIF * r * Math.pow(1 - u, 1.5);
                    }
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
