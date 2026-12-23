package de.spacers.world;

import static de.spacers.world.MarsTerrain.hash;
import static de.spacers.world.MarsTerrain.mix;
import static de.spacers.world.MarsTerrain.smooth;
import static de.spacers.world.MarsTerrain.unit;

/**
 * The spokes over Saturn's B ring (docs/planeten/saturn.md, Teil 13zn): dark fingers of charged dust, thousands of blocks long and pointing
 * away from the planet, that hang above and below the ring, wander slowly round it and fade after a while. Where they are follows
 * from place and game time alone, so server and client agree without a word. Pure maths, JUnit {@code SpokesTest}.
 */
public final class Spokes {
    /** They reach this far above and below the ring's plane, blocks. */
    public static final int HEIGHT = 50;
    /** Radius at which lengths along the ring are measured; places round it where a spoke may stand, and blocks between them. */
    private static final double R = 39_000;
    private static final int PLACES = 490;
    private static final double GAP = 2 * Math.PI * R / PLACES;
    /** Ticks a place keeps its spoke before the next draw, how often there is one, and how fast it wanders, blocks/tick. */
    static final int LIFE = 12_000;
    private static final double CHANCE = 0.7, SPEED = 0.03;
    /** The one over each ice mine (docs/planeten/saturn-eismine.md), every {@link #LIFE}: half its width, and how far it reaches in and out of the rim. */
    private static final double MINE_WIDE = 60, MINE_IN = 2_400, MINE_OUT = 80;

    private Spokes() {}

    /** How thick the dust of a spoke is over x/z at {@code time} (game ticks), 0 to 1. */
    public static double at(double x, double z, double time) {
        double r = Math.hypot(x, z);
        if (r < RingTerrain.B_RING || r > RingTerrain.CASSINI + MINE_OUT) return 0;
        double s = Math.atan2(z, x) * R, most = r < RingTerrain.CASSINI - MINE_IN ? 0 : overMine(x, z, r, time);
        if (r > RingTerrain.CASSINI) return most;
        long place = (long) Math.floor(s / GAP);
        for (long i = place - 1; i <= place + 1; i++) most = Math.max(most, spoke(Math.floorMod(i, PLACES), s, r, time));
        return most;
    }

    /** The others never reach the rim; the mines live on their lightning, so one wanders over each of them for two or three minutes, again and again. */
    private static double overMine(double x, double z, double r, double time) {
        int[] m = RingTerrain.mine(x, z);
        double age = time / LIFE + unit(hash(RingTerrain.LAYOUT ^ 11, m[0], m[1]));
        age -= Math.floor(age);
        double off = Math.IEEEremainder(Math.atan2(z, x) - Math.atan2(m[1], m[0]), 2 * Math.PI) * r - SPEED * LIFE * (age - 0.5);
        return smooth(1, 0.3, Math.abs(off) / MINE_WIDE) * smooth(RingTerrain.CASSINI - MINE_IN, RingTerrain.CASSINI - MINE_IN + 500, r)
                * smooth(RingTerrain.CASSINI + MINE_OUT, RingTerrain.CASSINI, r) * smooth(0, 0.12, age) * smooth(1, 0.88, age);
    }

    private static double spoke(long i, double s, double r, double time) {
        double t = time / LIFE + unit(hash(RingTerrain.LAYOUT ^ 8, i, 0)), age = t - Math.floor(t); // every place in a time of its own
        long h = hash(RingTerrain.LAYOUT ^ 9, i, (long) Math.floor(t));
        if (unit(h) > CHANCE) return 0;
        double from = RingTerrain.B_RING + 400 + 3_500 * unit(h = mix(h)), length = 2_500 + 2_500 * unit(h = mix(h));
        double wide = 35 + 35 * unit(h = mix(h)), lean = 0.06 * (unit(h = mix(h)) - 0.5);
        double middle = (i + 0.4 + 0.2 * unit(mix(h))) * GAP + SPEED * LIFE * (age - 0.5), along = (r - from) / length;
        double off = Math.IEEEremainder(s - middle - lean * (r - from - length / 2), PLACES * GAP); // round the ring
        return smooth(1, 0.3, Math.abs(off) / (wide * (0.6 + 0.8 * along))) * smooth(0, 0.15, along) * smooth(1, 0.85, along)
                * smooth(0, 0.12, age) * smooth(1, 0.88, age);
    }
}
