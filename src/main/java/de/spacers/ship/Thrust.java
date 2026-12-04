package de.spacers.ship;

/** How hard the engines push along one ship axis (pure maths, JUnit {@code ThrustTest}). */
final class Thrust {
    private Thrust() {}

    /**
     * Force in N along one axis: everything the engines have while a key is held ({@code input} +1 or -1); otherwise,
     * with flight assist, the force that stops the motion along the axis within one tick and holds {@code hold}
     * (the weight, for the up axis); without assist nothing. Always within what the engines can push either way.
     *
     * @param velocity speed along the axis, m/s
     * @param posCap   thrust of the engines pushing along +axis, N
     * @param negCap   thrust of the engines pushing along -axis, N
     */
    static double axis(int input, boolean assist, double velocity, double hold, double mass, double posCap, double negCap) {
        if (input > 0) return posCap;
        if (input < 0) return -negCap;
        if (!assist) return 0;
        return Math.clamp(hold - mass * velocity / ShipPhysics.TICK, -negCap, posCap);
    }
}
