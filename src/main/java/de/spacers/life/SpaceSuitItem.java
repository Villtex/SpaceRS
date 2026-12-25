package de.spacers.life;

import java.util.Map;
import java.util.function.Consumer;

import org.jspecify.annotations.Nullable;

import com.geckolib.animatable.GeoItem;
import com.geckolib.animatable.client.GeoRenderProvider;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.model.DefaultedGeoModel;
import com.geckolib.renderer.GeoArmorRenderer;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.SpaceRS;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;

/**
 * A piece of the space suit (GeckoLib armour, one model for all four). Only the full suit keeps vacuum out; the suit
 * piece (chest) carries the oxygen in seconds ({@link Content#OXYGEN}), used up in vacuum and refilled in air ({@link Air}).
 */
public class SpaceSuitItem extends Item implements GeoItem {
    /** Full tank, seconds of breathing in vacuum. */
    public static final int CAPACITY = 600;
    /** Seconds of oxygen gained per second in breathable air. */
    static final int REFILL = 10;

    public static final Identifier MODEL = Identifier.fromNamespaceAndPath(SpaceRS.MODID, "space_suit");
    public static final ArmorMaterial MATERIAL = new ArmorMaterial(15,
            Map.of(ArmorType.HELMET, 1, ArmorType.CHESTPLATE, 3, ArmorType.LEGGINGS, 2, ArmorType.BOOTS, 1, ArmorType.BODY, 3),
            9, SoundEvents.ARMOR_EQUIP_IRON, 0, 0, ItemTags.REPAIRS_IRON_ARMOR, ResourceKey.create(EquipmentAssets.ROOT_ID, MODEL));

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public SpaceSuitItem(Properties p) {
        super(p);
    }

    public static boolean isWornFully(LivingEntity e) {
        for (EquipmentSlot slot : SuitSlot.ORDER)
            if (!(piece(e, slot).getItem() instanceof SpaceSuitItem)) return false;
        return true;
    }

    /**
     * What counts for life support at {@code slot}: a player's {@link SuitSlot} if filled, else the armour slot
     * (mobs, and a suit worn as armour). After changing it on a player, call {@code TankSlots.of(p).setChanged()}.
     */
    public static ItemStack piece(LivingEntity e, EquipmentSlot slot) {
        if (e instanceof Player p) {
            ItemStack suit = SuitSlot.worn(p, slot);
            if (!suit.isEmpty()) return suit;
        }
        return e.getItemBySlot(slot);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        if (stack.has(Content.HEAT_PROTECTED.get()))
            tooltip.accept(Component.translatable("item.spacers.space_suit.heat_protected", (int) Heat.PROTECTED_MAX).withStyle(ChatFormatting.GOLD));
        if (stack.has(Content.PRESSURE_PROTECTED.get())) tooltip.accept(Component.translatable("item.spacers.space_suit.pressure_protected").withStyle(ChatFormatting.AQUA));
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return stack.has(Content.OXYGEN.get());
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Mth.clamp(Math.round(MAX_BAR_WIDTH * stack.getOrDefault(Content.OXYGEN.get(), 0) / (float) CAPACITY), 0, MAX_BAR_WIDTH);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x7BD4FF;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {}

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private @Nullable GeoArmorRenderer<?, ?> renderer;

            @Override
            public GeoArmorRenderer<?, ?> getGeoArmorRenderer(ItemStack stack, EquipmentSlot slot) {
                if (renderer == null) renderer = new GeoArmorRenderer<SpaceSuitItem, HumanoidRenderState>(new DefaultedGeoModel<>(MODEL) {
                    @Override
                    protected String subtype() {
                        return "armor";
                    }
                });
                return renderer;
            }
        });
    }
}
