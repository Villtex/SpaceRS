package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Quaterniond;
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
    void copyKeepsBlocksNotForces() {
        RigidBody dry = twoBlocks();
        dry.applyForce(new Vector3d(0, 5, 0), new Vector3d());
        RigidBody wet = new RigidBody(dry);
        wet.addBlock(2, 0, 0, 2); // fuel in the far block: heavier, centre moves towards it, the dry body stays as it was
        assertEquals(4, wet.mass(), EPS);
        assertEquals(1.5, wet.centreOfMass().x(), EPS);
        assertEquals(2, dry.mass(), EPS);
        assertEquals(0, wet.acceleration().y(), EPS);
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
        Vector3d alpha = body.angularAcceleration(new Quaterniond());
        assertTrue(alpha.y > 0); // right hand about +y
        assertEquals(1 / (2 + 2 / 6.0), alpha.y, EPS);
        assertEquals(0.5, body.acceleration().x, EPS);
    }

    @Test
    void gravityAtCentreDoesNotTurn() {
        RigidBody body = twoBlocks();
        body.applyForce(new Vector3d(0, -9.81 * body.mass(), 0), new Vector3d());
        assertEquals(-9.81, body.acceleration().y, EPS);
        assertEquals(0, body.angularAcceleration(new Quaterniond()).length(), EPS);
        body.clearForces();
        assertEquals(0, body.acceleration().y, EPS);
    }

    @Test
    void turnedShipTurnsAboutItsOwnAxes() {
        RigidBody body = twoBlocks(); // long along local x: little inertia about x
        // rolled 90 degrees about z, the long axis points up: a torque about world y meets the small inertia
        body.applyTorque(new Vector3d(0, 1, 0));
        double alpha = body.angularAcceleration(new Quaterniond().rotationZ(Math.PI / 2)).y;
        assertEquals(1 / (2 / 6.0), alpha, 1e-6);
    }
}
