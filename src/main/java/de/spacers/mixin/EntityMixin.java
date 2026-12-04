package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Entities collide with ship blocks: after the world collision, the entity's box (same size, it turns with the ship)
 * and its movement are turned into each nearby ship's shipyard, vanilla {@code collide} runs there once more (steps,
 * slabs, landing work as on the ground) and the result is turned back.
 */
@Mixin(Entity.class)
abstract class EntityMixin {
    @Unique
    private boolean spacers$inShipyard;

    @Shadow
    private Vec3 collide(Vec3 movement) {
        throw new AssertionError();
    }

    @Inject(method = "collide", at = @At("RETURN"), cancellable = true)
    private void spacers$collideWithShips(Vec3 movement, CallbackInfoReturnable<Vec3> cir) {
        Entity self = (Entity) (Object) this;
        // shortcut: the server does not check players against ship blocks (its ship pose is ahead of the client's, so
        // the check would rubber-band players at walls); upgrade with ship-relative positions in the move packets.
        if (spacers$inShipyard || self instanceof ServerPlayer) return;
        Vec3 move = cir.getReturnValue();
        AABB box = self.getBoundingBox();
        Vec3 centre = box.getCenter();
        for (Ship ship : Shipyard.ships(self.level())) {
            Vec3 yardCentre = ship.toYard(ship.pose(), centre);
            AABB yardBox = AABB.ofSize(yardCentre, box.getXsize(), box.getYsize(), box.getZsize());
            float yaw = (float) Math.toRadians(ship.pose().yaw());
            Vec3 yardMove = move.yRot(yaw); // same turn as Pose.toLocal
            AABB reach = yardBox.expandTowards(yardMove).expandTowards(0, self.maxUpStep(), 0);
            if (!ship.yardBox().inflate(1).intersects(reach)) continue;
            // Ship blocks not here yet (client right after joining): wait like vanilla does in unloaded chunks. Only the
            // ship's own chunks count, the ones next to it are neither loaded nor sent.
            if (!spacers$loaded(self.level(), reach.intersect(ship.yardBox()))) {
                cir.setReturnValue(Vec3.ZERO);
                return;
            }
            Vec3 result;
            spacers$inShipyard = true;
            self.setBoundingBox(yardBox);
            try {
                result = collide(yardMove);
            } finally {
                self.setBoundingBox(box);
                spacers$inShipyard = false;
            }
            if (result.equals(yardMove)) continue;
            // Keep untouched parts exact (vanilla compares them with != for landing); yaw only, so heights stay.
            Vec3 turned = result.x == yardMove.x && result.z == yardMove.z ? move : result.yRot(-yaw);
            move = new Vec3(turned.x, result.y, turned.z);
        }
        cir.setReturnValue(move);
    }

    /** {@code Level.hasChunksAt} is always true on the client: ask the chunk source. */
    @Unique
    private static boolean spacers$loaded(Level level, AABB box) {
        for (int cx = Mth.floor(box.minX) >> 4; cx <= Mth.floor(box.maxX) >> 4; cx++)
            for (int cz = Mth.floor(box.minZ) >> 4; cz <= Mth.floor(box.maxZ) >> 4; cz++)
                if (!level.getChunkSource().hasChunk(cx, cz)) return false;
        return true;
    }
}
