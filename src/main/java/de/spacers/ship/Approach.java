package de.spacers.ship;

import org.joml.Vector3d;

/** The {@link Autopilot}'s approach to its stop point (pure maths, JUnit {@code ApproachTest}). */
final class Approach {
    /** Plans with this share of the engines' braking, the rest is reserve (turning, weaker side engines). */
    static final double BRAKE = 0.5;
    /** Ticks a half turn takes at the reaction wheel's top rate. */
    static final double TURN_TICKS = 180 / ShipPhysics.MAX_TURN;
    /** Climbs out of another body's standoff this fast, blocks per tick. */
    static final double CLIMB = 0.2;

    /** Stop this far from the centre of a body with {@link NavMenu#reach} {@code reach}: outside the atmosphere, inside its influence. */
    static double standoff(double reach) {
        return reach + Math.min(100, reach / 2);
    }

    /**
     * Wanted speed towards the stop point, blocks per tick: as fast as braking still stops the ship there.
     *
     * @param distance  to the stop point, blocks
     * @param inner     from the edge of the target's influence (where speed is capped, no travel drive) to the stop
     *                  point; 0 once inside
     * @param speed     the ship's speed now, blocks per tick (it flies on while turning round to brake)
     * @param nearAccel braking without the travel drive, blocks per tick²
     * @param farAccel  braking with the travel drive, blocks per tick²
     */
    static double speed(double distance, double inner, double speed, double nearAccel, double farAccel) {
        double turn = speed * TURN_TICKS;
        // inside the influence the physics caps the speed anyway
        if (inner == 0 || distance <= inner) return Math.min(ShipPhysics.MAX_SPEED, Math.sqrt(2 * BRAKE * nearAccel * Math.max(0, distance - turn)));
        double edge = Math.min(ShipPhysics.MAX_SPEED, Math.sqrt(2 * BRAKE * nearAccel * inner));
        return Math.min(ShipPhysics.TRAVEL_SPEED, Math.sqrt(edge * edge + 2 * BRAKE * farAccel * Math.max(0, distance - inner - turn)));
    }

    /**
     * Turns {@code want} (changed in place) so it leaves a body inside whose standoff the ship is ({@code out}: unit
     * vector from the body's centre to the ship): no way inwards, {@link #CLIMB} outwards, the rest round the body at
     * the same speed.
     */
    static Vector3d round(Vector3d want, Vector3d out) {
        double radial = want.dot(out), speed = want.length();
        if (radial >= CLIMB) return want;
        want.fma(-radial, out);
        if (want.length() > 1e-9) want.normalize(speed);
        return want.fma(CLIMB, out);
    }

    private Approach() {}
}
