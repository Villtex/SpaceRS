package de.spacers.world;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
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
 * Sonar (docs/planeten/europa-bohrstation.md): a click spends {@link #PING} FE and names the {@link #ECHOES} nearest vent fields
 * on Europa's sea floor, with a string of lights in the water towards each, and the lair of the vent kraken.
 */
public class SonarBlock extends Block implements EntityBlock {
    static final int PING = 2_000, ECHOES = 3;
    /** Vent field cells searched in each direction. */
    private static final int CELLS = 4;

    public SonarBlock(Properties p) {
        super(p);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new StationMachineBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (!(world instanceof ServerLevel level) || !(level.getBlockEntity(pos) instanceof StationMachineBlockEntity be)) return InteractionResult.SUCCESS;
        if (level.dimension() != Europa.DIMENSION) {
            player.sendOverlayMessage(Component.translatable("block.spacers.sonar.silent"));
        } else if (!be.use(PING)) {
            player.sendOverlayMessage(Component.translatable("block.spacers.sonar.dead", be.stored(), PING));
        } else {
            level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.BLOCKS, 3, 0.5f);
            double lx = EuropaTerrain.LAIR_X - pos.getX(), lz = EuropaTerrain.LAIR_Z - pos.getZ();
            player.sendSystemMessage(Component.translatable("block.spacers.sonar.lair", (int) Math.hypot(lx, lz), Component.translatable("direction.spacers." + octant(lx, lz)),
                    EuropaTerrain.LAIR_X, EuropaTerrain.LAIR_Z));
            for (EuropaTerrain.VentField f : nearest(pos.getX(), pos.getZ(), EuropaDensity.salt(level.getChunkSource().randomState()))) {
                double dx = f.x() - pos.getX(), dz = f.z() - pos.getZ(), far = Math.hypot(dx, dz);
                player.sendSystemMessage(Component.translatable("block.spacers.sonar.echo", (int) far, Component.translatable("direction.spacers." + octant(dx, dz)), (int) f.x(), (int) f.z()));
                for (int i = 3; i < 20; i++)
                    level.sendParticles(ParticleTypes.END_ROD, pos.getX() + 0.5 + dx / far * i, pos.getY() - 2, pos.getZ() + 0.5 + dz / far * i, 1, 0, 0, 0, 0);
            }
        }
        return InteractionResult.SUCCESS;
    }

    static List<EuropaTerrain.VentField> nearest(int x, int z, long salt) {
        List<EuropaTerrain.VentField> all = new ArrayList<>();
        int cx = Math.floorDiv(x, EuropaTerrain.FIELD_CELL), cz = Math.floorDiv(z, EuropaTerrain.FIELD_CELL);
        for (int i = cx - CELLS; i <= cx + CELLS; i++) {
            for (int k = cz - CELLS; k <= cz + CELLS; k++) {
                EuropaTerrain.VentField f = EuropaTerrain.ventField(i, k, salt);
                if (f != null) all.add(f);
            }
        }
        all.sort(Comparator.comparingDouble(f -> Math.hypot(f.x() - x, f.z() - z)));
        return all.subList(0, Math.min(ECHOES, all.size()));
    }

    /** 0 east, 1 south-east, 2 south ... 7 north-east. */
    static int octant(double dx, double dz) {
        return Math.floorMod((int) Math.round(Math.atan2(dz, dx) / (Math.PI / 4)), 8);
    }
}
