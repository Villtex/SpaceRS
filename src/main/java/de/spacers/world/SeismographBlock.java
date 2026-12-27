package de.spacers.world;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Seismograph (docs/planeten/io-vulkanwarte.md): a click spends {@link #READ} FE and names the {@link #SHOWN} eruptions that come next
 * round here, on Io or Venus, with time, distance and direction; on Triton it draws the line that Neptune's son calls into the ice. Eruptions follow from the game time, so it only has to work them out.
 */
public class SeismographBlock extends Block implements EntityBlock {
    static final int READ = 500, SHOWN = 3;
    /** Eruptions further off than this are left out; Io's volcanoes are looked for in steps no wider than a cell of {@link IoTerrain#paterae}. */
    private static final int REACH = 2_500, STEP = 900;

    /** An eruption at x, z in so many ticks; 0 = now. */
    record Quake(double x, double z, long ticks) {}

    public SeismographBlock(Properties p) {
        super(p);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new StationMachineBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (!(world instanceof ServerLevel level) || !(level.getBlockEntity(pos) instanceof StationMachineBlockEntity be)) return InteractionResult.SUCCESS;
        if (level.dimension() == Triton.DIMENSION) { // no eruption, but somebody blows into the ice (mob/SeaSon); it needs no power for that one line
            int dx = TritonTerrain.HORN_X - pos.getX(), dz = TritonTerrain.HORN_Z - pos.getZ();
            player.sendSystemMessage(Component.translatable("block.spacers.seismograph.horn", (int) Math.hypot(dx, dz), Component.translatable("direction.spacers." + SonarBlock.octant(dx, dz)), TritonTerrain.HORN_X, TritonTerrain.HORN_Z));
        } else if (level.dimension() != IoVolcanoes.IO && level.dimension() != VenusVolcanoes.VENUS) {
            player.sendOverlayMessage(Component.translatable("block.spacers.seismograph.silent"));
        } else if (!be.use(READ)) {
            player.sendOverlayMessage(Component.translatable("block.spacers.sonar.dead", be.stored(), READ));
        } else {
            level.playSound(null, pos, Content.SEISMIC_STATION_SOUND.get(), SoundSource.BLOCKS, 0.6f, 1.6f);
            List<Quake> next = next(level, pos);
            if (next.isEmpty()) player.sendOverlayMessage(Component.translatable("block.spacers.seismograph.none", REACH));
            for (Quake q : next) {
                double dx = q.x - pos.getX(), dz = q.z - pos.getZ();
                String when = String.format("%d:%02d", q.ticks / 1_200, q.ticks / 20 % 60);
                player.sendSystemMessage(Component.translatable("block.spacers.seismograph." + (q.ticks == 0 ? "now" : "next"), when, (int) Math.hypot(dx, dz),
                        Component.translatable("direction.spacers." + SonarBlock.octant(dx, dz)), (int) q.x, (int) q.z));
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static List<Quake> next(ServerLevel level, BlockPos pos) {
        long time = level.getGameTime();
        Stream<Quake> all;
        if (level.dimension() == IoVolcanoes.IO) {
            all = paterae(pos.getX(), pos.getZ(), JovianDensity.ioSalt(level.getChunkSource().randomState())).stream().map(p -> new Quake(p.x(), p.z(), p.next(time)));
        } else {
            all = VenusTerrain.vents(pos.getX(), pos.getZ(), VenusDensity.salt(level.getChunkSource().randomState())).stream()
                    .map(v -> new Quake(v.x(), v.z(), VenusVolcanoes.next(v, time)));
        }
        return all.filter(q -> Math.hypot(q.x - pos.getX(), q.z - pos.getZ()) <= REACH).sorted(Comparator.comparingLong(Quake::ticks)).limit(SHOWN).toList();
    }

    /** Io's erupting paterae round a place. */
    static Set<IoTerrain.Patera> paterae(int x, int z, long salt) {
        Set<IoTerrain.Patera> out = new HashSet<>();
        for (int dx = -2 * STEP; dx <= 2 * STEP; dx += STEP)
            for (int dz = -2 * STEP; dz <= 2 * STEP; dz += STEP)
                for (IoTerrain.Patera p : IoTerrain.paterae(x + dx, z + dz, salt)) if (p.erupts()) out.add(p);
        return out;
    }
}
