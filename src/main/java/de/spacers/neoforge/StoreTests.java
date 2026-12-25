package de.spacers.neoforge;

import java.util.function.Consumer;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.oil.RefineryBlockEntity;
import de.spacers.power.BatteryBlockEntity;
import de.spacers.ship.FuelTankBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/** GameTest of {@link NeoStores} as other mods use it: a transaction broken off leaves every store as it was, one that is kept changes it once. */
final class StoreTests {
    private static final DeferredRegister<Consumer<GameTestHelper>> FUNCTIONS = DeferredRegister.create(Registries.TEST_FUNCTION, SpaceRS.MODID);

    private StoreTests() {}

    static void register(IEventBus modBus) {
        var id = FUNCTIONS.register("store_transactions", () -> StoreTests::transactions).getId();
        FUNCTIONS.register(modBus);
        modBus.addListener((RegisterGameTestsEvent e) -> {
            var env = e.registerEnvironment(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "stores"), new TestEnvironmentDefinition.AllOf());
            e.registerTest(id, new FunctionGameTestInstance(ResourceKey.create(Registries.TEST_FUNCTION, id), new TestData<>(env, Identifier.withDefaultNamespace("empty"), 20, 1, true)));
        });
    }

    private static void transactions(GameTestHelper helper) {
        var level = helper.getLevel();
        // a cable with a battery behind it: the simulated power must not stay in the battery
        BlockPos cable = new BlockPos(1, 1, 1), box = cable.east();
        helper.setBlock(cable, Content.CABLE.get());
        helper.setBlock(box, Content.BATTERY.get()); // its front is north
        var battery = helper.getBlockEntity(box, BatteryBlockEntity.class);
        var power = level.getCapability(Capabilities.Energy.BLOCK, helper.absolutePos(cable), Direction.UP);
        try (var tx = Transaction.openRoot()) {
            helper.assertTrue(power.insert(150, tx) == 150 && battery.stored() == 150, "goes through the cable");
        }
        helper.assertTrue(battery.stored() == 0, "power broken off: " + battery.stored());
        try (var tx = Transaction.openRoot()) {
            power.insert(100, tx);
            try (var inner = Transaction.open(tx)) {
                power.insert(50, inner);
            }
            helper.assertTrue(battery.stored() == 100, "only the inner part broken off: " + battery.stored());
            tx.commit();
        }
        helper.assertTrue(battery.stored() == 100, "power kept: " + battery.stored());

        BlockPos at = new BlockPos(1, 1, 3);
        helper.setBlock(at, Content.FUEL_TANK.get());
        var tank = helper.getBlockEntity(at, FuelTankBlockEntity.class).tank;
        var fluid = level.getCapability(Capabilities.Fluid.BLOCK, helper.absolutePos(at), null);
        FluidResource kerosene = FluidResource.of(Content.FUEL.get()), hydrogen = FluidResource.of(Content.HYDROGEN.get());
        try (var tx = Transaction.openRoot()) {
            helper.assertTrue(fluid.insert(kerosene, 700, tx) == 700 && fluid.insert(hydrogen, 1, tx) == 0, "one fluid at a time");
        }
        helper.assertTrue(tank.amount() == 0 && fluid.getResource(0).isEmpty(), "fluid broken off: " + tank.held());
        try (var tx = Transaction.openRoot()) {
            helper.assertTrue(fluid.insert(kerosene, Integer.MAX_VALUE, tx) == tank.capacity, "no more than fits");
            tx.commit();
        }
        try (var tx = Transaction.openRoot()) {
            helper.assertTrue(fluid.extract(kerosene, Integer.MAX_VALUE, tx) == tank.capacity && fluid.insert(hydrogen, 5, tx) == 5, "emptied, it takes the other");
        }
        helper.assertTrue(tank.holds(Content.FUEL.get()) && tank.amount() == tank.capacity, "what it held before: " + tank.held());

        BlockPos rig = new BlockPos(3, 1, 3);
        helper.setBlock(rig, Content.REFINERY.get());
        var refinery = helper.getBlockEntity(rig, RefineryBlockEntity.class);
        var items = level.getCapability(Capabilities.Item.BLOCK, helper.absolutePos(rig), null);
        ItemResource sand = ItemResource.of(Content.OIL_SAND.get().asItem()), graphite = ItemResource.of(Content.GRAPHITE.get());
        refinery.graphite(7);
        try (var tx = Transaction.openRoot()) {
            helper.assertTrue(items.insert(sand, 3, tx) == 3 && items.extract(graphite, 9, tx) == 7 && items.insert(graphite, 1, tx) == 0, "sand in, graphite out");
        }
        helper.assertTrue(refinery.oil.amount() == 0 && refinery.graphite() == 7, "items broken off");
        try (var tx = Transaction.openRoot()) {
            items.insert(sand, 3, tx);
            items.extract(graphite, 2, tx);
            tx.commit();
        }
        helper.assertTrue(refinery.oil.amount() == 3 * RefineryBlockEntity.SAND_OIL && refinery.graphite() == 5, "items kept");
        helper.succeed();
    }
}
