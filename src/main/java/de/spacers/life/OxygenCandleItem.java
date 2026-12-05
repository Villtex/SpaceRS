package de.spacers.life;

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
 * first oxygen tank in the inventory that is not full; the candle is used up.
 */
public class OxygenCandleItem extends Item {
    public OxygenCandleItem(Properties p) {
        super(p);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack tank = null;
        for (ItemStack s : player.getInventory()) {
            if (s.is(Content.OXYGEN_TANK.get()) && s.getOrDefault(Content.OXYGEN.get(), 0) < SpaceSuitItem.CAPACITY) {
                tank = s;
                break;
            }
        }
        if (tank == null) return InteractionResult.FAIL;
        if (level instanceof ServerLevel server) {
            tank.set(Content.OXYGEN.get(), SpaceSuitItem.CAPACITY);
            player.getItemInHand(hand).consume(1, player);
            server.playSound(null, player.blockPosition(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 0.6f, 1.6f);
            var eye = player.getEyePosition().add(player.getLookAngle().scale(0.6));
            server.sendParticles(ParticleTypes.SMOKE, eye.x, eye.y - 0.3, eye.z, 12, 0.1, 0.1, 0.1, 0.02);
            server.sendParticles(ParticleTypes.FLAME, eye.x, eye.y - 0.3, eye.z, 4, 0.05, 0.05, 0.05, 0.01);
        }
        return InteractionResult.SUCCESS;
    }
}
