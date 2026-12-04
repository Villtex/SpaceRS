package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class RigidBodyTest {
    private static final double EPS = 1e-9;

    private static RigidBody twoBlocks() {
        RigidBody body = new RigidBody();
        body.addBlock(0, 0, 0, 1);
        body.addBlock(2, 0, 0, 1);
        return body;
    }

    @Test
    void centreOfMassAndInertia() {
        RigidBody body = twoBlocks();
        assertEquals(2, body.mass(), EPS);
        assertEquals(1, body.centreOfMass().x(), EPS);
        assertEquals(0, body.centreOfMass().y(), EPS);
        // two point masses 1 m from the centre plus each cube's own 1/6
        assertEquals(2 + 2 / 6.0, body.inertia().m11(), EPS); // yy
        assertEquals(2 / 6.0, body.inertia().m00(), EPS);     // xx: masses lie on the x axis
        assertEquals(0, body.inertia().m10(), EPS);
    }

    @Test
    void offCentreForceTurnsCounterClockwise() {
        RigidBody body = twoBlocks();
        // push east at the south end: the south end swings east, i.e. counter-clockwise seen from above
        body.applyForce(new Vector3d(1, 0, 0), new Vector3d(0, 0, 1));
        assertTrue(body.yawAcceleration() < 0);
        assertEquals(1 / (2 + 2 / 6.0), -body.yawAcceleration(), EPS);
        assertEquals(0.5, body.acceleration().x, EPS);
    }

    @Test
    void gravityAtCentreDoesNotTurn() {
        RigidBody body = twoBlocks();
        body.applyForce(new Vector3d(0, -9.81 * body.mass(), 0), new Vector3d());
        assertEquals(-9.81, body.acceleration().y, EPS);
        assertEquals(0, body.yawAcceleration(), EPS);
        body.clearForces();
        assertEquals(0, body.acceleration().y, EPS);
    }
}
