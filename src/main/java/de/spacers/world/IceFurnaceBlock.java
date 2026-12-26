package de.spacers.world;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CopperBulbBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * The furnace of the station in Neptune's drift ice (docs/planeten/neptun-bauwerke.md), a small reactor that burns heavy ice: three pieces start it, each lasts
 * twenty minutes. With it the lights go on, first those in the berg, then sphere after sphere down into the dark; every lit room gets air, the lift, the
 * hydrophone and the speaker get power. Cannot be broken: it knows where all that is ({@link DriftStationLayout}).
 */
public class IceFurnaceBlock extends StationConsoleBlock {
    /** Pieces to start it, seconds each lasts, and the most of them it takes. */
    public static final int NEEDS = 3, BURNS = 1_200, MOST = 9;
    /** Seconds from one sphere to the next; FE a second for a room's air, the winch, the two things to listen with. */
    static final int NEXT = 2, AIR = 200, WINCH = 500, LISTENING = 200;

    public IceFurnaceBlock(Properties p) {
        super(p);
    }

    private static BlockPos at(BlockPos furnace, int[] cell) {
        int[] f = DriftStationLayout.FURNACE;
        return furnace.offset(cell[0] - f[0], cell[1] - f[1], cell[2] - f[2]);
    }

    @Override
    void feed(ServerLevel level, BlockPos pos, BlockState state, StationMachineBlockEntity be) {
        if (be.up && --be.wait <= 0) be.up = false;
        be.energy.set(be.up ? StationMachineBlockEntity.CAPACITY : 0);
        int wanted = be.up ? DriftStationLayout.LAMPS.size() : 0;
        if (be.stage != wanted && level.getGameTime() / 20 % NEXT == 0) light(level, pos, be, be.up);
    }

    /** The next room gets light, or the last one loses it, if all of the station is loaded. */
    private static void light(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, boolean on) {
        BlockPos lift = at(pos, new int[3]);
        int r = DriftStationLayout.REACH;
        if (!level.hasChunksAt(lift.offset(-r, 0, -r), lift.offset(r, 0, r))) return;
        int i = on ? be.stage : be.stage - 1;
        for (int[] lamp : DriftStationLayout.LAMPS.get(i)) {
            BlockPos p = at(pos, lamp);
            BlockState s = level.getBlockState(p);
            if (s.getBlock() instanceof CopperBulbBlock) level.setBlock(p, s.setValue(LIT, on), Block.UPDATE_ALL);
        }
        be.stage += on ? 1 : -1;
        be.setChanged();
        BlockPos middle = i == 0 ? pos : lift.above(DriftStationLayout.sphere(i - 1));
        level.playSound(null, middle, on ? SoundEvents.CONDUIT_ACTIVATE : SoundEvents.CONDUIT_DEACTIVATE, SoundSource.BLOCKS, 4, 1.1f - 0.08f * i);
        level.playSound(null, middle, SoundEvents.COPPER_BULB_TURN_ON, SoundSource.BLOCKS, 3, 0.6f);
    }

    /** The lamps go on one room after the other instead ({@link #light}). */
    @Override
    void lights(ServerLevel level, BlockPos pos, boolean lit) {}

    @Override
    void work(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, long second) {
        level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, pos.getX() + 0.5, pos.getY() + 1.3, pos.getZ() + 0.5, 6, 0.12, 0.8, 0.12, 0.01);
        if (second % 4 == 0) level.playSound(null, pos, SoundEvents.CONDUIT_AMBIENT, SoundSource.BLOCKS, 1.5f, 0.7f);
        give(level, at(pos, DriftStationLayout.WINCH), be, WINCH);
        for (int[] g : DriftStationLayout.GENERATORS)
            if (g[1] > DriftStationLayout.sphere(Math.max(0, be.stage - 1)) - DriftStationLayout.FLOOR - 3) give(level, at(pos, g), be, AIR);
        if (be.stage < DriftStationLayout.LAMPS.size()) return;
        give(level, at(pos, DriftStationLayout.HYDROPHONE), be, LISTENING);
        give(level, at(pos, DriftStationLayout.SPEAKER), be, LISTENING);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Content.HEAVY_ICE.get().asItem())) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (!(level instanceof ServerLevel) || !(level.getBlockEntity(pos) instanceof StationMachineBlockEntity be)) return InteractionResult.SUCCESS;
        if (be.wait > (MOST - 1) * BURNS) return InteractionResult.FAIL;
        stack.consume(1, player);
        be.wait += BURNS;
        be.setChanged();
        level.playSound(null, pos, SoundEvents.GLASS_PLACE, SoundSource.BLOCKS, 1, 0.6f);
        if (!be.up && be.wait >= NEEDS * BURNS) {
            be.up = true;
            level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 2, 0.7f);
        }
        player.sendOverlayMessage(status(be));
        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be) player.sendOverlayMessage(status(be));
        return InteractionResult.SUCCESS;
    }

    private static Component status(StationMachineBlockEntity be) {
        return be.up ? Component.translatable("block.spacers.ice_furnace.burning", Math.ceilDiv(be.wait, 60)) : Component.translatable("block.spacers.ice_furnace.cold", be.wait / BURNS, NEEDS);
    }
}
