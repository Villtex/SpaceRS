package de.spacers.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import org.joml.Matrix3x2fStack;
import org.joml.Vector3d;
import org.jspecify.annotations.Nullable;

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
 * The navigation computer's system map, laid out like Galacticraft's celestial selection (own code and pictures): the
 * whole screen is a star field with the system seen at a slant (blue grid, coloured orbit rings, painted bodies), a
 * catalog of all bodies on the left, facts about the selected body at the top right and the course buttons at the
 * bottom right. Clicking a body selects it, a second click on a planet with moons zooms into its moon system (mouse
 * wheel and right click zoom back out). The map is drawn in real screen pixels, not GUI pixels.
 */
public class NavScreen extends AbstractContainerScreen<NavMenu> {
    private static final int HI = 0xFF717B88, LO = 0xFF353C45, FACE = 0xFF4F5762, PANEL = 0xD8202429, HEAD = 0xFF2C3139;
    private static final int TEXT = 0xFFDDDDE0, MUTED = 0xFF8E8E96, ACCENT = 0xFF7BD4FF, COURSE = 0xFFE8A33D, GRID = 0x5A1C4F9C;
    /** The map seen at a slant like Galacticraft's: turned 45°, then tilted back 55°. */
    private static final double COS45 = Math.sqrt(0.5), TILT = Math.cos(Math.toRadians(55));
    private static final int CAT_W = 116, CAT_Y = 20, ROW = 10, INFO_W = 150;
    private static final long ZOOM_MS = 350;

    private final List<Identifier> targets;
    private final Map<Identifier, Boolean> hasIcon = new HashMap<>();
    private final float[] stars = new float[3 * 260];
    /** The body picked on the map (not yet the course), and the planet whose moons fill the map (null = whole system). */
    private @Nullable Identifier selected, focus;
    private long focusSince;
    private boolean picked;
    /** Bodies on the map this frame: device x, y, pick radius, index into targets. */
    private final List<float[]> drawn = new ArrayList<>();

    public NavScreen(NavMenu menu, Inventory inv, Component title) {
        super(menu, inv, title, 0, 0);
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

    private boolean hasMoons(Identifier id) {
        Registry<CelestialBody> bodies = bodies();
        for (Identifier t : targets) if (bodies.getValue(t).parent().equals(Optional.of(id))) return true;
        return false;
    }

    // ---------------------------------------------------------------- drawing

    @Override
    public void extractBackground(GuiGraphicsExtractor g, int mx, int my, float partial) {
        if (!picked && course() != null) { // the menu data arrives after the screen opens
            picked = true;
            selected = course();
            CelestialBody b = bodies().getValue(selected);
            if (isMoon(bodies(), b)) focus = b.parent().get();
        }
        float s = minecraft.getWindow().getGuiScale();
        Matrix3x2fStack pose = g.pose();
        pose.pushMatrix();
        pose.scale(1 / s, 1 / s);
        g.fill(0, 0, (int) (width * s), (int) (height * s), 0xFF020306);
        starField(g, width * s, height * s);
        map(g, partial, s);
        pose.popMatrix();
        frame(g);
        catalog(g, mx, my);
        info(g);
        buttons(g, mx, my);
        float[] hover = bodyAt(mx * s, my * s);
        if (hover != null) g.text(font, name(targets.get((int) hover[3])), (int) (hover[0] / s) + 8, (int) (hover[1] / s) - 4, TEXT, true);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor g, int mx, int my) {}

    private void starField(GuiGraphicsExtractor g, float w, float h) {
        double t = Util.getMillis() / 1000.0;
        for (int i = 0; i < stars.length; i += 3) {
            double twinkle = 0.55 + 0.45 * Math.sin(t * (0.6 + stars[i + 2]) + i);
            int a = (int) (40 + 170 * stars[i + 2] * twinkle);
            int x = (int) (stars[i] * w), y = (int) (stars[i + 1] * h), size = stars[i + 2] > 0.93f ? 2 : 1;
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

    private void map(GuiGraphicsExtractor g, float partial, float s) {
        Registry<CelestialBody> bodies = bodies();
        double time = minecraft.level.getGameTime() + partial;
        float w = width * s, h = height * s;
        double left = (CAT_W + 14) * s, cx = left + (w - left) / 2 - INFO_W * s * 0.25, cy = h / 2 + 8 * s;
        double reach = Math.min((w - left - INFO_W * s * 0.5) / 2 / COS45, (h / 2 - 24 * s) / COS45 / TILT) * 0.92;
        double zoom = focus == null ? 1 : ease(Math.min(1, (Util.getMillis() - focusSince) / (double) ZOOM_MS));
        double scale = reach * (focus == null ? 1 : 0.55 + 0.45 * zoom);

        int lines = 8;
        for (int i = -lines; i <= lines; i++) { // grid
            double o = scale * 1.2 * i / lines, e = scale * 1.2;
            double[] a = iso(cx, cy, o, -e), b = iso(cx, cy, o, e), c = iso(cx, cy, -e, o), d = iso(cx, cy, e, o);
            line(g, a[0], a[1], b[0], b[1], 1, GRID);
            line(g, c[0], c[1], d[0], d[1], 1, GRID);
        }

        drawn.clear();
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
        if (centre) return 30;
        if (b.parent().isEmpty()) return 18;
        boolean moon = isMoon(bodies, b);
        return (float) Math.clamp(4 + 3.2 * Math.log(b.radius() / 150.0) / Math.log(2) * (moon ? 0.9 : 0.75), moon ? 6 : 7, 14);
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

    /** A ring seen at the map's slant: its back half before the planet, its front half after. */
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
        int a = (int) (220 * (1 - step / 8.0));
        double[] prev = null;
        for (int k = 0; k <= 4; k++) {
            double ang = Math.PI / 2 * k;
            double[] p = {x + r * Math.cos(ang), y + r * Math.sin(ang)};
            if (prev != null) line(g, prev[0], prev[1], p[0], p[1], s, a << 24 | COURSE & 0xFFFFFF);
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

    // ---------------------------------------------------------------- panels (GUI pixels)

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

    private void frame(GuiGraphicsExtractor g) {
        int b = 3;
        g.fill(0, 0, width, b, FACE);
        g.fill(0, height - b, width, height, FACE);
        g.fill(0, 0, b, height, FACE);
        g.fill(width - b, 0, width, height, FACE);
        g.fill(b, b, width - b, b + 1, LO);
        g.fill(b, b, b + 1, height - b, LO);
        g.fill(b, height - b - 1, width - b, height - b, HI);
        g.fill(width - b - 1, b, width - b, height - b, HI);
        Component t = Component.translatable("gui.spacers.map_title");
        int tw = font.width(t) + 24, tx = (width - tw) / 2;
        chamfer(g, tx, 0, tx + tw, 15, 4, FACE, HI);
        g.text(font, t, tx + 12, 4, TEXT, false);
        g.text(font, Component.translatable("gui.spacers.map_hint"), 8, height - 13, MUTED, false);
    }

    private void catalog(GuiGraphicsExtractor g, int mx, int my) {
        Registry<CelestialBody> bodies = bodies();
        int x0 = 8, x1 = x0 + CAT_W, y1 = CAT_Y + 18 + targets.size() * ROW + 6;
        chamfer(g, x0, CAT_Y, x1, y1, 5, PANEL, HI);
        chamfer(g, x0 + 3, CAT_Y + 3, x1 - 3, CAT_Y + 15, 3, HEAD, FACE);
        g.text(font, Component.translatable("gui.spacers.catalog"), x0 + 9, CAT_Y + 5, TEXT, false);
        Identifier course = course();
        for (int i = 0; i < targets.size(); i++) {
            Identifier id = targets.get(i);
            CelestialBody b = bodies.getValue(id);
            int ey = CAT_Y + 18 + i * ROW, indent = isMoon(bodies, b) ? 9 : 0;
            boolean hover = mx >= x0 + 3 && mx < x1 - 3 && my >= ey && my < ey + ROW;
            if (id.equals(selected)) g.fill(x0 + 3, ey, x1 - 3, ey + ROW, 0x603C7FA8);
            else if (hover) g.fill(x0 + 3, ey, x1 - 3, ey + ROW, 0x30FFFFFF);
            if (indent > 0) g.fill(x0 + 8, ey + 4, x0 + 13, ey + 5, LO);
            icon(g, id, b, x0 + 11 + indent, ey + 4.5, 8);
            g.text(font, name(id), x0 + 18 + indent, ey + 1, id.equals(course) ? COURSE : TEXT, false);
            if (id.equals(course)) g.text(font, "◆", x1 - 12, ey + 1, COURSE, false);
        }
    }

    private void info(GuiGraphicsExtractor g) {
        if (selected == null) return;
        Registry<CelestialBody> bodies = bodies();
        CelestialBody b = bodies.getValue(selected);
        int x1 = width - 8, x0 = x1 - INFO_W, y0 = CAT_Y, y1 = y0 + 104;
        chamfer(g, x0, y0, x1, y1, 5, PANEL, HI);
        icon(g, selected, b, x0 + 20, y0 + 20, 24);
        g.text(font, name(selected), x0 + 38, y0 + 9, TEXT, false);
        String type = b.parent().isEmpty() ? "gui.spacers.type_star" : isPlanet(bodies, b) ? "gui.spacers.type_planet" : "gui.spacers.type_moon";
        g.text(font, Component.translatable(type), x0 + 38, y0 + 20, MUTED, false);
        int y = y0 + 38;
        row(g, x0, x1, y, "gui.spacers.gravity", b.gravity() > 0 ? String.format("%.2f m/s²", b.gravity()) : "–");
        Component air = b.breathable() ? Component.translatable("gui.spacers.air_breathable")
                : b.airDensity() > 0 ? Component.translatable("gui.spacers.air_thin", String.format("%.2f", b.airDensity()))
                : Component.translatable("gui.spacers.air_none");
        row(g, x0, x1, y += 11, "gui.spacers.atmosphere", air.getString());
        row(g, x0, x1, y += 11, "gui.spacers.temperature",
                b.temperature().map(t -> String.format("%+.0f / %+.0f °C", t.day(), t.night())).orElse("–"));
        row(g, x0, x1, y += 11, "gui.spacers.landable",
                Component.translatable(b.dimension().isPresent() ? "gui.spacers.yes" : "gui.spacers.no").getString());
        String distance = "–";
        if (minecraft.level.dimension() == CelestialBody.SYSTEM) {
            Vec3 p = minecraft.player.position();
            double d = Nav.distance(new Vector3d(p.x, p.y, p.z), b.centre(bodies, minecraft.level.getGameTime()), NavMenu.reach(b));
            distance = d < 1000 ? String.format("%.0f m", d) : String.format("%.1f km", d / 1000);
        } else if (b == CelestialBody.of(minecraft.level)) distance = Component.translatable("gui.spacers.here").getString();
        row(g, x0, x1, y += 11, "gui.spacers.distance", distance);
    }

    private void row(GuiGraphicsExtractor g, int x0, int x1, int y, String label, String value) {
        g.text(font, Component.translatable(label), x0 + 8, y, MUTED, false);
        g.text(font, value, x1 - 8 - font.width(value), y, TEXT, false);
    }

    /** Course buttons at the bottom right as {x0, y0, x1, y1, menu button}: set course (if something new is selected), clear course. */
    private int[][] buttonBoxes() {
        int w = 104, h = 18, x1 = width - 8, y1 = height - 8;
        Identifier course = course();
        int[] set = selected != null && !selected.equals(course) ? new int[] {x1 - w, y1 - h, x1, y1, targets.indexOf(selected) + 1} : null;
        int shift = set != null ? w + 6 : 0;
        int[] clear = course != null ? new int[] {x1 - w - shift, y1 - h, x1 - shift, y1, 0} : null;
        return new int[][] {set, clear};
    }

    private void buttons(GuiGraphicsExtractor g, int mx, int my) {
        int[][] boxes = buttonBoxes();
        String[] keys = {"gui.spacers.set_course", "gui.spacers.clear_course"};
        for (int i = 0; i < 2; i++) {
            int[] b = boxes[i];
            if (b == null) continue;
            boolean hover = mx >= b[0] && mx < b[2] && my >= b[1] && my < b[3];
            int accent = i == 0 ? COURSE : 0xFFE05A5A;
            chamfer(g, b[0], b[1], b[2], b[3], 4, hover ? 0xF0404650 : 0xE02C3139, hover ? accent : HI);
            Component c = Component.translatable(keys[i]);
            g.text(font, c, (b[0] + b[2] - font.width(c)) / 2, b[1] + 5, hover ? accent : TEXT, false);
        }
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
        if (event.button() == 1) { // right click: back out to the whole system
            zoomTo(null);
            return true;
        }
        for (int[] b : buttonBoxes())
            if (b != null && mx >= b[0] && mx < b[2] && my >= b[1] && my < b[3]) {
                minecraft.gameMode.handleInventoryButtonClick(menu.containerId, b[4]);
                return true;
            }
        int row = (int) Math.floor((my - CAT_Y - 18) / ROW);
        if (mx >= 11 && mx < 8 + CAT_W - 3 && row >= 0 && row < targets.size()) {
            select(targets.get(row), false);
            return true;
        }
        float s = minecraft.getWindow().getGuiScale();
        float[] hit = bodyAt(mx * s, my * s);
        if (hit != null) {
            select(targets.get((int) hit[3]), true);
            return true;
        }
        return super.mouseClicked(event, doubleClick);
    }

    /** Selects a body; a second click on a planet with moons zooms into them, a moon shows its planet's moons. */
    private void select(Identifier id, boolean onMap) {
        Registry<CelestialBody> bodies = bodies();
        CelestialBody b = bodies.getValue(id);
        boolean again = id.equals(selected);
        selected = id;
        if (isMoon(bodies, b)) zoomTo(b.parent().get());
        else if (hasMoons(id) && (again || !onMap)) zoomTo(id);
        else if (!id.equals(focus)) zoomTo(null);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double dx, double dy) {
        if (dy < 0) zoomTo(null);
        else if (dy > 0 && selected != null) {
            CelestialBody b = bodies().getValue(selected);
            if (hasMoons(selected)) zoomTo(selected);
            else if (isMoon(bodies(), b)) zoomTo(b.parent().get());
        }
        return true;
    }
}
