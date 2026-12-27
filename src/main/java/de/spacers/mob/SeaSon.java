package de.spacers.mob;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.stream.Stream;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.BodyPart;
import de.spacers.world.Triton;
import de.spacers.world.TritonTerrain;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.InstrumentItem;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Triton, Neptune's son (docs/planeten/triton-boss.md, Teil 13zz16): a merman on two fishes' tails in the middle of the horn ({@link TritonTerrain#HORN_X}), who calls his father through the
 * ice because no air carries it. His rings run through the ice and strike whoever stands on it, not whoever jumps. His scales are hard; but warmth breaks the clear ice he stands on
 * ({@link #givesWay}), and then his tails are stuck and he can be hurt. From two thirds of his life on the holes blow as geysers, and falling on him counts three times; from one third
 * on he rides one up himself and comes down head first. He does not die: he holds out his horn, and his father answers. Everything lies round {@link #home}, his feet's place on the ice.
 */
public class SeaSon extends Monster implements GeoEntity, GanymedeMob.Parted {
    static final float HEALTH = 360, SCRATCH = 1, FAIR = 40, RING = 6, SWEEPS = 9, FALLS_ON = 14;
    static final int HEAL_AFTER = 100, LEAVE_AFTER = 1_200, TIRED = 30, ALONE = 300, HOLES = 10;
    /** So long he watches his step once he is free again. */
    static final int STEADY = 100;
    /** Ticks into an act: blows into the ice, blows the geysers, blows out the torches, his tails strike; rides over whoever he is after, stays where he is, falls; how long he is stuck after that. */
    static final int CALLS = 24, GUSHES = 46, PUFFS = 12, STRIKES = 14, HOVERS = 36, AIMED = 80, FALLS = 100, DAZED = 90;
    /** The end, ticks after somebody took the horn: all is still, his father breathes, he rides up to see him. */
    static final int STILL = 60, ANSWER = 130, UP = 170, SEES = 900;
    /** How long geysers blow in the fight, ticks; how high he rides one. */
    static final int GUST = 160;
    static final double HIGH = 34;
    /** From {@link #home}: where the fight is, how far he goes himself. Radius of a hole; so near to him it takes his footing. How far his tails reach, how far he blows, how deep he sinks. */
    static final double ARENA = 27, ROOM = 12, HOLE = 2.7, FOOTING = 7, REACH = 9.5, BREATH = 17, SINKS = 3, WALKS = 0.12;
    /** Rings to a call, ticks from one to the next (a jump lasts 56 here), blocks a tick. */
    public static final int RINGS = 3, NEXT = 36;
    public static final double SPEED = 0.6;
    /** Falling this far makes a blow count three times. */
    private static final double DROP = 6;

    /** What he does and how long. */
    public enum Act {
        REST("misc.idle", "coil", 0), CALL("call", "coil", 120), SURGE("surge", "coil", 60), PUFF("puff", "coil", 40), SWEEP("sweep", "sweeps", 30), STUCK("stuck", "held", 160), RIDE("call", "leaps", FALLS),
        PLUNGE("plunge", "leaps", 0), YIELD("yield", "coil", 600), ANSWER("gaze", "coil", SEES), LISTEN("gaze", "coil", 0);

        final RawAnimation shown, tails;
        final int ticks;

        Act(String name, String tails, int ticks) {
            this.shown = RawAnimation.begin().thenLoop(name);
            this.tails = RawAnimation.begin().thenLoop(tails);
            this.ticks = ticks;
        }
    }

    private static final Act[] ACTS = Act.values();
    private static final RawAnimation SLITHER = RawAnimation.begin().thenLoop("slither"), FLOW = RawAnimation.begin().thenLoop("flow");
    private static final EntityDataAccessor<Byte> ACT = SynchedEntityData.defineId(SeaSon.class, EntityDataSerializers.BYTE);
    /** When he last blew into the ice (game time), and where: from there the rings run. */
    private static final EntityDataAccessor<Long> BLEW = SynchedEntityData.defineId(SeaSon.class, EntityDataSerializers.LONG);
    private static final EntityDataAccessor<Vector3fc> MIDDLE = SynchedEntityData.defineId(SeaSon.class, EntityDataSerializers.VECTOR3);
    /** Tails, hips, trunk, head: middle in blocks (x to his left, y up), width, height. */
    private static final double[][] BODY = {{4.2, 2.8, 0, 5.4, 5.6}, {-4.2, 2.8, 0, 5.4, 5.6}, {0, 6.4, 0, 3.8, 2.6}, {0, 9.6, 0, 4.6, 3.8}, {0, 12.9, 0, 3, 3}};

    /** Instead of his hips while he holds out his horn: its mouthpiece, low enough for anybody. */
    private static final double[] HELD_OUT = {0, 3.4, -7.6, 3.2, 5.6};

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bar = new ServerBossEvent(UUID.randomUUID(), this.getDisplayName(), BossEvent.BossBarColor.BLUE, BossEvent.BossBarOverlay.NOTCHED_6);
    private final GanymedeMob.Part[] parts = GanymedeMob.Part.of(this, BODY.length);
    private @Nullable BlockPos home;
    private int clock, lonely, attacks, swings, phase = 1, puffed, steady;
    /** Middles of the holes in his ice, the oldest first; and where the next geysers will blow. */
    private final List<BlockPos> holes = new ArrayList<>(), vents = new ArrayList<>();
    /** Which rings have struck whom: ring i of the last call as bit i. */
    private final Map<Entity, Integer> struckBy = new WeakHashMap<>();

    public SeaSon(EntityType<? extends SeaSon> type, Level level) {
        super(type, level);
        this.xpReward = 500;
        this.noPhysics = true;
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, HEALTH).add(Attributes.ATTACK_DAMAGE, SWEEPS).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 64);
    }

    /** Every two seconds on Triton: whoever comes near the horn finds him there. */
    static void stands(ServerLevel level) {
        BlockPos horn = new BlockPos(TritonTerrain.HORN_X, TritonTerrain.HORN_Y, TritonTerrain.HORN_Z);
        if (level.getPlayers(p -> p.blockPosition().closerThan(horn, 200)).isEmpty() || !level.isPositionEntityTicking(horn)
                || !ChunkPos.rangeClosed(ChunkPos.containing(horn), 2).allMatch(c -> level.areEntitiesLoaded(c.pack())) // he may have been left anywhere on his ice
                || !level.getEntitiesOfClass(SeaSon.class, new AABB(horn).inflate(80)).isEmpty()) return;
        SeaSon son = Content.TRITON.get().create(level, EntitySpawnReason.TRIGGERED);
        if (son == null) return;
        son.home = horn;
        son.snapTo(son.feet(), 90, 0);
        level.addFreshEntity(son);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ACT, (byte) 0).define(BLEW, -10_000L).define(MIDDLE, new Vector3f());
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
        super.onSyncedDataUpdated(data);
        if (ACT.equals(data)) this.clock = 0;
    }

    public Act act() {
        return ACTS[this.entityData.get(ACT)];
    }

    void set(Act act) {
        this.entityData.set(ACT, (byte) act.ordinal());
        this.clock = 0;
    }

    /** Whether he can be fought at all. */
    private boolean fights() {
        return this.home != null && this.isAlive() && this.act().compareTo(Act.YIELD) < 0;
    }

    // --- what his client shows ---

    /** Radius of ring {@code i} of his last call; 0 before it sets out and once it has run out. */
    public double ring(int i, float partial) {
        double r = (this.level().getGameTime() - this.entityData.get(BLEW) + partial - i * NEXT) * SPEED;
        return r > 0 && r < ARENA ? r : 0;
    }

    /** From where the rings run, on the ice. */
    public Vec3 middle() {
        return new Vec3(this.entityData.get(MIDDLE));
    }

    /** Radius of the ring under him that draws in until he comes down there; 0 when he does not. */
    public double mark(float partial) {
        return this.act() == Act.RIDE && this.clock > HOVERS ? 3.5 + 0.15 * (FALLS - this.clock - partial) : 0;
    }

    // --- shape ---

    @Override
    public void tick() {
        super.tick();
        if (!this.isAlive()) return;
        this.clock++;
        for (int i = 0; i < this.parts.length; i++) {
            double[] b = i == 2 && this.act() == Act.YIELD ? HELD_OUT : BODY[i];
            this.parts[i].place(this.position().add(VentKraken.toWorld(b[0], b[1] - b[4] / 2, b[2], this.yBodyRot)), b[3], b[4]);
        }
    }

    private Vec3 feet() {
        return Vec3.atBottomCenterOf(this.home == null ? this.blockPosition() : this.home);
    }

    private double off(Vec3 at) {
        return Math.hypot(at.x - this.getX(), at.z - this.getZ());
    }

    // --- fight ---

    private boolean inArena(Entity e) {
        Vec3 d = e.position().subtract(this.feet());
        return d.horizontalDistance() < ARENA && d.y > -9 && d.y < 75;
    }

    private List<LivingEntity> victims(ServerLevel level) {
        List<LivingEntity> prey = new ArrayList<>(level.getPlayers(p -> NeptuneMob.prey(p) && this.inArena(p)));
        if (this.getTarget() != null && !(this.getTarget() instanceof ServerPlayer) && this.getTarget().isAlive()) prey.add(this.getTarget());
        return prey;
    }

    private void sound(ServerLevel level, SoundEvent sound, float loud, float pitch) {
        level.playSound(null, BlockPos.containing(this.position().add(0, 9, 0)), sound, SoundSource.HOSTILE, loud, pitch);
    }

    /** His horn: one of vanilla's eight, an octave down. */
    private void horn(ServerLevel level, int which, float pitch) {
        this.sound(level, SoundEvents.GOAT_HORN_SOUND_VARIANTS.get(which).value(), 9, pitch);
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        this.setDeltaMovement(Vec3.ZERO); // no gas carries him: he rides it as he likes
        if (this.home == null) this.home = this.blockPosition(); // summoned by command
        List<LivingEntity> prey = this.victims(level);
        List<ServerPlayer> players = level.getPlayers(p -> p.isAlive() && !p.isSpectator() && this.inArena(p));
        if (this.tickCount % 10 == 0) {
            for (ServerPlayer p : new ArrayList<>(this.bar.getPlayers())) if (!players.contains(p) || !this.fights()) this.bar.removePlayer(p);
            if (this.fights()) for (ServerPlayer p : players) this.bar.addPlayer(p);
        }
        this.bar.setProgress(this.getHealth() / this.getMaxHealth());
        this.lonely = players.isEmpty() && prey.isEmpty() ? this.lonely + 1 : 0;
        if (this.fights()) {
            if (this.lonely > HEAL_AFTER && this.tickCount % 20 == 0) this.heal(4);
            if (this.lonely == LEAVE_AFTER) this.calm();
        }
        if ((this.lonely > LEAVE_AFTER || this.act() == Act.LISTEN) && this.tickCount % 20 == 0) this.holes.removeIf(p -> this.freezes(level, p));
        LivingEntity near = prey.stream().min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
        this.look(near);
        this.rings(level, prey);
        if (this.puffed > 0) this.puffed--;
        if (this.steady > 0) this.steady--;
        double y = this.feet().y;
        switch (this.act()) {
            case REST -> this.rest(level, near);
            case CALL -> {
                if (this.clock == CALLS - 8) this.horn(level, 5, 0.5f);
                if (this.clock == CALLS) {
                    this.struckBy.clear();
                    this.entityData.set(MIDDLE, new Vector3f((float) this.getX(), (float) y, (float) this.getZ()));
                    this.entityData.set(BLEW, level.getGameTime());
                    this.sound(level, SoundEvents.WARDEN_SONIC_BOOM, 6, 0.5f);
                }
            }
            case SURGE -> this.surge(level, near);
            case PUFF -> {
                if (this.clock >= PUFFS && this.clock % 5 == 2) this.puff(level, prey);
            }
            case SWEEP -> {
                if (this.clock != STRIKES) break;
                this.sound(level, SoundEvents.PLAYER_ATTACK_SWEEP, 4, 0.4f);
                for (LivingEntity e : prey) if (this.off(e.position()) < REACH && e.getY() < this.getY() + 6) this.blow(level, e, SWEEPS, e.position().subtract(this.position()).multiply(1, 0, 1).normalize().add(0, 0.3, 0), 1.2);
            }
            case STUCK -> {
                y -= SINKS * Mth.clamp((this.act().ticks - this.clock) / 12.0, 0, 1);
                if (this.clock % 20 == 5) this.sound(level, SoundEvents.GLASS_BREAK, 2, 0.6f);
            }
            case RIDE -> {
                if (this.clock == 1) {
                    this.horn(level, 7, 0.5f);
                    this.gush(level, this.blockPosition(), FALLS);
                }
                if (near != null && this.clock > HOVERS && this.clock < AIMED) this.stride(near.position(), 0.35, ARENA - 9);
                y += HIGH;
            }
            case PLUNGE -> {
                if (this.getY() < y + 2) this.lands(level, prey);
            }
            case ANSWER -> y += this.answer(level);
            case LISTEN -> {
                if (this.tickCount % 5 == 0 && !level.getEntitiesOfClass(Player.class, new AABB(this.home).inflate(ARENA), p -> p.isUsingItem() && p.getUseItem().getItem() instanceof InstrumentItem).isEmpty())
                    this.calm(); // somebody calls him out again
            }
            default -> {}
        }
        double dy = y - this.getY(), quick = this.act() == Act.PLUNGE ? 1.7 : this.act() == Act.STUCK ? 0.6 : this.act() == Act.RIDE ? 1.1 : 0.4;
        if (dy != 0) this.setPos(this.getX(), this.getY() + Mth.clamp(dy, -quick, quick), this.getZ());
        if (this.act().ticks > 0 && this.clock >= this.act().ticks) switch (this.act()) {
            case RIDE -> this.set(Act.PLUNGE);
            case YIELD -> this.gives(level);
            case ANSWER -> this.set(Act.LISTEN);
            default -> this.set(Act.REST);
        }
    }

    /** As he was before anybody came. */
    private void calm() {
        this.setHealth(HEALTH);
        this.setTarget(null);
        this.phase = 1;
        this.attacks = 0;
        this.set(Act.REST);
    }

    private void look(@Nullable LivingEntity near) {
        Act act = this.act();
        float to = this.getYRot();
        if (act == Act.LISTEN || act == Act.ANSWER && this.clock > ANSWER) to = -90; // in the east his father stands under the horizon
        else if (near != null && act != Act.SWEEP && act != Act.STUCK && act != Act.PLUNGE && this.off(near.position()) > 1) to = (float) (Mth.atan2(near.getZ() - this.getZ(), near.getX() - this.getX()) * Mth.RAD_TO_DEG) - 90;
        this.setYRot(Mth.approachDegrees(this.getYRot(), to, act == Act.ANSWER ? 1.5f : 3.5f));
        this.yBodyRot = this.getYRot();
        boolean sees = near != null && (act == Act.REST || act == Act.YIELD || act == Act.STUCK);
        Vec3 d = sees ? near.getEyePosition().subtract(this.position().add(0, 13, 0)) : Vec3.ZERO;
        this.yHeadRot = Mth.approachDegrees(this.yHeadRot, sees ? (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90 : this.yBodyRot, 8);
        this.setXRot(Mth.approachDegrees(this.getXRot(), sees ? (float) (-Mth.atan2(d.y, d.horizontalDistance()) * Mth.RAD_TO_DEG) : 0, 5));
    }

    /** Towards {@code to}, but no further than {@code room} from the middle. */
    private void stride(Vec3 to, double fast, double room) {
        Vec3 feet = this.feet(), out = to.subtract(feet).multiply(1, 0, 1);
        if (out.length() > room) out = out.normalize().scale(room);
        Vec3 d = feet.add(out).subtract(this.position()).multiply(1, 0, 1);
        if (d.length() > fast) d = d.normalize().scale(fast);
        this.setPos(this.getX() + d.x, this.getY(), this.getZ() + d.z);
    }

    private void rest(ServerLevel level, @Nullable LivingEntity near) {
        if (near == null) { // he calls, and nobody hears it
            this.stride(this.feet(), WALKS, ROOM);
            if (this.clock > ALONE) this.set(Act.CALL);
            return;
        }
        double off = this.off(near.position());
        if (off > REACH - 3) this.stride(near.position(), WALKS, ROOM);
        if (this.clock < TIRED) return;
        if (off < REACH && near.getY() < this.getY() + 6 && this.swings < 2) { // twice, then he lifts his horn all the same
            this.swings++;
            this.set(Act.SWEEP);
            return;
        }
        if (this.phase > 1 && this.puffed == 0 && this.clock % 10 == 0 && this.torches(level).findAny().isPresent()) {
            this.puffed = 240;
            this.set(Act.PUFF);
            return;
        }
        if (this.ring(RINGS - 1, 0) > 0 || this.clock < 2 * TIRED) return; // not before the last ring has run out
        int now = this.getHealth() > HEALTH * 2 / 3 ? 1 : this.getHealth() > HEALTH / 3 ? 2 : 3;
        if (now > this.phase) { // what is new comes at once
            this.phase = now;
            this.attacks = 1;
        }
        this.swings = 0;
        this.set(switch (this.attacks++ % this.phase) {
            case 0 -> Act.CALL;
            case 1 -> Act.SURGE;
            default -> Act.RIDE;
        });
    }

    /** Whatever burns on the ice in front of him and can be blown out. */
    private Stream<BlockPos> torches(ServerLevel level) {
        int r = (int) BREATH;
        BlockPos at = BlockPos.containing(this.getX(), this.feet().y, this.getZ());
        return BlockPos.betweenClosedStream(at.offset(-r, 0, -r), at.offset(r, 1, r)).filter(p -> {
            BlockState s = level.getBlockState(p);
            return !s.isAir() && Triton.burns(s) && s.getFluidState().isEmpty() && s.getCollisionShape(level, p).isEmpty() && this.before(Vec3.atCenterOf(p));
        });
    }

    /** In front of him, as far as he blows. */
    private boolean before(Vec3 at) {
        Vec3 d = at.subtract(this.position()).multiply(1, 0, 1);
        return d.length() < BREATH && d.normalize().dot(Vec3.directionFromRotation(0, this.yBodyRot)) > 0.45;
    }

    private void puff(ServerLevel level, List<LivingEntity> prey) {
        this.sound(level, SoundEvents.BREEZE_SHOOT, 5, 0.5f);
        for (BlockPos p : this.torches(level).map(BlockPos::immutable).toList()) level.destroyBlock(p, true, this);
        Vec3 way = Vec3.directionFromRotation(0, this.yBodyRot), mouth = this.position().add(way.scale(6)).add(0, 6, 0);
        for (int i = 0; i < 30; i++) {
            Vec3 v = way.yRot((this.random.nextFloat() - 0.5f) * 1.6f).add(0, -0.35 * this.random.nextDouble(), 0);
            level.sendParticles(ParticleTypes.CLOUD, true, true, mouth.x, mouth.y, mouth.z, 0, v.x, v.y, v.z, 1.1);
        }
        for (LivingEntity e : prey) if (this.before(e.position()) && e.getY() < this.getY() + 16) EuropaMob.drag(e, e.position().subtract(this.position()).multiply(1, 0, 1).normalize().scale(0.9).add(0, 0.15, 0));
    }

    private void blow(ServerLevel level, LivingEntity e, float damage, Vec3 way, double throwing) {
        if (e.hurtServer(level, this.damageSources().mobAttack(this), damage)) EuropaMob.drag(e, way.scale(throwing));
    }

    /** The rings run away from him through the ice: only whoever stands on it feels them. */
    private void rings(ServerLevel level, List<LivingEntity> prey) {
        Vec3 from = this.middle();
        for (int i = 0; i < RINGS; i++) {
            double r = this.ring(i, 0);
            if (r > 0) for (LivingEntity e : prey) {
                Vec3 d = e.position().subtract(from);
                if (!e.onGround() || Math.abs(d.horizontalDistance() - r) > SPEED || Math.abs(d.y) > 7 || (this.struckBy.getOrDefault(e, 0) >> i & 1) != 0) continue;
                this.struckBy.merge(e, 1 << i, (a, b) -> a | b);
                if (e.hurtServer(level, this.damageSources().sonicBoom(this), RING)) EuropaMob.drag(e, d.multiply(1, 0, 1).normalize().scale(0.5).add(0, 0.12, 0));
            }
        }
    }

    // --- his ice ---

    /** Warmth at {@code warm} has eaten into the ice for three seconds: on his place it does not go off block by block, it breaks. */
    public static boolean givesWay(ServerLevel level, BlockPos warm) {
        for (SeaSon son : level.getEntitiesOfClass(SeaSon.class, new AABB(warm).inflate(ARENA + ROOM))) {
            if (!son.fights() || son.lonely > 0 || warm.getY() > son.feet().y + 1 || warm.getY() < son.feet().y - TritonTerrain.HORN_ICE || son.feet().subtract(Vec3.atBottomCenterOf(warm)).horizontalDistance() > TritonTerrain.HORN_IN + 4) continue;
            if (!son.hole(level, warm)) return false; // in a hole there is warmth goes on as everywhere
            if (son.off(Vec3.atCenterOf(warm)) < FOOTING && son.steady == 0 && son.act() != Act.RIDE && son.act() != Act.PLUNGE) son.sinks(level);
            return true;
        }
        return false;
    }

    private void sinks(ServerLevel level) {
        this.set(Act.STUCK);
        this.steady = Act.STUCK.ticks + STEADY;
        this.sound(level, SoundEvents.WARDEN_HURT, 6, 0.8f);
        for (ServerPlayer p : this.bar.getPlayers()) p.sendOverlayMessage(Component.translatable("entity.spacers.triton.stuck"));
    }

    private Stream<BlockPos> cells(BlockPos hole) {
        int r = Mth.ceil(HOLE), y = this.feetY();
        return BlockPos.betweenClosedStream(hole.getX() - r, y - TritonTerrain.HORN_ICE, hole.getZ() - r, hole.getX() + r, y - 1, hole.getZ() + r).filter(p -> Math.hypot(p.getX() - hole.getX(), p.getZ() - hole.getZ()) <= HOLE);
    }

    private int feetY() {
        return Mth.floor(this.feet().y);
    }

    /** Opens a hole down to the dark ground; {@code false} where there is one. One too many, and the oldest freezes over. */
    private boolean hole(ServerLevel level, BlockPos at) {
        BlockPos hole = at.atY(this.feetY());
        for (BlockPos h : this.holes) if (h.closerThan(hole, HOLE)) return false;
        this.cells(hole).filter(p -> level.getBlockState(p).is(Content.CLEAR_NITROGEN_ICE.get())).map(BlockPos::immutable).toList().forEach(p -> level.setBlockAndUpdate(p, Blocks.AIR.defaultBlockState()));
        this.holes.add(hole);
        if (this.holes.size() > HOLES) this.holes.stream().filter(h -> this.freezes(level, h)).findFirst().ifPresent(this.holes::remove);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.CLEAR_NITROGEN_ICE.get().defaultBlockState()), true, true, hole.getX() + 0.5, hole.getY(), hole.getZ() + 0.5, 160, 1.5, 0.6, 1.5, 0.3);
        level.sendParticles(ParticleTypes.CLOUD, true, true, hole.getX() + 0.5, hole.getY(), hole.getZ() + 0.5, 50, 1.4, 0.8, 1.4, 0.12);
        level.playSound(null, hole, SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 5, 0.4f);
        return true;
    }

    /** A hole closes, once nobody and nothing lies in it. */
    private boolean freezes(ServerLevel level, BlockPos hole) {
        AABB in = new AABB(hole).inflate(HOLE, 0, HOLE).expandTowards(0, -TritonTerrain.HORN_ICE, 0);
        if (!level.getEntitiesOfClass(Entity.class, in, e -> e instanceof ItemEntity || e instanceof LivingEntity && !(e instanceof SeaSon)).isEmpty()) return false;
        this.cells(hole).filter(p -> level.getBlockState(p).isAir()).map(BlockPos::immutable).toList().forEach(p -> level.setBlockAndUpdate(p, Content.CLEAR_NITROGEN_ICE.get().defaultBlockState()));
        return true;
    }

    private void gush(ServerLevel level, BlockPos at, int ticks) {
        this.hole(level, at);
        Triton.blow(level, at.atY(this.feetY() - TritonTerrain.HORN_ICE), ticks);
    }

    /** The spring tide: what is open already, one hole under whoever he is after, and more of them the longer it goes on. */
    private void surge(ServerLevel level, @Nullable LivingEntity near) {
        if (this.clock == 1) {
            this.horn(level, 6, 0.6f);
            this.vents.clear();
            this.vents.addAll(this.holes.subList(Math.max(0, this.holes.size() - 3), this.holes.size()));
            if (near != null) this.vent(near.position());
            for (int tries = 0; tries < 40 && this.vents.size() < 2 + 2 * this.phase; tries++) {
                double a = 2 * Math.PI * this.random.nextDouble(), r = 5 + (TritonTerrain.HORN_IN - 9) * this.random.nextDouble();
                this.vent(this.feet().add(r * Math.cos(a), 0, r * Math.sin(a)));
            }
        }
        if (this.clock < GUSHES && this.clock % 3 == 0) for (BlockPos p : this.vents) level.sendParticles(ParticleTypes.CLOUD, true, true, p.getX() + 0.5, p.getY() + 0.2, p.getZ() + 0.5, 6, 1, 0.1, 1, 0.02 + 0.004 * this.clock);
        if (this.clock == GUSHES) for (BlockPos p : this.vents) this.gush(level, p, GUST);
    }

    /** A place for a geyser, if it is on his ice, clear of the others and of himself. */
    private void vent(Vec3 at) {
        BlockPos p = BlockPos.containing(at.x, this.feet().y, at.z);
        if (this.off(at) < FOOTING + 2 || at.subtract(this.feet()).horizontalDistance() > TritonTerrain.HORN_IN - 3 || this.vents.stream().anyMatch(v -> v.closerThan(p, 6))) return;
        this.vents.add(p);
    }

    /** Head first out of the sky. */
    private void lands(ServerLevel level, List<LivingEntity> prey) {
        for (LivingEntity e : prey) if (this.off(e.position()) < 6 && e.getY() < this.getY() + 5) this.blow(level, e, FALLS_ON, e.position().subtract(this.position()).multiply(1, 0, 1).normalize().add(0, 0.5, 0), 1.3);
        this.sound(level, SoundEvents.GENERIC_EXPLODE.value(), 8, 0.4f);
        this.hole(level, this.blockPosition());
        this.sinks(level);
        this.clock = Act.STUCK.ticks - DAZED;
    }

    // --- hurt ---

    /** Every blow counts as he hangs in the ice; three times if somebody falls on him; else his scales take it. */
    @Override
    public boolean hurtPart(ServerLevel level, GanymedeMob.Part part, DamageSource source, float amount) {
        Entity by = source.getEntity();
        if (by == null || by == this || !this.fights() || !this.inArena(by)) return false;
        boolean falls = source.getDirectEntity() == by && by.fallDistance > DROP, open = this.act() == Act.STUCK;
        level.playSound(null, part.blockPosition(), falls || open ? SoundEvents.WARDEN_HURT : SoundEvents.ARMADILLO_HURT_REDUCED, SoundSource.HOSTILE, 1.5f, falls || open ? 1.3f : 0.6f);
        if (falls) {
            EuropaMob.drag(by, new Vec3(0, 0.3, 0)); // off him again, and the fall is over
            this.setInvulnerableTime(0);
            return this.wound(level, source, 3 * Math.min(amount, FAIR));
        }
        if (!open && by instanceof ServerPlayer p) p.sendOverlayMessage(Component.translatable("entity.spacers.triton.hard"));
        return this.wound(level, source, Math.min(amount, open ? FAIR : SCRATCH));
    }

    private boolean wound(ServerLevel level, DamageSource source, float amount) {
        if (amount < this.getHealth()) return super.hurtServer(level, source, amount);
        this.setHealth(1);
        this.entityData.set(BLEW, -10_000L); // no ring runs on
        this.set(Act.YIELD);
        this.horn(level, 3, 0.7f);
        for (ServerPlayer p : this.bar.getPlayers()) p.sendOverlayMessage(Component.translatable("entity.spacers.triton.yields"));
        return true;
    }

    /** Straight at the entity: commands and the void, never a player's hit (those meet his parts). */
    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && super.hurtServer(level, source, amount);
    }

    // --- the answer ---

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (this.act() != Act.YIELD) return super.mobInteract(player, hand);
        if (this.level() instanceof ServerLevel level) this.gives(level);
        return InteractionResult.SUCCESS;
    }

    /** Somebody blows into his horn. */
    private void gives(ServerLevel level) {
        this.set(Act.ANSWER);
        this.setHealth(HEALTH);
        this.horn(level, 3, 0.5f);
        DamageSource source = this.damageSources().generic();
        for (ServerPlayer p : level.getPlayers(p -> !p.isSpectator() && this.inArena(p))) CriteriaTriggers.PLAYER_KILLED_ENTITY.trigger(p, this, source);
        this.dropFromLootTable(level, source, true);
        ExperienceOrb.award(level, this.position().add(VentKraken.toWorld(0, 2, -6, this.yBodyRot)), this.xpReward);
    }

    /** All is still; then, over the whole sky, his father. He rides up to see him. Returns how high over the ice. */
    private double answer(ServerLevel level) {
        if (this.clock == STILL) for (ServerPlayer p : level.getPlayers(this::inArena)) p.connection.send(new ClientboundStopSoundPacket(null, null));
        if (this.clock == ANSWER) for (ServerPlayer p : level.players()) {
            level.playSound(null, p.getX() + 24, p.getY() + 6, p.getZ(), Content.SEA_BREATH_SOUND.get(), SoundSource.AMBIENT, 8, 0.6f);
            p.sendSystemMessage(Component.translatable("entity.spacers.triton.answer"));
        }
        if (this.clock < UP) return 0;
        if (this.clock == UP) {
            this.gush(level, this.blockPosition(), SEES - UP);
            this.holes.stream().filter(h -> this.off(Vec3.atCenterOf(h)) > FOOTING).limit(3).toList().forEach(h -> this.gush(level, h, SEES - UP)); // and whoever likes comes along
        }
        return this.clock < SEES - 80 ? HIGH : 0;
    }

    // --- plumbing ---

    @Override
    public boolean pickable(GanymedeMob.Part part) {
        return true;
    }

    @Override
    public boolean solid(GanymedeMob.Part part) {
        return false;
    }

    @Override
    public void recreateFromPacket(ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        GanymedeMob.Part.number(this.parts, packet);
    }

    @Override
    public boolean isMultipartEntity() {
        return true;
    }

    @Override
    public BodyPart<?>[] getParts() {
        return this.parts;
    }

    @Override
    protected void registerGoals() {
        // he does everything in customServerAiStep
    }

    @Override
    public void travel(Vec3 input) {
        // he moves himself
    }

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

    /** Hits and clicks go to his parts. */
    @Override
    public boolean isPickable() {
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
        out.store("holes", BlockPos.CODEC.listOf(), this.holes);
        out.putBoolean("answered", this.act() == Act.ANSWER || this.act() == Act.LISTEN);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        in.read("home", BlockPos.CODEC).ifPresent(p -> this.home = p);
        this.holes.clear();
        in.read("holes", BlockPos.CODEC.listOf()).ifPresent(this.holes::addAll);
        this.set(in.getBooleanOr("answered", false) ? Act.LISTEN : this.getHealth() > 1 ? Act.REST : Act.YIELD); // beaten he does not fight on
        if (this.hasCustomName()) this.bar.setName(this.getDisplayName());
    }

    /** Three at once: his tails, what the rest of him does, his hair. */
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<SeaSon>("tails", 8, test -> {
            SeaSon son = test.animatable();
            return test.setAndContinue(son.act() == Act.REST && Math.hypot(son.getX() - son.xo, son.getZ() - son.zo) > 0.02 ? SLITHER : son.act() == Act.ANSWER && son.clock > UP && son.clock < SEES - 60 ? Act.RIDE.tails : son.act().tails);
        }), new AnimationController<SeaSon>("main", 6, test -> test.setAndContinue(test.animatable().act().shown)), new AnimationController<SeaSon>("flow", 0, test -> test.setAndContinue(FLOW)));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return null; // hurtPart
    }
}
