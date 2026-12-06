package de.spacers.power;

import java.util.function.Function;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * The shape of a multiblock machine (like the big machines of SQ-Nuclear): the controller ({@code @}, with
 * {@link ElectrolyzerBlock#FACING} and {@link ElectrolyzerBlock#FORMED}) sits at the front of the bottom layer, in the
 * middle column, facing out; the machine extends behind it.
 *
 * @param layout layers bottom to top; rows front (the controller's side) to back; three columns left to right seen
 *               from the front; space = anything
 * @param blocks the block each layout letter stands for, null for any
 */
public record Multiblock(String[][] layout, Function<Character, @Nullable Block> blocks) {
    /** World position of layout cell (column {@code x}, layer {@code y}, row {@code z}) for a controller at {@code pos}. */
    public static BlockPos cell(BlockPos pos, Direction facing, int x, int y, int z) {
        // seen from the front the viewer's right is the controller's counter-clockwise side; rows go away from the front
        return pos.relative(facing.getCounterClockWise(), x - 1).above(y).relative(facing.getOpposite(), z);
    }

    /** Number of layout cells around the controller at {@code pos} that do not hold their block. */
    public int missing(Level level, BlockPos pos, Direction facing) {
        int n = 0;
        for (int y = 0; y < layout.length; y++)
            for (int z = 0; z < layout[y].length; z++)
                for (int x = 0; x < 3; x++) {
                    Block b = blocks.apply(layout[y][z].charAt(x));
                    if (b != null && !level.getBlockState(cell(pos, facing, x, y, z)).is(b)) n++;
                }
        return n;
    }

    /** Position of the formed controller whose cell {@code letter} is at {@code pos}, or null. */
    public @Nullable BlockPos controller(Level level, BlockPos pos, char letter) {
        Block controller = blocks.apply('@');
        for (int y = 0; y < layout.length; y++)
            for (int z = 0; z < layout[y].length; z++) {
                int x = layout[y][z].indexOf(letter);
                if (x < 0) continue;
                for (Direction facing : Direction.Plane.HORIZONTAL) {
                    // the controller sits at layout (1, 0, 0): step back from the letter's cell
                    BlockPos c = cell(pos, facing, 2 - x, -y, -z);
                    BlockState s = level.getBlockState(c);
                    if (s.is(controller) && s.getValue(ElectrolyzerBlock.FACING) == facing && s.getValue(ElectrolyzerBlock.FORMED)) return c;
                }
            }
        return null;
    }

    /**
     * Once a second: checks the structure and sets the controller's {@code FORMED}; returns the controller's state now.
     * Cells of {@code ports} hand out the machine's storage only while formed, so their neighbours must ask again.
     */
    public BlockState update(Level level, BlockPos pos, BlockState state, String ports) {
        return update(level, pos, state, ports, false);
    }

    /** As above; with {@code hide} the casings and ports are hidden while formed (the controller draws the machine). */
    public BlockState update(Level level, BlockPos pos, BlockState state, String ports, boolean hide) {
        if ((level.getGameTime() + pos.hashCode()) % 20 != 0) return state;
        Direction facing = state.getValue(ElectrolyzerBlock.FACING);
        boolean formed = missing(level, pos, facing) == 0;
        if (state.getValue(ElectrolyzerBlock.FORMED) == formed) return state;
        level.setBlock(pos, state = state.setValue(ElectrolyzerBlock.FORMED, formed), Block.UPDATE_ALL);
        if (hide) hide(level, pos, facing, formed);
        for (int y = 0; y < layout.length; y++) for (int z = 0; z < layout[y].length; z++) for (int x = 0; x < 3; x++)
            if (ports.indexOf(layout[y][z].charAt(x)) >= 0) level.invalidateCapabilities(cell(pos, facing, x, y, z));
        return state;
    }

    /** Hides or shows the casings and ports of the machine whose controller is at {@code pos}. */
    public void hide(Level level, BlockPos pos, Direction facing, boolean hidden) {
        for (int y = 0; y < layout.length; y++) for (int z = 0; z < layout[y].length; z++) for (int x = 0; x < 3; x++) {
            BlockPos c = cell(pos, facing, x, y, z);
            BlockState s = level.getBlockState(c);
            if (s.getBlock() instanceof CasingBlock && s.getValue(CasingBlock.HIDDEN) != hidden)
                level.setBlock(c, s.setValue(CasingBlock.HIDDEN, hidden), Block.UPDATE_ALL);
        }
    }
}
