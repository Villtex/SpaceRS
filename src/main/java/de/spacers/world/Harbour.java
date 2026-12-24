package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.power.ElectrolyzerBlock;
import de.spacers.world.HarbourLayout.Kind;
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
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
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
 * Structure {@code spacers:harbour}: the abandoned harbour on Titan's Ligeia Mare, once, at {@link TitanTerrain#HARBOUR_X}
 * (docs/planeten/titan-hafen.md). One piece stores the seed; {@link HarbourLayout} gives every cell, each chunk writes its own.
 */
public final class Harbour extends Structure {
    public static final MapCodec<Harbour> CODEC = simpleCodec(Harbour::new);
    public static Supplier<StructureType<Harbour>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** Grid of its structure set, in chunks: the chunk on it next to the harbour starts it. */
    static final int GRID = 8;
    /** The jetty's piles reach at most this far down to the sea bed. */
    private static final int PILES = 40;

    Harbour(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = TitanTerrain.HARBOUR_X, z = TitanTerrain.HARBOUR_Z;
        if (!JupiterArt.fixedChunk(ctx.chunkPos().x(), ctx.chunkPos().z(), x, z, GRID)) return Optional.empty();
        return Optional.of(new GenerationStub(new BlockPos(x, TitanTerrain.HARBOUR_Y, z), b -> b.addPiece(new Piece(ctx.seed()))));
    }

    /** A chest that is filled from {@code chests/<loot>} when it is first opened. */
    static void loot(WorldGenLevel level, BlockPos at, String loot) {
        ResourceKey<LootTable> key = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/" + loot));
        RandomizableContainer.setBlockEntityLootTable(level, RandomSource.create(Mth.getSeed(at)), at.immutable(), key);
    }

    public static final class Piece extends StructurePiece {
        private static final int X = TitanTerrain.HARBOUR_X, Y = TitanTerrain.HARBOUR_Y, Z = TitanTerrain.HARBOUR_Z;
        private final long seed;
        private final HarbourLayout plan;

        Piece(long seed) {
            super(PIECE.get(), 0, new BoundingBox(X - HarbourLayout.WEST, Y - HarbourLayout.DOWN, Z - HarbourLayout.NORTH, X + HarbourLayout.EAST, Y + HarbourLayout.UP, Z + HarbourLayout.SOUTH));
            this.seed = seed;
            this.plan = new HarbourLayout(seed);
        }

        public Piece(CompoundTag tag) {
            this(tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putLong("Seed", this.seed);
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            for (int xx = Math.max(box.minX(), this.boundingBox.minX()); xx <= Math.min(box.maxX(), this.boundingBox.maxX()); xx++) {
                for (int zz = Math.max(box.minZ(), this.boundingBox.minZ()); zz <= Math.min(box.maxZ(), this.boundingBox.maxZ()); zz++) {
                    int x = xx - X, z = zz - Z;
                    for (int yy = Math.min(box.maxY(), this.boundingBox.maxY()); yy >= Math.max(box.minY(), this.boundingBox.minY()); yy--) {
                        Kind k = this.plan.kind(x, yy - Y, z);
                        if (k == Kind.NONE) continue;
                        BlockState state = this.state(k, x, yy - Y, z);
                        level.setBlock(at.set(xx, yy, zz), state, Block.UPDATE_CLIENTS);
                        switch (k) {
                            case CHEST_LOG, CHEST_SUPPLIES, CHEST_TOOLS, CHEST_STORE, CHEST_CORE -> loot(level, at, "harbour_" + k.name().substring(6).toLowerCase(java.util.Locale.ROOT));
                            case SPAWNER -> EuropaStation.Piece.fill(level, at, Content.SAMARA.get(), random);
                            case PILE -> {
                                for (int i = 1; i <= PILES && level.getBlockState(at.move(Direction.DOWN)).canBeReplaced(); i++) level.setBlock(at, state, Block.UPDATE_CLIENTS);
                            }
                            default -> {}
                        }
                    }
                }
            }
        }

        private BlockState state(Kind k, int x, int y, int z) {
            Direction facing = Direction.from2DDataValue(this.plan.facing(x, y, z));
            return switch (k) {
                case NONE, AIR -> Blocks.AIR.defaultBlockState();
                case WHITE -> Blocks.QUARTZ_BRICKS.defaultBlockState();
                case BAND -> Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
                case PLINTH, SILL, PATH -> Blocks.POLISHED_TUFF.defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case STEP_LOW, STEP_HIGH -> Blocks.POLISHED_TUFF_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, k == Kind.STEP_LOW ? SlabType.BOTTOM : SlabType.TOP);
                case NEWEL, GALLERY, RIB, LEG, PLATE -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case BARS -> bars(x, y, z);
                case ROOF -> Blocks.CUT_COPPER_STAIRS.waxed().oxidized().defaultBlockState().setValue(StairBlock.FACING, facing);
                case ROOF_TOP -> Blocks.CUT_COPPER.waxed().oxidized().defaultBlockState();
                case ROD -> Blocks.LIGHTNING_ROD.waxed().oxidized().defaultBlockState();
                case LIGHT -> Content.HARBOUR_LIGHT.get().defaultBlockState();
                case STAIR -> Blocks.POLISHED_TUFF_STAIRS.defaultBlockState().setValue(StairBlock.FACING, facing);
                case ROCK -> Content.TITAN_ICE_ROCK.get().defaultBlockState();
                case TOPSIDE -> Blocks.PALE_OAK_PLANKS.defaultBlockState();
                case LINE, BUOY, PAD_MARK -> Blocks.CONCRETE.red().defaultBlockState();
                case BOTTOM -> Blocks.MANGROVE_PLANKS.defaultBlockState();
                case KEEL, BEAM, SLIP_RAIL, TABLE -> Blocks.DARK_OAK_PLANKS.defaultBlockState();
                case FLOOR, DECK, DECK_PLANK -> Blocks.SPRUCE_PLANKS.defaultBlockState();
                case DEBRIS -> Blocks.MANGROVE_SLAB.defaultBlockState();
                case MAST -> Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState();
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case PILE -> Blocks.DARK_OAK_LOG.defaultBlockState();
                case GALLOWS -> Blocks.DARK_OAK_WOOD.defaultBlockState();
                case POST -> Blocks.DARK_OAK_FENCE.defaultBlockState();
                case CHAIN_X, CHAIN_Z -> Blocks.IRON_CHAIN.defaultBlockState().setValue(RotatedPillarBlock.AXIS, k == Kind.CHAIN_X ? Direction.Axis.X : Direction.Axis.Z);
                case QUAY -> Blocks.TUFF_BRICKS.defaultBlockState();
                case SLIP_LOW, SLIP_HIGH -> Blocks.TUFF_BRICK_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, k == Kind.SLIP_LOW ? SlabType.BOTTOM : SlabType.TOP);
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case TANK -> Content.TITANIUM_HULL.get().defaultBlockState();
                case PIPE -> Blocks.CUT_COPPER.waxed().exposed().defaultBlockState();
                case GRATE -> Blocks.COPPER_GRATE.waxed().exposed().defaultBlockState();
                case LAMP -> Blocks.COPPER_BULB.waxed().unaffected().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, facing)
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case CONSOLE -> Content.HARBOUR_CONSOLE.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case GENERATOR -> Content.GENERATOR.get().defaultBlockState().setValue(ElectrolyzerBlock.FACING, facing);
                case CABLE -> cable(x, y, z);
                case AIR_GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case WINCH -> Content.BELL_WINCH.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case CALL -> Content.WINCH_CALL.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case REFINERY -> Content.REFINERY.get().defaultBlockState().setValue(ElectrolyzerBlock.FACING, facing);
                case CASING -> Content.MACHINE_CASING.get().defaultBlockState();
                case ENERGY_PORT -> Content.ENERGY_PORT.get().defaultBlockState();
                case FUEL_PORT -> Content.FUEL_PORT.get().defaultBlockState();
                case OIL_PORT -> Content.OIL_PORT.get().defaultBlockState();
                case HOPPER -> Blocks.HOPPER.defaultBlockState().setValue(HopperBlock.FACING, Direction.NORTH);
                case BED_FOOT, BED_HEAD -> Blocks.BED.cyan().defaultBlockState().setValue(BedBlock.FACING, facing).setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case CUP -> Blocks.FLOWER_POT.defaultBlockState();
                case LECTERN -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing);
                case CARPET -> Blocks.CARPET.cyan().defaultBlockState();
                case STOVE -> Blocks.SMOKER.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST);
                case CAULDRON -> Blocks.CAULDRON.defaultBlockState();
                case BENCH -> Blocks.CRAFTING_TABLE.defaultBlockState();
                case ANVIL -> Blocks.CHIPPED_ANVIL.defaultBlockState();
                case SMITHING -> Blocks.SMITHING_TABLE.defaultBlockState();
                case POT -> Blocks.DECORATED_POT.defaultBlockState();
                case BARREL -> Blocks.BARREL.defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
                case SPAWNER -> Blocks.SPAWNER.defaultBlockState();
                case CHEST_LOG, CHEST_SUPPLIES, CHEST_TOOLS, CHEST_STORE, CHEST_CORE -> Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing);
            };
        }

        /** The rail joins itself on the plan, because no neighbour updates run here. */
        private BlockState bars(int x, int y, int z) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL)
                if (this.plan.kind(x + d.getStepX(), y, z + d.getStepZ()) == Kind.BARS) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            return s;
        }

        private BlockState cable(int x, int y, int z) {
            BlockState s = Content.CABLE.get().defaultBlockState();
            for (Direction d : Direction.values()) {
                Kind n = this.plan.kind(x + d.getStepX(), y + d.getStepY(), z + d.getStepZ());
                s = s.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), n == Kind.GENERATOR || n == Kind.AIR_GENERATOR);
            }
            return s;
        }
    }
}
