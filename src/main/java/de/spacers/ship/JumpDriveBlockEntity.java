package de.spacers.ship;

import com.geckolib.util.GeckoLibUtil;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.AnimationController;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.GeoBlockEntity;
import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;

/** Holds {@link #CAPACITY} FE, enough for the longest jump in the system; filled by cables, only {@link Jump} takes it out. */
public class JumpDriveBlockEntity extends BlockEntity implements GeoBlockEntity {
    private static final RawAnimation SPIN = RawAnimation.begin().thenLoop("spin");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    static final int CAPACITY = 2_000_000, RATE = 1_000;

    public final SimpleEnergyHandler energy = new SimpleEnergyHandler(CAPACITY, RATE, 0) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
            boolean full = getAmountAsLong() == CAPACITY;
            if (level != null && !level.isClientSide() && getBlockState().getValue(BlockStateProperties.LIT) != full)
                level.setBlock(worldPosition, getBlockState().setValue(BlockStateProperties.LIT, full), Block.UPDATE_ALL);
        }
    };

    public JumpDriveBlockEntity(BlockPos pos, BlockState state) {
        super(Content.JUMP_DRIVE_BE.get(), pos, state);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in);
    }

    /** Broken, it keeps its charge in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (energy.getAmountAsLong() > 0) b.set(Content.STORED_ENERGY.get(), (int) energy.getAmountAsLong());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        energy.set(in.getOrDefault(Content.STORED_ENERGY.get(), 0));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out);
    }

    /** The coil rings turn round the core (GeckoLib); frame and core are the block model. */
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>("spin", 0, test -> test.setAndContinue(SPIN)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
