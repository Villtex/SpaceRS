package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3d;
import org.junit.jupiter.api.Test;

class TritonGeysersTest {
    /** Whoever steps into a great column rides it up to its bend, drifts west with the plume and comes down softly at its end (moved as Triton.carry and vanilla do). */
    @Test
    void theRide() {
        for (TritonGeysers.Vent v : TritonGeysers.GREAT) {
            Vector3d p = new Vector3d(v.x() + 2, TritonGeysers.GROUND - v.deep() + 1, v.z() - 1), m = new Vector3d();
            double high = 0, worst = 0;
            int t = 0;
            for (; t < 4_000 && (t < 200 || p.y > TritonGeysers.GROUND); t++) {
                Vector3d f = TritonGeysers.flow(p.x, p.y, p.z, 1, t);
                if (f != null) m.add(0.1 * (f.x - m.x), 0.2 * (f.y - m.y), 0.1 * (f.z - m.z));
                p.add(m);
                m.set(m.x * 0.91, (m.y - (f == null ? 0.0064 : 0)) * 0.98, m.z * 0.91);
                high = Math.max(high, p.y);
                worst = Math.min(worst, m.y);
            }
            System.out.printf("ride: %d s, up to %.0f, %.0f blocks west, down at %.1f m/s%n", t / 20, high, v.x() - p.x, -20 * worst);
            assertTrue(high > TritonGeysers.TOP - 12 && high < TritonGeysers.TOP + 12, "up to " + high);
            assertTrue(v.x() - p.x > TritonGeysers.SINKS, "west " + (v.x() - p.x));
            assertTrue(worst > -0.4, "down at " + worst);
            assertTrue(t < 1_800, "takes " + t);
        }
    }

    @Test
    void onlyByDayAndTheSmallOnesTakeTurns() {
        TritonGeysers.Vent great = TritonGeysers.GREAT[0], small = TritonGeysers.alive(TritonGeysers.FIELDS[0][0], TritonGeysers.FIELDS[0][1], 40).stream().filter(v -> !v.great()).findFirst().orElseThrow();
        assertEquals(1, great.strength(1, 0), 1e-9);
        assertEquals(0, great.strength(0, 0), 1e-9);
        assertNull(TritonGeysers.flow(great.x(), 150, great.z(), 0, 0));
        int on = 0;
        for (int t = 0; t < TritonGeysers.CYCLE; t += 10) if (small.strength(1, t) > 0.5) on++;
        assertTrue(on * 10 > 0.3 * TritonGeysers.CYCLE && on * 10 < 0.4 * TritonGeysers.CYCLE, "on for " + on * 10);
        assertNull(TritonGeysers.flow(great.x() + 40, 150, great.z(), 1, 0));
    }

    /** Every dead vent holds a handful of jump crystals, down in its throat; a living one holds none (Teil 13zz13). */
    @Test
    void crystalsInDeadVents() {
        java.util.Set<TritonGeysers.Vent> dead = new java.util.HashSet<>();
        for (int x = -9_000; x <= 9_000; x += 320) for (int z = 900; z <= 4_600; z += 320) for (TritonGeysers.Fan f : TritonGeysers.fans(x, z)) if (!f.vent().alive()) dead.add(f.vent());
        int all = 0, least = 999, most = 0;
        for (TritonGeysers.Vent v : dead) {
            int n = 0;
            for (int dx = -20; dx <= 20; dx++) for (int dz = -20; dz <= 20; dz++) {
                int x = (int) v.x() + dx, z = (int) v.z() + dz;
                if (!TritonGeysers.crystal(x, z)) continue;
                n++;
                assertTrue(TritonTerrain.at(x, z, 5).height() < TritonGeysers.GROUND - 1, "down in the vent");
            }
            all += n;
            least = Math.min(least, n);
            most = Math.max(most, n);
        }
        System.out.printf("crystals: %d vents, %d clusters, %d to %d each%n", dead.size(), all, least, most);
        assertTrue(dead.size() > 80, "vents " + dead.size());
        assertTrue(least >= 4 && most <= 40, least + " to " + most);
        for (TritonGeysers.Vent v : TritonGeysers.GREAT) for (int d = -8; d <= 8; d++) assertTrue(!TritonGeysers.crystal((int) v.x() + d, (int) v.z()), "none where gas blows");
    }
}
