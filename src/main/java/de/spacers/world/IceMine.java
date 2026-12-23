package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.power.BatteryBlock;
import de.spacers.ship.FuelTankBlockEntity;
import de.spacers.world.IceMineLayout.Kind;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CopperBulbBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.neoforge.transfer.fluid.FluidResource;

/**
 * Structure {@code spacers:ice_mine}: the abandoned ice mines round the rim of Saturn's B ring (docs/planeten/saturn-eismine.md), at the
 * places {@link RingTerrain#mine} gives, each its own by the world's seed. One piece stores pinnacle, direction and seed; {@link IceMineLayout}
 * gives every cell, each chunk writes its own.
 */
public final class IceMine extends Structure {
    public static final MapCodec<IceMine> CODEC = simpleCodec(IceMine::new);
    public static Supplier<StructureType<IceMine>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** Grid of its structure set, in chunks: the chunk on it next to a mine starts it. */
    private static final int GRID = 4;
    /** Hydrogen left in each tank, mB: from, and so much more at most. */
    private static final int LEFT = 1_000, MORE = 3_000;
    private static final ResourceKey<LootTable> LOG = loot("log"), STORES = loot("stores"), TORN = loot("torn");

    IceMine(StructureSettings settings) {
        super(settings);
    }

    private static ResourceKey<LootTable> loot(String part) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/ice_mine_" + part));
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = ctx.chunkPos().getMiddleBlockX(), z = ctx.chunkPos().getMiddleBlockZ();
        if (Math.abs(Math.hypot(x, z) - RingTerrain.MINE_RADIUS) > 16 * GRID) return Optional.empty();
        int[] m = RingTerrain.mine(x, z);
        if (!JupiterArt.fixedChunk(ctx.chunkPos().x(), ctx.chunkPos().z(), m[0], m[1], GRID)) return Optional.empty();
        long seed = ctx.seed() ^ ctx.chunkPos().pack() * 0x9E3779B97F4A7C15L;
        return Optional.of(new GenerationStub(new BlockPos(m[0], RingTerrain.PLANE, m[1]), b -> b.addPiece(new Piece(m[0], m[1], m[2], seed))));
    }

    /** The one piece; +u along {@code fwd}, +w along {@code side}. */
    public static final class Piece extends StructurePiece {
        private final int x, z, turn;
        private final long seed;
        private final Direction fwd, side;
        private final IceMineLayout plan;

        Piece(int x, int z, int turn, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - IceMineLayout.REACH, RingTerrain.PLANE - IceMineLayout.DOWN, z - IceMineLayout.REACH,
                    x + IceMineLayout.REACH, RingTerrain.PLANE + IceMineLayout.UP, z + IceMineLayout.REACH));
            this.x = x;
            this.z = z;
            this.turn = turn;
            this.seed = seed;
            this.fwd = Direction.from2DDataValue(turn + 3); // east, south, west, north
            this.side = this.fwd.getClockWise();
            this.plan = new IceMineLayout(seed);
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Z", 0), tag.getIntOr("Turn", 0), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", this.x);
            tag.putInt("Z", this.z);
            tag.putInt("Turn", this.turn);
            tag.putLong("Seed", this.seed);
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            for (int xx = Math.max(box.minX(), this.boundingBox.minX()); xx <= Math.min(box.maxX(), this.boundingBox.maxX()); xx++) {
                for (int zz = Math.max(box.minZ(), this.boundingBox.minZ()); zz <= Math.min(box.maxZ(), this.boundingBox.maxZ()); zz++) {
                    int dx = xx - this.x, dz = zz - this.z;
                    int u = dx * this.fwd.getStepX() + dz * this.fwd.getStepZ(), w = dx * this.side.getStepX() + dz * this.side.getStepZ();
                    for (int y = -IceMineLayout.DOWN; y <= IceMineLayout.UP; y++) {
                        Kind k = this.plan.kind(u, y, w);
                        at.set(xx, RingTerrain.PLANE + y, zz);
                        if (k == Kind.NONE || !box.isInside(at)) continue;
                        level.setBlock(at, state(k, u, y, w), Block.UPDATE_CLIENTS);
                        RandomSource own = RandomSource.create(Mth.getSeed(at));
                        switch (k) {
                            case SPAWNER -> EuropaStation.Piece.fill(level, at, Content.HELMLING.get(), own);
                            case COLLECTOR -> level.scheduleTick(at.immutable(), Content.LIGHTNING_COLLECTOR.get(), 20);
                            case VALVE -> {
                                if (level.getBlockEntity(at) instanceof FuelTankBlockEntity t) t.tank.set(0, FluidResource.of(Content.HYDROGEN.get()), LEFT + own.nextInt(MORE));
                            }
                            case CHEST_LOG -> RandomizableContainer.setBlockEntityLootTable(level, own, at.immutable(), LOG);
                            case CHEST_STORES -> RandomizableContainer.setBlockEntityLootTable(level, own, at.immutable(), STORES);
                            case CHEST_TORN -> RandomizableContainer.setBlockEntityLootTable(level, own, at.immutable(), TORN);
                            default -> {}
                        }
                    }
                }
            }
        }

        private Direction facing(int u, int y, int w) {
            return switch (this.plan.facing(u, y, w)) {
                case 0 -> this.fwd;
                case 1 -> this.side;
                case 2 -> this.fwd.getOpposite();
                default -> this.side.getOpposite();
            };
        }

        private BlockState state(Kind k, int u, int y, int w) {
            return switch (k) {
                case NONE, AIR -> Blocks.AIR.defaultBlockState();
                case ICE -> Content.RING_ICE.get().defaultBlockState();
                case DIRTY -> Content.DIRTY_RING_ICE.get().defaultBlockState();
                case DUST -> Content.RING_DUST.get().defaultBlockState();
                case BLUE -> Blocks.BLUE_ICE.defaultBlockState();
                case PACKED -> Blocks.PACKED_ICE.defaultBlockState();
                case CLEAR -> Blocks.ICE.defaultBlockState();
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case RIB, ARM, PANEL -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case ACCENT -> Blocks.CONCRETE.orange().defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case GRATE, NET -> Blocks.COPPER_GRATE.waxed().exposed().defaultBlockState();
                case TANK -> Blocks.CONCRETE.white().defaultBlockState();
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case SAW -> Content.ICE_SAW.get().defaultBlockState();
                case CABLE -> cable(u, y, w);
                case COLLECTOR -> Content.LIGHTNING_COLLECTOR.get().defaultBlockState();
                case ROD_UP -> Blocks.LIGHTNING_ROD.waxed().exposed().defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
                case INSULATOR -> Blocks.STAINED_GLASS.lightBlue().defaultBlockState();
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, facing(u, y, w))
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case LAMP -> Blocks.COPPER_BULB.waxed().exposed().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
                case RED_LAMP -> Blocks.REDSTONE_TORCH.defaultBlockState();
                case BATTERY -> Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, this.fwd);
                case GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case CONSOLE -> Content.SAW_CONSOLE.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, this.fwd);
                case CRATE, BARREL -> Blocks.BARREL.defaultBlockState().setValue(BlockStateProperties.FACING, this.fwd);
                case VALVE -> Content.FUEL_TANK.get().defaultBlockState();
                case LEG -> Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
                case TABLE, LEDGE -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                case SEAT -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, facing(u, y, w)).setValue(StairBlock.HALF, Half.TOP);
                case BAG -> Blocks.WOOL.orange().defaultBlockState();
                case BAG_HEAD -> Blocks.WOOL.white().defaultBlockState();
                case BED_FOOT, BED_HEAD -> Blocks.BED.orange().defaultBlockState().setValue(BedBlock.FACING, facing(u, y, w))
                        .setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case CRAFTING -> Blocks.CRAFTING_TABLE.defaultBlockState();
                case CUTTER -> Blocks.STONECUTTER.defaultBlockState();
                case SPAWNER -> Blocks.SPAWNER.defaultBlockState();
                case CHEST_LOG, CHEST_STORES, CHEST_TORN -> Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing(u, y, w));
            };
        }

        /** The cable joins its neighbours on the plan: more cable, the batteries, the catcher. */
        private BlockState cable(int u, int y, int w) {
            BlockState s = Content.CABLE.get().defaultBlockState();
            for (Direction d : Direction.values()) {
                int du = d.getStepX() * this.fwd.getStepX() + d.getStepZ() * this.fwd.getStepZ(), dw = d.getStepX() * this.side.getStepX() + d.getStepZ() * this.side.getStepZ();
                Kind n = this.plan.kind(u + du, y + d.getStepY(), w + dw);
                s = s.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), n == Kind.CABLE || n == Kind.BATTERY || n == Kind.COLLECTOR);
            }
            return s;
        }
    }
}
