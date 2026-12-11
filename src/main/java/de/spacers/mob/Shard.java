package de.spacers.mob;

import de.spacers.Content;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * A slow, straight shard (light shard of the selenite wisp): 3 damage and a moment of blindness; the frost splinters of
 * the Cleopatra guardian slow instead ({@link #slowing()}).
 */
public class Shard extends ThrowableItemProjectile {
    static final float DAMAGE = 3;
    static final int BLIND_TICKS = 40, SLOW_TICKS = 60, LIFETIME = 100;
    private boolean slowing;

    public Shard(EntityType<? extends Shard> type, Level level) {
        super(type, level);
    }

    public Shard(Level level, LivingEntity owner, ItemStack look) {
        super(Content.SHARD.get(), owner, level, look);
    }

    /** Slows (Slowness II, 3 s) instead of blinding. Not saved: a reloaded splinter blinds, it is gone in 5 s anyway. */
    public Shard slowing() {
        this.slowing = true;
        return this;
    }

    @Override
    protected Item getDefaultItem() {
        return Content.SELENITE.get().asItem();
    }

    @Override
    protected double getDefaultGravity() {
        return 0;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() && this.tickCount > LIFETIME) this.discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        if (!(this.level() instanceof ServerLevel level)) return;
        LivingEntity owner = this.getOwner() instanceof LivingEntity l ? l : null;
        if (hit.getEntity().hurtServer(level, this.damageSources().mobProjectile(this, owner), DAMAGE) && hit.getEntity() instanceof LivingEntity target) {
            target.addEffect(this.slowing ? new MobEffectInstance(MobEffects.SLOWNESS, SLOW_TICKS, 1) : new MobEffectInstance(MobEffects.BLINDNESS, BLIND_TICKS), this);
        }
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (this.level() instanceof ServerLevel level) {
            level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromNonEmptyStack(this.getItem())), this.getX(), this.getY(), this.getZ(), 8, 0.1, 0.1, 0.1, 0.05);
            this.discard();
        }
    }
}
