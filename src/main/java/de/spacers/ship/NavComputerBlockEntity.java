package de.spacers.ship;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** The target body the navigation computer steers for; none = {@code null}. */
public class NavComputerBlockEntity extends BlockEntity {
    private @Nullable Identifier target;

    public NavComputerBlockEntity(BlockPos pos, BlockState state) {
        super(Content.NAV_COMPUTER_BE.get(), pos, state);
    }

    public @Nullable Identifier target() {
        return target;
    }

    public void setTarget(@Nullable Identifier target) {
        this.target = target;
        setChanged();
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        target = in.read("target", Identifier.CODEC).orElse(null);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.storeNullable("target", Identifier.CODEC, target);
    }
}
