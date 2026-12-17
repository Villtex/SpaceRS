package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class SphereMapTest {
    private static final double U = 100_000;

    private static void roundTrip(double x, double z, double ex, double ez) {
        double[] s = SphereMap.toSurface(SphereMap.toSphere(x, z, U), U);
        assertEquals(ex, s[0], 1e-6);
        assertEquals(ez, s[1], 1e-6);
    }

    @Test
    void surfaceAndBack() {
        roundTrip(0, 0, 0, 0);
        roundTrip(1234.5, -6789.25, 1234.5, -6789.25);
        roundTrip(-49_000, 24_000, -49_000, 24_000);
    }

    @Test
    void longitudeWrapsLatitudeIsCut() {
        roundTrip(70_000, 0, -30_000, 0);
        assertEquals(25_000, SphereMap.toSurface(SphereMap.toSphere(100, 40_000, U), U)[1], 1e-6); // cut at the south pole
    }

    @Test
    void northIsUpEastTurnsClockwise() {
        Vector3d north = SphereMap.toSphere(0, -U / 8, U); // 45 degrees north
        assertEquals(Math.sqrt(0.5), north.y, 1e-9);
        Vector3d east = SphereMap.toSphere(U / 4, 0, U); // 90 degrees east: from +x round to +z, as east turns to south
        assertEquals(1, east.z, 1e-9);
        assertEquals(1, SphereMap.toSphere(3, 7, U).length(), 1e-12);
    }

    @Test
    void turnedSphereKeepsItsMap() { // as Space crosses: rotateY(spin) in, rotateY(-spin) out; the sky draws longitude 0 at angle spin
        double spin = 1.1;
        assertEquals(0, SphereMap.toSurface(new Vector3d(Math.cos(spin), 0, Math.sin(spin)).rotateY(spin), U)[0], 1e-6);
        Vector3d out = SphereMap.toSphere(U / 8, 0, U).rotateY(-spin); // 45 degrees east
        assertEquals(Math.atan2(out.z, out.x), spin + Math.PI / 4, 1e-9);
    }
}
