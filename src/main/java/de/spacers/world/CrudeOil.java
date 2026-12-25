package de.spacers.world;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;

/** Crude oil is thick: living beings sink in it slowly, wade slowly and, holding the jump key, come up again and over its edge. */
public final class CrudeOil {
    /** What is left of the speed from tick to tick, and of a body's weight. */
    private static final double DRAG = 0.65, WEIGHT = 0.125;
    /** Strength of a step, as in water. */
    private static final float STEP = 0.02f;
    /** As the game lets one out of water: so far up there must be room, so fast one is lifted. */
    private static final double EDGE = 0.6, LIFT = 0.3;

    private CrudeOil() {}

    /** A tick of movement in it. */
    public static void travel(LivingEntity e, Vec3 keys, double gravity) {
        double y = e.getY();
        e.moveRelative(STEP, keys);
        e.move(MoverType.SELF, e.getDeltaMovement());
        Vec3 v = e.getDeltaMovement().scale(DRAG).subtract(0, gravity * WEIGHT, 0);
        e.setDeltaMovement(e.horizontalCollision && e.isFree(v.x, v.y + EDGE - e.getY() + y, v.z) ? new Vec3(v.x, LIFT, v.z) : v);
    }
}
