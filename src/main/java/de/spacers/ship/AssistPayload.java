package de.spacers.ship;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.life.JetpackItem;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * From a pilot: switch flight assist, the travel drive or the autopilot ({@code mode}) of the ship they sit in on or off,
 * or jump ({@link #JUMP}). On foot {@link #ASSIST} switches the brake of the {@link JetpackItem}.
 */
public record AssistPayload(int mode) implements CustomPacketPayload {
    public static final int ASSIST = 0, TRAVEL = 1, AUTOPILOT = 2, JUMP = 3;
    public static final Type<AssistPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "assist"));
    public static final StreamCodec<ByteBuf, AssistPayload> CODEC = ByteBufCodecs.VAR_INT.map(AssistPayload::new, AssistPayload::mode);

    @Override
    public Type<AssistPayload> type() {
        return TYPE;
    }

    public static void handle(AssistPayload payload, IPayloadContext context) {
        if (payload.mode == ASSIST && !context.player().isPassenger()) {
            JetpackItem.toggleBrake(context.player());
            return;
        }
        if (!(context.player().getVehicle() instanceof Seat seat) || !(seat.level() instanceof ServerLevel level)) return;
        Ship ship = seat.ship();
        if (ship == null) return;
        if (payload.mode == JUMP) {
            if (context.player() instanceof ServerPlayer pilot) pilot.sendOverlayMessage(Jump.jump(level, ship, pilot));
            return;
        }
        if (payload.mode == AUTOPILOT && !ship.autopilot()) {
            // checked here so the pilot learns why; the autopilot itself stops for these too
            String why = level.dimension() != CelestialBody.SYSTEM ? "space"
                    : Autopilot.target(level, ShipyardData.get(level).body(level, ship)) == null ? "target" : null;
            if (why != null) {
                context.player().sendOverlayMessage(Component.translatable("message.spacers.autopilot." + why));
                return;
            }
        }
        seat.playSound(Content.COCKPIT_BEEP_SOUND.get(), 0.6f, payload.mode == AUTOPILOT ? 1.2f : payload.mode == TRAVEL ? 0.9f : 1);
        ShipyardData.get(level).put(switch (payload.mode) {
            case TRAVEL -> ship.withTravel(!ship.travel());
            case AUTOPILOT -> ship.withAutopilot(!ship.autopilot());
            default -> ship.withAssist(!ship.assist());
        });
    }
}
