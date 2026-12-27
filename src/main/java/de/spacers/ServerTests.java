package de.spacers;

import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

import de.spacers.mob.EuropaMob;
import de.spacers.mob.GanymedeMob;
import de.spacers.mob.IoMob;
import de.spacers.mob.MercuryMob;
import de.spacers.mob.TitanMob;
import de.spacers.mob.RingMob;
import de.spacers.platform.BodyPart;
import de.spacers.platform.Platform;
import de.spacers.platform.Registrar;
import de.spacers.platform.Stores;
import de.spacers.power.BatteryBlock;
import de.spacers.power.CasingBlock;
import de.spacers.power.ElectrolyzerBlock;
import de.spacers.power.ElectrolyzerBlockEntity;
import de.spacers.power.Multiblock;
import de.spacers.life.OxygenGeneratorBlock;
import de.spacers.world.CallistoDensity;
import de.spacers.world.CallistoTerrain;
import de.spacers.world.EuropaDensity;
import de.spacers.world.EuropaTerrain;
import de.spacers.world.GanymedeTerrain;
import de.spacers.world.IoTerrain;
import de.spacers.world.JovianDensity;
import de.spacers.world.RingDensity;
import de.spacers.world.RingTerrain;
import de.spacers.world.ThroneHallLayout;
import de.spacers.world.TitanDensity;
import de.spacers.world.TitanTerrain;
import de.spacers.world.UranusDensity;
import de.spacers.world.UranusTerrain;
import de.spacers.world.VenusDensity;
import de.spacers.world.VenusTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.Vec3;

/** GameTests of machines, sealed rooms and mobs that had only been checked by hand (Teil 17d, 17e). */
public final class ServerTests {
    private static final Registrar<Consumer<GameTestHelper>> FUNCTIONS = new Registrar<>(Registries.TEST_FUNCTION);
    /** Name → test; padding keeps machines built beyond the (empty) template apart from the next test. */
    private static final Map<String, Test> TESTS = new java.util.HashMap<>(Map.of(
            "electrolyzer_facings", new Test(ServerTests::electrolyzer, 200, 40),
            "oxygen_glass_box", new Test(ServerTests::glassBox, 100, 8),
            "graphite_eater_anger", new Test(h -> eaterAnger(h, Content.GRAPHITE_EATER.get(), Content.GRAPHITE_ORE.get()), 20, 8),
            "frost_eater_anger", new Test(h -> eaterAnger(h, Content.FROST_EATER.get(), Content.METAL_FROST.get()), 20, 8),
            "shared_controllers", new Test(ServerTests::sharedControllers, 100, 8),
            "refinery_hopper", new Test(ServerTests::refineryHopper, 100, 8),
            "seismic_saves", new Test(ServerTests::seismicSaves, 20, 8),
            "casing_heights", new Test(ServerTests::casingHeights, 100, 8),
            "old_cockpit", new Test(ServerTests::oldCockpit, 20, 8),
            "blueprint", new Test(ServerTests::blueprint, 100, 8)));
    static {
        TESTS.put("deuterium", new Test(ServerTests::deuterium, 1_000, 40));
        TESTS.put("phobos_crowd", new Test(ServerTests::phobosCrowd, 20, 8));
        TESTS.put("pressure_door", new Test(ServerTests::pressureDoor, 200, 8));
        TESTS.put("titanium_mass", new Test(ServerTests::titaniumMass, 20, 8));
        TESTS.put("body_look", new Test(ServerTests::bodyLook, 20, 8));
        TESTS.put("europa_senses", new Test(ServerTests::europaSenses, 20, 8));
        TESTS.put("geothermal", new Test(ServerTests::geothermal, 120, 8));
        TESTS.put("terrain_salts", new Test(ServerTests::terrainSalts, 20, 8));
        TESTS.put("nitrogen_ice", new Test(ServerTests::nitrogenIce, 200, 8));
        TESTS.put("own_geyser", new Test(ServerTests::ownGeyser, 300, 24));
        TESTS.put("winter_camp", new Test(ServerTests::winterCamp, 20_000, 40));
        TESTS.put("namazu", new Test(ServerTests::namazu, 3_000, 24));
        TESTS.put("vodyanoy", new Test(ServerTests::vodyanoy, 3_000, 24));
        TESTS.put("ilomba", new Test(ServerTests::ilomba, 3_000, 16));
        TESTS.put("akupara", new Test(ServerTests::akupara, 20_000, 48));
        TESTS.put("camp_ship", new Test(de.spacers.ship.RamTest::campShip, 20_000, 40));
        TESTS.put("oil_sinks", new Test(ServerTests::oilSinks, 1_500, 8));
        TESTS.put("methane_sinks", new Test(ServerTests::methaneSinks, 1_500, 8));
        TESTS.put("needle_walker", new Test(ServerTests::needleWalker, 200, 24));
        TESTS.put("player_saves", new Test(ServerTests::playerSaves, 20, 0));
        TESTS.put("part_lookup", new Test(ServerTests::partLookup, 100, 24));
        TESTS.put("ember_star", new Test(ServerTests::emberStar, 300, 24));
        TESTS.put("cinder_hoop", new Test(ServerTests::cinderHoop, 800, 32));
        TESTS.put("crust_raft", new Test(ServerTests::crustRaft, 400, 24));
        TESTS.put("rift_spanner", new Test(ServerTests::riftSpanner, 300, 24));
        TESTS.put("filing_swarm", new Test(ServerTests::filingSwarm, 700, 24));
        TESTS.put("tipping_slab", new Test(ServerTests::tippingSlab, 300, 24));
        TESTS.put("light_kite", new Test(ServerTests::lightKite, 800, 32));
        TESTS.put("winch", new Test(ServerTests::winch, 300, 16));
        TESTS.put("ship_sleeps", new Test(ServerTests::shipSleeps, 200, 8));
        TESTS.put("jetpack_tank", new Test(ServerTests::jetpackTank, 20, 8));
        TESTS.put("drift_rock", new Test(ServerTests::driftRock, 100, 8));
        TESTS.put("saw_console", new Test(ServerTests::sawConsole, 3_700, 8));
        TESTS.put("shepherd_moon", new Test(ServerTests::shepherdMoon, 1_500, 24));
        TESTS.put("bolas", new Test(ServerTests::bolas, 1_500, 24));
        TESTS.put("spoke_fan", new Test(ServerTests::spokeFan, 1_500, 32));
        TESTS.put("dune_skiff", new Test(ServerTests::duneSkiff, 1_500, 40));
        TESTS.put("samara", new Test(ServerTests::samara, 2_500, 32));
        TESTS.put("magic_island", new Test(ServerTests::magicIsland, 2_500, 32));
        TESTS.put("canyon_piper", new Test(ServerTests::canyonPiper, 1_500, 32));
        TESTS.put("spark_train", new Test(ServerTests::sparkTrain, 2_500, 32));
        TESTS.put("toppler", new Test(ServerTests::toppler, 6_000, 32));
        TESTS.put("sea_god", new Test(ServerTests::seaGod, 6_000, 32));
        TESTS.put("triton_boss", new Test(ServerTests::seaSon, 6_000, 32));
        TESTS.put("organist", new Test(ServerTests::organist, 2_500, 32));
        TESTS.put("hull_hides", new Test(ServerTests::hullHides, 40, 24));
        TESTS.put("helmling", new Test(ServerTests::helmling, 6_000, 24)); // most of it waits for chunks to load
        TESTS.put("ring_ram", new Test(de.spacers.ship.RamTest::run, 20, 8));
        TESTS.put("harbour_console", new Test(ServerTests::harbourConsole, 400, 8));
        TESTS.put("catcher_console", new Test(ServerTests::catcherConsole, 5_000, 32));
        TESTS.put("ice_furnace", new Test(ServerTests::iceFurnace, 2_500, 24));
        TESTS.put("diving_bell", new Test(ServerTests::divingBell, 400, 16));
        TESTS.put("solid_state_battery", new Test(ServerTests::solidStateBattery, 60, 0));
        TESTS.put("rivetlings", new Test(de.spacers.ship.RamTest::rivetlings, 4_000, 16));
        TESTS.put("fold_crane", new Test(ServerTests::foldCrane, 2_500, 16));
        TESTS.put("mirror_image", new Test(ServerTests::mirrorImage, 3_000, 16));
        TESTS.put("shroud", new Test(ServerTests::shroud, 2_500, 16));
        TESTS.put("siren", new Test(ServerTests::siren, 2_500, 16));
        TESTS.put("ice_borer", new Test(ServerTests::iceBorer, 2_500, 16));
        TESTS.put("hippocamp", new Test(ServerTests::hippocamp, 1_500, 16));
        TESTS.put("front_rider", new Test(de.spacers.ship.RamTest::frontRider, 3_000, 16));
        TESTS.put("ghost_ship", new Test(de.spacers.ship.RamTest::ghostShip, 3_000, 40));
        TESTS.put("hull_plating", new Test(de.spacers.ship.RamTest::plating, 600, 8));
        TESTS.put("methane_scoop", new Test(de.spacers.ship.RamTest::scoop, 20, 8));
        TESTS.put("pilot_returns", new Test(de.spacers.ship.RamTest::pilotReturns, 20, 8));
        TESTS.put("methane_split", new Test(ServerTests::methaneSplit, 1_500, 8));
        TESTS.put("methane_burns", new Test(ServerTests::methaneBurns, 100, 8));
    }

    private record Test(Consumer<GameTestHelper> fn, int ticks, int padding) {}

    private ServerTests() {}

    static {
        TESTS.forEach((name, t) -> FUNCTIONS.register(name, () -> t.fn()));
    }

    /** Loads the class, which notes down the test functions. */
    public static void init() {}

    /** The loader hands in its way to register an environment and a test. */
    public static void instances(Function<Identifier, Holder<TestEnvironmentDefinition<?>>> environment, BiConsumer<Identifier, GameTestInstance> out) {
        var env = environment.apply(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "server"));
        TESTS.forEach((name, t) -> out.accept(Identifier.fromNamespaceAndPath(SpaceRS.MODID, name), new FunctionGameTestInstance(
                ResourceKey.create(Registries.TEST_FUNCTION, Identifier.fromNamespaceAndPath(SpaceRS.MODID, name)),
                new TestData<>(env, Level.OVERWORLD, Identifier.withDefaultNamespace("empty"), t.ticks(), 1, true, Rotation.NONE,
                        false, 1, 1, true, t.padding()))));
    }

    /** The echo hunter hears swimming, not holding still or sinking slowly; the plume colony ducks from the side one comes from. */
    private static void europaSenses(GameTestHelper helper) {
        Vec3 at = new Vec3(10, 20, 30);
        helper.assertFalse(EuropaMob.EchoHunter.heard(at, at.add(0.05, -0.4, 0), 15), "sinking slowly");
        helper.assertTrue(EuropaMob.EchoHunter.heard(at, at.add(0.4, 0, 0), 5), "swimming");
        helper.assertTrue(EuropaMob.EchoHunter.heard(at, at.add(0, 1.5, 0), 15), "rising");
        for (int side = 0; side < 4; side++) { // front, left, back, right of a colony facing north
            Vec3 from = new Vec3[] {new Vec3(0, 0, -3), new Vec3(-3, 0, 0), new Vec3(0, 0, 3), new Vec3(3, 0, 0)}[side];
            helper.assertTrue(EuropaMob.PlumeColony.side(from.x, from.z, 180) == side, "side " + side);
        }
        helper.succeed();
    }

    /**
     * One electrolyzer per facing, each fed by a battery through two cables into its energy port: all four form, take
     * water through the water port and give hydrogen at the fuel port, oxygen at the oxygen port and into an empty
     * oxygen bottle in the screen's slot.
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
            ElectrolyzerBlockEntity.SHAPE.place(level, pos, f);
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
                        // the cable was laid before the machine was complete: it reaches for the port now
                        helper.assertTrue(level.getBlockState(Multiblock.cell(controllers[i], f, -1, 0, 0)).getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(f.getCounterClockWise())),
                                "cable arm to the energy port facing " + f);
                        BlockPos battery = Multiblock.cell(controllers[i], f, -3, 0, 0), water = Multiblock.cell(controllers[i], f, 1, 2, 1);
                        if (i == 0 && level.getBlockEntity(controllers[i]) instanceof ElectrolyzerBlockEntity e) {
                            ItemStack empty = new ItemStack(Content.OXYGEN_TANK.get());
                            empty.set(Content.OXYGEN.get(), 0);
                            e.bottle.setItem(0, empty);
                        }
                        for (int k = 0; k < 50; k++) helper.assertTrue(Stores.get().insertEnergy(level, battery, Direction.UP, 200) == 200, "power in facing " + f);
                        helper.assertTrue(Stores.get().insertFluid(level, water, null, Fluids.WATER, 1000) == 1000, "water in facing " + f);
                    }
                })
                .thenWaitUntil(() -> {
                    for (int i = 0; i < 4; i++) {
                        helper.assertTrue(level.getBlockEntity(controllers[i]) instanceof ElectrolyzerBlockEntity m && m.hydrogen.amount() >= 20 && (i == 0 || m.oxygen.amount() >= 10),
                                "hydrogen and oxygen facing " + facings[i]);
                    }
                    helper.assertTrue(level.getBlockEntity(controllers[0]) instanceof ElectrolyzerBlockEntity e
                            && e.bottle.getItem(0).getOrDefault(Content.OXYGEN.get(), 0) >= 10, "bottle filled");
                })
                .thenExecute(() -> {
                    for (int i = 0; i < 4; i++) {
                        helper.assertTrue(Stores.get().extractFluid(level, Multiblock.cell(controllers[i], facings[i], 2, 0, 0), null, Content.HYDROGEN.get(), 20) == 20, "hydrogen out facing " + facings[i]);
                        helper.assertTrue(i == 0 || Stores.get().extractFluid(level, Multiblock.cell(controllers[i], facings[i], 1, 0, 2), null, Content.LIQUID_OXYGEN.get(), 10) == 10, "oxygen out facing " + facings[i]);
                    }
                })
                .thenSucceed();
    }

    /** Without a drop of water the electrolyzer makes a deuterium of each heavy ice, in 400 ticks; and a tank keeps its fusion fuel as an item. */
    private static void deuterium(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(3, 1, 3)), tank = helper.absolutePos(new BlockPos(9, 1, 3));
        ElectrolyzerBlockEntity.SHAPE.place(level, pos, Direction.NORTH);
        level.setBlockAndUpdate(tank, Content.FUEL_TANK.get().defaultBlockState());
        var full = (de.spacers.ship.FuelTankBlockEntity) level.getBlockEntity(tank);
        full.tank.set(Content.FUSION_FUEL.get(), 1_000);
        ItemStack item = new ItemStack(Content.FUEL_TANK.get());
        item.applyComponents(full.collectComponents());
        helper.assertTrue(item.getOrDefault(Content.STORED_FUSION_FUEL.get(), 0) == 1_000, "the tank keeps its fusion fuel");
        ElectrolyzerBlockEntity e = (ElectrolyzerBlockEntity) level.getBlockEntity(pos);
        long[] start = new long[1];
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(level.getBlockState(pos).getValue(ElectrolyzerBlock.FORMED), "formed"))
                .thenExecute(() -> {
                    e.ice.setItem(0, new ItemStack(Content.HEAVY_ICE.get(), 2));
                    start[0] = level.getGameTime();
                })
                .thenWaitUntil(() -> {
                    Stores.get().insertEnergy(level, Multiblock.cell(pos, Direction.NORTH, 0, 0, 0), Direction.WEST, 400);
                    helper.assertTrue(e.ice.getItem(1).is(Content.DEUTERIUM.get()) && e.ice.getItem(1).getCount() == 2, "two deuterium");
                })
                .thenExecute(() -> {
                    long took = level.getGameTime() - start[0];
                    helper.assertTrue(took >= 795 && took <= 810 && e.ice.getItem(0).isEmpty() && e.hydrogen.amount() == 0 && e.oxygen.amount() == 0, "took " + took);
                })
                .thenSucceed();
    }

    /**
     * Two complete electrolyzers facing apart that share their back row: only one forms (else both would hand out the
     * shared blocks), and it stays the only one.
     */
    private static void sharedControllers(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos a = helper.absolutePos(new BlockPos(2, 1, 1)), b = a.south(4);
        ElectrolyzerBlockEntity.SHAPE.place(level, a, Direction.NORTH);
        ElectrolyzerBlockEntity.SHAPE.place(level, b, Direction.SOUTH);
        helper.assertTrue(ElectrolyzerBlockEntity.SHAPE.missing(level, a, Direction.NORTH) == 0
                && ElectrolyzerBlockEntity.SHAPE.missing(level, b, Direction.SOUTH) == 0, "both complete");
        java.util.function.IntSupplier formed = () -> (level.getBlockState(a).getValue(ElectrolyzerBlock.FORMED) ? 1 : 0)
                + (level.getBlockState(b).getValue(ElectrolyzerBlock.FORMED) ? 1 : 0);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(formed.getAsInt() > 0, "one formed"))
                .thenIdle(45) // both have checked again
                .thenExecute(() -> helper.assertTrue(formed.getAsInt() == 1, "only one formed, not " + formed.getAsInt()))
                .thenSucceed();
    }

    /** A hopper with oil sand on a refinery controller: each grain is pressed out into the oil tank (125 mB). */
    private static void refineryHopper(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(2, 1, 2));
        level.setBlockAndUpdate(pos, Content.REFINERY.get().defaultBlockState());
        level.setBlockAndUpdate(pos.above(), Blocks.HOPPER.defaultBlockState());
        if (level.getBlockEntity(pos.above()) instanceof HopperBlockEntity hopper)
            hopper.setItem(0, new ItemStack(Content.OIL_SAND.get().asItem(), 2));
        helper.startSequence()
                .thenWaitUntil(() -> {
                    var be = level.getBlockEntity(pos);
                    Integer oil = be == null ? null : be.collectComponents().get(Content.STORED_OIL.get());
                    helper.assertTrue(oil != null && oil == 250, "oil from two oil sand, got " + oil);
                })
                .thenSucceed();
    }

    /** A refinery splits a bucket of methane: 1.5 times as much hydrogen and one graphite, which a hopper takes; crude oil does not mix with it. */
    private static void methaneSplit(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(2, 2, 1));
        var shape = de.spacers.oil.RefineryBlockEntity.SHAPE;
        shape.place(level, pos, Direction.NORTH);
        level.setBlockAndUpdate(pos.below(), Blocks.HOPPER.defaultBlockState());
        var oil = find(level, pos, Content.OIL_PORT.get());
        var fuel = find(level, pos, Content.FUEL_PORT.get());
        var energy = find(level, pos, Content.ENERGY_PORT.get());
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(Stores.get().insertFluid(level, oil, null, Content.METHANE.get(), 1_000) == 1_000, "takes methane once formed"))
                .thenExecute(() -> helper.assertTrue(Stores.get().insertFluid(level, oil, null, Content.CRUDE_OIL.get(), 1_000) == 0, "mixes no oil in"))
                .thenWaitUntil(() -> {
                    Stores.get().insertEnergy(level, energy, null, 200); // as a cable would
                    var out = ((de.spacers.oil.RefineryBlockEntity) level.getBlockEntity(pos)).fuel;
                    helper.assertTrue(out.holds(Content.HYDROGEN.get()) && out.amount() == 1_500, "hydrogen " + out.amount());
                    helper.assertTrue(level.getBlockEntity(pos.below()) instanceof HopperBlockEntity h && h.getItem(0).is(Content.GRAPHITE.get()) && h.getItem(0).getCount() == 1, "graphite in the hopper");
                })
                .thenSucceed();
    }

    /** The one block of a kind within 3 blocks of {@code pos}. */
    private static BlockPos find(ServerLevel level, BlockPos pos, net.minecraft.world.level.block.Block block) {
        for (BlockPos p : BlockPos.withinManhattan(pos, 4)) if (level.getBlockState(p).is(block)) return p.immutable();
        throw new IllegalStateException("no " + block);
    }

    /** A little methane in the generator starts the harbour's console, whose pump then keeps the generator going. */
    private static void harbourConsole(GameTestHelper helper) {
        BlockPos console = new BlockPos(1, 2, 1);
        helper.setBlock(console, Content.HARBOUR_CONSOLE.get());
        helper.setBlock(console.east(), Content.GENERATOR.get());
        var generator = helper.getBlockEntity(console.east(), de.spacers.oil.GeneratorBlockEntity.class);
        generator.oil.set(Content.METHANE.get(), 200);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertBlockProperty(console, de.spacers.world.StationConsoleBlock.LIT, true))
                .thenIdle(250)
                .thenExecute(() -> helper.assertTrue(generator.oil.amount() > 200 && helper.getBlockState(console).getValue(de.spacers.world.StationConsoleBlock.LIT),
                        "runs by itself with " + generator.oil.amount() + " mB"))
                .thenSucceed();
    }

    /** The black ice under both electrodes gives the diamond catcher power once its lever is on: it catches, gives the sphere air and charges the gantry; not without ice. */
    private static void catcherConsole(GameTestHelper helper) {
        Vec3 mid = arena(helper, 20, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        BlockPos console = BlockPos.containing(mid);
        java.util.function.Function<int[], BlockPos> at = cell -> de.spacers.world.CatcherConsoleBlock.at(console, 0, cell);
        int[] e = de.spacers.world.CatcherLayout.ELECTRODE;
        BlockPos chest = at.apply(de.spacers.world.CatcherLayout.YIELD), air = at.apply(de.spacers.world.CatcherLayout.GENERATOR), foot = at.apply(new int[] {e[0], e[1], e[2]});
        level.setBlockAndUpdate(foot, Content.BLACK_ICE.get().defaultBlockState());
        level.setBlockAndUpdate(at.apply(new int[] {e[0], e[1], -e[2]}), Content.BLACK_ICE.get().defaultBlockState());
        level.setBlockAndUpdate(chest, Blocks.CHEST.defaultBlockState()); // never opened yet, as in the mill: up to 11 splinters are its loot
        net.minecraft.world.RandomizableContainer.setBlockEntityLootTable(level, level.getRandom(), chest, ResourceKey.create(Registries.LOOT_TABLE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "chests/uranus_catcher_yield")));
        level.setBlockAndUpdate(air, Content.OXYGEN_GENERATOR.get().defaultBlockState());
        level.setBlockAndUpdate(console, Content.CATCHER_CONSOLE.get().defaultBlockState());
        var be = (de.spacers.world.StationMachineBlockEntity) level.getBlockEntity(console);
        be.stage = de.spacers.world.CatcherLayout.STAGES; // no cups here to open
        java.util.function.BooleanSupplier lit = () -> level.getBlockState(console).getValue(de.spacers.world.StationConsoleBlock.LIT);
        whenLoaded(helper, mid, 20)
                .thenIdle(40)
                .thenExecute(() -> {
                    helper.assertFalse(lit.getAsBoolean(), "dead with the switch off");
                    level.setBlockAndUpdate(console.above(), Blocks.REDSTONE_BLOCK.defaultBlockState());
                })
                .thenWaitUntil(() -> helper.assertTrue(lit.getAsBoolean() && ((net.minecraft.world.Container) level.getBlockEntity(chest)).countItem(Content.DIAMOND_SPLINTER.get()) >= 12, "more splinters in the chest than its loot"))
                .thenExecute(() -> {
                    helper.assertTrue(((de.spacers.life.OxygenGeneratorBlockEntity) level.getBlockEntity(air)).energy.amount() > 500, "power for the air");
                    level.setBlockAndUpdate(foot, Blocks.STONE.defaultBlockState());
                })
                .thenWaitUntil(() -> helper.assertFalse(lit.getAsBoolean(), "no ice, no power"))
                .thenSucceed();
    }

    /** Three pieces of heavy ice start the furnace of the drift ice station, two do not, and then there is power; with power the hydrophone points at who is near. */
    private static void iceFurnace(GameTestHelper helper) {
        Vec3 mid = arena(helper, 20, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        BlockPos furnace = BlockPos.containing(mid), phone = furnace.offset(0, 0, 8);
        int[] f = de.spacers.world.DriftStationLayout.FURNACE, g = de.spacers.world.DriftStationLayout.GENERATORS.stream().max(java.util.Comparator.comparingInt(c -> c[1])).orElseThrow();
        BlockPos air = furnace.offset(g[0] - f[0], g[1] - f[1], g[2] - f[2]);
        level.setBlockAndUpdate(air, Content.OXYGEN_GENERATOR.get().defaultBlockState());
        level.setBlockAndUpdate(furnace, Content.ICE_FURNACE.get().defaultBlockState());
        level.setBlockAndUpdate(phone, Content.HYDROPHONE.get().defaultBlockState());
        var player = helper.makeMockPlayer(net.minecraft.world.level.GameType.SURVIVAL);
        var ice = new net.minecraft.world.item.ItemStack(Content.HEAVY_ICE.get(), 3);
        Runnable feed = () -> level.getBlockState(furnace).useItemOn(ice, level, player, net.minecraft.world.InteractionHand.MAIN_HAND,
                new net.minecraft.world.phys.BlockHitResult(mid, net.minecraft.core.Direction.UP, furnace, false));
        java.util.function.BooleanSupplier lit = () -> level.getBlockState(furnace).getValue(de.spacers.world.StationConsoleBlock.LIT);
        java.util.function.IntSupplier needle = () -> level.getBlockState(phone).getValue(de.spacers.world.HydrophoneBlock.NEEDLE);
        var cow = prey(helper, Vec3.atBottomCenterOf(phone.south(3)));
        whenLoaded(helper, mid, 20)
                .thenExecute(feed).thenExecute(feed)
                .thenIdle(45)
                .thenExecute(() -> {
                    helper.assertTrue(!lit.getAsBoolean() && ice.getCount() == 1 && needle.getAsInt() == 8, "two pieces are not enough, no power, no needle");
                    feed.run();
                    ((de.spacers.world.StationMachineBlockEntity) level.getBlockEntity(phone)).energy.set(10_000);
                })
                .thenIdle(45)
                .thenExecute(() -> {
                    helper.assertTrue(lit.getAsBoolean() && ice.isEmpty(), "burns");
                    helper.assertTrue(((de.spacers.life.OxygenGeneratorBlockEntity) level.getBlockEntity(air)).energy.amount() > 0, "power for the air");
                    helper.assertTrue(needle.getAsInt() == 2, "the needle points south: " + needle.getAsInt());
                    cow.discard();
                })
                .thenSucceed();
    }

    /** The bell's winch hangs one bell in its shaft; with power there is air in it. */
    private static void divingBell(GameTestHelper helper) {
        Vec3 mid = arena(helper, 5, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        BlockPos winch = BlockPos.containing(mid).offset(3, 0, 3);
        level.setBlockAndUpdate(winch, Content.BELL_WINCH.get().defaultBlockState());
        var pig = put(helper, net.minecraft.world.entity.EntityTypes.PIG, mid.add(-3, 0, 0));
        java.util.function.Supplier<java.util.List<de.spacers.world.DivingBell>> bells = () -> level.getEntitiesOfClass(de.spacers.world.DivingBell.class, new net.minecraft.world.phys.AABB(winch).inflate(6));
        whenLoaded(helper, mid, 5)
                .thenWaitUntil(() -> helper.assertTrue(bells.get().size() == 1, "one bell"))
                .thenExecute(() -> {
                    helper.assertTrue(bells.get().getFirst().position().distanceTo(mid) < 0.1, "in the middle of the shaft");
                    pig.startRiding(bells.get().getFirst());
                    helper.assertFalse(de.spacers.world.DivingBell.shelters(level, pig), "no air without power");
                    ((de.spacers.world.StationMachineBlockEntity) level.getBlockEntity(winch)).energy.set(1_000);
                    helper.assertTrue(de.spacers.world.DivingBell.shelters(level, pig), "air with power");
                })
                .thenIdle(45)
                .thenExecute(() -> {
                    helper.assertTrue(bells.get().size() == 1, "still one");
                    bells.get().forEach(net.minecraft.world.entity.Entity::discard);
                    level.setBlockAndUpdate(winch, Blocks.AIR.defaultBlockState());
                })
                .thenSucceed();
    }

    /** A combustion generator burns methane: {@code RATE} FE for each mB. */
    private static void methaneBurns(GameTestHelper helper) {
        BlockPos at = new BlockPos(1, 2, 1);
        helper.setBlock(at, Content.GENERATOR.get());
        var be = helper.getBlockEntity(at, de.spacers.oil.GeneratorBlockEntity.class);
        be.oil.set(Content.METHANE.get(), 50);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(be.oil.amount() == 0, "burnt"))
                .thenExecute(() -> helper.assertTrue(be.energy.amount() == 50 * de.spacers.oil.GeneratorBlockEntity.RATE, "FE " + be.energy.amount()))
                .thenSucceed();
    }

    /** The seismic station's survey survives saving and loading. */
    private static void seismicSaves(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(2, 1, 2));
        level.setBlockAndUpdate(pos, Content.SEISMIC_STATION.get().defaultBlockState());
        var be = level.getBlockEntity(pos);
        helper.assertTrue(be != null, "station block entity");
        var tag = be.saveWithoutMetadata(level.registryAccess());
        int[] survey = tag.getIntArray("survey").orElseThrow();
        helper.assertTrue(survey.length == de.spacers.oil.SeismicBlockEntity.SIDE * de.spacers.oil.SeismicBlockEntity.SIDE, "survey saved");
        survey[7] = 42;
        tag.putIntArray("survey", survey);
        tag.putInt("next", 8);
        be.loadWithComponents(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), tag));
        var again = be.saveWithoutMetadata(level.registryAccess());
        helper.assertTrue(again.getIntArray("survey").orElseThrow()[7] == 42 && again.getIntOr("next", 0) == 8, "survey loaded");
        helper.succeed();
    }

    /** A formed pumpjack hides its casings; they collide only as high as the model in their cell. */
    private static void casingHeights(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(2, 1, 1));
        var shape = de.spacers.oil.PumpjackBlockEntity.SHAPE;
        shape.place(level, pos, Direction.NORTH);
        BlockPos base = Multiblock.cell(pos, Direction.NORTH, 0, 0, 1), tower = Multiblock.cell(pos, Direction.NORTH, 1, 1, 1);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(level.getBlockState(pos).getValue(ElectrolyzerBlock.FORMED), "formed"))
                .thenExecute(() -> {
                    var s = level.getBlockState(base);
                    helper.assertTrue(s.getValue(CasingBlock.HIDDEN) && s.getValue(CasingBlock.HEIGHT) == 6
                            && s.getCollisionShape(level, base).max(Direction.Axis.Y) == 0.75, "base casing 12 px high");
                    helper.assertTrue(level.getBlockState(tower).getCollisionShape(level, tower).isEmpty(), "thin tower: no collision");
                    level.setBlockAndUpdate(tower, Blocks.AIR.defaultBlockState());
                })
                .thenWaitUntil(() -> helper.assertTrue(level.getBlockState(base).getValue(CasingBlock.HEIGHT) == CasingBlock.FULL
                        && !level.getBlockState(base).getValue(CasingBlock.HIDDEN), "broken: full casing again"))
                .thenSucceed();
    }

    /** What volcanoes, sonar and structures work out from the terrain's salt is the terrain the world is made of (13zk: the lookup gave 0). */
    private static void terrainSalts(GameTestHelper helper) {
        var random = helper.getLevel().getChunkSource().randomState();
        long venus = VenusDensity.salt(random), callisto = CallistoDensity.salt(random), europa = EuropaDensity.salt(random), io = JovianDensity.ioSalt(random), ganymede = JovianDensity.ganymedeSalt(random), titan = TitanDensity.salt(random), triton = de.spacers.world.TritonDensity.salt(random), uranus = UranusDensity.salt(random);
        for (int x = -3_000; x <= 3_000; x += 750) {
            int z = x / 2 + 100;
            same(helper, "Venus", random.sampleBlockValueUncached(VenusDensity.VENUS_HEIGHT, x, 0, z), VenusTerrain.height(x, z, venus));
            same(helper, "Callisto", random.sampleBlockValueUncached(CallistoDensity.CALLISTO_HEIGHT, x, 0, z), CallistoTerrain.height(x, z, callisto));
            same(helper, "Europa", random.sampleBlockValueUncached(EuropaDensity.EUROPA_HEIGHT, x, 0, z), EuropaTerrain.at(x, z, europa).top());
            same(helper, "Ganymede", random.sampleBlockValueUncached(JovianDensity.GANYMEDE_HEIGHT, x, 0, z), GanymedeTerrain.height(x, z, ganymede));
            same(helper, "Io", random.sampleBlockValueUncached(JovianDensity.IO_HEIGHT, x, 0, z), IoTerrain.at(x, z, io).height());
            same(helper, "Uranus", random.sampleBlockValueUncached(UranusDensity.URANUS_HEIGHT, x, 0, z), UranusTerrain.at(x, z, uranus).top());
            same(helper, "Titan", random.sampleBlockValueUncached(TitanDensity.TITAN_HEIGHT, x, 0, z), TitanTerrain.at(x, z, titan).top());
            same(helper, "Triton", random.sampleBlockValueUncached(de.spacers.world.TritonDensity.TRITON_HEIGHT, x, 0, z), de.spacers.world.TritonTerrain.at(x, z, triton).height());
        }
        long rings = RingDensity.salt(random), ice = RingDensity.iceSalt(random);
        for (int x = 0; x < 4_000; x += 25) same(helper, "Neptune", random.sampleBlockValueUncached(RingDensity.DRIFT_ICE_BLOCK, x, 200, 0), de.spacers.world.NeptuneIce.block(x, 200, 0, ice));
        // ships cross where the rocks are: the ring's datapack file and RingTerrain name the same edges
        var bodies = de.spacers.ship.CelestialBody.all(helper.getLevel());
        var ring = bodies.stream().filter(de.spacers.ship.CelestialBody::isRing).findFirst().orElseThrow();
        helper.assertTrue(Math.abs(ring.radius() * ring.ringScale() - RingTerrain.INNER) < 1 && Math.abs(ring.ring() * ring.ringScale() - RingTerrain.OUTER) < 1
                && Math.abs(bodies.getOptional(ring.parent().orElseThrow()).orElseThrow().radius() * ring.ringScale() - RingTerrain.PLANET) < 1, "Saturn's rings: saturn_rings.json and RingTerrain differ");
        for (int x = 38_000; x < 38_040; x++) same(helper, "Saturn's rings", random.sampleBlockValueUncached(RingDensity.RINGS_BLOCK, x, RingTerrain.PLANE, 0), RingTerrain.block(x, RingTerrain.PLANE, 0, rings));
        helper.succeed();
    }

    /** A torch eats the nitrogen ice next to it within seconds and leaves water ice alone; an engine's flame eats it too, and without warmth it keeps (Teil 13zz12). */
    private static void nitrogenIce(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos torch = helper.absolutePos(new BlockPos(2, 2, 2)), ice = torch.east(), other = torch.west(), far = torch.east(6), lit = torch.north(6);
        level.setBlockAndUpdate(lit.below(), Blocks.STONE.defaultBlockState());
        level.setBlockAndUpdate(lit.east(), Content.NITROGEN_ICE.get().defaultBlockState());
        level.setBlockAndUpdate(torch.below(), Blocks.STONE.defaultBlockState());
        level.setBlockAndUpdate(ice, Content.NITROGEN_ICE.get().defaultBlockState());
        level.setBlockAndUpdate(other, Content.TRITON_ICE.get().defaultBlockState());
        for (int i = 0; i < 3; i++) level.setBlockAndUpdate(far.below(i), Content.NITROGEN_ICE.get().defaultBlockState());
        helper.startSequence()
                .thenIdle(70)
                .thenExecute(() -> {
                    helper.assertTrue(level.getBlockState(ice).is(Content.NITROGEN_ICE.get()), "keeps without warmth");
                    level.setBlockAndUpdate(torch, Blocks.TORCH.defaultBlockState());
                    level.setBlockAndUpdate(lit, Blocks.REDSTONE_TORCH.defaultBlockState());
                })
                .thenIdle(70)
                .thenExecute(() -> {
                    helper.assertTrue(level.getBlockState(ice).isAir(), "gone beside a torch");
                    helper.assertTrue(level.getBlockState(lit.east()).isAir(), "gone beside what is lit but dim, as a running machine is");
                    helper.assertTrue(level.getBlockState(other).is(Content.TRITON_ICE.get()), "water ice keeps");
                    helper.assertTrue(de.spacers.world.Triton.jets(level).stream().noneMatch(j -> j.at().closerThan(torch, 8)), "no geyser in the open");
                    de.spacers.world.Triton.flame(level, Vec3.atCenterOf(far.above(4)), new Vec3(0, -1, 0), 1);
                    helper.assertTrue(level.getBlockState(far).isAir() && level.getBlockState(far.below()).is(Content.NITROGEN_ICE.get()), "a flame eats a block at a time");
                })
                .thenSucceed();
    }

    /** A torch in a closed hollow under clear nitrogen ice: after three seconds the lid bursts, and the geyser lifts what stands on the hole. */
    private static void ownGeyser(GameTestHelper helper) {
        var level = helper.getLevel();
        Vec3 mid = arena(helper, 3, Blocks.STONE.defaultBlockState());
        BlockPos torch = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(torch.offset(-2, -1, -2), torch.offset(2, 1, 2))) level.setBlockAndUpdate(p, Content.TRITON_ICE.get().defaultBlockState());
        level.setBlockAndUpdate(torch.above(), Blocks.AIR.defaultBlockState());
        level.setBlockAndUpdate(torch, Blocks.TORCH.defaultBlockState());
        var pig = put(helper, net.minecraft.world.entity.EntityTypes.PIG, mid.add(1, 2, 1));
        whenLoaded(helper, mid, 2)
                .thenExecute(() -> {
                    level.setBlockAndUpdate(torch.above(), Content.CLEAR_NITROGEN_ICE.get().defaultBlockState());
                    pig.snapTo(mid.x, mid.y + 2, mid.z);
                })
                .thenIdle(40)
                .thenExecute(() -> helper.assertTrue(level.getBlockState(torch.above()).is(Content.CLEAR_NITROGEN_ICE.get()), "the pressure takes its time"))
                .thenExecute(() -> pig.snapTo(mid.x, mid.y + 2, mid.z))
                .thenIdle(60)
                .thenExecute(() -> {
                    helper.assertTrue(level.getBlockState(torch.above()).isAir(), "the lid bursts");
                    helper.assertTrue(de.spacers.world.Triton.jets(level).stream().anyMatch(j -> j.at().equals(torch)), "a geyser blows");
                    helper.assertTrue(pig.getY() > mid.y + 12, "it lifts a pig, at " + (pig.getY() - mid.y));
                    pig.discard();
                })
                .thenSucceed();
    }

    /** A torch under a new lid of clear ice turns the wheel of Triton's winter camp; with the power of a minute's geyser a click on a chamber wakes who sleeps in it, who then goes to work (Teil 13zz14). */
    private static void winterCamp(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos camp = BlockPos.containing(arena(helper, 34, Blocks.STONE.defaultBlockState()));
        java.util.function.BiConsumer<BlockPos, BlockPos> build = (from, to) -> {
            for (BlockPos p : BlockPos.betweenClosed(from, to)) de.spacers.world.WinterCamp.write(level, camp.offset(p), p.getX(), p.getY(), p.getZ());
        };
        build.accept(new BlockPos(-32, -5, -18), new BlockPos(-22, 7, -8));
        build.accept(new BlockPos(-7, 8, -12), new BlockPos(9, 14, 24)); // hall and workshop, up to the ceiling
        BlockPos lid = camp.offset(-27, -1, -13), wheel = camp.offset(-27, 5, -13), console = camp.offset(-3, 9, 14), chamber = camp.offset(3, 9, -7);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        Runnable click = () -> level.getBlockState(chamber).useWithoutItem(level, player, new net.minecraft.world.phys.BlockHitResult(Vec3.atCenterOf(chamber), Direction.WEST, chamber, false));
        java.util.function.IntSupplier stage = () -> level.getBlockState(chamber).getValue(de.spacers.world.CryoChamberBlock.STAGE);
        var be = (de.spacers.world.StationMachineBlockEntity) level.getBlockEntity(console);
        whenLoaded(helper, Vec3.atBottomCenterOf(camp), 34)
                .thenExecute(() -> {
                    click.run();
                    helper.assertTrue(stage.getAsInt() == 0, "no power, nobody wakes");
                    level.setBlockAndUpdate(lid, Blocks.AIR.defaultBlockState());
                    level.setBlockAndUpdate(lid.below(2), Blocks.TORCH.defaultBlockState());
                    level.setBlockAndUpdate(lid, Content.CLEAR_NITROGEN_ICE.get().defaultBlockState());
                })
                .thenIdle(120)
                .thenExecute(() -> {
                    helper.assertTrue(level.getBlockState(lid).isAir() && level.getBlockState(wheel).getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.LIT), "the geyser turns the wheel");
                    helper.assertTrue(level.getBlockState(console).getValue(de.spacers.world.StationConsoleBlock.LIT) && be.energy.amount() >= 200, "light, and " + be.energy.amount() + " FE");
                    be.energy.set(10_000);
                    click.run();
                    helper.assertTrue(stage.getAsInt() == 1 && be.energy.amount() == 0, "it thaws");
                })
                .thenIdle(100)
                .thenExecute(() -> helper.assertTrue(stage.getAsInt() == 2, "it opens"))
                .thenWaitUntil(() -> {
                    var jana = level.getEntitiesOfClass(de.spacers.mob.Crew.class, new net.minecraft.world.phys.AABB(camp).inflate(30), c -> c.who == 0);
                    helper.assertTrue(jana.size() == 1 && !jana.getFirst().sleeps() && jana.getFirst().distanceToSqr(Vec3.atCenterOf(chamber)) > 9, "one Jana, awake, away from the chamber");
                })
                .thenExecute(() -> level.getEntitiesOfClass(de.spacers.mob.Crew.class, new net.minecraft.world.phys.AABB(camp).inflate(40)).forEach(net.minecraft.world.entity.Entity::discard))
                .thenSucceed();
    }

    /** The catfish lies still under a stone; struck without one it heaves itself out of the ice and hits what is close (Teil 13zz15). */
    private static void namazu(GameTestHelper helper) {
        var level = helper.getLevel();
        Vec3 mid = arena(helper, 8, Content.TRITON_ICE.get().defaultBlockState());
        var fish = Content.NAMAZU.get().create(level, net.minecraft.world.entity.EntitySpawnReason.COMMAND);
        fish.lie(BlockPos.containing(mid), 0);
        level.addFreshEntity(fish);
        var pig = put(helper, net.minecraft.world.entity.EntityTypes.PIG, mid.add(3, 0, 0));
        pig.setNoAi(true);
        whenLoaded(helper, mid, 8)
                .thenIdle(20)
                .thenExecute(() -> {
                    helper.assertTrue(!fish.lashes() && fish.getY() < mid.y - 1.2, "lies in the ice");
                    fish.hurtServer(level, level.damageSources().generic(), 1);
                    helper.assertTrue(fish.lashes(), "wakes");
                })
                .thenIdle(50)
                .thenExecute(() -> {
                    helper.assertTrue(fish.getY() > mid.y - 0.6, "heaves itself up, at " + (fish.getY() - mid.y));
                    helper.assertTrue(pig.isRemoved() || pig.getHealth() < pig.getMaxHealth(), "hits the pig");
                })
                .thenWaitUntil(() -> helper.assertTrue(!fish.lashes() && fish.getY() < mid.y - 1.2, "lies down again"))
                .thenExecute(() -> {
                    fish.discard();
                    pig.discard();
                })
                .thenSucceed();
    }

    /** The Vodyanoy puts what lies about into his cups; for a bucket of water he gives it all back (Teil 13zz15). */
    private static void vodyanoy(GameTestHelper helper) {
        var level = helper.getLevel();
        Vec3 mid = arena(helper, 8, Blocks.STONE.defaultBlockState());
        var man = put(helper, Content.VODYANOY.get(), mid);
        var cups = de.spacers.mob.TritonMob.Cups.of(level);
        int before = cups.size();
        var thing = new net.minecraft.world.entity.item.ItemEntity(level, mid.x + 4, mid.y, mid.z, new ItemStack(net.minecraft.world.item.Items.NETHER_STAR));
        thing.setDeltaMovement(Vec3.ZERO);
        thing.setPickUpDelay(32_767);
        level.addFreshEntity(thing);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        whenLoaded(helper, mid, 8)
                .thenIdle(100)
                .thenExecute(() -> helper.assertTrue(thing.isAlive(), "what was just dropped he leaves alone"))
                .thenWaitUntil(() -> helper.assertTrue(!thing.isAlive() && cups.size() == before + 1, "in the cup"))
                .thenExecute(() -> {
                    player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new ItemStack(net.minecraft.world.item.Items.WATER_BUCKET));
                    man.interact(player, net.minecraft.world.InteractionHand.MAIN_HAND, Vec3.ZERO);
                    helper.assertTrue(cups.size() == 0 && player.getInventory().countItem(net.minecraft.world.item.Items.NETHER_STAR) == 1 && player.getMainHandItem().is(net.minecraft.world.item.Items.BUCKET), "gives it back for the water");
                    man.discard();
                })
                .thenSucceed();
    }

    /** A torch melts the face the Ilomba wears, and from then on it is quick (Teil 13zz15). */
    private static void ilomba(GameTestHelper helper) {
        var level = helper.getLevel();
        Vec3 mid = arena(helper, 5, Blocks.STONE.defaultBlockState());
        var snake = put(helper, Content.ILOMBA.get(), mid);
        whenLoaded(helper, mid, 5)
                .thenIdle(30)
                .thenExecute(() -> {
                    helper.assertFalse(snake.melted(), "keeps its face in the cold");
                    level.setBlockAndUpdate(snake.blockPosition().east(), Blocks.TORCH.defaultBlockState());
                })
                .thenWaitUntil(() -> helper.assertTrue(snake.melted() && snake.getAttributeBaseValue(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED) > 0.3, "melted"))
                .thenExecute(snake::discard)
                .thenSucceed();
    }

    /** The tortoise walks, her garden with her, and under its dome one can breathe (Teil 13zz15). */
    private static void akupara(GameTestHelper helper) {
        var level = helper.getLevel();
        Vec3 mid = arena(helper, 30, Blocks.STONE.defaultBlockState());
        var her = de.spacers.mob.Akupara.place(level, mid, 0);
        whenLoaded(helper, mid, 30)
                .thenIdle(200)
                .thenExecute(() -> {
                    var ship = de.spacers.ship.AkuparaGarden.get(level, her.plot());
                    helper.assertTrue(ship != null && her.sits(), "she has her garden");
                    double went = her.position().subtract(mid).horizontalDistance(), apart = Math.hypot(her.getX() - ship.pose().x(), her.getZ() - ship.pose().z());
                    helper.assertTrue(went > 1.5 && apart < 0.1 && Math.abs(her.getY() - mid.y) < 1.2, "walks: " + went + " blocks, " + apart + " from her shell, " + (her.getY() - mid.y) + " up");
                    Vec3 in = her.position().add(0, de.spacers.world.AkuparaLayout.LEGS + 1.5, 0);
                    helper.assertTrue(de.spacers.ship.AkuparaGarden.shelters(level, in) && !de.spacers.ship.AkuparaGarden.shelters(level, in.add(0, 8, 0)), "air under the dome only");
                    her.hurtServer(level, level.damageSources().generic(), 1_000);
                    helper.assertTrue(!her.isAlive() && !de.spacers.ship.AkuparaGarden.get(level, ship.plot()).held(), "her shell comes down");
                    de.spacers.ship.RamTest.scrap(level, ship.plot());
                })
                .thenSucceed();
    }

    private static void same(GameTestHelper helper, String body, double world, double terrain) {
        helper.assertTrue(Math.abs(world - terrain) < 0.01, body + ": the world has " + world + ", worked out " + terrain);
    }

    /** A geothermal generator over nine lava sources forms and charges the battery at its port (30 FE a tick off Io); without lava it stops. */
    private static void geothermal(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(2, 2, 1)), lava = pos.below().west();
        for (BlockPos p : BlockPos.betweenClosed(lava.offset(-1, -1, -1), lava.offset(3, 0, 3))) level.setBlockAndUpdate(p, Blocks.STONE.defaultBlockState());
        for (BlockPos p : BlockPos.betweenClosed(lava, lava.offset(2, 0, 2))) level.setBlockAndUpdate(p, Blocks.LAVA.defaultBlockState());
        de.spacers.oil.GeothermalBlockEntity.SHAPE.place(level, pos, Direction.NORTH);
        BlockPos battery = Multiblock.cell(pos, Direction.NORTH, 0, 0, 0).east();
        level.setBlockAndUpdate(battery, Content.BATTERY.get().defaultBlockState());
        java.util.function.LongSupplier charge = () -> ((de.spacers.power.BatteryBlockEntity) level.getBlockEntity(battery)).stored();
        long[] before = new long[1];
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(charge.getAsLong() > 0, "charges the battery"))
                .thenExecute(() -> before[0] = charge.getAsLong())
                .thenIdle(20)
                .thenExecute(() -> {
                    helper.assertTrue(charge.getAsLong() - before[0] == 600, "20 ticks at 30 FE, got " + (charge.getAsLong() - before[0]));
                    for (BlockPos p : BlockPos.betweenClosed(lava, lava.offset(2, 0, 2))) level.setBlockAndUpdate(p, Blocks.STONE.defaultBlockState());
                })
                .thenIdle(25)
                .thenExecute(() -> before[0] = charge.getAsLong())
                .thenIdle(5)
                .thenExecute(() -> helper.assertTrue(charge.getAsLong() == before[0], "stops without lava"))
                .thenSucceed();
    }

    /**
     * A raft resting on a stone pad falls asleep (17k: not stepped while still) and still falls at once when the pad is
     * taken away: a block change next to a sleeping ship wakes it.
     */
    private static void shipSleeps(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos lo = BlockPos.containing(arena(helper, 4, Blocks.STONE.defaultBlockState())).above(); // loads the chunks: a ship reaching into one that does not tick waits
        for (BlockPos p : BlockPos.betweenClosed(lo.below(), lo.offset(2, -1, 2))) level.setBlockAndUpdate(p, Blocks.STONE.defaultBlockState());
        for (BlockPos p : BlockPos.betweenClosed(lo, lo.offset(2, 0, 2))) level.setBlockAndUpdate(p, Blocks.OAK_PLANKS.defaultBlockState());
        de.spacers.ship.Ship ship;
        try {
            ship = de.spacers.ship.Shipyard.assemble(level, lo);
        } catch (com.mojang.brigadier.exceptions.CommandSyntaxException e) {
            throw helper.assertionException("assemble: " + e.getMessage());
        }
        var data = de.spacers.ship.ShipyardData.get(level);
        int id = ship.plot();
        double y0 = ship.pose().y();
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(BlockPos.betweenClosedStream(lo, lo.offset(2, 0, 2)).allMatch(level::isPositionEntityTicking), "its chunks tick"))
                .thenIdle(40) // well past the 20 still ticks
                .thenExecute(() -> {
                    helper.assertTrue(Math.abs(data.get(id).pose().y() - y0) < 1e-6, "rests on the pad, y " + data.get(id).pose().y());
                    for (BlockPos p : BlockPos.betweenClosed(lo.below(), lo.offset(2, -1, 2))) level.setBlockAndUpdate(p, Blocks.AIR.defaultBlockState());
                })
                .thenWaitUntil(() -> helper.assertTrue(data.get(id).pose().y() < y0 - 0.5, "falls once the pad is gone"))
                .thenExecute(() -> data.remove(id))
                .thenSucceed();
    }

    /** Four times a battery's charge fits into one of black ice, and comes out of its front into the next. */
    private static void solidStateBattery(GameTestHelper helper) {
        BlockPos solid = new BlockPos(1, 1, 2), plain = solid.north();
        helper.setBlock(solid, Content.SOLID_STATE_BATTERY.get().defaultBlockState());
        var be = helper.getBlockEntity(solid, de.spacers.power.BatteryBlockEntity.class);
        int in = be.charge(1_000_000), plainIn;
        helper.setBlock(plain, Content.BATTERY.get().defaultBlockState());
        plainIn = helper.getBlockEntity(plain, de.spacers.power.BatteryBlockEntity.class).stored();
        helper.assertTrue(in == 800_000 && plainIn == 0, "took " + in);
        helper.startSequence().thenIdle(20).thenExecute(() -> {
            int next = helper.getBlockEntity(plain, de.spacers.power.BatteryBlockEntity.class).stored();
            helper.assertTrue(next > 0 && next + be.stored() == 800_000, "next has " + next + ", left " + be.stored());
        }).thenSucceed();
    }

    /** The look fields of a body stay flat in its file (Teil 17j): Phobos' locked width, Saturn's ring and colour. */
    private static void bodyLook(GameTestHelper helper) {
        var bodies = de.spacers.ship.CelestialBody.all(helper.getLevel());
        var phobos = bodies.getValue(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "phobos"));
        var saturn = bodies.getValue(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "saturn"));
        helper.assertTrue(phobos != null && phobos.look().lockedWidth().equals(java.util.Optional.of(40.0)), "Phobos locked width 40");
        helper.assertTrue(saturn != null && saturn.look().lockedWidth().isEmpty() && saturn.ring() == 6200 && saturn.color() == 0xFFD9C08A,
                "Saturn: ring 6200, colour D9C08A, not locked");
        // SaturnAir reckons with the numbers of saturn.json and saturn_rings.json
        helper.assertTrue(saturn.dimension().equals(java.util.Optional.of(de.spacers.world.Saturn.DIMENSION)) && saturn.circumference() == 4 * de.spacers.world.SaturnAir.POLE
                && saturn.ring() / saturn.radius() == de.spacers.world.SaturnAir.RING_OUT, "Saturn: circumference and ring as in SaturnAir");
        var neptune = bodies.getValue(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "neptune"));
        helper.assertTrue(neptune != null && neptune.dimension().equals(java.util.Optional.of(de.spacers.world.Neptune.DIMENSION)) && neptune.circumference() == de.spacers.world.NeptuneAir.AROUND,
                "Neptune: circumference as in NeptuneAir");
        var triton = bodies.getValue(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "triton"));
        helper.assertTrue(triton != null && triton.orbit(1_000).z > 0 && triton.distance() - triton.radius() > neptune.ring(), "Triton goes round the other way, outside the rings");
        var uranus = bodies.getValue(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "uranus"));
        var ariel = bodies.getValue(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ariel"));
        helper.assertTrue(uranus != null && ariel != null && uranus.look().tilt() == 98 && uranus.axis(bodies, 0).equals(ariel.axis(bodies, 0)), "Uranus tilted by 98, its moons with it");
        var out = ariel.centre(bodies, 5_000).sub(uranus.centre(bodies, 5_000)); // it circles over Uranus' equator, not in the plane of the planets
        helper.assertTrue(Math.abs(out.length() - ariel.distance()) < 1 && Math.abs(out.normalize().dot(uranus.axis(bodies, 5_000).transform(new org.joml.Vector3d(0, 1, 0)))) < 1e-6, "Ariel in the plane of the rings");
        helper.succeed();
    }

    /** A cockpit without block entity (placed before Teil 15b) gets one when its chunk loads. */
    private static void oldCockpit(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos pos = helper.absolutePos(new BlockPos(2, 1, 2));
        level.setBlockAndUpdate(pos, Content.COCKPIT.get().defaultBlockState());
        var chunk = level.getChunkAt(pos);
        chunk.removeBlockEntity(pos);
        helper.assertTrue(!chunk.getBlockEntities().containsKey(pos), "cockpit without block entity");
        de.spacers.ship.CockpitBlock.onChunkLoad(chunk);
        helper.assertTrue(chunk.getBlockEntities().get(pos) instanceof de.spacers.ship.CockpitBlock.Entity, "block entity made on load");
        helper.succeed();
    }

    /** A glass box (outer corner {@code lo}, size 5) around a powered oxygen generator; returns the generator's position. */
    private static BlockPos glassBox(ServerLevel level, BlockPos lo) {
        BlockPos hi = lo.offset(4, 4, 4), gen = lo.offset(2, 1, 2);
        for (BlockPos p : BlockPos.betweenClosed(lo, hi)) {
            boolean shell = p.getX() == lo.getX() || p.getX() == hi.getX() || p.getY() == lo.getY() || p.getY() == hi.getY()
                    || p.getZ() == lo.getZ() || p.getZ() == hi.getZ();
            level.setBlockAndUpdate(p, shell ? Blocks.GLASS.defaultBlockState() : Blocks.AIR.defaultBlockState());
        }
        level.setBlockAndUpdate(gen, Content.OXYGEN_GENERATOR.get().defaultBlockState());
        for (int k = 0; k < 10; k++) if (Stores.get().insertEnergy(level, gen, null, 200) == 0) throw new IllegalStateException("generator takes no power");
        return gen;
    }

    /** An oxygen generator with power in a glass box is sealed; one pane less and it leaks. */
    private static void glassBox(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos lo = helper.absolutePos(new BlockPos(1, 1, 1)), gen = glassBox(level, lo), pane = lo.offset(2, 4, 2);
        boolean rightAway = de.spacers.life.OxygenGeneratorBlockEntity.inSealedRoom(level, Vec3.atCenterOf(gen.above()));
        helper.startSequence()
                .thenExecute(() -> helper.assertTrue(rightAway, "air from the start, before the generator has ticked"))
                .thenWaitUntil(() -> helper.assertTrue(level.getBlockState(gen).getValue(OxygenGeneratorBlock.SEALED), "sealed"))
                .thenExecute(() -> level.setBlockAndUpdate(pane, Blocks.AIR.defaultBlockState()))
                .thenWaitUntil(() -> helper.assertTrue(!level.getBlockState(gen).getValue(OxygenGeneratorBlock.SEALED), "leaks without the pane"))
                .thenSucceed();
    }

    /** A closed pressure door in the wall of a glass box keeps it sealed, open it leaks; an iron door never seals (Teil 17p). */
    private static void pressureDoor(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos lo = helper.absolutePos(new BlockPos(1, 1, 1)), gen = glassBox(level, lo), low = lo.offset(0, 1, 1), up = low.above();
        var door = Content.PRESSURE_DOOR.get();
        Runnable place = () -> {
            // flag 18 = clients + known shape: the lower half must not drop while the upper half is still glass
            level.setBlock(low, door.defaultBlockState().setValue(DoorBlock.FACING, Direction.EAST), 18);
            level.setBlock(up, door.defaultBlockState().setValue(DoorBlock.FACING, Direction.EAST).setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER), 18);
        };
        helper.startSequence()
                .thenExecute(place)
                .thenWaitUntil(() -> helper.assertTrue(level.getBlockState(gen).getValue(OxygenGeneratorBlock.SEALED), "sealed with the door closed"))
                .thenExecute(() -> door.setOpen(null, level, level.getBlockState(low), low, true))
                .thenWaitUntil(() -> helper.assertTrue(!level.getBlockState(gen).getValue(OxygenGeneratorBlock.SEALED), "leaks with the door open"))
                .thenExecute(() -> door.setOpen(null, level, level.getBlockState(low), low, false))
                .thenWaitUntil(() -> helper.assertTrue(level.getBlockState(gen).getValue(OxygenGeneratorBlock.SEALED), "sealed again"))
                .thenExecute(() -> {
                    level.setBlock(low, Blocks.IRON_DOOR.defaultBlockState().setValue(DoorBlock.FACING, Direction.EAST), 18);
                    level.setBlock(up, Blocks.IRON_DOOR.defaultBlockState().setValue(DoorBlock.FACING, Direction.EAST).setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER), 18);
                })
                .thenWaitUntil(() -> helper.assertTrue(!level.getBlockState(gen).getValue(OxygenGeneratorBlock.SEALED), "an iron door leaks"))
                .thenSucceed();
    }

    /** The hull plate is as strong as iron at about a quarter of its mass; the titanium block weighs what titanium does. */
    private static void titaniumMass(GameTestHelper helper) {
        BlockState hull = Content.TITANIUM_HULL.get().defaultBlockState(), iron = Blocks.IRON_BLOCK.defaultBlockState();
        double ratio = de.spacers.ship.ShipPhysics.density(hull) / de.spacers.ship.ShipPhysics.density(iron);
        helper.assertTrue(ratio > 0.2 && ratio < 0.3, "hull/iron mass " + ratio);
        helper.assertTrue(hull.getBlock().defaultDestroyTime() == iron.getBlock().defaultDestroyTime()
                && hull.getBlock().getExplosionResistance() == iron.getBlock().getExplosionResistance(), "hull as strong as iron");
        helper.assertTrue(de.spacers.ship.ShipPhysics.density(Content.TITANIUM_BLOCK.get().defaultBlockState()) == 4500, "titanium block 4.5 t");
        for (var b : net.minecraft.core.registries.BuiltInRegistries.BLOCK) // an engine forgotten in the table would weigh as much as a block of steel
            helper.assertFalse(b instanceof de.spacers.ship.EngineBlock && de.spacers.ship.ShipPhysics.density(b.defaultBlockState()) > 2_000, "no engine over 2 t: " + b);
        helper.succeed();
    }

    /** A survival player mining an eater's ore makes the eater nearby go for them. */
    private static void eaterAnger(GameTestHelper helper, net.minecraft.world.entity.EntityType<? extends MercuryMob.Eater> type, Block ore) {
        MercuryMob.Eater eater = helper.spawnWithNoFreeWill(type, 5, 1, 1);
        // a fake player: the mock player of GameTests has no channel for our payloads
        ServerPlayer player = Platform.get().fakePlayer(helper.getLevel());
        player.setGameMode(GameType.SURVIVAL);
        player.setPos(helper.absoluteVec(new net.minecraft.world.phys.Vec3(1.5, 1, 1.5)));
        BlockPos at = helper.absolutePos(new BlockPos(1, 1, 3));
        helper.getLevel().setBlockAndUpdate(at, ore.defaultBlockState());
        helper.assertTrue(player.gameMode.destroyBlock(at), "the player mines the ore");
        helper.assertTrue(eater.getLastHurtByMob() == player, "the eater is angry at the player");
        helper.succeed();
    }

    /** CROWD_MAX hoppers and rollers together crowd their surroundings, one less does not. */
    private static void phobosCrowd(GameTestHelper helper) {
        BlockPos pos = helper.absolutePos(new BlockPos(1, 1, 1));
        var mobs = new java.util.ArrayList<net.minecraft.world.entity.Mob>();
        for (int i = 0; i < de.spacers.mob.PhobosMob.CROWD_MAX; i++) {
            net.minecraft.world.entity.EntityType<? extends net.minecraft.world.entity.Mob> type = i % 2 == 0 ? Content.DUST_HOPPER.get() : Content.BOULDER_ROLLER.get();
            mobs.add(helper.spawnWithNoFreeWill(type, 1 + i, 1, 1));
        }
        helper.assertTrue(de.spacers.mob.PhobosMob.crowded(helper.getLevel(), pos), "CROWD_MAX mobs crowd");
        mobs.get(0).discard();
        helper.assertTrue(!de.spacers.mob.PhobosMob.crowded(helper.getLevel(), pos), "one less does not");
        helper.succeed();
    }

    /** The blueprint builds nothing without the blocks, then the whole electrolyzer from the inventory, which forms. */
    private static void blueprint(GameTestHelper helper) {
        var level = helper.getLevel();
        ServerPlayer player = Platform.get().fakePlayer(level);
        player.getInventory().clearContent();
        player.setYRot(0); // looking south: the machine faces north, towards the player
        BlockPos ground = helper.absolutePos(new BlockPos(2, 1, 1)), pos = ground; // clicked air: built right there
        // the empty test template is walled in by barriers: clear the machine's room
        ElectrolyzerBlockEntity.SHAPE.blocksAt(pos, Direction.NORTH).keySet().forEach(c -> level.setBlockAndUpdate(c, Blocks.AIR.defaultBlockState()));
        ItemStack plan = new ItemStack(Content.ELECTROLYZER_BLUEPRINT.get());
        player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, plan);
        java.util.function.Supplier<net.minecraft.world.InteractionResult> use = () -> plan.useOn(new net.minecraft.world.item.context.UseOnContext(
                level, player, net.minecraft.world.InteractionHand.MAIN_HAND, plan,
                new net.minecraft.world.phys.BlockHitResult(net.minecraft.world.phys.Vec3.atCenterOf(ground), Direction.UP, ground, false)));
        helper.assertTrue(use.get() == net.minecraft.world.InteractionResult.FAIL && level.getBlockState(pos).isAir(), "nothing built without blocks");
        ElectrolyzerBlockEntity.SHAPE.blocksAt(pos, Direction.NORTH).values()
                .forEach(s -> player.getInventory().add(new ItemStack(s.getBlock().asItem())));
        helper.assertTrue(use.get().consumesAction(), "built");
        for (int i = 0; i < player.getInventory().getContainerSize(); i++)
            helper.assertTrue(player.getInventory().getItem(i).isEmpty() || player.getInventory().getItem(i) == plan, "blocks used up");
        player.getInventory().clearContent();
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(level.getBlockState(pos).getValue(ElectrolyzerBlock.FORMED), "formed"))
                .thenSucceed();
    }

    /** A floor of 2r + 1 blocks each way round (0, 0, 0) of the test, air over it (the empty template is walled in by barriers). Returns the middle, on the floor. */
    private static Vec3 arena(GameTestHelper helper, int r, BlockState floor) {
        BlockPos mid = helper.absolutePos(BlockPos.ZERO);
        for (int x = mid.getX() - r >> 4; x <= mid.getX() + r >> 4; x++) // else mobs beyond the test's own chunks do not tick
            for (int z = mid.getZ() - r >> 4; z <= mid.getZ() + r >> 4; z++) helper.getLevel().setChunkForced(x, z, true);
        for (BlockPos p : BlockPos.betweenClosed(mid.offset(-r, -1, -r), mid.offset(r, 7, r)))
            helper.getLevel().setBlockAndUpdate(p, p.getY() >= mid.getY() ? Blocks.AIR.defaultBlockState() : floor);
        return Vec3.atBottomCenterOf(mid);
    }

    /** A sequence that starts once the corners of an {@link #arena} tick: its chunks load in the background while the test server races on. */
    private static net.minecraft.gametest.framework.GameTestSequence whenLoaded(GameTestHelper helper, Vec3 mid, int r) {
        return helper.startSequence().thenWaitUntil(() -> {
            for (int i = 0; i < 4; i++) helper.assertTrue(helper.getLevel().isPositionEntityTicking(BlockPos.containing(mid.add(i % 2 == 0 ? r : -r, 0, i < 2 ? r : -r))), "its chunks tick");
        });
    }

    private static <T extends net.minecraft.world.entity.Mob> T put(GameTestHelper helper, net.minecraft.world.entity.EntityType<T> type, Vec3 at) {
        T mob = type.create(helper.getLevel(), net.minecraft.world.entity.EntitySpawnReason.COMMAND);
        mob.snapTo(at.x, at.y, at.z, 0, 0);
        mob.setPersistenceRequired();
        helper.getLevel().addFreshEntity(mob);
        return mob;
    }

    /** Changes one number in what an entity saves, like /data merge. */
    private static void edit(net.minecraft.world.entity.Entity e, String key, int value) {
        var out = net.minecraft.world.level.storage.TagValueOutput.createWithContext(ProblemReporter.DISCARDING, e.registryAccess());
        e.saveWithoutId(out);
        out.putInt(key, value);
        e.load(TagValueInput.create(ProblemReporter.DISCARDING, e.registryAccess(), out.buildResult()));
    }

    /** A cow that does not move, with a hundred lives. */
    private static net.minecraft.world.entity.LivingEntity prey(GameTestHelper helper, Vec3 at) {
        var cow = put(helper, net.minecraft.world.entity.EntityTypes.COW, at);
        cow.setNoAi(true);
        cow.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH).setBaseValue(100);
        cow.setHealth(100);
        return cow;
    }

    /** What the loader keeps with a player for us, bottles and our own data, is there again after saving and loading. */
    private static void playerSaves(GameTestHelper helper) {
        var level = helper.getLevel();
        ServerPlayer player = Platform.get().fakePlayer(level), again = Platform.get().fakePlayer(level);
        var bottle = new ItemStack(Content.OXYGEN_TANK.get());
        bottle.set(Content.OXYGEN.get(), 123);
        de.spacers.life.TankSlots.of(player).setItem(1, bottle);
        Platform.get().syncTanks(player);
        Platform.get().savedData(player).putInt("spacers_test", 7);
        var out = net.minecraft.world.level.storage.TagValueOutput.createWithContext(ProblemReporter.DISCARDING, level.registryAccess());
        player.saveWithoutId(out);
        again.load(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), out.buildResult()));
        var slots = de.spacers.life.TankSlots.of(again);
        helper.assertTrue(slots.getItem(1).getOrDefault(Content.OXYGEN.get(), 0) == 123 && slots.getItem(0).isEmpty(), "the bottle: " + slots.getItem(1));
        helper.assertTrue(Platform.get().savedData(again).getIntOr("spacers_test", 0) == 7, "our own data");
        helper.succeed();
    }

    /** Whoever looks for entities finds a creature's parts, clients name them by their id, and a sword that hits one wears out; gone with the creature. */
    private static void partLookup(GameTestHelper helper) {
        Vec3 mid = arena(helper, 8, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var walker = put(helper, Content.NEEDLE_WALKER.get(), mid);
        var parts = walker.getParts();
        var type = net.minecraft.world.level.entity.EntityTypeTest.<net.minecraft.world.entity.Entity, BodyPart>forClass(BodyPart.class);
        var box = new net.minecraft.world.phys.AABB(mid, mid).inflate(8);
        java.util.function.IntSupplier found = () -> level.getEntities((net.minecraft.world.entity.Entity) null, box, e -> e instanceof BodyPart).size();
        ServerPlayer player = Platform.get().fakePlayer(level);
        player.setGameMode(GameType.SURVIVAL);
        player.setPos(mid.add(4, 0, 0));
        ItemStack sword = new ItemStack(net.minecraft.world.item.Items.IRON_SWORD);
        player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, sword);
        whenLoaded(helper, mid, 8).thenIdle(5).thenExecute(() -> {
            helper.assertTrue(found.getAsInt() == parts.length && level.getEntities(type, box, e -> true).size() == parts.length && level.hasEntities(type, box, e -> true),
                    "found " + found.getAsInt());
            helper.assertTrue(level.getEntities(walker, box, e -> e instanceof BodyPart).isEmpty(), "its own parts are not in its way");
            helper.assertTrue(level.getEntities(type, box.move(0, 40, 0), e -> true).isEmpty(), "only those in the box");
            for (int i = 0; i < parts.length; i++)
                helper.assertTrue(parts[i].getId() == walker.getId() + i + 1 && level.getEntityOrPart(parts[i].getId()) == parts[i], "part " + i + " by its id");
            player.attack(level.getEntityOrPart(parts[1].getId()));
            helper.assertTrue(walker.state() != IoMob.NeedleWalker.STILL && walker.getHealth() < walker.getMaxHealth(), "the blow reaches the walker");
            helper.assertTrue(sword.getDamageValue() == 1, "the sword wears out: " + sword.getDamageValue());
            walker.discard();
            helper.assertTrue(found.getAsInt() == 0 && level.getEntityOrPart(parts[1].getId()) == null, "gone with the walker");
        }).thenSucceed();
    }

    /** A needle takes little to the walker's life, but broken it brings it down on its side: the core lies where it can be reached, then it gets up. */
    private static void needleWalker(GameTestHelper helper) {
        Vec3 mid = arena(helper, 8, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var walker = put(helper, Content.NEEDLE_WALKER.get(), mid);
        var hand = prey(helper, mid.add(7, 0, 0));
        var parts = walker.getParts();
        var blow = level.damageSources().mobAttack(hand);
        helper.runAfterDelay(5, () -> {
            helper.assertTrue(walker.state() == IoMob.NeedleWalker.STILL && !parts[3].isPickable(), "still, a group of rocks");
            parts[1].hurtServer(level, blow, 7);
            helper.assertTrue(walker.state() == IoMob.NeedleWalker.WALK, "wakes when hit");
            helper.assertTrue(parts[3].getY() - walker.getY() > 4.62, "the core hangs out of reach");
        });
        helper.runAfterDelay(20, () -> {
            parts[1].hurtServer(level, blow, 7);
            helper.assertTrue(walker.state() == IoMob.NeedleWalker.FALL && walker.needle() == 1, "topples without its needle");
            helper.assertTrue(walker.getHealth() > 42, "needles are numb: " + walker.getHealth());
        });
        helper.runAfterDelay(40, () -> {
            Vec3 core = parts[3].position().subtract(walker.position());
            helper.assertTrue(core.y < 0.5 && core.horizontalDistance() > 3.5, "the core on the ground: " + core);
            float before = walker.getHealth();
            parts[3].hurtServer(level, blow, 7);
            helper.assertTrue(before - walker.getHealth() > 6, "the core feels it");
            helper.assertFalse(parts[2].hurtServer(level, blow, 20), "lying down its needles cannot break");
        });
        helper.runAfterDelay(185, () -> {
            helper.assertTrue(walker.state() == IoMob.NeedleWalker.WALK || walker.state() == IoMob.NeedleWalker.STAB, "stands again: " + walker.state());
            helper.succeed();
        });
    }

    /** Folded until it has a target, then it comes, hangs on and burns; a blow knocks it off, and cold it shatters at one. */
    private static void emberStar(GameTestHelper helper) {
        Vec3 mid = arena(helper, 8, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var star = put(helper, Content.EMBER_STAR.get(), mid);
        var cow = prey(helper, mid.add(4, 0, 0));
        helper.runAfterDelay(10, () -> {
            helper.assertTrue(star.state() == IoMob.EmberStar.LUMP, "a lump");
            star.setTarget(cow);
        });
        helper.startSequence().thenIdle(12)
                .thenWaitUntil(() -> helper.assertTrue(star.host() == cow && cow.isOnFire(), "hangs on its burning prey"))
                .thenExecuteAfter(5, () -> {
                    helper.assertTrue(star.position().subtract(cow.position()).horizontalDistance() < 1.2, "sits on it");
                    star.hurtServer(level, level.damageSources().mobAttack(cow), 1);
                    helper.assertTrue(star.host() == null, "knocked off");
                    edit(star, "Heat", 1);
                })
                .thenWaitUntil(() -> helper.assertTrue(star.state() == IoMob.EmberStar.STONE, "goes cold"))
                .thenExecuteAfter(12, () -> {
                    star.hurtServer(level, level.damageSources().mobAttack(cow), 1);
                    helper.assertFalse(star.isAlive(), "shatters");
                })
                .thenSucceed();
    }

    /** It rolls down what stands in its way; when its prey steps aside it runs out and lies flat for a while. */
    private static void cinderHoop(GameTestHelper helper) {
        Vec3 mid = arena(helper, 14, Blocks.STONE.defaultBlockState());
        var hoop = put(helper, Content.CINDER_HOOP.get(), mid.add(-8, 0, 0));
        var cow = prey(helper, mid);
        whenLoaded(helper, mid, 14)
                .thenIdle(5)
                .thenExecute(() -> hoop.setTarget(cow))
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() < 95 && hoop.state() == IoMob.CinderHoop.ROLL, "rolls over it and on"))
                .thenExecute(() -> {
                    cow.setPos(mid.add(4, 0, 0));
                    hoop.snapTo(mid.x - 8, mid.y, mid.z, 0, 0);
                    hoop.setTarget(cow);
                })
                .thenWaitUntil(() -> helper.assertTrue(hoop.state() == IoMob.CinderHoop.CHARGE && hoop.getX() > mid.x - 4, "comes again"))
                .thenExecute(() -> cow.setPos(mid.add(4, 0, 5)))
                .thenWaitUntil(() -> helper.assertTrue(hoop.state() == IoMob.CinderHoop.FLAT && hoop.getBbHeight() < 1, "flat on its side"))
                .thenIdle(62)
                .thenWaitUntil(() -> helper.assertTrue(hoop.state() == IoMob.CinderHoop.ROLL || hoop.state() == IoMob.CinderHoop.CHARGE, "up again"))
                .thenSucceed();
    }

    /** It floats over the lava, carries only who has fed it, and hungry goes under with its rider. */
    private static void crustRaft(GameTestHelper helper) {
        Vec3 mid = arena(helper, 6, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        BlockPos at = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-4, -1, -4), at.offset(4, -1, 4))) level.setBlock(p, Blocks.LAVA.defaultBlockState(), Block.UPDATE_CLIENTS);
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-5, -2, -5), at.offset(5, -2, 5))) level.setBlock(p, Blocks.STONE.defaultBlockState(), Block.UPDATE_CLIENTS);
        var raft = put(helper, Content.CRUST_RAFT.get(), mid.add(0, 0.5, 0));
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setPos(mid.add(0, 0.4, 0));
        var main = net.minecraft.world.InteractionHand.MAIN_HAND;
        helper.startSequence().thenIdle(40).thenExecute(() -> {
            helper.assertTrue(Math.abs(raft.getY() - mid.y - 0.02) < 0.03, "just clear of the lava: " + (raft.getY() - mid.y));
            helper.assertFalse(raft.isInLava(), "not in it");
            raft.interact(player, main, Vec3.ZERO);
            helper.assertFalse(raft.isVehicle(), "hungry it carries nobody");
            player.setItemInHand(main, new ItemStack(Content.SULFUR.get()));
            raft.interact(player, main, Vec3.ZERO);
            helper.assertTrue(player.getItemInHand(main).isEmpty(), "eats sulphur");
            raft.interact(player, main, Vec3.ZERO);
            helper.assertTrue(raft.getFirstPassenger() == player, "carries who fed it");
            raft.positionRider(player);
            helper.assertTrue(player.getY() > mid.y + 0.3 && !player.isInLava(), "the rider stands clear of the lava");
            edit(raft, "Food", 30);
        }).thenIdle(20).thenExecute(() -> helper.assertTrue(raft.isVehicle(), "it warns first"))
                .thenWaitUntil(() -> helper.assertFalse(raft.isVehicle(), "goes under"))
                .thenSucceed();
    }

    /**
     * The listening post's winch hangs a cage in its shaft; a call post fetches it only with power, and boards it once it is there. A compass
     * put on the direction finder points to the post it is set to, on that post's moon.
     */
    private static void winch(GameTestHelper helper) {
        var level = helper.getLevel();
        BlockPos shaft = BlockPos.containing(arena(helper, 6, Blocks.STONE.defaultBlockState())).above(9), call = shaft.offset(3, -6, -1), finder = shaft.offset(-4, 0, 0);
        BlockPos winch = shaft.offset(de.spacers.world.ListeningPostLayout.WINCH_X, 0, de.spacers.world.ListeningPostLayout.WINCH_Z);
        level.setBlockAndUpdate(winch, Content.WINCH.get().defaultBlockState());
        level.setBlockAndUpdate(call, Content.WINCH_CALL.get().defaultBlockState());
        level.setBlockAndUpdate(finder, Content.DIRECTION_FINDER.get().defaultBlockState());
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setPos(Vec3.atBottomCenterOf(call.west()));
        java.util.function.Supplier<java.util.List<de.spacers.world.WinchCage>> cages = () -> level.getEntitiesOfClass(de.spacers.world.WinchCage.class, new net.minecraft.world.phys.AABB(shaft).inflate(1, 12, 1));
        java.util.function.Consumer<BlockPos> click = pos -> level.getBlockState(pos).useWithoutItem(level, player, new net.minecraft.world.phys.BlockHitResult(Vec3.atCenterOf(pos), Direction.WEST, pos, false));
        java.util.function.Consumer<BlockPos> charge = pos -> ((de.spacers.world.StationMachineBlockEntity) level.getBlockEntity(pos)).energy.set(20_000);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(cages.get().size() == 1, "one cage"))
                .thenExecute(() -> click.accept(call)).thenIdle(20)
                .thenExecute(() -> {
                    helper.assertTrue(cages.get().getFirst().getY() == shaft.getY(), "no power, no ride");
                    charge.accept(winch);
                    click.accept(call);
                })
                .thenWaitUntil(() -> helper.assertTrue(cages.get().getFirst().getY() == call.getY(), "comes to the call post: " + (cages.get().getFirst().getY() - call.getY())))
                .thenExecute(() -> {
                    click.accept(call);
                    helper.assertTrue(player.getVehicle() == cages.get().getFirst(), "boards");
                    player.stopRiding();
                    charge.accept(finder);
                    var compass = new ItemStack(net.minecraft.world.item.Items.COMPASS);
                    level.getBlockState(finder).useItemOn(compass, level, player, net.minecraft.world.InteractionHand.MAIN_HAND,
                            new net.minecraft.world.phys.BlockHitResult(Vec3.atCenterOf(finder), Direction.UP, finder, false));
                    var set = player.getInventory().getItem(0).get(net.minecraft.core.component.DataComponents.LODESTONE_TRACKER);
                    helper.assertTrue(compass.isEmpty() && set != null && !set.tracked() && set.target().orElseThrow().dimension().identifier().getPath().equals("callisto"), "compass set: " + set);
                    cages.get().getFirst().discard();
                    level.removeBlock(winch, false);
                })
                .thenSucceed();
    }

    /** Between two walls it spans itself, a cow that falls in lands on it unhurt, and a slime ball sends her up over the walls. */
    private static void riftSpanner(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        BlockPos at = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-9, 0, -4), at.offset(9, 26, 4)))
            level.setBlock(p, Math.abs(p.getX() - at.getX()) >= 7 && p.getY() < at.getY() + 11 ? Blocks.STONE.defaultBlockState() : Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
        var spanner = put(helper, Content.RIFT_SPANNER.get(), mid.add(2, 4, 0));
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setPos(mid);
        var cow = new net.minecraft.world.entity.Entity[1];
        helper.startSequence().thenWaitUntil(() -> helper.assertTrue(spanner.width() > 0, "hangs itself up")).thenExecute(() -> {
            helper.assertTrue(Math.abs(spanner.width() - 13) < 1 && Math.abs(spanner.getX() - mid.x) < 0.5, "from wall to wall, its knot in the middle: " + spanner.width());
            helper.assertTrue(spanner.getParts()[4].canBeCollidedWith(player), "bears whoever was on it when it was loaded, from the first tick on");
            cow[0] = put(helper, net.minecraft.world.entity.EntityTypes.COW, mid.add(3, 18, 0));
        }).thenIdle(80).thenExecute(() -> {
            var c = (net.minecraft.world.entity.LivingEntity) cow[0];
            helper.assertTrue(c.getY() > mid.y + 3.9 && c.getY() < mid.y + 6 && c.getHealth() == c.getMaxHealth(), "caught softly at " + (c.getY() - mid.y) + ", health " + c.getHealth());
            player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new ItemStack(net.minecraft.world.item.Items.SLIME_BALL));
            spanner.getParts()[2].interact(player, net.minecraft.world.InteractionHand.MAIN_HAND, Vec3.ZERO);
            helper.assertTrue(player.getMainHandItem().isEmpty(), "takes the slime ball");
        }).thenWaitUntil(() -> helper.assertTrue(cow[0].getY() > mid.y + 11.5, "over the rim: " + (cow[0].getY() - mid.y)))
                .thenSucceed();
    }

    /** A hard blow scatters it, bare it takes double, then it gathers itself; iron thrown down is ground away. */
    private static void filingSwarm(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var swarm = put(helper, Content.FILING_SWARM.get(), mid);
        var blow = level.damageSources().generic();
        helper.startSequence().thenIdle(5).thenExecute(() -> {
            helper.assertTrue(swarm.state() == GanymedeMob.FilingSwarm.HEAP, "a heap");
            swarm.hurtServer(level, blow, 3);
            helper.assertTrue(swarm.state() == GanymedeMob.FilingSwarm.HEAP && swarm.getHealth() == 29, "a light blow does not scatter it");
        }).thenIdle(20).thenExecute(() -> {
            swarm.hurtServer(level, blow, 6);
            helper.assertTrue(swarm.state() == GanymedeMob.FilingSwarm.BURST && swarm.getHealth() == 23, "scattered");
        }).thenIdle(20).thenExecute(() -> {
            swarm.hurtServer(level, blow, 4);
            helper.assertTrue(swarm.getHealth() == 15, "bare it takes double: " + swarm.getHealth());
        }).thenWaitUntil(() -> helper.assertTrue(swarm.state() == GanymedeMob.FilingSwarm.HOVER, "gathers itself"))
                .thenExecute(() -> level.addFreshEntity(new net.minecraft.world.entity.item.ItemEntity(level, mid.x + 5, mid.y + 0.5, mid.z + 2, new ItemStack(net.minecraft.world.item.Items.IRON_INGOT), 0, 0, 0)))
                .thenIdle(5)
                .thenWaitUntil(() -> helper.assertTrue(level.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, swarm.getBoundingBox().inflate(20)).isEmpty(), "eats the iron"))
                .thenWaitUntil(() -> helper.assertTrue(swarm.state() == GanymedeMob.FilingSwarm.HEAP, "lies down again"))
                .thenSucceed();
    }

    /** From behind its ice turns most of a blow aside; it comes, rears up and slams down, and while it rears its front is soft. */
    private static void tippingSlab(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var slab = put(helper, Content.TIPPING_SLAB.get(), mid.add(-3, 0, 0));
        var cow = prey(helper, mid.add(3, 0, 0));
        var blow = level.damageSources().mobAttack(cow);
        helper.startSequence().thenIdle(5).thenExecute(() -> {
            helper.assertTrue(slab.state() == GanymedeMob.TippingSlab.LIE && slab.getParts()[4].canBeCollidedWith(cow), "a slab one can stand on");
            slab.getParts()[4].hurtServer(level, blow, 10);
            helper.assertTrue(slab.getHealth() > 43, "armoured: " + slab.getHealth());
            helper.assertTrue(slab.state() == GanymedeMob.TippingSlab.WALK, "wakes");
        }).thenWaitUntil(() -> helper.assertTrue(slab.state() == GanymedeMob.TippingSlab.SLAM, "rears up"))
                .thenExecute(() -> {
                    float before = slab.getHealth();
                    slab.hurtServer(level, blow, 10);
                    helper.assertTrue(before - slab.getHealth() == 10, "soft from the front: " + (before - slab.getHealth()));
                })
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() <= 91, "slams down on her"))
                .thenSucceed();
    }

    /** Beaten nearly dead the stone tears loose and carries who did it up and away, sets them down and is spent. */
    private static void lightKite(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        BlockPos at = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-9, 0, -9), at.offset(9, 24, 9))) // a shaft, else it drifts seventy blocks, out of the chunks that tick
            level.setBlock(p, Math.max(Math.abs(p.getX() - at.getX()), Math.abs(p.getZ() - at.getZ())) == 9 ? Blocks.BARRIER.defaultBlockState() : Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
        var kite = put(helper, Content.LIGHT_KITE.get(), mid);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setPos(mid.add(2, 0, 0));
        helper.startSequence().thenIdle(5).thenExecute(() -> {
            kite.hurtServer(level, level.damageSources().playerAttack(player), 50);
            helper.assertTrue(kite.isAlive() && kite.state() == GanymedeMob.LightKite.ADRIFT, "not dead but loose: " + kite.getHealth());
            helper.assertTrue(player.getVehicle() == kite, "carries the player");
        }).thenWaitUntil(() -> helper.assertTrue(kite.getY() > mid.y + 8, "rises"))
                .thenWaitUntil(() -> helper.assertTrue(!kite.isAlive() && !player.isPassenger(), "sets them down and is spent"))
                .thenSucceed();
    }

    /** A wild one sails off by itself and carries nobody; won over with sugar it does, and folds its sail once its rider is off. */
    private static void duneSkiff(GameTestHelper helper) {
        Vec3 mid = arena(helper, 14, Blocks.SAND.defaultBlockState());
        var skiff = put(helper, Content.DUNE_SKIFF.get(), mid);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        var main = net.minecraft.world.InteractionHand.MAIN_HAND;
        whenLoaded(helper, mid, 14)
                .thenWaitUntil(() -> helper.assertTrue(skiff.position().subtract(mid).horizontalDistance() > 3 && !skiff.asleep(), "sails"))
                .thenExecute(() -> {
                    skiff.interact(player, main, Vec3.ZERO);
                    helper.assertFalse(skiff.isVehicle(), "wild it carries nobody");
                    for (int i = 0; i < 60; i++) {
                        player.setItemInHand(main, new ItemStack(net.minecraft.world.item.Items.SUGAR));
                        skiff.interact(player, main, Vec3.ZERO);
                    }
                    player.stopRiding();
                    player.setItemInHand(main, ItemStack.EMPTY);
                    skiff.interact(player, main, Vec3.ZERO);
                    helper.assertTrue(skiff.getFirstPassenger() == player, "tame it does");
                })
                .thenIdle(5)
                .thenExecute(() -> {
                    helper.assertFalse(skiff.asleep(), "awake under its rider");
                    player.stopRiding();
                })
                .thenWaitUntil(() -> helper.assertTrue(skiff.asleep() && skiff.getDeltaMovement().horizontalDistance() < 0.01, "lies still, asleep"))
                .thenSucceed();
    }

    /** It comes down on its prey and cuts it; if that has gone it sticks in the ground, takes double, and gets up again. */
    private static void samara(GameTestHelper helper) {
        Vec3 mid = arena(helper, 8, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var seed = put(helper, Content.SAMARA.get(), mid.add(3, 5, 0));
        var cow = prey(helper, mid);
        whenLoaded(helper, mid, 8)
                .thenExecute(() -> seed.setTarget(cow))
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() < 95 && seed.state() == TitanMob.Samara.RISE, "cuts its prey"))
                .thenWaitUntil(() -> helper.assertTrue(seed.state() == TitanMob.Samara.DIVE && seed.distanceTo(cow) < 4.5, "comes again, too near to turn"))
                .thenExecute(() -> cow.setPos(mid.add(7, 0, 7)))
                .thenWaitUntil(() -> helper.assertTrue(seed.state() == TitanMob.Samara.STUCK, "sticks in the ground"))
                .thenExecute(() -> {
                    float before = seed.getHealth();
                    seed.hurtServer(level, level.damageSources().mobAttack(cow), 4);
                    helper.assertTrue(Math.abs(before - seed.getHealth() - 8) < 0.01, "takes double, not " + (before - seed.getHealth()));
                })
                .thenWaitUntil(() -> helper.assertTrue(seed.state() == TitanMob.Samara.RISE, "gets free"))
                .thenSucceed();
    }

    /** Whoever walks into a string on the bottom is hauled up to the mouth and bitten; striking it they land on its back. */
    private static void magicIsland(GameTestHelper helper) {
        Vec3 mid = arena(helper, 7, Blocks.GLASS.defaultBlockState());
        var level = helper.getLevel();
        BlockPos at = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-6, 0, -6), at.offset(6, 6, 6)))
            level.setBlock(p, (Math.max(Math.abs(p.getX() - at.getX()), Math.abs(p.getZ() - at.getZ())) == 6 ? Blocks.GLASS : Content.METHANE_BLOCK.get()).defaultBlockState(), Block.UPDATE_CLIENTS);
        var island = put(helper, Content.MAGIC_ISLAND.get(), mid.add(0, 7, 0));
        var pig = put(helper, net.minecraft.world.entity.EntityTypes.PIG, mid.add(4, 0, 4));
        pig.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED).setBaseValue(0);
        whenLoaded(helper, mid, 7).thenIdle(30)
                .thenExecute(() -> {
                    helper.assertTrue(Math.abs(island.getY() - mid.y - 6.77) < 0.1, "floats at " + (island.getY() - mid.y));
                    Vec3 rim = TitanMob.MagicIsland.rim(2);
                    pig.setPos(island.getX() + rim.x, mid.y, island.getZ() + rim.z);
                })
                .thenWaitUntil(() -> helper.assertTrue(island.state() == TitanMob.MagicIsland.FEED, "catches it"))
                .thenWaitUntil(() -> helper.assertTrue(pig.getY() > mid.y + 4 && pig.getHealth() < pig.getMaxHealth(), "hauls it up and bites"))
                .thenExecute(() -> island.hurtServer(level, level.damageSources().mobAttack(pig), 1))
                .thenWaitUntil(() -> helper.assertTrue(pig.onGround() && pig.getY() > island.getY() + 0.8 && island.state() == TitanMob.MagicIsland.FLOAT, "sits on its back: " + pig.position().subtract(island.position()) + " " + pig.getHealth() + " " + island.state()))
                .thenSucceed();
    }

    /** The shroud hangs still until it is struck, wraps itself round its prey and squeezes; turning round fast shakes it off, and so does a blow. */
    private static void shroud(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var cow = prey(helper, mid.add(3, 0, 0));
        var shroud = put(helper, Content.SHROUD.get(), mid.add(-4, 1, 0));
        shroud.hang(-90);
        var blow = level.damageSources().mobAttack(cow);
        boolean[] turns = {false};
        helper.onEachTick(() -> {
            if (turns[0]) cow.setYRot(cow.getYRot() + 50);
        });
        whenLoaded(helper, mid, 9).thenIdle(30).thenExecute(() -> {
                    helper.assertTrue(shroud.state() == de.spacers.mob.NeptuneMob.Shroud.HANGS && shroud.position().distanceTo(mid.add(-4, 1, 0)) < 0.01, "hangs still");
                    shroud.hurtServer(level, blow, 1);
                })
                .thenWaitUntil(() -> helper.assertTrue(shroud.state() == de.spacers.mob.NeptuneMob.Shroud.WRAPS && shroud.host() == cow, "wrapped round her"))
                .thenIdle(45)
                .thenExecute(() -> {
                    helper.assertTrue(cow.getHealth() <= 94 && cow.getHealth() > 80, "squeezed: " + cow.getHealth());
                    turns[0] = true;
                })
                .thenWaitUntil(() -> helper.assertTrue(shroud.host() == null, "shaken off"))
                .thenExecute(() -> turns[0] = false)
                .thenWaitUntil(() -> helper.assertTrue(shroud.host() == cow, "comes back"))
                .thenExecute(() -> shroud.hurtServer(level, blow, 6))
                .thenIdle(2)
                .thenExecute(() -> {
                    helper.assertTrue(shroud.host() == null && cow.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.JUMP_STRENGTH) == null
                            || cow.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.JUMP_STRENGTH).getModifiers().isEmpty(), "struck down");
                    shroud.discard();
                })
                .thenSucceed();
    }

    /** The siren only takes who comes close, draws them down and lets go when struck. */
    private static void siren(GameTestHelper helper) {
        Vec3 mid = arena(helper, 12, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var siren = put(helper, Content.SIREN.get(), mid.add(-6, 2, 0));
        var cow = prey(helper, mid.add(4, 3, 0));
        cow.setNoGravity(true);
        var blow = level.damageSources().mobAttack(cow);
        whenLoaded(helper, mid, 12).thenIdle(5).thenExecute(() -> siren.setTarget(cow)).thenIdle(60)
                .thenExecute(() -> {
                    helper.assertTrue(siren.state() == de.spacers.mob.NeptuneMob.Siren.LURES && siren.lit(), "only waits");
                    cow.setPos(siren.position().add(3, 0, 0));
                })
                .thenWaitUntil(() -> helper.assertTrue(siren.state() == de.spacers.mob.NeptuneMob.Siren.GRABS && siren.host() == cow && !siren.lit(), "has her"))
                .thenIdle(45)
                .thenExecute(() -> {
                    helper.assertTrue(cow.getHealth() == 95 && cow.getDeltaMovement().y < -0.1, "hurt and drawn down: " + cow.getHealth() + " " + cow.getDeltaMovement());
                    siren.hurtServer(level, blow, 10);
                })
                .thenIdle(3)
                .thenExecute(() -> {
                    helper.assertTrue(siren.host() == null && siren.state() == de.spacers.mob.NeptuneMob.Siren.LURES, "lets go");
                    siren.discard();
                })
                .thenSucceed();
    }

    /** The borer minds nobody until it is struck; then it comes, bores into whoever did it and throws them up; it bores nothing where no ice has grown. */
    private static void iceBorer(GameTestHelper helper) {
        Vec3 mid = arena(helper, 12, Content.HOT_ICE.get().defaultBlockState());
        var level = helper.getLevel();
        var borer = put(helper, Content.ICE_BORER.get(), mid.add(-7, 1, 0));
        var cow = prey(helper, mid.add(5, 0, 0));
        whenLoaded(helper, mid, 12).thenIdle(60).thenExecute(() -> {
                    helper.assertTrue(borer.state() == de.spacers.mob.NeptuneMob.IceBorer.CALM && cow.getHealth() == 100, "calm");
                    borer.hurtServer(level, level.damageSources().mobAttack(cow), 1);
                })
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() <= 92, "bored into: " + cow.getHealth()))
                .thenExecute(() -> {
                    helper.assertTrue(cow.getDeltaMovement().y > 0.2, "thrown up: " + cow.getDeltaMovement());
                    for (BlockPos p : BlockPos.betweenClosed(BlockPos.containing(mid).offset(-12, -1, -12), BlockPos.containing(mid).offset(12, -1, 12))) helper.assertTrue(level.getBlockState(p).is(Content.HOT_ICE.get()), "the ice somebody laid stays");
                    borer.discard();
                })
                .thenSucceed();
    }

    /** Glow ink tames the hippocamp sooner or later, then it carries a rider and stays. */
    private static void hippocamp(GameTestHelper helper) {
        Vec3 mid = arena(helper, 6, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var horse = put(helper, Content.HIPPOCAMP.get(), mid);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setPos(mid.add(2, 0, 0));
        var hand = net.minecraft.world.InteractionHand.MAIN_HAND;
        helper.assertFalse(horse.interact(player, hand, Vec3.ZERO).consumesAction() && player.isPassenger(), "wild it carries nobody");
        player.setItemInHand(hand, new ItemStack(net.minecraft.world.item.Items.GLOW_INK_SAC, 64));
        for (int i = 0; i < 60 && !horse.isTame(); i++) horse.interact(player, hand, Vec3.ZERO);
        helper.assertTrue(horse.isTame() && player.getItemInHand(hand).getCount() < 64, "tame");
        player.setItemInHand(hand, ItemStack.EMPTY);
        horse.interact(player, hand, Vec3.ZERO);
        helper.assertTrue(player.getVehicle() == horse && horse.getControllingPassenger() == player, "carries them");
        player.stopRiding();
        var out = net.minecraft.world.level.storage.TagValueOutput.createWithContext(ProblemReporter.DISCARDING, level.registryAccess());
        horse.saveWithoutId(out);
        var copy = Content.HIPPOCAMP.get().create(level, net.minecraft.world.entity.EntitySpawnReason.COMMAND);
        copy.load(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), out.buildResult()));
        helper.assertTrue(copy.isTame() && copy.requiresCustomPersistence(), "still tame after loading");
        horse.discard();
        helper.succeed();
    }

    /** Folded nothing gets at the crane; over its prey it hangs still, unfolds, cuts, climbs and folds up again. */
    private static void foldCrane(GameTestHelper helper) {
        Vec3 mid = arena(helper, 12, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var cow = prey(helper, mid);
        var crane = put(helper, Content.FOLD_CRANE.get(), mid.add(4, 22, 0));
        whenLoaded(helper, mid, 12)
                .thenExecute(() -> crane.setTarget(cow))
                .thenWaitUntil(() -> helper.assertTrue(crane.getY() < mid.y + 14 && crane.getDeltaMovement().y == 0, "hangs still over its prey"))
                .thenExecute(() -> {
                    crane.hurtServer(level, level.damageSources().mobAttack(cow), 10);
                    helper.assertTrue(crane.getHealth() == 24, "nothing gets at a diamond");
                })
                .thenWaitUntil(() -> helper.assertTrue(crane.state() == de.spacers.mob.UranusMob.FoldCrane.FLIES, "unfolds"))
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() < 95, "cuts its prey"))
                .thenExecute(() -> {
                    crane.hurtServer(level, level.damageSources().mobAttack(cow), 5);
                    helper.assertTrue(crane.getHealth() == 19, "open it can be hurt");
                })
                .thenWaitUntil(() -> helper.assertTrue(crane.state() == de.spacers.mob.UranusMob.FoldCrane.FOLDED, "folds up"))
                .thenExecute(crane::discard)
                .thenSucceed();
    }

    /** The mirror image goes along, then stays behind, takes whoever stands still by the feet, lets go when its hands are hit, and flaps about out of the ice. */
    private static void mirrorImage(GameTestHelper helper) {
        Vec3 mid = arena(helper, 10, Content.BLACK_ICE.get().defaultBlockState());
        var level = helper.getLevel();
        var cow = prey(helper, mid);
        var image = put(helper, Content.MIRROR_IMAGE.get(), mid.add(6, 0, 0));
        whenLoaded(helper, mid, 10)
                .thenExecute(() -> image.echo(cow))
                .thenIdle(2)
                .thenExecute(() -> {
                    helper.assertTrue(image.position().distanceTo(cow.position()) < 0.1, "under its feet");
                    cow.setPos(mid.add(3, 0, 3));
                })
                .thenIdle(2)
                .thenExecute(() -> {
                    helper.assertTrue(image.position().distanceTo(cow.position()) < 0.1, "goes along");
                    image.hurtServer(level, level.damageSources().mobAttack(cow), 10);
                    helper.assertTrue(image.getHealth() == 30, "nothing to hit in the ice");
                    cow.setPos(mid.add(3, 5, 3)); // off the ice for too long
                })
                .thenWaitUntil(() -> helper.assertTrue(image.state() == de.spacers.mob.UranusMob.MirrorImage.HUNTS, "goes its own way"))
                .thenExecute(() -> cow.setPos(mid.add(-3, 0, -3)))
                .thenWaitUntil(() -> helper.assertTrue(image.state() == de.spacers.mob.UranusMob.MirrorImage.GRABS && cow.getHealth() < 93, "takes it by the feet and holds on"))
                .thenExecute(() -> image.hurtServer(level, level.damageSources().mobAttack(cow), 6))
                .thenWaitUntil(() -> helper.assertTrue(image.state() == de.spacers.mob.UranusMob.MirrorImage.HUNTS && image.getHealth() == 24, "lets go"))
                .thenExecute(() -> level.setBlockAndUpdate(BlockPos.containing(image.position()).below(), Blocks.AIR.defaultBlockState()))
                .thenWaitUntil(() -> helper.assertTrue(image.state() == de.spacers.mob.UranusMob.MirrorImage.STRANDED, "out of the ice"))
                .thenWaitUntil(() -> helper.assertTrue(image.state() == de.spacers.mob.UranusMob.MirrorImage.HUNTS, "back in"))
                .thenExecute(image::discard)
                .thenSucceed();
    }

    /** Its breath carries whoever stands at it high up; struck it blows them off sideways. */
    private static void canyonPiper(GameTestHelper helper) {
        Vec3 mid = arena(helper, 10, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var piper = put(helper, Content.CANYON_PIPER.get(), mid);
        var pig = put(helper, net.minecraft.world.entity.EntityTypes.PIG, mid.add(5, 0, 0));
        pig.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED).setBaseValue(0);
        whenLoaded(helper, mid, 10)
                .thenExecute(piper::breathe)
                .thenWaitUntil(() -> helper.assertTrue(pig.getY() > mid.y + 5, "drawn in and carried up"))
                .thenExecute(() -> {
                    pig.discard();
                    var cow = prey(helper, mid.add(3, 0, 0));
                    cow.addTag("blown");
                    piper.hurtServer(level, level.damageSources().mobAttack(cow), 1);
                    helper.assertTrue(piper.state() == TitanMob.CanyonPiper.ANGRY, "angry");
                })
                .thenIdle(12)
                .thenExecute(() -> {
                    var cow = level.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, piper.getBoundingBox().inflate(14), e -> e.entityTags().contains("blown")).getFirst();
                    helper.assertTrue(cow.getHealth() < 100 && cow.getDeltaMovement().x > 0.5, "blown off: " + cow.getDeltaMovement());
                })
                .thenSucceed();
    }

    /** Circling its prey it sparks between its arches; one arch broken out of it leaves two trains, whose lives add up. */
    private static void sparkTrain(GameTestHelper helper) {
        Vec3 mid = arena(helper, 12, Blocks.SMOOTH_SANDSTONE.defaultBlockState());
        var level = helper.getLevel();
        var train = put(helper, Content.SPARK_TRAIN.get(), mid.add(7, 0, 0));
        var cow = prey(helper, mid);
        whenLoaded(helper, mid, 12)
                .thenExecute(() -> train.setTarget(cow))
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() < 96, "a spark strikes the prey"))
                .thenExecute(() -> {
                    train.getParts()[2].hurtServer(level, level.damageSources().mobAttack(cow), 20);
                    helper.assertTrue(train.arches() == 2 && train.getHealth() == 16, "two arches go on, not " + train.arches());
                })
                .thenIdle(3)
                .thenExecute(() -> {
                    var all = level.getEntitiesOfClass(TitanMob.SparkTrain.class, train.getBoundingBox().inflate(16));
                    helper.assertTrue(all.size() == 2 && all.stream().mapToInt(TitanMob.SparkTrain::arches).sum() == 5, "three run by themselves");
                    all.stream().filter(t -> t != train).forEach(net.minecraft.world.entity.Entity::discard);
                })
                .thenIdle(25) // no longer invulnerable
                .thenExecute(() -> {
                    train.heal(20);
                    train.getParts()[0].hurtServer(level, level.damageSources().mobAttack(cow), 20);
                    helper.assertTrue(train.arches() == 1 && train.isAlive(), "one arch goes on, not " + train.arches());
                })
                .thenIdle(25)
                .thenExecute(() -> {
                    train.heal(20); // more life than its last arch has
                    train.getParts()[0].hurtServer(level, level.damageSources().mobAttack(cow), 20);
                    helper.assertFalse(train.isAlive(), "gone with its last arch");
                })
                .thenSucceed();
    }

    /** The toppler: it rams, and with its horns stuck its heart lies bare; it stamps, all slide, and it rolls after them; it crashes down, which leaves whoever is under it two health. */
    private static void toppler(GameTestHelper helper) {
        Vec3 mid = arena(helper, 24, Content.BLACK_ICE.get().defaultBlockState());
        var level = helper.getLevel();
        var cow = prey(helper, mid.add(6, 0, 0));
        var boss = put(helper, Content.TOPPLER.get(), mid);
        var blow = level.damageSources().mobAttack(cow);
        java.util.function.Consumer<de.spacers.mob.Toppler.Act> now = act -> helper.assertTrue(boss.act() == act, "waiting for " + act + ", it is " + boss.act());
        whenLoaded(helper, mid, 24)
                .thenExecute(() -> {
                    boss.setTarget(cow);
                    boss.getParts()[0].hurtServer(level, blow, 10);
                    helper.assertTrue(boss.getHealth() == 300, "shut");
                })
                .thenWaitUntil(() -> now.accept(de.spacers.mob.Toppler.Act.STUCK))
                .thenExecute(() -> {
                    helper.assertTrue(cow.getHealth() < 96, "rammed");
                    boss.getParts()[1].hurtServer(level, blow, 50);
                    helper.assertTrue(boss.getHealth() == 300, "iron");
                    boss.getParts()[0].hurtServer(level, blow, 50);
                    helper.assertTrue(boss.getHealth() == 280, "its heart, 20 at most: " + boss.getHealth());
                    boss.setHealth(180);
                })
                .thenWaitUntil(() -> now.accept(de.spacers.mob.Toppler.Act.ROLL))
                .thenExecute(() -> cow.setHealth(100))
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() < 96, "the wheel rolls over it"))
                .thenExecute(() -> helper.assertTrue(cow.getDeltaMovement().horizontalDistance() > 0.3, "thrown along: " + cow.getDeltaMovement()))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.Toppler.Act.FALLEN))
                .thenExecute(() -> boss.setHealth(90))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.Toppler.Act.LEAP))
                .thenExecute(() -> cow.setHealth(100))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.Toppler.Act.CRATER))
                .thenExecute(() -> {
                    helper.assertTrue(cow.getHealth() == 2, "spared by a hair: " + cow.getHealth());
                    cow.setHealth(100);
                })
                .thenIdle(5)
                .thenExecute(() -> {
                    helper.assertTrue(cow.getHealth() == 100, "the wave does not hit it again");
                    boss.setHealth(5);
                    boss.getParts()[0].hurtServer(level, blow, 10);
                    helper.assertTrue(boss.isDeadOrDying(), "beaten");
                })
                .thenSucceed();
    }

    /** The god of the sea: asleep nothing touches him; awake he throws, and his trident pulled out and thrown back is what hurts; he stands up and strikes rings; beaten he leaves his crown and sleeps again. */
    private static void seaGod(GameTestHelper helper) {
        Vec3 mid = arena(helper, 24, Content.HOT_ICE.get().defaultBlockState());
        var level = helper.getLevel();
        var cow = prey(helper, mid.add(2, 0, 12));
        var god = put(helper, Content.SEA_GOD.get(), mid);
        var blow = level.damageSources().mobAttack(cow);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        BlockPos hall = BlockPos.containing(mid).offset(0, -ThroneHallLayout.FEET_Y, -ThroneHallLayout.FEET_Z), foot = hall.offset(13, ThroneHallLayout.FEET_Y, ThroneHallLayout.FIRST);
        java.util.function.IntSupplier pillar = () -> (int) BlockPos.betweenClosedStream(foot.offset(-6, 0, -6), foot.offset(6, 6, 6)).filter(p -> !level.getBlockState(p).isAir()).count();
        java.util.function.Supplier<de.spacers.mob.SeaTrident> trident = () -> level.getEntitiesOfClass(de.spacers.mob.SeaTrident.class, god.getBoundingBox().inflate(90)).stream().findFirst().orElse(null);
        java.util.function.Consumer<de.spacers.mob.SeaGod.Act> now = act -> helper.assertTrue(god.act() == act, "waiting for " + act + ", it is " + god.act());
        int[] whole = {0}, stuck = {0};
        net.minecraft.world.entity.Mob[] pig = {null};
        whenLoaded(helper, mid, 24).thenIdle(5)
                .thenExecute(() -> {
                    for (BlockPos p : BlockPos.betweenClosed(foot.offset(-6, 0, -6), foot.offset(6, 6, 6))) {
                        var k = ThroneHallLayout.pillar(p.getX() - hall.getX(), p.getY() - hall.getY(), p.getZ() - hall.getZ());
                        if (k != ThroneHallLayout.Kind.NONE) level.setBlockAndUpdate(p, de.spacers.world.ThroneHall.state(k));
                    }
                    whole[0] = pillar.getAsInt();
                    god.getParts()[1].hurtServer(level, blow, 50);
                    helper.assertTrue(god.getHealth() == 300 && god.act() == de.spacers.mob.SeaGod.Act.SLEEP, "he does not even wake");
                    god.setTarget(cow);
                })
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaGod.Act.AIM))
                .thenWaitUntil(() -> helper.assertTrue(trident.get() != null && trident.get().state() == de.spacers.mob.SeaTrident.State.STICKS, "his trident sticks"))
                .thenExecute(() -> {
                    helper.assertTrue(cow.getHealth() < 96, "it went through the cow: " + cow.getHealth());
                    helper.assertFalse(god.isArmed(), "his hand is empty");
                    god.getParts()[1].hurtServer(level, blow, 50);
                    helper.assertTrue(god.getHealth() == 299, "a scratch: " + god.getHealth());
                    player.snapTo(mid.x, mid.y + 6, mid.z + 14, 180, 0);
                    level.addFreshEntity(player);
                    trident.get().interact(player, net.minecraft.world.InteractionHand.MAIN_HAND, Vec3.ZERO);
                    helper.assertTrue(trident.get().holder() == player, "pulled out");
                })
                .thenIdle(5)
                .thenExecute(() -> trident.get().interact(player, net.minecraft.world.InteractionHand.MAIN_HAND, Vec3.ZERO))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaGod.Act.STRUCK))
                .thenExecute(() -> {
                    helper.assertTrue(god.getHealth() == 259, "his own trident: " + god.getHealth());
                    player.discard();
                    god.shatter(level, foot.above(2));
                    helper.assertTrue(pillar.getAsInt() < whole[0], "the pillar breaks: " + pillar.getAsInt() + " of " + whole[0]);
                    god.setHealth(190);
                    pig[0] = put(helper, net.minecraft.world.entity.EntityTypes.PIG, mid.add(-6, 1, 14));
                    helper.assertTrue(pig[0].startRiding(put(helper, Content.HIPPOCAMP.get(), mid.add(-6, 1, 14))), "up on a hippocamp");
                })
                .thenWaitUntil(() -> helper.assertFalse(pig[0].isPassenger(), "it knows its old master and throws its rider off"))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaGod.Act.QUAKE))
                .thenExecute(() -> {
                    helper.assertTrue(god.stands(), "on his feet");
                    cow.setHealth(100);
                })
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() < 96, "a ring"))
                .thenExecute(() -> {
                    god.setHealth(90);
                    for (int z = 24; z <= 48; z += 8) level.setChunkForced(net.minecraft.util.Mth.floor(mid.x) >> 4, net.minecraft.util.Mth.floor(mid.z + z) >> 4, true); // he walks to the middle of his hall
                })
                .thenWaitUntil(() -> helper.assertTrue(level.getEntitiesOfClass(de.spacers.mob.SeaSteed.class, god.getBoundingBox().inflate(90)).size() == 4, "his team of four"))
                .thenWaitUntil(() -> { // the first of two throws comes back at once
                    stuck[0] = trident.get() != null && trident.get().state() == de.spacers.mob.SeaTrident.State.STICKS ? stuck[0] + 1 : 0;
                    helper.assertTrue(stuck[0] > 60, "the second throw stays long enough to pull it out");
                })
                .thenExecute(() -> {
                    god.setHealth(1);
                    god.getParts()[1].hurtServer(level, blow, 50);
                    helper.assertTrue(god.isAlive() && god.act() == de.spacers.mob.SeaGod.Act.YIELD, "he gives in: " + god.act());
                })
                .thenWaitUntil(() -> helper.assertTrue(!god.isCrowned() && level.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, god.getBoundingBox().inflate(12),
                        i -> i.getItem().is(Content.SEA_GOD_TROPHY.get().asItem())).size() == 1, "his crown is left"))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaGod.Act.SLEEP))
                .thenExecute(() -> {
                    helper.assertTrue(god.getHealth() == 300 && !god.stands(), "sits and breathes");
                    helper.assertTrue(pillar.getAsInt() == whole[0], "the pillar is whole again: " + pillar.getAsInt() + " of " + whole[0]);
                    god.discard();
                })
                .thenSucceed();
    }

    /** Neptune's son: his scales take every blow, his rings strike whoever stands; a torch breaks the ice, he is stuck and is hurt, as by whoever falls on him; geysers; he falls out of the sky; he gives his horn, and a goat's calls him out again. */
    private static void seaSon(GameTestHelper helper) {
        Vec3 mid = arena(helper, 24, Content.CLEAR_NITROGEN_ICE.get().defaultBlockState());
        var level = helper.getLevel();
        BlockPos home = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(home.offset(-24, -5, -24), home.offset(24, -2, 24))) level.setBlockAndUpdate(p, Content.CLEAR_NITROGEN_ICE.get().defaultBlockState());
        java.util.function.IntSupplier ice = () -> (int) BlockPos.betweenClosedStream(home.offset(-24, -5, -24), home.offset(24, -1, 24)).filter(p -> level.getBlockState(p).is(Content.CLEAR_NITROGEN_ICE.get())).count();
        var cow = prey(helper, mid.add(0, 0, 13));
        cow.setOnGround(true);
        var son = put(helper, Content.TRITON.get(), mid);
        var blow = level.damageSources().mobAttack(cow);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        java.util.function.Consumer<de.spacers.mob.SeaSon.Act> now = act -> helper.assertTrue(son.act() == act, "waiting for " + act + ", it is " + son.act());
        int whole = ice.getAsInt();
        whenLoaded(helper, mid, 24).thenIdle(5)
                .thenExecute(() -> {
                    son.setTarget(cow);
                    son.getParts()[3].hurtServer(level, blow, 50);
                    helper.assertTrue(son.getHealth() == 359, "a scratch: " + son.getHealth());
                })
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.CALL))
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() < 96, "a ring under its hooves"))
                .thenExecute(() -> {
                    cow.setHealth(100);
                    cow.setOnGround(false);
                })
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.REST))
                .thenExecute(() -> {
                    helper.assertTrue(cow.getHealth() == 100, "whoever is in the air feels nothing: " + cow.getHealth());
                    level.setBlockAndUpdate(home.offset(2, 0, 6), Blocks.TORCH.defaultBlockState());
                })
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.STUCK))
                .thenExecute(() -> {
                    helper.assertTrue(ice.getAsInt() < whole - 60, "a hole down to the ground: " + (whole - ice.getAsInt()));
                    son.getParts()[3].hurtServer(level, blow, 50);
                    helper.assertTrue(son.getHealth() == 319, "now it hurts: " + son.getHealth());
                })
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.REST))
                .thenExecute(() -> {
                    cow.fallDistance = 12;
                    son.getParts()[3].hurtServer(level, blow, 10);
                    helper.assertTrue(son.getHealth() == 289 && cow.fallDistance == 0, "three times out of the air: " + son.getHealth());
                    son.setHealth(200);
                })
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.SURGE))
                .thenWaitUntil(() -> helper.assertTrue(de.spacers.world.Triton.jets(level).stream().filter(j -> j.at().closerThan(home, 30)).count() >= 3, "three geysers"))
                .thenExecute(() -> son.setHealth(100))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.RIDE))
                .thenExecute(() -> cow.setHealth(100))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.PLUNGE))
                .thenExecute(() -> helper.assertTrue(son.getY() > mid.y + 30, "high up: " + son.getY()))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.STUCK))
                .thenExecute(() -> {
                    helper.assertTrue(cow.getHealth() < 90, "right on the cow: " + cow.getHealth());
                    son.setHealth(1);
                    son.getParts()[3].hurtServer(level, blow, 50);
                    helper.assertTrue(son.isAlive() && son.act() == de.spacers.mob.SeaSon.Act.YIELD, "he gives in: " + son.act());
                    player.snapTo(mid.x + 4, mid.y, mid.z, 0, 0);
                    level.addFreshEntity(player);
                    son.getParts()[3].interact(player, net.minecraft.world.InteractionHand.MAIN_HAND, Vec3.ZERO);
                    now.accept(de.spacers.mob.SeaSon.Act.ANSWER);
                    helper.assertTrue(level.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, son.getBoundingBox().inflate(12), i -> i.getItem().is(Content.TRITON_TROPHY.get().asItem())).size() == 1, "his horn is left");
                    cow.discard();
                    player.setNoGravity(true);
                    player.snapTo(mid.x, mid.y + 20, mid.z, 0, 0);
                })
                .thenWaitUntil(() -> helper.assertTrue(son.getY() > mid.y + 30, "up to where he sees his father"))
                .thenWaitUntil(() -> now.accept(de.spacers.mob.SeaSon.Act.LISTEN))
                .thenExecute(() -> level.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, new net.minecraft.world.phys.AABB(home).inflate(40)).forEach(net.minecraft.world.entity.Entity::discard)) // no hole closes over them
                .thenWaitUntil(() -> helper.assertTrue(ice.getAsInt() == whole, "his ice is whole again: " + (whole - ice.getAsInt())))
                .thenExecute(() -> {
                    helper.assertTrue(son.getHealth() == 360 && Math.abs(son.getYRot() + 90) < 1, "he looks east: " + son.getYRot());
                    player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new ItemStack(net.minecraft.world.item.Items.GOAT_HORN));
                    player.startUsingItem(net.minecraft.world.InteractionHand.MAIN_HAND);
                })
                .thenWaitUntil(() -> helper.assertTrue(son.act() != de.spacers.mob.SeaSon.Act.LISTEN, "he hears the horn"))
                .thenExecute(() -> {
                    son.discard();
                    player.discard();
                })
                .thenSucceed();
    }

    /** The organist's arms: hacked off, a hand crawls back and the arm is whole again, or it is killed and the arm is lost; its body can only be hurt without any. */
    private static void organist(GameTestHelper helper) {
        Vec3 mid = arena(helper, 18, Blocks.SMOOTH_SANDSTONE.defaultBlockState());
        var level = helper.getLevel();
        var organist = put(helper, Content.ORGANIST.get(), mid);
        var blow = level.damageSources().mobAttack(prey(helper, mid.add(0, 0, 3)));
        java.util.function.Supplier<java.util.List<de.spacers.mob.Organist.Hand>> hands = () -> level.getEntitiesOfClass(de.spacers.mob.Organist.Hand.class, new net.minecraft.world.phys.AABB(BlockPos.containing(mid)).inflate(20), net.minecraft.world.entity.LivingEntity::isAlive);
        java.util.function.IntConsumer tear = arm -> organist.getParts()[6 * arm + 1].hurtServer(level, blow, 20);
        whenLoaded(helper, mid, 18).thenIdle(5)
                .thenExecute(() -> {
                    organist.getParts()[36].hurtServer(level, blow, 20);
                    helper.assertTrue(organist.getHealth() == 300, "only cloth");
                    organist.getParts()[0].hurtServer(level, blow, 12);
                    helper.assertFalse(organist.isOff(0), "the arm holds");
                    tear.accept(0);
                    helper.assertTrue(organist.isOff(0) && hands.get().size() == 1, "arm off, its hand is on the ground");
                })
                .thenWaitUntil(() -> helper.assertTrue(!organist.isOff(0) && hands.get().isEmpty(), "the hand is back, the arm whole"))
                .thenExecute(() -> {
                    helper.assertTrue(organist.getHealth() == 300, "it cost nothing");
                    tear.accept(0);
                    hands.get().getFirst().hurtServer(level, blow, 20);
                    helper.assertTrue(organist.isOff(0) && organist.getHealth() == 270 && !organist.isOpen(), "arm lost, a tenth of its life: " + organist.getHealth());
                    for (int arm = 1; arm < 6; arm++) tear.accept(arm);
                    helper.assertTrue(hands.get().size() == 5, "five hands");
                    hands.get().forEach(h -> h.hurtServer(level, blow, 20));
                    helper.assertTrue(organist.isOpen() && organist.getHealth() == 120, "no arms left: " + organist.getHealth());
                })
                .thenWaitUntil(() -> helper.assertTrue(organist.isInvisible(), "gone in the dark"))
                .thenWaitUntil(() -> helper.assertFalse(organist.isInvisible(), "there again"))
                .thenExecute(() -> {
                    float before = organist.getHealth();
                    organist.getParts()[36].hurtServer(level, blow, 50);
                    helper.assertTrue(organist.getHealth() == before - 20, "hurt at last, 20 at most");
                    organist.discard();
                })
                .thenSucceed();
    }

    /** A glass basin of 3 by 3 blocks, five deep, full of {@code liquid}. Returns the middle of its bottom. */
    private static Vec3 pool(GameTestHelper helper, Block liquid) {
        Vec3 mid = arena(helper, 2, Blocks.GLASS.defaultBlockState());
        BlockPos at = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-2, 0, -2), at.offset(2, 4, 2)))
            helper.getLevel().setBlockAndUpdate(p, (Math.max(Math.abs(p.getX() - at.getX()), Math.abs(p.getZ() - at.getZ())) == 2 ? Blocks.GLASS : liquid).defaultBlockState());
        return mid;
    }

    /** In crude oil a pig sinks slowly to the bottom and, jumping, comes up again. */
    private static void oilSinks(GameTestHelper helper) {
        Vec3 mid = pool(helper, Content.CRUDE_OIL_BLOCK.get());
        var pig = put(helper, net.minecraft.world.entity.EntityTypes.PIG, mid.add(0, 3.5, 0));
        boolean[] up = {false};
        helper.onEachTick(() -> {
            if (up[0]) pig.getJumpControl().jump();
        });
        java.util.function.DoubleSupplier over = () -> pig.getY() - mid.y;
        whenLoaded(helper, mid, 2).thenIdle(40).thenExecute(() -> helper.assertTrue(over.getAsDouble() < 3 && over.getAsDouble() > 1, "sinks slowly: " + over.getAsDouble()))
                .thenIdle(120).thenExecute(() -> {
                    helper.assertTrue(over.getAsDouble() < 0.1, "lies on the bottom: " + over.getAsDouble());
                    up[0] = true;
                })
                .thenIdle(80).thenExecute(() -> helper.assertTrue(over.getAsDouble() > 2.5, "comes up: " + over.getAsDouble()))
                .thenSucceed();
    }

    /** Methane carries nobody: a pig and a log lie on the bottom of a pool five blocks deep after five seconds, unhurt. */
    private static void methaneSinks(GameTestHelper helper) {
        Vec3 mid = pool(helper, Content.METHANE_BLOCK.get());
        var level = helper.getLevel();
        var pig = put(helper, net.minecraft.world.entity.EntityTypes.PIG, mid.add(0, 4, 0));
        var log = new net.minecraft.world.entity.item.ItemEntity(level, mid.x + 1, mid.y + 4, mid.z + 1, new ItemStack(net.minecraft.world.item.Items.OAK_LOG));
        level.addFreshEntity(log);
        whenLoaded(helper, mid, 2).thenIdle(100).thenExecute(() -> {
            helper.assertTrue(pig.getY() < mid.y + 2.5, "the pig swims " + (pig.getY() - mid.y) + " over the bottom"); // it may be hopping
            helper.assertTrue(log.getY() < mid.y + 0.3, "wood floats " + (log.getY() - mid.y) + " over the bottom");
            helper.assertTrue(pig.getHealth() == pig.getMaxHealth(), "hurt by the fall");
            helper.assertTrue(pig.getAirSupply() < pig.getMaxAirSupply() - 50, "breathes methane: " + pig.getAirSupply());
        }).thenSucceed();
    }

    /** A click on a tank fills the jetpack with hydrogen up to its brim, never with kerosene; the pack fits the back slot only. */
    private static void jetpackTank(GameTestHelper helper) {
        BlockPos at = new BlockPos(1, 2, 1);
        helper.setBlock(at, Content.FUEL_TANK.get());
        var tank = helper.getBlockEntity(at, de.spacers.ship.FuelTankBlockEntity.class).tank;
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        var hand = net.minecraft.world.InteractionHand.MAIN_HAND;
        Runnable click = () -> Stores.get().useContainer(player, hand, helper.getLevel(), helper.absolutePos(at), null);
        java.util.function.IntSupplier filled = () -> de.spacers.life.JetpackItem.hydrogen(player.getItemInHand(hand));
        player.setItemInHand(hand, new ItemStack(Content.JETPACK.get()));
        tank.set(Content.FUEL.get(), 5_000);
        click.run();
        helper.assertTrue(filled.getAsInt() == 0 && tank.amount() == 5_000, "takes no kerosene");
        tank.set(Content.HYDROGEN.get(), 5_000);
        click.run();
        helper.assertTrue(filled.getAsInt() == de.spacers.life.JetpackItem.CAPACITY && tank.amount() == 3_000, "full of hydrogen: " + filled.getAsInt());
        var slots = de.spacers.life.TankSlots.of(player);
        for (int i = 0; i < slots.getContainerSize(); i++)
            helper.assertTrue(slots.canPlaceItem(i, player.getItemInHand(hand)) == (i == de.spacers.life.TankSlots.BACK), "slot " + i);
        helper.succeed();
    }

    /** A drifting rock hurts and carries off whoever is in its way and breaks; a blow breaks it before that. */
    private static void driftRock(GameTestHelper helper) {
        Vec3 mid = arena(helper, 7, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var cow = prey(helper, mid.add(3, 0, 0));
        float health = cow.getHealth();
        var rock = new de.spacers.world.DriftRock(Content.DRIFT_ROCK.get(), level);
        rock.setPos(mid.add(-2, 0.5, 0));
        rock.setDeltaMovement(0.2, 0, 0);
        level.addFreshEntity(rock);
        helper.startSequence().thenWaitUntil(() -> helper.assertTrue(rock.isRemoved(), "breaks on her")).thenExecute(() -> {
            helper.assertTrue(cow.getHealth() < health, "hurt: " + cow.getHealth());
            var second = new de.spacers.world.DriftRock(Content.DRIFT_ROCK.get(), level);
            second.setPos(mid.add(-3, 0.5, 0));
            level.addFreshEntity(second);
            second.hurtServer(level, level.damageSources().generic(), 1);
            helper.assertTrue(second.isRemoved(), "a blow breaks it");
        }).thenSucceed();
    }

    /** Lightning pushed into a cable fills the battery behind an ice mine's console at once; the console turns the saws and puts ice into the crate. */
    private static void sawConsole(GameTestHelper helper) {
        BlockPos collector = new BlockPos(0, 2, 1), cable = collector.east(), battery = cable.east(), console = battery.east(), crate = console.south(), saw = console.above(3);
        helper.setBlock(cable, Content.CABLE.get());
        helper.setBlock(battery, Content.BATTERY.get().defaultBlockState().setValue(BatteryBlock.FACING, Direction.EAST));
        helper.setBlock(console, Content.SAW_CONSOLE.get());
        helper.setBlock(crate, Blocks.BARREL);
        helper.setBlock(saw, Content.ICE_SAW.get());
        int left = de.spacers.power.CableBlock.push(helper.getLevel(), helper.absolutePos(collector), 60_000);
        helper.assertTrue(left == 0 && helper.getBlockEntity(battery, de.spacers.power.BatteryBlockEntity.class).stored() == 60_000, "left " + left);
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertBlockProperty(saw, de.spacers.world.IceSawBlock.LIT, true))
                .thenWaitUntil(() -> helper.assertTrue(helper.getBlockEntity(crate, net.minecraft.world.level.block.entity.BarrelBlockEntity.class).countItem(Content.RING_ICE.get().asItem()) == 8, "a load of ice"))
                .thenSucceed();
    }

    /** Fed with a snowball the shepherd moon goes with its friend, breaks drifting rocks and catches shots that come at them, not their own. */
    private static void shepherdMoon(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var moon = put(helper, Content.SHEPHERD_MOON.get(), mid.add(0, 3, 0));
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setPos(mid);
        level.addFreshEntity(player);
        player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new ItemStack(net.minecraft.world.item.Items.SNOWBALL, 2));
        helper.assertTrue(moon.interact(player, net.minecraft.world.InteractionHand.MAIN_HAND, Vec3.ZERO).consumesAction() && player.getMainHandItem().getCount() == 1, "eats a snowball");
        var rock = new de.spacers.world.DriftRock(Content.DRIFT_ROCK.get(), level);
        var shot = new net.minecraft.world.entity.projectile.arrow.Arrow(level, mid.x + 6, mid.y + 1, mid.z, new ItemStack(net.minecraft.world.item.Items.ARROW), null);
        whenLoaded(helper, mid, 9).thenIdle(10).thenExecute(() -> {
            helper.assertTrue(moon.state() == RingMob.ShepherdMoon.FOLLOW, "goes with its friend");
            rock.setPos(mid.add(-6, 2, 0));
            rock.setDeltaMovement(0.15, 0, 0);
            level.addFreshEntity(rock);
            shot.setDeltaMovement(-0.6, 0.1, 0);
            shot.setNoGravity(true);
            level.addFreshEntity(shot);
        }).thenWaitUntil(() -> helper.assertTrue(rock.isRemoved() && shot.isRemoved(), "catches both")).thenExecute(() -> {
            helper.assertTrue(player.getHealth() == player.getMaxHealth(), "unhurt: " + player.getHealth());
            player.discard();
        }).thenSucceed();
    }

    /** The bolas flies at its prey and winds round it; a blow makes it let go; struck on the sinew it tears and takes double. */
    private static void bolas(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var bolas = put(helper, Content.BOLAS.get(), mid.add(-5, 1, 0));
        var cow = prey(helper, mid.add(3, 0, 0));
        var blow = level.damageSources().mobAttack(cow);
        whenLoaded(helper, mid, 9).thenIdle(5).thenExecute(() -> bolas.hurtPart(level, (GanymedeMob.Part) bolas.getParts()[1], blow, 1))
                .thenExecute(() -> helper.assertTrue(bolas.state() == RingMob.Bolas.DRIFT && bolas.getHealth() == 27, "a head is no sinew"))
                .thenWaitUntil(() -> helper.assertTrue(bolas.state() == RingMob.Bolas.WRAP && bolas.held() == cow, "wound round her"))
                .thenIdle(12)
                .thenExecute(() -> {
                    helper.assertTrue(cow.hasEffect(net.minecraft.world.effect.MobEffects.SLOWNESS) && cow.getHealth() <= 95, "bound and hurt: " + cow.getHealth());
                    bolas.hurtPart(level, (GanymedeMob.Part) bolas.getParts()[0], blow, 1);
                    helper.assertTrue(bolas.state() == RingMob.Bolas.DRIFT && bolas.held() == null, "lets go");
                })
                .thenIdle(20)
                .thenExecute(() -> {
                    float before = bolas.getHealth();
                    bolas.hurtServer(level, blow, 2);
                    helper.assertTrue(bolas.state() == RingMob.Bolas.TORN && before - bolas.getHealth() == 2, "torn");
                })
                .thenIdle(20)
                .thenExecute(() -> {
                    float before = bolas.getHealth();
                    bolas.hurtPart(level, (GanymedeMob.Part) bolas.getParts()[0], blow, 2);
                    helper.assertTrue(before - bolas.getHealth() == 4, "takes double: " + (before - bolas.getHealth()));
                }).thenSucceed();
    }

    /** The spoke fan strikes once its spark is through; a blow while it charges shuts it; a wall in between takes the bolt. */
    private static void spokeFan(GameTestHelper helper) {
        Vec3 mid = arena(helper, 16, Blocks.STONE.defaultBlockState()); // struck it tumbles off some way
        var level = helper.getLevel();
        var fan = put(helper, Content.SPOKE_FAN.get(), mid.add(-3, 0.5, 0));
        var cow = prey(helper, mid.add(6, 0, 0));
        var blow = level.damageSources().mobAttack(cow);
        float[] before = new float[1];
        whenLoaded(helper, mid, 16).thenIdle(5).thenExecute(() -> fan.hurtServer(level, blow, 1))
                .thenWaitUntil(() -> helper.assertTrue(fan.state() == RingMob.SpokeFan.CHARGES, "opens"))
                .thenIdle(20)
                .thenExecute(() -> {
                    fan.hurtServer(level, blow, 1);
                    helper.assertTrue(fan.state() == RingMob.SpokeFan.SPENT && cow.getHealth() == 100, "a blow shuts it");
                })
                .thenWaitUntil(() -> helper.assertTrue(cow.getHealth() <= 92, "strikes"))
                .thenWaitUntil(() -> helper.assertTrue(fan.state() == RingMob.SpokeFan.CHARGES, "opens again"))
                .thenExecute(() -> {
                    before[0] = cow.getHealth();
                    BlockPos at = BlockPos.containing(mid.add(2, 0, 0));
                    for (BlockPos p : BlockPos.betweenClosed(at.offset(0, 0, -5), at.offset(0, 6, 5))) level.setBlockAndUpdate(p, Blocks.STONE.defaultBlockState());
                })
                .thenWaitUntil(() -> helper.assertTrue(fan.state() == RingMob.SpokeFan.SPENT, "strikes the wall"))
                .thenExecute(() -> helper.assertTrue(cow.getHealth() == before[0], "behind a wall she is safe"))
                .thenSucceed();
    }

    /** No mob, neither the hunters of the rings nor those with vanilla's eyes, sees through the hull of a ship, though its blocks are not in this place of the world. */
    private static void hullHides(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        var fan = put(helper, Content.SPOKE_FAN.get(), mid.add(-4, 0, 0));
        var cow = prey(helper, mid.add(4, 0, 0));
        helper.assertTrue(RingMob.sees(fan, cow) && fan.hasLineOfSight(cow), "in the open");
        BlockPos at = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(at.offset(0, 0, -3), at.offset(0, 5, 3))) level.setBlockAndUpdate(p, Blocks.OAK_PLANKS.defaultBlockState());
        helper.assertTrue(!RingMob.sees(fan, cow), "not through blocks");
        try {
            de.spacers.ship.Shipyard.assemble(level, at);
        } catch (com.mojang.brigadier.exceptions.CommandSyntaxException e) {
            throw new IllegalStateException(e);
        }
        helper.assertTrue(level.getBlockState(at).isAir() && !RingMob.sees(fan, cow) && !fan.hasLineOfSight(cow), "nor through the ship they became");
        helper.assertTrue(RingMob.sees(fan, fan), "itself");
        helper.succeed();
    }

    /** The helmling sucks a tenth of a bucket out of a jetpack and flees; struck it whizzes off and hangs there dazed. */
    private static void helmling(GameTestHelper helper) {
        Vec3 mid = arena(helper, 9, Blocks.STONE.defaultBlockState());
        var level = helper.getLevel();
        BlockPos at = BlockPos.containing(mid);
        for (BlockPos p : BlockPos.betweenClosed(at.offset(-9, 0, -9), at.offset(9, 9, 9))) // a box, else it whizzes out of the chunks that tick
            if (Math.max(Math.abs(p.getX() - at.getX()), Math.abs(p.getZ() - at.getZ())) == 9 || p.getY() == at.getY() + 9) level.setBlock(p, Blocks.BARRIER.defaultBlockState(), Block.UPDATE_CLIENTS);
        var helmling = put(helper, Content.HELMLING.get(), mid.add(-4, 1, 0));
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.setPos(mid.add(2, 0, 0));
        var pack = new ItemStack(Content.JETPACK.get());
        pack.set(Content.STORED_HYDROGEN.get(), 500);
        de.spacers.life.TankSlots.of(player).setItem(de.spacers.life.TankSlots.BACK, pack);
        java.util.function.IntSupplier left = () -> de.spacers.life.JetpackItem.hydrogen(de.spacers.life.TankSlots.of(player).getItem(de.spacers.life.TankSlots.BACK));
        whenLoaded(helper, mid, 9).thenIdle(5).thenExecute(() -> helmling.setTarget(player))
                .thenWaitUntil(() -> helper.assertTrue(helmling.state() == RingMob.Helmling.FULL, "full"))
                .thenExecute(() -> {
                    helper.assertTrue(left.getAsInt() == 400, "took 100 mB, left " + left.getAsInt());
                    helmling.hurtServer(level, level.damageSources().playerAttack(player), 2);
                    helper.assertTrue(helmling.state() == RingMob.Helmling.BALLOON, "let loose");
                })
                .thenWaitUntil(() -> helper.assertTrue(helmling.state() == RingMob.Helmling.DAZED, "dazed"))
                .thenSucceed();
    }
}
