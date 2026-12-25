package de.spacers.platform;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;

/**
 * Power and fluids of the blocks around, our own and other mods', through the loader's transfer API (docs/FABRIC.md F3). Everything moves at once; what
 * our machines offer to others is listed in {@link Ports}. {@code side} is the face of the block at {@code pos} that is used, null for none in particular.
 */
public interface Stores {
    final class Holder {
        private static @Nullable Stores stores;
    }

    static Stores get() {
        if (Holder.stores == null) throw new IllegalStateException("Stores.set comes first in the loader's entry point");
        return Holder.stores;
    }

    static void set(Stores stores) {
        Holder.stores = stores;
    }

    boolean hasEnergy(Level level, BlockPos pos, @Nullable Direction side);

    /** Offers {@code fe}; returns what was taken, 0 where nothing takes power. */
    int insertEnergy(Level level, BlockPos pos, @Nullable Direction side, int fe);

    /** Offers {@code mb} of {@code fluid}; returns what was taken, 0 where there is no tank. */
    int insertFluid(Level level, BlockPos pos, @Nullable Direction side, Fluid fluid, int mb);

    /** Takes up to {@code mb} of {@code fluid}; returns what came out, 0 where there is no tank. */
    int extractFluid(Level level, BlockPos pos, @Nullable Direction side, Fluid fluid, int mb);

    /** What the block at {@code pos} offers has come or gone without the block changing (a machine formed or fell apart): whoever remembers it must ask again. */
    void invalidate(Level level, BlockPos pos);

    /** Fills or empties the bucket (or other fluid container) in {@code hand} at the tank; whether anything moved. */
    boolean useContainer(Player player, InteractionHand hand, Level level, BlockPos pos, @Nullable Direction side);
}
