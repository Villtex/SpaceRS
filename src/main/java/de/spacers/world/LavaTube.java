package de.spacers.world;

import java.util.List;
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
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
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
    /** The mobs of the spawner rooms (LavaTubeLayout.Room#mob); set when they are registered. */
    public static List<Supplier<? extends EntityType<?>>> MOBS = List.of();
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
        int depth = 30 + (int) Math.floorMod(seed >>> 7, 11L), floor = surface - depth;
        // the dome's air stays at least 7 blocks under the ground above it, over its middle and towards its edge (under a crater wall)
        for (double d : new double[] {0, 8, 13}) {
            double top = LavaTubeLayout.DOME_H * Math.sqrt(1 - d * d / (LavaTubeLayout.DOME_R * LavaTubeLayout.DOME_R));
            for (int i = 0; i < (d == 0 ? 1 : 8); i++) {
                int gx = plan.domeX + (int) Math.round(d * Math.cos(i * Math.PI / 4)), gz = plan.domeZ + (int) Math.round(d * Math.sin(i * Math.PI / 4));
                floor = Math.min(floor, gen.getBaseHeight(gx, gz, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState()) - (int) Math.ceil(top) - 7);
            }
        }
        int y = Math.max(ctx.heightAccessor().getMinY() + 14, floor);
        return Optional.of(new GenerationStub(new BlockPos(x, surface, z), b -> b.addPiece(new Piece(plan, y, surface))));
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

            void write() {
                for (LavaTubeLayout.Tube t : p.tubes) {
                    for (int i = 0; i < t.len; i++) disk(t, i, t.r + 1.3, f - 2, f + t.top(0) + 2, (d, y) -> basalt);
                }
                dome(16.5, LavaTubeLayout.DOME_H + 1.5, f - 2, chamber);
                for (LavaTubeLayout.Room m : p.rooms) roomShell(m);
                for (LavaTubeLayout.Tube t : p.tubes) {
                    for (int i = 0; i < t.len; i++) disk(t, i, t.r, f, f + t.top(0), (d, y) -> y <= f + t.top(d) ? air : null);
                }
                for (LavaTubeLayout.Room m : p.rooms) roomAir(m);
                dome(LavaTubeLayout.DOME_R, LavaTubeLayout.DOME_H, f, air);
                skylight();
                for (int[] r : p.ribs) rib(p.tubes.get(r[0]), r[1]);
                for (int[] g : p.gaps) gap(p.tubes.get(g[0]), g[1]);
                for (int[] n : p.niches) niche(p.tubes.get(n[0]), n[1], n[2]);
                for (LavaTubeLayout.Room m : p.rooms) roomInside(m);
                rings();
                lamps();
                seal();
                summoner();
            }

            interface Fill { BlockState at(double d, int y); }

            void disk(LavaTubeLayout.Tube t, int i, double r, int y0, int y1, Fill fill) {
                double cx = t.x[i], cz = t.z[i];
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
                BlockState regolith = Content.MARE_REGOLITH.get().defaultBlockState();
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

            /** Local frame at tube point i: along the tube and across it for block (x, z). */
            static double along(LavaTubeLayout.Tube t, int i, int x, int z) {
                return (x + 0.5 - t.x[i]) * Math.cos(t.h[i]) + (z + 0.5 - t.z[i]) * Math.sin(t.h[i]);
            }

            static double across(LavaTubeLayout.Tube t, int i, int x, int z) {
                return -(x + 0.5 - t.x[i]) * Math.sin(t.h[i]) + (z + 0.5 - t.z[i]) * Math.cos(t.h[i]);
            }

            /** Basalt ribs under the ceiling and down the walls. */
            void rib(LavaTubeLayout.Tube t, int i) {
                BlockState rib = Blocks.BASALT.defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
                double cx = t.x[i], cz = t.z[i], r = t.r + 1;
                if (!touches(cx, cz, r)) return;
                for (int x = (int) Math.floor(cx - r); x <= cx + r; x++) {
                    for (int z = (int) Math.floor(cz - r); z <= cz + r; z++) {
                        double b = Math.abs(across(t, i, x, z));
                        if (Math.abs(along(t, i, x, z)) > 0.5 || b > t.r) continue;
                        int top = f + t.top(b);
                        for (int y = b >= t.r - 0.9 ? f + 1 : top; y <= top; y++) set(x, y, z, rib);
                    }
                }
            }

            /** A pit across the tube, too wide for an earth jump, easy for the moon jump. */
            void gap(LavaTubeLayout.Tube t, int i) {
                double cx = t.x[i], cz = t.z[i];
                if (!touches(cx, cz, 7)) return;
                for (int x = (int) Math.floor(cx - 7); x <= cx + 7; x++) {
                    for (int z = (int) Math.floor(cz - 7); z <= cz + 7; z++) {
                        double a = Math.abs(along(t, i, x, z)), b = Math.abs(across(t, i, x, z));
                        if (a > 3.5 || b > t.r + 1.3) continue;
                        boolean pit = a <= 2.5 && b <= t.r + 0.4;
                        for (int y = f - 8; y < f; y++) set(x, y, z, pit && y > f - 8 ? air : basalt);
                    }
                }
            }

            void niche(LavaTubeLayout.Tube t, int i, int side) {
                double d = (t.r + 0.5) * side;
                set((int) Math.floor(t.x[i] - Math.sin(t.h[i]) * d), f + 2, (int) Math.floor(t.z[i] + Math.cos(t.h[i]) * d), selenite);
            }

            /** Block at room coordinates: u towards the back wall, v across. */
            void room(LavaTubeLayout.Room m, int u, int v, int y, BlockState state) {
                set(m.x() + m.dx() * u - m.dz() * v, y, m.z() + m.dz() * u + m.dx() * v, state);
            }

            void roomShell(LavaTubeLayout.Room m) {
                int s = m.half() + 1;
                if (!touches(m.x(), m.z(), s + 4)) return;
                boolean tidal = m.kind() == LavaTubeLayout.Kind.TIDAL;
                for (int u = -s; u <= s + (tidal ? 2 : 0); u++) {
                    for (int v = -s; v <= s; v++) {
                        if (u > s && Math.abs(v) > 1) continue;
                        for (int y = f - 1; y <= f + m.height() + 1; y++) {
                            int wx = m.x() + m.dx() * u - m.dz() * v, wz = m.z() + m.dz() * u + m.dx() * v;
                            long hash = Mth.getSeed(wx, y, wz) ^ p.seed;
                            BlockState st = switch (m.kind()) {
                                case ORE -> Math.floorMod(hash, 10) < 4 ? Content.ILMENITE_ORE.get().defaultBlockState() : basalt;
                                case ICE -> Content.MOON_ICE.get().defaultBlockState();
                                default -> basalt;
                            };
                            room(m, u, v, y, st);
                        }
                    }
                }
            }

            void roomAir(LavaTubeLayout.Room m) {
                if (!touches(m.x(), m.z(), m.half() + 2)) return;
                for (int u = -m.half(); u <= m.half(); u++) {
                    for (int v = -m.half(); v <= m.half(); v++) {
                        for (int y = f; y <= f + m.height(); y++) room(m, u, v, y, air);
                    }
                }
            }

            void roomInside(LavaTubeLayout.Room m) {
                int s = m.half();
                if (!touches(m.x(), m.z(), s + 4)) return;
                for (int u : new int[] {-s, s}) for (int v : new int[] {-s, s}) room(m, u, v, f + m.height(), selenite);
                Direction back = m.dx() > 0 ? Direction.EAST : m.dx() < 0 ? Direction.WEST : m.dz() > 0 ? Direction.SOUTH : Direction.NORTH;
                // through a hall the tube runs along u, so its chest stands at a side wall
                Direction side = back.getClockWise();
                switch (m.kind()) {
                    case SUPPLY -> chest(m, back, side);
                    case SPAWNER -> {
                        room(m, 0, 0, f, Blocks.SPAWNER.defaultBlockState());
                        this.at.set(m.x(), f, m.z());
                        if (this.box.isInside(this.at) && this.level.getBlockEntity(this.at) instanceof SpawnerBlockEntity spawner && m.mob() < MOBS.size()) {
                            spawner.setEntityId(MOBS.get(m.mob()).get(), RandomSource.create(p.seed + m.x()));
                        }
                        chest(m, back, side);
                    }
                    case ICE -> {
                        for (int y = f; y <= f + 2; y++) room(m, 0, 0, y, Content.MOON_ICE.get().defaultBlockState());
                    }
                    case TIDAL -> {
                        // a wooden plate opens the iron door to the niche only while something lies on it: drop an item
                        room(m, -2, 0, f, Blocks.OAK_PRESSURE_PLATE.defaultBlockState());
                        boolean xAxis = m.dx() != 0;
                        BlockState dust = Blocks.REDSTONE_WIRE.defaultBlockState()
                                .setValue(BlockStateProperties.EAST_REDSTONE, xAxis ? RedstoneSide.SIDE : RedstoneSide.NONE)
                                .setValue(BlockStateProperties.WEST_REDSTONE, xAxis ? RedstoneSide.SIDE : RedstoneSide.NONE)
                                .setValue(BlockStateProperties.NORTH_REDSTONE, xAxis ? RedstoneSide.NONE : RedstoneSide.SIDE)
                                .setValue(BlockStateProperties.SOUTH_REDSTONE, xAxis ? RedstoneSide.NONE : RedstoneSide.SIDE);
                        for (int u = -1; u <= s; u++) room(m, u, 0, f, dust);
                        BlockState door = Blocks.IRON_DOOR.defaultBlockState().setValue(DoorBlock.FACING, back.getOpposite());
                        room(m, s + 1, 0, f, door.setValue(DoorBlock.HALF, DoubleBlockHalf.LOWER));
                        room(m, s + 1, 0, f + 1, door.setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER));
                        room(m, s + 2, 0, f + 1, air);
                        BlockPos pos = new BlockPos(m.x() + m.dx() * (s + 2), f, m.z() + m.dz() * (s + 2));
                        Piece.this.chest(this.level, this.box, pos, back.getOpposite());
                    }
                    default -> { }
                }
            }

            void chest(LavaTubeLayout.Room m, Direction back, Direction side) {
                int s = m.half() - 1;
                BlockPos pos = m.through()
                        ? new BlockPos(m.x() + side.getStepX() * s, f, m.z() + side.getStepZ() * s)
                        : new BlockPos(m.x() + back.getStepX() * s, f, m.z() + back.getStepZ() * s);
                Piece.this.chest(this.level, this.box, pos, m.through() ? side.getOpposite() : back.getOpposite());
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

            /** Sea lanterns in the dome's wall (Teil 17o: selenite alone left the arena dark); they stay lit in the eclipse, darkness comes as an effect. */
            void lamps() {
                double cx = p.domeX + 0.5, cz = p.domeZ + 0.5, r = LavaTubeLayout.DOME_R, h = LavaTubeLayout.DOME_H;
                if (!touches(cx, cz, r + 1)) return;
                for (int x = (int) Math.floor(cx - r - 1); x <= cx + r + 1; x++) {
                    for (int z = (int) Math.floor(cz - r - 1); z <= cz + r + 1; z++) {
                        double d = LavaTubeLayout.dist(x + 0.5, z + 0.5, cx, cz), a = Math.atan2(z + 0.5 - cz, x + 0.5 - cx);
                        for (int y = f + 2; y <= f + 12; y++) {
                            boolean low = y <= f + 4 && Math.abs(Math.sin(6 * a)) > 0.97, high = y == f + 12 && Math.abs(Math.sin(3 * a)) > 0.97;
                            double air = r * Math.sqrt(1 - Math.pow((y - f) / h, 2)); // inner radius of the dome at this height
                            if ((low || high) && d >= air && d < air + 1) {
                                this.at.set(x, y, z);
                                if (this.box.isInside(this.at) && this.level.getBlockState(this.at).is(Content.CHAMBER_BASALT.get())) set(x, y, z, Blocks.SEA_LANTERN.defaultBlockState());
                                encase(x, y, z);
                            }
                        }
                    }
                }
            }

            /**
             * The dome's wall is only 1.5 thick, and a lantern can be broken: turn the solid ground around it into chamber
             * basalt, or digging in from outside skips the seal. Air (the dome, a tube's mouth) stays.
             */
            void encase(int x, int y, int z) {
                for (BlockPos b : BlockPos.betweenClosed(x - 1, y - 1, z - 1, x + 1, y + 1, z + 1)) {
                    if (!this.box.isInside(b)) continue;
                    BlockState s = this.level.getBlockState(b);
                    if (!s.isAir() && !s.is(Blocks.SEA_LANTERN) && !s.is(Content.CHAMBER_BASALT.get())) this.level.setBlock(b, chamber, Block.UPDATE_CLIENTS);
                }
            }

            /** The invisible block that calls the core when a player enters the dome (CoreSummonerBlock). */
            void summoner() {
                this.at.set(p.domeX, f, p.domeZ);
                if (!this.box.isInside(this.at)) return;
                BlockState s = Content.CORE_SUMMONER.get().defaultBlockState();
                this.level.setBlock(this.at, s, Block.UPDATE_CLIENTS);
                this.level.scheduleTick(this.at.immutable(), s.getBlock(), 20);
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
