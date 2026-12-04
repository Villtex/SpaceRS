package de.spacers.ship;

import java.util.HashMap;
import java.util.Map;

import org.joml.Vector3d;

import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Re-entry (docs/ENTWURF.md 5, rule 3): a ship coming down from system space into a body with air glows for
 * {@link #TICKS}. Each tick the frontmost block of every column along its flight burns away with a chance that grows
 * with the air's density, unless it is a heat shield (block tag {@code spacers:heat_shield}); a burnt block bares the
 * one behind it.
 */
public final class Reentry {
    /** How long re-entry lasts after arrival (5 s). */
    public static final int TICKS = 100;
    /** Chance per tick and exposed block in Earth's air at damage 1: about 63 % of the front loses a block, 26 % two. */
    static final double BURN = 0.01;
    static final TagKey<Block> HEAT_SHIELD = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "heat_shield"));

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
        double chance = BURN * (body == null ? 0 : body.airDensity()) * (SPEC.isLoaded() ? DAMAGE.get() : 1);
        data.reentry.entrySet().removeIf(e -> {
            Ship ship = data.get(e.getKey());
            if (ship == null || chance <= 0) return true;
            heat(level, ship, chance);
            e.setValue(e.getValue() - 1);
            return e.getValue() <= 0;
        });
    }

    /** Glow at, and maybe burn, the front block of each column of the ship. */
    private static void heat(ServerLevel level, Ship ship, double chance) {
        Direction d = front(ship);
        Vec3 out = new Vec3(d.getStepX(), d.getStepY(), d.getStepZ()).scale(0.6);
        for (BlockPos p : frontBlocks(level, ship, d).values()) {
            Vec3 at = ship.toWorld(ship.pose(), Vec3.atCenterOf(p).add(out));
            if (level.getRandom().nextInt(3) == 0) level.sendParticles(ParticleTypes.FLAME, at.x, at.y, at.z, 1, 0.3, 0.3, 0.3, 0.02);
            if (level.getBlockState(p).is(HEAT_SHIELD) || level.getRandom().nextDouble() >= chance) continue;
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
        for (BlockPos p : BlockPos.betweenClosed(ship.min(), ship.max())) {
            BlockState state = level.getBlockState(p);
            if (state.isAir()) continue;
            long column = switch (d.getAxis()) {
                case X -> BlockPos.asLong(0, p.getY(), p.getZ());
                case Y -> BlockPos.asLong(p.getX(), 0, p.getZ());
                case Z -> BlockPos.asLong(p.getX(), p.getY(), 0);
            };
            front.merge(column, p.immutable(), (a, b) -> along(a, d) >= along(b, d) ? a : b);
        }
        return front;
    }

    private static int along(BlockPos p, Direction d) {
        return p.getX() * d.getStepX() + p.getY() * d.getStepY() + p.getZ() * d.getStepZ();
    }
}
