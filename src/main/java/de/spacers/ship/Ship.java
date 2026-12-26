package de.spacers.ship;

import org.joml.Quaterniond;
import org.joml.Vector3d;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * A ship: its blocks live in shipyard plot {@code plot}, inside {@code min..max} (shipyard coordinates).
 * {@code anchor} is the shipyard block whose centre sits at the pose position; {@code spin} is the turn per tick (world
 * axis times degrees, right hand: clockwise yaw is -y), {@code drift} blocks per tick. A {@code held} ship moves only as commanded (spin around its anchor, drift); any other
 * ship falls and collides ({@link ShipPhysics}), with spin and drift as its velocities. With {@code assist} (flight
 * assist) its engines hold it still while no key is pressed, with or without a pilot. With {@code travel} (travel drive)
 * its engines push harder and it may fly faster in open system space ({@link ShipPhysics#TRAVEL_SPEED}). With
 * {@code autopilot} its engines fly it to the navigation computer's target ({@link Autopilot}). The shipyard gantry strengthened
 * {@code plated} blocks of its hull with titanium against pressure ({@link UranusHazards}).
 */
public record Ship(int plot, BlockPos anchor, BlockPos min, BlockPos max, Pose pose, Vec3 spin, Vec3 drift, boolean held, boolean assist,
        boolean travel, boolean autopilot, int plated) {
    /** Entities this far above the ship's top still ride along (jumping, standing on a slab on the top block). */
    private static final int RIDE_HEIGHT = 3;

    static final Codec<Pose> POSE_CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.DOUBLE.fieldOf("x").forGetter(Pose::x),
            Codec.DOUBLE.fieldOf("y").forGetter(Pose::y),
            Codec.DOUBLE.fieldOf("z").forGetter(Pose::z),
            // pre-Teil-7 poses had only "yaw" and load unturned
            Codec.DOUBLE.optionalFieldOf("qx", 0.0).forGetter(p -> p.rot().x()),
            Codec.DOUBLE.optionalFieldOf("qy", 0.0).forGetter(p -> p.rot().y()),
            Codec.DOUBLE.optionalFieldOf("qz", 0.0).forGetter(p -> p.rot().z()),
            Codec.DOUBLE.optionalFieldOf("qw", 1.0).forGetter(p -> p.rot().w())
    ).apply(i, (x, y, z, qx, qy, qz, qw) -> new Pose(x, y, z, new Quaterniond(qx, qy, qz, qw).normalize())));

    public static final Codec<Ship> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.INT.fieldOf("plot").forGetter(Ship::plot),
            BlockPos.CODEC.fieldOf("anchor").forGetter(Ship::anchor),
            BlockPos.CODEC.fieldOf("min").forGetter(Ship::min),
            BlockPos.CODEC.fieldOf("max").forGetter(Ship::max),
            POSE_CODEC.fieldOf("pose").forGetter(Ship::pose),
            Vec3.CODEC.optionalFieldOf("turn", Vec3.ZERO).forGetter(Ship::spin),
            Vec3.CODEC.optionalFieldOf("drift", Vec3.ZERO).forGetter(Ship::drift),
            Codec.BOOL.optionalFieldOf("held", false).forGetter(Ship::held),
            Codec.BOOL.optionalFieldOf("assist", true).forGetter(Ship::assist),
            Codec.BOOL.optionalFieldOf("travel", false).forGetter(Ship::travel),
            Codec.BOOL.optionalFieldOf("autopilot", false).forGetter(Ship::autopilot),
            Codec.INT.optionalFieldOf("plated", 0).forGetter(Ship::plated)
    ).apply(i, Ship::new));

    public Ship withPose(Pose pose) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withSpin(Vec3 spin) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withDrift(Vec3 drift) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withHeld(boolean held) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withAssist(boolean assist) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withTravel(boolean travel) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withAutopilot(boolean autopilot) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withPlated(int plated) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withBounds(BlockPos min, BlockPos max) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    public Ship withMotion(Pose pose, Vec3 spin, Vec3 drift) {
        return new Ship(plot, anchor, min, max, pose, spin, drift, held, assist, travel, autopilot, plated);
    }

    /** Farthest distance of a ship block from the anchor along any axis, in blocks (the ship may lie on its side). */
    public int reach() {
        BlockPos hi = max.subtract(anchor), lo = anchor.subtract(min);
        return Math.max(Math.max(Math.max(hi.getX(), lo.getX()), Math.max(hi.getY(), lo.getY())), Math.max(hi.getZ(), lo.getZ()));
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
        double r = Math.sqrt(3) * (reach() + 1) + RIDE_HEIGHT;
        return new AABB(pose.x() - r, pose.y() - r, pose.z() - r, pose.x() + r, pose.y() + r, pose.z() + r);
    }

    /** Moves an entity riding the ship from where it was at pose {@code from} to the same spot at {@code to}. */
    public void carry(Entity e, Pose from, Pose to) {
        if (e instanceof de.spacers.mob.HullSitter sitter && sitter.ride(this, to)) return; // sits on the outside, not in the ship's box
        Vec3 yard = toYard(from, e.position());
        if (!carries(yard)) return;
        Quaterniond turn = turn(from, to);
        float yaw = Pose.yawChange(turn, e.getYRot());
        e.setPos(toWorld(to, yard));
        if (e.isInterpolating() && e.getInterpolation() instanceof RidingInterpolation targets)
            targets.spacers$carry(p -> toWorld(to, toYard(from, p)), turn);
        e.setYRot(e.getYRot() + yaw);
        e.setYHeadRot(e.getYHeadRot() + yaw);
        if (e instanceof LivingEntity living) living.yBodyRot += yaw;
        Vec3 v = e.getDeltaMovement();
        Vector3d tv = turn.transform(new Vector3d(v.x, v.y, v.z));
        e.setDeltaMovement(tv.x, tv.y, tv.z);
        for (Entity p : e.getPassengers()) { // the pilot on its seat
            e.positionRider(p);
            float py = Pose.yawChange(turn, p.getYRot());
            p.setYRot(p.getYRot() + py);
            p.setYHeadRot(p.getYHeadRot() + py);
        }
    }

    /**
     * An entity stuck in the ship's blocks at {@code to} (the ship moved into it, or a jump put it there) is pushed out:
     * first along the ship's move at its spot since {@code from} (the ground stops it), else up onto the blocks (in the
     * yard, so onto the deck of a tilted ship too). No harm done.
     */
    public void pushOut(Entity e, Pose from, Pose to) {
        if (e.noPhysics || !yardBox().inflate(2).contains(toYard(to, e.position()))) return;
        if (stuck(e, to) == null) return;
        Vec3 push = toWorld(to, toYard(from, e.position())).subtract(e.position());
        if (push.lengthSqr() > 1e-8 && push.lengthSqr() < 4) e.move(MoverType.SHULKER_BOX, push);
        for (int i = 0; i <= max.getY() - min.getY() + 1; i++) {
            Double top = stuck(e, to);
            if (top == null) return;
            Vec3 feet = toYard(to, e.position());
            e.setPos(toWorld(to, new Vec3(feet.x, top, feet.z)));
        }
    }

    /** The top of the ship's blocks the entity's box (in the yard, standing on its feet) is in at {@code pose}, or null. */
    private @org.jspecify.annotations.Nullable Double stuck(Entity e, Pose pose) {
        Vec3 feet = toYard(pose, e.position());
        double w = e.getBbWidth() / 2;
        AABB box = new AABB(feet.x - w, feet.y, feet.z - w, feet.x + w, feet.y + e.getBbHeight(), feet.z + w).deflate(1e-3);
        Double top = null;
        for (VoxelShape s : e.level().getBlockCollisions(null, box)) top = top == null ? s.max(net.minecraft.core.Direction.Axis.Y) : Math.max(top, s.max(net.minecraft.core.Direction.Axis.Y));
        return top;
    }

    /** The rotation (world frame) that turns pose {@code from} into pose {@code to}. */
    public static Quaterniond turn(Pose from, Pose to) {
        return new Quaterniond(to.rot()).mul(new Quaterniond(from.rot()).conjugate());
    }

    /**
     * A pose change too big for flight (commands {@code move}, {@code rotate}): the server teleports players along
     * instead of their clients moving them, which the movement check would refuse. Allows a few ticks at the ship's own
     * speed per tick between the poses, since the client can get two or three poses at once.
     */
    public boolean isJump(Pose from, Pose to, long ticks) {
        double dx = to.x() - from.x(), dy = to.y() - from.y(), dz = to.z() - from.z(), reach = 2 + 3 * ticks * drift.length();
        return dx * dx + dy * dy + dz * dz > reach * reach || Pose.angle(from.rot(), to.rot()) > 10 + 3 * ticks * spin.length();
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
