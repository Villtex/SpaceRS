package de.spacers.life;

import java.util.function.Consumer;

import de.spacers.Content;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.ItemAccessResourceHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.item.ItemResource;

/**
 * The jetpack (docs/planeten/saturn.md, Teil 13zn), worn in the back slot of {@link TankSlots}: pushes a floating player in every
 * direction ({@link Weightless}) and lifts them on little moons, for hydrogen ({@link Content#STORED_HYDROGEN}, mB). Filled like a
 * bucket: right click on a tank or the electrolyzer's port.
 */
public class JetpackItem extends Item {
    /** mB of hydrogen; at full thrust it burns one a tick. */
    public static final int CAPACITY = 2_000;
    /** Top speed, blocks/tick (10 m/s), and thrust, blocks/tick² (4 m/s²: lifts on Phobos and Deimos, softens a fall on the Moon). */
    static final double SPEED = 0.5, FORCE = 0.01;
    /** The hydrogen is paid every this many ticks, so its stack is not resent every tick. */
    private static final int PAY = 10;

    public JetpackItem(Properties p) {
        super(p);
    }

    /** The pack on the player's back if it has hydrogen left (in creative always), else empty. */
    public static ItemStack ready(Player p) {
        ItemStack s = TankSlots.of(p).getItem(TankSlots.BACK);
        return s.isEmpty() || hydrogen(s) <= 0 && !p.hasInfiniteMaterials() ? ItemStack.EMPTY : s;
    }

    public static int hydrogen(ItemStack stack) {
        return stack.getOrDefault(Content.STORED_HYDROGEN.get(), 0);
    }

    /** Takes up to {@code mB} out of the pack on the player's back; returns how much. */
    public static int drain(Player p, int mB) {
        ItemStack s = TankSlots.of(p).getItem(TankSlots.BACK);
        int out = Math.min(mB, hydrogen(s));
        if (out <= 0) return 0;
        s.set(Content.STORED_HYDROGEN.get(), hydrogen(s) - out);
        TankSlots.of(p).setChanged();
        return out;
    }

    public static boolean brakeOff(ItemStack stack) {
        return stack.has(Content.BRAKE_OFF.get());
    }

    /** Whether the player wears a pack that carries at least half their weight here: on the moons, not on planets. */
    public static boolean carries(Player p) {
        return p.getGravity() <= 2 * FORCE && !ready(p).isEmpty();
    }

    /** Whether the pack pushes a player with weight: in the air while they hold jump. */
    static boolean lifts(Player p, double up) {
        return up > 0 && !p.onGround() && carries(p);
    }

    /** The assist key on foot: the pack stops the player when no key is pressed, or lets them drift. */
    public static void toggleBrake(Player p) {
        ItemStack s = TankSlots.of(p).getItem(TankSlots.BACK);
        if (s.isEmpty()) return;
        boolean off = brakeOff(s);
        if (off) s.remove(Content.BRAKE_OFF.get());
        else s.set(Content.BRAKE_OFF.get(), Unit.INSTANCE);
        TankSlots.of(p).setChanged();
        p.sendOverlayMessage(Component.translatable("message.spacers.jetpack.brake_" + (off ? "on" : "off")));
    }

    /** One tick of thrust for {@code push}: hydrogen, puffs out of the nozzles the other way, hiss. */
    static void fire(ServerPlayer p, ItemStack pack, Vec3 push) {
        double share = push.length() / FORCE;
        if (share < 0.1) return; // rounding of the last move packet
        ServerLevel level = p.level();
        long t = level.getGameTime() + p.getId();
        if (t % PAY == 0 && !p.hasInfiniteMaterials()) {
            pack.set(Content.STORED_HYDROGEN.get(), Math.max(0, hydrogen(pack) - (int) Math.round(PAY * share)));
            TankSlots.of(p).setChanged();
        }
        if (t % 2 == 0) {
            Vec3 back = Vec3.directionFromRotation(0, p.yBodyRot).scale(-0.45), side = back.yRot(Mth.HALF_PI).scale(t % 4 == 0 ? 0.7 : -0.7);
            Vec3 at = p.position().add(0, 1.1, 0).add(back).add(side), out = push.scale(-1 / push.length());
            level.sendParticles(ParticleTypes.CLOUD, at.x, at.y, at.z, 0, out.x, out.y, out.z, 0.25);
        }
        if (t % 6 == 0) level.playSound(null, p.getX(), p.getY(), p.getZ(), Content.JETPACK_SOUND.get(), SoundSource.PLAYERS, 0.4f, 0.9f + 0.2f * p.getRandom().nextFloat());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.translatable("item.spacers.jetpack.tip").withStyle(ChatFormatting.GRAY));
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Mth.clamp(Math.round(MAX_BAR_WIDTH * hydrogen(stack) / (float) CAPACITY), 0, MAX_BAR_WIDTH);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x9F8CE6;
    }

    /** The pack as a fluid container that takes only hydrogen. */
    public static class Tank extends ItemAccessResourceHandler<FluidResource> {
        public Tank(ItemAccess access) {
            super(access, 1);
        }

        @Override
        protected FluidResource getResourceFrom(ItemResource item, int index) {
            return getAmountFrom(item, index) > 0 ? FluidResource.of(Content.HYDROGEN.get()) : FluidResource.EMPTY;
        }

        @Override
        protected int getAmountFrom(ItemResource item, int index) {
            return item.is(Content.JETPACK.get()) ? item.getOrDefault(Content.STORED_HYDROGEN.get(), 0) : 0;
        }

        @Override
        protected ItemResource update(ItemResource item, int index, FluidResource fluid, int amount) {
            return item.with(Content.STORED_HYDROGEN.get(), amount);
        }

        @Override
        public boolean isValid(int index, FluidResource fluid) {
            return fluid.getFluid() == Content.HYDROGEN.get() && itemAccess.getResource().is(Content.JETPACK.get());
        }

        @Override
        protected int getCapacity(int index, FluidResource fluid) {
            return CAPACITY;
        }
    }
}
