package de.spacers.fabric;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.CrudeOil;
import de.spacers.world.Methane;
import net.fabricmc.fabric.api.registry.fluid.EntityFluidInteractionRegistry;
import net.fabricmc.fabric.api.registry.fluid.FluidBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityFluidInteraction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.Vec3;

/** How living beings move and drown in our fluids on Fabric; items: {@link de.spacers.fabric.mixin.ItemEntityMixin}. */
public final class FabricFluids {
    /** Hydrogen, oxygen and kerosene: one swims in them as in water. */
    public static final TagKey<Fluid> WATER_LIKE = tag("water_like");
    public static final TagKey<Fluid> CRUDE_OIL = tag("crude_oil");
    /** Strength of a current, as in water. */
    private static final double FLOW = 0.014;

    private FabricFluids() {}

    private static TagKey<Fluid> tag(String name) {
        return TagKey.create(Registries.FLUID, Identifier.fromNamespaceAndPath(SpaceRS.MODID, name));
    }

    /** One drowns in it, and nobody floats. */
    private abstract static class Heavy implements FluidBehavior {
        @Override
        public void handleFluidInteractionUpdate(TagKey<Fluid> fluid, Entity entity, EntityFluidInteraction interaction, boolean pushed) {
            if (pushed) interaction.applyCurrentTo(fluid, entity, FLOW);
            entity.resetFallDistance();
        }

        @Override
        public boolean shouldTryFloatingInFluid(TagKey<Fluid> fluid, Entity entity) {
            return false;
        }

        @Override
        public boolean canDrownInFluid(TagKey<Fluid> fluid, LivingEntity entity) {
            return true;
        }
    }

    static void register() {
        EntityFluidInteractionRegistry.register(WATER_LIKE, FluidBehavior.WATER_LIKE);
        EntityFluidInteractionRegistry.register(CRUDE_OIL, new Heavy() {
            @Override
            public void travelInFluid(TagKey<Fluid> fluid, LivingEntity entity, Vec3 keys, double gravity, boolean falling, double oldY) {
                CrudeOil.travel(entity, keys, gravity);
            }
        });
        EntityFluidInteractionRegistry.register(Content.METHANE_TAG, new Heavy() {
            @Override
            public void handleFluidInteractionUpdate(TagKey<Fluid> fluid, Entity entity, EntityFluidInteraction interaction, boolean pushed) {
                super.handleFluidInteractionUpdate(fluid, entity, interaction, pushed);
                entity.clearFire();
            }

            @Override
            public void travelInFluid(TagKey<Fluid> fluid, LivingEntity entity, Vec3 keys, double gravity, boolean falling, double oldY) {
                Methane.travel(entity, keys, gravity, entity.getFluidHeight(fluid));
            }
        });
    }
}
