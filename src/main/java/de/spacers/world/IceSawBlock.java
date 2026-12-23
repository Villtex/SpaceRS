package de.spacers.world;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import de.spacers.Content;

/** A level saw blade three blocks wide in the saw ring of an ice mine (docs/planeten/saturn-eismine.md); it turns while the {@link SawConsoleBlock} has power. */
public class IceSawBlock extends Block {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    private static final VoxelShape SHAPE = box(0, 6, 0, 16, 10, 16);

    public IceSawBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(LIT);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    /** Chips of ice fly off the rim. */
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT)) return;
        BlockParticleOption chips = new BlockParticleOption(ParticleTypes.BLOCK, Content.RING_ICE.get().defaultBlockState());
        for (int i = 0; i < 4; i++) {
            double a = random.nextDouble() * 2 * Math.PI;
            level.addParticle(chips, pos.getX() + 0.5 + 1.5 * Math.cos(a), pos.getY() + 0.5, pos.getZ() + 0.5 + 1.5 * Math.sin(a), -0.3 * Math.sin(a), 0.05, 0.3 * Math.cos(a));
        }
        if (random.nextInt(4) == 0) level.playLocalSound(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundSource.BLOCKS, 0.6f, 0.5f, false);
    }
}
