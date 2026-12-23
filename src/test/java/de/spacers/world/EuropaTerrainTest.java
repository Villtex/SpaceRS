package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The {@link EuropaTerrain} against docs/planeten/europa.md. */
class EuropaTerrainTest {
    private static final long SALT = 42;

    /** Everywhere: rock below, ice above, liquid water between them, never an air gap under the ice. */
    @Test
    void oceanEverywhere() {
        for (int x = -11_200; x < 11_200; x += 97) {
            for (int z = -5_600; z < 5_600; z += 89) {
                EuropaTerrain.Column c = EuropaTerrain.at(x, z, SALT);
                assertTrue(c.floor() > -60 && c.floor() < EuropaTerrain.SPLIT, () -> "floor " + c);
                assertTrue(c.bottom() >= EuropaTerrain.SPLIT && c.bottom() <= EuropaTerrain.SEA && c.top() >= EuropaTerrain.SEA, () -> "ice " + c);
                assertTrue(c.top() < 135, () -> "top " + c);
            }
        }
    }

    /** Plains: ice 24..40 thick (ridges, their roots and blades aside). Chaos: 4..10, with open water and breakable skin. */
    @Test
    void iceThickness() {
        int open = 0, skin = 0, floes = 0, chaos = 0;
        for (int x = 5_150; x < 5_730; x += 3) {
            for (int z = -900; z < -350; z += 3) {
                EuropaTerrain.Column c = EuropaTerrain.at(x, z, SALT);
                if (c.region() != EuropaTerrain.CHAOS) continue;
                chaos++;
                int thick = c.top() - c.bottom();
                if (thick == 0) open++;
                else if (c.ice() == EuropaTerrain.Ice.SKIN) skin++;
                else {
                    floes++;
                    assertTrue(thick >= 4 && thick <= 10, () -> "floe " + c);
                }
            }
        }
        assertTrue(open > 0.02 * chaos && open < 0.2 * chaos, open + " open of " + chaos);
        assertTrue(skin > 0.02 * chaos, skin + " skin of " + chaos);
        assertTrue(floes > 0.6 * chaos, floes + " floes of " + chaos);

        int plains = 0, thickEnough = 0;
        for (int x = -11_000; x < 11_000; x += 131) {
            for (int z = 2_000; z < 5_500; z += 131) {
                if (EuropaTerrain.chaos(x, z, SALT) > -130) continue;
                EuropaTerrain.Column c = EuropaTerrain.at(x, z, SALT);
                plains++;
                if (c.top() - c.bottom() >= 21 && c.top() - c.bottom() <= 46) thickEnough++;
            }
        }
        assertTrue(thickEnough > 0.93 * plains, thickEnough + " of " + plains);
    }

    /** The kraken's lair: a level arena in every world, a ring of tall chimneys with their mouths, no other field next to it, ice overhead. */
    @Test
    void lair() {
        for (long salt : new long[] {SALT, 1, 99, -7}) {
            int mouths = 0;
            for (int dx = -60; dx <= 60; dx++) {
                for (int dz = -60; dz <= 60; dz++) {
                    EuropaTerrain.Column c = EuropaTerrain.at(EuropaTerrain.LAIR_X + dx, EuropaTerrain.LAIR_Z + dz, salt);
                    if (Math.hypot(dx, dz) < EuropaTerrain.ARENA - 1) assertEquals(EuropaTerrain.LAIR_FLOOR, c.floor(), "level at " + dx + " " + dz);
                    if (c.bed() == EuropaTerrain.Bed.VENT) {
                        mouths++;
                        assertTrue(c.floor() >= EuropaTerrain.LAIR_FLOOR + 14, "tall " + c);
                    }
                    assertEquals(EuropaTerrain.CHAOS, c.region());
                }
            }
            assertTrue(mouths >= EuropaTerrain.LAIR_VENTS - 3 && mouths <= EuropaTerrain.LAIR_VENTS, mouths + " mouths");
            assertTrue(EuropaTerrain.onVentField(EuropaTerrain.LAIR_X + 5, EuropaTerrain.LAIR_Z, salt));
        }
    }

    /** A double ridge: two crests 6..15 high, a lower trough between them, stained by salt. */
    @Test
    void doubleRidge() {
        EuropaTerrain.Line l = new EuropaTerrain.Line(0, 0, 1, 0, 2_000, 0, 1_000, false, 24, 12, 1);
        double[] h = new double[25];
        boolean[] salt = new boolean[25];
        for (int z = -12; z <= 12; z++) {
            EuropaTerrain.Ridge r = new EuropaTerrain.Ridge();
            r.add(l, 0, z);
            h[z + 12] = r.height;
            salt[z + 12] = r.salt;
        }
        assertTrue(h[6] > 6 && h[18] > 6, "crests " + h[6] + ", " + h[18]);
        assertTrue(h[12] < 0, "trough " + h[12]);
        assertTrue(salt[12] && !salt[6] && !salt[18], "salt in the trough, bright crests");
    }

    /** Blades only near the equator; vents exist and stand on rock. */
    @Test
    void bladesAndVents() {
        int tall = 0, vents = 0;
        for (int x = -11_000; x < 11_000; x += 13) {
            for (int z = -5_500; z < 5_500; z += 61) {
                if (Math.abs(z) > 1_150) assertEquals(0, EuropaTerrain.blades(x, z, SALT));
            }
            EuropaTerrain.Column c = EuropaTerrain.at(x, 0, SALT);
            if (c.region() == EuropaTerrain.SPIKES && c.top() > 103) tall++;
        }
        assertTrue(tall > 10, "tall blades " + tall);
        for (int x = 0; x < 1_800; x++) for (int z = 0; z < 1_800; z++) if (EuropaTerrain.seaFloor(x, z, SALT)[2] > 0) vents++;
        assertTrue(vents >= 5 && vents < 90, "vents " + vents);
    }
}
