package de.spacers.ship;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;

/** {@code /spacers ship assemble|disassemble|move|rotate|spin|drift|assist|hold|release|list} - ships in the dimension of the command source. */
public final class ShipCommands {
    private ShipCommands() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("spacers").requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                .then(Commands.literal("ship")
                        .then(Commands.literal("assemble").then(Commands.argument("pos", BlockPosArgument.blockPos()).executes(c -> {
                            Ship ship = Shipyard.assemble(c.getSource().getLevel(), BlockPosArgument.getLoadedBlockPos(c, "pos"));
                            return report(c, ship);
                        })))
                        .then(Commands.literal("disassemble").then(id().executes(c -> {
                            Ship ship = ship(c);
                            Shipyard.disassemble(c.getSource().getLevel(), ship);
                            c.getSource().sendSuccess(() -> Component.translatable("commands.spacers.ship.disassembled", ship.plot()), true);
                            return 1;
                        })))
                        .then(Commands.literal("move").then(id().then(Commands.argument("pos", Vec3Argument.vec3(false)).executes(c -> {
                            Ship ship = ship(c);
                            Vec3 v = Vec3Argument.getVec3(c, "pos");
                            return update(c, ship.withPose(new Pose(v.x, v.y, v.z, ship.pose().yaw())));
                        }))))
                        .then(Commands.literal("rotate").then(id().then(Commands.argument("yaw", FloatArgumentType.floatArg()).executes(c -> {
                            Pose p = ship(c).pose();
                            return update(c, ship(c).withPose(new Pose(p.x(), p.y(), p.z(), FloatArgumentType.getFloat(c, "yaw") % 360f)));
                        }))))
                        .then(Commands.literal("spin").then(id().then(Commands.argument("degreesPerTick", FloatArgumentType.floatArg(-90, 90)).executes(c ->
                                update(c, ship(c).withSpin(FloatArgumentType.getFloat(c, "degreesPerTick")))))))
                        .then(Commands.literal("drift").then(id().then(Commands.argument("blocksPerTick", Vec3Argument.vec3(false)).executes(c ->
                                update(c, ship(c).withDrift(Vec3Argument.getVec3(c, "blocksPerTick")))))))
                        .then(Commands.literal("assist").then(id().then(Commands.argument("on", com.mojang.brigadier.arguments.BoolArgumentType.bool()).executes(c ->
                                update(c, ship(c).withAssist(com.mojang.brigadier.arguments.BoolArgumentType.getBool(c, "on")))))))
                        .then(Commands.literal("hold").then(id().executes(c -> update(c, ship(c).withHeld(true)))))
                        .then(Commands.literal("release").then(id().executes(c -> update(c, ship(c).withHeld(false)))))
                        .then(Commands.literal("list").executes(c -> {
                            int n = 0;
                            for (Ship ship : ShipyardData.get(c.getSource().getLevel()).all()) n += report(c, ship);
                            if (n == 0) c.getSource().sendSuccess(() -> Component.translatable("commands.spacers.ship.none"), false);
                            return n;
                        }))));
    }

    private static com.mojang.brigadier.builder.RequiredArgumentBuilder<CommandSourceStack, Integer> id() {
        return Commands.argument("id", IntegerArgumentType.integer(0));
    }

    private static Ship ship(CommandContext<CommandSourceStack> c) throws CommandSyntaxException {
        int id = IntegerArgumentType.getInteger(c, "id");
        Ship ship = ShipyardData.get(c.getSource().getLevel()).get(id);
        if (ship == null) throw Shipyard.UNKNOWN.create(id);
        return ship;
    }

    private static int update(CommandContext<CommandSourceStack> c, Ship ship) {
        ShipyardData.get(c.getSource().getLevel()).put(ship);
        return report(c, ship);
    }

    private static int report(CommandContext<CommandSourceStack> c, Ship ship) {
        Pose p = ship.pose();
        c.getSource().sendSuccess(() -> Component.translatable("commands.spacers.ship.info", ship.plot(),
                String.format("%.3f %.3f %.3f", p.x(), p.y(), p.z()), String.format("%.2f", p.yaw()), ship.spin(),
                String.format("%d %d %d", ship.anchor().getX(), ship.anchor().getY(), ship.anchor().getZ())), false);
        return 1;
    }
}
