package de.spacers.fabric.mixin;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import de.spacers.platform.BodyPart;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

/** A spectator who clicks a part looks through the creature's eyes. */
@Mixin(ServerPlayer.class)
abstract class ServerPlayerMixin {
    @ModifyVariable(method = "setCamera", at = @At("HEAD"), argsOnly = true)
    private @Nullable Entity spacers$whole(@Nullable Entity camera) {
        return BodyPart.whole(camera);
    }
}
