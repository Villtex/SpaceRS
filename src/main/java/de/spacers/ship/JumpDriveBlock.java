package de.spacers.ship;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/** Jump drive (Teil 14c): stores power for {@link Jump}; several on a ship add up. */
public class JumpDriveBlock extends Block implements EntityBlock {
    public JumpDriveBlock(Properties p) {
        super(p);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new JumpDriveBlockEntity(pos, state);
    }
}
