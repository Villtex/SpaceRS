package de.spacers.power;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A machine casing (and base of the ports): {@code HIDDEN} while it is part of a formed machine drawn as one GeckoLib
 * model ({@link Multiblock#update}); it keeps its collision, but neither draws nor hides its neighbours' faces or light.
 */
public class CasingBlock extends Block {
    public static final BooleanProperty HIDDEN = BooleanProperty.create("hidden");

    public CasingBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(HIDDEN, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(HIDDEN);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return state.getValue(HIDDEN) ? RenderShape.INVISIBLE : RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getOcclusionShape(BlockState state) {
        return state.getValue(HIDDEN) ? Shapes.empty() : super.getOcclusionShape(state);
    }
}
