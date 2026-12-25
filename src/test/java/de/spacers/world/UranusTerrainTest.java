package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import de.spacers.world.UranusTerrain.Kind;

class UranusTerrainTest {
    private static final long SALT = 42;

    /** Land at y 40–60, crystals up to 200 at most, every kind of land there, lava only in the rifts and never above them. */
    @Test
    void theLand() {
        int[] regions = new int[4];
        int all = 0, lava = 0, highest = 0;
        for (int x = -30_000; x < 30_000; x += 131) for (int z = -27_000; z < 27_000; z += 137) {
            UranusTerrain.Column c = UranusTerrain.at(x, z, SALT);
            regions[c.region()]++;
            all++;
            highest = Math.max(highest, c.top());
            assertTrue(c.height() >= 15 && c.top() <= UranusTerrain.HIGHEST, "height " + c.height() + ", top " + c.top() + " at " + x + " " + z);
            if (c.region() == UranusTerrain.ICE && c.at(c.height() - 1) == Kind.BLACK_ICE) assertTrue(c.height() >= 40 && c.height() <= 60, "ice at " + c.height());
            if (c.height() < UranusTerrain.LAVA) {
                lava++;
                assertEquals(Kind.LAVA, c.at(UranusTerrain.LAVA - 1));
            }
        }
        System.out.println("ice " + 100 * regions[0] / all + " %, dunes " + 100 * regions[1] / all + " %, ridges " + 100 * regions[2] / all + " %, lava " + 100.0 * lava / all + " %, highest " + highest);
        for (int r = 0; r < 3; r++) assertTrue(regions[r] > all / 6, "region " + r + ": " + regions[r]);
        assertTrue(lava > all / 200 && lava < all / 20, "lava " + lava);
        assertTrue(highest > 150, "highest " + highest);
    }

    /** The plains are as smooth as a mirror: from one block to the next no more than a step, and seldom one. */
    @Test
    void iceIsLevel() {
        int steps = 0, pairs = 0;
        for (int z = -20_000; z < 20_000; z += 401) for (int x = -3_000; x < 3_000; x++) {
            UranusTerrain.Column a = UranusTerrain.at(x, z, SALT), b = UranusTerrain.at(x + 1, z, SALT);
            if (a.at(a.height() - 1) != Kind.BLACK_ICE || b.at(b.height() - 1) != Kind.BLACK_ICE) continue;
            pairs++;
            int step = Math.abs(a.height() - b.height());
            assertTrue(step <= 1, "step of " + step + " at " + x + " " + z);
            steps += step;
        }
        assertTrue(pairs > 50_000 && steps < pairs / 50, steps + " steps in " + pairs);
    }

    /** The scar: a level floor in the middle for the boss, three walls round it, the outer over 60 blocks high, and iron lying about. */
    @Test
    void theScar() {
        for (int x = -170; x <= 170; x += 10) for (int z = -170; z <= 170; z += 10) if (Math.hypot(x, z) < 170) {
            UranusTerrain.Column c = UranusTerrain.at(UranusTerrain.SCAR_X + x, UranusTerrain.SCAR_Z + z, SALT);
            assertEquals(UranusTerrain.SCAR_FLOOR, c.top());
            assertEquals(UranusTerrain.SCAR, c.region());
        }
        int iron = 0, wall = 0;
        for (int x = -1_600; x <= 1_600; x += 5) for (int z = -1_600; z <= 1_600; z += 5) {
            UranusTerrain.Column c = UranusTerrain.at(UranusTerrain.SCAR_X + x, UranusTerrain.SCAR_Z + z, SALT);
            if (c.at(c.top() - 1) == Kind.IRON) iron++;
            wall = Math.max(wall, c.height() - UranusTerrain.SCAR_FLOOR);
        }
        assertTrue(iron > 1_000, "iron " + iron);
        assertTrue(wall > 60, "wall " + wall);
    }

    /** Ridges are hollow, the caves come out on their flanks, and their walls glitter. */
    @Test
    void caves() {
        int caves = 0, mouths = 0, crystals = 0;
        for (int x = -4_000; x < 4_000; x += 3) for (int z = -9_000; z < -7_000; z += 11) {
            UranusTerrain.Column c = UranusTerrain.at(x, z, SALT);
            if (c.caveHigh() <= c.caveLow()) continue;
            caves++;
            if (c.caveHigh() >= c.height()) mouths++;
            if (c.at(c.caveLow() - 1) == Kind.CRYSTAL) crystals++;
        }
        System.out.println("cave columns " + caves + ", open to the sky " + mouths + ", crystal floors " + crystals);
        assertTrue(caves > 1_000 && mouths > caves / 50 && crystals > caves / 4);
    }
}
