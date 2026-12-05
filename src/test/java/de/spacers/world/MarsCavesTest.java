package de.spacers.world;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MarsCavesTest {
    @Test
    void tubesRunUnderEveryPitChainAndThePitsOpenIntoThem() {
        for (long salt = 1; salt <= 5; salt++) {
            MarsTerrain.Volcano v = MarsTerrain.volcanoSite(3500, 3500, salt);
            int pits = 0, chambers = 0;
            for (int j = 0; j < 3; j++) {
                long cs = MarsTerrain.chainSeed(v.s(), j);
                double a = 2 * Math.PI * MarsTerrain.unit(cs);
                for (double along = 0.3 * v.r() + 2; along < 0.8 * v.r() - 2; along += 3) {
                    double[] t = null;
                    int x = 0, z = 0, width = 0;
                    for (int across = -16; across <= 16; across++) {
                        int cx = (int) Math.round(v.px() + along * Math.cos(a) - across * Math.sin(a));
                        int cz = (int) Math.round(v.pz() + along * Math.sin(a) + across * Math.cos(a));
                        double[] c = MarsCaves.tube(cx, cz, salt);
                        if (c == null) continue;
                        width++;
                        if (t == null || c[1] - c[0] > t[1] - t[0]) { t = c; x = cx; z = cz; }
                    }
                    assertNotNull(t, "tube gap at " + along + " chain " + j + " salt " + salt);
                    double surface = MarsTerrain.height(x, z, salt);
                    // passable everywhere; only on the rubble right under a pit is it lower, but open to the sky there
                    assertTrue(t[1] - t[0] >= 4 || surface < t[1], "low tube " + (t[1] - t[0]) + " at " + x + " " + z);
                    if (width >= 15) chambers++;
                    long ps = MarsTerrain.pitSeed(cs, along);
                    double centre = (Math.floor(along / 60) + 0.5) * 60;
                    if (MarsTerrain.unit(ps) <= 0.7 && Math.abs(along - centre) < 2) {
                        pits++;
                        // the pit floor lies inside the tube or below its ceiling: open
                        double pitCx = v.px() + centre * Math.cos(a), pitCz = v.pz() + centre * Math.sin(a);
                        double ground = MarsTerrain.height((int) Math.round(pitCx), (int) Math.round(pitCz), salt);
                        double[] under = MarsCaves.tube((int) Math.round(pitCx), (int) Math.round(pitCz), salt);
                        assertNotNull(under, "no tube under pit");
                        assertTrue(ground < under[1], "pit floor " + ground + " above tube ceiling " + under[1]);
                    } else if (Math.abs(along - centre) > 25) {
                        assertTrue(surface - t[1] >= 18, "thin roof " + (surface - t[1]) + " at " + x + " " + z);
                    }
                }
            }
            assertTrue(pits > 20, "pits " + pits);
            assertTrue(chambers > 10, "chambers " + chambers);
        }
    }

    @Test
    void iceCavesOnlyInTheNorthCapInsideTheIce() {
        int caves = 0;
        for (int x = 0; x < 2000; x += 3) {
            assertTrue(MarsCaves.iceCave(x, -10_000, 42) == null);
            double[] c = MarsCaves.iceCave(x, -16_500, 42);
            if (c == null) continue;
            caves++;
            assertTrue(c[0] > 70 && c[1] < 95, "ice cave at y " + c[0] + ".." + c[1]);
        }
        assertTrue(caves > 15, "ice cave columns " + caves);
    }
}
