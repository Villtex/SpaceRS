package de.spacers.fabric.mixin;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import de.spacers.fabric.PartLevel;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

/** Clients name the part they hit or click by its id. */
@Mixin(ServerLevel.class)
abstract class ServerLevelMixin {
    @ModifyReturnValue(method = "getEntityOrPart", at = @At("RETURN"))
    private @Nullable Entity spacers$part(@Nullable Entity found, int id) {
        return found != null ? found : PartLevel.of((ServerLevel) (Object) this).get(id);
    }
}
