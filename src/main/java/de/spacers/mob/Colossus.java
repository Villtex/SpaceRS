package de.spacers.mob;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.world.MagmaChamber;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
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
import net.minecraft.tags.FluidTags;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * The magma chamber colossus, boss of the big volcano (docs/planeten/mars-kreaturen.md): a slow golem of Mars rock with
 * glowing cracks, three phases by health.
 * <ol>
 * <li>Rumble (100-60 %): throws glowing rocks, stamps (a shock wave that throws players back).</li>
 * <li>Rising lava (60-30 %): the lava fills the chamber in two steps, up to just under the pillar heads; it sinks
 * again when the phase ends.</li>
 * <li>Eruption (30-0 %): lava fountains burst from marked spots (2 s warning), magma falls from the roof; it takes
 * double damage and sets on fire whoever touches it.</li>
 * </ol>
 * Never leaves the chamber; only hits from inside count, at most 20 a hit; heals with no player inside. On death the
 * chamber rock turns into smooth basalt. Called by the magma altar (MagmaAltarBlock) in the chamber's centre.
 */
public class Colossus extends Monster implements GeoEntity {
    static final float HEALTH = 300, MAX_HIT = 20, LAVA_PHASE = 0.6f, ERUPTION = 0.3f;
    static final int HEAL_AFTER = 100, THROW_EVERY = 70, STAMP_EVERY = 120, STAMP_WINDUP = 16;
    static final double STAMP_RANGE = 7;
    /** Rising lava: a rumbling warning, then a step at each of these phase ticks (to y = floor, floor + 1). */
    static final int[] LAVA_STEPS = {60, 200};
    static final int LAVA_WARN = 40;
    /** Eruption: fountains every FOUNTAIN_EVERY ticks with FOUNTAIN_WARN ticks of warning; magma from the roof. */
    static final int FOUNTAIN_EVERY = 50, FOUNTAIN_WARN = 40, ROOF_EVERY = 25;
    private static final EntityDataAccessor<Byte> PHASE = SynchedEntityData.defineId(Colossus.class, EntityDataSerializers.BYTE);
    private static final RawAnimation STAMP = RawAnimation.begin().thenPlay("attack.stamp");
    private static final RawAnimation THROW = RawAnimation.begin().thenPlay("attack.throw");
    private static final RawAnimation ROAR = RawAnimation.begin().thenPlay("misc.roar");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.RED,
            BossEvent.BossBarOverlay.NOTCHED_10);
    /** The altar block: centre of the chamber floor (MagmaChamber coordinates). */
    BlockPos home;
    int phaseTicks, lonely, stampAt = -1;
    /** Raised lava level: -1 none, 0 at the floor, 1 a block above it. */
    int lava = -1;
    private int resumeTicks;
    /** Fountains waiting to burst: x, z, tick of bursting. */
    private final List<int[]> fountains = new ArrayList<>();

    public Colossus(EntityType<? extends Colossus> type, Level level) {
        super(type, level);
        this.xpReward = 150;
        this.setPersistenceRequired();
        this.setPathfindingMalus(PathType.LAVA, 0);
        this.setPathfindingMalus(PathType.FIRE, 0);
        this.setPathfindingMalus(PathType.FIRE_IN_NEIGHBOR, 0);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.ATTACK_DAMAGE, 12)
                .add(Attributes.ATTACK_KNOCKBACK, 1.5).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ARMOR, 6).add(Attributes.FOLLOW_RANGE, 40).add(Attributes.STEP_HEIGHT, 1.1);
    }

    /** Calls the colossus at the altar (first visit or an olivine offering); it rises beside the altar. */
    public static void summon(ServerLevel level, BlockPos altar) {
        Colossus c = Content.COLOSSUS.get().create(level, EntitySpawnReason.TRIGGERED);
        if (c == null) return;
        c.home = altar.immutable();
        c.snapTo(altar.getX() + 0.5, altar.getY(), altar.getZ() - 4.5, 0, 0);
        level.addFreshEntity(c);
        c.triggerAnim("action", "roar");
        level.playSound(null, altar, SoundEvents.RAVAGER_ROAR, SoundSource.HOSTILE, 4, 0.5f);
        level.sendParticles(ParticleTypes.LAVA, c.getX(), c.getY() + 1, c.getZ(), 40, 1.5, 1, 1.5, 0);
        level.sendParticles(ParticleTypes.LARGE_SMOKE, c.getX(), c.getY() + 2, c.getZ(), 30, 1.5, 2, 1.5, 0.02);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 16));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, false, (e, level) -> this.inArena(e)));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PHASE, (byte) 1);
    }

    public int getPhase() {
        return this.entityData.get(PHASE);
    }

    static int phaseFor(float health, float max) {
        float f = health / max;
        return f > LAVA_PHASE ? 1 : f > ERUPTION ? 2 : 3;
    }

    int floor() {
        return this.home == null ? this.getBlockY() : this.home.getY();
    }

    boolean inArena(Entity e) {
        if (this.home == null) return true;
        return MagmaChamber.inArena(e.getX() - this.home.getX() - 0.5, e.getY() - this.floor(), e.getZ() - this.home.getZ() - 0.5);
    }

    List<ServerPlayer> players(ServerLevel level) {
        return level.getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(48), p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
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
        this.lonely = players.isEmpty() ? this.lonely + 1 : 0;
        if (this.lonely > HEAL_AFTER) {
            if (this.tickCount % 20 == 0) this.heal(2);
            this.setTarget(null);
        }
        if (this.getTarget() != null && !this.inArena(this.getTarget())) this.setTarget(null);
        this.leash();

        int phase = phaseFor(this.getHealth(), this.getMaxHealth());
        if (phase != this.getPhase()) this.enterPhase(level, phase);
        this.phaseTicks++;
        if (this.lonely > HEAL_AFTER) {
            if (this.lava >= 0) this.setLava(level, -1);
            this.phaseTicks = 0; // the phase starts over, with its warnings, when someone comes back
            return;
        }
        LivingEntity target = this.getTarget();
        if (phase < 3) {
            if (target != null && this.phaseTicks % THROW_EVERY == 0 && this.distanceTo(target) > 5 && this.hasLineOfSight(target)) this.throwRock(level, target);
            this.stamp(level, players);
        }
        if (phase == 2) this.riseLava(level);
        if (phase == 3) this.erupt(level, players);
    }

    /** Stays in the chamber: walks back from its edge, and is put back if pushed or pulled out. */
    private void leash() {
        double dx = this.getX() - this.home.getX() - 0.5, dz = this.getZ() - this.home.getZ() - 0.5;
        double d = Math.hypot(dx, dz), dy = this.getY() - this.floor();
        if (d > MagmaChamber.DOME_R + 2 || dy > 4 || dy < -3) {
            this.snapTo(this.home.getX() + 0.5, this.floor(), this.home.getZ() + 0.5, this.getYRot(), 0);
            this.getNavigation().stop();
        } else if (d > MagmaChamber.DOME_R - 5 && (this.getTarget() == null || !this.inArena(this.getTarget()))) {
            this.getNavigation().moveTo(this.home.getX() + 0.5, this.floor(), this.home.getZ() + 0.5, 1);
        }
    }

    private void enterPhase(ServerLevel level, int phase) {
        this.entityData.set(PHASE, (byte) phase);
        this.phaseTicks = this.resumeTicks;
        this.resumeTicks = 0;
        this.fountains.clear();
        if (phase != 2 && this.lava >= 0) this.setLava(level, -1);
        if (phase > 1) {
            this.triggerAnim("action", "roar");
            level.playSound(null, this.home, SoundEvents.RAVAGER_ROAR, SoundSource.HOSTILE, 5, phase == 3 ? 0.4f : 0.6f);
        }
    }

    /** A glowing rock lobbed at the target (Ember: sets on fire for a moment). */
    private void throwRock(ServerLevel level, LivingEntity target) {
        this.triggerAnim("action", "throw");
        Ember e = new Ember(level, this);
        e.setPos(this.getX(), this.getY() + 4.5, this.getZ());
        double dx = target.getX() - e.getX(), dz = target.getZ() - e.getZ(), dy = target.getY(0.5) - e.getY();
        e.shoot(dx, dy + Math.hypot(dx, dz) * 0.2, dz, 1.1f, 4);
        level.addFreshEntity(e);
        this.playSound(SoundEvents.BLAZE_SHOOT, 2, 0.5f);
    }

    /** Raises a foot when a player is close; STAMP_WINDUP ticks later the shock wave throws everyone near back. */
    private void stamp(ServerLevel level, List<ServerPlayer> players) {
        if (this.stampAt < 0) {
            if (this.phaseTicks % STAMP_EVERY == STAMP_EVERY / 2 && players.stream().anyMatch(p -> this.distanceTo(p) < STAMP_RANGE)) {
                this.stampAt = this.phaseTicks + STAMP_WINDUP;
                this.triggerAnim("action", "stamp");
            }
            return;
        }
        if (this.phaseTicks < this.stampAt) return;
        this.stampAt = -1;
        level.playSound(null, this.blockPosition(), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 2, 0.5f);
        for (int r = 1; r <= (int) STAMP_RANGE; r += 2) this.ring(level, this.position().add(0, 0.2, 0), r, ParticleTypes.DUST_PLUME, 8 * r);
        for (ServerPlayer p : players) {
            Vec3 away = p.position().subtract(this.position());
            if (away.horizontalDistance() > STAMP_RANGE || !p.onGround()) continue; // jump to dodge
            p.hurtServer(level, this.damageSources().mobAttack(this), 5);
            Vec3 push = new Vec3(away.x, 0, away.z).normalize().scale(1.6);
            p.push(push.x, 0.5, push.z);
            p.syncVelocity = true;
        }
    }

    /** Phase 2: warning rumble, then the lava rises a step; it stays until the phase ends. */
    private void riseLava(ServerLevel level) {
        for (int i = 0; i < LAVA_STEPS.length; i++) {
            int dt = this.phaseTicks - LAVA_STEPS[i];
            if (dt == -LAVA_WARN) level.playSound(null, this.home, SoundEvents.WARDEN_ROAR, SoundSource.HOSTILE, 4, 0.5f);
            if (dt > -LAVA_WARN && dt < 0 && dt % 4 == 0) this.ring(level, Vec3.atBottomCenterOf(this.home).add(0, i, 0), 16, ParticleTypes.LAVA, 24);
            if (dt == 0 && this.lava < i) this.setLava(level, i);
        }
    }

    /** Fills (or empties) the chamber's air with lava up to floor + level; level -1 drains all raised lava. */
    void setLava(ServerLevel level, int to) {
        int f = this.floor(), r = (int) MagmaChamber.DOME_R + 1;
        BlockState lavaBlock = Blocks.LAVA.defaultBlockState(), air = Blocks.AIR.defaultBlockState();
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int y = f; y <= f + 1; y++) {
            boolean fill = y - f <= to;
            for (int x = -r; x <= r; x++) {
                for (int z = -r; z <= r; z++) {
                    if (x * x + z * z > r * r) continue;
                    BlockState s = level.getBlockState(at.set(this.home.getX() + x, y, this.home.getZ() + z));
                    if (fill && s.isAir()) level.setBlock(at, lavaBlock, Block.UPDATE_CLIENTS);
                    else if (!fill && s.getFluidState().is(FluidTags.LAVA)) level.setBlock(at, air, Block.UPDATE_ALL);
                }
            }
        }
        this.lava = to;
        level.playSound(null, this.home, to >= 0 ? SoundEvents.BUCKET_EMPTY_LAVA : SoundEvents.LAVA_EXTINGUISH, SoundSource.HOSTILE, 4, 0.5f);
    }

    /** Phase 3: lava fountains at marked spots (one under a player) and magma falling from the roof. */
    private void erupt(ServerLevel level, List<ServerPlayer> players) {
        int f = this.floor();
        if (this.phaseTicks % FOUNTAIN_EVERY == 0 && !players.isEmpty()) {
            ServerPlayer p = players.get(this.random.nextInt(players.size()));
            this.fountains.add(new int[] {p.getBlockX(), p.getBlockZ(), this.phaseTicks + FOUNTAIN_WARN});
            for (int i = 0; i < 2; i++) {
                double a = this.random.nextDouble() * 2 * Math.PI, d = 3 + this.random.nextDouble() * 15;
                this.fountains.add(new int[] {this.home.getX() + (int) (Math.cos(a) * d), this.home.getZ() + (int) (Math.sin(a) * d), this.phaseTicks + FOUNTAIN_WARN});
            }
            level.playSound(null, this.home, SoundEvents.LAVA_AMBIENT, SoundSource.HOSTILE, 4, 0.6f);
        }
        for (var it = this.fountains.iterator(); it.hasNext();) {
            int[] s = it.next();
            int dt = this.phaseTicks - s[2];
            if (dt < 0) { // warning: smoke and glowing embers where it will burst
                if (dt % 3 == 0) {
                    level.sendParticles(ParticleTypes.LARGE_SMOKE, s[0] + 0.5, f + 0.2, s[1] + 0.5, 3, 0.4, 0.1, 0.4, 0.01);
                    level.sendParticles(ParticleTypes.SMALL_FLAME, s[0] + 0.5, f + 0.1, s[1] + 0.5, 4, 0.5, 0, 0.5, 0.01);
                }
            } else if (dt < 12) {
                if (dt == 0) level.playSound(null, s[0], f, s[1], SoundEvents.LAVA_POP, SoundSource.HOSTILE, 3, 0.5f);
                level.sendParticles(ParticleTypes.LAVA, s[0] + 0.5, f + 0.5, s[1] + 0.5, 6, 0.3, 1.5, 0.3, 0);
                level.sendParticles(ParticleTypes.FLAME, s[0] + 0.5, f + 3, s[1] + 0.5, 12, 0.3, 3, 0.3, 0.05);
                for (ServerPlayer p : players) {
                    if (Math.hypot(p.getX() - s[0] - 0.5, p.getZ() - s[1] - 0.5) < 1.6 && p.getY() < f + 6) {
                        if (p.hurtServer(level, this.damageSources().mobAttack(this), 8)) p.igniteForSeconds(5);
                        p.push(0, 0.6, 0);
                        p.syncVelocity = true;
                    }
                }
            } else {
                it.remove();
            }
        }
        if (this.phaseTicks % ROOF_EVERY == 0 && !players.isEmpty()) {
            ServerPlayer p = players.get(this.random.nextInt(players.size()));
            double x = p.getX() + this.random.nextGaussian() * 3, z = p.getZ() + this.random.nextGaussian() * 3;
            double d = Math.hypot(x - this.home.getX() - 0.5, z - this.home.getZ() - 0.5);
            if (d < MagmaChamber.DOME_R - 2) {
                double roof = f + MagmaChamber.DOME_H * Math.sqrt(1 - d * d / (MagmaChamber.DOME_R * MagmaChamber.DOME_R)) - 1.5;
                Ember e = new Ember(level, this);
                e.setPos(x, roof, z);
                e.setDeltaMovement(0, -0.4, 0);
                level.addFreshEntity(e);
                level.sendParticles(ParticleTypes.FALLING_LAVA, x, roof, z, 6, 0.3, 0, 0.3, 0);
            }
        }
    }

    private void ring(ServerLevel level, Vec3 c, double r, SimpleParticleType type, int n) {
        for (int i = 0; i < n; i++) {
            double a = 2 * Math.PI * i / n;
            level.sendParticles(type, c.x + Math.cos(a) * r, c.y, c.z + Math.sin(a) * r, 1, 0, 0, 0, 0);
        }
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        boolean hit = super.doHurtTarget(level, target);
        if (hit && this.getPhase() == 3) target.igniteForSeconds(4);
        return hit;
    }

    @Override
    public void playerTouch(Player player) {
        if (this.getPhase() == 3 && !player.isCreative()) player.igniteForSeconds(3);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurtServer(level, source, amount);
        if (source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.FALL) || source.is(DamageTypeTags.IS_FIRE)) return false;
        Entity attacker = source.getEntity();
        if (attacker == this || attacker instanceof Ember || attacker != null && !this.inArena(attacker)) return false;
        if (attacker == null && source.getDirectEntity() == null) return false; // no traps, no cactus, no lava from outside
        float hit = Math.min(amount, MAX_HIT);
        return super.hurtServer(level, source, this.getPhase() == 3 ? hit * 2 : hit);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (!(this.level() instanceof ServerLevel level) || this.home == null) return;
        if (this.lava >= 0) this.setLava(level, -1);
        // the chamber is open now: its rock can be mined
        BlockState basalt = Blocks.SMOOTH_BASALT.defaultBlockState();
        int r = (int) (MagmaChamber.DOME_R + MagmaChamber.SHELL) + 1;
        for (BlockPos b : BlockPos.betweenClosed(this.home.offset(-r, -5, -r), this.home.offset(r, (int) (MagmaChamber.DOME_H + MagmaChamber.SHELL) + 1, r))) {
            if (level.getBlockState(b).is(Content.CHAMBER_ROCK.get())) level.setBlock(b, basalt, Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() || !this.isAlive()) return;
        // the cracks smoke, spit sparks and, later in the fight, drip lava
        int phase = this.getPhase();
        double a = this.getYRot() * Math.PI / 180;
        for (int i = 0; i < phase; i++) {
            double h = 1 + this.random.nextDouble() * 3.5, s = (this.random.nextDouble() - 0.5) * 2.2;
            double x = this.getX() + Math.cos(a) * s, z = this.getZ() + Math.sin(a) * s;
            if (this.random.nextInt(4) == 0) this.level().addParticle(ParticleTypes.SMOKE, x, this.getY() + h, z, 0, 0.03, 0);
            if (this.random.nextInt(6 - 2 * phase + 2) == 0) this.level().addParticle(ParticleTypes.SMALL_FLAME, x, this.getY() + h, z, 0, 0.02, 0);
            if (phase >= 2 && this.random.nextInt(10) == 0) this.level().addParticle(ParticleTypes.DRIPPING_LAVA, x, this.getY() + h, z, 0, 0, 0);
            if (phase == 3 && this.random.nextInt(8) == 0) this.level().addParticle(ParticleTypes.LAVA, x, this.getY() + h, z, 0, 0, 0);
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        // gone without dying (peaceful, /kill aside): drain the raised lava; unloading keeps it, the save has the level
        if (!reason.shouldSave() && this.lava >= 0 && this.level() instanceof ServerLevel level) this.setLava(level, -1);
        super.remove(reason);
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
        out.putInt("lava", this.lava);
        out.putInt("phase_ticks", this.getPhase() == 1 ? 0 : this.phaseTicks);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.home = in.read("home", BlockPos.CODEC).orElse(null);
        this.lava = in.getIntOr("lava", -1);
        this.resumeTicks = in.getIntOr("phase_ticks", 0);
        // phases 2 and 3 are entered again on the next tick (enterPhase), so the synced phase starts at 1
        this.entityData.set(PHASE, (byte) 1);
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.LAVA_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.BASALT_BREAK;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.IRON_GOLEM_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.IRON_GOLEM_STEP, 1.5f, 0.5f);
    }

    @Override
    public float getVoicePitch() {
        return 0.5f;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(DefaultAnimations.genericWalkIdleController());
        controllers.add(new AnimationController<>("action", 2, test -> com.geckolib.animation.object.PlayState.STOP)
                .triggerableAnim("stamp", STAMP).triggerableAnim("throw", THROW).triggerableAnim("roar", ROAR));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
