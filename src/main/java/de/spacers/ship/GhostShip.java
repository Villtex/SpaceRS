package de.spacers.ship;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.joml.Vector3dc;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.mob.NeptuneMob;
import de.spacers.platform.Net;
import de.spacers.world.GhostShipLayout;
import de.spacers.world.GhostShipLayout.Kind;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.network.Filterable;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.HangingMossBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * The ghost ship in the eye of Neptune's dark spot (docs/planeten/neptun-bauwerke.md, Teil 13zz8): a real ship, built from {@link GhostShipLayout} when someone first
 * comes near the eye of a storm, that drifts along with it until it dies. Whoever sits down at its helm has it for good; the next storm brings another.
 */
public final class GhostShip extends SavedData {
    private static final SavedDataType<GhostShip> TYPE = new SavedDataType<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ghost_ship"), () -> new GhostShip(-1, -1),
            RecordCodecBuilder.create(i -> i.group(Codec.LONG.fieldOf("storm").forGetter(g -> g.storm), Codec.INT.fieldOf("plot").forGetter(g -> g.plot)).apply(i, GhostShip::new)), null);
    /** Its planks at this height: it lies in the sea up to the wales. */
    private static final double LEVEL = 302.5;
    /** Built once someone is so near to the middle of the eye, blocks; a storm needs that much power to carry it; it leaves only when nobody is this near. */
    private static final double NEAR = 480, WEAKEST = 0.3, WITNESS = 128;

    /** The storm it was last built for, by number, and its plot as long as nobody has taken it, else -1. */
    private long storm;
    private int plot;
    /** Someone is near the eye; its shrouds hang; not saved. */
    private boolean seen, hung;

    private GhostShip(long storm, int plot) {
        this.storm = storm;
        this.plot = plot;
    }

    static void tick(ServerLevel level, ShipyardData data) {
        if (level.dimension() == Neptune.DIMENSION) level.getDataStorage().computeIfAbsent(TYPE).tickOn(level, data);
    }

    private void tickOn(ServerLevel level, ShipyardData data) {
        Ship ship = this.plot < 0 ? null : data.get(this.plot);
        if (this.plot >= 0 && (ship == null || !ship.held() || data.controls.containsKey(this.plot))) { // taken, or taken apart: from now on a ship like any other
            if (ship != null) take(level, data, ship);
            ship = null;
            this.plot = -1;
            this.setDirty();
        }
        long time = level.getGameTime();
        if (time % 20 != 0 || level.players().isEmpty()) return;
        NeptuneAir.Spot spot = NeptuneAir.spot(time);
        long now = NeptuneAir.storm(time);
        Vec3 place = new Vec3(spot.x(), LEVEL, spot.z());
        if (ship != null && this.storm != now && !anyone(level, at(ship), WITNESS)) { // gone with its storm
            Shipyard.scrap(level, ship);
            ship = null;
            this.plot = -1;
            this.setDirty();
        }
        boolean near = spot.power() > WEAKEST && anyone(level, place, NEAR);
        if (this.storm != now && ship == null && near) {
            ship = build(level, data, new Pose(place.x, place.y, place.z, 0f), now);
            this.storm = now;
            this.plot = ship.plot();
            this.setDirty();
        }
        if (ship != null && this.storm == now) {
            if (near && !this.seen && !anyone(level, at(ship), WITNESS)) { // back to the eye, which went on without it
                ship = ship.withPose(new Pose(place.x, place.y, place.z, 0f));
                data.put(ship);
                write(level, ship, now);
            }
            double[] d = NeptuneAir.spotDrift(time);
            Vec3 drift = new Vec3(d[0], 0, d[1]);
            if (!ship.drift().equals(drift)) data.put(ship.withDrift(drift));
        }
        this.seen = near;
        boolean aboard = ship != null && anyone(level, at(ship), 80);
        if (aboard && !this.hung && level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().get(GameRules.SPAWN_MONSTERS)) this.hung = shrouds(level, ship);
        if (!aboard) this.hung = false;
        if (time % 40 == 0) {
            Vec3 light = ship != null ? lantern(ship) : this.storm != now && spot.power() > WEAKEST ? place.add(GhostShipLayout.LANTERN[0], GhostShipLayout.LANTERN[1], 0) : null;
            Net.sendAll(level, new Light(Optional.ofNullable(light)));
        }
    }

    /** Among the torn sails hang some that are none ({@link NeptuneMob.Shroud}); whether all of them do. */
    private static boolean shrouds(ServerLevel level, Ship ship) {
        AABB box = ship.rideArea(ship.pose());
        if (!level.hasChunksAt(BlockPos.containing(box.getMinPosition()), BlockPos.containing(box.getMaxPosition())) || !level.areEntitiesLoaded(ChunkPos.pack(BlockPos.containing(at(ship))))) return false;
        int there = level.getEntitiesOfClass(NeptuneMob.Shroud.class, box).size();
        for (int i = there; i < GhostShipLayout.SHROUDS.length; i++) {
            NeptuneMob.Shroud shroud = Content.SHROUD.get().create(level, EntitySpawnReason.STRUCTURE);
            if (shroud == null) return true;
            int[] s = GhostShipLayout.SHROUDS[i];
            Vec3 at = ship.toWorld(ship.pose(), Vec3.atBottomCenterOf(ship.anchor().offset(s[0], s[1], s[2])));
            shroud.snapTo(at.x, at.y, at.z, -90, 0);
            shroud.hang(-90);
            level.addFreshEntity(shroud);
        }
        return true;
    }

    private static Vec3 at(Ship ship) {
        return new Vec3(ship.pose().x(), ship.pose().y(), ship.pose().z());
    }

    private static Vec3 lantern(Ship ship) {
        int[] l = GhostShipLayout.LANTERN;
        return ship.toWorld(ship.pose(), Vec3.atCenterOf(ship.anchor().offset(l[0], l[1], l[2])));
    }

    private static boolean anyone(ServerLevel level, Vec3 at, double range) {
        return level.players().stream().anyMatch(p -> !p.isSpectator() && p.position().subtract(at).horizontalDistance() < range);
    }

    /** Someone sat down at the helm. */
    private static void take(ServerLevel level, ShipyardData data, Ship ship) {
        data.put(ship.withHeld(false).withDrift(Vec3.ZERO));
        Vec3 at = at(ship);
        level.playSound(null, at.x, at.y + 6, at.z, SoundEvents.BELL_BLOCK, SoundSource.AMBIENT, 4, 0.5f);
    }

    /** Builds the ship at {@code pose}, balanced, its tanks full, its hull strengthened against the pressure. */
    static Ship build(ServerLevel level, ShipyardData data, Pose pose, long storm) {
        Ship ship = raise(level, data, pose, new Vec3i(GhostShipLayout.AFT, -GhostShipLayout.DOWN, -GhostShipLayout.SIDE), new Vec3i(GhostShipLayout.FORE, GhostShipLayout.UP, GhostShipLayout.SIDE), new Plan() {
            @Override
            public BlockState state(int u, int y, int w) {
                return GhostShip.state(GhostShipLayout.kind(u, y, w), u, y, w);
            }

            @Override
            public void fit(ServerLevel level, BlockPos p, int u, int y, int w) {
                Kind k = GhostShipLayout.kind(u, y, w);
                if (k == Kind.CHEST_CABIN || k == Kind.CHEST_HOLD)
                    RandomizableContainer.setBlockEntityLootTable(level, level.getRandom(), p.immutable(), ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/ghost_ship_" + k.name().substring(6).toLowerCase(Locale.ROOT))));
            }

            @Override
            public int[] trim(double u, double y, double w) {
                return GhostShipLayout.trim(u, y, w);
            }
        }, GhostShipLayout.BALLAST, GhostShipLayout.LIFT_AT, GhostShipLayout.PUSH_AT);
        write(level, ship, storm);
        ship = ship.withPlated(Reentry.hull(level, ship).size());
        data.put(ship);
        return ship;
    }

    /** A ship as a plan has it: u to the bow, y up, w to starboard. */
    interface Plan {
        BlockState state(int u, int y, int w);

        /** What goes into the block at {@code p} once it stands. */
        void fit(ServerLevel level, BlockPos p, int u, int y, int w);

        /** What to put into each ballast cell for a weight that pulls so far off ({@link GhostShipLayout#trim}). */
        int[] trim(double u, double y, double w);
    }

    /** Builds a held ship at {@code pose} from a plan between {@code from} and {@code to}, its tanks full, with ballast in {@code cells} so that it hangs level on its lift and does not pitch when it drives. */
    static Ship raise(ServerLevel level, ShipyardData data, Pose pose, Vec3i from, Vec3i to, Plan plan, List<int[]> cells, double liftAt, double pushAt) {
        int plot = data.freePlot();
        BlockPos anchor = new BlockPos(Shipyard.YARD + plot * Shipyard.PLOT_SPACING, 300, Shipyard.YARD), min = anchor.offset(from), max = anchor.offset(to);
        Ship ship = new Ship(plot, anchor, min, max, pose, Vec3.ZERO, Vec3.ZERO, true, true, false, false, 0);
        Shipyard.forceChunks(level, ship, true);
        for (BlockPos p : BlockPos.betweenClosed(min, max)) {
            int u = p.getX() - anchor.getX(), y = p.getY() - anchor.getY(), w = p.getZ() - anchor.getZ();
            level.setBlock(p, plan.state(u, y, w), Shipyard.FLAGS); // air too: something may lie there
            plan.fit(level, p, u, y, w);
            if (level.getBlockEntity(p) instanceof FuelTankBlockEntity tank) tank.tank.insert(Content.HYDROGEN.get(), 64_000);
        }
        RigidBody body = ShipPhysics.wet(level, ship, ShipPhysics.body(level, ship));
        Vector3dc com = body.centreOfMass();
        int[] load = plan.trim((com.x() - liftAt) * body.mass(), (com.y() - pushAt) * body.mass(), com.z() * body.mass());
        BlockState[] ballast = {null, Blocks.WOOL.black().defaultBlockState(), Blocks.DARK_OAK_PLANKS.defaultBlockState(), Blocks.DEEPSLATE.defaultBlockState(), Blocks.IRON_BLOCK.defaultBlockState()};
        for (int i = 0; i < load.length; i++) {
            int[] at = cells.get(i);
            if (load[i] > 0) level.setBlock(anchor.offset(at[0], at[1], at[2]), ballast[load[i]], Shipyard.FLAGS);
        }
        data.put(ship);
        return ship;
    }

    /** The log counts the storms; its last entry is always of today. */
    private static void write(ServerLevel level, Ship ship, long storm) {
        int[] at = GhostShipLayout.LOG;
        if (!(level.getBlockEntity(ship.anchor().offset(at[0], at[1], at[2])) instanceof LecternBlockEntity lectern)) return;
        long count = 412 + storm;
        List<Filterable<Component>> pages = new ArrayList<>();
        for (int i = 1; i <= 4; i++) pages.add(Filterable.passThrough(Component.translatable("book.spacers.ghost_log." + i, count, LocalDate.now().format(DateTimeFormatter.ofPattern("d. M. yyyy")))));
        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        book.set(DataComponents.WRITTEN_BOOK_CONTENT, new WrittenBookContent(Filterable.passThrough("Log"), "Expedition", 0, pages, true));
        lectern.setBook(book);
    }

    private static BlockState state(Kind k, int u, int y, int w) {
        return switch (k) {
            case NONE, AIR -> Blocks.AIR.defaultBlockState();
            case HULL -> Blocks.DARK_OAK_PLANKS.defaultBlockState();
            case WALE -> Blocks.STRIPPED_DARK_OAK_WOOD.defaultBlockState();
            case KEEL -> Blocks.DARK_OAK_WOOD.defaultBlockState();
            case PLANK -> Blocks.SPRUCE_PLANKS.defaultBlockState();
            case RAIL -> Blocks.DARK_OAK_SLAB.defaultBlockState();
            case POST, ROPE -> fence(u, y, w);
            case WINDOW -> Blocks.GLASS.defaultBlockState();
            case STEP_AFT, STEP_FORE -> Blocks.SPRUCE_STAIRS.defaultBlockState().setValue(StairBlock.FACING, k == Kind.STEP_AFT ? Direction.WEST : Direction.EAST);
            case LADDER -> Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, Direction.WEST);
            case MAST -> Blocks.PALE_OAK_LOG.defaultBlockState();
            case YARD -> Blocks.PALE_OAK_LOG.defaultBlockState().setValue(RotatedPillarBlock.AXIS, u > 16 ? Direction.Axis.X : Direction.Axis.Z);
            case SAIL -> Blocks.WOOL.lightGray().defaultBlockState();
            case SEAM -> Blocks.WOOL.gray().defaultBlockState();
            case STRAND, STRAND_TIP -> Blocks.PALE_HANGING_MOSS.defaultBlockState().setValue(HangingMossBlock.TIP, k == Kind.STRAND_TIP);
            case CASE -> Blocks.DARK_OAK_WOOD.defaultBlockState();
            case LIGHT -> Blocks.OCHRE_FROGLIGHT.defaultBlockState();
            case HELM, WHEEL -> Content.COCKPIT.get().defaultBlockState().setValue(CockpitBlock.FACING, Direction.EAST);
            case NAV -> Content.NAV_COMPUTER.get().defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.WEST);
            case TABLE -> Blocks.STRIPPED_DARK_OAK_WOOD.defaultBlockState();
            case MUG -> Content.MUG.get().defaultBlockState();
            case STOOL_A, STOOL_B, STOOL_C -> Blocks.DARK_OAK_STAIRS.defaultBlockState().setValue(StairBlock.FACING, k == Kind.STOOL_B ? Direction.WEST : Direction.EAST);
            case LOG -> Blocks.LECTERN.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, Direction.NORTH).setValue(LecternBlock.HAS_BOOK, true);
            case BED_FOOT, BED_HEAD -> Blocks.BED.gray().defaultBlockState().setValue(BedBlock.FACING, Direction.WEST).setValue(BedBlock.PART, k == Kind.BED_FOOT ? BedPart.FOOT : BedPart.HEAD);
            case CHEST_CABIN, CHEST_HOLD -> Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, w < 0 ? Direction.SOUTH : Direction.NORTH);
            case BARREL -> Blocks.BARREL.defaultBlockState().setValue(BlockStateProperties.FACING, Direction.UP);
            case SHELF -> Blocks.BOOKSHELF.defaultBlockState();
            case CARPET -> Blocks.CARPET.red().defaultBlockState();
            case DOOR_LOWER, DOOR_UPPER -> Blocks.DARK_OAK_DOOR.defaultBlockState().setValue(DoorBlock.FACING, Direction.WEST).setValue(DoorBlock.HALF, k == Kind.DOOR_LOWER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
            case ENGINE_DOWN -> engine(Direction.DOWN);
            case ENGINE_AFT -> engine(Direction.WEST);
            case ENGINE_FORE -> engine(Direction.EAST);
            case ENGINE_PORT -> engine(Direction.NORTH);
            case ENGINE_STARBOARD -> engine(Direction.SOUTH);
            case TANK -> Content.TITANIUM_FUEL_TANK.get().defaultBlockState();
        };
    }

    /** Its nozzle points to {@code nozzle}. */
    private static BlockState engine(Direction nozzle) {
        return Content.CARBON_ENGINE.get().defaultBlockState().setValue(EngineBlock.FACING, nozzle);
    }

    /** Joined to its like on the plan, since nothing updates its neighbours here. */
    private static BlockState fence(int u, int y, int w) {
        BlockState s = Blocks.DARK_OAK_FENCE.defaultBlockState();
        for (Direction d : Direction.Plane.HORIZONTAL) {
            Kind n = GhostShipLayout.kind(u + d.getStepX(), y, w + d.getStepZ());
            if (n == Kind.ROPE || n == Kind.POST || n == Kind.MAST || n == Kind.HULL || n == Kind.WALE) s = s.setValue(CrossCollisionBlock.PROPERTY_BY_DIRECTION.get(d), true);
        }
        return s;
    }

    /** Where the lantern over its stern burns, for all on Neptune: they see it right across the eye. Empty without a ship. */
    public record Light(Optional<Vec3> at) implements CustomPacketPayload {
        public static final Type<Light> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ghost_light"));
        public static final StreamCodec<ByteBuf, Light> CODEC = ByteBufCodecs.optional(Vec3.STREAM_CODEC).map(Light::new, Light::at);

        @Override
        public Type<Light> type() {
            return TYPE;
        }
    }
}
