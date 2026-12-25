package de.spacers.world;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.Vec3;

/**
 * Liquid methane, half as dense as water, carries nobody: living beings sink to the bottom and walk there, slowly, hopping up
 * a step at a time; items sink too, boats do not float.
 */
public final class Methane {
    /** What is left of the weight of a body, and of its speed from tick to tick; a hop from the bottom still gets up a step of two blocks. */
    private static final double WEIGHT = 0.55, SINK_DRAG = 0.95, DRAG = 0.9, WALK_DRAG = 0.6;
    /** What the game adds to the climb of whoever holds the jump key in a fluid ({@code jumpInLiquid}, NeoForge {@code jumpInFluid}). */
    private static final double STROKE = 0.04;

    private Methane() {}

    /** A tick of movement in it, {@code height} deep. */
    public static void travel(LivingEntity e, Vec3 keys, double gravity, double height) {
        boolean stood = e.onGround(), deep = height > e.getFluidJumpThreshold();
        if (e.isJumping() && (deep || !stood)) { // the game took it for a stroke upwards
            e.setDeltaMovement(e.getDeltaMovement().subtract(0, STROKE, 0));
            if (stood) e.jumpFromGround();
        }
        e.moveRelative(stood ? 0.6f * e.getSpeed() : 0.01f, keys);
        e.move(MoverType.SELF, e.getDeltaMovement());
        Vec3 v = e.getDeltaMovement();
        double side = stood ? WALK_DRAG : DRAG;
        e.setDeltaMovement(v.x * side, (v.y - gravity * WEIGHT) * SINK_DRAG, v.z * side);
    }

    public static void sink(ItemEntity item) {
        Vec3 v = item.getDeltaMovement();
        item.setDeltaMovement(v.x * DRAG, (v.y - item.getGravity() * WEIGHT) * SINK_DRAG, v.z * DRAG);
    }
}
