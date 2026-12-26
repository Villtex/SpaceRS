package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NeptuneIceTest {
    @Test
    void theSeaCarriesMoreWithDepth() {
        assertEquals(0, NeptuneAir.lift(NeptuneAir.WATER), 1e-9);
        assertEquals(1, NeptuneAir.lift(NeptuneIce.LEVEL), 1e-9);
        assertTrue(NeptuneAir.lift(100) > 1.9 && NeptuneAir.lift(0) == NeptuneAir.lift(NeptuneAir.FLOOR));
    }

    @Test
    void bergsFloatInFieldsInTheSea() {
        int fields = 0, open = 0;
        for (int x = -6_000; x < 6_000; x += 400)
            for (int z = -6_000; z < 6_000; z += 400) {
                var near = NeptuneIce.bergs(x, z, x + 199, z + 199, 5);
                if (near.size() >= 4) fields++;
                if (near.isEmpty()) open++;
                for (RingTerrain.Body b : near) assertTrue(b == NeptuneIce.HALL || b.y() + b.high() < NeptuneAir.WATER && b.y() - b.high() > NeptuneAir.FLOOR + 20, "in the sea: " + b);
            }
        assertTrue(fields > 150 && open > 150, fields + " fields, " + open + " open of 900");
    }

    @Test
    void aBergHasAFlatRoofHeavyIceAndACaveOneCanSwimInto() {
        for (int seed = 0; seed < 40; seed++) {
            double r = 12 + seed * 0.7;
            NeptuneIce.Berg b = NeptuneIce.Berg.of(1_000, 200, -400, r, seed);
            int hot = 0, heavy = 0, roof = 0, reach = (int) b.wide() + 2;
            for (int x = -reach; x <= reach; x++)
                for (int z = -reach; z <= reach; z++)
                    for (int y = -reach; y <= reach; y++) {
                        byte k = b.at(x + 0.5, y + 0.5, z + 0.5);
                        if (k == NeptuneIce.HOT) hot++;
                        if (k == NeptuneIce.HEAVY) heavy++;
                        if (k != NeptuneIce.NONE) assertTrue(Math.abs(x + 0.5) <= b.wide() && Math.abs(y + 0.5) <= b.high() && Math.abs(z + 0.5) <= b.wide(), "inside its box");
                        if (y + 1.5 > b.roof() && y + 0.5 <= b.roof() && k != NeptuneIce.NONE) roof++;
                    }
            assertTrue(roof > 0.6 * r * r, "a place to land on " + r + ": " + roof);
            assertTrue(heavy > 0.003 * hot && heavy < 0.13 * hot, "heavy ice " + r + ": " + heavy + " of " + hot);
            if (b.tunnels().length == 0) continue;
            int ways = 0;
            for (double[] t : b.tunnels()) {
                boolean free = true;
                for (double s = 0; s < 1.7 * r; s += 0.5) free &= b.at(s * t[0], s * t[1], s * t[2]) == NeptuneIce.NONE;
                if (free) ways++;
            }
            assertTrue(ways > 0, "a way into the cave of " + b);
        }
    }
}
