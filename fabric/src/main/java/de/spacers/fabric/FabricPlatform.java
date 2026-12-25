package de.spacers.fabric;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.UUID;

import com.mojang.authlib.GameProfile;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.life.TankSlots;
import de.spacers.platform.FluidSpec;
import de.spacers.platform.Platform;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.material.FlowingFluid;

/** {@link Platform} with Fabric API's attachments, a ticket type of our own and a properties file as config. */
public final class FabricPlatform implements Platform {
    private static final AttachmentType<CompoundTag> DATA = AttachmentRegistry.create(id("data"),
            b -> b.persistent(CompoundTag.CODEC).initializer(CompoundTag::new));

    private static final AttachmentType<TankSlots> TANKS = AttachmentRegistry.create(id("tanks"), b -> b
            .persistent(TankSlots.ITEMS.xmap(items -> {
                TankSlots t = new TankSlots(null);
                t.load(items);
                return t;
            }, TankSlots::getItems))
            .initializer(() -> new TankSlots(null))
            .copyOnDeath()
            .syncWith(TankSlots.STREAM_CODEC, AttachmentSyncPredicate.all()));

    /** Saved with the world, loads and ticks the chunk like /forceload. One ship per chunk, so no owner in the ticket. */
    private static final TicketType SHIPYARD = Registry.register(BuiltInRegistries.TICKET_TYPE, id("shipyard"),
            new TicketType(TicketType.NO_TIMEOUT, TicketType.FLAG_PERSIST | TicketType.FLAG_LOADING
                    | TicketType.FLAG_SIMULATION | TicketType.FLAG_KEEP_DIMENSION_ACTIVE));

    /** Ticket radius of /forceload: entities tick in the chunk. */
    private static final int RADIUS = 2;

    private final double reentryDamage = readReentryDamage(FabricLoader.getInstance().getConfigDir().resolve(SpaceRS.MODID + ".properties"));

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(SpaceRS.MODID, path);
    }

    /** {@code reentryDamage} from 0 to 10; writes the file with its default if missing, and takes 1 for anything invalid. */
    private static double readReentryDamage(Path file) {
        String value = "1.0";
        try {
            if (Files.notExists(file)) {
                Files.createDirectories(file.getParent());
                Files.writeString(file, """
                        # How much re-entry without a heat shield burns off a ship: 0 = nothing, 1 = default, 10 = ten times as much
                        reentryDamage=1.0
                        """);
            }
            Properties p = new Properties();
            try (Reader in = Files.newBufferedReader(file)) {
                p.load(in);
            }
            value = p.getProperty("reentryDamage", value).trim();
            double damage = Double.parseDouble(value);
            if (damage >= 0 && damage <= 10) return damage; // false for NaN too
            SpaceRS.LOGGER.warn("{}: reentryDamage={} is not between 0 and 10, using 1", file, value);
        } catch (IOException | IllegalArgumentException e) {
            SpaceRS.LOGGER.warn("{}: cannot read reentryDamage, using 1", file, e);
        }
        return 1;
    }

    @Override
    public CompoundTag savedData(ServerPlayer player) {
        return player.getAttachedOrCreate(DATA);
    }

    @Override
    public TankSlots tanks(Player player) {
        TankSlots t = player.getAttachedOrCreate(TANKS);
        t.heldBy(player); // neither the codec nor the initializer knows the player, and a respawn keeps the object
        return t;
    }

    @Override
    public void syncTanks(ServerPlayer player) {
        // Fabric only syncs a value that differs by equals, and this is the same changed object: take it off first
        TankSlots t = tanks(player);
        player.removeAttached(TANKS);
        player.setAttached(TANKS, t);
    }

    @Override
    public void forceChunk(ServerLevel level, BlockPos owner, int cx, int cz, boolean add) {
        ChunkPos pos = new ChunkPos(cx, cz);
        if (add) level.getChunkSource().addTicketWithRadius(SHIPYARD, pos, RADIUS);
        else level.getChunkSource().removeTicketWithRadius(SHIPYARD, pos, RADIUS);
    }

    @Override
    public double reentryDamage() {
        return reentryDamage;
    }

    @Override
    public ServerPlayer fakePlayer(ServerLevel level) {
        return FakePlayer.get(level, new GameProfile(UUID.randomUUID(), "spacers"));
    }

    @Override
    public CreativeModeTab.Builder tab() {
        return FabricCreativeModeTab.builder();
    }

    @Override
    public FlowingFluid source(FluidSpec spec) {
        return new SpaceRSFluid.Source(spec);
    }

    @Override
    public FlowingFluid flowing(FluidSpec spec) {
        return new SpaceRSFluid.Flowing(spec);
    }

    @Override
    public boolean inMethane(Entity entity) {
        return entity.getFluidHeight(Content.METHANE_TAG) > 0;
    }
}
