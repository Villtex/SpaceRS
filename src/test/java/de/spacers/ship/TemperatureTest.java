package de.spacers.ship;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;

import org.junit.jupiter.api.Test;

class TemperatureTest {
    @Test
    void spaceIsMildAtEarthAndHotAtMercury() {
        assertEquals(5, CelestialBody.Temperature.space(50_000), 1); // Earth's distance
        assertEquals(59, CelestialBody.Temperature.space(35_000), 1); // Venus: a suit holds it (up to 150)
        assertEquals(166, CelestialBody.Temperature.space(20_000), 1); // Mercury: too hot for the suit
        assertEquals(529, CelestialBody.Temperature.space(6_000), 1); // sun's surface
    }

    @Test
    void moonSwingsBetweenDayAndNight() {
        CelestialBody.Temperature moon = new CelestialBody.Temperature(120, -170);
        assertEquals(120, moon.at(1), 1e-9);
        assertEquals(-170, moon.at(0), 1e-9);
        assertEquals(-25, moon.at(0.5), 1e-9);
    }

    @Test
    void cavesNearMildWithDepth() {
        CelestialBody.Temperature venus = new CelestialBody.Temperature(460, 460);
        assertEquals(460, venus.underground(0), 1e-9); // shade at the surface: the mean
        assertEquals(240, venus.underground(16), 1e-9);
        assertEquals(20, venus.underground(32), 1e-9);
        assertEquals(20, venus.underground(200), 1e-9);
        assertEquals(-25, new CelestialBody.Temperature(120, -170).underground(-3), 1e-9); // under an overhang
    }

    @Test
    void marsCapsHaveTheirOwnValue() {
        CelestialBody.Temperature mars = new CelestialBody.Temperature(-10, -80, Optional.of(-120.0), 15_000);
        assertEquals(-10, mars.surface(1, 14_000), 1e-9);
        assertEquals(-120, mars.surface(1, -16_000), 1e-9);
        assertEquals(-120, mars.surface(0, 16_000), 1e-9);
        assertEquals(-170, new CelestialBody.Temperature(120, -170).surface(0, 9_000), 1e-9); // no polar value
    }
}
