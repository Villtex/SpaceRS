package de.spacers.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

/** Dark rock of Europa's sea floor (docs/planeten/europa.md); with {@link #VENT} the glowing mouth of a chimney, black smoke and bubbles rising from it. */
public final class SeafloorRockBlock extends Block {
    public static final BooleanProperty VENT = BooleanProperty.create("vent");

    public SeafloorRockBlock(Properties props) {
        super(props);
        registerDefaultState(stateDefinition.any().setValue(VENT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(VENT);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(VENT)) return;
        for (int i = 0; i < 8; i++) {
            double x = pos.getX() + 0.3 + 0.4 * random.nextDouble(), z = pos.getZ() + 0.3 + 0.4 * random.nextDouble();
            if (i < 3) level.addAlwaysVisibleParticle(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE, true, x, pos.getY() + 1, z, 0, 0.05 + 0.04 * random.nextDouble(), 0);
            level.addParticle(ParticleTypes.LARGE_SMOKE, x, pos.getY() + 1 + 2 * random.nextDouble(), z, 0, 0.08, 0);
            level.addParticle(ParticleTypes.BUBBLE_COLUMN_UP, x, pos.getY() + 1, z, 0, 0.1, 0);
        }
    }
}
