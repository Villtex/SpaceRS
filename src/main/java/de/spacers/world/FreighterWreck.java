package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.FreighterWreckLayout.Art;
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
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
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
 * Structure {@code spacers:freighter_wreck}: the stranded freighter on Phobos and Deimos (docs/planeten/phobos-wrack.md).
 * One piece stores only seed and impact point; {@link FreighterWreckLayout} gives every cell, each chunk writes its own.
 */
public final class FreighterWreck extends Structure {
    public static final MapCodec<FreighterWreck> CODEC = simpleCodec(FreighterWreck::new);
    public static Supplier<StructureType<FreighterWreck>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    static final ResourceKey<LootTable> CAPTAIN = loot("chests/freighter_captain"), CARGO = loot("chests/freighter_cargo");
    static final int CRATER_R = 7, DOWN = 16, UP = 34;

    FreighterWreck(StructureSettings settings) {
        super(settings);
    }

    private static ResourceKey<LootTable> loot(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, path));
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        ChunkPos chunk = ctx.chunkPos();
        int x = chunk.getMiddleBlockX(), z = chunk.getMiddleBlockZ();
        int surface = ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
        long seed = ctx.seed() ^ chunk.pack() * 0x9E3779B97F4A7C15L;
        return Optional.of(new GenerationStub(new BlockPos(x, surface, z), b -> b.addPiece(new Piece(x, surface, z, seed))));
    }

    /** The one piece: the whole wreck. Saves the impact point and seed; the plan is rebuilt from the seed. */
    public static final class Piece extends StructurePiece {
        private final int x, surface, z;
        private final long seed;
        private final FreighterWreckLayout plan;

        Piece(int x, int surface, int z, long seed) {
            super(PIECE.get(), 0, box(x, surface, z));
            this.x = x;
            this.surface = surface;
            this.z = z;
            this.seed = seed;
            this.plan = new FreighterWreckLayout(seed);
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Surface", 0), tag.getIntOr("Z", 0), tag.getLongOr("Seed", 0));
        }

        private static BoundingBox box(int x, int surface, int z) {
            int r = FreighterWreckLayout.REACH;
            return new BoundingBox(x - r, surface - DOWN, z - r, x + r, surface + UP, z + r);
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
            // the chunk's columns that lie in the wreck's box
            int x0 = Math.max(box.minX(), this.boundingBox.minX()), x1 = Math.min(box.maxX(), this.boundingBox.maxX());
            int z0 = Math.max(box.minZ(), this.boundingBox.minZ()), z1 = Math.min(box.maxZ(), this.boundingBox.maxZ());
            if (x0 > x1 || z0 > z1) return;
            int w = z1 - z0 + 1;
            // ground before anything is written: the heightmap follows our own blocks
            int[] ground = new int[(x1 - x0 + 1) * w];
            for (int xx = x0; xx <= x1; xx++) {
                for (int zz = z0; zz <= z1; zz++) ground[(xx - x0) * w + zz - z0] = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, xx, zz);
            }
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            BlockState air = Blocks.AIR.defaultBlockState();
            // 1. crater with a burnt bed and a dusty rim, 2. drag mark and parts on the ground, 3. the ship
            for (int xx = x0; xx <= x1; xx++) {
                for (int zz = z0; zz <= z1; zz++) {
                    int dx = xx - this.x, dz = zz - this.z, g = ground[(xx - x0) * w + zz - z0];
                    double r = Math.sqrt(dx * dx + dz * dz);
                    if (r > CRATER_R + 3) continue;
                    if (r <= CRATER_R) {
                        int bottom = this.surface - (int) Math.round(4 * (1 - r * r / (CRATER_R * CRATER_R)));
                        if (bottom <= g - 1) {
                            for (int y = bottom; y < g; y++) put(level, box, at.set(xx, y, zz), air);
                            put(level, box, at.set(xx, bottom - 1, zz), (Mth.getSeed(xx, 0, zz) & 3) == 0 ? Blocks.BASALT.defaultBlockState() : Blocks.BLACKSTONE.defaultBlockState());
                        }
                    } else if (r <= CRATER_R + 1.5) {
                        put(level, box, at.set(xx, g - 1, zz), (Mth.getSeed(xx, 1, zz) & 1) == 0 ? Blocks.BASALT.defaultBlockState() : Blocks.BLACKSTONE.defaultBlockState());
                    } else if ((Mth.getSeed(xx, 2, zz) & 3) == 0) {
                        // thrown-up dust, red or blue by the cell
                        put(level, box, at.set(xx, g, zz), (Mth.getSeed(xx, 3, zz) & 1) == 0 ? Content.PHOBOS_DUST.get().defaultBlockState() : Content.PHOBOS_BLUE_DUST.get().defaultBlockState());
                    }
                }
            }
            for (int xx = x0; xx <= x1; xx++) {
                for (int zz = z0; zz <= z1; zz++) {
                    int dx = xx - this.x, dz = zz - this.z, g = ground[(xx - x0) * w + zz - z0];
                    for (int dy = 0; dy <= 1; dy++) {
                        Art a = this.plan.flat(dx, dy, dz);
                        if (a == Art.NONE) continue;
                        if (a == Art.AIR) put(level, box, at.set(xx, g - 1, zz), air); // the groove
                        else put(level, box, at.set(xx, g + dy, zz), state(a, 0, 0, 0));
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
                        if (a == Art.CHEST_CAPTAIN || a == Art.CHEST_CARGO) {
                            createChest(level, box, RandomSource.create(Mth.getSeed(at)), at.immutable(), a == Art.CHEST_CAPTAIN ? CAPTAIN : CARGO,
                                    Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.NORTH));
                        } else {
                            put(level, box, at, state(a, dx, dy, dz));
                        }
                    }
                }
            }
        }

        private static void put(WorldGenLevel level, BoundingBox box, BlockPos pos, BlockState state) {
            if (box.isInside(pos)) level.setBlock(pos, state, Block.UPDATE_CLIENTS);
        }

        /** The block for a plan cell. Bars connect to every neighbouring cell of the plan, because no neighbour updates run here. */
        private BlockState state(Art a, int dx, int dy, int dz) {
            return switch (a) {
                case HULL, DEBRIS_HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case EDGE -> Blocks.CONCRETE.gray().defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case WING -> Blocks.STAINED_GLASS.blue().defaultBlockState();
                case BARS -> bars(dx, dy, dz);
                case DEBRIS_BARS -> Blocks.IRON_BARS.defaultBlockState();
                case CHAIN -> Blocks.IRON_CHAIN.defaultBlockState();
                case BARREL, DEBRIS_BARREL -> Blocks.BARREL.defaultBlockState();
                case TRAPDOOR -> Blocks.IRON_TRAPDOOR.defaultBlockState().setValue(TrapDoorBlock.OPEN, true);
                case NOZZLE -> Blocks.BLAST_FURNACE.defaultBlockState();
                case GLOW -> Blocks.SHROOMLIGHT.defaultBlockState();
                default -> Blocks.AIR.defaultBlockState();
            };
        }

        private BlockState bars(int dx, int dy, int dz) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                Art n = this.plan.block(dx + d.getStepX(), dy, dz + d.getStepZ());
                if (n != Art.NONE && n != Art.AIR) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }
    }
}
