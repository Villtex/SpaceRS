package de.spacers.ship;

import de.spacers.Content;
import de.spacers.power.CableBlock;
import de.spacers.world.CallistoDensity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CopperBulbBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Helium-3 fusion reactor of the abandoned research base on Callisto (docs/planeten/kallisto-forschungsbasis.md, Teil 13zb),
 * run like the refinery burner: each helium-3 adds a level of about four minutes, at most MAX (an hour, one Callisto
 * night). While it runs it pushes POWER FE a tick into every neighbour that takes energy (the base's cable, a player's
 * own), fills the tanks of ships within RANGE (the landing pad) with hydrogen from the base's electrolysis plant, and the
 * base's copper bulbs within LIGHTS light up with it. Cannot be broken or taken: there is only one.
 */
public class FusionReactorBlock extends Block {
    static final int MAX = 15;
    public static final IntegerProperty FUEL = IntegerProperty.create("fuel", 0, MAX);
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    /** Chance per second that a level burns away (about four minutes each). */
    static final double BURN = 1 / 240.0;
    /** FE a tick while running; ships within RANGE blocks get FILL mB of hydrogen a second (on Callisto). */
    static final int POWER = 100, FILL = 50;
    static final double RANGE = 40;
    /** Copper bulbs this far round it (horizontally; VERTICAL up and down) switch with it. */
    static final int LIGHTS = 64, VERTICAL = 24;

    public FusionReactorBlock(Properties p) {
        super(p);
        this.registerDefaultState(this.stateDefinition.any().setValue(FUEL, 0).setValue(LIT, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(FUEL, LIT);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
        super.onPlace(state, level, pos, old, moved);
        if (!old.is(this) && state.getValue(FUEL) > 0) level.scheduleTick(pos, this, 20);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Content.HELIUM3.get())) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (state.getValue(FUEL) == MAX) return InteractionResult.FAIL;
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        stack.consume(1, player);
        level.playSound(null, pos, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1, 1.2f);
        set(server, pos, state.setValue(FUEL, state.getValue(FUEL) + 1));
        server.scheduleTick(pos, this, 20);
        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int fuel = state.getValue(FUEL);
        if (fuel == 0) return;
        CableBlock.push(level, pos, POWER * 20); // a second's worth at once
        if (level.dimension() == CallistoDensity.DIMENSION) refuel(level, pos, RANGE);
        if (random.nextDouble() < BURN) fuel--;
        set(level, pos, state.setValue(FUEL, fuel));
        if (fuel > 0) level.scheduleTick(pos, this, 20);
    }

    /** A second of hydrogen for every ship within {@code range} (also for the ice mines' docks). */
    public static void refuel(ServerLevel level, BlockPos pos, double range) {
        ShipyardData data = ShipyardData.get(level);
        for (Ship ship : data.all()) {
            Pose at = ship.pose();
            if (pos.distToCenterSqr(at.x(), at.y(), at.z()) < range * range) ShipPhysics.fill(level, data.body(level, ship), FILL, Content.HYDROGEN.get());
        }
    }

    /** Sets the reactor; when it starts or stops, the copper bulbs round it follow. */
    private static void set(ServerLevel level, BlockPos pos, BlockState state) {
        boolean lit = state.getValue(FUEL) > 0;
        boolean changed = state.getValue(LIT) != lit;
        level.setBlock(pos, state.setValue(LIT, lit), Block.UPDATE_ALL);
        if (changed) lights(level, pos, lit, VERTICAL);
    }

    /** Switches every copper bulb and ice saw within LIGHTS and {@code vertical} up and down, only in loaded chunks, skipping sections without one (also for the stations' consoles). */
    public static void lights(ServerLevel level, BlockPos pos, boolean lit, int vertical) {
        int y0 = pos.getY() - vertical, y1 = pos.getY() + vertical;
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int cx = (pos.getX() - LIGHTS) >> 4; cx <= (pos.getX() + LIGHTS) >> 4; cx++) {
            for (int cz = (pos.getZ() - LIGHTS) >> 4; cz <= (pos.getZ() + LIGHTS) >> 4; cz++) {
                if (!(level.getChunkSource().getChunkNow(cx, cz) instanceof LevelChunk chunk)) continue;
                for (int sy = level.getSectionIndex(y0); sy <= level.getSectionIndex(y1); sy++) {
                    if (sy < 0 || sy >= chunk.getSectionsCount()) continue;
                    LevelChunkSection section = chunk.getSection(sy);
                    if (section.hasOnlyAir() || !section.maybeHas(FusionReactorBlock::switched)) continue;
                    int by = level.getSectionYFromSectionIndex(sy) << 4;
                    for (int i = 0; i < 4096; i++) {
                        BlockState s = section.getBlockState(i & 15, i >> 8, (i >> 4) & 15);
                        if (!switched(s) || s.getValue(LIT) == lit) continue;
                        level.setBlock(at.set((cx << 4) + (i & 15), by + (i >> 8), (cz << 4) + ((i >> 4) & 15)), s.setValue(LIT, lit), Block.UPDATE_ALL);
                    }
                }
            }
        }
    }

    private static boolean switched(BlockState s) {
        return s.getBlock() instanceof CopperBulbBlock || s.is(Content.ICE_SAW.get());
    }
}
