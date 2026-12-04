package de.spacers.life;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/** Fills the closed room around it with air; its light shows green while the room is sealed, red while it leaks or lacks power. */
public class OxygenGeneratorBlock extends Block implements EntityBlock {
    public static final BooleanProperty SEALED = BooleanProperty.create("sealed");

    public OxygenGeneratorBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(SEALED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SEALED);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new OxygenGeneratorBlockEntity(pos, state);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() || type != Content.OXYGEN_GENERATOR_BE.get() ? null
                : (BlockEntityTicker<T>) (BlockEntityTicker<OxygenGeneratorBlockEntity>) OxygenGeneratorBlockEntity::tick;
    }
}
