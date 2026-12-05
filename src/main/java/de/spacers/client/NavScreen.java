package de.spacers.client;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import org.joml.Matrix3x2fStack;
import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

import com.mojang.blaze3d.platform.InputConstants;

import de.spacers.ship.CelestialBody;
import de.spacers.ship.Nav;
import de.spacers.ship.NavMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.phys.Vec3;

/**
 * The navigation computer: a monitor (metal casing, dark glass with scan lines) with two tabs. "Targets" lists every
 * body with a fact sheet for the selected one; "System map" draws the system at a slant like Galacticraft's celestial
 * selection (own code and pictures) with the ship and its course, and zooms into a planet's moons. Map, pictures and
 * scan lines are drawn in real screen pixels, not GUI pixels.
 */
public class NavScreen extends AbstractContainerScreen<NavMenu> {
    private static final int HI = 0xFF717B88, LO = 0xFF353C45, FACE = 0xFF4F5762, DEEP = 0xFF24292F;
    private static final int GLASS = 0xFF070A0E, PANEL = 0xFF0E141B, EDGE = 0xFF1F2B39, BAR = 0xFF0B1016, SELECT = 0x603C7FA8;
    private static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF7F8B99, ACCENT = 0xFF7BD4FF, COURSE = 0xFFE8A33D, GREEN = 0xFF46C46A,
            RED = 0xFFE05A5A, DARK = 0xFF14171D, GRID = 0x501C4F9C;
    /** The map seen at a slant like Galacticraft's: turned 45°, then tilted back 55°. */
    private static final double COS45 = Math.sqrt(0.5), TILT = Math.cos(Math.toRadians(55));
    private static final int W = 360, H = 224, BEZEL = 7, CHIN = 14, TAB_H = 14, STATUS_H = 12, LIST_W = 112, ROW = 11;
    private static final long ZOOM_MS = 350;
    private static final String[] TABS = {"gui.spacers.tab_targets", "gui.spacers.tab_map"};
    /** The open tab, kept between openings. */
    private static int tab;

    private final List<Identifier> targets;
    private final Map<Identifier, Boolean> hasIcon = new HashMap<>();
    private final float[] stars = new float[3 * 160];
    /** The body looked at (not yet the course), and the planet whose moons fill the map (null = whole system). */
    private @Nullable Identifier selected, focus;
    private long focusSince;
    private boolean picked, reveal;
    private int scroll;
    /** Bodies on the map this frame: device x, y, pick radius, index into targets. */
    private final List<float[]> drawn = new ArrayList<>();

    public NavScreen(NavMenu menu, Inventory inv, Component title) {
        super(menu, inv, title, W, H);
        targets = NavMenu.targets(inv.player.level());
        Random r = new Random(7);
        for (int i = 0; i < stars.length; i++) stars[i] = r.nextFloat();
    }

    private Registry<CelestialBody> bodies() {
        return minecraft.level.registryAccess().lookupOrThrow(CelestialBody.REGISTRY);
    }

    private static Component name(Identifier id) {
        return Component.translatable("body." + id.getNamespace() + "." + id.getPath());
    }

    private @Nullable Identifier course() {
        return menu.choice() > 0 && menu.choice() <= targets.size() ? targets.get(menu.choice() - 1) : null;
    }

    private static boolean isPlanet(Registry<CelestialBody> bodies, CelestialBody b) {
        return b.parent().flatMap(bodies::getOptional).map(p -> p.parent().isEmpty()).orElse(false);
    }

    private static boolean isMoon(Registry<CelestialBody> bodies, CelestialBody b) {
        return b.parent().isPresent() && !isPlanet(bodies, b);
    }

    private int moons(Identifier id) {
        Registry<CelestialBody> bodies = bodies();
        int n = 0;
        for (Identifier t : targets) if (bodies.getValue(t).parent().equals(Optional.of(id))) n++;
        return n;
    }

    // screen (glass) and content area inside the casing
    private int sx0() { return leftPos + BEZEL; }
    private int sy0() { return topPos + BEZEL; }
    private int sx1() { return leftPos + W - BEZEL; }
    private int sy1() { return topPos + H - CHIN; }
    private int cy0() { return sy0() + TAB_H; }
    private int cy1() { return sy1() - STATUS_H; }

    /** Distance (m) and closing speed (m/s) from the ship to a body, as the HUD works them out; null where none is shown. */
    private double @Nullable [] approach(CelestialBody b) {
        Vec3 p = minecraft.player.position();
        if (minecraft.level.dimension() == CelestialBody.SYSTEM) {
            ClientShips.Entry e = ClientShips.riding(p);
            Vector3d v = e == null ? new Vector3d() : new Vector3d(e.ship.drift().x, e.ship.drift().y, e.ship.drift().z).mul(20);
            Vector3d pos = new Vector3d(p.x, p.y, p.z), centre = b.centre(bodies(), minecraft.level.getGameTime());
            return new double[] {Nav.distance(pos, centre, NavMenu.reach(b)), v.dot(new Vector3d(centre).sub(pos).normalize())};
        }
        CelestialBody here = CelestialBody.of(minecraft.level);
        if (here == null) return null;
        if (b == here) return new double[] {0, 0};
        long t = minecraft.level.getGameTime(); // from a body: centre to centre, the climb out not counted
        return new double[] {Nav.distance(here.centre(bodies(), t), b.centre(bodies(), t), NavMenu.reach(b)), 0};
    }

    // ---------------------------------------------------------------- drawing

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mx, int my, float partial) {
        super.extractBackground(g, mx, my, partial);
        if (!picked && course() != null) { // the menu data arrives after the screen opens
            picked = reveal = true;
            selected = course();
            CelestialBody b = bodies().getValue(selected);
            if (isMoon(bodies(), b)) focus = b.parent().get();
        }
        if (selected == null && !targets.isEmpty()) {
            CelestialBody here = CelestialBody.of(minecraft.level);
            selected = here != null && bodies().getKey(here) != null ? bodies().getKey(here) : targets.get(0);
        }
        drawn.clear();
        casing(g);
        if (tab == 0) targetsTab(g, mx, my);
        else mapTab(g, mx, my, partial);
        buttons(g, mx, my);
        tabBar(g, mx, my);
        statusBar(g);
        glass(g);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor g, int mx, int my) {}

    /** Metal casing in the block's style: bevelled plate, recessed glass, maker plate, vents and LEDs on the chin. */
    private void casing(GuiGraphicsExtractor g) {
        int x0 = leftPos, y0 = topPos, x1 = x0 + W, y1 = y0 + H;
        chamfer(g, x0, y0, x1, y1, 6, FACE, LO);
        g.fill(x0 + 6, y0 + 1, x1 - 6, y0 + 2, HI);
        g.fill(x0 + 1, y0 + 6, x0 + 2, y1 - 6, HI);
        for (int[] c : new int[][] {{x0 + 3, y0 + 3}, {x1 - 5, y0 + 3}, {x0 + 3, y1 - 5}, {x1 - 5, y1 - 5}}) { // screws
            g.fill(c[0], c[1], c[0] + 2, c[1] + 2, LO);
            g.fill(c[0], c[1], c[0] + 1, c[1] + 1, HI);
        }
        int sx0 = sx0(), sy0 = sy0(), sx1 = sx1(), sy1 = sy1();
        g.fill(sx0 - 2, sy0 - 2, sx1 + 2, sy1 + 2, DEEP);
        g.fill(sx0 - 2, sy0 - 2, sx1 + 2, sy0 - 1, LO);
        g.fill(sx0 - 2, sy0 - 2, sx0 - 1, sy1 + 2, LO);
        g.fill(sx0 - 2, sy1 + 1, sx1 + 2, sy1 + 2, HI);
        g.fill(sx1 + 1, sy0 - 2, sx1 + 2, sy1 + 2, HI);
        g.fill(sx0, sy0, sx1, sy1, GLASS);

        String plate = "SPACERS NAV-1";
        g.text(font, plate, x0 + 11, y1 - 10, HI, false); // stamped: light edge below, dark letters above
        g.text(font, plate, x0 + 10, y1 - 11, LO, false);
        int mid = x0 + W / 2;
        for (int i = -3; i <= 3; i++) {
            g.fill(mid + i * 7 - 2, y1 - 9, mid + i * 7 + 3, y1 - 8, LO);
            g.fill(mid + i * 7 - 2, y1 - 8, mid + i * 7 + 3, y1 - 7, HI);
        }
        led(g, x1 - 14, y1 - 9, GREEN, true);
        led(g, x1 - 24, y1 - 9, COURSE, course() != null);
    }

    private static void led(GuiGraphicsExtractor g, int x, int y, int color, boolean on) {
        g.fill(x - 1, y - 1, x + 4, y + 4, LO);
        g.fill(x, y, x + 3, y + 3, on ? color : 0xFF2A2F36);
        if (on) g.fill(x, y, x + 1, y + 1, 0xFFFFFFFF);
    }

    private int[][] tabBoxes() {
        int[][] boxes = new int[TABS.length][];
        int x = sx0() + 3;
        for (int i = 0; i < TABS.length; i++) {
            int w = font.width(Component.translatable(TABS[i])) + 18;
            boxes[i] = new int[] {x, sy0(), x + w, sy0() + TAB_H};
            x += w + 2;
        }
        return boxes;
    }

    private void tabBar(GuiGraphicsExtractor g, int mx, int my) {
        int sx0 = sx0(), sy0 = sy0(), sx1 = sx1();
        g.fill(sx0, sy0, sx1, sy0 + TAB_H, BAR);
        g.fill(sx0, sy0 + TAB_H - 1, sx1, sy0 + TAB_H, EDGE);
        int[][] boxes = tabBoxes();
        for (int i = 0; i < boxes.length; i++) {
            int[] b = boxes[i];
            boolean on = i == tab, hover = in(b, mx, my);
            if (on) {
                g.fill(b[0], b[1] + 2, b[2], b[3], PANEL);
                g.fill(b[0], b[1] + 2, b[2], b[1] + 3, ACCENT);
                g.fill(b[0], b[1] + 2, b[0] + 1, b[3], EDGE);
                g.fill(b[2] - 1, b[1] + 2, b[2], b[3], EDGE);
            } else if (hover) g.fill(b[0], b[1] + 2, b[2], b[3] - 1, 0x18FFFFFF);
            g.centeredText(font, Component.translatable(TABS[i]), (b[0] + b[2]) / 2, b[1] + 4, on || hover ? TEXT : MUTED);
        }
        String clock = LocalTime.now().toString().substring(0, 5);
        g.text(font, clock, sx1 - 6 - font.width(clock), sy0 + 3, MUTED, false);
        boolean blink = Util.getMillis() / 600 % 2 == 0;
        g.fill(sx1 - 12 - font.width(clock), sy0 + 5, sx1 - 9 - font.width(clock), sy0 + 8, blink ? GREEN : 0xFF1C3A28);
    }

    /** Where the ship is, how fast it flies, the course and when it gets there. */
    private void statusBar(GuiGraphicsExtractor g) {
        int sx0 = sx0(), sx1 = sx1(), y0 = cy1();
        g.fill(sx0, y0, sx1, sy1(), BAR);
        g.fill(sx0, y0, sx1, y0 + 1, EDGE);
        int ty = y0 + 3;
        CelestialBody here = CelestialBody.of(minecraft.level);
        Identifier hereId = here == null ? null : bodies().getKey(here);
        Component where = minecraft.level.dimension() == CelestialBody.SYSTEM ? Component.translatable("gui.spacers.system_space")
                : hereId != null ? name(hereId) : Component.literal("–");
        g.fill(sx0 + 5, ty + 2, sx0 + 8, ty + 5, ACCENT);
        g.text(font, where, sx0 + 11, ty, TEXT, false);

        ClientShips.Entry e = ClientShips.riding(minecraft.player.position());
        String speed = e == null ? "–" : String.format("%.1f m/s", e.ship.drift().length() * 20);
        Component label = Component.translatable("hud.spacers.speed");
        int mid = sx0 + (sx1 - sx0) / 2 - 30;
        g.text(font, label, mid, ty, MUTED, false);
        g.text(font, speed, mid + font.width(label) + 5, ty, TEXT, false);

        Identifier course = course();
        String right;
        int color = COURSE;
        if (course == null) {
            right = Component.translatable("gui.spacers.no_course").getString();
            color = MUTED;
        } else {
            double[] a = approach(bodies().getValue(course));
            right = "◆ " + name(course).getString();
            if (a != null && a[0] <= 0) right += "  " + Component.translatable("hud.spacers.arrived").getString();
            else if (a != null) {
                double eta = Nav.eta(a[0], a[1]);
                right += "  " + ShipHud.metres(a[0]) + (Double.isNaN(eta) ? "" : "  " + ShipHud.clock(eta));
            }
        }
        g.text(font, right, sx1 - 6 - font.width(right), ty, color, false);
    }

    /** Scan lines and a faint glare over the glass, in screen pixels. */
    private void glass(GuiGraphicsExtractor g) {
        int sx0 = sx0(), sy0 = sy0(), sx1 = sx1(), sy1 = sy1();
        g.fillGradient(sx0, sy0, sx1, sy0 + 36, 0x0EFFFFFF, 0x00FFFFFF);
        g.fillGradient(sx0, sy1 - 24, sx1, sy1, 0x00000000, 0x28000000);
        float s = minecraft.getWindow().getGuiScale();
        Matrix3x2fStack pose = g.pose();
        pose.pushMatrix();
        pose.scale(1 / s, 1 / s);
        int x0 = (int) (sx0 * s), x1 = (int) (sx1 * s);
        for (int y = (int) (sy0 * s); y < sy1 * s; y += 3) g.fill(x0, y, x1, y + 1, 0x16000000);
        pose.popMatrix();
    }

    // ---------------------------------------------------------------- tab: targets

    private int[] listBox() {
        return new int[] {sx0() + 4, cy0() + 4, sx0() + LIST_W, cy1() - 4};
    }

    private int listRows() {
        int[] l = listBox();
        return (l[3] - l[1] - 4) / ROW;
    }

    private void targetsTab(GuiGraphicsExtractor g, int mx, int my) {
        Registry<CelestialBody> bodies = bodies();
        int[] l = listBox();
        panel(g, l[0], l[1], l[2], l[3]);
        int rows = listRows(), max = Math.max(0, targets.size() - rows);
        if (reveal && selected != null) {
            scroll = targets.indexOf(selected) - rows / 2;
            reveal = false;
        }
        scroll = Math.clamp(scroll, 0, max);
        Identifier course = course();
        g.enableScissor(l[0] + 1, l[1] + 1, l[2] - 1, l[3] - 1);
        for (int i = scroll; i < Math.min(targets.size(), scroll + rows); i++) {
            Identifier id = targets.get(i);
            CelestialBody b = bodies.getValue(id);
            int ey = l[1] + 2 + (i - scroll) * ROW, x = l[0] + 3;
            boolean moon = isMoon(bodies, b), hover = mx >= l[0] && mx < l[2] - 4 && my >= ey && my < ey + ROW;
            if (id.equals(selected)) {
                g.fill(l[0] + 1, ey, l[2] - 4, ey + ROW, SELECT);
                g.fill(l[0] + 1, ey, l[0] + 2, ey + ROW, ACCENT);
            } else if (hover) g.fill(l[0] + 1, ey, l[2] - 4, ey + ROW, 0x18FFFFFF);
            if (moon) { // tree line from the planet above
                boolean last = i + 1 >= targets.size() || !bodies.getValue(targets.get(i + 1)).parent().equals(b.parent());
                g.fill(x + 4, ey - 1, x + 5, last ? ey + 6 : ey + ROW, EDGE);
                g.fill(x + 4, ey + 5, x + 9, ey + 6, EDGE);
                x += 9;
            }
            icon(g, id, b, x + 4.5, ey + 5.5, moon ? 7 : 9);
            g.text(font, name(id), x + 11, ey + 2, id.equals(course) ? COURSE : moon ? 0xFFB8C0CA : TEXT, false);
            if (id.equals(course)) g.text(font, "◆", l[2] - 14, ey + 2, COURSE, false);
        }
        g.disableScissor();
        if (max > 0) { // scroll bar
            int track = l[3] - l[1] - 4, thumb = Math.max(8, track * rows / targets.size()), ty = l[1] + 2 + (track - thumb) * scroll / max;
            g.fill(l[2] - 3, l[1] + 2, l[2] - 2, l[3] - 2, EDGE);
            g.fill(l[2] - 4, ty, l[2] - 1, ty + thumb, MUTED);
        }
        details(g, l[2] + 6, l[1], sx1() - 4);
    }

    /** Fact sheet of the selected body: picture, name, kind, badges and a grid of values. */
    private void details(GuiGraphicsExtractor g, int x0, int y0, int x1) {
        if (selected == null) return;
        Registry<CelestialBody> bodies = bodies();
        CelestialBody b = bodies.getValue(selected);
        float s = minecraft.getWindow().getGuiScale();
        int px = x0 + 21, py = y0 + 21;
        Matrix3x2fStack pose = g.pose();
        pose.pushMatrix(); // picture on a scanner disc, in screen pixels
        pose.scale(1 / s, 1 / s);
        disc(g, px * s, py * s, 21 * s, 0xFF0B1118);
        disc(g, px * s, py * s, 16 * s, 0x28000000 | b.color() & 0xFFFFFF);
        circle(g, px * s, py * s, 20.5 * s, s * 0.6f, 0x557BD4FF);
        long bright = Util.getMillis() / 120 % 12;
        for (int k = 0; k < 12; k++) { // ticks round the rim, a bright one running round
            double a = Math.PI / 6 * k, r0 = 18.5 * s, r1 = 20.5 * s;
            line(g, px * s + r0 * Math.cos(a), py * s + r0 * Math.sin(a), px * s + r1 * Math.cos(a), py * s + r1 * Math.sin(a), s * 0.6f,
                    k == bright ? ACCENT : 0x807BD4FF);
        }
        if (b.ring() > 0) planetRing(g, px * s, py * s, 24 * s, b.color(), true);
        pose.popMatrix();
        icon(g, selected, b, px, py, b.parent().isEmpty() ? 30 : 28);
        if (b.ring() > 0) {
            pose.pushMatrix();
            pose.scale(1 / s, 1 / s);
            planetRing(g, px * s, py * s, 24 * s, b.color(), false);
            pose.popMatrix();
        }

        int tx = x0 + 48;
        pose.pushMatrix();
        pose.translate(tx, y0 + 3);
        pose.scale(2, 2);
        g.text(font, name(selected), 0, 0, 0xFFFFFFFF, false);
        pose.popMatrix();
        String type = b.parent().isEmpty() ? Component.translatable("gui.spacers.type_star").getString()
                : Component.translatable(isPlanet(bodies, b) ? "gui.spacers.type_planet" : "gui.spacers.type_moon").getString() + " · "
                        + Component.translatable("gui.spacers.orbits", name(b.parent().get())).getString();
        g.text(font, type, tx, y0 + 22, MUTED, false);
        int bx = tx;
        if (selected.equals(course())) bx = badge(g, bx, y0 + 32, "gui.spacers.badge_course", COURSE);
        if (b.dimension().isPresent()) bx = badge(g, bx, y0 + 32, "gui.spacers.badge_landable", ACCENT);
        if (b.breathable()) bx = badge(g, bx, y0 + 32, "gui.spacers.badge_breathable", GREEN);
        if (b.ring() > 0) badge(g, bx, y0 + 32, "gui.spacers.badge_rings", 0xFFB8A27A);

        Component air = b.breathable() ? Component.translatable("gui.spacers.air_breathable")
                : b.airDensity() > 0 ? Component.translatable("gui.spacers.air_thin", String.format("%.2f", b.airDensity()))
                : Component.translatable("gui.spacers.air_none");
        double[] a = approach(b);
        String distance = a == null ? "–" : a[0] <= 0 ? Component.translatable("gui.spacers.here").getString() : ShipHud.metres(a[0]);
        int moons = moons(selected);
        String[][] facts = {
                {"gui.spacers.gravity", b.gravity() > 0 ? String.format("%.2f m/s²", b.gravity()) : "–"},
                {"gui.spacers.orbit", b.parent().isPresent() ? ShipHud.metres(b.distance()) : "–"},
                {"gui.spacers.atmosphere", air.getString()},
                {"gui.spacers.period", b.period() > 0 ? Component.translatable("gui.spacers.days", String.format("%.1f", b.period() / 24000)).getString() : "–"},
                {"gui.spacers.temperature", b.temperature().map(t -> String.format("%+.0f / %+.0f °C", t.day(), t.night())).orElse("–")},
                {"gui.spacers.moons", moons > 0 ? String.valueOf(moons) : "–"},
                {"gui.spacers.radius", ShipHud.metres(b.radius())},
                {"gui.spacers.distance", distance}};
        int cw = (x1 - x0 - 4) / 2, ty = y0 + 48;
        for (int i = 0; i < facts.length; i++) {
            int fx = x0 + (i % 2) * (cw + 4), fy = ty + (i / 2) * 22;
            panel(g, fx, fy, fx + cw, fy + 20);
            g.fill(fx + 1, fy + 1, fx + 2, fy + 19, i % 2 == 0 ? 0x807BD4FF : 0x80E8A33D);
            g.text(font, Component.translatable(facts[i][0]), fx + 5, fy + 2, MUTED, false);
            g.text(font, facts[i][1], fx + 5, fy + 11, TEXT, false);
        }
    }

    /** A small coloured plate with dark letters; returns where the next one goes. */
    private int badge(GuiGraphicsExtractor g, int x, int y, String key, int color) {
        Component c = Component.translatable(key);
        int w = font.width(c) + 6;
        g.fill(x, y, x + w, y + 10, color);
        g.text(font, c, x + 3, y + 1, DARK, false);
        return x + w + 3;
    }

    private static void panel(GuiGraphicsExtractor g, int x0, int y0, int x1, int y1) {
        g.fill(x0, y0, x1, y1, EDGE);
        g.fill(x0 + 1, y0 + 1, x1 - 1, y1 - 1, PANEL);
    }

    // ---------------------------------------------------------------- tab: system map

    private static final int SIDE_W = 124;

    private void mapTab(GuiGraphicsExtractor g, int mx, int my, float partial) {
        float s = minecraft.getWindow().getGuiScale();
        int x0 = sx0(), y0 = cy0(), x1 = sx1() - SIDE_W, y1 = cy1();
        g.enableScissor(x0, y0, x1, y1);
        Matrix3x2fStack pose = g.pose();
        pose.pushMatrix();
        pose.scale(1 / s, 1 / s);
        starField(g, x0 * s, y0 * s, x1 * s, y1 * s);
        map(g, partial, s, x0 * s, y0 * s, x1 * s, y1 * s);
        pose.popMatrix();
        g.disableScissor();

        Component crumb = Component.translatable("gui.spacers.system");
        g.text(font, crumb, x0 + 5, y0 + 4, focus == null ? ACCENT : MUTED, false);
        if (focus != null) {
            int cx = x0 + 5 + font.width(crumb);
            g.text(font, " › ", cx, y0 + 4, MUTED, false);
            g.text(font, name(focus).getString().toUpperCase(), cx + font.width(" › "), y0 + 4, ACCENT, false);
        }
        g.fill(x1, y0, x1 + 1, y1, EDGE);
        side(g, x1 + 4, y0 + 4, sx1() - 4);
        float[] hover = bodyAt(mx * s, my * s);
        if (hover != null && mx < x1 && my >= y0 && my < y1) {
            Component n = name(targets.get((int) hover[3]));
            int hx = (int) (hover[0] / s) + 8, hy = (int) (hover[1] / s) - 5;
            g.fill(hx - 2, hy - 1, hx + font.width(n) + 2, hy + 9, 0xC0070A0E);
            g.text(font, n, hx, hy, TEXT, false);
        }
    }

    /** Column beside the map: the selected body's key facts, a legend and (at the bottom) the course buttons. */
    private void side(GuiGraphicsExtractor g, int x0, int y0, int x1) {
        if (selected == null) return;
        Registry<CelestialBody> bodies = bodies();
        CelestialBody b = bodies.getValue(selected);
        double[] a = approach(b);
        panel(g, x0, y0, x1, y0 + 84);
        g.fill(x0 + 1, y0 + 1, x1 - 1, y0 + 2, ACCENT);
        icon(g, selected, b, x0 + 12, y0 + 13, 16);
        g.text(font, name(selected), x0 + 24, y0 + 5, 0xFFFFFFFF, false);
        String type = b.parent().isEmpty() ? Component.translatable("gui.spacers.type_star").getString()
                : Component.translatable(isPlanet(bodies, b) ? "gui.spacers.type_planet" : "gui.spacers.type_moon").getString();
        g.text(font, type, x0 + 24, y0 + 14, MUTED, false);
        String distance = a == null ? "–" : a[0] <= 0 ? Component.translatable("gui.spacers.here").getString() : ShipHud.metres(a[0]);
        Component air = b.breathable() ? Component.translatable("gui.spacers.air_breathable")
                : b.airDensity() > 0 ? Component.translatable("gui.spacers.air_thin", String.format("%.2f", b.airDensity()))
                : Component.translatable("gui.spacers.air_none");
        g.fill(x0 + 4, y0 + 26, x1 - 4, y0 + 27, EDGE);
        row(g, x0, x1, y0 + 31, "gui.spacers.distance", distance);
        row(g, x0, x1, y0 + 42, "hud.spacers.eta", a == null || a[0] <= 0 ? "–" : ShipHud.clock(Nav.eta(a[0], a[1])));
        row(g, x0, x1, y0 + 53, "gui.spacers.gravity", b.gravity() > 0 ? String.format("%.2f m/s²", b.gravity()) : "–");
        row(g, x0, x1, y0 + 64, "gui.spacers.air", air.getString());

        int ly = y0 + 92; // legend
        float s = minecraft.getWindow().getGuiScale();
        Matrix3x2fStack pose = g.pose();
        pose.pushMatrix();
        pose.scale(1 / s, 1 / s);
        shipMarker(g, (x0 + 6) * s, (ly + 4) * s, s);
        diamond(g, (x0 + 6) * s, (ly + 15) * s, 3.5 * s, s, COURSE);
        pose.popMatrix();
        g.text(font, Component.translatable("gui.spacers.legend_ship"), x0 + 14, ly, MUTED, false);
        g.text(font, Component.translatable("gui.spacers.legend_course"), x0 + 14, ly + 11, MUTED, false);
        g.text(font, Component.translatable("gui.spacers.map_hint"), x0 + 2, ly + 24, 0xFF566270, false);
    }

    private void row(GuiGraphicsExtractor g, int x0, int x1, int y, String label, String value) {
        g.text(font, Component.translatable(label), x0 + 5, y, MUTED, false);
        g.text(font, value, x1 - 5 - font.width(value), y, TEXT, false);
    }

    private void starField(GuiGraphicsExtractor g, float x0, float y0, float x1, float y1) {
        double t = Util.getMillis() / 1000.0;
        for (int i = 0; i < stars.length; i += 3) {
            double twinkle = 0.55 + 0.45 * Math.sin(t * (0.6 + stars[i + 2]) + i);
            int a = (int) (30 + 150 * stars[i + 2] * twinkle);
            int x = (int) (x0 + stars[i] * (x1 - x0)), y = (int) (y0 + stars[i + 1] * (y1 - y0)), size = stars[i + 2] > 0.93f ? 2 : 1;
            g.fill(x, y, x + size, y + size, a << 24 | 0xDDE6FF);
        }
    }

    /** A line of {@code w} device pixels from one point to another, as a turned rectangle. */
    private static void line(GuiGraphicsExtractor g, double x0, double y0, double x1, double y1, float w, int color) {
        double dx = x1 - x0, dy = y1 - y0, len = Math.hypot(dx, dy);
        if (len < 0.01) return;
        Matrix3x2fStack pose = g.pose();
        pose.pushMatrix();
        pose.translate((float) x0, (float) y0);
        pose.rotate((float) Math.atan2(dy, dx));
        pose.translate(0, -w / 2);
        pose.scale((float) len, w);
        g.fill(0, 0, 1, 1, color);
        pose.popMatrix();
    }

    private static void circle(GuiGraphicsExtractor g, double x, double y, double r, float w, int color) {
        for (int k = 0; k < 64; k++) {
            double a0 = Math.PI * k / 32, a1 = Math.PI * (k + 1) / 32;
            line(g, x + r * Math.cos(a0), y + r * Math.sin(a0), x + r * Math.cos(a1), y + r * Math.sin(a1), w, color);
        }
    }

    /** Map plane (device pixels from the map centre, x east, y south) to the screen, seen at a slant. */
    private static double[] iso(double cx, double cy, double u, double v) {
        return new double[] {cx + (u - v) * COS45, cy + (u + v) * COS45 * TILT};
    }

    private static void ring(GuiGraphicsExtractor g, double cx, double cy, double r, float w, int color) {
        double[] prev = null;
        for (int k = 0; k <= 128; k++) {
            double a = 2 * Math.PI * k / 128;
            double[] p = iso(cx, cy, r * Math.cos(a), r * Math.sin(a));
            if (prev != null) line(g, prev[0], prev[1], p[0], p[1], w, color);
            prev = p;
        }
    }

    /** The system (or the focus planet's moons) in the device-pixel box x0..x1, y0..y1. */
    private void map(GuiGraphicsExtractor g, float partial, float s, float x0, float y0, float x1, float y1) {
        Registry<CelestialBody> bodies = bodies();
        double time = minecraft.level.getGameTime() + partial;
        double cx = (x0 + x1) / 2, cy = (y0 + y1) / 2 + 4 * s;
        // a circle of radius R spans R to each side and R·TILT up and down
        double reach = Math.min((x1 - x0) / 2 - 16 * s, ((y1 - y0) / 2 - 12 * s) / TILT);
        double zoom = focus == null ? 1 : ease(Math.min(1, (Util.getMillis() - focusSince) / (double) ZOOM_MS));
        double scale = reach * (focus == null ? 1 : 0.55 + 0.45 * zoom);

        int lines = 8;
        for (int i = -lines; i <= lines; i++) { // grid
            double o = scale * 1.2 * i / lines, e = scale * 1.2;
            double[] a = iso(cx, cy, o, -e), b = iso(cx, cy, o, e), c = iso(cx, cy, -e, o), d = iso(cx, cy, e, o);
            line(g, a[0], a[1], b[0], b[1], 1, GRID);
            line(g, c[0], c[1], d[0], d[1], 1, GRID);
        }

        Map<Identifier, double[]> at = new HashMap<>();
        // the map's reach stands for the outermost planet's orbit, or for the focus planet's outermost moon
        double outer = 1;
        for (Identifier id : targets) {
            CelestialBody b = bodies.getValue(id);
            if (focus == null ? isPlanet(bodies, b) : b.parent().equals(Optional.of(focus))) outer = Math.max(outer, b.distance());
        }
        Vector3d origin = focus == null ? new Vector3d() : bodies.getValue(focus).centre(bodies, time);
        for (Identifier id : targets) {
            CelestialBody b = bodies.getValue(id);
            boolean show = focus == null ? !isMoon(bodies, b) : id.equals(focus) || b.parent().equals(Optional.of(focus));
            if (!show) continue;
            double[] uv = {0, 0};
            if (!id.equals(focus) && b.parent().isPresent()) {
                Vector3d c = b.centre(bodies, time).sub(origin);
                uv = Nav.map(c.x, c.z, outer);
                boolean hot = id.equals(selected) || id.equals(course());
                ring(g, cx, cy, scale * Math.sqrt(b.distance() / outer), hot ? 2 : 1.25f, (hot ? 0xC0000000 : 0x70000000) | b.color() & 0xFFFFFF);
            }
            at.put(id, iso(cx, cy, uv[0] * scale, uv[1] * scale));
        }

        double[] ship = shipAt(bodies, at, origin, outer, scale, cx, cy);
        Identifier course = course();
        double[] target = course == null ? null : at.get(course);
        if (target == null && course != null && focus == null) target = bodies.getValue(course).parent().map(at::get).orElse(null); // a moon: at its planet
        if (ship != null && target != null) { // the course, dashed and running
            double dx = target[0] - ship[0], dy = target[1] - ship[1], len = Math.hypot(dx, dy), step = 7 * s;
            for (double d = Util.getMillis() / 40.0 % step; d < len; d += step) {
                double e = Math.min(len, d + step / 2);
                line(g, ship[0] + dx * d / len, ship[1] + dy * d / len, ship[0] + dx * e / len, ship[1] + dy * e / len, 0.75f * s, 0xC0E8A33D);
            }
        }
        List<Identifier> order = new ArrayList<>(at.keySet()); // far (top of the screen) first
        order.sort((a, b) -> Double.compare(at.get(a)[1], at.get(b)[1]));
        for (Identifier id : order) {
            CelestialBody b = bodies.getValue(id);
            double[] p = at.get(id);
            float size = s * size(bodies, b, id.equals(focus));
            if (b.parent().isEmpty()) halo(g, p[0], p[1], size, b.color());
            if (b.ring() > 0) planetRing(g, p[0], p[1], size, b.color(), true);
            icon(g, id, b, p[0], p[1], size);
            if (b.ring() > 0) planetRing(g, p[0], p[1], size, b.color(), false);
            drawn.add(new float[] {(float) p[0], (float) p[1], Math.max(size / 2 + 3 * s, 7 * s), targets.indexOf(id)});
        }
        if (target != null) courseMarker(g, target[0], target[1], s);
        if (selected != null && at.containsKey(selected))
            cursor(g, at.get(selected)[0], at.get(selected)[1], s * size(bodies, bodies.getValue(selected), selected.equals(focus)) / 2 + 4 * s, s);
        if (ship != null) shipMarker(g, ship[0], ship[1], s);
    }

    private static double ease(double t) {
        return 1 - Math.pow(1 - t, 3);
    }

    /** Icon size in GUI pixels: by the body's radius, bigger for the planet in the middle when zoomed in. */
    private static float size(Registry<CelestialBody> bodies, CelestialBody b, boolean centre) {
        if (centre) return 26;
        if (b.parent().isEmpty()) return 16;
        boolean moon = isMoon(bodies, b);
        return (float) Math.clamp(4 + 3.2 * Math.log(b.radius() / 150.0) / Math.log(2) * (moon ? 0.9 : 0.75), moon ? 6 : 7, 13);
    }

    /** Where the ship is on the map: in system space where it flies, on a body at that body (or at its planet). */
    private double @Nullable [] shipAt(Registry<CelestialBody> bodies, Map<Identifier, double[]> at, Vector3d origin, double outer,
            double scale, double cx, double cy) {
        Vec3 pos = minecraft.player.position();
        if (minecraft.level.dimension() == CelestialBody.SYSTEM) {
            Vector3d d = new Vector3d(pos.x, pos.y, pos.z).sub(origin);
            if (focus != null && Math.hypot(d.x, d.z) > outer * 1.5) return null; // far from the planet we look at
            double[] uv = Nav.map(d.x, d.z, outer);
            return iso(cx, cy, uv[0] * scale, uv[1] * scale);
        }
        CelestialBody here = CelestialBody.of(minecraft.level);
        if (here == null) return null;
        Identifier id = bodies.getKey(here);
        return at.containsKey(id) ? at.get(id) : here.parent().map(at::get).orElse(null);
    }

    private void icon(GuiGraphicsExtractor g, Identifier id, CelestialBody b, double x, double y, float size) {
        Identifier tex = Identifier.fromNamespaceAndPath(id.getNamespace(), "textures/gui/body/" + id.getPath() + ".png");
        if (!hasIcon.computeIfAbsent(id, k -> minecraft.getResourceManager().getResource(tex).isPresent())) {
            disc(g, x, y, size / 2, 0xFF000000 | b.color()); // a body from another datapack without a picture
            return;
        }
        Matrix3x2fStack pose = g.pose();
        pose.pushMatrix();
        pose.translate((float) (x - size / 2), (float) (y - size / 2));
        pose.scale(size / 64f, size / 64f);
        g.blit(RenderPipelines.GUI_TEXTURED, tex, 0, 0, 0, 0, 64, 64, 64, 64);
        pose.popMatrix();
    }

    private static void disc(GuiGraphicsExtractor g, double x, double y, double r, int color) {
        for (int dy = (int) -Math.ceil(r); dy <= Math.ceil(r); dy++) {
            double half = Math.sqrt(Math.max(0, r * r - dy * dy));
            if (half > 0) g.fill((int) (x - half), (int) (y + dy), (int) Math.ceil(x + half), (int) (y + dy) + 1, color);
        }
    }

    /** The sun's glow: faint discs growing outwards. */
    private static void halo(GuiGraphicsExtractor g, double x, double y, float size, int color) {
        for (int i = 4; i >= 1; i--) disc(g, x, y, size / 2 * (1 + 0.35 * i), (0x12 + 4 * (4 - i)) << 24 | color & 0xFFFFFF);
    }

    /** A ring seen at a slant: its back half before the planet, its front half after. */
    private static void planetRing(GuiGraphicsExtractor g, double x, double y, float size, int color, boolean back) {
        for (double r : new double[] {size * 0.85, size * 0.95, size * 1.05}) {
            double[] prev = null;
            for (int k = 0; k <= 64; k++) {
                double a = Math.PI * k / 64 + (back ? Math.PI : 0);
                double[] p = {x + r * Math.cos(a), y + r * Math.sin(a) * 0.32};
                if (prev != null) line(g, prev[0], prev[1], p[0], p[1], 1.2f, 0xB0000000 | color & 0xFFFFFF);
                prev = p;
            }
        }
    }

    /** Selection cursor: four corner brackets that breathe. */
    private static void cursor(GuiGraphicsExtractor g, double x, double y, double r, float s) {
        r += s * 1.5 * (1 + Math.sin(Util.getMillis() / 220.0));
        double arm = 4 * s;
        for (int[] c : new int[][] {{-1, -1}, {1, -1}, {-1, 1}, {1, 1}}) {
            double px = x + c[0] * r, py = y + c[1] * r;
            line(g, px, py, px - c[0] * arm, py, s, ACCENT);
            line(g, px, py, px, py - c[1] * arm, s, ACCENT);
        }
    }

    /** The course target: a diamond that keeps growing and fading, like a sonar ping. */
    private static void courseMarker(GuiGraphicsExtractor g, double x, double y, float s) {
        long step = Util.getMillis() / 150 % 8;
        double r = 5 * s + s * step;
        diamond(g, x, y, r, s, (int) (220 * (1 - step / 8.0)) << 24 | COURSE & 0xFFFFFF);
    }

    private static void diamond(GuiGraphicsExtractor g, double x, double y, double r, float w, int color) {
        double[] prev = null;
        for (int k = 0; k <= 4; k++) {
            double ang = Math.PI / 2 * k;
            double[] p = {x + r * Math.cos(ang), y + r * Math.sin(ang)};
            if (prev != null) line(g, prev[0], prev[1], p[0], p[1], w, color);
            prev = p;
        }
    }

    private static void shipMarker(GuiGraphicsExtractor g, double x, double y, float s) {
        double r = 4 * s;
        line(g, x, y - r, x - r * 0.8, y + r * 0.7, s, ACCENT);
        line(g, x, y - r, x + r * 0.8, y + r * 0.7, s, ACCENT);
        line(g, x - r * 0.8, y + r * 0.7, x + r * 0.8, y + r * 0.7, s, ACCENT);
        if (Util.getMillis() / 450 % 2 == 0) disc(g, x, y + r * 0.1, s, ACCENT);
    }

    // ---------------------------------------------------------------- buttons and panels

    /** A panel with its corners cut off at 45°. */
    private static void chamfer(GuiGraphicsExtractor g, int x0, int y0, int x1, int y1, int cut, int fill, int edge) {
        for (int i = 0; i < cut; i++) {
            int in = cut - i;
            g.fill(x0 + in, y0 + i, x1 - in, y0 + i + 1, i == 0 ? edge : fill);
            g.fill(x0 + in, y1 - i - 1, x1 - in, y1 - i, i == 0 ? edge : fill);
            g.fill(x0 + in - 1, y0 + i, x0 + in, y0 + i + 1, edge);
            g.fill(x1 - in, y0 + i, x1 - in + 1, y0 + i + 1, edge);
            g.fill(x0 + in - 1, y1 - i - 1, x0 + in, y1 - i, edge);
            g.fill(x1 - in, y1 - i - 1, x1 - in + 1, y1 - i, edge);
        }
        g.fill(x0, y0 + cut, x1, y1 - cut, fill);
        g.fill(x0, y0 + cut, x0 + 1, y1 - cut, edge);
        g.fill(x1 - 1, y0 + cut, x1, y1 - cut, edge);
    }

    /**
     * Course buttons at the content's bottom right as {x0, y0, x1, y1, menu button}: set course (if something new is
     * selected), clear course. Side by side on the targets tab, stacked in the map's side column.
     */
    private int[][] buttonBoxes() {
        boolean stack = tab == 1;
        int w = stack ? SIDE_W - 8 : 84, h = 15, x1 = sx1() - 4, y1 = cy1() - 4;
        Identifier course = course();
        int[] set = selected != null && !selected.equals(course) ? new int[] {x1 - w, y1 - h, x1, y1, targets.indexOf(selected) + 1} : null;
        int dx = set != null && !stack ? w + 4 : 0, dy = set != null && stack ? h + 3 : 0;
        int[] clear = course != null ? new int[] {x1 - w - dx, y1 - h - dy, x1 - dx, y1 - dy, 0} : null;
        return new int[][] {set, clear};
    }

    private void buttons(GuiGraphicsExtractor g, int mx, int my) {
        int[][] boxes = buttonBoxes();
        String[] keys = {"gui.spacers.set_course", "gui.spacers.clear_course"};
        for (int i = 0; i < 2; i++) {
            int[] b = boxes[i];
            if (b == null) continue;
            boolean hover = in(b, mx, my);
            int accent = i == 0 ? COURSE : RED;
            chamfer(g, b[0], b[1], b[2], b[3], 3, hover ? 0xF0202A36 : 0xF0121A23, hover ? accent : 0xFF3A4A5C);
            g.fill(b[0] + 3, b[3] - 2, b[2] - 3, b[3] - 1, (hover ? 0xFF000000 : 0x80000000) | accent & 0xFFFFFF);
            Component c = Component.translatable(keys[i]);
            g.centeredText(font, c, (b[0] + b[2]) / 2, b[1] + 4, hover ? accent : TEXT);
        }
    }

    private static boolean in(int[] b, double mx, double my) {
        return mx >= b[0] && mx < b[2] && my >= b[1] && my < b[3];
    }

    // ---------------------------------------------------------------- input

    private float @Nullable [] bodyAt(double mx, double my) {
        float[] best = null;
        double bd = Double.MAX_VALUE;
        for (float[] b : drawn) {
            double d = Math.hypot(b[0] - mx, b[1] - my);
            if (d < b[2] && d < bd) {
                bd = d;
                best = b;
            }
        }
        return best;
    }

    private void zoomTo(@Nullable Identifier planet) {
        if (planet == null ? focus == null : planet.equals(focus)) return;
        focus = planet;
        focusSince = Util.getMillis();
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mx = event.x(), my = event.y();
        if (event.button() == InputConstants.MOUSE_BUTTON_RIGHT && tab == 1) { // 26.3 counts buttons from 1 (left 1, right 3)
            zoomTo(null);
            return true;
        }
        if (event.button() != InputConstants.MOUSE_BUTTON_LEFT) return super.mouseClicked(event, doubleClick);
        int[][] tabs = tabBoxes();
        for (int i = 0; i < tabs.length; i++)
            if (in(tabs[i], mx, my)) {
                tab = i;
                return true;
            }
        for (int[] b : buttonBoxes())
            if (b != null && in(b, mx, my)) {
                minecraft.gameMode.handleInventoryButtonClick(menu.containerId, b[4]);
                return true;
            }
        if (tab == 0) {
            int[] l = listBox();
            int row = (int) Math.floor((my - l[1] - 2) / ROW);
            if (mx >= l[0] && mx < l[2] - 4 && row >= 0 && row < listRows() && row + scroll < targets.size()) {
                select(targets.get(row + scroll), false);
                return true;
            }
        } else if (mx < sx1() - SIDE_W && my >= cy0() && my < cy1()) {
            float s = minecraft.getWindow().getGuiScale();
            float[] hit = bodyAt(mx * s, my * s);
            if (hit != null) {
                select(targets.get((int) hit[3]), true);
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    /** Selects a body; on the map a second click on a planet with moons zooms into them, a moon shows its planet's moons. */
    private void select(Identifier id, boolean onMap) {
        Registry<CelestialBody> bodies = bodies();
        CelestialBody b = bodies.getValue(id);
        boolean again = id.equals(selected);
        selected = id;
        if (isMoon(bodies, b)) zoomTo(b.parent().get());
        else if (moons(id) > 0 && (again || !onMap)) zoomTo(id);
        else if (!id.equals(focus)) zoomTo(null);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double dx, double dy) {
        if (tab == 0) {
            scroll -= (int) Math.signum(dy);
            return true;
        }
        if (dy < 0) zoomTo(null);
        else if (dy > 0 && selected != null) {
            CelestialBody b = bodies().getValue(selected);
            if (moons(selected) > 0) zoomTo(selected);
            else if (isMoon(bodies(), b)) zoomTo(b.parent().get());
        }
        return true;
    }
}
