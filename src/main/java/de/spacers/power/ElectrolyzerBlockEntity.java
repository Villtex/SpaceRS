package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.life.SpaceSuitItem;
import de.spacers.oil.RigBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;

/**
 * The electrolyzer: a 3×3×3 multiblock drawn as one GeckoLib machine ({@link de.spacers.oil.RigBlock}) that splits water
 * into hydrogen (fuel of the titanium engines) and oxygen with power: each tick {@link #RATE} mB water and {@link #COST}
 * FE give as much hydrogen and half as much liquid oxygen. Oxygen leaves at its own port or fills the bottle or suit
 * in its screen's slot ({@link ElectrolyzerMenu}), {@link #FILL} seconds a tick (1 mB = 1 s of air). Two solar panels
 * in full sun run it; a full ship tank (16 buckets of hydrogen) takes ≈ 13 minutes.
 */
public class ElectrolyzerBlockEntity extends RigBlockEntity {
    public static final int RATE = 1, COST = 40, OXYGEN_CAPACITY = 4_000, FILL = 5;
    /** Why it stands still, as {@link ElectrolyzerMenu} shows it. */
    static final int RUNNING = 0, NO_WATER = 1, NO_POWER = 2, HYDROGEN_FULL = 3, OXYGEN_FULL = 4;

    /** @ controller, C casing, G glass, E energy port, W water port, F fuel port (hydrogen out), X oxygen port. */
    public static final Multiblock SHAPE = new Multiblock(new String[][]{
            {"E@F", "CCC", "CXC"},
            {"CGC", "G G", "CGC"},
            {"CCC", "CWC", "CCC"},
    }, c -> switch (c) {
        case '@' -> Content.ELECTROLYZER.get();
        case 'C' -> Content.MACHINE_CASING.get();
        case 'G' -> Blocks.GLASS;
        case 'E' -> Content.ENERGY_PORT.get();
        case 'W' -> Content.WATER_PORT.get();
        case 'F' -> Content.FUEL_PORT.get();
        case 'X' -> Content.OXYGEN_PORT.get();
        default -> null;
    }, new String[][]{ // hidden casings: collision height in 2 px (tools/casing_heights.py)
            {"888", "888", "888"},
            {"688", "888", "888"},
            {"025", "242", "525"},
    });

    final FluidStacksResourceHandler water = tank(Fluids.WATER);
    final FluidStacksResourceHandler hydrogen = tank(Content.HYDROGEN.get());
    final FluidStacksResourceHandler oxygen = new FluidStacksResourceHandler(1, OXYGEN_CAPACITY) {
        @Override
        public boolean isValid(int index, FluidResource resource) {
            return resource.getFluid() == Content.LIQUID_OXYGEN.get();
        }

        @Override
        protected void onContentsChanged(int index, FluidStack previous) {
            setChanged();
        }
    };
    /** The bottle or suit being filled with oxygen. */
    public final SimpleContainer bottle = new SimpleContainer(1) {
        @Override
        public boolean canPlaceItem(int slot, ItemStack stack) {
            return stack.has(Content.OXYGEN.get());
        }

        @Override
        public void setChanged() {
            ElectrolyzerBlockEntity.this.setChanged();
        }
    };
    /** Half a mB of oxygen not yet in the tank. */
    private boolean half;
    /** Water level as the client last saw it (16ths of the tank), for the water in the glass. */
    private int shownWater = -1;

    /** What the screen shows: energy, water, hydrogen, oxygen, state. */
    final ContainerData data = new ContainerData() {
        @Override
        public int get(int i) {
            return switch (i) {
                case 0 -> (int) energy.getAmountAsLong();
                case 1 -> amount(water);
                case 2 -> amount(hydrogen);
                case 3 -> amount(oxygen);
                default -> state();
            };
        }

        @Override
        public void set(int i, int value) {}

        @Override
        public int getCount() {
            return ElectrolyzerMenu.DATA;
        }
    };

    public ElectrolyzerBlockEntity(BlockPos pos, BlockState state) {
        super(Content.ELECTROLYZER_BE.get(), pos, state);
    }

    /** The complete electrolyzer whose {@code port} (a layout letter) is at {@code pos}, or null. */
    static @Nullable ElectrolyzerBlockEntity at(Level level, BlockPos pos, char port) {
        BlockPos c = SHAPE.controller(level, pos, port);
        return c != null && level.getBlockEntity(c) instanceof ElectrolyzerBlockEntity be ? be : null;
    }

    /** Ports: energy and water in, hydrogen and oxygen out, through whichever machine they belong to. */
    public static void registerPorts(RegisterCapabilitiesEvent e) {
        e.registerBlock(Capabilities.Energy.BLOCK, (level, pos, state, be, side) -> {
            ElectrolyzerBlockEntity m = at(level, pos, 'E');
            return m == null ? null : m.energy;
        }, Content.ENERGY_PORT.get());
        e.registerBlock(Capabilities.Fluid.BLOCK, (level, pos, state, be, side) -> {
            ElectrolyzerBlockEntity m = at(level, pos, 'W');
            return m == null ? null : m.water;
        }, Content.WATER_PORT.get());
        e.registerBlock(Capabilities.Fluid.BLOCK, (level, pos, state, be, side) -> {
            ElectrolyzerBlockEntity m = at(level, pos, 'F');
            return m == null ? null : m.hydrogen;
        }, Content.FUEL_PORT.get());
        e.registerBlock(Capabilities.Fluid.BLOCK, (level, pos, state, be, side) -> {
            ElectrolyzerBlockEntity m = at(level, pos, 'X');
            return m == null ? null : m.oxygen;
        }, Content.OXYGEN_PORT.get());
    }

    /** {@link #RUNNING} or why the machine stands still. */
    int state() {
        if (amount(water) < RATE) return NO_WATER;
        if (amount(hydrogen) + RATE > CAPACITY) return HYDROGEN_FULL;
        if (amount(oxygen) + RATE > OXYGEN_CAPACITY) return OXYGEN_FULL;
        if (energy.getAmountAsLong() < RATE * COST) return NO_POWER;
        return RUNNING;
    }

    @Override
    protected boolean work(ServerLevel level) {
        fillBottle();
        int w = amount(water);
        if (w * 16 / CAPACITY != shownWater) { // the client draws the water in the glass
            shownWater = w * 16 / CAPACITY;
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
        if (state() != RUNNING || !use(RATE * COST)) return false;
        set(water, Fluids.WATER, w - RATE);
        set(hydrogen, Content.HYDROGEN.get(), amount(hydrogen) + RATE);
        half = !half;
        if (!half) set(oxygen, Content.LIQUID_OXYGEN.get(), amount(oxygen) + RATE);
        return true;
    }

    /** Oxygen from the tank into the bottle or suit in the slot. */
    private void fillBottle() {
        ItemStack s = bottle.getItem(0);
        int have = s.getOrDefault(Content.OXYGEN.get(), SpaceSuitItem.CAPACITY);
        int n = Math.min(FILL, Math.min(SpaceSuitItem.CAPACITY - have, amount(oxygen)));
        if (n <= 0) return;
        s.set(Content.OXYGEN.get(), have + n);
        set(oxygen, Content.LIQUID_OXYGEN.get(), amount(oxygen) - n);
    }

    @Override
    protected String ports() {
        return "EWFX";
    }

    @Override
    protected SoundEvent sound() {
        return Content.ELECTROLYZER_SOUND.get();
    }

    @Override
    protected void open(ServerPlayer player) {
        player.openMenu(new SimpleMenuProvider((id, inv, p) -> new ElectrolyzerMenu(id, inv, bottle, data,
                ContainerLevelAccess.create(level, worldPosition)), Component.translatable("block.spacers.electrolyzer")));
    }

    /** The water level in the glass, 0–1, as the client knows it. */
    public float waterLevel() {
        return amount(water) / (float) CAPACITY;
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        super.preRemoveSideEffects(pos, state);
        if (level != null) Containers.dropContents(level, pos, bottle);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        water.deserialize(in.childOrEmpty("water"));
        // saves from before 06.12.2026 call the tank "fuel"
        in.child("hydrogen").or(() -> in.child("fuel")).ifPresent(hydrogen::deserialize);
        oxygen.deserialize(in.childOrEmpty("oxygen"));
        bottle.setItem(0, in.read("bottle", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        water.serialize(out.child("water"));
        hydrogen.serialize(out.child("hydrogen"));
        oxygen.serialize(out.child("oxygen"));
        out.store("bottle", ItemStack.OPTIONAL_CODEC, bottle.getItem(0));
    }

    /** Broken, the controller keeps power, water, hydrogen and oxygen in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (amount(water) > 0) b.set(Content.STORED_WATER.get(), amount(water));
        if (amount(hydrogen) > 0) b.set(Content.STORED_HYDROGEN.get(), amount(hydrogen));
        if (amount(oxygen) > 0) b.set(Content.STORED_OXYGEN.get(), amount(oxygen));
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        set(water, Fluids.WATER, in.getOrDefault(Content.STORED_WATER.get(), 0));
        set(hydrogen, Content.HYDROGEN.get(), in.getOrDefault(Content.STORED_HYDROGEN.get(), in.getOrDefault(Content.STORED_FUEL.get(), 0))); // or an older item
        set(oxygen, Content.LIQUID_OXYGEN.get(), in.getOrDefault(Content.STORED_OXYGEN.get(), 0));
    }
}
