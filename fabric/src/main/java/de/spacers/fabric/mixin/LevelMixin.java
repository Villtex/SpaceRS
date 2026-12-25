package de.spacers.fabric.mixin;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import de.spacers.fabric.PartLevel;
import de.spacers.platform.BodyPart;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;

/** Whoever looks for entities finds the {@link BodyPart}s too. */
@Mixin(Level.class)
abstract class LevelMixin implements PartLevel {
    @Unique
    private final Map<Integer, BodyPart<?>> spacers$parts = new Int2ObjectOpenHashMap<>();

    @Override
    public Map<Integer, BodyPart<?>> spacers$parts() {
        return spacers$parts;
    }

    @Inject(method = "getEntities(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;", at = @At("RETURN"))
    private void spacers$parts(Entity except, AABB box, Predicate<? super Entity> selector, CallbackInfoReturnable<List<Entity>> cir) {
        for (BodyPart<?> p : spacers$parts.values())
            if (p != except && p.getParent() != except && box.intersects(p.getBoundingBox()) && selector.test(p)) cir.getReturnValue().add(p);
    }

    @Inject(method = "getEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;Ljava/util/List;I)V", at = @At("RETURN"))
    private <T extends Entity> void spacers$parts(EntityTypeTest<Entity, T> type, AABB box, Predicate<? super T> selector, List<? super T> found, int max, CallbackInfo ci) {
        for (BodyPart<?> p : spacers$parts.values()) {
            if (found.size() >= max) return;
            T t = box.intersects(p.getBoundingBox()) ? type.tryCast(p) : null;
            if (t != null && selector.test(t)) found.add(t);
        }
    }

    @ModifyReturnValue(method = "hasEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Z", at = @At("RETURN"))
    private <T extends Entity> boolean spacers$anyPart(boolean found, EntityTypeTest<Entity, T> type, AABB box, Predicate<? super T> selector) {
        if (found) return true;
        for (BodyPart<?> p : spacers$parts.values()) {
            T t = box.intersects(p.getBoundingBox()) ? type.tryCast(p) : null;
            if (t != null && selector.test(t)) return true;
        }
        return false;
    }
}
