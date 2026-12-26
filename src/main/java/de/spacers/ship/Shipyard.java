package de.spacers.ship;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.UnaryOperator;

import org.jspecify.annotations.Nullable;
import org.joml.Vector3d;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;

import de.spacers.SpaceRS;
import de.spacers.platform.Platform;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;

/** Moves blocks between the world and the shipyard, and keeps shipyard chunks loaded and ticking. */
public final class Shipyard {
    /** Shipyard of every dimension: plot i is centred at (YARD + i * PLOT_SPACING, y, YARD). */
    static final int YARD = 27_000_000;
    static final int PLOT_SPACING = 512;
    /** A ship must fit within this many blocks of its anchor horizontally (plot = 256 x 256 incl. margin). */
    static final int MAX_REACH = 120;
    static final int MAX_BLOCKS = 20_000;
    /** No neighbour/shape updates, no drops, no block entity side effects (chest contents stay), no onPlace. */
    static final int FLAGS = Block.UPDATE_CLIENTS | Block.UPDATE_SKIP_ALL_SIDEEFFECTS;

    /** First shipyard chunk x; the yard spans chunk z = YARD/16 +- 8 (plots are 256 wide). */
    private static final int YARD_CHUNK_X = (YARD - PLOT_SPACING) >> 4;

    private static final SimpleCommandExceptionType NO_BLOCK = new SimpleCommandExceptionType(Component.translatable("commands.spacers.ship.no_block"));
    private static final SimpleCommandExceptionType TOO_MANY = new SimpleCommandExceptionType(Component.translatable("commands.spacers.ship.too_many", MAX_BLOCKS));
    private static final SimpleCommandExceptionType TOO_LARGE = new SimpleCommandExceptionType(Component.translatable("commands.spacers.ship.too_large", 2 * MAX_REACH + 1));
    private static final Dynamic3CommandExceptionType BLOCKED = new Dynamic3CommandExceptionType(
            (x, y, z) -> Component.translatable("commands.spacers.ship.blocked", x, y, z));
    private static final Dynamic3CommandExceptionType PROTECTED = new Dynamic3CommandExceptionType(
            (x, y, z) -> Component.translatable("commands.spacers.ship.protected", x, y, z));
    static final DynamicCommandExceptionType UNKNOWN = new DynamicCommandExceptionType(id -> Component.translatable("commands.spacers.ship.unknown", id));

    /** Natural ground: a ship stops at these blocks instead of taking the terrain along (only the start block may be one). */
    public static final TagKey<Block> TERRAIN = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "terrain"));

    private Shipyard() {}

    /** Ships of the client's level at the pose of the current client tick; set by {@code ClientShips}. */
    public static volatile List<Ship> clientShips = List.of();

    /** The ships of a level: server data, or on the client the poses the client shows this tick. */
    public static Iterable<Ship> ships(Level level) {
        return level instanceof ServerLevel server ? ShipyardData.get(server).all() : clientShips;
    }

    /**
     * A ray (projectiles: arrows, snowballs, tridents) through the ships too: a ship block closer than the world's
     * {@code hit} wins. The result has the shipyard block (its reactions happen there) and face, but the world point,
     * where the projectile stops.
     */
    // shortcut: a target block measures its signal from that world point, so the strength does not match the spot hit
    public static BlockHitResult clip(Level level, ClipContext ctx, BlockHitResult hit, CollisionContext collision) {
        Vec3 from = ctx.getFrom(), to = ctx.getTo();
        double best = hit.getType() == HitResult.Type.MISS ? Double.MAX_VALUE : hit.getLocation().distanceToSqr(from);
        AABB ray = new AABB(from, to);
        for (Ship ship : ships(level)) {
            if (!ship.rideArea(ship.pose()).intersects(ray)) continue;
            Vec3 a = ship.toYard(ship.pose(), from);
            BlockHitResult yard = level.clip(new ClipContext(a, ship.toYard(ship.pose(), to), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, collision));
            if (yard.getType() == HitResult.Type.MISS || yard.getLocation().distanceToSqr(a) >= best) continue;
            best = yard.getLocation().distanceToSqr(a);
            hit = new BlockHitResult(ship.toWorld(ship.pose(), yard.getLocation()), yard.getDirection(), yard.getBlockPos(), yard.isInside());
        }
        return hit;
    }

    /** The ship whose blocks a world box (as large, turned into each ship's yard about its bottom centre) runs into, or null. */
    public static @Nullable Ship hit(Level level, AABB box) {
        Vec3 bottom = box.getBottomCenter();
        for (Ship ship : ships(level)) {
            if (!ship.rideArea(ship.pose()).contains(bottom)) continue;
            Vec3 f = ship.toYard(ship.pose(), bottom);
            double w = box.getXsize() / 2, d = box.getZsize() / 2;
            if (level.getBlockCollisions(null, new AABB(f.x - w, f.y, f.z - d, f.x + w, f.y + box.getYsize(), f.z + d)).iterator().hasNext())
                return ship;
        }
        return null;
    }

    /** The ship that carries an entity with its feet at {@code feet}, or null. */
    public static @Nullable Ship aboard(Level level, Vec3 feet) {
        for (Ship ship : ships(level)) if (ship.carries(ship.toYard(ship.pose(), feet))) return ship;
        return null;
    }

    /**
     * The ship block an entity with its feet at {@code feet} stands on ({@code down} below its feet, along the ship's up),
     * if it rides a ship and that is no air; else {@code null}.
     */
    public static @Nullable BlockPos below(Level level, Vec3 feet, double down) {
        for (Ship ship : ships(level)) {
            Vec3 yard = ship.toYard(ship.pose(), feet);
            if (!ship.carries(yard)) continue;
            BlockPos pos = BlockPos.containing(yard.x, yard.y - down, yard.z);
            if (!level.getBlockState(pos).isAir()) return pos;
        }
        return null;
    }

    /** Chunks in this area belong to ships; they are sent to players near the ship, not near the yard. */
    public static boolean isYardChunk(int cx, int cz) {
        return cx >= YARD_CHUNK_X && Math.abs(cz - (YARD >> 4)) <= 8;
    }

    /** Plot (= ship id) whose area contains shipyard x. */
    public static int plotOf(double x) {
        return (int) Math.round((x - YARD) / PLOT_SPACING);
    }

    /** World position of a shipyard point at its ship's current pose; {@code null} outside the yard or without a ship. */
    public static @Nullable Vec3 toWorld(ServerLevel level, double x, double y, double z) {
        Ship ship = shipAt(level, x, z);
        return ship == null ? null : ship.toWorld(ship.pose(), new Vec3(x, y, z));
    }

    /** {@code world} moved into the shipyard of the ship holding {@code yardPos}; {@code null} if that is not on a ship. */
    public static @Nullable Vec3 toYard(ServerLevel level, BlockPos yardPos, Vec3 world) {
        Ship ship = shipAt(level, yardPos.getX() + 0.5, yardPos.getZ() + 0.5);
        return ship == null ? null : ship.toYard(ship.pose(), world);
    }

    /** The ship whose plot holds shipyard position x, z; {@code null} outside the yard or on an empty plot. */
    public static @Nullable Ship shipAt(ServerLevel level, double x, double z) {
        return isYardChunk(Mth.floor(x) >> 4, Mth.floor(z) >> 4) ? ShipyardData.get(level).get(plotOf(x)) : null;
    }

    /** A block changed: in the world it wakes sleeping ships next to it; in the shipyard the ship's body is read again, and a block built outside its box grows the box. */
    public static void blockChanged(ServerLevel level, BlockPos pos, BlockState state) {
        ShipyardData data = ShipyardData.get(level);
        if (!isYardChunk(pos.getX() >> 4, pos.getZ() >> 4)) {
            data.wakeNear(pos);
            return;
        }
        int plot = plotOf(pos.getX());
        data.blocksChanged(plot);
        Ship ship = data.get(plot);
        if (ship == null || ship.yardBox().contains(Vec3.atCenterOf(pos)) || !inReach(ship, pos)) return;
        // of liquids only a source standing on the ship: water running off the deck would fall to the bottom of the world
        boolean onShip = isSource(state) && ship.yardBox().contains(Vec3.atCenterOf(pos.below())) && !level.getBlockState(pos.below()).isAir();
        if (!collectable(level, pos, state) && !onShip) return;
        Ship grown = ship.withBounds(BlockPos.min(ship.min(), pos), BlockPos.max(ship.max(), pos));
        forceChunks(level, grown, true);
        data.put(grown);
    }

    /** Whether a shipyard position lies within {@link #MAX_REACH} of the ship's anchor horizontally (blocks beyond are not part of it). */
    public static boolean inReach(Ship ship, BlockPos pos) {
        return Math.abs(pos.getX() - ship.anchor().getX()) <= MAX_REACH && Math.abs(pos.getZ() - ship.anchor().getZ()) <= MAX_REACH;
    }

    private static boolean isSource(BlockState state) {
        return state.getBlock() instanceof LiquidBlock && state.getFluidState().isSource();
    }

    private static boolean collectable(ServerLevel level, BlockPos pos, BlockState state) {
        return !state.isAir() && !(state.getBlock() instanceof LiquidBlock) && state.getDestroySpeed(level, pos) >= 0;
    }

    /** Collects the blocks face-connected to {@code start}, copies them into a free plot and removes them from the world. */
    public static Ship assemble(ServerLevel level, BlockPos start) throws CommandSyntaxException {
        return assemble(level, collect(level, start, null, null));
    }

    /** As {@link #assemble(ServerLevel, BlockPos)}; for a {@code player} every block must pass {@code mayInteract} (spawn protection), else nothing moves. */
    public static Ship assemble(ServerLevel level, BlockPos start, @Nullable Player player) throws CommandSyntaxException {
        return assemble(level, collect(level, start, player, null));
    }

    /**
     * The blocks face-connected to {@code start} that would make a ship, checked against the limits; blocks tagged
     * {@link #TERRAIN} are left out. With an {@code area} (shipyard gantry) only blocks inside it; with a {@code player}
     * every block must pass {@code mayInteract} (spawn protection).
     */
    // shortcut: claim mods that guard only through break events are not asked; fire BlockEvent.BreakEvent if one needs it
    public static Set<BlockPos> collect(ServerLevel level, BlockPos start, @Nullable Player player, @Nullable BoundingBox area)
            throws CommandSyntaxException {
        if (!collectable(level, start, level.getBlockState(start))) throw NO_BLOCK.create();
        Set<BlockPos> blocks = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        blocks.add(start.immutable());
        queue.add(start.immutable());
        while (!queue.isEmpty()) {
            BlockPos pos = queue.poll();
            for (Direction d : Direction.values()) {
                BlockPos n = pos.relative(d);
                if (blocks.contains(n) || area != null && !area.isInside(n)) continue;
                BlockState state = level.getBlockState(n);
                if (!collectable(level, n, state) || state.is(TERRAIN)) continue;
                if (blocks.size() >= MAX_BLOCKS) throw TOO_MANY.create();
                blocks.add(n);
                queue.add(n);
            }
        }

        // liquid sources standing on the ship come along (a field's water, a pool); a lake beside the hull stays
        ArrayDeque<BlockPos> below = new ArrayDeque<>(blocks);
        while (!below.isEmpty()) {
            BlockPos p = below.poll().above();
            if (blocks.contains(p) || area != null && !area.isInside(p) || !isSource(level.getBlockState(p))) continue;
            if (blocks.size() >= MAX_BLOCKS) throw TOO_MANY.create();
            blocks.add(p);
            below.add(p);
        }

        if (player != null) for (BlockPos p : blocks) if (!level.mayInteract(player, p)) throw PROTECTED.create(p.getX(), p.getY(), p.getZ());
        BlockPos center = center(blocks);
        for (BlockPos p : blocks)
            if (Math.abs(p.getX() - center.getX()) > MAX_REACH || Math.abs(p.getZ() - center.getZ()) > MAX_REACH) throw TOO_LARGE.create();
        return blocks;
    }

    /** Middle of the bounding box of {@code blocks}: the ship's anchor. */
    private static BlockPos center(Set<BlockPos> blocks) {
        BlockPos min = blocks.iterator().next(), max = min;
        for (BlockPos p : blocks) {
            min = BlockPos.min(min, p);
            max = BlockPos.max(max, p);
        }
        return new BlockPos((min.getX() + max.getX()) >> 1, (min.getY() + max.getY()) >> 1, (min.getZ() + max.getZ()) >> 1);
    }

    /** Copies {@link #collect collected} blocks into a free plot and removes them from the world. */
    public static Ship assemble(ServerLevel level, Set<BlockPos> blocks) {
        BlockPos min = blocks.iterator().next(), max = min;
        for (BlockPos p : blocks) {
            min = BlockPos.min(min, p);
            max = BlockPos.max(max, p);
        }
        BlockPos center = center(blocks);
        ShipyardData data = ShipyardData.get(level);
        int plot = data.freePlot();
        BlockPos anchor = new BlockPos(YARD + plot * PLOT_SPACING, center.getY(), YARD);
        BlockPos offset = anchor.subtract(center);
        Ship ship = new Ship(plot, anchor, min.offset(offset), max.offset(offset),
                new Pose(center.getX() + 0.5, center.getY() + 0.5, center.getZ() + 0.5, 0f), Vec3.ZERO, Vec3.ZERO, false, true, false, false, 0);
        forceChunks(level, ship, true);

        for (BlockPos p : blocks) copy(level, p, level, p.offset(offset), UnaryOperator.identity());
        for (BlockPos p : blocks) level.setBlock(p, Blocks.AIR.defaultBlockState(), FLAGS);
        settle(level, blocks);
        data.put(ship);
        return ship;
    }

    /** Puts the ship's blocks back into the world at its pose rounded to the nearest axis-aligned one (quarter turns about every axis). */
    public static void disassemble(ServerLevel level, Ship ship) throws CommandSyntaxException {
        Pose pose = ship.pose().snapped();
        Rotation rotation = Rotation.values()[pose.quarterTurns()];
        UnaryOperator<BlockState> turn = pose.rot().transform(new Vector3d(0, 1, 0)).y > 0.5 ? s -> s.rotate(rotation) : s -> tilted(s, pose);
        List<BlockPos[]> moves = placement(level, ship);
        for (BlockPos[] m : moves) copy(level, m[0], level, m[1], turn);
        for (BlockPos[] m : moves) level.setBlock(m[0], Blocks.AIR.defaultBlockState(), FLAGS);
        settle(level, moves.stream().map(m -> m[1]).toList());
        forceChunks(level, ship, false);
        ShipyardData.get(level).remove(ship.plot());
    }

    /** Where {@link #disassemble} puts each block: {shipyard, world} pairs; fails if a world spot is taken. */
    public static List<BlockPos[]> placement(ServerLevel level, Ship ship) throws CommandSyntaxException {
        Pose pose = ship.pose().snapped();
        List<BlockPos[]> moves = new ArrayList<>();
        for (BlockPos yard : BlockPos.betweenClosed(ship.min(), ship.max())) {
            if (level.getBlockState(yard).isAir()) continue;
            Vector3d w = pose.toWorld(ship.local(yard));
            BlockPos world = BlockPos.containing(w.x, w.y, w.z);
            // outside the world reads as air but setBlock would drop the block
            if (!level.isInWorldBounds(world) || !level.getBlockState(world).canBeReplaced()) throw BLOCKED.create(world.getX(), world.getY(), world.getZ());
            moves.add(new BlockPos[] {yard.immutable(), world});
        }
        return moves;
    }

    /**
     * Moves the ship's blocks into a free plot of the shipyard of {@code to} (another dimension) and the ship with them,
     * at {@code pose}. The whole box moves, air too, so nothing already lying in the new plot (terrain) joins the ship.
     */
    public static Ship transfer(ServerLevel from, Ship ship, ServerLevel to, Pose pose) {
        ShipyardData target = ShipyardData.get(to);
        int plot = target.freePlot();
        BlockPos anchor = new BlockPos(YARD + plot * PLOT_SPACING, ship.anchor().getY(), YARD);
        BlockPos offset = anchor.subtract(ship.anchor());
        Ship moved = new Ship(plot, anchor, ship.min().offset(offset), ship.max().offset(offset), pose, ship.spin(), ship.drift(),
                ship.held(), ship.assist(), ship.travel(), ship.autopilot(), ship.plated());
        forceChunks(to, moved, true);
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) copy(from, p, to, p.offset(offset), UnaryOperator.identity());
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max()))
            if (!from.getBlockState(p).isAir()) from.setBlock(p, Blocks.AIR.defaultBlockState(), FLAGS);
        forceChunks(from, ship, false);
        ShipyardData.get(from).remove(ship.plot());
        target.put(moved);
        return moved;
    }

    /** Takes the ship out of the world with all that is in it, nothing drops. */
    static void scrap(ServerLevel level, Ship ship) {
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) if (!level.getBlockState(p).isAir()) level.setBlock(p, Blocks.AIR.defaultBlockState(), FLAGS);
        forceChunks(level, ship, false);
        ShipyardData.get(level).remove(ship.plot());
    }

    /** Copies a block (turned by {@code turn}) with its block entity and scheduled ticks; the ticks' remaining delay is lost. */
    private static void copy(ServerLevel fromLevel, BlockPos from, ServerLevel toLevel, BlockPos to, UnaryOperator<BlockState> turn) {
        BlockState original = fromLevel.getBlockState(from), state = turn.apply(original);
        BlockEntity be = fromLevel.getBlockEntity(from);
        CompoundTag tag = be == null ? null : be.saveWithFullMetadata(fromLevel.registryAccess());
        toLevel.setBlock(to, state, FLAGS);
        if (fromLevel.getBlockTicks().hasScheduledTick(from, original.getBlock())) toLevel.scheduleTick(to, state.getBlock(), 1);
        FluidState fluid = state.getFluidState();
        if (!fluid.isEmpty() && fromLevel.getFluidTicks().hasScheduledTick(from, fluid.getType())) toLevel.scheduleTick(to, fluid.getType(), 1);
        if (tag == null) return;
        BlockEntity copy = BlockEntity.loadStatic(to, state, tag, toLevel.registryAccess());
        if (copy != null) toLevel.setBlockEntity(copy);
    }

    /**
     * The shape and neighbour updates that moving without side effects skipped, for world positions that changed: blocks
     * join their surroundings (fences, stairs), water flows into the gap, redstone notices.
     */
    private static void settle(ServerLevel level, Collection<BlockPos> changed) {
        for (BlockPos p : changed) {
            BlockState state = level.getBlockState(p);
            Block.updateOrDestroy(state, Block.updateFromNeighbourShapes(state, level, p), level, p, Block.UPDATE_ALL);
        }
        for (BlockPos p : changed) {
            BlockState state = level.getBlockState(p);
            state.updateNeighbourShapes(level, p, Block.UPDATE_ALL);
            level.updateNeighborsAt(p, state.getBlock(), null);
        }
    }

    /**
     * A block state turned with a ship that lies on its side or upside down: directions and axes turn where the block
     * allows the new value, top and bottom swap when the ship is upside down. Connections follow in {@link #settle}.
     */
    // shortcut: a block that cannot point the new way (stairs facing up) keeps its value; good enough for whole-ship flips
    static BlockState tilted(BlockState state, Pose pose) {
        boolean flipped = pose.rot().transform(new Vector3d(0, 1, 0)).y < -0.5;
        for (Property<?> p : state.getProperties()) {
            Object v = state.getValue(p);
            if (v instanceof Direction d) state = with(state, p, turned(d, pose));
            else if (v instanceof Direction.Axis a) state = with(state, p, turned(Direction.fromAxisAndDirection(a, Direction.AxisDirection.POSITIVE), pose).getAxis());
            else if (!flipped) continue;
            else if (v instanceof Half h) state = with(state, p, h == Half.TOP ? Half.BOTTOM : Half.TOP);
            else if (v instanceof SlabType t) state = with(state, p, t == SlabType.TOP ? SlabType.BOTTOM : t == SlabType.BOTTOM ? SlabType.TOP : t);
            else if (v instanceof DoubleBlockHalf h) state = with(state, p, h == DoubleBlockHalf.UPPER ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
            else if (v instanceof AttachFace f) state = with(state, p, f == AttachFace.FLOOR ? AttachFace.CEILING : f == AttachFace.CEILING ? AttachFace.FLOOR : f);
        }
        return state;
    }

    private static Direction turned(Direction d, Pose pose) {
        Vector3d v = pose.rot().transform(new Vector3d(d.getStepX(), d.getStepY(), d.getStepZ()));
        return Direction.getApproximateNearest(v.x, v.y, v.z);
    }

    private static <T extends Comparable<T>> BlockState with(BlockState state, Property<T> property, Object value) {
        return property.getPossibleValues().contains(value) ? state.setValue(property, property.getValueClass().cast(value)) : state;
    }

    static void forceChunks(ServerLevel level, Ship ship, boolean add) {
        for (int cx = ship.minChunk().x(); cx <= ship.maxChunk().x(); cx++)
            for (int cz = ship.minChunk().z(); cz <= ship.maxChunk().z(); cz++)
                Platform.get().forceChunk(level, ship.anchor(), cx, cz, add);
    }
}
