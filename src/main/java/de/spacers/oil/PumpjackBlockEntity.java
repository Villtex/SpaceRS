package de.spacers.oil;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.power.Multiblock;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * The pumpjack: pumps crude oil from an oil field below it ({@link OilField}). Each source block of oil within
 * {@link #REACH} blocks sideways anywhere under it gives {@link #PER_BLOCK} mB and turns to stone; {@link #RATE} mB a tick
 * for {@link #COST} FE (a bucket in 12.5 s).
 */
public class PumpjackBlockEntity extends RigBlockEntity {
    public static final int RATE = 4, COST = 30, REACH = 8, RESCAN = 200;
    public static final int PER_BLOCK = 1_000;

    /** @ controller, C casing, E energy port, O oil port (out); the walking beam's post stands in the middle. */
    public static final Multiblock SHAPE = new Multiblock(new String[][]{
            {"E@O", "CCC", "CCC"},
            {"   ", " C ", "   "},
            {"   ", " C ", "   "},
    }, c -> switch (c) {
        case '@' -> Content.PUMPJACK.get();
        case 'C' -> Content.MACHINE_CASING.get();
        case 'E' -> Content.ENERGY_PORT.get();
        case 'O' -> Content.OIL_PORT.get();
        default -> null;
    }, new String[][]{ // hidden casings: collision height in 2 px (tools/casing_heights.py)
            {"666", "666", "686"},
            {"000", "000", "060"},
            {"000", "070", "000"},
    });

    /** mB still to pump from the last source block taken. */
    private int reserve;
    /** No oil found below; next look at this game time. */
    private boolean dry;
    private long nextScan;

    public PumpjackBlockEntity(BlockPos pos, BlockState state) {
        super(Content.PUMPJACK_BE.get(), pos, state);
    }

    @Override
    protected String ports() {
        return "EO";
    }

    @Override
    protected SoundEvent sound() {
        return Content.PUMPJACK_SOUND.get();
    }

    @Override
    int soundTicks() {
        return 60; // one stroke of the beam
    }

    @Override
    protected boolean work(ServerLevel level) {
        int o = amount(oil);
        if (o + RATE > CAPACITY || energy.getAmountAsLong() < COST) return false;
        if (reserve < RATE) {
            BlockPos source = find(level);
            if (source == null) return false;
            level.setBlock(source, Blocks.STONE.defaultBlockState(), 3);
            reserve += PER_BLOCK;
        }
        use(COST);
        reserve -= RATE;
        set(oil, Content.CRUDE_OIL.get(), o + RATE);
        return true;
    }

    /** The highest source block of oil below the pumpjack, or null (then looks again only after {@link #RESCAN} ticks). */
    private @Nullable BlockPos find(ServerLevel level) {
        if (level.getGameTime() < nextScan) return null;
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int y = worldPosition.getY() - 1; y >= level.getMinY(); y--)
            for (int x = -REACH; x <= REACH; x++)
                for (int z = -REACH; z <= REACH; z++) {
                    FluidState f = level.getFluidState(p.set(worldPosition.getX() + x, y, worldPosition.getZ() + z));
                    if (f.isSource() && f.getType() == Content.CRUDE_OIL.get()) {
                        dry = false;
                        return p.immutable();
                    }
                }
        dry = true;
        nextScan = level.getGameTime() + RESCAN;
        return null;
    }

    @Override
    Component status() {
        return dry ? Component.translatable("block.spacers.pumpjack.dry", REACH)
                : Component.translatable("block.spacers.pumpjack.status", amount(oil), energy.getAmountAsLong());
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        reserve = in.getIntOr("reserve", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        out.putInt("reserve", reserve);
    }
}
