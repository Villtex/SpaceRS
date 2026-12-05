package de.spacers.ship;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

/**
 * Jump drive (Teil 14c): in system space the ship jumps at once to the stop point by the navigation computer's target
 * (where the autopilot would stop). Costs power from the ship's jump drives and jump crystals from the pilot, both
 * growing with the distance ({@link JumpCost}).
 */
final class Jump {
    /** Closer than this to the stop point, blocks, there is nothing to jump. */
    static final double NEAR = 50;

    private Jump() {}

    /**
     * Jumps if it can: pays and moves the ship with everyone on it. {@code pilot} pays the crystals (not in creative);
     * without one (a command) only power is paid. Returns what to tell the pilot.
     */
    static Component jump(ServerLevel level, Ship ship, @Nullable ServerPlayer pilot) {
        if (level.dimension() != CelestialBody.SYSTEM) return Component.translatable("message.spacers.jump.space");
        ShipPhysics.Body body = ShipyardData.get(level).body(level, ship);
        if (body.drives().isEmpty()) return Component.translatable("message.spacers.jump.drive");
        CelestialBody target = Autopilot.target(level, body);
        if (target == null) return Component.translatable("message.spacers.jump.target");
        Vector3d at = new Vector3d(ship.pose().x(), ship.pose().y(), ship.pose().z());
        Vector3d point = Autopilot.point(level, at, target);
        double d = at.distance(point);
        if (d < NEAR) return Component.translatable("message.spacers.jump.there"); // a second press would cost a crystal for nothing
        int fe = JumpCost.energy(d), n = JumpCost.crystals(d), have = ShipPhysics.jumpEnergy(level, body);
        if (have < fe) return Component.translatable("message.spacers.jump.energy", fe, have);
        boolean pays = pilot != null && !pilot.hasInfiniteMaterials();
        if (pays && pilot.getInventory().countItem(Content.JUMP_CRYSTAL.get()) < n)
            return Component.translatable("message.spacers.jump.crystals", n);

        for (BlockPos p : body.drives()) {
            if (fe == 0 || !(level.getBlockEntity(p) instanceof JumpDriveBlockEntity drive)) continue;
            int take = Math.min(fe, (int) drive.energy.getAmountAsLong());
            drive.energy.set((int) drive.energy.getAmountAsLong() - take);
            fe -= take;
        }
        if (pays) pilot.getInventory().clearOrCountMatchingItems(s -> s.is(Content.JUMP_CRYSTAL.get()), false, n, pilot.inventoryMenu.getCraftSlots());
        level.playSound(null, at.x, at.y, at.z, SoundEvents.ENDERMAN_TELEPORT, SoundSource.BLOCKS, 2, 0.5f);
        // arrives standing still by the target (inside its influence, so it is carried along), flight assist holds it there
        Ship still = ship.withMotion(ship.pose(), Vec3.ZERO, Vec3.ZERO).withAutopilot(false).withAssist(true);
        Space.move(level, still, level, new Pose(point.x, point.y, point.z, ship.pose().rot()));
        level.playSound(null, point.x, point.y, point.z, SoundEvents.ENDERMAN_TELEPORT, SoundSource.BLOCKS, 2, 0.5f);
        return Component.translatable("message.spacers.jump.done", Math.round(d));
    }
}
