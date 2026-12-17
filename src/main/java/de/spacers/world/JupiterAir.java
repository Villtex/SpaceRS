package de.spacers.world;

import org.joml.Vector3d;

/**
 * Jupiter's air (docs/planeten/jupiter.md, Teil 13u): no ground, only cloud layers down to a pressure floor, a
 * temperature that climbs with depth, and wind bands by latitude; the Great Red Spot (docs/planeten/jupiter-fleck.md,
 * Teil 13w) an oval whirl south of the equator. Pure maths, no Minecraft classes.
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
    /** In the spot ({@link #spot} below this) is the calm eye. */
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
     * still in the eye, and blends into the bands over a third of its size outside. All weak in the haze, none at the
     * space boundary (y 1000).
     */
    public static Vector3d wind(double x, double z, double y) {
        double height = y > HAZE ? 0.2 * Math.max(0, 1000 - y) / (1000 - HAZE) : 1;
        Vector3d band = new Vector3d(band(z) * (1 - 0.6 * Math.min(1, Math.abs(z) / POLE)), 0, 0);
        double r = spot(x, z), blend = Math.clamp((4 / 3.0 - r) * 3, 0.0, 1.0);
        if (blend <= 0) return band.mul(height);
        double u = (x - SPOT_X) / SPOT_A, v = (z - SPOT_Z) / SPOT_B;
        // along the oval: at its east end (+x) the wind blows north (-z); out: across the oval
        Vector3d along = new Vector3d(SPOT_A * v, 0, -SPOT_B * u), out = new Vector3d(u / SPOT_A, 0, v / SPOT_B);
        if (r > 0) along.normalize().add(out.normalize().mul(SPOT_OUT));
        double ring = SPOT_WIND * Math.clamp((r - EYE) / (0.6 - EYE), 0.0, 1.0);
        return band.lerp(along.mul(ring), blend).mul(height);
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
