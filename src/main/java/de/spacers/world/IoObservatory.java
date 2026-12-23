package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.power.ElectrolyzerBlock;
import de.spacers.world.IoObservatoryLayout.Kind;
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
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LadderBlock;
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

/**
 * Structure {@code spacers:io_observatory}: the volcano observatory sunk into Loki's lava, once, at {@link IoTerrain#WARD_X}
 * (docs/planeten/io-vulkanwarte.md). One piece stores the anchor, how far down the lava lies and the seed; {@link IoObservatoryLayout}
 * gives every cell, each chunk writes its own.
 */
public final class IoObservatory extends Structure {
    public static final MapCodec<IoObservatory> CODEC = simpleCodec(IoObservatory::new);
    public static Supplier<StructureType<IoObservatory>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** Grid of its structure set, in chunks: the chunk on it next to the observatory starts it. */
    private static final int GRID = 8;
    /** Legs reach at most this far down to the ground. */
    private static final int LEGS = 4;

    IoObservatory(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = IoTerrain.WARD_X, z = IoTerrain.WARD_Z;
        if (!JupiterArt.fixedChunk(ctx.chunkPos().x(), ctx.chunkPos().z(), x, z, GRID)) return Optional.empty();
        long salt = JovianDensity.ioSalt(ctx.randomState());
        int floor = IoTerrain.at(x, z, salt).height(), lake = IoTerrain.at(IoTerrain.LOKI_X + 200, z, salt).height() - floor;
        return Optional.of(new GenerationStub(new BlockPos(x, floor, z), b -> b.addPiece(new Piece(x, floor, z, lake, ctx.seed()))));
    }

    public static final class Piece extends StructurePiece {
        private final int x, floor, z, lake;
        private final long seed;
        private final IoObservatoryLayout plan;

        Piece(int x, int floor, int z, int lake, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - IoObservatoryLayout.WEST, floor + lake - 7, z - IoObservatoryLayout.SIDE,
                    x + IoObservatoryLayout.EAST, floor + IoObservatoryLayout.UP, z + IoObservatoryLayout.SIDE));
            this.x = x;
            this.floor = floor;
            this.z = z;
            this.lake = lake;
            this.seed = seed;
            this.plan = new IoObservatoryLayout(seed, lake);
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Floor", 0), tag.getIntOr("Z", 0), tag.getIntOr("Lake", -23), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", this.x);
            tag.putInt("Floor", this.floor);
            tag.putInt("Z", this.z);
            tag.putInt("Lake", this.lake);
            tag.putLong("Seed", this.seed);
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            for (int xx = Math.max(box.minX(), this.boundingBox.minX()); xx <= Math.min(box.maxX(), this.boundingBox.maxX()); xx++) {
                for (int zz = Math.max(box.minZ(), this.boundingBox.minZ()); zz <= Math.min(box.maxZ(), this.boundingBox.maxZ()); zz++) {
                    int dx = xx - this.x, dz = zz - this.z;
                    for (int yy = Math.min(box.maxY(), this.boundingBox.maxY()); yy >= Math.max(box.minY(), this.boundingBox.minY()); yy--) {
                        Kind k = this.plan.kind(dx, yy - this.floor, dz);
                        if (k == Kind.NONE) continue;
                        at.set(xx, yy, zz);
                        BlockState state = this.state(k, dx, yy - this.floor, dz);
                        level.setBlock(at, state, Block.UPDATE_CLIENTS);
                        String loot = switch (k) {
                            case CHEST_FIELD -> "field";
                            case CHEST_LOG -> "log";
                            case CHEST_SUPPLIES -> "supplies";
                            case CHEST_TOOLS -> "tools";
                            case CHEST_CORE -> "core";
                            default -> null; // the samples come from the crane
                        };
                        if (loot != null) RandomizableContainer.setBlockEntityLootTable(level, RandomSource.create(Mth.getSeed(at)), at.immutable(),
                                ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/io_observatory_" + loot)));
                        if (k == Kind.SPAWNER) EuropaStation.Piece.fill(level, at, Content.EMBER_STAR.get(), random);
                        if (k == Kind.LEG) for (int i = 1; i <= LEGS && level.getBlockState(at.move(Direction.DOWN)).canBeReplaced(); i++) level.setBlock(at, state, Block.UPDATE_CLIENTS);
                    }
                }
            }
        }

        private BlockState state(Kind k, int x, int y, int z) {
            Direction facing = Direction.from2DDataValue(this.plan.facing(x, y, z));
            return switch (k) {
                case NONE, AIR -> Blocks.AIR.defaultBlockState();
                case LAVA -> Blocks.LAVA.defaultBlockState();
                case HULL -> Blocks.CUT_COPPER.waxed().oxidized().defaultBlockState();
                case RIB, LEG -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case FLOOR -> Blocks.POLISHED_TUFF.defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case SKIRT, CHAMFER -> Blocks.CUT_COPPER_STAIRS.waxed().oxidized().defaultBlockState().setValue(StairBlock.FACING, facing)
                        .setValue(StairBlock.HALF, k == Kind.SKIRT ? Half.TOP : Half.BOTTOM);
                case SLAB -> Blocks.CUT_COPPER_SLAB.waxed().oxidized().defaultBlockState();
                case GRATE -> Blocks.COPPER_GRATE.waxed().oxidized().defaultBlockState();
                case CERAMIC -> Blocks.DYED_TERRACOTTA.white().defaultBlockState();
                case SPOKE -> Blocks.DYED_TERRACOTTA.lightGray().defaultBlockState();
                case SCORCHED -> Content.IO_BASALT.get().defaultBlockState();
                case MAGMA -> Blocks.MAGMA_BLOCK.defaultBlockState();
                case ACCENT -> Blocks.CONCRETE.red().defaultBlockState();
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case BARS -> bars(x, y, z);
                case ROD -> Blocks.LIGHTNING_ROD.waxed().oxidized().defaultBlockState();
                case LADDER -> Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, facing);
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, facing)
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case LAMP -> Blocks.COPPER_BULB.waxed().unaffected().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
                case CABLE -> cable(x, y, z);
                case AIR_GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case CONSOLE -> Content.CRANE_CONSOLE.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case SEISMOGRAPH -> Content.SEISMOGRAPH.get().defaultBlockState();
                case CASING -> Content.MACHINE_CASING.get().defaultBlockState();
                case PORT -> Content.ENERGY_PORT.get().defaultBlockState();
                case GEOTHERMAL -> Content.GEOTHERMAL_GENERATOR.get().defaultBlockState().setValue(ElectrolyzerBlock.FACING, facing);
                case PROBE -> CraneConsoleBlock.probe();
                case BED_FOOT, BED_HEAD -> Blocks.BED.orange().defaultBlockState().setValue(BedBlock.FACING, facing)
                        .setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case LECTERN -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing);
                case CARPET -> Blocks.CARPET.orange().defaultBlockState();
                case CAULDRON -> Blocks.CAULDRON.defaultBlockState();
                case ANVIL -> Blocks.CHIPPED_ANVIL.defaultBlockState();
                case POT -> Blocks.DECORATED_POT.defaultBlockState();
                case SPAWNER -> Blocks.SPAWNER.defaultBlockState();
                case DESK -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                case PANEL -> Blocks.DAYLIGHT_DETECTOR.defaultBlockState();
                // copper, not wood: lava stands behind every wall
                case CHEST_FIELD, CHEST_LOG, CHEST_SUPPLIES, CHEST_SAMPLES, CHEST_TOOLS, CHEST_CORE ->
                        Blocks.COPPER_CHEST.waxed().oxidized().defaultBlockState().setValue(ChestBlock.FACING, facing);
            };
        }

        /** Bars connect to every solid neighbour on the plan, because no neighbour updates run here. */
        private BlockState bars(int x, int y, int z) {
            BlockState s = Blocks.COPPER_BARS.waxed().oxidized().defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                Kind n = this.plan.kind(x + d.getStepX(), y, z + d.getStepZ());
                if (n != Kind.NONE && n != Kind.AIR) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }

        /** The cable joins its neighbours on the plan: more cable, the port, what takes power. */
        private BlockState cable(int x, int y, int z) {
            BlockState s = Content.CABLE.get().defaultBlockState();
            for (Direction d : Direction.values()) {
                Kind n = this.plan.kind(x + d.getStepX(), y + d.getStepY(), z + d.getStepZ());
                s = s.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), n == Kind.CABLE || n == Kind.AIR_GENERATOR || n == Kind.CONSOLE || n == Kind.SEISMOGRAPH);
            }
            return s;
        }
    }
}
