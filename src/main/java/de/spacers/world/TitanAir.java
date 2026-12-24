package de.spacers.world;

import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * Titan's air (docs/planeten/titan.md): layers of haze by height, and methane rain that follows from place and time alone, so server
 * and clients agree without a packet. Pure maths, no Minecraft classes.
 */
public final class TitanAir {
    /** Faces of the dense orange haze, y; over it a thin blue-violet veil up to space, below it clear air down to the ground. */
    static final double HAZE_BOTTOM = 160, HAZE_TOP = 600;
    /** Sight on the ground, in the ground's rain and inside the haze, blocks. */
    private static final double SIGHT = 180, RAIN_SIGHT = 80, HAZE_SIGHT = 40;

    /** Rain: one storm at most in each square of CELL blocks every CYCLE ticks, LENGTH ticks long, reaching RADIUS blocks from its middle. */
    static final double CELL = 4_000, RADIUS = 1_600;
    static final long CYCLE = 12_000, LENGTH = 4_800;
    /** Share of the cycles with a storm at the equator and round the poles. */
    static final double RARE = 0.1, OFTEN = 0.6;
    private static final long SALT = 0x7261696EL;

    private TitanAir() {}

    /** How much haze lies between y and the sky: 1 on the ground and in the orange haze (no sun, stars or Saturn), 0 from 100 blocks over it. */
    public static double cover(double y) {
        return 1 - smooth(HAZE_TOP, HAZE_TOP + 100, y);
    }

    /** How far one sees at y in rain of strength {@code rain}, blocks; far in the thin veil. */
    public static double sight(double y, double rain) {
        if (y > HAZE_TOP) return HAZE_SIGHT + 600 * smooth(HAZE_TOP, HAZE_TOP + 180, y);
        double ground = SIGHT + (RAIN_SIGHT - SIGHT) * rain;
        return ground + (HAZE_SIGHT - ground) * smooth(HAZE_BOTTOM - 40, HAZE_BOTTOM + 15, y);
    }

    /** How hard it rains at x/z, 0 to 1. */
    public static double rain(double x, double z, double time) {
        int cx = (int) Math.floor(x / CELL), cz = (int) Math.floor(z / CELL);
        double hard = 0;
        for (int i = cx - 1; i <= cx + 1; i++) for (int k = cz - 1; k <= cz + 1; k++) hard = Math.max(hard, storm(i, k, x, z, time));
        return hard;
    }

    /** The storm whose middle lies in cell i/k, at x/z. */
    private static double storm(int i, int k, double x, double z, double time) {
        long s = hash(SALT, i, k);
        double t = time + unit(s) * CYCLE, in = t - Math.floor(t / CYCLE) * CYCLE;
        if (in >= LENGTH) return 0;
        long storm = hash(s, (long) Math.floor(t / CYCLE), 1);
        double cx = (i + unit(mix(storm ^ 1))) * CELL, cz = (k + unit(mix(storm ^ 2))) * CELL;
        if (unit(storm) >= RARE + (OFTEN - RARE) * smooth(3_500, 6_500, Math.abs(cz))) return 0;
        return smooth(0, 600, in) * smooth(LENGTH, LENGTH - 600, in) * smooth(RADIUS, RADIUS - 500, Math.hypot(x - cx, z - cz));
    }
}
