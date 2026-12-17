package de.spacers.world;

/**
 * Jupiter's air (docs/planeten/jupiter.md, Teil 13u): no ground, only cloud layers down to a pressure floor, a
 * temperature that climbs with depth, and wind bands by latitude. Pure maths, no Minecraft classes.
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

    public enum Layer { HAZE, AMMONIA, BROWN, WATER, FLOOR }

    private JupiterAir() {}

    public static Layer layer(double y) {
        return y >= HAZE ? Layer.HAZE : y >= AMMONIA ? Layer.AMMONIA : y >= BROWN ? Layer.BROWN : y >= FLOOR ? Layer.WATER : Layer.FLOOR;
    }

    /** How far into the cloud tops y is: 0 above y 730 (clear sky, stars), 1 from y 690 down (the sky is hidden). */
    public static double clouds(double y) {
        return Math.clamp((730 - y) / 40, 0.0, 1.0);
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
     * Wind along x at {@code z}, y, as a share of full strength (positive = east), before gusts: east and west in turn
     * from band to band, calm where two meet, strongest at the equator (0.4 at the poles), weak in the haze and none at
     * the space boundary (y 1000).
     */
    public static double wind(double z, double y) {
        double lat = 1 - 0.6 * Math.min(1, Math.abs(z) / POLE);
        double height = y > HAZE ? 0.2 * Math.max(0, 1000 - y) / (1000 - HAZE) : 1;
        return band(z) * lat * height;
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
