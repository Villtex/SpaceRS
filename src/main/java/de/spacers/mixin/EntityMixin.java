package de.spacers.mixin;

import org.joml.Quaterniondc;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.life.Weightless;
import de.spacers.ship.Ship;
import de.spacers.ship.Shipyard;
import de.spacers.world.Triton;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * Entities collide with ship blocks: after the world collision, the entity's box (same size, it turns with the ship)
 * and its movement (world gravity included, so a steep deck is slid down) are turned into each nearby ship's shipyard, vanilla {@code collide} runs there once more (steps,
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

    /** In system space (and Saturn's rings) things fall out of the world only below this y, not just under the build height. */
    @Unique
    private static final double SPACE_BOTTOM = -10_000;

    @Shadow
    protected abstract void onBelowWorld();

    /** Nothing falls in Saturn's rings, in system space outside the ships and in the gas of a geyser: living beings, items, arrows and falling blocks all ask this. */
    @Inject(method = "getGravity", at = @At("HEAD"), cancellable = true)
    private void spacers$weightless(CallbackInfoReturnable<Double> cir) {
        if (Weightless.is((Entity) (Object) this) || Triton.flow((Entity) (Object) this) != null) cir.setReturnValue(0.0);
    }

    /** System space reaches far below the orbits, and ships leave Saturn's rings downwards: vanilla's check (minimum y − 64) is replaced by {@link #SPACE_BOTTOM}. */
    @Inject(method = "checkBelowWorld", at = @At("HEAD"), cancellable = true)
    private void spacers$deepSpaceBottom(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (!Weightless.in(self)) return;
        ci.cancel();
        if (self.getY() < SPACE_BOTTOM) onBelowWorld();
    }

    @Inject(method = "collide", at = @At("RETURN"), cancellable = true)
    private void spacers$collideWithShips(Vec3 movement, CallbackInfoReturnable<Vec3> cir) {
        Entity self = (Entity) (Object) this;
        if (spacers$inShipyard) return;
        Vec3 move = cir.getReturnValue();
        AABB box = self.getBoundingBox();
        Vec3 centre = box.getCenter();
        for (Ship ship : Shipyard.ships(self.level())) {
            Quaterniondc rot = ship.pose().rot();
            // the box stands on the entity's feet in the yard (the point riding keeps): built around its centre, a tilted
            // deck would hold the bottom a hair inside the deck, and vanilla ignores blocks a box already overlaps
            Vec3 feet = ship.toYard(ship.pose(), new Vec3(centre.x, box.minY, centre.z));
            AABB yardBox = new AABB(feet.x - box.getXsize() / 2, feet.y, feet.z - box.getZsize() / 2,
                    feet.x + box.getXsize() / 2, feet.y + box.getYsize(), feet.z + box.getZsize() / 2);
            Vec3 yardMove = spacers$turn(rot, move, true);
            AABB reach = yardBox.expandTowards(yardMove).expandTowards(0, self.maxUpStep(), 0);
            if (!ship.yardBox().inflate(1).intersects(reach)) continue;
            // Ship blocks not here yet (client right after joining): wait like vanilla does in unloaded chunks. Only the
            // ship's own chunks count, the ones next to it are neither loaded nor sent.
            if (!spacers$loaded(self.level(), reach.intersect(ship.yardBox()))) {
                cir.setReturnValue(Vec3.ZERO);
                return;
            }
            spacers$inShipyard = true;
            self.setBoundingBox(yardBox);
            try {
                Vec3 result = collide(yardMove);
                if (result.distanceToSqr(yardMove) < 1e-14) continue; // untouched (up to vanilla dropping crumbs under 1e-7)
                Vec3 world = spacers$turn(rot, result, false);
                // vanilla drops moves under 1e-7 (a turned move has such crumbs): those count as untouched
                boolean onlyY = Math.abs(result.x - yardMove.x) < 1e-7 && Math.abs(result.z - yardMove.z) < 1e-7;
                Vector3d up = rot.transform(new Vector3d(0, 1, 0));
                if (1 - up.y < 1e-9) {
                    // yaw only: heights are the yard's; untouched parts stay exact (vanilla compares them with !=)
                    world = onlyY ? new Vec3(move.x, result.y, move.z) : new Vec3(world.x, result.y, world.z);
                } else if (onlyY && up.y > 0.5) {
                    // Only the deck (or a ceiling) stopped it: keep the world x/z exactly and let the height follow the
                    // deck, so vanilla sees a plain landing (no wall hit, no sliding down a tilted deck). Steeper decks
                    // are slid down.
                    Vec3 level = new Vec3(move.x, (result.y - up.x * move.x - up.z * move.z) / up.y, move.z);
                    Vec3 yardLevel = spacers$turn(rot, level, true);
                    // that slides a little along the deck, which may run into a wall: then the plain result
                    if (collide(yardLevel).distanceToSqr(yardLevel) < 1e-14) world = level;
                }
                move = world;
            } finally {
                self.setBoundingBox(box);
                spacers$inShipyard = false;
            }
        }
        cir.setReturnValue(move);
    }

    /**
     * The block under the feet comes from the ship when the world has none there: ice, soul sand, slime, hay bales,
     * magma and step sounds work on deck (friction, speed, bounce, fall damage, sounds all ask this).
     */
    @Inject(method = "getOnPos(F)Lnet/minecraft/core/BlockPos;", at = @At("RETURN"), cancellable = true)
    private void spacers$onShipBlock(float offset, CallbackInfoReturnable<BlockPos> cir) {
        Entity self = (Entity) (Object) this;
        // the world's own block there may be grass or water the deck stands in: only one with collision wins
        if (!self.level().getBlockState(cir.getReturnValue()).getCollisionShape(self.level(), cir.getReturnValue()).isEmpty()) return;
        BlockPos ship = Shipyard.below(self.level(), self.position(), Math.max(offset, 1e-5));
        if (ship != null) cir.setReturnValue(ship);
    }

    /** A world movement into the yard of a ship turned by {@code rot}, or back. */
    @Unique
    private static Vec3 spacers$turn(Quaterniondc rot, Vec3 v, boolean toYard) {
        Vector3d d = new Vector3d(v.x, v.y, v.z);
        if (toYard) rot.transformInverse(d);
        else rot.transform(d);
        return new Vec3(d.x, d.y, d.z);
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
