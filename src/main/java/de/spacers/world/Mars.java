package de.spacers.world;

import java.util.List;

import de.spacers.SpaceRS;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

/** Rules of the Mars dimension (docs/planeten/mars.md, Teil 13b): dust storms and freezing water. */
public final class Mars {
    public static final ResourceKey<Level> DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "mars"));

    private Mars() {}

    /**
     * How strong the dust storm is here, 0 to 1. The storm is vanilla's rain: 26.3 keeps one weather for the server and
     * every dimension with sky light fades its own rain level from it; the Mars biomes have no precipitation, so no rain shows.
     */
    public static float storm(Level level) {
        return level.dimension() == DIMENSION ? level.getRainLevel(1) : 0;
    }

    /**
     * A water bucket emptied on Mars, Callisto, Ganymede, Io, Titan, Triton, in Saturn's rings or on the surface of Europa leaves ice (cold, but unlike the moon there is air pressure to keep it; on
     * Callisto it is too cold even in vacuum, docs/planeten/kallisto.md). The
     * dimension otherwise lets water evaporate like the moon, so broken or melting ice leaves nothing behind (else
     * broken ice would turn to water and freeze again for ever).
     */
    public static InteractionResult pourWater(Player player, Level level, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!List.of(DIMENSION, CallistoDensity.DIMENSION, JovianDensity.GANYMEDE, Europa.DIMENSION, IoVolcanoes.IO, SaturnRings.DIMENSION, Titan.DIMENSION, Triton.DIMENSION).contains(level.dimension()) || !stack.is(Items.WATER_BUCKET)) return InteractionResult.PASS;
        BlockHitResult hit = Item.getPlayerPOVHitResult(level, player, ClipContext.Fluid.NONE);
        if (hit.getType() != HitResult.Type.BLOCK) return InteractionResult.PASS;
        BlockPos pos = level.getBlockState(hit.getBlockPos()).canBeReplaced() ? hit.getBlockPos() : hit.getBlockPos().relative(hit.getDirection());
        if (!level.getBlockState(pos).canBeReplaced() || !level.mayInteract(player, pos)
                || !player.mayUseItemAt(pos, hit.getDirection(), stack)) return InteractionResult.PASS;
        if (!level.environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES, pos)) return InteractionResult.PASS; // in and under Europa's ice water stays water
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        level.setBlockAndUpdate(pos, Blocks.ICE.defaultBlockState());
        level.playSound(null, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1, 0.8f);
        level.playSound(null, pos, SoundEvents.GLASS_PLACE, SoundSource.BLOCKS, 1, 1.4f);
        player.setItemInHand(hand, BucketItem.getEmptySuccessItem(stack, player));
        return InteractionResult.SUCCESS;
    }
}
