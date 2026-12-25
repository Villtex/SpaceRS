package de.spacers.world;

import de.spacers.Content;
import de.spacers.mob.Organist;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * The mouth of a pipe of the wind organ in the skeleton on Saturn (docs/planeten/saturn-sechseck.md, Teil 13zv): a hollow bone with one to six
 * notches, the more the longer and deeper. The wind plays on them now and then; blown in the order of the log ({@link SkeletonLayout#SONG}) they are answered.
 */
public final class OrganPipeBlock extends HorizontalDirectionalBlock {
    public static final IntegerProperty NOTCHES = IntegerProperty.create("notches", 1, 6);
    /** Semitones over the longest pipe, by notches. */
    private static final int[] PITCH = {12, 10, 6, 5, 3, 0};
    /** A pause longer than this, ticks, and one has to begin again. */
    private static final int PAUSE = 200;
    // shortcut: one song for the whole server, there is only one organ in a world
    private static int played;
    private static long last;

    public OrganPipeBlock(Properties props) {
        super(props);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(NOTCHES, 1));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, NOTCHES);
    }

    /** Pitch of the {@code n}th note of the song, over and over (mob/Organist). */
    public static float sung(int n) {
        return pitch(SkeletonLayout.SONG[n % SkeletonLayout.SONG.length]);
    }

    private static float pitch(int notches) {
        return (float) (0.5 * Math.pow(2, PITCH[notches - 1] / 12.0));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!(level instanceof ServerLevel server)) return InteractionResult.SUCCESS;
        int notches = state.getValue(NOTCHES), before = level.getGameTime() - last > PAUSE ? 0 : played;
        level.playSound(null, pos, Content.ORGAN_PIPE_SOUND.get(), SoundSource.BLOCKS, 3, pitch(notches));
        Vec3 mouth = Vec3.atCenterOf(pos).relative(state.getValue(FACING), 0.6);
        server.sendParticles(ParticleTypes.SCULK_SOUL, mouth.x, mouth.y, mouth.z, 2, 0.1, 0.1, 0.1, 0.02);
        player.sendOverlayMessage(Component.translatable("block.spacers.organ_pipe.notches", notches));
        last = level.getGameTime();
        played = SkeletonLayout.follow(before, notches);
        if (played == SkeletonLayout.SONG.length) {
            played = 0;
            answer(server, pos, state.getValue(FACING));
        } else if (before > 1 && played < 2) { // it was listening
            level.playSound(null, pos, SoundEvents.WARDEN_AGITATED, SoundSource.HOSTILE, 2, 0.5f);
            for (Player p : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(40))) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0, false, false));
        }
        return InteractionResult.SUCCESS_SERVER;
    }

    /** The {@link Organist} comes to the middle of the skin; to an organ elsewhere, before its pipes. */
    private static void answer(ServerLevel level, BlockPos pos, Direction facing) {
        BlockPos middle = BlockPos.containing(SaturnAir.HEX_X, SkeletonLayout.LEVEL, SaturnAir.HEX_Z);
        if (!Organist.call(level, level.dimension() == Saturn.DIMENSION && pos.closerThan(middle, 40) ? middle : pos.below().relative(facing, 18))) { // on peaceful, or it is there already
            level.playSound(null, pos, SoundEvents.WARDEN_LISTENING, SoundSource.HOSTILE, 3, 0.5f);
            return;
        }
        level.playSound(null, pos, SoundEvents.WARDEN_EMERGE, SoundSource.HOSTILE, 5, 0.5f);
        for (Player p : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(60))) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, false, false));
    }

    /** The wind plays by itself. */
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(24) == 0) level.playLocalSound(pos, Content.ORGAN_PIPE_SOUND.get(), SoundSource.AMBIENT, 1.2f, pitch(state.getValue(NOTCHES)) * (0.98f + 0.04f * random.nextFloat()), false);
    }
}
