package de.spacers.world;

import static de.spacers.world.JupiterArt.crosses;
import static de.spacers.world.JupiterArt.hash;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Plan of the ghost ship in the eye of Neptune's dark spot (docs/planeten/neptun-bauwerke.md, Teil 13zz8), pure: a long, dark three-master with torn sun sails.
 * u to the bow, w to starboard, y 0 are the planks of the main deck. Aft the cabin under the quarterdeck with the helm on it, below deck the berths and stores,
 * in the bilge the engines, the tanks and room for ballast ({@link #BALLAST}). The one light is the lantern over the stern.
 */
public final class GhostShipLayout {
    public enum Kind {
        NONE, AIR, HULL, WALE, KEEL, PLANK, RAIL, POST, WINDOW, STEP_AFT, STEP_FORE, LADDER, MAST, YARD, ROPE, SAIL, SEAM, STRAND, STRAND_TIP, CASE, LIGHT, HELM, NAV,
        TABLE, MUG, STOOL_A, STOOL_B, STOOL_C, LOG, BED_FOOT, BED_HEAD, CHEST_CABIN, CHEST_HOLD, BARREL, SHELF, CARPET, DOOR_LOWER, DOOR_UPPER, ENGINE_DOWN, ENGINE_AFT, ENGINE_FORE, ENGINE_PORT, ENGINE_STARBOARD, TANK, WHEEL
    }

    public static final int FORE = 31, AFT = -25, DOWN = 9, UP = 31, SIDE = 13;
    /** Length of the hull from the middle, its greatest half width, its depth. */
    private static final double LONG = 22.5, WIDE = 5.6, DEEP = 8.4;
    /** The quarterdeck: planks at y POOP from its fore edge back; the forecastle's at y HEAD from there on. */
    static final int POOP = 4, POOP_U = -12, HEAD = 2, HEAD_U = 15, LOWER = -4;
    /** Foot of each mast, its top, and how far each of its three yards reaches. */
    private static final int[][] MASTS = {{11, 26, 11, 9, 6}, {0, 30, 12, 10, 7}, {-13, 24, 9, 7, 5}};
    /** Where the lift engines sit in the keel: rows at ±ROW, so many, this far apart; the ones that push on and back lie level with the ship's balance. */
    private static final int ROW = 1, LIFT = 13, APART = 2, LIFT_U = -14, PUSH_Y = 1;
    /** Middle of the lift, u; the height the engines for driving push at. */
    public static final double LIFT_AT = LIFT_U + APART * (LIFT - 1) / 2.0, PUSH_AT = PUSH_Y;
    /** Cells of the bilge that may be filled to balance the ship ({@link #trim}): u, y, w. */
    public static final List<int[]> BALLAST = new ArrayList<>();
    /** What can go into them, kg, and one that stays empty. */
    public static final double[] WEIGHTS = {0, 100, 600, 2_900, 7_800};
    /** Where a shroud hangs among the sails: its lower edge, before the lowest sail of each mast. */
    public static final int[][] SHROUDS = {{15, 5, 5}, {4, 6, -6}, {-9, 7, 3}};
    /** The lantern over the stern: its middle. */
    public static final int[] LANTERN = {-24, 9, 0}, HELM = {-16, POOP + 1, 0}, LOG = {-19, 1, 3};

    /** The cloth of each sail by its number: rows from its yard down, across from one end to the other. */
    private static final Map<Integer, boolean[][]> CLOTH = new HashMap<>();

    static {
        for (int u = -17; u <= 13; u++) for (int w = -3; w <= 3; w++) if (Math.abs(u - LIFT_AT) > 3 && u != 6 && kind(u, -5, w) == Kind.AIR) BALLAST.add(new int[] {u, -5, w});
    }

    private GhostShipLayout() {}

    /** Half the hull's width at u along the deck: full amidships, a broad stern, drawn in to a sharp bow. */
    private static double beam(double u) {
        double t = u / LONG;
        return t < -0.2 ? WIDE * (1 - 0.45 * Math.pow((-0.2 - t) / 0.8, 2)) : t < 0.25 ? WIDE : t >= 1 ? 0 : WIDE * Math.pow(1 - Math.pow((t - 0.25) / 0.75, 2.2), 0.8);
    }

    /** Height of the planking's edge at u. */
    private static int edge(int u) {
        return u <= POOP_U ? POOP : u >= HEAD_U ? HEAD : 0;
    }

    /** Whether the hull, thinner all round by {@code in}, holds the place. */
    private static boolean hull(double u, double y, double w, double in) {
        double depth = Math.max(0, -y), keel = DEEP - 3.2 * Math.pow(Math.max(0, u / LONG), 4) - 2.2 * Math.pow(Math.max(0, -u / LONG), 6) - in;
        double along = u > 0 ? u - 0.32 * depth * u / LONG * -1 : u - 0.1 * depth; // the stem slants, the stern less
        if (depth > keel || u < -LONG + in || along > LONG - in) return false;
        return Math.abs(w) <= beam(along) * Math.pow(1 - Math.pow(depth / (keel + 0.4), 2.6), 0.55) - in;
    }

    public static Kind kind(int u, int y, int w) {
        Kind k = fittings(u, y, w);
        if (k == Kind.NONE) k = body(u, y, w);
        return k != Kind.NONE ? k : rig(u, y, w);
    }

    /**
     * What to put into each cell of {@link #BALLAST} (an index of {@link #WEIGHTS}) so that the ship hangs level on its engines and does not pitch when it drives:
     * {@code u} and {@code w} are how far its weight pulls to the bow and to starboard of the lift, {@code y} up over the driving engines, kg·m. Its wheels hold about
     * twenty times more of the latter.
     */
    public static int[] trim(double u, double y, double w) {
        return trim(BALLAST, LIFT_AT, PUSH_AT, u, y, w);
    }

    /** The same for any ship: {@code cells} that may be filled, where its lift and its driving engines are. */
    public static int[] trim(List<int[]> cells, double liftAt, double pushAt, double u, double y, double w) {
        int[] in = new int[cells.size()];
        double off = Math.hypot(u, w) + 0.05 * Math.abs(y);
        while (true) {
            int cell = -1, load = 0;
            double best = off - 1, nu = 0, ny = 0, nw = 0;
            for (int c = 0; c < in.length; c++)
                for (int k = 1; k < WEIGHTS.length && in[c] == 0; k++) {
                    int[] at = cells.get(c);
                    double au = u + WEIGHTS[k] * (at[0] - liftAt), ay = y + WEIGHTS[k] * (at[1] - pushAt), aw = w + WEIGHTS[k] * at[2], a = Math.hypot(au, aw) + 0.05 * Math.abs(ay);
                    if (a >= best) continue;
                    best = a;
                    cell = c;
                    load = k;
                    nu = au;
                    ny = ay;
                    nw = aw;
                }
            if (cell < 0) return in;
            in[cell] = load;
            off = best;
            u = nu;
            y = ny;
            w = nw;
        }
    }

    // ---------------------------------------------------------------- hull and decks

    /** Whether the shrouds of a mast come down here. */
    private static boolean shrouds(int u) {
        for (int[] m : MASTS) if (u == m[0] - 1) return true;
        return false;
    }

    private static Kind body(int u, int y, int w) {
        int edge = edge(u), a = Math.abs(w);
        if (y > edge + 1 || y < -DOWN) return Kind.NONE;
        boolean in = hull(u, Math.min(y, 0), w, 0), inner = hull(u, Math.min(y, 0), w, 1);
        if (y < -4 && a == 0 && u > -21 && u < 17 && !hull(u, y, 0, 0) && hull(u, y + 1, 0, 0)) return Kind.KEEL;
        if (!in) return Kind.NONE;
        if (y == edge + 1) return inner && hull(u - 1, 0, w, 1) && hull(u + 1, 0, w, 1) ? Kind.NONE : shrouds(u) || u >= POOP_U && u <= HEAD_U && Math.floorMod(u, 4) == 0 ? Kind.POST : Kind.RAIL;
        if (!inner) {
            if (y >= 1 && y <= 3 && u < POOP_U) return y == 2 && (u == -22 && a != 2 || u != -22 && Math.floorMod(u, 3) == 0) ? Kind.WINDOW : y == 1 ? Kind.WALE : Kind.HULL;
            return y == 0 || y == -3 ? Kind.WALE : Kind.HULL;
        }
        if (y == edge) return a <= 1 && (u == 5 || u == 6) ? Kind.AIR : Kind.PLANK; // the hatch
        if (y > 0) return u == POOP_U || u == HEAD_U ? Kind.HULL : Kind.AIR; // the walls of cabin and forecastle
        if (y == 0) return Kind.PLANK;
        return y == LOWER && !(a <= 1 && u == 2) ? Kind.PLANK : Kind.AIR;
    }

    // ---------------------------------------------------------------- what stands in it

    private static Kind fittings(int u, int y, int w) {
        int a = Math.abs(w);
        // the engines: two rows beside the keel and every other place in it, six under the stern windows, one ahead, one to each side; the tanks between the wheels that turn so long a ship
        if (a <= ROW && u >= LIFT_U && u < LIFT_U + LIFT * APART && Math.floorMod(u - LIFT_U, a == 0 ? 2 * APART : APART) == 0) {
            if (!hull(u, y, w, 0) && hull(u, y + 1, w, 0)) return Kind.ENGINE_DOWN; // where the keel would be
        }
        if (y == PUSH_Y && u == -23 && a >= 1 && a <= 3) return Kind.ENGINE_AFT;
        if (y == PUSH_Y && w == 0 && u > 0 && !hull(u, 0, 0, 0) && hull(u - 1, 0, 0, 0)) return Kind.ENGINE_FORE;
        if (y == PUSH_Y && u == (int) LIFT_AT && a > 3 && !hull(u, 0, w, 0) && hull(u, 0, w - Integer.signum(w), 0)) return w < 0 ? Kind.ENGINE_PORT : Kind.ENGINE_STARBOARD; // like guns over the rail
        if (y >= -6 && y <= -5 && w == 0 && Math.abs(u - LIFT_AT) <= 1) return Kind.TANK;
        if (y == -5 && a == 1 && Math.abs(u - LIFT_AT) <= 3) return Kind.WHEEL;
        // steps from the main deck up to the quarterdeck and the forecastle, a ladder through the hatch
        if (a >= 3 && a <= 4 && y >= 1 && y <= POOP && u == POOP_U + 1 + POOP - y) return Kind.STEP_AFT;
        if (a >= 2 && a <= 3 && y >= 1 && y <= HEAD && u == HEAD_U - 1 - HEAD + y) return Kind.STEP_FORE;
        if (u == 6 && w == 0 && y >= LOWER + 1 && y <= 0) return Kind.LADDER;
        if (u == 7 && w == 0 && y >= LOWER + 1 && y < 0) return Kind.PLANK;
        if (u == POOP_U && w == 0 && y >= 1 && y <= 2) return y == 1 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
        // the helm, the lantern over the stern
        if (u == HELM[0] && y == HELM[1] && w == 0) return Kind.HELM;
        if (u == HELM[0] + 1 && y == HELM[1] && w == 2) return Kind.NAV;
        int du = u - LANTERN[0], dy = y - LANTERN[1], s = Math.max(Math.abs(du), a);
        if (du == 0 && w == 0 && dy == 0) return Kind.LIGHT;
        if (s <= 1 && Math.abs(dy) <= 1 && (dy != 0 || Math.abs(du) + a == 2)) return Kind.CASE;
        if (s <= 1 && dy == 0) return Kind.WINDOW;
        if (du == 1 && w == 0 && y > POOP && dy < -1) return Kind.POST;
        if (du == 0 && w == 0 && dy == 2) return Kind.CASE;
        // the cabin: the table is laid for three
        if (y == 1 && w >= -1 && w <= 1 && u == -17) return Kind.TABLE;
        if (y == 2 && w >= -1 && w <= 1 && u == -17) return Kind.MUG;
        if (y == 1 && u == -16 && a == 1) return w < 0 ? Kind.STOOL_A : Kind.STOOL_C;
        if (y == 1 && u == -18 && w == 0) return Kind.STOOL_B;
        if (y == 1 && w == 3 && u == LOG[0]) return Kind.LOG;
        if (y == 1 && w == -3 && u == -20) return Kind.CHEST_CABIN;
        if (y == 1 && w == -3 && (u == -18 || u == -17)) return u == -18 ? Kind.BED_HEAD : Kind.BED_FOOT;
        if (y <= 2 && y >= 1 && w == 3 && (u == -17 || u == -16)) return Kind.SHELF;
        if (y == 1 && a <= 1 && u >= -15 && u <= -14) return Kind.CARPET;
        // below deck: three berths, stores
        if (y == LOWER + 1 && w == -3 && u <= 3 && u >= -6 && Math.floorMod(u, 3) != 2) return Math.floorMod(u, 3) == 0 ? Kind.BED_HEAD : Kind.BED_FOOT;
        if (y == LOWER + 1 && w == 3 && (u == -4 || u == 0)) return Kind.CHEST_HOLD;
        if (w >= 2 && w <= 3 && (y == LOWER + 1 && u >= 9 && u <= 13 || y == LOWER + 2 && u >= 10 && u <= 12 && w == 3)) return Kind.BARREL;
        if (w <= -2 && w >= -3 && y == LOWER + 1 && u >= 8 && u <= 11 && hash(5, u, y, w, 1) < 0.7) return Kind.BARREL;
        return Kind.NONE;
    }

    // ---------------------------------------------------------------- masts, yards, sails

    private static int yard(int top, int i) {
        return top - 3 - 7 * (2 - i);
    }

    private static Kind rig(int u, int y, int w) {
        if (crosses(u, y, w, new double[] {17, HEAD + 0.5, 0}, new double[] {30, HEAD + 6.5, 0})) return Kind.YARD; // the bowsprit
        for (int[] m : MASTS) {
            int foot = edge(m[0]);
            if (u == m[0] && w == 0 && y > foot && y <= m[1]) return Kind.MAST;
            if (u == m[0] && Math.abs(w) <= 1 && y == m[1] - 9) return Kind.PLANK; // the top
            for (int i = 0; i < 3; i++) {
                int at = yard(m[1], i), half = m[2 + i];
                if (u == m[0] + 1 && y == at && Math.abs(w) <= half) return Kind.YARD;
                if (i == 0 && u == m[0] + 1 && Math.abs(w) == half && y < at && y >= at - 3) return y == at - 3 ? Kind.STRAND_TIP : Kind.STRAND;
                Kind k = sail(u - m[0] - 1, at - y, w, half, i == 0 ? at - foot - 5 : 7, m[0] + 31 * i);
                if (k != Kind.NONE) return k;
            }
        }
        // the stays to the masts' tops and between them
        double[][] line = {{29, HEAD + 6, MASTS[0][0], MASTS[0][1]}, {MASTS[0][0], MASTS[0][1], MASTS[1][0], MASTS[1][1]}, {MASTS[1][0], MASTS[1][1], MASTS[2][0], MASTS[2][1]}, {MASTS[2][0], MASTS[2][1], -22, POOP + 1}};
        if (w == 0) for (double[] l : line) if (crosses(u, y, 0, new double[] {l[0], l[1] + 0.5, 0}, new double[] {l[2], l[3] + 0.5, 0})) return Kind.ROPE;
        for (int[] m : MASTS) // shrouds to either side
            for (int s = -1; s <= 1; s += 2) if (u == m[0] - 1 && w * s > 0 && y > edge(u) + 1 && crosses(u, y, w, new double[] {u, edge(u) + 1.5, s * (beam(u) - 0.5)}, new double[] {u, m[1] - 9.5, s})) return Kind.ROPE;
        return Kind.NONE;
    }

    /** One sail, {@code d} blocks under its yard, filled by a wind that is not there. */
    private static Kind sail(int du, int d, int w, int half, int high, int salt) {
        double s = (double) w / (half + 0.5);
        if (d < 1 || d > high || Math.abs(w) > half || du != (int) Math.round(2.4 * (1 - s * s) * Math.sin(Math.PI * d / (high + 1.0)))) return Kind.NONE;
        return !CLOTH.computeIfAbsent(salt, n -> cloth(half, high, n))[d][w + half] ? Kind.NONE : Math.floorMod(w, 4) == 2 ? Kind.SEAM : Kind.SAIL;
    }

    /** What is left of a sail: rags of different length, with holes eaten into them; whatever hangs on nothing has gone. */
    private static boolean[][] cloth(int half, int high, int salt) {
        boolean[][] out = new boolean[high + 1][2 * half + 1];
        for (int d = 1; d <= high; d++)
            for (int w = -half; w <= half; w++) {
                double s = (double) w / (half + 0.5), rag = high * (0.62 + 0.55 * hash(77, Math.floorDiv(w, 2), salt, 0, 3) + 0.12 * hash(77, w, salt, 1, 3) - 0.35 * Math.pow(Math.max(0, s), 3));
                boolean there = d <= rag && (d == 1 || out[d - 1][w + half] || w > -half && out[d - 1][w + half - 1] || w < half && out[d - 1][w + half + 1]);
                for (int i = 0; i < 2; i++) { // two holes in each, longer than wide
                    double hw = (2 * hash(78, salt, i, 0, 4) - 1) * half * 0.7, hd = high * (0.35 + 0.4 * hash(78, salt, i, 1, 4)), wide = 1 + 1.6 * hash(78, salt, i, 2, 4);
                    there &= Math.hypot((w - hw) / wide, (d - hd) / (1.6 * wide)) >= 1;
                }
                out[d][w + half] = there;
            }
        return out;
    }
}
