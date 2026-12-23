package de.spacers.world;

import static de.spacers.world.IoTerrain.END;
import static de.spacers.world.IoTerrain.WARN;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

/**
 * Eruptions on Io (docs/planeten/io.md, "Ausbrüche"): the same idea as {@link VenusVolcanoes} (nothing stored, all from the game time), but
 * the vents lie in the lava lakes of {@link IoTerrain#paterae}, so no lava has to be placed, and without air the gas rises as an umbrella
 * high into the black sky, to be seen from far beyond the loaded chunks. An eruption: 15 s of smoke and rumbling, a blast, then two minutes
 * of plume, lava fountain and burning rocks.
 */
public final class IoVolcanoes {
    public static final ResourceKey<Level> IO = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "io"));
    /** Particles are sent up to 512 blocks. */
    static final int RANGE = 500;

    /** Lumps that stay lying for a while; ember stars hide among them (mob/IoMob). */
    // shortcut: not saved, a lump lying when the server stops stays for good; a few blocks, keep a list in the save if they pile up
    private static final List<Lump> LUMPS = new ArrayList<>();

    private record Lump(ServerLevel level, BlockPos at, long until) {}

    private IoVolcanoes() {}

    static void leave(ServerLevel level, BlockPos at) {
        LUMPS.add(new Lump(level, at.immutable(), level.getGameTime() + 2_400 + level.getRandom().nextInt(2_400)));
    }

    /** Lumps whose time is up crumble, those out of sight once someone comes back. */
    private static void crumble(ServerLevel level) {
        LUMPS.removeIf(l -> {
            if (l.level != level) return l.level.getServer() != level.getServer();
            if (level.getGameTime() < l.until || !level.isLoaded(l.at)) return false;
            if (level.getBlockState(l.at).is(Blocks.MAGMA_BLOCK)) level.destroyBlock(l.at, false);
            return true;
        });
    }

    public static void tick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level) || level.dimension() != IO) return;
        VenusVolcanoes.bursts(level);
        if (level.getGameTime() % 20 != 0) return;
        crumble(level);
        long salt = JovianDensity.ioSalt(level.getChunkSource().randomState());
        Set<IoTerrain.Patera> near = new HashSet<>();
        for (ServerPlayer p : level.players()) {
            for (IoTerrain.Patera v : IoTerrain.paterae(p.getBlockX(), p.getBlockZ(), salt)) {
                if (v.erupts() && Math.hypot(v.x() - p.getX(), v.z() - p.getZ()) < RANGE) near.add(v);
            }
        }
        for (IoTerrain.Patera v : near) act(level, v, level.getGameTime());
    }

    static void act(ServerLevel level, IoTerrain.Patera v, long time) {
        long t = v.erupting(time);
        Vec3 c = new Vec3(v.x() + 0.5, v.level(), v.z() + 0.5);
        BlockPos at = BlockPos.containing(c);
        boolean loaded = level.isLoaded(at); // plume and fountain show from afar, the rest needs the ground
        RandomSource r = level.getRandom();
        if (t < WARN) {
            // a quiet vent smokes a little, before an eruption more and more
            level.sendParticles(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE, true, true, c.x, c.y + 2, c.z, t < 0 ? 2 : 6 + (int) (t / 12), 2, 2, 2, 0.02);
            if (t >= 0 && t % 100 < 20 && loaded) level.playSound(null, at, SoundEvents.AMBIENT_BASALT_DELTAS_MOOD.value(), SoundSource.BLOCKS, 10 + t / 15f, 0.5f);
            return;
        }
        double top = 120 + 1.4 * v.r(); // 187 over Pele
        boolean blast = t < WARN + 20, fades = t > END - 200;
        // count 0: the offset is the speed, here the shape (LavaParticles): height, radius and colour of the plume; radius and power of the fountain
        if (!fades) level.sendParticles(Content.GAS_PLUME.get(), true, true, c.x, c.y + 1, c.z, 0, top, 0.8 * top, v.red() ? 1 : 0, 1);
        level.sendParticles(Content.LAVA_FOUNTAIN.get(), true, true, c.x, c.y + 0.5, c.z, 0, 2.5, blast ? 1.6 : fades ? 0.6 : 1.1, 0, 1);
        VenusVolcanoes.ash(level, c, ParticleTypes.WHITE_ASH, 40);
        if (!loaded) return;
        if (blast || r.nextFloat() < 0.2) {
            level.explode(null, c.x + 6 * (r.nextDouble() - 0.5), c.y + 2, c.z + 6 * (r.nextDouble() - 0.5), blast ? 6 : 4, Level.ExplosionInteraction.NONE);
            level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, true, true, c.x, c.y + 5, c.z, blast ? 8 : 3, 4, 4, 4, 0);
            level.playSound(null, at, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.BLOCKS, blast ? 40 : 25, 0.4f + 0.3f * r.nextFloat());
        }
        if (t % 60 == 0) level.playSound(null, at, SoundEvents.LAVA_POP, SoundSource.BLOCKS, 20, 0.5f);
        for (int i = 0; i < (blast ? 10 : fades ? 1 : 4); i++) VenusVolcanoes.bomb(level, c.add(0, 3 + i % 3, 0), 1.2 + v.r() / 100.0);
    }
}
