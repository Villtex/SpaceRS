package de.spacers.world;

import java.util.Random;

/**
 * Plan of a melted landing capsule on Venus (docs/planeten/venus-bauwerke.md, Teil 13r), pure arithmetic. A Venera-like
 * probe: copper sphere on a landing ring with mast and dish, sunk into the ground, melted on the side nearest the ground.
 * The capsule has its own frame (u forward, v up, w across, origin = sphere centre); {@link #block} undoes yaw and tilt,
 * so any lie (upright, tilted, on its side) has no holes. {@link #flat} gives the ground pieces around it: the blown-off
 * heat shield, the parachute and the melt pool.
 */
public final class VenusProbeLayout {
    public enum Art {
        NONE, AIR, HULL, BAND, MELT, BASALT, RING, FRAME, MAST, DISH, LIGHT, CHEST, SHIELD, CHUTE, FOLD, LINE, DEBRIS
    }

    /** Everything lies within this many blocks (horizontally) of the anchor; also the structure piece box. */
    public static final int REACH = 26;
    static final double R_OUT = 3.3, R_IN = 2.3, RING_IN = 2.0, RING_OUT = 3.8, RING_TOP = -3.0, RING_BOTTOM = -4.2;
    static final double MAST_TOP = 5.2, DISH_TOP = 6.2, DISH_R = 1.8, MAST_R = 0.7, SHIELD_R = 2.4;

    public final long seed;
    /** 0 upright, 1 tilted, 2 on its side. */
    public final int lie;
    public final int tiltDeg;
    final double yaw, cosY, sinY, cosT, sinT;
    /** Height of the sphere centre above the anchor (ground). */
    public final double base;
    /** Heat shield centre and parachute start, as offsets from the anchor; chute direction. */
    public final int shieldX, shieldZ, chuteLen;
    final double chuteDx, chuteDz, poolX, poolZ;
    /** Chest cell and the one light (in the hull above the hatch) as offsets {dx, dy, dz}. */
    public final int[] chest, light;

    public VenusProbeLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed * 0x9E3779B97F4A7C15L + 29);
        this.lie = r.nextInt(3);
        this.tiltDeg = switch (this.lie) {
            case 0 -> r.nextInt(6);
            case 1 -> 25 + r.nextInt(11);
            default -> 80 + r.nextInt(11);
        };
        this.yaw = r.nextDouble() * 2 * Math.PI;
        this.cosY = Math.cos(this.yaw);
        this.sinY = Math.sin(this.yaw);
        double t = Math.toRadians(this.tiltDeg);
        this.cosT = Math.cos(t);
        this.sinT = Math.sin(t);
        // lowest point (ring edge or sphere) about 1.5 blocks in the ground
        this.base = Math.max(R_OUT, -RING_BOTTOM * this.cosT + RING_OUT * this.sinT) - 1.5;
        double sa = r.nextInt(8) * Math.PI / 4, sd = 10 + r.nextInt(11);
        this.shieldX = (int) Math.round(Math.cos(sa) * sd);
        this.shieldZ = (int) Math.round(Math.sin(sa) * sd);
        double ca = sa + Math.PI * (0.5 + r.nextInt(2)) + (r.nextDouble() - 0.5) * 0.6; // never over the shield
        this.chuteDx = Math.cos(ca);
        this.chuteDz = Math.sin(ca);
        this.chuteLen = 14 + r.nextInt(5);
        double[] pool = this.world(R_OUT + 1, -1.5, 0);
        this.poolX = pool[0];
        this.poolZ = pool[2];
        this.chest = cell(this.world(0, -1.4, 0));
        this.light = cell(this.world(0, 1.5, R_OUT - 0.5));
    }

    private static int[] cell(double[] p) {
        return new int[] { (int) Math.floor(p[0] + 0.5), (int) Math.floor(p[1]), (int) Math.floor(p[2] + 0.5) };
    }

    /** Capsule frame to offset from the anchor (x, y above ground, z). The top leans towards +u. */
    double[] world(double u, double v, double w) {
        double x = u * this.cosT + v * this.sinT, y = -u * this.sinT + v * this.cosT + this.base;
        return new double[] { x * this.cosY - w * this.sinY, y, x * this.sinY + w * this.cosY };
    }

    /** Offset from the anchor to the capsule frame {u, v, w}; inverse of {@link #world}. */
    double[] local(double dx, double dy, double dz) {
        double x = dx * this.cosY + dz * this.sinY, w = -dx * this.sinY + dz * this.cosY, y = dy - this.base;
        return new double[] { x * this.cosT - y * this.sinT, x * this.sinT + y * this.cosT, w };
    }

    /** The capsule cell at a block offset from the anchor; the anchor is the centre of its block's bottom face. */
    public Art block(int dx, int dy, int dz) {
        if (dx == this.chest[0] && dy == this.chest[1] && dz == this.chest[2]) return Art.CHEST;
        if (dx == this.light[0] && dy == this.light[1] && dz == this.light[2]) return Art.LIGHT;
        double[] l = this.local(dx, dy + 0.5, dz);
        double u = l[0], v = l[1], w = l[2], r = Math.sqrt(u * u + v * v + w * w), radial = Math.sqrt(u * u + w * w);
        if (r <= R_IN) return Art.AIR;
        if (r <= R_OUT) {
            if (w > 1.8 && Math.abs(u) < 1.0 && v > -1.3 && v < 0.9) return Art.AIR; // the hatch, open
            if (u > 1.0 && hash(dx, dy, dz, 1) < (u - 1.0) / 2.3) return hash(dx, dy, dz, 2) < 0.35 ? Art.MELT : Art.BASALT;
            return Math.abs(v) < 0.5 ? Art.BAND : Art.HULL;
        }
        if (v >= RING_BOTTOM && v <= RING_TOP && radial >= RING_IN && radial <= RING_OUT) return Art.RING;
        if (v > RING_TOP && v < -R_OUT + 1.2 && radial <= 1.6) return Art.FRAME; // neck between ring and sphere
        if (radial < MAST_R && v > R_OUT - 0.5 && v <= MAST_TOP) return Art.MAST;
        if (v > MAST_TOP && v <= DISH_TOP && radial <= DISH_R) return Art.DISH;
        // drips of melt below the melted side
        if (u > 1.8 && v < 0.5 && r <= R_OUT + 0.9 && hash(dx, dy, dz, 3) < 0.45) return Art.BASALT;
        return Art.NONE;
    }

    /**
     * Ground pieces at a column: dy 0 lies on the ground, dy -1 replaces the top block. Heat shield (half buried dish),
     * parachute (torn canopy with folds, two lines towards the capsule), melt pool, a few loose parts.
     */
    public Art flat(int dx, int dy, int dz) {
        double sx = dx - this.shieldX, sz = dz - this.shieldZ, sr = Math.sqrt(sx * sx + sz * sz);
        if (sr <= SHIELD_R) return dy == -1 || sr > SHIELD_R - 0.9 && sx * this.cosY + sz * this.sinY > 0 ? Art.SHIELD : Art.NONE;
        double px = dx - this.poolX, pz = dz - this.poolZ;
        if (dy == -1 && px * px + pz * pz <= 6.5 && hash(dx, 0, dz, 4) < 0.8) return hash(dx, 0, dz, 5) < 0.4 ? Art.MELT : Art.BASALT;
        // parachute frame: s along, q across
        double s = dx * this.chuteDx + dz * this.chuteDz, q = -dx * this.chuteDz + dz * this.chuteDx;
        if (dy == 0 && s > 4 && s < 7.5 && Math.abs(Math.abs(q) - 1.2 * (s - 4) / 3.5) < 0.5) return Art.LINE;
        double c = s - 7.5;
        if (c >= 0 && c <= this.chuteLen) {
            double half = 3.2 * Math.sin(Math.PI * Math.min(1, (c + 2) / (this.chuteLen + 2)));
            if (Math.abs(q) <= half && hash(dx, 0, dz, 6) > 0.12) {
                boolean fold = hash((int) Math.floor(c / 3), 0, 0, 7) < 0.5 && Math.abs(c % 3 - 1.5) < 0.6;
                if (dy == 0) return fold ? Art.FOLD : Art.CHUTE;
            }
        }
        if (dy == 0) {
            double d = Math.sqrt((double) dx * dx + dz * dz);
            if (d > 5.5 && d < 9 && hash(dx, 0, dz, 8) < 0.025) return Art.DEBRIS;
        }
        return Art.NONE;
    }

    /** Deterministic noise in [0, 1) per cell. */
    double hash(int x, int y, int z, int salt) {
        long h = this.seed ^ salt * 0x632BE59BD9B4E019L;
        h ^= x * 0x9E3779B97F4A7C15L;
        h = Long.rotateLeft(h, 23) ^ y * 0xC2B2AE3D27D4EB4FL;
        h = Long.rotateLeft(h, 31) ^ z * 0x165667B19E3779F9L;
        h *= 0xFF51AFD7ED558CCDL;
        h ^= h >>> 33;
        return (h >>> 11) * 0x1.0p-53;
    }
}
