package de.spacers.power;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

/**
 * Block state properties of every multiblock controller ({@link Multiblock}): {@code FACING} faces the player who placed
 * it, the machine extends behind it; {@code FORMED} while the structure is complete. The electrolyzer itself is a
 * {@link de.spacers.oil.RigBlock} since Teil 17f; the name stays, as all controllers use these.
 */
public final class ElectrolyzerBlock {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty FORMED = BooleanProperty.create("formed");

    private ElectrolyzerBlock() {}
}
