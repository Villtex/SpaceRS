package de.spacers.mob;

import java.util.SplittableRandom;

/**
 * The rings of pressure the god of the sea sends through his hall (docs/planeten/neptun-boss.md, phase 2): upright discs of light that run away from him along the hall and fill
 * it from wall to wall but for one round gap, each somewhere else, near enough to the last to swim there in time. Worked out from the tick they began at and a seed, the same
 * on both sides. Pure maths, no Minecraft classes. Places are blocks from the middle line of the hall and up from his feet.
 */
public final class SeaRings {
    /** Rings to a blow, ticks from one to the next, blocks a tick, how far they run. */
    public static final int COUNT = 3, NEXT = 44;
    public static final double SPEED = 0.42, FAR = 72;
    /** Middle and radius of the disc, radius of the gap, and how far its middle strays sideways and up. */
    public static final double MIDDLE_Y = 14, RADIUS = 24, GAP = 4.5, ASIDE = 5.5, UP = 8.5;
    /** From one gap to the next it goes so far round, radians. */
    private static final double TURN = Math.toRadians(58);

    private SeaRings() {}

    /** Ticks until the last ring of a blow is gone. */
    public static int lasts() {
        return (COUNT - 1) * NEXT + (int) (FAR / SPEED);
    }

    /** How far ring {@code i} has come {@code age} ticks after the blow; below 0 it has not set out yet, and past {@link #FAR} it is gone. */
    public static double at(int i, double age) {
        return (age - i * NEXT) * SPEED;
    }

    /** The middle of the gap in ring {@code i}: aside, up. */
    public static double[] gap(int seed, int i) {
        SplittableRandom random = new SplittableRandom(seed);
        double a = 2 * Math.PI * random.nextDouble() + i * TURN * (random.nextBoolean() ? -1 : 1);
        return new double[] {ASIDE * Math.cos(a), MIDDLE_Y + UP * Math.sin(a)};
    }

    /** Whether ring {@code i} strikes whoever is there as it passes, their middle {@code x} aside and {@code y} up. */
    public static boolean strikes(int seed, int i, double x, double y) {
        double[] gap = gap(seed, i);
        return Math.hypot(x, y - MIDDLE_Y) < RADIUS && Math.hypot(x - gap[0], y - gap[1]) > GAP;
    }
}
