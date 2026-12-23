package de.spacers.mob;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.util.GeckoLibUtil;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.world.GanymedeTerrain;
import de.spacers.world.JovianDensity;
import de.spacers.world.LowGravity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.entity.PartEntity;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * The life of Ganymede (docs/planeten/ganymed-kreaturen.md): two live off its magnetic field, two off its broken ground. The rift spanner (a hammock
 * across a rift that catches who falls in), the filing swarm (iron splinters round a magnet), the tipping slab (a trapdoor of ice) and the light
 * kite (a sail in the aurora on a thread, its stone with a mouth). None breathes (tag {@code can_breathe_under_water}).
 */
public final class GanymedeMob {
    /** No rift spanner across the listening post's shaft. */
    private static final int POST_KEEP = 50;

    private GanymedeMob() {}

    // --- spawning ---

    /** Every 5 seconds round each player on Ganymede, each kind in its own land; the three hunters rarer by day, the kites more often towards the poles. */
    public static void tick(LevelTickEvent.Post e) {
        if (!(e.getLevel() instanceof ServerLevel level) || level.dimension() != JovianDensity.GANYMEDE || level.getGameTime() % 100 != 0
                || !level.getGameRules().get(GameRules.SPAWN_MOBS)) return;
        RandomSource r = level.getRandom();
        long salt = JovianDensity.ganymedeSalt(level.getChunkSource().randomState());
        boolean night = level.getSkyDarken() >= 4, monsters = level.getDifficulty() != Difficulty.PEACEFUL && level.getGameRules().get(GameRules.SPAWN_MONSTERS);
        for (ServerPlayer p : level.players()) {
            // from high above, none of those below would count as near
            if (p.isSpectator() || p.getY() > GanymedeTerrain.height(p.getBlockX(), p.getBlockZ(), salt) + 40 + (inRift(p, salt) ? 48 : 0)) continue;
            if (JupiterMob.near(level, RiftSpanner.class, p, 96) == 0) hang(level, p, salt);
            if (!monsters) continue;
            if (r.nextInt(night ? 2 : 10) == 0 && JupiterMob.near(level, FilingSwarm.class, p, 80) < 2) spawn(level, p, salt, Content.FILING_SWARM.get());
            if (r.nextInt(night ? 2 : 10) == 0 && JupiterMob.near(level, TippingSlab.class, p, 80) < 2) spawn(level, p, salt, Content.TIPPING_SLAB.get());
            if (r.nextInt(night ? 2 : 10) == 0 && r.nextDouble() < 0.3 + Math.abs(p.getZ()) / 7_000 && JupiterMob.near(level, LightKite.class, p, 80) < 2) spawn(level, p, salt, Content.LIGHT_KITE.get());
        }
    }

    private static boolean inRift(Entity e, long salt) {
        return GanymedeTerrain.at(e.getBlockX(), e.getBlockZ(), salt).ground() == GanymedeTerrain.Ground.RIFT;
    }

    /** Tries a few columns 24 to 48 blocks from the player for the ground this kind lives on. */
    private static void spawn(ServerLevel level, Player player, long salt, EntityType<? extends Mob> type) {
        RandomSource r = level.getRandom();
        for (int i = 0; i < 12; i++) {
            double a = r.nextDouble() * Math.PI * 2, d = 24 + r.nextDouble() * 24;
            int x = Mth.floor(player.getX() + d * Math.cos(a)), z = Mth.floor(player.getZ() + d * Math.sin(a));
            if (!home(type, x, z, salt) || !level.getChunkSource().hasChunk(x >> 4, z >> 4)) continue;
            BlockPos at = new BlockPos(x, Mth.ceil(GanymedeTerrain.height(x, z, salt)), z);
            if (!level.getBlockState(at).isAir() || !level.getBlockState(at.below()).isSolidRender()) continue; // the land may have been changed since
            Mob mob = type.create(level, EntitySpawnReason.NATURAL);
            if (mob == null) return;
            mob.snapTo(x + 0.5, at.getY(), z + 0.5, r.nextFloat() * 360, 0);
            if (level.noCollision(mob)) level.addFreshEntity(mob);
            return;
        }
    }

    /** Swarms lie in the troughs of the bright land, slabs on the backs of its tilted blocks, kites stand on the dark land; all on nearly level ground. */
    static boolean home(EntityType<?> type, int x, int z, long salt) {
        GanymedeTerrain.Point p = GanymedeTerrain.at(x, z, salt);
        boolean dust = p.ground() == GanymedeTerrain.Ground.DARK, pale = p.ground() == GanymedeTerrain.Ground.BRIGHT || p.ground() == GanymedeTerrain.Ground.FROST;
        if (type == Content.LIGHT_KITE.get() ? p.region() != GanymedeTerrain.DARK && p.region() != GanymedeTerrain.POLAR || !dust && !pale
                : p.region() != GanymedeTerrain.BRIGHT || (type == Content.FILING_SWARM.get() ? !dust : !pale)) return false;
        for (int dx = -2; dx <= 2; dx += 2)
            for (int dz = -2; dz <= 2; dz += 2) if (Math.abs(GanymedeTerrain.height(x + dx, z + dz, salt) - p.height()) > 1.3) return false;
        return true;
    }

    /** Hangs a rift spanner in the rift nearby, if there is one. */
    private static void hang(ServerLevel level, Player player, long salt) {
        RandomSource r = level.getRandom();
        for (int i = 0; i < 24; i++) {
            int x = player.getBlockX() + r.nextInt(97) - 48, z = player.getBlockZ() + r.nextInt(97) - 48;
            if (Math.hypot(x - GanymedeTerrain.POST_X, z - GanymedeTerrain.POST_Z) < POST_KEEP || !level.getChunkSource().hasChunk(x >> 4, z >> 4)) continue;
            GanymedeTerrain.Point p = GanymedeTerrain.at(x, z, salt);
            if (p.ground() != GanymedeTerrain.Ground.RIFT || p.cap() - p.height() < 26) continue;
            RiftSpanner s = Content.RIFT_SPANNER.get().create(level, EntitySpawnReason.NATURAL);
            if (s == null) return;
            s.snapTo(x + 0.5, p.cap() - 9 - r.nextInt(12), z + 0.5, 0, 0);
            if (s.span(level)) level.addFreshEntity(s);
            return;
        }
    }

    // --- shared ---

    private static boolean prey(LivingEntity e) {
        return e.isAlive() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(e);
    }

    /** A hit that pushes its victim by {@code push} instead of Vanilla's knockback, which throws them far in this gravity. */
    private static boolean strike(ServerLevel level, Mob by, LivingEntity e, float damage, Vec3 push) {
        if (!e.hurtServer(level, by.damageSources().mobAttack(by), damage)) return false;
        EuropaMob.drag(e, push);
        return true;
    }

    private static void debris(ServerLevel level, Vec3 at, int count, double wide, double high) {
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.GANYMEDE_ICE.get().defaultBlockState()), at.x, at.y, at.z, count, wide, high, wide, 0.1);
    }

    private static double smooth(double v) {
        return v * v * (3 - 2 * v);
    }

    /** A creature with places of its own that can be stood on or hit. */
    interface Parted {
        boolean pickable(Part part);

        boolean solid(Part part);

        boolean hurtPart(ServerLevel level, Part part, DamageSource source, float amount);
    }

    /** One such place: a box that its creature sets on both sides each tick. */
    public static final class Part extends PartEntity<Mob> {
        final int index;
        private EntityDimensions size = EntityDimensions.scalable(1, 1);

        Part(Mob parent, int index) {
            super(parent);
            this.index = index;
        }

        void place(Vec3 at, double width, double height) {
            if (this.size.width() != (float) width || this.size.height() != (float) height) {
                this.size = EntityDimensions.scalable((float) width, (float) height);
                this.refreshDimensions();
            }
            this.setOldPosAndRot();
            this.setPos(at);
        }

        @Override
        public EntityDimensions getDimensions(Pose pose) {
            return this.size;
        }

        @Override
        public boolean isPickable() {
            return this.getParent().isAlive() && ((Parted) this.getParent()).pickable(this);
        }

        @Override
        public boolean canBeCollidedWith(@Nullable Entity other) {
            return this.getParent().isAlive() && ((Parted) this.getParent()).solid(this);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            return ((Parted) this.getParent()).hurtPart(level, this, source, amount);
        }

        @Override
        public InteractionResult interact(Player player, InteractionHand hand, Vec3 at) {
            return this.getParent().interact(player, hand, at);
        }

        @Override
        public boolean is(Entity other) {
            return this == other || this.getParent() == other;
        }

        @Override
        public boolean shouldBeSaved() {
            return false;
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder data) {}

        @Override
        protected void readAdditionalSaveData(ValueInput in) {}

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {}

        static Part[] of(Mob parent, int count) {
            Part[] all = new Part[count];
            for (int i = 0; i < count; i++) all[i] = new Part(parent, i);
            return all;
        }

        /** On the client: the ids the server's counter gave them (VentKraken). */
        static void number(Part[] parts, ClientboundAddEntityPacket packet) {
            for (int i = 0; i < parts.length; i++) parts[i].setId(packet.getId() + i + 1);
        }
    }

    // --- rift spanner ---

    /**
     * Rift spanner: a living hammock from wall to wall of a rift. Whoever falls in lands softly on it and can walk on it. A slime ball makes it draw
     * itself down and fling everyone on it up over the rim, on to the side they look to. It never defends itself.
     */
    public static class RiftSpanner extends PathfinderMob implements GeoEntity, Parted {
        /** Widths it can span; how far it sags, by its width; half its breadth; thickness of what one stands on. */
        static final double MIN = 5, MAX = 24, SAG = 0.075, BREADTH = 1.3, THICK = 0.2;
        /** From this high above it slows a fall. */
        static final double SOFT = 5;
        /** Ticks it draws itself, blocks it goes down; ticks it then rests; how far above the rim it flings. */
        public static final int TENSE = 26;
        static final double PULL = 1.4, OVER = 3.5;
        static final int REST = 40;
        private static final int PARTS = 9;
        private static final EntityDataAccessor<Float> WIDTH = SynchedEntityData.defineId(RiftSpanner.class, EntityDataSerializers.FLOAT);
        /** Direction of the band, degrees: from +x towards +z. */
        private static final EntityDataAccessor<Float> AXIS = SynchedEntityData.defineId(RiftSpanner.class, EntityDataSerializers.FLOAT);
        private static final EntityDataAccessor<Boolean> DRAWN = SynchedEntityData.defineId(RiftSpanner.class, EntityDataSerializers.BOOLEAN);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), TENSES = RawAnimation.begin().thenLoop("tense");
        private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
        private final Part[] parts = Part.of(this, PARTS);
        /** Who is on their way up, and for how many ticks more it looks after them. */
        private final Map<Entity, Integer> flung = new HashMap<>();
        /** Ticks since it began to draw itself or let go; loaded, it did neither: whoever stood on it must not fall through. */
        private int clock = TENSE;
        private int rest;
        /** Height of the ice above; not known (NaN) for one that was summoned and never spanned. */
        private double rim = Double.NaN;
        /** Client: how far the knot is swung down by who lands on it or jumps off, now and last tick, and its speed. */
        private float dip, dipO, swing;
        private int load;

        public RiftSpanner(EntityType<? extends RiftSpanner> type, Level level) {
            super(type, level);
        }

        public static AttributeSupplier.Builder attributes() {
            return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.KNOCKBACK_RESISTANCE, 1);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(WIDTH, 0f);
            builder.define(AXIS, 0f);
            builder.define(DRAWN, false);
        }

        /** From wall to wall, 0 while it hangs nowhere. */
        public float width() {
            return this.entityData.get(WIDTH);
        }

        private Vec3 axis() {
            return Vec3.directionFromRotation(0, this.entityData.get(AXIS) - 90);
        }

        // --- where the band runs (both sides) ---

        /** Height of the band above its knot at rest, u from -1 (one wall) over 0 (the knot) to 1, the knot pulled down by {@code pull}. */
        public static double curve(double u, double width, double pull) {
            return SAG * width * u * u - pull * (1 - Math.abs(u));
        }

        /** How far the knot is pulled down: drawing itself, and on the client swinging. */
        public double pull(float part) {
            double drawn = this.entityData.get(DRAWN) ? PULL * smooth(Math.min(1, (this.clock + part) / TENSE)) : 0;
            return drawn + Mth.lerp(part, this.dipO, this.dip);
        }

        private void placeParts() {
            double w = width(), pull = this.entityData.get(DRAWN) ? PULL * smooth(Math.min(1, this.clock / (double) TENSE)) : 0;
            Vec3 axis = axis();
            for (Part p : parts) {
                double u = (p.index + 0.5) / PARTS * 2 - 1;
                p.place(w == 0 ? this.position() : this.position().add(axis.x * u * w / 2, curve(u, w, pull), axis.z * u * w / 2), w == 0 ? 0.5 : 2 * BREADTH - 0.4, THICK);
            }
        }

        @Override
        public boolean pickable(Part part) {
            return width() > 0;
        }

        /** Not just after it has let go: those it flings are still under it. */
        @Override
        public boolean solid(Part part) {
            return width() > 0 && (this.entityData.get(DRAWN) || this.clock > 14);
        }

        @Override
        public boolean hurtPart(ServerLevel level, Part part, DamageSource source, float amount) {
            return this.hurtServer(level, source, amount);
        }

        /** Those above the band no further than {@code high}, with their height over it. */
        private Map<Entity, Double> above(double high) {
            Map<Entity, Double> all = new HashMap<>();
            double w = width();
            if (w == 0) return all;
            Vec3 axis = axis();
            for (Entity e : level().getEntities(this, this.getBoundingBox().inflate(w / 2, high + 2, w / 2), e -> !(e instanceof PartEntity) && !e.isSpectator() && !e.isPassenger())) {
                Vec3 d = e.position().subtract(this.position());
                double along = d.x * axis.x + d.z * axis.z, across = Math.abs(d.z * axis.x - d.x * axis.z);
                if (Math.abs(along) > w / 2 || across > BREADTH + 0.4) continue;
                double over = d.y - curve(along / w * 2, w, this.entityData.get(DRAWN) ? PULL * smooth(Math.min(1, this.clock / (double) TENSE)) : 0) - THICK;
                if (over > -0.6 && over < high) all.put(e, over);
            }
            return all;
        }

        // --- hanging itself up ---

        /** Finds the narrowest way between two walls here and hangs in the middle of it; false if there is none. */
        boolean span(Level level) {
            double best = MAX + 1, from = 0;
            int turn = 0;
            for (int k = 0; k < 8; k++) {
                Vec3 dir = Vec3.directionFromRotation(0, k * 22.5f - 90);
                double a = wall(level, dir), b = wall(level, dir.scale(-1));
                if (a + b >= best) continue;
                best = a + b;
                from = (a - b) / 2;
                turn = k;
            }
            if (best > MAX || best < MIN) return false;
            Vec3 dir = Vec3.directionFromRotation(0, turn * 22.5f - 90), mid = this.position().add(dir.scale(from));
            this.entityData.set(AXIS, turn * 22.5f);
            this.entityData.set(WIDTH, (float) best);
            this.setPos(mid);
            this.rim = this.getY();
            for (int s = -1; s <= 1; s += 2) {
                BlockPos.MutableBlockPos p = BlockPos.containing(mid.add(dir.scale(s * (best / 2 + 1.5)))).mutable();
                while (p.getY() < level.getMaxY() && !level.getBlockState(p).getCollisionShape(level, p).isEmpty()) p.move(0, 1, 0);
                this.rim = Math.max(this.rim, p.getY());
            }
            this.placeParts();
            return true;
        }

        private double wall(Level level, Vec3 dir) {
            for (double d = 0.5; d < MAX; d += 0.25) {
                BlockPos p = BlockPos.containing(this.position().add(dir.scale(d)).add(0, 0.8, 0));
                if (!level.isLoaded(p)) break;
                if (!level.getBlockState(p).getCollisionShape(level, p).isEmpty()) return d;
            }
            return MAX;
        }

        // --- behaviour ---

        @Override
        protected InteractionResult mobInteract(Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(Items.SLIME_BALL) || this.entityData.get(DRAWN) || this.rest > 0 || width() == 0) return super.mobInteract(player, hand);
            if (!this.level().isClientSide()) {
                stack.consume(1, player);
                this.entityData.set(DRAWN, true);
                this.clock = 0;
                this.playSound(SoundEvents.LEAD_TIED, 2, 0.5f);
            }
            return InteractionResult.SUCCESS;
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (!data.equals(DRAWN)) return;
            if (this.level().isClientSide() && !this.entityData.get(DRAWN) && this.tickCount > 5) { // let go: it swings up from where it was drawn to
                this.dip = this.dipO = (float) PULL;
                this.swing = -0.9f;
            }
            this.clock = 0;
        }

        @Override
        public void tick() {
            super.tick();
            this.clock++;
            this.setYRot(this.entityData.get(AXIS)); // the model's band runs along its x, across its front
            this.yBodyRot = this.yBodyRotO = this.yHeadRot = this.getYRot();
            this.placeParts();
            if (this.level() instanceof ServerLevel level) this.work(level);
            else this.sway();
            for (Map.Entry<Entity, Double> on : this.above(SOFT).entrySet()) {
                Entity e = on.getKey();
                e.resetFallDistance();
                Vec3 v = e.getDeltaMovement();
                if (v.y < -0.3 && e.canSimulateMovement()) e.setDeltaMovement(v.x * 0.9, Math.min(-0.3, v.y * 0.7), v.z * 0.9); // on the player's own client
            }
        }

        private void work(ServerLevel level) {
            if (this.rest > 0) this.rest--;
            if (width() == 0 && this.tickCount % 40 == 1) this.span(level); // summoned: looks for walls where it lies
            if (this.entityData.get(DRAWN) && this.clock > TENSE) this.fling();
            this.flung.entrySet().removeIf(f -> this.lead(f.getKey()) || f.setValue(f.getValue() - 1) <= 0);
        }

        private void fling() {
            Set<Entity> all = this.above(1.2).keySet(); // before the band is back up, above them
            this.entityData.set(DRAWN, false);
            this.rest = REST;
            this.playSound(SoundEvents.CROSSBOW_SHOOT, 2, 0.5f);
            this.playSound(SoundEvents.SLIME_JUMP, 2, 0.7f);
            for (Entity e : all) {
                double up = LowGravity.jumpStrength((Double.isNaN(this.rim) ? 4 : this.rim - e.getY()) + OVER, e.getGravity());
                EuropaMob.drag(e, new Vec3(0, up, 0));
                this.flung.put(e, 200);
            }
        }

        /** Once clear of the rim, a push over its edge: along the band, to the side they look to. */
        private boolean lead(Entity e) {
            if (e.isRemoved()) return true;
            if (e.getY() < this.rim + 0.8) return false;
            Vec3 axis = axis();
            double side = Vec3.directionFromRotation(0, e.getYRot()).dot(axis) < 0 ? -1 : 1, along = e.position().subtract(this.position()).dot(axis) * side;
            EuropaMob.drag(e, axis.scale(side * 0.1 * (width() / 2 - along + 3)).add(0, 0.2, 0)); // the air takes a tenth of it each tick
            return true;
        }

        /** Client: the band is a spring; whoever lands on it swings it. */
        private void sway() {
            int now = this.above(0.4).size();
            if (now > this.load) this.swing += 0.22f;
            else if (now < this.load) this.swing -= 0.12f;
            this.load = now;
            this.dipO = this.dip;
            this.swing = (this.swing - (this.dip - Math.min(0.35f, 0.15f * now)) * 0.22f) * 0.86f;
            this.dip += this.swing;
            if (this.random.nextInt(12) == 0 && width() > 0)
                this.level().addParticle(ParticleTypes.END_ROD, this.getRandomX(1.5), this.getY() - 0.2, this.getRandomZ(1.5), 0, -0.01, 0);
        }

        @Override
        public boolean isNoGravity() {
            return width() > 0 || super.isNoGravity();
        }

        @Override
        public void travel(Vec3 input) {
            if (width() > 0) this.setDeltaMovement(Vec3.ZERO);
            else super.travel(input);
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {}

        @Override
        public boolean isMultipartEntity() {
            return true;
        }

        @Override
        public PartEntity<?>[] getParts() {
            return parts;
        }

        @Override
        public void recreateFromPacket(ClientboundAddEntityPacket packet) {
            super.recreateFromPacket(packet);
            Part.number(parts, packet);
        }

        @Override
        protected void addAdditionalSaveData(ValueOutput out) {
            super.addAdditionalSaveData(out);
            out.putFloat("Width", width());
            out.putFloat("Axis", this.entityData.get(AXIS));
            out.putDouble("Rim", this.rim);
        }

        @Override
        protected void readAdditionalSaveData(ValueInput in) {
            super.readAdditionalSaveData(in);
            this.entityData.set(WIDTH, in.getFloatOr("Width", 0));
            this.entityData.set(AXIS, in.getFloatOr("Axis", 0));
            this.rim = in.getDoubleOr("Rim", Double.NaN);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<RiftSpanner>("main", 4, test -> test.setAndContinue(test.animatable().entityData.get(DRAWN) ? TENSES : IDLE)));
        }

        @Override
        public AnimatableInstanceCache getAnimatableInstanceCache() {
            return this.cache;
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.SLIME_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.SLIME_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 0.5f;
        }
    }

    // --- filing swarm ---

    /**
     * Filing swarm: splinters of iron that only a magnetic field holds together. A dark heap in the dust, until someone comes near, from twice as far if they
     * carry iron. Flies at them as a spear, stands up as a wall that throws shots back. A hard blow ({@link #HARD}) scatters it: for {@link #SCATTERED}
     * ticks its magnet lies bare and takes double damage. Iron ingots thrown down keep it busy.
     */
    public static class FilingSwarm extends DungeonMob {
        static final double SENSES = 12, BAIT = 16, SPEED = 0.8;
        static final float HARD = 5;
        static final int SCATTERED = 60, AIMS = 14, FLIES = 26, STICKS = 18, STANDS = 45, FEEDS = 160, CALM = 120;
        public static final byte HEAP = 0, HOVER = 1, SPEAR = 2, WALL = 3, BURST = 4;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(FilingSwarm.class, EntityDataSerializers.BYTE);
        private static final EntityDimensions LOW = EntityDimensions.scalable(1.3f, 0.6f), WIDE = EntityDimensions.scalable(2f, 2f);
        private static final RawAnimation LIES = RawAnimation.begin().thenLoop("heap"), IDLE = RawAnimation.begin().thenLoop("misc.idle"), LANCE = RawAnimation.begin().thenLoop("spear"),
                SHIELD = RawAnimation.begin().thenLoop("wall"), LOOSE = RawAnimation.begin().thenLoop("burst");
        private final Set<LivingEntity> hit = new HashSet<>();
        private int clock, pause, calm, fed;
        private Vec3 way = Vec3.ZERO;

        public FilingSwarm(EntityType<? extends FilingSwarm> type, Level level) {
            super(type, level, 10);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 32).add(Attributes.ATTACK_DAMAGE, 6).add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 2 * SENSES);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, HEAP);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (data.equals(STATE)) this.refreshDimensions();
        }

        @Override
        protected EntityDimensions getDefaultDimensions(Pose pose) {
            return switch (this.state()) {
                case HEAP, BURST -> LOW;
                case WALL -> WIDE;
                default -> super.getDefaultDimensions(pose);
            };
        }

        /** It senses, it does not look: no goals. */
        @Override
        protected void registerGoals() {}

        /** Whether someone carries iron: anything with iron in its name, of whatever mod. */
        static boolean ironclad(LivingEntity e) {
            java.util.function.Predicate<ItemStack> iron = s -> !s.isEmpty() && BuiltInRegistries.ITEM.getKey(s.getItem()).getPath().contains("iron");
            return e instanceof Player p ? p.getInventory().contains(iron) : java.util.Arrays.stream(net.minecraft.world.entity.EquipmentSlot.values()).anyMatch(slot -> iron.test(e.getItemBySlot(slot)));
        }

        private boolean senses(LivingEntity e) {
            double far = e.distanceToSqr(this);
            return prey(e) && far < 4 * SENSES * SENSES && (far < SENSES * SENSES || ironclad(e)) && this.hasLineOfSight(e);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            if (this.pause > 0) this.pause--;
            LivingEntity t = this.getTarget();
            if (t != null && (!prey(t) || t.distanceToSqr(this) > 32 * 32)) this.setTarget(t = null);
            if (t == null && this.tickCount % 5 == 0) {
                for (Player p : level.players()) if (this.senses(p) && (t == null || p.distanceToSqr(this) < t.distanceToSqr(this))) t = p;
                if (t != null) this.setTarget(t);
            }
            switch (this.state()) {
                case BURST -> {
                    if (this.clock < SCATTERED) return;
                    this.playSound(SoundEvents.CHAIN_PLACE, 2, 0.6f);
                    this.pause = 20;
                    this.setState(HOVER);
                }
                case SPEAR -> this.spear(level, t);
                case WALL -> {
                    if (t == null || this.clock > STANDS) this.setState(HOVER);
                    else {
                        EuropaMob.face(this, t.position().subtract(this.position()), false, 12);
                        this.glide(t.position().subtract(this.position()).multiply(1, 0, 1).normalize().scale(0.05));
                    }
                }
                default -> {
                    ItemEntity bait = this.pause > 0 ? null : this.bait(level);
                    if (this.state() == HEAP) {
                        if (t == null && bait == null) return;
                        this.playSound(SoundEvents.CHAIN_PLACE, 2, 0.8f);
                        this.pause = Math.max(this.pause, 15);
                        this.setState(HOVER);
                    } else if (bait != null) this.feed(level, bait);
                    else if (t != null) this.circle(level, t);
                    else if (++this.calm > CALM) this.setState(HEAP);
                    else this.glide(Vec3.ZERO);
                }
            }
            if (t != null) this.calm = 0;
        }

        /** The nearest iron ingot lying about. */
        private @Nullable ItemEntity bait(ServerLevel level) {
            ItemEntity best = null;
            for (ItemEntity i : level.getEntitiesOfClass(ItemEntity.class, this.getBoundingBox().inflate(BAIT), i -> i.isAlive() && i.getItem().is(Items.IRON_INGOT)))
                if (best == null || i.distanceToSqr(this) < best.distanceToSqr(this)) best = i;
            return best;
        }

        /** Hovers over the iron and grinds it down, one ingot after the other. */
        private void feed(ServerLevel level, ItemEntity bait) {
            Vec3 to = bait.position().add(0, 0.2, 0).subtract(this.position());
            this.glide(to.length() > 0.6 ? to.normalize().scale(Math.min(0.3, to.length() * 0.2)) : Vec3.ZERO);
            if (to.length() > 1) return;
            if (++this.fed % 8 == 0) {
                level.sendParticles(ParticleTypes.CRIT, bait.getX(), bait.getY() + 0.3, bait.getZ(), 6, 0.2, 0.1, 0.2, 0.2);
                this.playSound(SoundEvents.GRINDSTONE_USE, 0.4f, 1.8f);
            }
            if (this.fed < FEEDS) return;
            this.fed = 0;
            ItemStack left = bait.getItem().copy();
            left.shrink(1);
            if (left.isEmpty()) bait.discard();
            else bait.setItem(left);
        }

        /** Round its prey at a distance, then it aims or raises itself as a wall. */
        private void circle(ServerLevel level, LivingEntity t) {
            Vec3 off = this.position().subtract(t.position()).multiply(1, 0, 1);
            double far = Math.max(0.1, off.horizontalDistance()), a = Math.atan2(off.z, off.x) + 0.35;
            Vec3 to = t.position().add(6 * Math.cos(a), 0.9, 6 * Math.sin(a)).subtract(this.position());
            this.glide(to.normalize().scale(Math.min(0.28, to.length() * 0.15)));
            EuropaMob.face(this, off.scale(-1), false, 20);
            if (this.pause > 0 || far > 14 || !this.hasLineOfSight(t)) return;
            if (this.clock > 30 && this.random.nextInt(3) == 0) {
                this.setState(WALL);
                this.playSound(SoundEvents.IRON_DOOR_CLOSE, 1.2f, 0.7f);
            } else {
                this.hit.clear();
                this.setState(SPEAR);
                this.playSound(SoundEvents.TRIDENT_RETURN, 1.5f, 0.6f);
            }
        }

        /** Takes aim, flies in a straight line, sticks for a moment in what it meets. */
        private void spear(ServerLevel level, @Nullable LivingEntity t) {
            if (this.clock <= AIMS) {
                if (t != null) this.way = EuropaMob.middle(t).subtract(EuropaMob.middle(this)).normalize();
                EuropaMob.face(this, this.way, true, 40);
                this.setDeltaMovement(this.way.scale(-0.04));
                return;
            }
            int flown = this.clock - AIMS;
            if (flown > FLIES || (this.horizontalCollision || this.verticalCollision) && flown > 1) {
                if (flown <= FLIES) {
                    this.playSound(SoundEvents.TRIDENT_HIT_GROUND, 1.5f, 0.7f);
                    this.clock = AIMS + FLIES + 1; // stuck
                }
                this.setDeltaMovement(Vec3.ZERO);
                if (this.clock < AIMS + FLIES + STICKS) return;
                this.pause = 25 + this.random.nextInt(20);
                this.setXRot(0);
                this.setState(HOVER);
                return;
            }
            this.setDeltaMovement(this.way.scale(SPEED));
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(0.35), e -> e != this && !(e instanceof FilingSwarm) && prey(e)))
                if (this.hit.add(e)) strike(level, this, e, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), this.way.multiply(1, 0, 1).normalize().scale(0.3).add(0, 0.1, 0));
        }

        /** Floats on with this speed, about a block above the ground. */
        private void glide(Vec3 want) {
            Vec3 v = this.getDeltaMovement();
            BlockPos below = BlockPos.containing(this.getX(), this.getY() - 0.7, this.getZ());
            double lift = !this.level().getBlockState(below).getCollisionShape(this.level(), below).isEmpty() ? 0.05 : want.y == 0 ? -0.02 : 0;
            this.setDeltaMovement(v.x + (want.x - v.x) * 0.25, v.y + (want.y + lift - v.y) * 0.25, v.z + (want.z - v.z) * 0.25);
        }

        private boolean loose() {
            return this.state() == HEAP || this.state() == BURST;
        }

        @Override
        public boolean isNoGravity() {
            return !this.loose() || super.isNoGravity();
        }

        @Override
        public void travel(Vec3 input) {
            Vec3 v = this.getDeltaMovement();
            if (this.loose()) this.setDeltaMovement(v.x * 0.6, v.y - this.getGravity(), v.z * 0.6);
            this.move(MoverType.SELF, this.getDeltaMovement());
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean bare = this.state() == BURST;
            if (!super.hurtServer(level, source, bare ? amount * 2 : amount)) return false;
            if (source.getEntity() instanceof LivingEntity by && prey(by)) this.setTarget(by);
            if (!bare && amount >= HARD && this.isAlive()) {
                this.setState(BURST);
                this.setDeltaMovement(Vec3.ZERO);
                this.setXRot(0);
                this.playSound(SoundEvents.CHAIN_BREAK, 3, 0.6f);
                level.sendParticles(ParticleTypes.CRIT, this.getX(), this.getY() + 0.7, this.getZ(), 40, 0.3, 0.3, 0.3, 0.6);
            }
            return true;
        }

        @Override
        public ProjectileDeflection deflection(Projectile projectile) {
            return this.state() == WALL ? ProjectileDeflection.REVERSE : super.deflection(projectile);
        }

        @Override
        public void tick() {
            super.tick();
            if (this.level().isClientSide() && this.state() != HEAP && this.random.nextInt(4) == 0)
                this.level().addParticle(ParticleTypes.ELECTRIC_SPARK, this.getRandomX(0.8), this.getRandomY(), this.getRandomZ(0.8), 0, 0, 0);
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
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<FilingSwarm>("main", 6, test -> test.setAndContinue(switch (test.animatable().state()) {
                case HEAP -> LIES;
                case SPEAR -> LANCE;
                case WALL -> SHIELD;
                case BURST -> LOOSE;
                default -> IDLE;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.CHAIN_HIT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.CHAIN_BREAK;
        }
    }

    // --- tipping slab ---

    /**
     * Tipping slab: lies among the tilted blocks as one of them. Whoever climbs its back is flung off behind it, and the slab comes down on them on its back;
     * then its soft side is up for {@link #HELPLESS} ticks. Awake it walks over its corners and slams its front down. Only the open side can be hurt well.
     */
    public static class TippingSlab extends DungeonMob implements Parted {
        static final double REACH = 2.9, LOSES = 24;
        static final int ARMOR = 12;
        /** A slam and a flip, in ticks from their start: when they hit, when they are over; lying on its back; getting up. */
        static final int SLAMS = 15, SLAMMED = 24, THROWS = 3, FALLS = 14, FLIPPED = 18, HELPLESS = 60, RIGHTS = 18, PAUSE = 25, CALM = 160;
        /** Blocks behind its middle where it lies on its back; the low edge it turns over (model: 24 px). */
        private static final double OVER = 3.2, EDGE = 1.5;
        public static final byte LIE = 0, WALK = 1, SLAM = 2, FLIP = 3, BACK = 4, RIGHT = 5;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(TippingSlab.class, EntityDataSerializers.BYTE);
        private static final RawAnimation LIES = RawAnimation.begin().thenLoop("still"), WALKS = RawAnimation.begin().thenLoop("move.walk"), STANDS = RawAnimation.begin().thenLoop("misc.idle"), HITS = RawAnimation.begin().thenPlayAndHold("slam"),
                FLIPS = RawAnimation.begin().thenPlayAndHold("flip"), ON_BACK = RawAnimation.begin().thenLoop("back"), TURNS = RawAnimation.begin().thenPlayAndHold("right");
        /** The steps up its back: how far in front of its middle, how high. */
        private static final double[][] STEPS = {{-0.95, 0.5}, {0.2, 0.9}, {1.3, 1.2}};
        /** Two boxes side by side for each step, then its belly while it lies on its back. */
        private final Part[] parts = Part.of(this, 7);
        private int clock, pause, calm;

        public TippingSlab(EntityType<? extends TippingSlab> type, Level level) {
            super(type, level, 15);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 50).add(Attributes.ARMOR, ARMOR).add(Attributes.ARMOR_TOUGHNESS, 8).add(Attributes.ATTACK_DAMAGE, 9).add(Attributes.MOVEMENT_SPEED, 0.17)
                    .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.STEP_HEIGHT, 1.1).add(Attributes.FOLLOW_RANGE, LOSES);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, LIE);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        private void setState(byte state) {
            this.entityData.set(STATE, state);
            this.clock = 0;
        }

        @Override
        protected void registerGoals() {}

        private Vec3 front() {
            return Vec3.directionFromRotation(0, this.yBodyRot);
        }

        private void placeParts() {
            Vec3 f = front(), side = new Vec3(-f.z, 0, f.x);
            for (Part p : parts) {
                if (p.index == 6) p.place(this.position().add(f.scale(-OVER)).subtract(0, 0.1, 0), 2.6, 1.1);
                else {
                    double[] s = STEPS[p.index / 2];
                    p.place(this.position().add(f.scale(s[0])).add(side.scale(p.index % 2 == 0 ? 0.7 : -0.7)), 1.4, s[1]);
                }
            }
        }

        @Override
        public boolean pickable(Part part) {
            return part.index == 6 ? this.state() == BACK : this.state() == LIE;
        }

        /** Only while it lies still: a moving box would slip out under one's feet. */
        @Override
        public boolean solid(Part part) {
            return part.index < 6 && this.state() == LIE;
        }

        @Override
        public boolean isPickable() {
            return this.state() == WALK || this.state() == SLAM;
        }

        @Override
        public boolean hurtPart(ServerLevel level, Part part, DamageSource source, float amount) {
            return this.hurtServer(level, source, amount);
        }

        /** Its flesh lies open: on its back, or from the front while it is rearing up. */
        private boolean open(DamageSource source) {
            if (this.state() == BACK) return true;
            Vec3 from = source.getSourcePosition();
            return this.state() == SLAM && this.clock < SLAMS && from != null && from.subtract(this.position()).multiply(1, 0, 1).normalize().dot(front()) > 0.5;
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            boolean open = this.open(source);
            this.getAttribute(Attributes.ARMOR).setBaseValue(open ? 0 : ARMOR);
            if (!super.hurtServer(level, source, amount)) return false;
            if (!open) level.playSound(null, this.blockPosition(), SoundEvents.GLASS_HIT, this.getSoundSource(), 1.5f, 0.5f);
            if (source.getEntity() instanceof LivingEntity by && prey(by)) {
                this.setTarget(by);
                if (this.state() == LIE) this.wake(level);
            }
            return true;
        }

        private void wake(ServerLevel level) {
            this.pause = 10;
            this.calm = 0;
            this.setState(WALK);
            this.playSound(SoundEvents.DEEPSLATE_BREAK, 2, 0.5f);
            debris(level, this.position().add(0, 0.3, 0), 50, 1.2, 0.2);
        }

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            LivingEntity t = this.getTarget();
            if (t != null && (!prey(t) || t.distanceToSqr(this) > LOSES * LOSES)) this.setTarget(t = null);
            switch (this.state()) {
                case LIE -> this.lurk(level);
                case SLAM -> {
                    if (t != null && this.clock < SLAMS - 5) EuropaMob.face(this, t.position().subtract(this.position()), false, 6);
                    if (this.clock == SLAMS) this.crush(level, this.position().add(front().scale(1.7)), 1.6, 0.35);
                    if (this.clock >= SLAMMED) this.rise();
                }
                case FLIP -> this.flip(level);
                case BACK -> {
                    if (this.clock < HELPLESS) break;
                    this.playSound(SoundEvents.GRINDSTONE_USE, 1.5f, 0.5f);
                    this.setState(RIGHT);
                }
                case RIGHT -> {
                    if (this.clock < RIGHTS) break;
                    debris(level, this.position().add(0, 0.2, 0), 40, 1.2, 0.1);
                    this.playSound(SoundEvents.ANVIL_LAND, 1, 0.5f);
                    this.rise();
                }
                default -> this.walk(level, t);
            }
            if (this.state() == WALK) return;
            this.getNavigation().stop();
            this.setDeltaMovement(this.getDeltaMovement().multiply(0, 1, 0));
        }

        private void rise() {
            this.pause = PAUSE;
            this.setState(WALK);
        }

        /** Still as ice, square to the grid, so that its steps lie where one sees them; until someone stands on its back or before its mouth. */
        private void lurk(ServerLevel level) {
            this.setYRot(Math.round(this.getYRot() / 90) * 90f);
            this.yBodyRot = this.yHeadRot = this.getYRot();
            Vec3 f = front();
            for (Player p : level.players()) {
                if (!prey(p)) continue;
                Vec3 d = p.position().subtract(this.position());
                double along = d.x * f.x + d.z * f.z, across = Math.abs(d.z * f.x - d.x * f.z);
                if (across > 1.5 || d.y < -1 || d.y > 1.6) continue;
                if (along > -0.6 && along < 2 && d.y > 0.6 && p.onGround()) {
                    this.setTarget(p);
                    this.setState(FLIP);
                    this.playSound(SoundEvents.PISTON_EXTEND, 2, 0.5f);
                    return;
                }
                if (along > 1.9 && along < 3.4 && d.y < 0.6) {
                    this.setTarget(p);
                    this.setState(SLAM);
                    this.playSound(SoundEvents.PISTON_EXTEND, 1.5f, 0.6f);
                    return;
                }
            }
        }

        private void walk(ServerLevel level, @Nullable LivingEntity t) {
            if (this.pause > 0) this.pause--;
            if (t == null) {
                this.getNavigation().stop();
                if (++this.calm > CALM && this.onGround()) this.setState(LIE);
                return;
            }
            this.calm = 0;
            Vec3 to = t.position().subtract(this.position());
            if (to.horizontalDistance() < REACH && Math.abs(to.y) < 2.5) {
                this.getNavigation().stop();
                EuropaMob.face(this, to, false, 10);
                if (this.pause == 0 && to.multiply(1, 0, 1).normalize().dot(front()) > 0.8) {
                    this.setState(SLAM);
                    this.playSound(SoundEvents.PISTON_EXTEND, 1.5f, 0.6f);
                }
            } else if (this.tickCount % 10 == 0) this.getNavigation().moveTo(t, 1);
            if (this.tickCount % 14 == 0 && this.getDeltaMovement().horizontalDistanceSqr() > 1e-4) {
                this.playSound(SoundEvents.STONE_HIT, 1.5f, 0.5f);
                debris(level, this.position().add(0, 0.1, 0), 8, 1.1, 0);
            }
        }

        private void flip(ServerLevel level) {
            Vec3 f = front(), lands = this.position().add(f.scale(-OVER));
            if (this.clock == THROWS) {
                for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(1, 1, 1), e -> e != this && prey(e) && e.getY() > this.getY() + 0.3)) {
                    double far = e.position().subtract(lands).dot(f);
                    EuropaMob.drag(e, f.scale(-0.17 * Mth.clamp(far, 0, 5)).add(0, 0.14, 0)); // against the drag of the air, to just where it lands
                }
            }
            if (this.clock == FALLS) this.crush(level, lands, 1.7, 0);
            if (this.clock >= FLIPPED) this.setState(BACK);
        }

        /** Everyone in the box it comes down on. */
        private void crush(ServerLevel level, Vec3 at, double half, double push) {
            this.playSound(SoundEvents.ANVIL_LAND, 2, 0.4f);
            this.playSound(SoundEvents.GLASS_BREAK, 1.5f, 0.5f);
            debris(level, at.add(0, 0.2, 0), 90, half * 0.6, 0.2);
            for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(at.x - half, at.y - 1, at.z - half, at.x + half, at.y + 2.4, at.z + half), e -> e != this && prey(e)))
                strike(level, this, e, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), front().scale(push).add(0, push / 3, 0));
        }

        @Override
        public void tick() {
            super.tick();
            this.clock++;
            this.placeParts();
        }

        @Override
        public void onSyncedDataUpdated(EntityDataAccessor<?> data) {
            super.onSyncedDataUpdated(data);
            if (data.equals(STATE)) this.clock = 0;
        }

        /** A slab of ice does not vanish before one's eyes. */
        @Override
        public boolean removeWhenFarAway(double distanceSqr) {
            return distanceSqr > 96 * 96;
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {}

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public boolean isMultipartEntity() {
            return true;
        }

        @Override
        public PartEntity<?>[] getParts() {
            return parts;
        }

        @Override
        public void recreateFromPacket(ClientboundAddEntityPacket packet) {
            super.recreateFromPacket(packet);
            Part.number(parts, packet);
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<TippingSlab>("main", 3, test -> test.setAndContinue(switch (test.animatable().state()) {
                case LIE -> LIES;
                case SLAM -> HITS;
                case FLIP -> FLIPS;
                case BACK -> ON_BACK;
                case RIGHT -> TURNS;
                default -> test.isMoving() ? WALKS : STANDS;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.TURTLE_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.GLASS_BREAK;
        }

        @Override
        public float getVoicePitch() {
            return 0.5f;
        }
    }

    // --- light kite ---

    /**
     * Light kite: a sail that glows in the sky, a thread, and at its end a stone with a mouth. Whoever comes to the stone is caught in the thread and held for
     * {@link #HOLD} ticks, or until they hit it. Beaten down to {@link #LOOSE} health with someone at hand, the stone tears loose: the sail carries it and
     * whoever holds the thread up and some way off, sets them down and is spent.
     */
    public static class LightKite extends DungeonMob {
        static final double SNARES = 2.7;
        static final int HOLD = 70, PAUSE = 60;
        static final float LOOSE = 9;
        /** Adrift: rises for so long, then only glides, then sinks; at the latest then it is over. */
        static final int RISES = 80, GLIDES = 200, OVER = 700;
        /** Where the thread leaves the stone, and where the sail stands (blocks, over the stone). */
        public static final double REEL = 1, HIGH = 19;
        public static final byte WAIT = 0, SNARE = 1, ADRIFT = 2;
        private static final EntityDataAccessor<Byte> STATE = SynchedEntityData.defineId(LightKite.class, EntityDataSerializers.BYTE);
        private static final EntityDataAccessor<Integer> HELD = SynchedEntityData.defineId(LightKite.class, EntityDataSerializers.INT);
        private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("misc.idle"), HOLDS = RawAnimation.begin().thenLoop("hold"), FLIES = RawAnimation.begin().thenLoop("adrift");
        private int clock, pause;
        private Vec3 wind = Vec3.ZERO;

        public LightKite(EntityType<? extends LightKite> type, Level level) {
            super(type, level, 12);
        }

        public static AttributeSupplier.Builder attributes() {
            return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 24).add(Attributes.ATTACK_DAMAGE, 5).add(Attributes.KNOCKBACK_RESISTANCE, 1);
        }

        @Override
        protected void defineSynchedData(SynchedEntityData.Builder builder) {
            super.defineSynchedData(builder);
            builder.define(STATE, WAIT);
            builder.define(HELD, -1);
        }

        public byte state() {
            return this.entityData.get(STATE);
        }

        /** Who is caught in its thread. */
        public @Nullable Entity held() {
            return this.entityData.get(HELD) < 0 ? null : this.level().getEntity(this.entityData.get(HELD));
        }

        private void setState(byte state, @Nullable Entity held) {
            this.entityData.set(STATE, state);
            this.entityData.set(HELD, held == null ? -1 : held.getId());
            this.clock = 0;
        }

        /** Where the sail stands, from the stone: down the wind, wandering a little; right overhead when it carries. */
        public Vec3 sail(float part) {
            double t = this.tickCount + part + 37 * this.getId(), out = this.state() == ADRIFT ? 1.5 : 6.5;
            double a = this.getId() * 2.4 + 0.35 * Math.sin(t / 170);
            return new Vec3(out * Math.cos(a), (this.state() == ADRIFT ? 0.55 : 1) * HIGH + 0.6 * Math.sin(t / 47), out * Math.sin(a)).add(0.7 * Math.sin(t / 31), 0, 0.7 * Math.cos(t / 37));
        }

        @Override
        protected void registerGoals() {}

        @Override
        protected void customServerAiStep(ServerLevel level) {
            super.customServerAiStep(level);
            this.clock++;
            if (this.pause > 0) this.pause--;
            switch (this.state()) {
                case SNARE -> this.hold(level);
                case ADRIFT -> this.drift(level);
                default -> {
                    if (this.isVehicle()) this.ejectPassengers(); // its rider logged out in flight and came back with it
                    if (this.pause > 0) return;
                    Player p = level.getNearestPlayer(this.getX(), this.getY(), this.getZ(), SNARES + 1, e -> e instanceof Player q && prey(q) && !q.isPassenger());
                    if (p == null || p.position().subtract(this.position()).horizontalDistance() > SNARES) return;
                    this.setState(SNARE, p);
                    this.playSound(SoundEvents.FISHING_BOBBER_THROW, 2, 0.5f);
                    EuropaMob.face(this, p.position().subtract(this.position()), false, 180);
                    this.swingForAttack(InteractionHand.MAIN_HAND);
                    strike(level, this, p, (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE), Vec3.ZERO);
                }
            }
        }

        /** Pulls who is caught to its mouth. */
        private void hold(ServerLevel level) {
            Entity e = this.held();
            if (this.clock > HOLD || !(e instanceof LivingEntity v) || !prey(v) || v.distanceToSqr(this) > 25) {
                this.let();
                return;
            }
            Vec3 to = this.position().add(front(e).scale(1.35)).subtract(e.position());
            EuropaMob.drag(e, to.multiply(0.35, 0, 0.35).add(0, Mth.clamp(to.y * 0.3, -0.2, 0.2), 0));
            if (this.clock % 20 == 0) this.playSound(SoundEvents.LEAD_TIED, 1, 0.6f);
        }

        private Vec3 front(Entity e) {
            Vec3 d = e.position().subtract(this.position()).multiply(1, 0, 1);
            return d.lengthSqr() < 1e-4 ? Vec3.directionFromRotation(0, this.getYRot()) : d.normalize();
        }

        private void let() {
            this.pause = PAUSE;
            this.setState(WAIT, null);
        }

        @Override
        public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
            if (this.state() == ADRIFT && this.isVehicle() && source.getEntity() == this.getFirstPassenger()) return false; // one does not saw off the branch one hangs on
            float before = this.getHealth();
            LivingEntity by = source.getEntity() instanceof LivingEntity l && prey(l) && l.distanceToSqr(this) < 25 ? l : null;
            // the blow that would end it only tears it loose, if there is someone to carry
            if (by instanceof Player && this.state() != ADRIFT && before > LOOSE) amount = Math.min(amount, before - 1);
            if (!super.hurtServer(level, source, amount)) return false;
            if (!this.isAlive() || this.state() == ADRIFT) return true;
            if (by instanceof Player && this.getHealth() <= LOOSE) this.tear(level, by);
            else if (this.state() == SNARE) this.let();
            return true;
        }

        private void tear(ServerLevel level, LivingEntity rider) {
            double a = this.random.nextDouble() * Math.PI * 2;
            this.wind = new Vec3(Math.cos(a), 0, Math.sin(a)).scale(0.22);
            this.setState(ADRIFT, null);
            debris(level, this.position().add(0, 0.2, 0), 60, 0.5, 0.2);
            this.playSound(SoundEvents.DEEPSLATE_BREAK, 2, 0.6f);
            this.playSound(SoundEvents.PHANTOM_FLAP, 3, 0.6f);
            rider.startRiding(this, true, true);
        }

        private void drift(ServerLevel level) {
            double up = this.clock < RISES ? 0.17 : this.clock < GLIDES ? 0 : -0.13;
            Vec3 v = this.getDeltaMovement(), want = this.wind.scale(this.clock < 20 ? 0.2 : 1).add(0, up, 0);
            this.setDeltaMovement(v.lerp(want, 0.08));
            if (this.clock % 40 == 0) this.playSound(SoundEvents.PHANTOM_FLAP, 2, 0.7f);
            if (this.clock % 3 == 0) level.sendParticles(ParticleTypes.END_ROD, this.getX(), this.getY() + 1.5, this.getZ(), 1, 0.2, 0.4, 0.2, 0.01);
            if (this.clock > GLIDES && this.onGround() || this.clock > OVER) {
                this.ejectPassengers();
                this.kill(level);
            }
        }

        @Override
        public boolean isNoGravity() {
            return this.state() == ADRIFT || super.isNoGravity();
        }

        @Override
        public void travel(Vec3 input) {
            if (this.state() == ADRIFT) this.move(MoverType.SELF, this.getDeltaMovement());
            else super.travel(input);
        }

        /** On the thread above the stone, both hands on it. */
        @Override
        protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions size, float scale) {
            return new Vec3(0, REEL + passenger.getVehicleAttachmentPoint(this).y, 0.3);
        }

        @Override
        public boolean shouldRiderSit() {
            return false;
        }

        @Override
        public void tick() {
            super.tick();
            if (!this.level().isClientSide() || this.random.nextInt(3) != 0) return;
            Vec3 s = this.position().add(this.sail(0)); // sparks of the aurora fall from the sail
            this.level().addParticle(ParticleTypes.END_ROD, s.x + this.random.nextGaussian(), s.y + this.random.nextGaussian(), s.z + this.random.nextGaussian(), 0, -0.03, 0);
        }

        /** The sail shows from afar. */
        @Override
        public boolean shouldRenderAtSqrDistance(double distance) {
            return distance < 128 * 128;
        }

        @Override
        public boolean removeWhenFarAway(double distanceSqr) {
            return distanceSqr > 96 * 96;
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        protected void pushEntities() {}

        @Override
        public boolean causeFallDamage(double distance, float multiplier, DamageSource source) {
            return false;
        }

        @Override
        public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
            controllers.add(new AnimationController<LightKite>("main", 6, test -> test.setAndContinue(switch (test.animatable().state()) {
                case SNARE -> HOLDS;
                case ADRIFT -> FLIES;
                default -> IDLE;
            })));
        }

        @Override
        protected SoundEvent getHurtSound(DamageSource source) {
            return SoundEvents.PHANTOM_HURT;
        }

        @Override
        protected SoundEvent getDeathSound() {
            return SoundEvents.PHANTOM_DEATH;
        }

        @Override
        public float getVoicePitch() {
            return 0.6f;
        }
    }
}
