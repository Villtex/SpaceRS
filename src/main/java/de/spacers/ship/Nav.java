package de.spacers.ship;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.ToDoubleFunction;

import org.joml.Vector3d;

/** Course reckoning for the navigation computer (Teil 14a): target order, distance, arrival time. Plain Java for JUnit. */
public final class Nav {
    /** Closing in slower than this (m/s) gives no arrival time. */
    private static final double MIN_CLOSING = 0.1;

    private Nav() {}

    /**
     * Bodies in list order: those without a parent (the sun), each followed by its children by orbit distance, depth
     * first (planets, each with its moons). Bodies whose parent is missing, or parents in a circle, are left out.
     */
    public static <K extends Comparable<K>> List<K> order(Map<K, Optional<K>> parents, ToDoubleFunction<K> distance) {
        List<K> out = new ArrayList<>();
        children(parents, distance, Optional.empty(), out);
        return out;
    }

    private static <K extends Comparable<K>> void children(Map<K, Optional<K>> parents, ToDoubleFunction<K> distance, Optional<K> parent,
            List<K> out) {
        parents.keySet().stream().filter(k -> parents.get(k).equals(parent))
                .sorted(Comparator.comparingDouble(distance).thenComparing(Comparator.naturalOrder()))
                .forEach(k -> {
                    out.add(k);
                    children(parents, distance, Optional.of(k), out);
                });
    }

    /**
     * Where a system-space point (x, z from the sun) lies on the map, as u, v in -1..1 (v = +z, south): the direction is
     * kept, the distance shrinks to sqrt(r / outer) so the inner planets spread out; points beyond {@code outer} sit on
     * the rim.
     */
    public static double[] map(double x, double z, double outer) {
        double r = Math.hypot(x, z);
        if (r == 0) return new double[] {0, 0};
        double s = Math.sqrt(Math.min(r, outer) / outer) / r;
        return new double[] {x * s, z * s};
    }

    /** Blocks from {@code ship} to a sphere of radius {@code reach} around {@code centre}, 0 inside. */
    public static double distance(Vector3d ship, Vector3d centre, double reach) {
        return Math.max(0, ship.distance(centre) - reach);
    }

    /** Seconds to cover {@code distance} blocks closing in at {@code closing} m/s; NaN while not closing in. */
    public static double eta(double distance, double closing) {
        if (distance <= 0) return 0;
        return closing < MIN_CLOSING ? Double.NaN : distance / closing;
    }
}
