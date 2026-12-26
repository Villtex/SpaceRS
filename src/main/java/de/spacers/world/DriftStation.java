package de.spacers.world;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.power.BatteryBlock;
import de.spacers.world.DriftStationLayout.Kind;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CaveVines;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CopperBulbBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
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

/**
 * Structure {@code spacers:drift_station}: the station in Neptune's drift ice, once, in the berg at {@link NeptuneIce#STATION_X} (docs/planeten/neptun-bauwerke.md,
 * Teil 13zz8). {@link DriftStationLayout} gives every cell, each chunk writes its own.
 */
public final class DriftStation extends Structure {
    public static final MapCodec<DriftStation> CODEC = simpleCodec(DriftStation::new);
    public static Supplier<StructureType<DriftStation>> TYPE;
    public static Supplier<StructurePieceType> PIECE;

    DriftStation(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    /** Its structure set spreads on a grid of 150 chunks with no offset; the station's chunk is on it. */
    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = NeptuneIce.STATION_X, z = NeptuneIce.STATION_Z;
        if (!JupiterArt.fixedChunk(ctx.chunkPos().x(), ctx.chunkPos().z(), x, z, 1)) return Optional.empty();
        return Optional.of(new GenerationStub(new BlockPos(x, DriftStationLayout.LEVEL, z), b -> b.addPiece(new Piece())));
    }

    public static final class Piece extends StructurePiece {
        private static final int X = NeptuneIce.STATION_X, Y = DriftStationLayout.LEVEL, Z = NeptuneIce.STATION_Z, R = DriftStationLayout.REACH;

        Piece() {
            super(PIECE.get(), 0, new BoundingBox(X - R, Y - DriftStationLayout.DOWN, Z - R, X + R, Y + DriftStationLayout.UP, Z + R));
        }

        public Piece(CompoundTag tag) {
            this();
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {}

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box, ChunkPos chunk, BlockPos reference) {
            for (BlockPos at : BlockPos.betweenClosed(Math.max(box.minX(), this.boundingBox.minX()), this.boundingBox.minY(), Math.max(box.minZ(), this.boundingBox.minZ()),
                    Math.min(box.maxX(), this.boundingBox.maxX()), this.boundingBox.maxY(), Math.min(box.maxZ(), this.boundingBox.maxZ()))) {
                int x = at.getX() - X, y = at.getY() - Y, z = at.getZ() - Z;
                Kind k = DriftStationLayout.kind(x, y, z);
                if (k == Kind.NONE) continue;
                level.setBlock(at, state(k, x, y, z), Block.UPDATE_CLIENTS);
                switch (k) {
                    case CHEST_LOG, CHEST_TOOLS, CHEST_STORE, CHEST_LAB -> Harbour.loot(level, at, "drift_station_" + k.name().substring(6).toLowerCase(Locale.ROOT));
                    case LOG -> {
                        if (level.getBlockEntity(at) instanceof LecternBlockEntity lectern) lectern.setBook(y > DriftStationLayout.FIRST ? HuygensProbe.plaque("Log", "drift_log", 7) : HuygensProbe.plaque("Log", "listening_log", 4));
                    }
                    default -> {}
                }
            }
        }

        private static BlockState state(Kind k, int x, int y, int z) {
            Direction facing = Direction.from2DDataValue(DriftStationLayout.facing(x, y, z));
            return switch (k) {
                case NONE, OUT, AIR -> Blocks.AIR.defaultBlockState();
                case ICE -> Content.HOT_ICE.get().defaultBlockState();
                case PANE -> Blocks.STAINED_GLASS.lightBlue().defaultBlockState();
                case PLANK -> Blocks.SPRUCE_PLANKS.defaultBlockState();
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case SHELL -> Blocks.SMOOTH_QUARTZ.defaultBlockState();
                case FRAME -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case COLLAR -> Blocks.CUT_COPPER.waxed().exposed().defaultBlockState();
                case GRATE -> Blocks.COPPER_GRATE.waxed().exposed().defaultBlockState();
                case LAMP -> Blocks.COPPER_BULB.waxed().unaffected().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
                case LADDER -> Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, facing);
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, facing)
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case FURNACE -> Content.ICE_FURNACE.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case WINCH -> Content.WINCH.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case CALL -> Content.WINCH_CALL.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case HYDROPHONE -> Content.HYDROPHONE.get().defaultBlockState();
                case SPEAKER -> Content.SEA_SPEAKER.get().defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing);
                case STEP_LOW, STEP_HIGH -> Blocks.SPRUCE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, k == Kind.STEP_LOW ? SlabType.BOTTOM : SlabType.TOP);
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case PAD_MARK -> Blocks.CONCRETE.yellow().defaultBlockState();
                case CHAIN -> Blocks.IRON_CHAIN.defaultBlockState();
                case ROD -> Blocks.LIGHTNING_ROD.waxed().exposed().defaultBlockState();
                case DRUM -> Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.X);
                case PIPE -> Blocks.CUT_COPPER.waxed().unaffected().defaultBlockState();
                case TABLE -> Blocks.STRIPPED_SPRUCE_WOOD.defaultBlockState();
                case CUP -> Content.MUG.get().defaultBlockState();
                case BENCH -> Blocks.SPRUCE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, facing);
                case CARPET -> Blocks.CARPET.cyan().defaultBlockState();
                case BED_FOOT, BED_HEAD -> Blocks.BED.lightBlue().defaultBlockState().setValue(BedBlock.FACING, facing).setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case STOVE -> Blocks.SMOKER.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case CAULDRON -> Blocks.CAULDRON.defaultBlockState();
                case SHELF -> Blocks.BOOKSHELF.defaultBlockState();
                case BARREL -> Blocks.BARREL.defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
                case CRAFTING -> Blocks.CRAFTING_TABLE.defaultBlockState();
                case ANVIL -> Blocks.CHIPPED_ANVIL.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case GRINDSTONE -> Blocks.GRINDSTONE.defaultBlockState().setValue(BlockStateProperties.ATTACH_FACE, AttachFace.FLOOR).setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case SMITHING -> Blocks.SMITHING_TABLE.defaultBlockState();
                case BREWING -> Blocks.BREWING_STAND.defaultBlockState();
                case WATER -> Blocks.WATER.defaultBlockState();
                case TANK -> Content.TITANIUM_HULL.get().defaultBlockState();
                case BATTERY -> Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, facing);
                case SOIL -> Blocks.COARSE_DIRT.defaultBlockState();
                case DEAD -> Blocks.DEAD_BUSH.defaultBlockState();
                case AZALEA -> Blocks.FLOWERING_AZALEA.defaultBlockState();
                case VINE -> Blocks.CAVE_VINES_PLANT.defaultBlockState().setValue(CaveVines.BERRIES, true);
                case LOG -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing).setValue(LecternBlock.HAS_BOOK, true);
                case LANTERN -> Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true);
                case CHEST_LOG, CHEST_TOOLS, CHEST_STORE, CHEST_LAB -> Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing);
            };
        }
    }
}
