package de.spacers.world;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.life.OxygenGeneratorBlockEntity;
import de.spacers.life.SpaceSuitItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/** Rules of the Uranus dimension (docs/planeten/uranus.md) and the pressure, which Neptune has too; the maths of its air is in {@link UranusAir}. */
public final class Uranus {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "uranus"));
    /** Damage each second under pressure: a full player has about five seconds. */
    private static final float CRUSH = 4;

    private Uranus() {}

    /** Below this, y, the pressure crushes hulls without titanium and whoever wears no {@link Content#PRESSURE_PROTECTED} suit: on Uranus and Neptune; none elsewhere. */
    public static double pressure(Level level) {
        return level.dimension() == DIMENSION ? UranusAir.SULFIDE : level.dimension() == Neptune.DIMENSION ? NeptuneAir.SULFIDE : Double.NEGATIVE_INFINITY;
    }

    /** The pressure on living beings; a sealed room keeps it out as it does the cold and the heat, and what lives without air is used to it. */
    public static void onBreathe(LivingEntity living) {
        if (living.tickCount % 20 != 0 || !(living.level() instanceof ServerLevel level) || living.getY() >= pressure(level)
                || living.canBreatheUnderwater() || withstands(living) || OxygenGeneratorBlockEntity.inSealedRoom(level, living.getEyePosition())) return;
        living.hurtServer(level, new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(Jupiter.CRUSHED)), CRUSH);
    }

    /** Whether {@code e} wears a full space suit strengthened against pressure. */
    public static boolean withstands(LivingEntity e) {
        return SpaceSuitItem.isWornFully(e) && SpaceSuitItem.piece(e, EquipmentSlot.CHEST).has(Content.PRESSURE_PROTECTED.get());
    }
}
