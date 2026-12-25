package de.spacers.mob;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class OrganistArmTest {
    @Test
    void theHandGoesWhereItIsSent() {
        for (int i = 0; i < OrganistArm.ARMS; i++)
            for (double raised : new double[] {0, 0.3, 1})
                for (double[] at : new double[][] {{9, 0.5, -12}, {-14, 3, 7}, {4, 12, 4}, {0, 0.5, 17}})
                    assertArrayEquals(at, OrganistArm.point(i, OrganistArm.pose(i, at[0], at[1], at[2], raised), 1), 1e-6, "arm " + i + " raised " + raised);
    }

    /** What one jumps over: lowered, the forearm lies along the skin, over no part of it higher than a jump. */
    @Test
    void loweredItSweepsTheFloor() {
        for (int i = 0; i < OrganistArm.ARMS; i++) {
            double a = OrganistArm.azimuth(i), r = SWEEP;
            var p = OrganistArm.pose(i, r * Math.sin(a), 0.5, -r * Math.cos(a), 0);
            for (double t = 0; t <= 1; t += 0.1) {
                double[] at = OrganistArm.point(i, p, t);
                assertTrue(at[1] > 0.1 && at[1] < 0.7, "height " + at[1]);
                assertEquals(a, Math.atan2(at[0], -at[2]) + (a > Math.PI ? 2 * Math.PI : 0), a == Math.PI ? 7 : 1e-6);
            }
            assertTrue(Math.hypot(OrganistArm.point(i, p, 0)[0], OrganistArm.point(i, p, 0)[2]) < 6, "from close to the body");
            assertTrue(OrganistArm.point(i, OrganistArm.pose(i, r * Math.sin(a), 0.5, -r * Math.cos(a), 1), 0)[1] > 7, "raised, the elbow stands high");
        }
    }

    /** As mob/Organist.SWEEP. */
    private static final double SWEEP = 17.5;
}
