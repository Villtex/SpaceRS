package de.spacers.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * The plan of one lava tube network (docs/planeten/mond-dungeon.md): tubes grow as a tree from the skylight, each a
 * random walk with changing bends; some connector tubes run into other tubes (crossings, loops). The core's dome sits
 * at the end of one far tube (any direction), its path from the skylight carries the gaps. Rooms sit at other tube
 * ends and as halls a tube runs through. Pure math from the seed and the skylight, so every chunk rebuilds the same
 * plan. Everything stays within {@link #REACH} blocks of the skylight: vanilla only references a structure 8 chunks
 * around its start chunk, parts beyond would not be placed.
 */
public final class LavaTubeLayout {
    static final double REACH = 116;
    /** Horizontal and vertical radius of the dome's air (Ø 31, height 21). */
    static final double DOME_R = 15;
    static final double DOME_H = 20;
    /** Distance from the tube's last point to the middle of the dome. */
    static final int DOME_OFFSET = 17;
    /** Tube radii: big tubes 9 wide, small ones 7. */
    static final double BIG = 4.2;
    static final double SMALL = 3.2;
    static final int MAX_ROOMS = 12;

    public enum Kind { SUPPLY, ORE, TIDAL, ICE, SPAWNER }

    /** One tube: points one block apart with their heading; branches from point {@code at} of tube {@code parent} (-1: the skylight). */
    public static final class Tube {
        public final double[] x;
        public final double[] z;
        public final double[] h;
        public final int len;
        public final double r;
        public final int parent;
        public final int at;
        /** A connector that ran into another tube: its end is no dead end. */
        final boolean joined;
        boolean main;

        Tube(List<double[]> pts, double r, int parent, int at, boolean joined) {
            this.len = pts.size();
            this.x = new double[this.len];
            this.z = new double[this.len];
            this.h = new double[this.len];
            for (int i = 0; i < this.len; i++) {
                this.x[i] = pts.get(i)[0];
                this.z[i] = pts.get(i)[1];
                this.h[i] = pts.get(i)[2];
            }
            this.r = r;
            this.parent = parent;
            this.at = at;
            this.joined = joined;
        }

        List<double[]> points(int to) {
            List<double[]> out = new ArrayList<>();
            for (int i = 0; i < to; i++) out.add(new double[] {this.x[i], this.z[i], this.h[i]});
            return out;
        }

        /** Air height above the floor at distance d from the axis: an arch, 6 high in big tubes, 5 in small ones. */
        public int top(double d) {
            double max = this.r >= BIG ? 5 : 4;
            return 1 + (int) Math.round(max * Math.sqrt(Math.max(0, 1 - (d / (this.r + 0.8)) * (d / (this.r + 0.8)))));
        }
    }

    /**
     * A room: centre, half size of its inside, the axis direction of its back wall, kind and spawner mob (0–3). A room a
     * tube runs through ({@code through}) or at the tube's end.
     */
    public record Room(int x, int z, int half, int dx, int dz, Kind kind, int mob, int tube, int index, boolean through) {
        public int height() {
            return this.half >= 5 ? 5 : 4;
        }
    }

    public final int holeX;
    public final int holeZ;
    public final long seed;
    public final List<Tube> tubes = new ArrayList<>();
    public final List<Room> rooms = new ArrayList<>();
    /** Gaps and crystal niches: {tube, index} and {tube, index, side}. */
    public final List<int[]> gaps = new ArrayList<>();
    public final List<int[]> niches = new ArrayList<>();
    /** Basalt ribs: {tube, index}. */
    public final List<int[]> ribs = new ArrayList<>();
    /** The dome's middle, the axis direction from its tube into it, and that tube. */
    public int domeX;
    public int domeZ;
    public int dirX;
    public int dirZ;
    public int domeTube;
    /** Whether the plan met every rule; false only if all attempts failed. */
    public final boolean valid;

    private final double hx;
    private final double hz;
    private final boolean nearPole;

    public LavaTubeLayout(long seed, int holeX, int holeZ, boolean nearPole) {
        this.seed = seed;
        this.holeX = holeX;
        this.holeZ = holeZ;
        this.hx = holeX + 0.5;
        this.hz = holeZ + 0.5;
        this.nearPole = nearPole;
        boolean ok = false;
        for (int attempt = 0; attempt < 60 && !ok; attempt++) {
            this.tubes.clear();
            this.rooms.clear();
            this.gaps.clear();
            this.niches.clear();
            this.ribs.clear();
            ok = plan(new Random(seed * 31 + attempt));
        }
        this.valid = ok;
    }

    private boolean plan(Random r) {
        this.tubes.add(walk(r, this.hx, this.hz, r.nextDouble() * 2 * Math.PI, 80 + r.nextInt(60), BIG, -1, 0, null));
        int branches = 8 + r.nextInt(5);
        for (int b = 0, tries = 0; b < branches && tries < 60; tries++) {
            int pi = r.nextInt(this.tubes.size());
            Tube parent = this.tubes.get(pi);
            if (parent.len < 24) continue;
            int at = 10 + r.nextInt(parent.len - 18);
            if (rootNear(pi, at, 10)) continue;
            double side = r.nextBoolean() ? 1 : -1;
            double h = parent.h[at] + side * (0.9 + r.nextDouble());
            double radius = pi == 0 && r.nextBoolean() ? BIG : SMALL;
            double[] target = null;
            if (r.nextDouble() < 0.3 && this.tubes.size() > 1) {
                // a connector: heads for a point on another tube and ends there (crossing or loop)
                int ti = r.nextInt(this.tubes.size());
                Tube other = this.tubes.get(ti);
                int ot = r.nextInt(other.len);
                double d = dist(other.x[ot], other.z[ot], parent.x[at], parent.z[at]);
                if (ti != pi && d > 25 && d < 80) target = new double[] {other.x[ot], other.z[ot]};
            }
            Tube t = walk(r, parent.x[at], parent.z[at], h, target != null ? 120 : 25 + r.nextInt(50), radius, pi, at, target);
            if (t.len < 12) continue;
            this.tubes.add(t);
            b++;
        }
        if (!placeDome(r)) return false;
        placeRooms(r);
        placeGaps(r);
        placeNiches();
        long spawners = this.rooms.stream().filter(m -> m.kind() == Kind.SPAWNER).count();
        return this.rooms.size() >= 6 && spawners >= 3 && this.gaps.size() >= 2;
    }

    private boolean rootNear(int tube, int at, int d) {
        for (Tube t : this.tubes) if (t.parent == tube && Math.abs(t.at - at) < d) return true;
        return false;
    }

    /** A random walk with bends changing every 10–30 steps, turned back inwards near the edge of the reach. */
    private Tube walk(Random r, double x, double z, double h, int len, double radius, int parent, int at, double[] target) {
        List<double[]> pts = new ArrayList<>();
        double bend = (r.nextDouble() - 0.5) * 0.08;
        int segment = 10 + r.nextInt(20);
        boolean joined = false;
        for (int k = 0; k < len; k++) {
            pts.add(new double[] {x, z, h});
            if (--segment <= 0) {
                bend = (r.nextDouble() - 0.5) * 0.12;
                segment = 10 + r.nextInt(20);
            }
            double turn = bend;
            if (target != null) {
                turn = Math.clamp(diff(Math.atan2(target[1] - z, target[0] - x), h), -0.12, 0.12);
            } else if (dist(x, z, this.hx, this.hz) > REACH - 30) {
                double away = diff(h, Math.atan2(z - this.hz, x - this.hx));
                if (Math.abs(away) < Math.PI / 2) turn = (away >= 0 ? 1 : -1) * 0.12;
            }
            h += turn;
            x += Math.cos(h);
            z += Math.sin(h);
            if (dist(x, z, this.hx, this.hz) > REACH - 8) break;
            if (target != null && dist(x, z, target[0], target[1]) < 1.5) {
                joined = true;
                break;
            }
        }
        return new Tube(pts, radius, parent, at, joined && target != null);
    }

    /** The dome at the end of one far tube: the tube turns to an axis, runs 12 blocks straight, then the dome. */
    private boolean placeDome(Random r) {
        List<Integer> candidates = new ArrayList<>();
        for (int i = 0; i < this.tubes.size(); i++) {
            if (!this.tubes.get(i).joined && pathLength(i) >= 80) candidates.add(i);
        }
        Collections.shuffle(candidates, r);
        for (int ti : candidates) {
            Tube t = this.tubes.get(ti);
            List<double[]> pts = t.points(t.len);
            double x = t.x[t.len - 1], z = t.z[t.len - 1], h = t.h[t.len - 1];
            int c = (int) Math.round(h / (Math.PI / 2));
            double axis = c * Math.PI / 2;
            int ext = 0;
            while (Math.abs(axis - h) > 1e-9 || ext < 12) {
                h += Math.clamp(axis - h, -0.1, 0.1);
                if (Math.abs(axis - h) < 1e-9) {
                    h = axis;
                    ext++;
                }
                x += Math.cos(h);
                z += Math.sin(h);
                pts.add(new double[] {x, z, h});
            }
            int dx = (int) Math.round(Math.cos(axis)), dz = (int) Math.round(Math.sin(axis));
            int cx = (int) Math.floor(x) + dx * DOME_OFFSET, cz = (int) Math.floor(z) + dz * DOME_OFFSET;
            if (!domeFits(pts, t.len, ti, cx, cz)) continue;
            this.tubes.set(ti, new Tube(pts, t.r, t.parent, t.at, false));
            this.domeTube = ti;
            this.domeX = cx;
            this.domeZ = cz;
            this.dirX = dx;
            this.dirZ = dz;
            for (int m = ti; m >= 0; m = this.tubes.get(m).parent) this.tubes.get(m).main = true;
            return true;
        }
        return false;
    }

    private boolean domeFits(List<double[]> pts, int own, int ti, int cx, int cz) {
        double dx = cx + 0.5, dz = cz + 0.5;
        double fromHole = dist(dx, dz, this.hx, this.hz);
        if (fromHole > REACH - DOME_R - 2 || fromHole < DOME_R + 14) return false;
        for (int i = own; i < pts.size(); i++) {
            if (dist(pts.get(i)[0], pts.get(i)[1], this.hx, this.hz) > REACH - 6) return false;
        }
        for (int i = 0; i < own; i++) {
            if (dist(pts.get(i)[0], pts.get(i)[1], dx, dz) < DOME_R + 8) return false;
        }
        for (int j = 0; j < this.tubes.size(); j++) {
            if (j == ti) continue;
            Tube t = this.tubes.get(j);
            for (int i = 0; i < t.len; i++) if (dist(t.x[i], t.z[i], dx, dz) < DOME_R + 3 + t.r) return false;
        }
        return true;
    }

    /** Blocks along the tubes from the skylight to the end of tube ti. */
    private int pathLength(int ti) {
        Tube t = this.tubes.get(ti);
        int n = t.len;
        for (; t.parent >= 0; t = this.tubes.get(t.parent)) n += t.at;
        return n;
    }

    private void placeRooms(Random r) {
        List<Kind> small = new ArrayList<>(List.of(Kind.SUPPLY, Kind.ORE, Kind.TIDAL));
        if (this.nearPole) small.add(Kind.ICE);
        Collections.shuffle(small, r);
        int wantSpawners = 3 + r.nextInt(3);
        int smallNext = 0;
        int wantHalls = 2 + r.nextInt(3);
        // halls a tube runs through
        List<Integer> order = new ArrayList<>();
        for (int ti = 0; ti < this.tubes.size(); ti++) order.add(ti);
        Collections.shuffle(order, r);
        for (int ti : order) {
            if (this.rooms.size() >= wantHalls) break;
            Tube t = this.tubes.get(ti);
            for (int i = 14 + r.nextInt(10); i < t.len - 20 && this.rooms.size() < wantHalls; i += 4) {
                if (rootNear(ti, i, 12) || ti == 0 && i < 20) continue;
                Kind kind = count(Kind.SPAWNER) < wantSpawners && r.nextBoolean() ? Kind.SPAWNER : r.nextBoolean() ? Kind.SUPPLY : Kind.ORE;
                Room room = new Room((int) Math.floor(t.x[i]), (int) Math.floor(t.z[i]), 5, axisX(t.h[i]), axisZ(t.h[i]), kind, r.nextInt(4), ti, i, true);
                if (roomFits(room, ti, i - 15, i + 15)) {
                    this.rooms.add(room);
                    i += 18 + r.nextInt(16);
                }
            }
        }
        // rooms at the dead ends
        for (int ti = 0; ti < this.tubes.size() && this.rooms.size() < MAX_ROOMS; ti++) {
            Tube t = this.tubes.get(ti);
            if (ti == this.domeTube || t.joined) continue;
            boolean spawner = count(Kind.SPAWNER) < wantSpawners;
            for (int size : spawner ? new int[] {5, 3} : new int[] {3}) {
                Kind kind = size == 5 ? Kind.SPAWNER : small.get(smallNext % small.size());
                Room room = endRoom(t, ti, size, kind, r.nextInt(4));
                if (room != null) {
                    if (kind != Kind.SPAWNER) smallNext++;
                    this.rooms.add(room);
                    break;
                }
            }
        }
    }

    private long count(Kind kind) {
        return this.rooms.stream().filter(m -> m.kind() == kind).count();
    }

    /** A room around the tube's end; the tube is cut back to the room's wall. Null if it does not fit. */
    private Room endRoom(Tube t, int ti, int half, Kind kind, int mob) {
        // the end itself, else up to 12 blocks back along the tube
        for (int e = t.len - 1; e >= Math.max(12, t.len - 13); e -= 4) {
            Room room = endRoom(t, ti, e, half, kind, mob);
            if (room != null) return room;
        }
        return null;
    }

    private Room endRoom(Tube t, int ti, int e, int half, Kind kind, int mob) {
        int cx = (int) Math.floor(t.x[e]), cz = (int) Math.floor(t.z[e]);
        double h = t.h[e];
        Room room = new Room(cx, cz, half, axisX(h), axisZ(h), kind, mob, ti, e, false);
        if (!roomFits(room, ti, e - half - 8, t.len)) return null;
        int keep = e + 1;
        while (keep > 1 && Math.abs(Math.floor(t.x[keep - 1]) - cx) <= half && Math.abs(Math.floor(t.z[keep - 1]) - cz) <= half) keep--;
        this.tubes.set(ti, new Tube(t.points(keep), t.r, t.parent, t.at, false));
        return room;
    }

    /** Free of the skylight, the dome, other rooms and all tubes but points from..to of its own. */
    private boolean roomFits(Room m, int ti, int from, int to) {
        double cx = m.x() + 0.5, cz = m.z() + 0.5, diag = m.half() * 1.42;
        double fromHole = dist(cx, cz, this.hx, this.hz);
        if (fromHole > REACH - diag - 3 || fromHole < diag + 9) return false;
        if (dist(cx, cz, this.domeX + 0.5, this.domeZ + 0.5) < DOME_R + 4 + diag) return false;
        for (Room o : this.rooms) {
            if (Math.max(Math.abs(o.x() - m.x()), Math.abs(o.z() - m.z())) < o.half() + m.half() + 4) return false;
        }
        for (int j = 0; j < this.tubes.size(); j++) {
            Tube t = this.tubes.get(j);
            for (int i = 0; i < t.len; i++) {
                if (j == ti && i >= from && i <= to) continue;
                if (dist(t.x[i], t.z[i], cx, cz) < diag + t.r + 1.5) return false;
            }
        }
        return true;
    }

    /** 2–3 gaps on the way to the dome, away from junctions, rooms and each other. */
    private void placeGaps(Random r) {
        List<int[]> candidates = new ArrayList<>();
        for (int ti = 0; ti < this.tubes.size(); ti++) {
            Tube t = this.tubes.get(ti);
            if (!t.main) continue;
            int end = ti == this.domeTube ? t.len - 30 : t.len - 8;
            for (int i = ti == 0 ? 20 : 10; i < end; i++) candidates.add(new int[] {ti, i});
        }
        Collections.shuffle(candidates, r);
        int want = 2 + r.nextInt(2);
        for (int[] c : candidates) {
            if (this.gaps.size() >= want) break;
            if (!busy(c[0], c[1], 7)) this.gaps.add(c);
        }
    }

    private void placeNiches() {
        for (int ti = 0; ti < this.tubes.size(); ti++) {
            Tube t = this.tubes.get(ti);
            int end = ti == this.domeTube ? t.len - 25 : t.len - 4;
            for (int i = 8, side = 1; i < end; i += 11, side = -side) {
                if (!busy(ti, i, 5)) this.niches.add(new int[] {ti, i, side});
            }
            for (int i = 3; i < end; i += 7) {
                if (!(ti == 0 && i < 9) && !busy(ti, i, 3)) this.ribs.add(new int[] {ti, i});
            }
        }
    }

    /** Whether point i of a tube is near a junction, a gap, a room or another tube. */
    boolean busy(int ti, int i, int d) {
        Tube t = this.tubes.get(ti);
        if (rootNear(ti, i, d) || t.parent >= 0 && i < d) return true;
        for (int[] g : this.gaps) if (g[0] == ti && Math.abs(g[1] - i) < d + 6) return true;
        for (Room m : this.rooms) {
            if (dist(m.x() + 0.5, m.z() + 0.5, t.x[i], t.z[i]) < m.half() * 1.42 + d) return true;
        }
        for (int j = 0; j < this.tubes.size(); j++) {
            Tube o = this.tubes.get(j);
            if (j == ti || j == t.parent || o.parent == ti) continue;
            for (int k = 0; k < o.len; k++) if (dist(o.x[k], o.z[k], t.x[i], t.z[i]) < o.r + t.r + 2) return true;
        }
        return false;
    }

    static int axisX(double h) {
        double c = Math.cos(h), s = Math.sin(h);
        return Math.abs(c) >= Math.abs(s) ? (int) Math.signum(c) : 0;
    }

    static int axisZ(double h) {
        double c = Math.cos(h), s = Math.sin(h);
        return Math.abs(c) >= Math.abs(s) ? 0 : (int) Math.signum(s);
    }

    /** a − b as an angle in (−π, π]. */
    static double diff(double a, double b) {
        double d = (a - b) % (2 * Math.PI);
        if (d > Math.PI) d -= 2 * Math.PI;
        if (d <= -Math.PI) d += 2 * Math.PI;
        return d;
    }

    static double dist(double ax, double az, double bx, double bz) {
        return Math.hypot(ax - bx, az - bz);
    }
}
