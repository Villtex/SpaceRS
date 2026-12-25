package de.spacers.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import de.spacers.Content;
import de.spacers.fabric.FabricFluids;
import de.spacers.world.Methane;
import net.minecraft.world.entity.item.ItemEntity;

/** Items sink in methane and drift in our other fluids as in water; Fabric API's fluid behaviour leaves items out. */
@Mixin(ItemEntity.class)
abstract class ItemEntityMixin {
    /** So deep they must be in it, as in water. */
    private static final double DEEP = 0.1;

    @Shadow
    protected abstract void setUnderwaterMovement();

    @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/item/ItemEntity;applyGravity()V"))
    private void spacers$fluids(ItemEntity self, Operation<Void> gravity) {
        if (self.getFluidHeight(Content.METHANE_TAG) > DEEP) Methane.sink(self);
        else if (self.getFluidHeight(FabricFluids.WATER_LIKE) > DEEP || self.getFluidHeight(FabricFluids.CRUDE_OIL) > DEEP) this.setUnderwaterMovement();
        else gravity.call(self);
    }
}
