package de.spacers.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import de.spacers.life.Air;
import de.spacers.platform.Hooks;
import net.fabricmc.fabric.api.registry.fluid.EntityFluidInteractionRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;

/**
 * Breathing ({@link Hooks#breathe}), for which Fabric has no event. Where our rules agree with the game it goes on by itself; else its
 * branch for those under water refills the air ({@code REFILLS}), or its branch for those in the air leaves it alone ({@code LOSES}).
 */
@Mixin(LivingEntity.class)
abstract class LivingEntityMixin {
    @Unique
    private static final byte AGREES = 0, REFILLS = 1, LOSES = 2;
    /** The game's damage for one that drowns. */
    @Unique
    private static final float DROWNING = 2;
    @Unique
    private byte spacers$air;

    @Shadow
    protected abstract boolean shouldTakeDrowningDamage();

    @Inject(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;isEyeInFluid(Lnet/minecraft/tags/TagKey;)Z"))
    private void spacers$breathe(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        ServerLevel level = (ServerLevel) self.level();
        boolean drowns = spacers$eyesInFluid(self) && !level.getBlockState(BlockPos.containing(self.getX(), self.getEyeY(), self.getZ())).is(Blocks.BUBBLE_COLUMN)
                && !self.canBreatheUnderwater() && !MobEffectUtil.hasWaterBreathing(self) && !(self instanceof Player p && p.getAbilities().invulnerable);
        Hooks.Breath breath = new Hooks.Breath(self, !drowns, 1);
        Hooks.breathe(breath);
        spacers$air = breath.canBreathe == !drowns ? AGREES : breath.canBreathe ? REFILLS : LOSES;
        if (spacers$air != LOSES) return;
        self.setAirSupply(self.getAirSupply() - breath.airLoss);
        if (!this.shouldTakeDrowningDamage()) return;
        self.setAirSupply(0);
        if (!Air.onDrown(self, DROWNING)) self.hurtServer(level, self.damageSources().drown(), DROWNING);
    }

    /** As the game and Fabric API see it: in water, or in another fluid one drowns in. */
    @Unique
    private static boolean spacers$eyesInFluid(LivingEntity self) {
        return self.isEyeInFluid(FluidTags.WATER) || EntityFluidInteractionRegistry.getCustomInteractableFluids().stream()
                .anyMatch(tag -> self.isEyeInFluid(tag) && EntityFluidInteractionRegistry.getFluidBehavior(tag).canDrownInFluid(tag, self));
    }

    @ModifyExpressionValue(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;canBreatheUnderwater()Z"))
    private boolean spacers$doesNotDrown(boolean canBreathe) {
        return canBreathe || spacers$air == REFILLS;
    }

    @ModifyExpressionValue(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/effect/MobEffectUtil;shouldEffectsRefillAirsupply(Lnet/minecraft/world/entity/LivingEntity;)Z"))
    private boolean spacers$refills(boolean refills) {
        return refills || spacers$air == REFILLS;
    }

    @ModifyExpressionValue(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;increaseAirSupply(I)I"))
    private int spacers$noAir(int air) {
        return spacers$air == LOSES ? ((LivingEntity) (Object) this).getAirSupply() : air;
    }

    /** In methane without air above it one suffocates as in vacuum. The third blow of the method, after walls and the world border. */
    @WrapOperation(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z", ordinal = 2))
    private boolean spacers$drown(LivingEntity self, ServerLevel level, DamageSource source, float amount, Operation<Boolean> original) {
        return Air.onDrown(self, amount) || original.call(self, level, source, amount);
    }
}
