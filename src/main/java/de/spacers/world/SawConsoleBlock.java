package de.spacers.world;

import de.spacers.Content;
import de.spacers.ship.FusionReactorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Console of an ice mine in Saturn's rings (docs/planeten/saturn-eismine.md): with power it lights the station and runs its saws
 * ({@link IceSawBlock}), puts ring ice into the container beside it every few minutes and fills the tanks of ships at the dock with hydrogen.
 */
public class SawConsoleBlock extends StationConsoleBlock {
    /** FE a second for the saws; seconds for each load of ice, and how much that is. */
    static final int SAWS = 100, LOAD_SECONDS = 180, LOAD = 8;
    /** The dock lies within this distance, blocks. */
    static final double DOCK = 45;

    public SawConsoleBlock(Properties p) {
        super(p);
    }

    @Override
    void work(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, long second) {
        if (!be.use(SAWS)) return;
        FusionReactorBlock.refuel(level, pos, DOCK);
        if (second % LOAD_SECONDS != 0) return;
        for (Direction d : Direction.values()) {
            if (!(level.getBlockEntity(pos.relative(d)) instanceof Container c)) continue;
            HopperBlockEntity.addItem(null, c, new ItemStack(Content.RING_ICE.get(), LOAD), null);
            level.playSound(null, pos, SoundEvents.BARREL_CLOSE, SoundSource.BLOCKS, 1, 0.8f);
            return;
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be) {
            boolean dead = be.stored() < LIGHTS + SAWS;
            player.sendOverlayMessage(Component.translatable(dead ? "block.spacers.station_console.dead" : "block.spacers.saw_console.running",
                    be.stored(), StationMachineBlockEntity.CAPACITY, LOAD_SECONDS - level.getGameTime() / 20 % LOAD_SECONDS));
        }
        return InteractionResult.SUCCESS;
    }
}
