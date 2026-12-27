package de.spacers.world;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.life.Heat;
import de.spacers.mob.SeaSon;
import de.spacers.platform.Net;
import de.spacers.ship.Shipyard;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Rules of the Triton dimension (docs/planeten/triton.md, "Wärme und Geysire"): warmth, which is block light as for vanilla's ice, or a machine that runs, eats nitrogen ice
 * ({@link NitrogenIceBlock}); under a closed lid of clear ice the gas builds up and blows a geyser of one's own ({@link Jet}). The gas of these and of
 * the natural ones ({@link TritonGeysers}) carries whatever is in it: things and creatures here on the server, players on their own client, ships in ShipPhysics.
 */
public final class Triton {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "triton"));
    /** Block light next to it that nitrogen ice does not stand: a torch does it two blocks off. */
    private static final int WARM = 12;
    /** Largest hollow in which pressure builds up, thickest lid it breaks, blocks. */
    private static final int HOLLOW = 40, LID = 9;
    /** A geyser of one's own: how long it blows, ticks, how high, radius of its throat, blocks. */
    public static final int JET_TIME = 1_200;
    public static final double JET_HIGH = 60, JET_R = 1.6;
    /** Share of the gas' speed a body in it takes on each tick, sideways and upwards. */
    private static final double DRAG = 0.1, LIFT = 0.2;

    /** A geyser somebody set off, blowing until a game time. */
    public record Jet(BlockPos at, long until) {}

    /** Per level, server and client apart (in single player both live in one process, on two threads). */
    // shortcut: not saved, a geyser stops when the server does; it would have blown for a minute at most
    private static final Map<Level, List<Jet>> JETS = Collections.synchronizedMap(new WeakHashMap<>());

    private Triton() {}

    public static List<Jet> jets(Level level) {
        List<Jet> jets = JETS.get(level);
        return jets == null ? List.of() : jets;
    }

    // --- the gas ---

    /** What the gas drives everything towards at a place, blocks/tick; {@code null} where there is none. */
    public static @Nullable Vector3d flow(Level level, double x, double y, double z) {
        for (Jet j : jets(level)) {
            double up = y - j.at.getY();
            if (up < -1 || up > JET_HIGH || level.getGameTime() >= j.until) continue;
            Vector3d f = TritonGeysers.column(j.at.getX() + 0.5 - x, j.at.getZ() + 0.5 - z, JET_R, TritonGeysers.GROUND + up, TritonGeysers.GROUND + JET_HIGH);
            if (f != null) return f;
        }
        return level.dimension() == DIMENSION ? TritonGeysers.flow(x, y, z, Heat.daylight(level), level.getGameTime()) : null;
    }

    /** The gas round {@code e}, unless it is on board a ship, sits on something or flies by itself. */
    public static @Nullable Vector3d flow(Entity e) {
        if (e.level().dimension() != DIMENSION && jets(e.level()).isEmpty() || e.isPassenger() || e.isSpectator() || e instanceof Player p && p.getAbilities().flying) return null;
        Vector3d f = flow(e.level(), e.getX(), e.getY(), e.getZ());
        return f == null || Shipyard.aboard(e.level(), e.position()) != null ? null : f;
    }

    /** The gas takes {@code e} along; it weighs nothing meanwhile (EntityMixin). */
    public static void carry(Entity e) {
        Vector3d f = flow(e);
        if (f == null) return;
        Vec3 v = e.getDeltaMovement();
        e.setDeltaMovement(v.x + DRAG * (f.x - v.x), v.y + LIFT * (f.y - v.y), v.z + DRAG * (f.z - v.z));
        e.resetFallDistance();
    }

    /** The strongest gas under or in a ship that fills {@code box}, blocks/tick; {@code null} where there is none. */
    public static @Nullable Vector3d flow(Level level, AABB box) {
        if (level.dimension() != DIMENSION && jets(level).isEmpty()) return null;
        Vector3d best = null;
        for (double x = box.minX + 1; x <= box.maxX; x += 2.5) for (double z = box.minZ + 1; z <= box.maxZ; z += 2.5) {
            Vector3d f = flow(level, x, (box.minY + box.maxY) / 2, z);
            if (f != null && (best == null || f.lengthSquared() > best.lengthSquared())) best = f;
        }
        return best;
    }

    public static void tick(ServerLevel level) {
        List<Jet> jets = jets(level);
        long now = level.getGameTime();
        if (!jets.isEmpty()) {
            jets.removeIf(j -> now >= j.until);
            if (now % 40 == 0) for (Jet j : jets) Net.sendAll(level, new Blow(j.at, (int) (j.until - now))); // for those who come later
        }
        if (jets.isEmpty() && level.dimension() != DIMENSION) return;
        for (Entity e : level.getAllEntities()) if (!(e instanceof Player)) carry(e);
    }

    // --- warmth ---

    /** Nitrogen ice at {@code pos} feels whether it is warm: under a lid of clear ice the pressure bursts it, else the ice goes off as gas. */
    static void thaw(ServerLevel level, BlockPos pos) {
        for (Direction d : Direction.values()) {
            BlockPos warm = pos.relative(d);
            if (level.getBrightness(LightLayer.BLOCK, warm) < WARM && !burns(level.getBlockState(warm))) continue;
            if (SeaSon.givesWay(level, warm)) return;
            BlockPos under = lid(level, warm);
            if (under != null) burst(level, under);
            else evaporate(level, pos);
            return;
        }
    }

    /** Whether a block gives off warmth of its own: light, or a machine that runs without any. */
    public static boolean burns(BlockState s) {
        return s.getLightEmission() >= WARM || s.getOptionalValue(BlockStateProperties.LIT).orElse(false);
    }

    private static boolean ice(BlockState s) {
        return s.getBlock() instanceof NitrogenIceBlock;
    }

    /** The place under the thinnest lid of clear ice over the hollow round {@code from}; {@code null} if gas gets out of the hollow, or no such ice covers it. */
    private static @Nullable BlockPos lid(ServerLevel level, BlockPos from) {
        ArrayDeque<BlockPos> todo = new ArrayDeque<>(List.of(from));
        Set<BlockPos> hollow = new HashSet<>(todo);
        BlockPos best = null;
        int thin = LID + 1;
        while (!todo.isEmpty()) {
            BlockPos p = todo.poll();
            int up = 1;
            while (up <= LID && ice(level.getBlockState(p.above(up)))) up++;
            if (up > 1 && up - 1 < thin && level.getBlockState(p.above()).is(Content.CLEAR_NITROGEN_ICE.get()) && !level.getBlockState(p.above(up)).isCollisionShapeFullBlock(level, p.above(up))) {
                best = p;
                thin = up - 1;
            }
            for (Direction d : Direction.values()) {
                BlockPos n = p.relative(d);
                if (level.getBlockState(n).isCollisionShapeFullBlock(level, n) || !hollow.add(n)) continue;
                if (hollow.size() > HOLLOW) return null;
                todo.add(n);
            }
        }
        return best;
    }

    private static void evaporate(ServerLevel level, BlockPos pos) {
        level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
        level.sendParticles(ParticleTypes.CLOUD, pos.getX() + 0.5, pos.getY() + 0.7, pos.getZ() + 0.5, 6, 0.3, 0.3, 0.3, 0.03);
        level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.25f, 1.6f + 0.4f * level.getRandom().nextFloat());
    }

    /** The ice over {@code at} breaks, and a geyser shoots up. */
    public static void burst(ServerLevel level, BlockPos at) {
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-1, 0, -1), at.offset(1, LID + 1, 1))) if (ice(level.getBlockState(p))) level.setBlockAndUpdate(p, Blocks.AIR.defaultBlockState());
        double x = at.getX() + 0.5, y = at.getY() + 2, z = at.getZ() + 0.5;
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Content.CLEAR_NITROGEN_ICE.get().defaultBlockState()), true, true, x, y, z, 160, 1, 1.5, 1, 0.5);
        level.sendParticles(ParticleTypes.CLOUD, true, true, x, y, z, 60, 0.8, 1.5, 0.8, 0.25);
        level.playSound(null, at, SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 3, 0.5f);
        level.playSound(null, at, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, 2, 1.4f);
        for (Jet j : jets(level)) if (j.at.closerThan(at, 6)) return; // that one blows out of the new hole too
        blow(level, at, JET_TIME);
    }

    /** A geyser shoots up from {@code at} for so many ticks. */
    public static void blow(ServerLevel level, BlockPos at, int ticks) {
        Jet jet = new Jet(at.immutable(), level.getGameTime() + ticks);
        JETS.computeIfAbsent(level, l -> new CopyOnWriteArrayList<>()).add(jet);
        Net.sendAll(level, new Blow(jet.at, ticks));
    }

    /** An engine burns with {@code share} of its thrust from {@code nozzle} along {@code dir}: nitrogen ice in its flame goes off, a window of clear ice may burst. */
    public static void flame(ServerLevel level, Vec3 nozzle, Vec3 dir, double share) {
        for (double d = 1; d < 4 + 5 * share; d += 0.5) {
            BlockPos p = BlockPos.containing(nozzle.add(dir.scale(d)));
            BlockState s = level.getBlockState(p);
            if (s.isAir()) continue;
            if (s.is(Content.CLEAR_NITROGEN_ICE.get()) && level.getRandom().nextInt(4) == 0) {
                while (level.getBlockState(p.below()).is(Content.CLEAR_NITROGEN_ICE.get())) p = p.below();
                burst(level, p);
            } else if (ice(s)) {
                evaporate(level, p);
                BlockPos beside = p.relative(Direction.Plane.HORIZONTAL.getRandomDirection(level.getRandom()));
                if (ice(level.getBlockState(beside))) evaporate(level, beside);
            }
            return;
        }
    }

    /** Client: a geyser somebody set off blows for so many more ticks. */
    public record Blow(BlockPos at, int ticks) implements CustomPacketPayload {
        public static final Type<Blow> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "geyser"));
        public static final StreamCodec<ByteBuf, Blow> CODEC = StreamCodec.composite(BlockPos.STREAM_CODEC, Blow::at, ByteBufCodecs.VAR_INT, Blow::ticks, Blow::new);

        public void receive(Level level) {
            List<Jet> jets = JETS.computeIfAbsent(level, l -> new CopyOnWriteArrayList<>());
            jets.removeIf(j -> j.at.equals(at) || level.getGameTime() >= j.until);
            jets.add(new Jet(at, level.getGameTime() + ticks));
        }

        @Override
        public Type<Blow> type() {
            return TYPE;
        }
    }
}
