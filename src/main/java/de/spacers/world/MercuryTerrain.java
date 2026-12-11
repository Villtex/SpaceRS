package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Mercury's terrain as a height field in blocks plus a surface kind for the biomes (docs/planeten/merkur.md,
 * "Gelände"): wide intercrater plains, the smooth northern lava plain with wrinkle ridges and ghost craters, the
 * Caloris basin (mountain-block ring, lava floor, radial grabens in the middle), the weird terrain opposite it, long
 * lobate scarps, sharp craters with central peaks or peak rings and secondary chains, hollows, dark graphite rock,
 * volcanic vents with ash and ice under a crust in polar crater floors. Pure math, so it is testable without Minecraft.
 */
public final class MercuryTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10). */
    public static final int PLAINS = 0, SMOOTH = 1, HOLLOWS = 2, DARK = 3, ASH = 4, POLAR = 5, RAYS = 6;
    public static final float MIN = -64, MAX = 320;
    /** Half the circumference along x (longitude) and z (latitude). */
    static final int HALF_X = 25_000;
    static final double NORTH_EDGE = -7_000, POLE = 11_000;
    static final double CALORIS_X = 6_000, CALORIS_Z = 3_000, CALORIS_R = 2_500;
    /** The weird terrain lies at Caloris' antipode. */
    static final double WEIRD_X = CALORIS_X - HALF_X, WEIRD_Z = -CALORIS_Z, WEIRD_R = 1_500;
    /** Crater layers: cell size, chance, smallest and largest radius (reach 2 r, chains 3 r, rays 6 r: below one cell). */
    private static final double[][] LAYERS = {{64, 0.5, 3, 14}, {256, 0.35, 14, 60}, {2_000, 0.45, 150, 500}};

    private MercuryTerrain() {}

    public static double height(int x, int z, long salt) {
        return sample(x, z, salt, false);
    }

    public static int region(int x, int z, long salt) {
        return (int) sample(x, z, salt, true);
    }

    private static double sample(int x, int z, long salt, boolean wantRegion) {
        double north = smooth(NORTH_EDGE + 600, NORTH_EDGE - 600, z);
        double dc = Math.hypot(x - CALORIS_X, z - CALORIS_Z);
        double basin = smooth(0.92, 0.8, dc / CALORIS_R);
        double lava = Math.max(north, basin);
        double weird = smooth(WEIRD_R, 0.6 * WEIRD_R, Math.hypot(x - WEIRD_X, z - WEIRD_Z));

        double plains = 85 + 14 * fbm(x / 1800.0, z / 1800.0, 3, salt ^ 1) + 4 * fbm(x / 250.0, z / 250.0, 3, salt ^ 2);
        double flood = 61 + 6 * basin * (1 - north) + 1.5 * fbm(x / 400.0, z / 400.0, 2, salt ^ 3);
        double h = plains + (flood - plains) * lava;
        // wrinkle ridges: narrow, winding rises along the zero line of a noise
        double n = fbm(x / 600.0, z / 600.0, 2, salt ^ 4), ridge = Math.max(0, 1 - Math.abs(n) * 10);
        h += lava * 4 * ridge * ridge;

        Spots c = craters(x, z, salt, lava, weird);
        h += c.height * (1 - 0.6 * weird);
        h += scarps(x, z, salt);
        h += caloris(x, z, dc, salt);
        h += weird * (14 * fbm(x / 70.0, z / 70.0, 3, salt ^ 6) + 6 * fbm(x / 22.0, z / 22.0, 2, salt ^ 7));
        double[] vent = vents(x, z, salt);
        h -= vent[0];
        if (c.hollows) {
            double pit = hollows(x, z, salt);
            h -= pit;
            c.hollowPit = pit > 0.5;
        }
        if (!wantRegion) return Math.max(MIN + 10, Math.min(MAX - 10, h));
        if (vent[1] > 0) return ASH;
        if (c.hollowPit) return HOLLOWS;
        if (c.dark) return DARK;
        if (c.ray) return RAYS;
        if (c.polar && Math.abs(z) + 300 * fbm(x / 500.0, z / 500.0, 2, salt ^ 8) > POLE) return POLAR;
        return lava > 0.5 ? SMOOTH : PLAINS;
    }

    /** Sum of the craters at a point and what they leave on its surface. */
    static final class Spots {
        double height;
        boolean hollows, hollowPit, dark, ray, polar;
    }

    private static Spots craters(int x, int z, long salt, double lava, double weird) {
        Spots out = new Spots();
        for (int layer = 0; layer < LAYERS.length; layer++) {
            double[] l = LAYERS[layer];
            int cx = (int) Math.floor(x / l[0]), cz = (int) Math.floor(z / l[0]);
            for (int i = cx - 1; i <= cx + 1; i++) {
                for (int k = cz - 1; k <= cz + 1; k++) {
                    long s = hash(salt ^ 61 ^ layer, i, k);
                    if (unit(s) >= l[1]) continue;
                    double px = (i + unit(s = mix(s))) * l[0], pz = (k + unit(s = mix(s))) * l[0];
                    double r = l[2] + (l[3] - l[2]) * Math.pow(unit(s = mix(s)), 2);
                    double dx = x - px, dz = z - pz, t = Math.hypot(dx, dz) / r;
                    // craters on the lava plains are buried down to their rim; the floods came later than most craters
                    // the polar craters are young: their floors stay open, cold traps for ice
                    double buried = unit(s = mix(s)) < 0.25 || Math.abs(pz) > POLE - 500 ? 0 : lava;
                    out.height += crater(t, r, buried);
                    if (layer == 2) out.height -= chains(dx, dz, r, s);
                    if (t < 0.8 && r >= 8 && buried < 0.5) out.polar = true;
                    if (t < 0.85 && r >= 30 && buried < 0.5 && (unit(mix(s ^ 1)) < 0.6 || layer == 2 && t < 0.4)) out.hollows = true;
                    // dark graphite rock dug up by big impacts: on peaks and peak rings, patches in the ejecta
                    if (buried < 0.5 && (layer == 2 || r >= 40 && unit(mix(s ^ 2)) < 0.3)) {
                        double patch = fbm(x / 60.0, z / 60.0, 2, salt ^ 9);
                        double core = r >= 300 ? 1 - Math.abs(t - 0.5) / 0.12 : 1 - t / 0.3;
                        if (core > 0 && patch > -0.3 || layer == 2 && t > 1 && t < 1.7 && patch > 0.2 + 0.4 * (t - 1)) out.dark = true;
                    }
                    if (layer == 1 && r <= 40 && buried < 0.5 && unit(mix(s ^ 3)) < 0.12 && t > 1.1 && t < 6) {
                        double a = Math.atan2(dz, dx);
                        if (fbm(6 * Math.cos(a) + 50, 6 * Math.sin(a) + 50, 2, s) > 0.1 + 0.08 * t) out.ray = true;
                    }
                }
            }
        }
        return out;
    }

    /**
     * Height of a crater of radius {@code r} at distance {@code t} (in radii): {@link Craters#profile}
     * scaled to a depth that grows slower than the radius, a central peak (r 30..300) or a peak ring (larger); buried
     * craters keep only a low ring.
     */
    static double crater(double t, double r, double buried) {
        if (t >= 2) return 0;
        double depth = Math.min(0.3 * r, 6 + 0.07 * r);
        double h = depth / Craters.DEPTH * Craters.profile(t);
        if (r >= 300) h += 0.5 * depth * Math.exp(-sq((t - 0.5) / 0.07));
        else if (r >= 30) h += 0.8 * depth * Math.exp(-sq(t / 0.15));
        if (buried <= 0) return h;
        double ghost = Math.min(6, 0.25 * depth) * Math.exp(-sq((t - 1) / 0.08));
        return h + (ghost - h) * buried;
    }

    /** Secondary crater chains: seven rays of small pits from 1.3 to 3 radii. */
    private static double chains(double dx, double dz, double r, long s) {
        double d = Math.hypot(dx, dz);
        if (d < 1.3 * r || d > 3 * r) return 0;
        double a = Math.atan2(dz, dx), cut = 0;
        for (int j = 0; j < 7; j++) {
            long g = hash(s, j, 71);
            double aj = unit(g) * 2 * Math.PI, across = d * Math.sin(a - aj), along = d * Math.cos(a - aj);
            if (along <= 0 || Math.abs(across) > 8) continue;
            double step = 14, k = Math.floor(along / step), off = along - (k + 0.5) * step;
            double pr = 3 + 3 * unit(hash(g, (long) k, 72)), t = Math.hypot(off, across) / pr;
            double fade = smooth(3 * r, 2.4 * r, d);
            if (t < 1) cut = Math.max(cut, 2.5 * fade * (1 - t * t));
        }
        return cut;
    }

    /**
     * Lobate scarps: per 6,000-block cell one or two winding cliffs 1,000..3,000 long, up to 40 high, steep on the front,
     * running out over 450 blocks behind; the 3×3 neighbour cells are summed, so they cross cell borders.
     */
    static double scarps(int x, int z, long salt) {
        double cell = 6_000, h = 0;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 81, i, k);
                int count = unit(s) < 0.5 ? 1 : 2;
                for (int j = 0; j < count; j++) {
                    long g = hash(s, j, 82);
                    double px = (i + 0.2 + 0.6 * unit(g)) * cell, pz = (k + 0.2 + 0.6 * unit(g = mix(g))) * cell;
                    double a = unit(g = mix(g)) * Math.PI, len = 1_000 + 2_000 * unit(g = mix(g));
                    double height = 20 + 20 * unit(g = mix(g)), side = unit(g = mix(g)) < 0.5 ? -1 : 1;
                    double wiggle = 80 + 120 * unit(g = mix(g)), wave = 900 + 900 * unit(g = mix(g)), phase = unit(mix(g)) * 6.3;
                    double u = (x - px) * Math.cos(a) + (z - pz) * Math.sin(a);
                    double v = -(x - px) * Math.sin(a) + (z - pz) * Math.cos(a);
                    v = side * (v - wiggle * Math.sin(2 * Math.PI * u / wave + phase));
                    if (v < -4 || v > 450 || Math.abs(u) > len / 2) continue;
                    h += height * smooth(len / 2, len / 2 - 400, Math.abs(u)) * smooth(-3, 3, v) * smooth(450, 0, v);
                }
            }
        }
        return h;
    }

    /**
     * Caloris: a ring of steep mountain blocks at the rim, a small crater in the middle with hundreds of narrow grabens
     * running out from it (Pantheon Fossae). The lava floor comes from {@link #sample}.
     */
    static double caloris(int x, int z, double d, long salt) {
        double ring = Math.exp(-sq((d - CALORIS_R) / 220)), h = 0;
        if (ring > 0.01) {
            double blocks = clamp((fbm(x / 160.0, z / 160.0, 3, salt ^ 5) + 0.05) * 5);
            h += ring * (10 + 55 * blocks);
        }
        h += crater(d / 20, 20, 0);
        if (d < 50 || d > 700) return h;
        double a = Math.atan2(z - CALORIS_Z, x - CALORIS_X), rays = 220, cut = 0;
        long k0 = Math.round(a / (2 * Math.PI) * rays);
        for (long k = k0 - 1; k <= k0 + 1; k++) {
            long g = hash(salt ^ 91, Math.floorMod(k, (long) rays), 0);
            double ak = (k + 0.4 * (unit(g) - 0.5)) * 2 * Math.PI / rays;
            double across = Math.abs(d * Math.sin(a - ak)), half = 1 + unit(g = mix(g));
            double len = 200 + 400 * unit(g = mix(g)), depth = 3 + 7 * unit(mix(g));
            if (d > len || across > half + 1) continue;
            cut = Math.max(cut, depth * smooth(50, 80, d) * smooth(len, len - 60, d) * smooth(half + 0.7, half, across));
        }
        return h - cut;
    }

    /** Volcanic vents: per 4,000-block cell maybe one irregular pit; {depth, 1 inside its ash halo}. */
    static double[] vents(int x, int z, long salt) {
        double cell = 4_000;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 101, i, k);
                if (unit(s) >= 0.2) continue;
                double px = (i + 0.15 + 0.7 * unit(s = mix(s))) * cell, pz = (k + 0.15 + 0.7 * unit(s = mix(s))) * cell; // ≥ 1,200 apart: halos never overlap
                double dx = x - px, dz = z - pz, d = Math.hypot(dx, dz);
                if (d > 450) continue;
                double a = Math.atan2(dz, dx), wob = fbm(3 * Math.cos(a) + 20, 3 * Math.sin(a) + 20, 2, s);
                double r = (25 + 10 * unit(mix(s))) * (1 + 0.4 * wob), halo = 300 * (1 + 0.4 * wob);
                return new double[] {30 * smooth(r, 0.6 * r, d) - 2 * smooth(3 * r, r, d) * (d > r ? 1 : 0), d < halo ? 1 : 0};
            }
        }
        return new double[] {0, 0};
    }

    /** Hollows: shallow, flat-bottomed, sharp-edged, irregular pits 5..40 wide and 2..4 deep in a field. */
    static double hollows(int x, int z, long salt) {
        double cell = 36, cut = 0;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 111, i, k);
                if (unit(s) >= 0.45) continue;
                double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell;
                double r = 3 + 12 * unit(s = mix(s)), depth = 2 + 2 * unit(s = mix(s));
                // lobed outline (two harmonics) and often a second, overlapping pit: irregular, not round
                double p3 = 6.3 * unit(s = mix(s)), p5 = 6.3 * unit(s = mix(s)), a = Math.atan2(z - pz, x - px);
                double edge = r * (1 + 0.25 * Math.sin(3 * a + p3) + 0.12 * Math.sin(5 * a + p5));
                cut = Math.max(cut, depth * smooth(edge, 0.85 * edge, Math.hypot(x - px, z - pz)));
                if (unit(s = mix(s)) < 0.6) {
                    double b = 6.3 * unit(s = mix(s)), r2 = r * (0.4 + 0.4 * unit(s = mix(s)));
                    double qx = px + Math.cos(b) * r, qz = pz + Math.sin(b) * r;
                    cut = Math.max(cut, depth * smooth(r2, 0.85 * r2, Math.hypot(x - qx, z - qz)));
                }
            }
        }
        return cut;
    }

    private static double sq(double v) {
        return v * v;
    }
}
