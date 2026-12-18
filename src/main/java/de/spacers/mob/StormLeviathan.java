package de.spacers.mob;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.joml.Vector3d;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.ship.Ship;
import de.spacers.ship.ShipyardData;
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
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * The storm leviathan, boss of the Great Red Spot (docs/planeten/jupiter-kreaturen.md, Teil 13z4): a giant storm ray
 * (≈ 30 blocks with its tail) called with helium-3 at the altar on the deck of the gas refinery (world/StormAltarBlock).
 * It circles the refinery on a wide ring and fights round it, in three phases by health:
 * <ol>
 * <li>Stoops (100-60 %): sweeps low across the deck at a player, and now and then a brood of cloud hunters comes out of the fog.</li>
 * <li>Whirl (60-30 %): it whips up the spot's whirl; gusts push players and ships outwards. Holding on to a chain (or a ladder) keeps you on the deck.</li>
 * <li>Lightning breath and hail (30-0 %): a bolt at a marked spot (step aside), hail from the cloud it drags along.</li>
 * </ol>
 * Flies through everything (noPhysics, it never breaks blocks). Only hits from inside the arena count, at most
 * {@link #MAX_HIT} a hit; heals with no player near and goes back into the storm after a minute alone.
 */
public class StormLeviathan extends Monster implements GeoEntity {
    static final float HEALTH = 400, MAX_HIT = 20, WHIRL = 0.6f, BREATH = 0.3f;
    /** Arena round home (the altar on the deck): ARENA_R across, from ARENA_DOWN below the deck to ARENA_UP above it. */
    public static final double ARENA_R = 64, ARENA_DOWN = 24, ARENA_UP = 48;
    /** Its ring round the refinery: radius and height over the deck; speeds in blocks a tick. */
    static final double RING = 48, RING_UP = 14, CRUISE = 0.55, STOOP = 1.2, CLIMB = 1.0, TURN = 0.08;
    static final int RISE_TICKS = 60, HEAL_AFTER = 100, LEAVE_AFTER = 1200, PASS_TICKS = 50;
    static final int STOOP_EVERY = 200, BROOD_EVERY = 300, BROOD = 2, BROOD_MAX = 4;
    static final float STOOP_DAMAGE = 8;
    /** Whirl: a cycle of GUST_CYCLE ticks, GUST_CALM of them calm (the wind rises with a howl before the gust). */
    static final int GUST_CYCLE = 120, GUST_CALM = 40;
    /** Push of a gust on a player, blocks a tick per tick, outwards and round; on a ship, m/s² (the band wind is ≈ 3). */
    static final double GUST_OUT = 0.1, GUST_ROUND = 0.04, GALE = 8;
    /** Lightning breath: every BREATH_EVERY ticks, BREATH_WARN of warning at the marked spot, BREATH_R round it. */
    static final int BREATH_EVERY = 90, BREATH_WARN = 30, HAIL_EVERY = 15;
    static final double BREATH_R = 2.5;
    static final float BREATH_DAMAGE = 7;
    private static final EntityDataAccessor<Byte> PHASE = SynchedEntityData.defineId(StormLeviathan.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> STOOPING = SynchedEntityData.defineId(StormLeviathan.class, EntityDataSerializers.BOOLEAN);
    private static final RawAnimation GLIDE = RawAnimation.begin().thenLoop("move.walk"), DIVE = RawAnimation.begin().thenLoop("dive");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.RED,
            BossEvent.BossBarOverlay.NOTCHED_10);
    /** The altar on the deck: the middle of its ring (y = the deck's top). */
    BlockPos home;
    double angle;
    int phaseTicks, lonely, rise, pass = -1, breathAt = -1;
    /** Stoop: where it aims (null: circling) and the way it came, to shoot on past. */
    Vec3 aim, way = Vec3.ZERO, breathSpot;
    private final List<UUID> struck = new ArrayList<>();

    public StormLeviathan(EntityType<? extends StormLeviathan> type, Level level) {
        super(type, level);
        this.xpReward = 200;
        this.noPhysics = true;
        this.setPersistenceRequired();
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.ATTACK_DAMAGE, STOOP_DAMAGE)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.ARMOR, 6).add(Attributes.FOLLOW_RANGE, ARENA_R);
    }

    /** The altar's call: it comes in out of the storm, high on its ring, and roars. */
    public static void call(ServerLevel level, BlockPos altar) {
        StormLeviathan s = Content.STORM_LEVIATHAN.get().create(level, EntitySpawnReason.TRIGGERED);
        if (s == null) return;
        s.home = altar.immutable();
        s.angle = level.getRandom().nextDouble() * Math.PI * 2;
        s.snapTo(altar.getX() + 0.5 + Math.cos(s.angle) * RING * 1.5, altar.getY() + RING_UP + 16, altar.getZ() + 0.5 + Math.sin(s.angle) * RING * 1.5,
                0, 0);
        s.rise = RISE_TICKS;
        level.addFreshEntity(s);
        level.playSound(null, altar, SoundEvents.ENDER_DRAGON_GROWL, SoundSource.HOSTILE, 6, 0.5f);
        level.playSound(null, altar, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 6, 0.6f);
    }

    @Override
    protected void registerGoals() {
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PHASE, (byte) 1);
        builder.define(STOOPING, false);
    }

    public int getPhase() {
        return this.entityData.get(PHASE);
    }

    public boolean isStooping() {
        return this.entityData.get(STOOPING);
    }

    static int phaseFor(float health, float max) {
        float f = health / max;
        return f > WHIRL ? 1 : f > BREATH ? 2 : 3;
    }

    public static boolean inArena(double dx, double dy, double dz) {
        return dy >= -ARENA_DOWN && dy < ARENA_UP && dx * dx + dz * dz < ARENA_R * ARENA_R;
    }

    boolean inArena(Entity e) {
        return this.home == null || inArena(e.getX() - this.home.getX() - 0.5, e.getY() - this.home.getY(), e.getZ() - this.home.getZ() - 0.5);
    }

    List<ServerPlayer> players(ServerLevel level) {
        return level.getEntitiesOfClass(ServerPlayer.class, this.getBoundingBox().inflate(ARENA_R * 2), p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
    }

    /** Fighters it goes for: players in the arena that are not in creative. */
    private static List<ServerPlayer> prey(List<ServerPlayer> players) {
        return players.stream().filter(p -> !p.isCreative()).toList();
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.home == null) this.home = this.blockPosition().below((int) RING_UP);
        List<ServerPlayer> players = this.players(level);
        if (this.tickCount % 10 == 0) {
            for (ServerPlayer p : new ArrayList<>(this.bar.getPlayers())) if (!players.contains(p)) this.bar.removePlayer(p);
            for (ServerPlayer p : players) this.bar.addPlayer(p);
        }
        this.bar.setProgress(this.getHealth() / this.getMaxHealth());
        this.lonely = players.isEmpty() ? this.lonely + 1 : 0;
        if (this.lonely > LEAVE_AFTER) { // back into the storm; the altar calls it again
            level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 1, this.getZ(), 80, 6, 2, 6, 0.05);
            this.discard();
            return;
        }
        if (this.lonely > HEAL_AFTER && this.tickCount % 20 == 0) this.heal(4);
        if (this.rise > 0 && --this.rise == 0) this.roar(level);

        int phase = phaseFor(this.getHealth(), this.getMaxHealth());
        if (phase != this.getPhase()) this.enterPhase(level, phase);
        this.phaseTicks++;
        List<ServerPlayer> prey = this.rise > 0 || this.lonely > 0 ? List.of() : prey(players);
        if (this.getTarget() != null && (!this.inArena(this.getTarget()) || !this.getTarget().isAlive())) this.setTarget(null);

        if (this.aim != null) this.stoop(level, players);
        else this.circle();
        if (prey.isEmpty()) return;
        if (this.aim == null && this.pass < 0 && this.phaseTicks % (phase == 2 ? STOOP_EVERY * 3 / 2 : STOOP_EVERY) == STOOP_EVERY / 2) {
            this.startStoop(level, this.getTarget() instanceof ServerPlayer t && prey.contains(t) ? t : prey.get(this.random.nextInt(prey.size())));
        }
        if (phase == 1 && this.phaseTicks % BROOD_EVERY == BROOD_EVERY / 3) this.brood(level, prey);
        if (phase == 2) this.whirl(level, players);
        if (phase == 3) {
            this.breath(level, prey);
            if (this.phaseTicks % HAIL_EVERY == 0) this.hail(level, prey);
        }
    }

    /** Glides round its ring, a little ahead of where it is, rising and falling slowly. */
    private void circle() {
        if (this.pass >= 0) { // shooting on past the deck and climbing after a stoop
            this.steer(this.position().add(this.way.x * 20, 6, this.way.z * 20), CLIMB);
            if (--this.pass < 0) this.angle = Math.atan2(this.getZ() - this.home.getZ() - 0.5, this.getX() - this.home.getX() - 0.5);
            return;
        }
        this.angle += CRUISE / RING;
        double a = this.angle + 0.25;
        this.steer(new Vec3(this.home.getX() + 0.5 + Math.cos(a) * RING, this.home.getY() + RING_UP + 3 * Math.sin(this.angle * 3),
                this.home.getZ() + 0.5 + Math.sin(a) * RING), CRUISE);
        double d = Math.hypot(this.getX() - this.home.getX(), this.getZ() - this.home.getZ());
        if (d > ARENA_R * 2) this.snapTo(this.home.getX() + 0.5 + Math.cos(this.angle) * RING, this.home.getY() + RING_UP,
                this.home.getZ() + 0.5 + Math.sin(this.angle) * RING, this.getYRot(), 0); // pulled far off: back on its ring
    }

    /** Turns smoothly towards a point; it faces where it flies. */
    private void steer(Vec3 to, double speed) {
        Vec3 want = to.subtract(this.position());
        want = want.lengthSqr() < 1e-4 ? Vec3.ZERO : want.normalize().scale(speed);
        Vec3 v = this.getDeltaMovement();
        v = v.add(want.subtract(v).scale(TURN));
        this.setDeltaMovement(v);
        if (v.horizontalDistanceSqr() > 1e-4) {
            float yaw = (float) (Mth.atan2(v.z, v.x) * Mth.RAD_TO_DEG) - 90;
            this.setYRot(Mth.wrapDegrees(Mth.approachDegrees(this.getYRot(), yaw, 6)));
            this.yBodyRot = this.yHeadRot = this.getYRot();
        }
    }

    /** It never stops in mid-air: no drag, and its own steering (noPhysics: through the chains and the envelope). */
    @Override
    public void travel(Vec3 input) {
        this.move(MoverType.SELF, this.getDeltaMovement());
    }

    private void startStoop(ServerLevel level, ServerPlayer target) {
        this.setTarget(target);
        this.aim = target.position().add(0, 0.5, 0);
        this.way = this.aim.subtract(this.position()).multiply(1, 0, 1).normalize();
        this.struck.clear();
        this.entityData.set(STOOPING, true);
        level.playSound(null, this.blockPosition(), SoundEvents.PHANTOM_SWOOP, SoundSource.HOSTILE, 6, 0.4f);
    }

    /** Down onto the deck at the aim and on past it; everyone its body sweeps through is struck once. */
    private void stoop(ServerLevel level, List<ServerPlayer> players) {
        this.steer(this.aim.add(this.way.scale(4)), STOOP);
        for (ServerPlayer p : players) {
            if (this.struck.contains(p.getUUID()) || !this.getBoundingBox().inflate(1).intersects(p.getBoundingBox())) continue;
            this.struck.add(p.getUUID());
            if (p.hurtServer(level, this.damageSources().mobAttack(this), STOOP_DAMAGE)) {
                p.push(this.way.x * 0.3, 0.15, this.way.z * 0.3); // a small push only: a fall is death on Jupiter
                p.syncVelocity = true;
            }
        }
        Vec3 left = this.aim.subtract(this.position());
        if (left.horizontalDistance() < 3 || left.x * this.way.x + left.z * this.way.z < 0 || this.tickCount % 200 == 0) {
            this.aim = null; // over the aim (or a long miss): shoots on past and climbs back to its ring
            this.pass = PASS_TICKS;
            this.entityData.set(STOOPING, false);
        }
    }

    /** Phase 1: a brood of cloud hunters out of the fog, set on a player; never more than BROOD_MAX round the refinery. */
    private void brood(ServerLevel level, List<ServerPlayer> prey) {
        if (level.getEntitiesOfClass(JupiterMob.Hunter.class, new AABB(this.home).inflate(ARENA_R)).size() >= BROOD_MAX) return;
        for (int i = 0; i < BROOD; i++) {
            JupiterMob.Hunter h = Content.CLOUD_HUNTER.get().create(level, EntitySpawnReason.MOB_SUMMONED);
            if (h == null) return;
            h.snapTo(this.getX() + this.random.nextGaussian() * 3, this.getY() - 2, this.getZ() + this.random.nextGaussian() * 3, this.getYRot(), 0);
            h.setTarget(prey.get(this.random.nextInt(prey.size())));
            level.addFreshEntity(h);
        }
        level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY(), this.getZ(), 30, 3, 1, 3, 0.05);
        level.playSound(null, this.blockPosition(), SoundEvents.GLOW_SQUID_SQUIRT, SoundSource.HOSTILE, 4, 0.6f);
    }

    /** Whether a gust blows now (phase 2, past the calm of its cycle). */
    boolean gusting() {
        return this.getPhase() == 2 && this.rise == 0 && this.lonely == 0 && this.phaseTicks % GUST_CYCLE >= GUST_CALM;
    }

    /** Phase 2: the whirl. A howl before each gust; a gust pushes players outwards and round unless they hold on. */
    private void whirl(ServerLevel level, List<ServerPlayer> players) {
        int t = this.phaseTicks % GUST_CYCLE;
        if (t == GUST_CALM - 20) level.playSound(null, this.home, SoundEvents.ELYTRA_FLYING, SoundSource.HOSTILE, 4, 0.5f);
        if (!this.gusting()) return;
        if (t == GUST_CALM) this.roar(level);
        for (ServerPlayer p : players) {
            if (p.isCreative() || holdsOn(level, p) || onShip(level, p)) continue;
            Vec3 out = p.position().subtract(this.home.getX() + 0.5, p.getY(), this.home.getZ() + 0.5);
            if (out.lengthSqr() < 1e-4) continue;
            out = out.normalize();
            p.push(out.x * GUST_OUT - out.z * GUST_ROUND, 0, out.z * GUST_OUT + out.x * GUST_ROUND);
            p.syncVelocity = true;
        }
        if (this.tickCount % 2 == 0) { // streaks of cloud racing round the deck
            for (int i = 0; i < 6; i++) {
                double a = this.random.nextDouble() * Math.PI * 2, r = 6 + this.random.nextDouble() * 30;
                double x = this.home.getX() + 0.5 + Math.cos(a) * r, z = this.home.getZ() + 0.5 + Math.sin(a) * r;
                level.sendParticles(ParticleTypes.CLOUD, x, this.home.getY() + this.random.nextDouble() * 8, z, 0,
                        Math.cos(a) * 0.6 - Math.sin(a) * 0.6, 0, Math.sin(a) * 0.6 + Math.cos(a) * 0.6, 1);
            }
        }
    }

    /** A player holding on: on a ladder, or right by a chain. */
    static boolean holdsOn(ServerLevel level, Player p) {
        if (p.onClimbable()) return true;
        for (BlockPos b : BlockPos.betweenClosed(BlockPos.containing(p.getBoundingBox().inflate(0.7).getMinPosition()),
                BlockPos.containing(p.getBoundingBox().inflate(0.7).getMaxPosition()))) {
            if (level.getBlockState(b).is(Blocks.IRON_CHAIN)) return true;
        }
        return false;
    }

    /** Riding a ship: the gust pushes the ship instead ({@link #gale}). */
    private static boolean onShip(ServerLevel level, Entity e) {
        for (Ship ship : ShipyardData.get(level).all()) if (ship.carries(ship.toYard(ship.pose(), e.position()))) return true;
        return false;
    }

    /** The push on a ship at (x, y, z) from a gusting leviathan's whirl, in m/s² outwards and round (ShipPhysics#wind). */
    public static Vector3d gale(ServerLevel level, double x, double y, double z) {
        Vector3d g = new Vector3d();
        for (StormLeviathan s : level.getEntitiesOfClass(StormLeviathan.class, new AABB(x, y, z, x, y, z).inflate(ARENA_R * 2))) {
            if (!s.gusting() || s.home == null || !inArena(x - s.home.getX() - 0.5, y - s.home.getY(), z - s.home.getZ() - 0.5)) continue;
            double dx = x - s.home.getX() - 0.5, dz = z - s.home.getZ() - 0.5, d = Math.hypot(dx, dz);
            if (d < 1) continue;
            g.add((dx * 2 - dz) / d * GALE / 2, 0, (dz * 2 + dx) / d * GALE / 2);
        }
        return g;
    }

    /** Phase 3: marks a spot under a player with sparks, then breathes a bolt onto it; step aside. */
    private void breath(ServerLevel level, List<ServerPlayer> prey) {
        if (this.breathAt < 0) {
            if (this.phaseTicks % BREATH_EVERY != 0) return;
            this.breathSpot = prey.get(this.random.nextInt(prey.size())).position();
            this.breathAt = this.phaseTicks + BREATH_WARN;
            this.triggerAnim("action", "breath");
            level.playSound(null, BlockPos.containing(this.breathSpot), SoundEvents.BEACON_POWER_SELECT, SoundSource.HOSTILE, 3, 0.6f);
        }
        Vec3 s = this.breathSpot;
        if (this.phaseTicks < this.breathAt) {
            if (this.phaseTicks % 3 == 0) {
                for (int i = 0; i < 12; i++) {
                    double a = Math.PI * 2 * i / 12;
                    level.sendParticles(ParticleTypes.ELECTRIC_SPARK, s.x + Math.cos(a) * BREATH_R, s.y + 0.2, s.z + Math.sin(a) * BREATH_R, 1, 0, 0.05, 0, 0);
                }
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY() + 1, this.getZ(), 8, 1.5, 0.5, 1.5, 0.2);
            }
            return;
        }
        this.breathAt = -1;
        Vec3 from = this.position().add(0, 1, 0), d = s.subtract(from);
        for (double t = 0; t < 1; t += 0.5 / Math.max(1, d.length())) {
            Vec3 p = from.add(d.scale(t));
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, p.x, p.y, p.z, 1, 0.1, 0.1, 0.1, 0);
        }
        LightningBolt bolt = EntityTypes.LIGHTNING_BOLT.create(level, EntitySpawnReason.TRIGGERED);
        if (bolt != null) {
            bolt.setVisualOnly(true); // the flash and thunder; the damage is ours, and it burns nothing on the deck
            bolt.setPos(s);
            level.addFreshEntity(bolt);
        }
        for (ServerPlayer p : prey) {
            if (p.position().subtract(s).horizontalDistance() > BREATH_R || Math.abs(p.getY() - s.y) > 3) continue;
            if (p.hurtServer(level, this.damageSources().mobAttack(this), BREATH_DAMAGE)) p.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1), this);
        }
    }

    /** Phase 3: hail falls on each player from the cloud it drags along (frost shards that slow). */
    private void hail(ServerLevel level, List<ServerPlayer> prey) {
        for (ServerPlayer p : prey) {
            Shard s = new Shard(level, this, new ItemStack(Items.PACKED_ICE)).slowing();
            s.setPos(p.getX() + this.random.nextGaussian() * 3, p.getY() + 14, p.getZ() + this.random.nextGaussian() * 3);
            s.shoot(this.random.nextGaussian() * 0.05, -1, this.random.nextGaussian() * 0.05, 0.9f, 2);
            level.addFreshEntity(s);
        }
    }

    private void enterPhase(ServerLevel level, int phase) {
        this.entityData.set(PHASE, (byte) phase);
        this.phaseTicks = 0;
        this.breathAt = -1;
        this.roar(level);
        if (phase == 3) level.playSound(null, this.home, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 6, 0.5f);
    }

    private void roar(ServerLevel level) {
        this.triggerAnim("action", "roar");
        level.playSound(null, this.blockPosition(), SoundEvents.ENDER_DRAGON_GROWL, SoundSource.HOSTILE, 6, 0.6f);
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurtServer(level, source, amount);
        if (this.rise > 0 || source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.FALL) || source.is(DamageTypeTags.IS_LIGHTNING)
                || source.is(DamageTypeTags.IS_FIRE)) return false;
        Entity attacker = source.getEntity();
        if (attacker == this || attacker != null && !this.inArena(attacker)) return false;
        if (attacker == null && source.getDirectEntity() == null) return false; // nothing from outside the fight
        return super.hurtServer(level, source, Math.min(amount, MAX_HIT));
    }

    @Override
    public void thunderHit(ServerLevel level, LightningBolt bolt) {
        // it lives in the storm: bolts neither burn nor hurt it
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (this.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 1, this.getZ(), 120, 8, 2, 8, 0.08);
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, this.getX(), this.getY() + 1, this.getZ(), 80, 6, 2, 6, 0.4);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() || !this.isAlive()) return;
        // the storm cloud it drags along, sparks on its back from phase 3, a flicker in phase 2
        double a = Math.toRadians(this.getYRot()), bx = Math.sin(a), bz = -Math.cos(a); // behind it
        for (int i = 0; i < 2; i++) {
            double back = 6 + this.random.nextDouble() * 10;
            this.level().addParticle(ParticleTypes.CLOUD, this.getX() + bx * back + this.random.nextGaussian() * 2, this.getY() + 1 + this.random.nextGaussian(),
                    this.getZ() + bz * back + this.random.nextGaussian() * 2, 0, 0, 0);
        }
        if (this.random.nextInt(this.getPhase() == 3 ? 1 : this.getPhase() == 2 ? 4 : 12) == 0) {
            this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, this.getX() + this.random.nextGaussian() * 3, this.getY() + 1.6,
                    this.getZ() + this.random.nextGaussian() * 3, 0, 0.1, 0);
        }
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bar.removePlayer(player);
    }

    @Override
    public boolean isNoGravity() {
        return true;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void pushEntities() {
        // its huge body sweeps over the deck without shoving anyone off it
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
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        this.home = in.read("home", BlockPos.CODEC).orElse(null);
        if (this.home != null) this.angle = Math.atan2(this.getZ() - this.home.getZ() - 0.5, this.getX() - this.home.getX() - 0.5);
        this.entityData.set(PHASE, (byte) 1); // phases 2 and 3 are entered again on the next tick
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.PHANTOM_AMBIENT;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 200;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.PHANTOM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENDER_DRAGON_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 5;
    }

    @Override
    public float getVoicePitch() {
        return 0.5f;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<StormLeviathan>("main", 8, test -> test.setAndContinue(test.animatable().isStooping() ? DIVE : GLIDE)));
        controllers.add(new AnimationController<>("action", 4, test -> PlayState.STOP)
                .triggerableAnim("roar", RawAnimation.begin().thenPlay("misc.roar"))
                .triggerableAnim("breath", RawAnimation.begin().thenPlay("attack.breath")));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
