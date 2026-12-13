package de.spacers.world;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Plan of the abandoned sulphur mine on a Venus volcano (docs/planeten/venus-bauwerke.md, section 2), pure arithmetic
 * without Minecraft classes. Local frame like {@link IceStationLayout}: u runs uphill from the adit portal (u = 0), v
 * across (mirrored by seed), y up from the first air block at the portal. {@code rise} is how much higher the ground at
 * the shaft lies. Below ground a tunnel net on a grid (nodes every {@link #G} blocks): a random tree from the adit,
 * one or two loops, collapsed stubs, 4–5 chambers (two spawners, ore, the acid geyser at a far dead end). Mine air is
 * one interval per column; the lining is every other cell next to mine air. Facings in kinds are local.
 */
public final class SulfurMineLayout {
    public enum Kind {
        NONE, AIR,
        /** Tunnel lining (Venus bricks, some cobble), chamber rock (basalt) with exposed sulphur and tellurium, a collapse. */
        BRICK, COBBLE, ROCK, SULFUR, TELLURIUM, RUBBLE,
        /** Dark oak: plank beam, fence post, log post, bottom slab, stairs rising towards +v. */
        PLANKS, FENCE, LOG, SLAB, STEP,
        /** Machine house and head frame: casing, dark frame, frame slab, frame wall post, yellow accent, glass, bars, chain, sheave. */
        HULL, FRAME, FRAME_SLAB, POST, ACCENT, GLASS, BARS, CHAIN, GRINDSTONE,
        /** Frame stairs rising towards +u (the head frame's strut). */
        STRUT,
        /** Rails along u, along v, rising towards -u. */
        RAIL_U, RAIL_V, RAIL_UP,
        /** Ladder on the wall at +v, facing -v. */
        LADDER,
        /** Iron door in a wall across v, closed; stone buttons pointing -v / +v. */
        DOOR_LOWER, DOOR_UPPER, BUTTON_NEG, BUTTON_POS,
        GENERATOR, DESK, BARREL, CARPET, LANTERN, SPAWNER, CHEST, VENT
    }

    /** Everything lies within this many blocks (horizontally) of the portal; the piece box uses it. */
    public static final int REACH = 90;
    /** Floor of the tunnels, the grid: node (i, j) at u = N0 + G i, v = G j, i in 0..NI-1, j in -NJ..NJ. */
    static final int LEVEL = -10, G = 12, N0 = 18, NI = 6, NJ = 3;
    /** The adit runs level to u = 3, descends one block per block to LEVEL at u = 13; the shaft is centred on u = SHAFT. */
    static final int DESCENT = 3, SHAFT = 15, MAX_RISE = 20;
    /** Machine house: centre and floor height (local), on legs beside the portal. */
    static final int HOUSE_U = -1, HOUSE_V = 11, HY = 2;
    public static final int DOWN = -LEVEL + 2, UP = MAX_RISE + 17;
    /** Room kinds at the nodes. */
    static final int NO_ROOM = 0, SPAWNER_ROOM = 1, ORE_ROOM = 2, GEYSER_ROOM = 3;

    public final long seed;
    public final boolean mirror;
    public final int rise;
    /** Height of the machine house above the portal: its floor block lies at houseY + HY, one above its own ground. */
    public final int houseY;
    final boolean[][] node = new boolean[NI][2 * NJ + 1];
    /** Tunnel from (i, j) to (i + 1, j) and from (i, j) to (i, j + 1); index j + NJ. */
    final boolean[][] edgeU = new boolean[NI][2 * NJ + 1], edgeV = new boolean[NI][2 * NJ + 1];
    final int[][] room = new int[NI][2 * NJ + 1];
    /** Collapsed dead-end stubs: {i, j, di, dj, length}. */
    final List<int[]> stubs = new ArrayList<>();
    /** Chest minecarts and acid runners at plan cells {u, y, v}. */
    public final List<int[]> carts = new ArrayList<>(), runners = new ArrayList<>();
    public final boolean valid;

    /** {@code ground}: the first air block at the house's middle, relative to the portal's. */
    public SulfurMineLayout(long seed, int rise, int ground) {
        this.seed = seed;
        this.rise = Math.clamp(rise, 0, MAX_RISE);
        this.houseY = Math.clamp(ground, -8, 12) - 1;
        long s = mix(seed);
        this.mirror = mirrored(seed);
        boolean ok = false;
        for (int attempt = 0; attempt < 40 && !ok; attempt++) ok = plan(new Random(seed * 31 + attempt));
        this.valid = ok;
    }

    /** Whether the plan's +v is the world's -side (the house stands at v = -HOUSE_V then). */
    public static boolean mirrored(long seed) {
        return (mix(seed) & 1) == 0;
    }

    // ---- the net ------------------------------------------------------------------------------------------------

    private boolean plan(Random r) {
        for (int i = 0; i < NI; i++) {
            for (int j = 0; j <= 2 * NJ; j++) {
                this.node[i][j] = this.edgeU[i][j] = this.edgeV[i][j] = false;
                this.room[i][j] = NO_ROOM;
            }
        }
        this.stubs.clear();
        this.carts.clear();
        this.runners.clear();
        // a random tree grown from the node at the adit
        this.node[0][NJ] = true;
        int want = 13 + r.nextInt(6);
        for (int count = 1, tries = 0; count < want && tries < 5000; tries++) {
            int i = r.nextInt(NI), j = r.nextInt(2 * NJ + 1), d = r.nextInt(4);
            int ni = i + DI[d], nj = j + DJ[d];
            if (!this.node[i][j] || !inGrid(ni, nj) || this.node[ni][nj]) continue;
            this.node[ni][nj] = true;
            link(i, j, d);
            count++;
        }
        // one or two loops
        for (int loops = 1 + r.nextInt(2), tries = 0; loops > 0 && tries < 200; tries++) {
            int i = r.nextInt(NI), j = r.nextInt(2 * NJ + 1), d = r.nextInt(4);
            int ni = i + DI[d], nj = j + DJ[d];
            if (!this.node[i][j] || !inGrid(ni, nj) || !this.node[ni][nj] || linked(i, j, d)) continue;
            link(i, j, d);
            loops--;
        }
        int[][] dist = distances();
        // the geyser chamber at a far dead end, in any direction
        List<int[]> leaves = new ArrayList<>(), others = new ArrayList<>();
        for (int i = 0; i < NI; i++) {
            for (int j = 0; j <= 2 * NJ; j++) {
                if (!this.node[i][j] || i == 0 && j == NJ) continue;
                (degree(i, j) == 1 ? leaves : others).add(new int[] {i, j});
            }
        }
        java.util.Collections.shuffle(leaves, r);
        java.util.Collections.shuffle(others, r);
        int[] geyser = null;
        for (int[] n : leaves) {
            if (dist[n[0]][n[1]] >= 4) {
                geyser = n;
                break;
            }
        }
        if (geyser == null) return false;
        this.room[geyser[0]][geyser[1]] = GEYSER_ROOM;
        // spawners preferably at other dead ends, ore anywhere; never next to another chamber
        List<int[]> candidates = new ArrayList<>(leaves);
        candidates.addAll(others);
        int spawners = 0, ores = 0, wantOres = 1 + r.nextInt(2);
        for (int[] n : candidates) {
            if (this.room[n[0]][n[1]] != NO_ROOM || crowded(n[0], n[1])) continue;
            if (spawners < 2) {
                this.room[n[0]][n[1]] = SPAWNER_ROOM;
                spawners++;
            } else if (ores < wantOres) {
                this.room[n[0]][n[1]] = ORE_ROOM;
                ores++;
            }
        }
        if (spawners < 2 || ores < 1) return false;
        // collapsed stubs towards nodes the net does not reach
        for (int n = 2 + r.nextInt(2), tries = 0; n > 0 && tries < 200; tries++) {
            int i = r.nextInt(NI), j = r.nextInt(2 * NJ + 1), d = r.nextInt(4);
            int ni = i + DI[d], nj = j + DJ[d];
            if (!this.node[i][j] || this.room[i][j] != NO_ROOM || !inGrid(ni, nj) || this.node[ni][nj] || stubAt(ni, nj)) continue;
            this.stubs.add(new int[] {i, j, DI[d], DJ[d], 5 + r.nextInt(4)});
            n--;
        }
        // chest minecarts halfway along tunnels away from the geyser
        for (int n = 2 + r.nextInt(2), tries = 0; n > 0 && tries < 200; tries++) {
            int i = r.nextInt(NI), j = r.nextInt(2 * NJ + 1), d = r.nextInt(2);
            if (!this.node[i][j] || !linked(i, j, d) || this.room[i][j] == GEYSER_ROOM || this.room[i + DI[d]][j + DJ[d]] == GEYSER_ROOM) continue;
            int[] c = {N0 + G * i + DI[d] * G / 2, LEVEL, G * (j - NJ) + DJ[d] * G / 2};
            if (this.carts.stream().anyMatch(o -> o[0] == c[0] && o[2] == c[2])) continue;
            this.carts.add(c);
            n--;
        }
        this.carts.add(new int[] {-12, 0, 0}); // on the trestle over the spoil heap
        int gu = N0 + G * geyser[0], gv = G * (geyser[1] - NJ);
        this.runners.add(new int[] {gu + 2, LEVEL, gv});
        this.runners.add(new int[] {gu - 2, LEVEL, gv + 1});
        return true;
    }

    private static final int[] DI = {1, 0, -1, 0}, DJ = {0, 1, 0, -1};

    private static boolean inGrid(int i, int j) {
        return i >= 0 && i < NI && j >= 0 && j <= 2 * NJ;
    }

    private void link(int i, int j, int d) {
        if (d == 0) this.edgeU[i][j] = true;
        else if (d == 1) this.edgeV[i][j] = true;
        else if (d == 2) this.edgeU[i - 1][j] = true;
        else this.edgeV[i][j - 1] = true;
    }

    private boolean linked(int i, int j, int d) {
        int ni = i + DI[d], nj = j + DJ[d];
        if (!inGrid(ni, nj)) return false;
        return d == 0 ? this.edgeU[i][j] : d == 1 ? this.edgeV[i][j] : d == 2 ? this.edgeU[ni][j] : this.edgeV[i][nj];
    }

    private int degree(int i, int j) {
        int n = 0;
        for (int d = 0; d < 4; d++) if (linked(i, j, d)) n++;
        return n;
    }

    /** Tunnel steps from the adit's node to every node (-1: not reached). */
    int[][] distances() {
        int[][] dist = new int[NI][2 * NJ + 1];
        for (int[] row : dist) java.util.Arrays.fill(row, -1);
        java.util.ArrayDeque<int[]> queue = new java.util.ArrayDeque<>();
        dist[0][NJ] = 0;
        queue.add(new int[] {0, NJ});
        while (!queue.isEmpty()) {
            int[] n = queue.poll();
            for (int d = 0; d < 4; d++) {
                int ni = n[0] + DI[d], nj = n[1] + DJ[d];
                if (linked(n[0], n[1], d) && dist[ni][nj] < 0) {
                    dist[ni][nj] = dist[n[0]][n[1]] + 1;
                    queue.add(new int[] {ni, nj});
                }
            }
        }
        return dist;
    }

    /** Whether a chamber is on this node or a neighbouring one (the geyser's needs two nodes' room). */
    private boolean crowded(int i, int j) {
        for (int a = -2; a <= 2; a++) {
            for (int b = -2; b <= 2; b++) {
                if (!inGrid(i + a, j + b)) continue;
                int k = this.room[i + a][j + b], far = Math.abs(a) + Math.abs(b);
                if (k != NO_ROOM && (far <= 1 || k == GEYSER_ROOM && far <= 2)) return true;
            }
        }
        return false;
    }

    private boolean stubAt(int i, int j) {
        for (int[] s : this.stubs) if (s[0] + s[2] == i && s[1] + s[3] == j) return true;
        return false;
    }

    static int half(int room) {
        return room == GEYSER_ROOM ? 6 : 4;
    }

    /** Room kind of the chamber whose footprint (grown by {@code grow}) holds (u, v), with its node offsets in {@code at}. */
    private int roomAt(int u, int v, int grow, int[] at) {
        int i = Math.floorDiv(u - N0 + G / 2, G), j = Math.floorDiv(v + G / 2, G) + NJ;
        if (!inGrid(i, j) || this.room[i][j] == NO_ROOM) return NO_ROOM;
        int du = u - N0 - G * i, dv = v - G * (j - NJ), h = half(this.room[i][j]) + grow;
        if (Math.abs(du) > h || Math.abs(dv) > h || Math.abs(du) + Math.abs(dv) > 2 * h - 2 + grow) return NO_ROOM;
        at[0] = du;
        at[1] = dv;
        return this.room[i][j];
    }

    /** Air height above LEVEL of tunnels and stubs at (u, v), -1 if none. */
    private int tunnel(int u, int v) {
        // along u, on the line v = G j
        int j = Math.floorDiv(v + G / 2, G);
        if (Math.abs(v - G * j) <= 1 && Math.abs(j) <= NJ) {
            int i = Math.floorDiv(u - N0, G), t = u - N0 - G * i;
            if (eu(i, j) || t <= 1 && eu(i - 1, j) || t >= G - 1 && eu(i + 1, j)) return 2;
        }
        int i = Math.floorDiv(u - N0 + G / 2, G);
        if (Math.abs(u - N0 - G * i) <= 1 && i >= 0 && i < NI) {
            int jj = Math.floorDiv(v, G), t = v - G * jj;
            if (ev(i, jj) || t <= 1 && ev(i, jj - 1) || t >= G - 1 && ev(i, jj + 1)) return 2;
        }
        return stub(u, v) > 0 ? 2 : -1;
    }

    private boolean eu(int i, int j) {
        return i >= 0 && i < NI - 1 && Math.abs(j) <= NJ && this.edgeU[i][j + NJ];
    }

    private boolean ev(int i, int j) {
        return i >= 0 && i < NI && j >= -NJ && j < NJ && this.edgeV[i][j + NJ];
    }

    /** Blocks from the cell to the end of the stub it lies on (1 = the last cell), 0 if on none. */
    private int stub(int u, int v) {
        for (int[] s : this.stubs) {
            int du = u - N0 - G * s[0], dv = v - G * (s[1] - NJ);
            int along = du * s[2] + dv * s[3], across = du * s[3] + dv * s[2];
            if (along >= 2 && along <= s[4] && Math.abs(across) <= 1) return s[4] - along + 1;
        }
        return 0;
    }

    /** Height of the adit's floor at u. */
    static int deck(int u) {
        return u <= DESCENT ? 0 : Math.max(LEVEL, DESCENT - u);
    }

    /** Mine air in column (u, v) as {lowest, highest} y, or null. */
    int[] span(int u, int v) {
        int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
        if (u >= 0 && u < N0 && Math.abs(v) <= 1) {
            int d = deck(u);
            lo = d;
            hi = d + (u < N0 - 4 ? 3 : 2);
        }
        if (Math.abs(u - SHAFT) <= 1 && Math.abs(v) <= 1) {
            lo = Math.min(lo, LEVEL);
            hi = Math.max(hi, this.rise - 1);
        }
        int[] at = new int[2];
        int k = roomAt(u, v, 0, at), m = tunnel(u, v);
        if (k != NO_ROOM) m = Math.max(m, vault(k, Math.max(Math.abs(at[0]), Math.abs(at[1]))));
        if (m >= 0) {
            lo = Math.min(lo, LEVEL);
            hi = Math.max(hi, LEVEL + m);
        }
        return lo <= hi ? new int[] {lo, hi} : null;
    }

    /** Air height above LEVEL in a chamber at Chebyshev distance c from its middle: a vault, the geyser's high enough for its column. */
    static int vault(int room, int c) {
        int h = half(room), top = room == GEYSER_ROOM ? 9 : 4;
        return top - Math.max(0, c - (h - 3));
    }

    // ---- cells --------------------------------------------------------------------------------------------------

    /** The block at local (u, y, v); NONE leaves the ground as it is. */
    public Kind kind(int u, int y, int v) {
        if (this.mirror) v = -v;
        Kind k = house(u - HOUSE_U, y - this.houseY, v - HOUSE_V);
        if (k != Kind.NONE) return k;
        k = headFrame(u - SHAFT, y - this.rise, v);
        if (k != Kind.NONE) return k;
        k = portal(u, y, v);
        if (k != Kind.NONE) return k;
        k = trestle(u, y, v);
        if (k != Kind.NONE) return k;
        int[] s = span(u, v), at = new int[2];
        if (s != null && y >= s[0] && y <= s[1]) return inside(u, y, v);
        int room = roomAt(u, v, 0, at);
        if (y == LEVEL - 1 && room == GEYSER_ROOM && Math.max(Math.abs(at[0]), Math.abs(at[1])) <= 1) {
            return at[0] == 0 && at[1] == 0 ? Kind.VENT : Kind.SULFUR;
        }
        // the lining: next to mine air, not in front of the portal, only a collar around the shaft above ground
        int c = Math.max(Math.abs(u - SHAFT), Math.abs(v));
        if (u < 0 || y > this.rise && c <= 2 || y == this.rise && c <= 1) return Kind.NONE;
        if (y == this.rise && c == 2) return Kind.FRAME; // the shaft's collar caps the lining
        for (int du = -1; du <= 1; du++) {
            for (int dv = -1; dv <= 1; dv++) {
                int[] n = span(u + du, v + dv);
                if (n != null && y >= n[0] - 1 && y <= n[1] + 1) return lining(u, y, v);
            }
        }
        return Kind.NONE;
    }

    /** Whether the cell belongs to the machine house (whose floor is bricks too, unlike the lining it stands on legs in the open). */
    public boolean inHouse(int u, int y, int v) {
        if (this.mirror) v = -v;
        return house(u - HOUSE_U, y - this.houseY, v - HOUSE_V) != Kind.NONE;
    }

    private Kind lining(int u, int y, int v) {
        double n = unit(u, v, 11 + 7 * y);
        if (roomAt(u, v, 1, new int[2]) != NO_ROOM) return n < 0.2 ? Kind.SULFUR : n < 0.28 ? Kind.TELLURIUM : Kind.ROCK;
        return n < 0.2 ? Kind.COBBLE : Kind.BRICK;
    }

    /** Details inside mine air. */
    private Kind inside(int u, int y, int v) {
        int m = y - LEVEL, a = Math.abs(v);
        if (u == SHAFT && v == 1 && y >= LEVEL && y < this.rise) return Kind.LADDER;
        if (u == SHAFT && v == 0 && y > LEVEL + 4 && y < this.rise) return Kind.CHAIN;
        int[] at = new int[2];
        int room = roomAt(u, v, 0, at);
        if (room != NO_ROOM) {
            int du = at[0], dv = at[1];
            if (m != 0) return Kind.AIR;
            if (room == SPAWNER_ROOM) {
                if (du == 0 && dv == 0) return Kind.SPAWNER;
                if (du == 2 && dv == -2) return Kind.CHEST;
                if (du == -2 && dv == 2) return Kind.BARREL;
            } else if (room == ORE_ROOM) {
                if (du == 0 && dv == 0) return Kind.CHEST;
                if (Math.abs(du) == 2 && Math.abs(dv) == 2 && du == dv) return Kind.BARREL;
            } else if (du == 3 && dv == -3) {
                return Kind.CHEST;
            }
            return Kind.AIR;
        }
        // the adit: lantern under the portal, two timber sets, rails down the ramp
        if (u >= 0 && u < N0 && a <= 1) {
            if (u == 0 && v == 0 && y == 3) return Kind.LANTERN;
            int d = deck(u), h = y - d;
            if (u == 6 || u == 10) {
                if (a == 1 && h <= 1) return Kind.FENCE;
                if (h == 2) return Kind.PLANKS;
            }
            if (v == 0 && h == 0 && u < N0 - 1) return u > DESCENT && u <= DESCENT - LEVEL ? Kind.RAIL_UP : Kind.RAIL_U;
            return Kind.AIR;
        }
        if (m > 2) return Kind.AIR; // the shaft
        // a collapse at the end of a stub: rubble on its last two cells, piled higher on the last
        int st = stub(u, v);
        if (st > 0 && st <= 2 && m <= 2 - st) return Kind.RUBBLE;
        if (st > 0) return Kind.AIR;
        // tunnels: timber sets every 4 blocks, rails between the junctions
        int j = Math.floorDiv(v + G / 2, G), i = Math.floorDiv(u - N0, G), t = u - N0 - G * i;
        boolean alongU = Math.abs(v - G * j) <= 1 && eu(i, j);
        if (!alongU) {
            i = Math.floorDiv(u - N0 + G / 2, G);
            j = Math.floorDiv(v, G);
            t = v - G * j;
            if (Math.abs(u - N0 - G * i) > 1 || !ev(i, j)) return Kind.AIR;
        }
        int across = alongU ? Math.abs(v - G * Math.floorDiv(v + G / 2, G)) : Math.abs(u - N0 - G * i);
        if (t == 4 || t == 8) {
            boolean iron = unit(u, v, 9) < 0.3;
            if (across == 1 && m <= 1) return iron ? Kind.POST : Kind.FENCE;
            if (m == 2) return iron ? Kind.FRAME_SLAB : Kind.PLANKS;
        }
        if (across == 0 && m == 0 && t >= 2 && t <= G - 2 && (unit(u, v, 5) >= 0.15 || cartAt(u, v))) return alongU ? Kind.RAIL_U : Kind.RAIL_V;
        return Kind.AIR;
    }

    private boolean cartAt(int u, int v) {
        for (int[] c : this.carts) if (c[0] == u && c[2] == v) return true;
        return false;
    }

    /** Timber portal at u = 0 with a canopy; the cells in front kept clear. */
    private static Kind portal(int u, int y, int v) {
        int a = Math.abs(v);
        if (u == 0 && a == 2 && y >= 0 && y <= 3) return Kind.LOG;
        if (u == 0 && y == 4 && a <= 3) return Kind.PLANKS;
        if ((u == 0 || u == -1) && y == 5 && a <= 3) return Kind.SLAB;
        if (u == -1 && a <= 1 && y >= 0 && y <= 3) return Kind.AIR;
        return Kind.NONE;
    }

    /** Rails on a timber trestle from the portal out over the spoil heap. */
    private static Kind trestle(int u, int y, int v) {
        if (v != 0 || u > -1 || u < -14) return Kind.NONE;
        if (y == -1) return Kind.PLANKS;
        if (y == 0) return u == -14 ? Kind.FENCE : Kind.RAIL_U;
        return Kind.NONE;
    }

    /**
     * The head frame over the shaft, h = height above the ground at the shaft: four frame posts tied by two bands of
     * slabs, a deck at 11 with the sheave on it (a ring of frame blocks with bar spokes round a grindstone), the rope
     * (a chain) down the middle, and the strut of stairs from the deck's edge down towards the portal.
     */
    private Kind headFrame(int du, int h, int v) {
        int au = Math.abs(du), av = Math.abs(v);
        if (h < 0 || h > 16 || av > 2) return Kind.NONE;
        if (du == 0 && v == 0 && h <= 10) return Kind.CHAIN;
        if (h == 0) return Kind.NONE;
        if (av == 2 && du <= -3 && du >= -11 && h == 12 + du) return Kind.STRUT;
        if (au > 2) return Kind.NONE;
        if (h <= 10 && au == 2 && av == 2) return Kind.POST;
        if ((h == 4 || h == 8) && Math.max(au, av) == 2) return Kind.FRAME_SLAB;
        if (h == 11) return au == av && au != 1 ? Kind.FRAME : Kind.FRAME_SLAB;
        if (h >= 12 && v == 0) {
            int dh = h - 14, d2 = du * du + dh * dh;
            if (d2 == 0) return Kind.GRINDSTONE;
            if (d2 == 1) return Kind.BARS;
            if (d2 == 4 || d2 == 5) return Kind.FRAME;
        }
        return Kind.NONE;
    }

    /**
     * The octagonal machine house on legs, p along u, q along v from its middle; the airlock faces the portal (q = -4
     * outer door, q = -2 inner door). Floor block at HY, roof at HY + 4, a vent box and an exhaust pipe on top.
     */
    private Kind house(int p, int y, int q) {
        int ap = Math.abs(p), aq = Math.abs(q);
        // porch: landing, two steps down towards the portal, a canopy, the outside button
        if (ap <= 1 && q >= -7 && q <= -5) {
            int step = q + 7; // 0, 1, 2 = landing
            if (y == step && step < 2) return Kind.STEP;
            if (y == HY && step == 2) return Kind.FRAME;
            if (y == HY + 3 && step == 2) return Kind.SLAB;
            if (p == 1 && q == -5 && y == HY + 2) return Kind.BUTTON_NEG;
            if (y > Math.min(step, HY) && y <= HY + 2) return Kind.AIR;
        }
        if (y == HY + 5) {
            if (p >= -2 && p <= -1 && q >= 1 && q <= 2) return Kind.HULL;
            if (p == 2 && q == 2) return Kind.POST;
        }
        if (p == 2 && q == 2 && y == HY + 6) return Kind.POST;
        if (p == 1 && q == -1 && y >= HY + 5 && y <= HY + 7) return Kind.BARS; // antenna
        if (ap > 4 || aq > 4 || ap + aq > 6 || y < HY || y > HY + 4) return Kind.NONE;
        boolean wall = ap == 4 || aq == 4 || ap + aq == 6;
        if (y == HY) return wall ? Kind.FRAME : Kind.BRICK;
        if (y == HY + 4) return wall ? Kind.FRAME : Kind.HULL;
        if (wall) {
            if (ap + aq == 6) return Kind.FRAME; // dark ribs on the slanted edges
            if (q == -4) {
                if (p == 0 && y <= HY + 2) return y == HY + 1 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER;
                if (ap == 1 || p == 0) return Kind.ACCENT;
            }
            if (y == HY + 2) return Kind.GLASS;
            return Kind.HULL;
        }
        int m = y - HY;
        if (q == -2) return p == 0 && m <= 2 ? (m == 1 ? Kind.DOOR_LOWER : Kind.DOOR_UPPER) : Kind.HULL;
        if (m == 2 && (p == 1 && q == -3)) return Kind.BUTTON_NEG;
        if (m == 2 && p == -1 && (q == -3 || q == -1)) return Kind.BUTTON_POS;
        if (m == 1) {
            if (p == -3 && q == 0) return Kind.GENERATOR;
            if (p == 2 && q == 3) return Kind.DESK;
            if (p == 0 && q == 3) return Kind.CHEST;
            if (p == 0 && q >= -1 && q <= 2) return Kind.CARPET;
        }
        if (p == 3 && (q == 0 || q == 1) && m <= 2 - q) return Kind.BARREL;
        return Kind.AIR;
    }

    /** Footing under this cell down to the ground: FENCE (trestle), POST (house, head frame) or NONE. */
    public Kind footing(int u, int y, int v) {
        if (this.mirror) v = -v;
        if (v == 0 && y == -1 && (u == -3 || u == -7 || u == -11 || u == -14)) return Kind.FENCE;
        int p = Math.abs(u - HOUSE_U), q = v - HOUSE_V, hy = y - this.houseY;
        if (hy == HY && (p == 4 && Math.abs(q) == 2 || p == 2 && Math.abs(q) == 4 || p <= 1 && q == -5)) return Kind.POST;
        if (hy <= 1 && p <= 1 && hy == q + 7) return Kind.POST;
        if (y == this.rise + 1 && Math.abs(v) == 2 && (Math.abs(u - SHAFT) == 2 || u - SHAFT == -11)) return Kind.POST;
        return Kind.NONE;
    }

    /** Pieces on the ground at the first air block: barrels by the house and the heap. */
    public Kind ground(int u, int v) {
        if (this.mirror) v = -v;
        if ((u >= 4 && u <= 5 && v >= 8 && v <= 10 || u >= -16 && u <= -15 && v >= 2 && v <= 3) && unit(u, v, 6) < 0.6) return Kind.BARREL;
        return Kind.NONE;
    }

    /** Blocks of sulphur heaped on the ground here: the spoil heap under the trestle's end and a smaller one. */
    public int heap(int u, int v) {
        if (this.mirror) v = -v;
        double d1 = Math.hypot(u + 18, v), d2 = Math.hypot(u + 12, v + 6);
        double h = Math.max(4 * (1 - d1 / 5.0), 2 * (1 - d2 / 3.0)) + 0.8 * unit(u, v, 8) - 0.3;
        return Math.max(0, (int) Math.round(h));
    }

    private double unit(int u, int v, int salt) {
        return (mix(this.seed ^ (u * 73856093L) ^ (v * 19349663L) ^ (salt * 83492791L)) >>> 11) * 0x1.0p-53;
    }

    private static long mix(long z) {
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }
}
