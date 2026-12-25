package de.spacers.fabric;

import de.spacers.platform.FluidSpec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

/**
 * Our fluids on Fabric, behaving like NeoForge's: two sources make no third, only another fluid from above replaces
 * one, and explosion resistance 1 (the liquid block has water's).
 */
abstract class SpaceRSFluid extends FlowingFluid {
    private final FluidSpec spec;

    private SpaceRSFluid(FluidSpec spec) {
        this.spec = spec;
    }

    @Override
    public Fluid getSource() {
        return spec.source().get();
    }

    @Override
    public Fluid getFlowing() {
        return spec.flowing().get();
    }

    @Override
    public Item getBucket() {
        return spec.bucket().get();
    }

    @Override
    public boolean isSame(Fluid fluid) {
        return fluid == getSource() || fluid == getFlowing();
    }

    @Override
    protected boolean canConvertToSource(ServerLevel level) {
        return false;
    }

    @Override
    protected void beforeDestroyingBlock(LevelAccessor level, BlockPos pos, BlockState state) {
        Block.dropResources(state, level, pos, state.hasBlockEntity() ? level.getBlockEntity(pos) : null);
    }

    @Override
    protected boolean canBeReplacedWith(FluidState state, BlockGetter level, BlockPos pos, Fluid by, Direction direction) {
        return direction == Direction.DOWN && !isSame(by);
    }

    @Override
    protected int getSlopeFindDistance(LevelReader level) {
        return spec.slope();
    }

    @Override
    protected int getDropOff(LevelReader level) {
        return spec.dropOff();
    }

    @Override
    public int getTickDelay(LevelReader level) {
        return spec.tickRate();
    }

    @Override
    protected float getExplosionResistance() {
        return 1;
    }

    @Override
    protected BlockState createLegacyBlock(FluidState state) {
        return spec.block().get().defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
    }

    static final class Source extends SpaceRSFluid {
        Source(FluidSpec spec) {
            super(spec);
        }

        @Override
        public int getAmount(FluidState state) {
            return 8;
        }

        @Override
        public boolean isSource(FluidState state) {
            return true;
        }
    }

    static final class Flowing extends SpaceRSFluid {
        Flowing(FluidSpec spec) {
            super(spec);
            registerDefaultState(getStateDefinition().any().setValue(LEVEL, 7));
        }

        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }

        @Override
        public boolean isSource(FluidState state) {
            return false;
        }
    }
}
