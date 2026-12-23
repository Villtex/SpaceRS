package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.noise;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

import org.jspecify.annotations.Nullable;

/**
 * Europa column by column (docs/planeten/europa.md, "Gelände"): an ice shell floating on an ocean above a sea floor. The
 * shell is a smooth bright plain crossed by double ridges stained by salt, with chaos areas of tilted floes over thin
 * ice and open cracks, the ray crater Pwyll, very few other craters and fields of ice blades at the equator; the sea
 * floor has vent fields with chimneys. North is -z, west -x. Pure math, so it is testable without Minecraft.
 */
public final class EuropaTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10). */
    public static final int PLAINS = 0, CHAOS = 1, SPIKES = 2;
    /** Water fills everything below this height that is neither ice nor rock (the dimension's sea_level). */
    public static final int SEA = 88;
    static final double PLAIN = 96, FLOOR = -20;
    /** All rock lies below, all ice above. */
    static final int SPLIT = 43;
    /** Thinnest and thickest ice of the plains. */
    static final double THIN = 24, THICK = 40;
    /** Conamara Chaos (10° N 273° W) and the crater Pwyll (25° S 271° W): x, z, radius. */
    static final double[] CONAMARA = {5_437, -625, 300}, PWYLL = {5_562, 1_562, 45};
    /** The drilling station's shaft ({@link EuropaStation}): no small ridge, crater or blade within CLEAR blocks, whatever the world. */
    static final int STATION_X = 5_128, STATION_Z = -1_016, CLEAR = 60;
    /** The great double ridges are Europa's real landmarks: the same in every world and on the globe (tools/textures.py, planets()). */
    static final long LINES_SALT = 0x4575726F7061L;
    static final int LINES = 70;
    private static final java.util.List<Line> GREAT = new java.util.ArrayList<>();

    static {
        for (int j = 0; j < LINES; j++) {
            long s = hash(LINES_SALT, j, 0);
            double x = (unit(s) - 0.5) * 22_500, z = (unit(s = mix(s)) - 0.5) * 11_250, a = Math.PI * unit(s = mix(s));
            double len = 3_000 + 9_000 * unit(s = mix(s)), size = unit(s = mix(s));
            boolean arcs = unit(s = mix(s)) < 0.3; // chains of arcs with cusps, as only Europa has them
            double wave = arcs ? 700 + 500 * unit(s = mix(s)) : 3_000 + 3_000 * unit(s = mix(s));
            double amp = arcs ? 0.13 * wave : 60 + 240 * unit(mix(s));
            for (int round = -1; round <= 1; round++) { // a ridge that leaves the map in the east comes back in the west
                double cx = x + round * 22_500;
                if (Math.abs(cx) - len / 2 - amp < 11_250) GREAT.add(new Line(cx, z, Math.cos(a), Math.sin(a), len / 2, amp, wave, arcs, 12 + 18 * size, 6 + 9 * size, j));
            }
        }
    }

    private EuropaTerrain() {}

    /** What the top of the ice is made of. */
    public enum Ice { CLEAR, SALT, SNOW, SKIN }

    /** What the sea floor is made of; {@link #VENT}: rock with a vent's mouth on top. */
    public enum Bed { SILT, ROCK, VENT }

    /**
     * One column: ice fills {@code bottom <= y < top} (nothing if both are equal: an open crack), rock {@code y < floor}, water what
     * is left below {@link #SEA}.
     */
    public record Column(int top, int bottom, int floor, int region, Ice ice, Bed bed) {
        public boolean solid(int y) {
            return y < floor || y >= bottom && y < top;
        }
    }

    public static Column at(int x, int z, long salt) {
        double[] sea = seaFloor(x, z, salt);
        int floor = (int) Math.round(sea[0]);
        Bed bed = sea[2] > 0 ? Bed.VENT : sea[1] > 0.5 ? Bed.ROCK : Bed.SILT;

        double inside = chaos(x, z, salt); // blocks inside the edge of a chaos area
        Ridge ridge = new Ridge();
        localRidges(x, z, salt, ridge);
        for (Line l : GREAT) ridge.add(l, x, z);
        // the shell thins towards the chaos areas, a dome in the ice seen from below
        double thick = (THIN + THICK) / 2 + (THICK - THIN) / 2 * Math.max(-1, Math.min(1, 2 * fbm(x / 700.0, z / 700.0, 2, salt ^ 11)));
        double root = PLAIN - thick - 0.8 * Math.max(0, ridge.height) + 2 * fbm(x / 25.0, z / 25.0, 2, salt ^ 12);
        int bottom = Math.max(SPLIT, (int) Math.round(root + (SEA - 2 - root) * smooth(-120, 0, inside)));
        if (inside > 0) return floe(x, z, salt, ridge.salt, floor, bed);

        double plain = PLAIN + 2.5 * fbm(x / 1_200.0, z / 1_200.0, 2, salt ^ 13) + 1.3 * fbm((x + 0.6 * z) / 45, (z - 0.6 * x) / 45, 3, salt ^ 14)
                - 2 * smooth(-40, 0, inside);
        double t = Math.hypot(x - PWYLL[0], z - PWYLL[1]) / PWYLL[2];
        double h = plain + ridge.height * smooth(1, 1.5, t) + pwyll(t) + craters(x, z, salt);
        double density = blades(x, z, salt) * (1 - ridge.cut) * smooth(-60, -120, inside) * smooth(2, 3, t);
        h += blade(x, z, salt, density);
        Ice ice = rays(x, z, t, salt) ? Ice.SNOW : ridge.salt ? Ice.SALT : Ice.CLEAR;
        return new Column(Math.max(SEA + 2, (int) Math.round(h)), bottom, floor, density > 0.5 ? SPIKES : PLAINS, ice, bed);
    }

    // --- double ridges ---

    /**
     * A double ridge: through {@code x, z} with direction {@code cos, sin}, {@code half} blocks long each way, swinging sideways by
     * {@code amp} over {@code wave} blocks (as arcs with cusps if {@code arcs}).
     */
    record Line(double x, double z, double cos, double sin, double half, double amp, double wave, boolean arcs, double width, double height, long id) {}

    /** The ridges at one point; a later one cuts through the earlier ones. */
    static final class Ridge {
        double height, cut;
        boolean salt;

        void add(Line l, int x, int z) {
            double dx = x - l.x, dz = z - l.z, u = dx * l.cos + dz * l.sin, v = dz * l.cos - dx * l.sin;
            if (Math.abs(u) >= l.half || Math.abs(v) > l.amp + 2 * l.width) return;
            double p = Math.PI * u / l.wave, sin = Math.sin(p), slope = l.amp * Math.PI / l.wave * Math.cos(p);
            double d = Math.abs(v - l.amp * (l.arcs ? Math.abs(sin) : sin)) / Math.sqrt(1 + slope * slope), t = 2 * d / l.width;
            if (t > 1.5) return;
            double end = smooth(0, Math.min(300, l.half / 2), l.half - Math.abs(u)), rough = noise(u / 9, d / 5, l.id);
            // two walls with their crests halfway out, a trough between them
            double wall = smooth(1, 0.5, t) * smooth(0, 0.5, t) * l.height * (0.8 + 0.2 * noise(u / 60, 0.5, l.id ^ 5)) + 0.7 * rough;
            double over = smooth(1.15, 0.9, t) * end;
            height = height * (1 - over) + over * (wall - 2.5 * smooth(0.25, 0, t));
            cut = Math.max(cut, over);
            // salt wells up in the trough and stains the outer slopes; the crests stay bright
            if (t < 1.1) salt = false;
            salt |= end > 0.3 && (t < 0.3 || t > 0.75 + 0.15 * rough && t < 1.2 + 0.3 * rough);
        }
    }

    /** Small double ridges, per 700-block cell maybe one of 600..1,300 blocks. */
    private static void localRidges(int x, int z, long salt, Ridge out) {
        double cell = 700;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 21, i, k);
                if (unit(s) >= 0.6) continue;
                double px = (i + unit(s = mix(s))) * cell, pz = (k + unit(s = mix(s))) * cell, a = Math.PI * unit(s = mix(s));
                double half = 300 + 350 * unit(s = mix(s)), size = unit(s = mix(s));
                double u = (STATION_X - px) * Math.cos(a) + (STATION_Z - pz) * Math.sin(a), v = (STATION_Z - pz) * Math.cos(a) - (STATION_X - px) * Math.sin(a);
                if (Math.abs(v) < CLEAR + 40 && Math.abs(u) < half + CLEAR) continue;
                out.add(new Line(px, pz, Math.cos(a), Math.sin(a), half, 25, 900, false, 9 + 4 * size, 3 + 3 * size, s), x, z);
            }
        }
    }

    // --- chaos areas ---

    /** Blocks inside the ragged edge of the nearest chaos area (negative: outside): Conamara, and per 2,600-block cell maybe a smaller one. */
    static double chaos(int x, int z, long salt) {
        double ragged = 1 + 0.3 * fbm(x / 90.0, z / 90.0, 3, salt ^ 31);
        double in = CONAMARA[2] * ragged - Math.hypot(x - CONAMARA[0], z - CONAMARA[1]);
        double cell = 2_600;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        long s = hash(salt ^ 32, cx, cz);
        if (unit(s) >= 0.55) return in;
        double px = (cx + 0.25 + 0.5 * unit(s = mix(s))) * cell, pz = (cz + 0.25 + 0.5 * unit(s = mix(s))) * cell, r = 110 + 110 * unit(mix(s));
        if (Math.hypot(px - CONAMARA[0], pz - CONAMARA[1]) < 900 || Math.hypot(px - STATION_X, pz - STATION_Z) < 500 || Math.hypot(px - PWYLL[0], pz - PWYLL[1]) < 700) return in;
        return Math.max(in, r * ragged - Math.hypot(x - px, z - pz));
    }

    /**
     * Inside a chaos area: floes (cells around scattered points), each lifted and tilted its own way, 4..10 thick; between
     * them open water, a skin of ice that breaks, or refrozen salty rubble.
     */
    private static Column floe(int x, int z, long salt, boolean stained, int floor, Bed bed) {
        double cell = 38, near = Double.MAX_VALUE, nx = 0, nz = 0;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        long id = 0;
        double[] px = new double[25], pz = new double[25];
        for (int n = 0; n < 25; n++) {
            int i = cx - 2 + n / 5, k = cz - 2 + n % 5;
            long s = hash(salt ^ 41, i, k), s2 = mix(s);
            px[n] = (i + 0.1 + 0.8 * unit(s)) * cell;
            pz[n] = (k + 0.1 + 0.8 * unit(s2)) * cell;
            double d = Math.hypot(x - px[n], z - pz[n]);
            if (d >= near) continue;
            near = d;
            nx = px[n];
            nz = pz[n];
            id = mix(s2);
        }
        double edge = Double.MAX_VALUE; // distance to the border with the next floe
        for (int n = 0; n < 25; n++) {
            double ax = px[n] - nx, az = pz[n] - nz, a = Math.hypot(ax, az);
            if (a > 0) edge = Math.min(edge, ((px[n] + nx) / 2 - x) * ax / a + ((pz[n] + nz) / 2 - z) * az / a);
        }
        boolean rubble = unit(id) < 0.22;
        if (!rubble && edge > 1.8 + 1.2 * noise(x / 12.0, z / 12.0, salt ^ 42)) {
            double turn = 2 * Math.PI * unit(id = mix(id)), tilt = 0.15 * unit(id = mix(id)), lift = 91 + 3.5 * unit(id = mix(id));
            double top = lift + tilt * ((x - nx) * Math.cos(turn) + (z - nz) * Math.sin(turn));
            int h = (int) Math.round(Math.max(SEA + 2, Math.min(SEA + 8, top)));
            return new Column(h, Math.min(SEA - 2, h - 4 - (int) (6 * unit(mix(id)))), floor, CHAOS, stained ? Ice.SALT : Ice.CLEAR, bed);
        }
        double kind = noise(x / 55.0, z / 55.0, salt ^ 43);
        if (!rubble && kind > 0.2) return new Column(SEA, SEA, floor, CHAOS, Ice.CLEAR, bed);
        if (!rubble && kind > -0.05) return new Column(SEA, SEA - 1, floor, CHAOS, Ice.SKIN, bed);
        int h = SEA + 1 + (int) Math.round(clamp(0.5 + 0.9 * noise(x / 5.0, z / 5.0, salt ^ 44)) * 2);
        return new Column(h, SEA - 4, floor, CHAOS, fbm(x / 13.0, z / 13.0, 3, salt ^ 45) > -0.12 ? Ice.SALT : Ice.CLEAR, bed);
    }

    // --- craters ---

    /** Pwyll at {@code t} radii from its centre: shallow floor, rim, central peak. */
    static double pwyll(double t) {
        if (t > 3) return 0;
        return (t < 1 ? -4 + 9 * smooth(0.6, 1, t) : 5 * Math.exp(-sq((t - 1) / 0.4))) + 6 * Math.exp(-sq(t / 0.17));
    }

    /** Fresh white ice thrown out by Pwyll: a blanket round the crater and long broken rays. */
    static boolean rays(int x, int z, double t, long salt) {
        double d = t * PWYLL[2], grain = noise(x / 14.0, z / 14.0, salt ^ 51);
        if (d > 2_000) return false;
        if (t < 2.2 + 0.6 * grain) return true;
        double a = Math.atan2(z - PWYLL[1], x - PWYLL[0]) / (2 * Math.PI) * 18;
        int k = (int) Math.round(a);
        long s = hash(LINES_SALT ^ 1, Math.floorMod(k, 18), 0);
        double len = 500 + 1_500 * unit(s), off = (a - k - 0.5 * (unit(mix(s)) - 0.5)) * 2 * Math.PI / 18 * d;
        return d < len && Math.abs(off) < (3 + 0.012 * d) * (1 + grain) && grain > -0.5 + 0.8 * d / len;
    }

    /** The few other craters, per 1,500-block cell rarely one of radius 8..24. */
    private static double craters(int x, int z, long salt) {
        double cell = 1_500;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        long s = hash(salt ^ 61, cx, cz);
        if (unit(s) >= 0.25) return 0;
        double px = (cx + 0.1 + 0.8 * unit(s = mix(s))) * cell, pz = (cz + 0.1 + 0.8 * unit(s = mix(s))) * cell, r = 8 + 16 * unit(mix(s));
        if (Math.hypot(px - STATION_X, pz - STATION_Z) < CLEAR + 3 * r) return 0;
        double t = Math.hypot(x - px, z - pz) / r;
        return t > 3 ? 0 : t < 1 ? -4 + 6 * smooth(0.5, 1, t) : 2 * Math.exp(-sq((t - 1) / 0.4));
    }

    // --- ice blades ---

    /** How dense the fields of ice blades are here, 0..1: patches within 900 blocks of the equator. */
    static double blades(int x, int z, long salt) {
        double band = smooth(900, 700, Math.abs(z + 200 * noise(x / 600.0, 0.5, salt ^ 71)));
        band *= smooth(CLEAR, CLEAR + 60, Math.hypot(x - STATION_X, z - STATION_Z));
        return band <= 0 ? 0 : band * smooth(0, 0.2, fbm(x / 800.0, z / 800.0, 2, salt ^ 72));
    }

    /** Blades (penitentes) stand in rows along the sun's path, east to west: 5..15 high, up to 3 thick at the foot, sharp on top. */
    private static double blade(int x, int z, long salt, double density) {
        if (density <= 0) return 0;
        double row = (z + 6 * noise(x / 70.0, z / 70.0, salt ^ 73)) / 8;
        int k = (int) Math.round(row);
        double n = noise(x / 10.0, 0.5, hash(salt ^ 74, k, 0));
        double height = density * (5 + 10 * clamp(1.6 * n));
        if (n < -0.1 || height < 4) return 0;
        height *= smooth(-0.1, 0.1, n);
        double width = 1 + 0.13 * height;
        return height * clamp(1 - Math.abs(row - k) * 8 / width);
    }

    // --- sea floor ---

    static final int FIELD_CELL = 600;

    /** A vent field: centre, radius, the random state its chimneys go on from. */
    record VentField(double x, double z, double r, long s) {}

    /**
     * The kraken's lair under the middle of Conamara, the same in every world (docs/planeten/europa-kreaturen.md): a round level arena, first
     * water at LAIR_FLOOR, in a ring of {@link #LAIR_VENTS} great chimneys.
     */
    public static final int LAIR_X = 5_437, LAIR_Z = -625, LAIR_FLOOR = -20;
    static final double LAIR_R = 90, ARENA = 34;
    static final int LAIR_VENTS = 14;
    static final VentField LAIR = new VentField(LAIR_X, LAIR_Z, LAIR_R, hash(LINES_SALT, 84, 0));

    /** The vent field a column can belong to: the lair, or its cell's. */
    private static @Nullable VentField fieldAt(int x, int z, long salt) {
        return Math.hypot(x - LAIR_X, z - LAIR_Z) < LAIR_R ? LAIR : ventField(Math.floorDiv(x, FIELD_CELL), Math.floorDiv(z, FIELD_CELL), salt);
    }

    /** The vent field of a {@link #FIELD_CELL} cell, null for none (every other cell, and next to the lair). */
    static @Nullable VentField ventField(int cx, int cz, long salt) {
        long s = hash(salt ^ 84, cx, cz);
        if (unit(s) >= 0.5) return null;
        double px = (cx + 0.25 + 0.5 * unit(s = mix(s))) * FIELD_CELL, pz = (cz + 0.25 + 0.5 * unit(s = mix(s))) * FIELD_CELL;
        double r = 60 + 50 * unit(s = mix(s));
        return Math.hypot(px - LAIR_X, pz - LAIR_Z) < r + LAIR_R ? null : new VentField(px, pz, r, s);
    }

    /** On the floor of a vent field, clear of its chimneys. */
    public static boolean onVentField(int x, int z, long salt) {
        VentField f = fieldAt(x, z, salt);
        if (f == null || Math.hypot(x - f.x, z - f.z) > 0.8 * f.r) return false;
        double here = seaFloor(x, z, salt)[0];
        return Math.abs(seaFloor(x + 1, z, salt)[0] - here) < 1 && Math.abs(seaFloor(x, z + 1, salt)[0] - here) < 1;
    }

    /** Sea floor: height, how rocky (over 0.5: bare rock), 1 on the mouth of a vent. */
    static double[] seaFloor(int x, int z, long salt) {
        double h = FLOOR + 22 * fbm(x / 900.0, z / 900.0, 3, salt ^ 81) + 5 * fbm(x / 90.0, z / 90.0, 3, salt ^ 82), rock = 1.6 * fbm(x / 70.0, z / 70.0, 4, salt ^ 83), mouth = 0;
        VentField field = fieldAt(x, z, salt);
        if (field == LAIR) {
            double d = Math.hypot(x - LAIR_X, z - LAIR_Z), in = smooth(LAIR_R, 0.6 * LAIR_R, d);
            h = h * (1 - in) + in * (LAIR_FLOOR + 2.5 * smooth(ARENA, ARENA + 12, d) * fbm(x / 20.0, z / 20.0, 2, salt ^ 86));
            rock = Math.max(rock, 1.2 * in + 0.5 * noise(x / 9.0, z / 9.0, salt ^ 85));
            long s = LAIR.s;
            for (int n = 0; n < LAIR_VENTS; n++) {
                double a = 2 * Math.PI * (n + 0.5 * unit(s = mix(s))) / LAIR_VENTS, far = ARENA + 7 + 9 * unit(s = mix(s)), height = 16 + 20 * unit(s = mix(s)), foot = 2.6 + 0.1 * height;
                double off = Math.hypot(x - Math.round(LAIR_X + far * Math.cos(a)), z - Math.round(LAIR_Z + far * Math.sin(a)));
                if (off >= foot) continue;
                h = Math.max(h, LAIR_FLOOR + height * Math.sqrt(1 - off / foot));
                mouth = off == 0 ? 1 : 0;
                rock = 1;
            }
        } else if (field != null) { // a rocky mound with chimneys
            double px = field.x, pz = field.z, r = field.r;
            long s = field.s;
            double in = smooth(r, 0.3 * r, Math.hypot(x - px, z - pz)), tower = 0;
            h += 9 * in;
            rock = Math.max(rock, 1.2 * in + 0.5 * noise(x / 9.0, z / 9.0, salt ^ 85));
            for (int n = 4 + (int) (6 * unit(s = mix(s))); n > 0 && in > 0; n--) {
                double a = 2 * Math.PI * unit(s = mix(s)), far = 0.6 * r * Math.sqrt(unit(s = mix(s)));
                int vx = (int) Math.round(px + far * Math.cos(a)), vz = (int) Math.round(pz + far * Math.sin(a));
                double height = 7 + 19 * unit(s = mix(s)), foot = 2.2 + 0.09 * height, d = Math.hypot(x - vx, z - vz);
                if (d >= foot) continue;
                double t = height * Math.sqrt(1 - d / foot);
                if (t > tower) mouth = d == 0 ? 1 : 0;
                tower = Math.max(tower, t);
                rock = 1;
            }
            h += tower;
        }
        return new double[] {Math.max(-52, Math.min(SPLIT - 3, h)), rock, mouth};
    }

    private static double sq(double v) {
        return v * v;
    }
}
