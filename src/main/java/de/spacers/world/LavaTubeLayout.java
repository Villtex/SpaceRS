package de.spacers.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * The plan of one lava tube (docs/planeten/mond-dungeon.md): the winding tube from the skylight to the dome, its side
 * chambers, gaps and crystal niches. Pure math from the seed and the skylight, so every chunk rebuilds the same plan.
 * Everything stays within {@link #REACH} blocks of the skylight: vanilla only references a structure 8 chunks around
 * its start chunk, parts beyond would not be placed.
 */
public final class LavaTubeLayout {
    static final double REACH = 116;
    /** Horizontal and vertical radius of the dome's air (Ø 31, height 21). */
    static final double DOME_R = 15;
    static final double DOME_H = 20;
    /** Distance from the tube's last point to the middle of the dome. */
    static final int DOME_OFFSET = 17;
    /** Straight, axis-aligned last steps before the dome. */
    private static final int STRAIGHT = 20;

    public enum Kind { SUPPLY, ORE, TIDAL, ICE }

    /** A side chamber: the tube point it branches from, the axis direction to the room and its kind. Room centre = point + dir × 10. */
    public record Chamber(int index, int x, int z, int dx, int dz, Kind kind) {
        int cx() { return x + dx * 10; }
        int cz() { return z + dz * 10; }
    }

    public final int holeX;
    public final int holeZ;
    public final long seed;
    public final int len;
    public final double[] px;
    public final double[] pz;
    public final double[] heading;
    /** The dome's middle and the axis direction from the tube into it. */
    public final int domeX;
    public final int domeZ;
    public final int dirX;
    public final int dirZ;
    public final List<Chamber> chambers = new ArrayList<>();
    public final List<Integer> gaps = new ArrayList<>();
    public final List<Integer> niches = new ArrayList<>();
    /** Whether the plan met every rule; false only if all attempts failed (the last attempt is kept). */
    public final boolean valid;

    public LavaTubeLayout(long seed, int holeX, int holeZ, boolean nearPole) {
        this.seed = seed;
        this.holeX = holeX;
        this.holeZ = holeZ;
        double[] x = null, z = null, h = null;
        int n = 0, dX = 0, dZ = 0, cX = 0, cZ = 0;
        boolean ok = false;
        Random r = null;
        for (int attempt = 0; attempt < 24 && !ok; attempt++) {
            r = new Random(seed * 31 + attempt);
            n = attempt < 16 ? 120 + r.nextInt(61) : 120;
            double sign = r.nextBoolean() ? 1 : -1;
            double total = Math.toRadians(200 + r.nextInt(61)) * sign;
            int end = r.nextInt(4);
            dX = new int[] {1, 0, -1, 0}[end];
            dZ = new int[] {0, 1, 0, -1}[end];
            double endHeading = end * Math.PI / 2;
            double start = endHeading - total;
            double wobble = 0.25 * (r.nextDouble() + 0.5);
            int k = 2 + r.nextInt(3);
            x = new double[n];
            z = new double[n];
            h = new double[n];
            double cx = holeX + 0.5, cz = holeZ + 0.5;
            int bend = n - STRAIGHT;
            for (int i = 0; i < n; i++) {
                double t = Math.min(1, i / (double) bend);
                // the sine is 0 at both ends, so the tube still ends exactly on the axis
                double hd = i >= bend ? endHeading : start + total * t + wobble * Math.sin(Math.PI * k * t);
                x[i] = cx;
                z[i] = cz;
                h[i] = hd;
                cx += Math.cos(hd);
                cz += Math.sin(hd);
            }
            cX = (int) Math.floor(x[n - 1]) + dX * DOME_OFFSET;
            cZ = (int) Math.floor(z[n - 1]) + dZ * DOME_OFFSET;
            ok = fits(x, z, n, cX, cZ);
            this.chambers.clear();
            this.gaps.clear();
            this.niches.clear();
            if (ok) {
                ok = planChambers(r, x, z, h, n, cX, cZ, sign, nearPole) && planGaps(r, n);
            }
        }
        this.valid = ok;
        this.len = n;
        this.px = x;
        this.pz = z;
        this.heading = h;
        this.dirX = dX;
        this.dirZ = dZ;
        this.domeX = cX;
        this.domeZ = cZ;
        for (int i = 10; i < n - STRAIGHT - 5; i += 11) {
            if (!near(i, 6)) this.niches.add(i);
        }
    }

    private boolean fits(double[] x, double[] z, int n, int cX, int cZ) {
        if (dist(cX + 0.5, cZ + 0.5, holeX + 0.5, holeZ + 0.5) > REACH - DOME_R - 2) return false;
        if (dist(cX + 0.5, cZ + 0.5, holeX + 0.5, holeZ + 0.5) < DOME_R + 14) return false;
        for (int i = 0; i < n; i++) {
            if (dist(x[i], z[i], holeX + 0.5, holeZ + 0.5) > REACH - 6) return false;
            // only the tube's own end may come near the dome
            if (i < n - STRAIGHT - 10 && dist(x[i], z[i], cX + 0.5, cZ + 0.5) < DOME_R + 10) return false;
        }
        return true;
    }

    private boolean planChambers(Random r, double[] x, double[] z, double[] h, int n, int cX, int cZ, double sign, boolean nearPole) {
        List<Kind> kinds = new ArrayList<>(List.of(Kind.SUPPLY, Kind.ORE, Kind.TIDAL));
        if (nearPole) kinds.add(Kind.ICE);
        Collections.shuffle(kinds, r);
        int count = 2 + r.nextInt(3);
        int from = 20, to = n - STRAIGHT - 20;
        int part = (to - from) / count;
        for (int c = 0; c < count; c++) {
            int first = from + c * part + r.nextInt(Math.max(1, part / 2));
            for (int i = first; i < from + (c + 1) * part; i++) {
                // outward of the bend, rounded to an axis; only where the axis is close to the true perpendicular
                double ox = sign > 0 ? Math.sin(h[i]) : -Math.sin(h[i]);
                double oz = sign > 0 ? -Math.cos(h[i]) : Math.cos(h[i]);
                int dx = Math.abs(ox) >= Math.abs(oz) ? (int) Math.signum(ox) : 0;
                int dz = dx == 0 ? (int) Math.signum(oz) : 0;
                if (dx * ox + dz * oz < Math.cos(Math.toRadians(25))) continue;
                Chamber ch = new Chamber(i, (int) Math.floor(x[i]), (int) Math.floor(z[i]), dx, dz, kinds.get(c % kinds.size()));
                if (roomFits(ch, x, z, n, cX, cZ)) {
                    this.chambers.add(ch);
                    break;
                }
            }
        }
        return this.chambers.size() >= 2;
    }

    private boolean roomFits(Chamber ch, double[] x, double[] z, int n, int cX, int cZ) {
        double rx = ch.cx() + 0.5, rz = ch.cz() + 0.5;
        if (dist(rx, rz, holeX + 0.5, holeZ + 0.5) > REACH - 8 || dist(rx, rz, holeX + 0.5, holeZ + 0.5) < 16) return false;
        if (dist(rx, rz, cX + 0.5, cZ + 0.5) < DOME_R + 12) return false;
        for (int j = 0; j < n; j++) {
            if (dist(rx, rz, x[j], z[j]) < 9) return false;
        }
        for (Chamber other : this.chambers) {
            if (dist(rx, rz, other.cx() + 0.5, other.cz() + 0.5) < 14) return false;
        }
        return true;
    }

    private boolean planGaps(Random r, int n) {
        int count = 2 + r.nextInt(2);
        for (int tries = 0; tries < 60 && this.gaps.size() < count; tries++) {
            int g = 25 + r.nextInt(Math.max(1, n - STRAIGHT - 45));
            if (!near(g, 12)) this.gaps.add(g);
        }
        return this.gaps.size() >= 2;
    }

    /** Whether path index i is within d of a gap or chamber. */
    boolean near(int i, int d) {
        for (int g : this.gaps) if (Math.abs(g - i) < d) return true;
        for (Chamber c : this.chambers) if (Math.abs(c.index() - i) < d) return true;
        return false;
    }

    static double dist(double ax, double az, double bx, double bz) {
        return Math.hypot(ax - bx, az - bz);
    }
}
