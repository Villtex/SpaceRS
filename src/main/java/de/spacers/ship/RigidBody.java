package de.spacers.ship;

import org.joml.Matrix3d;
import org.joml.Matrix3dc;
import org.joml.Vector3d;
import org.joml.Vector3dc;

/**
 * Mass properties of a ship built from unit-cube blocks and the forces acting on it, in SI units (1 block = 1 m, kg,
 * N). Positions are ship-local (offset from the anchor block centre); forces and their points act along world axes.
 * Only yaw turns the ship for now ({@code docs/ENTWURF.md} 5, simplification 3).
 */
public final class RigidBody {
    private double mass;
    /** Sum of mass * position. */
    private final Vector3d moment = new Vector3d();
    /** Inertia about the local origin. */
    private final Matrix3d originInertia = new Matrix3d().zero();
    private final Vector3d force = new Vector3d();
    private final Vector3d torque = new Vector3d();

    /** Adds a block of {@code mass} kg centred at local x, y, z. */
    public void addBlock(double x, double y, double z, double mass) {
        this.mass += mass;
        moment.add(x * mass, y * mass, z * mass);
        // point mass m at r: m((r.r)E - r r^T), plus a unit cube's own inertia m/6 on the diagonal
        double d = x * x + y * y + z * z + 1 / 6.0;
        originInertia.m00 += mass * (d - x * x);
        originInertia.m11 += mass * (d - y * y);
        originInertia.m22 += mass * (d - z * z);
        originInertia.m01 -= mass * x * y;
        originInertia.m10 -= mass * x * y;
        originInertia.m02 -= mass * x * z;
        originInertia.m20 -= mass * x * z;
        originInertia.m12 -= mass * y * z;
        originInertia.m21 -= mass * y * z;
    }

    public double mass() {
        return mass;
    }

    public Vector3dc centreOfMass() {
        return moment.div(mass, new Vector3d());
    }

    /** Inertia tensor about the centre of mass (parallel axis theorem), kg m². */
    public Matrix3dc inertia() {
        Vector3dc c = centreOfMass();
        double d = c.lengthSquared();
        Matrix3d shift = new Matrix3d(
                d - c.x() * c.x(), -c.x() * c.y(), -c.x() * c.z(),
                -c.y() * c.x(), d - c.y() * c.y(), -c.y() * c.z(),
                -c.z() * c.x(), -c.z() * c.y(), d - c.z() * c.z()).scale(mass);
        return new Matrix3d(originInertia).sub(shift);
    }

    /** A force (N) acting at {@code at}, the offset of its point from the centre of mass. */
    public void applyForce(Vector3dc f, Vector3dc at) {
        force.add(f);
        torque.add(at.cross(f, new Vector3d()));
    }

    /** Linear acceleration of the forces applied so far, m/s². */
    public Vector3d acceleration() {
        return force.div(mass, new Vector3d());
    }

    /** Yaw acceleration of the forces applied so far, rad/s², positive clockwise from above (like ship yaw). */
    public double yawAcceleration() {
        return -torque.y / inertia().m11();
    }

    /** A pure yaw torque, N m, positive clockwise from above (reaction wheels). */
    public void applyYawTorque(double clockwise) {
        torque.y -= clockwise;
    }

    public void clearForces() {
        force.zero();
        torque.zero();
    }
}
