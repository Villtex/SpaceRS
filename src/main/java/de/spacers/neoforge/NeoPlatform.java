package de.spacers.neoforge;

import java.util.UUID;
import java.util.function.Supplier;

import com.mojang.authlib.GameProfile;

import de.spacers.SpaceRS;
import de.spacers.life.TankSlots;
import de.spacers.platform.FluidSpec;
import de.spacers.platform.Platform;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.attachment.IAttachmentSerializer;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.common.world.chunk.TicketController;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/** {@link Platform} with NeoForge's attachments, tickets and config, saved as before the port. */
public final class NeoPlatform implements Platform {
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS = DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, SpaceRS.MODID);

    private static final IAttachmentSerializer<TankSlots> TANKS_SERIALIZER = new IAttachmentSerializer<>() {
        @Override
        public TankSlots read(IAttachmentHolder holder, ValueInput in) {
            TankSlots t = new TankSlots(holder instanceof Player p ? p : null);
            in.read("items", TankSlots.ITEMS).ifPresent(t::load);
            return t;
        }

        @Override
        public boolean write(TankSlots t, ValueOutput out) {
            if (t.isEmpty()) return false;
            out.store("items", TankSlots.ITEMS, t.getItems());
            return true;
        }
    };

    /** The player's oxygen bottle slots (inventory tab, {@link de.spacers.life.TankMenu}). */
    private static final Supplier<AttachmentType<TankSlots>> TANKS = ATTACHMENTS.register("tanks",
            () -> AttachmentType.builder(holder -> new TankSlots(holder instanceof Player p ? p : null)).serialize(TANKS_SERIALIZER)
                    .copyOnDeath().sync(TankSlots.STREAM_CODEC).build());

    static final TicketController TICKETS = new TicketController(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "shipyard"));

    // docs/ENTWURF.md 5: how much re-entry burns is configurable
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    private static final ModConfigSpec.DoubleValue REENTRY_DAMAGE = BUILDER
            .comment("How much re-entry without a heat shield burns off a ship: 0 = nothing, 1 = default, 10 = ten times as much")
            .defineInRange("reentryDamage", 1.0, 0.0, 10.0);
    static final ModConfigSpec CONFIG = BUILDER.build();

    static void register(IEventBus modEventBus) {
        ATTACHMENTS.register(modEventBus);
    }

    @Override
    public CompoundTag savedData(ServerPlayer player) {
        return player.getPersistentData();
    }

    @Override
    public TankSlots tanks(Player player) {
        return player.getData(TANKS);
    }

    @Override
    public void syncTanks(ServerPlayer player) {
        player.syncData(TANKS);
    }

    @Override
    public void forceChunk(ServerLevel level, BlockPos owner, int cx, int cz, boolean add) {
        TICKETS.forceChunk(level, owner, cx, cz, add, true);
    }

    @Override
    public double reentryDamage() {
        return CONFIG.isLoaded() ? REENTRY_DAMAGE.get() : 1;
    }

    @Override
    public ServerPlayer fakePlayer(ServerLevel level) {
        return FakePlayerFactory.get(level, new GameProfile(UUID.randomUUID(), "spacers"));
    }

    @Override
    public CreativeModeTab.Builder tab() {
        return CreativeModeTab.builder();
    }

    @Override
    public FlowingFluid source(FluidSpec spec) {
        return new BaseFlowingFluid.Source(NeoFluids.properties(spec));
    }

    @Override
    public FlowingFluid flowing(FluidSpec spec) {
        return new BaseFlowingFluid.Flowing(NeoFluids.properties(spec));
    }

    @Override
    public boolean inMethane(Entity entity) {
        return entity.getFluidHeight(NeoFluids.METHANE.get()) > 0;
    }
}
