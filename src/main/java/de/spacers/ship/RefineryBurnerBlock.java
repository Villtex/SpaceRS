package de.spacers.ship;

import de.spacers.Content;
import de.spacers.world.Jupiter;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Burner of the gas refinery in the Great Red Spot (docs/planeten/jupiter-bauwerke.md, Teil 13y2): a fuel bucket lights
 * it for about two minutes (FUEL levels of about half a minute, at most MAX). While it burns, in Jupiter, it fills the
 * tanks of every ship within RANGE with hydrogen and now and then drops helium-3 into a container next to it; the dead
 * campfires round it light up with it. Cannot be broken or taken: there is only one.
 */
public class RefineryBurnerBlock extends Block {
    static final int MAX = 15;
    public static final IntegerProperty FUEL = IntegerProperty.create("fuel", 0, MAX);
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    /** Levels a fuel bucket adds; chance per second that a level burns away (about 30 s each). */
    static final int BUCKET = 4;
    static final double BURN = 1 / 30.0;
    /** Ships within this many blocks get FILL mB of hydrogen a second; helium-3 comes at HELIUM3 a second. */
    static final double RANGE = 40, HELIUM3 = 1 / 30.0;
    static final int FILL = 50;

    public RefineryBurnerBlock(Properties p) {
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
        if (!stack.is(Content.FUEL_BUCKET.get())) return InteractionResult.TRY_WITH_EMPTY_HAND;
        if (state.getValue(FUEL) > MAX - BUCKET) return InteractionResult.FAIL;
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        if (!player.getAbilities().instabuild) player.setItemInHand(hand, new ItemStack(Items.BUCKET));
        level.playSound(null, pos, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1, 0.8f);
        set(server, pos, state.setValue(FUEL, state.getValue(FUEL) + BUCKET));
        server.scheduleTick(pos, this, 20);
        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int fuel = state.getValue(FUEL);
        if (fuel == 0) return;
        if (level.dimension() == Jupiter.DIMENSION) {
            ShipyardData data = ShipyardData.get(level);
            for (Ship ship : data.all()) {
                Pose at = ship.pose();
                if (pos.distToCenterSqr(at.x(), at.y(), at.z()) < RANGE * RANGE) {
                    ShipPhysics.fill(level, data.body(level, ship), FILL, Content.HYDROGEN.get());
                }
            }
            if (random.nextDouble() < HELIUM3) GasScoop.store(level, pos, Content.HELIUM3.get());
        }
        if (random.nextDouble() < BURN) fuel--;
        set(level, pos, state.setValue(FUEL, fuel));
        if (fuel > 0) level.scheduleTick(pos, this, 20);
    }

    /** The burner and the campfires round it lit while there is fuel. */
    private static void set(ServerLevel level, BlockPos pos, BlockState state) {
        boolean lit = state.getValue(FUEL) > 0;
        level.setBlock(pos, state.setValue(LIT, lit), Block.UPDATE_ALL);
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-1, 0, -1), pos.offset(1, 0, 1))) {
            BlockState s = level.getBlockState(p);
            if (s.getBlock() instanceof CampfireBlock && s.getValue(CampfireBlock.LIT) != lit) level.setBlock(p, s.setValue(CampfireBlock.LIT, lit), Block.UPDATE_ALL);
        }
    }
}
