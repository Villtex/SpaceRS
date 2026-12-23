package de.spacers.world;

import static de.spacers.world.JupiterArt.hash;
import static de.spacers.world.MarsTerrain.smooth;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * Plan of an abandoned ice mine at the rim of Saturn's B ring (docs/planeten/saturn-eismine.md, Teil 13zo), pure arithmetic without Minecraft
 * classes. u points out along the dock, w to its side, y up from the ring's plane; the pinnacle stands at 0/0/0. Its foot is as rough as any
 * other, its upper part sawed into discs that drifted apart upwards (nothing falls here); round it the saw ring, stopped in the middle of
 * a cut, with the lightning mast on its back. In front the station: a round node with two or three tubes in any direction, one of them torn
 * open by a rock, and behind the airlock the dock with its tanks. Everything else differs from mine to mine.
 */
public final class IceMineLayout {
    public enum Kind {
        NONE, AIR, ICE, DIRTY, DUST,
        /** The flower a burst tank froze to: heart, petals, their tips. */
        BLUE, PACKED, CLEAR,
        /** Steel plates, dark ribs, orange, glass, grating, tank shell. */
        HULL, RIB, ACCENT, GLASS, GRATE, TANK, PAD, NET,
        ARM, SAW, CABLE, COLLECTOR, ROD_UP, INSULATOR,
        DOOR_LOWER, DOOR_UPPER, LAMP, RED_LAMP,
        BATTERY, GENERATOR, CONSOLE, CRATE, PANEL, VALVE,
        /** Ceiling furniture hangs upside down; sleeping bags are strapped to the walls. */
        LEG, TABLE, SEAT, BAG, BAG_HEAD, BED_FOOT, BED_HEAD, LEDGE, CRAFTING, CUTTER, BARREL, SPAWNER,
        CHEST_LOG, CHEST_STORES, CHEST_TORN
    }

    /** What befell this mine: a tank burst and froze to a flower, the catch net tore, a disc drifted onto the saw ring. */
    public enum Picture { FLOWER, NET, BENT }

    /** Everything lies within REACH of the pinnacle, and between DOWN and UP of the ring's plane. */
    public static final int REACH = 54, DOWN = 30, UP = 90;
    /** The node's middle along u and its radius (air); tubes run from NECK to TUBE of it; the airlock's doors. */
    public static final int NODE = 21, NECK = 7, TUBE = 19, LOCK_IN = 7, LOCK_OUT = 11;
    static final double BALL = 5.05, SHELL = 6.1, BORE = 2.6, WALL = 3.7, FLANGE = 4.5;
    /** The saw ring from here to there, its cut this deep, the blades' middles; the mast stands on its back. */
    static final double RING_IN = 11.5, RING_OUT = 13.5, CORE = 6.2, CLEAR = 7.6;
    static final int BLADE = 8, MAST = -13;
    /** The dock: its frame with the tanks round it, tanks this far out and big, landing deck. */
    static final int FRAME = 38, TANK_OUT = 9, DECK_FROM = 43, DECK_TO = 53;
    static final double TANK_R = 4.3;
    /** Missing cable blocks. */
    public static final int GAP = 3;
    /** Directions round the axis of the dock, as (w, y): the places of tubes and tanks. */
    private static final int[][] FOUR = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    /** Height of the saw ring and the node above the plane; where the lowest disc was cut off. */
    public final int ring, cut;
    /** The side of the torn tube (w), and what stands in each of the four directions: 0 nothing, 1 torn, 2 the crew's tube, 3 the workshop. */
    public final int torn;
    public final int[] tubes = new int[4];
    /** Which of the four places have a tank, which of them burst (-1 none). */
    public final boolean[] tanks = new boolean[4];
    public final int burst;
    public final Picture picture;
    /** Discs: where each was cut from the pinnacle (one more than discs, the last its top), how far it rose and slid. */
    final int[] cuts, lift;
    final double[] slideU, slideW;
    /** The side of the ring the cable takes (w); the net or the bent part lie on the other. */
    final int side;
    /** Top of the mast: the lightning catcher. */
    public final int top;
    final long seed;
    private final List<RingTerrain.Body> pinnacle, chunks = new ArrayList<>();
    private final RingTerrain.Body wedge;
    private final Set<Long> cable = new HashSet<>();
    /** The flower's petals: which way round the stem, how far open (radians), length, half width. */
    private final double[][] petals = new double[12][];

    public IceMineLayout(long seed) {
        this.seed = seed;
        Random r = new Random(MarsTerrain.mix(seed));
        this.ring = 12 + r.nextInt(7);
        this.torn = r.nextBoolean() ? 1 : -1;
        this.side = r.nextBoolean() ? 1 : -1;
        this.tubes[this.torn > 0 ? 0 : 2] = 1;
        List<Integer> free = new ArrayList<>(List.of(this.torn > 0 ? 2 : 0, 1, 3));
        this.tubes[free.remove(r.nextInt(3))] = 2;
        if (r.nextInt(3) > 0) this.tubes[free.remove(r.nextInt(2))] = 3;
        this.picture = Picture.values()[r.nextInt(3)];
        List<Integer> places = new ArrayList<>(List.of(0, 1, 2, 3));
        java.util.Collections.shuffle(places, r);
        for (int i = 0, n = 2 + r.nextInt(3); i < n; i++) this.tanks[places.get(i)] = true;
        this.burst = this.picture == Picture.FLOWER ? places.get(0) : -1;

        int n = 3 + r.nextInt(4);
        this.cut = this.ring + 5;
        this.cuts = new int[n + 1];
        this.lift = new int[n];
        this.slideU = new double[n];
        this.slideW = new double[n];
        this.cuts[0] = this.cut;
        for (int i = 0, up = 0; i < n; i++) {
            this.cuts[i + 1] = this.cuts[i] + (i == n - 1 ? 9 + r.nextInt(4) : 4 + r.nextInt(2));
            this.lift[i] = up += 3 + r.nextInt(2);
            this.slideU[i] = 2.4 * (r.nextDouble() - 0.5);
            this.slideW[i] = 2.4 * (r.nextDouble() - 0.5);
        }
        this.pinnacle = RingTerrain.pinnacle(this.cuts[n], this.ring - 6, r.nextLong());
        this.top = this.cuts[n] + this.lift[n - 1] + 3;

        this.wedge = rock(4.3, r);
        for (int i = 0; i < 9; i++) this.chunks.add(rock(1.5 + 1.3 * r.nextDouble(), r));
        for (int i = 0; i < this.petals.length; i++) { // seven wide open, five upright inside them
            boolean outer = i < 7;
            this.petals[i] = new double[] {2 * Math.PI * (outer ? i / 7.0 : (i - 6.5) / 5) + 0.15 * r.nextDouble(), Math.toRadians(outer ? 66 + 14 * r.nextDouble() : 32),
                    outer ? 8 + 2 * r.nextDouble() : 6.5, outer ? 1.9 : 1.4};
        }

        // the cable: from the batteries out of the node, half round the ring and up the mast
        List<int[]> way = new ArrayList<>();
        for (int w = -2; w <= 0; w++) way.add(new int[] {NODE - 5, this.ring - 1, w});
        for (int y = 0; y <= 2; y++) way.add(new int[] {NODE - 5, this.ring + y, 0});
        for (int u = NODE - 6; u > 13; u--) way.add(new int[] {u, this.ring + 2, 0});
        int u = 13, w = 0, from = way.size();
        for (double a = 0; a <= Math.PI + 0.01; a += 0.02) {
            int u1 = (int) Math.round(12.6 * Math.cos(a)), w1 = this.side * (int) Math.round(12.6 * Math.sin(a));
            if (u1 != u && w1 != w) way.add(new int[] {Math.abs(u1) > Math.abs(u) ? u1 : u, this.ring + 2, Math.abs(u1) > Math.abs(u) ? w : w1}); // round the outside
            u = u1;
            w = w1;
            way.add(new int[] {u, this.ring + 2, w});
        }
        int to = way.size();
        way.add(new int[] {MAST + 1, this.ring + 2, 0});
        for (int[] c : way) this.cable.add(key(c[0], c[1], c[2]));
        for (int y = this.ring + 3; y < this.top; y++) this.cable.add(key(MAST + 1, y, 0));
        int torn0 = from + (int) ((0.3 + 0.4 * r.nextDouble()) * (to - from));
        for (int i = torn0, gone = 0; gone < GAP; i++) if (this.cable.remove(key(way.get(i)[0], way.get(i)[1], way.get(i)[2]))) gone++;
    }

    private static RingTerrain.Body rock(double radius, Random r) {
        return RingTerrain.rock(radius, r.nextLong());
    }

    private static long key(int u, int y, int w) {
        return (u + 512L) << 40 | (y + 512L) << 20 | w + 512L;
    }

    // ---------------------------------------------------------------- cells

    public Kind kind(int u, int y, int w) {
        int d = y - this.ring;
        if (this.cable.contains(key(u, y, w))) return Kind.CABLE;
        Kind k = station(u - NODE, d, w);
        if (k == Kind.NONE) k = dock(u, d, w);
        if (k == Kind.NONE) k = saw(u, y, w);
        if (k == Kind.NONE) k = ice(u, y, w);
        if (k == Kind.NONE && this.picture == Picture.NET) k = net(u, d, w);
        return k;
    }

    /** The node with its tubes and the airlock; {@code x} from its middle outwards. */
    private Kind station(int x, int d, int w) {
        if (x < -6 || x > 13 || Math.abs(d) > TUBE + 1 || Math.abs(w) > TUBE + 9) return Kind.NONE;
        for (int i = 0; i < 4; i++) {
            int t = w * FOUR[i][0] + d * FOUR[i][1], b = w * FOUR[i][1] + d * FOUR[i][0]; // along the tube, across it
            if (this.tubes[i] == 0 || t < 0) continue;
            Kind k = tube(this.tubes[i], FOUR[i][1], t, x, b);
            if (k != Kind.NONE) return k;
        }
        double r = Math.sqrt(x * x + d * d + w * w), lock = Math.hypot(d, w);
        if (x > 4 && lock <= 2.9) { // the airlock
            if (x == LOCK_IN || x == LOCK_OUT) {
                if (w == 0 && d == -1) return Kind.DOOR_LOWER;
                if (w == 0 && d == 0) return Kind.DOOR_UPPER;
                return lock <= 1.5 ? Kind.HULL : x == LOCK_OUT ? Kind.ACCENT : Kind.RIB;
            }
            if (x > LOCK_OUT) return Kind.NONE;
            if (x == 9 && d == 2 && w == 0) return Kind.LAMP;
            return lock <= 1.5 ? Kind.AIR : r > SHELL || lock > 1.5 && r > BALL ? Kind.HULL : Kind.AIR;
        }
        if (x == LOCK_OUT && lock <= 3.7) return Kind.RIB;
        if (r > SHELL) return Kind.NONE;
        if (x <= -4) { // the wall towards the ring: batteries behind the instruments, lamps over them, a frame
            if (x == -4 && d == -1 && (w == -2 || w == 0)) return Kind.BATTERY;
            if (x == -4 && d == 1 && Math.abs(w) == 2) return Kind.LAMP;
            return x == -4 && (d == 2 || d == -2 || Math.abs(w) == 3) ? Kind.RIB : Kind.HULL;
        }
        if (r > BALL) {
            if (Math.abs(d) == 3 && Math.abs(w) == 3 && x == 4) return Kind.LAMP;
            int t = Math.max(Math.abs(d), Math.abs(w));
            if (t == 6 && Math.min(Math.abs(d), Math.abs(w)) <= 1 && Math.abs(x) <= 1) return Kind.GLASS; // round windows where no tube starts
            return x == 0 || d == w || d == -w ? Kind.RIB : Kind.HULL;
        }
        if (x == -3 && d == -1) return switch (w) { // the wall of instruments
            case -2 -> Kind.GENERATOR;
            case -1, -3 -> Kind.PANEL;
            case 0 -> Kind.CONSOLE;
            case 1 -> Kind.CRATE;
            case 2 -> Kind.CHEST_STORES;
            default -> Kind.AIR;
        };
        return Kind.AIR;
    }

    /** One tube: {@code t} along it from the node's middle, {@code a} along the dock, {@code b} the other way across (up in a level tube); {@code up} 0 level, 1 up, -1 down. */
    private Kind tube(int what, int up, int t, int a, int b) {
        double r = Math.hypot(a, b);
        if (what == 1) { // the rock that tore it, and the hole round it
            double dx = a - 2.2, dy = b - 2.4, dt = t - 14, far = Math.sqrt(dx * dx + dy * dy + dt * dt);
            Kind k = body(this.wedge, dx, dy, dt);
            if (k != Kind.NONE) return k;
            double jag = 1.8 * hash(this.seed, a, b, t, 1);
            if (r > BORE && far < 4.6 + jag && t > NECK + 1) return Kind.NONE;
            if (r > FLANGE && far > 6.5 && far < 10 && t > 9 && hash(this.seed, a, b, t, 2) < 0.012) return hash(this.seed, a, b, t, 3) < 0.6 ? Kind.HULL : Kind.RIB; // plates adrift
        }
        if (t > TUBE || t < 5 || r > FLANGE) return Kind.NONE;
        boolean rib = t == NECK || t == 13 || t == TUBE;
        if (r > WALL) return rib ? Kind.RIB : Kind.NONE;
        if (Math.sqrt(t * t + r * r) <= BALL) return Kind.NONE; // the node's own air
        if (t == TUBE) return r <= 1.5 ? Kind.GLASS : r > BORE ? Kind.RIB : Kind.HULL;
        if (r > BORE) {
            if (rib) return Kind.RIB;
            if (t == 12 && Math.min(Math.abs(a), Math.abs(b)) == 0) return Kind.LAMP;
            if (up == 0 && t >= 9 && t <= 11 && Math.abs(a) == 3 && Math.abs(b) <= 1) return Kind.GLASS;
            if (up != 0 && t >= 14 && t <= 16 && Math.abs(b) == 3 && Math.abs(a) <= 1) return Kind.GLASS;
            return t == 8 || t == 18 ? Kind.ACCENT : Kind.HULL;
        }
        return switch (what) {
            case 1 -> t == NECK ? a == 0 && b == -1 ? Kind.DOOR_LOWER : a == 0 && b == 0 ? Kind.DOOR_UPPER : Kind.HULL
                    : t == 16 && a == -1 && b == -2 ? Kind.SPAWNER : t == 18 && a == -1 && b == -2 ? Kind.CHEST_TORN : Kind.AIR;
            case 2 -> up == 0 ? level(t, a, b) : upright(up, t, a, b);
            default -> workshop(t, a, b);
        };
    }

    /** The crew's tube lying level: the table hangs from the ceiling, sleeping bags on both walls, one bed. */
    private static Kind level(int t, int a, int b) {
        if (a == 0 && t == 10 && b == 2) return Kind.LEG;
        if (a == 0 && t == 10 && b == 1) return Kind.TABLE;
        if (a == 0 && (t == 9 || t == 11) && b == 2) return Kind.SEAT;
        if (Math.abs(a) == 2 && (t == 14 || t == 17)) return b == -1 ? Kind.BAG : b == 0 ? Kind.BAG_HEAD : Kind.AIR;
        if (b == -2 && a == 0 && t >= 16) return t == 16 ? Kind.BED_FOOT : t == 17 ? Kind.BED_HEAD : Kind.AIR;
        return b == -2 && a == 1 && t == 9 ? Kind.CHEST_LOG : Kind.AIR;
    }

    /** The crew's tube standing on end, up or down: bags along the walls, the bed at the bottom end or on a ledge, the table under the top end. */
    private static Kind upright(int up, int t, int a, int b) {
        if (Math.abs(a) == 2 && b == 0 && (t == 10 || t == 11 || t == 15 || t == 16)) return (t == 10 || t == 15) == up > 0 ? Kind.BAG : Kind.BAG_HEAD;
        if (b == 2 && a == 0 && t == 9) return Kind.CHEST_LOG;
        if (up > 0) {
            if (a == 0 && b == 0 && t == 18) return Kind.LEG;
            if (a == 0 && b == 0 && t == 17) return Kind.TABLE;
            if (b == 0 && Math.abs(a) == 1 && t == 18) return Kind.SEAT;
            if (b == -2 && a <= 0 && a > -2) return t == 13 ? a == 0 ? Kind.BED_FOOT : Kind.BED_HEAD : t == 12 ? Kind.LEDGE : Kind.AIR;
        } else if (t == 18 && b == -1 && a >= 0 && a < 2) return a == 0 ? Kind.BED_FOOT : Kind.BED_HEAD;
        return Kind.AIR;
    }

    /** The workshop: barrels on every wall, a bench and a cutter. */
    private Kind workshop(int t, int a, int b) {
        if (a == -2 && b == 0 && (t == 10 || t == 11)) return t == 10 ? Kind.CRAFTING : Kind.CUTTER;
        return t > 8 && Math.hypot(a, b) > 1.9 && hash(this.seed, a, b, t, 4) < 0.35 ? Kind.BARREL : Kind.AIR;
    }

    /** The gangway from the airlock, the frame with the tanks round it, and the landing deck; {@code d} from the node's height. */
    private Kind dock(int u, int d, int w) {
        if (u < NODE + LOCK_OUT + 1 || u > DECK_TO) return u == NODE + LOCK_OUT && d == -3 && Math.abs(w) <= 1 ? Kind.RIB : tank(u, d, w);
        if (u < DECK_FROM) {
            if (d == -2 && Math.abs(w) <= 1) return Kind.GRATE;
            if (d == -2 && Math.abs(w) == 2) return Kind.RIB;
            if (d == -3 && w == 0) return Kind.RIB;
            if (u == FRAME && Math.max(Math.abs(w), Math.abs(d)) == 3) return Math.abs(w) == 3 && Math.abs(d) == 3 ? Kind.ACCENT : Kind.RIB;
        } else {
            boolean edge = u == DECK_FROM || u == DECK_TO || Math.abs(w) == 5;
            if (Math.abs(w) <= 5 && d == -2) return edge ? (u + w) % 4 == 0 || (u + w) % 4 == 1 ? Kind.ACCENT : Kind.RIB
                    : Math.max(Math.abs(u - (DECK_FROM + DECK_TO) / 2), Math.abs(w)) == 3 ? Kind.TANK : Kind.PAD;
            if (d == -3 && (w == 0 || Math.abs(w) == 4 || u == DECK_FROM + 1 || u == DECK_TO - 1) && Math.abs(w) <= 4 && u > DECK_FROM && u < DECK_TO) return Kind.RIB;
            if (u == DECK_TO && w == 5 * this.torn && d > -2 && d <= 2) return d == 2 ? Kind.RED_LAMP : Kind.RIB;
        }
        return tank(u, d, w);
    }

    /** The ball tanks round the frame, each on a valve; the burst one an open shell with the flower in it. */
    private Kind tank(int u, int d, int w) {
        if (Math.abs(u - FRAME) > 11 || Math.max(Math.abs(d), Math.abs(w)) > TANK_OUT + 11) return Kind.NONE;
        for (int i = 0; i < 4; i++) {
            if (!this.tanks[i]) continue;
            int out = w * FOUR[i][0] + d * FOUR[i][1], b = w * FOUR[i][1] + d * FOUR[i][0], x = u - FRAME;
            if (x == 0 && b == 0 && out == 4) return i == this.burst ? Kind.RIB : Kind.VALVE;
            double dw = w - TANK_OUT * FOUR[i][0], dd = d - TANK_OUT * FOUR[i][1], r = Math.sqrt(x * x + dw * dw + dd * dd);
            if (i == this.burst) {
                Kind k = flower(x, dd, dw, r, i);
                if (k != Kind.NONE) return k;
                if (out > TANK_OUT + 2 * hash(this.seed, u, d, w, 5) - 1) continue; // its outer half is gone
            }
            if (r <= TANK_R && r > TANK_R - 1.1) return x == 0 ? Kind.ACCENT : Math.abs(x) == 4 ? Kind.RIB : Kind.TANK;
        }
        return Kind.NONE;
    }

    /** The flower a burst tank froze to, open away from the dock; {@code x, y, w} from the tank's middle, {@code out} the way it looks (index of {@link #FOUR}). */
    private Kind flower(double x, double y, double w, double r, int out) {
        double up = w * FOUR[out][0] + y * FOUR[out][1], b = w * FOUR[out][1] + y * FOUR[out][0]; // along the stem, across it (x is the other way across)
        if (r < 2.3) return up > 1 ? Kind.CLEAR : Kind.BLUE;
        for (double[] p : this.petals) {
            double flat = Math.cos(p[0]) * x + Math.sin(p[0]) * b, wide = Math.abs(Math.cos(p[0]) * b - Math.sin(p[0]) * x);
            double along = flat * Math.sin(p[1]) + up * Math.cos(p[1]), thick = Math.abs(up * Math.sin(p[1]) - flat * Math.cos(p[1])), part = along / p[2];
            if (part < 0.1 || part > 1 || thick > 0.75) continue;
            if (wide < p[3] * Math.sin(Math.PI * (0.12 + 0.86 * part))) return part > 0.8 ? Kind.CLEAR : wide < 0.5 ? Kind.BLUE : Kind.PACKED; // the midrib darker, the tip clear
        }
        return Kind.NONE;
    }

    /** How far the ring hangs down at this place: only where a disc drifted onto it. */
    private double sag(double u, double w) {
        if (this.picture != Picture.BENT) return 0;
        double a = Math.abs(Math.atan2(u, -this.side * w)); // from the middle of the bent side
        return 3.4 * smooth(0.75, 0.1, a);
    }

    /** The saw ring with its four arms and blades, its brace to the node, and the mast. */
    private Kind saw(int u, int y, int w) {
        int d = y - this.ring;
        double r = Math.hypot(u, w);
        if (u == NODE - 7 && Math.abs(d) <= 1 && Math.abs(w) <= 1) return Kind.RIB;
        if (r < RING_OUT && r > BLADE - 1 && d < 3 && d > -7) {
            int bent = d + (int) Math.round(sag(u, w));
            if (r >= RING_IN && Math.abs(bent) <= 1) return Math.abs(u) == Math.abs(w) || Math.abs(Math.abs(u) - Math.abs(w)) == 1 ? Kind.ACCENT : bent == 0 && r > 12.4 ? Kind.HULL : Kind.RIB;
            if ((u == 0 || w == 0) && bent == 0 && r > BLADE + 1) return r == BLADE + 2 ? Kind.ACCENT : Kind.ARM;
            if ((u == 0 || w == 0) && d == 0 && r == BLADE && sag(u, w) == 0) return Kind.SAW;
        }
        if (d >= 2 && w == 0 || d >= 2 && u == MAST) { // the mast
            if (u == MAST + 1 && w == 0 && y == this.top) return Kind.COLLECTOR;
            if (u == MAST && w == 0 && y < this.top) return (y - this.ring) % 9 == 4 ? Kind.INSULATOR : Kind.RIB;
            boolean bar = y < this.top - 1 && (this.top - y) % 9 == 3 && y > this.ring + 5;
            int wide = 1 + (this.top - y) / 12;
            if (bar && u == MAST && Math.abs(w) <= wide) return Math.abs(w) == wide ? Kind.ROD_UP : Kind.ARM;
            if (y == this.top - 1 && (u == MAST - 1 && w == 0 || u == MAST && Math.abs(w) == 1)) return Kind.ARM;
            if (y == this.top && (u == MAST - 1 && w == 0 || u == MAST && Math.abs(w) == 1)) return Kind.ROD_UP;
            if (d == 2 && u == MAST && Math.abs(w) == 1) return Kind.RIB;
        }
        return Kind.NONE;
    }

    /** The pinnacle: its foot, and above it the discs, each a slice of the same rock moved up. */
    private Kind ice(int u, int y, int w) {
        double r = Math.hypot(u, w);
        if (r > 30 || y > this.top) return Kind.NONE;
        if (y < this.cut && (y <= this.ring - 4 || r <= CLEAR) && (y != this.ring || r <= CORE)) {
            Kind k = code(RingTerrain.block(this.pinnacle, u, y + 0.5, w));
            if (k != Kind.NONE) return k;
        }
        for (int i = 0; i < this.lift.length; i++) {
            double su = u - this.slideU[i], sw = w - this.slideW[i];
            int at = y - this.lift[i];
            if (i == 0 && this.picture == Picture.BENT) { // the one that lies on the bent ring, askew
                if (r < CLEAR + 1.5) continue;
                su = u;
                sw = w + this.side * 19;
                at = (int) Math.floor(y - (this.ring - 1) + this.cuts[0] - 0.25 * sw * this.side);
            }
            if (at < this.cuts[i] || at >= this.cuts[i + 1] || Math.hypot(su, sw) > 10) continue;
            Kind k = code(RingTerrain.block(this.pinnacle, su, at + 0.5, sw));
            if (k != Kind.NONE) return k;
        }
        return Kind.NONE;
    }

    /** The catch net beside the ring, a bag with its mouth outwards: a mesh full of rocks, and a hole they drift out of. */
    private Kind net(int u, int d, int w) {
        double x = u + 3, y = d + 2, z = -this.side * w - 22.5, r = Math.sqrt(x * x + y * y + z * z); // z outwards
        if (d == 0 && Math.abs(u) == 4 && z > -10 && z < 0 && r > 8.4) return Kind.ARM;
        if (r > 17) return Kind.NONE;
        if (z >= 2.5 && z < 3.5 && Math.hypot(x, y) > 6.9 && Math.hypot(x, y) < 8.9) return Math.abs(x) <= 1 || Math.abs(y) <= 1 ? Kind.ACCENT : Kind.RIB;
        double hole = Math.sqrt(Math.pow(x + 4.5, 2) + Math.pow(y + 5.5, 2) + z * z);
        if (z < 2.5 && r > 7.4 && r < 8.4 && hole > 3.6 + hash(this.seed, u, d, w, 6)) return Kind.NET;
        // rocks: six inside, three on their way out of the hole
        for (int i = 0; i < this.chunks.size(); i++) {
            double a = i * 1.05, out = i < 6 ? 0 : 3.5 * (i - 5);
            double cx = i < 6 ? 4 * Math.cos(a) : -4.5 - 0.62 * out, cy = i < 6 ? 4 * Math.sin(a) : -5.5 - 0.72 * out, cz = i < 6 ? (i % 2 == 0 ? -2 : 1.5) : 0.8 * (i - 7);
            if (i < 6 && r > 7.2) continue;
            Kind k = body(this.chunks.get(i), x - cx, y - cy, z - cz);
            if (k != Kind.NONE) return k;
        }
        return Kind.NONE;
    }

    private static Kind body(RingTerrain.Body b, double dx, double dy, double dz) {
        return Math.abs(dx) > b.wide() || Math.abs(dy) > b.high() || Math.abs(dz) > b.wide() ? Kind.NONE : code(b.at(dx, dy, dz));
    }

    private static Kind code(byte block) {
        return switch (block) {
            case RingTerrain.ICE -> Kind.ICE;
            case RingTerrain.DIRTY -> Kind.DIRTY;
            case RingTerrain.DUST -> Kind.DUST;
            default -> Kind.NONE;
        };
    }

    // ---------------------------------------------------------------- which way things face

    /** Where the thing in this cell faces: 0 +u, 1 +w, 2 -u, 3 -w (quarter turns, as {@link RingTerrain#mine}). */
    public int facing(int u, int y, int w) {
        int x = u - NODE, d = y - this.ring, out = w > 0 ? 1 : 3; // away from the node along w
        Kind k = kind(u, y, w);
        boolean vertical = Math.abs(d) > 6;
        return switch (k) {
            case DOOR_LOWER, DOOR_UPPER -> x > 0 && w == 0 ? 0 : out;
            case BED_FOOT, BED_HEAD -> !vertical ? out : d > 0 ? 2 : 0;
            case CHEST_LOG -> !vertical ? 2 : d > 0 == (w > 0) ? 3 : 1;
            case CHEST_TORN -> (out + 2) % 4;
            // the high back of a seat away from the table
            case SEAT -> !vertical ? kind(u, y, w + 1) == Kind.LEG ? 3 : 1 : x > 0 ? 0 : 2;
            default -> 0;
        };
    }

    /** Whether the mine's bay in the ring holds the cell: for the tests. */
    static boolean inBay(int u, int w) {
        return Math.hypot(u - RingTerrain.BAY_OUT, w) < RingTerrain.BAY;
    }
}
