package de.spacers.ship;

import org.joml.Vector3d;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * A ship: its blocks live in shipyard plot {@code plot}, inside {@code min..max} (shipyard coordinates).
 * {@code anchor} is the shipyard block whose centre sits at the pose position; {@code spin} is yaw degrees per tick,
 * {@code drift} blocks per tick. A {@code held} ship moves only as commanded (spin around its anchor, drift); any other
 * ship falls and collides ({@link ShipPhysics}), with spin and drift as its velocities. With {@code assist} (flight
 * assist) its engines hold it still while no key is pressed, with or without a pilot.
 */
public record Ship(int plot, BlockPos anchor, BlockPos min, BlockPos max, Pose pose, float spin, Vec3 drift, boolean held, boolean assist) {
    /** Entities this far above the ship's top still ride along (jumping, standing on a slab on the top block). */
    private static final int RIDE_HEIGHT = 3;

    static final Codec<Pose> POSE_CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.DOUBLE.fieldOf("x").forGetter(Pose::x),
            Codec.DOUBLE.fieldOf("y").forGetter(Pose::y),
            Codec.DOUBLE.fieldOf("z").forGetter(Pose::z),
            Codec.FLOAT.fieldOf("yaw").forGetter(Pose::yaw)
    ).apply(i, Pose::new));

    public static final Codec<Ship> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.INT.fieldOf("plot").forGetter(Ship::plot),
            BlockPos.CODEC.fieldOf("anchor").forGetter(Ship::anchor),
            BlockPos.CODEC.fieldOf("min").forGetter(Ship::min),
            BlockPos.CODEC.fieldOf("max").forGetter(Ship::max),
            POSE_CODEC.fieldOf("pose").forGetter(Ship::pose),
            Codec.FLOAT.fieldOf("spin").forGetter(Ship::spin),
            Vec3.CODEC.optionalFieldOf("drift", Vec3.ZERO).forGetter(Ship::drift),
            Codec.BOOL.optionalFieldOf("held", false).forGetter(Ship::held),
            Codec.BOOL.optionalFieldOf("assist", true).forGetter(Ship::assist)
    ).apply(i, Ship::new));

    public Ship withPose(Pose pose) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist);
    }

    public Ship withSpin(float spin) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist);
    }

    public Ship withDrift(Vec3 drift) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist);
    }

    public Ship withHeld(boolean held) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist);
    }

    public Ship withAssist(boolean assist) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist);
    }

    public Ship withMotion(Pose pose, float spin, Vec3 drift) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist);
    }

    /** Farthest horizontal distance of a ship block from the anchor, in blocks. */
    public int reach() {
        return Math.max(Math.max(max.getX() - anchor.getX(), anchor.getX() - min.getX()),
                Math.max(max.getZ() - anchor.getZ(), anchor.getZ() - min.getZ()));
    }

    /** The ship's blocks in the shipyard. */
    public AABB yardBox() {
        return AABB.encapsulatingFullBlocks(min, max);
    }

    /**
     * Whether an entity with its feet at this shipyard point rides along: inside the ship's box or up to
     * {@link #RIDE_HEIGHT} above it.
     */
    // shortcut: box, not the hull; an entity on the ground inside a U-shaped ship's footprint rides too. Upgrade when ships get such shapes.
    public boolean carries(Vec3 yard) {
        AABB box = yardBox();
        return yard.x >= box.minX && yard.x <= box.maxX && yard.z >= box.minZ && yard.z <= box.maxZ
                && yard.y >= box.minY && yard.y <= box.maxY + RIDE_HEIGHT;
    }

    /** World area around the ship at {@code pose} that holds every entity it {@link #carries}. */
    public AABB rideArea(Pose pose) {
        int r = reach() + 2;
        AABB box = yardBox();
        return new AABB(pose.x() - r, pose.y() + box.minY - anchor.getY() - 1, pose.z() - r,
                pose.x() + r, pose.y() + box.maxY - anchor.getY() + RIDE_HEIGHT + 1, pose.z() + r);
    }

    /** Moves an entity riding the ship from where it was at pose {@code from} to the same spot at {@code to}. */
    public void carry(Entity e, Pose from, Pose to) {
        Vec3 yard = toYard(from, e.position());
        if (!carries(yard)) return;
        float turn = to.yaw() - from.yaw();
        e.setPos(toWorld(to, yard));
        e.setYRot(e.getYRot() + turn);
        e.setYHeadRot(e.getYHeadRot() + turn);
        if (e instanceof LivingEntity living) living.yBodyRot += turn;
        e.setDeltaMovement(e.getDeltaMovement().yRot((float) Math.toRadians(-turn)));
        for (Entity p : e.getPassengers()) { // the pilot on its seat
            e.positionRider(p);
            p.setYRot(p.getYRot() + turn);
            p.setYHeadRot(p.getYHeadRot() + turn);
        }
    }

    /**
     * A pose change too big for one tick of flight (commands {@code move}, {@code rotate}): the server teleports players
     * along instead of their clients moving them, which the movement check would refuse.
     */
    public static boolean isJump(Pose from, Pose to) {
        double dx = to.x() - from.x(), dy = to.y() - from.y(), dz = to.z() - from.z();
        return dx * dx + dy * dy + dz * dz > 4 || Math.abs(Mth.wrapDegrees(to.yaw() - from.yaw())) > 10;
    }

    /** Chunks holding the ship's blocks and the blocks right next to them (their light and faces show at the edge). */
    public ChunkPos minChunk() {
        return new ChunkPos((min.getX() - 1) >> 4, (min.getZ() - 1) >> 4);
    }

    public ChunkPos maxChunk() {
        return new ChunkPos((max.getX() + 1) >> 4, (max.getZ() + 1) >> 4);
    }

    /** Offset of a shipyard block centre from the anchor block centre. */
    public Vector3d local(BlockPos yardPos) {
        return new Vector3d(yardPos.getX() - anchor.getX(), yardPos.getY() - anchor.getY(), yardPos.getZ() - anchor.getZ());
    }

    /** World position of a point given in shipyard coordinates, with the ship at {@code pose}. */
    public Vec3 toWorld(Pose pose, Vec3 yard) {
        Vector3d w = pose.toWorld(new Vector3d(yard.x - anchor.getX() - 0.5, yard.y - anchor.getY() - 0.5, yard.z - anchor.getZ() - 0.5));
        return new Vec3(w.x, w.y, w.z);
    }

    /** Shipyard position of a world point, with the ship at {@code pose}. */
    public Vec3 toYard(Pose pose, Vec3 world) {
        Vector3d l = pose.toLocal(new Vector3d(world.x, world.y, world.z));
        return new Vec3(l.x + anchor.getX() + 0.5, l.y + anchor.getY() + 0.5, l.z + anchor.getZ() + 0.5);
    }
}
