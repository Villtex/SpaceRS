package de.spacers.life;

import com.mojang.serialization.Codec;
import java.util.List;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.Platform;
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

/**
 * The player's two oxygen bottle slots, like Galacticraft's tank slots (docs/ENTWURF.md 12), followed by the four
 * {@link SuitSlot}s the space suit is worn in over the armour and the jetpack's on the back: a player attachment, the bottles shown in
 * {@link TankMenu}. {@link Air} draws only on bottles here. Synced on every change (HUD, suit drawn on other players).
 */
public class TankSlots extends SimpleContainer {
    /** Bottle slots; the suit slots follow, see {@link #suitIndex}, then the slot on the back for a {@link JetpackItem}. */
    public static final int SIZE = 2, BACK = SIZE + 4;
    /** As saved with the player, under {@code items}. */
    public static final Codec<List<ItemStack>> ITEMS = ItemStack.OPTIONAL_CODEC.listOf();
    public static final StreamCodec<RegistryFriendlyByteBuf, TankSlots> STREAM_CODEC = ItemStack.OPTIONAL_LIST_STREAM_CODEC.map(
            list -> {
                TankSlots t = new TankSlots(null);
                t.load(list);
                return t;
            }, TankSlots::getItems);

    private @Nullable Player holder;

    public TankSlots(@Nullable Player holder) {
        super(BACK + 1);
        this.holder = holder;
    }

    /** For a loader that makes the slots without knowing whose they are. */
    public void heldBy(Player player) {
        holder = player;
    }

    public static TankSlots of(Player player) {
        return Platform.get().tanks(player);
    }

    /** Container index of the suit slot for an armour slot. */
    public static int suitIndex(EquipmentSlot slot) {
        return SIZE + slot.getIndex();
    }

    public void load(List<ItemStack> items) {
        for (int i = 0; i < Math.min(getContainerSize(), items.size()); i++) getItems().set(i, items.get(i));
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (holder instanceof ServerPlayer p) Platform.get().syncTanks(p);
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

    /**
     * The bottles and the suit drop with the rest of the inventory, unless keepInventory (the slots are kept on death):
     * takes them out and returns them as items to drop.
     */
    public static List<ItemEntity> takeDrops(ServerPlayer p) {
        ServerLevel level = p.level();
        if (level.getGameRules().get(GameRules.KEEP_INVENTORY)) return List.of();
        TankSlots t = of(p);
        List<ItemEntity> drops = t.removeAllItems().stream().map(s -> new ItemEntity(level, p.getX(), p.getEyeY() - 0.3, p.getZ(), s)).toList();
        t.setChanged();
        return drops;
    }
}
