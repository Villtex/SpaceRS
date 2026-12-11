package de.spacers.mob;

import de.spacers.Content;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** A lump of glowing ash spat by the ash spitter: 3 damage, and where it bursts a cloud that slows and blinds. */
public class AshClump extends ThrowableItemProjectile {
    static final float DAMAGE = 3;
    static final double CLOUD = 2.5;
    static final int SLOW_TICKS = 60, BLIND_TICKS = 25, LIFETIME = 200;

    public AshClump(EntityType<? extends AshClump> type, Level level) {
        super(type, level);
    }

    public AshClump(Level level, LivingEntity owner) {
        super(Content.ASH_CLUMP.get(), owner, level, new ItemStack(Content.BRIGHT_ASH.get()));
    }

    @Override
    protected Item getDefaultItem() {
        return Content.BRIGHT_ASH.get().asItem();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + 0.1, this.getZ(), 0, 0.01, 0);
            if (this.random.nextInt(3) == 0) this.level().addParticle(ParticleTypes.SMALL_FLAME, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
        } else if (this.tickCount > LIFETIME) {
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        if (!(this.level() instanceof ServerLevel level) || hit.getEntity() instanceof MercuryMob.Spitter) return;
        LivingEntity owner = this.getOwner() instanceof LivingEntity l ? l : null;
        hit.getEntity().hurtServer(level, this.damageSources().mobProjectile(this, owner), DAMAGE);
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (!(this.level() instanceof ServerLevel level)) return;
        for (LivingEntity living : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(CLOUD), l -> !(l instanceof MercuryMob.Spitter))) {
            living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, SLOW_TICKS, 1), this);
            living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, BLIND_TICKS), this);
        }
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.BRIGHT_ASH.get().defaultBlockState()), this.getX(), this.getY(), this.getZ(),
                40, 1, 0.5, 1, 0.1);
        level.sendParticles(ParticleTypes.WHITE_ASH, this.getX(), this.getY() + 0.5, this.getZ(), 40, 1.2, 0.8, 1.2, 0.02);
        level.sendParticles(ParticleTypes.LARGE_SMOKE, this.getX(), this.getY() + 0.3, this.getZ(), 6, 0.6, 0.3, 0.6, 0.01);
        this.playSound(SoundEvents.SAND_BREAK, 1.2f, 0.6f);
        this.discard();
    }
}
