package de.spacers.world;

import static de.spacers.world.JupiterArt.crosses;
import static de.spacers.world.JupiterArt.hash;

import java.util.Random;

/**
 * Plan of the diamond catcher on Uranus' core (docs/planeten/uranus-bauwerke.md, Teil 13zz2), pure: five huge cups on curved stems, all leaning the same
 * way like the planet, that catch the diamond rain and lead it down into a round mill on stilts over a crack of lava. One stem is kinked, its
 * cup lies in the dunes. +u points to the black ice (two electrodes stand in a pool of it), −u to the landing pad with the little gantry, the pressure
 * sphere to live in stands at +w. Without power the cups are closed; the console opens them one {@link #stage} after the other. y 0 is the first
 * block of air over the ground.
 */
public final class CatcherLayout implements JupiterArt.Plan {
    static final int REACH = 70, DOWN = 9, UP = 106;
    /** The mill: walls at R, one walks on its floor at y FLOOR, the walls are WALL high. */
    static final int R = 12, FLOOR = 6, WALL = 5;
    /** The pressure sphere: middle, air within AIR, hull to HULL. */
    static final int SPHERE_W = 22, SPHERE_Y = 8;
    private static final double AIR = 5.05, HULL = 6.1;
    /** The pad: rows of rails at ±RAIL_W from RAIL_U back to RAIL_END, the gantry's controller before the row at −w. */
    static final int RAIL_W = 9, RAIL_U = -31, RAIL_END = -49, PAD_U = -27, PAD_END = -52, PAD_W = 11;
    /** Console, the chest the mill fills, the generator in the sphere's floor, the electrodes in the ice (u, ±w; the ice under them at y −1). */
    public static final int[] CONSOLE = {9, FLOOR, 0}, YIELD = {0, FLOOR, 6}, GENERATOR = {3, FLOOR - 1, SPHERE_W}, ELECTRODE = {26, -1, 3};
    /** Cups that still stand, how far one goes from closed to open, and the stages all of them take, each starting two after the last. */
    public static final int CUPS = 4, OPEN = 6, STAGES = OPEN + 2 * (CUPS - 1);
    /** Radius of each open cup and the height of its rim, blocks, and how far from the mill its foot stands. */
    private static final int[][] SIZE = {{13, 45, 38}, {15, 60, 40}, {17, 78, 33}, {20, 96, 25}};
    /** All cups lean this far, radians, towards +u and −w. */
    private static final double LEAN = Math.toRadians(17), TOWARDS = Math.toRadians(-40);
    private static final int STEPS = 48;

    private final long seed;
    private final Cup[] cups = new Cup[CUPS];
    private final byte[] cells = new byte[(2 * REACH + 1) * (2 * REACH + 1) * (DOWN + UP + 1)];
    private static final JupiterArt[] ARTS = JupiterArt.values();

    /** A cup: foot, axis, two directions square to it, open radius, ribs. */
    private record Cup(double[] foot, double[] axis, double[] e1, double[] e2, double radius, int ribs, int salt) {
        /** Farthest from its foot any stage reaches. */
        double reach() {
            return 1.45 * radius;
        }

        /** The cell seen from the cup: {along the axis, off it, angle}. */
        double[] local(double u, double y, double w) {
            double du = u - foot[0], dy = y - foot[1], dw = w - foot[2];
            double h = du * axis[0] + dy * axis[1] + dw * axis[2], a = du * e1[0] + dy * e1[1] + dw * e1[2], b = du * e2[0] + dy * e2[1] + dw * e2[2];
            return new double[] {h, Math.hypot(a, b), Math.atan2(b, a)};
        }
    }

    private static volatile CatcherLayout last;

    /** The plan of {@code seed}; the last one is kept, since every chunk and the console ask for it again. */
    public static CatcherLayout of(long seed) {
        CatcherLayout plan = last;
        if (plan == null || plan.seed != seed) last = plan = new CatcherLayout(seed);
        return plan;
    }

    private CatcherLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed);
        double[] angles = {-100, 32, -38, 88}; // the pad lies at 180°, the kinked stem at 138°
        for (int i = 0; i < CUPS; i++) {
            double a = Math.toRadians(angles[i] + 14 * (r.nextDouble() - 0.5)), far = SIZE[i][2] + 6 * (r.nextDouble() - 0.5), radius = SIZE[i][0];
            double[] axis = axis(LEAN + 0.08 * (r.nextDouble() - 0.5), TOWARDS);
            double[] foot = {far * Math.cos(a), SIZE[i][1] - 0.95 * radius + 5 * (r.nextDouble() - 0.5), far * Math.sin(a)};
            cups[i] = cup(foot, axis, radius, 8 + i, i);
        }
        ground();
        for (Cup c : cups) stem(c, a -> 2.4 - 0.7 * a);
        fallen(Math.toRadians(138 + 10 * (r.nextDouble() - 0.5)));
        mill();
        sphere();
        electrodes();
        pad();
        for (Cup c : cups) {
            pistil(c);
            each(c, (u, y, w) -> {
                if (block(u, y, w) == JupiterArt.NONE && petal(c, u, y, w, 0)) set(u, y, w, art(c, u, y, w, 0));
            });
        }
    }

    /** A stalk in the middle of the cup with a head of bulbs: with power the cup glows from inside. */
    private void pistil(Cup c) {
        double long0 = 0.42 * c.radius;
        double[] tip = {c.foot[0] + long0 * c.axis[0], c.foot[1] + long0 * c.axis[1], c.foot[2] + long0 * c.axis[2]};
        box(Math.min(c.foot[0], tip[0]) - 1, Math.max(c.foot[0], tip[0]) + 1, c.foot[1], tip[1], Math.min(c.foot[2], tip[2]) - 1, Math.max(c.foot[2], tip[2]) + 1, (u, y, w) -> {
            if (block(u, y, w) == JupiterArt.NONE && crosses(u, y, w, c.foot, tip)) set(u, y, w, JupiterArt.CONDUCTOR);
        });
        ball(tip[0], tip[1] + 0.5, tip[2], 1.2, JupiterArt.LAMP);
    }

    private static Cup cup(double[] foot, double[] axis, double radius, int ribs, int salt) {
        double[] e1 = cross(axis, Math.abs(axis[1]) > 0.9 ? new double[] {1, 0, 0} : new double[] {0, 1, 0});
        double len = Math.sqrt(e1[0] * e1[0] + e1[1] * e1[1] + e1[2] * e1[2]);
        for (int i = 0; i < 3; i++) e1[i] /= len;
        return new Cup(foot, axis, e1, cross(axis, e1), radius, ribs, salt);
    }

    private static double[] axis(double lean, double towards) {
        return new double[] {Math.sin(lean) * Math.cos(towards), Math.cos(lean), Math.sin(lean) * Math.sin(towards)};
    }

    private static double[] cross(double[] a, double[] b) {
        return new double[] {a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0]};
    }

    private static int index(int u, int y, int w) {
        return ((u + REACH) * (2 * REACH + 1) + w + REACH) * (DOWN + UP + 1) + y + DOWN;
    }

    private static boolean inside(int u, int y, int w) {
        return Math.abs(u) <= REACH && Math.abs(w) <= REACH && y >= -DOWN && y <= UP;
    }

    @Override
    public JupiterArt block(int u, int y, int w) {
        return inside(u, y, w) ? ARTS[cells[index(u, y, w)]] : JupiterArt.NONE;
    }

    /** Nothing built there yet, whether the ground was cut away or not. */
    private boolean clear(int u, int y, int w) {
        JupiterArt a = block(u, y, w);
        return a == JupiterArt.NONE || a == JupiterArt.AIR;
    }

    private void set(int u, int y, int w, JupiterArt a) {
        if (inside(u, y, w)) cells[index(u, y, w)] = (byte) a.ordinal();
    }

    interface Cell {
        void at(int u, int y, int w);
    }

    private static void box(double u0, double u1, double y0, double y1, double w0, double w1, Cell cell) {
        for (int u = (int) Math.floor(u0); u <= Math.ceil(u1); u++)
            for (int y = (int) Math.floor(y0); y <= Math.ceil(y1); y++)
                for (int w = (int) Math.floor(w0); w <= Math.ceil(w1); w++) cell.at(u, y, w);
    }

    private static void each(Cup c, Cell cell) {
        double r = c.reach();
        box(c.foot[0] - r, c.foot[0] + r, c.foot[1] - r, c.foot[1] + r, c.foot[2] - r, c.foot[2] + r, cell);
    }

    private void ball(double u, double y, double w, double r, JupiterArt a) {
        box(u - r, u + r, y - r - 1, y + r, w - r, w + r, (i, j, k) -> {
            if (Math.sqrt((i - u) * (i - u) + (j + 0.5 - y) * (j + 0.5 - y) + (k - w) * (k - w)) <= r) set(i, j, k, a);
        });
    }

    // ---------------------------------------------------------------- the cups

    /** Outline of a cup for openness s / OPEN: {along the axis, off it} at STEPS + 1 points from its foot to its rim, for radius 1. */
    private static final double[][][] OUTLINE = new double[OPEN + 1][STEPS + 1][2];

    static {
        for (int s = 0; s <= OPEN; s++) {
            double o = MarsTerrain.smooth(0, 1, s / (double) OPEN), h = 0, r = 0.1;
            for (int i = 0; i <= STEPS; i++) {
                OUTLINE[s][i][0] = h;
                OUTLINE[s][i][1] = r;
                double t = i / (double) STEPS, open = 26 + 44 * t * t + 10 * t, closed = t < 0.5 ? 62 - 200 * t : -38 + 24 * (t - 0.5); // a bud with a point
                double lean = Math.toRadians(open * o + closed * (1 - o));
                if (r <= 0.03) continue; // the point of the bud
                h += 1.24 / STEPS * Math.cos(lean);
                r = Math.max(0.03, r + 1.24 / STEPS * Math.sin(lean));
            }
        }
    }

    /** Where on the cup's outline this cell lies, 0 (foot) to 1 (rim), or -1 if it is not part of it: skin half a block thick, ribs a little more. */
    private static double along(Cup c, double[] at, int s) {
        double best = 1e9;
        int point = 0;
        for (int i = 0; i <= STEPS; i++) {
            double dh = at[0] - OUTLINE[s][i][0] * c.radius, dr = at[1] - OUTLINE[s][i][1] * c.radius, d = dh * dh + dr * dr;
            if (d < best) {
                best = d;
                point = i;
            }
        }
        return best < (rib(c, at) ? 0.72 : 0.36) ? point / (double) STEPS : -1;
    }

    private static boolean rib(Cup c, double[] at) {
        double turn = at[2] / (2 * Math.PI) * c.ribs;
        return Math.abs(turn - Math.rint(turn)) * 2 * Math.PI / c.ribs * at[1] < 0.72;
    }

    /** Whether the cell is part of cup {@code c} opened {@code s} of {@link #OPEN}. The skin is torn here and there, at the same spots in every stage. */
    private boolean petal(Cup c, int u, int y, int w, int s) {
        double[] at = c.local(u, y + 0.5, w);
        if (at[0] < -1 || at[0] > 1.3 * c.radius || at[1] > 1.15 * c.radius) return false;
        double t = along(c, at, s);
        if (t < 0) return false;
        if (rib(c, at)) return true;
        int field = Math.floorMod((int) Math.floor(at[2] / (2 * Math.PI) * c.ribs), c.ribs);
        return t < 0.97 && !(t > 0.35 && hash(seed, field, (int) (t * 7), c.salt, 11) < 0.13);
    }

    private static JupiterArt art(Cup c, int u, int y, int w, int s) {
        double[] at = c.local(u, y + 0.5, w);
        return rib(c, at) || at[1] < 2 ? JupiterArt.PETAL_RIB : JupiterArt.PETAL;
    }

    /** How far cup {@code i} is open at a stage of the whole catcher. */
    static int open(int i, int stage) {
        return Math.clamp(stage - 2 * i, 0, OPEN);
    }

    /**
     * What changes from one stage to another: calls {@code cell} with every cell and what is there afterwards (air where a cup was). Only cells
     * nothing else stands in.
     */
    void turn(int from, int to, Change cell) {
        for (int i = 0; i < CUPS; i++) {
            Cup c = cups[i];
            int a = open(i, from), b = open(i, to);
            if (a == b) continue;
            each(c, (u, y, w) -> {
                if (!inside(u, y, w)) return;
                boolean was = petal(c, u, y, w, a), is = petal(c, u, y, w, b);
                if (was == is) return;
                JupiterArt there = block(u, y, w);
                if (there == JupiterArt.NONE || there == JupiterArt.PETAL || there == JupiterArt.PETAL_RIB) cell.at(u, y, w, is ? art(c, u, y, w, b) : JupiterArt.AIR);
            });
        }
    }

    interface Change {
        void at(int u, int y, int w, JupiterArt now);
    }

    /** Bezier curve from the mill's collar to the cup's foot, which it meets along the cup's axis. */
    private static double[] stemPoint(Cup c, double t) {
        double rise = c.foot[1] - 15, d = Math.hypot(c.foot[0], c.foot[2]), a = c.foot[0] / d, b = c.foot[2] / d, s = 1 - t;
        double[][] p = {{1.6 * a, 14, 1.6 * b}, {0.5 * d * a, 15 + 0.1 * rise, 0.5 * d * b},
                {c.foot[0] - 0.62 * rise * c.axis[0] + 0.25 * d * a, c.foot[1] - 0.62 * rise * c.axis[1], c.foot[2] - 0.62 * rise * c.axis[2] + 0.25 * d * b}, c.foot};
        double[] out = new double[3];
        for (int i = 0; i < 3; i++) out[i] = s * s * s * p[0][i] + 3 * s * s * t * p[1][i] + 3 * s * t * t * p[2][i] + t * t * t * p[3][i];
        return out;
    }

    private void stem(Cup c, java.util.function.DoubleUnaryOperator radius) {
        double[][] line = new double[121][];
        for (int i = 0; i < line.length; i++) line[i] = stemPoint(c, i / 120.0);
        tube(line, radius);
    }

    /** A stem: titanium pipe full of grit, a copper ring every fourteen blocks and a window between them. */
    private void tube(double[][] line, java.util.function.DoubleUnaryOperator radius) {
        double walked = 0;
        for (int i = 1; i < line.length; i++) {
            double[] a = line[i - 1], b = line[i];
            double r = radius.applyAsDouble(i / (double) line.length), len = Math.sqrt((b[0] - a[0]) * (b[0] - a[0]) + (b[1] - a[1]) * (b[1] - a[1]) + (b[2] - a[2]) * (b[2] - a[2]));
            double ring = walked % 14;
            walked += len;
            boolean wide = walked % 14 < ring;
            JupiterArt skin = wide ? JupiterArt.BAND : ring > 6 && ring < 8 ? JupiterArt.GLASS : JupiterArt.TITANIUM;
            double out = r + (wide ? 0.55 : 0);
            box(Math.min(a[0], b[0]) - out, Math.max(a[0], b[0]) + out, Math.min(a[1], b[1]) - out - 1, Math.max(a[1], b[1]) + out, Math.min(a[2], b[2]) - out, Math.max(a[2], b[2]) + out, (u, y, w) -> {
                double d = JupiterArt.segment(u, y + 0.5, w, a, b);
                if (d > out || y < 0 || wide && Math.abs((u - a[0]) * (b[0] - a[0]) + (y + 0.5 - a[1]) * (b[1] - a[1]) + (w - a[2]) * (b[2] - a[2])) > 0.8 * len) return;
                if (d < 0.62) set(u, y, w, JupiterArt.GRIT);
                else if (clear(u, y, w) || wide && block(u, y, w) != JupiterArt.GRIT) set(u, y, w, skin);
            });
        }
    }

    /** The kinked stem and its cup, which lies open in the dunes, half buried and full of grit. */
    private void fallen(double angle) {
        double a = Math.cos(angle), b = Math.sin(angle);
        double[][] up = new double[31][], down = new double[41][];
        for (int i = 0; i <= 30; i++) { // up to the kink
            double t = i / 30.0;
            up[i] = new double[] {(1.6 + 15 * t * t + 2 * t) * a, 14 + 15 * t, (1.6 + 15 * t * t + 2 * t) * b};
        }
        for (int i = 0; i <= 40; i++) { // and hanging down from it
            double t = i / 40.0, d = 20 + 18 * t + 3 * Math.sin(Math.PI * t);
            down[i] = new double[] {d * a, 27 - 25 * t * (0.45 + 0.55 * t), d * b};
        }
        tube(up, t -> 2.2);
        tube(down, t -> 2.1);
        Cup c = cup(new double[] {38 * a, 2.2, 38 * b}, new double[] {0.985 * a, -0.17, 0.985 * b}, 14, 10, 9);
        each(c, (u, y, w) -> {
            double[] at = c.local(u, y + 0.5, w);
            if (at[0] < 0 || at[1] > 1.15 * c.radius) return;
            int field = Math.floorMod((int) Math.floor(at[2] / (2 * Math.PI) * c.ribs), c.ribs);
            if (petal(c, u, y, w, OPEN) && !(y > 6 && at[0] > 5 && field % 3 == 1)) set(u, y, w, art(c, u, y, w, OPEN)); // some of its skin is gone
            else {
                double rim = outline(c, at[0]);
                if (at[1] > rim || !clear(u, y, w)) return;
                double fill = 2.6 - 0.14 * at[0] + 1.6 * MarsTerrain.noise(u / 5.0, w / 5.0, seed);
                set(u, y, w, y < fill ? JupiterArt.GRIT : JupiterArt.AIR);
            }
        });
        // what ran out of the kink
        double hu = 19 * a, hw = 19 * b;
        box(hu - 6, hu + 6, 0, 5, hw - 6, hw + 6, (u, y, w) -> {
            if (y < 4.4 - 0.85 * Math.hypot(u - hu, w - hw) && clear(u, y, w)) set(u, y, w, JupiterArt.GRIT);
        });
    }

    /** Radius of the open cup at {@code h} along its axis. */
    private static double outline(Cup c, double h) {
        for (double[] p : OUTLINE[OPEN]) if (p[0] * c.radius >= h) return p[1] * c.radius;
        return 0;
    }

    // ---------------------------------------------------------------- the ground

    /** How far a column lies outside of everything that needs level ground (0 inside). */
    private static double off(int u, int w) {
        double mill = Math.hypot(u, w) - 18, sphere = Math.hypot(u, w - SPHERE_W) - 8, pool = Math.hypot(u - ELECTRODE[0], w) - 8;
        double pad = Math.hypot(Math.max(0, Math.max(PAD_END - 1 - u, u - PAD_U)), Math.max(0, Math.abs(w) - PAD_W - 1));
        double path = Math.hypot(Math.max(0, Math.max(PAD_U - u, u)), Math.max(0, Math.abs(w) - 3));
        return Math.max(0, Math.min(Math.min(mill, sphere), Math.min(pool, Math.min(pad, path))));
    }

    /** Cuts the dunes away over the level ground, fills hollows under it, and opens the crack of lava under the mill. */
    private void ground() {
        for (int u = -REACH; u <= REACH; u++)
            for (int w = -REACH; w <= REACH; w++) {
                double off = off(u, w);
                if (off > 0) off = Math.max(0.1, off + 1.5 * MarsTerrain.noise(u / 6.0, w / 6.0, seed ^ 3));
                if (off > 12) continue;
                for (int y = (int) Math.ceil(Math.max(0, 0.85 * off)); y <= 12; y++) set(u, y, w, JupiterArt.AIR);
                if (off < 0.5) set(u, -1, w, JupiterArt.ROCK);
                double half = 2.6 * (1 - w * w / 750.0) + 0.7 * MarsTerrain.noise(w / 3.0, u / 9.0, seed ^ 5), line = u - 3.2 * Math.sin(w / 5.5 + seed % 7);
                if (Math.abs(w) > 26 || half < 0.4 || Math.abs(line) > half + 1.7) continue;
                boolean open = Math.abs(line) <= half;
                for (int y = -7; y < 0; y++) set(u, y, w, !open || y == -7 ? hash(seed, u, y, w, 6) < 0.25 ? JupiterArt.MELT : JupiterArt.ROCK : y <= -5 ? JupiterArt.LAVA : JupiterArt.AIR);
            }
    }

    // ---------------------------------------------------------------- the mill

    /** Which of the mill's ten ribs the cell belongs to. */
    private static boolean millRib(double r, double angle) {
        double turn = angle / (2 * Math.PI) * 10 + 0.5;
        return Math.abs(turn - Math.rint(turn)) * 2 * Math.PI / 10 * r < 0.75;
    }

    private void mill() {
        for (int k = 0; k < 10; k++) { // stilts, splayed
            double a = 2 * Math.PI * (k + 0.5) / 10;
            double[] top = {11.3 * Math.cos(a), 5, 11.3 * Math.sin(a)}, foot = {15.4 * Math.cos(a), 0.2, 15.4 * Math.sin(a)};
            box(-17, 17, 0, 5, -17, 17, (u, y, w) -> {
                if (crosses(u, y, w, top, foot)) set(u, y, w, y == 0 ? JupiterArt.LEG : JupiterArt.FRAME);
            });
        }
        box(-14, 14, 4, 19, -14, 14, (u, y, w) -> {
            double r = Math.hypot(u, w), roof = 11 + (R + 0.5 - r) * 0.42;
            boolean rib = millRib(r, Math.atan2(w, u));
            if (y == 4 && r <= R + 0.5 && r > R - 1.5) set(u, y, w, JupiterArt.FRAME);
            else if (y == FLOOR - 1 && r <= R + 0.5) set(u, y, w, r < 5.4 ? JupiterArt.TROUGH : r < 9 ? JupiterArt.GRATE : r > R - 0.5 ? JupiterArt.FRAME : JupiterArt.DECK);
            else if (y >= FLOOR && y < FLOOR + WALL && r <= R + 0.5) {
                if (r <= R - 0.5) set(u, y, w, JupiterArt.AIR);
                else set(u, y, w, rib ? y == FLOOR + 3 ? JupiterArt.LAMP : JupiterArt.FRAME : y == FLOOR + 1 || y == FLOOR + 2 ? JupiterArt.GLASS : JupiterArt.HULL);
            } else if (y >= FLOOR + WALL && r <= R + 1.6) {
                if (r > R + 0.5) {
                    if (y == FLOOR + WALL) set(u, y, w, JupiterArt.SLAB);
                } else if (y <= roof && y > roof - 1.5) set(u, y, w, rib ? JupiterArt.FRAME : JupiterArt.TITANIUM);
                else if (y <= roof) set(u, y, w, JupiterArt.AIR);
            }
            if (r < 3.7 && y >= 14 && y <= 17) set(u, y, w, r < 2.6 && y == 17 || y == 15 || y == 14 ? JupiterArt.BAND : y == 16 ? JupiterArt.TITANIUM : block(u, y, w)); // the collar the stems come together in
        });
        // the way in, yellow round it
        for (int w = -2; w <= 2; w++)
            for (int y = FLOOR; y <= FLOOR + 3; y++)
                for (int u = -R - 1; u <= -R + 1; u++) if (block(u, y, w) != JupiterArt.AIR && block(u, y, w) != JupiterArt.NONE) set(u, y, w, Math.abs(w) == 2 || y == FLOOR + 3 ? JupiterArt.ACCENT : JupiterArt.AIR);
        for (int w = -1; w <= 1; w++) {
            for (int i = 0; i < 5; i++) {
                set(-18 + i, 1 + i, w, JupiterArt.STAIR_U);
                set(-18 + i, i, w, i == 0 ? JupiterArt.PAD : JupiterArt.FRAME);
            }
            set(-13, FLOOR - 1, w, JupiterArt.DECK);
            for (int u = PAD_U; u <= -19; u++) set(u, 0, w, JupiterArt.PAD);
        }
        // the edge runners in their trough, the glass chute over them
        box(-6, 6, FLOOR, 15, -6, 6, (u, y, w) -> {
            double r = Math.hypot(u, w), wheel = Math.hypot(y - 9, w);
            if (y == FLOOR && r >= 4.6 && r < 5.4) set(u, y, w, Math.abs(u) == Math.abs(w) || Math.abs(u) == 5 && w == 0 ? JupiterArt.LAMP : JupiterArt.TROUGH);
            if (y == FLOOR && r < 4.6 && hash(seed, u, y, w, 8) < 0.5) set(u, y, w, JupiterArt.GRIT_LAYER);
            if (Math.abs(u) == 2 && wheel < 3.4) set(u, y, w, wheel < 1 ? JupiterArt.BAND : wheel < 2.3 ? JupiterArt.MILLSTONE : JupiterArt.MILL_RIM);
            if (y == 9 && w == 0 && Math.abs(u) < 5 && Math.abs(u) != 2) set(u, y, w, JupiterArt.FRAME);
            if (u == 0 && w == 0) set(u, y, w, y < 12 ? JupiterArt.FRAME : JupiterArt.GRIT);
            else if (r < 1.5 && y >= 12 && y < 14) set(u, y, w, JupiterArt.GLASS);
        });
        set(YIELD[0], YIELD[1], YIELD[2], JupiterArt.CHEST_YIELD);
        set(YIELD[0], YIELD[1] + 1, YIELD[2], JupiterArt.HOPPER);
        set(CONSOLE[0], CONSOLE[1], CONSOLE[2], JupiterArt.CONSOLE);
        set(CONSOLE[0], FLOOR, 1, JupiterArt.HULL);
        set(CONSOLE[0], FLOOR + 1, 1, JupiterArt.SWITCH);
        set(CONSOLE[0], FLOOR, -1, JupiterArt.HULL);
        // what stood ready for the next ship
        int[][] store = {{5, 0, -9}, {4, 0, -10}, {5, 0, -10}, {5, 1, -10}, {3, 0, -10}, {-5, 0, 9}, {-6, 0, 9}, {-5, 1, 9}};
        for (int[] s : store) set(s[0], FLOOR + s[1], s[2], JupiterArt.BARREL);
        set(-3, FLOOR, -10, JupiterArt.CHEST);
        for (int k = 0; k < 6; k++) { // bulbs under the roof
            double a = 2 * Math.PI * k / 6 + 0.3;
            int u = (int) Math.round(8 * Math.cos(a)), w = (int) Math.round(8 * Math.sin(a));
            for (int y = 16; y > 10; y--) if (block(u, y, w) == JupiterArt.TITANIUM || block(u, y, w) == JupiterArt.FRAME) {
                if (block(u, y - 1, w) == JupiterArt.AIR) set(u, y, w, JupiterArt.LAMP);
            }
        }
    }

    // ---------------------------------------------------------------- where they lived

    private void sphere() {
        for (int k = 0; k < 4; k++) {
            double a = Math.PI / 4 + Math.PI / 2 * k;
            double[] top = {4 * Math.cos(a), 5, SPHERE_W + 4 * Math.sin(a)}, foot = {7 * Math.cos(a), 0.2, SPHERE_W + 7 * Math.sin(a)};
            box(-8, 8, 0, 5, SPHERE_W - 8, SPHERE_W + 8, (u, y, w) -> {
                if (crosses(u, y, w, top, foot)) set(u, y, w, y == 0 ? JupiterArt.LEG : JupiterArt.FRAME);
            });
        }
        for (int w = R + 1; w <= R + 4; w++) // the lock between mill and sphere
            for (int u = -1; u <= 1; u++)
                for (int y = FLOOR - 1; y <= FLOOR + 2; y++) set(u, y, w, u == 0 && (y == FLOOR || y == FLOOR + 1) ? JupiterArt.AIR : y == FLOOR - 1 ? JupiterArt.FRAME : JupiterArt.HULL);
        box(-7, 7, 1, 15, SPHERE_W - 7, SPHERE_W + 7, (u, y, w) -> {
            double d = Math.sqrt(u * u + (y - SPHERE_Y) * (y - SPHERE_Y) + (w - SPHERE_W) * (w - SPHERE_W));
            if (d > HULL) return;
            if (d > AIR) {
                boolean pane = Math.hypot(y - SPHERE_Y, w - SPHERE_W) < 2.3 || Math.hypot(y - SPHERE_Y, u) < 2.3 && w > SPHERE_W;
                set(u, y, w, pane ? JupiterArt.GLASS : y == SPHERE_Y - 3 || Math.abs(w - SPHERE_W) == 3 && u == 0 ? JupiterArt.FRAME : JupiterArt.HULL);
            } else set(u, y, w, y < FLOOR - 1 ? JupiterArt.HULL : y == FLOOR - 1 ? JupiterArt.DECK : JupiterArt.AIR);
        });
        for (int[] c : new int[][] {{3, 3}, {3, -3}, {-3, 3}, {-3, -3}}) for (int up : new int[] {1, 4}) set(up == 1 ? c[0] / 3 * 4 : c[0], SPHERE_Y + up, SPHERE_W + c[1], JupiterArt.LAMP);
        for (int w : new int[] {R, R + 4}) { // through the mill's wall and into the sphere
            set(0, FLOOR, w, JupiterArt.DOOR_LOWER);
            set(0, FLOOR + 1, w, JupiterArt.DOOR_UPPER);
            for (int y = FLOOR; y <= FLOOR + 2; y++)
                for (int u = -1; u <= 1; u++) if (u != 0 || y == FLOOR + 2) set(u, y, w, JupiterArt.FRAME);
        }
        for (int y = FLOOR; y <= FLOOR + 1; y++) set(0, y, R + 5, JupiterArt.AIR);
        set(GENERATOR[0], GENERATOR[1], GENERATOR[2], JupiterArt.GENERATOR);
        set(-3, FLOOR, SPHERE_W + 1, JupiterArt.BED_FOOT);
        set(-2, FLOOR, SPHERE_W + 1, JupiterArt.BED_HEAD);
        set(-3, FLOOR, SPHERE_W - 2, JupiterArt.CHEST_SUPPLIES);
        set(0, FLOOR, SPHERE_W + 4, JupiterArt.PLAQUE);
        for (int u = 0; u <= 1; u++) for (int w = -1; w <= 1; w++) set(u, FLOOR, SPHERE_W + w, JupiterArt.CARPET);
    }

    // ---------------------------------------------------------------- the power, the landing pad

    private void electrodes() {
        box(ELECTRODE[0] - 8, ELECTRODE[0] + 8, -5, -1, -8, 8, (u, y, w) -> {
            double d = Math.hypot(u - ELECTRODE[0], w) + 0.8 * MarsTerrain.noise(u / 3.0, w / 3.0, seed ^ 9) - y * 0.4;
            if (d < 7.6) set(u, y, w, JupiterArt.BLACK_ICE);
        });
        for (int side = -1; side <= 1; side += 2) {
            int w = side * ELECTRODE[2], u = ELECTRODE[0];
            for (int y = 0; y <= 7; y++) set(u, y, w, y == 3 || y == 5 ? JupiterArt.INSULATOR : JupiterArt.CONDUCTOR);
            set(u, 8, w, JupiterArt.ROD_UP);
            double[] a = {u, 6.5, w}, b = {R + 0.6, FLOOR + 3.5, w};
            box(R, u, 5, 12, w, w, (i, y, k) -> {
                if (i > R && crosses(i, y, k, a, b)) set(i, y, k, JupiterArt.CONDUCTOR);
            });
        }
    }

    private void pad() {
        for (int u = PAD_END; u <= PAD_U; u++)
            for (int w = -PAD_W; w <= PAD_W; w++) {
                boolean edge = u == PAD_END || u == PAD_U || Math.abs(w) == PAD_W;
                boolean mark = Math.abs(Math.hypot(u - (RAIL_U + RAIL_END) / 2.0, w) - 5.5) < 0.5;
                set(u, 0, w, edge ? JupiterArt.FRAME : mark ? JupiterArt.DOME : JupiterArt.PAD);
                set(u, -1, w, JupiterArt.ROCK);
            }
        for (int u = RAIL_END; u <= RAIL_U; u++) for (int side = -1; side <= 1; side += 2) set(u, 1, side * RAIL_W, JupiterArt.RAIL);
        set(RAIL_U + 1, 1, -RAIL_W, JupiterArt.GANTRY);
        set(RAIL_U + 1, 1, -RAIL_W + 2, JupiterArt.BARREL_TITANIUM);
        for (int[] c : new int[][] {{PAD_END, PAD_W}, {PAD_END, -PAD_W}, {PAD_U, PAD_W}, {PAD_U, -PAD_W}})
            for (int y = 1; y <= 4; y++) set(c[0], y, c[1], y == 4 ? JupiterArt.LAMP : JupiterArt.POST);
    }
}
