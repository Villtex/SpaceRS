package de.spacers.fabric;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

import de.spacers.Content;
import de.spacers.MothTests;
import de.spacers.ServerTests;
import de.spacers.SpaceRS;
import de.spacers.life.TankSlots;
import de.spacers.oil.RefineryBlockEntity;
import de.spacers.platform.Droplets;
import de.spacers.platform.Platform;
import de.spacers.platform.Registrar;
import de.spacers.power.BatteryBlockEntity;
import de.spacers.ship.FuelTankBlockEntity;
import net.fabricmc.fabric.api.event.registry.DynamicRegistrySetupCallback;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.GameTestInstance;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import team.reborn.energy.api.EnergyStorage;

/** The GameTests on Fabric, and those only Fabric needs: {@link FabricStores} as other mods use it (NeoForge: {@code StoreTests}), what drops on death. */
final class FabricTests {
    private static final Registrar<Consumer<GameTestHelper>> FUNCTIONS = new Registrar<>(Registries.TEST_FUNCTION);
    private static final Identifier STORES = FUNCTIONS.register("store_transactions", () -> FabricTests::transactions).getId();
    private static final Identifier DROPS = FUNCTIONS.register("suit_drops", () -> FabricTests::suitDrops).getId();

    private FabricTests() {}

    /** Loads the class, which notes down the test functions. */
    static void init() {}

    /** The tests themselves, only where someone tests, as on NeoForge. */
    static void register() {
        if (!FabricLoader.getInstance().isDevelopmentEnvironment() && System.getProperty("fabric-api.gametest") == null) return;
        DynamicRegistrySetupCallback.EVENT.register(view -> view.getOptional(Registries.TEST_INSTANCE).ifPresent(tests -> {
            Registry<TestEnvironmentDefinition<?>> environments = view.getOptional(Registries.TEST_ENVIRONMENT).orElseThrow();
            Function<Identifier, Holder<TestEnvironmentDefinition<?>>> env = id -> Registry.registerForHolder(environments, id, new TestEnvironmentDefinition.AllOf());
            BiConsumer<Identifier, GameTestInstance> out = (id, test) -> Registry.register(tests, id, test);
            MothTests.instances(env, out);
            ServerTests.instances(env, out);
            var own = env.apply(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "fabric"));
            for (Identifier id : List.of(STORES, DROPS))
                out.accept(id, new FunctionGameTestInstance(ResourceKey.create(Registries.TEST_FUNCTION, id), new TestData<>(own, Identifier.withDefaultNamespace("empty"), 20, 1, true)));
        }));
    }

    /** Whoever dies leaves their bottles behind, once. */
    private static void suitDrops(GameTestHelper helper) {
        var level = helper.getLevel();
        var player = Platform.get().fakePlayer(level); // NeoForge's cannot die
        player.setGameMode(GameType.SURVIVAL);
        player.setPos(helper.absoluteVec(new Vec3(1.5, 1, 1.5)));
        TankSlots.of(player).setItem(0, new ItemStack(Content.OXYGEN_TANK.get()));
        player.die(level.damageSources().genericKill());
        long dropped = level.getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(2), e -> e.getItem().is(Content.OXYGEN_TANK.get())).size();
        helper.assertTrue(dropped == 1 && TankSlots.of(player).isEmpty(), "bottles dropped: " + dropped);
        helper.succeed();
    }

    /** A transaction broken off leaves every store as it was, one that is kept changes it once; what is less than 1 mB stays with the giver. */
    private static void transactions(GameTestHelper helper) {
        var level = helper.getLevel();
        // a cable with a battery behind it: the simulated power must not stay in the battery
        BlockPos cable = new BlockPos(1, 1, 1), box = cable.east();
        helper.setBlock(cable, Content.CABLE.get());
        helper.setBlock(box, Content.BATTERY.get()); // its front is north
        var battery = helper.getBlockEntity(box, BatteryBlockEntity.class);
        var power = EnergyStorage.SIDED.find(level, helper.absolutePos(cable), Direction.UP);
        try (var tx = Transaction.openOuter()) {
            helper.assertTrue(power.insert(150, tx) == 150 && battery.stored() == 150, "goes through the cable");
        }
        helper.assertTrue(battery.stored() == 0, "power broken off: " + battery.stored());
        try (var tx = Transaction.openOuter()) {
            power.insert(100, tx);
            try (var inner = tx.openNested()) {
                power.insert(50, inner);
            }
            helper.assertTrue(battery.stored() == 100, "only the inner part broken off: " + battery.stored());
            tx.commit();
        }
        helper.assertTrue(battery.stored() == 100, "power kept: " + battery.stored());

        BlockPos at = new BlockPos(1, 1, 3);
        helper.setBlock(at, Content.FUEL_TANK.get());
        var tank = helper.getBlockEntity(at, FuelTankBlockEntity.class).tank;
        var fluid = FluidStorage.SIDED.find(level, helper.absolutePos(at), null);
        FluidVariant kerosene = FluidVariant.of(Content.FUEL.get()), hydrogen = FluidVariant.of(Content.HYDROGEN.get());
        long mb = Droplets.PER_MB, full = tank.capacity * mb;
        try (var tx = Transaction.openOuter()) {
            helper.assertTrue(fluid.insert(kerosene, 700 * mb + 80, tx) == 700 * mb && fluid.insert(kerosene, 80, tx) == 0, "whole mB only");
            helper.assertTrue(fluid.insert(hydrogen, mb, tx) == 0, "one fluid at a time");
            helper.assertTrue(fluid.extract(kerosene, 80, tx) == 0 && fluid.extract(kerosene, 2 * mb - 1, tx) == mb, "whole mB out only");
        }
        helper.assertTrue(tank.amount() == 0, "fluid broken off: " + tank.held());
        try (var tx = Transaction.openOuter()) {
            helper.assertTrue(fluid.insert(kerosene, Long.MAX_VALUE, tx) == full, "no more than fits");
            tx.commit();
        }
        try (var tx = Transaction.openOuter()) {
            helper.assertTrue(fluid.extract(kerosene, Long.MAX_VALUE, tx) == full && fluid.insert(hydrogen, 5 * mb, tx) == 5 * mb, "emptied, it takes the other");
        }
        helper.assertTrue(tank.holds(Content.FUEL.get()) && tank.amount() == tank.capacity, "what it held before: " + tank.held());

        BlockPos rig = new BlockPos(3, 1, 3);
        helper.setBlock(rig, Content.REFINERY.get());
        var refinery = helper.getBlockEntity(rig, RefineryBlockEntity.class);
        var items = ItemStorage.SIDED.find(level, helper.absolutePos(rig), null);
        ItemVariant sand = ItemVariant.of(Content.OIL_SAND.get()), graphite = ItemVariant.of(Content.GRAPHITE.get());
        refinery.graphite(7);
        try (var tx = Transaction.openOuter()) {
            helper.assertTrue(items.insert(sand, 3, tx) == 3 && items.extract(graphite, 9, tx) == 7 && items.insert(graphite, 1, tx) == 0, "sand in, graphite out");
        }
        helper.assertTrue(refinery.oil.amount() == 0 && refinery.graphite() == 7, "items broken off");
        try (var tx = Transaction.openOuter()) {
            items.insert(sand, 3, tx);
            items.extract(graphite, 2, tx);
            tx.commit();
        }
        helper.assertTrue(refinery.oil.amount() == 3 * RefineryBlockEntity.SAND_OIL && refinery.graphite() == 5, "items kept");
        helper.succeed();
    }
}
