package de.spacers.ship;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

/**
 * A planet's ring in system space (a flat disc from radius {@code inner} to {@code outer} round the planet) and its dimension,
 * the same disc {@code scale} times as big around x = z = 0 (docs/planeten/saturn.md). The ring turns: {@code spin} radians
 * from +x towards +z, like {@link CelestialBody#spin}. Heights count from the ring's plane. Pure maths, JUnit {@code RingMapTest}.
 */
final class RingMap {
    /** Ships closer than this to the disc in system space fly into it. */
    static final double HALF = 40;
    /** The dimension goes on this far past the ring's edges, blocks. */
    static final double EDGE = 600;
    /** Ships come in at least this far above or below the rocks. */
    static final double CLEAR = 60;

    private RingMap() {}

    /** Whether a ship at {@code d} from the planet's centre flies into the ring. */
    static boolean inside(Vector3d d, double inner, double outer) {
        double r = Math.hypot(d.x, d.z);
        return Math.abs(d.y) < HALF && r > inner && r < outer;
    }

    /** Where that is in the ring's dimension; at most {@code top} from the plane, on the side the ship comes from. */
    static Vector3d toRing(Vector3d d, double spin, double scale, double top) {
        double y = Math.copySign(Math.clamp(Math.abs(d.y) * scale, CLEAR, top), d.y);
        Vector3d p = new Vector3d(d).rotateY(spin).mul(scale);
        return new Vector3d(p.x, y, p.z);
    }

    /**
     * Where a ship at {@code p} in the ring's dimension comes out, from the planet's centre: {@code margin} beyond the disc once
     * it is more than {@code top} above or below the plane, or past the ring's inner or outer edge; {@code null} while it stays.
     */
    static @Nullable Vector3d toSystem(Vector3d p, double spin, double scale, double inner, double outer, double top, double margin) {
        double r = Math.hypot(p.x, p.z);
        boolean over = Math.abs(p.y) > top;
        if (!over && r > inner * scale - EDGE && r < outer * scale + EDGE) return null;
        Vector3d d = new Vector3d(p).div(scale).rotateY(-spin);
        if (over) d.y = Math.copySign(HALF + margin, p.y);
        return d;
    }
}
