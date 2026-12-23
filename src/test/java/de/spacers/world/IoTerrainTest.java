package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EnumMap;

import de.spacers.world.IoTerrain.Ground;
import org.junit.jupiter.api.Test;

class IoTerrainTest {
    static final long SALT = 42;

    @Test
    void sulphurCoversTheMoonAndHeightsStayInTheWorld() {
        EnumMap<Ground, Integer> count = new EnumMap<>(Ground.class);
        int all = 0;
        for (int x = -12_500; x < 12_500; x += 53) {
            for (int z = -6_250; z < 6_250; z += 53) {
                IoTerrain.Column c = IoTerrain.at(x, z, SALT);
                assertTrue(c.height() > 25 && c.height() < 260, "height " + c.height() + " at " + x + " " + z);
                count.merge(c.ground(), 1, Integer::sum);
                all++;
            }
        }
        System.out.println(count + " of " + all);
        assertEquals(Ground.values().length, count.size());
        int soil = count.get(Ground.YELLOW) + count.get(Ground.ORANGE) + count.get(Ground.RED) + count.get(Ground.FROST);
        assertTrue(soil > 0.8 * all, "soil " + soil);
    }

    /** A lava lake must not lie higher than the ground next to it, or it runs out as soon as a block changes. */
    @Test
    void lavaIsHeldIn() {
        int lava = lavaHeldIn(IoTerrain.LOKI_X, IoTerrain.LOKI_Z, 320) + lavaHeldIn(IoTerrain.PELE_X, IoTerrain.PELE_Z, 90);
        assertTrue(lava > 30_000, "lava " + lava);
        int lakes = 0;
        for (int x = -9_000; x <= 9_000; x += 900) {
            for (IoTerrain.Patera p : IoTerrain.paterae(x, 2_000, SALT)) if (p.heat() > 0.3 && lavaHeldIn(p.x(), p.z(), 115) > 0) lakes++;
        }
        assertTrue(lakes > 20, "lakes " + lakes);
    }

    private static int lavaHeldIn(int cx, int cz, int reach) {
        int lava = 0;
        for (int x = cx - reach; x <= cx + reach; x++) {
            for (int z = cz - reach; z <= cz + reach; z++) {
                IoTerrain.Column c = IoTerrain.at(x, z, SALT);
                if (c.ground() != Ground.LAVA) continue;
                lava++;
                for (int[] d : new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
                    int next = IoTerrain.at(x + d[0], z + d[1], SALT).height();
                    assertTrue(next >= c.height(), "lava " + c.height() + " over " + next + " at " + x + " " + z);
                }
            }
        }
        return lava;
    }

    @Test
    void landmarks() {
        int top = 0;
        IoTerrain.Mountain m = IoTerrain.BOOSAULE[0];
        for (int x = (int) m.x() - 250; x < m.x() + 250; x += 3) for (int z = (int) m.z() - 250; z < m.z() + 250; z += 3) top = Math.max(top, IoTerrain.at(x, z, SALT).height());
        assertTrue(top > 190 && top < 235, "Boösaule " + top);
        assertEquals(IoTerrain.PATERA, IoTerrain.at(IoTerrain.LOKI_X, IoTerrain.LOKI_Z, SALT).region());
        assertEquals(Ground.LAVA, IoTerrain.at(IoTerrain.LOKI_X + 165, IoTerrain.LOKI_Z, SALT).ground());
        assertEquals(Ground.LAVA, IoTerrain.at(IoTerrain.PELE_X, IoTerrain.PELE_Z, SALT).ground());
        int red = 0;
        for (int a = 0; a < 360; a++) {
            double r = 0.7 * IoTerrain.PELE_RING, t = Math.toRadians(a);
            if (IoTerrain.at((int) (IoTerrain.PELE_X + r * Math.cos(t)), (int) (IoTerrain.PELE_Z + r * Math.sin(t)), SALT).ground() == Ground.RED) red++;
        }
        assertTrue(red > 270, "red " + red);
    }

    /** Vents erupt for 2.25 of 10 minutes in 60 % of the cycles, in one go, and Pele is one of them. */
    @Test
    void eruptions() {
        int vents = 0, on = 0, all = 0;
        for (IoTerrain.Patera p : IoTerrain.paterae(IoTerrain.PELE_X, IoTerrain.PELE_Z, SALT)) if (p.x() == IoTerrain.PELE_X) assertTrue(p.erupts());
        for (int x = -12_000; x <= 12_000; x += 2_700) {
            for (IoTerrain.Patera p : IoTerrain.paterae(x, -3_000, SALT)) {
                if (!p.erupts()) continue;
                vents++;
                for (long t = 0; t < 100 * IoTerrain.CYCLE; t += 100, all++) {
                    long now = p.erupting(t);
                    if (now < 0) continue;
                    on++;
                    if (now >= 100) assertEquals(now - 100, p.erupting(t - 100));
                }
            }
        }
        assertTrue(vents > 5, "vents " + vents);
        assertEquals(IoTerrain.CHANCE * IoTerrain.END / IoTerrain.CYCLE, on / (double) all, 0.02);
    }
}
