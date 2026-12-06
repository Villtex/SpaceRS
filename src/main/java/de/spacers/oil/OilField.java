package de.spacers.oil;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

/**
 * An oil field (structure {@code spacers:oil_field}, Overworld; a structure so that {@code /locate} and the
 * cartographer's oil field map find it): a flat lens of crude oil in the rock at y −40…30, sealed (rock that touches a
 * cave or water stays rock), and above its middle a tar pool in a hollow with oil-soaked ground and dead bushes around
 * it that give it away; under the sea an oil slick on the water instead, and the sea floor soaked. Everything stays in the one chunk it starts in.
 */
public final class OilField extends Structure {
    public static final MapCodec<OilField> CODEC = simpleCodec(OilField::new);
    public static Supplier<StructureType<OilField>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** Largest half width of the lens: from the chunk's middle it stays inside the chunk. */
    static final int R = 7;

    OilField(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        ChunkPos chunk = ctx.chunkPos();
        int x = chunk.getMiddleBlockX(), z = chunk.getMiddleBlockZ(), y = -40 + ctx.random().nextInt(71);
        long seed = ctx.random().nextLong();
        int surface = ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
        int floor = ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, ctx.heightAccessor(), ctx.randomState());
        // under water only one in four: the slicks should stay a rare sight (user's wish 06.12.2026)
        if (floor < ctx.chunkGenerator().getSeaLevel() && ctx.random().nextInt(4) != 0) return Optional.empty();
        return Optional.of(new GenerationStub(new BlockPos(x, y, z), b -> b.addPiece(new Piece(x, y, z, surface, seed))));
    }

    /** The one piece: lens, tar pool and stained ground. Saves its middle, depth, surface height and seed. */
    public static final class Piece extends StructurePiece {
        private final int x, y, z;
        private final long seed;

        Piece(int x, int y, int z, int surface, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - 8, y - 4, z - 8, x + 7, Math.max(y + 4, surface + 1), z + 7));
            this.x = x;
            this.y = y;
            this.z = z;
            this.seed = seed;
        }

        public Piece(CompoundTag tag) {
            super(PIECE.get(), tag);
            x = tag.getIntOr("X", 0);
            y = tag.getIntOr("Y", 0);
            z = tag.getIntOr("Z", 0);
            seed = tag.getLongOr("Seed", 0);
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", x);
            tag.putInt("Y", y);
            tag.putInt("Z", z);
            tag.putLong("Seed", seed);
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource unused,
                                BoundingBox box, ChunkPos chunk, BlockPos reference) {
            RandomSource random = RandomSource.create(seed);
            BlockState oil = Content.CRUDE_OIL_BLOCK.get().defaultBlockState();
            double rx = 4 + random.nextInt(R - 3), rz = 4 + random.nextInt(R - 3), ry = 2 + random.nextInt(3);
            BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos(), n = new BlockPos.MutableBlockPos();
            for (int dx = -R; dx <= R; dx++)
                for (int dz = -R; dz <= R; dz++)
                    for (int dy = -4; dy <= 4; dy++) {
                        if (dx * dx / (rx * rx) + dy * dy / (ry * ry) + dz * dz / (rz * rz) > 1) continue;
                        if (!rock(level.getBlockState(p.set(x + dx, y + dy, z + dz)))) continue;
                        boolean sealed = true;
                        for (Direction d : Direction.values()) {
                            BlockState s = level.getBlockState(n.setWithOffset(p, d));
                            if (!rock(s) && !s.is(oil.getBlock())) sealed = false;
                        }
                        if (sealed) level.setBlock(p, oil, 2);
                    }
            int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
            if (sea(level, p.set(x, top, z))) {
                slick(level, random, p);
                stain(level, random, p); // the sea floor
            } else if (pool(level, oil, p, n)) stain(level, random, p);
        }

        /** Tar pool: a hollow over the middle, oil level with its lowest ground; none in water or on a steep slope. */
        private boolean pool(WorldGenLevel level, BlockState oil, BlockPos.MutableBlockPos p, BlockPos.MutableBlockPos n) {
            int level0 = Integer.MAX_VALUE, high = Integer.MIN_VALUE;
            for (int dx = -2; dx <= 2; dx++)
                for (int dz = -2; dz <= 2; dz++) {
                    if (!inPool(dx, dz)) continue;
                    int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x + dx, z + dz) - 1;
                    if (!level.getFluidState(p.set(x + dx, top, z + dz)).isEmpty()) return false;
                    level0 = Math.min(level0, top);
                    high = Math.max(high, top);
                }
            if (high - level0 > 6) return false;
            for (int dx = -2; dx <= 2; dx++)
                for (int dz = -2; dz <= 2; dz++) {
                    if (!inPool(dx, dz)) continue;
                    p.set(x + dx, level0, z + dz);
                    if (!ground(level, p, dx, dz)) continue;
                    int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, p.getX(), p.getZ()) - 1;
                    for (int ty = top; ty > level0; ty--) level.setBlock(n.set(p.getX(), ty, p.getZ()), Blocks.AIR.defaultBlockState(), 2);
                    level.setBlock(p, oil, 2);
                }
            return true;
        }

        /** Offshore: an oil slick on the water (or the sea ice) above the middle, closed out to 3.5 blocks, ragged out to 6. */
        private void slick(WorldGenLevel level, RandomSource random, BlockPos.MutableBlockPos p) {
            BlockState slick = Content.OIL_SLICK.get().defaultBlockState();
            for (int dx = -6; dx <= 6; dx++)
                for (int dz = -6; dz <= 6; dz++) {
                    double d = Math.sqrt(dx * dx + dz * dz);
                    if (d > 6 || d > 3.5 && random.nextDouble() > (6 - d) / 2.5) continue; // closed middle, ragged edge
                    int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x + dx, z + dz) - 1;
                    if (sea(level, p.set(x + dx, top, z + dz)) && level.isEmptyBlock(p.move(Direction.UP)))
                        level.setBlock(p, slick, 2);
                }
        }

        /** Oil-soaked ground around the pool, thinning out to 6 blocks away; the plants on it die. */
        private void stain(WorldGenLevel level, RandomSource random, BlockPos.MutableBlockPos p) {
            BlockState soaked = Content.OIL_SOAKED_DIRT.get().defaultBlockState();
            for (int dx = -6; dx <= 6; dx++)
                for (int dz = -6; dz <= 6; dz++) {
                    double d = Math.sqrt(dx * dx + dz * dz);
                    if (inPool(dx, dz) || d > 6 || random.nextDouble() > 1.1 - d / 6) continue;
                    int top = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x + dx, z + dz) - 1;
                    BlockState s = level.getBlockState(p.set(x + dx, top, z + dz));
                    if (!s.is(BlockTags.SUBSTRATE_OVERWORLD) && !s.is(BlockTags.SAND) && !s.is(Blocks.GRAVEL)) continue;
                    level.setBlock(p, soaked, 2);
                    BlockState above = level.getBlockState(p.move(Direction.UP));
                    if (!above.canBeReplaced() || !above.getFluidState().isEmpty()) continue;
                    level.setBlock(p, random.nextInt(6) == 0 ? Blocks.DEAD_BUSH.defaultBlockState() : Blocks.AIR.defaultBlockState(), 2);
                    if (!above.isAir() && level.getBlockState(p.move(Direction.UP)).canBeReplaced()) // top half of tall grass
                        level.setBlock(p, Blocks.AIR.defaultBlockState(), 2);
                }
        }

        /** Open or frozen sea: the slick lies on the water or on the ice. */
        private static boolean sea(WorldGenLevel level, BlockPos p) {
            return level.getFluidState(p).is(FluidTags.WATER) || level.getBlockState(p).is(BlockTags.ICE);
        }

        private static boolean rock(BlockState s) {
            return s.is(BlockTags.BASE_STONE_OVERWORLD);
        }

        /** Cells of the tar pool: a round patch five across. */
        private static boolean inPool(int dx, int dz) {
            return dx * dx + dz * dz <= 5;
        }

        /** Solid ground below and solid on every side that is not pool. */
        private static boolean ground(WorldGenLevel level, BlockPos p, int dx, int dz) {
            if (!level.getBlockState(p.below()).isSolid()) return false;
            for (Direction d : Direction.Plane.HORIZONTAL)
                if (!inPool(dx + d.getStepX(), dz + d.getStepZ()) && !level.getBlockState(p.relative(d)).isSolid()) return false;
            return true;
        }
    }
}
