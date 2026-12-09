package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Terrain of the Mars moons as height fields in blocks plus a dust colour for the biomes (docs/planeten/phobos.md and
 * deimos.md, "Gelände"). Phobos: lumpy potato waves, the giant crater Stickney with Limtoc inside, crossing families of
 * long parallel grooves, many small soft craters; blue fresh dust in and around Stickney, landslide streaks on its walls.
 * Deimos: smooth waves, craters filled with dust down to a faint ring, two large shallow hollows, blue dust streaks on
 * the steeper slopes. Pure math, so it is testable without Minecraft classes.
 */
public final class PhobosTerrain {
    /** Dust colours, also the biome parameter (continentalness = code / 10). */
    public static final int RED = 0, BLUE = 1;
    /** Lowest and highest possible height, for the density function's range. */
    public static final float MIN = -64, MAX = 320;
    /** Stickney's centre and radius (rim crest), Limtoc on its floor. */
    public static final int STICKNEY_X = -700, STICKNEY_Z = 0;
    static final double STICKNEY_R = 200, LIMTOC_X = -660, LIMTOC_Z = -70, LIMTOC_R = 30;
    /** Groove families: direction in degrees, spacing across, segment length along. */
    private static final double[] GROOVE_ANGLES = {18, 77, 142};
    private static final double GROOVE_SPACING = 70, GROOVE_SEGMENT = 1000;
    /** Deimos' two large hollows: x, z, radius. */
    private static final double[][] HOLLOWS = {{450, 150, 100}, {-600, -250, 110}};

    private PhobosTerrain() {}

    public static double phobos(int x, int z, long salt) {
        double d = Math.hypot(x - STICKNEY_X, z - STICKNEY_Z) / STICKNEY_R;
        // the crater sits level: inside it the waves fade to the height at its centre
        double level = smooth(1.6, 0.8, d);
        double h = (1 - level) * waves(x, z, salt) + level * waves(STICKNEY_X, STICKNEY_Z, salt);
        h += 0.9 * STICKNEY_R * Craters.profile(d);
        h += LIMTOC_R * Craters.profile(Math.hypot(x - LIMTOC_X, z - LIMTOC_Z) / LIMTOC_R);
        h += 0.8 * craters(x, z, salt);
        h -= smooth(0.9, 1.3, d) * grooves(x, z, salt);
        return h;
    }

    public static int phobosRegion(int x, int z, long salt) {
        double dx = x - STICKNEY_X, dz = z - STICKNEY_Z, d = Math.hypot(dx, dz) / STICKNEY_R;
        if (d + 0.25 * fbm(x / 120.0, z / 120.0, 2, salt ^ 11) > 1.8) return RED;
        if (d < 0.55 || d > 1.0) return BLUE;
        // inner wall: older red dust, cut by fresh radial landslide streaks (mostly by direction, frayed by a finer noise)
        double a = Math.atan2(dz, dx);
        return fbm(10 * Math.cos(a), 10 * Math.sin(a), 3, salt ^ 12) + 0.3 * fbm(x / 12.0, z / 12.0, 2, salt ^ 13) > 0.3 ? BLUE : RED;
    }

    public static double deimos(int x, int z, long salt) {
        double h = 70 + 12 * fbm(x / 700.0, z / 700.0, 3, salt ^ 21) + 3 * fbm(x / 150.0, z / 150.0, 3, salt ^ 22);
        for (double[] o : HOLLOWS) h -= 10 * smooth(o[2], o[2] * 0.25, Math.hypot(x - o[0], z - o[1]));
        return h + filledCraters(x, z, salt);
    }

    public static int deimosRegion(int x, int z, long salt) {
        double sx = deimos(x + 2, z, salt) - deimos(x - 2, z, salt), sz = deimos(x, z + 2, salt) - deimos(x, z - 2, salt);
        double slope = Math.hypot(sx, sz) / 4;
        return slope > 0.09 && fbm(x / 9.0, z / 30.0, 2, salt ^ 23) > -0.1 ? BLUE : RED;
    }

    /** Potato waves, y about 35..105. */
    private static double waves(double x, double z, long salt) {
        return 70 + 28 * fbm(x / 900, z / 900, 3, salt ^ 1) + 6 * fbm(x / 180, z / 180, 3, salt ^ 2);
    }

    /** Small soft craters in two layers of cells, at most one per cell (as in {@link Craters}). */
    private static double craters(int x, int z, long salt) {
        double h = 0;
        double[][] layers = {{48, 0.5, 3, 12}, {160, 0.4, 12, 40}};
        for (int layer = 0; layer < layers.length; layer++) {
            double[] l = layers[layer];
            int cx = (int) Math.floor(x / l[0]), cz = (int) Math.floor(z / l[0]);
            for (int i = cx - 1; i <= cx + 1; i++) {
                for (int k = cz - 1; k <= cz + 1; k++) {
                    long s = hash(salt ^ 31 ^ layer, i, k);
                    if (unit(s) >= l[1]) continue;
                    double px = (i + unit(s = mix(s))) * l[0], pz = (k + unit(s = mix(s))) * l[0];
                    double r = l[2] + (l[3] - l[2]) * Math.pow(unit(mix(s)), 2);
                    h += r * Craters.profile(Math.hypot(x - px, z - pz) / r);
                }
            }
        }
        return h;
    }

    /**
     * Depth of the grooves: per family, parallel lines {@link #GROOVE_SPACING} apart, each broken into segments of which
     * some hold a groove 300..900 long, 4..12 wide, 1..4 deep, a third of them as chains of pits. Crossing grooves take
     * the deeper one.
     */
    private static double grooves(int x, int z, long salt) {
        double cut = 0;
        for (int f = 0; f < GROOVE_ANGLES.length; f++) {
            double a = Math.toRadians(GROOVE_ANGLES[f] + 10 * (unit(hash(salt, f, 41)) - 0.5));
            double u = x * Math.cos(a) + z * Math.sin(a), v = -x * Math.sin(a) + z * Math.cos(a);
            int k0 = (int) Math.floor(u / GROOVE_SPACING);
            for (int k = k0 - 1; k <= k0 + 1; k++) {
                long s = hash(salt ^ 43 ^ f, k, 0);
                double centre = (k + 0.2 + 0.6 * unit(s)) * GROOVE_SPACING;
                double w = 2 + 4 * unit(s = mix(s)), t = Math.abs(u - centre) / w;
                if (t >= 1) continue;
                double shift = unit(s = mix(s)) * GROOVE_SEGMENT, vv = v + shift;
                int j = (int) Math.floor(vv / GROOVE_SEGMENT);
                long g = hash(salt ^ 47 ^ f, k, j);
                if (unit(g) >= 0.45) continue;
                double along = vv - j * GROOVE_SEGMENT;
                double start = (0.05 + 0.25 * unit(g = mix(g))) * GROOVE_SEGMENT, end = (0.6 + 0.35 * unit(g = mix(g))) * GROOVE_SEGMENT;
                double depth = (1 + 3 * unit(g = mix(g))) * smooth(start, start + 40, along) * smooth(end, end - 40, along);
                if (unit(mix(g)) < 0.33) depth *= clamp(0.2 + Math.cos(along * Math.PI / (3 * w)));
                cut = Math.max(cut, depth * (1 - t * t));
            }
        }
        return cut;
    }

    /** Deimos' craters, buried in dust: a faint ring on a barely sunken floor. */
    private static double filledCraters(int x, int z, long salt) {
        double h = 0, cell = 120;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 51, i, k);
                if (unit(s) >= 0.4) continue;
                double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell;
                double r = 8 + 22 * unit(mix(s)), t = Math.hypot(x - px, z - pz) / r;
                if (t >= 1.5) continue;
                double ring = (t - 1) / 0.12;
                h += 1.2 * Math.exp(-ring * ring) - (t < 1 ? 0.8 * (1 - t * t) : 0);
            }
        }
        return h;
    }
}
