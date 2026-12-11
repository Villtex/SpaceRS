package de.spacers.world;

import static de.spacers.world.MarsTerrain.clamp;
import static de.spacers.world.MarsTerrain.fbm;
import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Venus' terrain as a height field in blocks plus a surface kind for the biomes (docs/planeten/venus.md, "Gelände"):
 * basalt plains with wrinkle ridges and dark lava flows, very long channels of even width, tesserae plateaus in a
 * parquet of ridges and troughs, coronae and arachnoids, chains of pancake domes, shield volcanoes (lava in the summit
 * crater of the largest, Maat Mons), Ishtar Terra with Maxwell Montes under metal frost and Cleopatra, a few large
 * craters with dark wind-blown parabolas, small dune fields. No erosion: all shapes stay sharp. Pure math, testable.
 */
public final class VenusTerrain {
    /** Surface kinds, also the biome parameter (continentalness = code / 10). */
    public static final int PLAINS = 0, FLOWS = 1, TESSERAE = 2, CORONA = 3, DOMES = 4, VOLCANO = 5, LAVA = 6,
            HIGHLANDS = 7, FROST = 8, CRATER = 9, DUNES = 10, SULFUR = 11;
    public static final float MIN = -64, MAX = 320;
    /** Ishtar Terra: Lakshmi plateau (ellipse), Maxwell Montes east of it, Cleopatra on Maxwell's flank. */
    static final double ISHTAR_X = 0, ISHTAR_Z = -15_000, ISHTAR_RX = 4_500, ISHTAR_RZ = 2_800;
    static final double MAXWELL_X = 4_000, MAXWELL_Z = -15_000;
    /** Cleopatra crater: centre and radius; its inner basin (0.55 r) is level, the guardian's arena. */
    public static final int CLEO_X = 4_600, CLEO_Z = -13_900, CLEO_R = 70;
    /** Maat Mons, the largest volcano, with lava in its summit crater. */
    static final double MAAT_X = 20_000, MAAT_Z = 6_000, MAAT_R = 1_500, MAAT_TOP = 222;
    static final double FROST_LINE = 240, CALDERA_R = 55;
    private static final double VOLCANO_CELL = 15_000, CHANNEL_CELL = 12_000, CORONA_CELL = 3_000, DOME_CELL = 900;

    private VenusTerrain() {}

    public static double height(int x, int z, long salt) {
        return sample(x, z, salt, false);
    }

    public static int region(int x, int z, long salt) {
        return (int) sample(x, z, salt, true);
    }

    /** Height and surface kind of one shape at a point; kind −1 leaves the surface to the shapes below. */
    static final class Spot {
        double h;
        int kind = -1;

        void claim(int k) {
            if (kind < 0) kind = k;
        }
    }

    private static double sample(int x, int z, long salt, boolean wantRegion) {
        Spot s = new Spot();
        double plains = 66 + 5 * fbm(x / 2_500.0, z / 2_500.0, 3, salt ^ 1) + 1.5 * fbm(x / 300.0, z / 300.0, 2, salt ^ 2);
        // wrinkle ridges: contour lines of a broad noise, so they run in roughly parallel swarms; only in some areas
        double f = 7 * fbm(x / 1_800.0, z / 1_800.0, 2, salt ^ 3), frac = Math.abs(f - Math.rint(f));
        double swarm = smooth(-0.05, 0.15, fbm(x / 5_000.0, z / 5_000.0, 2, salt ^ 4));
        double h = plains + swarm * 3 * sq(Math.max(0, 1 - frac * 12));

        double ishtar = ishtar(x, z, salt, s);
        h += ishtar;
        double volcano = volcanoes(x, z, salt, s);
        h += volcano;
        double tess = smooth(0.3, 0.4, fbm(x / 7_000.0, z / 7_000.0, 2, salt ^ 5)) * (1 - smooth(0, 40, ishtar)) * (1 - smooth(0, 10, volcano));
        if (tess > 0) h += tess * tesserae(x, z, salt);
        h += coronae(x, z, salt, s);
        h += domes(x, z, salt, s);
        h += craters(x, z, salt, s);
        h += dunes(x, z, salt, s);
        h -= channels(x, z, salt, s);

        if (!wantRegion) return Math.max(MIN + 10, Math.min(MAX - 10, h));
        if (h > FROST_LINE + 6 * fbm(x / 80.0, z / 80.0, 2, salt ^ 6)) return FROST;
        if (s.kind >= 0) return s.kind;
        if (tess > 0.5) return TESSERAE;
        if (ishtar > 40) return HIGHLANDS;
        return fbm(x / 1_400.0, z / 1_400.0, 3, salt ^ 7) > 0.4 ? FLOWS : PLAINS;
    }

    /** Tesserae relief on top of the plains: a plateau 25..65 higher, cut by ridges and troughs in two directions. */
    static double tesserae(int x, int z, long salt) {
        double plateau = 45 + 20 * fbm(x / 1_500.0, z / 1_500.0, 2, salt ^ 11);
        double a = 0.5, b = 2.1; // the two strike directions, wavering a little
        double w1 = 30 * fbm(x / 400.0, z / 400.0, 2, salt ^ 12), w2 = 30 * fbm(x / 400.0, z / 400.0, 2, salt ^ 13);
        double u1 = x * Math.cos(a) + z * Math.sin(a) + w1, u2 = x * Math.cos(b) + z * Math.sin(b) + w2;
        double ridges = Math.pow(Math.abs(Math.cos(Math.PI * u1 / 34)), 3), troughs = Math.pow(Math.abs(Math.sin(Math.PI * u2 / 56)), 8);
        return plateau + 9 * ridges - 10 * troughs;
    }

    /** Ishtar Terra: Lakshmi plateau at y ≈ 150 in a ring of fold mountains, Maxwell Montes up to y ≈ 310, Cleopatra. */
    static double ishtar(int x, int z, long salt, Spot s) {
        double ex = (x - ISHTAR_X) / ISHTAR_RX, ez = (z - ISHTAR_Z) / ISHTAR_RZ, e = Math.hypot(ex, ez);
        double mx = (x - MAXWELL_X) / 900, mz = (z - MAXWELL_Z) / 2_000;
        if (e > 1.6 && mx * mx + mz * mz > 14) return 0;
        double h = ishtarBase(x, z, salt, e);
        double cd = Math.hypot(x - CLEO_X, z - CLEO_Z) / CLEO_R;
        if (cd < 2) {
            // Cleopatra: a double ring, the inner basin deeper and level (the guardian's arena, Teil 13q); the channel
            // out of it is in channels()
            if (cd < 0.55) h += (ishtarBase(CLEO_X, CLEO_Z, salt, -1) - h) * smooth(0.55, 0.45, cd);
            h += 18 * Craters.profile(cd) / Craters.DEPTH * 0.5 + (cd < 0.55 ? -10 * smooth(0.55, 0.45, cd) : 0);
            if (cd < 0.55) h += 4 * Math.exp(-sq((cd - 0.5) / 0.05));
            if (cd < 1.1) s.claim(CRATER);
        }
        return h;
    }

    /** Lakshmi plateau, fold belts and Maxwell Montes at a point; e is the ellipse distance, or -1 to work it out. */
    private static double ishtarBase(int x, int z, long salt, double e) {
        if (e < 0) e = Math.hypot((x - ISHTAR_X) / ISHTAR_RX, (z - ISHTAR_Z) / ISHTAR_RZ);
        double mx = (x - MAXWELL_X) / 900, mz = (z - MAXWELL_Z) / 2_000;
        double wob = 0.08 * fbm(x / 900.0, z / 900.0, 2, salt ^ 21), r = e + wob;
        double plateau = (84 + 4 * fbm(x / 200.0, z / 200.0, 2, salt ^ 22)) * smooth(1.25, 1.0, r);
        // fold belts: ridges parallel to the rim (contours of the ellipse distance)
        double belt = Math.exp(-sq((r - 1.05) / 0.12));
        double folds = belt * (35 + 25 * fbm(x / 600.0, z / 600.0, 2, salt ^ 23) + 10 * Math.abs(Math.sin(r * 90)));
        // Maxwell Montes: an elongated massif east of the plateau, ridges running north-south
        double maxwell = 160 * Math.exp(-(mx * mx + mz * mz)) * (0.9 + 0.1 * Math.abs(Math.sin((x - MAXWELL_X) / 40.0)));
        return plateau + Math.max(folds, maxwell);
    }

    /**
     * Shield volcanoes, one per 15,000-block cell (none near Ishtar or Maat Mons) plus Maat Mons itself: broad, flat
     * flanks, a summit crater with a sulphur rim, long dark lava tongues running out into the plain.
     */
    static double volcanoes(int x, int z, long salt, Spot s) {
        double h = 0;
        for (Vent v : vents(x, z, salt)) h += volcano(x, z, v, s);
        return h;
    }

    /**
     * A volcano: centre, radius of its base, height above the plain, radius and depth of its summit crater, width of
     * the sulphur rim, steepness, seed; {@code lava} keeps a lava lake in its crater (Maat Mons).
     */
    public record Vent(double x, double z, double r, double top, double crater, double depth, double sulfur, double steep, long seed, boolean lava) {}

    /** Small cones in the plains: per 2,500-block cell maybe one, 50..90 radius, 18..35 high (reach 2.4 r: in the cell). */
    static final double CONE_CELL = 2_500;

    /**
     * The volcanoes whose shapes reach the point: Maat Mons, one shield volcano per 15,000-block cell (none near Ishtar
     * or Maat Mons) and the small cones. Also where {@code VenusVolcanoes} lets them erupt.
     */
    public static java.util.List<Vent> vents(int x, int z, long salt) {
        java.util.List<Vent> out = new java.util.ArrayList<>();
        out.add(new Vent(MAAT_X, MAAT_Z, MAAT_R, MAAT_TOP - 70, CALDERA_R, 18, 30, 1.6, salt ^ 31, true));
        int cx = (int) Math.floor(x / VOLCANO_CELL), cz = (int) Math.floor(z / VOLCANO_CELL);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long g = hash(salt ^ 32, i, k);
                double px = (i + 0.25 + 0.5 * unit(g = mix(g))) * VOLCANO_CELL, pz = (k + 0.25 + 0.5 * unit(g = mix(g))) * VOLCANO_CELL;
                if (Math.hypot(px - MAAT_X, pz - MAAT_Z) < 9_000 || Math.hypot(px - ISHTAR_X, pz - ISHTAR_Z) < 9_000) continue;
                double r = 1_000 + 400 * unit(g = mix(g)), top = 70 + 60 * unit(g = mix(g));
                out.add(new Vent(px, pz, r, top, CALDERA_R, 18, 30, 1.6, g, false));
            }
        }
        cx = (int) Math.floor(x / CONE_CELL);
        cz = (int) Math.floor(z / CONE_CELL);
        long g = hash(salt ^ 33, cx, cz);
        if (unit(g) < 0.3) {
            double px = (cx + 0.1 + 0.8 * unit(g = mix(g))) * CONE_CELL, pz = (cz + 0.1 + 0.8 * unit(g = mix(g))) * CONE_CELL;
            // tested at the cone's centre, not at the point asked about: else a cone on the line would be cut in half
            if (Math.hypot(px - ISHTAR_X, (pz - ISHTAR_Z) * ISHTAR_RX / ISHTAR_RZ) <= 1.7 * ISHTAR_RX) return out;
            double r = 50 + 40 * unit(g = mix(g)), top = 18 + 17 * unit(g = mix(g));
            out.add(new Vent(px, pz, r, top, 7 + 3 * unit(mix(g)), 0.4 * top, 6, 1.1, g, false));
        }
        return out;
    }

    static double volcano(int x, int z, Vent v, Spot s) {
        double dx = x - v.x, dz = z - v.z, d = Math.hypot(dx, dz), r = v.r;
        if (d > 2.4 * r) return 0;
        long g = v.seed;
        // lava tongues: an angular noise, its angle bent with distance and its edge frayed, so they wind and end in lobes
        double a = Math.atan2(dz, dx) + 0.35 * fbm(d / 500.0, 7, 2, g ^ 1);
        double tongue = fbm(3 * Math.cos(a) + 40, 3 * Math.sin(a) + 40, 3, g) + 0.18 * fbm(x / 110.0, z / 110.0, 2, g ^ 2) - 0.1;
        if (d > r) {
            // lava tongues run out up to 2.4 r, lobed at their ends
            if (tongue > 0.15 + 0.35 * (d - r) / (1.4 * r)) {
                s.claim(FLOWS);
                return 1.5;
            }
            return 0;
        }
        double t = d / r, cone = v.top * Math.pow(1 - t, v.steep) * smooth(1, 0.9, t) + 2 * Math.max(0, tongue);
        double rim = v.crater * (1 + 0.15 * Math.sin(3 * a + g % 7)), lip = Math.min(3, 0.15 * v.top) * Math.exp(-sq((d - rim) / 4));
        if (d < rim) {
            s.claim(v.lava && d < 0.75 * rim ? LAVA : VOLCANO);
            return Math.min(cone, v.top - v.depth) + lip;
        }
        if (d < rim + v.sulfur) s.claim(SULFUR);
        else if (tongue > 0.25) s.claim(FLOWS);
        else s.claim(VOLCANO);
        return cone + lip;
    }

    /**
     * Acid geyser fields: per 1,200-block cell maybe one field of 4..8 vents within 35 blocks of its middle. Positions
     * from the world seed (not the terrain salt), so the world-gen feature finds them without the density functions.
     * Fills {@code out} with x, z pairs inside [x0, x1] × [z0, z1].
     */
    public static void geysers(int x0, int z0, int x1, int z1, long seed, java.util.List<int[]> out) {
        double cell = 1_200;
        for (int i = (int) Math.floor((x0 - 40) / cell); i <= (int) Math.floor((x1 + 40) / cell); i++) {
            for (int k = (int) Math.floor((z0 - 40) / cell); k <= (int) Math.floor((z1 + 40) / cell); k++) {
                long g = hash(seed ^ 0x6E7, i, k);
                if (unit(g) >= 0.35) continue;
                double fx = (i + 0.1 + 0.8 * unit(g = mix(g))) * cell, fz = (k + 0.1 + 0.8 * unit(g = mix(g))) * cell;
                int n = 4 + (int) (5 * unit(g = mix(g)));
                for (int j = 0; j < n; j++) {
                    long q = hash(g, j, 1);
                    double a = unit(q) * 2 * Math.PI, d = 35 * Math.sqrt(unit(mix(q)));
                    int gx = (int) Math.floor(fx + d * Math.cos(a)), gz = (int) Math.floor(fz + d * Math.sin(a));
                    if (gx >= x0 && gx <= x1 && gz >= z0 && gz <= z1) out.add(new int[] {gx, gz});
                }
            }
        }
    }

    /**
     * Coronae (one per 3,000-block cell, often none; ring 150..600 radius, raised rim with concentric fractures, the
     * middle sunken or domed) and smaller arachnoids (a low ring with radial grabens like a spider's web).
     */
    static double coronae(int x, int z, long salt, Spot s) {
        int cx = (int) Math.floor(x / CORONA_CELL), cz = (int) Math.floor(z / CORONA_CELL);
        long g = hash(salt ^ 41, cx, cz);
        if (unit(g) >= 0.2) return 0;
        boolean spider = unit(g = mix(g)) < 0.4;
        double r = spider ? 70 + 80 * unit(g = mix(g)) : 150 + 450 * unit(g = mix(g)); // reach 1.6 r / 0.92 (wobble): inside the cell
        double px = (cx + 0.5) * CORONA_CELL + (CORONA_CELL / 2 - 1.8 * r) * (2 * unit(g = mix(g)) - 1);
        double pz = (cz + 0.5) * CORONA_CELL + (CORONA_CELL / 2 - 1.8 * r) * (2 * unit(g = mix(g)) - 1);
        double dx = x - px, dz = z - pz, d = Math.hypot(dx, dz), a = Math.atan2(dz, dx);
        double e = d / r * (1 + 0.08 * Math.sin(2 * a + 6 * unit(g = mix(g))));
        if (e > 1.6) return 0;
        double fade = smooth(1.6, 1.3, e);
        if (spider) {
            double h = 6 * Math.exp(-sq((e - 1) / 0.12)), rays = 18;
            double k = Math.rint(a / (2 * Math.PI) * rays), ak = k * 2 * Math.PI / rays;
            if (e > 0.3 && Math.abs(d * Math.sin(a - ak)) < 1.5) h -= 4 * fade * smooth(0.3, 0.45, e);
            if (e < 1.2) s.claim(CORONA);
            return h * fade;
        }
        double mid = (unit(g = mix(g)) < 0.5 ? -8 : 10) * smooth(0.8, 0.3, e);
        double wall = 18 * Math.exp(-sq((e - 1) / 0.13));
        // concentric fractures across the rim, broken up so they are not perfect circles
        double crack = Math.abs(d / 11 - Math.rint(d / 11)) < 0.12 && e > 0.75 && e < 1.3
                && fbm(x / 90.0, z / 90.0, 2, g) > -0.2 ? 4 : 0;
        if (e < 1.3) s.claim(CORONA);
        return (mid + wall - crack) * fade;
    }

    /** Pancake domes: chains of 1..4 flat domes 60..150 wide, 10..15 high, steep edges, radial cracks in the top. */
    static double domes(int x, int z, long salt, Spot s) {
        int cx = (int) Math.floor(x / DOME_CELL), cz = (int) Math.floor(z / DOME_CELL);
        double h = 0;
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long g = hash(salt ^ 51, i, k);
                if (unit(g) >= 0.12) continue;
                double px = (i + unit(g = mix(g))) * DOME_CELL, pz = (k + unit(g = mix(g))) * DOME_CELL;
                double dir = unit(g = mix(g)) * 2 * Math.PI;
                int n = 1 + (int) (4 * unit(g = mix(g)));
                for (int j = 0; j < n; j++) {
                    long q = hash(g, j, 52);
                    double r = 30 + 45 * unit(q), top = 10 + 5 * unit(q = mix(q)), step = 2.3 * 75 * j;
                    double qx = px + Math.cos(dir) * step, qz = pz + Math.sin(dir) * step;
                    double d = Math.hypot(x - qx, z - qz);
                    if (d > r + 4) continue;
                    double a = Math.atan2(z - qz, x - qx), cracks = 0;
                    for (int c = 0; c < 9; c++) {
                        double ac = (c + 0.5 * unit(hash(q, c, 53))) * 2 * Math.PI / 9;
                        if (d < 0.85 * r && d > 6 && Math.abs(d * Math.sin(a - ac)) < 1 && Math.cos(a - ac) > 0) cracks = 2;
                    }
                    double dome = top * smooth(r + 3, r - 4, d) + 1.5 * smooth(r, 0, d) - cracks;
                    if (dome > h) h = dome;
                    s.claim(DOMES);
                }
            }
        }
        return h;
    }

    /**
     * Craters: few and none small (≥ 40 wide): per 2,500-block cell maybe one, r 20..150, a lobed ejecta blanket, a flat
     * floor flooded by lava; some with a dark dust parabola that the wind carried west (−x).
     */
    static double craters(int x, int z, long salt, Spot s) {
        double cell = 2_500;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        long g = hash(salt ^ 61, cx, cz);
        if (unit(g) >= 0.3) return 0;
        double r = 20 + 130 * sq(unit(g = mix(g)));
        double px = (cx + 0.5) * cell + (cell / 2 - 7 * r) * (2 * unit(g = mix(g)) - 1);
        double pz = (cz + 0.5) * cell + (cell / 2 - 5.5 * r) * (2 * unit(g = mix(g)) - 1);
        double dx = x - px, dz = z - pz, a = Math.atan2(dz, dx);
        double lobe = 1 + 0.25 * fbm(4 * Math.cos(a) + 9, 4 * Math.sin(a) + 9, 2, g);
        double t = Math.hypot(dx, dz) / r, te = t < 1 ? t : 1 + (t - 1) / lobe;
        double depth = Math.min(0.3 * r, 8 + 0.06 * r);
        double h = depth / Craters.DEPTH * Craters.profile(te);
        h = Math.max(h, -0.6 * depth); // flat lava-filled floor
        if (te < 1.8) s.claim(CRATER);
        // parabola opening west: x ≤ px, |z − pz| up to √(−dx · 4r)
        if (unit(g = mix(g)) < 0.5 && dx < -r && dx > -7 * r && dz * dz < -dx * 4 * r && dz * dz > (-dx - 2 * r) * 2 * r) s.claim(CRATER);
        return h;
    }

    /** Small dune fields of Venus dust: per 8,000-block cell maybe one, radius ≈ 300, ridges 3 high. */
    static double dunes(int x, int z, long salt, Spot s) {
        double cell = 8_000;
        int cx = (int) Math.floor(x / cell), cz = (int) Math.floor(z / cell);
        long g = hash(salt ^ 71, cx, cz);
        if (unit(g) >= 0.35) return 0;
        double px = (cx + 0.2 + 0.6 * unit(g = mix(g))) * cell, pz = (cz + 0.2 + 0.6 * unit(g = mix(g))) * cell;
        double d = Math.hypot(x - px, z - pz) * (1 + 0.3 * fbm(x / 150.0, z / 150.0, 2, g));
        if (d > 320) return 0;
        s.claim(DUNES);
        double u = x * 0.8 + z * 0.6 + 12 * fbm(x / 60.0, z / 60.0, 2, g ^ 1);
        return 3 * smooth(320, 220, d) * sq(Math.sin(Math.PI * u / 28));
    }

    /**
     * Channels: per 12,000-block cell at most one very long, narrow, meandering channel of even width (8..20) and depth
     * 3..6, 3,000..10,000 long (reach < one cell, so the 3×3 cells cover it); sulphur crust at its source and sometimes
     * lava. Cleopatra's channel runs east out of the crater.
     */
    static double channels(int x, int z, long salt, Spot s) {
        double cut = channel(x, z, CLEO_X + 0.9 * CLEO_R, CLEO_Z, 0.15, 1_200, 10, 6, 991, false, s);
        int cx = (int) Math.floor(x / CHANNEL_CELL), cz = (int) Math.floor(z / CHANNEL_CELL);
        for (int i = cx - 1; i <= cx + 1; i++) {
            for (int k = cz - 1; k <= cz + 1; k++) {
                long g = hash(salt ^ 81, i, k);
                if (unit(g) >= 0.6) continue;
                double px = (i + unit(g = mix(g))) * CHANNEL_CELL, pz = (k + unit(g = mix(g))) * CHANNEL_CELL;
                double dir = unit(g = mix(g)) * 2 * Math.PI, len = 3_000 + 7_000 * unit(g = mix(g));
                double width = 8 + 12 * unit(g = mix(g)), depth = 3 + 3 * unit(g = mix(g));
                cut = Math.max(cut, channel(x, z, px, pz, dir, len, width, depth, g, unit(mix(g)) < 0.3, s));
            }
        }
        return cut;
    }

    /** One channel from (px, pz) in direction {@code dir}: centre line v = 260 sin(2π u / 3,100) + 45 sin(2π u / 520). */
    static double channel(int x, int z, double px, double pz, double dir, double len, double width, double depth, long g, boolean lava, Spot s) {
        double ux = Math.cos(dir), uz = Math.sin(dir), dx = x - px, dz = z - pz;
        double u = dx * ux + dz * uz, v = -dx * uz + dz * ux;
        if (u < -width || u > len + width) return 0;
        double p1 = 6.3 * unit(g), p2 = 6.3 * unit(mix(g)), w1 = 2 * Math.PI / 3_100, w2 = 2 * Math.PI / 520;
        double c = 260 * Math.sin(w1 * u + p1) + 45 * Math.sin(w2 * u + p2) - 260 * Math.sin(p1) - 45 * Math.sin(p2);
        double slope = 260 * w1 * Math.cos(w1 * u + p1) + 45 * w2 * Math.cos(w2 * u + p2);
        double off = Math.abs(v - c) / Math.sqrt(1 + slope * slope), half = width / 2; // distance across the bend, so the width stays even
        if (off > half + 2) return 0;
        double ends = smooth(-width, 0, u) * smooth(len + width, len, u);
        if (u < 40 && off < half + 1) s.claim(lava && u < 15 && off < half - 1 ? LAVA : SULFUR);
        else if (off < half) s.claim(FLOWS);
        return depth * ends * smooth(half + 1.5, half - 0.5, off);
    }

    private static double sq(double v) {
        return v * v;
    }
}
