package de.spacers.ship;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.joml.Vector3d;
import org.joml.Vector3dc;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Free ships: gravity, air drag and collision with the world's blocks, one tick at a time. Only yaw turns the ship
 * (around its centre of mass); spin and drift of the {@link Ship} are its velocities.
 */
public final class ShipPhysics {
    /** Seconds per tick. */
    static final double TICK = 0.05;
    static final double GRAVITY = 9.81;
    // shortcut: vanilla-style drag per tick (terminal speed ~1.2 blocks/tick, below Ship.isJump); real air per planet in Teil 8
    static final double DRAG = 0.98;
    /** Speed kept per tick while resting on the ground. */
    static final double GROUND_FRICTION = 0.5;
    /** Slower than this (blocks or degrees per tick) counts as standing still, so a resting pose stays exactly equal. */
    static final double REST = 1e-4;

    // shortcut: density by sound type, kg per full block; a table by block or tag when mass starts to matter (Teil 6)
    private static final Map<SoundType, Double> DENSITY = Map.ofEntries(
            Map.entry(SoundType.WOOD, 600.0), Map.entry(SoundType.NETHER_WOOD, 600.0), Map.entry(SoundType.CHERRY_WOOD, 600.0),
            Map.entry(SoundType.BAMBOO_WOOD, 400.0), Map.entry(SoundType.WOOL, 100.0), Map.entry(SoundType.GLASS, 2500.0),
            Map.entry(SoundType.STONE, 2500.0), Map.entry(SoundType.DEEPSLATE, 2900.0), Map.entry(SoundType.METAL, 7800.0),
            Map.entry(SoundType.IRON, 7800.0), Map.entry(SoundType.COPPER, 8900.0), Map.entry(SoundType.ANVIL, 7800.0),
            Map.entry(SoundType.NETHERITE_BLOCK, 10000.0), Map.entry(SoundType.GRAVEL, 1600.0), Map.entry(SoundType.SAND, 1600.0));
    private static final double DEFAULT_DENSITY = 1500;

    /** Mass properties and the collision boxes (ship-local, from the anchor block centre) of the outer blocks. */
    record Body(RigidBody rigid, List<AABB> boxes) {}

    private ShipPhysics() {}

    static double density(BlockState state) {
        return DENSITY.getOrDefault(state.getSoundType(), DEFAULT_DENSITY);
    }

    /** Reads the ship's blocks from the shipyard. */
    static Body body(ServerLevel level, Ship ship) {
        RigidBody rigid = new RigidBody();
        List<AABB> boxes = new ArrayList<>();
        BlockPos.MutableBlockPos n = new BlockPos.MutableBlockPos();
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) {
            BlockState state = level.getBlockState(p);
            if (state.isAir()) continue;
            Vector3d l = ship.local(p);
            // shortcut: every block weighs a full block (slabs, torches); scale by shape volume if it shows
            rigid.addBlock(l.x, l.y, l.z, density(state));
            VoxelShape shape = state.getCollisionShape(level, p);
            if (shape.isEmpty() || !exposed(level, p, n)) continue;
            for (AABB box : shape.toAabbs()) boxes.add(box.move(l.x - 0.5, l.y - 0.5, l.z - 0.5));
        }
        return new Body(rigid, boxes);
    }

    /** Terrain can only reach a block with a neighbour that does not fill its whole block. */
    private static boolean exposed(ServerLevel level, BlockPos p, BlockPos.MutableBlockPos n) {
        for (Direction d : Direction.values())
            if (!level.getBlockState(n.setWithOffset(p, d)).isCollisionShapeFullBlock(level, n)) return true;
        return false;
    }

    /** The ship one tick later. */
    static Ship step(ServerLevel level, Ship ship, Body body) {
        RigidBody rigid = body.rigid();
        if (rigid.mass() <= 0 || body.boxes().isEmpty()) return ship;
        Vector3dc com = rigid.centreOfMass();
        rigid.clearForces();
        rigid.applyForce(new Vector3d(0, -GRAVITY * rigid.mass(), 0), new Vector3d());
        Vector3d a = rigid.acceleration().mul(TICK * TICK);
        Vec3 v = ship.drift().add(a.x, a.y, a.z).scale(DRAG);
        double spin = (ship.spin() + Math.toDegrees(rigid.yawAcceleration()) * TICK * TICK) * DRAG;

        Pose pose = ship.pose();
        if (Math.abs(spin) >= REST) {
            Pose turned = pose.turnedAround(com, (float) spin);
            if (overlaps(level, worldBoxes(body, turned))) spin = 0;
            else pose = turned;
        } else spin = 0;

        List<AABB> boxes = worldBoxes(body, pose);
        AABB all = boxes.get(0);
        for (AABB b : boxes) all = all.minmax(b);
        all = all.expandTowards(v);
        // unloaded chunks read as empty: stand still rather than fall through the ground
        if (!level.hasChunksAt(Mth.floor(all.minX), Mth.floor(all.minZ), Mth.floor(all.maxX), Mth.floor(all.maxZ)))
            return ship;

        Vec3 moved = collide(level, boxes, v);
        boolean ground = v.y < 0 && moved.y != v.y;
        double friction = ground ? GROUND_FRICTION : 1;
        Vec3 drift = new Vec3(rest(moved.x != v.x ? 0 : v.x * friction), rest(moved.y != v.y ? 0 : v.y),
                rest(moved.z != v.z ? 0 : v.z * friction));
        spin = rest(spin * friction);
        if (moved.lengthSqr() > REST * REST)
            pose = new Pose(pose.x() + moved.x, pose.y() + moved.y, pose.z() + moved.z, pose.yaw());
        return ship.withMotion(pose, (float) spin, drift);
    }

    private static double rest(double v) {
        return Math.abs(v) < REST ? 0 : v;
    }

    /** The body's boxes at {@code pose}, each widened to the axis-aligned box around it (yaw only, heights stay exact). */
    // shortcut: a turned box collides as its axis-aligned bounds, so near 45 degrees a ship rests on corners up to 0.2 blocks past its edge
    static List<AABB> worldBoxes(Body body, Pose pose) {
        double rad = Math.toRadians(pose.yaw());
        double cos = Math.abs(Math.cos(rad)), sin = Math.abs(Math.sin(rad));
        List<AABB> out = new ArrayList<>(body.boxes().size());
        for (AABB b : body.boxes()) {
            Vec3 lc = b.getCenter();
            Vector3d c = pose.toWorld(new Vector3d(lc.x, lc.y, lc.z));
            double hx = b.getXsize() / 2, hy = b.getYsize() / 2, hz = b.getZsize() / 2;
            double ex = cos * hx + sin * hz, ez = sin * hx + cos * hz;
            out.add(new AABB(c.x - ex, c.y - hy, c.z - ez, c.x + ex, c.y + hy, c.z + ez));
        }
        return out;
    }

    private static boolean overlaps(ServerLevel level, List<AABB> boxes) {
        for (AABB b : boxes) {
            AABB inner = b.deflate(1e-4);
            for (VoxelShape s : blockShapes(level, inner)) if (s.toAabbs().stream().anyMatch(inner::intersects)) return true;
        }
        return false;
    }

    /**
     * Collision shapes (moved to their place) of the world blocks in the cells {@code box} touches, plus the layer below
     * for blocks taller than one (fences, walls). Vanilla {@code getBlockCollisions} looks one cell further on every
     * side, five times the lookups for a block-sized box.
     */
    private static List<VoxelShape> blockShapes(ServerLevel level, AABB box) {
        List<VoxelShape> out = new ArrayList<>();
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int x = Mth.floor(box.minX); x < Mth.ceil(box.maxX); x++)
            for (int z = Mth.floor(box.minZ); z < Mth.ceil(box.maxZ); z++)
                for (int y = Mth.floor(box.minY) - 1; y < Mth.ceil(box.maxY); y++) {
                    BlockState state = level.getBlockState(p.set(x, y, z));
                    if (state.isAir()) continue;
                    VoxelShape shape = state.getCollisionShape(level, p);
                    if (!shape.isEmpty()) out.add(shape.move(x, y, z));
                }
        return out;
    }

    /** How far the boxes get along {@code move} before hitting world blocks: vanilla's per-axis sweep, Y first. */
    static Vec3 collide(ServerLevel level, List<AABB> boxes, Vec3 move) {
        List<List<VoxelShape>> shapes = new ArrayList<>(boxes.size());
        for (AABB b : boxes) shapes.add(blockShapes(level, b.expandTowards(move)));
        double dy = move.y;
        for (int i = 0; i < boxes.size() && dy != 0; i++) dy = Shapes.collide(Direction.Axis.Y, boxes.get(i), shapes.get(i), dy);
        double dx = move.x;
        for (int i = 0; i < boxes.size() && dx != 0; i++) dx = Shapes.collide(Direction.Axis.X, boxes.get(i).move(0, dy, 0), shapes.get(i), dx);
        double dz = move.z;
        for (int i = 0; i < boxes.size() && dz != 0; i++) dz = Shapes.collide(Direction.Axis.Z, boxes.get(i).move(dx, dy, 0), shapes.get(i), dz);
        return new Vec3(dx, dy, dz);
    }
}
