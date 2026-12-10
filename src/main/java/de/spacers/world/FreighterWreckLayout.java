package de.spacers.world;

import java.util.Random;

/**
 * Plan of the stranded freighter (docs/planeten/phobos-wrack.md), pure arithmetic without Minecraft classes.
 * The ship is described in its own frame (u along the keel from the bow, v up, w across) as three parts: bow with
 * cockpit, torn middle, detached stern. {@link #block} maps an offset from the impact point to an {@link Art} by
 * undoing mirror, roll (upright / on its side / upside down), pitch (20-30 degrees, stern up) and yaw (8 directions),
 * so every chunk can ask for its own cells and the parts fit. Ground pieces (drag mark, debris, solar wing) are
 * {@link #flat}; they only follow the yaw and sit on the local ground.
 */
public final class FreighterWreckLayout {
    public enum Art {
        NONE, AIR, HULL, EDGE, GLASS, BARS, CHAIN, BARREL, TRAPDOOR, NOZZLE, GLOW, WING, DEBRIS_HULL, DEBRIS_BARS, DEBRIS_BARREL,
        CHEST_CAPTAIN, CHEST_CARGO
    }

    /** Everything lies within this many blocks (horizontally) of the impact point; the structure piece box uses it. */
    public static final int REACH = 40;
    /** The keel passes this far under the ground at the impact point. */
    static final int AXIS = -2;
    /** Height of the stern's axis above the ground. */
    static final int STERN_AXIS = 2;
    static final int BOW = 8, MID_END = 17, STERN_LEN = 9;

    public final long seed;
    /** 0 upright, 1 on its side, 2 upside down. */
    public final int lage;
    public final boolean mirror;
    /** Yaw in eighths of a turn, 0..7. */
    public final int yaw;
    /** Pitch in degrees (20..30). */
    public final int pitch;
    final int gap, lat, trailLen, sternPitch;
    final double trailAngle;
    final double cosT, sinT, cosY, sinY, cosR, sinR, cosS, sinS, sternX;
    /** Chest positions as offsets from the impact point {dx, dy, dz}. */
    public final int[] captain, cargo;

    public FreighterWreckLayout(long seed) {
        this.seed = seed;
        Random r = new Random(seed * 0x9E3779B97F4A7C15L + 17);
        this.lage = r.nextInt(3);
        this.mirror = r.nextBoolean();
        this.yaw = r.nextInt(8);
        this.pitch = 20 + r.nextInt(11);
        this.gap = 8 + r.nextInt(5); // 8 to 12
        this.sternPitch = 10 + r.nextInt(9); // the stern lies flatter than the rest: it rests on the ground
        this.lat = (r.nextBoolean() ? 1 : -1) * (2 + r.nextInt(2));
        this.trailLen = 20 + r.nextInt(11);
        this.trailAngle = Math.toRadians(25 + r.nextInt(16));
        double t = Math.toRadians(this.pitch), y = Math.toRadians(this.yaw * 45), ro = Math.toRadians(this.lage * 90);
        this.cosT = Math.cos(t);
        this.sinT = Math.sin(t);
        this.cosY = Math.cos(y);
        this.sinY = Math.sin(y);
        this.cosS = Math.cos(Math.toRadians(this.sternPitch));
        this.sinS = Math.sin(Math.toRadians(this.sternPitch));
        this.sternX = (MID_END + this.gap) * this.cosT; // horizontal distance of the break from the impact
        this.cosR = Math.cos(ro);
        this.sinR = Math.sin(ro);
        this.captain = world(3, floor(3), 0);
        this.cargo = world(14, floor(14), 0);
    }

    // ---- frames -------------------------------------------------------------------------------------------------

    /** Ship frame to offset: mirror, roll, pitch, yaw, then the keel depth. */
    private int[] world(int u, int v, int w) {
        double wm = this.mirror ? -w : w;
        double v1 = v * this.cosR - wm * this.sinR, w1 = v * this.sinR + wm * this.cosR;
        double x = u * this.cosT - v1 * this.sinT, y = u * this.sinT + v1 * this.cosT;
        double xx = x * this.cosY - w1 * this.sinY, zz = x * this.sinY + w1 * this.cosY;
        return new int[] { round(xx), round(y) + AXIS, round(zz) };
    }

    private static int round(double d) {
        return (int) Math.floor(d + 0.5);
    }

    /** What the ship has at this offset from the impact point (dy relative to the ground there). */
    public Art block(int dx, int dy, int dz) {
        if (dx == this.captain[0] && dy == this.captain[1] && dz == this.captain[2]) return Art.CHEST_CAPTAIN;
        if (dx == this.cargo[0] && dy == this.cargo[1] && dz == this.cargo[2]) return Art.CHEST_CARGO;
        double x = dx * this.cosY + dz * this.sinY, z = -dx * this.sinY + dz * this.cosY;
        // bow and middle: the tilted keel from the impact point
        double y = dy - AXIS;
        double u = x * this.cosT + y * this.sinT, v1 = -x * this.sinT + y * this.cosT;
        Art a = Art.NONE;
        int ui = round(u);
        if (ui >= 0 && ui < MID_END) {
            a = at(ui, v1, z, 0);
        } else {
            // the stern: its own, flatter frame, axis STERN_AXIS above the ground, so it lies on the ground
            double xs = x - this.sternX, ys = dy - STERN_AXIS;
            double us = xs * this.cosS + ys * this.sinS, vs = -xs * this.sinS + ys * this.cosS;
            int si = round(us);
            if (si >= 0 && si < STERN_LEN) a = at(MID_END + this.gap + si, vs, z, this.lat);
        }
        // the two chests exist only at their own cells (rounding could hit the chest cell twice)
        return a == Art.CHEST_CAPTAIN || a == Art.CHEST_CARGO ? Art.AIR : a;
    }

    /** Ship-frame cell for u, the height and the width in the pitched frame (undoes roll and mirror). */
    private Art at(int u, double v1, double z, int shift) {
        double v = v1 * this.cosR + z * this.sinR, w = -v1 * this.sinR + z * this.cosR;
        int vi = round(v), wi = round(this.mirror ? -w : w) - shift;
        if (vi < -9 || vi > 9 || wi < -9 || wi > 9) return Art.NONE;
        return local(u, vi, wi);
    }

    /** Ground pieces in the yaw frame: dy 0 or 1 above the ground of that column. */
    public Art flat(int dx, int dy, int dz) {
        double fx = dx * this.cosY + dz * this.sinY, fz = -dx * this.sinY + dz * this.cosY;
        if (this.mirror) fz = -fz;
        int ix = round(fx), iz = round(fz);
        // solar wing, 3 x 7, flat on the ground beside the stern, on the side away from the drag mark
        if (dy == 0 && ix >= 17 && ix <= 23 && iz >= -12 && iz <= -10 && noise(ix, 0, iz) % 5 != 0) return Art.WING;
        // drag mark: a groove 2 wide that leaves the crater at an angle, with parts lying beside it
        double along = fx * Math.cos(this.trailAngle) + fz * Math.sin(this.trailAngle);
        double side = -fx * Math.sin(this.trailAngle) + fz * Math.cos(this.trailAngle);
        if (along < 5 || along > this.trailLen) return Art.NONE;
        if (dy == 0 && Math.abs(side) <= 1.0) return Art.AIR;
        int piece = (int) (along / 6);
        if (Math.abs(side) >= 2.5 && Math.abs(side) <= 3.5 && noise(piece, 1, 0) % 3 != 0 && Math.abs(along - piece * 6 - 3) <= 1.0) {
            // kind of the part: hull scrap, grating, barrel
            int kind = noise(piece, 2, 0) % 3;
            if (kind == 0 && dy == 0) return Art.DEBRIS_HULL;
            if (kind == 1) return Art.DEBRIS_BARS;
            if (kind == 2 && dy == 0) return Art.DEBRIS_BARREL;
        }
        return Art.NONE;
    }

    // ---- the ship in its own frame ------------------------------------------------------------------------------

    private int noise(int a, int b, int c) {
        long h = (a * 73856093L) ^ (b * 19349663L) ^ (c * 83492791L) ^ this.seed;
        h *= 0x9E3779B97F4A7C15L;
        return (int) ((h >>> 40) & 0xFFFF);
    }

    /** 0 outside, 1 shell, 2 inside. s scales the cross-section; the shell is 1.2 blocks thick. */
    private static int ring(double v, double w, double s) {
        double a = 5.2 * s, b = 4.6 * s;
        if (w * w / (a * a) + v * v / (b * b) > 1) return 0;
        double ai = a - 1.2, bi = b - 1.2;
        return w * w / (ai * ai) + v * v / (bi * bi) <= 1 ? 2 : 1;
    }

    /** The lowest cell inside the hull at w = 0 for this u (the floor the chests stand on). */
    private static int floor(int u) {
        double s = u < BOW ? 0.55 + 0.45 * Math.min(1, u / 6.0) : 1;
        for (int v = -9; v <= 0; v++) if (ring(v, 0, s) == 2) return v;
        return 0;
    }

    private Art local(int u, int v, int w) {
        if (u < BOW) return bow(u, v, w);
        if (u < MID_END) return middle(u, v, w);
        return stern(u - (MID_END + this.gap), v, w);
    }

    private Art bow(int u, int v, int w) {
        double s = 0.55 + 0.45 * Math.min(1, u / 6.0);
        int k = ring(v, w, s);
        if (k == 0) return Art.NONE;
        if (u == 0) return Art.HULL;
        if (k == 2) return u == 3 && v == floor(3) && w == 0 ? Art.CHEST_CAPTAIN : Art.AIR;
        int h = noise(u, v, w);
        // the back of the bow is torn: more holes towards the middle, none on the underside
        if (u >= 5 && v > 0 && (h & 7) < u - 4) return Art.NONE;
        if (v >= 1 && u >= 1 && u <= 5 && Math.abs(w) <= 3) return (h & 3) == 0 ? Art.NONE : Art.GLASS;
        return u == 3 || u == BOW - 1 || (h & 7) == 1 ? Art.EDGE : Art.HULL;
    }

    private Art middle(int u, int v, int w) {
        int k = ring(v, w, 1);
        if (k == 0) return Art.NONE;
        int h = noise(u, v, w);
        boolean rib = u == 9 || u == 12 || u == 16;
        if (k == 2) {
            if (u == 14 && v == floor(14) && w == 0) return Art.CHEST_CARGO;
            // cargo on the floor: the lowest cell of this column inside the hull
            if (ring(v - 1, w, 1) != 2 && (h & 7) == 0) return Art.BARREL;
            if (ring(v - 2, w, 1) != 2 && ring(v - 1, w, 1) == 2 && (h & 31) == 1) return Art.BARREL;
            return Art.AIR;
        }
        if (rib) {
            if ((h & 7) == 0) return Art.NONE;
            return v >= 2 && w > 0 && (h & 3) == 1 ? Art.CHAIN : Art.BARS;
        }
        // half of the hull is missing: the roof and one side, with a ragged edge
        int jag = (h & 3) - 1;
        boolean kept = w > 0 ? v <= -2 + jag : v <= 2 + jag;
        if (u == BOW) kept = true; // the seam to the bow stays closed
        if (!kept) return (h & 15) == 0 ? Art.TRAPDOOR : Art.NONE;
        return u == BOW || (h & 7) == 1 ? Art.EDGE : Art.HULL;
    }

    private Art stern(int us, int v, int w) {
        if (us >= 7) {
            // two engine bells, 3 x 3 rings; the one at w = -2 still glows
            for (int side = -1; side <= 1; side += 2) {
                int bw = w - 2 * side;
                int r2 = bw * bw + v * v;
                if (us == 7 && r2 == 0) return side < 0 ? Art.GLOW : Art.AIR;
                if (r2 >= 1 && r2 <= 2) return Art.NOZZLE;
            }
            return Art.NONE;
        }
        double s = 1 - 0.03 * us;
        // the fin stands on the top of the hull
        if (w == 0 && v >= 4 && v <= Math.min(8, 3 + us) && us >= 1 && us <= 6) {
            int h = noise(us, v, 99);
            return v == Math.min(8, 3 + us) || (h & 7) == 1 ? Art.EDGE : (h & 15) == 2 ? Art.NONE : Art.HULL;
        }
        int k = ring(v, w, s);
        if (k == 0) return Art.NONE;
        if (us == 6) return Art.HULL; // bulkhead behind the tanks
        if (k == 2) return Art.AIR;
        int h = noise(us, v, w);
        // the front end is torn off raggedly
        if (us < 3 && (h & 7) < 3 - us) return Art.NONE;
        return us == 0 || us == 5 || (h & 7) == 1 ? Art.EDGE : Art.HULL;
    }
}
