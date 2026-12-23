package de.spacers.world;

import java.util.List;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.GlazedTerracottaBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Call post of the listening post's winch (docs/planeten/ganymed-station.md): a click calls the {@link WinchCage} to this level, or boards it if
 * it is here. The {@link Hoist} on the deck does the same, holds the power and hangs a new cage in the shaft if there is none.
 * (GlazedTerracottaBlock: vanilla's plain block with a horizontal facing.)
 */
public class WinchBlock extends GlazedTerracottaBlock {
    public WinchBlock(Properties p) {
        super(p);
    }

    /** The cages in the shaft beside {@code pos}. */
    static List<WinchCage> cages(Level level, BlockPos pos) {
        return level.getEntitiesOfClass(WinchCage.class, new AABB(pos).inflate(4, 64, 4));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level instanceof ServerLevel server) {
            List<WinchCage> cages = cages(level, pos);
            StationMachineBlockEntity hoist = cages.isEmpty() ? null : cages.getFirst().hoist(server);
            if (hoist == null) player.sendOverlayMessage(Component.translatable("block.spacers.winch.none"));
            else if (hoist.stored() < WinchCage.COST) player.sendOverlayMessage(Component.translatable("block.spacers.winch.dead"));
            else if (Math.abs(cages.getFirst().getY() - pos.getY()) < 1) player.startRiding(cages.getFirst());
            else {
                cages.getFirst().call(pos.getY());
                player.sendOverlayMessage(Component.translatable("block.spacers.winch.coming", hoist.stored(), StationMachineBlockEntity.CAPACITY));
            }
        }
        return InteractionResult.SUCCESS;
    }

    /** The winch itself. Cannot be broken: it knows where its shaft is ({@link ListeningPostLayout}). */
    public static class Hoist extends WinchBlock implements EntityBlock {
        public Hoist(Properties p) {
            super(p);
        }

        @Override
        public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
            return new StationMachineBlockEntity(pos, state);
        }

        @Override
        public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
            return level.isClientSide() || type != Content.STATION_MACHINE_BE.get() ? null : (world, pos, s, be) -> keepCage((ServerLevel) world, pos);
        }

        /** One cage in the shaft, not two: a player who logs out in it takes it along and brings it back. */
        private static void keepCage(ServerLevel level, BlockPos pos) {
            BlockPos shaft = pos.offset(-ListeningPostLayout.WINCH_X, 0, -ListeningPostLayout.WINCH_Z);
            if (level.getGameTime() % 20 != 0 || !level.areEntitiesLoaded(ChunkPos.containing(shaft).pack())) return;
            List<WinchCage> cages = cages(level, pos);
            if (cages.isEmpty()) level.addFreshEntity(new WinchCage(level, shaft));
            else if (cages.size() > 1) cages.stream().filter(c -> !c.isVehicle()).findFirst().ifPresent(WinchCage::discard);
        }
    }
}
