package de.spacers.power;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.platform.FluidStore;
import de.spacers.platform.Ports;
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

/**
 * The electrolyzer: a 3×3×3 multiblock drawn as one GeckoLib machine ({@link de.spacers.oil.RigBlock}) that splits water
 * into hydrogen (fuel of the titanium engines) and oxygen with power: each tick {@link #RATE} mB water and {@link #COST}
 * FE give as much hydrogen and half as much liquid oxygen. Oxygen leaves at its own port or fills the bottle or suit
 * in its screen's slot ({@link ElectrolyzerMenu}), {@link #FILL} seconds a tick (1 mB = 1 s of air). Two solar panels
 * in full sun run it; a full ship tank (16 buckets of hydrogen) takes ≈ 13 minutes. Heavy ice from Neptune's sea goes first: in {@link #ICE_TICKS}
 * ticks each gives a deuterium, without any water (docs/planeten/neptun.md, Teil 13zz7).
 */
public class ElectrolyzerBlockEntity extends RigBlockEntity {
    public static final int RATE = 1, COST = 40, OXYGEN_CAPACITY = 4_000, FILL = 5, ICE_TICKS = 400;
    /** Why it stands still, as {@link ElectrolyzerMenu} shows it. */
    static final int RUNNING = 0, NO_WATER = 1, NO_POWER = 2, HYDROGEN_FULL = 3, OXYGEN_FULL = 4, DEUTERIUM = 5;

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

    final FluidStore water = tank(Fluids.WATER);
    public final FluidStore hydrogen = tank(Content.HYDROGEN.get());
    public final FluidStore oxygen = new FluidStore(OXYGEN_CAPACITY, this::setChanged, Content.LIQUID_OXYGEN.get());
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
    /** Heavy ice going in (0) and the deuterium out of it (1), and how many ticks the piece at work has had. */
    public final SimpleContainer ice = new SimpleContainer(2) {
        @Override
        public boolean canPlaceItem(int slot, ItemStack stack) {
            return slot == 0 && stack.is(Content.HEAVY_ICE.get().asItem());
        }

        @Override
        public void setChanged() {
            ElectrolyzerBlockEntity.this.setChanged();
        }
    };
    private int iceTicks;
    /** Half a mB of oxygen not yet in the tank. */
    private boolean half;
    /** Water level as the client last saw it (16ths of the tank), for the water in the glass. */
    private int shownWater = -1;

    /** What the screen shows: energy, water, hydrogen, oxygen, state, ticks of the ice at work. */
    final ContainerData data = new ContainerData() {
        @Override
        public int get(int i) {
            return switch (i) {
                case 0 -> energy.amount();
                case 1 -> water.amount();
                case 2 -> hydrogen.amount();
                case 3 -> oxygen.amount();
                case 4 -> state();
                default -> iceTicks;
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
    public static void registerPorts(Ports p) {
        p.energyPort(Content.ENERGY_PORT.get(), (level, pos) -> at(level, pos, 'E') instanceof ElectrolyzerBlockEntity m ? m.energy : null);
        p.fluidPort(Content.WATER_PORT.get(), (level, pos) -> at(level, pos, 'W') instanceof ElectrolyzerBlockEntity m ? m.water : null);
        p.fluidPort(Content.FUEL_PORT.get(), (level, pos) -> at(level, pos, 'F') instanceof ElectrolyzerBlockEntity m ? m.hydrogen : null);
        p.fluidPort(Content.OXYGEN_PORT.get(), (level, pos) -> at(level, pos, 'X') instanceof ElectrolyzerBlockEntity m ? m.oxygen : null);
    }

    /** Whether there is heavy ice to work on and room for what comes out of it. */
    private boolean hasIce() {
        ItemStack out = ice.getItem(1);
        return !ice.getItem(0).isEmpty() && (out.isEmpty() || out.getCount() < out.getMaxStackSize());
    }

    /** {@link #RUNNING}, {@link #DEUTERIUM} or why the machine stands still. */
    int state() {
        if (hasIce()) return energy.amount() < COST ? NO_POWER : DEUTERIUM;
        if (water.amount() < RATE) return NO_WATER;
        if (hydrogen.amount() + RATE > CAPACITY) return HYDROGEN_FULL;
        if (oxygen.amount() + RATE > OXYGEN_CAPACITY) return OXYGEN_FULL;
        if (energy.amount() < RATE * COST) return NO_POWER;
        return RUNNING;
    }

    @Override
    protected boolean work(ServerLevel level) {
        fillBottle();
        int w = water.amount();
        if (w * 16 / CAPACITY != shownWater) { // the client draws the water in the glass
            shownWater = w * 16 / CAPACITY;
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
        if (hasIce()) {
            if (!use(COST)) return false;
            if (++iceTicks >= ICE_TICKS) {
                iceTicks = 0;
                ice.removeItem(0, 1);
                ice.setItem(1, new ItemStack(Content.DEUTERIUM.get(), ice.getItem(1).getCount() + 1));
            }
            return true;
        }
        iceTicks = 0;
        if (state() != RUNNING || !use(RATE * COST)) return false;
        water.set(Fluids.WATER, w - RATE);
        hydrogen.set(Content.HYDROGEN.get(), hydrogen.amount() + RATE);
        half = !half;
        if (!half) oxygen.set(Content.LIQUID_OXYGEN.get(), oxygen.amount() + RATE);
        return true;
    }

    /** Oxygen from the tank into the bottle or suit in the slot. */
    private void fillBottle() {
        ItemStack s = bottle.getItem(0);
        int have = s.getOrDefault(Content.OXYGEN.get(), SpaceSuitItem.CAPACITY);
        int n = Math.min(FILL, Math.min(SpaceSuitItem.CAPACITY - have, oxygen.amount()));
        if (n <= 0) return;
        s.set(Content.OXYGEN.get(), have + n);
        oxygen.set(Content.LIQUID_OXYGEN.get(), oxygen.amount() - n);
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
        player.openMenu(new SimpleMenuProvider((id, inv, p) -> new ElectrolyzerMenu(id, inv, bottle, ice, data,
                ContainerLevelAccess.create(level, worldPosition)), Component.translatable("block.spacers.electrolyzer")));
    }

    /** The water level in the glass, 0–1, as the client knows it. */
    public float waterLevel() {
        return water.amount() / (float) CAPACITY;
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
        if (level == null) return;
        Containers.dropContents(level, pos, bottle);
        Containers.dropContents(level, pos, ice);
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        water.load(in.childOrEmpty("water"));
        // saves from before 06.12.2026 call the tank "fuel"
        in.child("hydrogen").or(() -> in.child("fuel")).ifPresent(hydrogen::load);
        oxygen.load(in.childOrEmpty("oxygen"));
        bottle.setItem(0, in.read("bottle", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY));
        ice.setItem(0, in.read("heavy_ice", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY));
        ice.setItem(1, in.read("deuterium", ItemStack.OPTIONAL_CODEC).orElse(ItemStack.EMPTY));
        iceTicks = in.getIntOr("ice_ticks", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        water.save(out.child("water"));
        hydrogen.save(out.child("hydrogen"));
        oxygen.save(out.child("oxygen"));
        out.store("bottle", ItemStack.OPTIONAL_CODEC, bottle.getItem(0));
        out.store("heavy_ice", ItemStack.OPTIONAL_CODEC, ice.getItem(0));
        out.store("deuterium", ItemStack.OPTIONAL_CODEC, ice.getItem(1));
        out.putInt("ice_ticks", iceTicks);
    }

    /** Broken, the controller keeps power, water, hydrogen and oxygen in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (water.amount() > 0) b.set(Content.STORED_WATER.get(), water.amount());
        if (hydrogen.amount() > 0) b.set(Content.STORED_HYDROGEN.get(), hydrogen.amount());
        if (oxygen.amount() > 0) b.set(Content.STORED_OXYGEN.get(), oxygen.amount());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        water.set(Fluids.WATER, in.getOrDefault(Content.STORED_WATER.get(), 0));
        hydrogen.set(Content.HYDROGEN.get(), in.getOrDefault(Content.STORED_HYDROGEN.get(), in.getOrDefault(Content.STORED_FUEL.get(), 0))); // or an older item
        oxygen.set(Content.LIQUID_OXYGEN.get(), in.getOrDefault(Content.STORED_OXYGEN.get(), 0));
    }
}
