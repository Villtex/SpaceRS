package de.spacers.oil;

import com.mojang.serialization.Codec;

import de.spacers.Content;
import de.spacers.platform.FluidStore;
import de.spacers.power.Multiblock;

import java.util.List;

import org.jspecify.annotations.Nullable;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * The refinery: distils crude oil into kerosene (the rocket fuel, {@code spacers:fuel}). {@link #OIL} mB of oil and
 * {@link #COST} FE give 1 mB a tick (a combustion generator runs it). Oil sand used on the controller (or fed into it by
 * a hopper) gives {@link #SAND_OIL} mB oil each. Methane from Titan (docs/planeten/titan.md) it splits instead: {@link #METHANE}
 * mB and the same power give {@link #HYDROGEN} mB of hydrogen a tick and a graphite for every {@link #METHANE_PER_GRAPHITE} mB,
 * taken out with an empty hand or by a hopper below the controller. The tanks hold one kind at a time.
 */
public class RefineryBlockEntity extends RigBlockEntity {
    public static final int OIL = 2, COST = 40, SAND_OIL = 125, METHANE = 2, HYDROGEN = 3, METHANE_PER_GRAPHITE = 1_000;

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
    }, new String[][]{ // hidden casings: collision height in 2 px (tools/casing_heights.py)
            {"666", "868", "688"},
            {"000", "705", "085"},
            {"000", "000", "080"},
            {"000", "000", "080"},
    });

    public final FluidStore fuel = tank(Content.FUEL.get(), Content.HYDROGEN.get());
    /** Saved as NeoForge's own item handler did, a list of one stack: worlds from before the Fabric port load. */
    private static final Codec<List<ItemStack>> GRAPHITE = ItemStack.OPTIONAL_CODEC.listOf();
    /** Split off the methane, up to a stack; full, it stops the refinery. */
    private int graphite;
    /** The loader's view of its items, made once (see {@link FluidStore#view}). */
    public @Nullable Object items;
    /** Methane split since the last graphite, mB. */
    private int split;

    public RefineryBlockEntity(BlockPos pos, BlockState state) {
        super(Content.REFINERY_BE.get(), pos, state);
    }

    @Override
    protected FluidStore input() {
        return tank(Content.CRUDE_OIL.get(), Content.METHANE.get());
    }

    @Override
    protected String ports() {
        return "EFO";
    }

    @Override
    protected SoundEvent sound() {
        return Content.REFINERY_SOUND.get();
    }

    @Override
    protected boolean work(ServerLevel level) {
        boolean methane = oil.holds(Content.METHANE.get());
        int o = oil.amount() - (methane ? METHANE : OIL), f = fuel.amount() + (methane ? HYDROGEN : 1);
        if (o < 0 || f > CAPACITY || blocked() || methane && graphite >= Content.GRAPHITE.get().getDefaultMaxStackSize() || !use(COST)) return false;
        fuel.set(made(), f); // before the oil tank runs empty and forgets what it held
        oil.set(oil.fluid(), o);
        if (methane && (split += METHANE) >= METHANE_PER_GRAPHITE) {
            split -= METHANE_PER_GRAPHITE;
            graphite++;
            setChanged();
        }
        return true;
    }

    /** What it makes of what its oil tank holds. */
    private Fluid made() {
        return oil.holds(Content.METHANE.get()) ? Content.HYDROGEN.get() : Content.FUEL.get();
    }

    /** Whether the fuel tank still holds the other fuel. */
    private boolean blocked() {
        return oil.amount() > 0 && fuel.amount() > 0 && !fuel.holds(made());
    }

    /** Graphite waiting in it, for the loader's item view (hoppers, pipes), which takes it out with {@link #graphite(int)} and calls {@link #setChanged}. */
    public int graphite() {
        return graphite;
    }

    public void graphite(int count) {
        graphite = count;
    }

    /** How many oil sand it could press out now. */
    public int sandRoom() {
        return oil.takes(Content.CRUDE_OIL.get(), CAPACITY) / SAND_OIL;
    }

    /** An empty hand takes the graphite out. */
    @Override
    protected void open(ServerPlayer player) {
        super.open(player);
        if (graphite == 0) return;
        player.getInventory().placeItemBackInInventory(new ItemStack(Content.GRAPHITE.get(), graphite), Prediction.SERVER_ONLY);
        graphite = 0;
        setChanged();
    }

    /** Oil sand: pressed out into the oil tank, as much of the stack as fits. */
    @Override
    boolean insert(ItemStack stack, Player player) {
        if (!stack.is(Content.OIL_SAND.get().asItem())) return false;
        int n = Math.min(stack.getCount(), sandRoom());
        if (n <= 0) return false;
        oil.insert(Content.CRUDE_OIL.get(), n * SAND_OIL);
        stack.consume(n, player);
        return true;
    }

    @Override
    Component status() {
        Component in = name(oil, Content.CRUDE_OIL.get()), out = name(fuel, made());
        return blocked() ? Component.translatable("block.spacers.refinery.blocked", in, out, fuel.amount())
                : Component.translatable("block.spacers.refinery.status", in, oil.amount(), out, fuel.amount(), graphite, energy.amount());
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        fuel.load(in.childOrEmpty("fuel"));
        in.childOrEmpty("graphite").read("stacks", GRAPHITE).ifPresent(l -> graphite = l.isEmpty() ? 0 : l.getFirst().getCount());
        split = in.getIntOr("split", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        fuel.save(out.child("fuel"));
        out.child("graphite").store("stacks", GRAPHITE, List.of(new ItemStack(Content.GRAPHITE.get(), graphite)));
        out.putInt("split", split);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (fuel.amount() > 0) b.set(fuel.holds(Content.HYDROGEN.get()) ? Content.STORED_HYDROGEN.get() : Content.STORED_FUEL.get(), fuel.amount());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        fuel.set(Content.FUEL.get(), in.getOrDefault(Content.STORED_FUEL.get(), 0));
        if (in.get(Content.STORED_HYDROGEN.get()) != null) fuel.set(Content.HYDROGEN.get(), in.get(Content.STORED_HYDROGEN.get()));
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (level != null) Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(Content.GRAPHITE.get(), graphite));
    }
}
