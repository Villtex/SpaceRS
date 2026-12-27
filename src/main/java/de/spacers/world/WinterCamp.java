package de.spacers.world;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.world.WinterCampLayout.Kind;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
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
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

/**
 * Structure {@code spacers:winter_camp}: where the six sleep on Triton, once, at {@link TritonTerrain#CAMP_X} (docs/planeten/triton-winterlager.md, Teil 13zz14).
 * {@link WinterCampLayout} gives every cell, each chunk writes its own; {@link CampConsoleBlock} runs the place.
 */
public final class WinterCamp extends Structure {
    public static final MapCodec<WinterCamp> CODEC = simpleCodec(WinterCamp::new);
    public static Supplier<StructureType<WinterCamp>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** Pages of the log. */
    private static final int PAGES = 8;

    WinterCamp(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = TritonTerrain.CAMP_X, z = TritonTerrain.CAMP_Z;
        if (!JupiterArt.fixedChunk(ctx.chunkPos().x(), ctx.chunkPos().z(), x, z, Harbour.GRID)) return Optional.empty();
        return Optional.of(new GenerationStub(new BlockPos(x, TritonTerrain.CAMP_Y, z), b -> b.addPiece(new Piece())));
    }

    /** Writes what the plan has for one place, seen from its anchor; nothing where it leaves the world as it is. */
    public static void write(WorldGenLevel level, BlockPos at, int x, int y, int z) {
        Kind k = WinterCampLayout.kind(x, y, z);
        if (k == Kind.NONE) return;
        level.setBlock(at, state(k, x, y, z), Block.UPDATE_CLIENTS);
        switch (k) {
            case CHEST_SUPPLIES, CHEST_TOOLS -> Harbour.loot(level, at, "winter_camp_" + k.name().substring(6).toLowerCase(Locale.ROOT));
            case LECTERN -> {
                if (level.getBlockEntity(at) instanceof LecternBlockEntity lectern) lectern.setBook(HuygensProbe.plaque("Log", "camp_log", PAGES));
            }
            case BARREL_ICE -> { // what the wheel needs: six lids, and something warm to go under them
                if (level.getBlockEntity(at) instanceof BarrelBlockEntity barrel) {
                    barrel.setItem(12, new ItemStack(Content.CLEAR_NITROGEN_ICE.get(), 8));
                    barrel.setItem(14, new ItemStack(Items.TORCH, 4));
                }
            }
            default -> {}
        }
    }

    private static BlockState state(Kind k, int x, int y, int z) {
        Direction facing = Direction.from2DDataValue(WinterCampLayout.facing(x, y, z));
        return switch (k) {
            case NONE, AIR -> Blocks.AIR.defaultBlockState();
            case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
            case RED, PAD_MARK -> Blocks.CONCRETE.red().defaultBlockState();
            case WHITE -> Blocks.CONCRETE.white().defaultBlockState();
            case FRAME, FOOT -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
            case GLASS -> Blocks.GLASS.defaultBlockState();
            case FLOOR -> Blocks.SPRUCE_PLANKS.defaultBlockState();
            case BELLOWS -> Blocks.CONCRETE.black().defaultBlockState();
            case LEG, POST, MAST -> Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
            case DECK -> Blocks.COPPER_GRATE.waxed().exposed().defaultBlockState();
            case STAIR -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, facing);
            case RAIL -> bars(x, y, z);
            case WATER_ICE -> Content.TRITON_ICE.get().defaultBlockState();
            case CLEAR -> Content.CLEAR_NITROGEN_ICE.get().defaultBlockState();
            case SOOT -> Content.THOLIN_DUST.get().defaultBlockState();
            case SNOW -> Blocks.SNOW.defaultBlockState().setValue(SnowLayerBlock.LAYERS, 1 + (int) (4 * JupiterArt.hash(143, x, y, z, 0)));
            case LAMP -> Blocks.COPPER_BULB.waxed().unaffected().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
            case CHAIN_X -> Blocks.IRON_CHAIN.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.X);
            case ROD -> Blocks.LIGHTNING_ROD.waxed().unaffected().defaultBlockState();
            case DISH, TANK -> Content.TITANIUM_HULL.get().defaultBlockState();
            case SOLAR -> Content.SOLAR_PANEL.get().defaultBlockState();
            case CHAMBER_LOWER, CHAMBER_UPPER -> Content.CRYO_CHAMBER.get().defaultBlockState().setValue(CryoChamberBlock.HALF, k == Kind.CHAMBER_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
            case TABLE -> Blocks.DARK_OAK_PLANKS.defaultBlockState();
            case CUP -> Blocks.FLOWER_POT.defaultBlockState();
            case SEAT -> Blocks.DARK_OAK_STAIRS.defaultBlockState().setValue(StairBlock.FACING, facing);
            case CARPET -> Blocks.CARPET.red().defaultBlockState();
            case BED_FOOT, BED_HEAD -> Blocks.BED.cyan().defaultBlockState().setValue(BedBlock.FACING, facing).setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
            case STOVE -> Blocks.SMOKER.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
            case CAULDRON -> Blocks.CAULDRON.defaultBlockState();
            case BENCH -> Blocks.CRAFTING_TABLE.defaultBlockState();
            case ANVIL -> Blocks.ANVIL.defaultBlockState();
            case SMITHING -> Blocks.SMITHING_TABLE.defaultBlockState();
            case SHELF -> Blocks.BOOKSHELF.defaultBlockState();
            case LECTERN -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing).setValue(LecternBlock.HAS_BOOK, true);
            case RADIO -> Content.RADIO_RACK.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
            case SEISMOGRAPH -> Content.SEISMOGRAPH.get().defaultBlockState();
            case BARREL, BARREL_ICE -> Blocks.BARREL.defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
            case POT -> Blocks.DECORATED_POT.defaultBlockState();
            case CHEST_SUPPLIES, CHEST_TOOLS -> Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing);
            case CONSOLE -> Content.CAMP_CONSOLE.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
            case WHEEL -> Content.GEYSER_WHEEL.get().defaultBlockState();
            case CABLE -> cable(x, y, z);
            case AIR_GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
            case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, facing).setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
            case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
            case PIPE -> Blocks.CUT_COPPER.waxed().exposed().defaultBlockState();
        };
    }

    /** Joined to its like on the plan, because no neighbour updates run here. */
    private static BlockState bars(int x, int y, int z) {
        BlockState s = Blocks.IRON_BARS.defaultBlockState();
        for (Direction d : Direction.Plane.HORIZONTAL) {
            Kind n = WinterCampLayout.kind(x + d.getStepX(), y, z + d.getStepZ());
            if (n == Kind.RAIL || n == Kind.MAST || n == Kind.FRAME || n == Kind.STAIR && y >= 0) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
        }
        return s;
    }

    private static BlockState cable(int x, int y, int z) {
        BlockState s = Content.CABLE.get().defaultBlockState();
        for (Direction d : Direction.values()) s = s.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), WinterCampLayout.kind(x + d.getStepX(), y + d.getStepY(), z + d.getStepZ()) == Kind.CABLE);
        return s;
    }

    public static final class Piece extends StructurePiece {
        private static final int X = TritonTerrain.CAMP_X, Y = TritonTerrain.CAMP_Y, Z = TritonTerrain.CAMP_Z;

        Piece() {
            super(PIECE.get(), 0, new BoundingBox(X - WinterCampLayout.WEST, Y - WinterCampLayout.DOWN, Z - WinterCampLayout.NORTH, X + WinterCampLayout.EAST, Y + WinterCampLayout.UP, Z + WinterCampLayout.SOUTH));
        }

        public Piece(CompoundTag tag) {
            this();
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {}

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box, ChunkPos chunk, BlockPos reference) {
            for (BlockPos at : BlockPos.betweenClosed(Math.max(box.minX(), this.boundingBox.minX()), this.boundingBox.minY(), Math.max(box.minZ(), this.boundingBox.minZ()),
                    Math.min(box.maxX(), this.boundingBox.maxX()), this.boundingBox.maxY(), Math.min(box.maxZ(), this.boundingBox.maxZ())))
                write(level, at, at.getX() - X, at.getY() - Y, at.getZ() - Z);
        }
    }
}
