package de.spacers.world;

import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.mob.VenusMob;
import de.spacers.world.SulfurMineLayout.Kind;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.vehicle.minecart.MinecartChest;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.RailBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.RailShape;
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
 * Structure {@code spacers:sulfur_mine}: the abandoned sulphur mine on the flank of a Venus volcano
 * (docs/planeten/venus-bauwerke.md, Teil 13s). The start looks near the chunk for the steepest climb on volcano or
 * sulphur ground; the portal goes at its foot, the mine into the slope. One piece stores portal, uphill direction,
 * rise and seed; {@link SulfurMineLayout} gives every cell, each chunk writes its own.
 */
public final class SulfurMine extends Structure {
    public static final MapCodec<SulfurMine> CODEC = simpleCodec(SulfurMine::new);
    public static Supplier<StructureType<SulfurMine>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    static final Set<Kind> LINING = EnumSet.of(Kind.BRICK, Kind.COBBLE, Kind.ROCK, Kind.SULFUR, Kind.TELLURIUM);
    static final ResourceKey<LootTable> LOOT = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/venus_mine"));
    /** Footings reach at most this far down. */
    static final int FOOTING = 24;

    SulfurMine(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        ChunkPos chunk = ctx.chunkPos();
        int cx = chunk.getMiddleBlockX(), cz = chunk.getMiddleBlockZ();
        RandomState rs = ctx.randomState();
        // the steepest climb on volcano or sulphur ground near the chunk: portal at its foot, shaft up the slope
        int bestX = 0, bestZ = 0;
        Direction up = null;
        double best = Double.NEGATIVE_INFINITY;
        for (int x = cx - 24; x <= cx + 24; x += 6) {
            for (int z = cz - 24; z <= cz + 24; z += 6) {
                int region = Math.round(rs.sampleBlockValueUncached(VenusDensity.VENUS_REGION, x, 0, z) * 10);
                if (region != VenusTerrain.VOLCANO && region != VenusTerrain.SULFUR) continue;
                double h = height(rs, x, z);
                for (Direction d : Direction.Plane.HORIZONTAL) {
                    double climb = height(rs, x + 15 * d.getStepX(), z + 15 * d.getStepZ()) - h;
                    if (climb > best) {
                        best = climb;
                        bestX = x;
                        bestZ = z;
                        up = d;
                    }
                }
            }
        }
        if (up == null) return Optional.empty();
        int floor = surface(ctx, bestX, bestZ);
        // not in a lava lake
        if (!ctx.chunkGenerator().getBaseColumn(bestX, bestZ, ctx.heightAccessor(), rs).getBlock(floor - 1).getFluidState().isEmpty()) {
            return Optional.empty();
        }
        int rise = surface(ctx, bestX + SulfurMineLayout.SHAFT * up.getStepX(), bestZ + SulfurMineLayout.SHAFT * up.getStepZ()) - floor;
        long seed = ctx.seed() ^ chunk.pack() * 0x9E3779B97F4A7C15L;
        // the machine house stands on its own ground beside the portal
        Direction plus = SulfurMineLayout.mirrored(seed) ? up.getCounterClockWise() : up.getClockWise();
        int house = surface(ctx, bestX + SulfurMineLayout.HOUSE_U * up.getStepX() + SulfurMineLayout.HOUSE_V * plus.getStepX(),
                bestZ + SulfurMineLayout.HOUSE_U * up.getStepZ() + SulfurMineLayout.HOUSE_V * plus.getStepZ()) - floor;
        int x = bestX, z = bestZ;
        Direction dir = up;
        return Optional.of(new GenerationStub(new BlockPos(x, floor, z), b -> b.addPiece(new Piece(x, floor, z, dir, rise, house, seed))));
    }

    private static double height(RandomState rs, int x, int z) {
        return rs.sampleBlockValueUncached(VenusDensity.VENUS_HEIGHT, x, 0, z);
    }

    private static int surface(GenerationContext ctx, int x, int z) {
        return ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
    }

    /** The one piece: the whole mine. */
    public static final class Piece extends StructurePiece {
        private final int x, floor, z, rise, house;
        private final long seed;
        /** Uphill (local +u), local +v and the world direction of the plan's +v (mirrored). */
        private final Direction up, side, plus;
        private final SulfurMineLayout plan;

        Piece(int x, int floor, int z, Direction up, int rise, int house, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - SulfurMineLayout.REACH, floor - SulfurMineLayout.DOWN - FOOTING, z - SulfurMineLayout.REACH,
                    x + SulfurMineLayout.REACH, floor + SulfurMineLayout.UP, z + SulfurMineLayout.REACH));
            this.x = x;
            this.floor = floor;
            this.z = z;
            this.up = up;
            this.side = up.getClockWise();
            this.rise = rise;
            this.house = house;
            this.seed = seed;
            this.plan = new SulfurMineLayout(seed, rise, house);
            this.plus = this.plan.mirror ? this.side.getOpposite() : this.side;
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Floor", 0), tag.getIntOr("Z", 0), Direction.from2DDataValue(tag.getIntOr("Up", 0)),
                    tag.getIntOr("Rise", 0), tag.getIntOr("House", 2), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", this.x);
            tag.putInt("Floor", this.floor);
            tag.putInt("Z", this.z);
            tag.putInt("Up", this.up.get2DDataValue());
            tag.putInt("Rise", this.rise);
            tag.putInt("House", this.house);
            tag.putLong("Seed", this.seed);
        }

        private int u(int dx, int dz) {
            return dx * this.up.getStepX() + dz * this.up.getStepZ();
        }

        private int v(int dx, int dz) {
            return dx * this.side.getStepX() + dz * this.side.getStepZ();
        }

        /** World position of the plan cell (u, y, v), v in the plan's own (unmirrored) frame. */
        private BlockPos world(int[] c) {
            return new BlockPos(this.x + c[0] * this.up.getStepX() + c[2] * this.plus.getStepX(), this.floor + c[1],
                    this.z + c[0] * this.up.getStepZ() + c[2] * this.plus.getStepZ());
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            int x0 = Math.max(box.minX(), this.boundingBox.minX()), x1 = Math.min(box.maxX(), this.boundingBox.maxX());
            int z0 = Math.max(box.minZ(), this.boundingBox.minZ()), z1 = Math.min(box.maxZ(), this.boundingBox.maxZ());
            if (x0 > x1 || z0 > z1) return;
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            for (int xx = x0; xx <= x1; xx++) {
                for (int zz = z0; zz <= z1; zz++) {
                    int dx = xx - this.x, dz = zz - this.z, u = u(dx, dz), v = v(dx, dz);
                    // ground pieces first, on the ground as it was
                    int g = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, xx, zz);
                    for (int i = this.plan.heap(u, v) - 1; i >= 0; i--) put(level, box, at.set(xx, g + i, zz), Content.SULFUR_CRUST.get().defaultBlockState());
                    if (this.plan.ground(u, v) == Kind.BARREL) put(level, box, at.set(xx, g, zz), Blocks.BARREL.defaultBlockState());
                    for (int dy = SulfurMineLayout.UP; dy >= -SulfurMineLayout.DOWN; dy--) {
                        Kind k = this.plan.kind(u, dy, v);
                        if (k == Kind.NONE) continue;
                        // on a slope the tunnels can come out of the ground: their lining stays out of the open air
                        if (this.floor + dy >= g && LINING.contains(k) && !this.plan.inHouse(u, dy, v)) continue;
                        at.set(xx, this.floor + dy, zz);
                        if (k == Kind.CHEST) {
                            createChest(level, box, RandomSource.create(Mth.getSeed(at)), at.immutable(), LOOT,
                                    Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, this.up.getOpposite()));
                            continue;
                        }
                        put(level, box, at, state(k, dx, dy, dz));
                        if (k == Kind.SPAWNER && box.isInside(at) && level.getBlockEntity(at) instanceof SpawnerBlockEntity spawner)
                            spawner.setEntityId(Content.ACID_RUNNER.get(), random);
                        Kind f = this.plan.footing(u, dy, v);
                        if (f != Kind.NONE) footing(level, box, at.immutable(), state(f, dx, dy, dz));
                    }
                }
            }
            for (int[] c : this.plan.carts) {
                BlockPos p = world(c);
                if (!box.isInside(p)) continue;
                MinecartChest cart = EntityTypes.CHEST_MINECART.create(level.getLevel(), EntitySpawnReason.CHUNK_GENERATION);
                if (cart == null) continue;
                cart.setLootTable(LOOT, random.nextLong());
                cart.snapTo(p.getX() + 0.5, p.getY() + 0.0625, p.getZ() + 0.5, random.nextFloat() * 360, 0);
                level.addFreshEntity(cart);
            }
            // the acid runners at the geyser: kept, like those at the surface geysers
            for (int[] c : this.plan.runners) {
                BlockPos p = world(c);
                if (!box.isInside(p)) continue;
                VenusMob.Runner runner = Content.ACID_RUNNER.get().create(level.getLevel(), EntitySpawnReason.CHUNK_GENERATION);
                if (runner == null) continue;
                runner.snapTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, random.nextFloat() * 360, 0);
                runner.setPersistenceRequired();
                runner.finalizeSpawn(level, level.getCurrentDifficultyAt(p), EntitySpawnReason.CHUNK_GENERATION, null);
                level.addFreshEntityWithPassengers(runner);
            }
        }

        /** Stands a leg under {@code top}, down to the ground. */
        private static void footing(WorldGenLevel level, BoundingBox box, BlockPos top, BlockState fill) {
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

        private static RailShape flat(Direction d) {
            return d.getAxis() == Direction.Axis.X ? RailShape.EAST_WEST : RailShape.NORTH_SOUTH;
        }

        private BlockState state(Kind k, int dx, int dy, int dz) {
            return switch (k) {
                case BRICK -> Content.VENUS_BRICKS.get().defaultBlockState();
                case COBBLE, RUBBLE -> Content.VENUS_COBBLESTONE.get().defaultBlockState();
                case ROCK -> Content.VENUS_BASALT.get().defaultBlockState();
                case SULFUR -> Content.SULFUR_CRUST.get().defaultBlockState();
                case TELLURIUM -> Content.TELLURIUM_ORE.get().defaultBlockState();
                case PLANKS -> Blocks.DARK_OAK_PLANKS.defaultBlockState();
                case FENCE -> Blocks.DARK_OAK_FENCE.defaultBlockState();
                case LOG -> Blocks.DARK_OAK_LOG.defaultBlockState();
                case SLAB -> Blocks.DARK_OAK_SLAB.defaultBlockState();
                case STEP -> Blocks.DARK_OAK_STAIRS.defaultBlockState().setValue(StairBlock.FACING, this.plus);
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case FRAME -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case STRUT -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, this.up);
                case FRAME_SLAB -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                case POST -> Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
                case ACCENT -> Blocks.CONCRETE.yellow().defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case BARS -> bars(dx, dy, dz);
                case CHAIN -> Blocks.IRON_CHAIN.defaultBlockState();
                case GRINDSTONE -> Blocks.GRINDSTONE.defaultBlockState().setValue(FaceAttachedHorizontalDirectionalBlock.FACE, AttachFace.FLOOR)
                        .setValue(HorizontalDirectionalBlock.FACING, this.up);
                case RAIL_U -> Blocks.RAIL.defaultBlockState().setValue(RailBlock.SHAPE, flat(this.up));
                case RAIL_V -> Blocks.RAIL.defaultBlockState().setValue(RailBlock.SHAPE, flat(this.side));
                case RAIL_UP -> Blocks.RAIL.defaultBlockState().setValue(RailBlock.SHAPE, switch (this.up.getOpposite()) {
                    case EAST -> RailShape.ASCENDING_EAST;
                    case WEST -> RailShape.ASCENDING_WEST;
                    case NORTH -> RailShape.ASCENDING_NORTH;
                    default -> RailShape.ASCENDING_SOUTH;
                });
                case LADDER -> Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, this.plus.getOpposite());
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, this.plus.getOpposite())
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case BUTTON_NEG, BUTTON_POS -> Blocks.STONE_BUTTON.defaultBlockState().setValue(FaceAttachedHorizontalDirectionalBlock.FACE, AttachFace.WALL)
                        .setValue(HorizontalDirectionalBlock.FACING, k == Kind.BUTTON_NEG ? this.plus.getOpposite() : this.plus);
                case GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case DESK -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, this.plus.getOpposite());
                case BARREL -> Blocks.BARREL.defaultBlockState();
                case CARPET -> Blocks.CARPET.brown().defaultBlockState();
                case LANTERN -> Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true);
                case SPAWNER -> Blocks.SPAWNER.defaultBlockState();
                case VENT -> Content.ACID_VENT.get().defaultBlockState();
                default -> Blocks.AIR.defaultBlockState();
            };
        }

        /** Bars connect to every neighbouring solid cell of the plan, because no neighbour updates run here. */
        private BlockState bars(int dx, int dy, int dz) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                int nx = dx + d.getStepX(), nz = dz + d.getStepZ();
                Kind n = this.plan.kind(u(nx, nz), dy, v(nx, nz));
                if (n != Kind.NONE && n != Kind.AIR) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }
    }
}
