package de.spacers.world;

import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.noise;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Plan of the hall of the god of the sea (docs/planeten/neptun-boss.md, Teil 13zz10), pure and the same in every world: a hall nobody built in the largest berg of all
 * ({@link NeptuneIce#HALL}), 70 blocks long and 34 high, between two rows of pillars that are frozen whirlpools; at its north end the throne under a shell of heavy ice, in the
 * south the gate under a crown of ice. x east, z south from the middle of the hall, y 0 is the first block over its floor.
 */
public final class ThroneHallLayout {
    public enum Kind {
        NONE, AIR, /** Hot ice. */ ICE, /** Heavy ice, which glimmers. */ HEAVY, PALE, DEEP, /** Shines once he is awake. */ LIGHT
    }

    /** y of the floor in the world. */
    public static final int LEVEL = NeptuneIce.HALL_Y - 17;
    /** Half the hall's length and width, its height. */
    public static final int LONG = 35, WIDE = 20, HIGH = 34;
    /** Where his feet stand before the throne: on its two steps. */
    public static final int FEET_Y = 2, FEET_Z = -21;
    /** The pillars: how far from the middle line, the z of the first pair, from one pair to the next, how many pairs; the thinnest and what the ends are thicker. */
    public static final double ROW = 12.5;
    public static final int FIRST = -15, NEXT = 10, PAIRS = 5;
    private static final double WAIST = 1.9, FLARE = 2.9;
    /** Rows of lights from the throne to the gate, and where in each they hang: x, y. */
    public static final int LIGHTS = 7;
    public static final int[][] LAMPS = {{0, 6}, {0, 16}, {0, 26}, {-8, 11}, {8, 11}, {-8, 21}, {8, 21}, {-17, 8}, {17, 8}};
    /** The gate: middle over the floor, half as wide as it is; it opens where the berg ends. */
    private static final double GATE_Y = 7.5, GATE_R = 6.5;
    static final int FRONT = front();
    /** All of it lies within these. */
    static final int REACH_X = 26, UP = 38, NORTH = -LONG - 3, SOUTH = FRONT + 8;
    private static final long SEED = 0x4E65707455L;

    private ThroneHallLayout() {}

    private static int front() {
        int z = LONG;
        while (NeptuneIce.HALL.at(0, GATE_Y - 17, z) != NeptuneIce.NONE) z++;
        return z;
    }

    static Kind kind(int x, int y, int z) {
        Kind k = throne(x, y, z);
        if (k != Kind.NONE) return k;
        if (!open(x, y, z)) return crown(x, y, z);
        k = pillar(x, y, z);
        if (k != Kind.NONE) return k;
        if (icicle(x, y, z)) return Kind.ICE;
        if (light(z) >= 0) for (int[] at : LAMPS) if (at[0] == x && at[1] == y) return Kind.LIGHT;
        return Kind.AIR;
    }

    /** Which row of lights hangs at z, counted from the throne; −1 none. */
    static int light(int z) {
        int i = z - lightZ(0);
        return i % 9 == 0 && i >= 0 && i < 9 * LIGHTS ? i / 9 : -1;
    }

    public static int lightZ(int row) {
        return -24 + 9 * row;
    }

    // ---------------------------------------------------------------- the hall

    /** How high the hall is over x/z, its rough ceiling left out; 0 and less outside. */
    private static double vault(double x, double z) {
        double end = Math.max(0, Math.abs(z) - LONG + 9) / 9, wide = WIDE * Math.sqrt(Math.max(0, 1 - end * end)), across = Math.abs(x) / Math.max(0.1, wide);
        return end >= 1 || across >= 1 ? 0 : 8 + (HIGH - 8) * Math.pow(1 - Math.pow(across, 2.2), 0.62);
    }

    /** Hall and gate, whatever stands in them. */
    static boolean open(int x, int y, int z) {
        if (y < 0) return false;
        double rough = noise(x / 5.0 + y / 7.0, z / 5.0 - y / 7.0, SEED);
        if (z >= LONG - 8 && z <= SOUTH) { // the gate widens outwards
            double r = GATE_R + 3 * smooth(FRONT - 9, FRONT + 2, z) + 0.7 * rough;
            if (Math.hypot(x, y - GATE_Y) < r) return true;
        }
        double high = vault(x, z) - 1.4 - 1.4 * rough;
        // the floor: ripples round his feet, frozen, and it climbs towards the walls
        double floor = 0.75 + 0.6 * Math.sin(Math.hypot(x, z - FEET_Z) / 1.9) + 4 * smooth(WIDE - 6, WIDE, Math.abs(x) + rough);
        return high > 8 - 1.4 * 2 && y < high && y >= Math.floor(floor);
    }

    /** Which pillar stands round x/z, two in each pair, the western first; −1 none near. */
    public static int column(double x, double z) {
        long pair = Math.round((z - FIRST) / NEXT);
        if (pair < 0 || pair >= PAIRS || Math.hypot(Math.abs(x) - ROW, z - FIRST - pair * NEXT) > WAIST + FLARE + 1) return -1;
        return (int) (2 * pair) + (x > 0 ? 1 : 0);
    }

    /** A frozen whirlpool: three strands wound round each other, narrow at the waist, wide where it meets floor and ceiling; the crest of one of them glimmers. */
    public static Kind pillar(int x, int y, int z) {
        int c = column(x, z);
        if (c < 0) return Kind.NONE;
        double dx = x - (c % 2 == 0 ? -ROW : ROW), dz = z - FIRST - c / 2 * NEXT, d = Math.hypot(dx, dz), turn = 0.17 * y * (c % 2 == 0 ? 1 : -1) + c;
        double end = Math.abs(2 * y / (vault(x, z) - 1) - 1), r = WAIST + FLARE * Math.pow(Math.min(1, end), 2.4);
        double a = Math.atan2(dz, dx) - turn, strand = Math.cos(3 * a);
        if (d >= r * (0.84 + 0.24 * strand)) return Kind.NONE;
        return strand < -0.45 ? Kind.DEEP : Math.cos(a) > 0.5 && strand > 0.1 ? Kind.HEAVY : Kind.ICE;
    }

    private static boolean icicle(int x, int y, int z) {
        double high = vault(x, z);
        if (high <= 0 || y < high - 12 || z < -22 || Math.abs(x) < 7 && z < 16) return false; // not where he walks
        int i = Math.floorDiv(x, 6), k = Math.floorDiv(z, 6);
        long h = hash(SEED, i, k);
        double px = 6 * i + 1 + 4 * unit(h = mix(h)), pz = 6 * k + 1 + 4 * unit(h = mix(h)), length = 3 + 8 * unit(h = mix(h)), r = 0.7 + 1.1 * unit(h = mix(h));
        return unit(mix(h)) < 0.6 && Math.hypot(x - px, z - pz) < r * (y - high + length) / length + 0.15;
    }

    // ---------------------------------------------------------------- the throne

    private static Kind throne(int x, int y, int z) {
        int ax = Math.abs(x);
        if (z > FEET_Z + 7 || z < -LONG || y < 0) return Kind.NONE;
        // two round steps
        double step = Math.hypot(x, (z - FEET_Z + 5) * 0.9);
        if (y < FEET_Y && step < 11 - 1.8 * y) return step > 10 - 1.8 * y ? Kind.HEAVY : Kind.PALE;
        int up = y - FEET_Y, back = z - FEET_Z; // from his feet: up, and behind him below 0
        if (up < 0) return Kind.NONE;
        if (ax <= 5 && back <= -3 && back >= -9 && up < 4) return back == -3 && (ax == 5 || up == 3) ? Kind.HEAVY : Kind.DEEP; // the seat
        if ((ax == 6 || ax == 7) && back <= -2 && back >= -9) { // its arms: rolled up in front like waves
            if (up < 7) return back == -2 && up > 4 || up == 6 ? Kind.HEAVY : back >= -3 || back <= -8 || up == 5 ? Kind.PALE : Kind.DEEP;
            if (up == 7 && back >= -4) return Kind.HEAVY;
        }
        // the back: a shell, its ribs of heavy ice, that curls forward at the rim
        double r = Math.hypot(x, up - 3), a = Math.atan2(x, up - 3), rib = Math.cos(11 * a), rim = 17.5 + 1.1 * rib - 3 * smooth(0.9, 2.1, Math.abs(a));
        if (Math.abs(a) < 2.1 && r < rim) {
            double at = -8 - 1.5 * smooth(2, 9, r) + 2.6 * smooth(9, 18, r);
            if (Math.abs(back - at) <= 1) return rib > 0.35 || r > rim - 1.2 ? Kind.HEAVY : rib > -0.4 ? Kind.ICE : Kind.DEEP;
        }
        return Kind.NONE;
    }

    // ---------------------------------------------------------------- the gate

    /** Round the gate a wreath of heavy ice, and seven spikes standing off from it like a crown. */
    private static Kind crown(int x, int y, int z) {
        double out = z - FRONT, r = Math.hypot(x, y - GATE_Y), a = Math.atan2(x, y - GATE_Y);
        if (out < -7 || out > 8 || y < 0) return Kind.NONE;
        if (Math.abs(out) < 1.6 && r < GATE_R + 5) return Kind.HEAVY;
        if (Math.abs(a) > 1.45) return Kind.NONE;
        double k = Math.rint(a / 0.42), off = a - 0.42 * k, along = r - GATE_R - 3, length = 17 - 2.6 * Math.abs(k);
        if (along < 0 || along > length) return Kind.NONE;
        double wide = 2.3 * (1 - along / length) + 0.3, lean = out - 0.28 * along;
        return Math.max(Math.abs(r * Math.sin(off)), Math.abs(lean)) < wide ? wide < 1.5 ? Kind.HEAVY : Kind.ICE : Kind.NONE;
    }
}
