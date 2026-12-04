package de.spacers.ship;

import org.joml.Vector3d;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.Vec3;

/**
 * A ship: its blocks live in shipyard plot {@code plot}, inside {@code min..max} (shipyard coordinates).
 * {@code anchor} is the shipyard block whose centre sits at the pose position; {@code spin} is yaw degrees per tick.
 */
public record Ship(int plot, BlockPos anchor, BlockPos min, BlockPos max, Pose pose, float spin) {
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
            Codec.FLOAT.fieldOf("spin").forGetter(Ship::spin)
    ).apply(i, Ship::new));

    public Ship withPose(Pose pose) {
        return new Ship(plot, anchor, min, max, pose, spin);
    }

    public Ship withSpin(float spin) {
        return new Ship(plot, anchor, min, max, pose, spin);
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
