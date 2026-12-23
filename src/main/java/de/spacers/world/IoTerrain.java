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

import org.jspecify.annotations.Nullable;

/**
 * Io column by column (docs/planeten/io.md, "Gelände"): layered sulphur plains that break off in scarps, without a single
 * impact crater; paterae (collapsed volcanic craters) with lava lakes under drifting plates of crust, black lava tongues
 * running out of them, coloured rings of fallout round the vents that erupt, and lone mountains, each a tilted block of
 * crust with one sheer side. Loki, Pele and Boösaule are at their real places. North is -z, west -x. Pure math, testable.
 */
public final class IoTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10). */
    public static final int PLAINS = 0, FROST = 1, PATERA = 2, MOUNTAIN = 3;
    static final double PLAIN = 70;
    /** Loki Patera (13° N 309° W): x, z, radius of the crater, radius of the island its lava lake runs round. */
    public static final int LOKI_X = 3_542, LOKI_Z = -903, LOKI_R = 220, LOKI_ISLAND = 105;
    /** The volcano observatory on Loki's east rim ({@link IoObservatory}): the plain within CLEAR blocks is level, whatever the world. */
    static final int WARD_X = 3_806, WARD_Z = -920, CLEAR = 34;
    /** Pele (19° S 255° W): x, z, radius of the crater, outer radius of its red ring. */
    static final int PELE_X = 7_292, PELE_Z = 1_319, PELE_R = 48, PELE_RING = 1_300;
    /** Boösaule Montes (10° S 270° W): three blocks, the first the highest mountain of Io. */
    static final Mountain[] BOOSAULE = {new Mountain(6_250, 694, 210, 150, 150, 0.5, 0x496F1L), new Mountain(5_905, 480, 150, 95, 78, -0.7, 0x496F2L),
            new Mountain(6_190, 1_120, 130, 90, 62, 2.6, 0x496F3L)};
    /** Radius of the open lava an eruption comes from, in the middle of its patera. */
    private static final double THROAT = 5;
    /** Eruptions: cycle length, share of cycles with one (every ≈ 17 min per vent), end of the warning and of the eruption, in ticks. */
    static final long CYCLE = 12_000, WARN = 300, END = 2_700;
    static final double CHANCE = 0.6;
    private static final double PATERA_CELL = 900, MOUNTAIN_CELL = 1_500;
    /** Poleward of about 55° the plains are red-brown and frost does not last. */
    private static final double POLE = 3_800;

    private IoTerrain() {}

    /** What the ground is made of: three colours of sulphur, frost, the yellow crust round hot spots,
     * layers of lava and sulphur in a scarp or crater wall, the bare rock of a mountain, black lava, glowing cracks in it, open lava. */
    public enum Ground { YELLOW, ORANGE, RED, FROST, CRUST, CLIFF, ROCK, BASALT, HOT, LAVA }

    /** One column: solid (or lava) {@code y < height}. */
    public record Column(int height, int region, Ground ground) {}

    /**
     * A patera: centre, radius, level of its lava, how much of its floor is molten (0 cold .. 1 a lake), {@code ring} the outer radius of
     * the fallout round it if it erupts (else 0), which is red or white.
     */
    public record Patera(int x, int z, int r, int level, double heat, int ring, boolean red, long seed) {
        public boolean erupts() {
            return ring > 0;
        }

        /** Ticks since the eruption of this cycle began, -1 while the vent is quiet. */
        long erupting(long time) {
            long t = time + (long) (unit(seed) * CYCLE), in = Math.floorMod(t, CYCLE);
            return in < END && unit(hash(seed, Math.floorDiv(t, CYCLE), 5)) < CHANCE ? in : -1;
        }

        /** Ticks until the vent erupts next, 0 while it does. */
        long next(long time) {
            return IoTerrain.next(seed, time, CYCLE, END, CHANCE);
        }
    }

    /** Ticks from {@code time} to the next eruption of a vent (also for {@link VenusVolcanoes}, which times its own the same way), 0 during one. */
    static long next(long seed, long time, long length, long end, double chance) {
        long t = time + (long) (unit(seed) * length), cycle = Math.floorDiv(t, length), in = Math.floorMod(t, length);
        if (in >= end) cycle++;
        while (unit(hash(seed, cycle, 5)) >= chance) cycle++;
        return Math.max(0, cycle * length - t);
    }

    /** A mountain: centre, half length, half width, height over the plain, direction of its long side (radians), seed. */
    record Mountain(double x, double z, double a, double b, double top, double dir, long seed) {}

    public static Column at(int x, int z, long salt) {
        double rough = smooth(CLEAR, CLEAR + 25, Math.hypot(x - WARD_X, z - WARD_Z));
        double broad = broad(x, z, salt), h = broad + 1.3 * rough * fbm(x / 70.0, z / 70.0, 3, salt ^ 2);
        // layers of old lava and frost, eaten back from their edges: two steps up, each ending in a ragged scarp
        double step = fbm(x / 800.0, z / 800.0, 3, salt ^ 3) + 0.05 * fbm(x / 35.0, z / 35.0, 2, salt ^ 4);
        double low = rough * smooth(0.1, 0.125, step), high = rough * smooth(0.3, 0.325, step);
        h += 8 * low + 7 * high;
        boolean bare = low > 0.05 && low < 0.9 || high > 0.05 && high < 0.9;
        int region = PLAINS;
        boolean rock = false;

        Mountain m = mountainAt(x, z, salt);
        double rise = m == null ? 0 : rise(m, x, z);
        if (rise > 0) {
            h += rise;
            if (rise > 6) region = MOUNTAIN;
            rock = Math.hypot(rise(m, x + 1, z) - rise, rise(m, x, z + 1) - rise) > 1.15; // too steep for sulphur to lie
        }

        Ground ground = rock ? Ground.ROCK : bare && region != MOUNTAIN ? Ground.CLIFF : soil(x, z, step, rise, salt);
        List<Patera> paterae = paterae(x, z, salt);
        for (Patera p : paterae) {
            double d = Math.hypot(x - p.x, z - p.z);
            if (d < p.ring && ground != Ground.ROCK && ground != Ground.CLIFF) ground = fallout(p, x, z, d, ground);
            Ground flow = d < p.r * 9 ? flow(p, x, z) : null;
            if (flow != null) {
                h += region == MOUNTAIN ? 0 : 2;
                ground = flow;
            }
        }
        for (Patera p : paterae) {
            double in = inside(p, x, z);
            if (in < -3) continue;
            if (in < 0) { // the lip, crusted by the vapours
                if (noise(x / 5.0, z / 5.0, p.seed) > -0.2) ground = Ground.CRUST;
                continue;
            }
            Column floor = floor(p, x, z, in);
            double wall = smooth(0, 6, in);
            if (wall >= 1) return floor;
            return new Column((int) Math.round(h + (floor.height - h) * wall), PATERA, Ground.CLIFF);
        }
        if (ground == Ground.FROST && region == PLAINS) region = FROST;
        return new Column((int) Math.round(Math.min(310, h)), region, ground);
    }

    /** The plains without their steps and small bumps; the lava levels hang on it. */
    private static double broad(double x, double z, long salt) {
        return PLAIN + 6 * fbm(x / 2_200.0, z / 2_200.0, 2, salt ^ 1);
    }

    /** Colours of the plains: yellow with orange fields, white frost in the lows, red-brown towards the poles. */
    private static Ground soil(int x, int z, double step, double rise, long salt) {
        double grain = 0.25 * fbm(x / 22.0, z / 22.0, 2, salt ^ 5), c = fbm(x / 600.0, z / 600.0, 3, salt ^ 6) + grain;
        double pole = smooth(POLE - 500, POLE + 900, Math.abs(z) + 700 * fbm(x / 1_300.0, z / 1_300.0, 2, salt ^ 8)) + 0.8 * grain;
        if (pole > 0.35) return pole + 0.5 * c > 0.75 ? Ground.RED : Ground.ORANGE;
        // frost gathers in the lows and on the mountains
        double frost = fbm(x / 450.0, z / 450.0, 3, salt ^ 7) + grain + (step < 0.1 ? 0.05 : -0.15) + Math.min(0.25, rise / 200);
        if (frost > 0.22) return Ground.FROST;
        return c > 0.2 ? Ground.ORANGE : Ground.YELLOW;
    }

    // --- mountains ---

    /** The mountain a column can belong to: one of Boösaule's, or per 1,500-block cell mostly one (it stays inside its cell). */
    static @Nullable Mountain mountainAt(int x, int z, long salt) {
        Mountain best = null;
        double top = 0;
        for (Mountain m : BOOSAULE) {
            if (Math.hypot(x - m.x, z - m.z) > 1.5 * m.a) continue;
            double rise = rise(m, x, z);
            if (rise > top) {
                top = rise;
                best = m;
            }
        }
        if (best != null) return best;
        int cx = (int) Math.floor(x / MOUNTAIN_CELL), cz = (int) Math.floor(z / MOUNTAIN_CELL);
        long s = hash(salt ^ 21, cx, cz);
        if (unit(s) >= 0.7) return null;
        double a = 90 + 110 * unit(s = mix(s)), b = a * (0.5 + 0.25 * unit(s = mix(s))), room = 1.5 * a / MOUNTAIN_CELL;
        double px = (cx + room + (1 - 2 * room) * unit(s = mix(s))) * MOUNTAIN_CELL, pz = (cz + room + (1 - 2 * room) * unit(s = mix(s))) * MOUNTAIN_CELL;
        double size = unit(s = mix(s));
        if (nearLandmark(px, pz, 1.5 * a)) return null;
        return new Mountain(px, pz, a, b, 28 + 72 * size * size, 2 * Math.PI * unit(s = mix(s)), mix(s));
    }

    /**
     * How far a mountain rises over the plain here: a slab of crust with an angular outline, thrust up along one long side. It climbs from
     * the low side as a ridged slope and breaks off sheer behind the crest; rubble lies at the foot of the cliff.
     */
    static double rise(Mountain m, double x, double z) {
        double dx = x - m.x, dz = z - m.z;
        if (Math.hypot(dx, dz) > 1.5 * m.a) return 0;
        double u = (dx * Math.cos(m.dir) + dz * Math.sin(m.dir)) / m.a, v = (dz * Math.cos(m.dir) - dx * Math.sin(m.dir)) / m.b;
        u += 0.16 * fbm(x / 55, z / 55, 3, m.seed);
        v += 0.2 * fbm(x / 55, z / 55, 3, m.seed ^ 1);
        double q = Math.max(Math.max(Math.abs(u), Math.abs(v)), (Math.abs(u) + Math.abs(v)) / 1.45);
        double foot = v > 0 ? 0.1 * m.top * Math.exp(-sq((q - 1.05) / 0.12)) * (1 + noise(x / 7, z / 7, m.seed ^ 2)) : 0;
        if (q >= 1) return q > 1.4 ? 0 : foot;
        double up = clamp((v + 1) / 2), tilt = 0.1 + 0.9 * up * Math.sqrt(up); // 0.1 at the low edge, 1 at the crest
        double edge = smooth(1, 1 - (v > 0 ? 0.16 : 0.45), q), ends = smooth(1, 0.45, Math.abs(u));
        double ridges = 1 - 0.4 * Math.abs(fbm(x / 45, z / 45, 3, m.seed ^ 3)) - 0.05 * Math.abs(Math.sin(14 * v + 3 * noise(x / 40, z / 40, m.seed ^ 4)));
        return Math.max(foot, m.top * tilt * edge * (0.45 + 0.55 * ends) * ridges);
    }

    private static boolean nearLandmark(double x, double z, double reach) {
        return Math.hypot(x - LOKI_X, z - LOKI_Z) < LOKI_R + 250 + reach || Math.hypot(x - PELE_X, z - PELE_Z) < PELE_R + 250 + reach
                || Math.hypot(x - BOOSAULE[0].x, z - BOOSAULE[0].z) < 650 + reach;
    }

    // --- paterae ---

    /** The paterae whose crater, lava tongues or fallout can reach a column; also the vents of {@link IoVolcanoes}. */
    public static List<Patera> paterae(int x, int z, long salt) {
        List<Patera> out = new ArrayList<>(6);
        if (Math.hypot(x - LOKI_X, z - LOKI_Z) < 9 * LOKI_R) out.add(new Patera(LOKI_X, LOKI_Z, LOKI_R, level(LOKI_X, LOKI_Z, 22, salt), 0.6, 0, false, 0x4C6F6B69L));
        if (Math.hypot(x - PELE_X, z - PELE_Z) < 1.3 * PELE_RING) out.add(new Patera(PELE_X, PELE_Z, PELE_R, level(PELE_X, PELE_Z, 20, salt), 1, PELE_RING, true, 0x50656C65L));
        int cx = (int) Math.floor(x / PATERA_CELL), cz = (int) Math.floor(z / PATERA_CELL);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt ^ 31, i, k);
                if (unit(s) >= 0.75) continue;
                double size = unit(s = mix(s));
                int r = (int) (20 + 55 * size * size);
                int px = (int) ((i + 0.15 + 0.7 * unit(s = mix(s))) * PATERA_CELL), pz = (int) ((k + 0.15 + 0.7 * unit(s = mix(s))) * PATERA_CELL);
                if (nearLandmark(px, pz, r)) continue;
                double depth = 10 + 14 * unit(s = mix(s)), heat = unit(s = mix(s));
                // none within Pele's ring, their fallout would hide it
                boolean erupts = heat > 0.45 && unit(s = mix(s)) < 0.5 && Math.hypot(px - PELE_X, pz - PELE_Z) > PELE_RING + 500;
                out.add(new Patera(px, pz, r, level(px, pz, depth, salt), heat, erupts ? (int) Math.min(620, r * (6 + 5 * unit(s = mix(s)))) : 0, unit(s = mix(s)) < 0.5, mix(s)));
            }
        }
        return out;
    }

    private static int level(int x, int z, double depth, long salt) {
        return (int) Math.round(broad(x, z, salt) - depth);
    }

    /** Blocks inside the rim (negative: outside). The outline is scalloped: a main collapse and two smaller ones that ate into its edge. */
    static double inside(Patera p, double x, double z) {
        double dx = x - p.x, dz = z - p.z, d = Math.hypot(dx, dz);
        if (d > 1.4 * p.r + 10) return -100;
        double in = 0.85 * p.r - d;
        long s = p.seed;
        for (int n = 0; n < 2; n++) {
            double a = 2 * Math.PI * unit(s = mix(s)), r = p.r * (0.4 + 0.2 * unit(s = mix(s)));
            in = Math.max(in, r - Math.hypot(dx - 0.65 * p.r * Math.cos(a), dz - 0.65 * p.r * Math.sin(a)));
        }
        return in + Math.min(7, 0.12 * p.r) * fbm(x / 24, z / 24, 2, p.seed ^ 1);
    }

    /** The floor of a patera: a lava lake that cools over to plates of crust with glowing seams, then to a black field; colder ones have sulphur on it. */
    private static Column floor(Patera p, int x, int z, double in) {
        double heat = p.heat - 0.15 + 0.35 * fbm(x / 45.0, z / 45.0, 2, p.seed ^ 2);
        if (p.r == LOKI_R) {
            // the lake lies like a horseshoe round an island that hangs on the north wall; its crust founders in a wave that
            // wanders round, so one arm is open lava and the other black
            double dx = x - LOKI_X, dz = z - LOKI_Z, ragged = 9 * fbm(x / 28.0, z / 28.0, 3, p.seed ^ 3);
            double shore = Math.max(LOKI_ISLAND - Math.hypot(dx, dz), Math.min(38 - Math.abs(dx), 1 - dz)) + ragged;
            if (shore > 0) {
                int h = p.level + 1 + (int) Math.round(7 * smooth(0, 16, shore) + 1.5 * fbm(x / 14.0, z / 14.0, 2, p.seed ^ 4));
                double cover = 1.6 * fbm(x / 30.0, z / 30.0, 3, p.seed ^ 5);
                return new Column(h, PATERA, shore < 5 ? Ground.BASALT : cover > 0.15 ? Ground.CRUST : cover > -0.35 ? Ground.ORANGE : Ground.BASALT);
            }
            double round = Math.atan2(dx, dz) / Math.PI; // -1 .. 1 from the north by west, south and east back north
            heat = 0.55 + 0.5 * round + 0.2 * fbm(x / 45.0, z / 45.0, 2, p.seed ^ 2);
        }
        if (p.erupts() && Math.hypot(x - p.x, z - p.z) < THROAT + noise(x / 3.0, z / 3.0, p.seed ^ 9)) return new Column(p.level, PATERA, Ground.LAVA);
        double seam = seam(x, z, 13, p.seed ^ 6);
        boolean shore = in < 9; // the crust keeps breaking against the walls
        if (heat > 0.62) return new Column(p.level, PATERA, Ground.LAVA);
        if (heat > 0.25) return new Column(p.level, PATERA, seam < 0.9 || shore && in > 6.5 ? Ground.LAVA : seam < 1.7 ? Ground.HOT : Ground.BASALT);
        int h = p.level + 1 + (int) Math.round(clamp(0.5 + fbm(x / 20.0, z / 20.0, 2, p.seed ^ 7)) * 2);
        if (heat > 0) return new Column(h, PATERA, seam < 0.55 ? Ground.HOT : Ground.BASALT);
        return new Column(h, PATERA, noise(x / 11.0, z / 11.0, p.seed ^ 8) > 0 ? Ground.CRUST : heat < -0.2 ? Ground.ORANGE : Ground.BASALT);
    }

    /** Blocks to the nearest seam between plates about {@code cell} wide (cells round scattered points). */
    static double seam(int x, int z, double cell, long salt) {
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        double first = Double.MAX_VALUE, second = Double.MAX_VALUE;
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long s = hash(salt, i, k);
                double d = Math.hypot(x - (i + unit(s)) * cell, z - (k + unit(mix(s))) * cell);
                if (d < first) {
                    second = first;
                    first = d;
                } else if (d < second) second = d;
            }
        }
        return (second - first) / 2;
    }

    /** Up to three black tongues of lava that ran out over the plain from the rim, winding and lobed; hot seams near the source of young ones. */
    private static @Nullable Ground flow(Patera p, int x, int z) {
        long s = mix(p.seed ^ 41);
        double dx = x - p.x, dz = z - p.z;
        for (int n = (int) (3.5 * unit(s)); n > 0; n--) {
            double a = 2 * Math.PI * unit(s = mix(s)), len = p.r * (3 + 5 * unit(s = mix(s))), half = 5 + 0.14 * p.r + 6 * unit(s = mix(s)), bend = 2 * Math.PI * unit(s = mix(s));
            double u = dx * Math.cos(a) + dz * Math.sin(a), v = dz * Math.cos(a) - dx * Math.sin(a);
            if (u < 0 || u > len) continue;
            double way = u / len, wide = half * (0.7 + 0.9 * way) * Math.sqrt(1 - way * way) * (1 + 0.55 * fbm(x / 26.0, z / 26.0, 2, s));
            double off = Math.abs(v - 0.09 * len * (Math.sin(bend + 5 * way) - Math.sin(bend)));
            if (off < wide) return p.heat > 0.45 && way < 0.6 && off < wide - 3 && seam(x, z, 10, s) < 0.5 * (1 - way) ? Ground.HOT : Ground.BASALT;
        }
        return null;
    }

    /** What an erupting vent rains on the plain: dark and orange close by, then a red or white ring with streaks pointing away from the vent. */
    private static Ground fallout(Patera p, int x, int z, double d, Ground under) {
        double t = d / p.ring, dx = (x - p.x) / d, dz = (z - p.z) / d;
        double streak = 0.16 * fbm(dx * 7, dz * 7, 2, p.seed ^ 51) + 0.1 * fbm(x / 18.0, z / 18.0, 2, p.seed ^ 52);
        double r = t + streak;
        if (r > 0.5 && r < 0.88) return p.red ? Ground.RED : Ground.FROST;
        if (r < 0.12) return Ground.CRUST;
        return r < 0.5 && fbm(x / 60.0, z / 60.0, 3, p.seed ^ 53) > -0.12 ? Ground.ORANGE : under;
    }

    private static double sq(double v) {
        return v * v;
    }
}
