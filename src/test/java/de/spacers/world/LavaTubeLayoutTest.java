package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

class LavaTubeLayoutTest {
    static final double HX = 100.5, HZ = -299.5;

    @Test
    void networksFitTheirReachAndVary() {
        int valid = 0, through = 0, joined = 0;
        Set<Long> domeSpots = new HashSet<>();
        for (long seed = 0; seed < 300; seed++) {
            LavaTubeLayout p = new LavaTubeLayout(seed * 7919, 100, -300, seed % 3 == 0);
            if (!p.valid) continue;
            valid++;
            double reach = LavaTubeLayout.REACH;
            for (LavaTubeLayout.Tube t : p.tubes) {
                for (int i = 0; i < t.len; i++) assertTrue(LavaTubeLayout.dist(t.x[i], t.z[i], HX, HZ) <= reach - 6, "tube point " + seed);
                if (t.joined) joined++;
            }
            assertTrue(LavaTubeLayout.dist(p.domeX + 0.5, p.domeZ + 0.5, HX, HZ) + LavaTubeLayout.DOME_R + 2 <= reach);
            // the dome sits at the end of its tube, on the tube's axis
            LavaTubeLayout.Tube d = p.tubes.get(p.domeTube);
            assertEquals(p.dirX, Math.cos(d.h[d.len - 1]), 1e-9, "end heading " + seed);
            assertEquals(p.dirZ, Math.sin(d.h[d.len - 1]), 1e-9, "end heading " + seed);
            assertTrue(p.tubes.size() >= 6, "tubes " + seed);
            assertTrue(p.rooms.size() >= 6 && p.rooms.size() <= LavaTubeLayout.MAX_ROOMS, "rooms " + seed);
            assertTrue(p.rooms.stream().filter(m -> m.kind() == LavaTubeLayout.Kind.SPAWNER).count() >= 3);
            assertTrue(p.gaps.size() >= 2);
            for (int[] g : p.gaps) assertTrue(onPath(p, g[0], g[1]), "gap on the way to the dome");
            for (LavaTubeLayout.Room m : p.rooms) {
                assertTrue(m.kind() != LavaTubeLayout.Kind.ICE || seed % 3 == 0);
                assertTrue(m.kind() != LavaTubeLayout.Kind.TIDAL || !m.through());
                assertTrue(LavaTubeLayout.dist(m.x() + 0.5, m.z() + 0.5, HX, HZ) + m.half() * 1.42 + 2 <= reach);
                if (m.through()) through++;
            }
            // where the dome lies, seen from the skylight, in eight directions
            double a = Math.atan2(p.domeZ + 0.5 - HZ, p.domeX + 0.5 - HX);
            domeSpots.add(Math.round(a / (Math.PI / 4)) & 7L);
        }
        assertTrue(valid > 270, "valid plans: " + valid);
        assertTrue(through > valid / 2, "halls a tube runs through: " + through);
        assertTrue(joined > valid / 2, "connector tubes: " + joined);
        assertEquals(8, domeSpots.size(), "dome directions");
    }

    @Test
    void sameSeedSamePlan() {
        LavaTubeLayout a = new LavaTubeLayout(42, 0, 0, false), b = new LavaTubeLayout(42, 0, 0, false);
        assertEquals(a.tubes.size(), b.tubes.size());
        assertEquals(a.domeX, b.domeX);
        assertEquals(a.rooms, b.rooms);
    }

    /** Point i of tube ti lies on the way from the skylight to the dome: before the next tube of that way branches off. */
    private static boolean onPath(LavaTubeLayout p, int ti, int i) {
        int end = Integer.MAX_VALUE;
        for (int t = p.domeTube; t >= 0; t = p.tubes.get(t).parent) {
            if (t == ti) return i < end;
            end = p.tubes.get(t).at;
        }
        return false;
    }
}
