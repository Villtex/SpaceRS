package de.spacers.oil;

import de.spacers.Content;
import de.spacers.power.Multiblock;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;

/**
 * The refinery: distils crude oil into kerosene (the rocket fuel, {@code spacers:fuel}). {@link #OIL} mB of oil and
 * {@link #COST} FE give 1 mB a tick (a combustion generator runs it). Oil sand used on the controller gives
 * {@link #SAND_OIL} mB oil each.
 */
public class RefineryBlockEntity extends RigBlockEntity {
    static final int OIL = 2, COST = 40, SAND_OIL = 125;

    /** @ controller, C casing, E energy port, F fuel port (kerosene out), O oil port (in); a distillation column at the back. */
    public static final Multiblock SHAPE = new Multiblock(new String[][]{
            {"E@F", "CCC", "COC"},
            {"   ", "CCC", "CCC"},
            {"   ", "   ", " C "},
            {"   ", "   ", " C "},
    }, c -> switch (c) {
        case '@' -> Content.REFINERY.get();
        case 'C' -> Content.MACHINE_CASING.get();
        case 'E' -> Content.ENERGY_PORT.get();
        case 'F' -> Content.FUEL_PORT.get();
        case 'O' -> Content.OIL_PORT.get();
        default -> null;
    });

    final FluidStacksResourceHandler fuel = tank(Content.FUEL.get());

    public RefineryBlockEntity(BlockPos pos, BlockState state) {
        super(Content.REFINERY_BE.get(), pos, state);
    }

    @Override
    String ports() {
        return "EFO";
    }

    @Override
    SoundEvent sound() {
        return Content.REFINERY_SOUND.get();
    }

    @Override
    boolean work(ServerLevel level) {
        int o = amount(oil), f = amount(fuel);
        if (o < OIL || f + 1 > CAPACITY || !use(COST)) return false;
        set(oil, Content.CRUDE_OIL.get(), o - OIL);
        set(fuel, Content.FUEL.get(), f + 1);
        return true;
    }

    /** Oil sand: pressed out into the oil tank, as much of the stack as fits. */
    @Override
    boolean insert(ItemStack stack, Player player) {
        if (!stack.is(Content.OIL_SAND.asItem())) return false;
        int n = Math.min(stack.getCount(), (CAPACITY - amount(oil)) / SAND_OIL);
        if (n <= 0) return false;
        set(oil, Content.CRUDE_OIL.get(), amount(oil) + n * SAND_OIL);
        stack.consume(n, player);
        return true;
    }

    @Override
    Component status() {
        return Component.translatable("block.spacers.refinery.status", amount(oil), amount(fuel), energy.getAmountAsLong());
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        fuel.deserialize(in.childOrEmpty("fuel"));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        fuel.serialize(out.child("fuel"));
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (amount(fuel) > 0) b.set(Content.STORED_FUEL.get(), amount(fuel));
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        set(fuel, Content.FUEL.get(), in.getOrDefault(Content.STORED_FUEL.get(), 0));
    }
}
