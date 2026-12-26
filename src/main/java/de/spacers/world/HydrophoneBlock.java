package de.spacers.world;

import java.util.Comparator;
import java.util.List;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * The hydrophone in the lowest sphere of the station in Neptune's drift ice (docs/planeten/neptun-bauwerke.md): with power its needle points at the nearest
 * thing that lives within {@link #HEARS} blocks and it clicks the faster the nearer that is; a click on it names what it hears.
 */
public class HydrophoneBlock extends Block implements EntityBlock {
    /** Which way the needle points, in eighths of a turn from the east over the south; 8 lies still. */
    public static final IntegerProperty NEEDLE = IntegerProperty.create("needle", 0, 8);
    static final int STILL = 8;
    /** Blocks it hears; FE a second; how many it tells apart. */
    static final double HEARS = 200;
    static final int USE = 50, VOICES = 4;

    public HydrophoneBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(NEEDLE, STILL));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(NEEDLE);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new StationMachineBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide() || type != Content.STATION_MACHINE_BE.get() ? null : (world, pos, s, be) -> tick((ServerLevel) world, pos, s, (StationMachineBlockEntity) be);
    }

    private static void tick(ServerLevel level, BlockPos pos, BlockState state, StationMachineBlockEntity be) {
        long time = level.getGameTime();
        if (time % 20 != 0) return;
        List<LivingEntity> heard = be.use(USE) ? heard(level, pos) : List.of();
        int needle = STILL;
        if (!heard.isEmpty()) {
            Vec3 d = heard.getFirst().position().subtract(Vec3.atCenterOf(pos));
            needle = SonarBlock.octant(d.x, d.z);
            if (time / 20 % (1 + (int) (d.length() / 40)) == 0) level.playSound(null, pos, SoundEvents.SCULK_CLICKING, SoundSource.BLOCKS, 0.7f, 1.4f - (float) (d.length() / HEARS));
        }
        if (state.getValue(NEEDLE) != needle) level.setBlock(pos, state.setValue(NEEDLE, needle), Block.UPDATE_CLIENTS);
    }

    /** What lives out there, the nearest first; not whoever is in the station. */
    static List<LivingEntity> heard(ServerLevel level, BlockPos pos) {
        Vec3 at = Vec3.atCenterOf(pos);
        List<LivingEntity> all = level.getEntitiesOfClass(LivingEntity.class, new AABB(pos).inflate(HEARS), e -> e.isAlive() && !e.isSpectator() && !e.isInvisible()
                && e.distanceToSqr(at) < HEARS * HEARS && !(level.dimension() == Neptune.DIMENSION && DriftStationLayout.dry(e.getX(), e.getY(), e.getZ())));
        all.sort(Comparator.comparingDouble(e -> e.distanceToSqr(at)));
        return all;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (!(world instanceof ServerLevel level) || !(level.getBlockEntity(pos) instanceof StationMachineBlockEntity be)) return InteractionResult.SUCCESS;
        if (be.stored() < USE) {
            player.sendOverlayMessage(Component.translatable("block.spacers.hydrophone.dead"));
            return InteractionResult.SUCCESS;
        }
        List<LivingEntity> heard = heard(level, pos);
        heard.remove(player);
        if (heard.isEmpty()) player.sendOverlayMessage(Component.translatable("block.spacers.hydrophone.nothing"));
        for (LivingEntity e : heard.subList(0, Math.min(VOICES, heard.size()))) {
            Vec3 d = e.position().subtract(Vec3.atCenterOf(pos));
            player.sendSystemMessage(Component.translatable("block.spacers.hydrophone.heard", e.getType().getDescription(), (int) d.length(),
                    Component.translatable("direction.spacers." + SonarBlock.octant(d.x, d.z)), Component.translatable("block.spacers.hydrophone." + (d.y > 12 ? "above" : d.y < -12 ? "below" : "level"))));
        }
        return InteractionResult.SUCCESS;
    }
}
