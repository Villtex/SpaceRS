package de.spacers.ship;

import com.mojang.brigadier.exceptions.CommandSyntaxException;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * GameTests of dimension rules for ships (the test server has no dimensions of its own). {@code spacers:ring_ram}: {@link RingHazards#ram}
 * takes blocks off ships, so it must take the right ones. {@code spacers:methane_scoop}: {@link GasScoop#pump}. {@code spacers:hull_plating}: the gantry
 * against Uranus' pressure ({@link UranusHazards}). {@code spacers:pilot_returns}: {@link ShipSync#onLogin}.
 */
public final class RamTest {
    private RamTest() {}

    /** A 5×5×2 raft on ring ice: fast it breaks the ice under it and loses blocks of its lower layer only, slowly neither. */
    public static void run(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos ice = helper.absolutePos(new BlockPos(0, 2, 0));
        for (double speed : new double[] {0.3, 1.4}) {
            for (BlockPos p : BlockPos.betweenClosed(ice, ice.offset(4, 0, 4))) {
                level.setBlock(p, Content.RING_ICE.get().defaultBlockState(), Block.UPDATE_CLIENTS);
                for (int y = 2; y <= 3; y++) level.setBlock(p.above(y), Blocks.OAK_PLANKS.defaultBlockState(), Block.UPDATE_CLIENTS);
            }
            Ship ship;
            try {
                ship = Shipyard.assemble(level, ice.above(2));
            } catch (CommandSyntaxException e) {
                throw new IllegalStateException(e);
            }
            ship = ship.withPose(ship.pose().moved(0, -1, 0)); // down onto the ice
            ShipPhysics.Body body = ShipPhysics.body(level, ship);
            Vec3 kept = RingHazards.ram(level, ship, body, ShipPhysics.worldBoxes(body, ship.pose()), new Vec3(0, -speed, 0), Vec3.ZERO, new int[] {-1, -1, -1});
            int lower = count(level, ship.min(), ship.max().atY(ship.min().getY())), upper = count(level, ship.min().atY(ship.max().getY()), ship.max()), left = count(level, ice, ice.offset(4, 0, 4));
            ShipyardData.get(level).remove(ship.plot());
            boolean fast = speed > RingHazards.RAM;
            helper.assertTrue(fast ? lower < 25 && lower > 0 : lower == 25, speed + ": lower layer " + lower);
            helper.assertTrue(upper == 25, speed + ": upper layer " + upper);
            helper.assertTrue(left == (fast ? 0 : 25), speed + ": ice " + left);
            helper.assertTrue(Math.abs(kept.y - (fast ? -speed * RingHazards.KEPT : 0)) < 1e-9, speed + ": keeps " + kept.y);
        }
        helper.succeed();
    }

    /** A pilot who logs out leaves the seat (vanilla would save it and take the player off the new one) and sits there again after logging in. */
    public static void pilotReturns(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos cockpit = helper.absolutePos(new BlockPos(2, 3, 2));
        level.setBlock(cockpit.below(), Blocks.OAK_PLANKS.defaultBlockState(), Block.UPDATE_CLIENTS);
        level.setBlock(cockpit, Content.COCKPIT.get().defaultBlockState(), Block.UPDATE_CLIENTS);
        Ship ship;
        try {
            ship = Shipyard.assemble(level, cockpit);
        } catch (CommandSyntaxException e) {
            throw new IllegalStateException(e);
        }
        BlockPos yard = BlockPos.containing(ship.toYard(ship.pose(), Vec3.atCenterOf(cockpit)));
        // fake players cannot ride and the mock has no connection
        ServerPlayer pilot = (ServerPlayer) helper.makeMockServerPlayer(GameType.SURVIVAL);
        pilot.connection = de.spacers.platform.Platform.get().fakePlayer(level).connection;
        pilot.setPos(ship.toWorld(ship.pose(), Vec3.atCenterOf(yard)));
        Seat.sitDown(level, yard, Direction.NORTH, pilot);
        boolean sat = pilot.getVehicle() instanceof Seat;
        ShipSync.onLogout(pilot);
        boolean left = !pilot.isPassenger();
        ShipSync.onLogin(pilot);
        boolean back = pilot.getVehicle() instanceof Seat seat && yard.equals(seat.cockpit());
        pilot.stopRiding();
        ShipyardData.get(level).remove(ship.plot());
        helper.assertTrue(sat && left && back, "sat " + sat + ", left " + left + ", back " + back);
        helper.succeed();
    }

    /** A scoop in liquid methane fills the ship's empty tank with it, one above the surface nothing. */
    public static void scoop(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos scoop = helper.absolutePos(new BlockPos(2, 2, 2));
        level.setBlock(scoop, Content.GAS_SCOOP.get().defaultBlockState(), Block.UPDATE_CLIENTS);
        level.setBlock(scoop.above(), Content.FUEL_TANK.get().defaultBlockState(), Block.UPDATE_CLIENTS);
        Ship ship;
        try {
            ship = Shipyard.assemble(level, scoop);
        } catch (CommandSyntaxException e) {
            throw new IllegalStateException(e);
        }
        ShipPhysics.Body body = ShipPhysics.body(level, ship);
        int dry = GasScoop.pump(level, ship, body);
        level.setBlock(scoop, Content.METHANE_BLOCK.get().defaultBlockState(), Block.UPDATE_CLIENTS);
        int wet = GasScoop.pump(level, ship, body), held = ShipPhysics.fuel(level, body);
        level.setBlock(scoop, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
        ShipyardData.get(level).remove(ship.plot());
        helper.assertTrue(dry == 0 && wet == GasScoop.PUMPED && held == wet, "dry " + dry + ", wet " + wet + ", in the tank " + held);
        helper.succeed();
    }

    /**
     * The gantry strengthens a docked 3×3×3 cube of planks: 26 outer blocks take four ingots, then the pressure leaves it alone, while
     * it eats a bare one; broken off half way it hands the titanium back and lets the ship go.
     */
    public static void plating(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos gantry = helper.absolutePos(new BlockPos(1, 2, 0)), first = gantry.south();
        level.setBlock(gantry, Content.GANTRY.get().defaultBlockState().setValue(de.spacers.power.ElectrolyzerBlock.FACING, net.minecraft.core.Direction.NORTH), Block.UPDATE_ALL);
        for (int i = 0; i < 5; i++) for (int row : new int[] {0, 6}) {
            level.setBlock(first.offset(row, 0, i), Content.GANTRY_RAIL.get().defaultBlockState()
                    .setValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_AXIS, net.minecraft.core.Direction.Axis.Z), Block.UPDATE_ALL);
        }
        BlockPos low = first.offset(2, 0, 1); // clear of the rails, or they would join the ship
        for (BlockPos p : BlockPos.betweenClosed(low.below(), low.offset(2, -1, 2))) level.setBlock(p, Blocks.STONE.defaultBlockState(), Block.UPDATE_ALL);
        for (BlockPos p : BlockPos.betweenClosed(low, low.offset(2, 2, 2))) level.setBlock(p, Blocks.OAK_PLANKS.defaultBlockState(), Block.UPDATE_ALL);
        Ship ship;
        try {
            ship = Shipyard.assemble(level, low);
        } catch (CommandSyntaxException e) {
            throw new IllegalStateException(e);
        }
        int plot = ship.plot();
        ShipyardData data = ShipyardData.get(level);
        var player = de.spacers.platform.Platform.get().fakePlayer(level);
        player.setGameMode(net.minecraft.world.level.GameType.SURVIVAL);
        player.getInventory().add(new net.minecraft.world.item.ItemStack(Content.TITANIUM_INGOT.get(), 10));
        GantryBlockEntity be = (GantryBlockEntity) level.getBlockEntity(gantry);
        be.energy.set(50_000);
        Runnable start = () -> {
            be.use(player);
            be.start(player, true);
        };
        start.run();
        helper.startSequence()
                .thenExecute(() -> helper.assertTrue(be.running() && data.get(plot).held() && player.getInventory().countItem(Content.TITANIUM_INGOT.get()) == 6, "at work, four ingots paid"))
                .thenWaitUntil(() -> helper.assertTrue(data.get(plot).plated() == 26, "strengthened: " + data.get(plot).plated()))
                .thenExecute(() -> {
                    Ship done = data.get(plot);
                    helper.assertTrue(!done.held() && be.energy.amount() < 49_500, "free again, power used");
                    java.util.Set<BlockPos> hull = Reentry.hull(level, done);
                    double safe = UranusHazards.crush(240, UranusHazards.bare(done, hull.size(), 0)), bare = UranusHazards.crush(240, UranusHazards.bare(done.withPlated(0), hull.size(), 0));
                    helper.assertTrue(hull.size() == 26 && safe == 0 && bare == UranusHazards.CRUSH && UranusHazards.crush(-60, 1) == 0, "safe " + safe + ", bare " + bare);
                    for (int i = 0; i < 100; i++) UranusHazards.press(level, done, hull, safe);
                    helper.assertTrue(count(level, done.min(), done.max()) == 27, "nothing crushed");
                    data.put(done.withPlated(0));
                })
                .thenWaitUntil(() -> helper.assertTrue(!be.running(), "bridge parked"))
                .thenExecute(start)
                .thenIdle(70)
                .thenExecute(() -> {
                    helper.assertTrue(be.running(), "at work again");
                    level.destroyBlock(gantry, false);
                    int back = level.getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, new net.minecraft.world.phys.AABB(gantry).inflate(3), e -> e.getItem().is(Content.TITANIUM_INGOT.get()))
                            .stream().mapToInt(e -> e.getItem().getCount()).sum();
                    Ship free = data.get(plot);
                    helper.assertTrue(back == 4 && !free.held() && free.plated() == 0, "titanium back: " + back);
                    for (int i = 0; i < 100; i++) UranusHazards.press(level, free, Reentry.hull(level, free), UranusHazards.CRUSH);
                    int left = count(level, free.min(), free.max());
                    data.remove(plot);
                    helper.assertTrue(left < 5, "a bare one is crushed, left " + left);
                })
                .thenSucceed();
    }

    /** Four of five rivetlings settle on a bare 3×3×3 cube, hold off all of the pressure, turn along with it, and go once it is strengthened. */
    public static void rivetlings(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos low = helper.absolutePos(new BlockPos(2, 3, 2));
        for (BlockPos p : BlockPos.betweenClosed(low, low.offset(2, 2, 2))) level.setBlock(p, Blocks.OAK_PLANKS.defaultBlockState(), Block.UPDATE_ALL);
        ShipyardData data = ShipyardData.get(level);
        int plot;
        try {
            Ship ship = Shipyard.assemble(level, low);
            plot = ship.plot();
            data.put(ship.withHeld(true));
        } catch (CommandSyntaxException e) {
            throw new IllegalStateException(e);
        }
        for (int x = low.getX() - 16 >> 4; x <= low.getX() + 16 >> 4; x++) for (int z = low.getZ() - 16 >> 4; z <= low.getZ() + 16 >> 4; z++) level.setChunkForced(x, z, true); // else some of them never tick
        java.util.function.Supplier<java.util.List<de.spacers.mob.UranusMob.Rivetling>> all = () -> level.getEntitiesOfClass(de.spacers.mob.UranusMob.Rivetling.class, new net.minecraft.world.phys.AABB(low).inflate(24));
        helper.startSequence()
                .thenWaitUntil(() -> {
                    for (int i = 0; i < 4; i++) helper.assertTrue(level.isPositionEntityTicking(low.offset(i % 2 * 24 - 12, 0, i / 2 * 24 - 12)), "its chunks tick");
                })
                .thenExecute(() -> {
                    for (int i = 0; i < 5; i++) {
                        var r = Content.RIVETLING.get().create(level, net.minecraft.world.entity.EntitySpawnReason.COMMAND);
                        r.snapTo(low.getX() - 2 + i, low.getY() + 5, low.getZ() - 2);
                        level.addFreshEntity(r);
                    }
                })
                .thenWaitUntil(() -> {
                    if (level.getGameTime() % 20 == 0) Rivets.settle(level, data.get(plot)); // Uranus' own tick does it there
                    var now = all.get();
                    helper.assertTrue(now.stream().filter(de.spacers.mob.UranusMob.Rivetling::sits).count() == 4, "four sit: " + now.stream().map(r -> r.plot() + " " + r.sits() + " " + r.position().subtract(Vec3.atLowerCornerOf(low))).toList());
                })
                .thenExecute(() -> {
                    Ship ship = data.get(plot);
                    helper.assertTrue(Rivets.held(level, ship) == 32 && UranusHazards.bare(ship, 26, Rivets.held(level, ship)) == 0, "nothing bare, held " + Rivets.held(level, ship));
                    helper.assertTrue(all.get().stream().filter(de.spacers.mob.UranusMob.Rivetling::isFree).count() == 1, "one is not needed");
                    data.put(ship.withPose(Pose.of(ship.pose().x(), ship.pose().y() + 1, ship.pose().z(), 90, 20, 0)));
                })
                .thenIdle(3)
                .thenExecute(() -> {
                    Ship ship = data.get(plot);
                    for (var r : all.get()) if (r.sits()) {
                        double off = r.getBoundingBox().getCenter().distanceTo(Rivets.place(ship, ship.pose(), r.seat(), r.face()));
                        helper.assertTrue(off < 0.01, "off its place by " + off);
                    }
                    data.put(ship.withPlated(26));
                    Rivets.settle(level, data.get(plot));
                    helper.assertTrue(all.get().stream().noneMatch(r -> r.plot() >= 0), "all gone");
                    all.get().forEach(net.minecraft.world.entity.Entity::discard);
                    data.remove(plot);
                })
                .thenSucceed();
    }

    /** Fed with helium-3 the front rider sits down on the bow before the helm, keeps looking east as the ship turns, stays when it moves to another dimension, and goes when it is struck. */
    public static void frontRider(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos low = helper.absolutePos(new BlockPos(2, 3, 2));
        for (BlockPos p : BlockPos.betweenClosed(low, low.offset(6, 0, 2))) level.setBlock(p, Blocks.OAK_PLANKS.defaultBlockState(), Block.UPDATE_ALL);
        level.setBlock(low.offset(1, 1, 1), Content.COCKPIT.get().defaultBlockState().setValue(CockpitBlock.FACING, Direction.EAST), Block.UPDATE_ALL);
        ShipyardData data = ShipyardData.get(level);
        int plot;
        try {
            Ship ship = Shipyard.assemble(level, low);
            plot = ship.plot();
            data.put(ship.withHeld(true));
        } catch (CommandSyntaxException e) {
            throw new IllegalStateException(e);
        }
        Ship built = data.get(plot);
        BlockPos bow = built.anchor().offset(3, 0, 0).atY(built.min().getY());
        helper.assertTrue(bow.equals(Rivets.bow(level, built)), "the bow is ahead of the helm: " + Rivets.bow(level, built) + ", not " + bow);
        for (int x = low.getX() - 16 >> 4; x <= low.getX() + 16 >> 4; x++) for (int z = low.getZ() - 16 >> 4; z <= low.getZ() + 16 >> 4; z++) level.setChunkForced(x, z, true);
        var rider = Content.FRONT_RIDER.get().create(level, net.minecraft.world.entity.EntitySpawnReason.COMMAND);
        var player = helper.makeMockPlayer(net.minecraft.world.level.GameType.SURVIVAL);
        helper.startSequence()
                .thenWaitUntil(() -> {
                    for (int i = 0; i < 4; i++) helper.assertTrue(level.isPositionEntityTicking(low.offset(i % 2 * 24 - 12, 0, i / 2 * 24 - 12)), "its chunks tick");
                })
                .thenExecute(() -> {
                    rider.snapTo(low.getX(), low.getY() + 4, low.getZ());
                    level.addFreshEntity(rider);
                    player.setPos(rider.position());
                    player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new net.minecraft.world.item.ItemStack(Content.HELIUM3.get()));
                    rider.interact(player, net.minecraft.world.InteractionHand.MAIN_HAND, Vec3.ZERO);
                    helper.assertTrue(player.getMainHandItem().isEmpty() && rider.plot() == plot, "makes for the ship");
                })
                .thenWaitUntil(() -> helper.assertTrue(rider.sits() && rider.seat().equals(bow), "sits on the bow"))
                .thenExecute(() -> {
                    Ship ship = data.get(plot);
                    data.put(ship.withPose(Pose.of(ship.pose().x(), ship.pose().y() + 1, ship.pose().z(), 70, 0, 0)));
                })
                .thenIdle(3)
                .thenExecute(() -> {
                    Ship ship = data.get(plot);
                    helper.assertTrue(rider.position().distanceTo(Rivets.place(ship, ship.pose(), bow, Direction.UP)) < 0.01 && rider.getYRot() == -90, "rides along, looks east: " + rider.getYRot());
                    Space.move(level, ship, level, Pose.of(ship.pose().x(), ship.pose().y() + 2, ship.pose().z(), 70, 0, 0)); // as over the space boundary: a new place in the shipyard
                    helper.assertTrue(rider.sits() && rider.plot() != plot && rider.seat().equals(Rivets.bow(level, data.get(rider.plot()))), "still on the bow: " + rider.plot() + " " + rider.seat());
                })
                .thenIdle(3)
                .thenExecute(() -> {
                    int now = rider.plot();
                    helper.assertTrue(rider.sits(), "stays there");
                    rider.hurtServer(level, level.damageSources().generic(), 1);
                    helper.assertTrue(!rider.sits() && rider.plot() < 0, "gone");
                    rider.discard();
                    data.remove(now);
                })
                .thenSucceed();
    }

    /** The ghost ship hangs level on its own engines once it is let go, needs no plates against the pressure, and leaves nothing behind when it goes with its storm. */
    public static void ghostShip(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos at = helper.absolutePos(new BlockPos(0, 40, 0));
        ShipyardData data = ShipyardData.get(level);
        Ship built = GhostShip.build(level, data, new Pose(at.getX() + 0.5, at.getY() + 0.5, at.getZ() + 0.5, 0f), 0);
        helper.assertTrue(UranusHazards.bare(built, Reentry.hull(level, built).size(), 0) == 0, "strengthened");
        hangs(helper, at, built);
    }

    /** The ship of the winter camp on Triton does too (Teil 13zz14). */
    public static void campShip(GameTestHelper helper) {
        BlockPos at = helper.absolutePos(new BlockPos(0, 60, 0));
        hangs(helper, at, CampShip.build(helper.getLevel(), ShipyardData.get(helper.getLevel()), new Pose(at.getX() + 0.5, at.getY() + 0.5, at.getZ() + 0.5, 0f)));
    }

    /** Clears a ship away that a test left: Fabric's test world is used again. */
    public static void scrap(ServerLevel level, int plot) {
        Shipyard.scrap(level, ShipyardData.get(level).get(plot));
    }

    private static void hangs(GameTestHelper helper, BlockPos at, Ship built) {
        ServerLevel level = helper.getLevel();
        ShipyardData data = ShipyardData.get(level);
        int plot = built.plot();
        helper.assertTrue(ShipPhysics.fuel(level, data.body(level, built)) == ShipPhysics.capacity(level, data.body(level, built)), "tanks full");
        for (int x = at.getX() - 48 >> 4; x <= at.getX() + 48 >> 4; x++) for (int z = at.getZ() - 32 >> 4; z <= at.getZ() + 32 >> 4; z++) level.setChunkForced(x, z, true);
        helper.startSequence()
                .thenWaitUntil(() -> {
                    for (int i = 0; i < 4; i++) helper.assertTrue(level.isPositionEntityTicking(at.offset(i % 2 * 80 - 40, 0, i / 2 * 40 - 20)), "its chunks tick");
                })
                .thenExecute(() -> data.put(data.get(plot).withHeld(false)))
                .thenIdle(100)
                .thenExecute(() -> {
                    Ship ship = data.get(plot);
                    double tilt = Pose.angle(built.pose().rot(), ship.pose().rot());
                    helper.assertTrue(tilt < 0.5 && Math.abs(ship.pose().y() - built.pose().y()) < 0.5 && Math.hypot(ship.pose().x() - built.pose().x(), ship.pose().z() - built.pose().z()) < 0.5,
                            "hangs level: tilt " + tilt + ", at " + ship.pose());
                    Shipyard.scrap(level, ship);
                    helper.assertTrue(data.get(plot) == null && count(level, ship.min(), ship.max()) == 0, "gone without a trace");
                })
                .thenSucceed();
    }

    private static int count(ServerLevel level, BlockPos from, BlockPos to) {
        int n = 0;
        for (BlockPos p : BlockPos.betweenClosed(from, to)) if (!level.getBlockState(p).isAir()) n++;
        return n;
    }
}
