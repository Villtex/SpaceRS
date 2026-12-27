package de.spacers.world;

import static de.spacers.world.JupiterArt.hash;

import java.util.ArrayList;
import java.util.List;

/**
 * Plan of the ship the six came to Triton with (docs/planeten/triton-winterlager.md, Teil 13zz14), pure: a round grey hull with a red band and a glass nose, stub wings, a fin, skids.
 * u to the bow, y up, w to starboard, all from the middle of the hull. The engines that lift it sit in two rows under its belly.
 */
public final class CampShipLayout {
    public enum Kind {
        NONE, AIR, HULL, BAND, WHITE, DARK, GLASS, FLOOR, SKID, HELM, NAV, SEAT, BED_FOOT, BED_HEAD, BARREL, CHEST, POT, LIGHT, TANK, WHEEL, DOOR_LOWER, DOOR_UPPER, ENGINE_DOWN, ENGINE_AFT, ENGINE_FORE, ENGINE_PORT, ENGINE_STARBOARD
    }

    public static final int FORE = 13, AFT = -14, DOWN = 5, UP = 9, SIDE = 9;
    /** Height of the floor inside; one stands a block over it. */
    static final int FLOOR = -2;
    /** Lift engines: rows at ±1, so many, two apart, from LIFT_U on; between them a third row. */
    private static final int LIFT = 9, LIFT_U = -10;
    public static final double LIFT_AT = LIFT_U + LIFT - 1, PUSH_AT = -1;
    /** Places between the engines and in the tail that may be filled to balance it ({@link GhostShipLayout#trim}). */
    public static final List<int[]> BALLAST = new ArrayList<>();

    static {
        for (int u = -11; u <= 10; u++) for (int w = -2; w <= 2; w++) if (kind(u, -4, w) == Kind.NONE && kind(u, -3, w) != Kind.NONE) BALLAST.add(new int[] {u, -4, w});
        for (int w = -1; w <= 1; w++) for (int y = -1; y <= 1; y++) BALLAST.add(new int[] {-11, y, w});
    }

    private CampShipLayout() {}

    /** Radius of the hull at u. */
    private static double round(double u) {
        return u > 13 ? -1 : u > 5 ? 3.45 * Math.sqrt(Math.max(0, 1 - Math.pow((u - 5) / 8.1, 2))) + (u < 12.5 ? 0.3 : 0) : u >= -8 ? 3.45 : u >= -12 ? 3.45 - 0.17 * (-8 - u) : -1;
    }

    public static Kind kind(int u, int y, int w) {
        Kind k = outside(u, y, w);
        if (k != Kind.NONE) return k;
        double r = round(u), d = Math.hypot(y, w);
        if (d > r) return Kind.NONE;
        boolean in = d <= r - 1.1 && u > -12 && round(u + 1) - 0.4 >= d && y > FLOOR;
        if (in) return inside(u, y, w);
        if (y == FLOOR && d <= r - 1) return Kind.FLOOR;
        if (u == 1 && w == 3 && (y == -1 || y == 0)) return y == -1 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
        if (u >= 7 && y >= 0) return (u == 9 || u == 7) && w != 0 ? Kind.DARK : Kind.GLASS;
        if (y == 0 && u > -11 && u < 6 && Math.floorMod(u, 3) == 0 && u != 0) return Kind.GLASS;
        return y == 0 ? Kind.BAND : y == 3 ? Kind.WHITE : u == -12 || u == 6 ? Kind.DARK : Kind.HULL;
    }

    private static Kind outside(int u, int y, int w) {
        int a = Math.abs(w);
        if (y == -4 && a <= 1 && u >= LIFT_U && u < LIFT_U + 2 * LIFT - 1 && Math.floorMod(u - LIFT_U, 2) == 1 - a) return Kind.ENGINE_DOWN;
        if (u == -13 && Math.abs(y + 1) + a <= 1) return Kind.ENGINE_AFT;
        if (u == 5 && y == -1 && a == 4) return Kind.ENGINE_FORE;
        if (u == (int) LIFT_AT && y == -1 && a == 4) return w < 0 ? Kind.ENGINE_PORT : Kind.ENGINE_STARBOARD;
        // stub wings, swept back, a red tip
        if (y == -1 && a >= 3 && a <= 8 && u <= -1 - (a - 3) && u >= -8 - (a - 3) / 2 && !(u == (int) LIFT_AT && a == 4)) return a == 8 ? Kind.BAND : u == -1 - (a - 3) ? Kind.DARK : Kind.WHITE;
        // the fin
        if (w == 0 && y >= 3 && y <= 8 && u <= -7 - (y - 3) && u >= -12 - (y > 6 ? 1 : 0)) return y == 8 ? Kind.BAND : u == -7 - (y - 3) ? Kind.DARK : Kind.HULL;
        // skids
        if (a == 4 && y == -5 && u >= -9 && u <= 8) return Kind.SKID;
        if (a == 4 && (y == -4 || y == -3) && (u == -7 || u == 6)) return Kind.SKID;
        if (a == 3 && y == -3 && (u == -7 || u == 6)) return Kind.SKID;
        if (w == 4 && u >= 1 && u <= 3 && y == -1 - u) return Kind.SKID; // steps up to the door
        return Kind.NONE;
    }

    private static Kind inside(int u, int y, int w) {
        int a = Math.abs(w), feet = FLOOR + 1;
        if (u == 8 && y == feet && w == 0) return Kind.HELM;
        if (u == 8 && y == feet && w == 1) return Kind.NAV;
        if (u <= -9 && u >= -10 && a <= 1 && y <= 0) return Kind.TANK;
        if (u == -11 && a <= 1 && y <= 1) return Kind.AIR; // ballast
        if (u == -9 && y == 1 && a <= 1) return Kind.WHEEL;
        if (u == -8 && a <= 2) return Kind.HULL; // the wall before the tanks
        if (y == 2 && w == 0 && Math.floorMod(u, 4) == 2) return Kind.LIGHT;
        if (y == feet && a == 2) return switch (u) {
            case 5, 3 -> Kind.SEAT;
            case -1, -4 -> Kind.BED_HEAD;
            case -2, -5 -> Kind.BED_FOOT;
            case -7 -> w < 0 ? Kind.CHEST : Kind.BARREL;
            case -6 -> hash(9, u, y, w, 2) < 0.7 ? Kind.BARREL : Kind.POT;
            default -> Kind.AIR;
        };
        return Kind.AIR;
    }
}
