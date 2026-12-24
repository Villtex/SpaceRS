package de.spacers.ship;

import com.mojang.brigadier.exceptions.CommandSyntaxException;

import de.spacers.Content;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * GameTests of dimension rules for ships (the test server has no dimensions of its own). {@code spacers:ring_ram}: {@link RingHazards#ram}
 * takes blocks off ships, so it must take the right ones. {@code spacers:methane_scoop}: {@link GasScoop#pump}.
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

    private static int count(ServerLevel level, BlockPos from, BlockPos to) {
        int n = 0;
        for (BlockPos p : BlockPos.betweenClosed(from, to)) if (!level.getBlockState(p).isAir()) n++;
        return n;
    }
}
