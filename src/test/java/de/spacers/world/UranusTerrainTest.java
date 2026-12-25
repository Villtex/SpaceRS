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

    /** Something to hold on to in every direction: each rock is two blocks high and three wide at least, none stands at the altar. */
    @Test
    void rocksInTheArena() {
        for (double[] rock : UranusTerrain.ROCKS) {
            assertTrue(Math.hypot(rock[0], rock[1]) > 12 && Math.hypot(rock[0], rock[1]) < 48);
            int cover = 0, top = 0;
            for (int x = -7; x <= 7; x++) for (int z = -7; z <= 7; z++) {
                int over = UranusTerrain.at(UranusTerrain.SCAR_X + (int) Math.floor(rock[0]) + x, UranusTerrain.SCAR_Z + (int) Math.floor(rock[1]) + z, SALT).top() - UranusTerrain.SCAR_FLOOR;
                if (over >= 2) cover++;
                top = Math.max(top, over);
            }
            assertTrue(cover >= 9 && top <= 8, "rock at " + rock[0] + " " + rock[1] + " covers " + cover + ", " + top + " high");
        }
    }

    /** From most places in the arena the ground can be tipped so that one ends up against a rock; far off it just tips away. */
    @Test
    void mostlySomethingToHoldOnTo() {
        int all = 0, held = 0;
        for (int x = -36; x <= 36; x += 4) for (int z = -36; z <= 36; z += 4) for (int k = 0; k < 8; k++) {
            if (Math.hypot(x, z) > 36) continue;
            double away = k * Math.PI / 4, way = UranusTerrain.slide(x, z, away);
            assertTrue(Math.abs(way - away) < 1.2, "about away");
            all++;
            for (double[] rock : UranusTerrain.ROCKS) {
                double along = (rock[0] - x) * Math.cos(way) + (rock[1] - z) * Math.sin(way), beside = Math.abs((rock[1] - z) * Math.cos(way) - (rock[0] - x) * Math.sin(way));
                if (along < 6 || along > 28 || beside > rock[2] * 0.45) continue;
                held++;
                break;
            }
        }
        System.out.println("held " + held + " of " + all);
        assertTrue(held > all / 2, held + " of " + all);
        assertEquals(1.0, UranusTerrain.slide(500, 500, 1.0));
    }

    /** The scar: a level floor in the middle for the boss, three walls round it, the outer over 60 blocks high, and iron lying about. */
    @Test
    void theScar() {
        for (int x = -170; x <= 170; x += 10) for (int z = -170; z <= 170; z += 10) if (Math.hypot(x, z) < 170) {
            UranusTerrain.Column c = UranusTerrain.at(UranusTerrain.SCAR_X + x, UranusTerrain.SCAR_Z + z, SALT);
            assertEquals(UranusTerrain.SCAR_FLOOR, c.height());
            if (Math.hypot(x, z) > 60) assertEquals(UranusTerrain.SCAR_FLOOR, c.top());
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
