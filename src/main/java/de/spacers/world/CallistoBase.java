package de.spacers.world;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.power.BatteryBlock;
import de.spacers.world.CallistoBaseLayout.Kind;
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
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.RailBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.storage.loot.LootTable;

/**
 * Structures {@code spacers:callisto_base} (once, at the east rim of Valhalla's bright centre) and
 * {@code spacers:callisto_outpost} (small survey stations all over Callisto), docs/planeten/kallisto-forschungsbasis.md.
 * One piece stores kind, anchor, floor and seed; {@link CallistoBaseLayout} gives every cell, each chunk writes its own.
 */
public final class CallistoBase extends Structure {
    public enum Site {
        BASE, OUTPOST;

        static final Codec<Site> CODEC = Codec.STRING.xmap(s -> valueOf(s.toUpperCase(Locale.ROOT)), k -> k.name().toLowerCase(Locale.ROOT));
    }

    public static final MapCodec<CallistoBase> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(settingsCodec(i),
            Site.CODEC.fieldOf("kind").forGetter(s -> s.kind)).apply(i, CallistoBase::new));
    public static Supplier<StructureType<CallistoBase>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /**
     * The base's landing pad, near the east rim of Valhalla's bright centre (x -5,450, z -1,350, radius 700), Jupiter
     * 40° up in the east. Its structure set spreads on a grid of 8 chunks with no offset; this chunk is on it.
     */
    static final int BASE_CHUNK_X = -304, BASE_CHUNK_Z = -88;
    /** No outpost this close to the base. */
    static final int OUTPOST_GAP = 400;
    /** Footings reach at most this far down. */
    static final int FOOTING = 12;

    static final ResourceKey<LootTable> SUPPLIES = loot("supplies"), RADIO = loot("radio"), LAB = loot("lab"), STORES = loot("stores"),
            HELIUM = loot("reactor"), OUTPOST = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/callisto_outpost"));

    final Site kind;

    CallistoBase(StructureSettings settings, Site kind) {
        super(settings);
        this.kind = kind;
    }

    private static ResourceKey<LootTable> loot(String part) {
        return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/callisto_base_" + part));
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        ChunkPos chunk = ctx.chunkPos();
        int x = chunk.getMiddleBlockX(), z = chunk.getMiddleBlockZ();
        if (this.kind == Site.BASE && (chunk.x() != BASE_CHUNK_X || chunk.z() != BASE_CHUNK_Z)) return Optional.empty();
        if (this.kind == Site.OUTPOST && Math.abs(x - (BASE_CHUNK_X * 16 + 8)) < OUTPOST_GAP && Math.abs(z - (BASE_CHUNK_Z * 16 + 8)) < OUTPOST_GAP)
            return Optional.empty();
        int floor = ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
        long seed = ctx.seed() ^ chunk.pack() * 0x9E3779B97F4A7C15L;
        return Optional.of(new GenerationStub(new BlockPos(x, floor, z), b -> b.addPiece(new Piece(this.kind, x, floor, z, seed))));
    }

    /** The one piece; outposts turn: +u along {@code fwd}, +v along {@code side}. The base keeps u = x, v = z. */
    public static final class Piece extends StructurePiece {
        private final Site kind;
        private final int x, floor, z, reach, up;
        private final long seed;
        private final Direction fwd, side;
        private final CallistoBaseLayout plan;

        Piece(Site kind, int x, int floor, int z, long seed) {
            super(PIECE.get(), 0, box(kind, x, floor, z));
            this.kind = kind;
            this.x = x;
            this.floor = floor;
            this.z = z;
            this.seed = seed;
            this.reach = kind == Site.BASE ? CallistoBaseLayout.REACH : CallistoBaseLayout.OUTPOST_REACH;
            this.up = kind == Site.BASE ? CallistoBaseLayout.UP : CallistoBaseLayout.OUTPOST_UP;
            this.fwd = kind == Site.BASE ? Direction.EAST : Direction.from2DDataValue((int) (seed >>> 3) & 3);
            this.side = this.fwd.getClockWise();
            this.plan = new CallistoBaseLayout(seed);
        }

        private static BoundingBox box(Site kind, int x, int floor, int z) {
            int r = kind == Site.BASE ? CallistoBaseLayout.REACH : CallistoBaseLayout.OUTPOST_REACH;
            int up = kind == Site.BASE ? CallistoBaseLayout.UP : CallistoBaseLayout.OUTPOST_UP;
            return new BoundingBox(x - r, floor - CallistoBaseLayout.DOWN - FOOTING, z - r, x + r, floor + up, z + r);
        }

        public Piece(CompoundTag tag) {
            this(Site.values()[tag.getIntOr("Kind", 0)], tag.getIntOr("X", 0), tag.getIntOr("Floor", 0), tag.getIntOr("Z", 0), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("Kind", this.kind.ordinal());
            tag.putInt("X", this.x);
            tag.putInt("Floor", this.floor);
            tag.putInt("Z", this.z);
            tag.putLong("Seed", this.seed);
        }

        private Kind at(int u, int y, int v) {
            return this.kind == Site.BASE ? this.plan.kind(u, y, v) : CallistoBaseLayout.outpost(this.seed, u, y, v);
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
                    int dx = xx - this.x, dz = zz - this.z;
                    int u = dx * this.fwd.getStepX() + dz * this.fwd.getStepZ(), v = dx * this.side.getStepX() + dz * this.side.getStepZ();
                    for (int dy = this.up; dy >= -CallistoBaseLayout.DOWN; dy--) {
                        Kind k = this.at(u, dy, v);
                        if (k == Kind.NONE) continue;
                        at.set(xx, this.floor + dy, zz);
                        if (!box.isInside(at)) continue;
                        level.setBlock(at, this.state(k, u, dy, v), Block.UPDATE_CLIENTS);
                        if (k == Kind.SPAWNER && level.getBlockEntity(at) instanceof SpawnerBlockEntity spawner)
                            spawner.setEntityId(Content.FROST_TICK.get(), RandomSource.create(Mth.getSeed(at)));
                        ResourceKey<LootTable> loot = switch (k) {
                            case CHEST_SUPPLIES -> SUPPLIES;
                            case CHEST_RADIO -> RADIO;
                            case CHEST_LAB -> LAB;
                            case CHEST_STORES -> STORES;
                            case CHEST_OUTPOST -> OUTPOST;
                            case BARREL_HELIUM -> HELIUM;
                            default -> null;
                        };
                        if (loot != null) RandomizableContainer.setBlockEntityLootTable(level, RandomSource.create(Mth.getSeed(at)), at.immutable(), loot);
                        if (CallistoBaseLayout.footing(k, dy)) footing(level, box, at.immutable());
                    }
                }
            }
        }

        /** Fills the column under {@code top} down to the ground. */
        private static void footing(WorldGenLevel level, BoundingBox box, BlockPos top) {
            BlockState fill = Content.ICE_ROCK.get().defaultBlockState();
            BlockPos.MutableBlockPos p = top.mutable();
            for (int i = 0; i < FOOTING; i++) {
                p.move(Direction.DOWN);
                if (!box.isInside(p) || !level.getBlockState(p).canBeReplaced()) return;
                level.setBlock(p, fill, Block.UPDATE_CLIENTS);
            }
        }

        /** A plan facing (0 +z, 1 -x, 2 -z, 3 +x in plan terms) as a world direction. */
        private Direction dir(int f) {
            return switch (f) {
                case 0 -> this.side;
                case 1 -> this.fwd.getOpposite();
                case 2 -> this.side.getOpposite();
                default -> this.fwd;
            };
        }

        private BlockState state(Kind k, int u, int y, int v) {
            int f = this.kind == Site.BASE ? this.plan.facing(u, y, v) : 0;
            return switch (k) {
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case FLOOR -> Blocks.POLISHED_ANDESITE.defaultBlockState();
                case FRAME -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case ACCENT -> Blocks.CONCRETE.yellow().defaultBlockState();
                case POST -> Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
                case SLAB -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState();
                case SLAB_TOP -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case TITANIUM -> Content.TITANIUM_BLOCK.get().defaultBlockState();
                case DISH -> Blocks.CONCRETE.white().defaultBlockState();
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case PAD_DARK -> Blocks.CONCRETE.gray().defaultBlockState();
                case STAIR_UPPER, STAIR_LOWER -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, dir(f))
                        .setValue(StairBlock.HALF, k == Kind.STAIR_UPPER ? Half.BOTTOM : Half.TOP);
                case DUST -> Content.CALLISTO_DUST.get().defaultBlockState();
                case ICE -> Content.ICE_ROCK.get().defaultBlockState();
                case FROST -> Content.HOARFROST.get().defaultBlockState();
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, dir(f))
                        .setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case LAMP -> Blocks.COPPER_BULB.waxed().exposed().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
                case BED_FOOT, BED_HEAD -> Blocks.BED.white().defaultBlockState().setValue(BedBlock.FACING, dir(f))
                        .setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case BARREL, BARREL_HELIUM -> Blocks.BARREL.defaultBlockState();
                case BARS -> bars(u, y, v);
                case CARPET -> Blocks.CARPET.gray().defaultBlockState();
                case LECTERN -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, dir(f));
                case BREWING -> Blocks.BREWING_STAND.defaultBlockState();
                case CRAFTING -> Blocks.CRAFTING_TABLE.defaultBlockState();
                case LANTERN -> Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true);
                case SPAWNER -> Blocks.SPAWNER.defaultBlockState(); // frost ticks nest in it (13zc)
                case REACTOR -> Content.FUSION_REACTOR.get().defaultBlockState();
                case CABLE -> cable(u, y, v);
                case BATTERY -> Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, dir(f));
                case GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case SOLAR -> Content.SOLAR_PANEL.get().defaultBlockState().setValue(de.spacers.power.SolarPanelBlock.FACING, dir(f));
                case FUEL_PORT -> Content.FUEL_PORT.get().defaultBlockState();
                case ELECTROLYZER -> Content.ELECTROLYZER.get().defaultBlockState();
                case RAIL -> Blocks.RAIL.defaultBlockState().setValue(RailBlock.SHAPE, this.fwd.getAxis() == Direction.Axis.X ? RailShape.EAST_WEST : RailShape.NORTH_SOUTH);
                case PIPE -> Blocks.LIGHTNING_ROD.waxed().weathered().defaultBlockState().setValue(BlockStateProperties.FACING, this.fwd);
                case ROD -> Blocks.LIGHTNING_ROD.waxed().weathered().defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
                case PLATE -> Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE.defaultBlockState();
                case CHEST_SUPPLIES, CHEST_RADIO, CHEST_LAB, CHEST_STORES, CHEST_OUTPOST ->
                        Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, this.kind == Site.BASE ? dir(f) : this.fwd.getOpposite());
                default -> Blocks.AIR.defaultBlockState();
            };
        }

        /** Plan neighbour of (u, y, v) one step towards world direction {@code d}. */
        private Kind next(int u, int y, int v, Direction d) {
            int du = d.getStepX() * this.fwd.getStepX() + d.getStepZ() * this.fwd.getStepZ();
            int dv = d.getStepX() * this.side.getStepX() + d.getStepZ() * this.side.getStepZ();
            return at(u + du, y + d.getStepY(), v + dv);
        }

        /** Bars connect to every neighbouring solid cell of the plan, because no neighbour updates run here. */
        private BlockState bars(int u, int y, int v) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                Kind n = next(u, y, v, d);
                if (n != Kind.NONE && n != Kind.AIR) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }

        /** The cable joins its neighbours on the plan: more cable, the reactor, the battery. */
        private BlockState cable(int u, int y, int v) {
            BlockState s = Content.CABLE.get().defaultBlockState();
            for (Direction d : Direction.values()) {
                Kind n = next(u, y, v, d);
                s = s.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(d), n == Kind.CABLE || n == Kind.REACTOR || n == Kind.BATTERY);
            }
            return s;
        }
    }
}
