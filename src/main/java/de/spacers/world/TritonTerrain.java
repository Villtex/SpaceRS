package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.noise;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Triton column by column (docs/planeten/triton.md, "Gelände"): the south cap of nitrogen ice with windows of clear ice and the black fans of old
 * eruptions, all blown to the north-east from the vent at their tip ({@link TritonGeysers}); the kettles of the cantaloupe terrain, crossed by double
 * ridges; the plains of frozen lava round Leviathan Patera with its chains of pits; walled plains, dead flat. All named places lie where the
 * gazetteer (USGS) puts them. What Voyager 2 never saw is made up after Pluto, Triton's kin: blades of ice on the far side, polygons on the north cap.
 * North is -z, west -x, 2.18 blocks a kilometre. Pure math, testable.
 */
public final class TritonTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10). */
    public static final int CAP = 0, MELON = 1, PLAINS = 2, UNSEEN = 3;
    /** Height of the plains. */
    static final double PLAIN = 82;
    /** Salt of everything that is the same in every world. */
    static final long FIXED = 0x547269746F6EL;

    /** Leviathan Patera (17° N 28.5° E), Ruach (28° N 24° E) with Dilolo Patera in it, Tuonela (34° N 14.5° E). */
    static final double LEVIATHAN_X = 1_465, LEVIATHAN_Z = -874, LEVIATHAN_R = 87, RUACH_X = 1_233, RUACH_Z = -1_439, TUONELA_X = 745, TUONELA_Z = -1_747;
    /** Walled plains {x, z, half length, half width, turn, level of the floor}: Ruach, Tuonela, Ryugu, Sipapu. */
    static final double[][] WALLED = {{RUACH_X, RUACH_Z, 190, 184, 0, 75}, {TUONELA_X, TUONELA_Z, 435, 150, 0.2, 76}, {1_388, 257, 92, 80, 0.4, 77}, {1_850, 206, 86, 74, -0.3, 77}};
    /** Lone craters of collapse {x, z, radius, depth}: Dilolo, Kibu, Gandvik, Kasu. */
    private static final double[][] PATERAE = {{1_259, -1_336, 24, 14}, {2_210, -540, 36, 16}, {283, -1_439, 42, 15}, {719, -2_004, 38, 14}};
    /** Chains of pits {x, z, x, z}: Kraken Catena (12–15° N 32–40° E), Set Catena (22° N 33.5° E); a pit every {@link #PIT_STEP} blocks. */
    static final double[][] CHAINS = {{1_632, -617, 2_074, -788}, {1_560, -985, 1_884, -1_277}};
    static final double PIT_STEP = 45;
    /** Impact craters {x, z, radius}: Mazomba, Ravgga, Kurma, Ilomba, Vodyanoy, Tangaroa, Andvari, Cay, Xuuch, Unga. */
    static final double[][] CRATERS = {{3_263, 951, 30}, {3_674, 154, 20}, {3_135, 848, 16}, {2_929, 745, 17}, {1_465, 874, 16}, {3_366, 1_285, 16}, {1_747, -1_053, 14},
            {2_813, 316, 12}, {3_209, 330, 15}, {2_057, 56, 10}};
    /** Dark spots with a bright halo {x, z, radius}: Zin, Akupara, Viviane, Doro, Namazu, Kikimora, Rem. */
    static final double[][] SPOTS = {{3_494, 1_259, 109}, {3_655, 1_120, 58}, {3_238, 1_413, 109}, {1_876, 1_593, 70}, {1_629, 1_413, 58}, {719, 1_310, 74}, {4_008, 1_593, 88}, {3_880, 1_725, 48}, {-540, -668, 48}};
    private static final double HALO = 54;
    /** Double ridges {x, z, direction (radians, 0 east, turning north), half length, swing, wave length}: Slidr and Tano (they cross), Kormet, Ormet, Yasu, Ho, Lo, Ob, Leipter, Boynne, Vimur. */
    static final double[][] RIDGES = {{-514, -1_208, 1.95, 900, 40, 900}, {-1_182, -1_722, -0.28, 1_050, 45, 1_100}, {-1_259, -1_182, 0.5, 480, 30, 700}, {-1_182, -874, 1.2, 420, 30, 600}, {-668, -103, 1.75, 620, 35, 800},
            {-2_826, -103, 0.9, 700, 45, 900}, {-2_004, -195, 2.3, 560, 35, 700}, {-1_644, 308, 0.3, 520, 30, 800}, {462, -360, 1.1, 380, 25, 600}, {-514, 668, 0.7, 430, 30, 700}, {3_032, 565, 1.3, 300, 20, 500}};
    private static final double RIDGE = 12, RIDGE_APART = 11, RIDGE_WIDE = 25;
    /** Straight cracks {x, z, direction, half length, half width, depth}: Yenisey Fossa, the pairs of the Raz and Jumna Fossae. */
    static final double[][] CRACKS = {{2_888, -154, 1.13, 870, 5, 15}, {1_075, -430, 0.75, 175, 16, 9}, {1_140, -380, 0.75, 150, 14, 8}, {2_261, 694, 0.35, 326, 5, 9}, {2_268, 722, 0.35, 280, 4, 7}};
    /** Cells of the cantaloupe terrain (30 to 40 km), of the polygons on the north cap, and the way between two blades. */
    private static final double KETTLE_A = 88, KETTLE_B = 72, POLYGON = 150, BLADES = 30;

    /** The winter camp ({@link WinterCampLayout}): its anchor, the first air block over the ice levelled for it, and half the level ground's extent round its middle. */
    public static final int CAMP_X = 328, CAMP_Y = (int) PLAIN + 5, CAMP_Z = 2_380;
    private static final double CAMP_DX = 9, CAMP_DZ = 20, CAMP_HALF_X = 38, CAMP_HALF_Z = 44;

    /**
     * The horn on the side nobody has seen, where Neptune's son stands ({@code mob/SeaSon}): its middle, the first air block over its ice, radius of the round place in it. Just behind the
     * edge: the middle of Neptune stands 5° under the horizon there, his upper rim 8° over it, hidden by the blades until one rides a geyser.
     */
    public static final int HORN_X = -4_900, HORN_Y = (int) PLAIN + 3, HORN_Z = 300;
    public static final double HORN_IN = 22;
    /** Its wall winds outwards this far in so many turns; how high it is inside, and how much less with each turn; its ribs to a turn; thickness of the clear ice. */
    static final double HORN_OUT = 53, HORN_TURNS = 2.5, HORN_HIGH = 27, HORN_LESS = 7;
    private static final int RIBS = 18;
    public static final int HORN_ICE = 5;

    private TritonTerrain() {}

    /**
     * What lies on top: white nitrogen ice; clear nitrogen ice over dark ground; a dusting of soot on nitrogen ice; soot (tholin) on the ice; the
     * bare dirty water ice; frozen lava.
     */
    public enum Ground { NITROGEN, CLEAR, DUSTED, THOLIN, ICE, LAVA }

    /** One column: solid {@code y < height}, the top {@code cover} blocks of it {@code ground}. */
    public record Column(int height, int region, Ground ground, int cover) {}

    /** The land being built up, form after form. */
    private static final class Land {
        double h = PLAIN;
        int region = PLAINS;
        Ground ground = Ground.ICE;
        double cover;

        void lay(Ground g, double blocks) {
            ground = g;
            cover = blocks;
        }
    }

    public static Column at(int x, int z, long salt) {
        Land l = new Land();
        double broad = PLAIN + 5 * fbm(x / 900.0, z / 900.0, 2, salt ^ 1), grain = fbm(x / 22.0, z / 22.0, 2, salt ^ 2);
        double cap = cap(x, z), near = smooth(-4_850, -4_650, x + torn(z, x, 1)) * smooth(4_850, 4_650, x + torn(z, x, 2));
        double north = smooth(-2_430, -2_580, z + torn(x, z, 3)), east = near * smooth(560, 700, x + 0.6 * torn(z, x, 4));
        l.h = broad;
        if (cap >= 0) southCap(l, x, z, salt, broad, cap, grain);
        else if (north > 0.5) northCap(l, x, z, salt, broad, grain);
        else if (near < 0.5) farSide(l, x, z, salt, broad, grain);
        else if (east > 0.5) plains(l, x, z, salt, broad, grain);
        else {
            l.region = MELON;
            kettles(l, x, z, salt, grain, edge(near, north, 1 - east) * smooth(0, -90, cap));
        }
        for (double[] r : RIDGES) ridge(l, x, z, r, broad, grain);
        for (double[] s : SPOTS) spot(l, x, z, s, grain);
        for (double[] c : CRATERS) crater(l, x, z, c);
        for (double[] w : WALLED) walled(l, x, z, w, grain);
        for (double[] p : PATERAE) patera(l, x, z, p[0], p[1], p[2], p[3], grain);
        for (double[] c : CHAINS) chain(l, x, z, c, grain);
        for (double[] c : CRACKS) crack(l, x, z, c);
        camp(l, x, z);
        horn(l, x, z);
        TritonGeysers.Vent vent = TritonGeysers.ventOver(x, z);
        if (vent != null) vent(l, x, z, vent, grain);
        return new Column((int) Math.round(clamp(l.h / 300) * 300), l.region, l.ground, Math.max(0, (int) Math.round(l.cover)));
    }

    /** How far a border between two lands, running along {@code along}, wanders to its sides, blocks. */
    private static double torn(double along, double across, int which) {
        return 620 * fbm(along / 1_050.0, 10 * which + across / 2_600, 2, FIXED ^ 1) + 130 * fbm(along / 150.0, across / 150, 3, FIXED ^ 3 + which);
    }

    /** Full (1) inside its own land, nothing at its border: the forms run out there instead of breaking off. */
    private static double edge(double near, double north, double west) {
        return smooth(0.5, 1, near) * smooth(0.5, 0, north) * smooth(0.5, 1, west);
    }

    // --- the south cap ---

    /** Blocks inside the south cap, negative outside: it ends at about 22° S, in the east, where the dark spots lie, at 33° S. */
    static double cap(double x, double z) {
        return z - 1_130 - 560 * smooth(2_500, 3_100, x) * smooth(4_900, 4_300, x) - 480 * fbm(x / 700.0, z / 900.0, 3, FIXED ^ 4) - 20 * fbm(x / 40.0, z / 40.0, 2, FIXED ^ 5);
    }

    private static void southCap(Land l, int x, int z, long salt, double broad, double in, double grain) {
        double swell = broad + 6 * smooth(0, 45, in) + 5 * fbm(x / 330.0, z / 330.0, 2, salt ^ 3);
        l.region = CAP;
        double layer = fbm(x / 270.0, z / 270.0, 3, salt ^ 15); // sheets of frost lie one over the other, each with a small step at its edge
        swell += 2 * smooth(0.02, 0.035, layer) + 3 * smooth(0.2, 0.22, layer) + 2 * smooth(0.36, 0.375, layer);
        l.h = swell + 1.4 * fbm(x / 60.0, z / 60.0, 2, salt ^ 4);
        l.lay(Ground.NITROGEN, 4 + 7 * smooth(0, 60, in));
        double open = fbm(x / 120.0, z / 120.0, 3, salt ^ 5) - 0.36;
        if (open > 0 && in > 50) { // a window: the ice lies smooth as a pond, a little lower than round it
            l.h = Math.min(l.h, swell - 1);
            l.lay(Ground.CLEAR, 2 + 26 * Math.min(open, 0.2));
        }
        if (TritonGeysers.soot(x, z) * (0.75 + 0.6 * grain) > 0.22) l.lay(Ground.DUSTED, 1);
    }

    /** Level ground under the winter camp, plain nitrogen ice. */
    private static void camp(Land l, int x, int z) {
        double d = Math.hypot(Math.max(0, Math.abs(x - CAMP_X - CAMP_DX) - CAMP_HALF_X), Math.max(0, Math.abs(z - CAMP_Z - CAMP_DZ) - CAMP_HALF_Z));
        if (d > 34) return;
        l.h += (CAMP_Y - l.h) * smooth(34, 8, d);
        if (d < 14) l.lay(Ground.NITROGEN, 9);
    }

    /** One blade of ice wound up like a snail's shell, ribbed as an ammonite is; between its turns a way leads in from the east, narrower and narrower, to a round place of clear ice. */
    private static void horn(Land l, int x, int z) {
        double dx = x - HORN_X, dz = z - HORN_Z, r = Math.hypot(dx, dz);
        if (r > HORN_OUT + 40) return;
        l.h += (HORN_Y - l.h) * smooth(HORN_OUT + 38, HORN_OUT + 8, r);
        double grow = Math.log(HORN_OUT / HORN_IN) / HORN_TURNS, part = 0.5 + Math.atan2(dz, dx) / (2 * Math.PI);
        if (r < HORN_IN * Math.exp(grow * part)) l.lay(Ground.CLEAR, HORN_ICE);
        else if (r < HORN_OUT) l.lay(Ground.THOLIN, 1);
        for (double t = part; t < HORN_TURNS; t++) {
            double rib = 0.5 + 0.5 * Math.cos(2 * Math.PI * RIBS * t), thick = 1.5 + 0.35 * t + 0.6 * rib, off = Math.abs(r - HORN_IN * Math.exp(grow * t));
            if (off >= thick) continue;
            double high = (HORN_HIGH - HORN_LESS * t) * (0.86 + 0.14 * rib) * smooth(0, 0.03, t) * smooth(HORN_TURNS, HORN_TURNS - 0.12, t), rise = high * Math.sqrt(1 - off / thick);
            l.h = HORN_Y + rise;
            l.lay(rise > 0.6 * high ? Ground.NITROGEN : Ground.ICE, rise > 0.6 * high ? 3 : 0);
        }
    }

    /** The vent at the tip of a fan: a funnel one can climb, black, with a low rim of soot. */
    private static void vent(Land l, int x, int z, TritonGeysers.Vent v, double grain) {
        double d = Math.hypot(x - v.x(), z - v.z()), wide = v.r() * 2.6;
        if (d > wide + 9) return;
        double level = PLAIN + 5; // the same for all: gas and ground meet there
        double flat = smooth(wide + 9, wide, d);
        l.h += (level - l.h) * flat + 2.5 * smooth(wide + 7, wide + 1, d) * smooth(wide - 3, wide + 1, d);
        if (d < wide) l.h = Math.min(l.h, level - v.deep() * smooth(wide, v.r() * 0.7, d));
        if (d + 5 * grain < wide + 5) l.lay(Ground.THOLIN, 3);
    }

    // --- the cantaloupe terrain ---

    /** Distance from the border to the nearest other cell (0 there, about 0.5 in the middle) and the hash of the own cell, on rows of cells pushed out of line. */
    private static double[] cell(double p, double q, double loose, long salt) {
        int row = (int) Math.floor(q);
        double best = 9, next = 9, bx = 0, bz = 0, nx = 0, nz = 0;
        long own = 0;
        for (int j = row - 2; j <= row + 2; j++) {
            double shift = (j & 1) * 0.5;
            int col = (int) Math.floor(p - shift);
            for (int i = col - 1; i <= col + 1; i++) {
                long s = hash(salt, i, j);
                double cx = i + 0.5 + shift + loose * (unit(s) - 0.5), cz = j + 0.5 + loose * (unit(mix(s)) - 0.5), d = Math.hypot(p - cx, q - cz);
                if (d < best) {
                    next = best;
                    nx = bx;
                    nz = bz;
                    best = d;
                    bx = cx;
                    bz = cz;
                    own = s;
                } else if (d < next) {
                    next = d;
                    nx = cx;
                    nz = cz;
                }
            }
        }
        double gap = Math.hypot(nx - bx, nz - bz); // the middle line between the two
        return new double[] {(next * next - best * best) / (2 * gap), own >>> 12};
    }

    private static void kettles(Land l, int x, int z, long salt, double grain, double full) {
        double wx = x + 13 * fbm(x / 85.0, z / 85.0, 2, FIXED ^ 6), wz = z + 13 * fbm(x / 85.0, z / 85.0, 2, FIXED ^ 7), cos = Math.cos(0.42), sin = Math.sin(0.42);
        double[] c = cell((wx * cos + wz * sin) / KETTLE_A, (wz * cos - wx * sin) / KETTLE_B, 0.62, FIXED ^ 8);
        double in = c[0], deep = 15 + 7 * unit(mix((long) c[1]));
        double rim = 5 * smooth(0.12, 0.01, in) * (0.6 + 0.6 * noise(x / 26.0, z / 26.0, salt ^ 6));
        l.h += full * (rim - deep * smooth(0.05, 0.36, in)) + 1.2 * fbm(x / 34.0, z / 34.0, 2, salt ^ 7);
        if (in + 0.05 * grain < 0.055) l.lay(Ground.NITROGEN, 2); // frost on the walls between
        else if (in + 0.12 * grain > 0.4 && full > 0.3) l.lay(Ground.THOLIN, 2);
        else l.lay(Ground.ICE, 0);
    }

    /** A double ridge with a trough in the middle, straight over whatever lies there; it splits, narrows and ends. */
    private static void ridge(Land l, int x, int z, double[] r, double broad, double grain) {
        double cos = Math.cos(r[2]), sin = -Math.sin(r[2]), dx = x - r[0], dz = z - r[1], u = dx * cos + dz * sin, v = dz * cos - dx * sin;
        if (Math.abs(u) > r[3] || Math.abs(v) > r[4] + RIDGE_WIDE + 6) return;
        double off = Math.abs(v - r[4] * Math.sin(2 * Math.PI * u / r[5]) + 3 * fbm(u / 60.0, r[0], 2, FIXED ^ 9)), ends = smooth(r[3], r[3] - 90, Math.abs(u));
        if (off > RIDGE_WIDE) return;
        double crest = RIDGE * (0.75 + 0.35 * noise(u / 70.0, r[1], FIXED ^ 10)), profile = off < RIDGE_APART ? crest - (crest + 3) * smooth(RIDGE_APART, 1.5, off) : crest * smooth(RIDGE_WIDE, RIDGE_APART, off);
        double over = ends * smooth(RIDGE_WIDE, RIDGE_APART + 4, off);
        l.h += (broad + profile - l.h) * over;
        if (over < 0.3) return;
        if (Math.abs(off - RIDGE_APART) + 2 * grain < 5) l.lay(Ground.NITROGEN, 2);
        else if (off < 3) l.lay(Ground.THOLIN, 1);
        else l.lay(Ground.ICE, 0);
    }

    // --- the plains ---

    private static void plains(Land l, int x, int z, long salt, double broad, double grain) {
        double dx = (x - 1_950) / 1_080.0, dz = (z + 640) / 760.0;
        double lava = 1 - Math.hypot(dx, dz) + 0.16 * fbm(x / 260.0, z / 260.0, 3, FIXED ^ 11);
        if (lava > 0) { // Cipango Planum: thin sheets of lava one over the other, each with a rounded front
            double sheet = fbm(x / 430.0, z / 430.0, 3, salt ^ 8);
            l.h = broad + 3 * smooth(0, 0.02, lava) + 3 * smooth(0.02, 0.05, sheet) + 3 * smooth(0.3, 0.33, sheet) + 0.7 * fbm(x / 80.0, z / 80.0, 2, salt ^ 9);
            l.lay(Ground.LAVA, 6);
            double d = Math.hypot(x - LEVIATHAN_X, z - LEVIATHAN_Z);
            l.h += 9 * smooth(330, 95, d); // the shield of Leviathan
            if (d < LEVIATHAN_R + 14) leviathan(l, x, z, d, grain);
            return;
        }
        // hummocks and hollows, frosted where they are high
        double lump = fbm(x / 74.0, z / 74.0, 3, salt ^ 10);
        l.h = broad + 7 * lump * smooth(0, -0.06, lava) + 3 * fbm(x / 170.0, z / 170.0, 2, salt ^ 11);
        if (lump + 0.12 * grain > 0.02) l.lay(Ground.NITROGEN, 2);
        else if (lump + 0.15 * grain < -0.5) l.lay(Ground.THOLIN, 1);
        else l.lay(Ground.ICE, 0);
    }

    /** The great caldera: a ragged wall with a step in it, a glassy floor, and a hill of stiff lava in its south-east. */
    private static void leviathan(Land l, int x, int z, double d, double grain) {
        double in = LEVIATHAN_R + 9 * fbm(x / 34.0, z / 34.0, 2, FIXED ^ 12) - d;
        l.h -= 13 * smooth(0, 11, in) + 12 * smooth(20, 32, in);
        double hill = Math.hypot(x - LEVIATHAN_X - 30, z - LEVIATHAN_Z - 28) / 34;
        if (hill < 1 && in > 20) l.h += 19 * smooth(1, 0.25, hill + 0.12 * grain);
        if (in > 32 && hill > 1.1 && z < LEVIATHAN_Z) l.lay(Ground.CLEAR, 4);
    }

    /** A lake of lava that froze: a floor without a bump, two steps down from its shore. */
    private static void walled(Land l, int x, int z, double[] w, double grain) {
        double dx = x - w[0], dz = z - w[1];
        if (Math.abs(dx) > w[2] + 60 || Math.abs(dz) > w[2] + 60) return;
        double cos = Math.cos(w[4]), sin = Math.sin(w[4]), u = dx * cos - dz * sin, v = dz * cos + dx * sin;
        double in = (1 - Math.hypot(u / w[2], v / w[3])) * w[3] + 13 * fbm(x / 60.0, z / 60.0, 3, FIXED ^ 13);
        if (in < -14) return;
        double shore = w[5] + 13;
        l.h += (shore - l.h) * smooth(-14, 0, in);
        if (in < 0) return;
        l.h -= 6.5 * smooth(0, 7, in) + 6.5 * smooth(18, 25, in);
        l.lay(Ground.LAVA, 5);
        if (in > 26 && fbm(x / 70.0, z / 70.0, 2, FIXED ^ 14) + 0.15 * grain > 0.4) l.lay(Ground.CLEAR, 4);
    }

    private static void patera(Land l, int x, int z, double cx, double cz, double r, double deep, double grain) {
        double d = Math.hypot(x - cx, z - cz);
        if (d > r + 8) return;
        double in = r + 5 * noise(x / 13.0, z / 13.0, FIXED ^ 15) - d;
        if (in <= 0) return;
        l.h -= deep * smooth(0, 0.62 * r, in);
        l.lay(in > 0.62 * r ? Ground.THOLIN : Ground.LAVA, in > 0.62 * r ? 2 : 5);
    }

    /** Round pits in a row: the ground fell into a crack below. */
    private static void chain(Land l, int x, int z, double[] c, double grain) {
        double dx = c[2] - c[0], dz = c[3] - c[1], n = Math.hypot(dx, dz), u = ((x - c[0]) * dx + (z - c[1]) * dz) / n;
        int i = (int) Math.round(u / PIT_STEP);
        if (i < 0 || i > (int) (n / PIT_STEP)) return;
        double size = 10 + 4 * unit(hash(FIXED ^ 16, i, (long) c[0]));
        patera(l, x, z, c[0] + dx / n * i * PIT_STEP, c[1] + dz / n * i * PIT_STEP, size, size, grain);
    }

    /** A straight trough with sheer walls; at its ends and every 230 blocks, where a wall came down, one can walk in. */
    private static void crack(Land l, int x, int z, double[] c) {
        double cos = Math.cos(c[2]), sin = -Math.sin(c[2]), dx = x - c[0], dz = z - c[1], u = dx * cos + dz * sin, v = Math.abs(dz * cos - dx * sin);
        if (Math.abs(u) > c[3] || v > c[4] + 1) return;
        double fall = smooth(16, 30, Math.abs(Math.IEEEremainder(u + 60, 230))), deep = c[5] * smooth(c[3], c[3] - 45, Math.abs(u)) * (0.25 + 0.75 * fall);
        l.h -= deep * smooth(c[4] + 1, c[4] - 1.5, v);
        if (v < c[4] - 1) l.lay(Ground.ICE, 0);
    }

    private static void crater(Land l, int x, int z, double[] c) {
        double t = Math.hypot(x - c[0], z - c[1]) / c[2];
        if (t > 1.5) return;
        l.h += t < 1 ? 3 - (3 + Math.min(10, 0.36 * c[2])) * (1 - t * t) : 3 * smooth(1.5, 1, t);
        l.lay(t < 0.5 ? Ground.THOLIN : t > 0.85 ? Ground.NITROGEN : Ground.ICE, t < 0.85 && t >= 0.5 ? 0 : 2);
    }

    /** A dark spot of soot inside a blindingly white halo. */
    private static void spot(Land l, int x, int z, double[] s, double grain) {
        double d = Math.hypot(x - s[0], z - s[1]);
        if (d > s[2] + HALO + 40) return;
        double in = s[2] - d + 24 * fbm(x / 58.0, z / 58.0, 3, FIXED ^ 17);
        if (in < -HALO) return;
        l.h += 3 * smooth(-HALO, 12, in);
        if (in + 5 * grain > 0) l.lay(Ground.THOLIN, 2);
        else l.lay(Ground.NITROGEN, 3);
    }

    // --- what nobody has seen ---

    /** Polygons of nitrogen ice as on Pluto's Sputnik Planitia: it rises warm in the middle of each and sinks at the seams. */
    private static void northCap(Land l, int x, int z, long salt, double broad, double grain) {
        l.region = UNSEEN;
        double wx = x + 22 * fbm(x / 120.0, z / 120.0, 2, FIXED ^ 18), wz = z + 22 * fbm(x / 120.0, z / 120.0, 2, FIXED ^ 19);
        double in = cell(wx / POLYGON, wz / POLYGON, 0.7, FIXED ^ 20)[0];
        l.h = broad + 1 + 5 * smooth(0.02, 0.4, in) - 5 * smooth(0.045, 0.01, in) + 0.8 * fbm(x / 50.0, z / 50.0, 2, salt ^ 12);
        if (in < 0.028) l.lay(Ground.CLEAR, 5);
        else if (in + 0.03 * grain < 0.045) l.lay(Ground.DUSTED, 1);
        else l.lay(Ground.NITROGEN, 10);
    }

    /** Blades of ice as on Pluto's Tartarus Dorsa: thin fins, up to 46 blocks high, side by side for hundreds of blocks, with gaps to slip through. */
    private static void farSide(Land l, int x, int z, long salt, double broad, double grain) {
        l.region = UNSEEN;
        double wx = x + 70 * fbm(x / 420.0, z / 420.0, 2, FIXED ^ 21), wz = z + 70 * fbm(x / 420.0, z / 420.0, 2, FIXED ^ 22);
        double where = smooth(-0.12, 0.1, fbm(x / 760.0, z / 760.0, 2, FIXED ^ 23)) * smooth(4_700, 4_950, Math.abs(x)), across = (wx * 0.35 + wz * 0.94) / BLADES;
        int k = (int) Math.floor(across);
        double off = Math.abs(across - k - 0.5) * BLADES, along = wx * 0.94 - wz * 0.35;
        double high = where * clamp(1.5 * noise(along / 75.0, k * 3.7, FIXED ^ 24) + 0.45) * (30 + 16 * noise(along / 24.0, k * 5.1, FIXED ^ 25)), thick = 3.5 + 0.12 * high;
        l.h = broad + 2.5 * fbm(x / 70.0, z / 70.0, 2, salt ^ 13);
        if (high > 2 && off < thick) {
            double rise = high * Math.pow(1 - off / thick, 0.75);
            l.h += rise;
            l.lay(rise > 0.72 * high ? Ground.NITROGEN : Ground.ICE, rise > 0.72 * high ? 3 : 0);
        } else if (grain + 0.8 * fbm(x / 90.0, z / 90.0, 2, salt ^ 14) > -0.05) l.lay(Ground.NITROGEN, 2);
        else l.lay(Ground.ICE, 0);
    }
}
