package de.spacers.platform;

/** An entity whose rider may stand. NeoForge's entities all have this method, on Fabric {@code HumanoidMobRendererMixin} asks for it. */
public interface Ride {
    boolean shouldRiderSit();
}
