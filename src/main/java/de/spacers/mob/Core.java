package de.spacers.mob;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.world.SeleniteBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * "The Core", boss of the lava tube's dome (docs/planeten/mond-dungeon.md): a floating icosahedron over the dome's
 * centre, three phases by health.
 * <ol>
 * <li>Orbit (100-60 %): satellites circle it and shield it; when all are down it opens for a few seconds and takes
 * damage, then new satellites come (4, 4, 3, then 2).</li>
 * <li>Tides (60-25 %): open for good, circles through the dome; pulls all players in every 10 s and pushes away who
 * comes too close; twice lifts them for 3 s (levitation), announced by a bell and flashing floor rings.</li>
 * <li>Eclipse (25-0 %): the selenite rings go out, players get darkness, shadow shards come every 15 s; takes double
 * damage and comes after the nearest player.</li>
 * </ol>
 * Only hits from inside the dome count, at most 20 a hit; with no player in the dome it heals slowly and returns to the
 * centre. On death the dome's chamber basalt turns into mare basalt.
 */
public class Core extends Monster implements GeoEntity {
    static final float HEALTH = 300, MAX_HIT = 20, TIDES = 0.6f, ECLIPSE = 0.25f;
    /** Dome radius (LavaTubeLayout.DOME_R); the core hovers this high over the floor, lower while open (in reach). */
    static final double ARENA = 15, HOVER = 7, HOVER_OPEN = 2.5;
    /** The dome's chamber-basalt shell (LavaTube): half-ellipsoid with these radii from 2 blocks under the floor. */
    static final double SHELL_R = 16.5, SHELL_H = 21.5;
    /** Ticks after loading before core and satellites miss each other (their chunks may load one after the other). */
    static final int OPEN_TICKS = 160, HEAL_AFTER = 100, LOAD_GRACE = 40;
    /** Tides: a pull of PULL_TICKS every PULL_EVERY; lifts (warning, then levitation) at these phase ticks. */
    static final int PULL_EVERY = 200, PULL_TICKS = 40, WARN_TICKS = 40, LIFT_TICKS = 60;
    static final int[] LIFTS = {220, 820};
    /** Eclipse: shadow shards every SHADES_EVERY ticks, darkness renewed every 40. */
    static final int SHADES_EVERY = 300, MAX_SHADES = 6;
    private static final EntityDataAccessor<Boolean> OPEN = SynchedEntityData.defineId(Core.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Byte> PHASE = SynchedEntityData.defineId(Core.class, EntityDataSerializers.BYTE);
    private static final RawAnimation SPIN = RawAnimation.begin().thenLoop("spin");
    private static final RawAnimation CLOSED = RawAnimation.begin().thenLoop("closed");
    private static final RawAnimation OPENED = RawAnimation.begin().thenLoop("open");
    private static final RawAnimation DARK = RawAnimation.begin().thenLoop("eclipse");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.WHITE,
            BossEvent.BossBarOverlay.PROGRESS);
    /** Floor centre of the dome; set by the summoner, else where it first ticks. */
    BlockPos home;
    int round, openTicks, lonely, phaseTicks;
    /** Ticks into phase 2 or 3 when saved: enterPhase picks them up again after loading, so lifts do not repeat. */
    private int resumeTicks;
    /** Selenite blocks of the dome's floor rings (found on first use). */
    private List<BlockPos> rings;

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
        builder.define(PHASE, (byte) 1);
    }

    public boolean isOpen() {
        return this.entityData.get(OPEN);
    }

    public int getPhase() {
        return this.entityData.get(PHASE);
    }

    private void setOpen(boolean open) {
        if (open == this.isOpen()) return;
        this.entityData.set(OPEN, open);
        this.playSound(open ? SoundEvents.BEACON_POWER_SELECT : SoundEvents.BEACON_DEACTIVATE, 3, 0.5f);
    }

    /** The phase its health puts it in. */
    static int phaseFor(float health, float max) {
        float f = health / max;
        return f > TIDES ? 1 : f > ECLIPSE ? 2 : 3;
    }

    boolean inArena(Entity e) {
        if (this.home == null) return true;
        double dx = e.getX() - (this.home.getX() + 0.5), dz = e.getZ() - (this.home.getZ() + 0.5), dy = e.getY() - this.home.getY();
        // inside the shell, not a cylinder: a pocket dug beside the dome's top must not count
        return dy > -2 && (dx * dx + dz * dz) / (SHELL_R * SHELL_R) + (dy + 2) * (dy + 2) / (SHELL_H * SHELL_H) <= 1;
    }

    List<ServerPlayer> players(ServerLevel level) {
        return level.getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(ARENA * 2), p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
    }

    List<Satellite> satellites(ServerLevel level) {
        return level.getEntitiesOfClass(Satellite.class, this.getBoundingBox().inflate(16), s -> this.getUUID().equals(s.core));
    }

    Vec3 centre() {
        return this.getBoundingBox().getCenter();
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.home == null) this.home = this.blockPosition();
        List<ServerPlayer> players = this.players(level);
        if (this.tickCount % 10 == 0) {
            for (ServerPlayer p : new ArrayList<>(this.bar.getPlayers())) if (!players.contains(p)) this.bar.removePlayer(p);
            for (ServerPlayer p : players) this.bar.addPlayer(p);
        }
        this.bar.setProgress(this.getHealth() / this.getMaxHealth());
        // nobody in the dome: heal slowly (1 per second) and go back to the centre
        this.lonely = players.isEmpty() ? this.lonely + 1 : 0;
        if (this.lonely > HEAL_AFTER && this.tickCount % 20 == 0) this.heal(1);

        int phase = phaseFor(this.getHealth(), this.getMaxHealth());
        if (phase != this.getPhase()) this.enterPhase(level, phase);
        this.phaseTicks++;
        Vec3 floor = Vec3.atBottomCenterOf(this.home);
        Vec3 target = floor.add(0, (this.isOpen() ? HOVER_OPEN : HOVER) + Math.sin(this.tickCount * 0.05) * 0.6, 0);
        if (phase == 1) {
            this.orbit(level);
        } else if (this.lonely <= HEAL_AFTER) {
            if (phase == 2) {
                double a = this.phaseTicks * 0.015;
                target = target.add(Math.cos(a) * 6, 1, Math.sin(a) * 6);
                this.tides(level, players);
            } else {
                // come after the nearest player in the dome, but stay well inside it
                Player p = players.stream().min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
                if (p != null) {
                    Vec3 to = new Vec3(p.getX() - floor.x, 0, p.getZ() - floor.z);
                    if (to.length() > 9) to = to.normalize().scale(9);
                    target = target.add(to.x, 0, to.z);
                }
                this.eclipse(level, players);
            }
        }
        this.setDeltaMovement(target.subtract(this.position()).scale(phase == 3 ? 0.04 : 0.1));
    }

    private void enterPhase(ServerLevel level, int phase) {
        this.entityData.set(PHASE, (byte) phase);
        this.phaseTicks = this.resumeTicks;
        this.resumeTicks = 0;
        if (phase == 1) {
            this.round = 0; // healed back: start over with satellites
            this.setOpen(false);
        } else {
            for (Satellite s : this.satellites(level)) s.discard();
            this.setOpen(true);
        }
        this.setRings(level, phase != 3);
        if (phase == 3) level.playSound(null, this.home, SoundEvents.BEACON_DEACTIVATE, SoundSource.HOSTILE, 6, 0.3f);
    }

    /** Phase 1: satellites shield it; when all are down it opens for OPEN_TICKS, then new ones come. */
    private void orbit(ServerLevel level) {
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

    /** Phase 2: tidal pull with contracting rings, and two lifts announced by a bell and flashing floor rings. */
    private void tides(ServerLevel level, List<ServerPlayer> players) {
        int t = this.phaseTicks % PULL_EVERY;
        if (t >= PULL_EVERY - PULL_TICKS) {
            double r = 2 + 12.0 * (PULL_EVERY - t) / PULL_TICKS;
            if (t % 4 == 0) this.ring(level, this.centre(), r, ParticleTypes.REVERSE_PORTAL, 48);
            for (ServerPlayer p : players) {
                Vec3 to = this.centre().subtract(p.getEyePosition());
                if (to.length() < 4.5) {
                    if (t % 10 == 0) p.push(to.normalize().scale(-1.6).add(0, 0.4, 0)); // too close: pushed away
                } else {
                    p.push(to.normalize().scale(0.06));
                }
                p.syncVelocity = true; // players move themselves: without this the server-side push never reaches them
            }
        }
        for (int lift : LIFTS) {
            int dt = this.phaseTicks - lift;
            if (dt == 0) level.playSound(null, this.home, SoundEvents.BELL_BLOCK, SoundSource.HOSTILE, 4, 0.6f);
            if (dt >= 0 && dt < WARN_TICKS && dt % 5 == 0) {
                for (BlockPos b : this.rings(level)) level.sendParticles(ParticleTypes.GLOW, b.getX() + 0.5, b.getY() + 1.1, b.getZ() + 0.5, 1, 0.2, 0, 0.2, 0);
            }
            if (dt == WARN_TICKS) {
                for (ServerPlayer p : players) p.addEffect(new MobEffectInstance(MobEffects.LEVITATION, LIFT_TICKS, 1), this);
            }
        }
    }

    /** Phase 3: darkness for everyone in the dome and shadow shards every SHADES_EVERY ticks. */
    private void eclipse(ServerLevel level, List<ServerPlayer> players) {
        if (this.phaseTicks % 40 == 1) {
            for (ServerPlayer p : players) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, false, false), this);
        }
        if (this.phaseTicks % SHADES_EVERY == 60 && !players.isEmpty()) {
            int alive = level.getEntitiesOfClass(DungeonMob.Shade.class, this.getBoundingBox().inflate(ARENA * 2), this::inArena).size();
            int n = Math.min(3 + this.random.nextInt(2), MAX_SHADES - alive);
            for (int i = 0; i < n; i++) {
                DungeonMob.Shade s = Content.SHADOW_SHARD.get().create(level, EntitySpawnReason.MOB_SUMMONED);
                if (s == null) continue;
                double a = this.random.nextDouble() * 2 * Math.PI, r = 4 + this.random.nextDouble() * 5;
                s.snapTo(this.home.getX() + 0.5 + Math.cos(a) * r, this.home.getY() + 0.1, this.home.getZ() + 0.5 + Math.sin(a) * r);
                level.addFreshEntity(s);
                level.sendParticles(ParticleTypes.SQUID_INK, s.getX(), s.getY() + 0.4, s.getZ(), 12, 0.2, 0.3, 0.2, 0.02);
            }
        }
    }

    /** A horizontal ring of particles. */
    private void ring(ServerLevel level, Vec3 c, double r, net.minecraft.core.particles.SimpleParticleType type, int n) {
        for (int i = 0; i < n; i++) {
            double a = 2 * Math.PI * i / n;
            level.sendParticles(type, c.x + Math.cos(a) * r, c.y, c.z + Math.sin(a) * r, 1, 0, 0, 0, 0);
        }
    }

    /** The selenite of the dome's floor rings (LavaTube rings at radius 6 and 11, one below the floor). */
    private List<BlockPos> rings(ServerLevel level) {
        if (this.rings == null) {
            this.rings = new ArrayList<>();
            for (BlockPos b : BlockPos.betweenClosed(this.home.offset(-12, -1, -12), this.home.offset(12, -1, 12))) {
                if (level.getBlockState(b).getBlock() instanceof SeleniteBlock) this.rings.add(b.immutable());
            }
        }
        return this.rings;
    }

    private void setRings(ServerLevel level, boolean lit) {
        for (BlockPos b : this.rings(level)) {
            BlockState s = level.getBlockState(b);
            if (s.getBlock() instanceof SeleniteBlock) level.setBlock(b, s.setValue(SeleniteBlock.LIT, lit), Block.UPDATE_ALL);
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
        float hit = Math.min(amount, MAX_HIT);
        return super.hurtServer(level, source, this.getPhase() == 3 ? hit * 2 : hit);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!(this.level() instanceof ServerLevel level) || this.home == null) return;
        for (Satellite s : this.satellites(level)) s.discard();
        for (DungeonMob.Shade s : level.getEntitiesOfClass(DungeonMob.Shade.class, this.getBoundingBox().inflate(ARENA * 2), this::inArena)) s.discard();
        this.setRings(level, true);
        // the dome is no longer sealed: its chamber basalt becomes plain mare basalt
        BlockState basalt = Content.MARE_BASALT.get().defaultBlockState();
        for (BlockPos b : BlockPos.betweenClosed(this.home.offset(-17, -3, -17), this.home.offset(17, (int) SHELL_H + 2, 17))) {
            if (level.getBlockState(b).is(Content.CHAMBER_BASALT.get())) level.setBlock(b, basalt, Block.UPDATE_CLIENTS);
        }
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
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        if (this.home != null) out.store("home", BlockPos.CODEC, this.home);
        out.putInt("round", this.round);
        out.putInt("open", this.isOpen() ? this.openTicks : 0);
        out.putInt("phase_ticks", this.getPhase() == 1 ? 0 : this.phaseTicks);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.home = in.read("home", BlockPos.CODEC).orElse(null);
        this.round = in.getIntOr("round", 0);
        this.openTicks = in.getIntOr("open", 0);
        this.resumeTicks = in.getIntOr("phase_ticks", 0);
        // phases 2 and 3 are entered again on the next tick (enterPhase), so the synced phase starts at 1
        this.entityData.set(PHASE, (byte) 1);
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
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() || this.getPhase() == 3) return; // the eclipse stays dark
        // violet sparks drift out between the plates from the heart, more while it lies open
        if (this.random.nextInt(this.isOpen() ? 1 : 3) == 0) {
            Vec3 d = new Vec3(this.random.nextGaussian(), this.random.nextGaussian(), this.random.nextGaussian()).normalize();
            Vec3 at = this.position().add(0, 2.5, 0).add(d.scale(2.6));
            this.level().addParticle(ParticleTypes.REVERSE_PORTAL, at.x, at.y, at.z, d.x * 0.05, d.y * 0.05, d.z * 0.05);
        }
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>("spin", 0, test -> test.setAndContinue(SPIN)));
        controllers.add(new AnimationController<>("plates", 10,
                test -> test.setAndContinue(this.getPhase() == 3 ? DARK : this.isOpen() ? OPENED : CLOSED)));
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
            // their shards must not wear down each other; hits only from inside the dome, like on the core
            Entity attacker = source.getEntity();
            if (attacker instanceof Satellite || attacker != null && this.core != null
                    && level.getEntity(this.core) instanceof Core c && !c.inArena(attacker)) return false;
            return super.hurtServer(level, source, amount);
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
