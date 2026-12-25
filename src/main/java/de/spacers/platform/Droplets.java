package de.spacers.platform;

/** Fabric counts fluids in droplets, 81 a mB (81000 a bucket). Our tanks hold whole mB: only whole ones pass, the rest stays with whoever offered it. */
public final class Droplets {
    public static final int PER_MB = 81;

    private Droplets() {}

    /** The whole mB in {@code droplets}. */
    public static int mb(long droplets) {
        return (int) Math.min(Integer.MAX_VALUE, droplets / PER_MB);
    }

    public static long of(int mb) {
        return (long) mb * PER_MB;
    }
}
