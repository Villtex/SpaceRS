package de.spacers.mixin;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import de.spacers.ship.Shipyard;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;

/** Shipyard chunks generate empty: no terrain may lie in a ship's box or catch clicks next to it (noise and flat worlds). */
@Mixin({NoiseBasedChunkGenerator.class, FlatLevelSource.class})
abstract class NoiseBasedChunkGeneratorMixin {
    @Inject(method = "buildTerrain", at = @At("HEAD"), cancellable = true)
    private void spacers$emptyYard(ChunkAccess chunk, Blender blender, RandomState random, StructureManager structures, BiomeManager biomes,
            WorldGenRegion region, Set<Holder<Biome>> biomeSet, CallbackInfoReturnable<CompletableFuture<ChunkAccess>> cir) {
        if (Shipyard.isYardChunk(chunk.getPos().x(), chunk.getPos().z())) cir.setReturnValue(CompletableFuture.completedFuture(chunk));
    }
}
