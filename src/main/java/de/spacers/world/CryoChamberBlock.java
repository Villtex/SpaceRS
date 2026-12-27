package de.spacers.world;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * One of the six chambers of the winter camp on Triton (docs/planeten/triton-winterlager.md), two blocks tall, open to the west. Frozen over, a click wakes who sleeps in it, if the
 * {@link CampConsoleBlock} has the power: the frost goes, then the glass opens.
 */
public class CryoChamberBlock extends Block {
    public static final EnumProperty<DoubleBlockHalf> HALF = BlockStateProperties.DOUBLE_BLOCK_HALF;
    /** 0 frozen, 1 thawing, 2 open. */
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 2);
    /** Ticks the frost takes to go. */
    static final int THAWS = 80;
    private static final VoxelShape OPEN = Shapes.or(Block.box(12, 0, 0, 16, 16, 16), Block.box(4, 0, 0, 12, 16, 1.5), Block.box(4, 0, 14.5, 12, 16, 16));

    public CryoChamberBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER).setValue(STAGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(HALF, STAGE);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(STAGE) == 2 ? OPEN : Shapes.block();
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (state.getValue(STAGE) > 0) return InteractionResult.PASS;
        if (world instanceof ServerLevel level) CampConsoleBlock.wake(level, state.getValue(HALF) == DoubleBlockHalf.LOWER ? pos : pos.below(), player);
        return InteractionResult.SUCCESS;
    }

    /** Sets both halves of the chamber whose lower half is at {@code pos}. */
    static void set(ServerLevel level, BlockPos pos, int stage) {
        for (BlockPos p : new BlockPos[] {pos, pos.above()}) if (level.getBlockState(p).is(Content.CRYO_CHAMBER.get())) level.setBlockAndUpdate(p, level.getBlockState(p).setValue(STAGE, stage));
        if (stage == 1) level.scheduleTick(pos, Content.CRYO_CHAMBER.get(), THAWS);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(STAGE) != 1) return;
        set(level, pos, 2);
        level.sendParticles(ParticleTypes.CLOUD, pos.getX(), pos.getY() + 0.4, pos.getZ() + 0.5, 40, 0.3, 0.6, 0.4, 0.03);
        level.playSound(null, pos, SoundEvents.IRON_DOOR_OPEN, SoundSource.BLOCKS, 1, 0.7f);
        level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.6f, 0.7f);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(STAGE) == 1) level.addParticle(ParticleTypes.CLOUD, pos.getX() - 0.1, pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(), -0.02, 0.01, 0);
        else if (state.getValue(STAGE) == 0 && random.nextInt(12) == 0) level.addParticle(ParticleTypes.SNOWFLAKE, pos.getX() - 0.1, pos.getY() + random.nextDouble(), pos.getZ() + random.nextDouble(), 0, -0.02, 0);
    }
}
