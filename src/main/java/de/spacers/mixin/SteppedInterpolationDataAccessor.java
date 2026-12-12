package de.spacers.mixin;

import java.util.LinkedList;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.core.PositionAndRotation;

/** The steps still ahead of a stepped interpolation (private classes; the steps are {@code Mutable}s). */
@Mixin(targets = "net.minecraft.world.entity.SteppedInterpolationHandler$InterpolationData")
interface SteppedInterpolationDataAccessor {
    @Accessor("remainingSteps")
    LinkedList<PositionAndRotation.Mutable> spacers$steps();

    @Accessor("lastStepPosRot")
    PositionAndRotation.Mutable spacers$lastStep();
}
