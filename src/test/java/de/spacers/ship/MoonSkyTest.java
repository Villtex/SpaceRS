package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

/** A moon's planet in its sky and the planet's shadow (Teil 17j2). */
class MoonSkyTest {
    @Test
    void earthStands55DegreesAboveSouthAtTheMoonSpawn() {
        Vector3d dir = SphereMap.planetInSky(0, 0, 30000, -35);
        assertEquals(Math.sin(Math.toRadians(55)), dir.y, 1e-9);
        assertTrue(dir.z > 0, "south");
        assertEquals(0, dir.x, 1e-9);
        assertEquals(0, SphereMap.planetInSky(7500, 0, 30000, -35).y, 1e-9); // a quarter round: on the horizon
        assertEquals(1, SphereMap.planetInSky(0, 0, 4000, 0).y, 1e-9); // Phobos: Mars overhead
    }

    @Test
    void shadowBehindThePlanetOnly() {
        Vector3d sun = new Vector3d(), mars = new Vector3d(70000, 0, 0);
        assertEquals(1, SphereMap.shadow(sun, mars, new Vector3d(73000, 0, 0), 1400, 80, 0), 1e-9);
        assertEquals(0, SphereMap.shadow(sun, mars, new Vector3d(67000, 0, 0), 1400, 80, 0), 1e-9); // between sun and Mars
        assertEquals(0.5, SphereMap.shadow(sun, mars, new Vector3d(73000, 0, 1400), 1400, 80, 0), 1e-9); // on the edge: half
        assertEquals(0, SphereMap.shadow(sun, new Vector3d(50000, 0, 0), new Vector3d(58000, 0, 0), 2000, 600,
                8000 * Math.sin(Math.toRadians(35))), 1e-9); // the Moon's tilted orbit misses the Earth's shadow
    }
}
