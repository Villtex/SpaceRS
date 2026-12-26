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
 * Saturn's rings (docs/planeten/saturn.md, Ziel 1): a flat disc of drifting ice rocks around the planet at x = z = 0, about ten
 * blocks thick, in the plane y = {@link #PLANE}. From the inside out: the sparse, dirty C ring, the dense, bright B ring with
 * the ice peaks piled up at its rim, the almost empty Cassini division and the A ring with its propellers and two gaps, the
 * Encke gap with the moon Pan and the Keeler gap, whose edges the moon Daphnis throws into waves. How dense the ring is at which
 * radius is the same in every world ({@link #LAYOUT}, tools/textures.py draws it on the ring seen from space); the rocks come
 * from the world's salt. Pure math, so it is testable without Minecraft.
 */
public final class RingTerrain {
    /** Radii of the edges, blocks (the real ones at 2.71 km a block; the two narrow gaps wider than real, 325 and 42 km). */
    public static final int INNER = 27_480, B_RING = 33_960, CASSINI = 43_400, A_RING = 45_090, OUTER = 50_480;
    static final int ENCKE = 49_300, ENCKE_HALF = 120, KEELER = 50_240, KEELER_HALF = 45;
    /** Height of the ring's middle. */
    public static final int PLANE = 128;
    /** Radius of the planet at the rings' scale: 2,700 of system space's 3,375 at the inner edge. */
    public static final double PLANET = INNER * 0.8;
    /** The blocks: nothing, ring ice, dirty ring ice, ring dust. */
    public static final byte NONE = 0, ICE = 1, DIRTY = 2, DUST = 3;
    static final long LAYOUT = 0x53617475726EL; // "Saturn"
    /** Pan stands at the angle 0 of the ring (+x), Daphnis at 90° (+z). */
    public static final int PAN_X = ENCKE, PAN_Z = 0, DAPHNIS_X = 0, DAPHNIS_Z = KEELER;
    /** The peaks stand this far inside the B ring's rim; the ring swells towards them from {@link #SWELL} blocks inside. */
    private static final int PEAKS = 330, SWELL = 420;
    /** The rocks: cell of the jittered grid, radius from, to, how far from the plane, chance at full density. */
    private static final double[][] SIZES = {{10.5, 3, 6, 2.5, 0.95}, {6.5, 1.6, 3.2, 4, 0.9}, {4, 0.7, 1.5, 6, 0.6}};
    /** Lines of clumps the ring's own gravity makes: turned this far from the direction of flight, radians. */
    private static final double WAKE_COS = Math.cos(0.42), WAKE_SIN = Math.sin(0.42);
    /** Propellers: cell along and across the ring, half length and width of a swept lobe, its middle from the rock's. */
    private static final double P_ALONG = 1_000, P_ACROSS = 640, LOBE_LONG = 170, LOBE_WIDE = 24, LOBE_ALONG = 165, LOBE_OUT = 20;

    /** The abandoned ice mines (docs/planeten/saturn-eismine.md): so many round the rim, their pinnacles at this radius. */
    public static final int MINES = 68, MINE_RADIUS = CASSINI - 35;
    /** What a mine sawed out of the ring: a bay of this radius, its middle this far from the pinnacle towards the dock. */
    static final int BAY = 42, BAY_OUT = 19;

    private RingTerrain() {}

    // ---------------------------------------------------------------- how dense

    /** Share of the full number of rocks at radius {@code r}, 0 to 1: rings, gaps and fine ringlets. */
    public static double density(double r) {
        if (r < INNER || r > OUTER) return 0;
        double n = fbm(r / 420, 0.5, 3, LAYOUT); // about -0.6…0.6
        if (r < B_RING) return clamp((r - INNER) / 200) * (0.05 + 0.05 * n + 0.12 * smooth(0.3, 0.36, n)); // plateaus stand out
        if (r < CASSINI) return clamp(0.86 + 0.3 * n);
        if (r < A_RING) return 0.004 + 0.05 * smooth(0.3, 0.36, n);
        double encke = Math.abs(r - ENCKE);
        if (encke < ENCKE_HALF) return encke < 8 ? 0.05 : 0; // a thin ringlet along Pan's orbit
        if (Math.abs(r - KEELER) < KEELER_HALF) return 0;
        return 0.5 + 0.25 * n;
    }

    /** Share of dirty rocks at radius {@code r}. */
    private static double dirt(double r) {
        return r < B_RING ? 0.65 : r < CASSINI ? 0.08 : r < A_RING ? 0.8 : 0.25;
    }

    /** Height of the ring's middle above {@link #PLANE} at x/z: 0 but beside Daphnis, on the inner edge ahead of it, on the outer behind. */
    static double wave(double x, double z) {
        double r = Math.hypot(x, z), off = r - KEELER, edge = Math.abs(off) - KEELER_HALF;
        if (edge < -20 || edge > 70 || z < 0) return 0;
        double s = Math.atan2(-x, z) * r * (off < 0 ? 1 : -1); // along the ring from Daphnis; the ring turns from +x to +z
        return s < 0 ? 0 : 22 * Math.sin(2 * Math.PI * s / 190) * Math.exp(-s / 900) * smooth(70, 0, edge) * smooth(0, 40, s);
    }

    /** How many of the rocks a place keeps: clumps in lines (none in the C ring), lobes the propellers swept empty. */
    public static double clumps(double x, double z, double r) {
        if (r < B_RING || r >= CASSINI && r < A_RING) return 1;
        double s = Math.atan2(z, x) * 39_000, across = r * WAKE_COS + s * WAKE_SIN, along = s * WAKE_COS - r * WAKE_SIN;
        double wake = smooth(-0.45, 0.35, noise(across / 46, along / 170, LAYOUT ^ 1));
        return r < CASSINI ? 0.45 + 0.55 * wake : (0.15 + 1.1 * wake) * swept(s, r);
    }

    /** 0 in the lobes of a propeller, above 1 along their rims, else 1. */
    private static double swept(double s, double r) {
        double[] p = propeller((long) Math.floor(s / P_ALONG), (long) Math.floor(r / P_ACROSS));
        if (p == null) return 1;
        double least = 9;
        for (int side = -1; side <= 1; side += 2) // the inner lobe runs ahead, the outer one behind
            least = Math.min(least, Math.hypot((s - p[0] + side * LOBE_ALONG) / LOBE_LONG, (r - p[1] - side * LOBE_OUT) / LOBE_WIDE));
        return least < 1 ? 0.03 : least < 1.5 ? 1.8 : 1;
    }

    /** The propeller of a cell: along the ring, radius and size of its rock; {@code null} for none. */
    private static double @org.jspecify.annotations.Nullable [] propeller(long i, long k) {
        long h = hash(LAYOUT ^ 2, i, k);
        if (unit(h) > 0.5) return null;
        double s = (i + 0.4 + 0.2 * unit(h = mix(h))) * P_ALONG, r = (k + 0.2 + 0.6 * unit(h = mix(h))) * P_ACROSS;
        return r < A_RING + 100 || r > ENCKE - ENCKE_HALF - 100 ? null : new double[] {s, r, 7 + 4 * unit(mix(h))};
    }

    // ---------------------------------------------------------------- the ice mines

    /** The ice mine nearest to x/z: x and z of its pinnacle, and where its dock points, quarter turns from +x towards +z. The same in every world. */
    public static int[] mine(double x, double z) {
        double step = 2 * Math.PI / MINES;
        long i = Math.floorMod(Math.round(Math.atan2(z, x) / step), (long) MINES);
        double a = (i + 0.6 * (unit(hash(LAYOUT ^ 10, i, 0)) - 0.5)) * step;
        return new int[] {(int) Math.round(MINE_RADIUS * Math.cos(a)), (int) Math.round(MINE_RADIUS * Math.sin(a)), Math.floorMod(Math.round(a / (Math.PI / 2)), 4)};
    }

    /** Whether x/z lies in the bay of an ice mine: its mast takes the lightning there. */
    public static boolean atMine(double x, double z) {
        return sawed(x, z, 0);
    }

    /** Whether a rock of radius {@code reach} at x/z would hang in the bay of an ice mine. */
    private static boolean sawed(double x, double z, double reach) {
        double r = Math.hypot(x, z);
        if (Math.abs(r - MINE_RADIUS) > 2 * BAY + reach) return false;
        int[] m = mine(x, z);
        double turn = m[2] * Math.PI / 2, dx = x - m[0] - BAY_OUT * Math.cos(turn), dz = z - m[1] - BAY_OUT * Math.sin(turn);
        return Math.hypot(dx, dz) < BAY + reach + 5 + 5 * noise(x / 14, z / 14, LAYOUT ^ 12);
    }

    /** The pinnacle a mine saws up, around 0/0/0: stout and upright, splinters leaning on it only up to {@code rough}. */
    static List<Body> pinnacle(double height, double rough, long h) {
        List<Body> all = new ArrayList<>();
        for (int side = 1; side >= -1; side -= 2) {
            double top = side > 0 ? height : 22;
            for (double y = side > 0 ? 0 : 5; y < top; ) {
                double r = 2 + 9.5 * Math.pow(1 - y / top, side > 0 ? 0.6 : 1);
                all.add(Rock.of(0, side * y, 0, r, 1.6, 0.04, h = mix(h)));
                for (int i = 0; i < 3 && side * y < rough; i++) {
                    double a = 2 * Math.PI * unit(h = mix(h)), slim = r * (0.3 + 0.2 * unit(h = mix(h)));
                    all.add(Rock.of(r * 0.8 * Math.cos(a), side * (y + r * unit(h = mix(h))), r * 0.8 * Math.sin(a), slim, 3, 0.04, h = mix(h)));
                }
                y += r * 0.9;
            }
        }
        return all;
    }

    // ---------------------------------------------------------------- the rocks

    /** A body of ice: its block at a place, inside its box of half widths {@code wide} and {@code high} around the middle. */
    public interface Body {
        double x();
        double y();
        double z();
        double wide();
        double high();
        byte at(double dx, double dy, double dz);
    }

    /** An ice rock: a ball cut by random planes, {@code stretch} times as high as wide. */
    private record Rock(double x, double y, double z, double r, double stretch, byte ice, boolean veins, double dust, long seed, double[] cuts) implements Body {
        static Rock of(double x, double y, double z, double r, double stretch, double dirt, long seed) {
            long h = mix(seed);
            double[] cuts = new double[r < 1.6 ? 12 : 36]; // nx, ny, nz, distance
            for (int i = 0; i < cuts.length; i += 4) {
                double up = 2 * unit(h = mix(h)) - 1, a = 2 * Math.PI * unit(h = mix(h)), flat = Math.sqrt(1 - up * up);
                cuts[i] = flat * Math.cos(a);
                cuts[i + 1] = up;
                cuts[i + 2] = flat * Math.sin(a);
                cuts[i + 3] = r * (0.6 + 0.35 * unit(h = mix(h)));
            }
            boolean dirty = unit(h = mix(h)) < dirt;
            return new Rock(x, y, z, r, stretch, dirty ? DIRTY : ICE, unit(h = mix(h)) < 0.3, dirty ? 0.35 : 0.1, h, cuts);
        }

        @Override
        public double wide() {
            return r;
        }

        @Override
        public double high() {
            return r * stretch;
        }

        @Override
        public byte at(double dx, double dy, double dz) {
            double h = dy / stretch, depth = r - Math.sqrt(dx * dx + h * h + dz * dz);
            for (int i = 0; i < cuts.length && depth >= 0; i += 4) depth = Math.min(depth, cuts[i + 3] - cuts[i] * dx - cuts[i + 1] * h - cuts[i + 2] * dz);
            if (depth < 0) return NONE;
            if (depth < 1 && dy > 0 && r > 1.6 && noise((x + dx) / 2.6, (z + dz) / 2.6, seed) > 1 - 2 * dust) return DUST; // it settles in patches
            // a layer of the other ice through some
            if (veins && r > 2.5 && Math.abs(cuts[0] * dx + cuts[1] * h + cuts[2] * dz - 0.2 * r) < 0.6) return ice == ICE ? DIRTY : ICE;
            return ice;
        }
    }

    /** A little moon: a rounded, cratered lump, with a sharp ridge of swept up ring ice round its waist {@code ridge} blocks wide (Pan). */
    private record Moon(double x, double y, double z, double core, double flat, double ridge, long seed) implements Body {
        @Override
        public double wide() {
            return core + ridge + 3;
        }

        @Override
        public double high() {
            return core * flat + 3;
        }

        @Override
        public byte at(double dx, double dy, double dz) {
            double d = Math.hypot(dx, dz), a = Math.atan2(dz, dx), lumps = 2 * noise(3 * Math.cos(a) + dy / 9, 3 * Math.sin(a), seed);
            double depth = core + lumps - Math.hypot(d, dy / flat);
            long h = seed;
            for (int i = 0; i < 9; i++) { // craters
                double up = 1.6 * unit(h = mix(h)) - 0.8, b = 2 * Math.PI * unit(h = mix(h)), c = core * (0.16 + 0.2 * unit(h = mix(h))), out = core * Math.sqrt(1 - up * up);
                depth = Math.min(depth, Math.sqrt(sq(dx - out * Math.cos(b)) + sq(dy - core * flat * up) + sq(dz - out * Math.sin(b))) - c);
            }
            double rim = core + ridge * (0.85 + 0.25 * noise(4 * Math.cos(a), 4 * Math.sin(a), seed ^ 1)) - d;
            if (ridge > 0 && d > core * 0.7 && rim > 0 && Math.abs(dy) < 1 + 5.5 * Math.min(1, rim / ridge)) return ICE;
            return depth < 0 ? NONE : depth < 2 ? DUST : DIRTY;
        }
    }

    /** Every body that may reach into the columns {@code x0…x1}, {@code z0…z1}. */
    public static List<Body> bodies(int x0, int z0, int x1, int z1, long salt) {
        List<Body> all = new ArrayList<>();
        double mx = (x0 + x1) / 2.0, mz = (z0 + z1) / 2.0, half = Math.hypot(x1 - x0, z1 - z0) / 2 + 1, r = Math.hypot(mx, mz);
        if (r < INNER - half - 10 || r > OUTER + half + 10) return all;
        for (int k = 0; k < SIZES.length; k++) {
            double cell = SIZES[k][0], reach = SIZES[k][2];
            for (long i = (long) Math.floor((x0 - reach) / cell); i * cell <= x1 + reach; i++)
                for (long j = (long) Math.floor((z0 - reach) / cell); j * cell <= z1 + reach; j++) rock(all, k, i, j, salt);
        }
        if (Math.abs(r - (CASSINI - PEAKS / 2.0)) < PEAKS / 2.0 + half + 50) peaks(all, mx, mz, half, salt);
        if (r > A_RING - half && r < ENCKE) {
            double s = Math.atan2(mz, mx) * 39_000;
            double[] p = propeller((long) Math.floor(s / P_ALONG), (long) Math.floor(r / P_ACROSS));
            if (p != null) all.add(Rock.of(p[1] * Math.cos(p[0] / 39_000), PLANE, p[1] * Math.sin(p[0] / 39_000), p[2], 0.85, 0.3, hash(salt ^ 7, (long) p[0], (long) p[1])));
        }
        near(all, new Moon(PAN_X, PLANE, PAN_Z, 24, 0.85, 14, LAYOUT ^ 5), mx, mz, half);
        near(all, new Moon(DAPHNIS_X, PLANE, DAPHNIS_Z, 13, 0.75, 4, LAYOUT ^ 6), mx, mz, half);
        return all;
    }

    /** A rock drifting by itself, 3 to 5 blocks wide, around 0/0/0 ({@link DriftRock}). */
    static Body drifting(long seed) {
        return rock(2.2 + 0.6 * unit(seed), seed);
    }

    /** A rock of its own around 0/0/0. */
    static Body rock(double radius, long seed) {
        return Rock.of(0, 0, 0, radius, 1, 0.4, seed);
    }

    /** The block at x/y/z. */
    public static byte block(int x, int y, int z, long salt) {
        return block(bodies(x, z, x, z, salt), x + 0.5, y + 0.5, z + 0.5);
    }

    /** The block of the first of {@code bodies} that fills the point x/y/z. */
    static byte block(List<Body> bodies, double x, double y, double z) {
        for (Body b : bodies) {
            double dx = x - b.x(), dy = y - b.y(), dz = z - b.z();
            if (Math.abs(dx) > b.wide() || Math.abs(dy) > b.high() || Math.abs(dz) > b.wide()) continue;
            byte block = b.at(dx, dy, dz);
            if (block != NONE) return block;
        }
        return NONE;
    }

    private static void near(List<Body> all, Body b, double mx, double mz, double half) {
        if (Math.hypot(b.x() - mx, b.z() - mz) < b.wide() + half) all.add(b);
    }

    /** The rock of size {@code k} in its grid's cell i/j, if there is one. */
    private static void rock(List<Body> all, int k, long i, long j, long salt) {
        long h = hash(salt ^ (k + 1), i, j);
        double[] size = SIZES[k];
        double x = (i + unit(h = mix(h))) * size[0], z = (j + unit(h = mix(h))) * size[0], r = Math.hypot(x, z);
        if (unit(h = mix(h)) >= size[4] * density(r) * clumps(x, z, r)) return;
        double radius = size[1] + (size[2] - size[1]) * sq(unit(h = mix(h)));
        if (sawed(x, z, radius)) return;
        double swell = smooth(CASSINI - SWELL, CASSINI - 60, r) * (r < CASSINI ? 1 : 0); // the ice piles up at the B ring's rim
        double y = (unit(h = mix(h)) + unit(h = mix(h)) - 1) * (size[3] + 16 * swell);
        all.add(Rock.of(x, PLANE + wave(x, z) + y, z, radius, 0.8 + 0.4 * unit(h = mix(h)), dirt(r), h));
    }

    /** The ice peaks at the rim of the B ring near mx/mz: 60 to 120 blocks high, a third of that below the plane. */
    private static void peaks(List<Body> all, double mx, double mz, double half, long salt) {
        double cell = 64, turn = CASSINI / cell; // cells along the rim per radian
        double a = Math.atan2(mz, mx) * turn, reach = (half + 50) / cell + 1;
        for (long i = (long) Math.floor(a - reach); i <= a + reach; i++) {
            for (int row = 0; row < 3; row++) {
                long h = hash(salt ^ 4, Math.floorMod(i, Math.round(2 * Math.PI * turn)), row);
                if (unit(h) > (row == 0 ? 0.75 : 0.6)) continue;
                double b = (i + unit(h = mix(h))) / turn, r = CASSINI - 40 - (row + 0.8 * unit(h = mix(h))) * (PEAKS - 60) / 3.0;
                double x = r * Math.cos(b), z = r * Math.sin(b);
                double height = row == 0 ? 60 + 60 * unit(h = mix(h)) : 25 + 50 * unit(h = mix(h));
                if (Math.hypot(x - mx, z - mz) < half + 50 && !sawed(x, z, 1.7 * (7 + 0.09 * height))) peak(all, x, z, height, h);
            }
        }
    }

    /** One peak: slabs of ice on end, piled on each other, slimmer upwards and a little askew, the last ones drifting loose; the same shorter downwards. */
    private static void peak(List<Body> all, double x, double z, double height, long h) {
        double foot = 6 + 0.09 * height, leanX = 0.3 * (unit(h = mix(h)) - 0.5), leanZ = 0.3 * (unit(h = mix(h)) - 0.5);
        for (int side = 1; side >= -1; side -= 2) {
            double top = side > 0 ? height : height / 3;
            for (double y = side > 0 ? 0 : foot; y < top; ) {
                double r = 1 + foot * Math.pow(1 - y / top, 1.15), px = x + leanX * y, pz = z + leanZ * y;
                all.add(Rock.of(px, PLANE + side * y, pz, r, 2, 0.04, h = mix(h)));
                for (int i = 0; i < 3 && r > 2; i++) { // splinters leaning on it, each with a point of its own
                    double a = 2 * Math.PI * unit(h = mix(h)), out = r * (0.6 + 0.5 * unit(h = mix(h))), slim = r * (0.3 + 0.3 * unit(h = mix(h)));
                    all.add(Rock.of(px + out * Math.cos(a), PLANE + side * (y + r * unit(h = mix(h))), pz + out * Math.sin(a), slim, 3.4, 0.04, h = mix(h)));
                }
                y += r * (y > 0.8 * top ? 3.2 : 1.3);
            }
        }
    }

    private static double sq(double v) {
        return v * v;
    }

    // ---------------------------------------------------------------- light

    /** Ticks in which a place in the ring goes once round the planet: its day (docs/planeten/saturn.md: 60 minutes). */
    public static final double DAY = 72_000;
    /** The sun stands this high over the ring plane, radians (15°; Saturn's tilt lets it reach 27°). */
    private static final double SUN_HEIGHT = Math.toRadians(15);
    /** Width of the planet's half shadow, radians. */
    private static final double DUSK = Math.toRadians(2);

    /** Unit vector to the sun, whose bearing in the ring is {@code angle} (radians from +x towards +z). */
    public static double[] sun(double angle) {
        return new double[] {Math.cos(SUN_HEIGHT) * Math.cos(angle), Math.sin(SUN_HEIGHT), Math.cos(SUN_HEIGHT) * Math.sin(angle)};
    }

    /** Share of the sun seen from x/z (in the ring plane), 0 in the planet's shadow. */
    public static double sunlight(double x, double z, double sunAngle) {
        double r = Math.hypot(x, z);
        if (r <= PLANET) return 1;
        double[] s = sun(sunAngle);
        double apart = Math.acos(Math.clamp(-(x * s[0] + z * s[2]) / r, -1, 1)), planet = Math.asin(PLANET / r);
        return clamp((apart - planet) / DUSK + 0.5);
    }
}
