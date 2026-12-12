package de.spacers.ship;

/** Two ships meeting along one axis: the speeds after the knock, momentum kept (pure maths, {@code ImpulseTest}). */
final class Impulse {
    /** Share of the closing speed given back as bounce. */
    static final double RESTITUTION = 0.3;
    /** Blocks per tick: slower contacts do not bounce, or a ship resting on another hops every tick. */
    static final double BOUNCE_FROM = 0.1;

    private Impulse() {}

    /** New speeds {va, vb} of masses ma, mb (kg; infinite = held) that met at va, vb (blocks/tick). */
    static double[] bump(double ma, double va, double mb, double vb) {
        double e = Math.abs(va - vb) < BOUNCE_FROM ? 0 : RESTITUTION;
        if (Double.isInfinite(mb)) return new double[] {vb - e * (va - vb), vb};
        if (Double.isInfinite(ma)) return new double[] {va, va - e * (vb - va)};
        double common = (ma * va + mb * vb) / (ma + mb);
        return new double[] {common - e * mb / (ma + mb) * (va - vb), common + e * ma / (ma + mb) * (va - vb)};
    }
}
