package de.spacers.world;

import de.spacers.SpaceRS;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;

/** Rules of the Jupiter dimension (docs/planeten/jupiter.md, Teil 13u); the maths is in {@link JupiterAir}. */
public final class Jupiter {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "jupiter"));
    public static final ResourceKey<DamageType> CRUSHED = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "crushed"));
    /** Damage each second below the pressure floor: a full player dies in about three seconds, whatever they wear. */
    static final float CRUSH = 8;

    private Jupiter() {}

    /** Below the pressure floor of a planet without ground every living being is crushed, in a suit, on a ship or not. */
    public static void onBreathe(LivingBreatheEvent e) {
        LivingEntity living = e.getEntity();
        GasGiant giant = living.level() instanceof ServerLevel ? GasGiant.of(living.level()) : null;
        if (giant == null || living.getY() >= giant.floor || living.tickCount % 20 != 0) return;
        ServerLevel level = (ServerLevel) living.level();
        living.hurtServer(level, new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(CRUSHED)), CRUSH);
    }
}
