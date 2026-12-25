package de.spacers.ship;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.joml.Vector3d;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Re-entry (docs/ENTWURF.md 5, rule 3): a ship coming down from system space into a body with air glows for
 * {@link #TICKS}. Each tick the frontmost block of every column along its flight burns away with a chance that grows
 * with the air's density, less the share a heat shield multiblock on the ship ({@link HeatShieldBlockEntity}) holds off;
 * a burnt block bares the one behind it. The ticks left are saved, so a restart carries on.
 */
public final class Reentry {
    /** How long re-entry lasts after arrival (5 s). */
    public static final int TICKS = 100;
    /** Chance per tick and exposed block in Earth's air at damage 1: about 63 % of the front loses a block, 26 % two. */
    static final double BURN = 0.01;

    // docs/ENTWURF.md 5: how much re-entry burns is configurable
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    private static final ModConfigSpec.DoubleValue DAMAGE = BUILDER
            .comment("How much re-entry without a heat shield burns off a ship: 0 = nothing, 1 = default, 10 = ten times as much")
            .defineInRange("reentryDamage", 1.0, 0.0, 10.0);
    public static final ModConfigSpec SPEC = BUILDER.build();

    private Reentry() {}

    /** Re-entry of the ships of {@code level} this tick; {@code data.reentry} holds the ticks each has left. */
    static void tick(ServerLevel level, ShipyardData data) {
        if (data.reentry.isEmpty()) return;
        CelestialBody body = CelestialBody.of(level);
        double density = body == null ? 0 : body.airDensity();
        double chance = BURN * density * (SPEC.isLoaded() ? DAMAGE.get() : 1);
        data.setDirty();
        data.reentry.entrySet().removeIf(e -> {
            Ship ship = data.get(e.getKey());
            if (ship == null || chance <= 0) return true;
            heat(level, ship, chance, density);
            e.setValue(e.getValue() - 1);
            return e.getValue() <= 0;
        });
    }

    /** Shield the ship with its heat shields; what they leave glows at and maybe burns the front block of each column. */
    private static void heat(ServerLevel level, Ship ship, double chance, double density) {
        Direction d = front(ship);
        Map<Long, BlockPos> front = frontBlocks(level, ship, d);
        double held = HeatShieldBlockEntity.shield(level, ship, front.size(), density);
        if (held > 0) {
            PacketDistributor.sendToPlayersInDimension(level, new HeatShieldPayload(ship.plot()));
            if (level.getGameTime() % 20 == 0) {
                Vec3 at = ship.toWorld(ship.pose(), Vec3.atCenterOf(ship.anchor()));
                level.playSound(null, at.x, at.y, at.z, SoundEvents.BEACON_AMBIENT, SoundSource.BLOCKS, 2f, 0.6f);
            }
            if (held >= 1) return;
            chance *= 1 - held;
        }
        Vec3 out = new Vec3(d.getStepX(), d.getStepY(), d.getStepZ()).scale(0.6);
        for (BlockPos p : front.values()) {
            Vec3 at = ship.toWorld(ship.pose(), Vec3.atCenterOf(p).add(out));
            if (level.getRandom().nextInt(3) == 0) level.sendParticles(ParticleTypes.FLAME, at.x, at.y, at.z, 1, 0.3, 0.3, 0.3, 0.02);
            if (level.getRandom().nextDouble() >= chance) continue;
            level.setBlock(p, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            level.sendParticles(ParticleTypes.LAVA, at.x, at.y, at.z, 3, 0.3, 0.3, 0.3, 0);
            level.playSound(null, at.x, at.y, at.z, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.6f, 0.8f);
        }
    }

    /** The shipyard side (= ship-local direction) the ship flies towards; falling straight down when it barely moves. */
    static Direction front(Ship ship) {
        Vec3 v = ship.drift().lengthSqr() > 0.01 ? ship.drift() : new Vec3(0, -1, 0);
        Vector3d local = ship.pose().rot().transformInverse(new Vector3d(v.x, v.y, v.z));
        return Direction.getApproximateNearest(local.x, local.y, local.z);
    }

    /** The frontmost non-air block towards {@code d} of every column of the ship, keyed by column. */
    static Map<Long, BlockPos> frontBlocks(ServerLevel level, Ship ship, Direction d) {
        Map<Long, BlockPos> front = new HashMap<>();
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) if (!level.getBlockState(p).isAir()) front(front, p.immutable(), d);
        return front;
    }

    /** Puts {@code p} into its column of {@code front} if it lies further towards {@code d} than what is there. */
    private static void front(Map<Long, BlockPos> front, BlockPos p, Direction d) {
        long column = switch (d.getAxis()) {
            case X -> BlockPos.asLong(0, p.getY(), p.getZ());
            case Y -> BlockPos.asLong(p.getX(), 0, p.getZ());
            case Z -> BlockPos.asLong(p.getX(), p.getY(), 0);
        };
        front.merge(column, p, (a, b) -> along(a, d) >= along(b, d) ? a : b);
    }

    /** The ship's outer blocks: the frontmost ones of every side. */
    static Set<BlockPos> hull(ServerLevel level, Ship ship) {
        Map<Direction, Map<Long, BlockPos>> fronts = new EnumMap<>(Direction.class);
        for (Direction d : Direction.values()) fronts.put(d, new HashMap<>());
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) {
            if (level.getBlockState(p).isAir()) continue;
            BlockPos at = p.immutable();
            fronts.forEach((d, front) -> front(front, at, d));
        }
        Set<BlockPos> hull = new HashSet<>();
        for (Map<Long, BlockPos> front : fronts.values()) hull.addAll(front.values());
        return hull;
    }

    private static int along(BlockPos p, Direction d) {
        return p.getX() * d.getStepX() + p.getY() * d.getStepY() + p.getZ() * d.getStepZ();
    }
}
