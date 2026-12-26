package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class NeptuneAirTest {
    private static final double GROWN = 0.5 * NeptuneAir.LIFE;

    @Test
    void warmerWithDepthWithoutJumps() {
        assertEquals(-218, NeptuneAir.temperature(950));
        assertEquals(-201, NeptuneAir.temperature(700), 1e-9);
        assertEquals(0, NeptuneAir.temperature(350), 1e-9);
        assertEquals(20, NeptuneAir.temperature(200), 1e-9);
        assertEquals(150, NeptuneAir.temperature(0), 1e-9);
        for (double y = 1000; y > -64; y--) {
            double step = NeptuneAir.temperature(y - 1) - NeptuneAir.temperature(y);
            assertTrue(step >= 0 && step < 1.2, "at y " + y);
        }
    }

    @Test
    void theSpotWandersToTheEquatorAndComesBackElsewhere() {
        NeptuneAir.Spot young = NeptuneAir.spot(0.05 * NeptuneAir.LIFE), old = NeptuneAir.spot(0.9 * NeptuneAir.LIFE), next = NeptuneAir.spot(1.05 * NeptuneAir.LIFE);
        assertTrue(young.z() > 10_000 && old.z() < 3_000 && old.z() > 0, "from 40° south to the equator: " + young + old);
        assertTrue(next.z() < -10_000, "the next one in the north: " + next);
        assertEquals(1, young.power(), 1e-9);
        assertEquals(1, NeptuneAir.spot(GROWN).size(), 1e-9);
        assertEquals(0, NeptuneAir.spot(NeptuneAir.LIFE - 1).power(), 1e-6);
        for (double t = 0; t < 4 * NeptuneAir.LIFE; t += NeptuneAir.LIFE / 97) {
            NeptuneAir.Spot s = NeptuneAir.spot(t), later = NeptuneAir.spot(t + 20);
            assertTrue(Math.abs(s.x()) <= NeptuneAir.AROUND / 2 && Math.abs(s.z()) < NeptuneAir.POLE);
            if (s.power() == 1 && later.power() == 1 && Math.abs(s.x() - later.x()) < 1_000) assertEquals(0.5, s.x() - later.x(), 0.01); // half a block a second to the west
        }
    }

    @Test
    void theSpotIsAHoleDownToTheSea() {
        NeptuneAir.Spot s = NeptuneAir.spot(GROWN);
        assertEquals(NeptuneAir.WATER, NeptuneAir.top(s.x(), s.z(), s), 1e-9);
        assertEquals(NeptuneAir.TOP, NeptuneAir.top(s.x() + NeptuneAir.SPOT_A, s.z(), s), 1e-9);
        assertEquals(1, NeptuneAir.light(s.x(), s.z(), 310, s), 0.01);
        assertTrue(NeptuneAir.light(s.x(), s.z(), 150, s) > 0.1, "the shaft reaches into the sea");
        assertEquals(0, NeptuneAir.light(s.x() + 10_000, s.z(), 290, s), 1e-9);
    }

    @Test
    void windToTheWestAtTheEquatorAndHardestRoundTheSpot() {
        NeptuneAir.Spot s = NeptuneAir.spot(GROWN);
        double far = s.x() + NeptuneAir.AROUND / 2;
        assertEquals(-1, NeptuneAir.wind(far, 0, 500, GROWN).x, 1e-9);
        assertTrue(NeptuneAir.wind(far, 20_400, 500, GROWN).x > 0.55, "east past 50°");
        assertEquals(0, NeptuneAir.wind(far, 0, 1000, GROWN).length(), 1e-9);
        assertEquals(0, NeptuneAir.wind(far, 0, 290, GROWN).length(), 1e-9);
        assertEquals(0, NeptuneAir.wind(s.x(), s.z(), 500, GROWN).length(), 1e-9);
        Vector3d east = NeptuneAir.wind(s.x() + 0.8 * NeptuneAir.SPOT_A, s.z(), 500, GROWN);
        assertTrue(east.length() > 1.5 && east.z < -1.4, "counter-clockwise in the south: " + east);
        assertTrue(NeptuneAir.wind(NeptuneAir.spot(GROWN + NeptuneAir.LIFE).x() + 0.8 * NeptuneAir.SPOT_A, NeptuneAir.spot(GROWN + NeptuneAir.LIFE).z(), 500, GROWN + NeptuneAir.LIFE).z > 1.4, "clockwise in the north");
        Vector3d last = NeptuneAir.wind(far, -26_000, 500, GROWN);
        for (double z = -26_000; z < 26_000; z += 5) for (double x : new double[] {far, s.x() + 700}) {
            Vector3d w = NeptuneAir.wind(x, z, 500, GROWN);
            if (x == far) {
                assertTrue(w.distance(last) < 0.02, "at " + z);
                last = w;
            }
        }
    }

    @Test
    void frontsComeByEveryFewMinutesFromTheEast() {
        double x = NeptuneAir.spot(GROWN).x() + NeptuneAir.AROUND / 2, push = 0;
        int hits = 0;
        double before = NeptuneAir.front(x, 100, GROWN);
        for (int t = 1; t <= 72_000; t++) { // an hour
            double now = NeptuneAir.front(x, 100, GROWN + t);
            if (before > 0 && now <= 0 && before < 10) hits++;
            before = now;
            push += NeptuneAir.shock(x, 100, 550, GROWN + t) / 20;
        }
        assertTrue(hits >= 17 && hits <= 24, "fronts in an hour: " + hits);
        assertEquals(10.2, push / hits, 0.5, "m/s each front gives a ship that stands still");
        assertEquals(0, NeptuneAir.fronts(x, 100, 250, NeptuneAir.spot(GROWN)), "none in the sea");
        assertEquals(0, NeptuneAir.fronts(x, 20_000, 550, NeptuneAir.spot(GROWN)), "none in the east wind");
        NeptuneAir.Spot s = NeptuneAir.spot(GROWN);
        assertEquals(0, NeptuneAir.fronts(s.x(), s.z(), 550, s), 1e-9);
        // the same front stands at both ends of the map
        assertEquals(NeptuneAir.front(-52_500, 100, 5), NeptuneAir.front(52_500, 100, 5), 1e-6);
    }
}
