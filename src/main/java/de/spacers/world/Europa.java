package de.spacers.world;

import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

/** Rules of the Europa dimension (docs/planeten/europa.md): the skin of ice over open water breaks under a player. */
public final class Europa {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "europa"));
    /** Every so many ticks the ice under a player cracks, and breaks with a chance of 1 in {@link #HOLDS}. */
    static final int STEP = 10, HOLDS = 3;

    private Europa() {}

    public static void thinIce(ServerPlayer player) {
        Level level = player.level();
        if (level.dimension() != DIMENSION || player.tickCount % STEP != 0 || !player.onGround()) return;
        BlockPos on = player.getOnPos();
        if (!thin(level, on)) return;
        level.playSound(null, on, SoundEvents.GLASS_HIT, SoundSource.BLOCKS, 1.5f, 0.6f);
        if (level.getRandom().nextInt(HOLDS) != 0) return;
        level.playSound(null, on, SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 1.5f, 0.7f);
        for (BlockPos pos : BlockPos.betweenClosed(on.offset(-1, 0, -1), on.offset(1, 0, 1))) {
            if (thin(level, pos)) level.setBlockAndUpdate(pos, Blocks.WATER.defaultBlockState());
        }
    }

    /** The skin of ice over open water. */
    public static boolean thin(Level level, BlockPos pos) {
        return level.getBlockState(pos).is(Blocks.ICE) && level.getFluidState(pos.below()).is(FluidTags.WATER);
    }
}
