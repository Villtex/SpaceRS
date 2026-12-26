package de.spacers.world;

import de.spacers.Content;
import de.spacers.mob.SeaGod;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * The speaker in the lowest sphere of the station in Neptune's drift ice (docs/planeten/neptun-bauwerke.md): plays into the sea what they recorded there. After a
 * while something answers, out of the hall of the god of the sea: from then on he wakes for whoever comes there ({@link SeaGod}).
 */
public class SeaSpeakerBlock extends HorizontalDirectionalBlock implements EntityBlock {
    /** FE for playing it, ticks until the answer. */
    static final int PLAY = 2_000, ANSWER = 160;

    public SeaSpeakerBlock(Properties p) {
        super(p);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
        b.add(FACING);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new StationMachineBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (!(world instanceof ServerLevel level) || !(level.getBlockEntity(pos) instanceof StationMachineBlockEntity be)) return InteractionResult.SUCCESS;
        if (level.getBlockTicks().hasScheduledTick(pos, this)) return InteractionResult.SUCCESS; // it is still playing
        if (!be.use(PLAY)) {
            player.sendOverlayMessage(Component.translatable("block.spacers.sea_speaker.dead", be.stored(), PLAY));
            return InteractionResult.SUCCESS;
        }
        level.playSound(null, pos, Content.SEA_BREATH_SOUND.get(), SoundSource.BLOCKS, 6, 1);
        player.sendOverlayMessage(Component.translatable("block.spacers.sea_speaker.playing"));
        level.scheduleTick(pos, this, ANSWER);
        return InteractionResult.SUCCESS;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        level.blockEntityChanged(pos); // else a chunk saved while the tape ran keeps this tick, and he answers again after every restart
        Vec3 to = SeaGod.call(level, pos);
        level.playSound(null, BlockPos.containing(Vec3.atCenterOf(pos).add(to.normalize().scale(40))), Content.SEA_BREATH_SOUND.get(), SoundSource.HOSTILE, 10, 0.6f);
        for (Player p : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(30)))
            p.sendOverlayMessage(Component.translatable("block.spacers.sea_speaker.answer", (int) to.length(), Component.translatable("direction.spacers." + SonarBlock.octant(to.x, to.z))));
    }
}
