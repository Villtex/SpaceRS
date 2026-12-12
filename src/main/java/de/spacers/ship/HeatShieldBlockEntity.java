package de.spacers.ship;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import java.util.List;

import de.spacers.power.ElectrolyzerBlock;
import de.spacers.power.MachinePayload;
import de.spacers.power.Multiblock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;

/**
 * The heat shield: a 3×3 multiblock of heat shield tiles with an emitter on top. During re-entry ({@link Reentry}) a
 * complete one on the ship takes {@link #COST} FE per tick, exposed column and unit of air density and keeps every block
 * from burning; the client draws a plasma sheath around the ship. Short of power or cells it holds off that share of
 * the heat. A 5×5 front for the 5 s of re-entry takes 50,000 FE on Earth (half the store), 1,000 on Mars, 150,000 on Venus.
 */
public class HeatShieldBlockEntity extends BlockEntity {
    static final int COST = 20, CAPACITY = 100_000;

    /** @ controller, T heat shield tile, E energy port, X emitter. */
    static final Multiblock SHAPE = new Multiblock(new String[][]{
            {"E@T", "TTT", "TTT"},
            {"   ", " X ", "   "},
    }, c -> switch (c) {
        case '@' -> Content.HEAT_SHIELD_CONTROLLER.get();
        case 'T' -> Content.HEAT_SHIELD.get();
        case 'E' -> Content.ENERGY_PORT.get();
        case 'X' -> Content.HEAT_SHIELD_EMITTER.get();
        default -> null;
    });
    /** Cells of {@link #SHAPE}. */
    static final int SIZE = 10;

    final SimpleEnergyHandler energy = new SimpleEnergyHandler(CAPACITY, 1_000, 0) {
        @Override
        protected void onEnergyChanged(int previous) {
            setChanged();
        }
    };

    public HeatShieldBlockEntity(BlockPos pos, BlockState state) {
        super(Content.HEAT_SHIELD_BE.get(), pos, state);
    }

    /** Energy port: power in, while complete (the electrolyzer's port provider comes first and gives null here). */
    public static void registerPort(RegisterCapabilitiesEvent e) {
        e.registerBlock(Capabilities.Energy.BLOCK, (level, pos, state, be, side) -> {
            BlockPos c = SHAPE.controller(level, pos, 'E');
            return c != null && level.getBlockEntity(c) instanceof HeatShieldBlockEntity m ? m.energy : null;
        }, Content.ENERGY_PORT.get());
    }

    static void tick(Level level, BlockPos pos, BlockState state, HeatShieldBlockEntity be) {
        state = SHAPE.update(level, pos, state, "E");
        // the emitter's crystal glows while the shield is complete
        BlockPos emitter = Multiblock.cell(pos, state.getValue(ElectrolyzerBlock.FACING), 1, 1, 1);
        BlockState e = level.getBlockState(emitter);
        boolean lit = state.getValue(ElectrolyzerBlock.FORMED);
        if (e.is(Content.HEAT_SHIELD_EMITTER.get()) && e.getValue(BlockStateProperties.LIT) != lit)
            level.setBlock(emitter, e.setValue(BlockStateProperties.LIT, lit), Block.UPDATE_ALL);
        if (level.getGameTime() % 20 == 0) be.payload(false).send((ServerLevel) level);
    }

    /** Its screen: stored power and whether it is complete. */
    MachinePayload payload(boolean open) {
        int missing = getBlockState().getValue(ElectrolyzerBlock.FORMED) ? 0 : SHAPE.missing(level, worldPosition, getBlockState().getValue(ElectrolyzerBlock.FACING));
        return new MachinePayload(worldPosition,
                List.of(new MachinePayload.Bar("gui.spacers.machine.energy", (int) energy.getAmountAsLong(), CAPACITY, MachinePayload.ENERGY)),
                missing > 0 ? "block.spacers.heat_shield_controller.incomplete" : "gui.spacers.machine.ready", missing, open);
    }

    /**
     * Shields the ship's {@code columns} exposed columns for a tick in air of {@code density} with the heat shields on
     * {@code ship}: 0 (none) to 1 (fully held off). Each shield covers the share of its cells that stand and of the power
     * it needs that it has, and takes that power.
     */
    static double shield(ServerLevel level, Ship ship, int columns, double density) {
        double held = 0;
        for (int cx = ship.minChunk().x(); cx <= ship.maxChunk().x(); cx++)
            for (int cz = ship.minChunk().z(); cz <= ship.maxChunk().z(); cz++)
                for (BlockEntity b : level.getChunk(cx, cz).getBlockEntities().values())
                    if (b instanceof HeatShieldBlockEntity be && inside(b.getBlockPos(), ship)) {
                        held += be.take(columns * COST * density, 1 - held);
                        if (held >= 1) return 1;
                    }
        return held;
    }

    private static boolean inside(BlockPos p, Ship ship) {
        return p.getX() >= ship.min().getX() && p.getY() >= ship.min().getY() && p.getZ() >= ship.min().getZ()
                && p.getX() <= ship.max().getX() && p.getY() <= ship.max().getY() && p.getZ() <= ship.max().getZ();
    }

    /** Covers up to {@code wanted} of the ship for a tick that fully shielded costs {@code cost}; the share it covers (paid pro rata). */
    private double take(double cost, double wanted) {
        BlockState state = getBlockState();
        int missing = state.getValue(ElectrolyzerBlock.FORMED) ? 0 : SHAPE.missing(level, worldPosition, state.getValue(ElectrolyzerBlock.FACING));
        // whole but not formed: another controller owns these cells
        double cells = state.getValue(ElectrolyzerBlock.FORMED) ? 1 : missing == 0 ? 0 : 1 - missing / (double) SIZE;
        double share = Math.min(wanted, cells), need = cost * share;
        int e = (int) energy.getAmountAsLong();
        if (share <= 0 || e <= 0) return 0;
        if (e >= need) {
            energy.set(e - (int) Math.ceil(need));
            return share;
        }
        energy.set(0);
        return share * e / need;
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.deserialize(in.childOrEmpty("energy"));
    }

    /** Broken, the controller keeps its power in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (energy.getAmountAsLong() > 0) b.set(Content.STORED_ENERGY.get(), (int) energy.getAmountAsLong());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        energy.set(in.getOrDefault(Content.STORED_ENERGY.get(), 0));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.serialize(out.child("energy"));
    }
}
