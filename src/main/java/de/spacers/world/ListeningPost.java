package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.power.BatteryBlock;
import de.spacers.power.SolarPanelBlock;
import de.spacers.world.ListeningPostLayout.Kind;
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
import net.minecraft.world.level.block.RotatedPillarBlock;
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
 * Structure {@code spacers:listening_post}: the radio station hung into a rift of Arbela Sulcus on Ganymede, once, at {@link GanymedeTerrain#POST_X}
 * (docs/planeten/ganymed-station.md). One piece stores the anchor and the seed; {@link ListeningPostLayout} gives every cell, each chunk writes its own.
 */
public final class ListeningPost extends Structure {
    public static final MapCodec<ListeningPost> CODEC = simpleCodec(ListeningPost::new);
    public static Supplier<StructureType<ListeningPost>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** Grid of its structure set, in chunks: the chunk on it next to the post starts it. */
    private static final int GRID = 8;
    /** The feet of masts and lamps reach at most this far down to the ground. */
    private static final int FEET = 4;

    ListeningPost(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = GanymedeTerrain.POST_X, z = GanymedeTerrain.POST_Z;
        if (!JupiterArt.fixedChunk(ctx.chunkPos().x(), ctx.chunkPos().z(), x, z, GRID)) return Optional.empty();
        int floor = ListeningPostLayout.floor(JovianDensity.ganymedeSalt(ctx.randomState()));
        return Optional.of(new GenerationStub(new BlockPos(x, floor, z), b -> b.addPiece(new Piece(x, floor, z, ctx.seed()))));
    }

    public static final class Piece extends StructurePiece {
        private final int x, floor, z;
        private final long seed;
        private final ListeningPostLayout plan;

        Piece(int x, int floor, int z, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - ListeningPostLayout.WEST, floor - ListeningPostLayout.DOWN, z - ListeningPostLayout.SIDE,
                    x + ListeningPostLayout.EAST, floor + ListeningPostLayout.UP, z + ListeningPostLayout.SIDE));
            this.x = x;
            this.floor = floor;
            this.z = z;
            this.seed = seed;
            this.plan = new ListeningPostLayout(seed);
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Floor", 0), tag.getIntOr("Z", 0), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", this.x);
            tag.putInt("Floor", this.floor);
            tag.putInt("Z", this.z);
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
                        if ((k == Kind.BARS || k == Kind.TIE) && !level.getBlockState(at).canBeReplaced()) continue; // they end at the ice
                        BlockState state = this.state(k, dx, yy - this.floor, dz);
                        level.setBlock(at, state, Block.UPDATE_CLIENTS);
                        String loot = switch (k) {
                            case CHEST_SUPPLIES -> "supplies";
                            case CHEST_LOG -> "log";
                            case CHEST_TOOLS -> "tools";
                            case CHEST_STORE -> "store";
                            case CHEST_FIELD -> "field";
                            case CHEST_CORE -> "core";
                            default -> null;
                        };
                        if (loot != null) RandomizableContainer.setBlockEntityLootTable(level, RandomSource.create(Mth.getSeed(at)), at.immutable(),
                                ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/listening_post_" + loot)));
                        if (k == Kind.SPAWNER) EuropaStation.Piece.fill(level, at, Content.FILING_SWARM.get(), random);
                        if (k == Kind.FOOT) for (int i = 1; i <= FEET && level.getBlockState(at.move(Direction.DOWN)).canBeReplaced(); i++) level.setBlock(at, state, Block.UPDATE_CLIENTS);
                    }
                }
            }
        }

        private BlockState state(Kind k, int x, int y, int z) {
            Direction facing = Direction.from2DDataValue(this.plan.facing(x, y, z));
            return switch (k) {
                case NONE, AIR -> Blocks.AIR.defaultBlockState();
                case HULL -> Blocks.CUT_COPPER.waxed().unaffected().defaultBlockState();
                case RIB, FOOT -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case FLOOR -> Blocks.POLISHED_TUFF.defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case SKIRT, CHAMFER -> Blocks.CUT_COPPER_STAIRS.waxed().unaffected().defaultBlockState().setValue(StairBlock.FACING, facing)
                        .setValue(StairBlock.HALF, k == Kind.SKIRT ? Half.TOP : Half.BOTTOM);
                case GRATE -> Blocks.COPPER_GRATE.waxed().unaffected().defaultBlockState();
                case ACCENT -> Blocks.CONCRETE.white().defaultBlockState();
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case POST -> Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
                case POLE -> Blocks.IRON_BARS.defaultBlockState();
                case KNOT -> Blocks.CHISELED_COPPER.waxed().unaffected().defaultBlockState();
                case COIL -> Blocks.COPPER_BLOCK.waxed().unaffected().defaultBlockState();
                case ROD -> Blocks.LIGHTNING_ROD.waxed().unaffected().defaultBlockState();
                case WIRE_X, WIRE_Z -> Blocks.COPPER_CHAIN.waxed().unaffected().defaultBlockState().setValue(RotatedPillarBlock.AXIS, k == Kind.WIRE_X ? Direction.Axis.X : Direction.Axis.Z);
                case CHAIN -> Blocks.IRON_CHAIN.defaultBlockState();
                case TIE -> Blocks.IRON_CHAIN.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.X);
                case BARS -> bars(x, y, z);
                case LADDER -> Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, facing);
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, facing)
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case LAMP -> Blocks.COPPER_BULB.waxed().unaffected().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
                case CABLE -> cable(x, y, z);
                case SOLAR -> Content.SOLAR_PANEL.get().defaultBlockState().setValue(SolarPanelBlock.FACING, facing);
                case BATTERY -> Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, facing);
                case AIR_GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case FINDER -> Content.DIRECTION_FINDER.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case RACK -> Content.RADIO_RACK.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case WINCH -> Content.WINCH.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case CALL -> Content.WINCH_CALL.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case LODESTONE -> Blocks.LODESTONE.defaultBlockState();
                case DESK -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                case PANEL -> Blocks.DAYLIGHT_DETECTOR.defaultBlockState();
                case SEAT -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, facing);
                case LECTERN -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing);
                case CARPET -> Blocks.CARPET.lightBlue().defaultBlockState();
                case BED_FOOT, BED_HEAD -> Blocks.BED.lightBlue().defaultBlockState().setValue(BedBlock.FACING, facing)
                        .setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case CAULDRON -> Blocks.CAULDRON.defaultBlockState();
                case TABLE -> (z < 0 ? Blocks.CRAFTING_TABLE : Blocks.CARTOGRAPHY_TABLE).defaultBlockState();
                case POT -> Blocks.DECORATED_POT.defaultBlockState();
                case BARREL -> Blocks.BARREL.defaultBlockState();
                case SPAWNER -> Blocks.SPAWNER.defaultBlockState();
                case ICE -> Blocks.BLUE_ICE.defaultBlockState();
                case FROST -> Content.HOARFROST.get().defaultBlockState();
                case CHEST_SUPPLIES, CHEST_LOG, CHEST_TOOLS, CHEST_STORE, CHEST_FIELD, CHEST_CORE -> Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing);
            };
        }

        /** Bars connect to every solid neighbour on the plan, because no neighbour updates run here. */
        private BlockState bars(int x, int y, int z) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                Kind n = this.plan.kind(x + d.getStepX(), y, z + d.getStepZ());
                if (n != Kind.NONE && n != Kind.AIR && n != Kind.CABLE && n != Kind.LADDER) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }

        /** The cable joins its neighbours on the plan: more cable, panels, batteries, what takes power. */
        private BlockState cable(int x, int y, int z) {
            BlockState s = Content.CABLE.get().defaultBlockState();
            for (Direction d : Direction.values()) {
                Kind n = this.plan.kind(x + d.getStepX(), y + d.getStepY(), z + d.getStepZ());
                s = s.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), n == Kind.CABLE || n == Kind.SOLAR || n == Kind.BATTERY || n == Kind.AIR_GENERATOR || n == Kind.FINDER || n == Kind.WINCH);
            }
            return s;
        }
    }
}
