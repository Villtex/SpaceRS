package de.spacers.neoforge;

import de.spacers.SpaceRS;
import de.spacers.platform.FluidSpec;
import de.spacers.world.CrudeOil;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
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
        TYPES.register("crude_oil", () -> new FluidType(FluidType.Properties.create().density(900).viscosity(6000).canSwim(false).supportsBoating(false)) {
            @Override
            public boolean move(LivingEntity e, Vec3 keys, double gravity) {
                CrudeOil.travel(e, keys, gravity);
                return true;
            }
        });
        TYPES.register("hydrogen", () -> new FluidType(FluidType.Properties.create().density(70).viscosity(100).temperature(20).isWaterLike(true)));
        TYPES.register("fusion_fuel", () -> new FluidType(FluidType.Properties.create().density(200).viscosity(200).temperature(20).isWaterLike(true)));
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

    /** Moves as {@link de.spacers.world.Methane} says. */
    static final class Methane extends FluidType {
        private Methane(Properties p) {
            super(p);
        }

        @Override
        public boolean move(LivingEntity e, Vec3 keys, double gravity) {
            de.spacers.world.Methane.travel(e, keys, gravity, e.getFluidHeight(this));
            return true;
        }

        @Override
        public void setItemMovement(ItemEntity item) {
            de.spacers.world.Methane.sink(item);
        }
    }
}
