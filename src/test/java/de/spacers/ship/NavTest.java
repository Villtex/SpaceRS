package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class NavTest {
    @Test
    void sunThenPlanetsByDistanceEachWithItsMoons() {
        Map<String, Optional<String>> parents = Map.of("mars", Optional.of("sun"), "phobos", Optional.of("mars"),
                "moon", Optional.of("earth"), "sun", Optional.empty(), "deimos", Optional.of("mars"), "earth", Optional.of("sun"),
                "lost", Optional.of("nowhere"));
        Map<String, Double> distance = Map.of("mars", 76_000.0, "phobos", 3000.0, "moon", 6000.0, "sun", 0.0, "deimos", 5000.0,
                "earth", 50_000.0, "lost", 1.0);
        assertEquals(List.of("sun", "earth", "moon", "mars", "phobos", "deimos"), Nav.order(parents, distance::get));
    }

    @Test
    void parentsInACircleDoNotLoop() {
        assertEquals(List.of(), Nav.order(Map.of("a", Optional.of("b"), "b", Optional.of("a")), k -> 0));
    }

    @Test
    void distanceToTheSphere() {
        Vector3d centre = new Vector3d(1000, 0, 0);
        assertEquals(700, Nav.distance(new Vector3d(), centre, 300), 1e-9);
        assertEquals(0, Nav.distance(new Vector3d(900, 0, 0), centre, 300), 1e-9);
    }

    @Test
    void mapSpreadsTheInnerSystemAndClampsAtTheRim() {
        assertArrayEquals(new double[] {1, 0}, Nav.map(200_000, 0, 200_000), 1e-9);
        assertArrayEquals(new double[] {0, -0.5}, Nav.map(0, -50_000, 200_000), 1e-9);
        assertArrayEquals(new double[] {-1, 0}, Nav.map(-900_000, 0, 200_000), 1e-9);
        assertArrayEquals(new double[] {0, 0}, Nav.map(0, 0, 200_000), 1e-9);
    }

    @Test
    void arrivalOnlyWhileClosingIn() {
        assertEquals(50, Nav.eta(1000, 20), 1e-9);
        assertTrue(Double.isNaN(Nav.eta(1000, 0)));
        assertTrue(Double.isNaN(Nav.eta(1000, -5)));
        assertEquals(0, Nav.eta(0, 0), 1e-9);
    }
}
