package de.spacers.life;

import java.util.List;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.attachment.IAttachmentSerializer;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

/**
 * The player's two oxygen bottle slots, like Galacticraft's tank slots (docs/ENTWURF.md 12): a player attachment,
 * shown in {@link TankMenu}. {@link Air} draws only on bottles here. Synced to the owner for the HUD on every change.
 */
public class TankSlots extends SimpleContainer {
    public static final int SIZE = 2;
    private static final com.mojang.serialization.Codec<List<ItemStack>> ITEMS = ItemStack.OPTIONAL_CODEC.listOf();
    public static final IAttachmentSerializer<TankSlots> SERIALIZER = new IAttachmentSerializer<>() {
        @Override
        public TankSlots read(IAttachmentHolder holder, ValueInput in) {
            TankSlots t = new TankSlots(holder);
            in.read("items", ITEMS).ifPresent(t::load);
            return t;
        }

        @Override
        public boolean write(TankSlots t, ValueOutput out) {
            if (t.isEmpty()) return false;
            out.store("items", ITEMS, t.getItems());
            return true;
        }
    };
    public static final StreamCodec<RegistryFriendlyByteBuf, TankSlots> STREAM_CODEC = ItemStack.OPTIONAL_LIST_STREAM_CODEC.map(
            list -> {
                TankSlots t = new TankSlots(null);
                t.load(list);
                return t;
            }, TankSlots::getItems);

    private final @Nullable IAttachmentHolder holder;

    public TankSlots(@Nullable IAttachmentHolder holder) {
        super(SIZE);
        this.holder = holder;
    }

    public static TankSlots of(Player player) {
        return player.getData(Content.TANKS);
    }

    private void load(List<ItemStack> items) {
        for (int i = 0; i < Math.min(SIZE, items.size()); i++) getItems().set(i, items.get(i));
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (holder instanceof ServerPlayer p) p.syncData(Content.TANKS);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return stack.is(Content.OXYGEN_TANK.get());
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    /** The bottles drop with the rest of the inventory, unless keepInventory (the attachment is copied on death). */
    public static void onDrops(LivingDropsEvent e) {
        if (!(e.getEntity() instanceof ServerPlayer p) || !(p.level() instanceof ServerLevel level)
                || level.getGameRules().get(GameRules.KEEP_INVENTORY)) return;
        TankSlots t = of(p);
        for (ItemStack s : t.removeAllItems()) e.getDrops().add(new ItemEntity(level, p.getX(), p.getEyeY() - 0.3, p.getZ(), s));
        t.setChanged();
    }
}
