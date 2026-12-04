package de.spacers.mob;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * "The Core", boss of the lava tube's dome (docs/planeten/mond-dungeon.md): a floating icosahedron over the dome's
 * centre. Phase 1 (orbit): satellites circle it and shield it; when all are down it opens for a few seconds and takes
 * damage, then new satellites come (4, 4, 3, then 2). Only hits from inside the dome count, at most 20 a hit; with no
 * player in the dome it heals slowly.
 */
public class Core extends Monster implements GeoEntity {
    static final float HEALTH = 300, MAX_HIT = 20;
    /** Dome radius (LavaTubeLayout.DOME_R) and height; the core hovers this high over the floor, lower while open (in reach). */
    static final double ARENA = 15, ARENA_H = 21, HOVER = 7, HOVER_OPEN = 2.5;
    /** Ticks after loading before core and satellites miss each other (their chunks may load one after the other). */
    static final int OPEN_TICKS = 160, HEAL_AFTER = 100, LOAD_GRACE = 40;
    private static final EntityDataAccessor<Boolean> OPEN = SynchedEntityData.defineId(Core.class, EntityDataSerializers.BOOLEAN);
    private static final RawAnimation SPIN = RawAnimation.begin().thenLoop("spin");
    private static final RawAnimation CLOSED = RawAnimation.begin().thenLoop("closed");
    private static final RawAnimation OPENED = RawAnimation.begin().thenLoop("open");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.WHITE,
            BossEvent.BossBarOverlay.PROGRESS);
    /** Floor centre of the dome; set by the summoner, else where it first ticks. */
    BlockPos home;
    int round, openTicks, lonely;

    public Core(EntityType<? extends Core> type, Level level) {
        super(type, level);
        this.xpReward = 100;
        this.setNoGravity(true);
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.KNOCKBACK_RESISTANCE, 1)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    /** Called by the summoner (CoreSummonerBlock) with the dome's floor centre. */
    public void setHome(BlockPos home) {
        this.home = home;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(OPEN, false);
    }

    public boolean isOpen() {
        return this.entityData.get(OPEN);
    }

    private void setOpen(boolean open) {
        this.entityData.set(OPEN, open);
        this.playSound(open ? SoundEvents.BEACON_POWER_SELECT : SoundEvents.BEACON_DEACTIVATE, 3, 0.5f);
    }

    boolean inArena(Entity e) {
        if (this.home == null) return true;
        double dx = e.getX() - (this.home.getX() + 0.5), dz = e.getZ() - (this.home.getZ() + 0.5), dy = e.getY() - this.home.getY();
        return dx * dx + dz * dz <= ARENA * ARENA && dy > -2 && dy < ARENA_H;
    }

    List<ServerPlayer> players(ServerLevel level) {
        return level.getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(ARENA * 2), p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
    }

    List<Satellite> satellites(ServerLevel level) {
        return level.getEntitiesOfClass(Satellite.class, this.getBoundingBox().inflate(16), s -> this.getUUID().equals(s.core));
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.home == null) this.home = this.blockPosition();
        // hover over the dome's centre, bobbing slowly; sink into reach while open
        Vec3 target = Vec3.atBottomCenterOf(this.home).add(0, (this.isOpen() ? HOVER_OPEN : HOVER) + Math.sin(this.tickCount * 0.05) * 0.6, 0);
        this.setDeltaMovement(target.subtract(this.position()).scale(0.1));

        List<ServerPlayer> players = this.players(level);
        if (this.tickCount % 10 == 0) {
            for (ServerPlayer p : new ArrayList<>(this.bar.getPlayers())) if (!players.contains(p)) this.bar.removePlayer(p);
            for (ServerPlayer p : players) this.bar.addPlayer(p);
        }
        this.bar.setProgress(this.getHealth() / this.getMaxHealth());
        // nobody in the dome: heal slowly (1 per second)
        this.lonely = players.isEmpty() ? this.lonely + 1 : 0;
        if (this.lonely > HEAL_AFTER && this.tickCount % 20 == 0) this.heal(1);

        if (this.isOpen()) {
            if (--this.openTicks <= 0) {
                this.setOpen(false);
                this.spawnSatellites(level);
            }
        } else if (this.tickCount > LOAD_GRACE && this.satellites(level).isEmpty()) {
            if (this.round == 0) {
                this.spawnSatellites(level);
            } else {
                this.openTicks = OPEN_TICKS;
                this.setOpen(true);
            }
        }
    }

    void spawnSatellites(ServerLevel level) {
        this.round++;
        int n = this.round <= 2 ? 4 : this.round == 3 ? 3 : 2;
        for (int i = 0; i < n; i++) {
            Satellite s = Content.SATELLITE.get().create(level, EntitySpawnReason.MOB_SUMMONED);
            if (s == null) continue;
            s.core = this.getUUID();
            s.phase = (float) (2 * Math.PI * i / n);
            s.snapTo(s.orbit(this));
            level.addFreshEntity(s);
        }
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurtServer(level, source, amount);
        if (source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.FALL)) return false;
        Entity attacker = source.getEntity();
        if (attacker instanceof Satellite || attacker != null && !this.inArena(attacker)) return false;
        if (!this.isOpen()) {
            this.playSound(SoundEvents.SHIELD_BLOCK.value(), 2, 0.6f);
            return false;
        }
        return super.hurtServer(level, source, Math.min(amount, MAX_HIT));
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (this.level() instanceof ServerLevel level) for (Satellite s : this.satellites(level)) s.discard();
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bar.removePlayer(player);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    public boolean requiresCustomPersistence() {
        return true;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        if (this.home != null) out.store("home", BlockPos.CODEC, this.home);
        out.putInt("round", this.round);
        out.putInt("open", this.isOpen() ? this.openTicks : 0);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.home = in.read("home", BlockPos.CODEC).orElse(null);
        this.round = in.getIntOr("round", 0);
        this.openTicks = in.getIntOr("open", 0);
        this.entityData.set(OPEN, this.openTicks > 0);
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.BEACON_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.AMETHYST_BLOCK_HIT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.BEACON_DEACTIVATE;
    }

    @Override
    public float getVoicePitch() {
        return 0.5f; // a deep hum
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>("spin", 0, test -> test.setAndContinue(SPIN)));
        controllers.add(new AnimationController<>("plates", 10, test -> test.setAndContinue(this.isOpen() ? OPENED : CLOSED)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    /** Small octahedron circling the core; shields it while alive and throws slow regolith shards. */
    public static class Satellite extends Monster implements GeoEntity {
        static final double RADIUS = 7, SPEED = 0.03, RANGE = 24;
        static final int SHOOT_EVERY = 70;
        private static final RawAnimation SPIN = RawAnimation.begin().thenLoop("spin");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        UUID core;
        float phase;

        public Satellite(EntityType<? extends Satellite> type, Level level) {
            super(type, level);
            this.xpReward = 3;
            this.setNoGravity(true);
            this.setPersistenceRequired();
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 20).add(Attributes.KNOCKBACK_RESISTANCE, 1);
        }

        /** Its place on the orbit around the core at this tick: low over the floor, in reach of a sword. */
        Vec3 orbit(Core c) {
            double a = this.phase + c.tickCount * SPEED;
            double y = (c.home != null ? c.home.getY() : c.getY()) + 2 + Math.sin(2 * a) * 0.8;
            return new Vec3(c.getX() + Math.cos(a) * RADIUS, y, c.getZ() + Math.sin(a) * RADIUS);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            Core c = this.core == null ? null : level.getEntity(this.core) instanceof Core k ? k : null;
            if (c == null || !c.isAlive()) {
                if (this.core == null || c != null || this.tickCount > LOAD_GRACE * 2) this.discard();
                return;
            }
            this.setDeltaMovement(this.orbit(c).subtract(this.position()));
            if ((this.tickCount + this.getId() * 17) % SHOOT_EVERY != 0) return;
            Player target = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), RANGE,
                    p -> !p.isSpectator() && !((Player) p).isCreative() && c.inArena(p) && this.hasLineOfSight(p));
            if (target == null) return;
            Shard shard = new Shard(level, this, new ItemStack(Content.REGOLITH.get()));
            shard.shoot(target.getX() - this.getX(), target.getY(0.5) - shard.getY(), target.getZ() - this.getZ(), 0.5f, 3);
            level.addFreshEntity(shard);
            this.playSound(SoundEvents.SAND_BREAK, 1, 0.6f);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            // their shards must not wear down each other
            return !(source.getEntity() instanceof Satellite) && super.hurtServer(level, source, amount);
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public boolean requiresCustomPersistence() {
            return true;
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            if (this.core != null) out.store("core", UUIDUtil.CODEC, this.core);
            out.putFloat("phase", this.phase);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.core = in.read("core", UUIDUtil.CODEC).orElse(null);
            this.phase = in.getFloatOr("phase", 0);
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.AMETHYST_BLOCK_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.AMETHYST_CLUSTER_BREAK;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<>("spin", 0, test -> test.setAndContinue(SPIN)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }
    }
}
