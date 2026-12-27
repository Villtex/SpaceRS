package de.spacers.world;

import de.spacers.SpaceRS;
import de.spacers.life.Air;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Rules of the Titan dimension (docs/planeten/titan.md, Teil 13zq); the maths of its air is in {@link TitanAir}. */
public final class Titan {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "titan"));

    private Titan() {}

    /** Whether a flame at {@code pos} goes out: no oxygen in Titan's air, nor in Triton's, but it burns in a sealed room. */
    public static boolean smothers(Level level, Vec3 pos) {
        return level instanceof ServerLevel server && (level.dimension() == DIMENSION || level.dimension() == Triton.DIMENSION) && !Air.breathable(server, pos);
    }

    /** Burning living beings go out too. */
    public static void onBreathe(LivingEntity living) {
        if (living.isOnFire() && smothers(living.level(), living.getEyePosition())) living.clearFire();
    }
}
