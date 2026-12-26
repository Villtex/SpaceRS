package de.spacers.mob;

import java.util.HashSet;
import java.util.Set;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.util.GeckoLibUtil;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * The trident of the god of the sea once it has left his hand (docs/planeten/neptun-boss.md): it flies straight, breaks the pillars it strikes and sticks. A click pulls it out,
 * then it goes along beside whoever holds it, small enough for their hand, and their next click throws it: the only thing that really hurts him. Left alone it flies back to him.
 * Its place is {@link #TIP} blocks behind its points.
 */
public class SeaTrident extends Entity implements GeoEntity {
    /** From its butt to its points, and from its place to them, blocks. */
    public static final double LONG = 21, TIP = 4;
    static final double SPEED = 2.2, WIDE = 3, GRIP = 8, REACHES = 100, HITS = 1.1, HOMING = 1.6, DIPS = 0.2;
    private static final float SMALL = 0.28f, GROWS = 9;
    /** Ticks it sticks, the first of two throws and one of a player's that missed; whoever pulls it out has at least so long. */
    static final int STICKS = 160, SHORT = 16, HOLDS = 80;

    public enum State {
        FLIES, STICKS, HELD, THROWN, RETURNS
    }

    private static final State[] STATES = State.values();
    private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(SeaTrident.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Integer> HOLDER = SynchedEntityData.defineId(SeaTrident.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Vector3fc> WAY = SynchedEntityData.defineId(SeaTrident.class, EntityDataSerializers.VECTOR3);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private @Nullable SeaGod god;
    private int left;
    private double flown, aimed;
    private boolean brief;
    /** Ticks since a player threw it, on both sides. */
    private int thrown;
    private final Set<Entity> struck = new HashSet<>();

    public SeaTrident(EntityType<? extends SeaTrident> type, Level level) {
        super(type, level);
        this.noPhysics = true;
    }

    /** He throws it from {@code from} at {@code at}; {@code brief}: it comes back soon, for he throws it again. */
    static @Nullable SeaTrident hurl(ServerLevel level, SeaGod god, Vec3 from, Vec3 at, boolean brief) {
        SeaTrident t = new SeaTrident(Content.SEA_TRIDENT.get(), level);
        t.god = god;
        t.brief = brief;
        t.entityData.set(WAY, at.subtract(from).normalize().toVector3f());
        t.aimed = at.distanceTo(from);
        t.setPos(from);
        return level.addFreshEntity(t) ? t : null;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder data) {
        data.define(STATE, (byte) 0).define(HOLDER, 0).define(WAY, new Vector3f(0, -1, 0));
    }

    public State state() {
        return STATES[this.entityData.get(STATE)];
    }

    private void set(State state) {
        this.entityData.set(STATE, (byte) state.ordinal());
    }

    public @Nullable Player holder() {
        return this.state() == State.HELD && this.level().getEntity(this.entityData.get(HOLDER)) instanceof Player p ? p : null;
    }

    /** Which way it points. */
    public Vec3 way() {
        Player p = this.holder();
        return p != null ? p.getLookAngle() : new Vec3(this.entityData.get(WAY));
    }

    /** How large it is, 1 as large as in his hand: small in a player's, and it grows again in flight. */
    public float size(float part) {
        return this.state() == State.HELD ? SMALL : this.state() == State.THROWN ? Math.min(1, SMALL + (this.thrown + part) / GROWS) : 1;
    }

    /** How far before its place it is drawn, blocks: just thrown, its shaft would run through its thrower's eyes. */
    public double ahead(float part) {
        return this.state() == State.THROWN ? (LONG - TIP) * this.size(part) * Math.max(0, 1 - (this.thrown + part) / GROWS) : 0;
    }

    @Override
    public void tick() {
        super.tick();
        this.thrown = this.state() == State.THROWN ? this.thrown + 1 : 0;
        if (this.holder() != null) this.setPos(this.holder().getEyePosition()); // on both sides, so that it does not lag behind
        if (!(this.level() instanceof ServerLevel level)) return;
        if (this.god == null || this.god.isRemoved()) {
            this.discard();
            return;
        }
        switch (this.state()) {
            case FLIES, THROWN -> this.fly(level);
            case STICKS -> {
                if (this.tickCount % 10 == 0) level.sendParticles(ParticleTypes.GLOW, true, true, this.getX(), this.getY(), this.getZ(), 6, 0.8, 0.8, 0.8, 0.02);
                if (--this.left <= 0) this.goHome(level);
            }
            case HELD -> {
                Player p = this.holder();
                if (--this.left <= 0 || p == null || !p.isAlive() || p.isSpectator() || !this.god.inArena(p)) this.goHome(level);
            }
            case RETURNS -> {
                Vec3 d = this.god.grip().subtract(this.position());
                double speed = Math.min(3, 0.3 + 0.12 * this.left++);
                if (d.length() <= speed + HOMING) this.discard();
                else this.setPos(this.position().add(d.normalize().scale(speed)));
            }
        }
    }

    private void goHome(ServerLevel level) {
        this.left = 0;
        this.entityData.set(WAY, this.god.grip().subtract(this.position()).normalize().toVector3f());
        this.set(State.RETURNS);
        level.playSound(null, this.blockPosition(), SoundEvents.TRIDENT_RETURN, SoundSource.HOSTILE, 4, 0.6f);
    }

    private void fly(ServerLevel level) {
        boolean back = this.state() == State.THROWN;
        Vec3 way = this.way(), tip = this.position().add(way.scale(TIP)), to = tip.add(way.scale(SPEED));
        BlockHitResult hit = level.clip(new ClipContext(tip, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
        Vec3 end = hit.getType() == HitResult.Type.MISS ? to : hit.getLocation();
        if (back) {
            if (this.god.pierced(level, this, this.position(), end)) return;
        } else for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(this.position(), end).inflate(3), e -> e != this.god && SeaGod.prey(e))) {
            AABB box = e.getBoundingBox().inflate(HITS);
            if ((box.contains(end) || box.clip(this.position(), end).isPresent()) && this.struck.add(e)) this.god.blow(level, e, way, 0.9);
        }
        this.flown += SPEED;
        if (!back && this.flown > this.aimed + 4) this.entityData.set(WAY, way.add(0, -DIPS, 0).normalize().toVector3f()); // past them it dips, else it would fly out through the gate
        if (hit.getType() == HitResult.Type.MISS) {
            this.setPos(this.position().add(way.scale(SPEED)));
            if (this.flown > REACHES) this.goHome(level);
            return;
        }
        this.setPos(end.subtract(way.scale(TIP - 1.2)));
        this.left = back || this.brief ? SHORT : STICKS;
        this.brief |= back;
        this.set(State.STICKS);
        level.playSound(null, this.blockPosition(), SoundEvents.TRIDENT_HIT_GROUND, SoundSource.HOSTILE, 5, 0.5f);
        level.playSound(null, this.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.HOSTILE, 4, 0.5f);
        this.god.shatter(level, hit.getBlockPos());
        if (!this.brief) this.god.tell(Component.translatable("entity.spacers.sea_trident.sticks"));
    }

    // --- in a player's hand ---

    @Override
    public InteractionResult interact(Player player, InteractionHand hand, Vec3 at) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
        if (!(this.level() instanceof ServerLevel level)) return InteractionResult.SUCCESS;
        if (this.state() == State.STICKS && !this.brief) {
            this.left = Math.max(this.left, HOLDS);
            this.entityData.set(HOLDER, player.getId());
            this.set(State.HELD);
            level.playSound(null, this.blockPosition(), SoundEvents.TRIDENT_RIPTIDE_1.value(), SoundSource.PLAYERS, 2, 0.8f);
            if (player instanceof ServerPlayer p) p.sendOverlayMessage(Component.translatable("entity.spacers.sea_trident.held"));
        } else if (this.holder() == player) this.hurlBack(level, player);
        return InteractionResult.SUCCESS;
    }

    private void hurlBack(ServerLevel level, Player player) {
        Vec3 way = player.getLookAngle();
        this.entityData.set(WAY, way.toVector3f());
        this.set(State.THROWN);
        this.setPos(player.getEyePosition());
        this.flown = 0;
        level.playSound(null, player.blockPosition(), SoundEvents.TRIDENT_THROW.value(), SoundSource.PLAYERS, 3, 0.7f);
    }

    /** A blow throws it too, and never harms it. */
    @Override
    public boolean skipAttackInteraction(Entity by) {
        if (this.level() instanceof ServerLevel level && by instanceof Player p && this.holder() == p) this.hurlBack(level, p);
        return true;
    }

    /** Who last held it; whose throw it was. */
    @Nullable Entity thrower() {
        return this.level().getEntity(this.entityData.get(HOLDER));
    }

    /** Stuck anybody can reach it; held it lies in front of its holder's eyes alone, so that whatever they click on throws it. */
    @Override
    public boolean isPickable() {
        return this.state() == State.STICKS || this.holder() instanceof Player p && (!this.level().isClientSide() || p.isLocalPlayer());
    }

    /** Round its place and the shaft behind it: one pulls it out wherever one gets hold of it. */
    @Override
    protected AABB makeBoundingBox(Vec3 at) {
        return new AABB(at, at.subtract(new Vec3(this.entityData.get(WAY)).scale(GRIP))).inflate(WIDE / 2);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (WAY.equals(key)) this.setPos(this.position()); // the box turns with it
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        return false;
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {}

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {}

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {}

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
