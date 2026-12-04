package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.AABB;

/**
 * A player standing on a ship is not floating: without this the server kicks them for flying after four seconds. Players
 * by a moving ship skip the "moved too quickly" check: their client moves them with the ship, and a client that sends
 * a few ticks at once moves more than vanilla's 10 blocks per packet once a ship flies fast (docs/ENTWURF.md 6.5).
 */
@Mixin(ServerGamePacketListenerImpl.class)
abstract class ServerGamePacketListenerImplMixin {
    @Shadow public ServerPlayer player;

    @Inject(method = "shouldCheckPlayerMovement", at = @At("HEAD"), cancellable = true)
    private void spacers$riding(boolean fallFlying, CallbackInfoReturnable<Boolean> cir) {
        for (Ship ship : Shipyard.ships(player.level())) {
            double speed = ship.drift().length();
            // the client's position lags the ship by a few ticks
            if (speed > 1 && ship.rideArea(ship.pose()).inflate(speed * 5).contains(player.position())) {
                cir.setReturnValue(false);
                return;
            }
        }
    }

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
