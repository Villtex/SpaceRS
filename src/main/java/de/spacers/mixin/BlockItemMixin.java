package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * No block on a ship where an entity stands: vanilla looks for entities at the shipyard position, but they live at the
 * ship's place in the world.
 */
@Mixin(BlockItem.class)
abstract class BlockItemMixin {
    @Inject(method = "canPlace", at = @At("RETURN"), cancellable = true)
    private void spacers$entitiesOnShip(BlockPlaceContext context, BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) return;
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Vec3 centre = Vec3.atCenterOf(pos);
        for (Ship ship : Shipyard.ships(level)) {
            if (!ship.yardBox().inflate(1).contains(centre)) continue;
            if (!Shipyard.inReach(ship, pos)) { // the ship cannot grow there
                cir.setReturnValue(false);
                return;
            }
            VoxelShape shape = state.getCollisionShape(level, pos, CollisionContext.placementContext(context.getPlayer()));
            if (shape.isEmpty()) return;
            shape = shape.move(pos);
            for (Entity e : level.getEntities((Entity) null, AABB.ofSize(ship.toWorld(ship.pose(), centre), 6, 6, 6))) {
                if (e.isRemoved() || !e.blocksBuilding) continue;
                AABB box = e.getBoundingBox();
                AABB yard = AABB.ofSize(ship.toYard(ship.pose(), box.getCenter()), box.getXsize(), box.getYsize(), box.getZsize());
                if (Shapes.joinIsNotEmpty(shape, Shapes.create(yard), BooleanOp.AND)) {
                    cir.setReturnValue(false);
                    return;
                }
            }
            return;
        }
    }
}
