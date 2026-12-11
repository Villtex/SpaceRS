package de.spacers.mob;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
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
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * The Cleopatra guardian, boss of the Cleopatra crater on Maxwell Montes (docs/planeten/venus-kreaturen.md): a giant
 * mantis of metal frost lying folded in the crater's level inner basin until a player offers tellurium at the altar
 * (CleopatraAltarBlock). Three phases by health.
 * <ol>
 * <li>Slam and splinters (100-60 %): hacks both scythes into the ground (a shock wave that throws players back, jump to
 * dodge), flings fans of frost splinters from its wings that slow.</li>
 * <li>Mirror armour (60-30 %): the wings fold forward into shields; arrows and other projectiles bounce off, only melee
 * hits.</li>
 * <li>Breaking floor (30-0 %): fissures open from the channel mouth (east) towards the players and fill with lava; when
 * the fight ends the lava cools to Venus basalt.</li>
 * </ol>
 * Dormant = NoAI (folded pose, cannot be hurt). Never leaves the basin; only hits from inside count, at most 20 a hit;
 * heals with no player inside.
 */
public class CleopatraGuardian extends Monster implements GeoEntity {
    static final float HEALTH = 320, MAX_HIT = 20, MIRROR = 0.6f, BREAK = 0.3f;
    /** Arena: the level inner basin around home (crater centre), and how far the altar is east of it. */
    public static final double ARENA_R = 33;
    public static final int ALTAR_OFF = 14;
    static final int HEAL_AFTER = 100, RISE_TICKS = 40, SPLINTER_EVERY = 60, SLAM_EVERY = 110, SLAM_WINDUP = 16, SPLINTERS = 5;
    static final double SLAM_RANGE = 8;
    /** Breaking floor: a fissure every FISSURE_EVERY ticks, FISSURE_WARN ticks of warning; at most MAX_LAVA blocks. */
    static final int FISSURE_EVERY = 60, FISSURE_WARN = 40, MAX_LAVA = 400;
    private static final EntityDataAccessor<Byte> PHASE = SynchedEntityData.defineId(CleopatraGuardian.class, EntityDataSerializers.BYTE);
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), WALK = RawAnimation.begin().thenLoop("move.walk"),
            DORMANT = RawAnimation.begin().thenLoop("misc.dormant"), ARMOR = RawAnimation.begin().thenLoop("armor.on");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.BLUE,
            BossEvent.BossBarOverlay.NOTCHED_10);
    /** Crater centre on the basin floor (y = floor, the first air above the ground). */
    BlockPos home;
    int phaseTicks, lonely, slamAt = -1, rise;
    /** Floor blocks turned to lava in phase 3 (cooled to basalt when the fight ends). */
    final List<BlockPos> lava = new ArrayList<>();
    /** Fissures waiting to open: their blocks and the tick of opening. */
    private final List<Fissure> fissures = new ArrayList<>();

    record Fissure(List<BlockPos> blocks, int at) {}

    public CleopatraGuardian(EntityType<? extends CleopatraGuardian> type, Level level) {
        super(type, level);
        this.xpReward = 160;
        this.setPersistenceRequired();
        this.setPathfindingMalus(PathType.LAVA, 0);
        this.setPathfindingMalus(PathType.FIRE, 0);
        this.setPathfindingMalus(PathType.FIRE_IN_NEIGHBOR, 0);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.ATTACK_DAMAGE, 10)
                .add(Attributes.ATTACK_KNOCKBACK, 1.2).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ARMOR, 8).add(Attributes.FOLLOW_RANGE, 40).add(Attributes.STEP_HEIGHT, 1.1);
    }

    /** A dormant guardian folded at the crater centre (world generation): wakes only through the altar. */
    public static CleopatraGuardian dormant(ServerLevel level, BlockPos centre, EntitySpawnReason reason) {
        CleopatraGuardian g = Content.CLEOPATRA_GUARDIAN.get().create(level, reason);
        if (g == null) return null;
        g.home = centre.immutable();
        g.snapTo(centre.getX() + 0.5, centre.getY(), centre.getZ() + 0.5, -90, 0); // facing east, towards the altar
        g.setNoAi(true);
        return g;
    }

    /** The altar's call: wakes the one lying folded, or, after it has fallen, lets a new one rise at the centre. */
    public static void call(ServerLevel level, BlockPos centre, CleopatraGuardian sleeping) {
        CleopatraGuardian g = sleeping;
        if (g == null) {
            g = dormant(level, centre, EntitySpawnReason.TRIGGERED);
            if (g == null) return;
            level.addFreshEntity(g);
        }
        g.wake(level);
    }

    public boolean isDormant() {
        return this.isNoAi();
    }

    void wake(ServerLevel level) {
        this.setNoAi(false);
        this.rise = RISE_TICKS;
        this.triggerAnim("action", "rise");
        level.playSound(null, this.blockPosition(), SoundEvents.AMETHYST_BLOCK_RESONATE, SoundSource.HOSTILE, 4, 0.5f);
        level.playSound(null, this.blockPosition(), SoundEvents.RAVAGER_ROAR, SoundSource.HOSTILE, 3, 1.4f);
        level.sendParticles(ParticleTypes.SNOWFLAKE, this.getX(), this.getY() + 1, this.getZ(), 60, 2, 1, 2, 0.05);
        level.sendParticles(ParticleTypes.END_ROD, this.getX(), this.getY() + 3, this.getZ(), 30, 1.5, 2, 1.5, 0.02);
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
        return f > MIRROR ? 1 : f > BREAK ? 2 : 3;
    }

    int floor() {
        return this.home == null ? this.getBlockY() : this.home.getY();
    }

    public static boolean inArena(double dx, double dy, double dz) {
        return dy >= -4 && dy < 24 && Math.hypot(dx, dz) < ARENA_R;
    }

    boolean inArena(Entity e) {
        return this.home == null || inArena(e.getX() - this.home.getX() - 0.5, e.getY() - this.floor(), e.getZ() - this.home.getZ() - 0.5);
    }

    List<ServerPlayer> players(ServerLevel level) {
        return level.getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(64), p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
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
        if (this.rise > 0) { // unfolding: no attacks yet
            if (--this.rise == 0) this.roar(level);
            this.getNavigation().stop();
            return;
        }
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
            if (!this.lava.isEmpty() || !this.fissures.isEmpty()) this.cool(level);
            this.phaseTicks = 0; // the phase starts over, with its warnings, when someone comes back
            this.slamAt = -1;
            return;
        }
        LivingEntity target = this.getTarget();
        if (phase == 1 && target != null && this.phaseTicks % SPLINTER_EVERY == SPLINTER_EVERY / 2 && this.distanceTo(target) > 5 && this.hasLineOfSight(target)) {
            this.splinters(level, target);
        }
        this.slam(level, players);
        if (phase == 3) this.breakFloor(level, players);
    }

    /** Stays in the basin: walks back from its edge, and is put back if pushed or pulled out. */
    private void leash() {
        double dx = this.getX() - this.home.getX() - 0.5, dz = this.getZ() - this.home.getZ() - 0.5;
        double d = Math.hypot(dx, dz), dy = this.getY() - this.floor();
        if (d > ARENA_R + 4 || dy > 8 || dy < -6) {
            this.snapTo(this.home.getX() + 0.5, this.floor(), this.home.getZ() + 0.5, this.getYRot(), 0);
            this.getNavigation().stop();
        } else if (d > ARENA_R - 4 && (this.getTarget() == null || !this.inArena(this.getTarget()))) {
            this.getNavigation().moveTo(this.home.getX() + 0.5, this.floor(), this.home.getZ() + 0.5, 1);
        }
    }

    private void enterPhase(ServerLevel level, int phase) {
        this.entityData.set(PHASE, (byte) phase);
        this.phaseTicks = 0;
        this.slamAt = -1; // a pending slam would land without its wind-up
        if (phase != 3) this.cool(level);
        this.roar(level);
        if (phase == 2) level.playSound(null, this.blockPosition(), SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.HOSTILE, 4, 0.6f);
        if (phase == 3) level.playSound(null, this.home, SoundEvents.WARDEN_ROAR, SoundSource.HOSTILE, 4, 0.5f);
    }

    private void roar(ServerLevel level) {
        this.triggerAnim("action", "roar");
        level.playSound(null, this.blockPosition(), SoundEvents.RAVAGER_ROAR, SoundSource.HOSTILE, 4, 1.3f);
    }

    /** A fan of frost splinters from the wings at the target; they slow (Shard#slowing). */
    private void splinters(ServerLevel level, LivingEntity target) {
        this.triggerAnim("action", "wings");
        this.playSound(SoundEvents.AMETHYST_CLUSTER_BREAK, 3, 0.6f);
        Vec3 from = this.position().add(0, 3.5, 0), to = target.getEyePosition().subtract(from);
        for (int i = 0; i < SPLINTERS; i++) {
            Vec3 dir = to.yRot((float) Math.toRadians((i - (SPLINTERS - 1) / 2.0) * 9));
            Shard s = new Shard(level, this, new ItemStack(Content.METAL_FROST.get())).slowing();
            s.setPos(from);
            s.shoot(dir.x, dir.y, dir.z, 1.1f, 1);
            level.addFreshEntity(s);
        }
    }

    /** Rears up when a player is close; SLAM_WINDUP ticks later the scythes hit the ground and throw everyone near back. */
    private void slam(ServerLevel level, List<ServerPlayer> players) {
        if (this.slamAt < 0) {
            if (this.phaseTicks % SLAM_EVERY == SLAM_EVERY / 3 && players.stream().anyMatch(p -> this.distanceTo(p) < SLAM_RANGE)) {
                this.slamAt = this.phaseTicks + SLAM_WINDUP;
                this.triggerAnim("action", "slam");
            }
            return;
        }
        if (this.phaseTicks < this.slamAt) return;
        this.slamAt = -1;
        Vec3 hit = this.position().add(this.getLookAngle().multiply(1, 0, 1).normalize().scale(3));
        level.playSound(null, BlockPos.containing(hit), SoundEvents.GENERIC_EXPLODE.value(), SoundSource.HOSTILE, 2, 0.7f);
        level.playSound(null, BlockPos.containing(hit), SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.HOSTILE, 3, 0.5f);
        for (int r = 1; r <= (int) SLAM_RANGE; r += 2) {
            for (int i = 0, n = 8 * r; i < n; i++) {
                double a = 2 * Math.PI * i / n;
                level.sendParticles(ParticleTypes.SNOWFLAKE, hit.x + Math.cos(a) * r, hit.y + 0.2, hit.z + Math.sin(a) * r, 1, 0, 0.05, 0, 0.02);
            }
        }
        for (ServerPlayer p : players) {
            Vec3 away = p.position().subtract(hit);
            if (away.horizontalDistance() > SLAM_RANGE || !p.onGround()) continue; // jump to dodge
            p.hurtServer(level, this.damageSources().mobAttack(this), 6);
            Vec3 push = new Vec3(away.x, 0, away.z).normalize().scale(1.5);
            p.push(push.x, 0.5, push.z);
            p.syncVelocity = true;
        }
    }

    /**
     * Phase 3: a fissure runs from the channel mouth on the east edge towards a player; after a rumbling, smoking
     * warning its floor blocks become lava.
     */
    private void breakFloor(ServerLevel level, List<ServerPlayer> players) {
        if (this.phaseTicks % FISSURE_EVERY == 1 && !players.isEmpty() && this.lava.size() < MAX_LAVA) {
            ServerPlayer p = players.get(this.random.nextInt(players.size()));
            double sx = this.home.getX() + ARENA_R - 2, sz = this.home.getZ() + (this.random.nextDouble() - 0.5) * 12;
            List<BlockPos> blocks = new ArrayList<>();
            double len = Math.hypot(p.getX() - sx, p.getZ() - sz);
            for (double t = 0; t <= len + 2; t += 0.7) {
                double wob = 1.5 * Math.sin(t * 0.4 + this.phaseTicks);
                double x = sx + (p.getX() - sx) * t / len - (p.getZ() - sz) / len * wob, z = sz + (p.getZ() - sz) * t / len + (p.getX() - sx) / len * wob;
                BlockPos b = this.floorBlock(level, (int) Math.floor(x), (int) Math.floor(z));
                if (b != null && !blocks.contains(b)) blocks.add(b);
            }
            this.fissures.add(new Fissure(blocks, this.phaseTicks + FISSURE_WARN));
            level.playSound(null, this.home, SoundEvents.WARDEN_DIG, SoundSource.HOSTILE, 4, 0.6f);
        }
        for (var it = this.fissures.iterator(); it.hasNext();) {
            Fissure f = it.next();
            int dt = this.phaseTicks - f.at();
            if (dt < 0) {
                if (dt % 4 == 0) {
                    for (BlockPos b : f.blocks()) {
                        if (this.random.nextInt(3) != 0) continue;
                        level.sendParticles(ParticleTypes.LARGE_SMOKE, b.getX() + 0.5, b.getY() + 1.1, b.getZ() + 0.5, 1, 0.3, 0, 0.3, 0.01);
                        level.sendParticles(ParticleTypes.SMALL_FLAME, b.getX() + 0.5, b.getY() + 1.05, b.getZ() + 0.5, 1, 0.3, 0, 0.3, 0.01);
                    }
                }
                continue;
            }
            BlockState lavaBlock = Blocks.LAVA.defaultBlockState();
            for (BlockPos b : f.blocks()) {
                BlockState s = level.getBlockState(b);
                // never chests and the like: their contents would burn
                if (this.lava.size() >= MAX_LAVA || !s.isSolid() || s.hasBlockEntity() || !this.contained(level, b)) continue;
                level.setBlock(b, lavaBlock, Block.UPDATE_ALL);
                this.lava.add(b);
                if (this.random.nextInt(3) == 0) level.sendParticles(ParticleTypes.LAVA, b.getX() + 0.5, b.getY() + 1, b.getZ() + 0.5, 2, 0.2, 0.2, 0.2, 0);
            }
            level.playSound(null, f.blocks().isEmpty() ? this.home : f.blocks().get(f.blocks().size() / 2), SoundEvents.LAVA_POP, SoundSource.HOSTILE, 4, 0.5f);
            it.remove();
        }
    }

    /** The top block of the basin floor at a column (within a few blocks of the floor), or null; never the altar. */
    private BlockPos floorBlock(ServerLevel level, int x, int z) {
        if (Math.hypot(x + 0.5 - this.home.getX() - 0.5, z + 0.5 - this.home.getZ() - 0.5) > ARENA_R) return null;
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos(x, this.floor() + 3, z);
        for (int i = 0; i < 8; i++, at.move(0, -1, 0)) {
            BlockState s = level.getBlockState(at);
            if (s.is(Content.CLEOPATRA_ALTAR.get())) return null;
            if (s.isSolid()) return at.immutable();
        }
        return null;
    }

    /** Lava at b stays put: solid ground or lava on all four sides and below, so nothing flows over the floor. */
    private boolean contained(ServerLevel level, BlockPos b) {
        for (BlockPos n : new BlockPos[] {b.north(), b.south(), b.east(), b.west(), b.below()}) {
            BlockState s = level.getBlockState(n);
            if (!s.isSolid() && !s.getFluidState().is(FluidTags.LAVA)) return false;
        }
        return true;
    }

    /** Ends the breaking floor: waiting fissures close, the lava cools to Venus basalt. */
    void cool(ServerLevel level) {
        BlockState basalt = Content.VENUS_BASALT.get().defaultBlockState();
        for (BlockPos b : this.lava) if (level.getFluidState(b).is(FluidTags.LAVA)) level.setBlock(b, basalt, Block.UPDATE_ALL);
        if (!this.lava.isEmpty()) level.playSound(null, this.home, SoundEvents.LAVA_EXTINGUISH, SoundSource.HOSTILE, 4, 0.5f);
        this.lava.clear();
        this.fissures.clear();
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        this.triggerAnim("action", "strike");
        return super.doHurtTarget(level, target);
    }

    @Override
    public ProjectileDeflection deflection(Projectile projectile) {
        if (this.getPhase() != 2) return super.deflection(projectile);
        this.playSound(SoundEvents.SHIELD_BLOCK.value(), 2, 1.2f);
        return ProjectileDeflection.REVERSE;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurtServer(level, source, amount);
        if (this.isDormant() || this.rise > 0) { // folded up, its plates ring
            if (source.getEntity() instanceof Player) this.playSound(SoundEvents.AMETHYST_BLOCK_HIT, 2, 0.6f);
            return false;
        }
        if (source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.FALL) || source.is(DamageTypeTags.IS_FIRE)) return false;
        if (this.getPhase() == 2 && source.is(DamageTypeTags.IS_PROJECTILE)) return false;
        Entity attacker = source.getEntity();
        if (attacker == this || source.getDirectEntity() instanceof Shard s && s.getOwner() == this || attacker != null && !this.inArena(attacker)) return false;
        if (attacker == null && source.getDirectEntity() == null) return false; // no traps, no cactus, no lava from outside
        return super.hurtServer(level, source, Math.min(amount, MAX_HIT));
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (this.level() instanceof ServerLevel level && this.home != null) this.cool(level);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() || !this.isAlive() || this.isDormant()) return;
        // frost breath from the mouthparts, glints off the plates; in phase 2 the shields sparkle
        double a = Math.toRadians(this.getYRot());
        if (this.random.nextInt(6) == 0) {
            this.level().addParticle(ParticleTypes.SNOWFLAKE, this.getX() - Math.sin(a) * 2.5, this.getY() + 4.2, this.getZ() + Math.cos(a) * 2.5, 0, -0.02, 0);
        }
        if (this.random.nextInt(this.getPhase() == 2 ? 2 : 10) == 0) {
            this.level().addParticle(ParticleTypes.END_ROD, this.getX() + (this.random.nextDouble() - 0.5) * 3, this.getY() + 2 + this.random.nextDouble() * 3,
                    this.getZ() + (this.random.nextDouble() - 0.5) * 3, 0, 0.01, 0);
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        // gone without dying (peaceful, /kill aside): cool the lava; unloading keeps it, the save has the blocks
        if (!reason.shouldSave() && this.level() instanceof ServerLevel level && this.home != null) this.cool(level);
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
        out.store("lava", BlockPos.CODEC.listOf(), this.lava);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.home = in.read("home", BlockPos.CODEC).orElse(null);
        this.lava.clear();
        in.read("lava", BlockPos.CODEC.listOf()).ifPresent(this.lava::addAll);
        // phases 2 and 3 are entered again on the next tick (enterPhase); phase 3 keeps its lava, the others cool it
        this.entityData.set(PHASE, (byte) 1);
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return this.isDormant() ? null : SoundEvents.AMETHYST_BLOCK_RESONATE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.AMETHYST_BLOCK_BREAK;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.GLASS_BREAK;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.CHAIN_STEP, 1.2f, 0.6f);
    }

    @Override
    public float getVoicePitch() {
        return 0.6f;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<CleopatraGuardian>("main", 6, test -> test.setAndContinue(
                this.isDormant() ? DORMANT : test.isMoving() ? WALK : IDLE)));
        controllers.add(new AnimationController<CleopatraGuardian>("armor", 10, test -> this.getPhase() == 2 ? test.setAndContinue(ARMOR) : PlayState.STOP));
        controllers.add(new AnimationController<>("action", 2, test -> PlayState.STOP)
                .triggerableAnim("slam", RawAnimation.begin().thenPlay("attack.slam"))
                .triggerableAnim("wings", RawAnimation.begin().thenPlay("attack.wings"))
                .triggerableAnim("strike", RawAnimation.begin().thenPlay("attack.strike"))
                .triggerableAnim("rise", RawAnimation.begin().thenPlay("misc.rise"))
                .triggerableAnim("roar", RawAnimation.begin().thenPlay("misc.roar")));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
