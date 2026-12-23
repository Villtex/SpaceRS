package de.spacers.mob;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class KrakenArmTest {
    @Test
    void theToolReachesItsPoint() {
        for (int i = 0; i < KrakenArm.ARMS; i++) {
            for (double raised : new double[] {0, 0.5, 1}) {
                for (double[] at : new double[][] {{9, 0.2, -6}, {-8, 3, 7}, {4, 12, 4}, {-12, -4, -2}}) {
                    var p = KrakenArm.pose(i, at[0], at[1], at[2], raised, 1.1);
                    assertArrayEquals(at, KrakenArm.point(i, p, KrakenArm.PIECES), 0.02, "arm " + i + " raised " + raised);
                }
            }
        }
    }

    @Test
    void outOfReachItStretchesTowardsThePoint() {
        double a = KrakenArm.azimuth(0);
        double[] tip = KrakenArm.point(0, KrakenArm.pose(0, 40 * Math.sin(a), KrakenArm.ROOT_UP, -40 * Math.cos(a), 1, 0), KrakenArm.PIECES);
        assertEquals(KrakenArm.ROOT_OUT + KrakenArm.REACH, Math.hypot(tip[0], tip[2]), 0.05);
        assertEquals(a, Math.atan2(tip[0], -tip[2]), 0.01);
    }

    @Test
    void anArmStraightAheadNeedsNoTurnAndARaisedOneArchesUp() {
        double a = KrakenArm.azimuth(2);
        var p = KrakenArm.pose(2, 10 * Math.sin(a), 0, -10 * Math.cos(a), 1, 1);
        assertEquals(0, p.yaw(), 1e-9);
        assertTrue(KrakenArm.point(2, p, 3)[1] > 4, "its middle stands high over the floor");
        assertTrue(Math.abs(KrakenArm.point(2, KrakenArm.pose(2, 10 * Math.sin(a), 0, -10 * Math.cos(a), 0, 1.2), 3)[1]) < 3, "at rest it lies low");
    }
}
