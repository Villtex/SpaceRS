package de.spacers.world;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/**
 * Console of the diamond catcher on Uranus' core (docs/planeten/uranus-bauwerke.md): with the lever beside it on, the black ice round its two electrodes
 * gives power, for as long as it lies there. With it the lights go on, the cups open, a splinter of diamond trickles into the mill's chest every few
 * seconds, the pressure sphere gets air and the little gantry on the pad is charged. Cannot be broken: it knows where all that is ({@link CatcherLayout}).
 */
public class CatcherConsoleBlock extends StationConsoleBlock {
    /** FE a second out of the ice; for catching, for the sphere's air, for the gantry, and what must be left before that gets any. */
    static final int ICE = 800, CATCH = 20, AIR = 200, GANTRY = 500, RESERVE = 2_000;
    /** Seconds for each splinter. */
    static final int SPLINTER = 10;

    public CatcherConsoleBlock(Properties p) {
        super(p);
    }

    /** The place of a cell of the plan. */
    private static BlockPos at(BlockPos console, long seed, int u, int y, int w) {
        Direction fwd = JupiterBuild.forward(seed), side = JupiterBuild.sideways(seed);
        return console.relative(fwd, u - CatcherLayout.CONSOLE[0]).relative(side, w - CatcherLayout.CONSOLE[2]).above(y - CatcherLayout.CONSOLE[1]);
    }

    public static BlockPos at(BlockPos console, long seed, int[] cell) {
        return at(console, seed, cell[0], cell[1], cell[2]);
    }

    /** Whether there is still black ice under both electrodes. */
    private static boolean iced(ServerLevel level, BlockPos pos, long seed) {
        int[] e = CatcherLayout.ELECTRODE;
        for (int side = -1; side <= 1; side += 2) {
            BlockPos foot = at(pos, seed, e[0], e[1], side * e[2]);
            if (level.isLoaded(foot) && !level.getBlockState(foot).is(Content.BLACK_ICE)) return false;
        }
        return true;
    }

    @Override
    void feed(ServerLevel level, BlockPos pos, BlockState state, StationMachineBlockEntity be) {
        be.energy.set(level.hasNeighborSignal(pos) && iced(level, pos, be.seed) ? Math.min(StationMachineBlockEntity.CAPACITY, be.stored() + ICE) : 0);
        turn(level, pos, be, state.getValue(LIT) ? CatcherLayout.STAGES : 0);
    }

    /** Opens or closes the cups by one stage, if all of them are loaded. */
    private static void turn(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, int wanted) {
        if (be.seed == 0 || be.stage == wanted) return;
        BlockPos mill = at(pos, be.seed, 0, 0, 0);
        int r = CatcherLayout.REACH;
        if (!level.hasChunksAt(mill.offset(-r, 0, -r), mill.offset(r, 0, r))) return;
        int next = be.stage + Integer.signum(wanted - be.stage);
        BlockState skin = JupiterBuild.Piece.petal(JupiterArt.PETAL), rib = JupiterBuild.Piece.petal(JupiterArt.PETAL_RIB), air = Blocks.AIR.defaultBlockState();
        CatcherLayout.of(be.seed).turn(be.stage, next, (u, y, w, now) -> {
            BlockPos p = at(pos, be.seed, u, y, w);
            BlockState there = level.getBlockState(p);
            // never through what someone has built there
            if (now == JupiterArt.AIR ? there == skin || there == rib : there.isAir()) level.setBlock(p, now == JupiterArt.AIR ? air : JupiterBuild.Piece.petal(now), Block.UPDATE_CLIENTS);
        });
        be.stage = next;
        be.setChanged();
        level.playSound(null, mill.above(20), Content.GANTRY_MOTOR_SOUND.get(), SoundSource.BLOCKS, 3, 0.6f);
    }

    @Override
    void work(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, long second) {
        give(level, at(pos, be.seed, CatcherLayout.GENERATOR), be, AIR);
        if (be.stored() > RESERVE) give(level, at(pos, be.seed, CatcherLayout.RAIL_U + 1, 1, -CatcherLayout.RAIL_W), be, GANTRY);
        if (be.stage != CatcherLayout.STAGES || !be.use(CATCH)) return;
        Vec3 chute = Vec3.atCenterOf(at(pos, be.seed, 0, 12, 0));
        level.playSound(null, chute.x, chute.y, chute.z, SoundEvents.AMETHYST_BLOCK_STEP, SoundSource.BLOCKS, 0.8f, 1.4f + 0.5f * level.getRandom().nextFloat());
        level.sendParticles(new BlockParticleOption(ParticleTypes.FALLING_DUST, Content.DIAMOND_GRIT.get().defaultBlockState()), chute.x, chute.y - 1, chute.z, 12, 0.9, 0.2, 0.9, 0);
        if (second % SPLINTER != 0 || !(level.getBlockEntity(at(pos, be.seed, CatcherLayout.YIELD)) instanceof Container chest)) return;
        if (HopperBlockEntity.addItem(null, chest, new ItemStack(Content.DIAMOND_SPLINTER.get()), null).isEmpty())
            level.playSound(null, at(pos, be.seed, CatcherLayout.YIELD), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1, 1.6f);
    }

    /** Hands power on to the machine at {@code to}, as much as it takes at once. */
    private static void give(ServerLevel level, BlockPos to, StationMachineBlockEntity be, int most) {
        if (!level.isLoaded(to)) return;
        var energy = level.getCapability(Capabilities.Energy.BLOCK, to, null);
        if (energy == null) return;
        try (var tx = Transaction.openRoot()) {
            int given = energy.insert(Math.min(most, be.stored()), tx);
            if (given > 0 && be.use(given)) tx.commit();
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level instanceof ServerLevel server && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be) {
            String key = !iced(server, pos, be.seed) ? "no_ice" : !state.getValue(LIT) ? "dead" : be.stage < CatcherLayout.STAGES ? "opening" : "running";
            player.sendOverlayMessage(Component.translatable("block.spacers.catcher_console." + key, be.stored(), StationMachineBlockEntity.CAPACITY));
        }
        return InteractionResult.SUCCESS;
    }
}
