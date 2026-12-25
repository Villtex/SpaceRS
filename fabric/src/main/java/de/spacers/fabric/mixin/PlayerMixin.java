package de.spacers.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import de.spacers.platform.BodyPart;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/** A weapon that hits a part wears out and does what it does to the whole creature. */
@Mixin(Player.class)
abstract class PlayerMixin {
    @ModifyVariable(method = "itemAttackInteraction", at = @At(value = "STORE", ordinal = 0), name = "hurtTarget")
    private Entity spacers$whole(Entity target) {
        return BodyPart.whole(target);
    }
}
