package de.spacers.world;

import org.jspecify.annotations.Nullable;

import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Console of the volcano observatory on Io (docs/planeten/io-vulkanwarte.md): with power it lights the station and works the crane,
 * whose probe goes down to the lava lake block by block, soaks and comes up with a sample for the chest beside the console.
 * It knows the place of both ({@link IoObservatoryLayout}); how far down the probe is, is read off its chain.
 */
public class CraneConsoleBlock extends StationConsoleBlock {
    /** FE for each second the crane moves; seconds the probe stays in the lava and hangs still between two dives. */
    static final int COST = 200, SOAK = 10, PAUSE = 90;
    static final ResourceKey<LootTable> SAMPLE = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "gameplay/io_lava_sample"));

    public CraneConsoleBlock(Properties p) {
        super(p);
    }

    static BlockState probe() {
        return Blocks.CHISELED_COPPER.waxed().oxidized().defaultBlockState();
    }

    static BlockState chain() {
        return Blocks.COPPER_CHAIN.waxed().oxidized().defaultBlockState();
    }

    /** Where the probe hangs when it is up, right under the end of the boom. */
    private static BlockPos rest(BlockPos console) {
        return console.offset(IoObservatoryLayout.TIP_X - IoObservatoryLayout.CONSOLE_X, IoObservatoryLayout.TIP_Y - IoObservatoryLayout.CONSOLE_Y,
                IoObservatoryLayout.TIP_Z - IoObservatoryLayout.CONSOLE_Z);
    }

    /** The probe at the end of its chain, null if someone took it or its chain apart. */
    private static @Nullable BlockPos find(Level level, BlockPos console) {
        BlockPos.MutableBlockPos p = rest(console).mutable();
        while (level.getBlockState(p).is(chain().getBlock())) p.move(Direction.DOWN);
        return level.getBlockState(p).is(probe().getBlock()) ? p.immutable() : null;
    }

    @Override
    void work(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, long second) {
        BlockPos p = level.isLoaded(rest(pos)) ? find(level, pos) : null;
        if (p == null) return;
        if (be.wait > 0) {
            be.wait--;
            be.setChanged();
            if (be.up) level.sendParticles(ParticleTypes.LAVA, p.getX() + 0.5, p.getY(), p.getZ() + 0.5, 4, 0.3, 0, 0.3, 0);
            return;
        }
        BlockPos below = p.below();
        if (be.up && p.equals(rest(pos))) {
            be.up = false;
            be.wait = PAUSE;
            be.setChanged();
            deliver(level, pos);
        } else if (!be.up && level.getFluidState(below).is(FluidTags.LAVA)) {
            be.up = true;
            be.wait = SOAK;
            be.setChanged();
            level.playSound(null, p, SoundEvents.LAVA_EXTINGUISH, SoundSource.BLOCKS, 2, 0.6f);
        } else if ((be.up || level.getBlockState(below).isAir()) && be.use(COST)) {
            // up: the probe takes the place of the last link; down: a new link takes the probe's
            level.setBlockAndUpdate(p, be.up ? Blocks.AIR.defaultBlockState() : chain());
            BlockPos now = be.up ? p.above() : below;
            level.setBlockAndUpdate(now, probe());
            level.playSound(null, now, SoundEvents.CHAIN_STEP, SoundSource.BLOCKS, 1, 0.8f);
        }
    }

    /** Puts a sample into the chest beside the console; what does not fit falls on the floor. */
    private static void deliver(ServerLevel level, BlockPos console) {
        BlockPos at = console.offset(IoObservatoryLayout.SAMPLES_X - IoObservatoryLayout.CONSOLE_X, 0, IoObservatoryLayout.SAMPLES_Z - IoObservatoryLayout.CONSOLE_Z);
        LootParams params = new LootParams.Builder(level).create(LootContextParamSets.EMPTY);
        for (ItemStack s : level.getServer().reloadableRegistries().getLootTable(SAMPLE).getRandomItems(params)) {
            ItemStack rest = level.getBlockEntity(at) instanceof Container c ? HopperBlockEntity.addItem(null, c, s, null) : s;
            if (!rest.isEmpty()) Block.popResource(level, at.above(), rest);
        }
        level.playSound(null, console, SoundEvents.COPPER_CHEST_CLOSE, SoundSource.BLOCKS, 1, 1);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be) {
            BlockPos p = find(level, pos);
            String what = be.stored() < LIGHTS ? "dead" : p == null ? "gone" : be.wait > 0 ? be.up ? "soaking" : "waiting" : be.up ? "up" : "down";
            int n = be.wait > 0 ? be.wait : p == null ? 0 : rest(pos).getY() - p.getY();
            player.sendOverlayMessage(Component.translatable(what.equals("dead") ? "block.spacers.station_console.dead" : "block.spacers.crane_console." + what,
                    be.stored(), StationMachineBlockEntity.CAPACITY, n));
        }
        return InteractionResult.SUCCESS;
    }
}
