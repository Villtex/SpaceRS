package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.noise;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

import java.util.ArrayList;
import java.util.List;

/**
 * The land on Uranus' core column by column (docs/planeten/uranus.md, "Gelände am Kern"): mirror-flat plains of black superionic ice,
 * dunes of diamond grit with mountains of leaning crystals standing out of them, folded ridges of dark rock run through by caves with
 * crystal walls, long branching rifts with lava at the bottom, and once, the scar of the impact that knocked the planet over. Pure
 * math, testable.
 */
public final class UranusTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10). */
    public static final int ICE = 0, DUNES = 1, RIDGES = 2, SCAR = 3;
    /** Middle of the impact scar, in the strip without wind at 20° south, its radius out to the last ring wall, and the level floor in the middle. */
    public static final int SCAR_X = 12_000, SCAR_Z = 6_100, SCAR_R = 1_500, SCAR_FLOOR = 38, ARENA = 180;
    /** Nothing on the core reaches above this, y ({@code UranusTerrainTest}). */
    public static final int HIGHEST = 200;
    /** The lava in every rift stands this high (first block above it); no land but the rifts lies so low. */
    public static final int LAVA = 23;
    private static final int RIFT_FLOOR = 19;
    private static final double PLAIN = 50;
    /** One crystal mountain at most in each square of so many blocks, and how far one reaches from its middle. */
    private static final double MOUNTAIN_CELL = 520, MOUNTAIN_REACH = 125;
    /** Pieces of the other planet's iron core in the scar: one at most per square, and the reach of the largest. */
    private static final double IRON_CELL = 84, IRON_REACH = 30;
    /**
     * Rocks and pieces of iron on the ice round the scar's middle, the only things there to hold on to (the boss tips the ground, {@code mob/Toppler}): x and z
     * from the middle, size. The same in every world.
     */
    public static final double[][] ROCKS = new double[14][];

    static {
        for (int i = 0; i < ROCKS.length; i++) {
            double a = i * 2.39996, r = 13 + 33 * Math.sqrt(i / (double) ROCKS.length);
            ROCKS[i] = new double[] {r * Math.cos(a), r * Math.sin(a), 4.6 + 1.2 * unit(mix(i + 11))};
        }
    }

    /** Ring walls of the scar: radius, height, half width. */
    private static final double[][] WALLS = {{560, 34, 60}, {930, 52, 80}, {1_370, 78, 105}};

    public enum Kind { AIR, ROCK, BAND, BLACK_ICE, GRIT, CRYSTAL, IRON, LAVA }

    /** The part of a leaning body (crystal, piece of iron) in one column: blocks whose middle lies between low and high. */
    record Span(double low, double high, Kind kind) {}

    /**
     * One column: ground up to {@code height}, its topmost {@code depth} blocks of {@code cover}, hollow from {@code caveLow} to
     * {@code caveHigh}, lava over it up to {@link #LAVA}, and the bodies that stand in it. {@code fold} shifts the bands of the rock.
     */
    public record Column(int height, int region, Kind cover, int depth, int caveLow, int caveHigh, double fold, long seed, List<Span> bodies) {
        public Kind at(int y) {
            for (Span s : bodies) if (y + 0.5 >= s.low && y + 0.5 < s.high) return s.kind;
            if (y >= height) return y < LAVA ? Kind.LAVA : Kind.AIR;
            if (y >= caveLow && y < caveHigh) return Kind.AIR;
            if (y >= height - depth) return cover;
            if (caveHigh > caveLow && y >= caveLow - 1 && y <= caveHigh && unit(hash(seed, y, 7)) < 0.4) return Kind.CRYSTAL;
            return Math.floorMod((int) Math.floor((y + fold) / 3), 5) == 0 ? Kind.BAND : Kind.ROCK;
        }

        /** The first block of air over everything. */
        public int top() {
            double top = Math.max(height, LAVA);
            for (Span s : bodies) top = Math.max(top, Math.round(s.high));
            return (int) top;
        }
    }

    private UranusTerrain() {}

    public static Column at(int x, int z, long salt) {
        double broad = PLAIN + 5 * fbm(x / 1_900.0, z / 1_900.0, 2, salt ^ 1);
        double land = fbm(x / 1_700.0, z / 1_700.0, 3, salt ^ 2) + 0.02 * noise(x / 40.0, z / 40.0, salt ^ 3);
        double scar = Math.hypot(x - SCAR_X, z - SCAR_Z);
        // 0 in the scar, whose own shapes rule there; what was thrown out ends in ragged tongues
        double wild = scar > SCAR_R + 1_100 ? 1 : smooth(SCAR_R + 150, SCAR_R + 650, scar - 420 * fbm(x / 210.0, z / 210.0, 3, salt ^ 35) * smooth(SCAR_R - 50, SCAR_R + 300, scar));
        double dunes = smooth(0.06, 0.14, land) * wild, ridges = smooth(-0.08, -0.2, land) * wild;

        double h = Math.round(broad); // the ice froze level: long flats with a step here and there
        Kind cover = Kind.BLACK_ICE;
        int depth = 6, region = ICE, caveLow = 0, caveHigh = 0;
        double fold = 0;
        if (ridges > 0) {
            double bend = x * 0.8 + z * 0.6 + 260 * fbm(x / 700.0, z / 700.0, 2, salt ^ 4);
            double crest = 0.5 + 0.5 * Math.cos(2 * Math.PI * bend / 120), high = 30 + 34 * fbm(x / 420.0, z / 420.0, 2, salt ^ 5);
            double rise = ridges * (Math.max(12, high) * crest * Math.sqrt(crest) + 3 * fbm(x / 18.0, z / 18.0, 2, salt ^ 6));
            fold = -0.75 * Math.max(12, high) * crest; // the layers were bent up with the ridge
            if (ridges > 0.3) region = RIDGES;
            if (ridges > 0.15) {
                cover = Kind.ROCK;
                depth = 0;
            }
            h = broad + rise;
            double off = Math.abs(noise(x / 64.0, z / 64.0, salt ^ 7) + 0.35 * noise(x / 23.0, z / 23.0, salt ^ 8)) / 0.13;
            if (off < 1 && rise > 5) { // a winding tunnel, its floor near that of the valleys, so it comes out on the flanks
                double half = 4.5 * Math.sqrt(1 - off * off), middle = broad + 5 + 3 * noise(x / 50.0, z / 50.0, salt ^ 9);
                caveLow = (int) Math.round(middle - half);
                caveHigh = (int) Math.round(middle + half * 1.4);
            }
        }
        if (land > -0.06 && wild > 0) { // grit: single barchans adrift on the ice, then a sea of dunes
            double drift = 1.4 * wild * Math.max(MarsTerrain.dunes(x, z, salt ^ 10) * dunes, MarsTerrain.barchans(x, z, salt ^ 11) * smooth(-0.06, 0.05, land)) + 1.5 * dunes;
            if (drift > 0.5) {
                h = broad + drift;
                cover = Kind.GRIT;
                depth = 3 + (int) drift;
            }
            if (dunes > 0.4) region = DUNES;
        }

        List<Span> bodies = new ArrayList<>(2);
        if (land > -0.06 && scar > SCAR_R + 300) {
            int cx = (int) Math.floor(x / MOUNTAIN_CELL), cz = (int) Math.floor(z / MOUNTAIN_CELL);
            for (int i = cx - 1; i <= cx + 1; i++) for (int k = cz - 1; k <= cz + 1; k++) {
                double mound = mountain(x, z, i, k, salt, bodies);
                if (mound > 0) {
                    h = Math.max(h, broad + mound);
                    cover = Kind.GRIT;
                    depth = 6;
                }
            }
        }
        if (wild < 1) {
            double[] s = scar(x, z, scar, salt);
            h = s[0] + (h - s[0]) * wild;
            if (wild < 0.5) {
                region = SCAR;
                boolean sheet = s[1] > 0.5; // what melted froze again between the walls
                cover = sheet ? Kind.BLACK_ICE : Kind.ROCK;
                depth = sheet ? 4 : 0;
                fold = 0.8 * h;
            }
            if (scar < SCAR_R && scar > ARENA) iron(x, z, h, salt, bodies);
            if (scar < 60) for (int i = 0; i < ROCKS.length; i++) lump(x, z, SCAR_X + ROCKS[i][0], SCAR_Z + ROCKS[i][1], ROCKS[i][2], mix(i + 5), SCAR_FLOOR + 0.8, i % 3 == 0 ? Kind.ROCK : Kind.IRON, bodies);
        }

        double rift = scar < SCAR_R + 100 ? ringRift(x, z, scar, salt) : wild < 0.5 ? 99 : rift(x, z, salt);
        if (rift < 9) { // 0 and less: the lava; then a steep wall
            double wall = smooth(0, 9, rift);
            h = RIFT_FLOOR + (h - RIFT_FLOOR) * Math.sqrt(wall);
            cover = Kind.ROCK;
            depth = 0;
            caveLow = caveHigh = 0;
        }
        int height = (int) Math.round(h);
        if (caveLow >= height) caveLow = caveHigh = 0;
        return new Column(height, region, cover, depth, caveLow, caveHigh, fold, hash(salt, x, z), bodies);
    }

    /**
     * Blocks from the edge of the lava of the nearest rift, negative over it. A rift follows a line on which a noise is zero, now wider, now
     * closed; side rifts, lines of a finer noise, run off it and close within 300 blocks.
     */
    static double rift(int x, int z, long salt) {
        double main = line(x, z, 1_500, salt ^ 20), wide = 5 + 9 * noise(x / 260.0, z / 260.0, salt ^ 21) + 1.5 * noise(x / 9.0, z / 9.0, salt ^ 22);
        double edge = wide <= 0 ? 99 : main - wide;
        if (main < 300) {
            double side = line(x, z, 460, salt ^ 23), narrow = 4.5 * (1 - main / 300) + 1.2 * noise(x / 9.0, z / 9.0, salt ^ 22) - 0.5;
            if (narrow > 0) edge = Math.min(edge, side - narrow);
        }
        return edge;
    }

    /** The same in the scar: broken rings of fire at the inner feet of its walls. */
    private static double ringRift(int x, int z, double r, long salt) {
        double wobble = wobble(x, z, r, salt), edge = 99;
        for (int i = 0; i < WALLS.length; i++) {
            double wide = 7 * fbm(x / 170.0, z / 170.0, 2, salt ^ 36 + i) + 1.2 * noise(x / 9.0, z / 9.0, salt ^ 22);
            if (wide > 0) edge = Math.min(edge, Math.abs(wobble - WALLS[i][0] + 0.95 * WALLS[i][2] + 12 * noise(x / 40.0, z / 40.0, salt ^ 37)) - wide);
        }
        return edge;
    }

    /** Distance from the scar's middle as its walls count it: not quite round. */
    private static double wobble(double x, double z, double r, long salt) {
        return r + 45 * fbm(x / 260, z / 260, 2, salt ^ 30) * smooth(ARENA, 500, r);
    }

    /** About how many blocks x/z is from the nearest line where a noise of that wavelength is zero. */
    private static double line(int x, int z, double wave, long salt) {
        double f = fbm(x / wave, z / wave, 3, salt);
        if (Math.abs(f) > 0.4) return 999; // far from one whatever the slope
        double dx = fbm((x + 4) / wave, z / wave, 3, salt) - f, dz = fbm(x / wave, (z + 4) / wave, 3, salt) - f;
        return Math.abs(f) / Math.max(1e-4, Math.hypot(dx, dz) / 4);
    }

    /** The crystals of cell i/k's mountain that stand in this column; returns the height of the heap of grit round their feet, 0 outside. */
    private static double mountain(int x, int z, int i, int k, long salt, List<Span> out) {
        long s = hash(salt ^ 0xD1A, i, k);
        if (unit(s) > 0.6) return 0;
        double cx = (i + 0.5 + 0.45 * (unit(s = mix(s)) - 0.5)) * MOUNTAIN_CELL, cz = (k + 0.5 + 0.45 * (unit(s = mix(s)) - 0.5)) * MOUNTAIN_CELL;
        double d = Math.hypot(x - cx, z - cz);
        if (d > MOUNTAIN_REACH || Math.hypot(cx - SCAR_X, cz - SCAR_Z) < SCAR_R + 500) return 0;
        if (fbm(cx / 1_700, cz / 1_700, 3, salt ^ 2) < 0.03 || rift((int) cx, (int) cz, salt) < 40) return 0;
        double base = PLAIN - 14, size = 0.55 + 0.45 * unit(s = mix(s));
        int count = 7 + (int) (7 * unit(s = mix(s)));
        for (int n = 0; n < count; n++) {
            double turn = 2 * Math.PI * (n * 0.381966 + 0.1 * unit(s = mix(s))), out1 = n == 0 ? 0 : (10 + 34 * Math.sqrt((double) n / count)) * size;
            double lean = n == 0 ? 0.08 * unit(s = mix(s)) : 0.16 + 0.5 * n / count + 0.12 * unit(s = mix(s));
            double length = (n == 0 ? 150 : 125 - 75.0 * n / count) * size * (0.85 + 0.15 * unit(s = mix(s))), r = (n == 0 ? 17 : 12 - 6.0 * n / count) * size + 1.5;
            crystal(x + 0.5, z + 0.5, cx + out1 * Math.cos(turn), base, cz + out1 * Math.sin(turn), turn, lean, length + 14, r, 6 * unit(s = mix(s)), out);
        }
        double mound = clamp(1 - d / (95 * size + 20));
        return 20 * size * mound * mound * (3 - 2 * mound) + 1.2 * mound * noise(x / 7.0, z / 7.0, salt ^ 12);
    }

    /**
     * A six-sided crystal with a pointed end: from x0/y0/z0, leaning by {@code lean} radians towards {@code turn}, {@code r} to its faces,
     * turned by {@code spin} about its length. A convex body is what lies behind all its faces, so a column cuts out one span.
     */
    private static void crystal(double x, double z, double x0, double y0, double z0, double turn, double lean, double length, double r, double spin, List<Span> out) {
        double ax = Math.sin(lean) * Math.cos(turn), ay = Math.cos(lean), az = Math.sin(lean) * Math.sin(turn);
        if (Math.hypot(x - x0 - ax * length / 2, z - z0 - az * length / 2) > Math.sin(lean) * length / 2 + 1.2 * r) return;
        // two directions square to the length
        double ux = ay * Math.cos(turn), uy = -Math.sin(lean), uz = ay * Math.sin(turn), vx = -Math.sin(turn), vz = Math.cos(turn);
        double[] cut = {-1e9, 1e9};
        for (int f = 0; f < 6; f++) {
            double a = spin + Math.PI / 3 * f, nx = ux * Math.cos(a) + vx * Math.sin(a), ny = uy * Math.cos(a), nz = uz * Math.cos(a) + vz * Math.sin(a);
            plane(cut, x - x0, z - z0, nx, ny, nz, r * (f % 2 == 0 ? 1 : 0.86));
            double tip = 0.42 + 0.1 * (f % 3), side = Math.sqrt(1 - tip * tip); // the faces of the point, not all as steep
            plane(cut, x - x0, z - z0, nx * side + ax * tip, ny * side + ay * tip, nz * side + az * tip, length * tip);
        }
        if (cut[1] - cut[0] > 0.5) out.add(new Span(y0 + Math.max(cut[0], -20), y0 + cut[1], Kind.CRYSTAL));
    }

    /** Narrows the span {low, high} of a column at x/z to what lies behind the face n·p = c. */
    private static void plane(double[] cut, double x, double z, double nx, double ny, double nz, double c) {
        double left = c - nx * x - nz * z;
        if (Math.abs(ny) < 1e-9) {
            if (left < 0) cut[1] = -1e9;
        } else if (ny > 0) cut[1] = Math.min(cut[1], left / ny);
        else cut[0] = Math.max(cut[0], left / ny);
    }

    /** The scar at {@code r} blocks from its middle: {height, 1 on a frozen sheet of melt}. */
    private static double[] scar(int x, int z, double r, long salt) {
        double a = Math.atan2(z - SCAR_Z, x - SCAR_X), wobble = wobble(x, z, r, salt);
        double floor = SCAR_FLOOR + 6 * smooth(700, 1_500, r), rise = 0;
        for (int i = 0; i < WALLS.length; i++) {
            double[] w = WALLS[i];
            double off = (wobble - w[0]) / w[2]; // steep towards the middle, a long back outwards
            double shape = off < 0 ? smooth(-0.6, 0, off) : smooth(1.8, 0, off);
            if (shape <= 0) continue;
            // burst: the wall stands in blocks, some thrown down to rubble
            double along = 5 + i * 3, broken = fbm(Math.cos(a) * along + 40 * i, Math.sin(a) * along, 2, salt ^ 31);
            rise = Math.max(rise, w[1] * shape * (0.18 + 0.82 * smooth(-0.28, 0.02, broken)) * (0.85 + 0.3 * noise(x / 28.0, z / 28.0, salt ^ 32)));
        }
        double rubble = 3.5 * Math.max(0, fbm(x / 26.0, z / 26.0, 3, salt ^ 33)) * smooth(ARENA, ARENA + 120, r);
        double blanket = 9 * smooth(SCAR_R + 700, SCAR_R - 100, r) * (0.5 + fbm(x / 60.0, z / 60.0, 3, salt ^ 34)) * smooth(1_100, 1_450, r); // what was thrown out
        boolean sheet = rise < 1 && rubble < 0.5 && r < 1_250;
        return new double[] {sheet ? floor : floor + rise + rubble + Math.max(0, blanket), sheet ? 1 : 0};
    }

    /**
     * Which way, radians, to tip the ground under someone at x/z (blocks from the scar's middle) who is to slide off about towards {@code away}: against the
     * rock they would reach soonest, else just away.
     */
    public static double slide(double x, double z, double away) {
        double best = 1e9, way = away;
        for (int k = -3; k <= 3; k++) {
            double a = away + k * Math.PI / 8, c = Math.cos(a), s = Math.sin(a);
            for (double[] rock : ROCKS) {
                double along = (rock[0] - x) * c + (rock[1] - z) * s, beside = Math.abs((rock[1] - z) * c - (rock[0] - x) * s);
                if (beside > rock[2] * 0.45 || along < 6 || along > 28 || along > best) continue;
                best = along;
                way = a;
            }
        }
        return way;
    }

    /** Pieces of iron, the core of the planet that struck: jagged lumps, half sunk into the ground; more and bigger ones near the middle. */
    private static void iron(int x, int z, double ground, long salt, List<Span> out) {
        int cx = (int) Math.floor(x / IRON_CELL), cz = (int) Math.floor(z / IRON_CELL);
        for (int i = cx - 1; i <= cx + 1; i++) for (int k = cz - 1; k <= cz + 1; k++) {
            long s = hash(salt ^ 0xFE, i, k);
            double px = (i + unit(mix(s ^ 1))) * IRON_CELL, pz = (k + unit(mix(s ^ 2))) * IRON_CELL, middle = Math.hypot(px - SCAR_X, pz - SCAR_Z);
            if (unit(s) > 0.75 - 0.4 * middle / SCAR_R || middle > SCAR_R - IRON_REACH || middle < ARENA + IRON_REACH) continue;
            double size = 4 + 24 * Math.pow(unit(mix(s ^ 3)), 2.5) * (1.2 - 0.6 * middle / SCAR_R);
            if (Math.hypot(x - px, z - pz) > size) continue;
            lump(x, z, px, pz, size, s, scarGround(px, pz, salt) + size * 0.2, Kind.IRON, out);
        }
    }

    /** A jagged piece with its middle at px/at/pz: what lies behind eleven faces that look every way. */
    private static void lump(int x, int z, double px, double pz, double size, long s, double at, Kind kind, List<Span> out) {
        if (Math.hypot(x - px, z - pz) > size) return;
        double[] cut = {-size, size};
        for (int f = 0; f < 11; f++) {
            long q = mix(s + 77 * f);
            double up = 2 * unit(q) - 1, turn = 2 * Math.PI * unit(mix(q)), side = Math.sqrt(1 - up * up);
            plane(cut, x + 0.5 - px, z + 0.5 - pz, side * Math.cos(turn), up, side * Math.sin(turn), size * (0.5 + 0.45 * unit(mix(q ^ 5))));
        }
        if (cut[1] - cut[0] > 0.5) out.add(new Span(at + cut[0], at + cut[1], kind));
    }

    private static double scarGround(double x, double z, long salt) {
        return scar((int) x, (int) z, Math.hypot(x - SCAR_X, z - SCAR_Z), salt)[0];
    }
}
