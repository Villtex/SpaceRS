package de.spacers.world;

import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Ganymede's terrain as a height field in blocks and a surface kind for the biomes (docs/planeten/ganymed.md,
 * "Gelände"): old dark cratered land with curved furrows (Galileo Regio), bright grooved land cut into it with straight
 * edges (a mosaic of tilted patches and long bands, Uruk Sulcus), young ray craters (Osiris) and polar caps. Pure math,
 * so it is testable without Minecraft.
 */
public final class GanymedeTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10): dust dark or bright, frost, fresh white ice. */
    public static final int DARK = 0, BRIGHT = 1, POLAR = 2, ICE = 3;
    public static final float MIN = -64, MAX = 320;
    /** Polar caps beyond this |z|, 50° (z spans ±9,375). */
    static final double POLE = 5_200;
    /** Galileo Regio: x, z, radius (36° N 138° W). */
    static final double[] GALILEO = {-14_375, -3_750, 3_500};
    /** Uruk Sulcus: centre x, z, direction (radians), half length, half width. */
    static final double[] URUK = {-15_500, 250, 0.35, 2_500, 500};
    /** Osiris: x, z, radius (38° S 166° W). */
    static final double[] OSIRIS = {-17_300, 3_950, 120};
    /** Cell size of the mosaic of dark and grooved patches, and the number of long grooved bands. */
    private static final double PATCH = 1_600;
    private static final int BANDS = 60;
    private static final double[][] CRATERS = {{48, 0.35, 3, 10}, {160, 0.5, 10, 35}, {560, 0.4, 35, 120}};

    private GanymedeTerrain() {}

    public record Point(double height, int region) {}

    public static double height(int x, int z, long salt) {
        return at(x, z, salt).height;
    }

    public static int region(int x, int z, long salt) {
        return at(x, z, salt).region;
    }

    public static Point at(int x, int z, long salt) {
        double h = 74 + 8 * fbm(x / 2_000.0, z / 2_000.0, 3, salt ^ 1) + 2 * fbm(x / 200.0, z / 200.0, 3, salt ^ 2);
        // young ray craters: Osiris, and here and there a small one
        Ray ray = new Ray();
        ray(x, z, OSIRIS[0], OSIRIS[1], OSIRIS[2], salt ^ 90, ray);
        double cell = 5_000;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 91, i, k);
                if (unit(s) >= 0.5) continue;
                ray(x, z, (i + unit(s = mix(s))) * cell, (k + unit(s = mix(s))) * cell, 35 + 45 * unit(mix(s)), s, ray);
            }
        }

        long groove = grooves(x, z, salt); // 0 = dark land
        boolean grooved = groove != 0;
        if (grooved) h += -3 + ridges(x, z, groove, salt) * (1 - ray.fresh);
        else h += furrows(x, z, salt) * (1 - ray.fresh);

        CallistoTerrain.Crater c = new CallistoTerrain.Crater();
        CallistoTerrain.craters(CRATERS, x, z, salt ^ 0x6A, c);
        h += c.height * (grooved ? 0.35 : 1) * (1 - ray.fresh) + ray.height; // the grooved land is younger

        int region = grooved ? BRIGHT : DARK;
        // the edge of the caps is frayed: wide tongues and a fine speckle
        if (Math.abs(z) + 300 * fbm(x / 500.0, z / 500.0, 2, salt ^ 8) + 250 * fbm(x / 40.0, z / 40.0, 2, salt ^ 9) > POLE) region = POLAR;
        if (ray.ice) region = ICE;
        return new Point(Math.max(MIN + 10, Math.min(MAX - 10, h)), region);
    }

    /** The seed of the groove set a column lies in, 0 in the dark land. Later rules win: patch, bands, Galileo, Uruk. */
    private static long grooves(int x, int z, long salt) {
        // warp the mosaic a little so its edges are not ruler straight
        double wx = x + 60 * fbm(x / 400.0, z / 400.0, 2, salt ^ 11), wz = z + 60 * fbm(x / 400.0, z / 400.0, 2, salt ^ 12);
        int cx = (int) Math.floor(wx / PATCH), cz = (int) Math.floor(wz / PATCH);
        double best = Double.MAX_VALUE;
        long patch = 0;
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 21, i, k), t = mix(s);
                double d = Math.hypot(wx - (i + unit(s)) * PATCH, wz - (k + unit(t)) * PATCH);
                if (d < best) {
                    best = d;
                    patch = mix(t) | 1;
                }
            }
        }
        long groove = unit(mix(patch)) < 0.45 ? patch : 0;
        if (Math.hypot(wx - GALILEO[0], wz - GALILEO[1]) < GALILEO[2]) groove = 0;
        else {
            for (int j = 0; j < BANDS; j++) {
                long s = hash(salt ^ 22, j, 0), t = mix(s), u = mix(t), v = mix(u), w = mix(v);
                if (inBand(wx, wz, (unit(s) - 0.5) * 37_500, (unit(t) - 0.5) * 18_750, Math.PI * unit(u),
                        600 + 2_400 * unit(v), 100 + 300 * unit(w))) groove = bandSeed(s, Math.PI * unit(u));
            }
        }
        if (inBand(wx, wz, URUK[0], URUK[1], URUK[2], URUK[3], URUK[4])) groove = bandSeed(salt ^ 23, URUK[2]);
        return groove;
    }

    private static boolean inBand(double x, double z, double px, double pz, double a, double length, double width) {
        double u = (x - px) * Math.cos(a) + (z - pz) * Math.sin(a), v = -(x - px) * Math.sin(a) + (z - pz) * Math.cos(a);
        return Math.abs(u) < length && Math.abs(v) < width;
    }

    /** A groove seed whose direction ({@link #ridges}) runs along a band of direction {@code a}: the low 16 bits hold it. */
    private static long bandSeed(long s, double a) {
        return (mix(s) & ~0xFFFFL) | (long) (a / Math.PI * 0xFFFF) | 1;
    }

    /** Parallel ridges and troughs 4..9 up and down, 24..44 apart; direction from the low 16 bits of the seed. */
    private static double ridges(int x, int z, long seed, long salt) {
        double a = (seed & 0xFFFF) / (double) 0xFFFF * Math.PI, spacing = 24 + 20 * unit(mix(seed ^ 1));
        double v = -x * Math.sin(a) + z * Math.cos(a);
        double amp = (4 + 5 * unit(mix(seed ^ 2))) * (0.75 + 0.25 * fbm(x / 300.0, z / 300.0, 2, salt ^ 13));
        return amp * Math.sin(2 * Math.PI * v / spacing);
    }

    /** Old curved troughs of the dark land: arcs round a far centre, broken by noise. */
    private static double furrows(int x, int z, long salt) {
        double d = Math.hypot(x + 11_000, z - 2_500) + 60 * fbm(x / 600.0, z / 600.0, 2, salt ^ 14);
        double m = d - 240 * Math.round(d / 240);
        return -6 * Math.exp(-m * m / 100) * smooth(-0.3, 0, fbm(x / 800.0, z / 800.0, 2, salt ^ 15));
    }

    private static final class Ray {
        double height, fresh;
        boolean ice;
    }

    /** One ray crater of radius {@code r}: a fresh deep bowl and streaks of bright ice out to 10 r. */
    private static void ray(int x, int z, double px, double pz, double r, long s, Ray out) {
        double dx = x - px, dz = z - pz, d = Math.hypot(dx, dz), t = d / r;
        if (t >= 10) return;
        if (t < 2) {
            out.height += 1.6 * CallistoTerrain.crater(t, r);
            out.fresh = Math.max(out.fresh, smooth(2, 1.2, t));
        }
        if (t < 1.5 + 0.3 * fbm(x / 30.0, z / 30.0, 2, s)) {
            out.ice = true;
            return;
        }
        // noise on a circle: the same value all along one direction, so it draws straight rays
        double ray = fbm(dx / d * 9, dz / d * 9, 2, s ^ 5) + 0.25 * fbm(x / 25.0, z / 25.0, 2, s ^ 6);
        if (ray > -0.1 + 0.05 * t) out.ice = true;
    }
}
