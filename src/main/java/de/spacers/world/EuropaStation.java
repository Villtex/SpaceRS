package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.power.BatteryBlock;
import de.spacers.world.EuropaStationLayout.Kind;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.ProblemReporter;
import net.minecraft.util.RandomSource;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.EntityType;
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
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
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
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.loot.LootTable;

/**
 * Structure {@code spacers:europa_station}: the drilling station with its base under the ice, once, at
 * {@link EuropaTerrain#STATION_X} (docs/planeten/europa-bohrstation.md). One piece stores the anchor, the thickness of the ice, the depth of the
 * sea and the seed; {@link EuropaStationLayout} gives every cell, each chunk writes its own.
 */
public final class EuropaStation extends Structure {
    public static final MapCodec<EuropaStation> CODEC = simpleCodec(EuropaStation::new);
    public static Supplier<StructureType<EuropaStation>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** Legs reach at most this far down to the ground, struts this far up to the ice. */
    static final int LEGS = 16, STRUTS = 12;

    EuropaStation(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    /** Its structure set spreads on a grid of 8 chunks with no offset; the station's chunk is on it. */
    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        int x = ctx.chunkPos().getMiddleBlockX(), z = ctx.chunkPos().getMiddleBlockZ();
        if (x != EuropaTerrain.STATION_X || z != EuropaTerrain.STATION_Z) return Optional.empty();
        EuropaTerrain.Column c = EuropaTerrain.at(x, z, EuropaDensity.salt(ctx.randomState()));
        return Optional.of(new GenerationStub(new BlockPos(x, c.top(), z),
                b -> b.addPiece(new Piece(x, c.top(), z, c.bottom() - c.top(), c.floor() - c.top(), ctx.seed()))));
    }

    /** The melting head at the end of the drill string; the console finds it by this block. */
    static BlockState head() {
        return Blocks.CUT_COPPER.waxed().oxidized().defaultBlockState();
    }

    public static final class Piece extends StructurePiece {
        private final int x, floor, z, under, ground;
        private final long seed;
        private final EuropaStationLayout plan;

        Piece(int x, int floor, int z, int under, int ground, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - EuropaStationLayout.REACH, floor + ground - LEGS, z - EuropaStationLayout.REACH,
                    x + EuropaStationLayout.REACH, floor + EuropaStationLayout.UP, z + EuropaStationLayout.REACH));
            this.x = x;
            this.floor = floor;
            this.z = z;
            this.under = under;
            this.ground = ground;
            this.seed = seed;
            this.plan = new EuropaStationLayout(seed, under, ground);
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Floor", 0), tag.getIntOr("Z", 0), tag.getIntOr("Under", -30), tag.getIntOr("Ground", -110), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", this.x);
            tag.putInt("Floor", this.floor);
            tag.putInt("Z", this.z);
            tag.putInt("Under", this.under);
            tag.putInt("Ground", this.ground);
            tag.putLong("Seed", this.seed);
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            for (int xx = Math.max(box.minX(), this.boundingBox.minX()); xx <= Math.min(box.maxX(), this.boundingBox.maxX()); xx++) {
                for (int zz = Math.max(box.minZ(), this.boundingBox.minZ()); zz <= Math.min(box.maxZ(), this.boundingBox.maxZ()); zz++) {
                    int dx = xx - this.x, dz = zz - this.z;
                    for (int dy = EuropaStationLayout.UP; dy >= this.ground; dy--) {
                        Kind k = this.plan.kind(dx, dy, dz);
                        if (k == Kind.NONE) continue;
                        at.set(xx, this.floor + dy, zz);
                        if (!box.isInside(at)) continue;
                        BlockState state = this.state(k, dx, dy, dz);
                        boolean wet = k == Kind.CHAIN_WET || k == Kind.BARS_WET || k == Kind.CABLE || k == Kind.CHEST_TOOLS;
                        if (wet && level.getFluidState(at).is(FluidTags.WATER)) state = state.setValue(BlockStateProperties.WATERLOGGED, true);
                        level.setBlock(at, state, Block.UPDATE_CLIENTS);
                        String loot = switch (k) {
                            case CHEST_SUPPLIES -> "supplies";
                            case CHEST_LOG -> "log";
                            case CHEST_LAB -> "lab";
                            case CHEST_TOOLS -> "tools";
                            case CHEST_BELL -> "bell";
                            default -> null;
                        };
                        if (loot != null) RandomizableContainer.setBlockEntityLootTable(level, RandomSource.create(Mth.getSeed(at)), at.immutable(), loot(loot));
                        if (k == Kind.SPAWNER) fill(level, at, Content.ECHO_HUNTER.get(), random);
                        if (k == Kind.LEG) extend(level, box, at.immutable(), Direction.DOWN, LEGS, state);
                        if (k == Kind.STRUT) extend(level, box, at.immutable(), Direction.UP, STRUTS, state);
                    }
                }
            }
        }

        private static ResourceKey<LootTable> loot(String part) {
            return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/europa_station_" + part));
        }

        /** Goes on with {@code fill} from {@code from} until it meets something solid. */
        private static void extend(WorldGenLevel level, BoundingBox box, BlockPos from, Direction d, int most, BlockState fill) {
            BlockPos.MutableBlockPos p = from.mutable();
            for (int i = 0; i < most; i++) {
                p.move(d);
                if (!box.isInside(p) || !level.getBlockState(p).canBeReplaced()) return;
                level.setBlock(p, fill, Block.UPDATE_CLIENTS);
            }
        }

        /** A spawner for a small room: one at a time, two at most. */
        static void fill(WorldGenLevel level, BlockPos at, EntityType<?> type, RandomSource random) {
            if (!(level.getBlockEntity(at) instanceof SpawnerBlockEntity spawner)) return;
            CompoundTag few = new CompoundTag();
            few.putInt("SpawnCount", 1);
            few.putInt("MaxNearbyEntities", 2);
            spawner.loadCustomOnly(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), few));
            spawner.setEntityId(type, random);
        }

        private BlockState state(Kind k, int x, int y, int z) {
            Direction facing = Direction.from2DDataValue(this.plan.facing(x, y, z));
            return switch (k) {
                case WATER -> Blocks.WATER.defaultBlockState();
                case SHELL -> Blocks.CONCRETE.white().defaultBlockState();
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case FLOOR -> Blocks.POLISHED_ANDESITE.defaultBlockState();
                case FRAME, LEG, STRUT -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case ACCENT -> Blocks.CONCRETE.yellow().defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case TITANIUM -> Content.TITANIUM_BLOCK.get().defaultBlockState();
                case COPPER -> head();
                case ICE -> Content.EUROPA_ICE.get().defaultBlockState();
                case SALT -> Content.SALT_ICE.get().defaultBlockState();
                case PLUG -> Blocks.PACKED_ICE.defaultBlockState();
                case SNOW -> Blocks.SNOW.defaultBlockState();
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case SLAB -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState();
                case STEP -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, facing);
                case LADDER -> Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, facing);
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, facing)
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case LAMP -> Blocks.COPPER_BULB.waxed().unaffected().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
                case LIGHT -> Blocks.SEA_LANTERN.defaultBlockState();
                case TORCH -> Blocks.REDSTONE_TORCH.defaultBlockState();
                case CHAIN, CHAIN_WET -> Blocks.IRON_CHAIN.defaultBlockState();
                case BARS, BARS_WET -> bars(x, y, z);
                case CABLE -> cable(x, y, z);
                case BATTERY -> Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, facing);
                case GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case SOLAR -> Content.SOLAR_PANEL.get().defaultBlockState().setValue(de.spacers.power.SolarPanelBlock.FACING, facing);
                case CONSOLE -> Content.STATION_CONSOLE.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
                case SONAR -> Content.SONAR.get().defaultBlockState();
                case BED_FOOT, BED_HEAD -> Blocks.BED.white().defaultBlockState().setValue(BedBlock.FACING, facing)
                        .setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case BARREL -> Blocks.BARREL.defaultBlockState();
                case CARPET -> Blocks.CARPET.gray().defaultBlockState();
                case LECTERN -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing);
                case BREWING -> Blocks.BREWING_STAND.defaultBlockState();
                case CRAFTING -> Blocks.CRAFTING_TABLE.defaultBlockState();
                case SPAWNER -> Blocks.SPAWNER.defaultBlockState();
                case REEL -> Blocks.SPRUCE_PLANKS.defaultBlockState();
                case COIL -> Blocks.WOOL.black().defaultBlockState();
                case CHEST_SUPPLIES, CHEST_LOG, CHEST_LAB, CHEST_TOOLS, CHEST_BELL -> Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing);
                case NONE, AIR -> Blocks.AIR.defaultBlockState();
            };
        }

        /** Bars connect to every solid neighbour on the plan, because no neighbour updates run here. */
        private BlockState bars(int x, int y, int z) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                Kind n = this.plan.kind(x + d.getStepX(), y, z + d.getStepZ());
                if (n != Kind.NONE && n != Kind.AIR && n != Kind.WATER && n != Kind.SNOW && n != Kind.LADDER) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }

        /** The cable joins its neighbours on the plan: more cable, panels, machines. */
        private BlockState cable(int x, int y, int z) {
            BlockState s = Content.CABLE.get().defaultBlockState();
            for (Direction d : Direction.values()) {
                Kind n = this.plan.kind(x + d.getStepX(), y + d.getStepY(), z + d.getStepZ());
                s = s.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), n == Kind.CABLE || n == Kind.BATTERY || n == Kind.SOLAR || n == Kind.CONSOLE || n == Kind.SONAR);
            }
            return s;
        }
    }
}
