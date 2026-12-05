package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Mars cavities (docs/planeten/mars-kreaturen.md, "Lebensräume"): lava tubes under the volcanoes' pit chains, with side
 * chambers, dead-end branches and rubble mounds under the pits, and ice caves in the north cap's ice dome. Per column
 * one air interval {floor, ceiling} (floor inclusive, ceiling exclusive) or null. Pure math, like {@link MarsTerrain}.
 */
public final class MarsCaves {
    /** Tube floor below the undisturbed flank; the pits ({@link MarsTerrain#pitChains}) are 30–36 deep and open into it. */
    static final double TUBE_DEPTH = 36;
    static final double SEGMENT = 60;

    private MarsCaves() {}

    /** Air interval of this column, or null. */
    public static double[] cave(int x, int z, long salt) {
        double[] t = tube(x, z, salt);
        return t != null ? t : iceCave(x, z, salt);
    }

    /** True for rock within two blocks of a lava tube (olivine veins grow there). */
    public static boolean nearTube(int x, int y, int z, long salt) {
        for (int[] o : new int[][] {{0, 0}, {2, 0}, {-2, 0}, {0, 2}, {0, -2}}) {
            double[] t = tube(x + o[0], z + o[1], salt);
            if (t != null && y >= t[0] - 2 && y < t[1] + 2) return true;
        }
        return false;
    }

    static double[] tube(int x, int z, long salt) {
        MarsTerrain.Volcano v = MarsTerrain.volcanoSite(x, z, salt);
        if (v == null) return null;
        double dx = x - v.px(), dz = z - v.pz(), r = v.r();
        if (dx * dx + dz * dz > 0.9 * r * 0.9 * r || dx * dx + dz * dz < 0.2 * r * 0.2 * r) return null;
        double[] best = null;
        for (int j = 0; j < 3; j++) {
            long cs = MarsTerrain.chainSeed(v.s(), j);
            double a = 2 * Math.PI * unit(cs);
            double along = dx * Math.cos(a) + dz * Math.sin(a), across = -dx * Math.sin(a) + dz * Math.cos(a);
            if (Math.abs(across) > 70 || along < 0.3 * r - 8 || along > 0.8 * r + 60) continue;
            double[] t = chainTube(along, across, r, cs);
            if (t == null) continue;
            if (best == null) {
                double flank = MarsTerrain.height(x, z, salt) + MarsTerrain.pitChains(dx, dz, 0, 0, r, v.s());
                best = new double[] {flank - TUBE_DEPTH + t[0], flank - TUBE_DEPTH + t[1]};
            }
        }
        return best;
    }

    /** {floor, ceiling} relative to the tube base of one chain, in the chain's frame (along from the summit), or null. */
    static double[] chainTube(double along, double across, double r, long cs) {
        double start = 0.3 * r, end = 0.8 * r;
        double[] out = null;
        if (along > start - 8 && along < end + 8) {
            // the tube winds a little around the pit line, but passes right under each pit
            double off = 4 * fbm(along / 90, 0.5, 2, cs ^ 3) * Math.abs(Math.cos(Math.PI * along / SEGMENT));
            double w = 4.5 + 1.2 * fbm(along / 40, 0.5, 2, cs ^ 4); // half width
            double h = 8.5 + 1.5 * fbm(along / 50, 1.5, 2, cs ^ 5);
            w *= Math.sqrt(clamp((along - start + 8) / 8) * clamp((end + 8 - along) / 8)); // rounded ends
            int k = (int) Math.floor(along / SEGMENT);
            for (int i = k - 1; i <= k + 1; i++) { // side chambers between the pits
                long ks = mix(cs ^ (i * 31L + 7));
                if (unit(ks) > 0.3 || i * SEGMENT < start || i * SEGMENT > end) continue;
                double bump = clamp(1 - Math.abs(along - i * SEGMENT) / 14);
                bump *= bump * (3 - 2 * bump);
                double side = unit(mix(ks)) < 0.5 ? -1 : 1;
                w += 5 * bump;
                h += 4 * bump;
                off += side * 4 * bump;
            }
            double c = across - off;
            if (Math.abs(c) < w) {
                double q = c / w;
                double floor = 1.5 * q * q + mound(along, across, cs);
                out = new double[] {floor, h * Math.sqrt(1 - q * q)};
            }
        }
        return union(out, branch(along, across, start, end, cs));
    }

    /** Rubble under each pit: up to 5 blocks high. */
    static double mound(double along, double across, long cs) {
        long ps = MarsTerrain.pitSeed(cs, along);
        if (unit(ps) > 0.7) return 0;
        double centre = (Math.floor(along / SEGMENT) + 0.5) * SEGMENT, rp = MarsTerrain.pitRadius(ps) + 4;
        return 5 * clamp(1 - Math.hypot(along - centre, across) / rp);
    }

    /** Dead-end side tubes, 30–50 long, branching off at a side chamber. */
    static double[] branch(double along, double across, double start, double end, long cs) {
        int k = (int) Math.floor(along / SEGMENT);
        double[] out = null;
        for (int i = k - 1; i <= k + 1; i++) {
            long ks = mix(cs ^ (i * 31L + 7));
            if (unit(ks) > 0.3 || i * SEGMENT < start || i * SEGMENT > end || unit(mix(ks ^ 2)) > 0.6) continue;
            double side = unit(mix(ks)) < 0.5 ? -1 : 1;
            double b = 0.7 + 0.5 * unit(mix(ks ^ 3)); // 40–70 degrees off the tube, up or down the slope
            double len = 30 + 20 * unit(mix(ks ^ 5));
            double ux = Math.cos(b) * (unit(mix(ks ^ 4)) < 0.5 ? -1 : 1), uz = side * Math.sin(b);
            double px = along - i * SEGMENT, pz = across - side * 4; // from the chamber centre
            double t = Math.max(0, Math.min(len, px * ux + pz * uz));
            double d = Math.hypot(px - t * ux, pz - t * uz), w = 3 * (1 - 0.3 * t / len);
            if (d >= w) continue;
            double q = d / w;
            out = union(out, new double[] {q * q + t * 0.05, 5.5 * Math.sqrt(1 - q * q) + t * 0.05});
        }
        return out;
    }

    /** Flat caverns in the north cap's ice dome (y about 74–92), three overlapping lobes each; troughs cut some open. */
    static double[] iceCave(int x, int z, long salt) {
        if (z > -MarsTerrain.CAP_Z - 700) return null;
        double cell = 64;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        double[] out = null;
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 0x1CE, i, k);
                if (unit(s) > 0.45) continue;
                double px = (i + 0.2 + 0.6 * unit(s = mix(s))) * cell, pz = (k + 0.2 + 0.6 * unit(s = mix(s))) * cell;
                double dir = 2 * Math.PI * unit(s = mix(s)), cy = 76 + 8 * unit(s = mix(s));
                for (int l = -1; l <= 1; l++) {
                    long ls = mix(s ^ (l + 5));
                    double lx = px + l * 11 * Math.cos(dir), lz = pz + l * 11 * Math.sin(dir);
                    double rh = 7 + 5 * unit(ls), rv = 3 + 2.5 * unit(mix(ls)), ly = cy + 2 * (unit(mix(ls ^ 1)) - 0.5);
                    double d = Math.hypot(x - lx, z - lz);
                    if (d >= rh) continue;
                    double half = rv * Math.sqrt(1 - (d / rh) * (d / rh));
                    out = union(out, new double[] {ly - 0.6 * half, ly + half});
                }
            }
        }
        return out;
    }

    private static double[] union(double[] a, double[] b) {
        if (a == null) return b;
        if (b == null) return a;
        return new double[] {Math.min(a[0], b[0]), Math.max(a[1], b[1])};
    }
}
