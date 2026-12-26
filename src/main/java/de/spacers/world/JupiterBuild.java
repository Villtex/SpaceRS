package de.spacers.world;

import java.util.Locale;
import java.util.Optional;
import java.util.function.LongFunction;
import java.util.function.Supplier;

import org.jspecify.annotations.Nullable;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.power.BatteryBlock;
import de.spacers.power.BatteryBlockEntity;
import de.spacers.power.ElectrolyzerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CopperBulbBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.HangingMossBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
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
 * The floating builds of Jupiter (docs/planeten/jupiter-bauwerke.md, Teile 13y1, 13y2) and Saturn (docs/planeten/saturn-sechseck.md, Teil 13zv) and those on
 * Uranus' core (docs/planeten/uranus-bauwerke.md, Teil 13zz2) and over Neptune (docs/planeten/neptun-bauwerke.md, Teil 13zz8): one structure type for probe, lightning station, observatory, refinery, tanker wreck, the
 * skeleton, Cassini's and Voyager's buoys, the diamond catcher and the crushed diving ship, told apart by {@code kind} in the structure JSON. Each has a fixed height
 * band, on Uranus it stands on level ground ({@link #site}); the piece
 * stores kind, anchor, turn and seed, its plan ({@link JupiterArt.Plan}) gives every cell, each chunk writes its own.
 */
public final class JupiterBuild extends Structure {
    public enum Kind {
        PROBE(JupiterProbeLayout.REACH, JupiterProbeLayout.DOWN, JupiterProbeLayout.UP, 88, 22, JupiterProbeLayout::new),
        LIGHTNING(LightningStationLayout.REACH, LightningStationLayout.DOWN, LightningStationLayout.UP, 160, 55, LightningStationLayout::new),
        OBSERVATORY(ObservatoryLayout.REACH, ObservatoryLayout.DOWN, ObservatoryLayout.UP, 850, 100, ObservatoryLayout::new),
        REFINERY(RefineryLayout.REACH, RefineryLayout.DOWN, RefineryLayout.UP, 400, 1, RefineryLayout::new),
        WRECK(TankerWreckLayout.REACH, TankerWreckLayout.DOWN, TankerWreckLayout.UP, 400, 200, TankerWreckLayout::new),
        SKELETON(SkeletonLayout.REACH, SkeletonLayout.DOWN, SkeletonLayout.UP, SkeletonLayout.LEVEL, 1, seed -> SkeletonLayout::block),
        CASSINI(CassiniLayout.REACH, CassiniLayout.DOWN, CassiniLayout.UP, 885, 1, seed -> CassiniLayout::block),
        CATCHER(CatcherLayout.REACH, CatcherLayout.DOWN, CatcherLayout.UP, 0, 1, CatcherLayout::of),
        DIVER(DiverLayout.REACH, DiverLayout.DOWN, DiverLayout.UP, 0, 1, seed -> DiverLayout::block),
        VOYAGER(VoyagerLayout.REACH, VoyagerLayout.DOWN, VoyagerLayout.UP, VoyagerLayout.LEVEL, 1, seed -> VoyagerLayout::block);

        static final Codec<Kind> CODEC = Codec.STRING.xmap(s -> valueOf(s.toUpperCase(Locale.ROOT)), k -> k.name().toLowerCase(Locale.ROOT));
        final int reach, down, up, low, spread;
        final LongFunction<JupiterArt.Plan> plan;
        final ResourceKey<LootTable> loot;

        Kind(int reach, int down, int up, int low, int spread, LongFunction<JupiterArt.Plan> plan) {
            this.reach = reach;
            this.down = down;
            this.up = up;
            this.low = low;
            this.spread = spread;
            this.plan = plan;
            this.loot = loot((this.onSaturn() ? "saturn_" : this.onUranus() ? "uranus_" : this.onNeptune() ? "neptune_" : "jupiter_") + name().toLowerCase(Locale.ROOT));
        }

        static ResourceKey<LootTable> loot(String name) {
            return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/" + name));
        }

        boolean onSaturn() {
            return this == SKELETON || this == CASSINI;
        }

        /** Its place is the same in every world, and it does not turn. */
        boolean fixed() {
            return this.onSaturn() || this.onNeptune();
        }

        boolean onNeptune() {
            return this == VOYAGER;
        }

        boolean onUranus() {
            return this == CATCHER || this == DIVER;
        }
    }

    public static final MapCodec<JupiterBuild> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(settingsCodec(i),
            Kind.CODEC.fieldOf("kind").forGetter(s -> s.kind)).apply(i, JupiterBuild::new));
    public static Supplier<StructureType<JupiterBuild>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** The observatory only over the polar clouds, under the aurora (70°). */
    static final int POLAR_Z = 29_000;
    /**
     * Refinery, wrecks and the builds on Saturn and Neptune stand at fixed places (Teil 13y2): their structure sets spread with no random offset, so the
     * candidates form a grid of this many chunks for the wrecks (575 for the refinery, 1,969 for the skeleton, 20 for Cassini's buoy, 40 for Voyager's: their chunks are on it); a wreck goes
     * to the grid chunk nearest its cyclone's eye, within ±4 chunks, which keeps it inside the eye and in Vanilla's reach.
     */
    static final int WRECK_GRID = 8;

    final Kind kind;

    JupiterBuild(StructureSettings settings, Kind kind) {
        super(settings);
        this.kind = kind;
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        ChunkPos chunk = ctx.chunkPos();
        int x = chunk.getMiddleBlockX(), z = chunk.getMiddleBlockZ();
        if (this.kind == Kind.OBSERVATORY && Math.abs(z) < POLAR_Z) return Optional.empty();
        if (this.kind.onUranus()) return this.site(ctx, x, z);
        if (this.kind == Kind.REFINERY || this.kind == Kind.WRECK || this.kind.fixed()) {
            double[] spot = switch (this.kind) {
                case REFINERY -> new double[] { JupiterAir.SPOT_X, JupiterAir.SPOT_Z };
                case SKELETON -> new double[] { SaturnAir.HEX_X, SaturnAir.HEX_Z };
                case CASSINI -> new double[] { CassiniLayout.X, CassiniLayout.Z };
                case VOYAGER -> new double[] { VoyagerLayout.X, VoyagerLayout.Z };
                default -> JupiterAir.ringEye(x, z);
            };
            if (spot == null || !JupiterArt.fixedChunk(chunk.x(), chunk.z(), (int) Math.floor(spot[0]), (int) Math.floor(spot[1]), this.kind == Kind.WRECK ? WRECK_GRID : 1)) return Optional.empty();
            x = (int) Math.floor(spot[0]);
            z = (int) Math.floor(spot[1]);
        }
        long seed = ctx.seed() ^ chunk.pack() * 0x9E3779B97F4A7C15L ^ this.kind.ordinal();
        int y = this.kind.low + (int) Math.floorMod(seed >>> 7, (long) this.kind.spread), bx = x, bz = z;
        return Optional.of(new GenerationStub(new BlockPos(x, y, z), b -> b.addPiece(new Piece(this.kind, bx, y, bz, seed))));
    }

    /** Farthest the search for level ground goes from the middle of the chunk, and its steps; how uneven the ground may be under the catcher and the ship. */
    private static final int SEARCH = 24, STEP = 8, DUNES = 12, FLAT = 2;

    /** The most level spot near x/z: for the catcher in the dunes with black ice in sight, to which it turns, for the ship on the ice. */
    private Optional<GenerationStub> site(GenerationContext ctx, int x, int z) {
        long salt = UranusDensity.salt(ctx.randomState()), seed = ctx.seed() ^ ctx.chunkPos().pack() * 0x9E3779B97F4A7C15L ^ this.kind.ordinal();
        boolean ship = this.kind == Kind.DIVER;
        int best = (ship ? FLAT : DUNES) + 1, bx = 0, by = 0, bz = 0;
        for (int dx = -SEARCH; dx <= SEARCH; dx += STEP)
            for (int dz = -SEARCH; dz <= SEARCH; dz += STEP) {
                UranusTerrain.Column mid = UranusTerrain.at(x + dx, z + dz, salt);
                if (mid.region() != (ship ? UranusTerrain.ICE : UranusTerrain.DUNES)) continue;
                int uneven = uneven(x + dx, z + dz, this.kind.reach, best, salt);
                if (uneven >= best) continue;
                best = uneven;
                bx = x + dx;
                by = mid.height();
                bz = z + dz;
            }
        if (best > (ship ? FLAT : DUNES)) return Optional.empty();
        if (!ship) {
            Direction ice = ice(bx, bz, salt);
            if (ice == null) return Optional.empty();
            seed = seed & ~(3L << 3) | (long) ice.get2DDataValue() << 3; // the piece reads its turn from these bits
        }
        int ax = bx, ay = by, az = bz;
        long s = seed;
        return Optional.of(new GenerationStub(new BlockPos(ax, ay, az), b -> b.addPiece(new Piece(this.kind, ax, ay, az, s))));
    }

    /** Highest less lowest of everything within {@code r} blocks; stops looking at {@code enough}. */
    private static int uneven(int x, int z, int r, int enough, long salt) {
        int low = Integer.MAX_VALUE, high = Integer.MIN_VALUE;
        for (int dx = -r; dx <= r; dx += STEP)
            for (int dz = -r; dz <= r; dz += STEP) {
                if (dx * dx + dz * dz > r * r) continue;
                UranusTerrain.Column c = UranusTerrain.at(x + dx, z + dz, salt);
                low = Math.min(low, c.height());
                high = Math.max(high, c.top());
                if (high - low >= enough) return enough;
            }
        return high - low;
    }

    /** Which way the nearest black ice lies, within 260 blocks, or null. */
    private static @Nullable Direction ice(int x, int z, long salt) {
        for (int d = CatcherLayout.REACH; d <= 260; d += 20)
            for (Direction way : Direction.Plane.HORIZONTAL)
                if (UranusTerrain.at(x + d * way.getStepX(), z + d * way.getStepZ(), salt).region() == UranusTerrain.ICE) return way;
        return null;
    }

    /** Which way +u and +w of a build with this seed look, unless its kind never turns. */
    static Direction forward(long seed) {
        return Direction.from2DDataValue((int) (seed >>> 3) & 3);
    }

    static Direction sideways(long seed) {
        return (seed >>> 5 & 1) == 0 ? forward(seed).getCounterClockWise() : forward(seed).getClockWise();
    }

    /** The one piece; +u along {@code fwd}, +w along {@code side} (the probe turns itself, the builds on Saturn and Neptune never turn: u = x, w = z). */
    public static final class Piece extends StructurePiece {
        private final Kind kind;
        private final int x, y, z;
        private final long seed;
        private final Direction fwd, side;
        private final JupiterArt.Plan plan;

        Piece(Kind kind, int x, int y, int z, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - kind.reach, y - kind.down, z - kind.reach, x + kind.reach, y + kind.up, z + kind.reach));
            this.kind = kind;
            this.x = x;
            this.y = y;
            this.z = z;
            this.seed = seed;
            boolean turns = kind != Kind.PROBE && !kind.fixed();
            this.fwd = turns ? forward(seed) : Direction.EAST;
            this.side = turns ? sideways(seed) : Direction.SOUTH;
            this.plan = kind.plan.apply(seed);
        }

        public Piece(CompoundTag tag) {
            this(Kind.values()[tag.getIntOr("Kind", 0)], tag.getIntOr("X", 0), tag.getIntOr("Y", 0), tag.getIntOr("Z", 0), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("Kind", this.kind.ordinal());
            tag.putInt("X", this.x);
            tag.putInt("Y", this.y);
            tag.putInt("Z", this.z);
            tag.putLong("Seed", this.seed);
        }

        int u(int dx, int dz) {
            return dx * this.fwd.getStepX() + dz * this.fwd.getStepZ();
        }

        int w(int dx, int dz) {
            return dx * this.side.getStepX() + dz * this.side.getStepZ();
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
                    int u = this.u(xx - this.x, zz - this.z), w = this.w(xx - this.x, zz - this.z);
                    for (int dy = -this.kind.down; dy <= this.kind.up; dy++) {
                        JupiterArt a = this.plan.block(u, dy, w);
                        if (a == JupiterArt.NONE) continue;
                        at.set(xx, this.y + dy, zz);
                        if (!box.isInside(at)) continue;
                        if (a == JupiterArt.CHEST || a == JupiterArt.CHEST_SUPPLIES || a == JupiterArt.CHEST_YIELD) {
                            createChest(level, box, RandomSource.create(Mth.getSeed(at)), at.immutable(), this.loot(a),
                                    Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, this.kind == Kind.REFINERY ? this.fwd : this.fwd.getOpposite()));
                            continue;
                        }
                        level.setBlock(at, this.state(a, u, dy, w), Block.UPDATE_CLIENTS);
                        if (a == JupiterArt.PLAQUE && level.getBlockEntity(at) instanceof LecternBlockEntity lectern) lectern.setBook(switch (this.kind) {
                            case CATCHER -> HuygensProbe.plaque("Log", "catcher_log", 7);
                            case DIVER -> HuygensProbe.plaque("Log", "diver_log", 4);
                            case VOYAGER -> HuygensProbe.plaque("Voyager 2", "voyager", 3);
                            default -> HuygensProbe.plaque("Cassini", "cassini", 3);
                        });
                        if (a == JupiterArt.BARREL_TITANIUM) Harbour.loot(level, at, "uranus_catcher_titanium");
                        if (a == JupiterArt.CONSOLE && level.getBlockEntity(at) instanceof StationMachineBlockEntity console) console.seed = this.seed;
                        if (a == JupiterArt.LEG || dy == -1 && (a == JupiterArt.ROCK || a == JupiterArt.BLACK_ICE)) this.fill(level, at, a == JupiterArt.LEG ? a : JupiterArt.ROCK);
                        if (a == JupiterArt.COLLECTOR) level.scheduleTick(at, Content.LIGHTNING_COLLECTOR.get(), 20);
                        // the station's batteries were left half to fully charged: the loot
                        if (level.getBlockEntity(at) instanceof BatteryBlockEntity b) b.charge(100_000 + (int) Math.floorMod(Mth.getSeed(at), 100_001L));
                    }
                }
            }
        }

        private ResourceKey<LootTable> loot(JupiterArt chest) {
            if (chest == JupiterArt.CHEST) return this.kind.loot;
            return switch (this.kind) {
                case SKELETON -> Kind.loot("saturn_skeleton_stores");
                case CATCHER -> Kind.loot(chest == JupiterArt.CHEST_YIELD ? "uranus_catcher_yield" : "uranus_catcher_supplies");
                case DIVER -> Kind.loot("uranus_diver_stern");
                default -> this.kind.loot;
            };
        }

        /** Goes on downwards from {@code from} to the ground, where that lies deeper than under the middle. */
        private void fill(WorldGenLevel level, BlockPos from, JupiterArt a) {
            BlockPos.MutableBlockPos at = from.mutable();
            for (int i = 0; i < DUNES && level.getBlockState(at.move(Direction.DOWN)).canBeReplaced(); i++) level.setBlock(at, this.state(a, 0, 0, 0), Block.UPDATE_CLIENTS);
        }

        private BlockState state(JupiterArt a, int u, int y, int w) {
            Direction back = this.fwd.getOpposite();
            return switch (a) {
                // the ice station module, as IceStation writes it
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case FRAME -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case ACCENT -> Blocks.CONCRETE.yellow().defaultBlockState();
                case POST -> Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
                case SLAB -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState();
                case SLAB_TOP -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                case STAIR_UPPER, STAIR_LOWER -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, w > 0 ? this.side.getOpposite() : this.side)
                        .setValue(StairBlock.HALF, a == JupiterArt.STAIR_UPPER ? Half.BOTTOM : Half.TOP);
                case FLOOR -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case SOLAR -> Content.SOLAR_PANEL.get().defaultBlockState();
                case CARPET -> Blocks.CARPET.gray().defaultBlockState();
                case BARREL -> Blocks.BARREL.defaultBlockState();
                case BARS -> this.bars(u, y, w);
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, this.kind == Kind.OBSERVATORY ? back : this.kind == Kind.CATCHER ? this.side : this.fwd)
                        .setValue(DoorBlock.HALF, a == JupiterArt.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case BUTTON_NEG, BUTTON_POS -> Blocks.STONE_BUTTON.defaultBlockState().setValue(FaceAttachedHorizontalDirectionalBlock.FACE, AttachFace.WALL)
                        .setValue(HorizontalDirectionalBlock.FACING, a == JupiterArt.BUTTON_NEG ? back : this.fwd);
                case BED_FOOT, BED_HEAD -> Blocks.BED.white().defaultBlockState().setValue(BedBlock.FACING, this.fwd)
                        .setValue(BedBlock.PART, a == JupiterArt.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case DESK -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, back);
                case LANTERN -> Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true);
                // probe
                case TITANIUM -> Content.TITANIUM_HULL.get().defaultBlockState();
                case BAND -> Blocks.CUT_COPPER.waxed().exposed().defaultBlockState();
                case SHIELD -> Content.HEAT_SHIELD.get().defaultBlockState();
                case MELT -> Blocks.MAGMA_BLOCK.defaultBlockState();
                case SCORCH -> Blocks.BLACKSTONE.defaultBlockState();
                case LIGHT -> Blocks.COPPER_BULB.waxed().weathered().defaultBlockState().setValue(CopperBulbBlock.LIT, true);
                case CHUTE_WHITE -> Blocks.WOOL.white().defaultBlockState();
                case CHUTE_ORANGE -> Blocks.WOOL.orange().defaultBlockState();
                case CHAIN -> Blocks.IRON_CHAIN.defaultBlockState();
                case DEBRIS -> (Mth.getSeed(u, y, w) & 1) == 0 ? Content.TITANIUM_HULL.get().defaultBlockState() : Content.HEAT_SHIELD.get().defaultBlockState();
                // lightning station
                case CONDUCTOR -> Blocks.COPPER_BLOCK.waxed().exposed().defaultBlockState();
                case CROWN -> Blocks.CUT_COPPER_SLAB.waxed().exposed().defaultBlockState();
                case ROD_UP -> Blocks.LIGHTNING_ROD.waxed().exposed().defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
                case ROD_DOWN -> Blocks.LIGHTNING_ROD.waxed().exposed().defaultBlockState().setValue(BlockStateProperties.FACING, Direction.DOWN);
                case INSULATOR -> Blocks.STAINED_GLASS.lightBlue().defaultBlockState();
                case COLLECTOR -> Content.LIGHTNING_COLLECTOR.get().defaultBlockState();
                case BATTERY_POS -> Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, this.side);
                case BATTERY_NEG -> Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, this.side.getOpposite());
                // decks, dome, telescope
                case DECK -> Blocks.POLISHED_ANDESITE.defaultBlockState();
                case DOME -> Blocks.CONCRETE.white().defaultBlockState();
                case TUBE -> Blocks.CUT_COPPER.waxed().unaffected().defaultBlockState();
                case LENS -> Blocks.STAINED_GLASS.lightBlue().defaultBlockState();
                // refinery
                case ORANGE -> Blocks.CONCRETE.orange().defaultBlockState();
                case SEAM -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case GRATE -> Blocks.COPPER_GRATE.waxed().weathered().defaultBlockState();
                case BURNER -> Content.REFINERY_BURNER.get().defaultBlockState();
                case ALTAR -> Content.STORM_ALTAR.get().defaultBlockState();
                case CAMPFIRE -> Blocks.CAMPFIRE.defaultBlockState().setValue(CampfireBlock.LIT, false);
                case LADDER -> Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, this.fwd);
                case SCOOP -> Content.GAS_SCOOP.get().defaultBlockState();
                case PUMP -> Content.TITANIUM_FUEL_TANK.get().defaultBlockState();
                // the skeleton
                case BONE_U -> Blocks.BONE_BLOCK.defaultBlockState().setValue(BlockStateProperties.AXIS, this.fwd.getAxis());
                case BONE_Y -> Blocks.BONE_BLOCK.defaultBlockState();
                case BONE_W -> Blocks.BONE_BLOCK.defaultBlockState().setValue(BlockStateProperties.AXIS, this.side.getAxis());
                case OLD_BONE -> Blocks.CALCITE.defaultBlockState();
                case SOCKET -> Blocks.CONCRETE.black().defaultBlockState();
                case SKIN -> switch ((int) Math.floorMod(Mth.getSeed(u, y, w) >> 5, 5L)) {
                    case 0, 1 -> Blocks.DYED_TERRACOTTA.black().defaultBlockState();
                    case 2, 3 -> Blocks.DYED_TERRACOTTA.brown().defaultBlockState();
                    default -> Blocks.DYED_TERRACOTTA.gray().defaultBlockState();
                };
                case STRAND, STRAND_TIP -> Blocks.PALE_HANGING_MOSS.defaultBlockState().setValue(HangingMossBlock.TIP, a == JupiterArt.STRAND_TIP);
                case PIPE -> Content.ORGAN_PIPE.get().defaultBlockState().setValue(OrganPipeBlock.FACING, this.fwd).setValue(OrganPipeBlock.NOTCHES, SkeletonLayout.notches(w));
                // Cassini's buoy
                case FOIL -> Blocks.HONEYCOMB_BLOCK.defaultBlockState();
                case BOOM -> Blocks.IRON_CHAIN.defaultBlockState().setValue(BlockStateProperties.AXIS, this.fwd.getAxis());
                case BOOM_W -> Blocks.IRON_CHAIN.defaultBlockState().setValue(BlockStateProperties.AXIS, this.side.getAxis());
                case POST_U -> Blocks.LIGHTNING_ROD.waxed().exposed().defaultBlockState().setValue(BlockStateProperties.FACING, this.fwd);
                case CHUTE_BLUE -> Blocks.WOOL.blue().defaultBlockState();
                case PLAQUE -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, this.fwd).setValue(LecternBlock.HAS_BOOK, true);
                case LANTERN_UP -> Blocks.SOUL_LANTERN.defaultBlockState();
                // the diamond catcher
                case ROCK -> Content.CORE_ROCK.get().defaultBlockState();
                case LEG -> Blocks.POLISHED_DEEPSLATE.defaultBlockState();
                case GRIT -> Content.DIAMOND_GRIT.get().defaultBlockState();
                case BLACK_ICE -> Content.BLACK_ICE.get().defaultBlockState();
                case LAVA -> Blocks.LAVA.defaultBlockState();
                case PETAL, PETAL_RIB -> petal(a);
                case LAMP -> Blocks.COPPER_BULB.waxed().unaffected().defaultBlockState().setValue(CopperBulbBlock.LIT, false);
                case STAIR_U -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, this.fwd);
                case MILLSTONE -> Blocks.SMOOTH_BASALT.defaultBlockState();
                case MILL_RIM -> Blocks.POLISHED_TUFF.defaultBlockState();
                case TROUGH -> Blocks.TUFF_BRICKS.defaultBlockState();
                case GRIT_LAYER -> Blocks.CARPET.white().defaultBlockState();
                case HOPPER -> Blocks.HOPPER.defaultBlockState();
                case CONSOLE -> Content.CATCHER_CONSOLE.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, back);
                case SWITCH -> Blocks.LEVER.defaultBlockState().setValue(FaceAttachedHorizontalDirectionalBlock.FACE, AttachFace.FLOOR).setValue(HorizontalDirectionalBlock.FACING, back);
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case GANTRY -> Content.GANTRY.get().defaultBlockState().setValue(ElectrolyzerBlock.FACING, this.fwd);
                case RAIL -> Content.GANTRY_RAIL.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_AXIS, this.fwd.getAxis());
                case BARREL_TITANIUM -> Blocks.BARREL.defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
                // the crushed diving ship
                case CREASE -> Blocks.CONCRETE.gray().defaultBlockState();
                case DECK_LOW -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState();
                case DECK_HIGH -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                default -> Blocks.AIR.defaultBlockState();
            };
        }

        /** Skin and ribs of a cup, which its console swaps as it opens. */
        static BlockState petal(JupiterArt a) {
            return a == JupiterArt.PETAL ? Blocks.STAINED_GLASS.lightBlue().defaultBlockState() : Content.TITANIUM_HULL.get().defaultBlockState();
        }

        /** Bars connect to every neighbouring cell of the plan that is not air, because no neighbour updates run here. */
        private BlockState bars(int u, int y, int w) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                int du = d.getStepX() * this.fwd.getStepX() + d.getStepZ() * this.fwd.getStepZ();
                int dw = d.getStepX() * this.side.getStepX() + d.getStepZ() * this.side.getStepZ();
                JupiterArt n = this.plan.block(u + du, y, w + dw);
                if (n != JupiterArt.NONE && n != JupiterArt.AIR) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }
    }
}
