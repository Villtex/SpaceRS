package de.spacers.neoforge;

import de.spacers.SpaceRS;
import de.spacers.platform.FluidSpec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/** NeoForge's fluid types of our fluids, one per name in {@link FluidSpec}. */
final class NeoFluids {
    private static final DeferredRegister<FluidType> TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, SpaceRS.MODID);

    static {
        TYPES.register("crude_oil", () -> new FluidType(FluidType.Properties.create().density(900).viscosity(6000).canSwim(false).supportsBoating(false)));
        TYPES.register("hydrogen", () -> new FluidType(FluidType.Properties.create().density(70).viscosity(100).temperature(20).isWaterLike(true)));
    }

    /** Titan's lakes and rain (Teil 13zq); carries nobody. */
    static final DeferredHolder<FluidType, Methane> METHANE = TYPES.register("methane",
            () -> new Methane(FluidType.Properties.create().density(450).viscosity(200).temperature(94).canSwim(false).canExtinguish(true).fallDistanceModifier(0)));

    static {
        TYPES.register("oxygen", () -> new FluidType(FluidType.Properties.create().density(1140).viscosity(200).temperature(90).isWaterLike(true)));
        TYPES.register("fuel", () -> new FluidType(FluidType.Properties.create().density(800).viscosity(1200).isWaterLike(true)));
    }

    private NeoFluids() {}

    static void register(IEventBus modEventBus) {
        TYPES.register(modEventBus);
    }

    static BaseFlowingFluid.Properties properties(FluidSpec s) {
        return new BaseFlowingFluid.Properties(DeferredHolder.create(NeoForgeRegistries.Keys.FLUID_TYPES, Identifier.fromNamespaceAndPath(SpaceRS.MODID, s.name())),
                s.source(), s.flowing()).block(s.block()).bucket(s.bucket()).tickRate(s.tickRate()).slopeFindDistance(s.slope()).levelDecreasePerBlock(s.dropOff());
    }

    /**
     * Liquid methane, half as dense as water, carries nobody: living beings sink to the bottom and walk there, slowly, hopping up
     * a step at a time; items sink too, boats do not float.
     */
    static final class Methane extends FluidType {
        /** What is left of the weight of a body, and of its speed from tick to tick; a hop from the bottom still gets up a step of two blocks. */
        private static final double WEIGHT = 0.55, SINK_DRAG = 0.95, DRAG = 0.9, WALK_DRAG = 0.6;
        /** What the game adds to the climb of whoever holds the jump key in a fluid ({@code ILivingEntityExtension.jumpInFluid}). */
        private static final double STROKE = 0.04;

        private Methane(Properties p) {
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
