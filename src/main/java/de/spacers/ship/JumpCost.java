package de.spacers.ship;

import org.joml.Vector3d;

/** What a {@link Jump} costs (pure maths, JUnit {@code JumpTest}; the HUD shows it too). */
public final class JumpCost {
    /** Power per block jumped, FE. */
    public static final int FE_PER_BLOCK = 5;
    /** One jump crystal per this many blocks jumped (started), at least one. */
    public static final int BLOCKS_PER_CRYSTAL = 10_000;

    /** Straight way from {@code at} to the stop point by a body with {@link NavMenu#reach} {@code reach} centred on {@code centre}. */
    public static double distance(Vector3d at, Vector3d centre, double reach) {
        return Math.abs(at.distance(centre) - Approach.standoff(reach));
    }

    public static int energy(double distance) {
        return (int) Math.ceil(distance * FE_PER_BLOCK);
    }

    public static int crystals(double distance) {
        return Math.max(1, (int) Math.ceil(distance / BLOCKS_PER_CRYSTAL));
    }

    private JumpCost() {}
}
