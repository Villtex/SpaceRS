package de.spacers.power;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A machine casing (and base of the ports): {@code HIDDEN} while it is part of a formed machine drawn as one GeckoLib
 * model ({@link Multiblock#update}); then it neither draws nor hides its neighbours' faces or light, and collides only up
 * to the model's height in its cell ({@code HEIGHT}, 2 px steps), so nobody stands on invisible edges.
 */
public class CasingBlock extends Block {
    public static final BooleanProperty HIDDEN = BooleanProperty.create("hidden");
    public static final int FULL = 8;
    public static final IntegerProperty HEIGHT = IntegerProperty.create("height", 0, FULL);
    private static final VoxelShape[] SHAPES = new VoxelShape[FULL + 1];

    static {
        for (int h = 0; h <= FULL; h++) SHAPES[h] = h == 0 ? Shapes.empty() : Block.box(0, 0, 0, 16, 2 * h, 16);
    }

    public CasingBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(HIDDEN, false).setValue(HEIGHT, FULL));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(HIDDEN, HEIGHT);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return state.getValue(HIDDEN) ? RenderShape.INVISIBLE : RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getOcclusionShape(BlockState state) {
        return state.getValue(HIDDEN) ? Shapes.empty() : super.getOcclusionShape(state);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return SHAPES[state.getValue(HEIGHT)];
    }
}
