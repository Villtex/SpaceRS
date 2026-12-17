package de.spacers.ship;

import de.spacers.Content;
import de.spacers.world.Jupiter;
import de.spacers.world.JupiterAir;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.HopperBlockEntity;

/**
 * Gas scoop (docs/planeten/jupiter.md, Teil 13v): while a ship flies through Jupiter's air each scoop fills its tanks with
 * hydrogen, more the thicker the air (deeper) and the faster the ship; on the way it catches helium-3 (mostly in the
 * water clouds) and ammonia (ammonia clouds, hail in the water clouds), which it puts into a container next to it.
 */
final class GasScoop {
    /** Checked every this many ticks. */
    static final int EVERY = 20;
    /**
     * Chances per check and scoop: helium-3 in the water clouds (about one in 15 s), elsewhere, in the eye of the Great Red
     * Spot (three times the water clouds, docs/planeten/jupiter-fleck.md); ammonia in its clouds and the hail.
     */
    static final double HELIUM3_WATER = 1 / 15.0, HELIUM3 = 1 / 150.0, HELIUM3_EYE = 3 * HELIUM3_WATER, AMMONIA = 1 / 10.0;

    private GasScoop() {}

    static void tick(ServerLevel level, ShipyardData data) {
        if (level.dimension() != Jupiter.DIMENSION || level.getGameTime() % EVERY != 0) return;
        CelestialBody body = CelestialBody.of(level);
        if (body == null) return;
        RandomSource r = level.getRandom();
        for (Ship ship : data.all()) {
            double y = ship.pose().y(), speed = ship.drift().length();
            JupiterAir.Layer layer = JupiterAir.layer(y);
            if (layer == JupiterAir.Layer.FLOOR || speed < JupiterAir.SCOOP_SPEED) continue;
            ShipPhysics.Body b = data.body(level, ship);
            if (b.scoops().isEmpty()) continue;
            ShipPhysics.fill(level, b, b.scoops().size() * (int) Math.round(JupiterAir.scooped(body.airDensity() * body.thickness(level, y), speed) * EVERY), Content.HYDROGEN.get());
            boolean ammonia = layer == JupiterAir.Layer.AMMONIA || layer == JupiterAir.Layer.WATER;
            double helium3 = layer != JupiterAir.Layer.HAZE && JupiterAir.spot(ship.pose().x(), ship.pose().z()) < JupiterAir.EYE ? HELIUM3_EYE
                    : layer == JupiterAir.Layer.WATER ? HELIUM3_WATER : HELIUM3;
            for (BlockPos p : b.scoops()) {
                if (r.nextDouble() < helium3) store(level, p, Content.HELIUM3.get());
                if (ammonia && r.nextDouble() < AMMONIA) store(level, p, Content.AMMONIA.get());
            }
        }
    }

    /** Into the first container next to the scoop with room (a chest, barrel, hopper); without one it is lost. */
    private static void store(ServerLevel level, BlockPos scoop, Item item) {
        for (Direction d : Direction.values()) {
            Container c = HopperBlockEntity.getContainerAt(level, scoop.relative(d));
            if (c != null && HopperBlockEntity.addItem(null, c, new ItemStack(item), d.getOpposite()).isEmpty()) return;
        }
    }
}
