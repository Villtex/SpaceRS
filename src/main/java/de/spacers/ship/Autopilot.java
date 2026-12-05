package de.spacers.ship;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Input;

/**
 * Autopilot in system space (Teil 14b): flies the ship with its own engines to a stop just outside the atmosphere of the
 * navigation computer's target. {@link ShipPhysics} steers its engines to {@link #velocity} like flight assist steers
 * to standing still; the maths of the approach is in {@link Approach}.
 */
final class Autopilot {
    /** Arrived this close to the stop point, blocks, and slower than {@link #STILL}, blocks per tick. */
    static final double ARRIVED = 5, STILL = 0.05;
    /** Climbs out of another body's standoff this fast, blocks per tick. */
    static final double CLIMB = 0.2;

    private Autopilot() {}

    /** The body the ship's navigation computer points at, if it is still in the registry. */
    static @Nullable CelestialBody target(ServerLevel level, ShipPhysics.Body body) {
        return ShipPhysics.target(level, body).map(id -> CelestialBody.all(level).getValue(id)).orElse(null);
    }

    /**
     * The ship with the autopilot off once it cannot fly on, telling the pilot why; on arrival flight assist holds the
     * ship. Unchanged while it flies on.
     */
    static Ship update(ServerLevel level, Ship ship, ShipPhysics.Body body, ShipyardData.@Nullable Control control) {
        String why = stop(level, ship, body, control);
        if (why == null) return ship;
        if (control != null) control.pilot().sendOverlayMessage(Component.translatable("message.spacers.autopilot." + why));
        return why.equals("arrived") ? ship.withAutopilot(false).withAssist(true) : ship.withAutopilot(false);
    }

    private static @Nullable String stop(ServerLevel level, Ship ship, ShipPhysics.Body body, ShipyardData.@Nullable Control control) {
        if (level.dimension() != CelestialBody.SYSTEM) return "space";
        if (control != null) {
            Input in = control.pilot().getLastClientInput();
            if (control.keys() != 0 || in.forward() || in.backward() || in.left() || in.right() || in.jump() || in.sprint()) return "manual";
        }
        CelestialBody target = target(level, body);
        if (target == null || body.facing() == null) return "target"; // the cockpit tells forward from back
        if (ShipPhysics.fuel(level, body) <= 0) return "fuel";
        Vector3d at = new Vector3d(ship.pose().x(), ship.pose().y(), ship.pose().z());
        return at.distance(point(level, at, target)) <= ARRIVED && ship.drift().length() < STILL ? "arrived" : null;
    }

    /** Where the ship at {@code at} stops: the point {@link #standoff} from the target's centre nearest to it. */
    private static Vector3d point(ServerLevel level, Vector3d at, CelestialBody target) {
        Vector3d centre = target.centre(CelestialBody.all(level), level.getGameTime());
        return at.sub(centre, new Vector3d()).normalize(Approach.standoff(NavMenu.reach(target))).add(centre);
    }

    /**
     * Velocity the autopilot wants, world, blocks per tick: straight to the stop point, as fast as braking with
     * {@code nearAccel} (inside the target's influence) and {@code farAccel} (with the travel drive) allows.
     */
    static Vector3d velocity(ServerLevel level, Ship ship, ShipPhysics.Body body, double nearAccel, double farAccel) {
        CelestialBody target = target(level, body);
        if (target == null) return new Vector3d();
        Vector3d at = new Vector3d(ship.pose().x(), ship.pose().y(), ship.pose().z());
        Vector3d way = point(level, at, target).sub(at);
        double reach = NavMenu.reach(target), influence = Space.INFLUENCE * reach;
        double inner = target.centre(CelestialBody.all(level), level.getGameTime()).distance(at) > influence ? influence - Approach.standoff(reach) : 0;
        double d = way.length();
        Vector3d want = d < 1e-6 ? way : way.normalize(Approach.speed(d, inner, ship.drift().length(), nearAccel, farAccel));
        // keep out of other bodies' atmospheres (the one it leaves, any on the way): within their standoff, climb out
        // instead of in, so the ship slides round the body until the way to the target is clear
        var bodies = CelestialBody.all(level);
        for (CelestialBody other : bodies) {
            if (other == target) continue;
            Vector3d out = at.sub(other.centre(bodies, level.getGameTime()), new Vector3d());
            if (out.length() >= Approach.standoff(NavMenu.reach(other))) continue;
            out.normalize();
            double radial = want.dot(out), speed = want.length();
            if (radial >= CLIMB) continue;
            want.fma(-radial, out); // round the body at full speed
            if (want.length() > 1e-9) want.normalize(speed);
            want.fma(CLIMB, out);
        }
        // no faster than the physics lets the ship fly here, or the engines burn at full thrust for nothing
        double max = ShipPhysics.travelling(level, ship) ? ShipPhysics.TRAVEL_SPEED : ShipPhysics.MAX_SPEED;
        return want.length() > max ? want.normalize(max) : want;
    }
}
