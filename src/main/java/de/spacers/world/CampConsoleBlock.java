package de.spacers.world;

import org.jspecify.annotations.Nullable;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.mob.Crew;
import de.spacers.platform.Stores;
import de.spacers.ship.CampShip;
import de.spacers.ship.FusionReactorBlock;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Console of the winter camp on Triton (docs/planeten/triton-winterlager.md, Teil 13zz14). Gas through the wheel ({@link GeyserWheelBlock}) gives it power: once is enough for light and
 * air for good, a minute of a geyser for one of the six chambers ({@link CryoChamberBlock}). It also keeps the six there ({@link Crew}), fills ships on the pad, and once all are awake
 * lets them get their ship out of the ice ({@link CampShip}). Knows the camp by its plan ({@link WinterCampLayout}).
 */
public class CampConsoleBlock extends StationConsoleBlock {
    /** FE a second out of the wheel; what it takes to wake one of them: a geyser of one's own blows for a minute ({@link Triton#JET_TIME}). */
    static final int GAIN = 200, WAKE = 10_000;
    /** Of {@code stage}: bit by bit who is awake; the wheel has turned once. */
    static final int ALL = 63, RUNS = 64;
    /** The six are looked after while somebody is this near, blocks. */
    private static final double NEAR = 96;

    public CampConsoleBlock(Properties p) {
        super(p);
    }

    /** The camp's anchor, from its console. */
    static BlockPos camp(BlockPos console) {
        return console.offset(-WinterCampLayout.CONSOLE_X, -WinterCampLayout.FEET, -WinterCampLayout.CONSOLE_Z);
    }

    private static @Nullable StationMachineBlockEntity console(ServerLevel level, BlockPos camp) {
        return level.getBlockEntity(camp.offset(WinterCampLayout.CONSOLE_X, WinterCampLayout.FEET, WinterCampLayout.CONSOLE_Z)) instanceof StationMachineBlockEntity be ? be : null;
    }

    @Override
    void feed(ServerLevel level, BlockPos pos, BlockState state, StationMachineBlockEntity be) {
        BlockPos camp = camp(pos), wheel = camp.offset(WinterCampLayout.WHEEL_X, WinterCampLayout.WHEEL_Y, WinterCampLayout.WHEEL_Z);
        BlockState w = level.getBlockState(wheel);
        if (w.is(Content.GEYSER_WHEEL.get())) {
            boolean blows = Triton.flow(level, wheel.getX() + 0.5, wheel.getY() + 0.5, wheel.getZ() + 0.5) != null;
            if (blows != w.getValue(BlockStateProperties.LIT)) level.setBlock(wheel, w.setValue(BlockStateProperties.LIT, blows), Block.UPDATE_ALL);
            if (blows) {
                be.stage |= RUNS;
                be.energy.set(Math.min(StationMachineBlockEntity.CAPACITY, be.stored() + GAIN));
            }
        }
        if ((be.stage & RUNS) != 0) be.energy.set(Math.min(StationMachineBlockEntity.CAPACITY, be.stored() + LIGHTS)); // light and air no longer cost it anything
        if (!level.getPlayers(p -> p.blockPosition().closerThan(camp, NEAR)).isEmpty()) crew(level, camp, be);
        if (level.isLoaded(camp.offset(WinterCampLayout.PIT_X, 0, WinterCampLayout.PIT_Z))) CampShip.look(level, camp, (be.stage & ALL) == ALL);
    }

    @Override
    void work(ServerLevel level, BlockPos pos, StationMachineBlockEntity be, long second) {
        BlockPos camp = camp(pos);
        for (int[] g : WinterCampLayout.AIR) {
            BlockPos air = camp.offset(g[0], WinterCampLayout.FLOOR, g[1]);
            if (level.isLoaded(air)) Stores.get().insertEnergy(level, air, null, 500);
        }
        FusionReactorBlock.refuel(level, camp.offset(WinterCampLayout.PAD_X, 0, WinterCampLayout.PAD_Z), WinterCampLayout.PAD + 4);
    }

    /** Whoever of the six is missing is there again: asleep in the chamber, or where they live. */
    private static void crew(ServerLevel level, BlockPos camp, StationMachineBlockEntity be) {
        if (!level.isPositionEntityTicking(camp) || !level.areEntitiesLoaded(net.minecraft.world.level.ChunkPos.containing(camp).pack())) return;
        boolean[] there = new boolean[6];
        for (Crew c : level.getEntitiesOfClass(Crew.class, new AABB(camp).inflate(64))) {
            if (there[c.who]) c.discard();
            there[c.who] = true;
        }
        for (int i = 0; i < 6; i++) if (!there[i]) Crew.place(level, camp, i, (be.stage >> i & 1) != 0);
    }

    /** Somebody wants to wake who sleeps in the chamber at {@code pos}. */
    static void wake(ServerLevel level, BlockPos pos, Player player) {
        for (int i = 0; i < 6; i++) {
            BlockPos camp = pos.offset(-WinterCampLayout.CHAMBERS[i][0], -WinterCampLayout.FEET, -WinterCampLayout.CHAMBERS[i][1]);
            StationMachineBlockEntity be = console(level, camp);
            if (be == null || !(be.getBlockState().getBlock() instanceof CampConsoleBlock)) continue;
            Component name = Component.translatable("entity.spacers.crew_" + Crew.NAMES[i]);
            if (!be.use(WAKE)) {
                player.sendOverlayMessage(Component.translatable("block.spacers.cryo_chamber.cold", name, be.stored(), WAKE));
                return;
            }
            be.stage |= 1 << i;
            be.setChanged();
            CryoChamberBlock.set(level, pos, 1);
            level.playSound(null, pos, SoundEvents.BEACON_POWER_SELECT, SoundSource.BLOCKS, 1, 0.7f);
            player.sendOverlayMessage(Component.translatable("block.spacers.cryo_chamber.wakes", name));
            crew(level, camp, be);
            for (Crew c : level.getEntitiesOfClass(Crew.class, new AABB(camp).inflate(64))) if (c.who == i) c.wake(level.getGameTime() + CryoChamberBlock.THAWS + 5, (be.stage & ALL) == ALL);
            return;
        }
    }

    /** All six are awake: nobody here was too late. */
    public static void notTooLate(ServerLevel level, Vec3 at) {
        AdvancementHolder done = level.getServer().getAdvancements().get(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "main/not_too_late"));
        for (ServerPlayer p : level.getPlayers(p -> p.position().closerThan(at, 48))) if (done != null) p.getAdvancements().award(done, "awake");
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (world instanceof ServerLevel level && level.getBlockEntity(pos) instanceof StationMachineBlockEntity be) {
            int awake = Integer.bitCount(be.stage & ALL);
            player.sendOverlayMessage(awake == 6 ? CampShip.report(level) : Component.translatable("block.spacers.camp_console." + ((be.stage & RUNS) == 0 ? "dead" : "waits"), be.stored(), WAKE, 6 - awake));
        }
        return InteractionResult.SUCCESS;
    }
}
