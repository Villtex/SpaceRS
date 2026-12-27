package de.spacers.world;

import static de.spacers.world.JupiterArt.hash;

/**
 * Plan of what the tortoise Akupara carries on its back (docs/planeten/triton-kreaturen.md, Teil 13zz15), pure: a shell of horn plates, on it, under a dome of clear ice, a meadow with a
 * pond, a little field and a tree. x to its left, y up from the meadow's ground, z to its head. One gets in over the plates of its tail.
 */
public final class AkuparaLayout {
    public enum Kind { NONE, AIR, PLATE, SEAM, MOSSY, DIRT, GRASS, FARMLAND, WHEAT, WATER, CLAY, ICE, LOG, LEAVES, BLOSSOM, LANTERN, SHORT_GRASS, FLOWER, REED }

    public static final int SIDE = 6, FORE = 7, AFT = 11, DOWN = 4, UP = 6;
    /** Half width and half length of the shell; how far under the meadow's ground the ice lies it walks on. */
    private static final double WIDE = 5.7, LONG = 6.7;
    public static final double LEGS = 4.5;
    /** The dome: its share of the shell, its height; a wall a block thick. */
    private static final double DOME = 0.86, HIGH = 5.4;
    private static final int TREE_X = 2, TREE_Z = 2;

    private AkuparaLayout() {}

    private static double oval(double x, double z) {
        return Math.hypot(x / WIDE, z / LONG);
    }

    /** Whether a place is inside the dome, where there is air to breathe. */
    public static boolean shelters(double x, double y, double z) {
        return y > -0.6 && Math.hypot(oval(x, z), y / HIGH) < DOME;
    }

    public static Kind kind(int x, int y, int z) {
        double e = oval(x, z);
        if (y < 0 && z < -5 && Math.abs(x) <= (z < -8 ? 0 : 1)) { // the plates of its tail, each a step
            int step = -z - 6; // 0 .. 4
            if (y == -step && step >= 1 && step <= 4 || y == -step - 1 && step >= 0 && step < 4) return (x + z & 1) == 0 ? Kind.PLATE : Kind.SEAM;
        }
        if (y <= 0) {
            double edge = switch (y) {
                case 0 -> 1;
                case -1 -> 1.04;
                case -2 -> 0.95;
                case -3 -> 0.74;
                default -> -1;
            };
            if (e > edge) return Kind.NONE;
            if (y == 0 && door(x, z)) return Kind.PLATE;
            if (e < 0.76 && y > -2) return ground(x, y, z);
            return horn(x, y, z);
        }
        double d = Math.hypot(e, y / HIGH), out = Math.hypot(e, (y + 1) / HIGH);
        if (y == 1 && e > 0.88 && e <= 1 && (x * 3 + z * 5 & 3) == 0 && !door(x, z)) return horn(x, y, z); // knobs along the rim
        if (d > DOME + 0.02) return Kind.NONE;
        if (door(x, z) && y <= 2) return Kind.AIR;
        boolean wall = Math.hypot(oval(Math.abs(x) + 1, z), y / HIGH) > DOME + 0.02 || Math.hypot(oval(x, Math.abs(z) + 1), y / HIGH) > DOME + 0.02 || out > DOME + 0.02;
        return wall ? Kind.ICE : inside(x, y, z);
    }

    /** The way in, at its tail. */
    private static boolean door(int x, int z) {
        return x == 0 && z <= -4;
    }

    private static Kind horn(int x, int y, int z) {
        double u = x / 2.6 + (Math.floorDiv(z + 1, 3) & 1) * 0.5, seam = Math.abs(u - Math.rint(u)); // plates like a honeycomb
        return Math.floorMod(z + 1, 3) == 0 && (x + y & 1) == 0 || seam > 0.36 ? Kind.SEAM : hash(151, x, y, z, 0) < 0.22 ? Kind.MOSSY : Kind.PLATE;
    }

    private static boolean pond(int x, int z) {
        return Math.hypot(x + 2, z + 0.5) < 1.7;
    }

    private static Kind ground(int x, int y, int z) {
        if (y < 0) return pond(x, z) ? Kind.CLAY : Kind.DIRT;
        if (pond(x, z)) return Kind.WATER;
        return x >= 1 && x <= 2 && z >= -2 && z <= -1 ? Kind.FARMLAND : Kind.GRASS;
    }

    private static Kind inside(int x, int y, int z) {
        int dx = x - TREE_X, dz = z - TREE_Z;
        if (dx == 0 && dz == 0 && y <= 3) return y == 3 ? Kind.LEAVES : Kind.LOG;
        if (y == 3 && Math.abs(dx) + Math.abs(dz) <= 2 || y == 4 && Math.abs(dx) + Math.abs(dz) <= 1) return hash(152, x, y, z, 0) < 0.4 ? Kind.BLOSSOM : Kind.LEAVES;
        if (y == 2 && dx == -1 && dz == 0) return Kind.LANTERN;
        if (y != 1 || pond(x, z)) return Kind.AIR;
        if (ground(x, 0, z) == Kind.FARMLAND) return Kind.WHEAT;
        if (x == -2 && z == 2 || x == -3 && z == 1) return Kind.REED;
        double r = hash(153, x, y, z, 0);
        return door(x, z + 1) || x == 0 ? Kind.AIR : r < 0.34 ? Kind.SHORT_GRASS : r < 0.5 ? Kind.FLOWER : Kind.AIR;
    }
}
