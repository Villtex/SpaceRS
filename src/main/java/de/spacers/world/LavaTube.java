package de.spacers.world;

import java.util.Optional;
import java.util.function.Supplier;

import com.mojang.serialization.MapCodec;

import de.spacers.Content;
import de.spacers.SpaceRS;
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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.RedstoneSide;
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
 * Structure {@code spacers:lava_tube}: a skylight into an old lava tube under the mare, with side chambers, gaps for
 * the moon jump, a seal wall and the dome of the core (docs/planeten/mond-dungeon.md). One piece writes the whole plan
 * ({@link LavaTubeLayout}) chunk by chunk.
 */
public final class LavaTube extends Structure {
    public static final MapCodec<LavaTube> CODEC = simpleCodec(LavaTube::new);
    public static Supplier<StructureType<LavaTube>> TYPE;
    public static Supplier<StructurePieceType> PIECE;
    static final ResourceKey<LootTable> LOOT = ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/lava_tube"));
    /** No dungeon in the polar regions (docs/planeten/mond-dungeon.md). */
    static final int MAX_Z = 6_000;
    /** Ice grottos only this close to a pole. */
    static final int ICE_Z = 4_500;

    LavaTube(StructureSettings settings) {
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
        if (Math.abs(z) > MAX_Z) return Optional.empty();
        ChunkGenerator gen = ctx.chunkGenerator();
        int surface = gen.getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
        long seed = ctx.seed() ^ chunk.pack() * 0x9E3779B97F4A7C15L;
        LavaTubeLayout plan = new LavaTubeLayout(seed, x, z, Math.abs(z) > ICE_Z);
        if (!plan.valid) return Optional.empty();
        int domeSurface = gen.getBaseHeight(plan.domeX, plan.domeZ, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState());
        int depth = 30 + (int) Math.floorMod(seed >>> 7, 11L);
        // the dome's top stays at least 6 blocks under the ground above it
        int floor = Math.max(ctx.heightAccessor().getMinY() + 14, Math.min(surface - depth, domeSurface - (int) LavaTubeLayout.DOME_H - 7));
        return Optional.of(new GenerationStub(new BlockPos(x, surface, z), b -> b.addPiece(new Piece(plan, floor, surface))));
    }

    /** The one piece: the whole tube. Saves the skylight, floor and seed; the plan is rebuilt from them. */
    public static final class Piece extends StructurePiece {
        private final int floor;
        private final int surface;
        private final LavaTubeLayout plan;

        Piece(LavaTubeLayout plan, int floor, int surface) {
            super(PIECE.get(), 0, box(plan, floor, surface));
            this.plan = plan;
            this.floor = floor;
            this.surface = surface;
        }

        public Piece(CompoundTag tag) {
            super(PIECE.get(), tag);
            this.floor = tag.getIntOr("Floor", 0);
            this.surface = tag.getIntOr("Surface", 0);
            int x = tag.getIntOr("HoleX", 0), z = tag.getIntOr("HoleZ", 0);
            this.plan = new LavaTubeLayout(tag.getLongOr("Seed", 0), x, z, Math.abs(z) > ICE_Z);
        }

        private static BoundingBox box(LavaTubeLayout p, int floor, int surface) {
            int r = (int) LavaTubeLayout.REACH;
            // everything lies within REACH of the skylight (LavaTubeLayout)
            return new BoundingBox(p.holeX - r, floor - 9, p.holeZ - r, p.holeX + r, Math.max(surface + 3, floor + 23), p.holeZ + r);
        }

        @Override
        protected void addAdditionalSaveData(StructurePieceSerializationContext ctx, CompoundTag tag) {
            tag.putInt("Floor", this.floor);
            tag.putInt("Surface", this.surface);
            tag.putInt("HoleX", this.plan.holeX);
            tag.putInt("HoleZ", this.plan.holeZ);
            tag.putLong("Seed", this.plan.seed);
        }

        @Override
        public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator gen, RandomSource random, BoundingBox box,
                                ChunkPos chunk, BlockPos reference) {
            new Writer(level, box, this.plan, this.floor, this.surface).write();
        }

        void chest(WorldGenLevel level, BoundingBox box, BlockPos pos, Direction facing) {
            createChest(level, box, RandomSource.create(Mth.getSeed(pos)), pos, LOOT, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing));
        }

        /** Writes the plan into one chunk, pass after pass (later passes carve into earlier ones). */
        private final class Writer {
            final WorldGenLevel level;
            final BoundingBox box;
            final LavaTubeLayout p;
            final int f;
            final int surface;
            final BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
            final BlockState basalt = Content.MARE_BASALT.get().defaultBlockState();
            final BlockState chamber = Content.CHAMBER_BASALT.get().defaultBlockState();
            final BlockState air = Blocks.AIR.defaultBlockState();
            final BlockState selenite = Content.SELENITE.get().defaultBlockState();

            Writer(WorldGenLevel level, BoundingBox box, LavaTubeLayout p, int floor, int surface) {
                this.level = level;
                this.box = box;
                this.p = p;
                this.f = floor;
                this.surface = surface;
            }

            void set(int x, int y, int z, BlockState state) {
                this.at.set(x, y, z);
                if (this.box.isInside(this.at)) this.level.setBlock(this.at, state, Block.UPDATE_CLIENTS);
            }

            /** Whether the square of half-size r around (x, z) touches this chunk. */
            boolean touches(double x, double z, double r) {
                return x + r >= this.box.minX() && x - r <= this.box.maxX() + 1 && z + r >= this.box.minZ() && z - r <= this.box.maxZ() + 1;
            }

            /** Height of the tube's air above the floor at distance d from its axis (an arch, 6 high in the middle). */
            static int top(double d) {
                return 1 + (int) Math.round(5 * Math.sqrt(Math.max(0, 1 - (d / 5) * (d / 5))));
            }

            void write() {
                for (int i = 0; i < p.len; i++) disk(i, 5.5, f - 2, f + 8, (d, y) -> basalt);
                dome(16.5, LavaTubeLayout.DOME_H + 1.5, f - 2, chamber);
                for (LavaTubeLayout.Chamber c : p.chambers) chamberShell(c);
                for (int i = 0; i < p.len; i++) disk(i, 4.2, f, f + 6, (d, y) -> y <= f + top(d) ? air : null);
                for (LavaTubeLayout.Chamber c : p.chambers) chamberAir(c);
                dome(LavaTubeLayout.DOME_R, LavaTubeLayout.DOME_H, f, air);
                skylight();
                for (int i = 3; i < p.len - 20; i += 7) if (i > 8 && !p.near(i, 5)) rib(i);
                for (int g : p.gaps) gap(g);
                for (int k = 0; k < p.niches.size(); k++) niche(p.niches.get(k), k % 2 == 0 ? 1 : -1);
                for (LavaTubeLayout.Chamber c : p.chambers) chamberInside(c);
                rings();
                seal();
            }

            interface Fill { BlockState at(double d, int y); }

            void disk(int i, double r, int y0, int y1, Fill fill) {
                double cx = p.px[i], cz = p.pz[i];
                if (!touches(cx, cz, r)) return;
                for (int x = (int) Math.floor(cx - r); x <= cx + r; x++) {
                    for (int z = (int) Math.floor(cz - r); z <= cz + r; z++) {
                        double d = LavaTubeLayout.dist(x + 0.5, z + 0.5, cx, cz);
                        if (d > r) continue;
                        for (int y = y0; y <= y1; y++) {
                            BlockState s = fill.at(d, y);
                            if (s != null) set(x, y, z, s);
                        }
                    }
                }
            }

            /** Half ellipsoid over the floor (and r around the floor below it). */
            void dome(double r, double h, int y0, BlockState state) {
                double cx = p.domeX + 0.5, cz = p.domeZ + 0.5;
                if (!touches(cx, cz, r)) return;
                for (int x = (int) Math.floor(cx - r); x <= cx + r; x++) {
                    for (int z = (int) Math.floor(cz - r); z <= cz + r; z++) {
                        double hd = LavaTubeLayout.dist(x + 0.5, z + 0.5, cx, cz) / r;
                        for (int y = y0; y <= f + h; y++) {
                            double dy = Math.max(0, y - f) / h;
                            if (hd * hd + dy * dy < 1) set(x, y, z, state);
                        }
                    }
                }
            }

            void skylight() {
                double cx = p.holeX + 0.5, cz = p.holeZ + 0.5;
                if (!touches(cx, cz, 7)) return;
                BlockState regolith = Content.REGOLITH.get().defaultBlockState();
                for (int x = p.holeX - 7; x <= p.holeX + 7; x++) {
                    for (int z = p.holeZ - 7; z <= p.holeZ + 7; z++) {
                        double d = LavaTubeLayout.dist(x + 0.5, z + 0.5, cx, cz);
                        if (d > 6.5) continue;
                        // a mound of fallen regolith to land on, 3 high in the middle
                        int mound = (int) Math.floor(3 - d / 2);
                        for (int y = f; y <= surface + 2; y++) set(x, y, z, y < f + mound ? regolith : air);
                    }
                }
            }

            /** Local frame at tube point i: along the tube (a) and across it (b) for block (x, z). */
            double along(int i, int x, int z) {
                return (x + 0.5 - p.px[i]) * Math.cos(p.heading[i]) + (z + 0.5 - p.pz[i]) * Math.sin(p.heading[i]);
            }

            double across(int i, int x, int z) {
                return -(x + 0.5 - p.px[i]) * Math.sin(p.heading[i]) + (z + 0.5 - p.pz[i]) * Math.cos(p.heading[i]);
            }

            /** Basalt ribs under the ceiling and down the walls. */
            void rib(int i) {
                BlockState rib = Blocks.BASALT.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
                double cx = p.px[i], cz = p.pz[i];
                if (!touches(cx, cz, 5)) return;
                for (int x = (int) Math.floor(cx - 5); x <= cx + 5; x++) {
                    for (int z = (int) Math.floor(cz - 5); z <= cz + 5; z++) {
                        double b = Math.abs(across(i, x, z));
                        if (Math.abs(along(i, x, z)) > 0.5 || b > 4.2) continue;
                        int top = f + top(b);
                        for (int y = b >= 3.3 ? f + 1 : top; y <= top; y++) set(x, y, z, rib);
                    }
                }
            }

            /** A pit across the tube, too wide for an earth jump, easy for the moon jump. */
            void gap(int i) {
                double cx = p.px[i], cz = p.pz[i];
                if (!touches(cx, cz, 7)) return;
                for (int x = (int) Math.floor(cx - 7); x <= cx + 7; x++) {
                    for (int z = (int) Math.floor(cz - 7); z <= cz + 7; z++) {
                        double a = Math.abs(along(i, x, z)), b = Math.abs(across(i, x, z));
                        if (a > 3.5 || b > 5.5) continue;
                        boolean pit = a <= 2.5 && b <= 4.6;
                        for (int y = f - 8; y < f; y++) set(x, y, z, pit && y > f - 8 ? air : basalt);
                    }
                }
            }

            void niche(int i, int side) {
                int x = (int) Math.floor(p.px[i] - Math.sin(p.heading[i]) * 4.7 * side);
                int z = (int) Math.floor(p.pz[i] + Math.cos(p.heading[i]) * 4.7 * side);
                set(x, f + 2, z, selenite);
            }

            /** Block at room coordinates: u along the chamber's axis from its tube point, v across. */
            void room(LavaTubeLayout.Chamber c, int u, int v, int y, BlockState state) {
                set(c.x() + c.dx() * u - c.dz() * v, y, c.z() + c.dz() * u + c.dx() * v, state);
            }

            void chamberShell(LavaTubeLayout.Chamber c) {
                if (!touches(c.cx(), c.cz(), 8)) return;
                for (int u = 6; u <= 16; u++) {
                    for (int v = -4; v <= 4; v++) {
                        if (u > 14 && (c.kind() != LavaTubeLayout.Kind.TIDAL || Math.abs(v) > 1)) continue;
                        for (int y = f - 1; y <= f + 5; y++) {
                            int wx = c.x() + c.dx() * u - c.dz() * v, wz = c.z() + c.dz() * u + c.dx() * v;
                            long hash = Mth.getSeed(wx, y, wz) ^ p.seed;
                            BlockState s = switch (c.kind()) {
                                case ORE -> Math.floorMod(hash, 10) < 4 ? Content.ILMENITE_ORE.get().defaultBlockState() : basalt;
                                case ICE -> Content.MOON_ICE.get().defaultBlockState();
                                default -> basalt;
                            };
                            room(c, u, v, y, s);
                        }
                    }
                }
            }

            void chamberAir(LavaTubeLayout.Chamber c) {
                if (!touches(c.cx(), c.cz(), 8)) return;
                for (int u = 3; u <= 13; u++) {
                    for (int v = -3; v <= 3; v++) {
                        boolean room = u >= 7;
                        if (!room && Math.abs(v) > 1) continue;
                        for (int y = f; y <= f + (room ? 4 : 2); y++) room(c, u, v, y, air);
                    }
                }
            }

            void chamberInside(LavaTubeLayout.Chamber c) {
                if (!touches(c.cx(), c.cz(), 8)) return;
                for (int u : new int[] {7, 13}) for (int v : new int[] {-3, 3}) room(c, u, v, f + 4, selenite);
                Direction back = c.dx() > 0 ? Direction.EAST : c.dx() < 0 ? Direction.WEST : c.dz() > 0 ? Direction.SOUTH : Direction.NORTH;
                switch (c.kind()) {
                    case SUPPLY -> chest(c, 12, f, back.getOpposite());
                    case ICE -> {
                        for (int y = f; y <= f + 2; y++) room(c, 10, 0, y, Content.MOON_ICE.get().defaultBlockState());
                    }
                    case TIDAL -> {
                        // a wooden plate opens the iron door to the niche only while something lies on it: drop an item
                        room(c, 8, 0, f, Blocks.OAK_PRESSURE_PLATE.defaultBlockState());
                        boolean xAxis = c.dx() != 0;
                        BlockState dust = Blocks.REDSTONE_WIRE.defaultBlockState()
                                .setValue(BlockStateProperties.EAST_REDSTONE, xAxis ? RedstoneSide.SIDE : RedstoneSide.NONE)
                                .setValue(BlockStateProperties.WEST_REDSTONE, xAxis ? RedstoneSide.SIDE : RedstoneSide.NONE)
                                .setValue(BlockStateProperties.NORTH_REDSTONE, xAxis ? RedstoneSide.NONE : RedstoneSide.SIDE)
                                .setValue(BlockStateProperties.SOUTH_REDSTONE, xAxis ? RedstoneSide.NONE : RedstoneSide.SIDE);
                        for (int u = 9; u <= 13; u++) room(c, u, 0, f, dust);
                        BlockState door = Blocks.IRON_DOOR.defaultBlockState().setValue(DoorBlock.FACING, back.getOpposite());
                        room(c, 14, 0, f, door.setValue(DoorBlock.HALF, DoubleBlockHalf.LOWER));
                        room(c, 14, 0, f + 1, door.setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER));
                        room(c, 15, 0, f + 1, air);
                        chest(c, 15, f, back.getOpposite());
                    }
                    default -> { }
                }
            }

            void chest(LavaTubeLayout.Chamber c, int u, int y, Direction facing) {
                BlockPos pos = new BlockPos(c.x() + c.dx() * u, y, c.z() + c.dz() * u);
                Piece.this.chest(this.level, this.box, pos, facing);
            }

            /** Rings of selenite in the dome's floor. */
            void rings() {
                double cx = p.domeX + 0.5, cz = p.domeZ + 0.5;
                if (!touches(cx, cz, 12)) return;
                for (int x = p.domeX - 12; x <= p.domeX + 12; x++) {
                    for (int z = p.domeZ - 12; z <= p.domeZ + 12; z++) {
                        double d = LavaTubeLayout.dist(x + 0.5, z + 0.5, cx, cz);
                        if (Math.abs(d - 6) < 0.5 || Math.abs(d - 11) < 0.5) set(x, f - 1, z, selenite);
                    }
                }
            }

            /** Two layers across the tube's mouth in the dome's shell: seal where the tube is open, chamber basalt elsewhere. */
            void seal() {
                BlockState seal = Content.SEAL_BASALT.get().defaultBlockState();
                for (int k = 15; k <= 16; k++) {
                    for (int v = -6; v <= 6; v++) {
                        int x = p.domeX - p.dirX * k - p.dirZ * v, z = p.domeZ - p.dirZ * k + p.dirX * v;
                        for (int y = f - 1; y <= f + 8; y++) {
                            this.at.set(x, y, z);
                            if (!this.box.isInside(this.at)) continue;
                            boolean open = this.level.getBlockState(this.at).isAir();
                            this.level.setBlock(this.at, open ? seal : chamber, Block.UPDATE_CLIENTS);
                            // one block of the wall watches for players (SealBlock)
                            if (open && k == 15 && v == 0 && y == f + 2) this.level.scheduleTick(this.at.immutable(), seal.getBlock(), 20);
                        }
                    }
                }
            }
        }
    }
}
