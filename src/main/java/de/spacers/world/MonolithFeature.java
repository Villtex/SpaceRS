package de.spacers.world;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * Feature {@code spacers:phobos_monolith}: the one monolith east of Stickney (docs/planeten/phobos.md, decision 4).
 * The shape is a pure function of the offset from the centre, so every chunk writes its own part and the parts fit.
 */
public record MonolithFeature() implements Feature {
    public static final MapCodec<MonolithFeature> CODEC = MapCodec.unit(new MonolithFeature());
    static final int CX = -420, CZ = 140, HEIGHT = 12, SUNK = 3, RUBBLE = 4;

    @Override
    public MapCodec<MonolithFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        ChunkPos chunk = ChunkPos.containing(origin);
        int x0 = chunk.getMinBlockX(), z0 = chunk.getMinBlockZ();
        if (x0 + 15 < CX - RUBBLE - 2 || x0 > CX + RUBBLE + 2 || z0 + 15 < CZ - RUBBLE - 2 || z0 > CZ + RUBBLE + 2) return false;
        // ground level from the density function with the world's seed, not from the chunk, so all parts agree
        int ground = (int) Math.floor(level.getLevel().getChunkSource().randomState().sampleBlockValueUncached(PhobosDensity.PHOBOS_HEIGHT, CX, 0, CZ));
        BlockState stone = Content.MOON_STONE.get().defaultBlockState(), dust = Content.PHOBOS_BLUE_DUST.get().defaultBlockState();
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int x = Math.max(x0, CX - RUBBLE - 2); x <= Math.min(x0 + 15, CX + RUBBLE + 2); x++) {
            for (int z = Math.max(z0, CZ - RUBBLE - 2); z <= Math.min(z0 + 15, CZ + RUBBLE + 2); z++) {
                int dx = x - CX, dz = z - CZ;
                for (int h = -SUNK; h < HEIGHT; h++) {
                    if (inside(dx, dz, h)) level.setBlock(at.set(x, ground + h, z), stone, 2);
                }
                if (dx * dx + dz * dz <= RUBBLE * RUBBLE && !inside(dx, dz, 0)) level.setBlock(at.set(x, ground, z), dust, 2);
            }
        }
        return true;
    }

    /** Upright, irregular block: 6 x 5 at the foot, narrowing upwards, top leaning to the east. */
    static boolean inside(int dx, int dz, int h) {
        double s = 1 - 0.07 * h;
        double lean = h > 6 ? (h - 6) * 0.3 : 0;
        double a = 3 * s, b = 2.5 * s;
        double ex = (dx - lean) / a, ez = dz / b;
        int notch = (dx * 7 + dz * 13 + h * 5) & 7; // fixed pseudo-noise, nibbles the edge
        return ex * ex + ez * ez <= (notch == 0 ? 0.6 : 1.0);
    }
}
