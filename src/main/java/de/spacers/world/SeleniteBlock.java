package de.spacers.world;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/** Glowing selenite crystal; the core puts out the rings of its dome in the eclipse phase (LIT false). */
public final class SeleniteBlock extends Block {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    public SeleniteBlock(Properties props) {
        super(props);
        this.registerDefaultState(this.defaultBlockState().setValue(LIT, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }
}
