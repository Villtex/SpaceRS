package de.spacers.world;

/**
 * The magma chamber under the big volcano's first caldera (docs/planeten/mars-kreaturen.md, "Boss"): a dome with a
 * lava ring around a basalt platform, basalt pillars as islands in the ring, a shell of chamber rock, and a vent with a
 * spiral ramp up to the caldera floor. Pure math: coordinates relative to the altar block (dx, dz) and the chamber
 * floor f (the altar stands at y = f, the floor blocks are at f - 1).
 */
public final class MagmaChamber {
    public enum Kind { NONE, AIR, SHELL, FLOOR, LAVA, PILLAR, RAMP, ALTAR }

    /** Chamber floor this far below the caldera floor. */
    public static final int DEPTH = 100;
    public static final double DOME_R = 20.5, DOME_H = 25, SHELL = 2.5;
    /** Basalt platform out to PLATFORM, lava ring out to RING (one deep), then the rim. */
    public static final double PLATFORM = 6, RING = 13;
    /** Pillars in the ring: radius of their circle, their own radius; every other one a block higher. */
    public static final double PILLAR_CIRCLE = 9.5, PILLAR_R = 1.5;
    public static final int PILLARS = 8;
    /** The vent: centre this far from the altar along +x, radius; the ramp is a ring from RAMP_IN out to the wall. */
    public static final double VENT_OFF = 17, VENT_R = 4.2, RAMP_IN = 1.6, PITCH = 8;

    private MagmaChamber() {}

    /** Top of pillar i (the y a player stands on): f + 1 or f + 2, so they can be climbed with the Mars jump (1.6). */
    public static int pillarTop(int i) {
        return 1 + i % 2;
    }

    /**
     * What goes at (dx, y, dz) for floor f; top is the first air above the ground in this column (the vent opens up to
     * there). NONE leaves the terrain as it is.
     */
    public static Kind kind(int dx, int y, int dz, int f, int top) {
        int h = y - f;
        double d = Math.hypot(dx, dz);
        double vx = dx - VENT_OFF, vr = Math.hypot(vx, dz);
        if (vr < VENT_R && h >= 0 && y < top) return ramp(vx, dz, vr, h) ? Kind.RAMP : inDome(d, h) ? inside(dx, dz, d, h) : Kind.AIR;
        if (inDome(d, h)) return inside(dx, dz, d, h);
        if (h >= -2 && h < 0 && d < DOME_R) {
            if (pillar(dx, dz) >= 0) return Kind.PILLAR;
            return d >= PLATFORM && d < RING && h == -1 ? Kind.LAVA : Kind.FLOOR; // one deep: the colossus steps out
        }
        double sh = Math.max(0, h) / (DOME_H + SHELL);
        if (h >= -2 - SHELL && d * d / ((DOME_R + SHELL) * (DOME_R + SHELL)) + sh * sh < 1) return Kind.SHELL;
        return Kind.NONE;
    }

    static boolean inDome(double d, int h) {
        return h >= 0 && (d * d) / (DOME_R * DOME_R) + (h * h) / (DOME_H * DOME_H) < 1;
    }

    private static Kind inside(int dx, int dz, double d, int h) {
        if (dx == 0 && dz == 0 && h == 0) return Kind.ALTAR;
        int p = pillar(dx, dz);
        if (p >= 0 && h < pillarTop(p)) return Kind.PILLAR;
        return Kind.AIR;
    }

    /** Index of the pillar this column belongs to, or -1. */
    static int pillar(int dx, int dz) {
        for (int i = 0; i < PILLARS; i++) {
            double a = 2 * Math.PI * (i + 0.5) / PILLARS;
            if (Math.hypot(dx - PILLAR_CIRCLE * Math.cos(a), dz - PILLAR_CIRCLE * Math.sin(a)) < PILLAR_R) return i;
        }
        return -1;
    }

    /** Spiral ramp: one block thick, PITCH blocks per turn, meeting the floor on the far side of the vent (+x). */
    static boolean ramp(double vx, int dz, double vr, int h) {
        if (vr < RAMP_IN) return false;
        double turn = Math.atan2(dz, vx) / (2 * Math.PI);
        if (turn < 0) turn += 1;
        // the ramp's top is at PITCH * (turns so far); a block at h tops out at h + 1, so look for whole turns n with
        // PITCH * (n + turn) in [h + 1, h + 2)
        double rise = (h + 1) / PITCH - turn;
        return Math.ceil(rise) - rise < 1 / PITCH;
    }

    /** True inside the chamber's air (dome or the vent below the dome's top): where the boss fight counts. */
    public static boolean inArena(double dx, double h, double dz) {
        return h >= -1 && h < DOME_H && Math.hypot(dx, dz) < DOME_R + 1;
    }
}
