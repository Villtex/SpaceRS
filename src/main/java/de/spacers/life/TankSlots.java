package de.spacers.life;

import java.util.List;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.attachment.IAttachmentSerializer;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

/**
 * The player's two oxygen bottle slots, like Galacticraft's tank slots (docs/ENTWURF.md 12), followed by the four
 * {@link SuitSlot}s the space suit is worn in over the armour and the jetpack's on the back: a player attachment, the bottles shown in
 * {@link TankMenu}. {@link Air} draws only on bottles here. Synced on every change (HUD, suit drawn on other players).
 */
public class TankSlots extends SimpleContainer {
    /** Bottle slots; the suit slots follow, see {@link #suitIndex}, then the slot on the back for a {@link JetpackItem}. */
    public static final int SIZE = 2, BACK = SIZE + 4;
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
        super(BACK + 1);
        this.holder = holder;
    }

    public static TankSlots of(Player player) {
        return player.getData(Content.TANKS);
    }

    /** Container index of the suit slot for an armour slot. */
    public static int suitIndex(EquipmentSlot slot) {
        return SIZE + slot.getIndex();
    }

    private void load(List<ItemStack> items) {
        for (int i = 0; i < Math.min(getContainerSize(), items.size()); i++) getItems().set(i, items.get(i));
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (holder instanceof ServerPlayer p) p.syncData(Content.TANKS);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        if (slot < SIZE) return stack.is(Content.OXYGEN_TANK.get());
        if (slot == BACK) return stack.is(Content.JETPACK.get());
        Equippable e = stack.get(DataComponents.EQUIPPABLE);
        return stack.getItem() instanceof SpaceSuitItem && e != null && suitIndex(e.slot()) == slot;
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    /** The bottles and the suit drop with the rest of the inventory, unless keepInventory (the attachment is copied on death). */
    public static void onDrops(LivingDropsEvent e) {
        if (!(e.getEntity() instanceof ServerPlayer p) || !(p.level() instanceof ServerLevel level)
                || level.getGameRules().get(GameRules.KEEP_INVENTORY)) return;
        TankSlots t = of(p);
        for (ItemStack s : t.removeAllItems()) e.getDrops().add(new ItemEntity(level, p.getX(), p.getEyeY() - 0.3, p.getZ(), s));
        t.setChanged();
    }
}
