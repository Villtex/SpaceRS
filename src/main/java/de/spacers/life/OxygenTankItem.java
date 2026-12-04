package de.spacers.life;

import de.spacers.Content;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** An oxygen bottle: {@link SpaceSuitItem#CAPACITY} more seconds of oxygen, used once the suit is empty ({@link Air}). */
public class OxygenTankItem extends Item {
    public OxygenTankItem(Properties p) {
        super(p);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Mth.clamp(Math.round(MAX_BAR_WIDTH * stack.getOrDefault(Content.OXYGEN.get(), 0) / (float) SpaceSuitItem.CAPACITY), 0, MAX_BAR_WIDTH);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x7BD4FF;
    }
}
