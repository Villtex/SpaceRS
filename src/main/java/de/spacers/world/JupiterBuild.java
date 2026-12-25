package de.spacers.world;

import java.util.Locale;
import java.util.Optional;
import java.util.function.LongFunction;
import java.util.function.Supplier;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.power.BatteryBlock;
import de.spacers.power.BatteryBlockEntity;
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
 * The floating builds of Jupiter (docs/planeten/jupiter-bauwerke.md, Teile 13y1, 13y2) and Saturn (docs/planeten/saturn-sechseck.md, Teil 13zv): one
 * structure type for probe, lightning station, observatory, refinery, tanker wreck, the skeleton and Cassini's buoy, told apart by {@code kind} in the structure JSON. Each has a fixed height band; the piece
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
        CASSINI(CassiniLayout.REACH, CassiniLayout.DOWN, CassiniLayout.UP, 885, 1, seed -> CassiniLayout::block);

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
            this.loot = loot((this.onSaturn() ? "saturn_" : "jupiter_") + name().toLowerCase(Locale.ROOT));
        }

        static ResourceKey<LootTable> loot(String name) {
            return ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/" + name));
        }

        boolean onSaturn() {
            return this == SKELETON || this == CASSINI;
        }
    }

    public static final MapCodec<JupiterBuild> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(settingsCodec(i),
            Kind.CODEC.fieldOf("kind").forGetter(s -> s.kind)).apply(i, JupiterBuild::new));
    public static Supplier<StructureType<JupiterBuild>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    /** The observatory only over the polar clouds, under the aurora (70°). */
    static final int POLAR_Z = 29_000;
    /**
     * Refinery, wrecks and the builds on Saturn stand at fixed places (Teil 13y2): their structure sets spread with no random offset, so the
     * candidates form a grid of this many chunks for the wrecks (575 for the refinery, 1,969 for the skeleton, 20 for the buoy: their chunks are on it); a wreck goes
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
        if (this.kind == Kind.REFINERY || this.kind == Kind.WRECK || this.kind.onSaturn()) {
            double[] spot = switch (this.kind) {
                case REFINERY -> new double[] { JupiterAir.SPOT_X, JupiterAir.SPOT_Z };
                case SKELETON -> new double[] { SaturnAir.HEX_X, SaturnAir.HEX_Z };
                case CASSINI -> new double[] { CassiniLayout.X, CassiniLayout.Z };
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

    /** The one piece; +u along {@code fwd}, +w along {@code side} (the probe turns itself, the builds on Saturn never turn: u = x, w = z). */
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
            boolean turns = kind != Kind.PROBE && !kind.onSaturn();
            this.fwd = turns ? Direction.from2DDataValue((int) (seed >>> 3) & 3) : Direction.EAST;
            this.side = turns && (seed >>> 5 & 1) == 0 ? this.fwd.getCounterClockWise() : this.fwd.getClockWise();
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
                        if (a == JupiterArt.CHEST || a == JupiterArt.CHEST_SUPPLIES) {
                            createChest(level, box, RandomSource.create(Mth.getSeed(at)), at.immutable(), this.kind == Kind.SKELETON && a == JupiterArt.CHEST_SUPPLIES ? Kind.loot("saturn_skeleton_stores") : this.kind.loot,
                                    Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, this.kind == Kind.REFINERY ? this.fwd : this.fwd.getOpposite()));
                            continue;
                        }
                        level.setBlock(at, this.state(a, u, dy, w), Block.UPDATE_CLIENTS);
                        if (a == JupiterArt.PLAQUE && level.getBlockEntity(at) instanceof LecternBlockEntity lectern) lectern.setBook(HuygensProbe.plaque("Cassini", "cassini", 3));
                        if (a == JupiterArt.COLLECTOR) level.scheduleTick(at, Content.LIGHTNING_COLLECTOR.get(), 20);
                        // the station's batteries were left half to fully charged: the loot
                        if (level.getBlockEntity(at) instanceof BatteryBlockEntity b) b.charge(100_000 + (int) Math.floorMod(Mth.getSeed(at), 100_001L));
                    }
                }
            }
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
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, this.kind == Kind.OBSERVATORY ? back : this.fwd)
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
                case PLAQUE -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, this.fwd).setValue(LecternBlock.HAS_BOOK, true);
                case LANTERN_UP -> Blocks.SOUL_LANTERN.defaultBlockState();
                default -> Blocks.AIR.defaultBlockState();
            };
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
