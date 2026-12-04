package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.AABB;

/** A player standing on a ship is not floating: without this the server kicks them for flying after four seconds. */
@Mixin(ServerGamePacketListenerImpl.class)
abstract class ServerGamePacketListenerImplMixin {
    @Inject(method = "noBlocksAround", at = @At("RETURN"), cancellable = true)
    private void spacers$shipBlocks(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) return;
        AABB box = entity.getBoundingBox();
        for (Ship ship : Shipyard.ships(entity.level())) {
            // same area as vanilla, turned into the shipyard (inflated a little more, the box turns with the ship)
            AABB yard = AABB.ofSize(ship.toYard(ship.pose(), box.getCenter()), box.getXsize(), box.getYsize(), box.getZsize())
                    .inflate(0.0625).expandTowards(0, -0.55, 0);
            if (!ship.yardBox().intersects(yard)) continue;
            if (!entity.level().findBlocksIn(yard).filterState(BlockBehaviour.BlockStateBase::isAir).allMatched()) {
                cir.setReturnValue(false);
                return;
            }
        }
    }
}
