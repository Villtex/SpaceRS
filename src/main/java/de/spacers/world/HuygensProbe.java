package de.spacers.world;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.IntStream;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.network.Filterable;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

/**
 * Structure {@code spacers:huygens_probe}: the lander Huygens where it came down in 2005 (docs/planeten/titan-hafen.md), a flat dish half sunk in the
 * pebbles, the furrow it slid, its parachute; the expedition laid stones round it and left a compass to the {@link Harbour}.
 */
public final class HuygensProbe extends Structure {
    public static final MapCodec<HuygensProbe> CODEC = simpleCodec(HuygensProbe::new);
    public static Supplier<StructureType<HuygensProbe>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    static final int WEST = 9, EAST = 20, SIDE = 9;

    HuygensProbe(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = TitanTerrain.HUYGENS_X, z = TitanTerrain.HUYGENS_Z;
        if (!JupiterArt.fixedChunk(ctx.chunkPos().x(), ctx.chunkPos().z(), x, z, Harbour.GRID)) return Optional.empty();
        int y = TitanTerrain.at(x, z, TitanDensity.salt(ctx.randomState())).height();
        return Optional.of(new GenerationStub(new BlockPos(x, y, z), b -> b.addPiece(new Piece(y))));
    }

    public static final class Piece extends StructurePiece {
        private final int y;

        Piece(int y) {
            super(PIECE.get(), 0, new BoundingBox(TitanTerrain.HUYGENS_X - WEST, y - 1, TitanTerrain.HUYGENS_Z - SIDE, TitanTerrain.HUYGENS_X + EAST, y + 3, TitanTerrain.HUYGENS_Z + SIDE));
            this.y = y;
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("Y", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("Y", this.y);
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box, ChunkPos chunk, BlockPos reference) {
            for (BlockPos at : BlockPos.betweenClosed(Math.max(box.minX(), this.boundingBox.minX()), Math.max(box.minY(), this.boundingBox.minY()), Math.max(box.minZ(), this.boundingBox.minZ()),
                    Math.min(box.maxX(), this.boundingBox.maxX()), Math.min(box.maxY(), this.boundingBox.maxY()), Math.min(box.maxZ(), this.boundingBox.maxZ()))) {
                BlockState state = cell(at.getX() - TitanTerrain.HUYGENS_X, at.getY() - this.y, at.getZ() - TitanTerrain.HUYGENS_Z);
                if (state == null) continue;
                level.setBlock(at, state, Block.UPDATE_CLIENTS);
                if (state.is(Blocks.CHEST)) Harbour.loot(level, at, "huygens_probe");
                if (level.getBlockEntity(at) instanceof LecternBlockEntity lectern) lectern.setBook(plaque("Huygens", "huygens", 3));
            }
        }

        /** x along the furrow (it came sliding from the east), y over the ground. */
        private static BlockState cell(int x, int y, int z) {
            double d = Math.hypot(x, z);
            if (y == -1) {
                if (d < 2.9) return Content.MACHINE_CASING.get().defaultBlockState();
                return x > 2 && x < 12 && Math.abs(z) <= (x < 7 ? 1 : 0) ? Content.ORGANIC_SAND.get().defaultBlockState() : null; // the furrow
            }
            if (y == 0) {
                if (d < 0.5) return Blocks.CUT_COPPER.waxed().unaffected().defaultBlockState();
                if (d < 2.9) return d > 2.1 ? Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE.defaultBlockState() : Blocks.CUT_COPPER_SLAB.waxed().unaffected().defaultBlockState(); // foil, a thin rim
                if (x == -4 && z == -3) return Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, Direction.WEST);
                if (x == -4 && z == 3) return Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, Direction.WEST).setValue(LecternBlock.HAS_BOOK, true);
                if (d > 5.6 && d < 6.7 && Math.floorMod(x + 2 * z, 3) == 0 && x < 6) return Content.TITAN_ICE_ROCK.get().defaultBlockState(); // the ring of stones
                if (Math.hypot((x - 15) / 4.6, (z - 3) / 3.4) < 1) return Math.floorMod(x + z, 4) < 2 ? Blocks.CARPET.white().defaultBlockState() : Blocks.CARPET.orange().defaultBlockState(); // the parachute
                return z == 1 && x >= 4 && x <= 10 && x % 2 == 0 ? Blocks.TRIPWIRE.defaultBlockState() : null;
            }
            if (y == 1 && d == 0) return Blocks.LIGHTNING_ROD.waxed().unaffected().defaultBlockState();
            return null;
        }

    }

    /** The expedition's plaque beside a probe: the pages {@code book.spacers.<key>.1} and on. */
    static ItemStack plaque(String title, String key, int count) {
        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        List<Filterable<Component>> pages = IntStream.rangeClosed(1, count).mapToObj(i -> Filterable.passThrough((Component) Component.translatable("book.spacers." + key + "." + i))).toList();
        book.set(DataComponents.WRITTEN_BOOK_CONTENT, new WrittenBookContent(Filterable.passThrough(title), "Expedition", 0, pages, true));
        return book;
    }
}
