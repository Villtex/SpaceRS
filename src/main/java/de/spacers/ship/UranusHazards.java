package de.spacers.ship;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

/**
 * Uranus' dangers to ships (docs/planeten/uranus.md): from the water depth down the pressure crushes every hull the shipyard gantry has
 * not strengthened with titanium, the faster the larger the bare share and the deeper it is (Teil 13zy); lightning in the water
 * depth, and lumps of diamond pelting the hull below it (Teil 13zx). The pressure is the same on Neptune (docs/planeten/neptun.md).
 */
final class UranusHazards {
    /** Chance per check ({@link JupiterHazards#EVERY}) and outer block of a hull without titanium, at the top of the pressure and from the diamond rain down. */
    static final double CRUSH_TOP = 0.01, CRUSH = 0.04;
    /** The same for a lump of diamond on a top block softer than stone: twice Jupiter's hail. */
    static final double LUMPS = 2 * JupiterHazards.HAIL;
    /** So many blocks further down the pressure is at its full strength. */
    private static final double FULL = 160;
    /** Pilots are warned so many blocks before the pressure begins. */
    private static final int WARNING = 80;

    private UranusHazards() {}

    /** Share of the hull that is neither strengthened nor {@code held} by rivetlings ({@link Rivets}), 0 to 1. */
    static double bare(Ship ship, int hull, int held) {
        return hull == 0 ? 0 : Math.max(0, 1 - (ship.plated() + held) / (double) hull);
    }

    /** Chance per check that the pressure {@code depth} blocks under its top crushes a block of a hull whose {@code bare} share has no titanium. */
    static double crush(double depth, double bare) {
        return depth <= 0 ? 0 : bare * (CRUSH_TOP + (CRUSH - CRUSH_TOP) * Math.min(1, depth / FULL));
    }

    static void tick(ServerLevel level, ShipyardData data) {
        double pressure = Uranus.pressure(level);
        if (pressure < level.getMinY() || level.getGameTime() % JupiterHazards.EVERY != 0) return;
        RandomSource r = level.getRandom();
        List<Integer> crushed = new ArrayList<>();
        for (Ship ship : data.all()) {
            double y = ship.pose().y();
            if (y >= pressure + WARNING) continue;
            Set<BlockPos> hull = Reentry.hull(level, ship);
            if (hull.isEmpty()) { // nothing left: gone, instead of sinking for ever
                crushed.add(ship.plot());
                continue;
            }
            double bare = bare(ship, hull.size(), Rivets.held(level, ship)), chance = crush(pressure - y, bare);
            if (bare > 0) warn(level, ship, chance > 0 ? "message.spacers.pressure.crushing" : "message.spacers.pressure.near", (int) Math.ceil(100 * bare));
            press(level, ship, hull, chance);
            if (level.dimension() != Uranus.DIMENSION) continue; // Neptune's lightning: JupiterHazards
            UranusAir.Layer layer = UranusAir.layer(y);
            if (layer == UranusAir.Layer.WATER && r.nextDouble() >= JupiterHazards.LIGHTNING || layer != UranusAir.Layer.WATER && layer != UranusAir.Layer.DIAMONDS) continue;
            List<BlockPos> top = new ArrayList<>(Reentry.frontBlocks(level, ship, JupiterHazards.up(ship)).values());
            if (top.isEmpty()) continue;
            BlockPos hit = top.get(r.nextInt(top.size()));
            if (layer == UranusAir.Layer.WATER) {
                JupiterHazards.strike(level, ship, hit);
                continue;
            }
            Vec3 at = ship.toWorld(ship.pose(), Vec3.atCenterOf(hit));
            level.playSound(null, at.x, at.y, at.z, SoundEvents.AMETHYST_BLOCK_HIT, SoundSource.WEATHER, 1.2f, 0.6f + 0.5f * r.nextFloat());
            for (BlockPos p : top)
                if (level.getBlockState(p).getBlock().getExplosionResistance() < JupiterHazards.HARD && r.nextDouble() < LUMPS * bare) JupiterHazards.breakBlock(level, ship, p);
        }
        crushed.forEach(data::remove);
    }

    /** Each outer block gives way with {@code chance}. */
    static void press(ServerLevel level, Ship ship, Set<BlockPos> hull, double chance) {
        for (BlockPos p : hull) if (level.getRandom().nextDouble() < chance) JupiterHazards.breakBlock(level, ship, p);
    }

    private static void warn(ServerLevel level, Ship ship, String key, int bare) {
        for (ServerPlayer p : level.players())
            if (ship.rideArea(ship.pose()).contains(p.position())) p.sendOverlayMessage(Component.translatable(key, bare));
    }
}
