package de.spacers.ship;

import java.util.function.UnaryOperator;

import org.joml.Quaterniondc;

import net.minecraft.world.phys.Vec3;

/** Client interpolation of an entity riding a ship (added to vanilla's handlers by {@code AbstractInterpolationHandlerMixin}). */
public interface RidingInterpolation {
    /** Moves and turns every interpolation target, as the ship moves the entity: they are spots on the ship too. */
    void spacers$carry(UnaryOperator<Vec3> move, Quaterniondc turn);
}
