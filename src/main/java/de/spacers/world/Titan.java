package de.spacers.world;

import de.spacers.SpaceRS;
import de.spacers.life.Air;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;
import net.neoforged.neoforge.fluids.FluidType;

/** Rules of the Titan dimension (docs/planeten/titan.md, Teil 13zq); the maths of its air is in {@link TitanAir}. */
public final class Titan {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "titan"));

    private Titan() {}

    /** Whether a flame at {@code pos} goes out: no oxygen in Titan's air, but it burns in a sealed room. */
    public static boolean smothers(Level level, Vec3 pos) {
        return level instanceof ServerLevel server && level.dimension() == DIMENSION && !Air.breathable(server, pos);
    }

    /** Burning living beings go out too. */
    public static void onBreathe(LivingBreatheEvent e) {
        LivingEntity living = e.getEntity();
        if (living.isOnFire() && smothers(living.level(), living.getEyePosition())) living.clearFire();
    }

    /**
     * Liquid methane, half as dense as water, carries nobody: living beings sink to the bottom and walk there, slowly, hopping up
     * a step at a time; items sink too, boats do not float.
     */
    public static final class Methane extends FluidType {
        /** What is left of the weight of a body, and of its speed from tick to tick; a hop from the bottom still gets up a step of two blocks. */
        private static final double WEIGHT = 0.55, SINK_DRAG = 0.95, DRAG = 0.9, WALK_DRAG = 0.6;
        /** What the game adds to the climb of whoever holds the jump key in a fluid ({@code ILivingEntityExtension.jumpInFluid}). */
        private static final double STROKE = 0.04;

        public Methane(Properties p) {
            super(p);
        }

        @Override
        public boolean move(LivingEntity e, Vec3 keys, double gravity) {
            boolean stood = e.onGround(), deep = e.getFluidHeight(this) > e.getFluidJumpThreshold();
            if (e.isJumping() && (deep || !stood)) { // the game took it for a stroke upwards
                e.setDeltaMovement(e.getDeltaMovement().subtract(0, STROKE, 0));
                if (stood) e.jumpFromGround();
            }
            e.moveRelative(stood ? 0.6f * e.getSpeed() : 0.01f, keys);
            e.move(MoverType.SELF, e.getDeltaMovement());
            Vec3 v = e.getDeltaMovement();
            double side = stood ? WALK_DRAG : DRAG;
            e.setDeltaMovement(v.x * side, (v.y - gravity * WEIGHT) * SINK_DRAG, v.z * side);
            return true;
        }

        @Override
        public void setItemMovement(ItemEntity item) {
            Vec3 v = item.getDeltaMovement();
            item.setDeltaMovement(v.x * DRAG, (v.y - item.getGravity() * WEIGHT) * SINK_DRAG, v.z * DRAG);
        }
    }
}
