package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.geckolib.renderer.GeoArmorRenderer;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import de.spacers.life.SuitSlot;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * GeckoLib gathers its armour render data from the entity's armour slots, not from the render state: give it the suit
 * worn over the armour, as {@code SpaceRSClient} puts it into the render state for the armour layer.
 */
@Mixin(GeoArmorRenderer.class)
abstract class GeoArmorRendererMixin {
    @WrapOperation(method = "getRelevantSlotsForRendering", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;getItemBySlot(Lnet/minecraft/world/entity/EquipmentSlot;)Lnet/minecraft/world/item/ItemStack;"))
    private static ItemStack spacers$suitOverArmour(LivingEntity entity, EquipmentSlot slot, Operation<ItemStack> original) {
        ItemStack suit = entity instanceof Player p ? SuitSlot.worn(p, slot) : ItemStack.EMPTY;
        return suit.isEmpty() ? original.call(entity, slot) : suit;
    }
}
