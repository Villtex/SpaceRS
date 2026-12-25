package de.spacers.platform;

import de.spacers.life.TankSlots;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.material.FlowingFluid;

/**
 * What the common code needs from the mod loader and vanilla cannot do (docs/FABRIC.md). Each loader sets its own
 * first thing on start. What it stores lands in saved worlds: keep the format of each loader.
 */
public interface Platform {
    static Platform get() {
        if (Holder.platform == null) throw new IllegalStateException("no platform set");
        return Holder.platform;
    }

    static void set(Platform platform) {
        Holder.platform = platform;
    }

    final class Holder {
        private static Platform platform;

        private Holder() {}
    }

    /** Data of our own saved with the player, not copied on death. */
    CompoundTag savedData(ServerPlayer player);

    /** The player's bottle and suit slots, saved with the player, kept on death and synced to clients. */
    TankSlots tanks(Player player);

    void syncTanks(ServerPlayer player);

    /** Keeps the chunk loaded and ticking for {@code owner}, also after a restart. */
    void forceChunk(ServerLevel level, BlockPos owner, int cx, int cz, boolean add);

    /** The configured factor on what re-entry burns, 0 to 10. */
    double reentryDamage();

    /** A new player nobody sits at, for the GameTests. */
    ServerPlayer fakePlayer(ServerLevel level);

    /** A creative mode tab of the loader's own: vanilla's builder wants a place in its two rows. */
    CreativeModeTab.Builder tab();

    FlowingFluid source(FluidSpec spec);

    FlowingFluid flowing(FluidSpec spec);

    /** Whether the entity is in liquid methane ({@code spacers:methane}). */
    boolean inMethane(Entity entity);
}
