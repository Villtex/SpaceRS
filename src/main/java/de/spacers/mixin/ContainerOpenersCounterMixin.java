package de.spacers.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import de.spacers.ship.Shipyard;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Players using a container on a ship stand near the ship: search them there (else chest lids lose count). */
@Mixin(ContainerOpenersCounter.class)
abstract class ContainerOpenersCounterMixin {
    @ModifyVariable(method = "getEntitiesWithContainerOpen", at = @At("STORE"), ordinal = 0)
    private AABB spacers$atShip(AABB box, Level level, BlockPos pos) {
        if (!(level instanceof ServerLevel server)) return box;
        Vec3 world = Shipyard.toWorld(server, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
        return world == null ? box : box.move(world.subtract(box.getCenter()));
    }
}
