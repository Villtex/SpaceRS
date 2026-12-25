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
import de.spacers.platform.BodyPart;
import de.spacers.platform.Multipart;
import de.spacers.world.EuropaTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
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
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

/**
 * The vent kraken, boss of the vent field under Conamara Chaos (docs/planeten/europa-kreaturen.md, Teil 13zi2): a living field of vents, called
 * with a lure at the altar (world/KrakenAltarBlock). Its armour turns every hit; only its eight arms can be fought, each on its own. An arm
 * hacked off opens its single eye for {@link #GAZE} ticks, and only there it is hurt. Three phases by health:
 * <ol>
 * <li>Arms out of the dark (100-66 %): clubs and shovels come down on a marked diver, claws grab, lures draw divers in.</li>
 * <li>Ink (66-33 %): a cloud of ink puts every light out; only its vents and lures still glow.</li>
 * <li>Conamara breaks (33-0 %): it rises, drags the divers up with it, breaks the ice and fights on among the floes.</li>
 * </ol>
 * The arms are posed from the points their tools are at ({@link KrakenArm}), which the server moves and the clients draw. Only hits from inside
 * the arena count, at most {@link #MAX_HIT} a hit; it heals with nobody near and sinks back after a minute alone.
 */
public class VentKraken extends Monster implements GeoEntity, Multipart {
    static final float HEALTH = 360, MAX_HIT = 20, INK_AT = 0.66f, BREAK_AT = 0.33f, ARM_HEALTH = 22, ARM_COST = 8;
    /** Arena round home (the middle of its field, on the floor): this wide, from the floor up over the ice. */
    public static final double ARENA_R = 48, ARENA_UP = 135;
    /** Its foot in phase 3, so that the eye looks out just over the water. */
    static final double SURFACE = EuropaTerrain.SEA - 2;
    static final int EMERGE = 60, HEAL_AFTER = 100, LEAVE_AFTER = 1200, GAZE = 130, REGROW = 700;
    static final int LIFT = 22, STRIKE = 12, LIE = 30, GRAB = 50, HOLD = 70, LURE = 70, INK_EVERY = 260, INK_TIME = 140, BREAK_R = 17;
    static final double RISE = 0.55, CLUB_R = 2.2, SHOVEL_R = 3.4;
    /** From a claw's middle to what it holds, between its pincers. */
    static final double PINCERS = 1.3;
    static final float CLUB_DAMAGE = 8, SHOVEL_DAMAGE = 5, SQUEEZE = 2;
    /** Mouths of its chimneys in the model's axes, in blocks (tools/textures.py, _KCHIM). */
    private static final double[][] CHIMNEYS = {{0, 13, 2.5}, {-2.5, 10.3, 1.4}, {2.6, 10.6, 2}, {-1.5, 11, 3.7}, {1, 11.3, 4.1}};

    private static final EntityDataAccessor<Byte> PHASE = SynchedEntityData.defineId(VentKraken.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> GAZING = SynchedEntityData.defineId(VentKraken.class, EntityDataSerializers.BOOLEAN);
    /** One bit per arm: hacked off, raised. */
    private static final EntityDataAccessor<Byte> OFF = SynchedEntityData.defineId(VentKraken.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Byte> UP = SynchedEntityData.defineId(VentKraken.class, EntityDataSerializers.BYTE);
    /** Where each arm's tool is, from its foot, in the world's axes. */
    private static final List<EntityDataAccessor<Vector3fc>> TIPS = new ArrayList<>();

    static {
        for (int i = 0; i < KrakenArm.ARMS; i++) TIPS.add(SynchedEntityData.defineId(VentKraken.class, EntityDataSerializers.VECTOR3));
    }

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), LOOK = RawAnimation.begin().thenLoop("gaze");

    enum Kind { CLAW, CLUB, SHOVEL, LURE }

    enum Act { REST, LIFT, STRIKE, LIE, GRAB, HOLD, LURE, OFF }

    /** One arm: what it does since when, where its tool wants to be. Tip and raised also live on the client. */
    static final class Arm {
        final int i;
        final Kind kind;
        float health = ARM_HEALTH;
        Act act = Act.REST;
        int time;
        Vec3 tip, tipO, goal = Vec3.ZERO;
        double raised, raisedO;
        @Nullable ServerPlayer prey;

        Arm(int i) {
            this.i = i;
            this.kind = Kind.values()[i % 4];
            double a = KrakenArm.azimuth(i);
            this.tip = this.tipO = new Vec3(8 * Math.sin(a), 0.5, -8 * Math.cos(a));
        }

        /** How it lies at rest: rolled to one side or the other, so that it snakes over the floor. */
        double roll() {
            return (this.i % 2 == 0 ? 1.15 : -1.15) + 0.1 * (this.i % 3);
        }
    }

    /** A place it can be hit: three on each arm, its eye, its armoured mantle. */
    public static final class Part extends BodyPart<VentKraken> {
        final int arm, piece;
        private final EntityDimensions size;

        Part(VentKraken kraken, int arm, int piece, float w, float h) {
            super(kraken);
            this.arm = arm;
            this.piece = piece;
            this.size = EntityDimensions.scalable(w, h);
            this.refreshDimensions();
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder data) {}

        @Override
        protected void readAdditionalSaveData(ValueInput in) {}

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {}

        @Override
        public boolean isPickable() {
            return this.arm < 0 || !this.getParent().isOff(this.arm);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return this.getParent().hurtPart(level, this, source, amount);
        }

        @Override
        public boolean is(Entity other) {
            return this == other || this.getParent() == other;
        }

        @Override
        public EntityDimensions getDimensions(Pose pose) {
            return this.size;
        }

        @Override
        public boolean shouldBeSaved() {
            return false;
        }
    }

    private static final int EYE = -1, MANTLE = -2;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.NOTCHED_12);
    final Arm[] arms = new Arm[KrakenArm.ARMS];
    private final List<Part> parts = new ArrayList<>();
    /** The middle of its field, on the floor. */
    @Nullable BlockPos home;
    private int emerge, lonely, gaze, pause = 60, phaseTicks, broken;

    public VentKraken(EntityType<? extends VentKraken> type, Level level) {
        super(type, level);
        this.xpReward = 250;
        this.noPhysics = true;
        for (int i = 0; i < arms.length; i++) {
            arms[i] = new Arm(i);
            for (int piece : new int[] {2, 4, KrakenArm.PIECES}) parts.add(new Part(this, i, piece, piece == 2 ? 2 : piece == 4 ? 1.8f : 2.4f, piece == 2 ? 2 : piece == 4 ? 1.8f : 2.4f));
        }
        parts.add(new Part(this, EYE, 0, 3.2f, 3.2f));
        parts.add(new Part(this, MANTLE, 0, 5.4f, 10.5f));
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.ATTACK_DAMAGE, CLUB_DAMAGE)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, ARENA_R);
    }

    /** The altar's call: it breaks out of the floor in the middle of its field. */
    public static void call(ServerLevel level, BlockPos home) {
        VentKraken k = Content.VENT_KRAKEN.get().create(level, EntitySpawnReason.TRIGGERED);
        if (k == null) return;
        k.home = home.immutable();
        k.emerge = EMERGE;
        k.snapTo(home.getX() + 0.5, home.getY() - 12, home.getZ() + 0.5, 0, 0);
        level.addFreshEntity(k);
        level.playSound(null, home, SoundEvents.WARDEN_EMERGE, SoundSource.HOSTILE, 5, 0.5f);
        level.playSound(null, home, SoundEvents.ELDER_GUARDIAN_CURSE, SoundSource.HOSTILE, 5, 0.5f);
    }

    @Override
    protected void registerGoals() {
        // it does everything in customServerAiStep
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PHASE, (byte) 1);
        builder.define(GAZING, false);
        builder.define(OFF, (byte) 0);
        builder.define(UP, (byte) 0);
        for (var tip : TIPS) builder.define(tip, new Vector3f());
    }

    public int getPhase() {
        return this.entityData.get(PHASE);
    }

    public boolean isGazing() {
        return this.entityData.get(GAZING);
    }

    public boolean isOff(int arm) {
        return (this.entityData.get(OFF) >> arm & 1) != 0;
    }

    private void bit(EntityDataAccessor<Byte> data, int arm, boolean on) {
        int bits = this.entityData.get(data);
        this.entityData.set(data, (byte) (on ? bits | 1 << arm : bits & ~(1 << arm)));
    }

    // --- shape: the world's axes and the model's, poses, parts ---

    /** From the model's axes (front -z) to the world's, both from its foot, at this body yaw. */
    static Vec3 toWorld(double x, double y, double z, float yaw) {
        double a = Math.toRadians(180 - yaw), c = Math.cos(a), s = Math.sin(a);
        return new Vec3(x * c + z * s, y, z * c - x * s);
    }

    /** The pose of arm i at the body yaw {@code yaw}, {@code part} of the way from the last tick to this one. */
    public KrakenArm.Pose pose(int i, float yaw, float part) {
        Arm arm = arms[i];
        Vec3 t = arm.tipO.lerp(arm.tip, part);
        double a = Math.toRadians(180 - yaw), c = Math.cos(a), s = Math.sin(a);
        return KrakenArm.pose(i, t.x * c - t.z * s, t.y, t.x * s + t.z * c, Mth.lerp(part, arm.raisedO, arm.raised), arm.roll());
    }

    private void placeParts() {
        KrakenArm.Pose[] poses = new KrakenArm.Pose[arms.length];
        for (int i = 0; i < arms.length; i++) poses[i] = this.pose(i, this.yBodyRot, 1);
        for (Part p : parts) {
            Vec3 at;
            if (p.arm >= 0) {
                double[] m = KrakenArm.point(p.arm, poses[p.arm], p.piece);
                at = toWorld(m[0], m[1] - p.size.height() / 2, m[2], this.yBodyRot);
                if (p.piece == KrakenArm.PIECES && arms[p.arm].kind == Kind.LURE) at = at.add(this.toolWay(arms[p.arm])).add(0, 0.5, 0); // the lantern hangs on a hook further out
            } else {
                at = p.arm == EYE ? toWorld(0, 1.4, -3.2, this.yBodyRot) : new Vec3(0, 1, 0).add(toWorld(0, 0, 0.8, this.yBodyRot));
            }
            p.setOldPosAndRot();
            p.setPos(this.position().add(at));
        }
    }

    /** The client numbers the parts as the server's counter did, right after the kraken itself (like Vanilla's dragon). */
    @Override
    public void recreateFromPacket(ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        for (int i = 0; i < this.parts.size(); i++) this.parts.get(i).setId(packet.getId() + i + 1);
    }

    @Override
    public boolean isMultipartEntity() {
        return true;
    }

    @Override
    public BodyPart<?>[] getParts() {
        return this.parts.toArray(BodyPart[]::new);
    }

    @Override
    public void tick() {
        super.tick();
        for (Arm arm : arms) {
            arm.tipO = arm.tip;
            arm.raisedO = arm.raised;
            if (this.level().isClientSide()) arm.tip = new Vec3(this.entityData.get(TIPS.get(arm.i)));
            else if (!this.isNoAi() && this.isAlive()) this.reach(arm);
            arm.raised += Mth.clamp((this.entityData.get(UP) >> arm.i & 1) - arm.raised, -0.08, 0.12);
        }
        this.placeParts();
        if (this.level().isClientSide() && this.isAlive()) this.smoke();
    }

    /** The chimneys smoke; over the water the smoke rises as high as a signal fire's. */
    private void smoke() {
        for (double[] c : CHIMNEYS) {
            if (this.random.nextInt(this.getPhase() == 3 ? 2 : 3) != 0) continue;
            Vec3 p = this.position().add(toWorld(c[0], c[1], c[2], this.yBodyRot));
            this.level().addAlwaysVisibleParticle(this.random.nextInt(3) == 0 ? ParticleTypes.CAMPFIRE_SIGNAL_SMOKE : ParticleTypes.LARGE_SMOKE, true, p.x, p.y, p.z, 0, 0.07, 0);
            if (this.random.nextInt(4) == 0) this.level().addParticle(ParticleTypes.FLAME, p.x, p.y, p.z, this.random.nextGaussian() * 0.03, 0.08, this.random.nextGaussian() * 0.03);
        }
    }

    // --- fight ---

    static int phaseFor(float health, float max) {
        float f = health / max;
        return f > INK_AT ? 1 : f > BREAK_AT ? 2 : 3;
    }

    boolean inArena(Entity e) {
        return this.home == null || e.getY() > this.home.getY() - 8 && e.getY() < this.home.getY() + ARENA_UP
                && Math.hypot(e.getX() - this.home.getX() - 0.5, e.getZ() - this.home.getZ() - 0.5) < ARENA_R;
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (this.home == null) this.home = this.blockPosition();
        List<ServerPlayer> players = level.getPlayers(p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
        if (this.tickCount % 10 == 0) {
            for (ServerPlayer p : new ArrayList<>(this.bar.getPlayers())) if (!players.contains(p)) this.bar.removePlayer(p);
            for (ServerPlayer p : players) this.bar.addPlayer(p);
        }
        this.bar.setProgress(this.getHealth() / this.getMaxHealth());
        this.lonely = players.isEmpty() ? this.lonely + 1 : 0;
        if (this.lonely > LEAVE_AFTER) { // back into the floor; the altar calls it again
            this.discard();
            return;
        }
        if (this.lonely > HEAL_AFTER && this.tickCount % 20 == 0) this.heal(4);
        if (this.emerge > 0) {
            this.emerge(level);
            return;
        }
        int phase = phaseFor(this.getHealth(), this.getMaxHealth());
        if (phase != this.getPhase()) this.enterPhase(level, phase);
        this.phaseTicks++;
        this.drift(level, players);
        if (this.gaze > 0 && --this.gaze == 0) this.entityData.set(GAZING, false);

        List<ServerPlayer> prey = players.stream().filter(p -> !p.isCreative()).toList();
        this.keepOut(players);
        if (prey.isEmpty()) return;
        ServerPlayer next = prey.get(this.phaseTicks / 200 % prey.size());
        Vec3 to = next.position().subtract(this.position());
        this.setYRot(Mth.wrapDegrees(Mth.approachDegrees(this.getYRot(), (float) (Mth.atan2(to.z, to.x) * Mth.RAD_TO_DEG) - 90, this.isGazing() ? 0.5f : 1.5f)));
        this.yBodyRot = this.yHeadRot = this.getYRot();
        if (phase == 2 && this.phaseTicks % INK_EVERY == 40) this.ink(level, players);
        if (--this.pause <= 0) this.attack(level, prey.get(this.random.nextInt(prey.size())), phase);
    }

    /** Out of the floor, in a cloud of silt. */
    private void emerge(ServerLevel level) {
        this.emerge--;
        this.setPos(this.getX(), this.home.getY() - 12.0 * this.emerge / EMERGE, this.getZ());
        if (this.emerge % 4 == 0) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.SEAFLOOR_ROCK.get().defaultBlockState()), this.getX(), this.home.getY() + 0.5, this.getZ(), 60, 4, 0.5, 4, 0.2);
            level.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, this.getX(), this.home.getY() + 1, this.getZ(), 12, 4, 0.5, 4, 0.03);
        }
        if (this.emerge == 0) level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_ROAR, SoundSource.HOSTILE, 6, 0.5f);
    }

    private void enterPhase(ServerLevel level, int phase) {
        this.entityData.set(PHASE, (byte) phase);
        this.phaseTicks = this.broken = 0;
        this.pause = 60;
        for (Arm arm : arms) this.regrow(arm);
        this.gaze = 0;
        this.entityData.set(GAZING, false);
        level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_ROAR, SoundSource.HOSTILE, 6, phase == 3 ? 0.4f : 0.5f);
    }

    /** Phases 1 and 2 on the floor; in phase 3 up under the ice, taking the divers along, and through it. */
    private void drift(ServerLevel level, List<ServerPlayer> players) {
        double want = this.getPhase() == 3 ? SURFACE + 0.35 * Math.sin(this.tickCount * 0.05) : this.home.getY(), dy = Mth.clamp(want - this.getY(), -RISE, RISE);
        this.setPos(this.getX(), this.getY() + dy, this.getZ());
        if (this.getPhase() != 3) return;
        if (dy > RISE * 0.9) { // the water it pushes up carries everyone near
            for (ServerPlayer p : players) {
                if (!p.isInWater() || p.getY() > SURFACE - 3) continue;
                Vec3 in = this.position().subtract(p.position()).multiply(1, 0, 1);
                in = in.length() > 12 ? in.normalize().scale(0.15) : Vec3.ZERO;
                EuropaMob.drag(p, new Vec3(p.getDeltaMovement().x * 0.8 + in.x, Math.max(p.getDeltaMovement().y, p.getY() < this.getY() + 10 ? RISE + 0.1 : RISE - 0.1), p.getDeltaMovement().z * 0.8 + in.z));
            }
            if (this.tickCount % 2 == 0) level.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, this.getX(), this.getY() + 6, this.getZ(), 40, 6, 6, 6, 0.3);
        }
        if (this.getY() > SURFACE - 14 && this.broken <= BREAK_R) this.breakIce(level, this.broken++);
    }

    /** Breaks one ring of the ice over it; outside the hole it needs, every third piece of floe stays as something to stand on. */
    private void breakIce(ServerLevel level, int r) {
        if (r % 3 == 0) level.playSound(null, this.home.atY(EuropaTerrain.SEA), SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 6, 0.4f);
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                if ((int) Math.hypot(dx, dz) != r) continue;
                int x = this.home.getX() + dx, z = this.home.getZ() + dz;
                int cx = Mth.floor((x + 2.4 * Math.sin(z * 0.8) + 0.5 * z) / 6), cz = Mth.floor((z + 2.4 * Math.sin(x * 0.7) - 0.5 * x) / 6); // crooked pieces
                if (r > 6 && Mth.murmurHash3Mixer(cx * 31 + cz) % 3 == 0) continue;
                for (int y = EuropaTerrain.SEA - 12; y < EuropaTerrain.SEA + 14; y++) {
                    BlockState s = level.getBlockState(at.set(x, y, z));
                    if (!s.is(Content.EUROPA_ICE.get()) && !s.is(Content.SALT_ICE.get()) && !s.is(Blocks.ICE) && !s.is(Blocks.SNOW_BLOCK)) continue; // what players built stays
                    if ((dx + dz) % 4 == 0 && y % 3 == 0) level.levelEvent(2001, at, Block.getId(s));
                    level.setBlock(at, (y < EuropaTerrain.SEA ? Blocks.WATER : Blocks.AIR).defaultBlockState(), Block.UPDATE_CLIENTS);
                }
            }
        }
    }

    /** Nobody swims into its body. */
    private void keepOut(List<ServerPlayer> players) {
        for (ServerPlayer p : players) {
            Vec3 d = p.position().subtract(this.position());
            if (d.horizontalDistance() > 3.6 || d.y < -1 || d.y > 11 || p.isCreative()) continue;
            Vec3 out = d.multiply(1, 0, 1).lengthSqr() < 1e-3 ? new Vec3(1, 0, 0) : d.multiply(1, 0, 1).normalize();
            EuropaMob.drag(p, p.getDeltaMovement().add(out.scale(0.2)));
        }
    }

    /** Phase 2: ink all round; the divers see nothing, and every lantern jelly goes dark. */
    private void ink(ServerLevel level, List<ServerPlayer> players) {
        level.playSound(null, this.blockPosition(), SoundEvents.SQUID_SQUIRT, SoundSource.HOSTILE, 6, 0.4f);
        for (int i = 0; i < 6; i++) level.sendParticles(ParticleTypes.SQUID_INK, this.getX(), this.getY() + 3 + i, this.getZ(), 60, 5 + i, 2, 5 + i, 0.15);
        for (ServerPlayer p : players) {
            p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, INK_TIME, 0, false, false), this);
            level.sendParticles(ParticleTypes.SQUID_INK, p.getX(), p.getEyeY(), p.getZ(), 40, 2, 1.5, 2, 0.05);
        }
        for (EuropaMob.LanternJelly j : level.getEntitiesOfClass(EuropaMob.LanternJelly.class, this.getBoundingBox().inflate(ARENA_R))) j.douse(INK_TIME);
        this.pause = Math.min(this.pause, 15);
    }

    /** Sends the arm that lies best towards a diver; only a lure reaches for those too far off. */
    private void attack(ServerLevel level, ServerPlayer p, int phase) {
        Vec3 to = p.position().subtract(this.position());
        double far = to.length();
        Arm best = null;
        double least = Math.toRadians(80);
        for (Arm arm : arms) {
            if (arm.act != Act.REST || arm.kind != Kind.LURE && far > KrakenArm.REACH + 1) continue;
            double off = Math.abs(this.turnTo(arm, to)) + this.random.nextDouble() * 0.5;
            if (off < least) {
                least = off;
                best = arm;
            }
        }
        this.pause = best == null ? 10 : phase == 1 ? 45 : phase == 2 ? 34 : 26;
        if (best == null) return;
        best.prey = p;
        this.set(best, best.kind == Kind.LURE ? Act.LURE : best.kind == Kind.CLAW ? Act.GRAB : Act.LIFT);
        level.playSound(null, BlockPos.containing(this.position().add(best.tip)), best.kind == Kind.LURE ? SoundEvents.AMETHYST_BLOCK_RESONATE : SoundEvents.WARDEN_TENDRIL_CLICKS,
                SoundSource.HOSTILE, 4, 0.5f);
    }

    /** The turn from an arm's own direction to a point. */
    private double turnTo(Arm arm, Vec3 to) {
        Vec3 own = toWorld(Math.sin(KrakenArm.azimuth(arm.i)), 0, -Math.cos(KrakenArm.azimuth(arm.i)), this.yBodyRot);
        return Math.toRadians(Mth.wrapDegrees(Math.toDegrees(Math.atan2(to.z, to.x) - Math.atan2(own.z, own.x))));
    }

    /** The way an arm's tool points. */
    private Vec3 toolWay(Arm arm) {
        KrakenArm.Pose p = this.pose(arm.i, this.yBodyRot, 1);
        double[] a = KrakenArm.point(arm.i, p, KrakenArm.PIECES - 1), b = KrakenArm.point(arm.i, p, KrakenArm.PIECES);
        return toWorld(b[0] - a[0], b[1] - a[1], b[2] - a[2], this.yBodyRot).normalize();
    }

    private void set(Arm arm, Act act) {
        arm.act = act;
        arm.time = 0;
        if (act == Act.REST || act == Act.OFF) arm.prey = null;
        this.bit(UP, arm.i, act != Act.REST && act != Act.LIE && act != Act.OFF);
    }

    private void regrow(Arm arm) {
        arm.health = ARM_HEALTH;
        this.set(arm, Act.REST);
        this.bit(OFF, arm.i, false);
    }

    /** One tick of an arm: chooses where its tool goes and how fast, and what happens there. */
    private void reach(Arm arm) {
        if (!(this.level() instanceof ServerLevel level) || this.home == null) return;
        arm.time++;
        if (arm.prey != null && (!arm.prey.isAlive() || !this.inArena(arm.prey) || arm.prey.isCreative() || arm.prey.isSpectator())) this.set(arm, Act.REST);
        Vec3 prey = arm.prey == null ? Vec3.ZERO : EuropaMob.middle(arm.prey).subtract(this.position());
        double speed = 0.3;
        switch (arm.act) {
            case REST, OFF -> {
                double a = KrakenArm.azimuth(arm.i) + 0.25 * Math.sin(this.tickCount * 0.021 + arm.i * 2), d = arm.act == Act.OFF ? 6 : 14.5 + 2 * Math.sin(this.tickCount * 0.017 + arm.i);
                double y = this.getPhase() == 3 ? -1.5 + 2 * Math.sin(this.tickCount * 0.03 + arm.i * 1.3) : 0.4 + 0.5 * (1 + Math.sin(this.tickCount * 0.025 + arm.i * 1.7));
                arm.goal = toWorld(d * Math.sin(a), y, -d * Math.cos(a), this.yBodyRot);
                if (arm.act == Act.OFF && arm.time > REGROW) this.regrow(arm);
            }
            case LIFT -> { // over the diver, then down on where they are at the end of it
                arm.goal = prey.scale(0.75).add(0, 8, 0);
                speed = 0.9;
                if (arm.time >= LIFT) {
                    arm.goal = prey.subtract(0, 0.6, 0);
                    this.set(arm, Act.STRIKE);
                }
            }
            case STRIKE -> {
                speed = 1.9;
                if (arm.tip.distanceTo(arm.goal) < 0.6 || arm.time > STRIKE) {
                    this.impact(level, arm);
                    this.set(arm, Act.LIE);
                }
            }
            case LIE -> {
                speed = 0;
                if (arm.time > LIE) this.set(arm, Act.REST);
            }
            case GRAB -> {
                arm.goal = prey.subtract(prey.normalize().scale(PINCERS));
                speed = arm.time < 15 ? 0.25 : 0.62;
                if (arm.tip.distanceTo(prey) < PINCERS + 0.7) {
                    this.set(arm, Act.HOLD);
                    level.playSound(null, arm.prey.blockPosition(), SoundEvents.EVOKER_FANGS_ATTACK, SoundSource.HOSTILE, 2, 0.5f);
                } else if (arm.time > GRAB) {
                    this.set(arm, Act.REST);
                }
            }
            case HOLD -> { // squeezed before its shut eye until the arm is hit hard or the time is up
                arm.goal = toWorld(0, 5, -9, this.yBodyRot);
                Vec3 v = arm.tip.add(this.toolWay(arm).scale(PINCERS)).subtract(prey).scale(0.5);
                EuropaMob.drag(arm.prey, v.length() > 0.9 ? v.normalize().scale(0.9) : v);
                if (arm.time % 20 == 0) arm.prey.hurtServer(level, this.damageSources().mobAttack(this), SQUEEZE);
                if (arm.time > HOLD || arm.tip.distanceTo(prey) > 5) this.set(arm, Act.REST);
            }
            case LURE -> { // the light hangs between diver and kraken and draws them in; then the next arm comes down there
                double d = Math.max(6, prey.length() - 5);
                arm.goal = prey.normalize().scale(Math.min(d, KrakenArm.REACH)).add(0, 1.5 + Math.sin(arm.time * 0.2), 0);
                speed = 0.5;
                Vec3 pull = arm.tip.subtract(prey);
                if (arm.time > 15 && pull.length() > 3.5) EuropaMob.drag(arm.prey, arm.prey.getDeltaMovement().scale(0.95).add(pull.normalize().scale(0.035)));
                if (arm.time % 4 == 0) {
                    Vec3 p = this.position().add(arm.tip);
                    level.sendParticles(ParticleTypes.GLOW, p.x, p.y, p.z, 6, 1.2, 1.2, 1.2, 0.02);
                }
                if (arm.time > LURE) {
                    if (pull.length() < 6) arm.prey.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40), this);
                    this.pause = Math.min(this.pause, 2);
                    this.set(arm, Act.REST);
                }
            }
        }
        Vec3 way = arm.goal.subtract(arm.tip);
        arm.tip = arm.tip.add(way.length() > speed ? way.normalize().scale(speed) : way);
        this.entityData.set(TIPS.get(arm.i), arm.tip.toVector3f());
    }

    /** Club and shovel come down. */
    private void impact(ServerLevel level, Arm arm) {
        Vec3 at = this.position().add(arm.tip);
        boolean club = arm.kind == Kind.CLUB;
        double r = club ? CLUB_R : SHOVEL_R;
        level.playSound(null, BlockPos.containing(at), club ? SoundEvents.WARDEN_ATTACK_IMPACT : SoundEvents.RAVAGER_STEP, SoundSource.HOSTILE, 4, 0.6f);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.SEAFLOOR_SILT.get().defaultBlockState()), at.x, at.y, at.z, club ? 40 : 90, r / 2, 0.4, r / 2, 0.2);
        level.sendParticles(ParticleTypes.BUBBLE, at.x, at.y, at.z, 40, r / 2, 0.6, r / 2, 0.2);
        for (ServerPlayer p : level.getPlayers(p -> !p.isCreative() && !p.isSpectator() && EuropaMob.middle(p).distanceTo(at) < r + 0.5)) {
            if (!p.hurtServer(level, this.damageSources().mobAttack(this), club ? CLUB_DAMAGE : SHOVEL_DAMAGE)) continue;
            Vec3 out = p.position().subtract(club ? at : this.position()).multiply(1, 0, 1).normalize();
            EuropaMob.drag(p, club ? new Vec3(out.x * 0.4, 0.2, out.z * 0.4) : new Vec3(out.x * 1.3, 0.5, out.z * 1.3)); // the shovel throws far
        }
    }

    /** An arm takes its own wounds; the eye, open, the kraken's; the armour turns everything. */
    boolean hurtPart(ServerLevel level, Part part, DamageSource source, float amount) {
        Entity attacker = source.getEntity();
        if (attacker == this || attacker == null || !this.inArena(attacker) || this.emerge > 0 || !this.isAlive()) return false;
        amount = Math.min(amount, MAX_HIT);
        if (part.arm >= 0) {
            Arm arm = arms[part.arm];
            if (arm.act == Act.OFF) return false;
            arm.health -= amount;
            level.playSound(null, part.blockPosition(), SoundEvents.SQUID_HURT, SoundSource.HOSTILE, 2, 0.5f);
            level.sendParticles(ParticleTypes.SQUID_INK, part.getX(), part.getY() + 1, part.getZ(), 6, 0.4, 0.4, 0.4, 0.05);
            if (arm.act == Act.HOLD && amount >= 3) this.set(arm, Act.REST);
            if (arm.health <= 0) this.hackOff(level, arm, source);
            return true;
        }
        if (part.arm == EYE && this.isGazing()) return super.hurtServer(level, source, amount);
        level.playSound(null, part.blockPosition(), SoundEvents.SHIELD_BLOCK.value(), SoundSource.HOSTILE, 1.5f, 0.5f);
        return false;
    }

    /** An arm less: it screams, the other arms fall back and the eye stands open. */
    private void hackOff(ServerLevel level, Arm arm, DamageSource source) {
        this.set(arm, Act.OFF);
        this.bit(OFF, arm.i, true);
        for (Arm other : arms) if (other.act != Act.OFF && other.act != Act.REST) this.set(other, Act.REST);
        this.gaze = GAZE;
        this.entityData.set(GAZING, true);
        this.pause = 70;
        Vec3 at = this.position().add(arm.tip);
        level.sendParticles(ParticleTypes.SQUID_INK, at.x, at.y, at.z, 60, 2, 1, 2, 0.1);
        level.playSound(null, this.blockPosition(), SoundEvents.WARDEN_HURT, SoundSource.HOSTILE, 6, 0.4f);
        this.damageCooldownTime = 0;
        super.hurtServer(level, source, ARM_COST);
        this.damageCooldownTime = 0;
    }

    /** Straight at the entity: commands and the void, never a player's hit (those meet its parts). */
    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && super.hurtServer(level, source, amount);
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (this.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.SQUID_INK, this.getX(), this.getY() + 5, this.getZ(), 300, 5, 4, 5, 0.2);
            level.sendParticles(ParticleTypes.LAVA, this.getX(), this.getY() + 11, this.getZ(), 80, 3, 1, 3, 0.2);
        }
    }

    @Override
    public void travel(Vec3 input) {
        // it moves itself (drift)
    }

    /** It leaves by itself (LEAVE_AFTER), it does not just vanish when the divers swim off. */
    @Override
    public boolean requiresCustomPersistence() {
        return true;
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
    protected void pushEntities() {}

    /** Hits and clicks go to its parts. */
    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bar.removePlayer(player);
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
        this.entityData.set(PHASE, (byte) 1); // phases 2 and 3 are entered again on the next tick
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<VentKraken>("main", 8, test -> test.setAndContinue(test.animatable().isGazing() ? LOOK : IDLE)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.WARDEN_HEARTBEAT;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 100;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ELDER_GUARDIAN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.WARDEN_DEATH;
    }

    @Override
    protected float getSoundVolume() {
        return 5;
    }

    @Override
    public float getVoicePitch() {
        return 0.5f;
    }
}
