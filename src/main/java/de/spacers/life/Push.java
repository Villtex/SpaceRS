package de.spacers.life;

import org.joml.Vector3d;

/** How someone without weight changes their velocity in a tick (blocks/tick; pure maths, {@code PushTest}). */
final class Push {
    private Push() {}

    /**
     * The change that brings {@code v} towards {@code speed} in the direction {@code want} (a unit vector, or 0 for no key), at most
     * {@code force}. {@code steady} also stops the motion no key asks for; else that goes on for ever.
     */
    static Vector3d step(Vector3d v, Vector3d want, double speed, double force, boolean steady) {
        Vector3d lack = steady ? new Vector3d(want).mul(speed).sub(v) : new Vector3d(want).mul(Math.max(0, speed - v.dot(want)));
        double n = lack.length();
        return n <= force ? lack : lack.mul(force / n);
    }

    /** Unit vector of the keys (each -1, 0 or 1) for a player looking along {@code yaw} degrees; 0 without a key. */
    static Vector3d want(float yaw, double forward, double left, double up) {
        double a = Math.toRadians(yaw), sin = Math.sin(a), cos = Math.cos(a);
        Vector3d d = new Vector3d(left * cos - forward * sin, up, forward * cos + left * sin);
        return d.lengthSquared() < 1e-9 ? d.zero() : d.normalize();
    }
}
