package de.spacers.world;

import static de.spacers.world.JupiterArt.hash;

/**
 * Plan of the skeleton in the eye of Saturn's hexagon (docs/planeten/saturn-sechseck.md, Teil 13zv), pure; the same in every world. A being 120
 * blocks long with six arms and no legs: +u from its skull to its tail, y up from the skin stretched like a drum between its ribs, w to the
 * side where its one open hand is the landing pad. Its neck bends back, so the skull looks into its own chest. Bones are thick lines, laid
 * once into a grid.
 */
public final class SkeletonLayout {
    static final int U0 = -68, U1 = 64, Y0 = -52, Y1 = 44, W0 = -46, W1 = 74;
    /** Height of the skin, deep in the eye under its rim. */
    public static final int LEVEL = 440;
    /** Farthest cell sideways, lowest and highest, from the anchor in the middle of the skin. */
    static final int REACH = W1, DOWN = -Y0, UP = Y1;
    /** The open hand: middle and radius of the palm. */
    static final int PALM_W = 53, PALM_R = 9;
    /** Ribs: pairs, the first at u, apart, how wide the chest is in the middle. */
    private static final int RIBS = 8;
    private static final double FIRST = -24.5, APART = 7, WIDE = 23;
    /** The organ: mouth of each pipe (u, w) and its notches (more notches, longer pipe); three on each side, so the skull looks in between them. */
    static final int[][] PIPES = {{-17, -15, 2}, {-19, -12, 4}, {-20, -8, 6}, {-20, 8, 5}, {-19, 12, 3}, {-17, 15, 1}};
    /** The organ's song: notches in the order the log names them (book.spacers.skeleton_log). */
    static final int[] SONG = {3, 6, 1, 5, 2, 4};
    /** The cabin: from u, its half width and height. */
    static final int CABIN_U = 19, CABIN_L = 8, CABIN_W = 3, CABIN_H = 4;
    /** Height of the upper jaw. */
    private static final int SKULL = 6;
    /** Three eye sockets on each side: how far from the middle, height over the jaw, radius. */
    private static final double[][] SOCKETS = {{3.3, 14.6, 2.1}, {6.0, 9.6, 2.6}, {4.0, 5.0, 1.6}};
    private static final long SALT = 0x626F6E6573L;

    private static final JupiterArt[] CELLS = new JupiterArt[(U1 - U0 + 1) * (Y1 - Y0 + 1) * (W1 - W0 + 1)];

    static {
        spine();
        for (int i = 0; i < RIBS; i++) for (int side = -1; side <= 1; side += 2) rib(FIRST + APART * i, side);
        for (int k = -1; k <= 1; k++) for (int side = -1; side <= 1; side += 2) if (k != 0 || side < 0) hanging(21 * k, side, k);
        openArm();
        skull();
        skin();
        organ();
        cabin();
        strands();
    }

    private SkeletonLayout() {}

    public static JupiterArt block(int u, int y, int w) {
        return inside(u, y, w) && CELLS[index(u, y, w)] != null ? CELLS[index(u, y, w)] : JupiterArt.NONE;
    }

    private static boolean inside(int u, int y, int w) {
        return u >= U0 && u <= U1 && y >= Y0 && y <= Y1 && w >= W0 && w <= W1;
    }

    private static int index(int u, int y, int w) {
        return ((u - U0) * (Y1 - Y0 + 1) + y - Y0) * (W1 - W0 + 1) + w - W0;
    }

    private static void set(int u, int y, int w, JupiterArt a) {
        if (inside(u, y, w)) CELLS[index(u, y, w)] = a;
    }

    /** How much of the song is played once a pipe with {@code notches} sounds after {@code played} right ones. */
    static int follow(int played, int notches) {
        return SONG[played] == notches ? played + 1 : SONG[0] == notches ? 1 : 0;
    }

    /** Notches of the pipe at w. */
    static int notches(int w) {
        for (int[] p : PIPES) if (p[1] == w) return p[2];
        return 1;
    }

    static boolean bone(int u, int y, int w) {
        JupiterArt a = block(u, y, w);
        return a == JupiterArt.BONE_U || a == JupiterArt.BONE_Y || a == JupiterArt.BONE_W || a == JupiterArt.OLD_BONE;
    }

    // ---------------------------------------------------------------- bones

    /** A bone along a smooth line through {@code p} (u, y, w, radius each). */
    private static void bone(double[]... p) {
        for (int i = 0; i < p.length - 1; i++) {
            double[] a = p[Math.max(0, i - 1)], b = p[i], c = p[i + 1], d = p[Math.min(p.length - 1, i + 2)];
            double[] last = b;
            for (int k = 1; k <= 8; k++) {
                double[] next = p.length == 2 ? mix(b, c, k / 8.0) : curve(a, b, c, d, k / 8.0);
                piece(last, next);
                last = next;
            }
        }
    }

    private static double[] mix(double[] a, double[] b, double t) {
        double[] out = new double[4];
        for (int i = 0; i < 4; i++) out[i] = a[i] + (b[i] - a[i]) * t;
        return out;
    }

    /** Catmull and Rom's curve from b to c. */
    private static double[] curve(double[] a, double[] b, double[] c, double[] d, double t) {
        double[] out = new double[4];
        for (int i = 0; i < 4; i++)
            out[i] = 0.5 * (2 * b[i] + (c[i] - a[i]) * t + (2 * a[i] - 5 * b[i] + 4 * c[i] - d[i]) * t * t + (3 * b[i] - a[i] - 3 * c[i] + d[i]) * t * t * t);
        return out;
    }

    private static void piece(double[] a, double[] b) {
        double r = Math.max(a[3], b[3]);
        double du = Math.abs(b[0] - a[0]), dy = Math.abs(b[1] - a[1]), dw = Math.abs(b[2] - a[2]);
        JupiterArt grain = dy >= du && dy >= dw ? JupiterArt.BONE_Y : du >= dw ? JupiterArt.BONE_U : JupiterArt.BONE_W;
        each(a, b, r, (u, y, w) -> {
            double t = Math.clamp(((u + 0.5 - a[0]) * (b[0] - a[0]) + (y + 0.5 - a[1]) * (b[1] - a[1]) + (w + 0.5 - a[2]) * (b[2] - a[2])) / Math.max(1e-9, du * du + dy * dy + dw * dw), 0, 1);
            if (JupiterArt.segment(u + 0.5, y + 0.5, w + 0.5, a, b.length > 0 && du + dy + dw < 1e-9 ? new double[] {b[0] + 1e-6, b[1], b[2]} : b) <= a[3] + (b[3] - a[3]) * t) set(u, y, w, worn(u, y, w) ? JupiterArt.OLD_BONE : grain);
        });
    }

    /** Patches of weathered bone. */
    private static boolean worn(int u, int y, int w) {
        return MarsTerrain.noise(u / 5.0 + w / 7.0, y / 5.0 - w / 6.0, SALT) > 0.32;
    }

    private interface Cell {
        void at(int u, int y, int w);
    }

    private static void each(double[] a, double[] b, double r, Cell cell) {
        for (int u = (int) Math.floor(Math.min(a[0], b[0]) - r); u <= Math.max(a[0], b[0]) + r; u++)
            for (int y = (int) Math.floor(Math.min(a[1], b[1]) - r); y <= Math.max(a[1], b[1]) + r; y++)
                for (int w = (int) Math.floor(Math.min(a[2], b[2]) - r); w <= Math.max(a[2], b[2]) + r; w++) cell.at(u, y, w);
    }

    private static void ball(double u, double y, double w, double r) {
        piece(new double[] {u, y, w, r}, new double[] {u, y, w, r});
    }

    /** From the skull back over the chest and down to the curled tail; a knob for each vertebra, a spine on each. */
    private static void spine() {
        double[][] p = {{-56, 18, 0, 1.6}, {-62, 26, 0, 1.6}, {-56, 34, 0, 1.7}, {-43, 37.5, 0, 1.8}, {-28, 36, 0, 2.2}, {-14, 36.5, 0, 2.4}, {0, 37, 0, 2.5}, {14, 36.5, 0, 2.4}, {28, 34, 0, 2.3}, {39, 28, 0, 2.1},
                {48, 18, 0, 1.9}, {54, 5, 0, 1.6}, {56, -9, 0, 1.4}, {52, -22, 0, 1.1}, {44, -30, 0, 0.9}, {35, -32, 0, 0.8}, {29, -28, 0, 0.7}, {30, -23, 0, 0.6}};
        double walked = 0;
        double[] last = p[0];
        for (int i = 0; i < p.length - 1; i++)
            for (int k = 1; k <= 20; k++) {
                double[] at = curve(p[Math.max(0, i - 1)], p[i], p[i + 1], p[Math.min(p.length - 1, i + 2)], k / 20.0);
                piece(new double[] {last[0], last[1], 0, last[3] * 0.62}, new double[] {at[0], at[1], 0, at[3] * 0.62});
                double du = at[0] - last[0], dy = at[1] - last[1], len = Math.hypot(du, dy);
                walked += len;
                last = at;
                if (walked < 2.1 * at[3]) continue;
                walked = 0;
                ball(at[0], at[1], 0, at[3]);
                double up = 2.6 * at[3], nu = -dy / len, ny = du / len; // the thorn stands off the outside of the bend, leaning back
                bone(new double[] {at[0], at[1], 0, at[3] * 0.45}, new double[] {at[0] + nu * up + du / len * 1.5, at[1] + ny * up + dy / len * 1.5, 0, 0.55});
                if (at[3] > 1.3) for (int side = -1; side <= 1; side += 2) bone(new double[] {at[0], at[1], 0, 0.9}, new double[] {at[0], at[1], side * at[3] * 1.9, 0.6});
            }
    }

    /** Half the chest's width at u. */
    private static double wide(double u) {
        return WIDE * Math.sqrt(1 - u * u / (38 * 38));
    }

    private static void rib(double u, int side) {
        double a = wide(u) * side;
        bone(new double[] {u, 35.5, 2 * side, 1.5}, new double[] {u + 0.8, 33.5, 0.5 * a, 1.5}, new double[] {u + 1.8, 23, 0.94 * a, 1.45}, new double[] {u + 2.2, 9, a, 1.35},
                new double[] {u + 1.8, -3, 0.9 * a, 1.25}, new double[] {u + 0.8, -11, 0.63 * a, 1.05}, new double[] {u - 0.5, -14.5, 0.36 * a, 0.7});
    }

    /** A shoulder blade outside the ribs and the joint under it; returns the joint. */
    private static double[] shoulder(double u, int side) {
        double w = wide(u) * side;
        for (int k = -3; k <= 3; k++) bone(new double[] {u + k * 1.3, 32 - Math.abs(k) * 0.8, 0.62 * w + 1.5 * side, 0.9}, new double[] {u + k * 0.5, 24, 0.96 * w + 2.5 * side, 0.9});
        ball(u, 23, w + 3.5 * side, 2.2);
        return new double[] {u, 23, w + 3.5 * side, 1.5};
    }

    /** An arm hanging limp into the deep, its hand half open. */
    private static void hanging(double u, int side, int k) {
        double[] s = shoulder(u, side), e = {u + 3 * k - 2, 1, s[2] + (5 - k) * side, 1.35}, h = {u + 4 * k + 3, -24, s[2] + (1 + k) * side, 1.2};
        bone(s, e);
        ball(e[0], e[1], e[2], 1.9);
        for (int b = -1; b <= 1; b += 2) bone(new double[] {e[0] + b * 0.9, e[1], e[2], 0.85}, new double[] {(e[0] + h[0]) / 2 + b * 1.5, (e[1] + h[1]) / 2, (e[2] + h[2]) / 2, 0.75}, new double[] {h[0] + b * 0.8, h[1], h[2], 0.8});
        ball(h[0], h[1], h[2], 1.7);
        for (int f = 0; f < 6; f++) {
            double a = (f - 2.5) / 2.5, long_ = 1 - 0.22 * a * a, curl = (1 + f % 2) * side;
            bone(new double[] {h[0] + 1.2 * a, h[1], h[2], 0.9}, new double[] {h[0] + 5 * a, h[1] - 6 * long_, h[2], 0.8}, new double[] {h[0] + 7.5 * a, h[1] - 13 * long_, h[2] + 0.8 * curl, 0.7},
                    new double[] {h[0] + 8 * a, h[1] - 20 * long_, h[2] - 0.4 * curl, 0.6}, new double[] {h[0] + 7 * a, h[1] - 26 * long_, h[2] - 2.4 * curl, 0.5});
            ball(h[0] + 5 * a, h[1] - 6 * long_, h[2], 1.05);
            ball(h[0] + 7.5 * a, h[1] - 13 * long_, h[2] + 0.8 * curl, 0.95);
        }
    }

    /** The one arm it holds out: over its two lower bones one walks in from the open hand, palm up, six fingers round it. */
    private static void openArm() {
        double[] s = shoulder(0, 1);
        bone(new double[] {-1, 23, s[2], 1.5}, new double[] {-6, 11, s[2] + 3.5, 1.4}, new double[] {-6, 0, 29, 1.4});
        ball(-5.5, -1.7, 29, 2.2);
        for (int b = -1; b <= 1; b += 2) bone(new double[] {b * 1.75, -1.55, 21, 1.5}, new double[] {b * 1.75, -1.55, PALM_W - PALM_R + 2, 1.5});
        for (int w = 21; w <= PALM_W - PALM_R + 2; w++) for (int u = -3; u <= 2; u++) if (block(u, -1, w) == JupiterArt.NONE) set(u, -1, w, JupiterArt.SKIN);
        for (int f = 0; f < 6; f++) {
            double a = Math.toRadians(-100 + 40 * f), du = Math.sin(a), dw = Math.cos(a), long_ = f == 0 || f == 5 ? 0.8 : 1;
            bone(new double[] {0, -2.4, PALM_W - PALM_R + 3, 1.3}, new double[] {du * PALM_R, -2, PALM_W + dw * PALM_R, 1.5});
            double[] k = {du * (PALM_R + 1), -1.2, PALM_W + dw * (PALM_R + 1), 1.4}, m = {du * (PALM_R + 6.5 * long_), 3.5, PALM_W + dw * (PALM_R + 6.5 * long_), 1.15},
                    n = {du * (PALM_R + 8.5 * long_), 10 * long_, PALM_W + dw * (PALM_R + 8.5 * long_), 0.95}, t = {du * (PALM_R + 5.5 * long_), 16 * long_, PALM_W + dw * (PALM_R + 5.5 * long_), 0.55};
            bone(k, m, n, t);
            ball(k[0], k[1], k[2], 1.75);
            ball(m[0], m[1], m[2], 1.5);
            ball(n[0], n[1], n[2], 1.25);
        }
        for (int u = -PALM_R; u <= PALM_R; u++) // the palm: dry skin over the bones, level
            for (int w = PALM_W - PALM_R; w <= PALM_W + PALM_R; w++) {
                double r = Math.hypot(u + 0.5, w + 0.5 - PALM_W);
                if (r > PALM_R + 0.2) continue;
                set(u, -1, w, bone(u, -2, w) && hash(SALT, u, 0, w, 1) < 0.12 ? JupiterArt.OLD_BONE : JupiterArt.SKIN);
                for (int y = 0; y <= 2; y++) if (r < PALM_R - 0.6) set(u, y, w, null);
            }
    }

    // ---------------------------------------------------------------- the skull

    /** It faces +u, into the chest: high forehead, six sockets under a heavy brow, a hanging jaw. */
    private static void skull() {
        for (int u = U0; u < -30; u++)
            for (int y = SKULL - 4; y < SKULL + 30; y++)
                for (int w = -14; w <= 14; w++) {
                    double du = u + 0.5, dy = y + 0.5 - SKULL, dw = w + 0.5;
                    double narrow = 1 - 0.35 * Math.clamp((6 - dy) / 9, 0, 1); // the face tapers to the mouth
                    double face = Math.sqrt(sq((du + 45.5) / 9.6) + sq((dy - 9.5) / 10.5) + sq(dw / (9.2 * narrow))), dome = Math.sqrt(sq((du + 51) / 9.5) + sq((dy - 14) / 8.6) + sq(dw / 8.4));
                    double shell = Math.min(face, dome);
                    if (shell < 1 && dy > -0.5) set(u, y, w, shell < 0.8 ? JupiterArt.SOCKET : worn(u, y, w) ? JupiterArt.OLD_BONE : JupiterArt.BONE_U);
                }
        for (int side = -1; side <= 1; side += 2) {
            bone(new double[] {-39.2, SKULL + 17.5, 0, 1.3}, new double[] {-38, SKULL + 17.6, 3.8 * side, 1.4}, new double[] {-39.2, SKULL + 13.5, 8 * side, 1.3}, new double[] {-45, SKULL + 9, 9.6 * side, 1.1}); // the brow
            bone(new double[] {-47, SKULL + 2.5, 8.4 * side, 1.1}, new double[] {-40, SKULL + 1.6, 7 * side, 1.2}, new double[] {-37, SKULL + 0.8, 3.4 * side, 1.1}); // the cheek
            bone(new double[] {-50, SKULL + 3, 8 * side, 1.3}, new double[] {-48, SKULL - 6, 7.4 * side, 1.3}, new double[] {-41, SKULL - 10.5, 6 * side, 1.3}, new double[] {-36, SKULL - 11.5, 2.6 * side, 1.3}, new double[] {-35.4, SKULL - 11.6, 0, 1.3}); // the jaw
        }
        for (double[] s : SOCKETS)
            for (int side = -1; side <= 1; side += 2) {
                double front = -45.5 + 9.6 * Math.sqrt(Math.max(0, 1 - sq((s[1] - 9.5) / 10.5) - sq(s[0] / 9.2)));
                for (int u = (int) front - 5; u <= front + 3; u++)
                    for (int y = SKULL + (int) (s[1] - s[2] - 1); y <= SKULL + s[1] + s[2] + 1; y++)
                        for (int w = (int) Math.floor(side * s[0] - s[2] - 1); w <= side * s[0] + s[2] + 1; w++) {
                            double r = Math.hypot(y + 0.5 - SKULL - s[1], w + 0.5 - side * s[0]);
                            if (r > s[2]) continue;
                            if (u > front - 2.6) set(u, y, w, null);
                            else set(u, y, w, JupiterArt.SOCKET);
                        }
            }
        for (int y = SKULL + 3; y <= SKULL + 6; y++) for (int w = -1; w <= 0; w++) for (int u = -38; u <= -34; u++) if (y < SKULL + 6 || w == 0) set(u, y, w, u < -36 && bone(u, y, w) ? JupiterArt.SOCKET : null); // the nose
        for (int w = -6; w <= 5; w++) { // long teeth, upper and lower
            double out = Math.sqrt(Math.max(0, 1 - sq((w + 0.5) / 7.2)));
            int up = (int) Math.floor(-43 + 6.6 * out), low = (int) Math.floor(-42.5 + 7 * out);
            int n = 2 + (int) (3 * hash(SALT, w, 0, 0, 3)), m = 1 + (int) (3 * hash(SALT, w, 0, 0, 4));
            if (Math.floorMod(w, 2) == 0) for (int y = 0; y >= -n; y--) set(up, SKULL + y, w, JupiterArt.BONE_Y);
            else for (int y = -10; y <= -10 + m; y++) set(low, SKULL + y, w, JupiterArt.BONE_Y);
        }
    }

    private static double sq(double v) {
        return v * v;
    }

    // ---------------------------------------------------------------- what is in the chest

    /** Whether the stretched skin covers u/w. */
    static boolean onSkin(double u, double w) {
        if (Math.abs(u) > 28) return false;
        double edge = 0.93 * wide(u);
        return Math.abs(w) <= edge && Math.abs(u) <= 28 - 3 * sq(w / edge);
    }

    /** Level like a drum, its edge pulled up between the ribs so nobody slides off; open only towards the hand. */
    private static void skin() {
        for (int u = -30; u <= 30; u++)
            for (int w = -24; w <= 24; w++) {
                if (!onSkin(u + 0.5, w + 0.5)) continue;
                boolean rim = !onSkin(u + 2, w + 0.5) || !onSkin(u - 1, w + 0.5) || !onSkin(u + 0.5, w + 2) || !onSkin(u + 0.5, w - 1);
                if (!bone(u, -1, w) || !rim) set(u, -1, w, JupiterArt.SKIN);
                if (hash(SALT, u, -2, w, 5) < 0.55 && block(u, -2, w) == JupiterArt.NONE) set(u, -2, w, JupiterArt.SKIN);
                if (!rim) {
                    for (int y = 0; y <= 3; y++) if (bone(u, y, w)) set(u, y, w, null); // no rib in the way
                } else if (w < 0 || u < -3 || u > 2) {
                    for (int y = 0; y < 2; y++) if (block(u, y, w) == JupiterArt.NONE) set(u, y, w, JupiterArt.SKIN);
                    if (hash(SALT, u, 2, w, 6) < 0.3 && block(u, 2, w) == JupiterArt.NONE) set(u, 2, w, JupiterArt.SKIN);
                } else {
                    for (int y = 0; y <= 3; y++) set(u, y, w, null); // the way in from the hand
                }
            }
        for (int w = 20; w <= 26; w++) for (int u = -3; u <= 2; u++) for (int y = 0; y <= 3; y++) set(u, y, w, null);
    }

    private static void organ() {
        for (int[] p : PIPES) {
            int u = p[0] - 1, w = p[1], top = 4 + 3 * p[2];
            for (int y = 0; y <= top; y++)
                for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}})
                    if (y < top || hash(SALT, d[0], w, d[1], 7) < 0.5) set(u + d[0], y, w + d[1], worn(u, 3 * y, w) ? JupiterArt.OLD_BONE : JupiterArt.BONE_Y);
            set(p[0], 1, w, JupiterArt.PIPE);
        }
    }

    /** The expedition's hut, bolted from outside; it hangs on two chains from the spine. */
    private static void cabin() {
        int u1 = CABIN_U + CABIN_L;
        for (int u = CABIN_U; u <= u1; u++)
            for (int w = -CABIN_W; w <= CABIN_W; w++)
                for (int y = 0; y <= CABIN_H; y++) {
                    boolean end = u == CABIN_U || u == u1, side = Math.abs(w) == CABIN_W, lid = y == CABIN_H;
                    int edges = (end ? 1 : 0) + (side ? 1 : 0) + (lid ? 1 : 0);
                    JupiterArt a = edges >= 2 ? JupiterArt.FRAME : edges == 1 ? JupiterArt.HULL : JupiterArt.AIR;
                    if (side && !lid && !end && y == 2 && (u - CABIN_U) % 3 != 0) a = JupiterArt.GLASS;
                    set(u, y, w, a);
                }
        set(CABIN_U, 0, 0, JupiterArt.DOOR_LOWER);
        set(CABIN_U, 1, 0, JupiterArt.DOOR_UPPER);
        for (int w = -1; w <= 1; w++) set(CABIN_U - 1, 1, w, JupiterArt.BARS); // the bolt
        set(u1 - 2, 0, -2, JupiterArt.BED_FOOT);
        set(u1 - 1, 0, -2, JupiterArt.BED_HEAD);
        set(u1 - 1, 0, 2, JupiterArt.CHEST);
        set(u1 - 3, 0, 2, JupiterArt.CHEST_SUPPLIES);
        set(u1 - 4, 0, 2, JupiterArt.BARREL);
        set(CABIN_U + 2, 0, -2, JupiterArt.DESK);
        for (int u = CABIN_U + 1; u < u1; u++) if (block(u, 0, 0) == JupiterArt.AIR) set(u, 0, 0, JupiterArt.CARPET);
        for (int w = -2; w <= 2; w += 4) for (int y = CABIN_H + 1; y < Y1 && !bone(CABIN_U + 4, y, w); y++) set(CABIN_U + 4, y, w, JupiterArt.CHAIN);
    }

    /** Pale threads hanging from the bones, in clumps; none where one walks or lands. */
    private static void strands() {
        for (int u = U0; u <= U1; u++)
            for (int w = W0; w <= W1; w++)
                for (int y = Y1; y > Y0 + 10; y--) {
                    if (!bone(u, y, w) || block(u, y - 1, w) != JupiterArt.NONE || hash(SALT, u, y, w, 8) > 0.16 * smoothPatch(u, y, w)) continue;
                    boolean over = onSkin(u, w) && y > 0 || Math.hypot(u, w - PALM_W) < PALM_R + 9 && y > 0 || Math.abs(u) < 5 && w > 18 && y > 0;
                    int n = 2 + (int) (8 * hash(SALT, u, y, w, 9)), low = y - n;
                    if (over && low < 6) continue;
                    for (int k = y - 1; k >= low && block(u, k, w) == JupiterArt.NONE; k--)
                        set(u, k, w, k == low || block(u, k - 1, w) != JupiterArt.NONE ? JupiterArt.STRAND_TIP : JupiterArt.STRAND);
                }
    }

    private static double smoothPatch(int u, int y, int w) {
        return MarsTerrain.smooth(-0.1, 0.5, MarsTerrain.noise(u / 9.0, (w + y) / 9.0, SALT ^ 5));
    }
}
