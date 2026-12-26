package de.spacers.client;

import java.util.Optional;

import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;
import org.joml.Vector3fc;

import com.mojang.blaze3d.platform.InputConstants;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.life.Heat;
import de.spacers.life.JetpackItem;
import de.spacers.life.SpaceSuitItem;
import de.spacers.life.TankSlots;
import de.spacers.life.Weightless;
import de.spacers.ship.AssistPayload;
import de.spacers.ship.CelestialBody;
import de.spacers.ship.JumpCost;
import de.spacers.ship.Nav;
import de.spacers.ship.NavMenu;
import de.spacers.ship.SteerPayload;
import de.spacers.ship.PilotPayload;
import de.spacers.ship.Reentry;
import de.spacers.ship.Seat;
import de.spacers.ship.TransitionPayload;
import de.spacers.world.Neptune;
import de.spacers.world.NeptuneAir;
import net.minecraft.util.Util;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * The pilot's display (speed, altitude, fuel, thrust to weight, flight assist) in the flat "modern" look of SQ-Nuclear's
 * terminals, and the flight assist key.
 */
public final class ShipHud {
    // SQ-Nuclear TermKit modern palette
    private static final int BG = 0xE0202022, HEAD = 0xF019191B, EDGE = 0xFF38383C, TRACK = 0xFF161618;
    private static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF8E8E96, WHITE = 0xFFFFFFFF;
    private static final int GREEN = 0xFF46C46A, AMBER = 0xFFE8A33D, RED = 0xFFE05A5A;
    private static final int W = 118, ROW = 11, HEAD_H = 13;

    static final KeyMapping.Category CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "spacers"));
    static final KeyMapping ASSIST = new KeyMapping("key.spacers.assist", InputConstants.KEY_V, CATEGORY);
    static final KeyMapping TRAVEL = new KeyMapping("key.spacers.travel", InputConstants.KEY_B, CATEGORY);
    static final KeyMapping AUTOPILOT = new KeyMapping("key.spacers.autopilot", InputConstants.KEY_N, CATEGORY);
    static final KeyMapping JUMP = new KeyMapping("key.spacers.jump", InputConstants.KEY_J, CATEGORY);
    static final KeyMapping NOSE_DOWN = new KeyMapping("key.spacers.nose_down", InputConstants.KEY_UP, CATEGORY);
    static final KeyMapping NOSE_UP = new KeyMapping("key.spacers.nose_up", InputConstants.KEY_DOWN, CATEGORY);
    static final KeyMapping ROLL_LEFT = new KeyMapping("key.spacers.roll_left", InputConstants.KEY_LEFT, CATEGORY);
    static final KeyMapping ROLL_RIGHT = new KeyMapping("key.spacers.roll_right", InputConstants.KEY_RIGHT, CATEGORY);

    private static PilotPayload last = new PilotPayload(0, 0, 0, false, Optional.empty(), -1, false);
    /** The ship had a navigation computer and has none now (burnt in re-entry). */
    private static boolean navLost;

    /** Fade after a dimension change ({@link TransitionPayload}): white or black, gone after this many ms. */
    private static final long FADE_MS = 1500;
    private static long fadeStart = -FADE_MS;
    private static int fadeColor;
    /** Clouds rush past after passing through air: down when leaving for space, up when coming in (re-entry). */
    private static int cloudsDir;
    private static final Identifier CLOUDS = Identifier.withDefaultNamespace("textures/environment/clouds.png");
    /** Re-entry glow at the screen edges until then (ms). */
    private static long plasmaEnd;
    private static final int PLASMA = 0xFF7A2E, COLD = 0xFF7BD4FF;
    /** Oxygen gauges: column width, bar height, blue fill; below LOW seconds in all the HUD warns. */
    private static final int GAUGE_COL = 18, GAUGE_H = 40, OXYGEN = 0xFF4FA8E0, HYDROGEN = 0xFF9F8CE6, LOW = 60;

    private ShipHud() {}

    static void receiveTransition(TransitionPayload payload) {
        fadeStart = Util.getMillis();
        fadeColor = payload.reentry() ? PLASMA : payload.glow() ? 0xFFFFFF : 0;
        cloudsDir = payload.reentry() ? -1 : payload.glow() ? 1 : 0;
        if (payload.reentry()) plasmaEnd = fadeStart + Reentry.TICKS * 50L;
    }

    static void renderFade(GuiGraphicsExtractor g, DeltaTracker delta) {
        long now = Util.getMillis(), t = now - fadeStart;
        if (now < plasmaEnd) {
            // flickering bands, strongest at the edge, fading out over the last second
            double strength = Math.min(1, (plasmaEnd - now) / 1000.0) * (0.75 + 0.25 * Math.sin(now / 37.0) * Math.sin(now / 89.0));
            int w = g.guiWidth(), h = g.guiHeight(), bands = 14, step = 4;
            for (int i = 0; i < bands; i++) {
                int a = (int) (150 * strength * (1 - (double) i / bands)) << 24 | PLASMA, o = i * step;
                g.fill(o, o, w - o, o + step, a);
                g.fill(o, h - o - step, w - o, h - o, a);
                g.fill(o, o + step, o + step, h - o - step, a);
                g.fill(w - o - step, o + step, w - o, h - o - step, a);
            }
        }
        if (t >= FADE_MS) return;
        double f = (double) t / FADE_MS;
        int w = g.guiWidth(), h = g.guiHeight();
        if (cloudsDir == 0) {
            g.fill(0, 0, w, h, (int) (255 * (1 - f)) << 24 | fadeColor);
            return;
        }
        // a short white-out, then vanilla's blocky clouds in two layers sweep across the screen and thin out
        g.fill(0, 0, w, h, (int) (255 * Math.max(0, 1 - 3 * f)) << 24 | fadeColor);
        for (int layer = 0; layer < 2; layer++) {
            int cells = 24 + 24 * layer, rows = cells * h / Math.max(1, w); // texture pixels across the screen: near layer coarse
            float v = (float) (64 * layer + (cloudsDir > 0 ? 1 - f : f) * (128 - rows));
            float alpha = (float) ((1 - f) * (layer == 0 ? 0.9 : 0.6));
            g.blit(RenderPipelines.GUI_TEXTURED, CLOUDS, 0, 0, 96 * layer, v, w, h, cells, rows, 256, 256, ARGB.white(alpha));
        }
    }

    static void receive(PilotPayload payload) {
        if (last.nav() && !payload.nav()) navLost = true;
        else if (payload.nav()) navLost = false;
        last = payload;
    }

    static void tick() {
        boolean seated = Minecraft.getInstance().player != null && Minecraft.getInstance().player.getVehicle() instanceof Seat;
        if (!seated) {
            navLost = false;
            last = new PilotPayload(0, 0, 0, false, Optional.empty(), -1, false);
        }
        while (ASSIST.consumeClick()) if (seated || Minecraft.getInstance().player != null && !pack(Minecraft.getInstance().player).isEmpty()) SpaceRSClient.send(new AssistPayload(AssistPayload.ASSIST));
        while (TRAVEL.consumeClick()) if (seated) SpaceRSClient.send(new AssistPayload(AssistPayload.TRAVEL));
        while (AUTOPILOT.consumeClick()) if (seated) SpaceRSClient.send(new AssistPayload(AssistPayload.AUTOPILOT));
        while (JUMP.consumeClick()) if (seated) SpaceRSClient.send(new AssistPayload(AssistPayload.JUMP));
        if (seated) SpaceRSClient.send(new SteerPayload((byte) ((NOSE_UP.isDown() ? SteerPayload.PITCH_UP : 0)
                | (NOSE_DOWN.isDown() ? SteerPayload.PITCH_DOWN : 0) | (ROLL_LEFT.isDown() ? SteerPayload.ROLL_LEFT : 0)
                | (ROLL_RIGHT.isDown() ? SteerPayload.ROLL_RIGHT : 0))));
    }

    static void render(GuiGraphicsExtractor g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || !(mc.player.getVehicle() instanceof Seat)) return;
        ClientShips.Entry e = ClientShips.riding(mc.player.position());
        if (e == null) return;
        Font font = mc.font;
        Registry<CelestialBody> bodies = mc.level.registryAccess().lookup(CelestialBody.REGISTRY).orElse(null);
        CelestialBody target = bodies == null ? null : last.target().flatMap(bodies::getOptional).orElse(null);
        boolean drive = last.jumpEnergy() >= 0;
        int x = 6, y = 6, h = HEAD_H + (target != null ? 9 : 6) * ROW + (drive ? ROW : 0) + (navLost ? ROW : 0) + 6;

        g.fill(x, y, x + W, y + h, EDGE);
        g.fill(x + 1, y + 1, x + W - 1, y + h - 1, BG);
        g.fill(x + 1, y + 1, x + W - 1, y + HEAD_H, HEAD);
        g.fill(x + 1, y + HEAD_H, x + W - 1, y + HEAD_H + 1, EDGE);
        boolean assist = e.ship.assist();
        g.text(font, Component.translatable("hud.spacers.assist"), x + 5, y + 3, MUTED, false);
        Component state = Component.translatable(assist ? "hud.spacers.on" : "hud.spacers.off");
        g.fill(x + W - 6 - font.width(state) - 4, y + 3, x + W - 4, y + HEAD_H - 2, assist ? GREEN : EDGE);
        g.text(font, state, x + W - 6 - font.width(state) - 2, y + 3, assist ? 0xFF14171D : MUTED, false);

        int ry = y + HEAD_H + 4;
        double speed = e.ship.drift().length() * 20;
        row(g, font, x, ry, "hud.spacers.speed", String.format("%.1f m/s", speed), TEXT);
        row(g, font, x, ry += ROW, "hud.spacers.altitude", String.format("%.0f m", e.cur.y()), TEXT);
        float twr = last.thrustToWeight();
        row(g, font, x, ry += ROW, "hud.spacers.twr", Float.isInfinite(twr) ? "∞" : String.format("%.2f", twr), twr > 1 ? GREEN : RED);

        // switched on (the autopilot switches it on too) but out of open system space: the drive waits
        boolean travelOn = e.ship.travel() || e.ship.autopilot();
        String travel = !travelOn ? "hud.spacers.off" : last.travelling() ? "hud.spacers.on" : "hud.spacers.standby";
        row(g, font, x, ry += ROW, "hud.spacers.travel", Component.translatable(travel).getString(),
                !travelOn ? MUTED : last.travelling() ? GREEN : AMBER);
        row(g, font, x, ry += ROW, "hud.spacers.autopilot", Component.translatable(e.ship.autopilot() ? "hud.spacers.on" : "hud.spacers.off").getString(),
                e.ship.autopilot() ? GREEN : MUTED);
        if (drive) jump(g, font, x, ry += ROW, e, bodies, target, delta);

        ry += ROW;
        g.text(font, Component.translatable("hud.spacers.fuel"), x + 5, ry, MUTED, false);
        int bx = x + 48, bw = W - 53;
        float f = last.capacity() == 0 ? 0 : (float) last.fuel() / last.capacity();
        g.fill(bx, ry, bx + bw, ry + 7, TRACK);
        g.fill(bx, ry, bx + Mth.ceil(bw * f), ry + 7, f > 0.25f ? GREEN : f > 0 ? AMBER : RED);
        if (last.fuel() == 0) g.text(font, Component.translatable("hud.spacers.no_fuel"), bx + 2, ry, WHITE, false);
        if (navLost) g.text(font, Component.translatable("hud.spacers.nav_lost"), x + 5, ry + ROW, RED, false);
        if (target != null) course(g, font, x, ry + ROW + (navLost ? ROW : 0), e, bodies, target, delta, y + h + 3 + 2 * ROW + 8); // panel and key lines end there

        var o = mc.options;
        Component keys = Component.translatable("hud.spacers.keys", o.keyUp.getTranslatedKeyMessage(), o.keyDown.getTranslatedKeyMessage(),
                o.keyLeft.getTranslatedKeyMessage(), o.keyRight.getTranslatedKeyMessage(), o.keyJump.getTranslatedKeyMessage(),
                o.keySprint.getTranslatedKeyMessage());
        Component keys2 = Component.translatable("hud.spacers.keys2", NOSE_UP.getTranslatedKeyMessage(), NOSE_DOWN.getTranslatedKeyMessage(),
                ROLL_LEFT.getTranslatedKeyMessage(), ROLL_RIGHT.getTranslatedKeyMessage(), ASSIST.getTranslatedKeyMessage(), TRAVEL.getTranslatedKeyMessage(),
                AUTOPILOT.getTranslatedKeyMessage(), JUMP.getTranslatedKeyMessage(), o.keyShift.getTranslatedKeyMessage());
        g.text(font, keys, x, y + h + 3, MUTED, true);
        g.text(font, keys2, x, y + h + 3 + ROW, MUTED, true);
    }

    /**
     * Navigation rows (Teil 14a): target, distance and arrival time. In system space the distance runs to the target's
     * atmosphere and a marker shows where it is; on another body to its space boundary (the climb out).
     */
    private static void course(GuiGraphicsExtractor g, Font font, int x, int ry, ClientShips.Entry e, Registry<CelestialBody> bodies,
            CelestialBody target, DeltaTracker delta, int hudBottom) {
        Minecraft mc = Minecraft.getInstance();
        Identifier id = bodies.getKey(target);
        row(g, font, x, ry, "hud.spacers.target", Component.translatable("body." + id.getNamespace() + "." + id.getPath()).getString(), TEXT);
        Vector3d pos = new Vector3d(e.cur.x(), e.cur.y(), e.cur.z()), v = new Vector3d(e.ship.drift().x, e.ship.drift().y, e.ship.drift().z).mul(20);
        String label = "hud.spacers.distance";
        double distance, closing;
        if (mc.level.dimension() == CelestialBody.SYSTEM) {
            Vector3d centre = target.centre(bodies, mc.level.getGameTime() + delta.getGameTimeDeltaPartialTick(false));
            distance = Nav.distance(pos, centre, NavMenu.reach(target));
            // shortcut: closing speed ignores the target's own orbit (≤ 12 m/s, travel drive 200 m/s); add it for the autopilot if arrival times jump
            closing = v.dot(new Vector3d(centre).sub(pos).normalize());
            marker(g, font, mc.gameRenderer.mainCamera(), centre, hudBottom);
        } else {
            CelestialBody here = CelestialBody.of(mc.level);
            if (here == target || here != null && here.isRing() && here.parent().equals(java.util.Optional.of(id))) {
                row(g, font, x, ry + ROW, "hud.spacers.distance", Component.translatable("hud.spacers.arrived").getString(), GREEN);
                if (mc.level.dimension() == Neptune.DIMENSION) darkSpot(g, font, x, ry + 2 * ROW, pos, mc);
                return;
            }
            if (here == null || here.spaceBoundary().isEmpty()) return;
            label = "hud.spacers.climb";
            distance = Math.max(0, here.spaceBoundary().get() - pos.y);
            closing = v.y;
        }
        row(g, font, x, ry + ROW, label, metres(distance), TEXT);
        double eta = Nav.eta(distance, closing);
        row(g, font, x, ry + 2 * ROW, "hud.spacers.eta", clock(eta), Double.isNaN(eta) ? MUTED : TEXT);
    }

    /** On Neptune: how far off the dark spot is and which way from where we look (docs/planeten/neptun.md). */
    private static void darkSpot(GuiGraphicsExtractor g, Font font, int x, int y, Vector3d pos, Minecraft mc) {
        NeptuneAir.Spot spot = NeptuneAir.spot(mc.level.getGameTime());
        double[] to = spot.from(pos.x, pos.z);
        double right = Math.toDegrees(Math.atan2(-to[0], to[1])) - mc.gameRenderer.mainCamera().yRot();
        row(g, font, x, y, "hud.spacers.dark_spot", metres(Math.hypot(to[0], to[1])) + " " + "↑↗→↘↓↙←↖".charAt(Math.floorMod(Math.round(right / 45), 8)), TEXT);
    }

    /**
     * Jump drive row (Teil 14c): in system space with a target what the jump costs, green when the drives and the
     * pilot's crystals cover it; otherwise the power stored.
     */
    private static void jump(GuiGraphicsExtractor g, Font font, int x, int ry, ClientShips.Entry e, @Nullable Registry<CelestialBody> bodies,
            @Nullable CelestialBody target, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (target == null || mc.level.dimension() != CelestialBody.SYSTEM) {
            row(g, font, x, ry, "hud.spacers.jump", power(last.jumpEnergy()), MUTED);
            return;
        }
        Vector3d centre = target.centre(bodies, mc.level.getGameTime() + delta.getGameTimeDeltaPartialTick(false));
        double d = JumpCost.distance(new Vector3d(e.cur.x(), e.cur.y(), e.cur.z()), centre, NavMenu.reach(target));
        int fe = JumpCost.energy(d), n = JumpCost.crystals(d);
        boolean ready = last.jumpEnergy() >= fe && (mc.player.hasInfiniteMaterials() || mc.player.getInventory().countItem(Content.JUMP_CRYSTAL.get()) >= n);
        row(g, font, x, ry, "hud.spacers.jump", Component.translatable("hud.spacers.jump_cost", power(fe), n).getString(), ready ? GREEN : AMBER);
    }

    static String power(int fe) {
        return fe < 1000 ? fe + " FE" : fe < 1_000_000 ? String.format("%.0fk FE", fe / 1000.0) : String.format("%.1fM FE", fe / 1e6);
    }

    static String metres(double d) {
        return d < 1000 ? String.format("%.0f m", d) : String.format("%.1f km", d / 1000);
    }

    /** Seconds as m:ss or h:mm:ss, NaN (never) as a dash. */
    static String clock(double seconds) {
        if (Double.isNaN(seconds)) return "–";
        long t = Math.round(seconds);
        return t >= 3600 ? String.format("%d:%02d:%02d", t / 3600, t / 60 % 60, t % 60) : String.format("%d:%02d", t / 60, t % 60);
    }

    /** A diamond where the target's centre is on screen; off screen (or behind) pushed to the edge in its direction, amber. */
    private static void marker(GuiGraphicsExtractor g, Font font, Camera cam, Vector3d centre, int hudBottom) {
        var c = cam.position();
        Vector3d d = new Vector3d(centre).sub(c.x, c.y, c.z);
        Vector3fc f = cam.forwardVector(), up = cam.upVector(), left = cam.leftVector();
        double depth = d.x * f.x() + d.y * f.y() + d.z * f.z();
        double right = -(d.x * left.x() + d.y * left.y() + d.z * left.z()), high = d.x * up.x() + d.y * up.y() + d.z * up.z();
        int w = g.guiWidth(), h = g.guiHeight(), margin = 12;
        double k = h / 2.0 / Math.tan(Math.toRadians(cam.getFov()) / 2), sx = 0, sy = 0;
        if (depth > 0) {
            sx = w / 2.0 + right / depth * k;
            sy = h / 2.0 - high / depth * k;
        }
        boolean on = depth > 0 && sx >= margin && sx <= w - margin && sy >= margin && sy <= h - margin;
        if (!on) {
            double ax = right, ay = -high;
            if (Math.abs(ax) + Math.abs(ay) < 1e-9) ay = 1; // straight behind: point down
            double s = Math.min((w / 2.0 - margin) / Math.abs(ax), (h / 2.0 - margin) / Math.abs(ay));
            sx = w / 2.0 + ax * s;
            sy = h / 2.0 + ay * s;
            if (sx < 6 + W + margin && sy < hudBottom + margin) sy = hudBottom + margin; // not over the HUD panel
        }
        int mx = (int) sx, my = (int) sy, color = on ? GREEN : AMBER;
        for (int i = 0; i <= 5; i++) { // hollow diamond, 11 px
            g.fill(mx - i, my - 5 + i, mx - i + 1, my - 4 + i, color);
            g.fill(mx + i, my - 5 + i, mx + i + 1, my - 4 + i, color);
            g.fill(mx - i, my + 5 - i, mx - i + 1, my + 6 - i, color);
            g.fill(mx + i, my + 5 - i, mx + i + 1, my + 6 - i, color);
        }
    }

    /**
     * Oxygen like Galacticraft's: top right (below the effect icons), one upright gauge each for the two bottle slots
     * (the suit counts only into the time) and the jetpack, the time left and the temperature under them, and a blinking warning when it runs low.
     */
    static void renderOxygen(GuiGraphicsExtractor g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;
        Font font = mc.font;
        int right = g.guiWidth() - 4, y = 4;
        // vanilla draws good effects in a row at the top right, bad ones in a row below
        boolean good = false, bad = false;
        for (MobEffectInstance e : mc.player.getActiveEffects())
            if (e.showIcon()) {
                if (e.getEffect().value().isBeneficial()) good = true;
                else bad = true;
            }
        y += (good ? 25 : 0) + (bad ? 25 : 0);
        Integer suit = SpaceSuitItem.piece(mc.player, EquipmentSlot.CHEST).get(Content.OXYGEN.get());
        if (suit != null) {
            // gauges for the two bottle slots only; the suit's own oxygen just counts into the time
            ItemStack[] icons = {ItemStack.EMPTY, ItemStack.EMPTY};
            int[] amounts = {-1, -1};
            for (int i = 0; i < TankSlots.SIZE; i++) {
                ItemStack s = TankSlots.of(mc.player).getItem(i);
                if (s.is(Content.OXYGEN_TANK.get())) {
                    icons[i] = s;
                    amounts[i] = s.getOrDefault(Content.OXYGEN.get(), 0);
                }
            }
            int x = right - 2 * GAUGE_COL;
            for (int k = 0; k < 2; k++) gauge(g, x + k * GAUGE_COL, y, amounts[k] / (float) SpaceSuitItem.CAPACITY, OXYGEN, icons[k]);
        }
        // left of them the jetpack's hydrogen, and how fast one floats (amber while its brake is off)
        ItemStack pack = pack(mc.player);
        if (!pack.isEmpty()) {
            int x = right - 3 * GAUGE_COL;
            gauge(g, x, y, JetpackItem.hydrogen(pack) / (float) JetpackItem.CAPACITY, HYDROGEN, pack);
            if (Weightless.is(mc.player)) {
                String speed = String.format("%.1f m/s", mc.player.getDeltaMovement().length() * 20);
                g.text(font, speed, x - 3 - font.width(speed), y, JetpackItem.brakeOff(pack) ? AMBER : WHITE, true);
            }
        }
        if (suit != null || !pack.isEmpty()) y += GAUGE_H + 20;
        if (suit != null) {
            int oxygen = suit;
            for (int i = 0; i < TankSlots.SIZE; i++) oxygen += TankSlots.of(mc.player).getItem(i).getOrDefault(Content.OXYGEN.get(), 0);
            boolean full = SpaceSuitItem.isWornFully(mc.player);
            String value = full ? String.format("%d:%02d", oxygen / 60, oxygen % 60)
                    : Component.translatable("hud.spacers.suit_open").getString();
            g.text(font, value, right - font.width(value), y, !full ? AMBER : oxygen < LOW ? RED : WHITE, true);
            y += 11;
            // Galacticraft's warning: blinking in the middle while the oxygen runs out
            if (full && oxygen < LOW && mc.level.getGameTime() / 10 % 2 == 0) {
                Component warn = Component.translatable("hud.spacers.oxygen_low");
                g.text(font, warn, (g.guiWidth() - font.width(warn)) / 2, g.guiHeight() / 2 + 20, RED, true);
            }
        }
        Double temp = Heat.temperature(mc.level, mc.player.getEyePosition());
        if (temp != null) {
            boolean ok = Heat.bearable(temp, mc.player);
            String value = String.format("%+.0f °C", temp);
            g.text(font, value, right - font.width(value), y, ok ? WHITE : temp < 0 ? 0xFF000000 | COLD : RED, true);
        }
    }

    /** What the player wears on the back, a jetpack or nothing. */
    private static ItemStack pack(Player player) {
        return TankSlots.of(player).getItem(TankSlots.BACK);
    }

    /** One upright gauge with the item under it, filled to {@code f} (0 to 1, below 0 = empty slot). */
    private static void gauge(GuiGraphicsExtractor g, int x, int y, float f, int color, ItemStack icon) {
        int bx = x + (GAUGE_COL - 8) / 2;
        g.fill(bx - 1, y - 1, bx + 9, y + GAUGE_H + 1, 0xFF000000);
        g.fill(bx, y, bx + 8, y + GAUGE_H, 0xFF2B2B2B);
        if (f > 0) {
            int h = Mth.ceil(GAUGE_H * Math.min(1, f));
            g.fill(bx, y + GAUGE_H - h, bx + 8, y + GAUGE_H, f > 0.25f ? color : f > 0.1f ? AMBER : RED);
            g.fill(bx, y + GAUGE_H - h, bx + 2, y + GAUGE_H, 0x40FFFFFF); // a highlight down the left, like glass
        }
        for (int t = 1; t < 4; t++) g.fill(bx + 5, y + t * GAUGE_H / 4, bx + 8, y + t * GAUGE_H / 4 + 1, 0x80000000); // scale marks
        if (!icon.isEmpty()) g.fakeItem(icon, x + (GAUGE_COL - 16) / 2, y + GAUGE_H + 3);
    }

    private static void row(GuiGraphicsExtractor g, Font font, int x, int y, String label, String value, int color) {
        g.text(font, Component.translatable(label), x + 5, y, MUTED, false);
        g.text(font, value, x + W - 5 - font.width(value), y, color, false);
    }
}
