package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.mob.VenusMob;
import de.spacers.world.CloudStationLayout.Art;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Half;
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
 * Structure {@code spacers:cloud_station}: an abandoned research station hanging from balloons under the Venus cloud deck
 * (docs/planeten/venus-bauwerke.md, Teil 13t). One piece stores seed, centre, deck height and the ground under the anchor;
 * {@link CloudStationLayout} gives every cell, each chunk writes its own. A few cloud jellies drift around it.
 */
public final class CloudStation extends Structure {
    public static final MapCodec<CloudStation> CODEC = simpleCodec(CloudStation::new);
    public static Supplier<StructureType<CloudStation>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    static final ResourceKey<LootTable> LOOT = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/cloud_station"));
    /** Deck height: the highest balloon top stays under the build limit (320), the deck under the cloud deck (400). */
    static final int DECK_Y = 286, DECK_SPREAD = 5, JELLIES = 4;

    CloudStation(StructureSettings settings) {
        super(settings);
    }

    @Override
    public StructureType<?> type() {
        return TYPE.get();
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext ctx) {
        ChunkPos chunk = ctx.chunkPos();
        int x = chunk.getMiddleBlockX(), z = chunk.getMiddleBlockZ();
        long seed = ctx.seed() ^ chunk.pack() * 0x9E3779B97F4A7C15L;
        int deck = DECK_Y + (int) Math.floorMod(seed >>> 7, DECK_SPREAD);
        Frame f = new Frame(seed);
        int ax = x + f.dx(CloudStationLayout.ANCHOR_U, CloudStationLayout.ANCHOR_W), az = z + f.dz(CloudStationLayout.ANCHOR_U, CloudStationLayout.ANCHOR_W);
        int ground = ctx.chunkGenerator().getBaseHeight(ax, az, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
        if (ground > deck - CloudStationLayout.DOWN - 10) return Optional.empty(); // only where the ground lies well below
        return Optional.of(new GenerationStub(new BlockPos(x, ground, z), b -> b.addPiece(new Piece(x, deck, z, ground, seed))));
    }

    /** Local axes in the world: +u along {@link #fwd}, +w along {@link #side}; four turns, mirrored or not. */
    record Frame(Direction fwd, Direction side) {
        Frame(long seed) {
            this(Direction.from2DDataValue((int) (seed >>> 3) & 3), (seed >>> 5 & 1) == 0);
        }

        Frame(Direction fwd, boolean mirror) {
            this(fwd, mirror ? fwd.getCounterClockWise() : fwd.getClockWise());
        }

        int dx(int u, int w) {
            return u * this.fwd.getStepX() + w * this.side.getStepX();
        }

        int dz(int u, int w) {
            return u * this.fwd.getStepZ() + w * this.side.getStepZ();
        }

        int u(int dx, int dz) {
            return dx * this.fwd.getStepX() + dz * this.fwd.getStepZ();
        }

        int w(int dx, int dz) {
            return dx * this.side.getStepX() + dz * this.side.getStepZ();
        }
    }

    /** The one piece: the whole station and its anchor. */
    public static final class Piece extends StructurePiece {
        private final int x, deck, z, ground;
        private final long seed;
        private final Frame f;
        private final CloudStationLayout plan;

        Piece(int x, int deck, int z, int ground, long seed) {
            super(PIECE.get(), 0, new BoundingBox(x - CloudStationLayout.REACH, Math.min(ground - 1, deck - CloudStationLayout.DOWN), z - CloudStationLayout.REACH,
                    x + CloudStationLayout.REACH, deck + CloudStationLayout.UP, z + CloudStationLayout.REACH));
            this.x = x;
            this.deck = deck;
            this.z = z;
            this.ground = ground;
            this.seed = seed;
            this.f = new Frame(seed);
            this.plan = new CloudStationLayout(seed);
        }

        public Piece(CompoundTag tag) {
            this(tag.getIntOr("X", 0), tag.getIntOr("Deck", 0), tag.getIntOr("Z", 0), tag.getIntOr("Ground", 0), tag.getLongOr("Seed", 0));
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("X", this.x);
            tag.putInt("Deck", this.deck);
            tag.putInt("Z", this.z);
            tag.putInt("Ground", this.ground);
            tag.putLong("Seed", this.seed);
        }

        private Art at(int dx, int dy, int dz) {
            return this.plan.block(this.f.u(dx, dz), dy, this.f.w(dx, dz));
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            int x0 = Math.max(box.minX(), this.boundingBox.minX()), x1 = Math.min(box.maxX(), this.boundingBox.maxX());
            int z0 = Math.max(box.minZ(), this.boundingBox.minZ()), z1 = Math.min(box.maxZ(), this.boundingBox.maxZ());
            BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            for (int xx = x0; xx <= x1; xx++) {
                for (int zz = z0; zz <= z1; zz++) {
                    int dx = xx - this.x, dz = zz - this.z;
                    for (int dy = CloudStationLayout.UP; dy >= -CloudStationLayout.DOWN; dy--) {
                        Art a = at(dx, dy, dz);
                        if (a == Art.NONE) continue;
                        at.set(xx, this.deck + dy, zz);
                        if (a == Art.CHEST_SUPPLIES) {
                            createChest(level, box, RandomSource.create(Mth.getSeed(at)), at.immutable(), LOOT,
                                    Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, this.f.fwd()));
                        } else {
                            put(level, box, at, state(a, dx, dy, dz));
                        }
                    }
                }
            }
            this.anchor(level, box, at);
            if (box.isInside(this.x, box.minY(), this.z)) this.jellies(level, random);
        }

        /** Chain from the deck to the ground, wound on a grindstone winch between two posts on a frame plinth. */
        private void anchor(WorldGenLevel level, BoundingBox box, BlockPos.MutableBlockPos at) {
            int u = CloudStationLayout.ANCHOR_U, w = CloudStationLayout.ANCHOR_W;
            int ax = this.x + this.f.dx(u, w), az = this.z + this.f.dz(u, w);
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) put(level, box, at.set(ax + i, this.ground - 1, az + j), Blocks.POLISHED_DEEPSLATE.defaultBlockState());
                put(level, box, at.set(ax + i * this.f.fwd().getStepX(), this.ground, az + i * this.f.fwd().getStepZ()), i == 0
                        ? Blocks.GRINDSTONE.defaultBlockState().setValue(FaceAttachedHorizontalDirectionalBlock.FACE, AttachFace.FLOOR)
                                .setValue(HorizontalDirectionalBlock.FACING, this.f.side())
                        : Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState());
            }
            for (int y = this.ground + 1; y < this.deck; y++) put(level, box, at.set(ax, y, az), Blocks.IRON_CHAIN.defaultBlockState());
        }

        /** A few cloud jellies kept near the station (they stay within their home, see VenusMob.Jelly). */
        private void jellies(WorldGenLevel level, RandomSource random) {
            BlockPos home = new BlockPos(this.x, this.deck + 8, this.z);
            for (int i = 0; i < JELLIES; i++) {
                double a = random.nextDouble() * Math.PI * 2, d = 8 + random.nextDouble() * 6;
                int dx = (int) Math.round(Math.cos(a) * d), dz = (int) Math.round(Math.sin(a) * d), dy = 3 + random.nextInt(10);
                if (at(dx, dy, dz) != Art.NONE || at(dx, dy + 1, dz) != Art.NONE) continue;
                VenusMob.Jelly jelly = Content.CLOUD_JELLY.get().create(level.getLevel(), EntitySpawnReason.STRUCTURE);
                if (jelly == null) continue;
                jelly.snapTo(this.x + dx + 0.5, this.deck + dy, this.z + dz + 0.5, random.nextFloat() * 360, 0);
                jelly.setPersistenceRequired();
                jelly.setHomeTo(home, VenusMob.STATION_RANGE);
                level.addFreshEntity(jelly);
            }
        }

        private static void put(WorldGenLevel level, BoundingBox box, BlockPos pos, BlockState state) {
            if (box.isInside(pos)) level.setBlock(pos, state, Block.UPDATE_CLIENTS);
        }

        private BlockState state(Art a, int dx, int dy, int dz) {
            Direction fwd = this.f.fwd(), side = this.f.side(), labUp = fwd.getOpposite(); // the lab module's +u points to -u
            return switch (a) {
                case DECK, FLOOR -> Blocks.CUT_COPPER.waxed().weathered().defaultBlockState();
                case PAD -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case RIM -> Blocks.CONCRETE.yellow().defaultBlockState();
                case SKIN -> Blocks.CONCRETE.white().defaultBlockState();
                case BELT -> Blocks.CONCRETE.lightGray().defaultBlockState();
                case CLOTH -> Blocks.WOOL.white().defaultBlockState();
                case LIMP -> Blocks.CARPET.white().defaultBlockState();
                case CHAIN -> Blocks.IRON_CHAIN.defaultBlockState();
                case CAULDRON -> Blocks.CAULDRON.defaultBlockState();
                case HOPPER -> Blocks.HOPPER.defaultBlockState().setValue(HopperBlock.FACING, Direction.DOWN);
                case WINCH -> Blocks.GRINDSTONE.defaultBlockState().setValue(FaceAttachedHorizontalDirectionalBlock.FACE, AttachFace.FLOOR)
                        .setValue(HorizontalDirectionalBlock.FACING, side);
                case HULL -> Content.MACHINE_CASING.get().defaultBlockState();
                case FRAME, ACCENT -> Blocks.POLISHED_DEEPSLATE.defaultBlockState(); // the pad's rim is the one accent
                case POST -> Blocks.POLISHED_DEEPSLATE_WALL.defaultBlockState();
                case SLAB -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState();
                case SLAB_TOP -> Blocks.POLISHED_DEEPSLATE_SLAB.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.TOP);
                case BARREL -> Blocks.BARREL.defaultBlockState();
                case STAIR_UPPER, STAIR_LOWER -> Blocks.POLISHED_DEEPSLATE_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, this.f.w(dx, dz) > CloudStationLayout.LAB_W ? side.getOpposite() : side)
                        .setValue(StairBlock.HALF, a == Art.STAIR_UPPER ? Half.BOTTOM : Half.TOP);
                case GLASS -> Blocks.GLASS.defaultBlockState();
                case SOLAR -> Content.ADVANCED_SOLAR_PANEL.get().defaultBlockState();
                case CARPET -> Blocks.CARPET.gray().defaultBlockState();
                case BARS -> bars(dx, dy, dz);
                case DOOR_LOWER, DOOR_UPPER -> Content.PRESSURE_DOOR.get().defaultBlockState().setValue(DoorBlock.FACING, fwd)
                        .setValue(DoorBlock.HALF, a == Art.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
                case BUTTON_NEG, BUTTON_POS -> Blocks.STONE_BUTTON.defaultBlockState().setValue(FaceAttachedHorizontalDirectionalBlock.FACE, AttachFace.WALL)
                        .setValue(HorizontalDirectionalBlock.FACING, a == Art.BUTTON_NEG ? fwd : labUp);
                case BED_FOOT, BED_HEAD -> Blocks.BED.white().defaultBlockState().setValue(BedBlock.FACING, labUp)
                        .setValue(BedBlock.PART, a == Art.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
                case GENERATOR -> Content.OXYGEN_GENERATOR.get().defaultBlockState();
                case DESK -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, fwd);
                case LANTERN -> Blocks.SOUL_LANTERN.defaultBlockState().setValue(LanternBlock.HANGING, true);
                default -> Blocks.AIR.defaultBlockState();
            };
        }

        /** Bars connect to every neighbouring solid cell of the plan, because no neighbour updates run here. */
        private BlockState bars(int dx, int dy, int dz) {
            BlockState s = Blocks.IRON_BARS.defaultBlockState();
            for (Direction d : Direction.Plane.HORIZONTAL) {
                Art n = at(dx + d.getStepX(), dy, dz + d.getStepZ());
                if (n != Art.NONE && n != Art.AIR) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
            }
            return s;
        }
    }
}
