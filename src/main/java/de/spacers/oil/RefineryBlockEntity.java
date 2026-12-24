package de.spacers.oil;

import de.spacers.Content;
import de.spacers.power.Multiblock;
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
import net.neoforged.neoforge.transfer.CombinedResourceHandler;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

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

    final FluidStacksResourceHandler fuel = tank(Content.FUEL.get(), Content.HYDROGEN.get());
    /** Split off the methane, up to a stack; full, it stops the refinery. */
    private final ItemStacksResourceHandler graphite = new ItemStacksResourceHandler(1) {
        @Override
        public boolean isValid(int index, ItemResource resource) {
            return false; // only comes out
        }

        @Override
        protected void onContentsChanged(int index, ItemStack previous) {
            setChanged();
        }
    };
    /** Methane split since the last graphite, mB. */
    private int split;
    /** Oil sand from a hopper or pipe into the controller, pressed out at once (the oil tank keeps the transaction). */
    private final ResourceHandler<ItemResource> sand = new ResourceHandler<>() {
        @Override
        public int size() {
            return 1;
        }

        @Override
        public ItemResource getResource(int index) {
            return ItemResource.EMPTY;
        }

        @Override
        public long getAmountAsLong(int index) {
            return 0;
        }

        @Override
        public long getCapacityAsLong(int index, ItemResource resource) {
            return 64; // asked with the empty resource too (hoppers: "is it full?")
        }

        @Override
        public boolean isValid(int index, ItemResource resource) {
            return resource.is(Content.OIL_SAND.asItem());
        }

        @Override
        public int insert(int index, ItemResource resource, int amount, TransactionContext tx) {
            int n = isValid(index, resource) ? Math.min(amount, (CAPACITY - amount(oil)) / SAND_OIL) : 0;
            return n <= 0 ? 0 : oil.insert(FluidResource.of(Content.CRUDE_OIL.get()), n * SAND_OIL, tx) / SAND_OIL;
        }

        @Override
        public int extract(int index, ItemResource resource, int amount, TransactionContext tx) {
            return 0;
        }
    };
    final ResourceHandler<ItemResource> items = new CombinedResourceHandler<>(sand, graphite);

    public RefineryBlockEntity(BlockPos pos, BlockState state) {
        super(Content.REFINERY_BE.get(), pos, state);
    }

    @Override
    protected FluidStacksResourceHandler input() {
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
        boolean methane = holds(oil, Content.METHANE.get());
        int o = amount(oil) - (methane ? METHANE : OIL), f = amount(fuel) + (methane ? HYDROGEN : 1);
        if (o < 0 || f > CAPACITY || blocked() || methane && graphite() >= Content.GRAPHITE.get().getDefaultMaxStackSize() || !use(COST)) return false;
        set(fuel, made(), f); // before the oil tank runs empty and forgets what it held
        set(oil, oil.getResource(0).getFluid(), o);
        if (methane && (split += METHANE) >= METHANE_PER_GRAPHITE) {
            split -= METHANE_PER_GRAPHITE;
            graphite.set(0, ItemResource.of(Content.GRAPHITE.get()), graphite() + 1);
        }
        return true;
    }

    /** What it makes of what its oil tank holds. */
    private Fluid made() {
        return holds(oil, Content.METHANE.get()) ? Content.HYDROGEN.get() : Content.FUEL.get();
    }

    /** Whether the fuel tank still holds the other fuel. */
    private boolean blocked() {
        return amount(oil) > 0 && amount(fuel) > 0 && !holds(fuel, made());
    }

    private int graphite() {
        return (int) graphite.getAmountAsLong(0);
    }

    /** An empty hand takes the graphite out. */
    @Override
    protected void open(ServerPlayer player) {
        super.open(player);
        if (graphite() == 0) return;
        player.getInventory().placeItemBackInInventory(new ItemStack(Content.GRAPHITE.get(), graphite()), Prediction.SERVER_ONLY);
        graphite.set(0, ItemResource.EMPTY, 0);
    }

    /** Oil sand: pressed out into the oil tank, as much of the stack as fits. */
    @Override
    boolean insert(ItemStack stack, Player player) {
        if (!stack.is(Content.OIL_SAND.asItem())) return false;
        int n = Math.min(stack.getCount(), (CAPACITY - amount(oil)) / SAND_OIL);
        if (n <= 0 || holds(oil, Content.METHANE.get())) return false;
        set(oil, Content.CRUDE_OIL.get(), amount(oil) + n * SAND_OIL);
        stack.consume(n, player);
        return true;
    }

    @Override
    Component status() {
        Component in = name(oil, Content.CRUDE_OIL.get()), out = name(fuel, made());
        return blocked() ? Component.translatable("block.spacers.refinery.blocked", in, out, amount(fuel))
                : Component.translatable("block.spacers.refinery.status", in, amount(oil), out, amount(fuel), graphite(), energy.getAmountAsLong());
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        fuel.deserialize(in.childOrEmpty("fuel"));
        graphite.deserialize(in.childOrEmpty("graphite"));
        split = in.getIntOr("split", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        fuel.serialize(out.child("fuel"));
        graphite.serialize(out.child("graphite"));
        out.putInt("split", split);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (amount(fuel) > 0) b.set(holds(fuel, Content.HYDROGEN.get()) ? Content.STORED_HYDROGEN.get() : Content.STORED_FUEL.get(), amount(fuel));
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        set(fuel, Content.FUEL.get(), in.getOrDefault(Content.STORED_FUEL.get(), 0));
        if (in.has(Content.STORED_HYDROGEN.get())) set(fuel, Content.HYDROGEN.get(), in.get(Content.STORED_HYDROGEN.get()));
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (level != null) Containers.dropContents(level, pos, graphite.copyToList());
    }
}
