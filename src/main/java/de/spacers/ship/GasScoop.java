package de.spacers.ship;

import de.spacers.Content;
import de.spacers.world.GasGiant;
import de.spacers.world.JupiterAir;
import de.spacers.world.Titan;
import de.spacers.world.Uranus;
import de.spacers.world.UranusAir;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.phys.Vec3;

/**
 * Gas scoop (docs/planeten/jupiter.md, Teil 13v): while a ship flies through the air of Jupiter or Saturn each scoop fills its tanks with
 * hydrogen, more the thicker the air (deeper) and the faster the ship; on the way it catches helium-3 (mostly
 * deep down, {@link GasGiant#helium3}) and ammonia (ammonia clouds, Jupiter's hail), which it puts into a container next to it. In a lake
 * on Titan it pumps methane into them, standing still too (docs/planeten/titan.md, Teil 13zr). Uranus' methane clouds and
 * Neptune's clouds give hydrogen only.
 */
final class GasScoop {
    /** Checked every this many ticks. */
    static final int EVERY = 20;
    /** Chance per check and scoop to catch ammonia, in its clouds and in the hail. */
    static final double AMMONIA = 1 / 10.0;

    /** Methane a scoop under the surface of a lake pumps per check, mB: a titanium tank in about two minutes. */
    static final int PUMPED = 500;

    private GasScoop() {}

    static void tick(ServerLevel level, ShipyardData data) {
        if (level.getGameTime() % EVERY != 0) return;
        if (level.dimension() == Titan.DIMENSION) for (Ship ship : data.all()) pump(level, ship, data.body(level, ship));
        GasGiant giant = GasGiant.of(level);
        if (giant == null && level.dimension() != Uranus.DIMENSION) return;
        CelestialBody body = CelestialBody.of(level);
        if (body == null) return;
        RandomSource r = level.getRandom();
        for (Ship ship : data.all()) {
            double y = ship.pose().y(), speed = ship.drift().length();
            if ((giant == null ? UranusAir.layer(y) != UranusAir.Layer.METHANE : !giant.gas(y)) || speed < JupiterAir.SCOOP_SPEED) continue;
            ShipPhysics.Body b = data.body(level, ship);
            if (b.scoops().isEmpty()) continue;
            ShipPhysics.fill(level, b, b.scoops().size() * (int) Math.round(JupiterAir.scooped(body.airDensity() * body.thickness(level, y), speed) * EVERY), Content.HYDROGEN.get());
            if (giant == null) continue; // Uranus: nothing but hydrogen
            boolean ammonia = giant.ammonia(y);
            double helium3 = giant.helium3(ship.pose().x(), ship.pose().z(), y);
            for (BlockPos p : b.scoops()) {
                if (r.nextDouble() < helium3) store(level, p, Content.HELIUM3.get());
                if (ammonia && r.nextDouble() < AMMONIA) store(level, p, Content.AMMONIA.get());
            }
        }
    }

    /** Methane into the tanks of {@code ship}, for each scoop that lies in it; returns what went in, mB. */
    static int pump(ServerLevel level, Ship ship, ShipPhysics.Body body) {
        int wet = 0;
        for (BlockPos p : body.scoops())
            if (level.getFluidState(BlockPos.containing(ship.toWorld(ship.pose(), Vec3.atCenterOf(p)))).is(Content.METHANE.get())) wet++;
        return wet == 0 ? 0 : ShipPhysics.fill(level, body, wet * PUMPED, Content.METHANE.get());
    }

    /** Into the first container next to the scoop with room (a chest, barrel, hopper); without one it is lost. */
    static void store(ServerLevel level, BlockPos scoop, Item item) {
        for (Direction d : Direction.values()) {
            Container c = HopperBlockEntity.getContainerAt(level, scoop.relative(d));
            if (c != null && HopperBlockEntity.addItem(null, c, new ItemStack(item), d.getOpposite()).isEmpty()) return;
        }
    }
}
