package de.spacers;

import java.util.Map;
import java.util.function.Consumer;

import de.spacers.mob.MercuryMob;
import de.spacers.mob.VenusMob;
import de.spacers.power.BatteryBlock;
import de.spacers.power.ElectrolyzerBlock;
import de.spacers.power.ElectrolyzerBlockEntity;
import de.spacers.power.Multiblock;
import de.spacers.life.OxygenGeneratorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.common.util.FakePlayerFactory;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/** GameTests of machines, sealed rooms and mobs that had only been checked by hand (Teil 17d). */
public final class ServerTests {
    private static final DeferredRegister<Consumer<GameTestHelper>> FUNCTIONS = DeferredRegister.create(Registries.TEST_FUNCTION, SpaceRS.MODID);
    /** Name → test; padding keeps machines built beyond the (empty) template apart from the next test. */
    private static final Map<String, Test> TESTS = Map.of(
            "electrolyzer_facings", new Test(ServerTests::electrolyzer, 200, 40),
            "oxygen_glass_box", new Test(ServerTests::glassBox, 100, 8),
            "graphite_eater_anger", new Test(h -> eaterAnger(h, Content.GRAPHITE_EATER.get(), Content.GRAPHITE_ORE.get()), 20, 8),
            "frost_eater_anger", new Test(h -> eaterAnger(h, Content.FROST_EATER.get(), Content.METAL_FROST.get()), 20, 8),
            "slinger_with_lava", new Test(ServerTests::slinger, 20, 4));

    private record Test(Consumer<GameTestHelper> fn, int ticks, int padding) {}

    private ServerTests() {}

    static void register(IEventBus modBus) {
        TESTS.forEach((name, t) -> FUNCTIONS.register(name, () -> t.fn()));
        FUNCTIONS.register(modBus);
        modBus.addListener((RegisterGameTestsEvent e) -> {
            var env = e.registerEnvironment(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "server"), new TestEnvironmentDefinition.AllOf());
            TESTS.forEach((name, t) -> e.registerTest(Identifier.fromNamespaceAndPath(SpaceRS.MODID, name), new FunctionGameTestInstance(
                    ResourceKey.create(Registries.TEST_FUNCTION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, name)),
                    new TestData<>(env, Level.OVERWORLD, Identifier.withDefaultNamespace("empty"), t.ticks(), 1, true, Rotation.NONE,
                            false, 1, 1, true, t.padding()))));
        });
    }

    /**
     * One electrolyzer per facing, each fed by a battery through two cables into its energy port: all four form, take
     * water through the water port and give hydrogen at the fuel port.
     */
    private static void electrolyzer(GameTestHelper helper) {
        var level = helper.getLevel();
        Direction[] facings = {Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST};
        BlockPos[] controllers = new BlockPos[4];
        for (int i = 0; i < 4; i++) {
            Direction f = facings[i];
            // 2 × 2 close to the test: block entities beyond the test's chunks do not tick
            BlockPos pos = helper.absolutePos(new BlockPos(4 + 10 * (i % 2), 1, 4 + 10 * (i / 2)));
            controllers[i] = pos;
            var shape = ElectrolyzerBlockEntity.SHAPE;
            for (int y = 0; y < 3; y++) for (int z = 0; z < 3; z++) for (int x = 0; x < 3; x++) {
                char c = shape.layout()[y][z].charAt(x);
                Block b = shape.blocks().apply(c);
                if (b != null && c != '@') level.setBlockAndUpdate(Multiblock.cell(pos, f, x, y, z), b.defaultBlockState());
            }
            level.setBlockAndUpdate(pos, Content.ELECTROLYZER.get().defaultBlockState().setValue(ElectrolyzerBlock.FACING, f));
            // left of the energy port: two cables, then a battery whose front faces them
            level.setBlockAndUpdate(Multiblock.cell(pos, f, -1, 0, 0), Content.CABLE.get().defaultBlockState());
            level.setBlockAndUpdate(Multiblock.cell(pos, f, -2, 0, 0), Content.CABLE.get().defaultBlockState());
            level.setBlockAndUpdate(Multiblock.cell(pos, f, -3, 0, 0), Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, f.getCounterClockWise()));
        }
        // the structure is checked once a second; formed, the ports hand out the machine
        helper.startSequence()
                .thenWaitUntil(() -> {
                    for (int i = 0; i < 4; i++) helper.assertTrue(level.getBlockState(controllers[i]).getValue(ElectrolyzerBlock.FORMED),
                            "formed facing " + facings[i] + ", missing " + ElectrolyzerBlockEntity.SHAPE.missing(level, controllers[i], facings[i]));
                })
                .thenExecute(() -> {
                    for (int i = 0; i < 4; i++) {
                        Direction f = facings[i];
                        var battery = level.getCapability(Capabilities.Energy.BLOCK, Multiblock.cell(controllers[i], f, -3, 0, 0), Direction.UP);
                        var water = level.getCapability(Capabilities.Fluid.BLOCK, Multiblock.cell(controllers[i], f, 1, 2, 1), null);
                        helper.assertTrue(battery != null && water != null, "battery and water port facing " + f);
                        try (var tx = Transaction.openRoot()) {
                            for (int k = 0; k < 50; k++) battery.insert(200, tx);
                            helper.assertTrue(water.insert(FluidResource.of(Fluids.WATER), 1000, tx) == 1000, "water in facing " + f);
                            tx.commit();
                        }
                    }
                })
                .thenWaitUntil(() -> {
                    for (int i = 0; i < 4; i++) {
                        var fuel = level.getCapability(Capabilities.Fluid.BLOCK, Multiblock.cell(controllers[i], facings[i], 2, 0, 0), null);
                        helper.assertTrue(fuel != null && fuel.getAmountAsLong(0) >= 20, "hydrogen facing " + facings[i]);
                    }
                })
                .thenSucceed();
    }

    /** A glass box (outer corner {@code lo}, size 5) around a powered oxygen generator; returns the generator's position. */
    private static BlockPos glassBox(net.minecraft.server.level.ServerLevel level, BlockPos lo) {
        BlockPos hi = lo.offset(4, 4, 4), gen = lo.offset(2, 1, 2);
        for (BlockPos p : BlockPos.betweenClosed(lo, hi)) {
            boolean shell = p.getX() == lo.getX() || p.getX() == hi.getX() || p.getY() == lo.getY() || p.getY() == hi.getY()
                    || p.getZ() == lo.getZ() || p.getZ() == hi.getZ();
            level.setBlockAndUpdate(p, shell ? Blocks.GLASS.defaultBlockState() : Blocks.AIR.defaultBlockState());
        }
        level.setBlockAndUpdate(gen, Content.OXYGEN_GENERATOR.get().defaultBlockState());
        var energy = level.getCapability(Capabilities.Energy.BLOCK, gen, null);
        if (energy == null) throw new IllegalStateException("generator takes no power");
        try (var tx = Transaction.openRoot()) {
            for (int k = 0; k < 10; k++) energy.insert(200, tx);
            tx.commit();
        }
        return gen;
    }

    /** An oxygen generator with power in a glass box is sealed; one pane less and it leaks. */
    private static void glassBox(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos lo = helper.absolutePos(new BlockPos(1, 1, 1)), gen = glassBox(level, lo), pane = lo.offset(2, 4, 2);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(level.getBlockState(gen).getValue(OxygenGeneratorBlock.SEALED), "sealed"))
                .thenExecute(() -> level.setBlockAndUpdate(pane, Blocks.AIR.defaultBlockState()))
                .thenWaitUntil(() -> helper.assertTrue(!level.getBlockState(gen).getValue(OxygenGeneratorBlock.SEALED), "leaks without the pane"))
                .thenSucceed();
    }

    /** A survival player mining an eater's ore makes the eater nearby go for them. */
    private static void eaterAnger(GameTestHelper helper, net.minecraft.world.entity.EntityType<? extends MercuryMob.Eater> type, Block ore) {
        MercuryMob.Eater eater = helper.spawnWithNoFreeWill(type, 5, 1, 1);
        // a fake player: the mock player of GameTests has no channel for our payloads
        ServerPlayer player = FakePlayerFactory.getMinecraft(helper.getLevel());
        player.setGameMode(GameType.SURVIVAL);
        player.setPos(helper.absoluteVec(new net.minecraft.world.phys.Vec3(1.5, 1, 1.5)));
        BlockPos at = helper.absolutePos(new BlockPos(1, 1, 3));
        helper.getLevel().setBlockAndUpdate(at, ore.defaultBlockState());
        helper.assertTrue(player.gameMode.destroyBlock(at), "the player mines the ore");
        helper.assertTrue(eater.getLastHurtByMob() == player, "the eater is angry at the player");
        helper.succeed();
    }

    /** A slinger called by an eruption appears on the lava spill. */
    private static void slinger(GameTestHelper helper) {
        BlockPos at = helper.absolutePos(new BlockPos(2, 1, 2));
        helper.getLevel().setBlockAndUpdate(at, Blocks.LAVA.defaultBlockState());
        VenusMob.Slinger.comeWithLava(helper.getLevel(), at);
        helper.assertTrue(!helper.getLevel().getEntitiesOfClass(VenusMob.Slinger.class, new net.minecraft.world.phys.AABB(at).inflate(2)).isEmpty(),
                "a slinger rides the lava");
        helper.succeed();
    }
}
