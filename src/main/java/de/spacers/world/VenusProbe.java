package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.VenusProbeLayout.Art;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CopperBulbBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.storage.loot.LootTable;

/**
 * Structure {@code spacers:venus_probe}: a melted landing capsule on the Venus plains (docs/planeten/venus-bauwerke.md,
 * Teil 13r). One piece stores only seed and anchor; {@link VenusProbeLayout} gives every cell, each chunk writes its own.
 */
public final class VenusProbe extends Structure {
    public static final MapCodec<VenusProbe> CODEC = simpleCodec(VenusProbe::new);
    public static Supplier<StructureType<VenusProbe>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    static final ResourceKey<LootTable> LOOT = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/venus_probe"));
    static final int DOWN = 6, UP = 12;
    /** Ground sampled this far out (about the landing ring); more height difference than STEEP there is a cliff. */
    static final int FOOT = 4, STEEP = 4;

    VenusProbe(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        ChunkPos chunk = ctx.chunkPos();
        int x = chunk.getMiddleBlockX(), z = chunk.getMiddleBlockZ();
        int surface = surface(ctx, x, z), low = surface, high = surface;
        // on a slope the capsule rests on the lowest ground under it (dug in uphill, never floating); not on a cliff
        for (Direction d : Direction.Plane.HORIZONTAL) {
            int h = surface(ctx, x + FOOT * d.getStepX(), z + FOOT * d.getStepZ());
            low = Math.min(low, h);
            high = Math.max(high, h);
        }
        if (high - low > STEEP) return Optional.empty();
        int anchor = low;
        // not on a lava lake
        if (!ctx.chunkGenerator().getBaseColumn(x, z, ctx.heightAccessor(), ctx.randomState()).getBlock(surface - 1).getFluidState().isEmpty()) {
            return Optional.empty();
        }
        long seed = ctx.seed() ^ chunk.pack() * 0x9E3779B97F4A7C15L;
        return Optional.of(new GenerationStub(new BlockPos(x, anchor, z), b -> b.addPiece(new Piece(x, anchor, z, seed))));
    }

    private static int surface(GenerationContext ctx, int x, int z) {
        return ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
    }

    /** The one piece: capsule and its ground pieces. */
    public static final class Piece extends StructurePiece {
        private final int x, surface, z;
        private final long seed;
        private final VenusProbeLayout plan;

        Piece(int x, int surface, int z, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - VenusProbeLayout.REACH, surface - DOWN, z - VenusProbeLayout.REACH,
                    x + VenusProbeLayout.REACH, surface + UP, z + VenusProbeLayout.REACH));
            this.x = x;
            this.surface = surface;
            this.z = z;
            this.seed = seed;
            this.plan = new VenusProbeLayout(seed);
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Surface", 0), tag.getIntOr("Z", 0), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", this.x);
            tag.putInt("Surface", this.surface);
            tag.putInt("Z", this.z);
            tag.putLong("Seed", this.seed);
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            int x0 = Math.max(box.minX(), this.boundingBox.minX()), x1 = Math.min(box.maxX(), this.boundingBox.maxX());
            int z0 = Math.max(box.minZ(), this.boundingBox.minZ()), z1 = Math.min(box.maxZ(), this.boundingBox.maxZ());
            if (x0 > x1 || z0 > z1) return;
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            // ground pieces first, on the local ground (before the capsule changes the heightmap)
            for (int xx = x0; xx <= x1; xx++) {
                for (int zz = z0; zz <= z1; zz++) {
                    int dx = xx - this.x, dz = zz - this.z, g = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, xx, zz);
                    for (int dy = -1; dy <= 0; dy++) {
                        Art a = this.plan.flat(dx, dy, dz);
                        if (a != Art.NONE) put(level, box, at.set(xx, g + dy, zz), state(a, xx, zz));
                    }
                }
            }
            for (int xx = x0; xx <= x1; xx++) {
                for (int zz = z0; zz <= z1; zz++) {
                    int dx = xx - this.x, dz = zz - this.z;
                    for (int dy = -DOWN; dy <= UP; dy++) {
                        Art a = this.plan.block(dx, dy, dz);
                        if (a == Art.NONE) continue;
                        at.set(xx, this.surface + dy, zz);
                        if (a == Art.CHEST) {
                            createChest(level, box, RandomSource.create(Mth.getSeed(at)), at.immutable(), LOOT,
                                    Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.NORTH));
                        } else {
                            put(level, box, at, state(a, xx, zz));
                        }
                    }
                }
            }
        }

        private static void put(WorldGenLevel level, BoundingBox box, BlockPos pos, BlockState state) {
            if (box.isInside(pos)) level.setBlock(pos, state, Block.UPDATE_CLIENTS);
        }

        private static BlockState state(Art a, int x, int z) {
            return switch (a) {
                case HULL -> Blocks.CUT_COPPER.waxed().exposed().defaultBlockState();
                case BAND -> Blocks.CHISELED_COPPER.waxed().exposed().defaultBlockState();
                case MELT -> Blocks.MAGMA_BLOCK.defaultBlockState();
                case BASALT -> Content.VENUS_BASALT.get().defaultBlockState();
                case RING -> Blocks.POLISHED_TUFF.defaultBlockState();
                case FRAME -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case MAST -> Blocks.IRON_BARS.defaultBlockState();
                case DISH -> Blocks.CUT_COPPER.waxed().exposed().defaultBlockState();
                case LIGHT -> Blocks.COPPER_BULB.waxed().exposed().defaultBlockState().setValue(CopperBulbBlock.LIT, true);
                case SHIELD -> Content.HEAT_SHIELD.get().defaultBlockState();
                case CHUTE -> Blocks.CARPET.white().defaultBlockState();
                case FOLD -> Blocks.WOOL.white().defaultBlockState();
                case LINE -> Blocks.CARPET.lightGray().defaultBlockState();
                case DEBRIS -> (Mth.getSeed(x, 9, z) & 1) == 0 ? Blocks.CUT_COPPER_SLAB.waxed().exposed().defaultBlockState()
                        : Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState();
                default -> Blocks.AIR.defaultBlockState();
            };
        }
    }
}
