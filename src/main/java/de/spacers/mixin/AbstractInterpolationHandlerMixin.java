package de.spacers.mixin;

import java.util.function.UnaryOperator;

import org.joml.Quaterniondc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import de.spacers.ship.Pose;
import de.spacers.ship.RidingInterpolation;
import net.minecraft.core.PositionAndRotation;
import net.minecraft.world.entity.AbstractInterpolationHandler;
import net.minecraft.world.phys.Vec3;

/**
 * Vanilla shifts interpolation targets along with an entity moved from outside only at its next tick, only by the
 * translation, and forgets it when a new position comes in before: a mob on a turning ship would lag and swing.
 */
@Mixin(AbstractInterpolationHandler.class)
abstract class AbstractInterpolationHandlerMixin implements RidingInterpolation {
    @Shadow @Final protected PositionAndRotation.Mutable lastPositionAndRotation;

    @Shadow
    protected abstract PositionAndRotation.Mutable interpolationData();

    @Override
    public void spacers$carry(UnaryOperator<Vec3> move, Quaterniondc turn) {
        PositionAndRotation.Mutable data = interpolationData();
        spacers$carry(data, move, turn);
        spacers$carry(lastPositionAndRotation, move, turn);
        if (data instanceof SteppedInterpolationDataAccessor stepped) {
            spacers$carry(stepped.spacers$lastStep(), move, turn);
            for (PositionAndRotation.Mutable step : stepped.spacers$steps()) spacers$carry(step, move, turn);
        }
    }

    @Unique
    private static void spacers$carry(PositionAndRotation.Mutable target, UnaryOperator<Vec3> move, Quaterniondc turn) {
        target.set(move.apply(target.position()), target.yRot() + Pose.yawChange(turn, target.yRot()), target.xRot());
    }
}
