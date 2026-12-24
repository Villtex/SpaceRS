package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.noise;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Titan column by column (docs/planeten/titan.md, "Gelände"): dark dunes for thousands of blocks along the equator that part round
 * hills of ice, the furrowed highland Xanadu with dry riverbeds, the three ridges of the Mithrim mountains, Doom Mons beside
 * the pit of Sotra Patera, two worn craters, and round the north pole black seas of methane, hundreds of steep-rimmed lakes and the
 * drowned canyons of Vid Flumina. The big forms lie at their real places in every world. North is -z, west -x. Pure math, testable.
 */
public final class TitanTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10). */
    public static final int PLAINS = 0, DUNES = 1, HIGHLANDS = 2, LAKES = 3;
    /** Level of the seas: methane fills y below it. */
    public static final int SEA = 63;
    /** Height of the plains, circumference. */
    private static final double PLAIN = 81, AROUND = 35_000;
    /** Salt of everything that is the same in every world. */
    private static final long FIXED = 0x546974616EL;

    /** Dune seas {x, z, half length, half width}: Shangri-La (10° S 165° W), Belet (5° S 255° W), and the sand round Selk. */
    private static final double[][] SANDS = {{-16_042, 972, 2_000, 1_050}, {10_208, 486, 2_400, 1_150}, {15_653, -681, 700, 420}};
    /** Xanadu (15° S 100° W): x, z, half length, half width. */
    static final double XANADU_X = -9_722, XANADU_Z = 1_458, XANADU_A = 2_600, XANADU_B = 1_600;
    /** Mithrim Montes (2° S 127° W): three ridges side by side, {z from the middle, x from the middle, half length, height}. */
    static final double MITHRIM_X = -12_347, MITHRIM_Z = 194;
    private static final double[][] RIDGES = {{-165, 60, 430, 96}, {0, -30, 520, 118}, {170, 90, 380, 90}};
    /** Doom Mons (15° S 40° W) and the pit of Sotra Patera at its foot: x, z, radius, height or depth. */
    static final double DOOM_X = -3_889, DOOM_Z = 1_458, DOOM_R = 105, DOOM_H = 72, SOTRA_X = -3_727, SOTRA_Z = 1_425, SOTRA_R = 64;
    /** Craters: Selk (7° N 199° W) and Menrva (20° N 87° W). */
    static final double SELK_X = 15_653, SELK_Z = -681, SELK_R = 95, MENRVA_X = -8_458, MENRVA_Z = -1_944, MENRVA_R = 425;
    /** Lobes of the seas {x, z, half length, half width}: Kraken Mare (68° N 310° W, five), Ligeia (79° N 248° W), Punga (85° N 339° W), Ontario Lacus (72° S 183° W, the last). */
    private static final double[][] SEAS = {{4_560, -7_080, 520, 400}, {5_080, -6_050, 640, 430}, {4_700, -6_580, 150, 330}, {5_730, -6_780, 260, 230}, {4_330, -5_900, 280, 180},
            {10_889, -7_680, 470, 400}, {2_042, -8_270, 400, 290}, {17_190, 7_000, 95, 250}};
    /** Vid Flumina: canyon pieces {x, z, half width, x, z, half width} from the Ligeia Mare up to the heads, where they run out narrow. */
    private static final double[][] VID = {{11_120, -7_540, 13, 11_330, -7_390, 12.5}, {11_330, -7_390, 12.5, 11_500, -7_200, 12}, {11_500, -7_200, 12, 11_730, -7_080, 11},
            {11_730, -7_080, 11, 11_910, -6_860, 10}, {11_910, -6_860, 10, 12_190, -6_740, 8}, {12_190, -6_740, 8, 12_420, -6_520, 3},
            {11_330, -7_390, 9, 11_230, -7_150, 8}, {11_230, -7_150, 8, 11_330, -6_880, 3}, {11_500, -7_200, 9, 11_700, -7_390, 8}, {11_700, -7_390, 8, 11_960, -7_490, 3},
            {11_730, -7_080, 8.5, 11_670, -6_830, 7.5}, {11_670, -6_830, 7.5, 11_790, -6_580, 3}, {11_910, -6_860, 8, 12_130, -6_980, 7.5}, {12_130, -6_980, 7.5, 12_340, -7_170, 3},
            {11_700, -7_390, 7, 11_760, -7_590, 3}, {11_670, -6_830, 7, 11_500, -6_690, 3}, {12_190, -6_740, 7, 12_440, -6_830, 3}, {11_230, -7_150, 7, 11_020, -7_010, 3}};
    /**
     * The harbour on the Ligeia Mare ({@link Harbour}), north of the mouth of Vid Flumina: a terrace at HARBOUR_Y (first air) cut into the cliffs, the sea falling
     * off steeply to the west of HARBOUR_X, a rock for the lighthouse at its north end.
     */
    public static final int HARBOUR_X = 11_232, HARBOUR_Z = -7_520, HARBOUR_Y = 67;
    /** Where the probe Huygens landed (10.3° S 192.3° W, {@link HuygensProbe}): a level plain of pebbles. */
    public static final int HUYGENS_X = 16_301, HUYGENS_Z = 996;
    /** Size of the terrace (inland, to each side), depth of the harbour, middle and height of the rock. */
    static final int TERRACE = 64, TERRACE_SIDE = 40, HARBOUR_DEEP = 32, ROCK_X = 5, ROCK_Z = -44, ROCK_UP = 10;
    /** Depth of the methane in the canyons. */
    private static final int STREAM = 4;
    private static final double HILL_CELL = 950, LAKE_CELL = 270, ISLE_CELL = 230;
    /** North of this the lakes begin, everywhere from {@link #LAKELAND}; in the south only their dry basins are left. */
    private static final double LAKE_EDGE = 4_700, LAKELAND = 6_000;

    private TitanTerrain() {}

    /** What lies on the ice rock: bright organic soil, dark organic sand, round ice pebbles, nothing, a frozen flow of clean ice. */
    public enum Ground { SOIL, SAND, PEBBLES, ROCK, FLOW }

    /** One column: solid {@code y < height}, the top {@code cover} blocks of it {@code ground}; methane above up to {@code y < level} ({@code level <= height}: dry). */
    public record Column(int height, int region, Ground ground, int cover, int level) {
        /** Top of ground or methane. */
        public int top() {
            return Math.max(height, level);
        }

        public boolean wet() {
            return level > height;
        }
    }

    /** The land being built up, form after form. */
    private static final class Land {
        double h;
        int region = PLAINS, level = Integer.MIN_VALUE;
        Ground ground = Ground.SOIL;
        double cover = 3;

        void lay(Ground g, double blocks) {
            ground = g;
            cover = blocks;
        }
    }

    public static Column at(int x, int z, long salt) {
        Land l = new Land();
        l.h = plain(x, z, salt) + 6 * fbm(x / 240.0, z / 240.0, 3, salt ^ 7) + 1.6 * fbm(x / 60.0, z / 60.0, 3, salt ^ 2);
        double grain = fbm(x / 24.0, z / 24.0, 2, salt ^ 3);
        if (grain + 0.6 * fbm(x / 210.0, z / 210.0, 2, salt ^ 4) > 0.5) l.lay(Ground.PEBBLES, 2);
        else if (fbm(x / 75.0, z / 17.0, 3, salt ^ 8) + 0.35 * grain > 0.42) l.lay(Ground.SAND, 1); // dark streaks blown over the plain

        double xanadu = xanadu(x, z), sand = Math.abs(z) < 3_600 ? sand(x, z, salt, xanadu) : 0;
        channels(l, x, z, salt, 1 - Math.max(xanadu, sand));
        if (Math.abs(z) < LAKE_EDGE) dunesAndHills(l, x, z, salt, grain, xanadu, sand);
        if (sand < 0.1 && unit(hash(salt ^ 9, x, z)) < 0.002) { // a boulder of ice lying about
            l.h += 1;
            l.lay(Ground.ROCK, 0);
        }
        if (xanadu > 0) xanadu(l, x, z, salt, grain, xanadu);
        mithrim(l, x, z);
        doom(l, x, z);
        crater(l, x, z, SELK_X, SELK_Z, SELK_R, 11, 15, true);
        crater(l, x, z, MENRVA_X, MENRVA_Z, MENRVA_R, 15, 11, false);
        if (Math.abs(z) > LAKE_EDGE - 500) poles(l, x, z, salt, grain);
        harbour(l, x, z);
        double probe = Math.hypot(x - HUYGENS_X, z - HUYGENS_Z), level = smooth(55, 24, probe);
        if (level > 0) l.h = l.h * (1 - level) + plain(HUYGENS_X, HUYGENS_Z, salt) * level;
        if (probe + 9 * grain < 34) l.lay(Ground.PEBBLES, 3);

        int height = (int) Math.round(Math.clamp(l.h, 5, 300));
        return new Column(height, l.region, l.ground, Math.max(0, (int) Math.round(l.cover)), l.level);
    }

    /** The plain without its small bumps; the level of the lakes hangs on it. */
    private static double plain(double x, double z, long salt) {
        return PLAIN + 7 * fbm(x / 1_700.0, z / 1_700.0, 2, salt ^ 1);
    }

    /** Dry riverbeds wandering over the plains, floored with ice pebbles. */
    private static void channels(Land l, int x, int z, long salt, double share) {
        double bed = Math.abs(fbm(x / 620.0, z / 620.0, 3, salt ^ 5)), where = share * smooth(0, 0.15, fbm(x / 1_500.0, z / 1_500.0, 2, salt ^ 6));
        double in = smooth(0.026, 0.012, bed) * where;
        l.h -= 5 * in;
        if (in > 0.6) l.lay(Ground.PEBBLES, 3);
    }

    // --- equator ---

    /** How far a place lies inside an oval, in blocks from its ragged edge (negative outside); x runs round the moon. */
    private static double oval(double[] o, double x, double z, double ragged, double size) {
        double dx = Math.IEEEremainder(x - o[0], AROUND), dz = z - o[1], r = Math.hypot(dx / o[2], dz / o[3]);
        return (1 - r) * Math.min(o[2], o[3]) + ragged * fbm(x / size, z / size, 3, FIXED ^ (long) o[0]);
    }

    /** Share of dune land here, 0 to 1: the named seas of sand, and patches of it along the whole equator but Xanadu. */
    private static double sand(double x, double z, long salt, double xanadu) {
        double in = smooth(0.12, 0.3, fbm(x / 1_600.0, z / 700.0, 3, salt ^ 11) + 0.1) * smooth(2_900, 2_000, Math.abs(z));
        for (double[] s : SANDS) in = Math.max(in, smooth(-120, 160, oval(s, x, z, 420, 700)));
        return in * smooth(0.25, 0, xanadu) * smooth(700, 1_000, Math.hypot(x - MITHRIM_X, 1.5 * (z - MITHRIM_Z))) * smooth(230, 420, Math.hypot(x - DOOM_X - 60, z - DOOM_Z));
    }

    /**
     * Dunes along the equator, 90 to 140 blocks from crest to crest, with bright ground between them, and hills of ice. Round a hill the crests
     * bend like streamlines round a stone and leave its lee (east) free of sand.
     */
    private static void dunesAndHills(Land l, int x, int z, long salt, double grain, double xanadu, double sand) {
        double flow = z, free = 1, rise = 0, apron = 0;
        int cx = (int) Math.floor(x / HILL_CELL), cz = (int) Math.floor(z / HILL_CELL);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 21, i, k);
                double size = unit(mix(s)), r = 42 + 85 * size * size, hx = (i + 0.2 + 0.6 * unit(mix(s ^ 1))) * HILL_CELL, hz = (k + 0.2 + 0.6 * unit(mix(s ^ 2))) * HILL_CELL;
                double dx = x - hx, dz = z - hz, d = Math.hypot(dx, dz);
                if (d > 6 * r || unit(s) > 0.55 || !hill(hx, hz, r)) continue;
                double wide = 1.35 * r, near = Math.max(d, wide);
                flow -= dz * wide * wide / (near * near) * smooth(6 * r, 3.5 * r, d);
                double lee = dx > 0 ? smooth(1.1 * r, 0.5 * r, Math.abs(dz)) * smooth(4.5 * r, 1.5 * r, dx) : 0;
                free = Math.min(free, smooth(1.05 * r, 1.7 * r, d) * (1 - 0.95 * lee));
                double body = d + 0.35 * r * fbm(x / 34.0, z / 34.0, 3, s);
                if (body < r) { // crags: ridged noise on a dome
                    double dome = 1 - body / r, crag = 1 - Math.abs(fbm(x / 26.0, z / 26.0, 3, s ^ 3));
                    rise = Math.max(rise, (0.45 + 0.25 * size) * r * Math.pow(dome, 0.8) * crag * crag);
                }
                apron = Math.max(apron, smooth(1.45 * r, r, body));
            }
        }
        if (sand > 0) {
            l.h -= 5 * sand;
            double p = (flow + 170 * fbm(x / 2_600.0, z / 900.0, 2, FIXED ^ 31) + 11 * noise(x / 150.0, z / 75.0, salt ^ 12) + 2.5 * noise(x / 38.0, z / 38.0, salt ^ 13)) / 116;
            double id = Math.floor(p), t = 1 - Math.abs(2 * (p - id) - 1); // 0 between two dunes, 1 on the crest
            double tall = (19.5 + 5.5 * noise(x / 420.0, id * 7.3, salt ^ 14)) * smooth(-0.75, -0.45, noise(x / 900.0, id * 3.7, salt ^ 15)); // some run out
            double u = clamp((t - 0.27) / 0.73), dune = tall * sand * free * (0.7 * u + 0.3 * u * u);
            l.h += dune;
            // a sheet of sand lies between most dunes too
            double sheet = sand * free + 0.5 * grain + 0.7 * fbm(x / 260.0, z / 130.0, 2, salt ^ 16);
            if (dune > 0.8 || sheet > 1.15) l.lay(Ground.SAND, dune + 2);
            if (sand > 0.5) l.region = DUNES;
        }
        if (rise > 1) {
            l.h += rise;
            l.lay(Ground.ROCK, 0);
            if (rise > 8) l.region = HIGHLANDS;
        } else if (apron > 0 && apron > 0.4 + grain && xanadu < 0.2) l.lay(Ground.PEBBLES, 2);
    }

    /** Whether a hill may stand here: clear of the other big forms. */
    private static boolean hill(double x, double z, double r) {
        return Math.abs(z) < LAKE_EDGE - 200 - 2 * r && xanadu(x, z) == 0 && Math.hypot(x - DOOM_X, z - DOOM_Z) > 700 && Math.hypot(x - MITHRIM_X, z - MITHRIM_Z) > 800
                && Math.hypot(x - SELK_X, z - SELK_Z) > 260 + r && Math.hypot(x - MENRVA_X, z - MENRVA_Z) > 560 + r;
    }

    private static double xanadu(double x, double z) {
        if (Math.abs(x - XANADU_X) > XANADU_A + 700 || Math.abs(z - XANADU_Z) > XANADU_B + 700) return 0;
        return smooth(-60, 260, oval(new double[] {XANADU_X, XANADU_Z, XANADU_A, XANADU_B}, x, z, 480, 800));
    }

    /** Xanadu: bright ridges between branching valleys, their flat floors dry riverbeds full of pebbles; gullies run down into them. */
    private static void xanadu(Land l, int x, int z, long salt, double grain, double share) {
        // turned out of the noise's own grid, whose straight lines would show in the valleys
        double wx = 0.82 * x - 0.57 * z + 60 * fbm(x / 170.0, z / 170.0, 3, salt ^ 41), wz = 0.57 * x + 0.82 * z + 60 * fbm(x / 170.0, z / 170.0, 3, salt ^ 42);
        double main = Math.abs(fbm(wx / 560, wz / 560, 3, salt ^ 43)), side = Math.abs(fbm(wz / 190, wx / 190, 3, salt ^ 44)), rill = Math.abs(fbm(wx / 62, wz / 62, 2, salt ^ 46));
        double off = smooth(0.02, 0.4, main), gully = Math.pow(Math.min(1, side / 0.6), 0.75), tall = 0.8 + 0.6 * fbm(x / 900.0, z / 900.0, 2, salt ^ 45);
        l.h += share * (3 + tall * off * (12 + 62 * gully + 20 * gully * Math.min(1, rill / 0.6)) + 3 * off * grain - 2 * smooth(0.03, 0.015, main));
        if (share < 0.3) return;
        l.region = HIGHLANDS;
        if (main < 0.03) l.lay(Ground.PEBBLES, 3);
        else if (side < 0.025 && off < 0.95) l.lay(Ground.PEBBLES, 2);
        else if (off * gully + 0.35 * rill + 0.35 * grain > 0.4) l.lay(Ground.ROCK, 0);
        else l.lay(Ground.SOIL, 2);
    }

    /** The Mithrim mountains: three long crests running east, gullied on both flanks. */
    private static void mithrim(Land l, int x, int z) {
        double dx = x - MITHRIM_X, dz = z - MITHRIM_Z;
        if (Math.abs(dx) > 750 || Math.abs(dz) > 420) return;
        double best = 0;
        for (double[] r : RIDGES) {
            double u = (dx - r[1]) / r[2], full = Math.sqrt(clamp(1 - u * u)); // lower and narrower towards both ends
            if (full == 0) continue;
            double bend = 34 * fbm(x / 210.0, r[0], 2, FIXED ^ 51), v = Math.abs(dz - r[0] - bend) / ((78 + 14 * noise(x / 90.0, r[0], FIXED ^ 52)) * (0.3 + 0.7 * full));
            if (v >= 1) continue;
            double crest = r[3] * Math.pow(full, 1.3) * (0.86 + 0.2 * fbm(x / 60.0, r[0], 3, FIXED ^ 53));
            double spur = Math.abs(fbm(x / 34.0, z / 110.0, 3, FIXED ^ 54)); // spurs run down across the ridge
            best = Math.max(best, crest * Math.pow(1 - v, 1.15) * (1 - 0.9 * spur * 4 * v * (1 - v)) * (1 - 0.12 * fbm(x / 13.0, z / 13.0, 2, FIXED ^ 55)));
        }
        l.h += best;
        if (best > 6) {
            l.region = HIGHLANDS;
            l.lay(Ground.ROCK, 0);
        } else if (best > 1) l.lay(Ground.PEBBLES, 3);
    }

    /** Doom Mons, perhaps a volcano of ice: the mountain, frozen flows down its sides and over the plain, and the pit beside it. */
    private static void doom(Land l, int x, int z) {
        double dx = x - DOOM_X, dz = z - DOOM_Z, d = Math.hypot(dx, dz);
        if (d > 900) return;
        double ragged = 12 * fbm(x / 40.0, z / 40.0, 3, FIXED ^ 61), body = (d + ragged) / DOOM_R;
        if (body < 1) {
            double cone = Math.pow(1 - body, 1.1), top = smooth(0.17, 0.05, body); // a small crater on the summit
            l.h += DOOM_H * 1.06 * (cone - 0.16 * top) + 4 * fbm(x / 14.0, z / 14.0, 2, FIXED ^ 62) * smooth(1, 0.7, body);
            l.region = HIGHLANDS;
            l.lay(Ground.ROCK, 0);
        }
        long s = FIXED ^ 63;
        for (int n = 0; n < 5; n++) { // out over the plain to the north and west, away from the pit
            double a = -2.4 + 0.62 * (n - 2) + 0.25 * unit(s = mix(s)), len = 330 + 480 * unit(s = mix(s)), half = 17 + 16 * unit(s = mix(s)), bend = 2 * Math.PI * unit(s = mix(s));
            double u = dx * Math.cos(a) + dz * Math.sin(a), v = dz * Math.cos(a) - dx * Math.sin(a), way = u / len;
            if (u < 0.45 * DOOM_R || way >= 1) continue;
            double wide = half * (0.45 + 1.9 * way) * Math.sqrt(1 - way * way * way) * (1 + 0.75 * fbm(x / 44.0, z / 44.0, 3, s));
            double off = Math.abs(v - 0.06 * len * (Math.sin(bend + 5 * way) - Math.sin(bend)));
            if (off >= wide) continue;
            l.h += 4 * smooth(0, 5, wide - off) + 0.8 * fbm(x / 9.0, z / 9.0, 2, s ^ 1); // wrinkled like a lava flow
            l.lay(Ground.FLOW, 4);
            break;
        }
        double pit = Math.hypot(x - SOTRA_X, z - SOTRA_Z) + 0.6 * ragged;
        if (pit < SOTRA_R + 10) {
            // no steeper: a fall does not hurt here, but one has to get out again
            double down = smooth(SOTRA_R, 0.06 * SOTRA_R, pit), rim = 4 * Math.exp(-Math.pow((pit - SOTRA_R - 2) / 5, 2));
            l.h = Math.max(l.h, PLAIN - 6) * (1 - down) + (PLAIN - 70) * down + rim;
            l.region = HIGHLANDS;
            if (down > 0.02 && down < 0.96) l.lay(Ground.ROCK, 0);
            else if (down >= 0.96) l.lay(Ground.PEBBLES, 3);
        }
    }

    /** A crater worn down by rain: a broken rim round a flat floor, drifted full of sand or cut by a riverbed. */
    private static void crater(Land l, int x, int z, double cx, double cz, double r, double rim, double deep, boolean sandy) {
        double d = Math.hypot(x - cx, z - cz);
        if (d > 1.7 * r) return;
        long s = FIXED ^ (long) cx;
        double a = Math.atan2(z - cz, x - cx), t = (d + 0.07 * r * fbm(x / (0.4 * r), z / (0.4 * r), 3, s)) / r;
        double worn = 0.55 + 0.45 * smooth(-0.25, 0.25, fbm(Math.cos(a) * 2.2, Math.sin(a) * 2.2, 3, s ^ 1)); // the rim is gone in places
        double in = smooth(1, 0.8, t), wall = t < 1 ? smooth(0.78, 1, t) : Math.pow(clamp((1.65 - t) / 0.65), 2.2);
        l.h = l.h * (1 - in) + (PLAIN - deep + (sandy ? 10 : 5) * Math.abs(fbm(x / 60.0, z / 25.0, 2, s ^ 2))) * in; // low drifts instead of dunes
        l.h += rim * worn * wall;
        if (in > 0.6) l.lay(sandy ? Ground.SAND : fbm(x / 130.0, z / 130.0, 3, s ^ 3) > 0.12 ? Ground.SAND : Ground.SOIL, 4);
        else if (wall * worn > 0.55) l.lay(fbm(x / 30.0, z / 30.0, 2, s ^ 4) > 0.15 ? Ground.PEBBLES : Ground.ROCK, 2);
        if (wall * worn > 0.6 || in > 0.5) l.region = PLAINS;
    }

    // --- poles ---

    /** The lake lands: seas, lakes and canyons in the north; in the south only the Ontario Lacus and basins long dry. */
    private static void poles(Land l, int x, int z, long salt, double grain) {
        if (z < 0 && z < -LAKE_EDGE - 300 + 300 * fbm(x / 700.0, z / 700.0, 2, salt ^ 71) || z > LAKELAND) l.region = LAKES;
        double sea = sea(x, z), edge = canyon(x, z);
        l.h += plateau(edge);
        if (sea < -40 && edge > 90) lakes(l, x, z, salt);
        boolean mare = z < 0;
        double steep = smooth(-0.1, 0.25, fbm(x / 330.0, z / 330.0, 2, FIXED ^ 72)); // cliffs on some shores, beaches on others
        double coast = Math.min(mare ? 190 - 165 * steep : 260, edge < 400 ? 60 : 1_000);
        if (sea > -coast) {
            double up = smooth(0, coast, -sea);
            l.level = Integer.MIN_VALUE;
            if (sea <= 0) {
                l.h = Math.max(SEA, SEA + 0.6 + (l.h - SEA) * up);
                if (up < 0.12) l.lay(grain > -0.1 ? Ground.PEBBLES : Ground.SOIL, 3);
                else if (steep > 0.75 && mare && up < 0.95) l.lay(Ground.ROCK, 0);
            } else {
                double deep = mare ? 1.2 + 0.09 * Math.min(sea, 25) + 31 * smooth(10, 230, sea) : 1 + 6 * smooth(0, 90, sea);
                l.h = Math.min(SEA - 1, SEA - deep + 1.5 * grain);
                l.level = SEA;
                l.lay(sea < 14 ? Ground.PEBBLES : Ground.SAND, 3);
            }
        }
        if (edge < 6 && sea <= 0) cut(l, x, z, edge);
    }

    /** A canyon with sheer walls: methane along the middle, a strip of pebbles beside it, and the narrow heads climbing out to the plateau. */
    private static void cut(Land l, int x, int z, double edge) {
        double half = canyonWidth(x, z), low = smooth(3.2, 7, half), floor = SEA - STREAM + 5 * smooth(-half * 0.55, -1, edge + 1.5 * noise(x / 13.0, z / 13.0, FIXED ^ 82));
        floor = l.h * (1 - low) + floor * low;
        double wall = smooth(0, 3, edge + noise(x / 6.0, z / 6.0, FIXED ^ 83));
        double h = Math.min(l.h, floor + (l.h - floor) * wall);
        if (h < floor + 0.5) l.lay(Ground.PEBBLES, 2);
        else l.lay(Ground.ROCK, 0);
        l.h = h;
        l.level = Math.round(h) < SEA ? SEA : Integer.MIN_VALUE;
    }

    /** Room for the harbour: see {@link #HARBOUR_X}. */
    private static void harbour(Land l, int x, int z) {
        int a = x - HARBOUR_X, b = z - HARBOUR_Z;
        if (a < -110 || a > TERRACE + 30 || Math.abs(b) > 80) return;
        double wavy = 4 * fbm(x / 15.0, z / 15.0, 2, FIXED ^ 86), ragged = 9 * fbm(x / 37.0, z / 37.0, 3, FIXED ^ 87);
        boolean land = a >= 0;
        double in = land ? smooth(12, 0, Math.hypot(Math.max(0, a - TERRACE + 20), Math.max(0, Math.abs(b) - TERRACE_SIDE + 20)) - 20 + Math.max(0, ragged))
                : smooth(26, 0, Math.hypot(Math.max(0, -a - 60), Math.max(0, Math.abs(b) - TERRACE_SIDE + 16)) - 20 + ragged);
        double was = l.level > Math.round(l.h) ? Math.min(l.h, SEA - 1) : l.h;
        if (in > 0) {
            double h = was * (1 - in) + (land ? HARBOUR_Y : SEA - 1.5 - (HARBOUR_DEEP - 1.5) * smooth(3, 50, -a)) * in;
            l.lay(land ? in > 0.97 ? Math.floorMod(Math.round(wavy), 3) == 0 ? Ground.PEBBLES : Ground.SOIL : Ground.ROCK : in > 0.9 ? Ground.PEBBLES : Ground.ROCK, in > 0.9 ? 3 : 0);
            l.h = h;
        }
        double rock = Math.hypot(a - ROCK_X, b - ROCK_Z) + 0.5 * wavy;
        if (rock < 19) {
            double top = HARBOUR_Y + ROCK_UP, up = smooth(18, 9.5, rock);
            l.h = Math.max(l.h, l.h * (1 - up) + top * up);
            if (up > 0.05) l.lay(Ground.ROCK, 0);
        }
        if (in > 0 || rock < 19) l.level = Math.round(l.h) < SEA ? SEA : Integer.MIN_VALUE;
    }

    /** How far inside the nearest sea, in blocks from its shore; negative on land. Islands and narrows come from its ragged shore. */
    static double sea(double x, double z) {
        double best = -10_000;
        for (int i = 0; i < SEAS.length; i++) {
            double[] s = SEAS[i];
            double dx = x - s[0], dz = z - s[1], r = Math.hypot(dx / s[2], dz / s[3]);
            best = Math.max(best, (1 - r) * Math.min(s[2], s[3]));
        }
        if (best < -470) return best;
        boolean ontario = z > 0;
        best = best + (ontario ? 35 : 190) * fbm(x / 340.0, z / 340.0, 3, FIXED ^ 73) + (ontario ? 6 : 75) * fbm(x / 105.0, z / 105.0, 4, FIXED ^ 74);
        return best > 0 && !ontario ? Math.min(best, island(x, z)) : best;
    }

    /** Blocks from the shore of the island in this cell of the sea, if there is one: negative on it. */
    private static double island(double x, double z) {
        double i = Math.floor(x / ISLE_CELL), k = Math.floor(z / ISLE_CELL);
        long s = hash(FIXED ^ 85, (long) i, (long) k);
        if (unit(s) > 0.45) return 10_000;
        double size = unit(mix(s ^ 1)), r = 14 + 46 * size * size, room = 1.5 * r / ISLE_CELL;
        double dx = x - (i + room + (1 - 2 * room) * unit(mix(s ^ 2))) * ISLE_CELL, dz = z - (k + room + (1 - 2 * room) * unit(mix(s ^ 3))) * ISLE_CELL;
        return Math.hypot(dx, dz) - r + 0.45 * r * fbm(x / 28, z / 28, 3, s);
    }

    /** Blocks to the edge of the nearest canyon, negative inside it; a big number far from Vid Flumina. */
    public static double canyon(double x, double z) {
        return nearest(x, z, false);
    }

    /** How much the land rises towards a canyon {@code edge} blocks away. */
    private static double plateau(double edge) {
        return 24 * smooth(560, 170, edge);
    }

    private static double canyonWidth(double x, double z) {
        return nearest(x, z, true);
    }

    private static double nearest(double x, double z, boolean width) {
        if (x < 10_300 || x > 13_100 || z < -8_300 || z > -5_900) return 10_000;
        double px = x + 26 * noise(x / 95.0, z / 95.0, FIXED ^ 75) + 5 * noise(x / 24.0, z / 24.0, FIXED ^ 76), pz = z + 26 * noise(x / 95.0, z / 95.0, FIXED ^ 77) + 5 * noise(x / 24.0, z / 24.0, FIXED ^ 78);
        double best = 10_000, half = 0;
        for (double[] v : VID) {
            double ax = v[3] - v[0], az = v[4] - v[1], t = clamp(((px - v[0]) * ax + (pz - v[1]) * az) / (ax * ax + az * az));
            double w = v[2] + (v[5] - v[2]) * t, edge = Math.hypot(px - v[0] - t * ax, pz - v[1] - t * az) - w;
            if (edge < best) {
                best = edge;
                half = w;
            }
        }
        return width ? half : best;
    }

    /** Small lakes: sunk into the plain behind a raised rim, with steep walls, each at a level of its own; some, and all in the south, are dry. */
    private static void lakes(Land l, int x, int z, long salt) {
        int cx = (int) Math.floor(x / LAKE_CELL), cz = (int) Math.floor(z / LAKE_CELL);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 81, i, k);
                double size = unit(mix(s ^ 1)), r = 18 + 72 * Math.pow(size, 1.5), room = (r + 16) / LAKE_CELL;
                double px = (i + room + (1 - 2 * room) * unit(mix(s ^ 2))) * LAKE_CELL, pz = (k + room + (1 - 2 * room) * unit(mix(s ^ 3))) * LAKE_CELL;
                double chance = (pz < 0 ? 0.85 : 0.3) * smooth(LAKE_EDGE, LAKELAND, Math.abs(pz)), d = Math.hypot(x - px, z - pz);
                if (d > r + 16 || unit(s) > chance || sea(px, pz) > -1.2 * r - 320 || canyon(px, pz) < r + 130) continue;
                double in = 0.86 * r - d + 0.3 * r * fbm(x / (0.8 * r), z / (0.8 * r), 3, s ^ 4);
                in = Math.min(in, r + 6 - d); // stays inside its cell
                if (in < -14) return;
                int level = (int) Math.round(plain(px, pz, salt) + plateau(canyon(px, pz)) - 7 - 7 * unit(mix(s ^ 5)));
                // on one side the wall gives way to a beach: nobody can swim in methane, that is the way out
                double way = Math.abs(Math.IEEEremainder(Math.atan2(z - pz, x - px) - 2 * Math.PI * unit(mix(s ^ 8)), 2 * Math.PI)), beach = smooth(0.9, 0.5, way);
                double rim = (3 + 3 * unit(mix(s ^ 6))) * Math.exp(-Math.pow((in + 5) / 4.5, 2)) * (1 - beach);
                if (in <= 0) {
                    l.h = Math.max(l.h + rim, level + 1);
                    if (rim > 1.5) l.lay(Ground.ROCK, 0);
                    return;
                }
                double wall = smooth(0, 5 + (0.72 * r - 5) * beach, in), floor = level - 2 - (3 + 0.12 * r) * smooth(3, 0.5 * r + 3, in);
                l.h = (l.h + rim) * (1 - wall) + floor * wall;
                boolean dry = z > 0 || unit(mix(s ^ 7)) < 0.2;
                l.level = dry ? Integer.MIN_VALUE : level;
                if (wall >= 1) l.lay(dry ? Ground.SOIL : Ground.SAND, 3);
                else if (beach > 0.5) l.lay(Ground.PEBBLES, 2);
                else l.lay(Ground.ROCK, 0);
                return;
            }
        }
    }
}
