#!/usr/bin/env python3
"""Draws the block, item and armour textures of SpaceRS in the flat "modern" style of SQ-Nuclear, at 32x32
(user's wish 04.12.2026: twice vanilla's 16x16; block/item model UVs stay 0..16, Minecraft scales).

Run from the repository root: python3 tools/textures.py  (needs Pillow). Overwrites the PNGs it draws.
"""
import random
from pathlib import Path

from PIL import Image

OUT = Path("src/main/resources/assets/spacers/textures")
S = 32  # texture size; all coordinates below are in this grid

# SQ-Nuclear "sqc" palette
HI, EDGE, FACE, FACE2, SEAM, RECESS, DEEP = "717b88", "353c45", "4f5762", "545d68", "4a525c", "24292f", "1d2026"
GREEN, BLUE, ORANGE, AMBER, RED, CUSHION = "43e88d", "7bd4ff", "d77942", "e8a33d", "e05a5a", "2f3a4f"
FUEL, FUEL_HI, FUEL_LO = "d9a23a", "f0c45e", "a8741f"
# space suit: white fabric with grey seams, gold visor
SUIT, SUIT_HI, SUIT_LO, SUIT_SEAM = "e4e7ec", "f6f7f9", "b9bec7", "9aa1ac"
VISOR, VISOR_HI, VISOR_LO = "d9a441", "f3d27a", "8a6420"


def rgb(c):
    return tuple(int(c[i:i + 2], 16) for i in (0, 2, 4)) + (255,)


class Tex:
    def __init__(self, w=S, h=S, fill=FACE):
        self.im = Image.new("RGBA", (w, h), rgb(fill) if fill else (0, 0, 0, 0))

    def rect(self, x0, y0, x1, y1, c):
        """Fills x0..x1, y0..y1 inclusive."""
        for y in range(y0, y1 + 1):
            for x in range(x0, x1 + 1):
                self.im.putpixel((x, y), rgb(c) if c else (0, 0, 0, 0))
        return self

    def px(self, x, y, c):
        self.im.putpixel((x, y), rgb(c))
        return self

    def frame(self, x0, y0, x1, y1, c):
        return self.rect(x0, y0, x1, y0, c).rect(x0, y1, x1, y1, c).rect(x0, y0, x0, y1, c).rect(x1, y0, x1, y1, c)

    def panel(self, x0=0, y0=0, x1=S - 1, y1=S - 1, inner=FACE, rivets=True):
        """Plate with a light top-left and dark bottom-right edge and a groove inside, like the sqc machine casings."""
        self.rect(x0, y0, x1, y1, inner)
        self.rect(x0, y0, x1, y0, HI).rect(x0, y0, x0, y1, HI)
        self.rect(x0, y1, x1, y1, EDGE).rect(x1, y0, x1, y1, EDGE)
        self.rect(x0 + 1, y0 + 1, x1 - 1, y0 + 1, FACE2).rect(x0 + 1, y0 + 1, x0 + 1, y1 - 1, FACE2)
        self.rect(x0 + 2, y0 + 2, x1 - 2, y0 + 2, EDGE).rect(x0 + 2, y0 + 2, x0 + 2, y1 - 2, EDGE)
        self.rect(x1 - 2, y0 + 3, x1 - 2, y1 - 2, HI).rect(x0 + 3, y1 - 2, x1 - 2, y1 - 2, HI)
        if rivets:
            for x, y in ((x0 + 4, y0 + 4), (x1 - 5, y0 + 4), (x0 + 4, y1 - 5), (x1 - 5, y1 - 5)):
                self.px(x, y, HI).px(x + 1, y + 1, EDGE)
        return self

    def save(self, name):
        p = OUT / f"{name}.png"
        p.parent.mkdir(parents=True, exist_ok=True)
        self.im.save(p)


def cockpit():
    t = Tex().panel()  # console outside and seat sides
    t.rect(6, 8, 25, 8, SEAM).rect(6, 9, 25, 9, FACE2).rect(6, 22, 25, 22, SEAM).rect(6, 23, 25, 23, FACE2)
    t.save("block/cockpit_side")
    s = Tex().panel()  # console face toward the pilot: screen with flight readout, LEDs, buttons
    s.rect(5, 5, 26, 19, RECESS).rect(6, 6, 25, 18, DEEP)
    s.rect(8, 15, 23, 15, BLUE).rect(8, 8, 8, 14, BLUE)  # axes
    for i, (x, y) in enumerate(((10, 13), (12, 12), (14, 10), (16, 11), (18, 9), (20, 10), (22, 8))):
        s.px(x, y, GREEN).px(x + 1, y, GREEN)
    s.rect(6, 23, 8, 25, RECESS).px(7, 24, GREEN).rect(11, 23, 13, 25, RECESS).px(12, 24, AMBER)
    s.rect(16, 23, 18, 25, RECESS).px(17, 24, RED).rect(21, 23, 26, 25, EDGE).rect(22, 24, 25, 24, SEAM)
    s.save("block/cockpit_screen")
    c = Tex().panel()  # seat cushion from above
    c.rect(6, 6, 25, 25, CUSHION).rect(6, 6, 25, 7, "3d4a63").rect(6, 14, 25, 16, RECESS)
    for x in (10, 15, 20):
        c.px(x, 10, RECESS).px(x, 21, RECESS)
    c.save("block/cockpit_seat")


def engine():
    n = Tex().panel()  # nozzle (thrust leaves here): rings, glowing centre
    n.rect(5, 5, 26, 26, EDGE).rect(6, 6, 25, 25, RECESS).rect(8, 8, 23, 23, DEEP)
    n.frame(10, 10, 21, 21, RECESS)
    n.rect(12, 12, 19, 19, ORANGE).rect(13, 13, 18, 18, AMBER).rect(15, 15, 16, 16, FUEL_HI)
    for x, y in ((5, 5), (26, 5), (5, 26), (26, 26)):
        n.px(x, y, FACE)
    n.save("block/engine_nozzle")
    s = Tex().panel()  # side: cooling vents and a warning stripe toward the nozzle
    for y in (7, 12, 17, 22):
        s.rect(6, y, 25, y + 1, RECESS).rect(6, y + 2, 25, y + 2, FACE2)
    for x in range(3, 29):
        s.px(x, 27, ORANGE if (x // 3) % 2 == 0 else DEEP).px(x, 28, ORANGE if (x // 3) % 2 == 0 else DEEP)
    s.save("block/engine_side")
    b = Tex().panel()  # back: feed port with status LEDs
    b.rect(10, 10, 21, 21, RECESS).rect(12, 12, 19, 19, SEAM).frame(12, 12, 19, 19, EDGE).rect(14, 14, 17, 17, DEEP)
    b.rect(6, 6, 7, 7, GREEN).rect(24, 6, 25, 7, BLUE)
    b.save("block/engine_back")


def fuel_tank():
    s = Tex().panel()  # side: sight glass showing fuel
    s.rect(12, 4, 19, 27, EDGE).rect(13, 5, 18, 26, RECESS).rect(14, 6, 17, 25, DEEP)
    s.rect(14, 14, 17, 25, FUEL).rect(14, 14, 14, 25, FUEL_HI).rect(17, 14, 17, 25, FUEL_LO)
    for y in (10, 18):
        s.rect(13, y, 13, y, HI)
    for y in (8, 23):
        s.rect(4, y, 9, y, SEAM).rect(22, y, 27, y, SEAM)
    s.save("block/fuel_tank_side")
    t = Tex().panel()  # top: filler cap
    t.rect(10, 10, 21, 21, EDGE).rect(11, 11, 20, 20, SEAM).rect(11, 11, 20, 11, HI).rect(11, 11, 11, 20, HI)
    t.rect(14, 15, 17, 16, EDGE).rect(25, 5, 26, 6, AMBER)
    t.save("block/fuel_tank_top")


def fuel():
    # shortcut: still textures, no animation strip; animate with a .mcmeta if a moving surface matters
    for name, w, h in (("block/fuel_still", S, S), ("block/fuel_flow", 2 * S, 2 * S)):
        t = Tex(w, h, FUEL)
        for y in range(h):
            for x in range(w):
                k = (x * 7 + y * 3) % 11
                if k == 0:
                    t.px(x, y, FUEL_HI)
                elif k in (5, 6):
                    t.px(x, y, FUEL_LO)
        t.save(name)
    b = Tex(fill=None)  # bucket in the same flat style
    b.rect(5, 4, 26, 5, SEAM).rect(4, 5, 5, 9, SEAM).rect(26, 5, 27, 9, SEAM)  # handle
    b.rect(6, 8, 25, 9, EDGE).rect(8, 10, 23, 11, FUEL_HI).rect(8, 12, 23, 13, FUEL)
    b.rect(6, 10, 7, 25, HI).rect(24, 10, 25, 25, EDGE).rect(8, 14, 23, 25, FACE2).rect(8, 26, 23, 27, EDGE)
    b.rect(10, 17, 21, 18, ORANGE)
    b.save("item/fuel_bucket")


def rock(name, base, spread, seed, specks=()):
    """Natural moon rock: per-pixel grey noise around base, a few lighter/darker specks; seeded, so reruns match."""
    rnd = random.Random(seed)
    t = Tex()
    r, g, b = rgb(base)[:3]
    for y in range(S):
        for x in range(S):
            d = rnd.randint(-spread, spread)
            t.im.putpixel((x, y), (r + d, g + d, b + d, 255))
    for c in specks:
        for _ in range(24):
            x, y = rnd.randrange(S), rnd.randrange(S)
            t.px(x, y, c)
            if rnd.random() < 0.4:
                t.px((x + 1) % S, y, c)
    t.save(f"block/{name}")


def moon():
    rock("regolith", "a3a3a0", 7, 1, ("8a8a87", "bdbdb9"))
    rock("moon_stone", "8c8c8a", 9, 2, ("6e6e6c", "a6a6a3"))
    rock("mare_basalt", "4b4b4e", 6, 3, ("3a3a3d", "626266"))


def oxygen_generator():
    s = Tex().panel()  # side: fan grille
    s.rect(7, 7, 24, 24, EDGE).rect(8, 8, 23, 23, RECESS)
    for y in range(9, 23, 3):
        s.rect(9, y, 22, y, SEAM)
    s.rect(14, 14, 17, 17, FACE2).frame(14, 14, 17, 17, HI)
    s.save("block/oxygen_generator_side")
    for name, led in (("sealed", GREEN), ("leaking", RED)):
        t = Tex().panel()  # top: oxygen outlet with status light
        t.rect(9, 9, 22, 22, EDGE).rect(10, 10, 21, 21, RECESS)
        for x, y in ((12, 12), (16, 12), (12, 16), (16, 16)):
            t.rect(x + 1, y + 1, x + 3, y + 3, DEEP).px(x + 2, y + 2, BLUE)
        t.rect(24, 5, 26, 7, EDGE).px(25, 6, led).px(24, 6, led)
        t.save(f"block/oxygen_generator_top_{name}")


def solar_panel():
    t = Tex().panel(rivets=False)  # top: 4x4 blue cells in a thin frame
    t.rect(3, 3, 28, 28, DEEP)
    for cx in range(4):
        for cy in range(4):
            x0, y0 = 4 + cx * 6, 4 + cy * 6
            t.rect(x0, y0, x0 + 4, y0 + 4, "2a4f7a").rect(x0, y0, x0 + 4, y0, "3f6fa3").px(x0 + 1, y0 + 1, BLUE)
    t.save("block/solar_panel_top")
    s = Tex().panel(rivets=False)  # side of the thin panel (only the top 6 of 16 px show)
    s.rect(0, 0, 31, 3, "2a4f7a").rect(0, 0, 31, 0, "3f6fa3")
    s.save("block/solar_panel_side")
    b = Tex().panel(rivets=False)  # underside of the cell array: frame with cross struts and a cable duct
    b.rect(3, 15, 28, 16, EDGE).rect(15, 3, 16, 28, EDGE).rect(3, 15, 28, 15, SEAM).rect(15, 3, 15, 28, SEAM)
    b.rect(12, 12, 19, 19, RECESS).frame(12, 12, 19, 19, HI)
    b.save("block/solar_panel_back")
    m = Tex(fill=FACE)  # post and junction box: dark metal with a status LED and cable gland
    for y in range(0, S, 4):
        m.rect(0, y, S - 1, y, SEAM)
    m.rect(0, 0, 0, S - 1, HI).rect(S - 1, 0, S - 1, S - 1, EDGE)
    m.rect(10, 8, 21, 23, RECESS).frame(10, 8, 21, 23, EDGE).rect(13, 11, 14, 12, GREEN).rect(17, 18, 18, 21, DEEP)
    m.save("block/solar_panel_post")


def machines():
    c = Tex().panel()  # machine casing: plate with a cross seam
    c.rect(4, 15, 27, 15, SEAM).rect(4, 16, 27, 16, FACE2)
    c.save("block/machine_casing")
    for name, led in (("formed", GREEN), ("unformed", RED)):
        f = Tex().panel()  # electrolyzer controller front: screen with rising bubbles, status light
        f.rect(5, 5, 26, 20, RECESS).rect(6, 6, 25, 19, DEEP)
        for x, y in ((9, 16), (11, 12), (14, 17), (15, 9), (19, 14), (21, 10), (23, 17)):
            f.px(x, y, BLUE).px(x + 1, y, BLUE)
        f.rect(6, 23, 25, 23, SEAM).rect(6, 24, 25, 24, FACE2)
        f.rect(22, 25, 26, 27, EDGE).rect(23, 26, 25, 26, led)
        f.save(f"block/electrolyzer_front_{name}")
    for name, ring, mid in (("energy_port", RED, "ffe27a"), ("water_port", "3a78c9", BLUE), ("fuel_port", FUEL_LO, FUEL)):
        p = Tex().panel()  # port: coloured socket in the middle
        p.rect(8, 8, 23, 23, EDGE).rect(9, 9, 22, 22, ring).rect(11, 11, 20, 20, DEEP).rect(13, 13, 18, 18, mid)
        p.rect(15, 15, 16, 16, DEEP)
        p.save(f"block/{name}")


def suit_icons():
    h = Tex(fill=None)  # helmet: white shell, gold visor
    h.rect(8, 5, 23, 26, SUIT).rect(6, 8, 25, 24, SUIT).rect(8, 5, 23, 6, SUIT_HI).rect(24, 9, 25, 24, SUIT_LO)
    h.rect(9, 11, 22, 19, VISOR).rect(9, 11, 22, 12, VISOR_HI).rect(9, 19, 22, 19, VISOR_LO).rect(10, 13, 12, 14, "fff3c8")
    h.rect(6, 25, 25, 27, SUIT_SEAM).rect(7, 26, 24, 26, SUIT_LO)
    h.save("item/space_helmet")
    c = Tex(fill=None)  # suit: torso with arms, chest panel, LEDs
    c.rect(9, 5, 22, 27, SUIT).rect(3, 6, 8, 20, SUIT).rect(23, 6, 28, 20, SUIT)
    c.rect(9, 5, 22, 6, SUIT_HI).rect(3, 21, 8, 23, SUIT_SEAM).rect(23, 21, 28, 23, SUIT_SEAM)
    c.rect(12, 5, 19, 7, SUIT_SEAM).rect(12, 11, 19, 17, FACE).frame(12, 11, 19, 17, EDGE)
    c.px(14, 13, GREEN).px(16, 13, BLUE).px(18, 13, AMBER).rect(13, 15, 18, 15, RECESS)
    c.rect(9, 24, 22, 25, SUIT_SEAM)
    c.save("item/space_suit")
    l = Tex(fill=None)  # leggings
    l.rect(8, 4, 23, 9, SUIT).rect(8, 4, 23, 5, SUIT_SEAM).rect(8, 10, 14, 28, SUIT).rect(17, 10, 23, 28, SUIT)
    l.rect(8, 17, 14, 18, SUIT_SEAM).rect(17, 17, 23, 18, SUIT_SEAM).rect(14, 10, 14, 28, SUIT_LO).rect(23, 10, 23, 28, SUIT_LO)
    l.save("item/space_leggings")
    b = Tex(fill=None)  # boots: white with dark soles
    b.rect(5, 10, 13, 24, SUIT).rect(18, 10, 26, 24, SUIT).rect(5, 10, 13, 11, SUIT_SEAM).rect(18, 10, 26, 11, SUIT_SEAM)
    b.rect(3, 22, 13, 24, SUIT).rect(16, 22, 26, 24, SUIT)
    b.rect(3, 25, 13, 27, EDGE).rect(16, 25, 26, 27, EDGE)
    b.save("item/space_boots")


# Space suit model: bone -> cubes (origin, size, uv in 64-grid, inflate, mirror). Model and texture are written from
# this one list, so the UV areas always match. Bone names and pivots: GeckoLib armour (skill geckolib-entities-263).
SUIT_BONES = {
    "armorHead": ([0, 24, 0], [
        ("helmet", [-4, 24, -4], [8, 8, 8], [0, 0], 1.0),
        ("visor", [-3, 26, -5.4], [6, 4, 1], [16, 32], 0.0),
        ("lamp", [-5.8, 28, -2], [1, 2, 2], [32, 32], 0.0),
        ("antenna", [4, 32, 1.5], [1, 3, 1], [40, 32], -0.25),
    ]),
    "armorBody": ([0, 24, 0], [
        ("torso", [-4, 12, -2], [8, 12, 4], [16, 16], 0.6),
        ("pack", [-3.5, 13, 2.6], [7, 9, 3], [32, 0], 0.0),
        ("bottle", [-3, 22, 3.1], [2, 3, 2], [44, 32], 0.0),
        ("bottle", [1, 22, 3.1], [2, 3, 2], [44, 32], 0.0),
        ("panel", [-2.5, 17, -3.4], [5, 3, 1], [52, 32], 0.0),
        ("pouch", [1.5, 12.5, -3.2], [2, 2, 1], [20, 48], 0.0),
        ("pouch", [-3.5, 12.5, -3.2], [2, 2, 1], [20, 48], 0.0),
    ]),
    "armorRightArm": ([-5, 22, 0], [
        ("arm", [-8, 12, -2], [4, 12, 4], [40, 16], 0.55),
        ("shoulder", [-8.75, 23, -2.5], [5, 2, 5], [0, 40], 0.0),
        ("glove", [-8, 12, -2], [4, 3, 4], [20, 40], 0.8),
    ]),
    "armorLeftArm": ([5, 22, 0], [
        ("arm", [4, 12, -2], [4, 12, 4], [40, 16], 0.55),
        ("shoulder", [3.75, 23, -2.5], [5, 2, 5], [0, 40], 0.0),
        ("glove", [4, 12, -2], [4, 3, 4], [20, 40], 0.8),
    ]),
    "armorRightLeg": ([-1.9, 12, 0], [
        ("leg", [-3.9, 0, -2], [4, 12, 4], [0, 16], 0.45),
        ("knee", [-3.4, 4, -2.9], [3, 3, 1], [36, 40], 0.0),
    ]),
    "armorLeftLeg": ([1.9, 12, 0], [
        ("leg", [-0.1, 0, -2], [4, 12, 4], [0, 16], 0.45),
        ("knee", [0.4, 4, -2.9], [3, 3, 1], [36, 40], 0.0),
    ]),
    "armorRightBoot": ([-1.9, 12, 0], [
        ("boot", [-3.9, 0, -2], [4, 4, 4], [0, 32], 0.75),
        ("sole", [-3.9, 0, -2], [4, 1, 4], [0, 48], 0.95),
    ]),
    "armorLeftBoot": ([1.9, 12, 0], [
        ("boot", [-0.1, 0, -2], [4, 4, 4], [0, 32], 0.75),
        ("sole", [-0.1, 0, -2], [4, 1, 4], [0, 48], 0.95),
    ]),
}
STAR = "f6f7f9"


def suit_armor():
    """GeckoLib suit: model geckolib/models/armor/space_suit.geo.json and its texture, box UV on a 64x64 grid drawn at
    2x (128x128)."""
    import json
    bones = []
    for name, (pivot, cubes) in SUIT_BONES.items():
        bone = {"name": name, "pivot": pivot, "cubes": [{"origin": o, "size": sz, "uv": uv, "inflate": inf}
                                                       for _, o, sz, uv, inf in cubes]}
        if "Left" in name:
            bone["mirror"] = True
        bones.append(bone)
    geo = {"format_version": "1.12.0", "minecraft:geometry": [{"description": {
        "identifier": "geometry.space_suit", "texture_width": 64, "texture_height": 64, "visible_bounds_width": 3,
        "visible_bounds_height": 3, "visible_bounds_offset": [0, 1.5, 0]}, "bones": bones}]}
    model = OUT.parent / "geckolib/models/armor/space_suit.geo.json"
    model.parent.mkdir(parents=True, exist_ok=True)
    model.write_text(json.dumps(geo, indent=2) + "\n")

    t = Tex(128, 128, fill=None)
    k = 2

    def faces(uv, size):
        """Pixel rectangles (x0, y0, x1, y1 inclusive) of the six faces of a box-UV cube."""
        (u, v), (w, h, d) = uv, size
        r = lambda a, b, c, e: (a * k, b * k, c * k - 1, e * k - 1)
        return {"top": r(u + d, v, u + d + w, v + d), "bottom": r(u + d + w, v, u + d + 2 * w, v + d),
                "right": r(u, v + d, u + d, v + d + h), "front": r(u + d, v + d, u + d + w, v + d + h),
                "left": r(u + d + w, v + d, u + 2 * d + w, v + d + h), "back": r(u + 2 * d + w, v + d, u + 2 * d + 2 * w, v + d + h)}

    def paint(uv, size, base, hi, lo, seam=None):
        """Flat shading: light top, dark bottom and left, light edge on top of each side face, seam at its foot."""
        f = faces(uv, size)
        for name, (x0, y0, x1, y1) in f.items():
            t.rect(x0, y0, x1, y1, hi if name == "top" else lo if name in ("bottom", "left") else base)
            if name not in ("top", "bottom"):
                t.rect(x0, y0, x1, y0, hi)
                if seam:
                    t.rect(x0, y1, x1, y1, seam)
        return f

    def sides(f):
        return [f[n] for n in ("right", "front", "left", "back")]

    # helmet: shell with a rim round the visor opening, side ports, back vent
    f = paint([0, 0], [8, 8, 8], SUIT, SUIT_HI, SUIT_LO, SUIT_SEAM)
    x0, y0, x1, y1 = f["front"]
    t.frame(x0 + 1, y0 + 3, x1 - 1, y1 - 3, SUIT_SEAM).rect(x0 + 2, y0 + 4, x1 - 2, y1 - 4, DEEP)
    t.rect(x0 + 1, y1 - 2, x1 - 1, y1 - 1, SUIT_SEAM)  # neck ring
    for side in ("right", "left"):
        a0, b0, a1, b1 = f[side]
        t.rect(a0 + 5, b0 + 5, a1 - 5, b1 - 6, SUIT_SEAM).rect(a0 + 6, b0 + 6, a1 - 6, b1 - 7, FACE).px(a0 + 7, b0 + 7, BLUE)
    a0, b0, a1, b1 = f["back"]
    for y in range(b0 + 5, b1 - 4, 2):
        t.rect(a0 + 5, y, a1 - 5, y, SUIT_SEAM)
    # visor: gold, reflection streaks
    f = paint([16, 32], [6, 4, 1], VISOR, VISOR_HI, VISOR_LO)
    x0, y0, x1, y1 = f["front"]
    t.rect(x0, y0, x1, y1, VISOR).rect(x0, y0, x1, y0, VISOR_HI).rect(x0, y1, x1, y1, VISOR_LO)
    t.rect(x0 + 1, y0 + 2, x0 + 3, y0 + 2, "fff3c8").rect(x0 + 1, y0 + 3, x0 + 2, y0 + 3, "fff3c8").px(x0 + 5, y0 + 2, "fff3c8")
    # lamp and antenna
    f = paint([32, 32], [1, 2, 2], FACE, HI, EDGE)
    for x0, y0, x1, y1 in sides(f):
        t.rect(x0, y0, x1, y1, FACE)
    x0, y0, x1, y1 = f["front"]
    t.rect(x0, y0, x1, y1, "fffbe0")
    f = paint([40, 32], [1, 3, 1], SUIT_SEAM, SUIT_HI, EDGE)
    t.rect(f["top"][0], f["top"][1], f["top"][2], f["top"][3], RED)
    for x0, y0, x1, y1 in sides(f):
        t.rect(x0, y0, x1, y0 + 1, RED)

    # torso: zip, chest stripe, name tape, belt, back seams
    f = paint([16, 16], [8, 12, 4], SUIT, SUIT_HI, SUIT_LO, SUIT_SEAM)
    x0, y0, x1, y1 = f["front"]
    cx = (x0 + x1) // 2
    t.rect(cx, y0 + 2, cx, y1 - 6, SUIT_SEAM)
    for y in range(y0 + 3, y1 - 6, 2):
        t.px(cx + 1, y, SUIT_LO)
    t.rect(x0, y0 + 3, x1, y0 + 4, BLUE).rect(x0 + 2, y0 + 6, x0 + 5, y0 + 7, SUIT_SEAM)  # stripe, name tape
    t.rect(x0, y1 - 6, x1, y1 - 4, EDGE).rect(cx - 1, y1 - 6, cx + 1, y1 - 4, HI)  # belt + buckle
    for name in ("right", "left", "back"):
        a0, b0, a1, b1 = f[name]
        t.rect(a0, b1 - 6, a1, b1 - 4, EDGE)
    a0, b0, a1, b1 = f["back"]
    t.rect(a0 + 3, b0 + 2, a0 + 3, b1 - 8, SUIT_SEAM).rect(a1 - 3, b0 + 2, a1 - 3, b1 - 8, SUIT_SEAM)
    # pack: plate with gauges, vents and a warning stripe
    f = paint([32, 0], [7, 9, 3], FACE, HI, EDGE, EDGE)
    x0, y0, x1, y1 = f["back"]
    t.rect(x0 + 2, y0 + 2, x1 - 2, y0 + 7, RECESS)
    for gx, c in ((x0 + 3, GREEN), (x0 + 7, BLUE)):
        t.rect(gx, y0 + 3, gx + 2, y0 + 5, DEEP).px(gx + 1, y0 + 4, c).px(gx + 2, y0 + 3, c)
    t.rect(x1 - 4, y0 + 3, x1 - 3, y0 + 4, AMBER)
    for y in range(y0 + 9, y1 - 4, 2):
        t.rect(x0 + 3, y, x1 - 3, y, RECESS)
    for x in range(x0 + 1, x1):
        t.px(x, y1 - 2, ORANGE if (x // 2) % 2 == 0 else DEEP)
    # oxygen bottles: blue-grey with a band
    f = paint([44, 32], [2, 3, 2], "8fa7c0", "b4c7da", "6d8299")
    for x0, y0, x1, y1 in sides(f):
        t.rect(x0, y0 + 2, x1, y0 + 2, SUIT)
    t.rect(f["top"][0] + 1, f["top"][1] + 1, f["top"][2] - 1, f["top"][3] - 1, EDGE)
    # chest control panel: LEDs and buttons
    f = paint([52, 32], [5, 3, 1], FACE, HI, EDGE)
    x0, y0, x1, y1 = f["front"]
    t.rect(x0 + 1, y0 + 1, x1 - 1, y1 - 1, RECESS)
    t.px(x0 + 2, y0 + 2, GREEN).px(x0 + 4, y0 + 2, BLUE).px(x0 + 6, y0 + 2, AMBER).rect(x1 - 3, y0 + 2, x1 - 2, y1 - 2, RED)
    # pouches
    f = paint([20, 48], [2, 2, 1], SUIT_LO, SUIT, SUIT_SEAM)
    x0, y0, x1, y1 = f["front"]
    t.rect(x0, y0, x1, y0 + 1, SUIT_SEAM).px((x0 + x1) // 2, y0 + 2, EDGE)

    # arms: seams, mission band with patch, elbow fold
    f = paint([40, 16], [4, 12, 4], SUIT, SUIT_HI, SUIT_LO, SUIT_SEAM)
    for x0, y0, x1, y1 in sides(f):
        t.rect(x0, y0 + 5, x1, y0 + 6, BLUE).rect(x0, y0 + 13, x1, y0 + 13, SUIT_SEAM)
    x0, y0, x1, y1 = f["right"]  # outer side: patch
    t.rect(x0 + 2, y0 + 8, x1 - 2, y0 + 11, BLUE).px(x0 + 4, y0 + 9, STAR).px(x0 + 3, y0 + 10, STAR).px(x0 + 5, y0 + 10, STAR)
    f = paint([0, 40], [5, 2, 5], SUIT, SUIT_HI, SUIT_LO, BLUE)  # shoulder pads with blue rim
    f = paint([20, 40], [4, 3, 4], "7d8794", "9aa3ae", "5d6671", EDGE)  # gloves
    for x0, y0, x1, y1 in sides(f):
        t.rect(x0, y0, x1, y0 + 1, SUIT_SEAM)
        for x in range(x0 + 1, x1, 2):
            t.px(x, y1 - 2, "5d6671")

    # legs: side seam, thigh pocket, knee pads
    f = paint([0, 16], [4, 12, 4], SUIT, SUIT_HI, SUIT_LO, SUIT_SEAM)
    for name in ("right", "left"):
        x0, y0, x1, y1 = f[name]
        t.rect((x0 + x1) // 2, y0, (x0 + x1) // 2, y1, SUIT_SEAM)
    x0, y0, x1, y1 = f["front"]
    t.rect(x0 + 1, y0 + 3, x1 - 2, y0 + 7, SUIT_LO).rect(x0 + 1, y0 + 3, x1 - 2, y0 + 3, SUIT_SEAM)
    f = paint([36, 40], [3, 3, 1], SUIT_SEAM, SUIT_LO, EDGE)
    x0, y0, x1, y1 = f["front"]
    t.rect(x0 + 1, y0 + 2, x1 - 1, y1 - 2, "8a919c")
    # boots and soles
    f = paint([0, 32], [4, 4, 4], SUIT, SUIT_HI, SUIT_LO, SUIT_SEAM)
    for x0, y0, x1, y1 in sides(f):
        t.rect(x0, y0 + 2, x1, y0 + 2, BLUE)
    f = paint([0, 48], [4, 1, 4], EDGE, FACE, DEEP)
    x0, y0, x1, y1 = f["bottom"]
    for y in range(y0, y1 + 1, 2):
        t.rect(x0, y, x1, y, DEEP)
    t.save("armor/space_suit")


def ore(name, base_rock, ore_colors, seed):
    """A moon rock texture (already drawn by moon()) with blobs of ore in it."""
    rnd = random.Random(seed)
    t = Tex()
    t.im = Image.open(OUT / f"block/{base_rock}.png").convert("RGBA")
    for _ in range(7):
        cx, cy = rnd.randrange(3, S - 4), rnd.randrange(3, S - 4)
        for dx, dy in ((0, 0), (1, 0), (0, 1), (1, 1), (2, 1), (1, 2), (-1, 1)):
            if rnd.random() < 0.85:
                t.px(cx + dx, cy + dy, ore_colors[(dx + dy) % len(ore_colors)])
        t.px(cx, cy, ore_colors[0])
    t.save(f"block/{name}")


def moon_resources():
    ore("moon_iron_ore", "moon_stone", ("d8af93", "b58b6c", "e8c9b0"), 11)
    ore("ilmenite_ore", "mare_basalt", ("1b1b22", "8d8fa3", "2c2c38"), 12)
    ore("helium3_regolith", "regolith", ("c7b8ff", "9f8ce6", "e3dcff"), 13)
    rock("moon_ice", "a9cfe6", 8, 14, ("8fbcd9", "d4ecf8"))
    r = Tex(fill=None)  # raw ilmenite: dark lump with metallic glints
    r.rect(9, 9, 23, 23, "2c2c38").rect(7, 12, 25, 21, "2c2c38").rect(12, 7, 20, 25, "2c2c38")
    r.rect(9, 9, 15, 10, "4a4a5c").rect(7, 12, 8, 17, "4a4a5c").rect(18, 23, 24, 24, "1b1b22").rect(24, 15, 25, 21, "1b1b22")
    for x, y in ((12, 13), (18, 11), (15, 18), (21, 17), (10, 19)):
        r.px(x, y, "8d8fa3").px(x + 1, y, "b9bccc")
    r.save("item/raw_ilmenite")
    i = Tex(fill=None)  # titanium ingot: pale blue-grey bar
    i.rect(6, 12, 25, 21, "b9c2cc").rect(8, 10, 27, 12, "dfe6ee").rect(25, 12, 27, 19, "8e99a6")
    i.rect(6, 21, 25, 22, "6f7a87").rect(6, 12, 6, 21, "dfe6ee").rect(9, 15, 20, 15, "dfe6ee")
    i.save("item/titanium_ingot")
    h = Tex(fill=None)  # helium-3 sample: glass vial with a violet glow, metal caps
    h.rect(11, 4, 20, 7, FACE).rect(11, 4, 20, 4, HI).rect(11, 24, 20, 27, FACE).rect(11, 27, 20, 27, EDGE)
    h.rect(12, 8, 19, 23, "3b3352").rect(13, 9, 18, 22, "9f8ce6").rect(14, 10, 15, 21, "c7b8ff").px(16, 14, "ffffff")
    h.save("item/helium3")
    o = Tex(fill=None)  # oxygen bottle: blue cylinder with valve
    o.rect(13, 3, 18, 5, FACE).rect(15, 2, 16, 2, HI).rect(11, 6, 20, 8, SEAM)
    o.rect(9, 9, 22, 28, "3a78c9").rect(9, 9, 10, 28, BLUE).rect(21, 9, 22, 28, "24508a").rect(9, 28, 22, 29, "24508a")
    o.rect(11, 15, 20, 19, SUIT).rect(12, 16, 19, 18, SUIT_LO).px(13, 17, "3a78c9").px(15, 17, "3a78c9")
    o.save("item/oxygen_tank")


def titanium_tier():
    """Titanium engine and tank: the iron ones, lighter and bluish (titanium palette)."""
    for src, dst in (("engine_nozzle", "titanium_engine_nozzle"), ("engine_side", "titanium_engine_side"),
                     ("engine_back", "titanium_engine_back"), ("fuel_tank_side", "titanium_fuel_tank_side"),
                     ("fuel_tank_top", "titanium_fuel_tank_top")):
        im = Image.open(OUT / f"block/{src}.png").convert("RGBA")
        for y in range(im.height):
            for x in range(im.width):
                r, g, b, a = im.getpixel((x, y))
                if abs(r - g) < 20 and abs(g - b) < 30:  # greys only; LEDs and fuel keep their colour
                    r, g, b = min(255, int(r * 1.6) + 10), min(255, int(g * 1.65) + 14), min(255, int(b * 1.7) + 22)
                im.putpixel((x, y), (r, g, b, a))
        im.save(OUT / f"block/{dst}.png")


def power():
    b = Tex().panel()  # battery side: three charge cells with level bars
    for i in range(3):
        x0 = 6 + i * 7
        b.rect(x0, 6, x0 + 5, 25, EDGE).rect(x0 + 1, 7, x0 + 4, 24, DEEP).rect(x0 + 1, 13, x0 + 4, 24, GREEN)
        b.rect(x0 + 1, 13, x0 + 4, 13, "8ff2b9")
    b.save("block/battery_side")
    f = Tex().panel()  # battery front: output socket
    f.rect(8, 8, 23, 23, EDGE).rect(9, 9, 22, 22, RED).rect(11, 11, 20, 20, DEEP).rect(13, 13, 18, 18, "ffe27a")
    f.rect(15, 15, 16, 16, DEEP).rect(24, 4, 26, 6, EDGE).px(25, 5, AMBER)
    f.save("block/battery_front")
    c = Tex(fill="2b2f36")  # cable: dark insulation with copper core showing at the ends
    for x in range(0, S, 4):
        c.rect(x, 0, x, S - 1, "353a42")
    c.rect(10, 10, 21, 21, "b8693a").rect(12, 12, 19, 19, "d98a52").rect(12, 12, 15, 15, "f0b07a")
    c.save("block/cable")


def dungeon():
    """Teil 12b: selenite crystal, seal basalt (glowing runes), chamber basalt (dark slabs with faint seams)."""
    rnd = random.Random(21)
    t = Tex()
    for y in range(S):
        for x in range(S):
            d = rnd.randint(-6, 6)
            t.im.putpixel((x, y), (218 + d, 226 + d, 214 + d, 255))
    for i in range(0, S + S, 7):  # crystal facets: diagonal light and shadow lines
        for k in range(S):
            x, y = (i - k) % S, k
            t.px(x, y, "f6fbf0")
            t.px((x + 2) % S, y, "b9c4b4")
    t.rect(0, 0, S - 1, 0, "c6d0c0").rect(0, S - 1, S - 1, S - 1, "a9b3a4")
    t.save("block/selenite")
    rock("chamber_basalt", "34343a", 4, 22, ("2a2a30", "45454c"))
    c = Tex()
    c.im = Image.open(OUT / "block/chamber_basalt.png").convert("RGBA")
    c.rect(0, 15, S - 1, 15, "26262b").rect(15, 0, 15, 14, "26262b").rect(7, 16, 7, S - 1, "26262b").rect(23, 16, 23, S - 1, "26262b")
    c.save("block/chamber_basalt")
    r = Tex()
    r.im = Image.open(OUT / "block/chamber_basalt.png").convert("RGBA")
    r.rect(4, 4, 27, 4, "5fd3e0").rect(4, 27, 27, 27, "5fd3e0").rect(4, 4, 4, 27, "5fd3e0").rect(27, 4, 27, 27, "5fd3e0")
    r.rect(15, 8, 16, 23, "9cf0f8").rect(9, 15, 22, 16, "9cf0f8").rect(11, 11, 12, 12, "5fd3e0").rect(19, 19, 20, 20, "5fd3e0")
    r.save("block/seal_basalt")


if __name__ == "__main__":
    cockpit()
    engine()
    fuel_tank()
    fuel()
    moon()
    oxygen_generator()
    suit_icons()
    suit_armor()
    solar_panel()
    machines()
    moon_resources()
    titanium_tier()
    power()
    dungeon()
