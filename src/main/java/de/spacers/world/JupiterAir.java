package de.spacers.world;

import org.joml.Vector3d;

/**
 * Jupiter's air (docs/planeten/jupiter.md, Teil 13u): no ground, only cloud layers down to a pressure floor, a
 * temperature that climbs with depth, and wind bands by latitude; the Great Red Spot (docs/planeten/jupiter-fleck.md,
 * Teil 13w) an oval whirl south of the equator; the polar regions (docs/planeten/jupiter-zyklone.md, Teil 13x) without
 * bands, with a ring of cyclones and one on each pole. Pure maths, no Minecraft classes.
 */
public final class JupiterAir {
    /** Lower faces of the layers, y: haze above {@link #HAZE}, then ammonia, brown and water clouds, the pressure floor below {@link #FLOOR}. */
    public static final double HAZE = 700, AMMONIA = 500, BROWN = 250, FLOOR = 80;
    /** z blocks from the middle of one wind band to the next (about 7° of latitude); the equator band blows east. */
    static final double BAND = 3000;
    /** z from the equator to a pole (a quarter of the 150,000-block circumference). */
    static final double POLE = 37_500;
    /** Gas scoop (Teil 13v): hydrogen per scoop, mB per block flown through air as thick as Earth's at sea level. */
    static final double SCOOP = 5;
    /** Slower than this, blocks per tick, a gas scoop catches nothing: hovering is not flying through. */
    public static final double SCOOP_SPEED = 0.1;

    /** Great Red Spot: centre (22° south) and half axes, blocks. */
    public static final double SPOT_X = 0, SPOT_Z = 9200, SPOT_A = 2700, SPOT_B = 1800;
    /** Polar region: bands fade out over {@link #POLAR_FADE} blocks up to |z| = POLAR (65°), then a weak east wind. */
    static final double POLAR = 27_000, POLAR_FADE = 2000, POLAR_WIND = 0.15;
    /**
     * Polar cyclones at 83° (|z| 34,600): eight in the north, five in the south, evenly along x (a ring round the pole on
     * the sphere), offset so none straddles the world border; radius in blocks. A further one sits on each pole.
     */
    static final double CYCLONE_Z = 34_600, NORTH_OFFSET = 9375, NORTH_RADIUS = 750, SOUTH_OFFSET = 0, SOUTH_RADIUS = 1100;
    static final int NORTH_CYCLONES = 8, SOUTH_CYCLONES = 5;
    /** Cyclones: ring wind as a share of the equator's, the pull inward as a share of it, the updraft in the eye (10 m/s² at {@code ShipPhysics.JUPITER_WIND} 3). */
    static final double CYCLONE_WIND = 1, CYCLONE_IN = 1 / 3.0, CYCLONE_LIFT = 10 / 3.0;
    /** Circumference: x wraps every this many blocks. */
    static final double AROUND = 4 * POLE;
    /** In a whirl ({@link #spot}, {@link #cyclone} below this) is the calm eye. */
    public static final double EYE = 0.25;
    /** Ring wind as a share of the equator's full strength, and the outward push as a share of it. */
    static final double SPOT_WIND = 1.5, SPOT_OUT = 1 / 3.0;
    /** How much higher the red cloud tops reach in the middle of the spot, blocks. */
    static final double SPOT_LIFT = 50;

    public enum Layer { HAZE, AMMONIA, BROWN, WATER, FLOOR }

    private JupiterAir() {}

    public static Layer layer(double y) {
        return y >= HAZE ? Layer.HAZE : y >= AMMONIA ? Layer.AMMONIA : y >= BROWN ? Layer.BROWN : y >= FLOOR ? Layer.WATER : Layer.FLOOR;
    }

    /**
     * How far into the cloud tops y is at x/z: 0 above y 730 (clear sky, stars), 1 from y 690 down (the sky is hidden);
     * over the Great Red Spot up to {@link #SPOT_LIFT} higher.
     */
    public static double clouds(double x, double z, double y) {
        return Math.clamp((730 + lift(x, z) - y) / 40, 0.0, 1.0);
    }

    /** How much higher the cloud tops are at x/z: {@link #SPOT_LIFT} in the middle of the spot, nothing outside it. */
    public static double lift(double x, double z) {
        double r = spot(x, z);
        return SPOT_LIFT * Math.max(0, 1 - r * r);
    }

    /** Distance from the middle of the Great Red Spot in half axes: 0 in the middle, 1 on its edge. */
    public static double spot(double x, double z) {
        return Math.hypot((x - SPOT_X) / SPOT_A, (z - SPOT_Z) / SPOT_B);
    }

    /** °C at height y: −110 in the haze, 0 at the top of the water clouds, 150 at the pressure floor and below. */
    public static double temperature(double y) {
        if (y >= HAZE) return -110;
        if (y >= BROWN) return -110 + 110 * (HAZE - y) / (HAZE - BROWN);
        return Math.min(150, 150 * (BROWN - y) / (BROWN - FLOOR));
    }

    /** Whether {@code z} lies in a light zone (true) or a dark belt; the equator is a zone. */
    public static boolean zone(double z) {
        return band(z) >= 0;
    }

    /**
     * Wind at x/z, y (x = east, z = south), as a share of the equator's full strength, before gusts. Bands blow along x:
     * east and west in turn, calm where two meet, strongest at the equator (0.4 at the poles). The Great Red Spot turns
     * counter-clockwise seen from above (an anticyclone in the south), strongest on its outer ring and pushing outward,
     * still in the eye, and blends into the bands over a third of its size outside. Past 65° the bands give way to a weak
     * east wind and the polar cyclones, which pull inward and blow up in their eyes (y). All weak in the haze, none at the
     * space boundary (y 1000).
     */
    public static Vector3d wind(double x, double z, double y) {
        double height = y > HAZE ? 0.2 * Math.max(0, 1000 - y) / (1000 - HAZE) : 1, polar = polar(z);
        Vector3d w = new Vector3d(band(z) * (1 - 0.6 * Math.min(1, Math.abs(z) / POLE)) * (1 - polar) + POLAR_WIND * polar, 0, 0);
        whirl(w, x - SPOT_X, z - SPOT_Z, SPOT_A, SPOT_B, 1, SPOT_WIND, SPOT_OUT, 0);
        if (Math.abs(z) > POLAR) { // cyclones: counter-clockwise from above in the north, clockwise in the south
            boolean north = z < 0;
            double radius = north ? NORTH_RADIUS : SOUTH_RADIUS, turn = north ? 1 : -1, pole = north ? -POLE : POLE;
            whirl(w, ringX(x, north), z - (north ? -CYCLONE_Z : CYCLONE_Z), radius, radius, turn, CYCLONE_WIND, -CYCLONE_IN, CYCLONE_LIFT);
            // the one on the pole: on the map a strip, the wind blowing east round the pole (past it, mirrored)
            whirl(w, 0, z - pole, radius, radius, turn, CYCLONE_WIND, -CYCLONE_IN, CYCLONE_LIFT);
        }
        return w.mul(height);
    }

    /**
     * Blends a whirl into wind {@code w}: an oval (half axes a, b) at offset dx/dz from its middle, turning counter-clockwise
     * seen from above ({@code turn} 1, at its east end the wind blows north) or clockwise (−1); {@code strength} on the
     * ring (from 0.6 of the size out), rising from the calm eye; {@code out} pushes across the ring (below 0 pulls in);
     * {@code lift} blows up in the eye, fading out to the ring. Outside, it blends into {@code w} over a third of its size.
     */
    private static void whirl(Vector3d w, double dx, double dz, double a, double b, double turn, double strength, double out, double lift) {
        double u = dx / a, v = dz / b, r = Math.hypot(u, v), blend = Math.clamp((4 / 3.0 - r) * 3, 0.0, 1.0);
        if (blend <= 0) return;
        Vector3d whirl = new Vector3d(a * v * turn, 0, -b * u * turn);
        if (r > 0) whirl.normalize().add(new Vector3d(u / a, 0, v / b).normalize().mul(out));
        whirl.mul(strength * Math.clamp((r - EYE) / (0.6 - EYE), 0.0, 1.0));
        whirl.y = lift * Math.clamp((0.6 - r) / (0.6 - EYE), 0.0, 1.0);
        w.lerp(whirl, blend);
    }

    /** 0 up to 63°, 1 from 65° (|z| {@link #POLAR}) on: how far into a polar region z is. */
    public static double polar(double z) {
        return Math.clamp((Math.abs(z) - POLAR + POLAR_FADE) / POLAR_FADE, 0.0, 1.0);
    }

    /** x from the nearest cyclone of the ring (north or south), within ± half their spacing. */
    private static double ringX(double x, boolean north) {
        double spacing = AROUND / (north ? NORTH_CYCLONES : SOUTH_CYCLONES), u = x - (north ? NORTH_OFFSET : SOUTH_OFFSET);
        return u - spacing * Math.rint(u / spacing);
    }

    /** Middle {x, z} of the nearest ring cyclone (not the pole's), blocks; null outside the polar regions. */
    public static double[] ringEye(double x, double z) {
        if (Math.abs(z) <= POLAR) return null;
        boolean north = z < 0;
        return new double[] { x - ringX(x, north), north ? -CYCLONE_Z : CYCLONE_Z };
    }

    /** Distance from the middle of the nearest polar cyclone (ring or pole) in radii, as {@link #spot}; far away outside the polar regions. */
    public static double cyclone(double x, double z) {
        if (Math.abs(z) <= POLAR) return Double.MAX_VALUE;
        boolean north = z < 0;
        double radius = north ? NORTH_RADIUS : SOUTH_RADIUS;
        return Math.min(Math.hypot(ringX(x, north), Math.abs(z) - CYCLONE_Z), Math.abs(POLE - Math.abs(z))) / radius;
    }

    /** Hydrogen one gas scoop takes in a tick, mB, at air {@code thickness} (body air density × thickness) and {@code speed} blocks per tick. */
    public static double scooped(double thickness, double speed) {
        return speed < SCOOP_SPEED ? 0 : SCOOP * thickness * speed;
    }

    /** 1 in the middle of an eastward band, −1 in a westward one, 0 where they meet. */
    public static double band(double z) {
        return Math.cos(Math.PI * z / BAND);
    }
}
