package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RingTerrainTest {
    private static final long SALT = 42;

    /** Share of the columns of a 96 blocks wide square around x/z with any block in them. */
    private static double cover(int x0, int z0) {
        int n = 96, hit = 0;
        boolean[] seen = new boolean[n * n];
        for (RingTerrain.Body b : RingTerrain.bodies(x0, z0, x0 + n - 1, z0 + n - 1, SALT))
            for (int x = 0; x < n; x++)
                for (int z = 0; z < n; z++) {
                    double dx = x0 + x + 0.5 - b.x(), dz = z0 + z + 0.5 - b.z();
                    if (seen[x * n + z] || Math.abs(dx) > b.wide() || Math.abs(dz) > b.wide()) continue;
                    for (double dy = -b.high(); dy <= b.high() && !seen[x * n + z]; dy++) seen[x * n + z] = b.at(dx, dy, dz) != RingTerrain.NONE;
                }
        for (boolean s : seen) if (s) hit++;
        return hit / (double) (n * n);
    }

    private static double mean(int radius) {
        double sum = 0;
        for (int i = 0; i < 12; i++) sum += cover((int) (radius * Math.cos(i * 0.5)), (int) (radius * Math.sin(i * 0.5)));
        return sum / 12;
    }

    @Test
    void zonesFromSparseToDense() {
        double c = mean(30_500), b = mean(38_500), division = mean(44_300), a = mean(47_000);
        assertTrue(b > 0.3, "B ring " + b); // from rock to rock
        assertTrue(c < 0.15 && c > 0.005, "C ring " + c);
        assertTrue(division < 0.03, "Cassini division " + division);
        assertTrue(a > c && a < b, "A ring " + a);
        assertEquals(0, mean(RingTerrain.INNER - 200));
        assertEquals(0, mean(RingTerrain.OUTER + 200));
        assertTrue(RingTerrain.density(RingTerrain.ENCKE + 60) == 0 && RingTerrain.density(RingTerrain.KEELER) == 0);
    }

    @Test
    void thinDiscButForThePeaks() {
        double high = 0, low = 0;
        for (int i = 0; i < 300; i++) {
            double a = i * 0.0209;
            for (RingTerrain.Body b : RingTerrain.bodies((int) (38_000 * Math.cos(a)), (int) (38_000 * Math.sin(a)), (int) (38_000 * Math.cos(a)) + 15, (int) (38_000 * Math.sin(a)) + 15, SALT))
                assertTrue(Math.abs(b.y() - RingTerrain.PLANE) + b.high() < 15);
            int r = RingTerrain.CASSINI - 60;
            for (RingTerrain.Body b : RingTerrain.bodies((int) (r * Math.cos(a)) - 16, (int) (r * Math.sin(a)) - 16, (int) (r * Math.cos(a)) + 16, (int) (r * Math.sin(a)) + 16, SALT)) {
                high = Math.max(high, b.y() + b.high());
                low = Math.min(low, b.y() - b.high());
            }
        }
        assertTrue(high > RingTerrain.PLANE + 110 && high < 319, "highest peak " + high); // the world ends at 319
        assertTrue(low > -64, "lowest " + low);
    }

    @Test
    void moonsAreWhereTheyBelong() {
        assertTrue(RingTerrain.block(RingTerrain.PAN_X, RingTerrain.PLANE, RingTerrain.PAN_Z, SALT) != RingTerrain.NONE);
        assertTrue(RingTerrain.block(RingTerrain.PAN_X + 30, RingTerrain.PLANE, RingTerrain.PAN_Z, SALT) == RingTerrain.ICE); // its ridge
        assertTrue(RingTerrain.block(RingTerrain.DAPHNIS_X, RingTerrain.PLANE, RingTerrain.DAPHNIS_Z, SALT) != RingTerrain.NONE);
        double most = 0;
        for (int x = -600; x <= 600; x += 5) {
            most = Math.max(most, Math.abs(RingTerrain.wave(x, RingTerrain.KEELER - RingTerrain.KEELER_HALF - 5)));
            assertEquals(0, RingTerrain.wave(x, RingTerrain.KEELER - 400));
        }
        assertTrue(most > 12, "Daphnis' waves " + most);
    }

    @Test
    void nightIsAFifthOfTheDay() {
        for (int[] at : new int[][] {{RingTerrain.INNER + 100, 0}, {0, 38_980}, {-30_000, 30_000}, {0, -RingTerrain.OUTER + 100}}) {
            double dark = 0;
            for (int i = 0; i < 3_600; i++) dark += 1 - RingTerrain.sunlight(at[0], at[1], Math.toRadians(i / 10.0));
            dark /= 3_600;
            assertTrue(dark > 0.1 && dark < 0.31, at[0] + "/" + at[1] + " dark " + dark);
        }
        assertEquals(1, RingTerrain.sunlight(38_000, 0, 0)); // the sun over the outside
        assertEquals(0, RingTerrain.sunlight(38_000, 0, Math.PI)); // behind the planet
    }
}
