package de.spacers.life;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Oxygen candle (docs/planeten/mars.md): perchlorate burnt with iron gives off oxygen without power. Use it to fill the
 * first oxygen bottle that is not full, in the bottle slots ({@link TankSlots}) or else the inventory; the candle is used up.
 */
public class OxygenCandleItem extends Item {
    public OxygenCandleItem(Properties p) {
        super(p);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        // the bottle slots first: only bottles there are breathed from
        ItemStack tank = notFull(TankSlots.of(player));
        if (tank == null) tank = notFull(player.getInventory());
        if (tank == null) return InteractionResult.FAIL;
        if (level instanceof ServerLevel server) {
            tank.set(Content.OXYGEN.get(), SpaceSuitItem.CAPACITY);
            TankSlots.of(player).setChanged(); // resend the slots for the HUD
            player.getItemInHand(hand).consume(1, player);
            server.playSound(null, player.blockPosition(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 0.6f, 1.6f);
            var eye = player.getEyePosition().add(player.getLookAngle().scale(0.6));
            server.sendParticles(ParticleTypes.SMOKE, eye.x, eye.y - 0.3, eye.z, 12, 0.1, 0.1, 0.1, 0.02);
            server.sendParticles(ParticleTypes.FLAME, eye.x, eye.y - 0.3, eye.z, 4, 0.05, 0.05, 0.05, 0.01);
        }
        return InteractionResult.SUCCESS;
    }

    private static @Nullable ItemStack notFull(Iterable<ItemStack> items) {
        for (ItemStack s : items)
            if (s.is(Content.OXYGEN_TANK.get()) && s.getOrDefault(Content.OXYGEN.get(), 0) < SpaceSuitItem.CAPACITY) return s;
        return null;
    }
}
