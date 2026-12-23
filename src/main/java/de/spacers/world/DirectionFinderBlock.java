package de.spacers.world;

import java.util.Optional;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;

import de.spacers.SpaceRS;

/**
 * Direction finder in the radio room of Ganymede's listening post (docs/planeten/ganymed-station.md): with power it lights the station; a click
 * picks one of the expedition's posts, a compass put on it from then on points there on that post's moon, like one set to a lodestone.
 */
public class DirectionFinderBlock extends StationConsoleBlock {
    /** The expedition's posts, all in fixed places. */
    enum Post implements StringRepresentable {
        CALLISTO(CallistoBase.BASE_CHUNK_X * 16 + 8, CallistoBase.BASE_CHUNK_Z * 16 + 8), EUROPA(EuropaTerrain.STATION_X, EuropaTerrain.STATION_Z),
        IO(IoTerrain.WARD_X, IoTerrain.WARD_Z), GANYMEDE(GanymedeTerrain.POST_X, GanymedeTerrain.POST_Z);

        final String moon = name().toLowerCase(java.util.Locale.ROOT);
        final int x, z;

        Post(int x, int z) {
            this.x = x;
            this.z = z;
        }

        @Override
        public String getSerializedName() {
            return this.moon;
        }

        GlobalPos at() {
            return GlobalPos.of(ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, this.moon)), new BlockPos(this.x, 64, this.z));
        }

        Component title() {
            return Component.translatable("block.spacers.direction_finder." + this.moon);
        }
    }

    static final EnumProperty<Post> POST = EnumProperty.create("post", Post.class);
    /** FE to set a compass. */
    static final int TUNE = 1_000;

    public DirectionFinderBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(POST, Post.CALLISTO));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        super.createBlockStateDefinition(b);
        b.add(POST);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be) {
            if (be.stored() < LIGHTS) return dead(player, be);
            Post next = state.cycle(POST).getValue(POST);
            level.setBlock(pos, state.setValue(POST, next), Block.UPDATE_ALL);
            level.playSound(null, pos, SoundEvents.COPPER_BULB_TURN_ON, SoundSource.BLOCKS, 1, 1.4f);
            player.sendOverlayMessage(Component.translatable("block.spacers.direction_finder.post", next.title(), be.stored(), StationMachineBlockEntity.CAPACITY));
        }
        return InteractionResult.SUCCESS;
    }

    private static InteractionResult dead(Player player, StationMachineBlockEntity be) {
        player.sendOverlayMessage(Component.translatable("block.spacers.station_console.dead", be.stored(), StationMachineBlockEntity.CAPACITY));
        return InteractionResult.SUCCESS;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Items.COMPASS)) return super.useItemOn(stack, state, level, pos, player, hand, hit);
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be) {
            if (!be.use(TUNE)) return dead(player, be);
            Post post = state.getValue(POST);
            ItemStack set = tune(stack.copyWithCount(1), post);
            stack.consume(1, player);
            player.getInventory().placeItemBackInInventory(set, Prediction.SERVER_ONLY);
            level.playSound(null, pos, SoundEvents.LODESTONE_COMPASS_LOCK, SoundSource.BLOCKS, 1, 1);
            player.sendOverlayMessage(Component.translatable("block.spacers.direction_finder.set", post.title(), post.x, post.z));
        }
        return InteractionResult.SUCCESS;
    }

    /** The compass, set to {@code post}: no lodestone stands there, so it must not look for one. */
    static ItemStack tune(ItemStack compass, Post post) {
        compass.set(DataComponents.LODESTONE_TRACKER, new LodestoneTracker(Optional.of(post.at()), false));
        compass.set(DataComponents.CUSTOM_NAME, Component.translatable("block.spacers.direction_finder.compass", post.title()).withStyle(s -> s.withItalic(false).withColor(ChatFormatting.AQUA)));
        return compass;
    }
}
