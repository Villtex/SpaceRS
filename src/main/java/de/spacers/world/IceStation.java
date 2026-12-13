package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.world.IceStationLayout.Kind;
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
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.storage.loot.LootTable;

/**
 * Structure {@code spacers:ice_station}: the abandoned ice station at the rim of a polar crater on Mercury
 * (docs/planeten/merkur-station.md). The start looks near the chunk for the steepest climb out of a polar crater floor;
 * the shaft goes on the floor, the module up the slope. One piece stores shaft, uphill direction, rise and seed;
 * {@link IceStationLayout} gives every cell, each chunk writes its own.
 */
public final class IceStation extends Structure {
    public static final MapCodec<IceStation> CODEC = simpleCodec(IceStation::new);
    public static Supplier<StructureType<IceStation>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    static final ResourceKey<LootTable> SUPPLIES = loot("chests/ice_station_supplies"), TOOLS = loot("chests/ice_station_tools");
    /** Footings reach at most this far down. */
    static final int FOOTING = 24;

    IceStation(StructureSettings settings) {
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
        int cx = chunk.getMiddleBlockX(), cz = chunk.getMiddleBlockZ();
        if (Math.abs(cz) < MercuryTerrain.POLE) return Optional.empty();
        RandomState rs = ctx.randomState();
        // the steepest climb (of 8 directions) out of a polar crater floor near the chunk: shaft at its foot, module up the slope
        int bestX = 0, bestZ = 0, sx = 0, sz = 0;
        double best = Double.NEGATIVE_INFINITY;
        for (int x = cx - 24; x <= cx + 24; x += 6) {
            for (int z = cz - 24; z <= cz + 24; z += 6) {
                if (Math.round(rs.sampleBlockValueUncached(MercuryDensity.MERCURY_REGION, x, 0, z) * 10) != MercuryTerrain.POLAR) continue;
                double h = height(rs, x, z);
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        if (dx == 0 && dz == 0) continue;
                        int step = dx != 0 && dz != 0 ? 13 : 18; // about 18 blocks either way
                        double climb = height(rs, x + step * dx, z + step * dz) - h;
                        if (climb > best) {
                            best = climb;
                            bestX = x;
                            bestZ = z;
                            sx = dx;
                            sz = dz;
                        }
                    }
                }
            }
        }
        if (best == Double.NEGATIVE_INFINITY) return Optional.empty();
        long seed = ctx.seed() ^ chunk.pack() * 0x9E3779B97F4A7C15L;
        // diagonally: the module faces one of the two neighbouring directions and the arm is sheared towards the other
        boolean alongX = sz == 0 || sx != 0 && (seed & 4) == 0;
        Direction up = alongX ? (sx > 0 ? Direction.EAST : Direction.WEST) : (sz > 0 ? Direction.SOUTH : Direction.NORTH);
        Direction side = up.getClockWise();
        int across = sx * side.getStepX() + sz * side.getStepZ(); // -1, 0 or 1 in world terms
        int shear = new IceStationLayout(seed, 0, 0).mirror ? -across : across;
        int floor = surface(ctx, bestX, bestZ), off = across * (IceStationLayout.MODULE - 1);
        int rise = surface(ctx, bestX + 21 * up.getStepX() + off * side.getStepX(), bestZ + 21 * up.getStepZ() + off * side.getStepZ()) - floor;
        int x = bestX, z = bestZ;
        return Optional.of(new GenerationStub(new BlockPos(x, floor, z), b -> b.addPiece(new Piece(x, floor, z, up, rise, shear, seed))));
    }

    private static double height(RandomState rs, int x, int z) {
        return rs.sampleBlockValueUncached(MercuryDensity.MERCURY_HEIGHT, x, 0, z);
    }

    private static int surface(GenerationContext ctx, int x, int z) {
        return ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
    }

    /** The one piece: the whole station. */
    public static final class Piece extends StructurePiece {
        private final int x, floor, z, rise, shear;
        private final long seed;
        /** Uphill (local +u) and local +v. */
        private final Direction up, side;
        private final IceStationLayout plan;

        Piece(int x, int floor, int z, Direction up, int rise, int shear, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - IceStationLayout.REACH, floor - IceStationLayout.DOWN - FOOTING, z - IceStationLayout.REACH,
                    x + IceStationLayout.REACH, floor + IceStationLayout.UP, z + IceStationLayout.REACH));
            this.x = x;
            this.floor = floor;
            this.z = z;
            this.up = up;
            this.side = up.getClockWise();
            this.rise = rise;
            this.shear = shear;
            this.seed = seed;
            this.plan = new IceStationLayout(seed, rise, shear);
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Floor", 0), tag.getIntOr("Z", 0), Direction.from2DDataValue(tag.getIntOr("Up", 0)),
                    tag.getIntOr("Rise", 0), tag.getIntOr("Shear", 0), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", this.x);
            tag.putInt("Floor", this.floor);
            tag.putInt("Z", this.z);
            tag.putInt("Up", this.up.get2DDataValue());
            tag.putInt("Rise", this.rise);
            tag.putInt("Shear", this.shear);
            tag.putLong("Seed", this.seed);
        }

        private int u(int dx, int dz) {
            return dx * this.up.getStepX() + dz * this.up.getStepZ();
        }

        private int v(int dx, int dz) {
            return dx * this.side.getStepX() + dz * this.side.getStepZ();
        }

        private Kind at(int dx, int dy, int dz) {
            return this.plan.kind(u(dx, dz), dy, v(dx, dz));
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            int x0 = Math.max(box.minX(), this.boundingBox.minX()), x1 = Math.min(box.maxX(), this.boundingBox.maxX());
            int z0 = Math.max(box.minZ(), this.boundingBox.minZ()), z1 = Math.min(box.maxZ(), this.boundingBox.maxZ());
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            for (int xx = x0; xx <= x1; xx++) {
                for (int zz = z0; zz <= z1; zz++) {
                    int dx = xx - this.x, dz = zz - this.z, u = u(dx, dz), v = v(dx, dz);
                    // ground pieces first, on the ground as it was
                    Kind g = this.plan.ground(u, v);
                    if (g != Kind.NONE) put(level, box, at.set(xx, level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, xx, zz), zz), state(g, dx, 0, dz));
                    for (int dy = IceStationLayout.UP; dy >= -IceStationLayout.DOWN; dy--) {
                        Kind k = this.plan.kind(u, dy, v);
                        if (k == Kind.NONE) continue;
                        at.set(xx, this.floor + dy, zz);
                        if (k == Kind.CHEST_SUPPLIES || k == Kind.CHEST_TOOLS) {
                            createChest(level, box, RandomSource.create(Mth.getSeed(at)), at.immutable(), k == Kind.CHEST_SUPPLIES ? SUPPLIES : TOOLS,
                                    Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, this.up.getOpposite()));
                            continue;
                        }
                        put(level, box, at, state(k, dx, dy, dz));
                        if (k == Kind.SPAWNER && box.isInside(at) && level.getBlockEntity(at) instanceof SpawnerBlockEntity spawner)
                            spawner.setEntityId(Content.GLOW_BURROWER.get(), random);
                        if (this.plan.footing(u, dy, v)) footing(level, box, at.immutable());
                    }
                }
            }
        }

        /** Stands a leg of frame wall posts under {@code top}, down to the ground. */
        private static void footing(WorldGenLevel level, BoundingBox box, BlockPos top) {
            BlockState fill = Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
            BlockPos.MutableBlockPos p = top.mutable();
            for (int i = 0; i < FOOTING; i++) {
                p.move(Direction.DOWN);
                if (!box.isInside(p) || !level.getBlockState(p).canBeReplaced()) return;
                level.setBlock(p, fill, Block.UPDATE_CLIENTS);
            }
        }

        private static void put(WorldGenLevel level, BoundingBox box, BlockPos pos, BlockState state) {
            if (box.isInside(pos)) level.setBlock(pos, state, Block.UPDATE_CLIENTS);
        }

        private BlockState state(Kind k, int dx, int dy, int dz) {
            Direction back = this.up.getOpposite();
            return switch (k) {
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case FRAME -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case ACCENT -> Blocks.CONCRETE.yellow().defaultBlockState();
                case POST -> Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
                case SLAB -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState();
                case BARREL -> Blocks.BARREL.defaultBlockState();
                case SLAB_TOP -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                // the step faces the tube's axis: the outer corner of the edge is cut away
                case STAIR_UPPER, STAIR_LOWER -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, v(dx, dz) > 0 ? this.side.getOpposite() : this.side)
                        .setValue(StairBlock.HALF, k == Kind.STAIR_UPPER ? Half.BOTTOM : Half.TOP);
                case FLOOR -> Content.MERCURY_BRICKS.get().defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case ICE -> Content.POLAR_ICE.get().defaultBlockState();
                case SOLAR -> Content.SOLAR_PANEL.get().defaultBlockState();
                case DUST -> Content.MERCURY_DUST.get().defaultBlockState();
                case CARPET -> Blocks.CARPET.gray().defaultBlockState();
                case BARS -> bars(dx, dy, dz);
                case CHAIN -> Blocks.IRON_CHAIN.defaultBlockState();
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, back)
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case BUTTON_NEG, BUTTON_POS -> Blocks.STONE_BUTTON.defaultBlockState().setValue(FaceAttachedHorizontalDirectionalBlock.FACE, AttachFace.WALL)
                        .setValue(HorizontalDirectionalBlock.FACING, k == Kind.BUTTON_NEG ? back : this.up);
                case LADDER -> Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, this.up);
                case BED_FOOT, BED_HEAD -> Blocks.BED.white().defaultBlockState().setValue(BedBlock.FACING, this.up)
                        .setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case DESK -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, back);
                case LANTERN -> Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true);
                case SPAWNER -> Blocks.SPAWNER.defaultBlockState();
                default -> Blocks.AIR.defaultBlockState();
            };
        }

        /** Bars connect to every neighbouring solid cell of the plan, because no neighbour updates run here. */
        private BlockState bars(int dx, int dy, int dz) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                Kind n = at(dx + d.getStepX(), dy, dz + d.getStepZ());
                if (n != Kind.NONE && n != Kind.AIR) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }
    }
}
