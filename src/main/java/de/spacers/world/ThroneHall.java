package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.world.ThroneHallLayout.Kind;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

/**
 * Structure {@code spacers:throne_hall}: the hall of the god of the sea, once, in the berg at {@link NeptuneIce#HALL_X} (docs/planeten/neptun-boss.md, Teil 13zz10).
 * {@link ThroneHallLayout} gives every cell, each chunk writes its own; whoever sits in it comes with {@code mob/SeaGod}.
 */
public final class ThroneHall extends Structure {
    public static final MapCodec<ThroneHall> CODEC = simpleCodec(ThroneHall::new);
    public static Supplier<StructureType<ThroneHall>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** How bright its lights are while he sleeps and once he is awake. */
    public static final int DIM = 1, BRIGHT = 15;

    ThroneHall(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    /** Its structure set spreads on a grid of 20 chunks with no offset; the hall's chunk is on it. */
    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = NeptuneIce.HALL_X, z = NeptuneIce.HALL_Z;
        if (!JupiterArt.fixedChunk(ctx.chunkPos().x(), ctx.chunkPos().z(), x, z, 1)) return Optional.empty();
        return Optional.of(new GenerationStub(new BlockPos(x, ThroneHallLayout.LEVEL, z), b -> b.addPiece(new Piece())));
    }

    public static BlockState light(int level) {
        return Blocks.LIGHT.defaultBlockState().setValue(LightBlock.LEVEL, level);
    }

    public static BlockState state(Kind k) {
        return switch (k) {
            case NONE, AIR -> Blocks.AIR.defaultBlockState();
            case ICE -> Content.HOT_ICE.get().defaultBlockState();
            case HEAVY -> Content.HEAVY_ICE.get().defaultBlockState();
            case PALE -> Blocks.PACKED_ICE.defaultBlockState();
            case DEEP -> Blocks.BLUE_ICE.defaultBlockState();
            case LIGHT -> light(DIM);
        };
    }

    public static final class Piece extends StructurePiece {
        private static final int X = NeptuneIce.HALL_X, Y = ThroneHallLayout.LEVEL, Z = NeptuneIce.HALL_Z, R = ThroneHallLayout.REACH_X;

        Piece() {
            super(PIECE.get(), 0, new BoundingBox(X - R, Y, Z + ThroneHallLayout.NORTH, X + R, Y + ThroneHallLayout.UP, Z + ThroneHallLayout.SOUTH));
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
                Kind k = ThroneHallLayout.kind(at.getX() - X, at.getY() - Y, at.getZ() - Z);
                if (k != Kind.NONE) level.setBlock(at, state(k), Block.UPDATE_CLIENTS);
            }
        }
    }
}
