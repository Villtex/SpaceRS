package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.noise;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Ganymede's terrain (docs/planeten/ganymed.md, "Gelände"): a crust broken into pieces. Old dark pieces stand high, with
 * stepped walls, craters and curved furrows; bright pieces and the bands between them are rows of tilted fault blocks,
 * ridges with flat tops, or smooth ice with open rifts. Frost lies on the slopes that face the pole, dark dust gathers in
 * the troughs. The large pattern is the same in every world ({@link #LAYOUT}, tools/textures.py draws it on the globe);
 * craters and small forms come from the world's salt. Pure math, so it is testable without Minecraft.
 */
public final class GanymedeTerrain {
    /** Biomes (continentalness = code / 10). */
    public static final int DARK = 0, BRIGHT = 1, POLAR = 2, SMOOTH = 3;
    public static final float MIN = -64, MAX = 320;
    static final long LAYOUT = 0x47616E796D656465L; // "Ganymede"
    /** Polar biome beyond this |z|, 45° (z spans ±9,375); the frost itself grows slowly from the equator on. */
    static final double POLE = 4_700;
    private static final double BASE = 78, CELL = 2_800, PATCH = 1_100;
    /** x, z, radius: Galileo Regio (36° N 138° W), Memphis Facula (14° N 132° W), Osiris (38° S 166° W), Gilgamesh (63° S 125° W). */
    static final double[] GALILEO = {-14_375, -3_750, 3_300}, MEMPHIS = {-13_740, -1_470, 390}, OSIRIS = {-17_300, 3_950, 150},
            GILGAMESH = {-13_000, 6_545, 680};
    /** As {@link CallistoTerrain#rings} wants them: radius of the middle, of the outer ring, number of rings. */
    private static final double[] GILGAMESH_RINGS = {0, 0, 175, 640, 4};
    /** Enki Catena (39° N 14° W): centre x, z, direction. */
    static final double[] ENKI = {-1_444, -4_046, 0.7};
    /** The listening post in a rift of Arbela Sulcus ({@link ListeningPost}): within CLEAR blocks the ice beside the rift is level and no crater reaches in. */
    public static final int POST_X = 1_509, POST_Z = 3_024;
    static final int CLEAR = 60;

    /** How the ground of a band or bright patch is broken: tilted blocks, flat-topped ridges, smooth ice, fine ridges. */
    private static final int TILT = 0, HORST = 1, SHEET = 2, FINE = 3;

    /** A long band: centre, direction, half length, half width, style. */
    record Band(double x, double z, double cos, double sin, double length, double width, int style, long seed) {}

    /** 14 bands across everything, then Uruk Sulcus (1° N 160° W) and Arbela Sulcus (21° S 350° W); later ones cut earlier ones. */
    static final Band[] BANDS = new Band[16];

    static {
        for (int j = 0; j < 14; j++) {
            long s = hash(LAYOUT ^ 27, j, 0);
            double x = (unit(s) - 0.5) * 37_500, z = (unit(s = mix(s)) - 0.5) * 15_000, a = Math.PI * unit(s = mix(s));
            double length = 1_800 + 3_500 * unit(s = mix(s)), width = 110 + 260 * sq(unit(s = mix(s)));
            BANDS[j] = band(j, x, z, a, length, width, style(unit(mix(s)), 0.4, 0.6, 0.9));
        }
        BANDS[14] = band(14, -16_700, -80, 0.35, 2_500, 620, TILT);
        BANDS[15] = band(15, 1_062, 2_198, 1.25, 2_300, 260, SHEET);
    }

    private GanymedeTerrain() {}

    /** What lies on top: {@code CLIFF} is bare, {@code RIFT} the walls and floor of an open rift. */
    public enum Ground { DARK, BRIGHT, FROST, SMOOTH, RIFT, CLIFF }

    /** {@code cap}: from this y on up the rock is dark (the dark land is a thin cover on clean ice); at a rift, the height of its rim. */
    public record Point(double height, int region, Ground ground, int cap) {}

    /** One column without looking at its neighbours. {@code level}: the height without ridges and craters. */
    private record Column(double height, double level, double top, boolean dark, int style, boolean floor, boolean fresh, boolean rift) {}

    public static double height(int x, int z, long salt) {
        return column(x, z, salt).height;
    }

    public static int region(int x, int z, long salt) {
        return region(x, z, column(x, z, salt), salt);
    }

    private static int region(int x, int z, Column c, long salt) {
        return Math.abs(z) + 300 * fbm(x / 500.0, z / 500.0, 2, salt ^ 8) > POLE ? POLAR : c.dark ? DARK : c.style == SHEET ? SMOOTH : BRIGHT;
    }

    public static Point at(int x, int z, long salt) {
        Column c = column(x, z, salt);
        double east = (height(x + 2, z, salt) - c.height) / 2, south = (height(x, z + 2, salt) - c.height) / 2;
        // the slope towards the pole (near the equator: towards the east) stays cold
        double pole = clamp(Math.abs(z) / 1_500.0) * Math.signum(z), facing = -(south * pole + east * (1 - 0.6 * Math.abs(pole)));
        double cold = 0.9 * facing + 1.3 * (Math.abs(z) / 9_375.0 - 0.42) + 0.35 * fbm(x / 45.0, z / 45.0, 2, salt ^ 9)
                + (c.floor ? -0.45 : 0.05) + (c.dark ? -0.12 : 0) + (c.fresh ? 1.2 : 0);
        Ground ground = c.rift ? Ground.RIFT
                : Math.hypot(east, south) > 1.6 ? Ground.CLIFF
                : cold > 0.3 ? Ground.FROST
                : c.dark || c.floor ? Ground.DARK
                : c.style == SHEET ? Ground.SMOOTH : Ground.BRIGHT;
        int cap = c.rift ? (int) c.level : c.dark ? (int) (c.top - 11 + 4 * fbm(x / 60.0, z / 60.0, 2, salt ^ 10)) : (int) MAX;
        return new Point(c.height, region(x, z, c, salt), ground, cap);
    }

    private static Column column(int x, int z, long salt) {
        double wx = x + 260 * fbm(x / 2_200.0, z / 2_200.0, 2, LAYOUT ^ 11), wz = z + 260 * fbm(x / 2_200.0, z / 2_200.0, 2, LAYOUT ^ 12);
        // the piece of crust: the nearest of a jittered grid of centres
        int cx = (int) Math.floor(wx / CELL), cz = (int) Math.floor(wz / CELL), ai = 0, ak = 0;
        double best = Double.MAX_VALUE, ax = 0, az = 0;
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                double px = centre(i, i, k, 25), pz = centre(k, i, k, 26), d = sq(wx - px) + sq(wz - pz);
                if (d < best) {
                    best = d;
                    ai = i;
                    ak = k;
                    ax = px;
                    az = pz;
                }
            }
        }
        boolean galileo = galileo(ax, az), dark = dark(ai, ak, ax, az);
        // the bands along its borders; of several, the one with the highest seed cuts the others
        long band = 0; // the seed of the band or patch the column lies in, 0 in the dark land
        double u = 0, v = 0, half = 0, edge = 1e9; // along and across it, its half width; distance to the bright land
        int style = -1;
        for (int i = ai - 2; i <= ai + 2; i++) {
            for (int k = ak - 2; k <= ak + 2; k++) {
                if (i == ai && k == ak) continue;
                double bx = centre(i, i, k, 25), bz = centre(k, i, k, 26), nx = bx - ax, nz = bz - az, l = Math.hypot(nx, nz);
                nx /= l;
                nz /= l;
                double d = ((ax + bx) / 2 - wx) * nx + ((az + bz) / 2 - wz) * nz;
                if (d > 640 || galileo && galileo(bx, bz)) continue; // Galileo Regio is one piece
                boolean first = ai < i || ai == i && ak < k;
                long s = first ? hash(hash(LAYOUT ^ 22, ai, ak), i, k) : hash(hash(LAYOUT ^ 22, i, k), ai, ak);
                if (unit(mix(s ^ 9)) < 0.42) { // no band: two dark pieces are one, a bright one begins at the border
                    if (!dark(i, k, bx, bz)) edge = Math.min(edge, d);
                    continue;
                }
                double w = 110 + 480 * sq(unit(mix(s ^ 1)));
                if (d >= w) edge = Math.min(edge, d - w);
                else if (band == 0 || Long.compareUnsigned(s, band) > 0) {
                    band = s;
                    half = w;
                    v = first ? d : -d;
                    u = first ? wz * nx - wx * nz : wx * nz - wz * nx;
                    style = style(unit(mix(s ^ 2)), 0.45, 0.72, 0.9);
                }
            }
        }
        for (int j = galileo ? 14 : 0; j < BANDS.length; j++) {
            Band b = BANDS[j];
            double along = (wx - b.x) * b.cos + (wz - b.z) * b.sin, across = (wz - b.z) * b.cos - (wx - b.x) * b.sin;
            if (Math.abs(along) >= b.length) continue;
            double w = b.width * Math.sqrt(1 - sq(sq(along / b.length))), out = Math.abs(across) - w;
            if (out < 0) {
                band = b.seed;
                u = along;
                v = across;
                half = w;
                style = b.style;
            } else edge = Math.min(edge, out);
        }

        double post = Math.hypot(x - POST_X, z - POST_Z), site = post < CLEAR + 40 ? smooth(CLEAR + 40, CLEAR, post) : 0;
        double level = swell(x, z, salt), top = level, h = 0;
        if (site > 0) level += site * (swell(POST_X, POST_Z, salt) - level);
        boolean floor = false, rift = false;
        if (band != 0) {
            level -= 4 + 14 * unit(mix(band ^ 3));
            dark = false;
        } else if (!dark) { // a bright piece: a mosaic of patches, each broken in its own direction
            band = patch(wx, wz);
            double a = Math.PI * unit(mix(band ^ 4));
            u = wx * Math.cos(a) + wz * Math.sin(a);
            v = wz * Math.cos(a) - wx * Math.sin(a);
            half = 1e9;
            style = style(unit(mix(band ^ 2)), 0.35, 0.55, 0.7);
            level += 2 + 12 * unit(mix(band ^ 3));
        }
        if (!dark) {
            v += 16 * fbm(u / 300, v / 900, 2, band ^ 8);
            double q = unit(mix(band ^ 6));
            boolean flip = (mix(band) & 2) == 0; // which way the blocks are tilted
            switch (style) {
                case TILT -> {
                    double p = 95 + 75 * q, high = 0.27 * p;
                    Block b = block(v, u, p, band), c = block(v, u, p / 5, band ^ 77);
                    h = high * b.strength * tilted(b.t, flip, 0.2);
                    h += 5 * c.strength * (1 - Math.abs(2 * c.t - 1)) * smooth(0.05, 0.3, h / high); // small steps on the block's back
                    floor = h < 0.13 * high;
                    h = Math.max(h, 0.13 * high);
                }
                case HORST -> {
                    Block b = block(v, u, 70 + 50 * q, band);
                    double t = Math.abs(2 * b.t - 1); // 0 = middle of the ridge
                    h = (12 + 14 * q) * (0.4 + 0.6 * b.strength) * (0.55 * smooth(0.62, 0.52, t) + 0.45 * smooth(0.45, 0.36, t));
                    floor = h < 0.5;
                }
                case SHEET -> {
                    level -= 5;
                    h = 1.6 * (1 - site) * Math.sin(2 * Math.PI * v / 38) * smooth(-0.2, 0.3, fbm(u / 300, v / 60, 2, band ^ 9));
                    double depth = rift(u, v, band);
                    rift = depth >= 0;
                    h -= Math.max(0, depth);
                }
                default -> {
                    Block b = block(v, u, 30 + 16 * q, band);
                    h = (6 + 5 * q) * b.strength * tilted(b.t, flip, 0.3);
                    floor = h < 1;
                }
            }
            if (half < 1e9 && !rift) h *= 0.3 + 0.7 * smooth(0, 26, half - Math.abs(v)); // a trough at the foot of the walls
        } else {
            // stepped walls towards the bright land, low in some places, so that one can walk up
            double rise = 34 * (0.35 + 0.65 * smooth(-0.35, 0.3, fbm(x / 420.0, z / 420.0, 2, salt ^ 13)));
            double e = edge + 14 * fbm(x / 45.0, z / 45.0, 2, salt ^ 14), wall = 0.5 * smooth(0, 7, e) + 0.2 * smooth(10, 30, e) + 0.3 * smooth(30, 37, e);
            top += rise;
            level += rise * wall;
            double facula = facula(x, z);
            h = (1 - 0.7 * facula) * 2.5 * fbm(x / 120.0, z / 120.0, 3, salt ^ 2) - 3 * facula;
            // furrows: troughs with raised rims on arcs round a far centre, broken into pieces
            double d = Math.hypot(x + 11_000, z - 2_500) + 90 * fbm(x / 900.0, z / 900.0, 2, salt ^ 15), n = Math.round(d / 330);
            double m = Math.abs(d - 330 * n - 60 * (unit(hash(salt ^ 16, (long) n, 0)) - 0.5));
            if (m < 60 && facula < 0.5) {
                double on = wall * smooth(-0.25, 0.05, noise(n * 3.7, Math.atan2(z - 2_500, x + 11_000) * 14, salt ^ 17));
                h += on * (m < 24 ? 4 - 19 * smooth(24, 11, m) : 4 * smooth(60, 24, m));
                floor = on > 0.5 && m < 13;
            }
            if (facula > 0.5) {
                dark = false; // a palimpsest: the bright ghost of a crater the ice has levelled
                style = FINE;
            }
        }
        // Gilgamesh: a young basin over all of it, a smooth middle in rings of rough mountains
        double g = Math.hypot(x - GILGAMESH[0], z - GILGAMESH[1]), keep = smooth(GILGAMESH[2], GILGAMESH[2] + 90, g);
        if (keep < 1) {
            double rough = smooth(190, 260, g) * 34 * Math.max(0, fbm(x / 95.0, z / 95.0, 2, salt ^ 41));
            level = BASE + (level - BASE) * keep;
            h = h * keep + (1 - keep) * (rough - 6 + 2.2 * CallistoTerrain.rings(x, z, g, GILGAMESH_RINGS, salt ^ 40));
            if (keep < 0.5) {
                dark = floor = rift = false;
                style = g < 190 ? SHEET : FINE;
            }
        }

        // impacts stamp out what was there; fewer in the younger bright land
        Impacts hit = new Impacts();
        hit.h = h;
        double chance = dark ? 1 : 0.4;
        craters(x, z, salt ^ 0x6A, 70, 0.4 * chance, 4, 11, hit);
        craters(x, z, salt ^ 0x6B, 260, 0.6 * chance, 12, 42, hit);
        craters(x, z, salt ^ 0x6C, 950, 0.75 * chance, 50, 170, hit);
        double along = (x - ENKI[0]) * Math.cos(ENKI[2]) + (z - ENKI[1]) * Math.sin(ENKI[2]), across = (z - ENKI[1]) * Math.cos(ENKI[2]) - (x - ENKI[0]) * Math.sin(ENKI[2]);
        if (Math.abs(across) < 90 && Math.abs(along) < 520) for (int k = -6; k <= 6; k++) hit.add(Math.hypot(along - 62 * k, across), 36 - 1.6 * Math.abs(k), true);
        ray(x, z, OSIRIS[0], OSIRIS[1], OSIRIS[2], LAYOUT ^ 90, hit);
        double cell = 5_000;
        cx = (int) Math.floor(x / cell);
        cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(LAYOUT ^ 91, i, k);
                if (unit(s) < 0.5) ray(x, z, (i + unit(s = mix(s))) * cell, (k + unit(s = mix(s))) * cell, 45 + 50 * unit(mix(s)), s, hit);
            }
        }
        if (hit.erased > 0.5) floor = rift = false;
        return new Column(Math.max(MIN + 10, Math.min(MAX - 10, level + hit.h)), level, top, dark, style, floor || hit.floor, hit.fresh, rift);
    }

    /** The long swells of the ground, everywhere. */
    private static double swell(int x, int z, long salt) {
        return BASE + 9 * fbm(x / 2_500.0, z / 2_500.0, 2, salt ^ 1);
    }

    /** Centre of a piece of crust, one coordinate ({@code cell} = i or k). */
    private static double centre(int cell, int i, int k, int which) {
        return (cell + 0.12 + 0.76 * unit(hash(LAYOUT ^ which, i, k))) * CELL;
    }

    private static boolean galileo(double x, double z) {
        return Math.hypot(x - GALILEO[0], z - GALILEO[1]) < GALILEO[2];
    }

    private static boolean dark(int i, int k, double x, double z) {
        return galileo(x, z) || unit(mix(hash(LAYOUT ^ 21, i, k) ^ 5)) < 0.6;
    }

    private static Band band(int j, double x, double z, double a, double length, double width, int style) {
        return new Band(x, z, Math.cos(a), Math.sin(a), length, width, style, mix(LAYOUT ^ 23 ^ j) | 1);
    }

    private static int style(double r, double tilt, double horst, double sheet) {
        return r < tilt ? TILT : r < horst ? HORST : r < sheet ? SHEET : FINE;
    }

    /** The seed of the patch of a bright piece a column lies in. */
    private static long patch(double wx, double wz) {
        int px = (int) Math.floor(wx / PATCH), pz = (int) Math.floor(wz / PATCH);
        double best = Double.MAX_VALUE;
        long seed = 0;
        for (int i = px - 1; i <= px + 1; i++) {
            for (int k = pz - 1; k <= pz + 1; k++) {
                long s = hash(LAYOUT ^ 24, i, k);
                double d = sq(wx - (i + unit(s)) * PATCH) + sq(wz - (k + unit(mix(s))) * PATCH);
                if (d < best) {
                    best = d;
                    seed = mix(s ^ 7);
                }
            }
        }
        return seed;
    }

    /** Palimpsests: Memphis Facula, and per 4,500-block cell maybe one more; 1 inside, 0 outside. */
    private static double facula(int x, int z) {
        double cell = 4_500, in = smooth(MEMPHIS[2], 0.9 * MEMPHIS[2], Math.hypot(x - MEMPHIS[0], z - MEMPHIS[1]));
        int i = (int) Math.floor(x / cell), k = (int) Math.floor(z / cell);
        long s = hash(LAYOUT ^ 51, i, k);
        if (unit(s) >= 0.6) return in;
        double px = (i + 0.1 + 0.8 * unit(s = mix(s))) * cell, pz = (k + 0.1 + 0.8 * unit(s = mix(s))) * cell, r = 120 + 160 * unit(mix(s));
        return Math.max(in, smooth(r, 0.9 * r, Math.hypot(x - px, z - pz)));
    }

    /** Where a column lies across its block of an irregular row, 0..1, and how high the block is there (it swells and fades along the row). */
    private record Block(double t, double strength) {}

    private static Block block(double v, double u, double p, long seed) {
        long n = (long) Math.floor(v / p);
        if (v < border(n, p, seed)) n--;
        else if (v >= border(n + 1, p, seed)) n++;
        double lo = border(n, p, seed);
        return new Block((v - lo) / (border(n + 1, p, seed) - lo), Math.max(0.2, Math.min(1.1, 0.68 + 0.55 * noise(u / (4 * p), n, seed ^ 31))));
    }

    private static double border(long n, double p, long seed) {
        return (n + 0.7 * (unit(hash(seed, n, 1)) - 0.5)) * p;
    }

    /** Profile of a tilted block: a scarp over the first {@code scarp} of its width, then its long back. */
    private static double tilted(double t, boolean flip, double scarp) {
        if (flip) t = 1 - t;
        return t < scarp ? smooth(0, scarp, t) : (1 - t) / (1 - scarp);
    }

    /** Depth of the lens-shaped open rifts of a smooth sheet; 0 on their rims (3 blocks), -1 elsewhere. */
    private static double rift(double u, double v, long seed) {
        double cu = 420, cv = 130, depth = -1;
        int i0 = (int) Math.floor(u / cu), k0 = (int) Math.floor(v / cv);
        for (int i = i0 - 1; i <= i0 + 1; i++) {
            for (int k = k0 - 1; k <= k0 + 1; k++) {
                long s = hash(seed ^ 41, i, k);
                if (unit(s) > 0.45) continue;
                double du = u - (i + unit(s = mix(s))) * cu, dv = v - (k + unit(s = mix(s))) * cv;
                double along = du * 0.97 + dv * 0.24, across = Math.abs(dv * 0.97 - du * 0.24 + 5 * noise(du / 30, 0, s));
                double length = 90 + 170 * unit(s = mix(s)), t = Math.abs(along) / length, w = 2 + (3 + 5 * unit(mix(s))) * (1 - t * t);
                if (t < 1 && across < w) depth = Math.max(depth, 48 * smooth(w, 0.5 * w, across) * smooth(1, 0.4, t)); // a floor to walk on, rising to the rim at both ends
                else if (t < 1.03 && across < w + 3) depth = Math.max(depth, 0);
            }
        }
        return depth;
    }

    /** The impacts at a column: what they leave of the height {@link #h}, and the ground they make. */
    private static final class Impacts {
        double h, erased;
        boolean fresh, floor;

        /** A crater of radius {@code r} at distance {@code d}: a bowl with a rim, from r 60 with a dome of ice in a central pit. */
        void add(double d, double r, boolean young) {
            double t = d / r;
            if (t >= 1.9) return;
            double keep = smooth(0.7, 1.15, t), depth = Math.min(0.34 * r, 8 + 0.1 * r) * (young ? 1 : 0.65), rim = 0.38 * depth;
            h *= keep;
            erased = Math.max(erased, 1 - keep);
            if (t < 1) {
                h += (depth + rim) * (r < 40 ? t * t : smooth(0.55, 1, t)) - depth;
                boolean dome = r >= 60;
                if (dome) h += depth * (smooth(0.24, 0.05, t) - 0.45 * smooth(0.36, 0.3, t) * smooth(0.2, 0.26, t));
                floor = t < 0.5 && !(dome && t < 0.24);
                if (young && t > 0.55 || dome && t < 0.2) fresh = true;
            } else {
                h += rim * sq((1.9 - t) / 0.9);
                floor = false;
                if (t < (young ? 1.37 : 1.12)) fresh = true;
            }
        }
    }

    /** Per cell maybe one crater of radius {@code r0..r1} (small ones more often; 1.9 r stays within a cell). */
    private static void craters(int x, int z, long salt, double cell, double chance, double r0, double r1, Impacts out) {
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt, i, k);
                if (unit(s) >= chance) continue;
                double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell, r = r0 + (r1 - r0) * sq(unit(s = mix(s)));
                double d = Math.hypot(x - px, z - pz);
                if (d < 1.9 * r && Math.hypot(px - POST_X, pz - POST_Z) > 1.9 * r + CLEAR) out.add(d * (1 + 0.05 * noise(x / (0.4 * r), z / (0.4 * r), s)), r, unit(mix(s)) < 0.3);
            }
        }
    }

    /** A young crater with streaks of white ice out to 9 r. */
    private static void ray(int x, int z, double px, double pz, double r, long s, Impacts out) {
        double dx = x - px, dz = z - pz, d = Math.hypot(dx, dz), t = d / r;
        if (t >= 9) return;
        out.add(d, r, true);
        // noise on a circle: the same value all along one direction, so it draws straight rays
        if (t < 1.6 || fbm(dx / d * 9, dz / d * 9, 2, s ^ 5) + 0.3 * fbm(x / 25.0, z / 25.0, 2, s ^ 6) > 0.02 + 0.045 * t) out.fresh = true;
    }

    private static double sq(double v) {
        return v * v;
    }
}
