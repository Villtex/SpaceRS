#!/usr/bin/env python3
"""Draws the block, item and armour textures of SpaceRS in the flat "modern" style of SQ-Nuclear, at 32x32
(user's wish 04.12.2026: twice vanilla's 16x16; block/item model UVs stay 0..16, Minecraft scales).

Run from the repository root: python3 tools/textures.py  (needs Pillow). Overwrites the PNGs it draws.
"""
import colorsys
import math
import random
from pathlib import Path

from PIL import Image, ImageEnhance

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
    return tuple(int(c[i:i + 2], 16) for i in (0, 2, 4)) + (int(c[6:8], 16) if len(c) == 8 else 255,)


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


def nav_computer():
    """Monitor on a stand with a keyboard deck: glowing system map screen, dark bezel, keys, metal casing."""
    t = Tex(fill="06161b")  # screen glass (lit model part): map of the system in phosphor colours
    for y in range(0, S, 2):
        t.rect(0, y, S - 1, y, "081c22")  # scan lines
    for r in (5, 9, 13):
        for a in range(0, 360, 4):
            t.px(16 + round(r * math.cos(math.radians(a))), 16 + round(r * 0.55 * math.sin(math.radians(a))), "1d4a46")
    t.rect(15, 15, 16, 16, "f0c45e").px(14, 15, "a8741f").px(17, 16, "a8741f")  # sun
    t.px(21, 14, "7bd4ff").px(7, 18, "8cf5dc")
    for x, y in ((24, 21), (26, 21), (24, 23), (26, 23)):
        t.px(x, y, AMBER)  # target brackets around the outer planet
    t.px(25, 22, ORANGE)
    for x, y in ((10, 12), (13, 13), (19, 17), (22, 19)):
        t.px(x, y, "3c8c7e")  # dashed course
    t.rect(8, 11, 9, 12, "7bd4ff")  # ship
    t.rect(1, 1, 9, 1, "3c8c7e").rect(1, 3, 6, 3, "1d4a46")  # tab and status line
    t.rect(22, 1, 30, 1, AMBER)
    t.rect(1, 29, 12, 29, "3c8c7e")
    t.save("block/nav_computer_screen")
    z = Tex().panel(rivets=False)  # bezel: dark frame around the glass with a power LED
    z.rect(2, 2, 29, 29, "2a3038").rect(3, 3, 28, 28, DEEP)
    z.rect(4, 4, 27, 27, "0d1013")
    z.px(28, 29, GREEN).px(26, 29, AMBER)
    z.save("block/nav_computer_bezel")
    k = Tex(fill=RECESS)  # keyboard deck from above
    k.frame(0, 0, S - 1, S - 1, EDGE).rect(1, 1, S - 2, 1, FACE2)
    for row, y in enumerate((4, 10, 16)):
        for x in range(3, 28, 4):
            k.rect(x, y, x + 2, y + 3, "6c7682").rect(x, y + 3, x + 2, y + 3, EDGE).px(x, y, "8a94a0")
    k.rect(7, 22, 22, 25, "6c7682").rect(7, 25, 22, 25, EDGE)  # space bar
    k.rect(25, 22, 28, 25, "2e6b4d").px(26, 23, GREEN).px(27, 23, GREEN)  # glowing enter key
    k.px(3, 28, AMBER).px(5, 28, GREEN)
    k.save("block/nav_computer_keys")
    c = Tex().panel(rivets=False)  # casing
    c.rect(4, 15, 27, 15, SEAM).rect(4, 16, 27, 16, FACE2)
    for x in range(8, 24, 3):
        c.rect(x, 20, x + 1, 26, RECESS)  # vents
    c.save("block/nav_computer_casing")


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
    rock("mare_regolith", "605f5d", 7, 4, ("4d4c4a", "75746f"))  # dark dust of the maria (Teil 17o)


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
    a = Tex().panel(rivets=False)  # tellurium panel: same layout, dark green-black cadmium telluride thin film
    a.rect(3, 3, 28, 28, DEEP)
    for cx in range(4):
        for cy in range(4):
            x0, y0 = 4 + cx * 6, 4 + cy * 6
            a.rect(x0, y0, x0 + 4, y0 + 4, "1d2b24").rect(x0, y0, x0 + 4, y0, "2f4a3c").px(x0 + 1, y0 + 1, "5e8a6e")
    a.save("block/advanced_solar_panel_top")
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
    for name, ring, mid in (("energy_port", RED, "ffe27a"), ("water_port", "3a78c9", BLUE), ("fuel_port", FUEL_LO, FUEL),
                            ("oxygen_port", "e4e7ec", "8fb8ff")):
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
    for sample, dark, glow, light in (("helium3", "3b3352", "9f8ce6", "c7b8ff"), ("deuterium", "123f4d", "57dbe8", "b8fbff")):
        h = Tex(fill=None)  # sample: glass vial with a violet (turquoise) glow, metal caps
        h.rect(11, 4, 20, 7, FACE).rect(11, 4, 20, 4, HI).rect(11, 24, 20, 27, FACE).rect(11, 27, 20, 27, EDGE)
        h.rect(12, 8, 19, 23, dark).rect(13, 9, 18, 22, glow).rect(14, 10, 15, 21, light).px(16, 14, "ffffff")
        h.save(f"item/{sample}")
    for machine, mark in (("electrolyzer", "8fb8ff"), ("pumpjack", "d9a23a"), ("refinery", "e05a5a"), ("seismic_station", "46c46a"), ("geothermal_generator", "f97316")):
        b = Tex(fill=None)  # blueprint: rolled blue sheet, white grid, a machine outline, a coloured tab per machine
        b.rect(4, 5, 27, 26, "2f5fa8").rect(4, 5, 27, 5, "4a7cc6").rect(4, 26, 27, 26, "1f4277")
        for i in range(8, 26, 4):
            b.rect(i, 7, i, 24, "3d6fbb").rect(6, i - 1, 25, i - 1, "3d6fbb")
        b.frame(9, 13, 22, 22, "e8eef7").rect(12, 9, 14, 13, "e8eef7").rect(17, 10, 19, 13, "e8eef7")
        b.rect(9, 17, 22, 17, "b9c9e2")
        b.rect(2, 4, 4, 27, "dfe6ee").rect(27, 4, 29, 27, "dfe6ee").rect(2, 4, 2, 27, "b9c2cc").rect(29, 4, 29, 27, "b9c2cc")
        b.rect(22, 5, 26, 8, mark)
        b.save(f"item/{machine}_blueprint")
    o = Tex(fill=None)  # oxygen bottle: blue cylinder with valve
    o.rect(13, 3, 18, 5, FACE).rect(15, 2, 16, 2, HI).rect(11, 6, 20, 8, SEAM)
    o.rect(9, 9, 22, 28, "3a78c9").rect(9, 9, 10, 28, BLUE).rect(21, 9, 22, 28, "24508a").rect(9, 28, 22, 29, "24508a")
    o.rect(11, 15, 20, 19, SUIT).rect(12, 16, 19, 18, SUIT_LO).px(13, 17, "3a78c9").px(15, 17, "3a78c9")
    o.save("item/oxygen_tank")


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
    for y in range(S):  # put out by the core in the eclipse: the same crystal, dim and grey-blue
        for x in range(S):
            r_, g_, b_, a_ = t.im.getpixel((x, y))
            t.im.putpixel((x, y), (int(r_ * 0.32), int(g_ * 0.34), int(b_ * 0.42), a_))
    t.save("block/selenite_off")
    rock("chamber_basalt", "74747e", 4, 22, ("66666f", "84848d"))  # lighter since 17o: dark slabs vanished without night vision
    c = Tex()
    c.im = Image.open(OUT / "block/chamber_basalt.png").convert("RGBA")
    c.rect(0, 15, S - 1, 15, "55555e").rect(15, 0, 15, 14, "55555e").rect(7, 16, 7, S - 1, "55555e").rect(23, 16, 23, S - 1, "55555e")
    c.save("block/chamber_basalt")
    r = Tex()
    r.im = Image.open(OUT / "block/chamber_basalt.png").convert("RGBA")
    r.rect(4, 4, 27, 4, "5fd3e0").rect(4, 27, 27, 27, "5fd3e0").rect(4, 4, 4, 27, "5fd3e0").rect(27, 4, 27, 27, "5fd3e0")
    r.rect(15, 8, 16, 23, "9cf0f8").rect(9, 15, 22, 16, "9cf0f8").rect(11, 11, 12, 12, "5fd3e0").rect(19, 19, 20, 20, "5fd3e0")
    r.save("block/seal_basalt")


# Dungeon mobs (Teil 12b, docs/planeten/mond-dungeon.md): bone -> (pivot, parent, cubes); cube = (origin, size, colours,
# detail). UVs are packed automatically (box UV on a 64 grid, drawn at 2x), so model and texture always match.
# Front is -z, like the suit. Colours: (side, top, bottom/left shade).
MITE, MITE_HI, MITE_LO = "9d9b95", "c4c2bb", "6f6d68"
BAS, BAS_HI, BAS_LO = "3d3e44", "55565e", "2a2a30"
PLATE, PLATE_HI = "4a4b52", "666873"
SEL, SEL_HI, SEL_LO = "d6e6d2", "f6fbf0", "a9bfa6"
DUST, DUST_HI, DUST_LO = "8f8574", "b0a690", "675f52"
GLOW, GLOW_HI = "9cf0d8", "e8fff6"
def _strut(a, b, w, z, cols, detail=None):
    """A thin limb from point a to point b (x, y in pixels) at depth z: one cube rotated about its centre."""
    (x0, y0), (x1, y1) = a, b
    n = math.hypot(x1 - x0, y1 - y0)
    cx, cy = (x0 + x1) / 2, (y0 + y1) / 2
    ang = math.degrees(math.atan2(x1 - x0, y1 - y0))  # lean of the limb from straight up, about z
    return ([cx - w / 2, cy - n / 2, z - w / 2], [w, n, w], cols, detail, [0, 0, ang])


MOBS = {
    # regolith mite (17l): a tick of moon dust - overlapping grey back plates over a soft belly, a swollen hind body with
    # selenite splinters grown through it, glowing amber eyes, working mandibles, feelers, six crab legs with high knees
    "regolith_mite": {
        "body": ([0, 3, 0], None, [([-3, 1.5, -3.5], [6, 2.5, 6], ("7d7b76", MITE, "55534f"), "segments"),          # belly
                                   ([-3.5, 3.5, -3.5], [7, 1.5, 3], (MITE, MITE_HI, MITE_LO), "segments"),        # back plates
                                   ([-3.75, 3.75, -1], [7.5, 1.75, 3], (MITE, MITE_HI, MITE_LO), "segments")]),
        "abdomen": ([0, 3, 2.5], "body", [([-3.5, 1.25, 2], [7, 4.25, 5], (MITE, MITE_HI, MITE_LO), "segments"),
                                         ([-2.5, 5.5, 2.5], [5, 1, 4], (MITE_HI, "dad8d2", MITE), None),
                                         ([-1.5, 1.75, 7], [3, 2.5, 1], (MITE_LO, MITE, "55534f"), None),
                                         ([-1.75, 5.5, 3], [1.5, 3, 1.5], (SEL, SEL_HI, SEL_LO), "crystal", [-20, 0, 18]),
                                         ([0.5, 5.75, 4.5], [1, 2, 1], (SEL, SEL_HI, SEL_LO), "crystal", [-28, 0, -20])]),
        "head": ([0, 3, -3.5], "body", [([-2.5, 1.25, -6.5], [5, 3, 3], (MITE_LO, MITE, "55534f"), "beetle_eyes"),
                                        ([-3, 4, -6], [6, 1, 2.5], (MITE, MITE_HI, MITE_LO), None)]),       # brow plate
        **{f"mand_{n}": ([sx * 1.5, 2, -6.5], "head", [([sx * 1.5 - 0.5, 1.25, -8.5], [1, 1, 2.25], ("3a3936", "55534f", "2a2927"), None, [0, -sx * 18, 0])])
           for n, sx in (("l", 1), ("r", -1))},
        **{f"ant_{n}": ([sx * 1.5, 4, -6.5], "head", [([sx * 1.5 - 0.25, 3.75, -10.5], [0.5, 0.5, 4], (MITE_LO, MITE, "55534f"), None)], [-30, sx * 22, 0])
           for n, sx in (("l", 1), ("r", -1))},
        # crab legs: from under the plates up to a knee beside them, then a shin down to the ground well outside
        **{f"leg_{side}{i}": ([s * 3, 3, z], "body",
                              [_strut((s * 2.5, 2.5), (s * 5.5, 5.5), 1, z, ("6f6d68", MITE, "4f4d49")),
                               ([s * 5.5 - 0.65, 4.85, z - 0.65], [1.3, 1.3, 1.3], (MITE, MITE_HI, MITE_LO), None),
                               _strut((s * 5.5, 5.5), (s * 7.5, 0), 1, z, ("6f6d68", MITE, "4f4d49"))],
                              [0, s * yaw, 0])
           for side, s in (("l", 1), ("r", -1)) for i, (z, yaw) in enumerate(((-2.5, 28), (0, 0), (2.5, -28)))},
    },
    # basalt guardian: built up in layers - plates over a core, glowing selenite eyes, veins and crystals
    "basalt_guardian": {
        "body": ([0, 13, 0], None, [
            ([-5.5, 12, -3.5], [11, 4, 7], (BAS_LO, BAS, "202025"), "plates"),               # pelvis
            ([-4, 15.5, -3], [8, 3, 6], ("26262b", BAS_LO, "1b1b1f"), "core"),              # waist with glowing core
            ([-8, 18, -5], [16, 11, 10], (BAS, BAS_HI, BAS_LO), "plates"),                  # torso
            ([-6.5, 20, -6.2], [13, 8, 1.5], (PLATE, PLATE_HI, BAS), "chestplate"),         # raised chest plate
            ([-7, 19, 4.6], [14, 9, 1.5], (PLATE, PLATE_HI, BAS), "plate"),                 # back plate
            ([-5, 29, -4], [10, 2, 8], (BAS_LO, BAS, "202025"), "plates"),                  # collar
            ([-4, 27, 5.5], [2, 6, 2], (SEL, SEL_HI, SEL_LO), "crystal", [-25, 0, 12]),     # back crystals
            ([0.5, 26, 5.5], [3, 8, 3], (SEL, SEL_HI, SEL_LO), "crystal", [-30, 0, -6]),
            ([4.5, 24, 5.5], [2, 5, 2], (SEL, SEL_HI, SEL_LO), "crystal", [-20, 0, -22]),
            ([-6.5, 23, 5.5], [2, 4, 2], (SEL, SEL_HI, SEL_LO), "crystal", [-15, 0, 24])]),
        "head": ([0, 29, -1], "body", [
            ([-4, 30, -7], [8, 7, 7], (BAS, BAS_HI, BAS_LO), "face"),
            ([-4.5, 34, -7.8], [9, 2, 2.5], (PLATE, PLATE_HI, BAS_LO), "plate"),            # brow ridge
            ([-3, 28.5, -6.6], [6, 2, 4.5], ("26262b", BAS_LO, "1b1b1f"), "jaw"),
            ([-1, 36.5, -4], [2, 3, 2], (SEL, SEL_HI, SEL_LO), "crystal", [10, 0, 15])]),
        **{f"arm_{n}": ([sg * 10, 27, 0], "body", [
            ([m(-14.5, 7), 25, -4.5], [7, 5, 9], (PLATE, PLATE_HI, BAS), "pad"),            # shoulder pad
            ([m(-13, 5), 17, -2.5], [5, 9, 5], (BAS, BAS_HI, BAS_LO), "plates"),            # upper arm
            ([m(-13.5, 6), 8, -3.5], [6, 9, 7], (BAS, BAS_HI, BAS_LO), "forearm"),
            ([m(-13.5, 6), 4.5, -3.5], [6, 3.5, 7], ("2f3035", BAS, "202025"), "fist"),
            *[([m(x, 1.5), 3, -4.6], [1.5, 2.5, 1.5], ("2f3035", BAS, "202025"), None) for x in (-13.2, -11.5, -9.8)],
            ([m(-12.5, 2), 30, -1], [2, 4, 2], (SEL, SEL_HI, SEL_LO), "crystal", [0, 0, 20 * sg])])
           for n, sg, m in (("r", 1, lambda x, w: x), ("l", -1, lambda x, w: -x - w))},
        **{f"leg_{n}": ([sg * 3.5, 13, 0], None, [
            ([m(-6, 5), 6, -3], [5, 8, 6], (BAS, BAS_HI, BAS_LO), "plates"),                # thigh
            ([m(-6.5, 6), 7, -4.2], [6, 4, 1.5], (PLATE, PLATE_HI, BAS), "pad"),            # knee guard
            ([m(-6, 5), 3, -3], [5, 3, 6], ("26262b", BAS_LO, "1b1b1f"), "plates"),         # ankle
            ([m(-7, 7), 0, -4.5], [7, 3, 8], (BAS, BAS_HI, BAS_LO), "plates"),              # foot
            ([m(-6.8, 2), 0, -6], [2, 2, 1.5], ("2f3035", BAS, "202025"), None),            # toes
            ([m(-4, 2), 0, -6], [2, 2, 1.5], ("2f3035", BAS, "202025"), None)])
           for n, sg, m in (("r", -1, lambda x, w: x), ("l", 1, lambda x, w: -x - w))},
    },
    # selenite wisp (17l): a floating crystal with a beating light in it, three splinters circling it one after the other
    "selenite_wisp": {
        # a diamond-shaped main crystal with pointed ends, two side crystals, a cyan heart showing through its faces
        "core": ([0, 9, 0], None, [([-2, 5, -2], [4, 8, 4], (SEL, SEL_HI, SEL_LO), "facets", [0, 45, 0]),
                                   ([-1.25, 12.5, -1.25], [2.5, 3, 2.5], (SEL_HI, "ffffff", SEL), "facets", [0, 45, 0]),
                                   ([-0.5, 15, -0.5], [1, 1.5, 1], (SEL_HI, "ffffff", SEL), "facets", [0, 45, 0]),
                                   ([-1.25, 2.5, -1.25], [2.5, 3, 2.5], (SEL_HI, "ffffff", SEL), "facets", [0, 45, 0]),
                                   ([1.5, 8.5, -1], [1.5, 4, 1.5], (SEL, SEL_HI, SEL_LO), "facets", [0, 20, -35]),
                                   ([-3, 6.5, -0.5], [1.5, 3, 1.5], (SEL, SEL_HI, SEL_LO), "facets", [10, 0, 40])]),
        "heart": ([0, 9, 0], "core", [([-1.8, 7.2, -1.8], [3.6, 3.6, 3.6], (GLOW, GLOW_HI, GLOW), "heart", [35, 45, 0])]),
        "orbit": ([0, 9, 0], None, []),
        **{f"spl{i}": ([0, 9, 0], "orbit", [([x, 8, z], [1, h, 1], (SEL, SEL_HI, SEL_LO), "facets", [0, 0, tilt])])
           for i, (x, z, h, tilt) in enumerate(((5, -0.5, 3, 12), (-6, -0.5, 3, -15), (-0.5, 5, 2, 8)))},
    },
    # dust wraith (17l): a hooded shape of moon dust, the hem and sleeves trail behind it in rags, two cold eyes
    "dust_wraith": {
        "body": ([0, 12, 0], None, [([-4, 10, -2.5], [8, 10, 5], (DUST, DUST_HI, DUST_LO), "rags"),
                                    ([-4.5, 17, -3], [9, 3, 6], (DUST_HI, "c8bea8", DUST), None)]),       # shoulders
        "hem": ([0, 10, 0], "body", [([-3, 5, -2], [6, 5, 4], (DUST, DUST_HI, DUST_LO), "rags")]),
        "hem2": ([0, 5, 0], "hem", [([-1.5, 1, -1.5], [3, 4, 3], (DUST_LO, DUST, "4f493f"), "rags")]),
        "head": ([0, 20, 0], "body", [([-3.5, 20, -3.5], [7, 7, 7], (DUST, DUST_HI, DUST_LO), "hood"),
                                     ([-4, 25.5, -4.25], [8, 1.5, 2.5], (DUST_HI, "c8bea8", DUST), None),          # brim
                                     ([-2.5, 21.5, 3], [5, 5, 3], (DUST, DUST_HI, DUST_LO), "rags", [30, 0, 0]),   # cowl point
                                     ([-1.5, 19, 5], [3, 3, 2], (DUST_LO, DUST, "4f493f"), "rags", [45, 0, 0])]),
        "arm_r": ([-5, 19, 0], "body", [([-7, 11, -1.5], [3, 8, 3], (DUST, DUST_HI, DUST_LO), "rags")]),
        "hand_r": ([-5.5, 11, 0], "arm_r", [([-7, 7, -1.5], [3, 4, 3], (DUST_LO, DUST, "4f493f"), "rags"),
                                             ([-6.75, 4, -1], [0.5, 3.5, 0.5], ("4f493f", DUST_LO, "3a352e"), None, [-15, 0, 12]), ([-5.75, 4, -1], [0.5, 3.5, 0.5], ("4f493f", DUST_LO, "3a352e"), None, [-15, 0, 0]), ([-4.75, 4, -1], [0.5, 3.5, 0.5], ("4f493f", DUST_LO, "3a352e"), None, [-15, 0, -12])]),
        "arm_l": ([5, 19, 0], "body", [([4, 11, -1.5], [3, 8, 3], (DUST, DUST_HI, DUST_LO), "rags")]),
        "hand_l": ([5.5, 11, 0], "arm_l", [([4, 7, -1.5], [3, 4, 3], (DUST_LO, DUST, "4f493f"), "rags"),
                                             ([4.25, 4, -1], [0.5, 3.5, 0.5], ("4f493f", DUST_LO, "3a352e"), None, [-15, 0, -12]), ([5.25, 4, -1], [0.5, 3.5, 0.5], ("4f493f", DUST_LO, "3a352e"), None, [-15, 0, 0]), ([6.25, 4, -1], [0.5, 3.5, 0.5], ("4f493f", DUST_LO, "3a352e"), None, [-15, 0, 12])]),
    },
}


def _poly(normals, c, dist, w, t, heart, plate_cols, heart_cols=None):
    """Floating polyhedron (Teil 12b, the core and its satellites): one plate per face normal, each in a bone "f<i>"
    turned so its local +y is the normal, the plate itself in a child bone "p<i>" (the "open" animation slides it
    outward along local +y); a glowing heart cube in the middle. Normals: unit vectors in model space."""
    import math
    bones = {"body": ([0, c, 0], None, [([-heart / 2, c - heart / 2, -heart / 2], [heart, heart, heart], heart_cols or (GLOW, GLOW_HI, GLOW),
                                          "core_heart" if heart_cols else "heart")])}
    for i, (nx, ny, nz) in enumerate(normals):
        rot = [round(math.degrees(math.acos(max(-1, min(1, ny)))), 3), round(math.degrees(math.atan2(nx, nz)), 3), 0]
        bones[f"f{i}"] = ([0, c, 0], "body", [], rot)
        bones[f"p{i}"] = ([0, c, 0], f"f{i}", [([-w / 2, c + dist - t / 2, -w / 2], [w, t, w], plate_cols, "core_plate")])
    return bones


def _icosahedron():
    """The 20 face normals of an icosahedron (face centres = vertices of a dodecahedron)."""
    import math
    phi = (1 + 5 ** 0.5) / 2
    pts = [(x, y, z) for x in (-1, 1) for y in (-1, 1) for z in (-1, 1)]
    for a in (-1, 1):
        for b in (-1, 1):
            pts += [(0, a / phi, b * phi), (a / phi, b * phi, 0), (b * phi, 0, a / phi)]
    return [tuple(v / math.sqrt(sum(q * q for q in p)) for v in p) for p in pts]


_OCTA = [tuple(v / 3 ** 0.5 for v in (x, y, z)) for x in (-1, 1) for y in (-1, 1) for z in (-1, 1)]
CORE_PLATE = ("2b2b31", "4a4b52", "1b1b1f")
CORE_LAYER = ("3a3b43", "5a5c66", "26262b")
PURPLE, PURPLE_HI, PURPLE_LO = "a24bff", "dcb2ff", "6a1fc0"
COMET_CYAN = [(c, c, c) for c in ("f4fffb", "c4f7e8", "9cf0d8", "74cdb8", "56a896", "3f8070", "2e5f53")]
COMET_PURPLE = [(c, c, c) for c in ("f6eaff", "dcb2ff", "c084ff", "a24bff", "8435d8", "6a1fc0", "4f1690")]
COMET_WHITE = [(c, c, c) for c in ("ffffff", "eef6ff", "d4e4f4", "b4c8dc", "8fa6bd", "6c8297", "4f6070")]
# (bone, tilt, radius, colours, tail step, comets); the turns per 16 s are in MOB_ANIMS["core"]
RINGS = (("ring_a", [24, 0, 12], 58, COMET_CYAN, -7, 3), ("ring_b", [-38, 0, 64], 52, COMET_PURPLE, 7, 2),
         ("ring_c", [72, 0, -30], 64, COMET_WHITE, -7, 2))


def _turn(n):
    """Bone rotation (degrees) that turns local +y onto the unit vector n (see _poly)."""
    import math
    nx, ny, nz = n
    return [round(math.degrees(math.acos(max(-1, min(1, ny)))), 3), round(math.degrees(math.atan2(nx, nz)), 3), 0]


def _core():
    """The boss (Teil 12b, user's wish 04.12.2026: bigger, more 3D, more detail, purple heart): an icosahedron of
    stepped plates (base with glowing joints, raised slab, glowing rune stud), selenite spikes at the 12 vertices, a
    purple heart of two crossed cubes with a bright centre, and three tilted, invisible orbits with comets racing round them."""
    import math
    c, d = 40, 33  # centre height and inradius (pixels): about 5.5 blocks across, 7.5 with the rings
    bones = {"body": ([0, c, 0], None, []),
             "heart": ([0, c, 0], "body", []),
             "pulse": ([0, c, 0], "heart", [
                 ([-12, c - 12, -12], [24, 24, 24], (PURPLE, PURPLE_HI, PURPLE_LO), "core_heart"),
                 ([-12, c - 12, -12], [24, 24, 24], (PURPLE, PURPLE_HI, PURPLE_LO), "core_heart", [45, 45, 0]),
                 ([-6, c - 6, -6], [12, 12, 12], (PURPLE_HI, "ffffff", PURPLE), "core_heart_hi", [0, 45, 45])])}
    for i, n in enumerate(_icosahedron()):
        bones[f"f{i}"] = ([0, c, 0], "body", [], _turn(n))
        bones[f"p{i}"] = ([0, c, 0], f"f{i}", [
            ([-13, c + d - 4, -13], [26, 4, 26], CORE_PLATE, "core_base"),
            ([-10, c + d, -10], [20, 3, 20], CORE_LAYER, "core_layer"),
            ([-4, c + d + 3, -4], [8, 2, 8], (GLOW, GLOW_HI, GLOW), "core_knob")])
    phi = (1 + 5 ** 0.5) / 2
    verts = [(0, a, b * phi) for a in (-1, 1) for b in (-1, 1)]
    verts = [p for v in verts for p in (v, (v[1], v[2], v[0]), (v[2], v[0], v[1]))]
    for i, v in enumerate(verts):
        n = tuple(q / math.sqrt(sum(x * x for x in v)) for q in v)
        bones[f"v{i}"] = ([0, c, 0], "body", [], _turn(n))
        bones[f"s{i}"] = ([0, c, 0], f"v{i}", [
            ([-3, c + 34, -3], [6, 10, 6], (SEL, SEL_HI, SEL_LO), "core_spike"),
            ([-1.5, c + 44, -1.5], [3, 6, 3], (SEL, SEL_HI, SEL_LO), "core_spike")])
    # orbits: invisible rings with comets (bright head, fading tail) racing round them; every piece is its own bone
    # turned about y, so it stays tangent to the ring whatever sign GeckoLib gives the turn; the tail lies behind the
    # head (back: degrees per tail piece, against the ring's turn in MOB_ANIMS["core"])
    for ring, tilt, r, trail, back, comets in RINGS:
        bones[ring] = ([0, c, 0], None, [], tilt)
        bones[ring + "_comet"] = ([0, c, 0], ring, [])
        for j in range(comets):
            for k, col in enumerate(trail):
                size = 6 - 0.6 * k
                bones[f"{ring}_c{j}_{k}"] = ([0, c, 0], ring + "_comet", [([r - size / 2, c - size / 2, -size / 2], [size, size, size + 2], col, "core_light")],
                                             [0, 360 * j / comets + back * k, 0])
    return bones


MOBS["core"] = _core()
# trophy (a block): the icosahedron small, on a chamber basalt foot
MOBS["core_trophy"] = {**_poly(_icosahedron(), 8, 3.6, 3.6, 1, 3.6, CORE_PLATE, (PURPLE, PURPLE_HI, PURPLE_LO)),
                       "foot": ([0, 0, 0], None, [([-4, 0, -4], [8, 1.5, 8], ("34343a", "45454c", "26262b"), "plates"),
                                                  ([-2.5, 1.5, -2.5], [5, 1, 5], ("2a2a30", "3a3a42", "1d1d22"), None)])}
MOB_FOLDER = {"core_trophy": "block"}
SHADE, SHADE_HI, SHADE_LO = "241b36", "33284c", "150f20"
# shadow shard: splinters of dark crystal with violet glowing edges, a faint eye
# shadow shard (17l): splinters of dark crystal with violet glowing edges round a violet eye; each splinter its own bone,
# so they jitter apart and snap back
MOBS["shadow_shard"] = {
    "body": ([0, 4, 0], None, [([-1.5, 2, -1.5], [3, 9, 3], (SHADE, SHADE_HI, SHADE_LO), "shade", [8, 0, 10]),
                               ([-0.75, 6, -2.25], [1.5, 1.5, 1], (PURPLE_HI, "ffffff", PURPLE), "core_heart")]),
    "spl_a": ([1, 3, 0], "body", [([0.5, 1, -1], [2, 5, 2], (SHADE, SHADE_HI, SHADE_LO), "shade", [0, 20, -28])]),
    "spl_b": ([-2, 3, 0], "body", [([-3, 1, -0.5], [2, 4, 2], (SHADE, SHADE_HI, SHADE_LO), "shade", [15, 0, 30])]),
    "spl_c": ([0, 9, 1], "body", [([-0.5, 9, 0.5], [1.5, 4, 1.5], (SHADE, SHADE_HI, SHADE_LO), "shade", [-30, 0, -15])]),
}
MOBS["satellite"] = _poly(_OCTA, 7, 3.3, 5, 1.5, 4, CORE_PLATE)

# animations: name -> bone -> channel -> {time: [x, y, z]} (degrees / pixels)
MOON_MOBS = ("regolith_mite", "basalt_guardian", "selenite_wisp", "dust_wraith", "shadow_shard")  # painted like the Mars creatures (17l)
MOB_ANIMS = {}  # the moon dungeon mobs are animated with the Mars helpers further down (17l)
_turns = lambda bone, n, length, axis=1: {bone: {"rotation": {f"{t:.1f}": [360 * n * t / length if a == axis else 0 for a in range(3)]
                                                             for t in (0, length / 4, length / 2, 3 * length / 4, length)}}}
MOB_ANIMS["core"] = {
    "spin": (16.0, {"body": {"rotation": {"0.0": [0, 0, 0], "4.0": [12, 90, 6], "8.0": [20, 180, 10], "12.0": [12, 270, 6], "16.0": [0, 360, 0]}},
                    **_turns("heart", -3, 16.0), **_turns("ring_a_comet", 4, 16.0), **_turns("ring_b_comet", -3, 16.0), **_turns("ring_c_comet", 5, 16.0),
                    "ring_a": {"rotation": {"0.0": [0, 0, 0], "4.0": [8, 0, -5], "8.0": [0, 0, 0], "12.0": [-8, 0, 5], "16.0": [0, 0, 0]}},
                    "ring_b": {"rotation": {"0.0": [0, 0, 0], "4.0": [-6, 0, 7], "8.0": [0, 0, 0], "12.0": [6, 0, -7], "16.0": [0, 0, 0]}},
                    "ring_c": {"rotation": {"0.0": [0, 0, 0], "4.0": [5, 0, 5], "8.0": [0, 0, 0], "12.0": [-5, 0, -5], "16.0": [0, 0, 0]}}}),
    "closed": (1.0, {**{f"p{i}": {"position": {"0.0": [0, 0, 0]}} for i in range(20)},
                     **{f"s{i}": {"position": {"0.0": [0, 0, 0]}} for i in range(12)},
                     "heart": {"scale": {"0.0": [1, 1, 1]}}}),
    "open": (2.0, {**{f"p{i}": {"position": {"0.0": [0, 9, 0], "1.0": [0, 11, 0], "2.0": [0, 9, 0]}} for i in range(20)},
                   **{f"s{i}": {"position": {"0.0": [0, 13, 0], "1.0": [0, 15, 0], "2.0": [0, 13, 0]}} for i in range(12)},
                   "heart": {"scale": {"0.0": [1.2, 1.2, 1.2], "1.0": [1.45, 1.45, 1.45], "2.0": [1.2, 1.2, 1.2]}}}),
}
MOB_ANIMS["core"]["eclipse"] = (1.0, {
    **{f"p{i}": {"position": {"0.0": [0, 3, 0], "0.5": [0, 4, 0], "1.0": [0, 3, 0]}} for i in range(20)},
    **{f"s{i}": {"position": {"0.0": [0, 6, 0], "0.5": [0, 8, 0], "1.0": [0, 6, 0]}} for i in range(12)},
    "heart": {"scale": {"0.0": [0.8, 0.8, 0.8], "0.5": [1.05, 1.05, 1.05], "1.0": [0.8, 0.8, 0.8]}}})
MOB_ANIMS["core_trophy"] = {"spin": (12.0, {"body": {"rotation": {"0.0": [0, 0, 0], "3.0": [10, 90, 5], "6.0": [0, 180, 0],
                                                                   "9.0": [-10, 270, -5], "12.0": [0, 360, 0]},
                                                      "position": {"0.0": [0, 0, 0], "6.0": [0, 1, 0], "12.0": [0, 0, 0]}}})}
MOB_ANIMS["satellite"] = {"spin": (2.0, {"body": {"rotation": {"0.0": [0, 0, 0], "1.0": [45, 180, 0], "2.0": [0, 360, 0]}}})}


# Mars cave life (Teil 13c, docs/planeten/mars-kreaturen.md). Painted softer than the dungeon mobs (decision 5):
# light top edges, gradients down each side, dark contours, glowing accents; animated with overlapping motion.
RUST, RUST_HI, RUST_LO = "8a4a2e", "b06a45", "5c3020"
HEM, HEM_HI, HEM_LO = "4e4a52", "6c6872", "35323a"
WORM, WORM_HI, WORM_LO = "a8705a", "c99378", "73493a"
WEAV, WEAV_HI, WEAV_LO = "b88a5e", "d4ab7e", "8a6340"
RIME, RIME_HI, RIME_LO = "bfe6f2", "eefbff", "8cc4d8"
NEWT, NEWT_HI, NEWT_LO = "d0703f", "e8955f", "9a4a28"
GILL, GILL_HI, GILL_LO = "7fd0e8", "b4ecf8", "4f9cb8"
MARS_MOBS = ("rust_crawler", "tube_worm", "dust_weaver", "rime_drifter", "air_newt")
MOBS["rust_crawler"] = {
    "body": ([0, 3, 0], None, [([-5, 2, -5], [10, 3, 11], (HEM, HEM_HI, HEM_LO), "segments"),
                               ([-1.5, 5, -4], [3, 1, 9], (HEM_HI, "8a8692", HEM), None),
                               ([-4, 1, -4], [8, 1, 9], (RUST, RUST_HI, RUST_LO), None),
                               ([-4, 2, 6], [8, 2, 3], (HEM, HEM_HI, HEM_LO), "segments")]),
    "head": ([0, 3, -5], "body", [([-3, 1.5, -9], [6, 3, 4], (RUST, RUST_HI, RUST_LO), "beetle_eyes")]),
    "mand_l": ([2, 2, -9], "head", [([1.5, 1.5, -11], [1, 1, 2], ("2e2c30", HEM, "1e1d20"), None)]),
    "mand_r": ([-2, 2, -9], "head", [([-2.5, 1.5, -11], [1, 1, 2], ("2e2c30", HEM, "1e1d20"), None)]),
    "ant_l": ([1.5, 4.5, -9], "head", [([1.25, 4.5, -13], [0.5, 0.5, 4], (RUST_LO, RUST, "3e2016"), None)], [-25, -15, 0]),
    "ant_r": ([-1.5, 4.5, -9], "head", [([-1.75, 4.5, -13], [0.5, 0.5, 4], (RUST_LO, RUST, "3e2016"), None)], [-25, 15, 0]),
    **{f"leg_{side}{i}": ([s * 5, 2.5, z], "body", [([5 if s > 0 else -10, 1.5, z - 0.5], [5, 1, 1], (RUST_LO, RUST, "3e2016"), None)])
       for side, s in (("l", 1), ("r", -1)) for i, z in enumerate((-3, 1, 5))},
}
MOBS["tube_worm"] = {
    "base": ([0, 0, 0], None, [([-5, 0, -5], [10, 6, 10], (WORM_LO, WORM, "5a382c"), "segments")]),
    "seg1": ([0, 6, 0], "base", [([-4, 6, -4], [8, 9, 8], (WORM, WORM_HI, WORM_LO), "segments")]),
    "seg2": ([0, 15, 0], "seg1", [([-3.5, 15, -3.5], [7, 8, 7], (WORM, WORM_HI, WORM_LO), "segments")]),
    "head": ([0, 23, 0], "seg2", [([-4, 23, -4], [8, 4, 8], (WORM_HI, "dcae94", WORM), "maw")]),
    "jaw_n": ([0, 27, -4], "head", [([-3, 27, -4.5], [6, 6, 1], (WORM_HI, "e0b9a0", WORM_LO), "fangs")]),
    "jaw_s": ([0, 27, 4], "head", [([-3, 27, 3.5], [6, 6, 1], (WORM_HI, "e0b9a0", WORM_LO), "fangs")]),
    "jaw_e": ([4, 27, 0], "head", [([3.5, 27, -3], [1, 6, 6], (WORM_HI, "e0b9a0", WORM_LO), "fangs")]),
    "jaw_w": ([-4, 27, 0], "head", [([-4.5, 27, -3], [1, 6, 6], (WORM_HI, "e0b9a0", WORM_LO), "fangs")]),
}
MOBS["dust_weaver"] = {
    "body": ([0, 6, 0], None, [([-3.5, 5, -4], [7, 4, 7], (WEAV, WEAV_HI, WEAV_LO), "segments")]),
    "abdomen": ([0, 8, 3], "body", [([-4, 6, 3], [8, 6, 9], (WEAV, WEAV_HI, WEAV_LO), "segments"),
                                    ([-2.5, 12, 4], [5, 1, 7], (WEAV_HI, "e8c89a", WEAV), None),
                                    ([-1, 7, 12], [2, 2, 1], ("3a2a1e", WEAV_LO, "2a1e14"), None)]),
    "head": ([0, 7, -4], "body", [([-2.5, 5, -7.5], [5, 3.5, 3.5], (WEAV_LO, WEAV, "5e4430"), "spider_eyes"),
                                  ([-2, 4, -8.5], [1, 2, 1], ("3a2a1e", WEAV_LO, "2a1e14"), None),
                                  ([1, 4, -8.5], [1, 2, 1], ("3a2a1e", WEAV_LO, "2a1e14"), None)]),
    # legs: a thigh rising outwards, a long shin down to the ground
    **{f"leg_{side}{i}": ([s * 3.5, 7, z], "body", [([3.5 if s > 0 else -9.5, 8, z - 0.5], [6, 1, 1], (WEAV_LO, WEAV, "5e4430"), None),
                                                     ([9.5 if s > 0 else -10.5, 0, z - 0.5], [1, 9, 1], (WEAV_LO, WEAV, "5e4430"), None)])
       for side, s in (("l", 1), ("r", -1)) for i, z in enumerate((-4, -1, 2))},
}
MOBS["rime_drifter"] = {
    "bell": ([0, 14, 0], None, [([-6, 11, -6], [12, 4, 12], (RIME, RIME_HI, RIME_LO), None),        # rim
                                ([-5, 15, -5], [10, 3, 10], (RIME, RIME_HI, RIME_LO), None),
                                ([-3, 18, -3], [6, 2, 6], (RIME_HI, "ffffff", RIME), None),         # dome
                                ([-6.5, 10, -6.5], [13, 1, 13], (RIME_LO, RIME, "6aa6bd"), None)]),  # skirt
    "heart": ([0, 14, 0], "bell", [([-2, 12, -2], [4, 4, 4], ("cdf4ff", "ffffff", "8fdcf5"), "ice_heart")]),
    **{f"t{i}": ([x, 10, z], "bell", [([x - 0.5, 1, z - 0.5], [1, 9, 1], (RIME_LO, RIME, "6aa6bd"), None)])
       for i, (x, z) in enumerate(((4, 4), (-4, 4), (4, -4), (-4, -4), (0, 5), (0, -5), (5, 0), (-5, 0)))},
}
MOBS["air_newt"] = {
    "body": ([0, 2, 0], None, [([-2.5, 1, -4], [5, 3, 9], (NEWT, NEWT_HI, NEWT_LO), "segments")]),
    "head": ([0, 2.5, -4], "body", [([-2.5, 1, -8], [5, 3, 4], (NEWT, NEWT_HI, NEWT_LO), "newt_eyes")]),
    "gill_l": ([2.5, 3, -6], "head", [([2.5, 2.5, -6], [1.5, 2.5, 1], (GILL, GILL_HI, GILL_LO), "gills")]),
    "gill_r": ([-2.5, 3, -6], "head", [([-4, 2.5, -6], [1.5, 2.5, 1], (GILL, GILL_HI, GILL_LO), "gills")]),
    "tail": ([0, 2.5, 5], "body", [([-1.5, 1.5, 5], [3, 2, 5], (NEWT, NEWT_HI, NEWT_LO), None)]),
    "tail2": ([0, 2.5, 10], "tail", [([-1, 1.8, 10], [2, 1.4, 4], (NEWT, NEWT_HI, NEWT_LO), None)]),
    **{f"leg_{n}": ([sx * 2.5, 2, sz * 2.5], "body", [([2.5 if sx > 0 else -4.5, 0, sz * 2.5 - 1], [2, 2, 2], (NEWT_LO, NEWT, "6e331b"), None)])
       for n, sx, sz in (("fl", 1, -1), ("fr", -1, -1), ("bl", 1, 1), ("br", -1, 1))},
}


def _curve(length, f, n=16):
    """Keyframes sampled from f(t) -> [x, y, z] over one loop."""
    return {f"{length * i / n:.3f}": [round(v, 3) for v in f(length * i / n)] for i in range(n + 1)}


_s = lambda t, length, ph=0: math.sin(2 * math.pi * (t / length + ph))
_b = lambda t, length, ph=0: (1 - math.cos(2 * math.pi * (t / length + ph))) / 2  # 0..1..0, a breath
_bump = lambda t, at, w: (0.5 + 0.5 * math.cos(math.pi * (t - at) / w)) if abs(t - at) < w else 0  # a rare idle beat


def _anim(length, bones, n=16):
    return (length, {b: {ch: _curve(length, f, n) for ch, f in chans.items()} for b, chans in bones.items()})


def _tripod(length, legs, swing, lift):
    """Six legs in two alternating tripods (l0 r1 l2 / r0 l1 r2): swing forward and back, lift while swinging forward."""
    out = {}
    for side, sg in (("l", 1), ("r", -1)):
        for i in range(3):
            ph = 0.5 * ((i + (side == "r")) % 2)
            out[f"{legs}{side}{i}"] = {"rotation": lambda t, sg=sg, ph=ph: [0, swing * sg * _s(t, length, ph), lift * sg * max(0, _s(t, length, ph + 0.25))]}
    return out


L = 6.0
MOB_ANIMS["rust_crawler"] = {
    "misc.idle": _anim(L, {
        "body": {"scale": lambda t: [1 + 0.02 * _b(t, 3), 1 + 0.04 * _b(t, 3), 1 + 0.02 * _b(t, 3)]},
        "head": {"rotation": lambda t: [-8 * _bump(t, 4, 0.5), 0, 10 * _bump(t, 4, 0.5)]},
        "ant_l": {"rotation": lambda t: [6 * _s(t, 1.5) - 25 * _bump(t, 2.5, 0.2), 8 * _s(t, 2, 0.25), 0]},
        "ant_r": {"rotation": lambda t: [6 * _s(t, 1.5, 0.3) - 25 * _bump(t, 2.7, 0.2), -8 * _s(t, 2), 0]},
        "mand_l": {"rotation": lambda t: [0, -14 * max(0, _s(t, 0.3)) * _bump(t, 4.2, 0.6), 0]},
        "mand_r": {"rotation": lambda t: [0, 14 * max(0, _s(t, 0.3)) * _bump(t, 4.2, 0.6), 0]},
        "leg_l2": {"rotation": lambda t: [0, 0, 15 * _bump(t, 1.2, 0.25)]},
    }, n=48),
    "move.walk": _anim(0.4, {**_tripod(0.4, "leg_", 22, 14),
                             "body": {"rotation": lambda t: [0, 2 * _s(t, 0.4), 0], "position": lambda t: [0, 0.2 * _b(t, 0.2), 0]},
                             "head": {"rotation": lambda t: [0, -3 * _s(t, 0.4, 0.1), 0]},
                             "ant_l": {"rotation": lambda t: [10 * _s(t, 0.2, 0.2), 0, 0]},
                             "ant_r": {"rotation": lambda t: [10 * _s(t, 0.2, 0.3), 0, 0]}}),
}
_open = lambda t: 8 + 8 * _s(t, 2) + 35 * _bump(t, 2.8, 0.35)  # breathing maw, now and then a wide taste of the air
MOB_ANIMS["tube_worm"] = {
    # the segments circle a little, each later than the one below (follow-through)
    "misc.idle": _anim(4.0, {
        "seg1": {"rotation": lambda t: [4 * _s(t, 4, 0.25), 0, 4 * _s(t, 4)],
                 "scale": lambda t: [1 + 0.04 * _b(t, 2), 1, 1 + 0.04 * _b(t, 2)]},
        "seg2": {"rotation": lambda t: [6 * _s(t, 4, 0.33), 0, 6 * _s(t, 4, 0.08)],
                 "scale": lambda t: [1 + 0.04 * _b(t, 2, 0.1), 1, 1 + 0.04 * _b(t, 2, 0.1)]},
        "head": {"rotation": lambda t: [8 * _s(t, 4, 0.41), 0, 8 * _s(t, 4, 0.16)]},
        "jaw_n": {"rotation": lambda t: [-_open(t), 0, 0]}, "jaw_s": {"rotation": lambda t: [_open(t), 0, 0]},
        "jaw_e": {"rotation": lambda t: [0, 0, -_open(t)]}, "jaw_w": {"rotation": lambda t: [0, 0, _open(t)]},
    }, n=40),
    "buried": (1.0, {"base": {"position": {"0.0": [0, -34, 0], "1.0": [0, -34, 0]}}}),
}
MOB_ANIMS["dust_weaver"] = {
    "misc.idle": _anim(5.0, {
        "body": {"position": lambda t: [0, -0.3 * _b(t, 2.5), 0]},
        "abdomen": {"scale": lambda t: [1 + 0.04 * _b(t, 2.5, 0.1), 1 + 0.05 * _b(t, 2.5, 0.1), 1 + 0.03 * _b(t, 2.5, 0.1)],
                    "rotation": lambda t: [3 * _s(t, 2.5, 0.2), 0, 0]},
        "head": {"rotation": lambda t: [0, 0, 8 * _bump(t, 1.5, 0.5)]},
        # the front legs tap the ground, one after the other
        "leg_l0": {"rotation": lambda t: [0, 0, 25 * _bump(t, 3.2, 0.25)]},
        "leg_r0": {"rotation": lambda t: [0, 0, -25 * _bump(t, 3.7, 0.25)]},
    }, n=40),
    "move.walk": _anim(0.5, {**_tripod(0.5, "leg_", 20, 16),
                             "body": {"position": lambda t: [0, 0.3 * _b(t, 0.25), 0]},
                             "abdomen": {"rotation": lambda t: [2 * _s(t, 0.25, 0.3), 4 * _s(t, 0.5, 0.2), 0]}}),
}
_tent = lambda length, amp: {f"t{i}": {"rotation": lambda t, i=i: [amp * _s(t, length, 0.15 + i * 0.04), 0, 0.7 * amp * _s(t, length, 0.4 + i * 0.04)]}
                             for i in range(8)}
MOB_ANIMS["rime_drifter"] = {
    # the bell squeezes and lifts, the tentacles trail behind; the heart beats faster
    "misc.idle": _anim(3.0, {"bell": {"scale": lambda t: [1 + 0.08 * _b(t, 3), 1 - 0.12 * _b(t, 3), 1 + 0.08 * _b(t, 3)],
                                      "position": lambda t: [0, 1.5 * _b(t, 3, -0.1), 0]},
                             "heart": {"scale": lambda t: [1 + 0.15 * _b(t, 1.5)] * 3}, **_tent(3.0, 12)}),
    "move.walk": _anim(2.0, {"bell": {"scale": lambda t: [1 + 0.1 * _b(t, 2), 1 - 0.15 * _b(t, 2), 1 + 0.1 * _b(t, 2)],
                                      "rotation": lambda t: [10, 0, 0]},
                             "heart": {"scale": lambda t: [1 + 0.2 * _b(t, 1)] * 3}, **_tent(2.0, 16)}),
}
MOB_ANIMS["air_newt"] = {
    "misc.idle": _anim(6.0, {
        "body": {"scale": lambda t: [1 + 0.03 * _b(t, 2), 1 + 0.05 * _b(t, 2), 1]},
        "gill_l": {"rotation": lambda t: [0, -10 * _s(t, 1.5), 6 * _s(t, 1, 0.2)]},
        "gill_r": {"rotation": lambda t: [0, 10 * _s(t, 1.5), -6 * _s(t, 1, 0.2)]},
        "tail": {"rotation": lambda t: [0, 8 * _s(t, 3), 0]}, "tail2": {"rotation": lambda t: [0, 10 * _s(t, 3, 0.15), 0]},
        "head": {"rotation": lambda t: [-6 * _bump(t, 4, 0.6), 0, 12 * _bump(t, 4, 0.6)]},
    }, n=48),
    "move.walk": _anim(0.6, {"body": {"rotation": lambda t: [0, 8 * _s(t, 0.6), 0]},
                             "head": {"rotation": lambda t: [0, -6 * _s(t, 0.6, 0.1), 0]},
                             "gill_l": {"rotation": lambda t: [0, -15 * _s(t, 0.6, 0.3), 0]},
                             "gill_r": {"rotation": lambda t: [0, 15 * _s(t, 0.6, 0.3), 0]},
                             "tail": {"rotation": lambda t: [0, 18 * _s(t, 0.6, 0.25), 0]},
                             "tail2": {"rotation": lambda t: [0, 20 * _s(t, 0.6, 0.4), 0]},
                             **{f"leg_{n}": {"rotation": lambda t, ph=ph: [30 * _s(t, 0.6, ph), 0, 0]}
                                for n, ph in (("fl", 0), ("br", 0), ("fr", 0.5), ("bl", 0.5))}}),
}

# moon dungeon mobs and the core, made lively like the Mars creatures (17l)
MOB_ANIMS["regolith_mite"] = {
    "misc.idle": _anim(4.0, {
        "body": {"scale": lambda t: [1 + 0.02 * _b(t, 2), 1 + 0.04 * _b(t, 2), 1]},
        "abdomen": {"scale": lambda t: [1 + 0.05 * _b(t, 2, 0.15), 1 + 0.07 * _b(t, 2, 0.15), 1 + 0.03 * _b(t, 2, 0.15)],
                    "rotation": lambda t: [2 * _s(t, 2, 0.2), 0, 0]},
        "head": {"rotation": lambda t: [-6 * _bump(t, 3.2, 0.4), 0, 12 * _bump(t, 3.2, 0.4)]},
        "ant_l": {"rotation": lambda t: [6 * _s(t, 1.0) - 25 * _bump(t, 1.4, 0.15), 6 * _s(t, 2, 0.25), 0]},
        "ant_r": {"rotation": lambda t: [6 * _s(t, 1.0, 0.3) - 25 * _bump(t, 1.6, 0.15), -6 * _s(t, 2), 0]},
        "mand_l": {"rotation": lambda t: [0, -18 * max(0, _s(t, 0.25)) * _bump(t, 2.4, 0.5), 0]},
        "mand_r": {"rotation": lambda t: [0, 18 * max(0, _s(t, 0.25)) * _bump(t, 2.4, 0.5), 0]},
        "leg_l0": {"rotation": lambda t: [0, 0, 18 * _bump(t, 0.8, 0.2)]},
    }, n=48),
    "move.walk": _anim(0.3, {**_tripod(0.3, "leg_", 24, 16),
                             "body": {"rotation": lambda t: [0, 3 * _s(t, 0.3), 0], "position": lambda t: [0, 0.25 * _b(t, 0.15), 0]},
                             "abdomen": {"rotation": lambda t: [0, -5 * _s(t, 0.3, 0.15), 0]},
                             "ant_l": {"rotation": lambda t: [10 * _s(t, 0.15, 0.2), 0, 0]},
                             "ant_r": {"rotation": lambda t: [10 * _s(t, 0.15, 0.35), 0, 0]}}),
}
MOB_ANIMS["basalt_guardian"] = {
    # slow, deep breaths; the arms hang heavy and drift; now and then it looks round and cracks its neck
    "misc.idle": _anim(6.0, {
        "body": {"scale": lambda t: [1 + 0.012 * _b(t, 3), 1 + 0.02 * _b(t, 3), 1 + 0.012 * _b(t, 3)],
                 "rotation": lambda t: [1.5 * _b(t, 3), 0, 0]},
        "head": {"rotation": lambda t: [-2 * _b(t, 3, 0.1), 25 * _bump(t, 2.0, 0.7) - 20 * _bump(t, 3.6, 0.6), 10 * _bump(t, 5.0, 0.3)]},
        "arm_r": {"rotation": lambda t: [-3 * _b(t, 3, 0.15) - 10 * _bump(t, 4.6, 0.4), 0, 2 * _b(t, 3)]},
        "arm_l": {"rotation": lambda t: [-3 * _b(t, 3, 0.2), 0, -2 * _b(t, 3)]},
    }, n=48),
    # heavy steps: it sinks at each footfall, the arms swing against the legs, the head comes along late
    "move.walk": _anim(1.6, {
        "leg_r": {"rotation": lambda t: [25 * _s(t, 1.6), 0, 0]},
        "leg_l": {"rotation": lambda t: [-25 * _s(t, 1.6), 0, 0]},
        "arm_r": {"rotation": lambda t: [-20 * _s(t, 1.6, 0.06), 0, 0]},
        "arm_l": {"rotation": lambda t: [20 * _s(t, 1.6, 0.06), 0, 0]},
        "body": {"rotation": lambda t: [3, 3 * _s(t, 1.6), 3 * _s(t, 1.6, 0.1)],
                 "position": lambda t: [0, -0.8 * (1 - abs(_s(t, 1.6))), 0]},
        "head": {"rotation": lambda t: [-3, -3 * _s(t, 1.6, 0.2), -2 * _s(t, 1.6, 0.25)]},
    }, n=32),
}
_wisp = lambda length, bob: {
    "core": {"rotation": lambda t: [6 * _s(t, length, 0.25), 360 * t / length, 6 * _s(t, length)],
             "position": lambda t: [0, bob * _s(t, length), 0]},
    "heart": {"scale": lambda t: [1 + 0.5 * _bump(t % 1.0, 0.2, 0.12) + 0.3 * _bump(t % 1.0, 0.45, 0.12)] * 3},
    "orbit": {"rotation": lambda t: [0, -360 * t / length, 0], "position": lambda t: [0, bob * _s(t, length, 0.15), 0]},
    **{f"spl{i}": {"position": lambda t, i=i: [0, 1.5 * _s(t, length / 2, i / 3), 0],
                   "rotation": lambda t, i=i: [0, 0, 10 * _s(t, length / 2, i / 3 + 0.2)]} for i in range(3)}}
MOB_ANIMS["selenite_wisp"] = {"misc.idle": _anim(4.0, _wisp(4.0, 1.2), n=48), "move.walk": _anim(2.0, _wisp(2.0, 0.6), n=32)}
MOB_ANIMS["dust_wraith"] = {
    # drifts up and down, the hem and sleeves trailing after; the hood tilts now and then as if listening
    "misc.idle": _anim(4.0, {
        "body": {"position": lambda t: [0, 1 * _s(t, 4), 0], "rotation": lambda t: [0, 0, 3 * _s(t, 4, 0.25)]},
        "hem": {"rotation": lambda t: [6 * _s(t, 4, 0.12), 0, 5 * _s(t, 4, 0.35)]},
        "hem2": {"rotation": lambda t: [9 * _s(t, 4, 0.22), 0, 8 * _s(t, 4, 0.45)]},
        "head": {"rotation": lambda t: [-6 * _bump(t, 2.6, 0.5), 0, 16 * _bump(t, 2.6, 0.5)]},
        "arm_r": {"rotation": lambda t: [-8 + 6 * _s(t, 4, 0.1), 0, 6 + 3 * _s(t, 4, 0.1)]},
        "arm_l": {"rotation": lambda t: [-8 + 6 * _s(t, 4, 0.2), 0, -6 - 3 * _s(t, 4, 0.2)]},
        "hand_r": {"rotation": lambda t: [-10 + 8 * _s(t, 4, 0.25), 0, 0]},
        "hand_l": {"rotation": lambda t: [-10 + 8 * _s(t, 4, 0.35), 0, 0]},
    }, n=48),
    # glides bent forward, reaching out; the rags stream behind
    "move.walk": _anim(1.0, {
        "body": {"rotation": lambda t: [-15, 0, 4 * _s(t, 1.0)], "position": lambda t: [0, 1 * _s(t, 1.0), 0]},
        "hem": {"rotation": lambda t: [25 + 6 * _s(t, 0.5, 0.15), 0, 5 * _s(t, 1.0, 0.2)]},
        "hem2": {"rotation": lambda t: [20 + 10 * _s(t, 0.5, 0.3), 0, 8 * _s(t, 1.0, 0.35)]},
        "head": {"rotation": lambda t: [12, 0, -3 * _s(t, 1.0, 0.2)]},
        "arm_r": {"rotation": lambda t: [-75 + 6 * _s(t, 0.5), 0, 0]},
        "arm_l": {"rotation": lambda t: [-75 + 6 * _s(t, 0.5, 0.5), 0, 0]},
        "hand_r": {"rotation": lambda t: [10 + 10 * _s(t, 0.5, 0.2), 0, 0]},
        "hand_l": {"rotation": lambda t: [10 + 10 * _s(t, 0.5, 0.7), 0, 0]},
    }, n=32),
}
_jitter = lambda length, n: {f"spl_{c}": {"position": lambda t, j=j: [0.8 * _s(t, length / n, j * 0.31) * _b(t, length, j * 0.2), 0.6 * _s(t, length / n, j * 0.53), 0]}
                             for j, c in enumerate("abc")}
MOB_ANIMS["shadow_shard"] = {
    "misc.idle": _anim(2.0, {"body": {"position": lambda t: [0, 1 * _b(t, 2.0), 0], "rotation": lambda t: [0, 180 * t / 2.0, 0]},
                             **_jitter(2.0, 4)}, n=32),
    "move.walk": _anim(0.5, {"body": {"position": lambda t: [0, 0.5 + 1 * _b(t, 0.25), 0], "rotation": lambda t: [-25, 0, 6 * _s(t, 0.5)]},
                             **_jitter(0.5, 1)}, n=16),
}
# the core's heart beats twice a second and a half (lub-dub)
MOB_ANIMS["core"]["spin"][1]["pulse"] = {"scale": _curve(16.0, lambda t: [1 + 0.12 * _bump(t % (16 / 11), 0.15, 0.12) + 0.07 * _bump(t % (16 / 11), 0.42, 0.12)] * 3, n=352)}


# Phobos and Deimos (Teil 13f): the glow moth, a peaceful flier. Fur in the Phobos palette (dark red-grey, rock, bluish
# dust), wings with glowing pale blue-green veins. Painted like the Mars creatures. "glow_moth_dim" is the same
# texture with the veins smouldering, shown for the five minutes after the moth gave glowstone dust.
MOTH, MOTH_HI, MOTH_LO = "5c4f47", "7a6a60", "3a322e"
WING, WING_HI, WING_LO = "443c37", "5c4f47", "2c2623"
VEIN, VEIN_HI = "8fe8d6", "d4fff4"
PHOBOS_MOBS = ("glow_moth", "boulder_roller", "dust_hopper")
MOBS["glow_moth"] = {
    "body": ([0, 3, 0], None, [([-1.5, 1.5, -3], [3, 3, 6], (MOTH, MOTH_HI, MOTH_LO), None)]),
    "abdomen": ([0, 3, 3], "body", [([-1.2, 1.8, 3], [2.4, 2.6, 5], (MOTH, MOTH_HI, MOTH_LO), "segments")]),
    "legs": ([0, 1.5, 0], "body", [([-1.8, 0, -2.5], [3.6, 1.5, 5], (MOTH_LO, MOTH, "2c2623"), None)]),
    "head": ([0, 3, -3], "body", [([-1.5, 1.8, -6], [3, 2.8, 3], (MOTH, MOTH_HI, MOTH_LO), "moth_eyes")]),
    "ant_l": ([0.8, 4.4, -5.5], "head", [([0.55, 4.4, -9], [0.5, 0.5, 3.5], (MOTH_LO, MOTH, "2c2623"), None)], [30, -15, 0]),
    "ant_l2": ([0.55, 4.65, -9], "ant_l", [([0.4, 4.4, -11], [0.5, 0.5, 2], (MOTH, MOTH_HI, MOTH_LO), None)]),
    "ant_r": ([-0.8, 4.4, -5.5], "head", [([-1.05, 4.4, -9], [0.5, 0.5, 3.5], (MOTH_LO, MOTH, "2c2623"), None)], [30, 15, 0]),
    "ant_r2": ([-0.8, 4.65, -9], "ant_r", [([-0.9, 4.4, -11], [0.5, 0.5, 2], (MOTH, MOTH_HI, MOTH_LO), None)]),
    # fore wings in front, hind wings behind and a little lower; each pair hinges at the body
    "fw_l": ([1.5, 5, -1.5], "body", [([1.5, 4.6, -5], [10, 1, 7], (WING, WING_HI, WING_LO), "wing_l")]),
    "fw_r": ([-1.5, 5, -1.5], "body", [([-11.5, 4.6, -5], [10, 1, 7], (WING, WING_HI, WING_LO), "wing_r")]),
    "hw_l": ([1.5, 4.1, 3.5], "body", [([1.5, 3.6, 1], [8, 1, 6], (WING, WING_HI, WING_LO), "wing_l")]),
    "hw_r": ([-1.5, 4.1, 3.5], "body", [([-9.5, 3.6, 1], [8, 1, 6], (WING, WING_HI, WING_LO), "wing_r")]),
}
_WINGS = (("fw_l", 1, 0), ("fw_r", -1, 0), ("hw_l", 1, 0.08), ("hw_r", -1, 0.08))  # hind wings beat a little later
_BEATS = lambda t: _bump(t, 0.7, 0.7) + _bump(t, 2.8, 0.7)  # glide, two rare bursts of beats
MOB_ANIMS["glow_moth"] = {
    "misc.idle": _anim(6.0, {  # sitting: wings folded up, slowly opening and closing
        "body": {"scale": lambda t: [1 + 0.03 * _b(t, 2), 1 + 0.05 * _b(t, 2), 1]},
        "ant_l": {"rotation": lambda t: [-12 * _bump(t, 4.5, 0.5) + 4 * _s(t, 1.5), 0, 14 * _bump(t, 4.5, 0.5)]},
        "ant_r": {"rotation": lambda t: [-12 * _bump(t, 4.6, 0.5) + 4 * _s(t, 1.5, 0.2), 0, -14 * _bump(t, 4.6, 0.5)]},
        "ant_l2": {"rotation": lambda t: [6 * _s(t, 1.5, 0.15), 0, 0]}, "ant_r2": {"rotation": lambda t: [6 * _s(t, 1.5, 0.35), 0, 0]},
        **{w: {"rotation": lambda t, sg=sg, ph=ph: [0, 0, sg * (62 - 30 * _b(t, 6, -ph))]} for w, sg, ph in _WINGS},
    }, n=48),
    "move.fly": _anim(4.0, {  # gliding, wings a little raised, now and then a few beats
        "body": {"position": lambda t: [0, 0.4 * _s(t, 2), 0], "rotation": lambda t: [-6 + 3 * _s(t, 2, 0.1), 0, 0]},
        "abdomen": {"rotation": lambda t: [4 * _s(t, 2, 0.2) - 5 * _BEATS(t) * _s(t, 0.35, 0.2), 0, 0]},
        "ant_l": {"rotation": lambda t: [6 * _s(t, 1.2, 0.1), 0, 4 * _s(t, 2)]}, "ant_r": {"rotation": lambda t: [6 * _s(t, 1.2, 0.1), 0, -4 * _s(t, 2)]},
        "ant_l2": {"rotation": lambda t: [10 * _s(t, 1.2, 0.3), 0, 0]}, "ant_r2": {"rotation": lambda t: [10 * _s(t, 1.2, 0.3), 0, 0]},
        **{w: {"rotation": lambda t, sg=sg, ph=ph: [0, 0, sg * (10 + 5 * _s(t, 2, ph) + _BEATS(t) * 38 * _s(t, 0.35, -ph))]} for w, sg, ph in _WINGS},
    }, n=96),
}

# Phobos and Deimos life (Teil 13f, docs/planeten/phobos-kreaturen.md), painted like the Mars mobs. Palette from the
# block textures: dust-red grey 5c4f47, stone 443c37, bluish dust 53575c.
PRK, PRK_HI, PRK_LO = "4c413b", "685a52", "322a26"          # boulder shell: Phobos stone (block/phobos_stone is 443c37)
RCORE, RCORE_HI, RCORE_LO = "2e1d18", "4a2c22", "1c110e"    # dark flesh under the shell (glowing cracks)
RLEG, RLEG_HI, RLEG_LO = "3a3330", "55493f", "26201d"
HOP, HOP_HI, HOP_LO = "665850", "8a796d", "40372f"          # dust-red grey fur
HOPB, HOPB_HI, HOPB_LO = "53575c", "74797f", "383b3f"       # bluish dust: chest, snout, feet
HOP_EYE = "8fc8ff"
_R, _K, _RL = (PRK, PRK_HI, PRK_LO), (RCORE, RCORE_HI, RCORE_LO), (RLEG, RLEG_HI, RLEG_LO)
# Boulder roller: shut it is a lump of Phobos stone (five plates round a dark core, legs tucked inside); open the plates
# swing out on bottom hinges and show the glowing cracks of the core and the eyes behind the front plate.
MOBS["boulder_roller"] = {
    "body": ([0, 11, 0], None, [([-9, 5, -8], [18, 12, 16], _K, "cracks")]),
    "head": ([0, 12, -8], "body", [([-6, 9, -11], [12, 6, 3], _K, "roller_eyes")]),
    # the plates are slabs with tilted lumps on them, so the shut boulder has no straight silhouette
    "plate_top": ([0, 19, 11], "body", [([-11, 17, -10], [22, 5, 20], _R, "rock"),
                                        ([-9, 20.5, -9], [11, 3, 10], _R, "rock", [0, 18, 6]),
                                        ([1, 20.5, -1], [9, 3.5, 10], _R, "rock", [-8, -14, 0]),
                                        ([-12, 17, 4], [6, 5, 7], _R, "rock", [10, 30, 14]),
                                        ([6, 17.5, -11], [6, 4, 6], _R, "rock", [-12, 20, -10])]),
    "plate_front": ([0, 2, -11], "body", [([-9, 0, -13], [18, 18, 4], _R, "rock"),
                                          ([-10, 1, -12], [5, 14, 5], _R, "rock", [0, 20, 8]),
                                          ([4, 6, -14.5], [7, 9, 4], _R, "rock", [8, -15, -6]),
                                          ([-5, 12, -14.5], [8, 5, 3], _R, "rock", [0, 15, 12])]),
    "plate_back": ([0, 2, 11], "body", [([-9, 0, 9], [18, 18, 4], _R, "rock"),
                                        ([5, 1, 9.5], [5, 15, 5], _R, "rock", [0, -22, -8]),
                                        ([-7, 7, 11.5], [8, 8, 3.5], _R, "rock", [-10, 18, 6])]),
    "plate_l": ([13, 2, 0], "body", [([9, 0, -10], [4, 18, 20], _R, "rock"),
                                     ([11, 3, -9], [3.5, 11, 8], _R, "rock", [14, 0, 16]),
                                     ([10.5, 8, 2], [4, 9, 8], _R, "rock", [-10, 10, -14]),
                                     ([9, 15, -6], [4, 5, 10], _R, "rock", [0, 0, 22])]),
    "plate_r": ([-13, 2, 0], "body", [([-13, 0, -10], [4, 18, 20], _R, "rock"),
                                      ([-14.5, 4, 1], [3.5, 12, 8], _R, "rock", [-14, 0, -16]),
                                      ([-14.5, 9, -9], [4, 8, 8], _R, "rock", [10, -10, 14]),
                                      ([-13, 15, -4], [4, 5, 10], _R, "rock", [0, 0, -22])]),
    **{f"leg_{n}": ([sx * 6.5, 6, sz * 5.5], "body", [([sx * 6.5 - 1.5, 1.5, sz * 5.5 - 1.5], [3, 4.5, 3], _RL, None),
                                                      ([sx * 6.5 - 2, 0, sz * 5.5 - 2.5], [4, 1.5, 5], _RL, None)])
       for n, sx, sz in (("fl", 1, -1), ("fr", -1, -1), ("bl", 1, 1), ("br", -1, 1))},
}
# Dust hopper: a long-legged jumper, small head with two pale-blue eyes and long feelers.
_H, _HB, _HD = (HOP, HOP_HI, HOP_LO), (HOPB, HOPB_HI, HOPB_LO), ("2e2723", "443c37", "1c1714")
MOBS["dust_hopper"] = {
    "body": ([0, 11, 0], None, [([-3.5, 8, -4], [7, 6, 8], _H, "fur"),
                                ([-3, 6.5, 2.5], [6, 5, 5], _H, "fur"),
                                ([-2.5, 8.5, -4.5], [5, 4, 1], _HB, "fur")]),
    "head": ([0, 14, -4], "body", [([-2.5, 12.5, -8.5], [5, 4.5, 4.5], _H, "hopper_eyes"),
                                   ([-1.5, 12.5, -10.5], [3, 2, 2], _HB, None)]),
    "ant_l": ([1.2, 17, -6], "head", [([0.95, 17, -6.25], [0.5, 5, 0.5], _HD, None)], [-20, -10, 0]),
    "ant_r": ([-1.2, 17, -6], "head", [([-1.45, 17, -6.25], [0.5, 5, 0.5], _HD, None)], [-20, 10, 0]),
    **{f"arm_{n}": ([sx * 2.5, 12, -3], "body", [([sx * 2.5 - 0.75, 7.5, -3.75], [1.5, 5, 1.5], _H, None),
                                                 ([sx * 2.5 - 1, 7, -4.5], [2, 1, 2.5], _HD, None)])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"leg_{n}": ([sx * 3, 9.5, 4.5], "body", [([sx * 3 - 1.75, 5.5, 3], [3.5, 5.5, 4.5], _H, "fur")])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"shin_{n}": ([sx * 3, 6, 5], f"leg_{n}", [([sx * 3 - 0.75, 0.5, 4.5], [1.5, 6, 2], _HD, None),
                                                  ([sx * 3 - 1.25, 0, 2], [2.5, 1, 5.5], _HB, None)])
       for n, sx in (("l", 1), ("r", -1))},
}

_ROLLER_OPEN = {"plate_top": [58, 0, 0], "plate_front": [-72, 0, 0], "plate_back": [72, 0, 0], "plate_l": [0, 0, -62], "plate_r": [0, 0, 62]}
_ROLLER_LEGS = ("leg_fl", "leg_fr", "leg_bl", "leg_br")
_ease = lambda x: x * x * (3 - 2 * x) if 0 < x < 1 else float(x >= 1)  # 0..1 smooth step


def _shell(o, legs=None, **extra):
    """Bones of the boulder roller for a shell openness o(t) (0 shut .. 1 open, may overshoot) and leg reach legs(t)
    (default: same as o, the legs fold up into the core when shut); extra: more channels per bone."""
    legs = legs or o
    bones = {b: {"rotation": lambda t, r=r: [v * o(t) for v in r]} for b, r in _ROLLER_OPEN.items()}
    bones["plate_top"]["position"] = lambda t: [0, 2.5 * o(t), 0]
    bones.update({b: {"position": lambda t: [0, 5.5 * (1 - legs(t)), 0]} for b in _ROLLER_LEGS})
    for b, chans in extra.items():
        bones.setdefault(b, {}).update(chans)
    return bones


_wake = lambda t: 1 + 0.04 * _s(t, 1.3)
MOB_ANIMS["boulder_roller"] = {
    "closed": _anim(1.0, _shell(lambda t: 0), n=2),
    # unfold: the plates jerk open one after the other and settle (a little overshoot), the legs reach out, the body rises
    "unfold": _anim(1.0, _shell(lambda t: 1.1 * _ease((t - 0.1) / 0.55) - 0.1 * _ease((t - 0.65) / 0.3),
                                lambda t: _ease((t - 0.45) / 0.45),
                                body={"position": lambda t: [0, 1.5 * _bump(t, 0.6, 0.25), 0],
                                      "scale": lambda t: [1, 1 + 0.05 * _bump(t, 0.9, 0.12), 1]}), n=30),
    "fold": _anim(0.9, _shell(lambda t: 1 - _ease((t - 0.3) / 0.35), lambda t: 1 - _ease(t / 0.35),
                              body={"scale": lambda t: [1 + 0.04 * _bump(t, 0.72, 0.1), 1 - 0.07 * _bump(t, 0.72, 0.1), 1 + 0.04 * _bump(t, 0.72, 0.1)]}), n=30),
    # open and waiting: the plates tremble, it breathes, the head sweeps from side to side
    "open_idle": _anim(4.0, _shell(lambda t: 1,
                                   body={"scale": lambda t: [1 + 0.02 * _b(t, 2), 1 + 0.035 * _b(t, 2), 1 + 0.02 * _b(t, 2)]},
                                   head={"rotation": lambda t: [0, 14 * _s(t, 4), 0]},
                                   plate_l={"rotation": lambda t: [0, 0, -62 + 3 * _s(t, 1.3)]},
                                   plate_r={"rotation": lambda t: [0, 0, 62 + 3 * _s(t, 1.3, 0.2)]},
                                   plate_top={"rotation": lambda t: [58 + 3 * _s(t, 2, 0.1), 0, 0], "position": lambda t: [0, 2.5, 0]}), n=32),
    # in the air: the shell shuts nearly, the whole boulder turns forward
    "roll": _anim(0.8, _shell(lambda t: 0.12, lambda t: 0,
                              body={"rotation": lambda t: [-360 * t / 0.8, 0, 0]}), n=16),
}
MOB_ANIMS["dust_hopper"] = {
    "misc.idle": _anim(5.0, {
        "body": {"scale": lambda t: [1 + 0.02 * _b(t, 2.5), 1 + 0.04 * _b(t, 2.5), 1 + 0.02 * _b(t, 2.5)]},
        "head": {"rotation": lambda t: [-4 * _bump(t, 3.2, 0.5), 8 * _bump(t, 3.9, 0.4), 14 * _bump(t, 3.2, 0.5) - 10 * _bump(t, 3.9, 0.4)]},
        "ant_l": {"rotation": lambda t: [6 * _s(t, 1.6) - 20 * _bump(t, 1.2, 0.15), 6 * _s(t, 2, 0.25), 0]},
        "ant_r": {"rotation": lambda t: [6 * _s(t, 1.6, 0.3) - 20 * _bump(t, 1.4, 0.15), -6 * _s(t, 2), 0]},
        "arm_l": {"rotation": lambda t: [4 * _s(t, 2.5, 0.2), 0, 0]}, "arm_r": {"rotation": lambda t: [4 * _s(t, 2.5, 0.3), 0, 0]},
        "shin_l": {"rotation": lambda t: [-18 * _bump(t, 4.3, 0.15) - 18 * _bump(t, 4.6, 0.15), 0, 0]},
    }, n=48),
    # a small shuffling hop: thighs and arms alternate, the body bobs, the feelers lag behind
    "move.walk": _anim(0.6, {
        "body": {"position": lambda t: [0, 0.9 * abs(_s(t, 0.6)), 0], "rotation": lambda t: [-3 * _b(t, 0.3), 3 * _s(t, 0.6), 0]},
        "head": {"rotation": lambda t: [3 * _b(t, 0.3, 0.2), -3 * _s(t, 0.6, 0.1), 0]},
        "leg_l": {"rotation": lambda t: [28 * _s(t, 0.6), 0, 0]}, "leg_r": {"rotation": lambda t: [-28 * _s(t, 0.6), 0, 0]},
        "shin_l": {"rotation": lambda t: [-22 * max(0, _s(t, 0.6, 0.25)), 0, 0]}, "shin_r": {"rotation": lambda t: [-22 * max(0, -_s(t, 0.6, 0.25)), 0, 0]},
        "arm_l": {"rotation": lambda t: [-30 * _s(t, 0.6), 0, 0]}, "arm_r": {"rotation": lambda t: [30 * _s(t, 0.6), 0, 0]},
        "ant_l": {"rotation": lambda t: [10 * _s(t, 0.3, 0.2), 0, 0]}, "ant_r": {"rotation": lambda t: [10 * _s(t, 0.3, 0.3), 0, 0]},
    }, n=24),
    # wind-up (10 ticks): sinks onto folded legs, leans forward, feelers back
    "windup": _anim(0.5, {
        "body": {"position": lambda t: [0, -3.5 * _ease(t / 0.4), 0], "rotation": lambda t: [12 * _ease(t / 0.4), 0, 0]},
        "head": {"rotation": lambda t: [-8 * _ease(t / 0.4), 0, 0]},
        "leg_l": {"rotation": lambda t: [50 * _ease(t / 0.4), 0, 0]}, "leg_r": {"rotation": lambda t: [50 * _ease(t / 0.4), 0, 0]},
        "shin_l": {"rotation": lambda t: [-95 * _ease(t / 0.4), 0, 0]}, "shin_r": {"rotation": lambda t: [-95 * _ease(t / 0.4), 0, 0]},
        "arm_l": {"rotation": lambda t: [-30 * _ease(t / 0.4), 0, 8 * _ease(t / 0.4)]}, "arm_r": {"rotation": lambda t: [-30 * _ease(t / 0.4), 0, -8 * _ease(t / 0.4)]},
        "ant_l": {"rotation": lambda t: [25 * _ease(t / 0.4), 0, 0]}, "ant_r": {"rotation": lambda t: [25 * _ease(t / 0.4), 0, 0]},
    }, n=20),
    # in the air: legs drawn up, arms out, the feelers stream back and flutter
    "air": _anim(1.0, {
        "body": {"rotation": lambda t: [-8 + 2 * _s(t, 1), 0, 0]},
        "head": {"rotation": lambda t: [6, 0, 0]},
        "leg_l": {"rotation": lambda t: [62 + 4 * _s(t, 1), 0, 0]}, "leg_r": {"rotation": lambda t: [62 + 4 * _s(t, 1, 0.2), 0, 0]},
        "shin_l": {"rotation": lambda t: [-105 + 6 * _s(t, 1, 0.3), 0, 0]}, "shin_r": {"rotation": lambda t: [-105 + 6 * _s(t, 1, 0.5), 0, 0]},
        "arm_l": {"rotation": lambda t: [-20, 0, 35 + 5 * _s(t, 1)]}, "arm_r": {"rotation": lambda t: [-20, 0, -35 - 5 * _s(t, 1, 0.1)]},
        "ant_l": {"rotation": lambda t: [30 + 8 * _s(t, 0.5), 0, 0]}, "ant_r": {"rotation": lambda t: [30 + 8 * _s(t, 0.5, 0.25), 0, 0]},
    }, n=20),
    # rest after the landing (30 ticks): a squash that springs back, then fast panting, head low, feelers drooping
    "pant": _anim(1.5, {
        "body": {"position": lambda t: [0, -3 * (1 - _ease(t / 0.35)), 0],
                 "scale": lambda t: [1 + 0.12 * (1 - _ease(t / 0.3)) + 0.015 * _b(t, 0.3), 1 - 0.18 * (1 - _ease(t / 0.3)) + 0.06 * _b(t, 0.3), 1 + 0.12 * (1 - _ease(t / 0.3)) + 0.015 * _b(t, 0.3)]},
        "head": {"rotation": lambda t: [-12 + 4 * _b(t, 0.3), 0, 0]},
        "leg_l": {"rotation": lambda t: [40 * (1 - _ease(t / 0.4)), 0, 0]}, "leg_r": {"rotation": lambda t: [40 * (1 - _ease(t / 0.4)), 0, 0]},
        "shin_l": {"rotation": lambda t: [-75 * (1 - _ease(t / 0.4)), 0, 0]}, "shin_r": {"rotation": lambda t: [-75 * (1 - _ease(t / 0.4)), 0, 0]},
        "arm_l": {"rotation": lambda t: [-10, 0, 10]}, "arm_r": {"rotation": lambda t: [-10, 0, -10]},
        "ant_l": {"rotation": lambda t: [-15 - 5 * _b(t, 0.3), 0, 8]}, "ant_r": {"rotation": lambda t: [-15 - 5 * _b(t, 0.3, 0.2), 0, -8]},
    }, n=30),
}

# Mercury life (Teil 13j, docs/planeten/merkur-kreaturen.md), painted like the Mars and Phobos mobs. Palette from the
# block textures: dust 5f5a55, stone 8a8784, graphite 2e2e30, hollow dust c9d6e3, bright ash c9a68a.
MERCURY_MOBS = ("glow_burrower", "cliff_strider", "ash_spitter", "graphite_eater", "hollow_snail")
_GS, _GK, _GD = ("4f4a45", "6e6761", "312d2a"), (RCORE, RCORE_HI, RCORE_LO), ("2e2a27", "463f3a", "1c1917")
_SS, _SH = ("7a7672", "9a9692", "55524f"), ("3a3a3e", "5a5a60", "232326")
_AA, _AB, _AV = ("c9a68a", "dbbda3", "9c7f66"), ("7a5f4c", "96796a", "4e3c30"), ("4a3a30", "66513f", "2c221c")
_EG, _EC = ("2a2a2e", "45454c", "18181a"), ("8c8f99", "c4c7d0", "5a5d66")
_SC, _SB, _SE = ("c9d6e3", "eef4fa", "95a7ba"), ("6f7a86", "8e99a5", "4a535d"), ("bfe6ff", "ffffff", "8fc8ff")
EATER_EYE, SNAIL_GLOW = "b8a0ff", "bfe6ff"
# Glow burrower: a flat armadillo-isopod; four shell bands over a dark core whose cracks glow with the stored day heat.
MOBS["glow_burrower"] = {
    "body": ([0, 4, 0], None, [([-6.5, 3.5, -7.5], [13, 6, 15], _GK, "embers")]),
    **{f"band{i}": ([0, 4, z + 1.25], "body", [([-7, 4, z], [14, 6, 2.5], _GS, "rock"), ([-5, 10, z + 0.25], [10, 1, 2], _GS, None)])
       for i, z in enumerate((-7.5, -3.5, 0.5, 4.5))},
    "head": ([0, 5, -7], "body", [([-4, 2, -11], [8, 5, 4], _GS, "beetle_eyes"), ([-2.5, 1.5, -12.5], [5, 3, 1.5], _GD, None)]),
    "claw_l": ([3.5, 3, -10], "body", [([3, 0, -13], [2, 3, 3], _GD, None)]),
    "claw_r": ([-3.5, 3, -10], "body", [([-5, 0, -13], [2, 3, 3], _GD, None)]),
    "tail": ([0, 6, 7.5], "body", [([-3, 3, 7.5], [6, 4, 3], _GS, "rock")]),
    **{f"leg_{n}": ([sx * 6, 3, sz * 4], "body", [([sx * 6 - 1, 0, sz * 4 - 1], [2, 3, 2], _GD, None)])
       for n, sx, sz in (("fl", 1, -1), ("fr", -1, -1), ("bl", 1, 1), ("br", -1, 1))},
}
# Cliff strider: a harvestman on six long legs, small stone body, an armoured graphite head with four pale eyes.
MOBS["cliff_strider"] = {
    "body": ([0, 11, 0], None, [([-3, 9, -3], [6, 4, 6], _SS, "segments")]),
    "abdomen": ([0, 11, 3], "body", [([-3.5, 8, 3], [7, 5, 7], _SS, "segments")]),
    "head": ([0, 11, -3], "body", [([-3.5, 8.5, -8], [7, 5, 5], _SH, "strider_eyes"), ([-2.5, 13, -7.5], [5, 1.5, 4], _SH, None)]),
    # legs: a thigh rising steeply to a knee high above the body, a long thin shin down to the ground
    **{f"leg_{side}{i}": ([s * 3, 12, z], "body", [([s * 6.5 - 4.6, 15, z - 0.5], [9.2, 1, 1], _SH, None, [0, 0, s * -40]),
                                                    ([10 if s > 0 else -11, 0, z - 0.5], [1, 18.5, 1], _SS, None)])
       for side, s in (("l", 1), ("r", -1)) for i, z in enumerate((-2, 0.5, 3))},
}
# Ash spitter: plump, half sunk into a mound of bright ash, a maw full of embers, smoking vents on its back.
MOBS["ash_spitter"] = {
    "base": ([0, 0, 0], None, [([-9, 0, -9], [18, 5, 18], _AA, "fur")]),
    "body": ([0, 4, 0], "base", [([-7, 4, -6], [14, 11, 13], _AB, "cracks"), ([-7.5, 4, -7], [15, 4, 4], _AB, None),
                                 ([-8, 5, -4], [1, 8, 9], _AB, None), ([7, 5, -4], [1, 8, 9], _AB, None), ([-6, 15, -4], [12, 1, 8], _AB, None)]),
    "head": ([0, 13, -4], "body", [([-5, 13, -11], [10, 5, 7], _AB, "beetle_eyes")]),
    "jaw": ([0, 13, -5], "head", [([-4.5, 10, -10.5], [9, 3, 6], _AB, "spitter_maw")]),
    **{f"vent{i}": ([x, 15, z], "body", [([x - 1.5, 15, z - 1.5], [3, hgt, 3], _AV, "vent")])
       for i, (x, z, hgt) in enumerate(((-3, 1, 3), (3, 2, 2), (0, 4.5, 4)))},
}
# Graphite eater: a black crystalline worm-beetle in three segments; graphite crystals grow on its back as it eats ore.
MOBS["graphite_eater"] = {
    "body": ([0, 4, 0], None, [([-3.5, 2, -3], [7, 5, 7], _EG, "segments")]),
    "head": ([0, 4, -3], "body", [([-3, 2, -7], [6, 4.5, 4], _EG, "eater_eyes")]),
    "mand_l": ([1.5, 3, -7], "head", [([1, 2.5, -9.5], [1, 1, 2.5], _EC, None)]),
    "mand_r": ([-1.5, 3, -7], "head", [([-2, 2.5, -9.5], [1, 1, 2.5], _EC, None)]),
    "seg2": ([0, 4, 4], "body", [([-3, 2, 4], [6, 4.5, 5], _EG, "segments")]),
    "tail": ([0, 4, 9], "seg2", [([-2, 2.5, 9], [4, 3, 4], _EG, "segments")]),
    "c1": ([0, 7, 0], "body", [([-1, 7, -1.5], [2, 5, 2], _EC, "crystal", [0, 0, 15]), ([1, 7, 0], [1.5, 3, 1.5], _EC, "crystal", [10, 0, -20])]),
    "c2": ([0, 6.5, 6], "seg2", [([-2, 6.5, 5], [2, 4, 2], _EC, "crystal", [-10, 0, -15]), ([0.5, 6.5, 6], [1.5, 3, 1.5], _EC, "crystal", [0, 0, 20])]),
    "c3": ([0, 5.5, 10.5], "tail", [([-0.75, 5.5, 10], [1.5, 3, 1.5], _EC, "crystal", [-20, 0, 10])]),
    **{f"leg_{side}{i}": ([s * 3.5, 3, z], "body", [([3.5 if s > 0 else -6.5, 3, z - 0.5], [3, 1, 1], _EG, None),
                                                     ([6 if s > 0 else -7, 0, z - 0.5], [1, 3, 1], _EG, None)])
       for side, s in (("l", 1), ("r", -1)) for i, z in enumerate((-2, 2, 6))},
}
# Hollow snail: a big, slow snail with a bluish-white shell whose spiral glows faintly; it keeps the day heat off.
MOBS["hollow_snail"] = {
    "body": ([0, 0, 0], None, [([-3, 0, -7], [6, 3, 14], _SB, None), ([-3.5, 0, -6], [7, 1, 12], _SB, None)]),
    "shell": ([0, 3, 1], "body", [([-4, 3, -3], [8, 8, 9], _SC, "spiral"), ([-3, 10, -1], [6, 3, 6], _SC, "spiral"),
                                  ([-2.5, 6, 5.5], [5, 4, 2], _SC, None)]),
    "head": ([0, 2, -7], "body", [([-2, 1, -10.5], [4, 3.5, 4], _SB, None)]),
    "st_l": ([1, 4.5, -9], "head", [([0.6, 4.5, -9.4], [0.8, 4, 0.8], _SB, None), ([0.4, 8.5, -9.6], [1.2, 1.2, 1.2], _SE, "snail_eye")]),
    "st_r": ([-1, 4.5, -9], "head", [([-1.4, 4.5, -9.4], [0.8, 4, 0.8], _SB, None), ([-1.6, 8.5, -9.6], [1.2, 1.2, 1.2], _SE, "snail_eye")]),
}
MOB_ANIMS["glow_burrower"] = {
    "misc.idle": _anim(6.0, {
        "body": {"scale": lambda t: [1 + 0.02 * _b(t, 3), 1 + 0.04 * _b(t, 3), 1]},
        **{f"band{i}": {"rotation": lambda t, i=i: [2 * _s(t, 3, i * 0.08), 0, 0]} for i in range(4)},
        "head": {"rotation": lambda t: [-10 * _bump(t, 2, 0.5), 12 * _bump(t, 2, 0.5), 0]},
        "claw_l": {"rotation": lambda t: [-35 * _bump(t, 4.2, 0.2), 0, 0]},
        "claw_r": {"rotation": lambda t: [-35 * _bump(t, 4.5, 0.2), 0, 0]},
        "tail": {"rotation": lambda t: [0, 6 * _s(t, 3, 0.2), 0]},
    }, n=48),
    "move.walk": _anim(0.5, {
        "body": {"rotation": lambda t: [0, 2 * _s(t, 0.5), 0]},
        **{f"band{i}": {"position": lambda t, i=i: [0, 0.3 * _s(t, 0.5, i * 0.15), 0]} for i in range(4)},
        "head": {"rotation": lambda t: [0, -3 * _s(t, 0.5, 0.1), 0]},
        "tail": {"rotation": lambda t: [0, 8 * _s(t, 0.5, 0.35), 0]},
        **{f"leg_{n}": {"rotation": lambda t, ph=ph: [35 * _s(t, 0.5, ph), 0, 0]} for n, ph in (("fl", 0), ("br", 0), ("fr", 0.5), ("bl", 0.5))},
        "claw_l": {"rotation": lambda t: [-20 * max(0, _s(t, 0.5)), 0, 0]}, "claw_r": {"rotation": lambda t: [-20 * max(0, -_s(t, 0.5)), 0, 0]},
    }, n=24),
    # dug in: only the top of the shell shows, the bands rise and fall as it breathes under the dust
    "buried": _anim(3.0, {"body": {"position": lambda t: [0, -7, 0]},
                          **{f"band{i}": {"position": lambda t, i=i: [0, 0.4 * _b(t, 3, i * 0.12), 0]} for i in range(4)}}, n=24),
}
MOB_ANIMS["cliff_strider"] = {
    "misc.idle": _anim(5.0, {
        "body": {"position": lambda t: [0, -0.5 * _b(t, 2.5), 0]},
        "abdomen": {"scale": lambda t: [1 + 0.04 * _b(t, 2.5, 0.1), 1 + 0.05 * _b(t, 2.5, 0.1), 1], "rotation": lambda t: [3 * _s(t, 2.5, 0.2), 0, 0]},
        "head": {"rotation": lambda t: [0, 10 * _bump(t, 3.5, 0.4), 10 * _bump(t, 1.5, 0.5)]},
        "leg_l0": {"rotation": lambda t: [0, 0, 25 * _bump(t, 3.2, 0.25)]},
        "leg_r0": {"rotation": lambda t: [0, 0, -25 * _bump(t, 3.7, 0.25)]},
    }, n=40),
    "move.walk": _anim(0.45, {**_tripod(0.45, "leg_", 18, 12),
                              "body": {"position": lambda t: [0, 0.4 * _b(t, 0.225), 0]},
                              "abdomen": {"rotation": lambda t: [3 * _s(t, 0.225, 0.3), 5 * _s(t, 0.45, 0.2), 0]}}),
    # in the air (pounce): the legs reach forward and out, the abdomen trails
    "air": _anim(1.0, {"body": {"rotation": lambda t: [-12, 0, 0]}, "abdomen": {"rotation": lambda t: [10 + 3 * _s(t, 1), 0, 0]},
                       **{f"leg_{side}{i}": {"rotation": lambda t, sg=sg, i=i: [0, sg * (20 - 15 * i), sg * (28 + 4 * _s(t, 0.5, i * 0.1))]}
                          for side, sg in (("l", 1), ("r", -1)) for i in range(3)}}, n=16),
}
MOB_ANIMS["ash_spitter"] = {
    "misc.idle": _anim(6.0, {
        "body": {"scale": lambda t: [1 + 0.04 * _b(t, 3), 1 + 0.06 * _b(t, 3), 1 + 0.04 * _b(t, 3)]},
        "head": {"rotation": lambda t: [-6 * _bump(t, 4.5, 0.5), 6 * _s(t, 6), 8 * _bump(t, 2, 0.5)]},
        "jaw": {"rotation": lambda t: [-3 * _b(t, 3) - 28 * _bump(t, 4.5, 0.45), 0, 0]},  # a rare wide gape shows the embers
        **{f"vent{i}": {"scale": lambda t, i=i: [1, 1 + 0.18 * _b(t, 1.5, i * 0.33), 1]} for i in range(3)},
    }, n=48),
    "move.walk": _anim(1.2, {
        "base": {"scale": lambda t: [1 + 0.04 * _b(t, 0.6), 1 - 0.06 * _b(t, 0.6), 1 + 0.04 * _b(t, 0.6)]},
        "body": {"rotation": lambda t: [0, 0, 4 * _s(t, 1.2)]},
        "head": {"rotation": lambda t: [0, 0, -4 * _s(t, 1.2, 0.1)]},
        **{f"vent{i}": {"scale": lambda t, i=i: [1, 1 + 0.12 * _b(t, 0.6, i * 0.33), 1]} for i in range(3)},
    }, n=24),
}
MOB_ANIMS["graphite_eater"] = {
    "misc.idle": _anim(5.0, {
        "body": {"scale": lambda t: [1 + 0.02 * _b(t, 2.5), 1 + 0.04 * _b(t, 2.5), 1]},
        "head": {"rotation": lambda t: [-12 * _bump(t, 3.5, 0.5), 10 * _bump(t, 1.5, 0.5), 0]},
        "mand_l": {"rotation": lambda t: [0, -16 * max(0, _s(t, 0.3)) * _bump(t, 3.6, 0.5), 0]},
        "mand_r": {"rotation": lambda t: [0, 16 * max(0, _s(t, 0.3)) * _bump(t, 3.6, 0.5), 0]},
        "seg2": {"rotation": lambda t: [0, 4 * _s(t, 5, 0.1), 0]}, "tail": {"rotation": lambda t: [0, 7 * _s(t, 5, 0.25), 0]},
    }, n=40),
    "move.walk": _anim(0.5, {**_tripod(0.5, "leg_", 22, 14),
                             "head": {"rotation": lambda t: [0, 5 * _s(t, 0.5), 0]},
                             "seg2": {"rotation": lambda t: [0, -7 * _s(t, 0.5, 0.15), 0]},
                             "tail": {"rotation": lambda t: [0, 10 * _s(t, 0.5, 0.3), 0]}}),
    # the crystals on its back: one more for each graphite ore it ate (Eater#crystals)
    **{f"crystals_{n}": _anim(1.0, {c: {"scale": lambda t, v=(1 if i < n else 0.001): [v, v, v]} for i, c in enumerate(("c1", "c2", "c3"))}, n=1)
       for n in range(4)},
}
MOB_ANIMS["hollow_snail"] = {
    "misc.idle": _anim(6.0, {
        "body": {"scale": lambda t: [1, 1 + 0.03 * _b(t, 3), 1 + 0.03 * _b(t, 3)]},
        "shell": {"rotation": lambda t: [0, 0, 2 * _s(t, 6)]},
        "head": {"rotation": lambda t: [12 * _bump(t, 2.5, 0.6), 0, 0]},
        "st_l": {"rotation": lambda t: [8 * _s(t, 2), 0, 6 * _s(t, 3)], "scale": lambda t: [1, 1 - 0.6 * _bump(t, 4.2, 0.4), 1]},
        "st_r": {"rotation": lambda t: [8 * _s(t, 2, 0.3), 0, -6 * _s(t, 3, 0.2)], "scale": lambda t: [1, 1 - 0.6 * _bump(t, 4.4, 0.4), 1]},
    }, n=48),
    "move.walk": _anim(1.5, {
        "body": {"scale": lambda t: [1, 1, 1 + 0.06 * _s(t, 1.5)]},
        "shell": {"position": lambda t: [0, 0.25 * _b(t, 1.5, 0.2), 0], "rotation": lambda t: [0, 0, 2 * _s(t, 1.5, 0.3)]},
        "head": {"position": lambda t: [0, 0, -0.4 * _s(t, 1.5, 0.1)]},
        "st_l": {"rotation": lambda t: [-10 + 6 * _s(t, 1.5, 0.3), 0, 4 * _s(t, 1.5, 0.4)]},
        "st_r": {"rotation": lambda t: [-10 + 6 * _s(t, 1.5, 0.35), 0, -4 * _s(t, 1.5, 0.45)]},
    }, n=24),
}

# Venus life (Teil 13o, docs/planeten/venus-kreaturen.md), painted like the Mercury mobs. Palette from the Venus blocks:
# basalt 5a4d45, dust 4a3528, sulphur d9c23a, magma for the hot parts.
VENUS_MOBS = ("cloud_jelly", "glow_ray", "lava_slinger", "crevice_lurker")
TRANSLUCENT_MOBS = ("cloud_jelly", "selenite_wisp")
_JB, _JD, _JT = ("e6d49a", "fff4cf", "b89f5e"), ("f3e6b4", "ffffff", "cdb77a"), ("d8c070", "f0dc90", "a8904a")
_RB, _RW = ("3e302a", "5c4a40", "231a16"), ("4a3a32", "6a564a", "2a201b")
_LV = ("8e5a3a", "b07450", "5e3a24")
_LB, _LE, _LJ, _LT = ("4a2e22", "6e4634", "2a1810"), ("6e4634", "8e5c44", "3a2216"), ("3a2218", "5a3626", "1e100a"), ("c0485a", "ff8a6a", "7a2232")
_KS, _KB, _KL = ("5a4d45", "776a60", "2f2722"), ("2e2420", "463830", "1a1412"), ("3a302a", "564840", "221a16")
JELLY_GLOW, JELLY_GLOW_HI = "ffe680", "fffbd8"
# Cloud jelly: a big see-through bell of pale sulphur with glowing spots, a glowing heart, eight trailing tendrils.
MOBS["cloud_jelly"] = {
    "bell": ([0, 18, 0], None, [([-10, 14, -10], [20, 5, 20], _JB, "jelly"),
                                ([-8, 19, -8], [16, 4, 16], _JB, "jelly"),
                                ([-5, 23, -5], [10, 3, 10], _JD, "jelly"),
                                ([-10.5, 13, -10.5], [21, 1, 21], _JT, None)]),
    "heart": ([0, 18, 0], "bell", [([-3, 15, -3], [6, 6, 6], ("ffe066", "ffffff", "e0b030"), "ice_heart")]),
    **{f"t{i}": ([x, 13, z], "bell", [([x - 0.5, 13 - n, z - 0.5], [1, n, 1], _JT, "tendril")])
       for i, (x, z, n) in enumerate(((6, 6, 14), (-6, 6, 18), (6, -6, 16), (-6, -6, 12), (0, 8, 20), (0, -8, 15), (8, 0, 17), (-8, 0, 13)))},
}
# Glow ray: a flat ray of dark basalt skin with glowing fissures; glides in the thick air, wing tips trailing.
MOBS["glow_ray"] = {
    "body": ([0, 4, 0], None, [([-4, 2, -7], [8, 3, 14], _RB, "cracks"), ([-2, 5, -5], [4, 1, 10], _RB, None)]),
    "head": ([0, 4, -7], "body", [([-3, 2, -10], [6, 2.5, 3], _RB, "beetle_eyes")]),
    "wing_l": ([4, 3.5, 0], "body", [([4, 3, -5], [9, 1, 10], _RW, "cracks")]),
    "wtip_l": ([13, 3.5, 0], "wing_l", [([13, 3, -3], [5, 1, 6], _RW, "cracks")]),
    "wing_r": ([-4, 3.5, 0], "body", [([-13, 3, -5], [9, 1, 10], _RW, "cracks")]),
    "wtip_r": ([-13, 3.5, 0], "wing_r", [([-18, 3, -3], [5, 1, 6], _RW, "cracks")]),
    "tail": ([0, 3.5, 7], "body", [([-0.5, 3, 7], [1, 1, 8], _RB, None)]),
    "tail2": ([0, 3.5, 15], "tail", [([-0.5, 3, 15], [1, 1, 7], _RB, "tendril")]),
}
# Lava slinger: a crusty toad that lies in the lava, only eyes and back showing; glowing warts, embers in the mouth,
# a long tongue (scaled by the renderer, VenusRenderers).
MOBS["lava_slinger"] = {
    "body": ([0, 4, 0], None, [([-7, 0.5, -5], [14, 4.5, 12], _LB, "warts"),            # broad, flat body
                               ([-5.5, 5, -3], [11, 2.5, 8], _LB, "cracks"),             # hump of the back, glowing fissures
                               ([-6, 0, -4], [12, 0.5, 10], _LV, None)]),                # pale belly
    **{f"vent{i}": ([x, 7.5, z], "body", [([x - 0.75, 7.5, z - 0.75], [1.5, h, 1.5], _LE, "vent")])
       for i, (x, z, h) in enumerate(((-2.5, -1, 1.5), (2, 0.5, 2), (-0.5, 3, 1)))},
    "head": ([0, 4, -5], "body", [([-6.5, 2, -11], [13, 3.5, 6], _LB, "warts"),
                                  ([-5.5, 2.5, -12], [11, 2.5, 1], _LB, None)]),           # snout
    **{f"eye_{n}": ([sx * 4, 5.5, -8.5], "head", [([sx * 4 - 2, 5.5, -10.5], [4, 1.5, 4], _LB, None),      # socket
                                                  ([sx * 4 - 1.5, 7, -10], [3, 2, 3], _LE, "toad_eye")])    # domed eye
       for n, sx in (("l", 1), ("r", -1))},
    "jaw": ([0, 2.5, -5], "head", [([-6, 0.5, -11.5], [12, 2, 6.5], _LJ, "spitter_maw")]),
    "throat": ([0, 1, -8], "jaw", [([-3.5, 0, -10], [7, 1.5, 4], _LT, "embers")]),     # glowing throat sac
    "tongue": ([0, 2.5, -11], "head", [([-1, 2, -15], [2, 1, 4], _LT, "tongue")]),
    # front legs: arm bent down to a splayed hand; hind legs: a folded haunch and a long foot
    **{f"leg_f{n}": ([sx * 6, 2.5, -4], "body", [([sx * 6.5 - 1, 0.5, -5], [2, 3, 2], _LB, None),
                                                 ([sx * 7 - 1.5, 0, -6.5], [3, 0.5, 3.5], _LJ, None)])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"leg_b{n}": ([sx * 6.5, 3, 4], "body", [([sx * 7.5 - 2.5, 0.5, 1.5], [5, 4.5, 6], _LB, "warts"),
                                                ([sx * 8 - 1.5, 0, -1.5], [3, 0.5, 4], _LJ, None)])
       for n, sx in (("l", 1), ("r", -1))},
}
# Crevice lurker: a plate of Venus basalt on six short legs; hidden it lies flat in a groove of the tesserae and looks
# like the rock, only its seams glow. Underneath: dark flesh with embers, a head with four pale eyes and pincers.
MOBS["crevice_lurker"] = {
    "body": ([0, 3, 0], None, [([-6, 1.5, -6], [12, 3, 12], _KB, "embers"),
                               ([-7, 4.5, -7], [14, 0.5, 14], _KB, "seam")]),  # the glowing seam under the plate's rim
    "shell": ([0, 5, 0], "body", [([-8, 5, -8], [16, 4, 16], _KS, "basalt_plate")]),
    "tail": ([0, 3, 6], "body", [([-3.5, 1.5, 6], [7, 2.5, 4], _KB, "embers"), ([-2, 2, 10], [4, 1.5, 2], _KB, None)]),
    # armoured head pushed out under the front of the plate: a basalt brow over four glowing eyes
    "head": ([0, 3.5, -6], "body", [([-4.5, 1, -12], [9, 4, 6], _KL, "lurker_eyes"),
                                    ([-5, 5, -12.5], [10, 1, 4.5], _KS, None)]),
    # curved pincers: a root reaching forward, a hooked tip turned inwards
    **{f"mand_{n}": ([sx * 2.5, 2, -12], "head", [([sx * 2.5 - 0.75, 1.25, -15.5], [1.5, 1.5, 3.5], _KL, None, [0, sx * -12, 0]),
                                                   ([sx * 1.5 - 0.5, 1.5, -16.75], [1, 1, 2], _KL, "fang", [0, sx * -45, 0])])
       for n, sx in (("l", 1), ("r", -1))},
    # crab legs: a thigh under the plate out past its rim, a knee, a shin down to the ground leaning out
    **{f"leg_{side}{i}": ([s * 5, 3.5, z], "body",
                          [([5 if s > 0 else -12, 3, z - 0.75], [7, 1.5, 1.5], _KL, None),
                           ([11 if s > 0 else -13, 2.5, z - 1], [2, 2.5, 2], _KS, None),
                           ([11.25 if s > 0 else -12.75, 0, z - 0.75], [1.5, 3.5, 1.5], _KL, None, [0, 0, s * -10])],
                          [0, s * yaw, 0])
       for side, s in (("l", 1), ("r", -1)) for i, (z, yaw) in enumerate(((-4, 30), (0, 0), (4, -30)))},
}
MOB_ANIMS["cloud_jelly"] = {
    # the bell squeezes and lifts in slow pulses, the tendrils trail behind, the heart glows in time
    "misc.idle": _anim(4.0, {"bell": {"scale": lambda t: [1 + 0.07 * _b(t, 4), 1 - 0.1 * _b(t, 4), 1 + 0.07 * _b(t, 4)],
                                      "position": lambda t: [0, 1.5 * _b(t, 4, -0.1), 0], "rotation": lambda t: [3 * _s(t, 8), 0, 3 * _s(t, 8, 0.25)]},
                             "heart": {"scale": lambda t: [1 + 0.15 * _b(t, 2)] * 3}, **_tent(4.0, 10)}, n=32),
    "move.walk": _anim(2.5, {"bell": {"scale": lambda t: [1 + 0.1 * _b(t, 2.5), 1 - 0.14 * _b(t, 2.5), 1 + 0.1 * _b(t, 2.5)],
                                      "rotation": lambda t: [8, 0, 0]},
                             "heart": {"scale": lambda t: [1 + 0.2 * _b(t, 1.25)] * 3}, **_tent(2.5, 14)}, n=24),
}
_flap = lambda length, amp, sweep=0: {
    "wing_l": {"rotation": lambda t: [0, sweep, amp * _s(t, length)]}, "wtip_l": {"rotation": lambda t: [0, 0, amp * 0.8 * _s(t, length, -0.12)]},
    "wing_r": {"rotation": lambda t: [0, -sweep, -amp * _s(t, length)]}, "wtip_r": {"rotation": lambda t: [0, 0, -amp * 0.8 * _s(t, length, -0.12)]},
    "tail": {"rotation": lambda t: [4 * _s(t, length, -0.2), 6 * _s(t, 2 * length, 0.1), 0]},
    "tail2": {"rotation": lambda t: [6 * _s(t, length, -0.35), 10 * _s(t, 2 * length, 0.25), 0]},
}
MOB_ANIMS["glow_ray"] = {
    # slow gliding: wide, lazy wing beats rippling out to the tips; now and then the head dips
    "misc.idle": _anim(4.0, {**_flap(2.0, 14), "body": {"position": lambda t: [0, 0.6 * _s(t, 2.0, 0.2), 0]},
                             "head": {"rotation": lambda t: [-10 * _bump(t, 3.0, 0.4), 0, 0]}}, n=32),
    "move.walk": _anim(1.2, {**_flap(1.2, 22), "body": {"position": lambda t: [0, 0.8 * _s(t, 1.2, 0.2), 0]}}, n=24),
    # dive: wings swept back and folded down, the tail straight
    "dive": _anim(0.6, {**_flap(0.3, 4, 35), "body": {"rotation": lambda t: [-20, 0, 0]}}, n=8),
}
MOB_ANIMS["lava_slinger"] = {
    # lies low and breathes: the throat sac swells and glows, the vents puff, the eyes swivel, now and then it gapes
    "misc.idle": _anim(6.0, {
        "body": {"scale": lambda t: [1 + 0.02 * _b(t, 3), 1 + 0.04 * _b(t, 3), 1]},
        "throat": {"scale": lambda t: [1 + 0.25 * _b(t, 1.5), 1 + 0.6 * _b(t, 1.5), 1 + 0.2 * _b(t, 1.5)]},
        "jaw": {"rotation": lambda t: [-2 * _b(t, 3) - 22 * _bump(t, 4.6, 0.4), 0, 0]},
        "eye_l": {"rotation": lambda t: [0, 18 * _bump(t, 1.5, 0.5) - 12 * _bump(t, 3.5, 0.4), 0], "scale": lambda t: [1, 1 - 0.8 * _bump(t, 2.6, 0.12), 1]},
        "eye_r": {"rotation": lambda t: [0, 18 * _bump(t, 1.7, 0.5) - 12 * _bump(t, 3.4, 0.4), 0], "scale": lambda t: [1, 1 - 0.8 * _bump(t, 2.6, 0.12), 1]},
        **{f"vent{i}": {"scale": lambda t, i=i: [1, 1 + 0.3 * _b(t, 2, i * 0.33), 1]} for i in range(3)},
        "leg_fl": {"rotation": lambda t: [-12 * _bump(t, 2.5, 0.3), 0, 0]},
    }, n=48),
    "move.walk": _anim(0.8, {
        "body": {"position": lambda t: [0, 1.2 * _b(t, 0.8), 0], "rotation": lambda t: [-6 * _s(t, 0.8), 0, 0]},
        "leg_bl": {"rotation": lambda t: [40 * _s(t, 0.8), 0, 0]}, "leg_br": {"rotation": lambda t: [40 * _s(t, 0.8), 0, 0]},
        "leg_fl": {"rotation": lambda t: [-25 * _s(t, 0.8, 0.2), 0, 0]}, "leg_fr": {"rotation": lambda t: [-25 * _s(t, 0.8, 0.2), 0, 0]},
        "eye_l": {"rotation": lambda t: [5 * _s(t, 0.8, 0.3), 0, 0]}, "eye_r": {"rotation": lambda t: [5 * _s(t, 0.8, 0.35), 0, 0]},
        "throat": {"scale": lambda t: [1, 1 + 0.3 * _b(t, 0.8), 1]},
    }, n=16),
}
MOB_ANIMS["crevice_lurker"] = {
    "misc.idle": _anim(5.0, {
        "shell": {"position": lambda t: [0, 0.4 * _b(t, 2.5), 0]},
        "head": {"rotation": lambda t: [-10 * _bump(t, 3.5, 0.5), 12 * _bump(t, 1.5, 0.5), 0]},
        "mand_l": {"rotation": lambda t: [0, -18 * max(0, _s(t, 0.3)) * _bump(t, 3.6, 0.5), 0]},
        "mand_r": {"rotation": lambda t: [0, 18 * max(0, _s(t, 0.3)) * _bump(t, 3.6, 0.5), 0]},
        "tail": {"scale": lambda t: [1 + 0.05 * _b(t, 2.5, 0.1), 1 + 0.1 * _b(t, 2.5, 0.1), 1]},
        "leg_l0": {"rotation": lambda t: [0, 0, 20 * _bump(t, 1.0, 0.2) + 20 * _bump(t, 1.4, 0.2)]},
        "leg_r2": {"rotation": lambda t: [0, 0, -15 * _bump(t, 4.3, 0.25)]},
    }, n=40),
    "move.walk": _anim(0.5, {**_tripod(0.5, "leg_", 22, 14),
                             "tail": {"rotation": lambda t: [0, 8 * _s(t, 0.5, 0.3), 0]},
                             "shell": {"rotation": lambda t: [0, 0, 2 * _s(t, 0.5)]},
                             "head": {"rotation": lambda t: [0, 5 * _s(t, 0.5), 0]}}),
    # hidden: legs and head drawn in, the plate sunk until only half a pixel stands above the floor
    "hidden": _anim(4.0, {"body": {"position": lambda t: [0, -8.5, 0]},
                          **{b: {"scale": lambda t: [0.001] * 3} for b in ("head", "tail", *(f"leg_{s}{i}" for s in "lr" for i in range(3)))}}, n=4),
}

# Venus life, second part (Teil 13p): acid runner (acid geysers), rift brood (pancake domes), frost eater (Maxwell Montes).
VENUS_MOBS += ("acid_runner", "rift_brood", "frost_eater")
_AY, _AD = ("c9a93a", "ecd468", "7d6620"), ("3a3218", "5a4c28", "1e190c")
ACID, ACID_HI = "c8f05a", "f4ffc0"
_BS, _BD = ("c4b08c", "e0d0b0", "8a7858"), ("4a3a2a", "6a5640", "2a2018")
_FS, _FD, _FC = ("a3b4d0", "e8f0ff", "5e6c88"), ("3c4252", "58607a", "20242e"), ("dbe6f7", "ffffff", "8394b3")
FROST_GLOW = "9fe8ff"


# Acid runner: a small yellow-spotted body slung between six long legs whose knees rise high above it; a swollen
# abdomen full of glowing acid sacs, green eyes, fangs that drip.
MOBS["acid_runner"] = {
    "body": ([0, 15, 0], None, [([-3.5, 13, -4], [7, 4, 8], _AY, "acid_spots"),
                                ([-2, 17, -3], [4, 1, 6], _AD, None)]),
    "abdomen": ([0, 15, 4], "body", [([-4.5, 13, 4], [9, 6, 9], _AY, "acid_glands"),
                                     ([-2, 14, 13], [4, 3, 2], _AD, "acid_fang")], [18, 0, 0]),
    "head": ([0, 15, -4], "body", [([-3, 12.5, -8.5], [6, 4.5, 4.5], _AD, "acid_eyes")]),
    **{f"mand_{n}": ([sx * 1.5, 12.5, -8.5], "head", [([sx * 1.5 - 0.5, 10, -9.5], [1, 3, 1], _AD, "acid_fang", [20, 0, sx * 10])])
       for n, sx in (("l", 1), ("r", -1))},
    # legs: hip at the side of the body, knee high above, a long shin down to the foot well outside
    **{f"leg_{side}{i}": ([s * 3.5, 15, z], "body",
                          [_strut((s * 3.5, 15), (s * 10, 24), 1, z, _AD),
                           ([s * 10 - 0.75, 23.25, z - 0.75], [1.5, 1.5, 1.5], _AY, None),
                           _strut((s * 10, 24), (s * 13.5, 0), 1, z, _AD)],
                          [0, s * yaw, 0])
       for side, s in (("l", 1), ("r", -1)) for i, (z, yaw) in enumerate(((-3, 35), (0, 0), (3, -35)))},
}
# Rift brood: a pale little crawler of dome silica, dark rifts across its back that glow from within; two antennae.
MOBS["rift_brood"] = {
    "body": ([0, 2.5, 0], None, [([-3, 1.5, -2], [6, 3, 5], _BS, "cracks"), ([-2, 4.5, -1.5], [4, 1, 4], _BS, "cracks"),
                                 ([-2.5, 1, -2], [5, 0.5, 5], _BD, "embers")]),
    "seg": ([0, 2.5, 3], "body", [([-2.5, 1.5, 3], [5, 2.5, 3], _BS, "cracks"), ([-1.5, 4, 3.5], [3, 0.75, 2], _BS, None)]),
    "tail": ([0, 2.5, 6], "seg", [([-1.5, 1.5, 6], [3, 2, 2], _BS, None),
                                  ([-1.5, 2, 8], [1, 1, 2], _BD, None, [0, -20, 0]), ([0.5, 2, 8], [1, 1, 2], _BD, None, [0, 20, 0])]),
    "head": ([0, 2.5, -2], "body", [([-2, 1, -4.5], [4, 2.5, 2.5], _BD, "brood_eyes")]),
    **{f"ant_{n}": ([sx, 3.5, -4.5], "head", [([sx - 0.25, 3.25, -8], [0.5, 0.5, 3.5], _BD, None)], [-30, sx * 20, 0])
       for n, sx in (("l", 1), ("r", -1))},
    # crab legs: from under the shell up to a knee beside it, then a shin down to the ground well outside
    **{f"leg_{side}{i}": ([s * 2.5, 2.5, z], "body",
                          [_strut((s * 2, 2.5), (s * 5, 4.5), 1, z, _BD),
                           ([s * 5 - 0.6, 3.9, z - 0.6], [1.2, 1.2, 1.2], _BS, None),
                           _strut((s * 5, 4.5), (s * 6.5, 0), 1, z, _BD)],
                          [0, s * yaw, 0])
       for side, s in (("l", 1), ("r", -1)) for i, (z, yaw) in enumerate(((-1, 25), (1, 0), (3, -25)))},
}
# Frost eater: a fat worm of mirror-bright metal frost plates, crystals on its back, a round maw ringed by four jaws
# with a cold glow deep inside; the segments trail one after the other.
MOBS["frost_eater"] = {
    "body": ([0, 4, 0], None, [([-4, 0.5, -5], [8, 8, 9], _FS, "mirror"),
                               ([-4.5, 0, -5.5], [9, 9, 1.5], _FD, None),                           # collar behind the head
                               ([-1, 8, -3], [2.5, 5, 2.5], _FC, "frost_crystal", [-25, 0, 18]),     # crest of frost crystals
                               ([0.5, 8, 0], [2, 4, 2], _FC, "frost_crystal", [-12, 0, -22]),
                               *[([sx * 4 - (1 if sx > 0 else 0), -0.5, z], [1, 2, 1.5], _FD, None) for sx in (1, -1) for z in (-3, 1)]]),
    "head": ([0, 4.5, -5], "body", [([-5, 0, -11], [10, 9.5, 6], _FS, "mirror"),
                                    ([-5.5, 8, -10], [11, 2, 4], _FD, None),                          # brow plate
                                    ([-3.5, 1.25, -11.25], [7, 7, 0.5], _FD, "frost_maw")], [-8, 0, 0]),
    "jaw_n": ([0, 8, -11], "head", [([-2.5, 7.5, -14.5], [5, 1, 3.5], _FD, "fang")]),
    "jaw_s": ([0, 1.5, -11], "head", [([-2.5, 1, -14.5], [5, 1, 3.5], _FD, "fang")]),
    "jaw_e": ([3.5, 4.75, -11], "head", [([3, 2.25, -14.5], [1, 5, 3.5], _FD, "fang")]),
    "jaw_w": ([-3.5, 4.75, -11], "head", [([-4, 2.25, -14.5], [1, 5, 3.5], _FD, "fang")]),
    "seg1": ([0, 4, 4], "body", [([-3.5, 0.5, 4], [7, 7, 6], _FS, "mirror"),
                                 ([-4, 0, 3.5], [8, 8, 1], _FD, None),
                                 ([-0.75, 7, 5], [2, 4, 2], _FC, "frost_crystal", [20, 0, 12]),
                                 *[([sx * 3.5 - (1 if sx > 0 else 0), -0.5, 7], [1, 2, 1.5], _FD, None) for sx in (1, -1)]]),
    "seg2": ([0, 3.5, 10], "seg1", [([-3, 0.5, 10], [6, 6, 5], _FS, "mirror"),
                                    ([-3.5, 0, 9.5], [7, 7, 1], _FD, None),
                                    ([-0.5, 6, 11], [1.5, 3, 1.5], _FC, "frost_crystal", [25, 0, -15])]),
    "seg3": ([0, 3, 15], "seg2", [([-2, 0.5, 15], [4, 4.5, 5], _FS, "mirror"),
                                  ([-2.5, 0, 14.5], [5, 5.5, 1], _FD, None)]),
    "seg4": ([0, 2, 20], "seg3", [([-1, 0.5, 20], [2, 3, 3], _FS, "mirror"), ([-0.5, 1, 23], [1, 2, 2], _FC, "frost_crystal")]),
    # armour stages (17l): each ore eaten grows a pair of thick mirror plates on its flanks, front to back
    "c1": ([0, 4.5, -0.5], "body", [c for sx in (1, -1) for c in (
        ([sx * 5 - 0.75, 2.5, -4.5], [1.5, 7.5, 7], _FD, "mirror", [0, 0, sx * 25]),
        ([sx * 6.5 - 0.75, 9, -2], [1.5, 3, 1.5], _FC, "frost_crystal", [0, 0, sx * 35]))]),
    "c2": ([0, 4, 7], "seg1", [c for sx in (1, -1) for c in (
        ([sx * 4.5 - 0.6, 2, 4.5], [1.25, 6.5, 5], _FD, "mirror", [0, 0, sx * 25]),
        ([sx * 6 - 0.6, 7.5, 6], [1.25, 2.5, 1.25], _FC, "frost_crystal", [0, 0, sx * 35]))]),
    "c3": ([0, 3.5, 12.5], "seg2", [c for sx in (1, -1) for c in (
        ([sx * 4 - 0.6, 1.5, 10.5], [1.25, 5.5, 4], _FD, "mirror", [0, 0, sx * 25]),
        ([sx * 5.25 - 0.5, 6.25, 11.75], [1, 2, 1], _FC, "frost_crystal", [0, 0, sx * 35]))]),
}
MOB_ANIMS["acid_runner"] = {
    # bobs on its springy legs; the acid sacs swell and glow, the fangs work, a front leg tests the ground
    "misc.idle": _anim(5.0, {
        "body": {"position": lambda t: [0, -0.6 * _b(t, 2.5), 0]},
        "abdomen": {"scale": lambda t: [1 + 0.06 * _b(t, 2.5, 0.1), 1 + 0.08 * _b(t, 2.5, 0.1), 1 + 0.04 * _b(t, 2.5, 0.1)],
                    "rotation": lambda t: [3 * _s(t, 2.5, 0.2), 0, 0]},
        "head": {"rotation": lambda t: [0, 0, 12 * _bump(t, 3.8, 0.5)]},
        "mand_l": {"rotation": lambda t: [10 * _s(t, 0.5) * _bump(t, 1.5, 0.6), 0, 0]},
        "mand_r": {"rotation": lambda t: [10 * _s(t, 0.5, 0.5) * _bump(t, 1.5, 0.6), 0, 0]},
        "leg_l0": {"rotation": lambda t: [0, 35, 18 * _bump(t, 2.8, 0.25) + 18 * _bump(t, 3.3, 0.2)]},
    }, n=40),
    "move.walk": _anim(0.36, {**_tripod(0.36, "leg_", 30, 20),
                              "body": {"position": lambda t: [0, 0.8 * _b(t, 0.18), 0], "rotation": lambda t: [0, 3 * _s(t, 0.36), 0]},
                              "abdomen": {"rotation": lambda t: [4 * _s(t, 0.18, 0.3), 5 * _s(t, 0.36, 0.2), 0]}}),
}
MOB_ANIMS["rift_brood"] = {
    "misc.idle": _anim(3.0, {
        "seg": {"rotation": lambda t: [0, 6 * _s(t, 3.0, 0.1), 0]},
        "tail": {"rotation": lambda t: [0, 10 * _s(t, 3.0, 0.25), 0]},
        "ant_l": {"rotation": lambda t: [-30 + 8 * _s(t, 1.0) - 20 * _bump(t, 1.8, 0.15), 20, 0]},
        "ant_r": {"rotation": lambda t: [-30 + 8 * _s(t, 1.0, 0.3) - 20 * _bump(t, 2.1, 0.15), -20, 0]},
        "body": {"scale": lambda t: [1, 1 + 0.05 * _b(t, 1.5), 1]},
    }, n=32),
    "move.walk": _anim(0.24, {**_tripod(0.24, "leg_", 28, 18),
                              "seg": {"rotation": lambda t: [0, 8 * _s(t, 0.24, 0.15), 0]},
                              "tail": {"rotation": lambda t: [0, 12 * _s(t, 0.24, 0.3), 0]},
                              "ant_l": {"rotation": lambda t: [-30 + 12 * _s(t, 0.12), 20, 0]},
                              "ant_r": {"rotation": lambda t: [-30 + 12 * _s(t, 0.12, 0.4), -20, 0]}}),
}
_maw = lambda t: 6 + 6 * _s(t, 2.5) + 30 * _bump(t, 3.9, 0.4)  # the jaws breathe; now and then a wide gape
_sway = lambda length, amp, ph0=0: {f"seg{i}": {"rotation": lambda t, i=i: [0, amp * (1 + 0.3 * i) * _s(t, length, ph0 + 0.12 * i), 0]}
                                    for i in range(1, 5)}
MOB_ANIMS["frost_eater"] = {
    **{f"crystals_{n}": _anim(1.0, {c: {"scale": lambda t, v=(1 if i < n else 0.001): [v, v, v]} for i, c in enumerate(("c1", "c2", "c3"))}, n=1)
       for n in range(4)},
    "misc.idle": _anim(5.0, {
        **_sway(5.0, 6),
        "body": {"scale": lambda t: [1 + 0.03 * _b(t, 2.5), 1 + 0.05 * _b(t, 2.5), 1]},
        "head": {"rotation": lambda t: [-12 * _bump(t, 3.9, 0.5), 0, 10 * _bump(t, 1.4, 0.5)]},
        "jaw_n": {"rotation": lambda t: [-_maw(t), 0, 0]}, "jaw_s": {"rotation": lambda t: [_maw(t), 0, 0]},
        "jaw_e": {"rotation": lambda t: [0, -_maw(t), 0]}, "jaw_w": {"rotation": lambda t: [0, _maw(t), 0]},
    }, n=40),
    # crawls in waves: the body heaves, each segment swings later than the one before
    "move.walk": _anim(1.0, {
        **_sway(1.0, 12),
        "body": {"position": lambda t: [0, 0.8 * _b(t, 0.5), 0], "rotation": lambda t: [0, 6 * _s(t, 1.0, -0.12), 0]},
        "head": {"rotation": lambda t: [3 * _s(t, 0.5, 0.2), -4 * _s(t, 1.0, -0.2), 0]},
        "jaw_n": {"rotation": lambda t: [-8, 0, 0]}, "jaw_s": {"rotation": lambda t: [8, 0, 0]},
        "jaw_e": {"rotation": lambda t: [0, -8, 0]}, "jaw_w": {"rotation": lambda t: [0, 8, 0]},
    }, n=24),
}

# magma chamber colossus (Teil 13c): a hunched golem of Mars rock, glowing cracks, a magma heart in the chest
COL, COL_HI, COL_LO = "6a3a2a", "8e5640", "40201a"
CBAS, CBAS_HI, CBAS_LO = "3c2b27", "57413a", "241815"
MAGMA, MAGMA_HI, MAGMA_LO = "ff7a1f", "ffd070", "c2410c"
MARS_MOBS += ("colossus",)
_C, _D = (COL, COL_HI, COL_LO), (CBAS, CBAS_HI, CBAS_LO)
MOBS["colossus"] = {
    "body": ([0, 34, 0], None, [
        ([-10, 30, -7], [20, 8, 14], _D, "cracks"),                       # pelvis
        ([-16, 38, -10], [32, 26, 20], _C, "cracks"),                     # torso
        ([-8, 44, -11.5], [16, 14, 2], _D, "magma_heart"),                # broken chest plate over the heart
        ([-13, 58, 8], [26, 8, 5], _D, "cracks"),                         # hump of the back
        ([-11, 63, 3], [5, 8, 5], _D, None, [15, 0, -12]),                # rock spikes
        ([4, 62, 4], [6, 9, 6], _D, None, [22, 0, 14]),
        ([-3, 64, 7], [4, 7, 4], _D, None, [32, 0, 0])]),
    "head": ([0, 62, -8], "body", [
        ([-7, 58, -21], [14, 13, 13], _C, "magma_face"),
        ([-8, 67, -22], [16, 4, 5], _D, None)]),                          # brow
    "jaw": ([0, 59, -10], "head", [([-6, 54, -20], [12, 5, 11], _D, "magma_mouth")]),
    **{f"arm_{n}": ([sg * 18, 60, 0], "body", [
        ([m(-30, 14), 54, -8], [14, 13, 16], _D, "cracks"),               # shoulder boulder
        ([m(-28, 9), 36, -5], [9, 18, 10], _C, "cracks"),                 # upper arm
        ([m(-30, 13), 12, -7], [13, 24, 14], _C, "cracks"),               # forearm and fist
        ([m(-30, 13), 12, -8.5], [13, 5, 2], _D, None)])                  # knuckles
       for n, sg, m in (("r", -1, lambda x, w: x), ("l", 1, lambda x, w: -x - w))},
    **{f"leg_{n}": ([sg * 7, 30, 0], None, [
        ([m(-12, 10), 14, -5], [10, 16, 10], _C, "cracks"),               # thigh
        ([m(-13, 12), 0, -8], [12, 14, 13], _D, "cracks")])               # shin and foot
       for n, sg, m in (("r", -1, lambda x, w: x), ("l", 1, lambda x, w: -x - w))},
}
MOB_BOUNDS = {"core": (9, 2.5), "colossus": (8, 3), "glow_moth": (2, 0.3), "cloud_jelly": (3, 1), "glow_ray": (3, 0.3), "acid_runner": (3, 0.7)}


MOB_ANIMS["colossus"] = {
    # heavy breathing, the head sways, the arms hang and swing a little; now and then it rolls its shoulders
    "misc.idle": _anim(6.0, {
        "body": {"scale": lambda t: [1 + 0.015 * _b(t, 3), 1 + 0.025 * _b(t, 3), 1 + 0.015 * _b(t, 3)],
                 "rotation": lambda t: [2 * _b(t, 3), 0, 3 * _bump(t, 4.2, 0.6) - 3 * _bump(t, 4.9, 0.6)]},
        "head": {"rotation": lambda t: [-3 * _b(t, 3, 0.1), 6 * _s(t, 6), 0]},
        "jaw": {"rotation": lambda t: [-4 * _b(t, 3, 0.15) - 12 * _bump(t, 2.0, 0.4), 0, 0]},
        "arm_r": {"rotation": lambda t: [3 * _s(t, 3, 0.2), 0, 2 * _b(t, 3)]},
        "arm_l": {"rotation": lambda t: [3 * _s(t, 3, 0.25), 0, -2 * _b(t, 3)]},
    }, n=48),
    # slow heavy steps: the body sinks at each footfall, arms swing against the legs, the head follows late
    "move.walk": _anim(1.8, {
        "leg_r": {"rotation": lambda t: [22 * _s(t, 1.8), 0, 0]},
        "leg_l": {"rotation": lambda t: [-22 * _s(t, 1.8), 0, 0]},
        "arm_r": {"rotation": lambda t: [-16 * _s(t, 1.8, 0.05), 0, 0]},
        "arm_l": {"rotation": lambda t: [16 * _s(t, 1.8, 0.05), 0, 0]},
        "body": {"rotation": lambda t: [4, 4 * _s(t, 1.8), 3 * _s(t, 1.8, 0.1)],
                 "position": lambda t: [0, -1.2 * (1 - abs(_s(t, 1.8))), 0]},
        "head": {"rotation": lambda t: [-4, -3 * _s(t, 1.8, 0.2), -2 * _s(t, 1.8, 0.25)]},
    }, n=36),
    # stamp: rears back and lifts the right foot, slams it down at 0.8 s (Colossus.STAMP_WINDUP)
    "attack.stamp": _anim(1.2, {
        "body": {"rotation": lambda t: [-10 * _bump(t, 0.5, 0.35) + 12 * _bump(t, 0.85, 0.2), 0, 0],
                 "position": lambda t: [0, 2 * _bump(t, 0.5, 0.35) - 2 * _bump(t, 0.85, 0.15), 0]},
        "leg_r": {"rotation": lambda t: [50 * _bump(t, 0.5, 0.3), 0, 0]},
        # GeckoLib turns z the other way on these bones: arm_r spreads with -z, arm_l with +z
        "arm_r": {"rotation": lambda t: [45 * _bump(t, 0.5, 0.35), 0, -25 * _bump(t, 0.5, 0.35)]},
        "arm_l": {"rotation": lambda t: [45 * _bump(t, 0.5, 0.35), 0, 25 * _bump(t, 0.5, 0.35)]},
        "head": {"rotation": lambda t: [15 * _bump(t, 0.5, 0.35) - 10 * _bump(t, 0.85, 0.2), 0, 0]},
    }),
    # throw: the right arm winds up behind and over the shoulder, then hurls forward
    "attack.throw": _anim(1.0, {
        "arm_r": {"rotation": lambda t: [-130 * _bump(t, 0.35, 0.3) + 70 * _bump(t, 0.6, 0.15), 0, 10 * _bump(t, 0.35, 0.3)]},
        "body": {"rotation": lambda t: [-6 * _bump(t, 0.35, 0.3) + 10 * _bump(t, 0.6, 0.2), 15 * _bump(t, 0.35, 0.3) - 15 * _bump(t, 0.6, 0.2), 0]},
        "head": {"rotation": lambda t: [5 * _bump(t, 0.6, 0.2), 0, 0]},
    }),
    # roar: head thrown back, jaw wide, arms spread
    "misc.roar": _anim(1.6, {
        "body": {"rotation": lambda t: [-12 * _bump(t, 0.8, 0.7), 0, 0]},
        "head": {"rotation": lambda t: [30 * _bump(t, 0.8, 0.7) + 3 * _s(t, 0.1) * _bump(t, 0.8, 0.5), 0, 0]},
        "jaw": {"rotation": lambda t: [-35 * _bump(t, 0.8, 0.6), 0, 0]},
        "arm_r": {"rotation": lambda t: [-20 * _bump(t, 0.8, 0.7), 0, -45 * _bump(t, 0.8, 0.7)]},
        "arm_l": {"rotation": lambda t: [-20 * _bump(t, 0.8, 0.7), 0, 45 * _bump(t, 0.8, 0.7)]},
    }),
}

# Cleopatra guardian (Teil 13q, user's choice 11.12.2026: a frost mantis, not a golem): a tall, thin praying mantis of
# mirror-bright metal frost. A long neck shield leaning forward, a triangular head with big glowing compound eyes and
# a tellurium crest, scythe arms folded in front, four long spindly legs whose knees rise above the back, a segmented
# abdomen under two mirror wings that fold forward as shields in phase 2. Drawn 1.6 times larger (SpaceRSClient).
VENUS_MOBS += ("cleopatra_guardian",)


def _strut_yz(a, b, w, x, cols, detail=None):
    """A limb in the side plane from point a to point b ((y, z) in pixels) at x: one cube rotated about x."""
    (y0, z0), (y1, z1) = a, b
    n = math.hypot(y1 - y0, z1 - z0)
    cy, cz = (y0 + y1) / 2, (z0 + z1) / 2
    ang = -math.degrees(math.atan2(z1 - z0, y1 - y0))  # GeckoLib turns cubes about x the other way
    return ([x - w / 2, cy - n / 2, cz - w / 2], [w, n, w], cols, detail, [ang, 0, 0])


_MS, _MD = _FS, _FD
MOBS["cleopatra_guardian"] = {
    "body": ([0, 26, 0], None, [
        ([-5, 21, -5], [10, 9, 13], _MS, "mirror"),                               # thorax
        ([-4, 20, -4], [8, 1, 11], _MD, None),
        ([-1, 29, 0], [2, 5, 2], _FC, "frost_crystal", [-25, 0, 0])]),
    "neck": ([0, 29, -3], "body", [
        ([-3, 29, -6], [6, 20, 6], _MS, "mirror"),                                # long neck shield
        ([-4, 29, -7], [8, 4, 8], _MD, None),
        ([-2.5, 41, -7], [5, 6, 1], _MD, "frost_heart"),                          # cold glow under the plates
        ([-0.75, 47, -3], [1.5, 5, 1.5], _FC, "frost_crystal", [-30, 0, 0])], [28, 0, 0]),
    "head": ([0, 49, -3], "neck", [
        ([-5.5, 47, -9.5], [11, 7, 6.5], _MS, "mirror"),                          # triangular head
        ([-3, 43, -10], [6, 4.5, 4.5], _MD, None),                                # mouthparts
        ([-9.5, 49.5, -10], [4.5, 6, 6], _MD, "mantis_eye"),                      # compound eyes on the corners
        ([5, 49.5, -10], [4.5, 6, 6], _MD, "mantis_eye"),
        ([-1, 54, -7], [2, 7, 2], _FC, "frost_crystal", [-35, 0, 0]),             # tellurium crest
        ([-2.5, 53, -5], [1.5, 5, 1.5], _FC, "frost_crystal", [-45, 0, 25]),
        ([1, 53, -5], [1.5, 5, 1.5], _FC, "frost_crystal", [-45, 0, -25])], [-30, 0, 0]),
    **{f"mand_{n}": ([sx * 1.5, 44, -9.5], "head", [([sx * 1.5 - 0.75, 42, -10.5], [1.5, 3, 1.5], _FC, None, [15, 0, sx * -15])])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"ant_{n}": ([sx * 2, 54, -9], "head", [([sx * 2 - 0.3, 54, -27], [0.6, 0.6, 18], _MD, None)], [-14, sx * 20, 0])
       for n, sx in (("l", 1), ("r", -1))},
    # scythe arms, folded: the coxa hangs forward from the shoulder, the femur with its spines rises again, the blade
    # (own bone, it unfolds to strike) folds back down along it
    **{f"arm_{n}": ([sx * 5, 45, -4], "neck", [
        _strut_yz((45, -4), (31, -12), 3.5, sx * 5, _MS, "mirror"),
        ([sx * 5 - 2.25, 29, -14.5], [4.5, 4.5, 4.5], _MD, None),               # joint
        _strut_yz((31, -12), (49, -24), 4.5, sx * 5, _MS, "mirror"),
        *[([sx * 5 - 0.75, 34 + 4 * i, -17 - 2.7 * i], [1.5, 3.5, 1.5], _FC, "frost_crystal", [-55, 0, 0]) for i in range(4)]])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"blade_{n}": ([sx * 5, 49, -24], f"arm_{n}", [
        _strut_yz((49, -24), (32, -19), 3, sx * 5, _FC, "scythe"),
        _strut_yz((32, -19), (28.5, -24), 2, sx * 5, _FC, "scythe")])            # hooked claw
       for n, sx in (("l", 1), ("r", -1))},
    # wings: two long mirror plates lying over the abdomen
    **{f"wing_{n}": ([sx * 1, 30.5, -2], "body", [([0 if sx > 0 else -6.5, 30, -3], [6.5, 1, 33], _MS, "mirror")], [-4, 0, sx * -6])
       for n, sx in (("l", 1), ("r", -1))},
    "abd1": ([0, 26, 7], "body", [([-5.5, 20, 7], [11, 9, 9], _MS, "segments")]),
    "abd2": ([0, 25, 15], "abd1", [([-5, 19.5, 15], [10, 8.5, 9], _MS, "segments")]),
    "abd3": ([0, 24.5, 23], "abd2", [([-4, 20, 23], [8, 7, 8], _MS, "segments")]),
    "abd4": ([0, 24, 30], "abd3", [([-2.5, 21, 30], [5, 5, 6], _MS, "segments"),
                                   ([-2.5, 22, 35], [1, 1, 4], _FC, None, [0, -20, 0]), ([1.5, 22, 35], [1, 1, 4], _FC, None, [0, 20, 0])]),
    # four long legs: up to a knee above the back, then far down and out
    **{f"leg_{side}{i}": ([s * 4.5, 24, z], "body",
                          [_strut((s * 4.5, 24), (s * 15, 36), 1.6, z, _MD),
                           ([s * 15 - 1, 35, z - 1], [2, 2, 2], _MS, None),
                           _strut((s * 15, 36), (s * 23, 0), 1.3, z, _MS),
                           ([s * 23 - 1, 0, z - 1.5], [2, 1, 3], _FC, None)],
                          [0, s * yaw, 0])
       for side, s in (("l", 1), ("r", -1)) for i, (z, yaw) in enumerate(((-1, 35), (5, -40)))},
}
MOB_BOUNDS["cleopatra_guardian"] = (6, 2.5)
_rock = lambda t, length: 4 * _s(t, length)  # the mantis' leaf-like rocking
MOB_ANIMS["cleopatra_guardian"] = {
    # rocks from side to side like a leaf in the wind, breathes with the abdomen, the head snaps round now and then,
    # the antennae twitch, once in a while it cleans a scythe and the wings shiver
    "misc.idle": _anim(6.0, {
        "body": {"rotation": lambda t: [0, 0, _rock(t, 3)], "position": lambda t: [_rock(t, 3) * 0.3, 0, 0]},
        "neck": {"rotation": lambda t: [2 * _b(t, 3), 0, -_rock(t, 3) * 0.6]},
        "head": {"rotation": lambda t: [0, 25 * _bump(t, 1.5, 0.5) - 20 * _bump(t, 4.5, 0.4), 18 * _bump(t, 1.5, 0.5)]},
        "ant_l": {"rotation": lambda t: [5 * _s(t, 1.5) - 20 * _bump(t, 2.6, 0.15), 3 * _s(t, 2), 0]},
        "ant_r": {"rotation": lambda t: [5 * _s(t, 1.5, 0.3) - 20 * _bump(t, 2.9, 0.15), -3 * _s(t, 2), 0]},
        "mand_l": {"rotation": lambda t: [0, 0, -12 * _bump(t, 3.6, 0.3)]}, "mand_r": {"rotation": lambda t: [0, 0, 12 * _bump(t, 3.6, 0.3)]},
        "arm_r": {"rotation": lambda t: [25 * _bump(t, 3.6, 0.6), 0, 0]},     # raises a scythe to the mouth
        "blade_r": {"rotation": lambda t: [-20 * _bump(t, 3.6, 0.5) * (1 + 0.3 * _s(t, 0.25)), 0, 0]},
        "wing_l": {"rotation": lambda t: [2 * abs(_s(t, 0.1)) * _bump(t, 5.2, 0.3), 0, 0]},
        "wing_r": {"rotation": lambda t: [2 * abs(_s(t, 0.1, 0.25)) * _bump(t, 5.2, 0.3), 0, 0]},
        "abd1": {"scale": lambda t: [1 + 0.04 * _b(t, 3), 1 + 0.06 * _b(t, 3), 1]},
        "abd2": {"rotation": lambda t: [-2 * _b(t, 3, 0.1), 2 * _s(t, 6, 0.1), 0]},
        "abd3": {"rotation": lambda t: [-3 * _b(t, 3, 0.2), 3 * _s(t, 6, 0.2), 0]},
        "abd4": {"rotation": lambda t: [-4 * _b(t, 3, 0.3), 4 * _s(t, 6, 0.3), 0]},
    }, n=60),
    # stalking walk: legs in pairs (l0 with r1, r0 with l1), the body sways, the scythes stay folded and ready
    "move.walk": _anim(1.4, {
        # keyframes add to the bones' own rotation (their spread is in the model)
        **{f"leg_{side}{i}": {"rotation": lambda t, sg=sg, ph=ph: [0, 22 * sg * _s(t, 1.4, ph), 14 * sg * max(0, _s(t, 1.4, ph + 0.25))]}
           for side, sg in (("l", 1), ("r", -1)) for i in (0, 1) for ph in [0.5 * ((i + (side == "r")) % 2)]},
        "body": {"rotation": lambda t: [0, 3 * _s(t, 1.4), 2 * _s(t, 0.7)], "position": lambda t: [0, 0.6 * _b(t, 0.7), 0]},
        "neck": {"rotation": lambda t: [-2 * _b(t, 0.7, 0.1), -3 * _s(t, 1.4, 0.1), 0]},
        "abd2": {"rotation": lambda t: [0, 3 * _s(t, 1.4, 0.15), 0]}, "abd3": {"rotation": lambda t: [0, 4 * _s(t, 1.4, 0.25), 0]},
        "abd4": {"rotation": lambda t: [0, 5 * _s(t, 1.4, 0.35), 0]},
    }, n=28),
    # folded up on the crater floor, long legs sunk into the regolith, body down, neck and scythes tucked; a slow breath
    "misc.dormant": _anim(8.0, {
        "body": {"position": lambda t: [0, -17, 0], "rotation": lambda t: [4, 0, 0]},
        "neck": {"rotation": lambda t: [45 + _b(t, 8), 0, 0]},
        "head": {"rotation": lambda t: [-20, 0, 0]},
        "arm_l": {"rotation": lambda t: [-20, 0, 0]}, "arm_r": {"rotation": lambda t: [-20, 0, 0]},
        # legs folded flat beside the body (about their own cross axis, so they stay outside it): front ones forward,
        # hind ones back
        **{f"leg_{side}{i}": {"rotation": lambda t, f=f: [f, 0, 0]} for side in "lr" for i, f in ((0, 75), (1, -75))},
        "abd1": {"scale": lambda t: [1, 1 + 0.04 * _b(t, 8), 1]},
    }, n=8),
    # waking (GuardianEntity.RISE_TICKS = 2 s): unfolds, rears up and spreads scythes and wings in the threat display
    "misc.rise": _anim(2.0, {
        "body": {"position": lambda t: [0, -17 * max(0.0, 1 - t / 1.0), 0]},
        **{f"leg_{side}{i}": {"rotation": lambda t, f=f: [f * max(0.0, 1 - t / 0.8), 0, 0]} for side in "lr" for i, f in ((0, 75), (1, -75))},
        "neck": {"rotation": lambda t: [45 * max(0.0, 1 - t / 0.9) - 25 * _bump(t, 1.5, 0.5), 0, 0]},
        "head": {"rotation": lambda t: [-20 * max(0.0, 1 - t / 0.9) + 10 * _bump(t, 1.5, 0.5), 0, 0]},
        **{f"arm_{n}": {"rotation": lambda t, sx=sx: [-20 * max(0.0, 1 - t / 0.9) - 40 * _bump(t, 1.5, 0.5), 0, sx * 30 * _bump(t, 1.5, 0.5)]}
           for n, sx in (("l", 1), ("r", -1))},
        "blade_l": {"rotation": lambda t: [70 * _bump(t, 1.5, 0.5), 0, 0]}, "blade_r": {"rotation": lambda t: [70 * _bump(t, 1.5, 0.5), 0, 0]},
        "wing_l": {"rotation": lambda t: [40 * _bump(t, 1.5, 0.5), 0, 0]}, "wing_r": {"rotation": lambda t: [40 * _bump(t, 1.5, 0.5), 0, 0]},
    }, n=40),
    # slam: rears up with both scythes high, then hacks them into the ground at 0.8 s (GuardianEntity.SLAM_WINDUP)
    "attack.slam": _anim(1.2, {
        "neck": {"rotation": lambda t: [-25 * _bump(t, 0.5, 0.35) + 30 * _bump(t, 0.85, 0.2), 0, 0]},
        "body": {"rotation": lambda t: [-8 * _bump(t, 0.5, 0.35) + 8 * _bump(t, 0.85, 0.2), 0, 0]},
        "arm_l": {"rotation": lambda t: [-60 * _bump(t, 0.5, 0.35) + 50 * _bump(t, 0.85, 0.2), 0, 0]},
        "arm_r": {"rotation": lambda t: [-60 * _bump(t, 0.5, 0.35) + 50 * _bump(t, 0.85, 0.2), 0, 0]},
        "blade_l": {"rotation": lambda t: [90 * _bump(t, 0.7, 0.4), 0, 0]}, "blade_r": {"rotation": lambda t: [90 * _bump(t, 0.7, 0.4), 0, 0]},
    }),
    # splinters: the wings flare up and buzz, flinging frost shards at 0.5 s
    "attack.wings": _anim(1.0, {
        "wing_l": {"rotation": lambda t: [35 * _bump(t, 0.5, 0.4) + 4 * _s(t, 0.08) * _bump(t, 0.5, 0.3), 0, -15 * _bump(t, 0.5, 0.4)]},
        "wing_r": {"rotation": lambda t: [35 * _bump(t, 0.5, 0.4) + 4 * _s(t, 0.08, 0.25) * _bump(t, 0.5, 0.3), 0, 15 * _bump(t, 0.5, 0.4)]},
        "abd2": {"rotation": lambda t: [8 * _bump(t, 0.5, 0.4), 0, 0]}, "abd3": {"rotation": lambda t: [10 * _bump(t, 0.5, 0.4), 0, 0]},
        "neck": {"rotation": lambda t: [-8 * _bump(t, 0.5, 0.4), 0, 0]},
    }),
    # melee: one scythe whips out and snaps shut
    "attack.strike": _anim(0.6, {
        "arm_r": {"rotation": lambda t: [-50 * _bump(t, 0.15, 0.15) + 40 * _bump(t, 0.3, 0.12), 0, 0]},
        "blade_r": {"rotation": lambda t: [100 * _bump(t, 0.2, 0.15), 0, 0]},
        "neck": {"rotation": lambda t: [10 * _bump(t, 0.3, 0.15), 0, 0]},
    }),
    # threat display (roar): scythes spread high, wings up, abdomen curled up
    "misc.roar": _anim(1.6, {
        "neck": {"rotation": lambda t: [-20 * _bump(t, 0.8, 0.7), 0, 0]},
        **{f"arm_{n}": {"rotation": lambda t, sx=sx: [-45 * _bump(t, 0.8, 0.7), 0, sx * 35 * _bump(t, 0.8, 0.7)]} for n, sx in (("l", 1), ("r", -1))},
        "blade_l": {"rotation": lambda t: [80 * _bump(t, 0.8, 0.6), 0, 0]}, "blade_r": {"rotation": lambda t: [80 * _bump(t, 0.8, 0.6), 0, 0]},
        "wing_l": {"rotation": lambda t: [45 * _bump(t, 0.8, 0.7), 0, -20 * _bump(t, 0.8, 0.7)]},
        "wing_r": {"rotation": lambda t: [45 * _bump(t, 0.8, 0.7), 0, 20 * _bump(t, 0.8, 0.7)]},
        "abd3": {"rotation": lambda t: [15 * _bump(t, 0.8, 0.7), 0, 0]}, "abd4": {"rotation": lambda t: [20 * _bump(t, 0.8, 0.7), 0, 0]},
        "mand_l": {"rotation": lambda t: [0, 0, -20 * _bump(t, 0.8, 0.5)]}, "mand_r": {"rotation": lambda t: [0, 0, 20 * _bump(t, 0.8, 0.5)]},
    }),
    # second controller, phase 2: the wings swing up and forward into two mirror shields before the body, shimmering
    "armor.on": _anim(3.0, {"wing_l": {"rotation": lambda t: [120, -20, -15 + 3 * _b(t, 3)]},
                            "wing_r": {"rotation": lambda t: [120, 20, 15 - 3 * _b(t, 3)]}}, n=12),
}

def _mix(a, b, t):
    """Hex colour between a and b."""
    t = max(0.0, min(1.0, t))
    return "".join(f"{round(int(a[i:i + 2], 16) * (1 - t) + int(b[i:i + 2], 16) * t):02x}" for i in (0, 2, 4))


# Oil chain (06.12.2026): the formed pumpjack and refinery are GeckoLib blocks drawn by their controller. Bedrock
# coordinates (pixels): the controller block is x -8..8, z -8..8, y 0..16; the machine extends to +z (behind it).
# Machine style (user's wish 06.12.2026, after SQ-Nuclear and Immersive Engineering; see skill spacers-style):
# dark gunmetal body in clean bevelled plates with rivets and no grain, round parts as stepped cross profiles, steel
# pipes with copper flanges, safety yellow only on moving parts, railings and hazard edges, grated decks, and light
# only from screens, LEDs and fire.
MACHINES = ("pumpjack", "refinery", "seismic_station", "geothermal_generator", "gantry")
GUN = ("3d434b", "5a616b", "2a2e34")
STEEL = ("7d858f", "a2a9b2", "5a6169")
CHROME = ("b7bcc2", "dfe3e6", "8a8f95")
YELLOW = ("d9a23a", "f0c45e", "9c6f1f")
COPPER = ("b0663a", "d08850", "7a4426")
WEIGHT = ("a8372d", "c9493c", "74241d")
GRATE = ("2a2e34", "4a5059", "1d2026")
DARK = ("2f3338", "3e434a", "23262a")


def _round(axis, centre, w, start, length, cols, detail=None):
    """Cylinder along axis "x", "y" or "z" as a stepped cross of two or three boxes (a pixel-art circle).
    centre: the other two coordinates in x, y, z order; start and length along the axis."""
    a, b = round(w * 0.2), round(w * 0.07)
    out = []
    for p, q in ((w, w - 2 * a), (w - 2 * a, w)) + (((w - 2 * b, w - 2 * b),) if b else ()):
        c0, c1 = centre[0] - p / 2, centre[1] - q / 2
        o, s = {"x": ([start, c0, c1], [length, p, q]), "y": ([c0, start, c1], [p, length, q]),
                "z": ([c0, c1, start], [p, q, length])}[axis]
        out.append((o, s, cols, detail))
    return out


def _pipe(axis, centre, w, start, length):
    """Steel pipe with a copper flange at both ends."""
    out = _round(axis, centre, w, start, length, STEEL) if w >= 4 else [
        ({"x": [start, centre[0] - w / 2, centre[1] - w / 2], "y": [centre[0] - w / 2, start, centre[1] - w / 2],
          "z": [centre[0] - w / 2, centre[1] - w / 2, start]}[axis],
         {"x": [length, w, w], "y": [w, length, w], "z": [w, w, length]}[axis], STEEL, None)]
    for at in (start, start + length - 1):
        out += _round(axis, centre, w + 2, at, 1, COPPER) if w + 2 >= 4 else []
    return out


def _railing(x0, z0, x1, z1, y, cols=YELLOW):
    """Safety railing around a platform edge from (x0, z0) to (x1, z1) at deck height y: corner posts, top and mid rail."""
    out = [([x, y, z], [1, 5, 1], cols, None) for x in (x0, x1 - 1) for z in (z0, z1 - 1)]
    for ry in (y + 2, y + 4):
        out += [([x0, ry, z0], [x1 - x0, 1, 1], cols, None), ([x0, ry, z0], [1, 1, z1 - z0], cols, None),
                ([x1 - 1, ry, z0], [1, 1, z1 - z0], cols, None)]
    return out


LEG = -10  # samson post legs lean in by this many degrees
MOBS["pumpjack"] = {
    "base": ([0, 0, 0], None, [
        ([-24, 0, -8], [48, 10, 48], GUN, None),                                     # housing
        ([-21, 2, -9], [10, 7, 1], DARK, "socket_energy"),                            # energy port
        ([-6, 2, -9], [12, 7, 1], DARK, "screen"),                                    # controller panel
        ([11, 2, -9], [10, 7, 1], DARK, "socket_oil"),                                # oil port
        ([-24, 10, -8], [3, 3, 48], GUN, None),                                      # skid
        ([21, 10, -8], [3, 3, 48], GUN, None),
        ([-21, 10, -8], [42, 3, 3], YELLOW, "stripes"),
        ([-21, 10, 37], [42, 3, 3], GUN, None),
        ([-21, 10, -5], [42, 1, 42], GRATE, "grate"),                                # deck
        *_round("y", (0, -4.5), 7, 11, 2, STEEL),                                    # wellhead
        ([-1.5, 13, -6], [3, 7, 3], STEEL, None),
        ([1.5, 15, -5.5], [5, 2, 2], STEEL, None),
        ([6.5, 14.5, -6], [1, 3, 3], COPPER, None),
        ([-5.5, 14.5, -6.5], [1, 4, 4], WEIGHT, None),                               # valve wheel
        ([-2, 20, -6.5], [4, 2, 4], CHROME, None),                                   # stuffing box
        ([-6.5, 12, 11], [2, 34, 3], STEEL, None, [LEG, 0, 0]),                      # samson post
        ([-6.5, 12, 18], [2, 34, 3], STEEL, None, [-LEG, 0, 0]),
        ([4.5, 12, 11], [2, 34, 3], STEEL, None, [LEG, 0, 0]),
        ([4.5, 12, 18], [2, 34, 3], STEEL, None, [-LEG, 0, 0]),
        ([-4, 24, 11], [8, 2, 2], GUN, None),                                        # braces
        ([-4, 24, 20], [8, 2, 2], GUN, None),
        ([-6, 45, 13], [12, 3, 6], STEEL, None),                                     # saddle bearing
        *_round("x", (48, 16), 5, -7, 14, STEEL),
        ([-6, 12, 24], [12, 14, 12], GUN, "vents"),                                   # gearbox
        ([-5, 26, 25], [10, 4, 10], GUN, None),
        *_round("x", (28, 30), 4, -12, 24, CHROME),                                  # crank shaft
        *_round("z", (0, 17), 8, 36, 4, GUN, "vents")]),                            # motor
    "beam": ([0, 48, 16], "base", [
        ([-2.5, 47, -4], [5, 1, 42], YELLOW, None),                                  # walking beam (I-beam)
        ([-1, 48, -4], [2, 4, 42], YELLOW, None),
        ([-2.5, 52, -4], [5, 1, 42], YELLOW, None),
        ([-14, 46, 32], [28, 3, 4], YELLOW, "stripes")]),                            # equalizer
    "pitman": ([0, 47.5, 34], "beam", [
        ([11.5, 28, 33], [2, 20, 2], STEEL, None),                                   # pitman arms
        ([-13.5, 28, 33], [2, 20, 2], STEEL, None)]),
    "head": ([0, 50, -4.5], "beam", [
        ([-3, 38, -4], [6, 16, 5], YELLOW, None),                                    # horsehead
        ([-3, 40, -5], [6, 12, 1], YELLOW, None),
        ([-3, 43, -6], [6, 6, 1], YELLOW, None),
        ([-2, 23, -5], [1, 15, 1], STEEL, None),                                     # bridle
        ([1, 23, -5], [1, 15, 1], STEEL, None),
        ([-2.5, 22, -5.5], [5, 1, 2], STEEL, None),                                  # carrier bar
        ([-0.5, 14, -5], [1, 8, 1], CHROME, None)]),                                 # polished rod
    "crank": ([0, 28, 30], "base", [
        ([8, 25, 19], [2, 6, 15], STEEL, None),                                      # crank arms
        ([-10, 25, 19], [2, 6, 15], STEEL, None),
        ([10, 27, 33], [1.5, 2, 2], CHROME, None),                                   # crank pins
        ([-11.5, 27, 33], [1.5, 2, 2], CHROME, None),
        ([7, 23, 19], [4, 10, 7], WEIGHT, "stripes"),                                # counterweights
        ([-11, 23, 19], [4, 10, 7], WEIGHT, "stripes")]),
}
MOBS["refinery"] = {
    "base": ([0, 0, 0], None, [
        ([-24, 0, -8], [48, 12, 48], GUN, None),                                     # housing
        ([-21, 3, -9], [10, 7, 1], DARK, "socket_energy"),                            # energy port
        ([-6, 3, -9], [12, 7, 1], DARK, "screen"),                                    # controller panel
        ([11, 3, -9], [10, 7, 1], DARK, "socket_fuel"),                               # kerosene port
        ([-5, 3, 40], [10, 7, 1], DARK, "socket_oil"),                                # oil port at the back
        ([-23, 12, -7], [46, 1, 15], GRATE, "grate"),                                # front deck
        *_railing(-23, -7, 23, 8, 13),
        ([16, 13, -4], [6, 8, 3], DARK, "screen"),                                    # control cabinet
        ([-23, 12, 9], [17, 18, 14], GUN, "fire"),                                   # fired heater
        *_round("y", (-14.5, 16), 4, 30, 10, GUN, "stripes"),                        # heater stack
        *_round("z", (15, 20), 14, 9, 30, STEEL, "bands"),                           # crude tank
        ([8, 12, 12], [14, 2, 3], GUN, None),                                        # tank saddles
        ([8, 12, 33], [14, 2, 3], GUN, None),
        *_round("y", (0, 32), 14, 12, 52, GUN, "rings"),                             # distillation column
        *_round("y", (0, 32), 10, 64, 3, STEEL),
        ([-1.5, 67, 30.5], [3, 3, 3], STEEL, None),
        ([-2, 12, 24], [4, 52, 1], STEEL, "ladder"),
        ([-10, 40, 22], [20, 1, 18], GRATE, "grate"),                                # platforms
        *_railing(-10, 22, 10, 40, 41),
        ([-10, 54, 22], [20, 1, 18], GRATE, "grate"),
        *_railing(-10, 22, 10, 40, 55),
        *_pipe("x", (24, 16), 2, -6, 4),                                             # heater to column
        *_pipe("z", (-2, 24), 2, 15, 10),
        *_pipe("z", (19, 4), 2, -4, 5),                                              # tank to kerosene port
        *_pipe("x", (58, 34.5), 2, -18, 11),                                         # vapour line to the flare
        ([-21, 12, 33], [3, 52, 3], STEEL, "stripes")]),                             # flare stack
    "flame": ([-19.5, 64, 34.5], "base", [([-21, 64, 33], [3, 6, 3], ("ff9a3a", "ffe08a", "ff6a2a"), "flame")]),
}
MOBS["seismic_station"] = {  # a thumper: a weight dropped in a tower, the blows read by geophones (06.12.2026)
    "base": ([0, 0, 0], None, [
        ([-24, 0, -8], [48, 10, 48], GUN, None),                                     # housing
        ([-21, 2, -9], [10, 7, 1], DARK, "socket_energy"),                            # energy port
        ([-6, 2, -9], [12, 7, 1], DARK, "screen"),                                    # controller panel
        ([11, 2, -9], [10, 7, 1], GUN, "vents"),
        ([-24, 10, -8], [3, 3, 48], GUN, None),                                      # skid
        ([21, 10, -8], [3, 3, 48], GUN, None),
        ([-21, 10, -8], [42, 3, 3], YELLOW, "stripes"),
        ([-21, 10, 37], [42, 3, 3], GUN, None),
        ([-21, 10, -5], [42, 1, 42], GRATE, "grate"),                                # deck
        ([-6, 11, 10], [12, 2, 12], STEEL, None),                                    # strike plate
        ([-4, 13, 12], [8, 1, 8], CHROME, None),
        ([-8, 11, 8], [2, 36, 2], STEEL, None),                                      # tower posts
        ([6, 11, 8], [2, 36, 2], STEEL, None),
        ([-8, 11, 22], [2, 36, 2], STEEL, None),
        ([6, 11, 22], [2, 36, 2], STEEL, None),
        ([-6, 28, 8], [12, 1, 1], GUN, None),                                        # braces
        ([-6, 28, 23], [12, 1, 1], GUN, None),
        ([-8, 28, 10], [1, 1, 12], GUN, None),
        ([7, 28, 10], [1, 1, 12], GUN, None),
        ([-9, 47, 7], [18, 3, 18], GUN, None),                                       # top plate
        ([-2.5, 50, 14], [5, 4, 4], STEEL, None),                                    # pulley block
        *_round("x", (52, 16), 6, -1.5, 3, CHROME),                                  # pulley
        ([-7, 18, 22], [3, 10, 3], STEEL, None),                                     # winch
        *_round("x", (16, 32), 8, -5, 10, GUN, "vents"),                             # winch motor
        *_pipe("y", (-5.5, 23.5), 1, 28, 18),                                        # winch rope up the post
        ([-22, 11, 25], [12, 15, 10], GUN, None),                                    # recorder cabinet
        ([-20, 15, 24], [8, 8, 1], DARK, "seismo"),
        *_round("x", (16, 31), 8, 11, 8, COPPER),                                    # geophone cable reel
        ([10, 11, 27], [1, 10, 8], GUN, None),
        ([19, 11, 27], [1, 10, 8], GUN, None),
        ([13, 11, 0], [2, 3, 2], YELLOW, None),                                      # geophones on the deck
        ([17, 11, 0], [2, 3, 2], YELLOW, None),
        ([13, 11, 4], [2, 3, 2], YELLOW, None),
        ([18, 11, 37], [1, 22, 1], STEEL, None),                                     # antenna
        ([17.5, 33, 36.5], [2, 2, 2], WEIGHT, "led")]),
    "weight": ([0, 14, 16], "base", [
        ([-4, 14, 12], [8, 9, 8], YELLOW, "stripes"),                                # drop weight
        ([-5, 21, 11], [10, 2, 10], STEEL, None),                                    # guide collar
        ([-1, 23, 15], [2, 2, 2], CHROME, None)]),                                   # hook
    "cable": ([0, 52, 16], "base", [([-0.5, 25, 15.5], [1, 27, 1], CHROME, None)]),
}
MOBS["geothermal_generator"] = {  # Teil 13zk: a probe in the lava, a copper heat exchanger, an upright turbine in an open cage
    "base": ([0, 0, 0], None, [
        ([-24, 0, -8], [48, 10, 48], GUN, None),                                     # housing
        ([-21, 2, -9], [10, 7, 1], DARK, "socket_energy"),                            # energy port
        ([-6, 2, -9], [12, 7, 1], DARK, "screen"),                                    # controller panel
        ([11, 2, -9], [10, 7, 1], GUN, "vents"),
        ([-24, 10, -8], [3, 3, 48], GUN, None),                                      # skid
        ([21, 10, -8], [3, 3, 48], GUN, None),
        ([-21, 10, -8], [42, 3, 3], YELLOW, "stripes"),
        ([-21, 10, 37], [42, 3, 3], GUN, None),
        ([-21, 10, -5], [42, 1, 42], GRATE, "grate"),                                # deck
        *_round("y", (0, 16), 20, 11, 3, STEEL),                                     # exchanger: foot, hot copper coils, head
        *_round("y", (0, 16), 16, 14, 20, COPPER, "coils"),
        *_round("y", (0, 16), 20, 34, 3, STEEL),
        *[([x, 11, z], [2, 29, 2], STEEL, None) for x in (-13, 11) for z in (3, 27)],  # posts carrying the turbine
        *_round("y", (0, 16), 28, 40, 3, GUN, "stripes"),                            # cage: floor, bars, lid
        *[([x, 43, z], [1, 14, 1], STEEL, None) for x, z in ((-13, 11), (-13, 20), (12, 11), (12, 20), (-5, 3), (4, 3), (-5, 28), (4, 28))],
        *_round("y", (0, 16), 28, 57, 2, GUN),
        *_round("y", (0, 16), 12, 59, 3, STEEL),                                     # exhaust
        ([-1, 62, 15], [2, 2, 2], WEIGHT, "led"),
        *_pipe("y", (-17, 13), 4, 11, 31),                                           # steam risers into the cage floor
        *_pipe("y", (17, 13), 4, 11, 31),
        *_pipe("x", (25, 13), 2, -15, 7), *_pipe("x", (25, 13), 2, 8, 7),            # from the exchanger
        ([-22, 11, 24], [8, 22, 13], GUN, "vents"),                                  # condenser with its fan box
        ([-21, 33, 25], [6, 2, 11], STEEL, "grate"),
        *_round("x", (16, 31), 9, 9, 12, STEEL, "bands"),                            # feed water tank
        ([10, 11, 27], [2, 3, 8], GUN, None), ([18, 11, 27], [2, 3, 8], GUN, None)]),
    "rotor": ([0, 50, 16], "base", [
        *_round("y", (0, 16), 6, 43, 14, CHROME),                                    # shaft
        ([-11, 45, 15], [22, 9, 2], YELLOW, "stripes"), ([-1, 45, 5], [2, 9, 22], YELLOW, "stripes"),  # eight blades
        ([-11, 45, 15], [22, 9, 2], YELLOW, None, [0, 45, 0]), ([-1, 45, 5], [2, 9, 22], YELLOW, None, [0, 45, 0])]),
    "rod": ([0, 0, 16], "base", [([-1.5, -16, 14.5], [3, 16, 3], CHROME, None)]),     # stretched down to the lava (GeothermalRenderer)
    "tip": ([0, 0, 16], "base", [([-5, -6, 11], [10, 6, 10], COPPER, "coils"), ([-3, -9, 13], [6, 3, 6], COPPER, "coils")]),
}
MOB_FOLDER.update({"pumpjack": "block", "refinery": "block", "seismic_station": "block", "geothermal_generator": "block"})
# Teil 15b: only the moving parts of these ship blocks are GeckoLib, the rest is their block model (ship_blocks())
MACHINES += ("jump_drive", "cockpit")
MOBS["jump_drive"] = {
    "ring_a": ([0, 8, 0], None, [  # horizontal coil ring
        ([-4.5, 7.25, -4.5], [9, 1.5, 1.5], COPPER, None), ([-4.5, 7.25, 3], [9, 1.5, 1.5], COPPER, None),
        ([-4.5, 7.25, -3], [1.5, 1.5, 6], COPPER, None), ([3, 7.25, -3], [1.5, 1.5, 6], COPPER, None)]),
    "ring_b": ([0, 8, 0], None, [  # upright coil ring inside it
        ([-3.5, 4, -0.5], [7, 1, 1], COPPER, None), ([-3.5, 11, -0.5], [7, 1, 1], COPPER, None),
        ([-3.5, 5, -0.5], [1, 6, 1], COPPER, None), ([2.5, 5, -0.5], [1, 6, 1], COPPER, None)]),
}
MOB_ANIMS["jump_drive"] = {"spin": (4.0, {
    "ring_a": {"rotation": {"0.0": [0, 0, 0], "2.0": [0, 180, 0], "4.0": [0, 360, 0]}},
    "ring_b": {"rotation": {"0.0": [0, 0, 0], "1.0": [0, -180, 0], "2.0": [0, -360, 0], "3.0": [0, -540, 0], "4.0": [0, -720, 0]}}})}
MOB_BOUNDS["jump_drive"] = (1.5, 0.5)
SKY, GROUND = ("5fb4e6", "8fd0f5", "3a7fae"), ("8a5a32", "a87444", "5e3c20")
MOBS["cockpit"] = {  # artificial horizon on the desk: ball (sky over ground) in a copper gimbal, 4.5 px behind the console front
    "gimbal": ([0, 10.5, -4.5], None, [
        ([-2.5, 10.25, -4.75], [0.5, 0.5, 0.5], COPPER, None), ([2, 10.25, -4.75], [0.5, 0.5, 0.5], COPPER, None),
        ([-2.5, 8, -4.75], [0.5, 5, 0.5], COPPER, None), ([2, 8, -4.75], [0.5, 5, 0.5], COPPER, None),
        ([-2.5, 12.5, -4.75], [5, 0.5, 0.5], COPPER, None), ([-2.5, 8, -4.75], [5, 0.5, 0.5], COPPER, None)]),
    "ball": ([0, 10.5, -4.5], "gimbal", [
        ([-1.5, 10.5, -6], [3, 1.5, 3], SKY, "core_light"), ([-1.5, 9, -6], [3, 1.5, 3], GROUND, "core_light")]),
}
MOB_ANIMS["cockpit"] = {"spin": (6.0, {
    "gimbal": {"rotation": {"0.0": [0, 0, 0], "3.0": [0, 180, 0], "6.0": [0, 360, 0]}},
    "ball": {"rotation": {"0.0": [0, 0, 0], "1.5": [20, 0, 0], "3.0": [0, 0, 0], "4.5": [-20, 0, 0], "6.0": [0, 0, 0]}}})}
MOB_BOUNDS["cockpit"] = (1, 0.5)
MOB_FOLDER.update({"jump_drive": "block", "cockpit": "block"})
# Teil 13zz14: the wheel over the dead geyser of Triton's winter camp, hung from a gallows: eight vanes in a rim, one of them mended with a board
MACHINES += ("geyser_wheel",)
_VANE, _RIM, _BOARD = ("b9c2cc", "e4eaf0", "76808c"), ("b03a30", "d8685c", "6e201a"), ("8a6440", "b08a5c", "5a3e26")
MOBS["geyser_wheel"] = {"wheel": ([0, 8, 0], None, [
    *_round("y", (0, 0), 9, 2, 12, ("5a626c", "848e9a", "343a42")), ([-3, 13, -3], [6, 4, 6], ("5a626c", "848e9a", "343a42"), None),
    *[([24 * math.cos(math.radians(a)) - 20, 7, -24 * math.sin(math.radians(a)) - 5.5], [40, 1.6, 11], _BOARD if a == 135 else _VANE, None, [24, a, 0]) for a in range(0, 360, 45)],
    *[([44 * math.cos(math.radians(a)) - 1.2, 6, -44 * math.sin(math.radians(a)) - 9], [2.4, 4, 18], _RIM, None, [0, a, 0]) for a in [22.5 * i for i in range(16)]],
])}
MOB_ANIMS["geyser_wheel"] = {"spin": (1.5, {"wheel": {"rotation": {"0.0": [0, 0, 0], "0.75": [0, 180, 0], "1.5": [0, 360, 0]}}}), "still": (4.0, {"wheel": {"rotation": {"0.0": [0, 0, 0], "4.0": [0, 0, 0]}}})}
MOB_BOUNDS["geyser_wheel"] = (7, 0.5)
MOB_FOLDER["geyser_wheel"] = "block"

def _pumpjack_linkage(t, length=3.0):
    """Beam and pitman angles (GeckoLib x rotation, degrees) for crank angle -360 t/length, solved as a four-bar
    linkage so the pitman arms stay on the crank pins. Points are (y, z) in model pixels; rotation value a turns
    (dy, dz) into (dy cos a + dz sin a, -dy sin a + dz cos a), as GeckoLib does (checked in the preview)."""
    def turn(v, a):
        c, s_ = math.cos(math.radians(a)), math.sin(math.radians(a))
        return (v[0] * c + v[1] * s_, -v[0] * s_ + v[1] * c)
    beam_pivot, beam_pin, shaft, pin, rod = (48, 16), (-0.5, 18), (28, 30), (0, 4), 19.5
    crank = -360 * t / length
    p = tuple(a + b for a, b in zip(shaft, turn(pin, crank)))
    gap = lambda a: math.dist(tuple(x + y for x, y in zip(beam_pivot, turn(beam_pin, a))), p) - rod
    lo, hi = -40.0, 40.0  # the gap grows with the rotation value (the beam end rises): bisect
    for _ in range(50):
        mid = (lo + hi) / 2
        lo, hi = (lo, mid) if gap(mid) > 0 else (mid, hi)
    beam = (lo + hi) / 2
    e = tuple(x + y for x, y in zip(beam_pivot, turn(beam_pin, beam)))
    d = (p[0] - e[0], p[1] - e[1])
    absolute = math.degrees(math.atan2(d[1], -d[0]))  # turns the hanging arm (-rod, 0) onto d
    assert abs(math.dist(turn((-rod, 0), absolute), (0, 0)) - rod) < 1e-6 and math.dist(turn((-rod, 0), absolute), d) < 1e-3
    return beam, crank, absolute - beam


MOB_ANIMS["pumpjack"] = {"run": _anim(3.0, {
    "beam": {"rotation": lambda t: [_pumpjack_linkage(t)[0], 0, 0]},
    "head": {"rotation": lambda t: [-_pumpjack_linkage(t)[0], 0, 0]},
    "pitman": {"rotation": lambda t: [_pumpjack_linkage(t)[2], 0, 0]},
    "crank": {"rotation": lambda t: [_pumpjack_linkage(t)[1], 0, 0]}}, n=24)}
MOB_ANIMS["refinery"] = {"run": (0.8, {
    "flame": {"scale": {"0.0": [1, 1, 1], "0.2": [1.3, 1.6, 1.3], "0.4": [0.9, 1.1, 0.9], "0.6": [1.2, 1.8, 1.2], "0.8": [1, 1, 1]}}})}
MOB_ANIMS["seismic_station"] = {"run": (2.0, {  # slow winch up 18 px, a fast drop, a small bounce
    "weight": {"position": {"0.0": [0, 0, 0], "1.4": [0, 18, 0], "1.6": [0, 18, 0], "1.72": [0, 0, 0], "1.8": [0, 1, 0], "1.88": [0, 0, 0], "2.0": [0, 0, 0]}},
    "cable": {"scale": {"0.0": [1, 1, 1], "1.4": [1, 0.33, 1], "1.6": [1, 0.33, 1], "1.72": [1, 1, 1], "1.8": [1, 0.96, 1], "1.88": [1, 1, 1], "2.0": [1, 1, 1]}}})}
MOB_ANIMS["geothermal_generator"] = {"run": (1.6, {
    "rotor": {"rotation": {"0.0": [0, 0, 0], "0.8": [0, 180, 0], "1.6": [0, 360, 0]}}})}
MOB_BOUNDS.update({"pumpjack": (5, 1.5), "refinery": (5, 2), "seismic_station": (5, 1.5), "geothermal_generator": (7, 1)})


# Shipyard gantry (Teil 15c, 07.12.2026): the moving parts drawn by the gantry controller. Every bone is modelled
# around its own origin and moved by the renderer: a bogie stands on a rail (origin = rail top centre, rail along z),
# the leg truss starts at its foot plate (y 14); the trolley rides on the bridge (origin = top of the beam), the arm
# hangs below the beam with the welding torch. The bridge itself is a row of gantry_truss block models.
def _bogie():
    return [
        *_round("x", (3, -9), 6, -3, 6, DARK),                                       # wheels on the rail head
        *_round("x", (3, 9), 6, -3, 6, DARK),
        ([-7, 2, -14], [3, 7, 28], YELLOW, "stripes"),                               # side frames
        ([4, 2, -14], [3, 7, 28], YELLOW, "stripes"),
        ([-7, 9, -14], [14, 2, 28], YELLOW, None),                                   # deck
        ([-8, 11, -8], [16, 3, 16], GUN, None),                                      # foot plate of the leg
        ([7, 3, -6], [4, 7, 10], GUN, "vents"),                                      # travel motor
        ([-3, 4, -16], [6, 4, 2], WEIGHT, None),                                     # buffers
        ([-3, 4, 14], [6, 4, 2], WEIGHT, None),
        ([4, 11, 10], [2, 2, 2], WEIGHT, "led")]                                     # warning light


MOBS["gantry"] = {
    "bogie_a": ([0, 0, 0], None, _bogie()),
    "bogie_b": ([0, 0, 0], None, _bogie()),
    "trolley": ([0, 0, 0], None, [
        ([-10, 0, -9], [20, 3, 18], YELLOW, "stripes"),                              # carriage frame on the beam
        ([-8, 3, -7], [16, 8, 14], GUN, "vents"),                                    # hoist housing
        ([-4, 4, -8], [8, 5, 1], DARK, "screen"),
        *_round("x", (14, 0), 6, -6, 12, STEEL),                                     # winch drum
        ([-7, 11, -1], [1, 6, 2], GUN, None),                                        # drum bearings
        ([6, 11, -1], [1, 6, 2], GUN, None),
        ([6, 11, 4], [2, 2, 2], WEIGHT, "led")]),
    "arm": ([0, -16, 0], "trolley", [
        *_round("y", (0, 0), 6, -28, 12, STEEL),                                     # telescopic arm
        ([-4, -30, -4], [8, 2, 8], COPPER, None)]),                                  # collar
    "rod": ([0, -28, 0], "arm", [*_round("y", (0, 0), 4, -40, 12, CHROME)]),         # inner tube, stretched down to the ship
    "torch": ([0, -40, 0], "arm", [
        ([-3, -46, -3], [6, 6, 6], GUN, None),                                       # welding head
        ([-1, -50, -1], [2, 4, 2], COPPER, None),                                    # nozzle
        ([-1, -51, -1], [2, 1, 2], ("ffffff", "ffffff", "bff0ff"), "flame")]),       # arc
}
MOB_FOLDER["gantry"] = "block"
MOB_ANIMS["gantry"] = {"run": (1.2, {  # the torch traces a seam while welding
    "torch": {"rotation": {"0.0": [0, 0, -18], "0.6": [0, 0, 18], "1.2": [0, 0, -18]}},
    "arm": {"position": {"0.0": [0, 0, 0], "0.3": [0, -2, 0], "0.6": [0, 0, 0], "0.9": [0, -2, 0], "1.2": [0, 0, 0]}}})}
MOB_BOUNDS["gantry"] = (4, 1)

H2_TANK = ("b7bcc2", "dfe3e6", "8a8f95")
O2_TANK = ("e4e7ec", "f6f7f9", "b9bec7")
MOBS["electrolyzer"] = {  # 3x3x3: water cell behind the four glass blocks, gas tanks in the corners (12.12.2026)
    "base": ([0, 0, 0], None, [
        ([-24, 0, -8], [48, 16, 48], GUN, None),                                     # housing
        ([-21, 4, -9], [10, 7, 1], DARK, "socket_energy"),                            # energy port
        ([-6, 4, -9], [12, 7, 1], DARK, "screen"),                                    # controller panel
        ([11, 4, -9], [10, 7, 1], DARK, "socket_fuel"),                               # hydrogen port
        ([-5, 4, 40], [10, 7, 1], DARK, "socket_oxygen"),                             # oxygen port at the back
        ([-25, 3, 10], [1, 10, 12], GUN, "vents"),
        ([24, 3, 10], [1, 10, 12], GUN, "vents"),
        ([-5, 16, 10], [2, 14, 12], COPPER, None),                                   # anode
        ([3, 16, 10], [2, 14, 12], CHROME, None),                                    # cathode
        ([-0.5, 16, 9], [1, 15, 14], ("c9ced6", "e4e7ec", "9aa1ac"), None),          # membrane
        ([-22, 16, -6], [12, 12, 12], GUN, "vents"),                                 # rectifier
        ([-21, 28, -5], [10, 1, 10], DARK, None),
        *_round("y", (-18.5, -1.5), 4, 29, 5, COPPER),                               # transformer coil
        ([-13, 28, -2], [2, 10, 2], COPPER, None),                                   # busbar to the anode
        ([-13, 36, -2], [2, 2, 14], COPPER, None),
        ([-13, 36, 12], [8, 2, 2], COPPER, None),
        *_round("y", (16, 0), 12, 16, 26, H2_TANK, "bands"),                         # hydrogen tanks
        *_round("y", (16, 32), 12, 16, 26, H2_TANK, "bands"),
        *_round("y", (-16, 32), 12, 16, 26, O2_TANK, "bands"),                       # oxygen tank
        *_round("y", (16, 0), 8, 42, 2, STEEL),
        *_round("y", (16, 32), 8, 42, 2, STEEL),
        *_round("y", (-16, 32), 8, 42, 2, STEEL),
        ([-8, 32, -8], [16, 4, 48], GUN, None),                                      # lid over the cell
        ([-24, 32, 8], [48, 4, 16], GUN, None),
        ([-7, 36, 9], [14, 3, 14], STEEL, None),                                     # cell head
        *_pipe("y", (0, 16), 4, 39, 6),                                              # water inlet
        ([-4, 45, 12], [8, 1, 8], DARK, "socket_water"),
        *_pipe("x", (38, 16), 2, 7, 6),                                              # hydrogen off the cathode side
        *_pipe("z", (12, 38), 2, 0, 32),
        *_pipe("x", (38, 16), 2, -13, 6),                                            # oxygen off the anode side
        *_pipe("z", (-12, 38), 2, 16, 16),
        ([-8, 16, -8], [1, 16, 1], STEEL, None),                                     # glass frame posts
        ([7, 16, -8], [1, 16, 1], STEEL, None),
        ([-8, 16, 39], [1, 16, 1], STEEL, None),
        ([7, 16, 39], [1, 16, 1], STEEL, None),
        ([-24, 16, 8], [1, 16, 1], STEEL, None),
        ([-24, 16, 23], [1, 16, 1], STEEL, None),
        ([23, 16, 8], [1, 16, 1], STEEL, None),
        ([23, 16, 23], [1, 16, 1], STEEL, None),
        ([5, 32, -8.5], [2, 2, 1], WEIGHT, "led")]),                                 # running light
    "water": ([0, 16, 0], "base", [
        ([-7.5, 16, -7.5], [15, 15.5, 47], ("3a78c9", "7bb4ee", "2a5c9e"), "water"),
        ([-23.5, 16, 8.5], [16, 15.5, 15], ("3a78c9", "7bb4ee", "2a5c9e"), "water"),
        ([7.5, 16, 8.5], [16, 15.5, 15], ("3a78c9", "7bb4ee", "2a5c9e"), "water")]),
    "bubbles": ([0, 16, 0], "water", [
        ([x, y, z], [1, 1, 1], ("e8f4ff", "ffffff", "c7dcff"), "bubble")
        for x, zs in ((-2.5, (11, 15, 19)), (1.5, (10.5, 13, 15.5, 18, 20.5))) for z in zs for y in (17, 21, 25)
        if not (x < 0 and y == 21 and z == 15)]),
}
MACHINES += ("electrolyzer",)
MOB_FOLDER["electrolyzer"] = "block"
MOB_ANIMS["electrolyzer"] = {"run": (0.5, {  # the bubbles rise one 4 px step, then the stream repeats
    "bubbles": {"position": {"0.0": [0, 0, 0], "0.5": [0, 4, 0]}}})}
MOB_BOUNDS["electrolyzer"] = (4, 1.5)


def oil():
    """Oil chain blocks, fluids and buckets (06.12.2026)."""
    rock("oil_sand", "4a3b2c", 10, 77, ("2a221a", "1a1512", "6b5843"))
    p = Tex().panel()  # oil port
    p.rect(8, 8, 23, 23, EDGE).rect(9, 9, 22, 22, "4a3524").rect(11, 11, 20, 20, DEEP).rect(13, 13, 18, 18, "141110")
    p.rect(15, 15, 16, 16, "3a2c20")
    p.save("block/oil_port")
    for name, icon in (("pumpjack", "4a3524"), ("refinery", FUEL), ("seismic_station", GREEN), ("geothermal_generator", ORANGE)):
        f = Tex().panel()  # controller front (shown until the machine is complete): screen with a symbol, red light
        f.rect(5, 5, 26, 20, RECESS).rect(6, 6, 25, 19, DEEP)
        if name == "pumpjack":  # nodding beam over a well
            f.rect(9, 9, 22, 10, AMBER).rect(15, 11, 16, 18, AMBER).rect(9, 11, 10, 17, "7a5a3a")
        elif name == "refinery":  # column with a flame
            f.rect(14, 9, 17, 18, "d8dce0").rect(20, 12, 21, 18, "8f959c").rect(20, 9, 21, 11, ORANGE)
        elif name == "geothermal_generator":  # probe in the lava
            f.rect(14, 8, 17, 15, "d8dce0").rect(7, 15, 24, 18, icon)
            for x in range(7, 25, 6):
                f.rect(x, 14, x + 2, 14, "f0a04a")
        else:  # seismograph trace with one spike
            for x in range(8, 24):
                f.px(x, 14 if x % 2 else 15, icon)
            f.rect(15, 8, 15, 18, icon).rect(16, 10, 16, 17, icon)
        f.rect(6, 23, 25, 23, SEAM).rect(6, 24, 25, 24, FACE2)
        f.rect(22, 25, 26, 27, EDGE).rect(23, 26, 25, 26, RED)
        f.save(f"block/{name}_front")
    for name, lit in (("generator_front", False), ("generator_front_on", True)):
        g = Tex().panel()  # combustion generator: firebox door with a grate
        g.rect(6, 8, 25, 25, EDGE).rect(7, 9, 24, 24, DEEP)
        for x in range(8, 24):
            for y in range(14, 24):
                if lit:
                    g.px(x, y, "ffb347" if (x + y) % 3 else "ff6a2a")
        for x in range(9, 24, 3):
            g.rect(x, 10, x, 23, "3a3d42")
        g.rect(22, 4, 26, 6, EDGE).px(24, 5, GREEN if lit else RED)
        g.save(f"block/{name}")
    rock("oil_soaked_dirt", "2e241c", 8, 91, ("141110", "0c0a08", "4a3b2c", "1c1712"))
    sl = Tex(fill=None)  # oil slick: a dark film on the water with a rainbow sheen in bands, edges thinner
    for y in range(S):
        for x in range(S):
            u, v = 2 * math.pi * x / S, 2 * math.pi * y / S  # whole periods: the film tiles
            band = math.sin(u + math.sin(v) * 1.2 + math.sin(u + v) * 0.8)
            if band > 0.82:  # a thin band: rainbow from its edge to its middle, the water shimmers through
                r, g, b = (int(c * 120) for c in colorsys.hsv_to_rgb((band - 0.82) / 0.18 * 0.8, 0.6, 1))
                sl.im.putpixel((x, y), (r + 24, g + 20, b + 16, 170))
            else:  # dark film, a touch lighter where it thins towards a band
                k = int(10 * max(0.0, band))
                sl.im.putpixel((x, y), (20 + k, 17 + k, 13 + k, 205))
    sl.save("block/oil_slick")
    m = Tex(fill=None)  # oil field map: a folded paper map with a black drop on it
    m.rect(5, 6, 26, 25, "e8dcb8").frame(5, 6, 26, 25, "a8946a")
    for x in (12, 19):
        m.rect(x, 7, x, 24, "d2c49c")
    for x, y in ((7, 9), (9, 12), (22, 20), (24, 11), (8, 21)):
        m.rect(x, y, x + 1, y, "8fae6a")
    m.rect(14, 12, 17, 19, "1a1512").rect(15, 10, 16, 11, "1a1512").rect(13, 14, 18, 18, "1a1512").px(15, 13, "4a3b2c")
    m.save("item/oil_field_map")
    d = Tex(8, 8, None)  # its marker on the map: an oil drop
    d.rect(3, 0, 4, 1, "120e0b").rect(2, 2, 5, 3, "120e0b").rect(1, 4, 6, 6, "120e0b").rect(2, 7, 5, 7, "120e0b")
    d.px(3, 3, "5a4a3a").px(2, 4, "5a4a3a")
    d.save("map/decorations/oil_field")
    t = Tex().panel()  # generator top: exhaust
    t.rect(11, 11, 20, 20, EDGE).rect(12, 12, 19, 19, DEEP).rect(13, 13, 18, 18, "141518")
    t.save("block/generator_top")
    for name, base, hi, lo in (("crude_oil", "1c1712", "3a2e22", "0e0b09"), ("hydrogen", "bfe9f5", "e6f8fd", "9fd3e6"),
                               ("oxygen", "8fb8ff", "c7dcff", "6f98e6"),  # liquid oxygen is pale blue
                               ("fusion_fuel", "d9c8ff", "f1eaff", "b79cf0")):
        for kind, w, h in (("still", S, S), ("flow", 2 * S, 2 * S)):
            t = Tex(w, h, base)
            for y in range(h):
                for x in range(w):
                    k = (x * 7 + y * 3) % 11
                    if k == 0:
                        t.px(x, y, hi)
                    elif k in (5, 6):
                        t.px(x, y, lo)
            t.save(f"block/{name}_{kind}")
        b = Tex(fill=None)  # bucket like the fuel bucket
        b.rect(5, 4, 26, 5, SEAM).rect(4, 5, 5, 9, SEAM).rect(26, 5, 27, 9, SEAM)
        b.rect(6, 8, 25, 9, EDGE).rect(8, 10, 23, 11, hi).rect(8, 12, 23, 13, base)
        b.rect(6, 10, 7, 25, HI).rect(24, 10, 25, 25, EDGE).rect(8, 14, 23, 25, FACE2).rect(8, 26, 23, 27, EDGE)
        b.rect(10, 17, 21, 18, {"crude_oil": "4a3524", "oxygen": "e4e7ec", "fusion_fuel": "b478ff"}.get(name, BLUE))
        b.save(f"item/{name}_bucket")


# Jupiter life, first part (Teil 13z1, docs/planeten/jupiter-kreaturen.md): floater (drawn 4 times its model size, you can
# stand on its back), sinkling, cloud hunter. Palette from Jupiter's bands: cream e8dcc0, ochre c9a57b, rust 8a5a3c; the
# glow is a cold cyan that stands out in the ochre fog.
JUPITER_MOBS = ("floater", "sinkling", "cloud_hunter")
TRANSLUCENT_MOBS += ("sinkling",)
_FB, _FT, _FU = ("e6ccaa", "fbeed6", "a8825e"), ("ecdcc0", "fff6e4", "bca07c"), ("b89072", "d4b292", "6e5238")
_FF, _FV, _FE = ("dca880", "f6d4b0", "94664a"), ("8a5a3c", "b07a56", "4e301e"), ("6a4630", "8a6044", "3a2416")
FLOAT_GLOW, FLOAT_GLOW_HI = "8fe6ff", "e2faff"
_SK = ("7fd8e8", "d8fbff", "3f8ca0")
_HB, _HF, _HU, _HK = ("7a3a28", "a8603e", "40180e"), ("d8b07a", "f0d8a8", "9a7448"), ("e0cfae", "f6ead2", "a8916e"), ("3a2418", "5a3a28", "1c100a")


def _layer(y, h, ax, az, bx, bz, cols, detail):
    """One rounded layer of a bag: two crossed boxes (ax × az and bx × bz half sizes) cut the corners off."""
    return [([-ax, y, -az], [2 * ax, h, 2 * az], cols, detail), ([-bx, y, -bz], [2 * bx, h, 2 * bz], cols, detail)]


# Floater: a huge gas bag with rounded flanks, banded like the planet, a flat pale back to stand on with three gas vents
# (they bubble when it can be tapped), two pairs of sails along its flanks and a rudder, a blunt brow with an eye dome
# at each front corner, a baleen mouth with two barbels that strains sinklings, and fourteen tendrils with glowing bulbs.
MOBS["floater"] = {
    "body": ([0, 10, 0], None, [*_layer(1, 2, 10, 7, 7, 9, _FU, None),
                                *_layer(3, 3, 16, 12, 13, 15, _FU, "floater_spots"),
                                *_layer(6, 10, 20, 14, 17, 18, _FB, "jbands"),
                                *_layer(16, 3, 16, 12, 13, 15, _FB, "jbands"),
                                ([-12, 19, -11], [24, 1, 22], _FT, "floater_back"),
                                ([-11, 6, -20], [22, 9, 2], _FB, "jbands"),                     # blunt brow
                                ([-9, 7, 18], [18, 7, 2], _FB, "jbands")]),                     # rear
    **{f"eye_{n}": ([sx * 15.5, 12, -17.5], "body", [([sx * 15.5 - 2.5, 10, -20], [5, 4, 5], _FE, "floater_eye")])
       for n, sx in (("l", 1), ("r", -1))},
    "mouth": ([0, 6, -19], "body", [([-7, 3.5, -20.5], [14, 2.5, 2], _FE, "baleen")]),
    **{f"barbel_{n}": ([sx * 7.5, 4, -20], "mouth", [([sx * 7.5 - 0.5, -5, -20.5], [1, 9, 1], _FU, "tendril")])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"fin_{n}": ([sx * 20, 11, -6], "body", [([20 if sx > 0 else -28, 10.5, -12], [8, 1, 12], _FF, "sail")]) for n, sx in (("l", 1), ("r", -1))},
    **{f"fin2_{n}": ([sx * 28, 11, -6], f"fin_{n}", [([28 if sx > 0 else -33, 10.5, -10], [5, 1, 8], _FF, "sail")]) for n, sx in (("l", 1), ("r", -1))},
    **{f"sail_{n}": ([sx * 20, 11, 7], "body", [([20 if sx > 0 else -25, 10.5, 3], [5, 1, 8], _FF, "sail"),
                                                ([25 if sx > 0 else -28, 10.5, 4.5], [3, 1, 5], _FF, "sail")]) for n, sx in (("l", 1), ("r", -1))},
    "tail": ([0, 11, 20], "body", [([-0.5, 7, 19], [1, 10, 5], _FF, "sail"), ([-0.5, 9, 24], [1, 6, 3], _FF, "sail"),
                                   ([-6, 11.5, 20], [12, 1, 3], _FF, "sail")]),
    **{f"vent{i}": ([x, 20, z], "body", [([x - 2, 19.6, z - 2], [4, 0.5, 4], _FV, "gas_vent")])
       for i, (x, z) in enumerate(((-6, -5), (5, 0), (-2, 6)))},
    **{f"t{i}": ([x, 1, z], "body", [([x - 0.5, 1 - n, z - 0.5], [1, n, 1], _FU, "tendril"),
                                     ([x - 1, -0.5 - n, z - 1], [2, 1.5, 2], _FU, "bulb")])
       for i, (x, z, n) in enumerate(((-8, -5, 12), (-3, -7, 9), (3, -6, 15), (8, -4, 10), (-9, 1, 17), (9, 2, 11),
                                      (-6, 6, 14), (0, 7, 18), (6, 6, 12), (0, -1, 8), (-3, 3, 13), (4, 3, 16),
                                      (-11, -2, 9), (11, -1, 14)))},
}
# Sinkling: a fingertip-sized glowing float with a little crown of filaments and one trailing thread.
MOBS["sinkling"] = {
    "body": ([0, 2.5, 0], None, [([-1.5, 1, -1.5], [3, 3, 3], _SK, "sinkling"),
                                 ([-2, 1.5, -1], [4, 2, 2], _SK, "sinkling"), ([-1, 1.5, -2], [2, 2, 4], _SK, "sinkling")]),
    **{f"h{i}": ([x, 4, z], "body", [([x - 0.25, 4, z - 0.25], [0.5, 2.5, 0.5], _SK, "sinkling", [x * 25, 0, -z * 25])])
       for i, (x, z) in enumerate(((1, 0), (-0.5, 0.9), (-0.5, -0.9)))},
    "thread": ([0, 1, 0], "body", [([-0.25, -2.5, -0.25], [0.5, 3.5, 0.5], _SK, "sinkling")]),
}
# Cloud hunter: a squid-like raptor. Its mantle tapers to a point, dark rust with cream belt stripes (camouflage in the
# bands), three spines on the back, rhombic fins at the rear; a head with an eye bulging out on each side, a hooked
# beak inside a crown of six curled arms, and two long hunting arms ending in hooked clubs.
_ARMS = [(2.2 * math.cos(a), 5.5 + 1.8 * math.sin(a)) for a in (math.radians(d) for d in (30, 90, 150, 210, 270, 330))]
MOBS["cloud_hunter"] = {
    "body": ([0, 6, 2], None, [([-3.5, 3.5, -3], [7, 5, 10], _HB, "hunter_bands"), ([-4, 4, -2], [8, 4, 8], _HB, "hunter_bands"),
                               ([-2.5, 4, 7], [5, 4, 4], _HB, "hunter_bands"), ([-1.5, 4.5, 11], [3, 3, 3], _HB, "hunter_bands"),
                               ([-0.5, 5, 14], [1, 2, 2], _HB, None),
                               ([-3, 3, -2], [6, 0.5, 9], _HU, None),                                          # pale belly
                               *[([-0.5, y, z], [1, 1.5, 2], _HK, "hook") for y, z in ((8.5, 0), (8, 4), (7.5, 8))]]),  # spines
    "siphon": ([0, 3, 3], "body", [([-1, 2, 2], [2, 1.5, 3], _HU, None)]),
    **{f"fin_{n}": ([sx * 2.5, 6, 9], "body", [([2.5 if sx > 0 else -5.5, 5.5, 4], [3, 1, 10], _HF, "hunter_fin"),
                                               ([5.5 if sx > 0 else -8.5, 5.5, 6], [3, 1, 7], _HF, "hunter_fin"),
                                               ([8.5 if sx > 0 else -10.5, 5.5, 8], [2, 1, 4], _HF, "hunter_fin")])
       for n, sx in (("l", 1), ("r", -1))},
    "head": ([0, 6, -3], "body", [([-3, 3.5, -8], [6, 5, 5], _HB, "hunter_bands"), ([-2.5, 8, -7], [5, 1, 3], _HB, None),
                                  ([3, 5, -7], [1.5, 3, 3], _HK, "hunter_eye"), ([-4.5, 5, -7], [1.5, 3, 3], _HK, "hunter_eye")]),
    "beak": ([0, 4.5, -8], "head", [([-1, 4, -9.5], [2, 2, 1.5], _HK, "hook")]),
    **{f"t{i}": ([x, y, -8], "head", [([x - 0.5, y - 0.5, -12], [1, 1, 4], _HF, "hunter_arm")]) for i, (x, y) in enumerate(_ARMS)},
    **{f"t{i}b": ([x, y, -12], f"t{i}", [([x - 0.4, y - 0.4, -15], [0.8, 0.8, 3], _HF, "hunter_arm")],
                  [round(-(y - 5.5) * 12), round(x * 12), 0]) for i, (x, y) in enumerate(_ARMS)},  # curl inward
    **{f"arm_{n}": ([sx * 1.2, 3.5, -8], "head", [([sx * 1.2 - 0.5, 3, -18], [1, 1, 10], _HF, "hunter_arm")], [12, 0, 0])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"hook_{n}": ([sx * 1.2, 3.5, -18], f"arm_{n}", [([sx * 1.2 - 0.75, 2.75, -21], [1.5, 1.5, 3], _HB, "hunter_bands"),
                                                       ([sx * 1.2 - 0.5, 1.5, -20.5], [1, 1.5, 1], _HK, "hook"),
                                                       ([sx * 1.2 - 0.5, 1.5, -19], [1, 1.5, 1], _HK, "hook")])
       for n, sx in (("l", 1), ("r", -1))},
}
_wave = lambda length, amp, ph=0: (lambda t: [0, 0, amp * _s(t, length, ph)])
MOB_ANIMS["floater"] = {
    # it breathes slowly (the bag swells), the sails ripple out to their tips and front to back, the tendrils sway one
    # after another, the eyes look about and now and then blink; the mouth opens to strain the air, the barbels trail
    "misc.idle": _anim(8.0, {
        "body": {"scale": lambda t: [1 + 0.015 * _b(t, 4), 1 + 0.03 * _b(t, 4), 1 + 0.015 * _b(t, 4)],
                 "rotation": lambda t: [1.2 * _s(t, 8), 0, 1.5 * _s(t, 8, 0.25)]},
        "fin_l": {"rotation": _wave(4, 8)}, "fin2_l": {"rotation": _wave(4, 12, -0.1)},
        "fin_r": {"rotation": _wave(4, -8)}, "fin2_r": {"rotation": _wave(4, -12, -0.1)},
        "sail_l": {"rotation": _wave(4, 8, -0.25)}, "sail_r": {"rotation": _wave(4, -8, -0.25)},
        "tail": {"rotation": lambda t: [0, 6 * _s(t, 4, -0.35), 0]},
        "eye_l": {"rotation": lambda t: [0, 10 * _bump(t, 2, 0.8) - 8 * _bump(t, 5.5, 0.8), 0], "scale": lambda t: [1, 1 - 0.85 * _bump(t, 3.6, 0.15), 1]},
        "eye_r": {"rotation": lambda t: [0, 10 * _bump(t, 2.1, 0.8) - 8 * _bump(t, 5.6, 0.8), 0], "scale": lambda t: [1, 1 - 0.85 * _bump(t, 3.6, 0.15), 1]},
        "mouth": {"rotation": lambda t: [14 * _bump(t, 6.5, 0.7), 0, 0]},
        "barbel_l": {"rotation": lambda t: [10 * _s(t, 4, 0.1), 0, 6 * _s(t, 8)]}, "barbel_r": {"rotation": lambda t: [10 * _s(t, 4, 0.15), 0, -6 * _s(t, 8)]},
        **{f"vent{i}": {"scale": lambda t, i=i: [1 + 0.2 * _b(t, 4, i * 0.3), 1, 1 + 0.2 * _b(t, 4, i * 0.3)]} for i in range(3)},
        **{f"t{i}": {"rotation": lambda t, i=i: [7 * _s(t, 8, 0.07 * i), 0, 5 * _s(t, 8, 0.3 + 0.07 * i)]} for i in range(14)},
    }, n=64),
    # drifting: the sails beat a little harder, the tendrils stream back
    "move.walk": _anim(4.0, {
        "body": {"scale": lambda t: [1 + 0.015 * _b(t, 4), 1 + 0.03 * _b(t, 4), 1 + 0.015 * _b(t, 4)], "rotation": lambda t: [2, 0, 1 * _s(t, 4)]},
        "fin_l": {"rotation": _wave(2, 14)}, "fin2_l": {"rotation": _wave(2, 18, -0.1)},
        "fin_r": {"rotation": _wave(2, -14)}, "fin2_r": {"rotation": _wave(2, -18, -0.1)},
        "sail_l": {"rotation": _wave(2, 12, -0.25)}, "sail_r": {"rotation": _wave(2, -12, -0.25)},
        "tail": {"rotation": lambda t: [0, 10 * _s(t, 2, -0.35), 0]},
        "barbel_l": {"rotation": lambda t: [25 + 6 * _s(t, 2, 0.1), 0, 0]}, "barbel_r": {"rotation": lambda t: [25 + 6 * _s(t, 2, 0.15), 0, 0]},
        **{f"vent{i}": {"scale": lambda t, i=i: [1 + 0.2 * _b(t, 4, i * 0.3), 1, 1 + 0.2 * _b(t, 4, i * 0.3)]} for i in range(3)},
        **{f"t{i}": {"rotation": lambda t, i=i: [18 + 6 * _s(t, 4, 0.07 * i), 0, 4 * _s(t, 4, 0.3 + 0.07 * i)]} for i in range(14)},
    }, n=32),
}
MOB_ANIMS["sinkling"] = {
    # sinks with its filaments up, then a quick pulse: the crown snaps shut and opens again
    "misc.idle": _anim(3.0, {
        "body": {"scale": lambda t: [1 + 0.15 * _bump(t, 2.4, 0.2), 1 - 0.2 * _bump(t, 2.4, 0.2), 1 + 0.15 * _bump(t, 2.4, 0.2)]},
        **{f"h{i}": {"rotation": lambda t, i=i: [0, 0, -35 * _bump(t, 2.4, 0.25) + 6 * _s(t, 3, i / 3)]} for i in range(3)},
        "thread": {"rotation": lambda t: [12 * _s(t, 3, 0.2), 0, 10 * _s(t, 3, 0.45)]},
    }, n=24),
}
MOB_ANIMS["sinkling"]["move.walk"] = MOB_ANIMS["sinkling"]["misc.idle"]
_curl = lambda length, amp, base=0: {**{f"t{i}": {"rotation": lambda t, i=i: [base + amp * _s(t, length, 0.12 * i), 0, 0]} for i in range(6)},
                                     **{f"t{i}b": {"rotation": lambda t, i=i: [amp * 1.3 * _s(t, length, 0.12 * i - 0.15), 0, 0]} for i in range(6)}}
MOB_ANIMS["cloud_hunter"] = {
    # hovering: fins ripple, the arms of the crown curl one after another, the mantle breathes, the long arms flick now and then
    "misc.idle": _anim(5.0, {
        "body": {"scale": lambda t: [1 + 0.04 * _b(t, 2.5), 1 + 0.06 * _b(t, 2.5), 1], "position": lambda t: [0, 0.5 * _s(t, 5), 0]},
        "fin_l": {"rotation": _wave(1.25, 16)}, "fin_r": {"rotation": _wave(1.25, -16)},
        **_curl(2.5, 12, 15),
        "arm_l": {"rotation": lambda t: [6 * _s(t, 2.5, 0.1), -14 * _bump(t, 3.8, 0.35), 0]},
        "arm_r": {"rotation": lambda t: [6 * _s(t, 2.5, 0.2), 14 * _bump(t, 3.9, 0.35), 0]},
        "head": {"rotation": lambda t: [0, 0, 8 * _bump(t, 1.6, 0.5)]},
        "beak": {"scale": lambda t: [1, 1 + 0.3 * _bump(t, 4.4, 0.2), 1]},
    }, n=40),
    # jetting: the mantle squeezes, the siphon pumps, the arms stream back together
    "move.walk": _anim(1.0, {
        "body": {"scale": lambda t: [1 - 0.08 * _b(t, 1), 1 - 0.1 * _b(t, 1), 1 + 0.05 * _b(t, 1)]},
        "siphon": {"scale": lambda t: [1 + 0.4 * _b(t, 1, 0.1), 1 + 0.4 * _b(t, 1, 0.1), 1]},
        "fin_l": {"rotation": _wave(0.5, 22)}, "fin_r": {"rotation": _wave(0.5, -22)},
        **_curl(1.0, 6, -10),
        "arm_l": {"rotation": lambda t: [-8 + 4 * _s(t, 1, 0.2), 0, 0]}, "arm_r": {"rotation": lambda t: [-8 + 4 * _s(t, 1, 0.25), 0, 0]},
    }, n=16),
    # stoop: fins swept flat, the crown flared open, hunting arms spread wide, hooks open
    "dive": _anim(0.6, {
        "body": {"rotation": lambda t: [-25, 0, 0], "scale": lambda t: [0.92, 0.92, 1.08]},
        "fin_l": {"rotation": lambda t: [0, -20, 4 * _s(t, 0.3)]}, "fin_r": {"rotation": lambda t: [0, 20, -4 * _s(t, 0.3)]},
        **{f"t{i}b": {"rotation": lambda t, x=x, y=y: [(y - 5.5) * 25, -x * 25, 0]} for i, (x, y) in enumerate(_ARMS)},
        "arm_l": {"rotation": lambda t: [-12, -28, 0]}, "arm_r": {"rotation": lambda t: [-12, 28, 0]},
        "hook_l": {"rotation": lambda t: [0, -30, 0]}, "hook_r": {"rotation": lambda t: [0, 30, 0]},
    }, n=8),
}
MOB_BOUNDS.update({"floater": (14, 2.5), "cloud_hunter": (3, 0.5)})


# Jupiter life, second part (Teil 13z2): deep eater, lightning eel, ice swarmer, aurora wraith.
JUPITER_MOBS += ("deep_eater", "lightning_eel", "ice_swarmer", "aurora_wraith")
TRANSLUCENT_MOBS += ("ice_swarmer", "aurora_wraith")
_DE, _DP, _DB = ("4a3a32", "6e5a4c", "2a1e18"), ("5c4638", "86705c", "33241a"), ("7a5a44", "9a7a60", "48321f")
_DM = ("8a8e96", "c8ccd4", "565a62")  # hull metal it ate, grown into plates
_EE, _EB = ("2e3a4e", "506686", "161e2c"), ("c8d4e0", "eef4fa", "8a98a8")
EEL_GLOW, EEL_GLOW_HI = "8ff0ff", "eaffff"
_IC, _IW = ("cfefff", "f6fdff", "8cc4e0"), ("d8f6ff", "ffffff", "a8dcf4")
_AW, _AV, _AH = ("5ae8b0", "c8ffe8", "3a7ad0"), ("a070ff", "e0c8ff", "6040c0"), ("1a1430", "3a2c5a", "0a0818")
AURORA = ("6affa8", "48e0d0", "5a9cff", "9a6aff", "ff78c8")

# Deep eater: a flying armoured isopod from the hot depths. Five overlapping basalt plates over a pale belly, glowing heat
# seams between them, a broad head with a row of six ember eyes, a lower jaw and two hooked mandibles, long feelers, five
# pairs of feathered swimming paddles that row in a wave, a tail with a fan; c1-c3 are hull plates it grew from what it ate.
_DSEG = ((-7.5, 5.5), (-4.5, 6.5), (-1.5, 7), (1.5, 6.5), (4.5, 5.5))
MOBS["deep_eater"] = {
    "body": ([0, 6, 0], None, [([-5, 2.5, -7], [10, 3, 14], _DB, "deep_belly"),
                               *[([-w, 4.5 + (i in (1, 2, 3)) * 0.5, z], [2 * w, 3.5 - (i in (0, 4)) * 0.5, 3.5], _DP, "deep_plate") for i, (z, w) in enumerate(_DSEG)],
                               *[([-w + 2, 8 + (i in (1, 2, 3)) * 0.5 - (i in (0, 4)) * 0.5, z + 0.25], [2 * w - 4, 1, 3], _DP, "deep_plate") for i, (z, w) in enumerate(_DSEG)],
                               *[([sx * (w - 0.5) - 0.5, 4.5, z + 2.5], [1, 1, 1.5], _DE, "fang", [0, 0, sx * 30]) for z, w in _DSEG for sx in (1, -1)]]),
    "head": ([0, 6, -7], "body", [([-4.5, 3, -11.5], [9, 4.5, 4.5], _DE, "deep_head"), ([-5, 7, -11], [10, 1.5, 4.5], _DP, "deep_plate")]),
    "jaw": ([0, 3.5, -10], "head", [([-3.5, 2, -13], [7, 1.5, 3], _DB, "deep_maw")]),
    **{f"mandible_{n}": ([sx * 2.6, 4, -11.5], "head", [([sx * 2.6 - 0.75, 3.25, -15], [1.5, 1.5, 4], _DE, "fang", [0, -sx * 18, 0])]) for n, sx in (("l", 1), ("r", -1))},
    **{f"feeler_{n}": ([sx * 3.5, 7.5, -11.5], "head", [([sx * 3.5 - 0.25, 7.25, -19.5], [0.5, 0.5, 8], _DP, "feeler")], [-18, sx * 28, 0]) for n, sx in (("l", 1), ("r", -1))},
    **{f"p{n}{i}": ([sx * 5, 3, -5.5 + 3 * i], "body", [([5 if sx > 0 else -9.5, 2.75, -6.5 + 3 * i], [4.5, 0.5, 2], _DB, "paddle")])
       for n, sx in (("l", 1), ("r", -1)) for i in range(5)},
    "tail": ([0, 6, 8], "body", [([-4, 4.5, 8], [8, 2.5, 3], _DP, "deep_plate"), ([-2.5, 5, 11], [5, 2, 2.5], _DP, "deep_plate")]),
    "fan": ([0, 6, 13.5], "tail", [([-2, 5.5, 13.5], [4, 0.75, 3], _DE, "deep_fan"),
                                  ([1.5, 5.5, 13], [3, 0.75, 4], _DE, "deep_fan", [0, -30, 0]), ([-4.5, 5.5, 13], [3, 0.75, 4], _DE, "deep_fan", [0, 30, 0])]),
    "c1": ([6, 7, 0], "body", [([5.5, 6, -4], [1, 4, 7], _DM, "hull_plate", [0, 0, -35])]),
    "c2": ([-6, 7, 0], "body", [([-6.5, 6, -3], [1, 4, 7], _DM, "hull_plate", [0, 0, 35])]),
    "c3": ([0, 8.5, 0], "body", [([-0.75, 8, -5], [1.5, 3, 4], _DM, "hull_plate", [-15, 0, 0]), ([-0.75, 8, 0], [1.5, 2.5, 4], _DM, "hull_plate", [-15, 0, 0])]),
}
# Lightning eel: a long eel of seven segments that taper to a tall tail fin, slate blue with a pale belly; rows of
# electric cells along the flanks and a lit ridge on the back glow when it is charged ("_dim" when not). A blunt head
# with big eyes, a lower jaw full of needle teeth, two barbels with glowing tips, little pectoral fins.
_EZ = -12  # the model is shifted forward so the entity's middle sits in the middle of the eel
_EW = ((4.5, 4.25), (4.25, 4), (3.75, 3.75), (3.25, 3.5), (2.75, 3), (2.25, 2.5))
MOBS["lightning_eel"] = {
    "body": ([0, 4, _EZ], None, [([-2.5, 1.75, _EZ - 3], [5, 4.5, 6], _EE, "eel_cells"), ([-0.25, 6.25, _EZ - 2], [0.5, 2, 5], _EE, "eel_fin"),
                                 ([-2, 1.5, _EZ - 3], [4, 0.75, 6], _EB, None)]),
    "head": ([0, 4, _EZ - 3], "body", [([-3, 2, _EZ - 8], [6, 4.5, 5], _EE, "eel_head"), ([-2.25, 3, _EZ - 11], [4.5, 3, 3], _EE, "eel_snout"),
                                       ([-2.5, 6.25, _EZ - 7.5], [5, 0.75, 3.5], _EE, None),   # brow over the eyes
                                       *[([sx * 2 - 0.25, 6.5, _EZ - 6], [0.5, 4, 0.5], _EE, "eel_rod", [50, 0, sx * 25]) for sx in (1, -1)]]),  # two antlers
    "jaw": ([0, 2.75, _EZ - 4], "head", [([-2.25, 1.25, _EZ - 10.5], [4.5, 1.25, 6.5], _EB, "eel_teeth")]),
    **{f"barbel_{n}": ([sx * 1.5, 2.5, _EZ - 9], "head", [([sx * 1.5 - 0.25, -1, _EZ - 9.25], [0.5, 3.5, 0.5], _EE, "eel_barbel")], [20, 0, sx * 15])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"pec_{n}": ([sx * 2.5, 3.5, _EZ - 1.5], "body", [([2.5 if sx > 0 else -5.5, 3.25, _EZ - 2.5], [3, 0.5, 2.5], _EE, "eel_fin")]) for n, sx in (("l", 1), ("r", -1))},
    **{f"s{i + 1}": ([0, 4, _EZ + 3 + 5 * i], "body" if i == 0 else f"s{i}",
                     [([-w / 2, 4 - h / 2, _EZ + 3 + 5 * i], [w, h, 5], _EE, "eel_cells"), ([-0.25, 4 + h / 2, _EZ + 3 + 5 * i], [0.5, 2 - 0.2 * i, 5], _EE, "eel_fin"),
                      *([([-0.25, 4 - h / 2 - 1.5, _EZ + 3 + 5 * i], [0.5, 1.5, 5], _EE, "eel_fin")] if i >= 2 else []),
                      *([([sx * 0.9 - 0.25, 4 + h / 2 + 0.5, _EZ + 4.5 + 5 * i], [0.5, 3 - 0.4 * i, 0.5], _EE, "eel_rod", [40, 0, sx * 20]) for sx in (1, -1)] if i < 4 else [])])
       for i, (w, h) in enumerate(_EW)},
    "tail": ([0, 4, _EZ + 33], "s6", [([-1, 3, _EZ + 33], [2, 2, 3], _EE, "eel_cells"), ([-0.25, -1, _EZ + 33], [0.5, 10, 5], _EE, "eel_fin"),
                                      ([-0.25, -2, _EZ + 37], [0.5, 12, 3], _EE, "eel_fin"), ([-0.25, -0.5, _EZ + 40], [0.5, 9, 2], _EE, "eel_fin")]),
}
# Ice swarmer: a splinter of ammonia ice the size of a hand - a faceted body round a glowing heart, a small head with two
# deep blue eyes, frost spikes on its back, a tail shard and two pairs of crystal dragonfly wings that buzz.
MOBS["ice_swarmer"] = {
    "body": ([0, 3, 0], None, [([-1.5, 1.5, -2], [3, 3, 4], _IC, "ice_body", [0, 45, 0]), ([-1.25, 1.75, -1.75], [2.5, 2.5, 3.5], _IC, "ice_body", [45, 0, 0]),
                               ([-0.75, 2.25, -0.75], [1.5, 1.5, 1.5], ("bff4ff", "ffffff", "6ac8f0"), "ice_heart"),
                               ([-0.4, 4, -0.8], [0.8, 2.2, 0.8], _IC, "frost_crystal", [-25, 0, 18]), ([-0.3, 3.8, 0.6], [0.6, 1.6, 0.6], _IC, "frost_crystal", [22, 0, -25])]),
    "head": ([0, 3.5, -2], "body", [([-1, 2.5, -4], [2, 2, 2], _IC, "swarm_eyes"), ([-0.25, 3.25, -5], [0.5, 0.5, 1], _IC, "frost_crystal")]),
    "tail": ([0, 3, 2], "body", [([-0.5, 2.5, 2], [1, 1, 2.5], _IC, "frost_crystal"), ([-0.25, 2.75, 4.5], [0.5, 0.5, 2], _IC, "frost_crystal")]),
    **{f"wing_{n}{j}": ([sx * 1, 4.2, z], "body", [([1 if sx > 0 else -1 - L_, 4.2, z - 1], [L_, 0.25, 2], _IW, "ice_wing"),
                                                   ([1 + L_ if sx > 0 else -2 - L_ - 1.5, 4.2, z - 0.5], [2.5, 0.25, 1], _IW, "ice_wing")])
       for n, sx in (("l", 1), ("r", -1)) for j, (z, L_) in enumerate(((-1, 6), (0.8, 4.5)))},
}
# Aurora wraith: a hooded veil in the colours of the aurora. An empty dark hood with two pale eyes and a drooping point,
# a mantle over thin shoulders, three layers of curtain that flare and fade downwards, two long ribbons trailing behind
# and two thin arms with three long claws each, reaching for the air in your suit.
def _shroud(y, h, hw, hd, flare, cols, detail):
    """A hollow ring of four thin curtains (y..y+h, half width hw, half depth hd), each with its hem tilted out by flare degrees."""
    return [([-hw, y, -hd - 0.25], [2 * hw, h, 0.5], cols, detail, [-flare, 0, 0]), ([-hw, y, hd - 0.25], [2 * hw, h, 0.5], cols, detail, [flare, 0, 0]),
            ([hw - 0.25, y, -hd], [0.5, h, 2 * hd], cols, detail, [0, 0, flare]), ([-hw - 0.25, y, -hd], [0.5, h, 2 * hd], cols, detail, [0, 0, -flare])]


MOBS["aurora_wraith"] = {
    "body": ([0, 21, 0], None, [([-3.5, 18, -2], [7, 6, 4], _AW, "aurora"), ([-5, 22.5, -2.5], [10, 2, 5], _AV, "aurora")]),
    "head": ([0, 24, 0], "body", [([-3, 24, -3.5], [6, 6, 6], _AH, "wraith_hood"), ([-2, 29, -1], [4, 2, 4], _AH, "wraith_hood"),
                                  ([-1, 30, 1], [2, 2, 2], _AH, "wraith_hood", [35, 0, 0])]),
    "veil1": ([0, 18, 0], "body", _shroud(11.5, 7, 4.5, 3, 8, _AW, "aurora")),
    "veil2": ([0, 12, 0], "veil1", _shroud(5.5, 7, 5.5, 3.75, 12, _AW, "aurora")),
    "veil3": ([0, 6, 0], "veil2", _shroud(-0.5, 7, 6.5, 4.5, 16, _AV, "aurora_hem")),
    **{f"ribbon_{n}": ([sx * 2.5, 22, 2], "body", [([sx * 2.5 - 1, 6, 2], [2, 16, 0.5], _AV, "aurora")], [18, 0, sx * 6]) for n, sx in (("l", 1), ("r", -1))},
    **{f"arm_{n}": ([sx * 5, 23, 0], "body", [([4.5 if sx > 0 else -5.5, 15, -0.5], [1, 8, 1], _AV, "aurora")], [-45, 0, sx * 12]) for n, sx in (("l", 1), ("r", -1))},
    **{f"hand_{n}": ([sx * 5, 15, 0], f"arm_{n}", [([sx * 5 + dx - 0.25, 10, -0.25 + dz], [0.5, 5, 0.5], _AH, "wraith_claw") for dx, dz in ((0, -0.5), (sx * 0.6, 0.2), (-sx * 0.6, 0.2))],
                     [-20, 0, 0]) for n, sx in (("l", 1), ("r", -1))},
}
MOB_ANIMS["deep_eater"] = {
    # hovering: the paddles row in a slow wave front to back, the feelers sweep and now and then twitch, the mandibles
    # scissor, the jaw chews once, the plates breathe, the tail fan tilts
    "misc.idle": _anim(5.0, {
        "body": {"scale": lambda t: [1 + 0.03 * _b(t, 2.5), 1 + 0.05 * _b(t, 2.5), 1], "position": lambda t: [0, 0.4 * _s(t, 5), 0]},
        **{f"p{n}{i}": {"rotation": lambda t, sx=sx, i=i: [0, 0, sx * (12 + 14 * _s(t, 1.25, -0.15 * i))]} for n, sx in (("l", 1), ("r", -1)) for i in range(5)},
        "feeler_l": {"rotation": lambda t: [6 * _s(t, 2.5), 10 * _s(t, 5) + 25 * _bump(t, 1.2, 0.25), 0]},
        "feeler_r": {"rotation": lambda t: [6 * _s(t, 2.5, 0.2), -10 * _s(t, 5, 0.1) - 25 * _bump(t, 3.4, 0.25), 0]},
        "mandible_l": {"rotation": lambda t: [0, -12 * _b(t, 1.25) - 18 * _bump(t, 4, 0.3), 0]},
        "mandible_r": {"rotation": lambda t: [0, 12 * _b(t, 1.25) + 18 * _bump(t, 4, 0.3), 0]},
        "jaw": {"rotation": lambda t: [22 * _bump(t, 4, 0.4), 0, 0]},
        "head": {"rotation": lambda t: [-6 * _bump(t, 2.5, 0.6), 0, 7 * _bump(t, 2.5, 0.6)]},
        "tail": {"rotation": lambda t: [4 * _s(t, 2.5, -0.3), 0, 0]}, "fan": {"rotation": lambda t: [8 * _s(t, 2.5, -0.4), 0, 0]},
    }, n=40),
    # swimming: the paddles beat harder and faster, the tail pumps
    "move.walk": _anim(1.0, {
        "body": {"rotation": lambda t: [3 * _s(t, 1), 0, 0]},
        **{f"p{n}{i}": {"rotation": lambda t, sx=sx, i=i: [-15 * _s(t, 1, -0.15 * i + 0.25), 0, sx * (10 + 28 * _s(t, 1, -0.15 * i))]} for n, sx in (("l", 1), ("r", -1)) for i in range(5)},
        "feeler_l": {"rotation": lambda t: [10, -8, 0]}, "feeler_r": {"rotation": lambda t: [10, 8, 0]},
        "tail": {"rotation": lambda t: [12 * _s(t, 1, -0.2), 0, 0]}, "fan": {"rotation": lambda t: [18 * _s(t, 1, -0.35), 0, 0]},
    }, n=16),
    **{f"crystals_{n}": _anim(1.0, {c: {"scale": lambda t, v=(1 if i < n else 0.001): [v, v, v]} for i, c in enumerate(("c1", "c2", "c3"))}, n=1)
       for n in range(4)},
}
_eel = lambda length, amp: {f"s{i + 1}": {"rotation": lambda t, i=i: [0, amp * (0.5 + 0.12 * i) * _s(t, length, -0.13 * (i + 1)), 0]} for i in range(6)}
MOB_ANIMS["lightning_eel"] = {
    # hanging in the cloud: a slow wave runs down the body to the tail fin, the head sways against it, pectoral fins
    # flutter, the barbels drift; now and then it gapes and snaps the jaw shut
    "misc.idle": _anim(4.0, {
        "body": {"rotation": lambda t: [0, 4 * _s(t, 2), 0], "position": lambda t: [0, 0.5 * _s(t, 4), 0]},
        "head": {"rotation": lambda t: [-8 * _bump(t, 3, 0.35), -5 * _s(t, 2, 0.05), 0]},
        "jaw": {"rotation": lambda t: [35 * _bump(t, 3, 0.35), 0, 0]},
        **_eel(2.0, 14),
        "tail": {"rotation": lambda t: [0, 14 * _s(t, 2, -0.95), 0]},
        "pec_l": {"rotation": lambda t: [0, 0, 20 * _s(t, 0.5)]}, "pec_r": {"rotation": lambda t: [0, 0, -20 * _s(t, 0.5)]},
        "barbel_l": {"rotation": lambda t: [10 * _s(t, 2, 0.2), 0, 8 * _s(t, 4)]}, "barbel_r": {"rotation": lambda t: [10 * _s(t, 2, 0.3), 0, -8 * _s(t, 4)]},
    }, n=48),
    # swimming: the wave runs faster and wider
    "move.walk": _anim(1.0, {
        "body": {"rotation": lambda t: [0, 6 * _s(t, 1), 0]},
        "head": {"rotation": lambda t: [0, -7 * _s(t, 1, 0.05), 0]},
        **_eel(1.0, 24),
        "tail": {"rotation": lambda t: [0, 24 * _s(t, 1, -0.95), 0]},
        "pec_l": {"rotation": lambda t: [0, 0, 30 * _s(t, 0.25)]}, "pec_r": {"rotation": lambda t: [0, 0, -30 * _s(t, 0.25)]},
        "barbel_l": {"rotation": lambda t: [40, 0, 0]}, "barbel_r": {"rotation": lambda t: [40, 0, 0]},
    }, n=24),
}
_buzz = lambda length, amp: {f"wing_{n}{j}": {"rotation": lambda t, sx=sx, j=j: [0, 0, sx * amp * _s(t, length / 20, 0.25 * j)]}
                             for n, sx in (("l", 1), ("r", -1)) for j in range(2)}
MOB_ANIMS["ice_swarmer"] = {
    # hovering: the wings whir (20 beats a loop), the body bobs and tilts, the tail flicks, the head cocks now and then
    "misc.idle": _anim(2.0, {
        **_buzz(2.0, 35),
        "body": {"position": lambda t: [0, 0.6 * _s(t, 1), 0], "rotation": lambda t: [5 * _s(t, 2), 0, 6 * _s(t, 1, 0.3)]},
        "head": {"rotation": lambda t: [0, 0, 20 * _bump(t, 1.4, 0.2)]},
        "tail": {"rotation": lambda t: [12 * _s(t, 1, 0.2), 15 * _bump(t, 0.6, 0.15), 0]},
    }, n=80),
    "move.walk": _anim(1.0, {
        **_buzz(1.0, 45),
        "body": {"rotation": lambda t: [12, 0, 4 * _s(t, 0.5)]},
        "tail": {"rotation": lambda t: [-8 + 10 * _s(t, 0.5, 0.2), 0, 0]},
    }, n=80),
}
MOB_ANIMS["aurora_wraith"] = {
    # drifting: the veils ripple down one after another and flare, the ribbons stream, the arms float and the claws
    # curl; now and then it tilts its hood
    "misc.idle": _anim(6.0, {
        "body": {"position": lambda t: [0, 0.8 * _s(t, 6), 0]},
        "head": {"rotation": lambda t: [-6 * _s(t, 6), 0, 14 * _bump(t, 4, 0.7)]},
        "veil1": {"rotation": lambda t: [6 * _s(t, 3, -0.1), 0, 4 * _s(t, 6)], "scale": lambda t: [1 + 0.05 * _b(t, 3), 1, 1]},
        "veil2": {"rotation": lambda t: [8 * _s(t, 3, -0.2), 0, 6 * _s(t, 6, -0.1)], "scale": lambda t: [1 + 0.08 * _b(t, 3, -0.1), 1, 1]},
        "veil3": {"rotation": lambda t: [12 * _s(t, 3, -0.3), 0, 8 * _s(t, 6, -0.2)], "scale": lambda t: [1 + 0.12 * _b(t, 3, -0.2), 1, 1]},
        "ribbon_l": {"rotation": lambda t: [10 * _s(t, 2, -0.2), 0, 6 * _s(t, 3)]}, "ribbon_r": {"rotation": lambda t: [10 * _s(t, 2, -0.4), 0, -6 * _s(t, 3, 0.2)]},
        "arm_l": {"rotation": lambda t: [8 * _s(t, 3), 0, 4 * _s(t, 6)]}, "arm_r": {"rotation": lambda t: [8 * _s(t, 3, 0.3), 0, -4 * _s(t, 6)]},
        "hand_l": {"rotation": lambda t: [-15 * _b(t, 3), 0, 0]}, "hand_r": {"rotation": lambda t: [-15 * _b(t, 3, 0.3), 0, 0]},
    }, n=48),
    # gliding at its prey: veils and ribbons stream back, the arms reach out, the claws open
    "move.walk": _anim(2.0, {
        "body": {"rotation": lambda t: [10, 0, 0]},
        "veil1": {"rotation": lambda t: [15 + 4 * _s(t, 1, -0.1), 0, 0]}, "veil2": {"rotation": lambda t: [15 + 6 * _s(t, 1, -0.2), 0, 0]},
        "veil3": {"rotation": lambda t: [20 + 8 * _s(t, 1, -0.3), 0, 0]},
        "ribbon_l": {"rotation": lambda t: [35 + 8 * _s(t, 1, -0.2), 0, 0]}, "ribbon_r": {"rotation": lambda t: [35 + 8 * _s(t, 1, -0.4), 0, 0]},
        "arm_l": {"rotation": lambda t: [-30 + 4 * _s(t, 2), 0, 0]}, "arm_r": {"rotation": lambda t: [-30 + 4 * _s(t, 2, 0.3), 0, 0]},
        "hand_l": {"rotation": lambda t: [20, 0, 0]}, "hand_r": {"rotation": lambda t: [20, 0, 0]},
    }, n=32),
}
MOB_BOUNDS.update({"deep_eater": (4, 0.5), "lightning_eel": (5, 0.3), "ice_swarmer": (1, 0.2), "aurora_wraith": (3, 1)})


# Boss of the Great Red Spot (Teil 13z4): the storm leviathan, a giant ray drawn 6 times its model size (≈ 30 blocks
# from its head lobes to the sting, 27 across). Brick red back swirled with cream like the spot itself, a pale belly
# with gill slits, three-part wings that beat in a wave out to their tips, curled head lobes beside a wide toothed mouth,
# a ridge of storm organs (glowing; "_dim" before phase 3) and a long whip tail with a hooked sting.
JUPITER_MOBS += ("storm_leviathan",)
_SR, _SW, _SP = ("a8402a", "d0704a", "5a1c12"), ("b4522f", "de8456", "64220f"), ("e8d6bc", "fbf0e0", "b09a80")
_SK2 = ("3a1810", "5a2a1c", "1a0a06")
STORM_GLOW, STORM_GLOW_HI = "9fe6ff", "f0fcff"
_ORGANS = ((-9, 2.2), (-4, 2.6), (1, 2.6), (6, 2.2), (11, 1.6))
_wing = lambda sx, x0, x1, z0, z1, y, h, cols, det: ([x0 if sx > 0 else -x1, y, z0], [x1 - x0, h, z1 - z0], cols, det)
MOBS["storm_leviathan"] = {
    "body": ([0, 3, 0], None, [([-12, 1, -14], [24, 4, 28], _SR, "storm_back"), ([-9, 1, -17], [18, 4, 34], _SR, "storm_back"),
                               ([-7, 5, -11], [14, 1.5, 22], _SR, "storm_back"),                       # the hump of the back
                               ([-11, 0.5, -13], [22, 0.5, 26], _SP, "gill_slits"),                     # pale belly
                               *[([-w / 2, 6.5, z], [w, 1.2, 3], _SK2, "storm_organ") for z, w in _ORGANS],
                               *[([sx * 9 - 0.6, 5, -4 + 6 * i], [1.2, 0.8, 2], _SK2, "storm_organ") for sx in (1, -1) for i in range(3)]]),
    "head": ([0, 3, -16], "body", [([-7, 1.5, -21], [14, 3.5, 5], _SR, "storm_head"), ([-5.5, 4.5, -19], [11, 1, 4], _SR, "storm_back"),
                                   *[([sx * 6.8 - 0.8, 2.6, -20.5], [1.6, 1.6, 2.2], _SK2, "storm_eye") for sx in (1, -1)]]),
    "jaw": ([0, 2, -20], "head", [([-6, 0.8, -22.5], [12, 1.2, 3], _SK2, "storm_maw")]),
    **{f"lobe_{n}": ([sx * 6, 2.5, -21], "head", [([sx * 6 - 1.25, 1.4, -28], [2.5, 1.8, 7], _SW, "storm_lobe")], [0, sx * 10, 0]) for n, sx in (("l", 1), ("r", -1))},
    **{f"lobe2_{n}": ([sx * 6, 2.5, -28], f"lobe_{n}", [([sx * 6 - 1, 1.6, -31.5], [2, 1.4, 3.5], _SW, "storm_lobe")], [0, -sx * 28, 0])
       for n, sx in (("l", 1), ("r", -1))},
    # wings: stepped so the leading edge sweeps back and the chord narrows to a sickle tip
    **{f"wing_{n}": ([sx * 12, 3, -4], "body", [_wing(sx, a, b, z0, z1, 2.25 + (1.5 - h) / 2, h, _SW, "storm_wing")
                                               for a, b, z0, z1, h in ((12, 15, -13, 10, 1.5), (15, 18, -12, 8, 1.4), (18, 21, -10.5, 6.5, 1.3), (21, 23, -9, 5, 1.2))])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"wmid_{n}": ([sx * 23, 3, -2], f"wing_{n}", [_wing(sx, a, b, z0, z1, 2.25 + (1.5 - h) / 2, h, _SW, "storm_wing")
                                                    for a, b, z0, z1, h in ((23, 26, -7.5, 4.5, 1.1), (26, 29, -5.5, 4, 1), (29, 31, -3.5, 3.5, 0.9))])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"wtip_{n}": ([sx * 31, 3, 1], f"wmid_{n}", [_wing(sx, a, b, z0, z1, 2.25 + (1.5 - h) / 2, h, _SW, "storm_wing")
                                                   for a, b, z0, z1, h in ((31, 33, -2, 3.5, 0.8), (33, 35, -0.5, 3.5, 0.7), (35, 37, 1, 3.5, 0.6))], [0, -sx * 12, 0])
       for n, sx in (("l", 1), ("r", -1))},
    **{f"pelvic_{n}": ([sx * 6, 2, 13], "body", [_wing(sx, 5, 10, 11, 17, 1.5, 0.8, _SW, "storm_wing")]) for n, sx in (("l", 1), ("r", -1))},
    "tail": ([0, 3, 16], "body", [([-1.5, 2, 16], [3, 2.5, 8], _SR, "storm_tail")]),
    "tail2": ([0, 3, 24], "tail", [([-1, 2.25, 24], [2, 2, 9], _SR, "storm_tail")]),
    "tail3": ([0, 3, 33], "tail2", [([-0.6, 2.5, 33], [1.2, 1.5, 9], _SR, "storm_tail")]),
    "sting": ([0, 3.2, 42], "tail3", [([-0.75, 2.6, 42], [1.5, 1.5, 3], _SK2, "hook"), ([-0.5, 3.6, 41.5], [1, 1.2, 1], _SK2, "hook", [-30, 0, 0])]),
}
_beat = lambda length, amp, ph=0: (lambda t: [0, 0, amp * _s(t, length, ph)])
_storm_wings = lambda length, amp, sweep=0, lift=0: {
    **{f"wing_{n}": {"rotation": (lambda t, sx=sx: [0, sx * sweep, sx * (lift + amp * _s(t, length))])} for n, sx in (("l", 1), ("r", -1))},
    **{f"wmid_{n}": {"rotation": (lambda t, sx=sx: [0, 0, sx * (lift * 0.5 + amp * 1.1 * _s(t, length, -0.1))])} for n, sx in (("l", 1), ("r", -1))},
    **{f"wtip_{n}": {"rotation": (lambda t, sx=sx: [0, 0, sx * amp * 1.3 * _s(t, length, -0.2)])} for n, sx in (("l", 1), ("r", -1))},
    **{f"pelvic_{n}": {"rotation": (lambda t, sx=sx: [0, 0, sx * 6 * _s(t, length, -0.3)])} for n, sx in (("l", 1), ("r", -1))},
    "tail": {"rotation": lambda t: [3 * _s(t, length, -0.25), 5 * _s(t, 2 * length, 0.1), 0]},
    "tail2": {"rotation": lambda t: [5 * _s(t, length, -0.4), 9 * _s(t, 2 * length, 0.25), 0]},
    "tail3": {"rotation": lambda t: [7 * _s(t, length, -0.55), 14 * _s(t, 2 * length, 0.4), 0]},
    "sting": {"rotation": lambda t: [0, 10 * _s(t, 2 * length, 0.55), 0]},
}
MOB_ANIMS["storm_leviathan"] = {
    # gliding: slow, deep beats rippling out to the tips, the body rising and dipping with them, the whip tail trailing in
    # an S; the lobes curl and uncurl, the mouth gapes now and then, the storm organs throb
    "move.walk": _anim(6.0, {**_storm_wings(3.0, 16),
                             "body": {"position": lambda t: [0, -0.8 * _s(t, 3.0, 0.05), 0], "rotation": lambda t: [1.5 * _s(t, 3.0, 0.2), 0, 2 * _s(t, 6.0)]},
                             "lobe_l": {"rotation": lambda t: [0, 6 * _s(t, 6.0), 0]}, "lobe_r": {"rotation": lambda t: [0, -6 * _s(t, 6.0, 0.1), 0]},
                             "lobe2_l": {"rotation": lambda t: [0, -18 * _bump(t, 4.2, 0.6), 0]}, "lobe2_r": {"rotation": lambda t: [0, 18 * _bump(t, 4.3, 0.6), 0]},
                             "jaw": {"rotation": lambda t: [14 * _bump(t, 1.6, 0.5), 0, 0]},
                             "head": {"rotation": lambda t: [0, 0, 4 * _bump(t, 5.0, 0.6)]}}, n=96),
    # stoop: wings swept back and folded down, lobes unfurled forward, the mouth wide, the tail straight
    "dive": _anim(1.0, {**_storm_wings(0.5, 3, 18, -14), "body": {"rotation": lambda t: [-18, 0, 0]},
                        "lobe_l": {"rotation": lambda t: [-10, 14, 0]}, "lobe_r": {"rotation": lambda t: [-10, -14, 0]},
                        "lobe2_l": {"rotation": lambda t: [0, 20, 0]}, "lobe2_r": {"rotation": lambda t: [0, -20, 0]},
                        "jaw": {"rotation": lambda t: [22, 0, 0]}}, n=16),
    # roar: rears up, wings raised high and shivering, lobes spread, mouth wide open
    "misc.roar": _anim(2.0, {"body": {"rotation": lambda t: [22 * _bump(t, 1.0, 1.0), 0, 0]},
                             **{f"wing_{n}": {"rotation": (lambda t, sx=sx: [0, 0, sx * (28 * _bump(t, 1.0, 1.0) + 3 * _s(t, 0.25))])} for n, sx in (("l", 1), ("r", -1))},
                             **{f"wmid_{n}": {"rotation": (lambda t, sx=sx: [0, 0, sx * 16 * _bump(t, 1.1, 0.9)])} for n, sx in (("l", 1), ("r", -1))},
                             "lobe_l": {"rotation": lambda t: [0, 25 * _bump(t, 1.0, 1.0), 0]}, "lobe_r": {"rotation": lambda t: [0, -25 * _bump(t, 1.0, 1.0), 0]},
                             "jaw": {"rotation": lambda t: [35 * _bump(t, 1.0, 0.9), 0, 0]},
                             "head": {"rotation": lambda t: [12 * _bump(t, 1.0, 0.9), 0, 0]}}, n=32),
    # lightning breath: head lifts, mouth opens slowly as it charges, snaps on the bolt
    "attack.breath": _anim(1.6, {"head": {"rotation": lambda t: [10 * min(1, t / 1.2) * (1 if t < 1.5 else 0), 0, 0]},
                                 "jaw": {"rotation": lambda t: [30 * min(1, t / 1.2) if t < 1.5 else 0, 0, 0]},
                                 "lobe_l": {"rotation": lambda t: [0, 20 * min(1, t / 1.2), 0]}, "lobe_r": {"rotation": lambda t: [0, -20 * min(1, t / 1.2), 0]}}, n=24),
}
MOB_ANIMS["storm_leviathan"]["misc.idle"] = MOB_ANIMS["storm_leviathan"]["move.walk"]
MOB_BOUNDS["storm_leviathan"] = (14, 1)
# Gas leech (Teil 13z3): a swollen, see-through leech of five segments with a glowing bladder of hydrogen inside, a ringed
# sucking mouth in front (red lips, a ring of white teeth), a small sucker at the back, two vent tubes on the back that
# puff gas. The segments trail one behind the other, so it ripples as it crawls and the bladder pulses.
JUPITER_MOBS += ("gas_leech",)
TRANSLUCENT_MOBS += ("gas_leech",)
_GL = ("d2dc88", "f6fad0", "7e8e46")
GAS_GLOW, GAS_GLOW_HI = "ffa63c", "fff0b0"
def _seg(z, length, hw, y, h):
    """One plump segment: a wide low box and a narrower tall one crossed, so the edges are cut off round."""
    return [([-hw, y + 1.5, z], [2 * hw, h - 3, length], _GL, "leech_skin"), ([-hw + 1.5, y, z], [2 * hw - 3, h, length], _GL, "leech_skin"),
            ([-hw + 0.5, y + 0.5, z + 0.5], [2 * hw - 1, h - 1, length - 1], _GL, "leech_skin")]


_LM, _LE = ("8a2a2a", "d85a4a", "4a1414"), ("1a1410", "3a3028", "0a0806")
MOBS["gas_leech"] = {
    "body": ([0, 5, 0], None, [*_seg(-4, 6, 6.5, 0.5, 10), ([-3.5, 10.5, -2], [1, 2, 1], _GL, "leech_vent"), ([2.5, 10.5, -1], [1, 2, 1], _GL, "leech_vent")]),
    "head": ([0, 5, -4], "body", [*_seg(-9, 5, 4.5, 1.5, 7.5), ([-3.5, 2.5, -10.5], [7, 5, 1.5], _LM, "leech_mouth"),
                                  ([-3.5, 8, -8.5], [1, 1, 1], _LE, "leech_eye"), ([2.5, 8, -8.5], [1, 1, 1], _LE, "leech_eye"),
                                  ([-1, 8.2, -9], [2, 1, 1], _LE, "leech_eye")]),
    "b1": ([0, 5, 2], "body", _seg(2, 5, 6, 0.8, 9.5)),
    "b2": ([0, 5, 7], "b1", _seg(7, 4.5, 4.8, 1.5, 7.5)),
    "b3": ([0, 4.5, 11.5], "b2", _seg(11.5, 3.5, 3, 2, 5.5)),
    "tail": ([0, 4, 15], "b3", [([-2.5, 2, 15], [5, 4, 1.5], _LM, "leech_mouth")]),
}
MOB_ANIMS["gas_leech"] = {
    # hanging about: the whole body breathes (bladder swells and shrinks), the tail segments ripple, the head feels around and the mouth gapes now and then
    "misc.idle": _anim(4.0, {
        "body": {"scale": lambda t: [1 + 0.05 * _b(t, 2), 1 + 0.08 * _b(t, 2), 1 + 0.03 * _b(t, 2)], "position": lambda t: [0, 0.3 * _s(t, 4), 0]},
        "head": {"rotation": lambda t: [-6 * _bump(t, 2.5, 0.5) + 3 * _s(t, 2), 14 * _s(t, 4) * _bump(t, 2, 1.6), 0], "scale": lambda t: [1 + 0.06 * _bump(t, 2.5, 0.4), 1, 1 + 0.12 * _bump(t, 2.5, 0.4)]},
        "b1": {"rotation": lambda t: [0, 7 * _s(t, 4, -0.1), 0]}, "b2": {"rotation": lambda t: [0, 10 * _s(t, 4, -0.2), 0]},
        "b3": {"rotation": lambda t: [0, 14 * _s(t, 4, -0.3), 0]}, "tail": {"rotation": lambda t: [0, 16 * _s(t, 4, -0.4), 0]},
    }, n=48),
    # crawling: a wave of humping runs down the body (segments rise and fall in turn), the head swings
    "move.walk": _anim(1.0, {
        "body": {"rotation": lambda t: [-6 * _s(t, 1), 0, 0], "scale": lambda t: [1, 1 + 0.08 * _s(t, 1), 1 - 0.06 * _s(t, 1)]},
        "head": {"rotation": lambda t: [8 * _s(t, 1, 0.1), 8 * _s(t, 1, 0.3), 0]},
        "b1": {"rotation": lambda t: [8 * _s(t, 1, -0.15), 9 * _s(t, 1, -0.1), 0]}, "b2": {"rotation": lambda t: [10 * _s(t, 1, -0.3), 12 * _s(t, 1, -0.2), 0]},
        "b3": {"rotation": lambda t: [12 * _s(t, 1, -0.45), 16 * _s(t, 1, -0.3), 0]}, "tail": {"rotation": lambda t: [10 * _s(t, 1, -0.6), 18 * _s(t, 1, -0.4), 0]},
    }, n=24),
}
MOB_BOUNDS["gas_leech"] = (2, 0.3)

# Callisto life (Teil 13zc, docs/planeten/kallisto-kreaturen.md), painted like the Jupiter mobs. Palette from the Callisto
# blocks: dust 3f3a35, hoarfrost e3e9f1, basin ice c4c1b9; ice rock a cold blue grey.
CALLISTO_MOBS = ("knob_lurker", "mirror_beetle", "frost_tick", "crater_leaper")
_KD, _KI, _KF, _KL = ("3f3a35", "5a534b", "2a2622"), ("8d96a3", "b4bcc7", "5e6672"), ("e3e9f1", "ffffff", "b8c6d6"), ("4a4f5a", "6c7380", "2a2e36")


def _leg(s, z, hip, knee, foot, w, cols, tip=None):
    """A jointed leg in the x-y plane at depth z, mirrored for s = -1: thigh up to the knee, a knee cube, shin down."""
    m = lambda p: (s * p[0], p[1])
    out = [_strut(m(hip), m(knee), w, z, cols), ([s * knee[0] - w * 0.65, knee[1] - w * 0.65, z - w * 0.65], [w * 1.3] * 3, cols, None),
           _strut(m(knee), m(foot), w * 0.85, z, cols)]
    if tip:
        out.append(([s * foot[0] - w * 0.6, foot[1], z - w * 0.6], [w * 1.2, 1, w * 1.2], tip, None))
    return out


# Knob lurker: folded it is an ice knob like those round it (dark scree skirt, ice cone, frosted cap); unfolded, four long
# legs lift it off the ground and two blue eyes light up under the rim ("_dim" texture while folded).
MOBS["knob_lurker"] = {
    "body": ([0, 6, 0], None, [([-7, 5, -7], [14, 3, 14], _KD, "rock"), ([-5.5, 8, -5.5], [11, 6, 11], _KI, "ice_body"),
                               ([-4, 14, -4], [8, 5, 8], _KI, "ice_body"), ([2.5, 12, -1.5], [2, 6, 2], _KF, "ice_body", [0, 0, -25]),
                               ([-5, 10, 1], [2, 5, 2], _KF, "ice_body", [15, 0, 20])]),
    "cap": ([0, 19, 0], "body", [([-2.5, 19, -2.5], [5, 4, 5], _KF, "ice_body"), ([-1, 23, -1], [2, 3, 2], _KF, "ice_body")]),
    "head": ([0, 10, -5.5], "body", [([-3.5, 9, -6.5], [7, 3, 1.5], _KI, "swarm_eyes")]),
    "jaw": ([0, 8.5, -6], "head", [([-2, 7.5, -7.5], [4, 1.5, 2], _KL, None)]),
    # thigh (leg_*) and shin (shin_*, turning at the knee) apart, so the legs can fold flat against the cone
    **{f"leg_{n}": ([s * 5, 9, sz * 3.5], "body", _leg(s, sz * 3.5, (5, 9), (12, 16), (16, 0), 1.6, _KL)[:2], [0, -s * sz * 35, 0])
       for n, s, sz in (("fl", 1, -1), ("fr", -1, -1), ("bl", 1, 1), ("br", -1, 1))},
    **{f"shin_{n}": ([s * 12, 16, sz * 3.5], f"leg_{n}", _leg(s, sz * 3.5, (5, 9), (12, 16), (16, 0), 1.6, _KL, _KF)[2:])
       for n, s, sz in (("fl", 1, -1), ("fr", -1, -1), ("bl", 1, 1), ("br", -1, 1))},
}
MOB_ANIMS["knob_lurker"] = {
    # unfolded: the cone breathes, the legs shift their weight, a leg taps now and then, the head turns and the jaw clicks
    "misc.idle": _anim(5.0, {
        "body": {"position": lambda t: [0, -0.4 * _b(t, 2.5), 0], "scale": lambda t: [1 + 0.02 * _b(t, 2.5), 1 + 0.03 * _b(t, 2.5), 1 + 0.02 * _b(t, 2.5)]},
        "cap": {"rotation": lambda t: [0, 0, 3 * _s(t, 5)]},
        "head": {"rotation": lambda t: [0, 14 * _bump(t, 3.5, 0.5), 0]},
        "jaw": {"rotation": lambda t: [18 * max(0, _s(t, 0.3)) * _bump(t, 1.2, 0.4), 0, 0]},
        "leg_fl": {"rotation": lambda t: [0, 0, 22 * _bump(t, 2.2, 0.25)]},
        "leg_br": {"rotation": lambda t: [0, 0, -18 * _bump(t, 4.1, 0.25)]},
    }, n=40),
    # four legs in pairs (fl+br, fr+bl), the cone sways over them
    "move.walk": _anim(0.6, {
        "body": {"rotation": lambda t: [0, 0, 3 * _s(t, 0.6)], "position": lambda t: [0, 0.5 * _b(t, 0.3), 0]},
        "cap": {"rotation": lambda t: [0, 0, -4 * _s(t, 0.6, 0.15)]},
        **{f"leg_{n}": {"rotation": lambda t, s=s, ph=ph: [0, 25 * _s(t, 0.6, ph), s * 18 * max(0, _s(t, 0.6, ph + 0.25))]}
           for n, s, ph in (("fl", 1, 0), ("br", -1, 0), ("fr", -1, 0.5), ("bl", 1, 0.5))},
    }, n=24),
    # folded: sunk onto its skirt, legs drawn up flat against the cone like ridges of ice; only a slow breath
    "folded": _anim(6.0, {
        "body": {"position": lambda t: [0, -5, 0], "scale": lambda t: [1, 1 + 0.01 * _b(t, 6), 1]},
        "head": {"position": lambda t: [0, 0, 0.8]},
        **{f"leg_{n}": {"rotation": lambda t, s=s: [0, 0, -s * 40]} for n, s in (("fl", 1), ("fr", -1), ("bl", 1), ("br", -1))},
        **{f"shin_{n}": {"rotation": lambda t, s=s: [0, 0, s * 60]} for n, s in (("fl", 1), ("fr", -1), ("bl", 1), ("br", -1))},
    }, n=12),
}
MOB_BOUNDS["knob_lurker"] = (3, 0.8)

# Mirror beetle: a broad beetle under a domed shell of polished ice; the two shell halves tilt up to aim the sunlight.
_MRS, _MRB, _MRL = ("b9c3cf", "f2f6fb", "7d8896"), ("2f3138", "474a54", "1c1d22"), ("3a3d46", "575b66", "22242a")
MOBS["mirror_beetle"] = {
    "body": ([0, 5, 0], None, [([-5, 2, -6], [10, 4, 12], _MRB, "segments"), ([-4.5, 5, -8], [9, 3.5, 4], _MRS, "mirror")]),
    "shell_l": ([0.5, 9, -4], "body", [([0.5, 5.5, -4.5], [5.5, 4, 12], _MRS, "mirror"), ([0.5, 9.5, -3.5], [4, 1.5, 10], _MRS, "mirror"),
                                       ([5.5, 4.5, -4], [1, 1.5, 11], _MRS, None)]),
    "shell_r": ([-0.5, 9, -4], "body", [([-6, 5.5, -4.5], [5.5, 4, 12], _MRS, "mirror"), ([-4.5, 9.5, -3.5], [4, 1.5, 10], _MRS, "mirror"),
                                        ([-6.5, 4.5, -4], [1, 1.5, 11], _MRS, None)]),
    "head": ([0, 5, -8], "body", [([-3, 2.5, -12], [6, 4, 4], _MRB, "hopper_eyes")]),
    "mand_l": ([1.5, 3, -12], "head", [([1, 2.5, -14.5], [1.2, 1, 2.5], _MRL, None)]),
    "mand_r": ([-1.5, 3, -12], "head", [([-2.2, 2.5, -14.5], [1.2, 1, 2.5], _MRL, None)]),
    "ant_l": ([1.5, 6.5, -11], "head", [([1.2, 6.5, -11.3], [0.6, 6, 0.6], _MRS, None)], [40, 0, -25]),
    "ant_r": ([-1.5, 6.5, -11], "head", [([-1.8, 6.5, -11.3], [0.6, 6, 0.6], _MRS, None)], [40, 0, 25]),
    **{f"leg_{side}{i}": ([s * 5, 4, z], "body", _leg(s, z, (5, 4), (9, 7.5), (11.5, 0), 1.2, _MRL), [0, -s * (35 - 35 * i), 0])
       for side, s in (("l", 1), ("r", -1)) for i, z in enumerate((-4, 0, 4))},
}
MOB_ANIMS["mirror_beetle"] = {
    "misc.idle": _anim(5.0, {
        "body": {"scale": lambda t: [1 + 0.02 * _b(t, 2.5), 1 + 0.03 * _b(t, 2.5), 1]},
        "shell_l": {"rotation": lambda t: [0, 0, -2 * _b(t, 2.5) - 14 * _bump(t, 3.8, 0.35)]},  # a rare flick of the shell flashes in the sun
        "shell_r": {"rotation": lambda t: [0, 0, 2 * _b(t, 2.5, 0.05) + 14 * _bump(t, 3.85, 0.35)]},
        "head": {"rotation": lambda t: [10 * _bump(t, 1.5, 0.6), 0, 0]},  # grazes: dips its head to the frost
        "mand_l": {"rotation": lambda t: [0, -12 * max(0, _s(t, 0.25)) * _bump(t, 1.5, 0.5), 0]},
        "mand_r": {"rotation": lambda t: [0, 12 * max(0, _s(t, 0.25)) * _bump(t, 1.5, 0.5), 0]},
        "ant_l": {"rotation": lambda t: [6 * _s(t, 1.7), 0, 5 * _s(t, 2.3)]},
        "ant_r": {"rotation": lambda t: [6 * _s(t, 1.7, 0.3), 0, -5 * _s(t, 2.3, 0.2)]},
    }, n=40),
    "move.walk": _anim(0.5, {**_tripod(0.5, "leg_", 20, 14),
                             "body": {"position": lambda t: [0, 0.25 * _b(t, 0.25), 0], "rotation": lambda t: [0, 2 * _s(t, 0.5), 0]},
                             "ant_l": {"rotation": lambda t: [-8 * _s(t, 0.5, 0.2), 0, 0]}, "ant_r": {"rotation": lambda t: [-8 * _s(t, 0.5, 0.3), 0, 0]}}),
    # aiming the sun: the shell halves swing up and out like two mirrors and tremble as it holds the beam on its target
    "beam": _anim(1.0, {
        "body": {"rotation": lambda t: [-8, 0, 0], "position": lambda t: [0, 1, 0]},
        "shell_l": {"rotation": lambda t: [-20, 0, -55 + 2 * _s(t, 0.25)]},
        "shell_r": {"rotation": lambda t: [-20, 0, 55 - 2 * _s(t, 0.25, 0.1)]},
        "head": {"rotation": lambda t: [-10, 0, 0]},
        "ant_l": {"rotation": lambda t: [-25, 0, -15]}, "ant_r": {"rotation": lambda t: [-25, 0, 15]},
    }, n=8),
}
MOB_BOUNDS["mirror_beetle"] = (2, 0.4)

# Frost tick: a flat tick with a crust of hoarfrost and eight short legs; clings to the back of a space suit.
_TKS, _TKB = ("c8d6e6", "f4f8ff", "8ea2ba"), ("4c5566", "6a7486", "2c3240")
MOBS["frost_tick"] = {
    "body": ([0, 2, 0], None, [([-3, 1, -3], [6, 2, 7], _TKB, "segments"), ([-3.5, 2.5, -3.5], [7, 1.5, 7.5], _TKS, "ice_body"),
                               ([-2.5, 4, -2.5], [5, 1, 5.5], _TKS, "ice_body"), ([-1, 5, -1], [2, 1, 2], _TKS, "frost_crystal")]),
    "head": ([0, 2, -3], "body", [([-1.5, 1, -5], [3, 2, 2], _TKB, "swarm_eyes")]),
    "jaw": ([0, 1.5, -5], "head", [([-0.5, 0.8, -6.2], [1, 1, 1.4], _TKB, None)]),
    **{f"leg_{side}{i}": ([s * 3, 2, z], "body", _leg(s, z, (3, 2), (5, 3.5), (6.5, 0), 1.0, _TKB), [0, -s * (30 - 20 * i), 0])
       for side, s in (("l", 1), ("r", -1)) for i, z in enumerate((-2.5, -0.8, 0.8, 2.5))},
}
MOB_ANIMS["frost_tick"] = {
    "misc.idle": _anim(4.0, {
        "body": {"scale": lambda t: [1 + 0.04 * _b(t, 1), 1 + 0.08 * _b(t, 1), 1 + 0.03 * _b(t, 1)]},  # quick shallow breaths
        "head": {"rotation": lambda t: [0, 18 * _bump(t, 2.6, 0.3), 0]},
        "jaw": {"rotation": lambda t: [20 * max(0, _s(t, 0.2)) * _bump(t, 1.2, 0.4), 0, 0]},
        **{f"leg_{side}{i}": {"rotation": lambda t, s=s, i=i: [0, 0, s * 25 * _bump(t, 0.6 + 0.8 * i + (s < 0) * 0.3, 0.15)]}
           for side, s in (("l", 1), ("r", -1)) for i in range(4)},
    }, n=40),
    # scuttling: the legs ripple front to back
    "move.walk": _anim(0.3, {
        "body": {"position": lambda t: [0, 0.2 * _b(t, 0.15), 0]},
        **{f"leg_{side}{i}": {"rotation": lambda t, s=s, i=i: [0, 22 * _s(t, 0.3, i * 0.25 + (s < 0) * 0.5), s * 15 * max(0, _s(t, 0.3, i * 0.25 + (s < 0) * 0.5 + 0.25))]}
           for side, s in (("l", 1), ("r", -1)) for i in range(4)},
    }, n=12),
    # on a suit: stood up flat against the back (head up, belly to the suit), legs clamped in, the body pumps as it drinks
    "cling": _anim(1.0, {
        "body": {"rotation": lambda t: [-90, 0, 0], "scale": lambda t: [1 + 0.06 * _b(t, 0.5), 1 + 0.15 * _b(t, 0.5), 1]},
        "head": {"rotation": lambda t: [25, 0, 0]},
        **{f"leg_{side}{i}": {"rotation": lambda t, s=s: [0, 0, -s * 35]} for side, s in (("l", 1), ("r", -1)) for i in range(4)},
    }, n=8),
}
MOB_BOUNDS["frost_tick"] = (1, 0.2)

# Crater leaper: a big, calm grazer built like a kangaroo-deer: long hind legs with long feet, small forearms, a long
# neck, antlers of clear ice and a thick tail; dusty grey fur with a crust of frost on the back.
_CLF, _CLC, _CLB, _CLH = ("5c554e", "7d756c", "3a3530"), ("cdd6e1", "f4f8ff", "96a3b3"), ("8a8178", "a59d94", "5e5751"), ("dfe9f5", "ffffff", "a7b6c9")
MOBS["crater_leaper"] = {
    # a deep chest in front, the back rising to a broad rump over the haunches, frost crusted along the spine
    "body": ([0, 18, 0], None, [([-4.5, 14, -8], [9, 8, 9], _CLF, "fur"), ([-4, 11.5, -9], [8, 4, 6], _CLB, "fur"),
                                ([-5.5, 14.5, 0], [11, 9.5, 9], _CLF, "fur"), ([-4, 24, 0], [8, 1, 8], _CLC, "ice_body"),
                                ([-3.5, 22, -7], [7, 1.5, 7], _CLC, "ice_body"), ([-4.5, 13, -1], [9, 1.5, 9], _CLB, None)]),
    "neck": ([0, 21, -7], "body", [([-2.5, 19, -10], [5, 10, 5], _CLF, "fur")], [-30, 0, 0]),
    "head": ([0, 29, -8.5], "neck", [([-3, 27, -13], [6, 5, 5], _CLF, "hopper_eyes"), ([-2, 26, -17], [4, 3, 4], _CLB, None)]),
    # antlers of clear ice: a beam with three tines, swept back
    **{f"horn_{n}": ([s * 1.5, 32, -10], "head", [([s * 1.5 - 0.6, 32, -10.6], [1.2, 8, 1.2], _CLH, "ice_body"),
                                                  _strut((s * 1.5, 34), (s * 5, 37), 1, -10, _CLH, "ice_body"),
                                                  _strut((s * 1.5, 37), (s * 4, 40), 0.9, -10, _CLH, "ice_body"),
                                                  ([s * 1.5 - 0.5, 36, -12.5], [1, 1, 2.5], _CLH, "ice_body")], [-20, 0, -s * 18])
       for n, s in (("l", 1), ("r", -1))},
    **{f"ear_{n}": ([s * 3, 31, -10], "head", [([s * 3 - 1 if s > 0 else -5, 30.5, -10.5], [3, 1.5, 1], _CLF, None)], [0, 0, -s * 30])
       for n, s in (("l", 1), ("r", -1))},
    "arm_l": ([4, 16, -6], "body", [([3.5, 9, -7], [2, 7, 2], _CLF, None)], [-15, 0, 0]),
    "arm_r": ([-4, 16, -6], "body", [([-5.5, 9, -7], [2, 7, 2], _CLF, None)], [-15, 0, 0]),
    **{f"thigh_{n}": ([s * 5, 18, 4], "body", [([4.5 if s > 0 else -8, 10, 1], [3.5, 9, 7], _CLF, "fur")]) for n, s in (("l", 1), ("r", -1))},
    **{f"shin_{n}": ([s * 6, 11, 6.5], f"thigh_{n}", [_strut_yz((11, 6.5), (2, 9.5), 2.2, s * 6, _CLF)]) for n, s in (("l", 1), ("r", -1))},
    **{f"foot_{n}": ([s * 6, 2, 9.5], f"shin_{n}", [([s * 6 - 1.25, 0, -1], [2.5, 2, 11.5], _CLB, None)]) for n, s in (("l", 1), ("r", -1))},
    "tail": ([0, 17, 8.5], "body", [([-2, 14, 8.5], [4, 4, 8], _CLF, "fur")], [-30, 0, 0]),
    "tail2": ([0, 15.5, 16], "tail", [([-1.5, 13.5, 16], [3, 3, 8], _CLF, "fur")], [-20, 0, 0]),
}
MOB_ANIMS["crater_leaper"] = {
    # standing: slow breaths, the tail sweeps, ears/antlers turn; now and then it bends down and licks frost off the ground
    "misc.idle": _anim(6.0, {
        "body": {"scale": lambda t: [1 + 0.02 * _b(t, 3), 1 + 0.03 * _b(t, 3), 1]},
        "neck": {"rotation": lambda t: [-45 * _bump(t, 4.2, 0.9), 0, 0]},
        "head": {"rotation": lambda t: [-25 * _bump(t, 4.2, 0.9) + 6 * _bump(t, 1.5, 0.4), 15 * _bump(t, 1.5, 0.4), 0]},
        "tail": {"rotation": lambda t: [0, 6 * _s(t, 6), 0]}, "tail2": {"rotation": lambda t: [0, 9 * _s(t, 6, -0.1), 0]},
        "arm_l": {"rotation": lambda t: [5 * _s(t, 3), 0, 0]}, "arm_r": {"rotation": lambda t: [5 * _s(t, 3, 0.1), 0, 0]},
    }, n=48),
    # hopping: both hind legs push off together, the body rocks, the tail counterweights
    "move.walk": _anim(0.8, {
        "body": {"position": lambda t: [0, 3 * max(0, _s(t, 0.8)), 0], "rotation": lambda t: [6 * _s(t, 0.8, 0.1), 0, 0]},
        **{f"thigh_{n}": {"rotation": lambda t: [-25 * _s(t, 0.8, 0.05), 0, 0]} for n in ("l", "r")},
        **{f"shin_{n}": {"rotation": lambda t: [30 * max(0, _s(t, 0.8, 0.05)), 0, 0]} for n in ("l", "r")},
        **{f"foot_{n}": {"rotation": lambda t: [-20 * max(0, _s(t, 0.8)), 0, 0]} for n in ("l", "r")},
        "tail": {"rotation": lambda t: [-10 * _s(t, 0.8, 0.2), 0, 0]}, "tail2": {"rotation": lambda t: [-10 * _s(t, 0.8, 0.3), 0, 0]},
        "neck": {"rotation": lambda t: [5 * _s(t, 0.8, 0.25), 0, 0]},
    }, n=24),
    # the long leap: legs stretched back, arms tucked, tail straight out behind
    "leap": _anim(1.0, {
        "body": {"rotation": lambda t: [-10, 0, 0]},
        **{f"thigh_{n}": {"rotation": lambda t: [35, 0, 0]} for n in ("l", "r")},
        **{f"shin_{n}": {"rotation": lambda t: [-20, 0, 0]} for n in ("l", "r")},
        **{f"foot_{n}": {"rotation": lambda t: [-30, 0, 0]} for n in ("l", "r")},
        "arm_l": {"rotation": lambda t: [-50, 0, 0]}, "arm_r": {"rotation": lambda t: [-50, 0, 0]},
        "tail": {"rotation": lambda t: [-20 + 3 * _s(t, 1), 0, 0]}, "tail2": {"rotation": lambda t: [-10, 0, 0]},
        "neck": {"rotation": lambda t: [15, 0, 0]},
    }, n=8),
}
MOB_BOUNDS["crater_leaper"] = (3, 1.2)


# Life of Europa's ocean (Teil 13zi, docs/planeten/europa-kreaturen.md, "Gestalt"): five body plans no other creature of the
# mod has, and the boss. It is pitch dark down there, so each is seen first by its own light.
EUROPA_MOBS = ("lantern_jelly", "vent_crab", "echo_hunter", "rift_eel", "plume_colony", "vent_kraken")
TRANSLUCENT_MOBS += ("lantern_jelly",)
_LJ, _LJB = ("7fd8c8", "d8fff4", "3a8c84"), ("5af0d0", "e8fffa", "1fa890")
_VR, _VC, _VS = ("3a3c42", "5c5e66", "202226"), ("9a4a32", "cf7a4e", "57241a"), ("c8b48a", "ecdcb8", "8a7650")
_EH, _EHP, _EHS = ("b9c4d2", "eef4fa", "6a7688"), ("39455a", "5e6e88", "1a2130"), ("e6e0cf", "ffffff", "a09880")
_RE, _REF, _REJ = ("1c2440", "3c4a78", "0c1020"), ("4a3a78", "7a64b4", "241a40"), ("d9d2bd", "faf6e8", "8e866e")
_PT, _PR, _PM = ("d8d0bc", "f6f0e0", "948972"), ("c8283a", "ff6a6a", "7a1020"), ("5f584c", "7d7668", "3c372f")
_KH, _KU, _KA = ("5a3a52", "93687f", "2a1828"), ("d6a49c", "f4cdc2", "94685f"), ("50525a", "7c7f8a", "2a2b30")
LANTERN, LANTERN_HI, ECHO, RIFT_GLOW, KRAKEN_EYE = "5af0d0", "eafffa", "6ae0ff", "a88cff", "ffb21e"


def _axis_rot(a, deg):
    """3x3 rotation about the unit axis a."""
    x, y, z = a
    c, s = math.cos(math.radians(deg)), math.sin(math.radians(deg))
    return [[c + x * x * (1 - c), x * y * (1 - c) - z * s, x * z * (1 - c) + y * s],
            [y * x * (1 - c) + z * s, c + y * y * (1 - c), y * z * (1 - c) - x * s],
            [z * x * (1 - c) - y * s, z * y * (1 - c) + x * s, c + z * z * (1 - c)]]


def _coil(theta, alpha, seg):
    """Bends a straight chain (bones s0, s1 ... running to +z, seg pixels each) into a coil round the y axis: theta degrees of turn
    and alpha degrees of climb per piece. Returns s0's rotation and position and the rotation of every further piece."""
    def keys(m):  # keyframe angles of a rotation matrix (GeckoLib: Z·Y·X, x and y negated)
        return [-math.degrees(math.atan2(m[2][1], m[2][2])), math.degrees(math.asin(max(-1, min(1, m[2][0])))), math.degrees(math.atan2(m[1][0], m[0][0]))]
    ca, sa = math.cos(math.radians(alpha)), math.sin(math.radians(alpha))
    middle = seg * ca / (1 - complex(math.cos(math.radians(theta)), math.sin(math.radians(theta))))  # z + i·x of the coil's axis
    return keys(_axis_rot((1, 0, 0), -alpha)), [middle.imag, 0, -middle.real], keys(_axis_rot((0, ca, sa), theta))


# Lantern jelly: no bell but a siphonophore, a string of twelve lanterns that winds through the water as a corkscrew. In
# front a small float; each piece of the string carries a lantern on a stalk with threads. Fed it lays itself round the diver as a ring.
_LN, _LL = 12, 9
MOBS["lantern_jelly"] = {
    "spin": ([0, 0, 0], None, []),
    **{f"s{i}": ([0, 0, i * _LL], "spin" if i == 0 else f"s{i - 1}",
                 [([-0.4, -0.4, i * _LL - 0.4], [0.8, 0.8, _LL + 0.8], _LJ, "cord"), ([-0.9, -0.9, i * _LL - 0.9], [1.8, 1.8, 1.8], _LJ, None)]) for i in range(_LN)},
    "float": ([0, 0, 0], "s0", [([-1.75, -1.25, -4.5], [3.5, 3.5, 4.5], _LJ, "float"), ([-1.25, -0.75, -6], [2.5, 2.5, 1.5], _LJ, "float"), ([-0.5, 2, -4], [1, 1.5, 3], _LJ, "float")]),
    **{f"l{i}": ([0, 0, (i + 0.5) * _LL], f"s{i}", [
        ([-0.3, -2, (i + 0.5) * _LL - 0.3], [0.6, 2, 0.6], _LJ, "cord"),
        ([-1.5 - w, -3, (i + 0.5) * _LL - 1.5 - w], [3 + 2 * w, 1, 3 + 2 * w], _LJ, "lantern_cap"),
        ([-1.25 - w, -6 - w, (i + 0.5) * _LL - 1.25 - w], [2.5 + 2 * w, 3 + w, 2.5 + 2 * w], _LJB, "lantern"),
        *[([dx - 0.25, -6 - w - n, (i + 0.5) * _LL + dz - 0.25], [0.5, n, 0.5], _LJ, "cord") for dx, dz, n in ((-1, 0.6, 5 + i % 3), (1, 0.8, 4 + (i + 1) % 3), (0, -1, 6 - i % 2))]])
       for i, w in enumerate((0.25, 0.5, 0.75, 1, 1.25, 1.25, 1.25, 1, 1, 0.75, 0.5, 0.25))},
}
# Vent crab: a walking chimney, no crab legs. The body sits upright in a broken-off vent chimney whose mouth glows; it goes as if on
# crutches on two huge unequal claws: the broad shield claw (its left) that can close the chimney, and the nozzle claw that spits hot water.
MOBS["vent_crab"] = {
    "body": ([0, 6, 0], None, [
        *_layer(5, 5, 6, 4, 4, 6, _VR, "vent_rock"), *_layer(10, 8, 7.5, 5, 5, 7.5, _VR, "vent_rock"), *_layer(18, 6, 6.5, 4.5, 4.5, 6.5, _VR, "vent_rock"),
        ([-3.5, 23.6, -3.5], [7, 0.5, 7], _VR, "vent_mouth"),
        ([-4.5, 24, -6.5], [9, 3, 2.5], _VR, "vent_rock"), ([-4.5, 24, 4], [9, 1.5, 2.5], _VR, "vent_rock"),        # the broken rim
        ([4, 24, -4.5], [2.5, 4.5, 6], _VR, "vent_rock"), ([-6.5, 24, -4.5], [2.5, 2, 9], _VR, "vent_rock"),
        ([5, 12, 3], [4, 5, 4], _VR, "vent_rock", [0, 20, 15]), ([5.5, 17, 4], [2.5, 3, 2.5], _VR, "vent_mouth_small", [0, 20, 15]),  # a side vent
        ([-3.5, 8, -8.2], [7, 6, 1.5], ("1a1414", "2c2020", "0c0808"), None),                                       # the hole it looks out of
        *[([sx * 3 - 1, 4 - n, z], [1.5, n + 1.5, 1.5], _VC, "crab_shell", [0, 0, sx * 14]) for sx in (1, -1) for z, n in ((-3, 2), (1.5, 3))]]),
    "face": ([0, 10.5, -7], "body", [([-2.75, 8.5, -9.5], [5.5, 3.5, 3], _VC, "crab_shell"), ([-1.5, 7.2, -9.8], [1.2, 2, 1], _VS, None, [0, 0, 12]), ([0.3, 7.2, -9.8], [1.2, 2, 1], _VS, None, [0, 0, -12])]),
    **{f"stalk_{n}": ([sx * 1.7, 11.5, -8.5], "face", [([sx * 1.7 - 0.5, 11.5, -9], [1, h, 1], _VC, None), ([sx * 1.7 - 1.1, 11.5 + h, -9.6], [2.2, 2.2, 2.2], _VS, "crab_eye")], [18, 0, sx * 22])
       for n, sx, h in (("l", 1, 3.5), ("r", -1, 2.5))},
    # shield claw: thick upper arm out to the elbow, forearm down, the plate set upright beside the body
    "arm_l": ([6, 15, -1], "body", [_strut((5.5, 15), (13, 19), 4, -1, _VC, "crab_shell"), ([11, 16.5, -3.5], [5, 5, 5], _VC, "crab_shell")]),
    "fore_l": ([13.5, 18, -1], "arm_l", [_strut((13.5, 18), (14.5, 9), 3.5, -1, _VC, "crab_shell")]),
    "claw_l": ([14.5, 9, -1], "fore_l", [([8, 1, -5.5], [13, 10, 3], _VC, "shield"), ([9.5, 0, -5.2], [10, 13, 2.5], _VC, "shield"), ([12.5, 4, -6.5], [4, 4, 1.5], _VS, "crab_shell"),
                                        ([10, 0, -2.5], [9, 3, 4], _VC, "crab_shell")]),
    "thumb_l": ([19, 2, -1], "claw_l", [([18, 0, -4], [3, 9, 3.5], _VS, "claw_teeth", [0, 0, 8])]),
    # nozzle claw: slimmer, a long barrel with a glowing mouth between two pincer tips
    "arm_r": ([-6, 16, -1], "body", [_strut((-5.5, 16), (-11.5, 20.5), 3, -1, _VC, "crab_shell"), ([-13.5, 18.5, -3], [4, 4, 4], _VC, "crab_shell")]),
    "fore_r": ([-11.5, 20, -1], "arm_r", [_strut((-11.5, 20), (-12.5, 13), 3, -1, _VC, "crab_shell")]),
    "claw_r": ([-12.5, 13, -1], "fore_r", [([-15.5, 5, -4], [6, 9, 6], _VC, "crab_shell"), ([-15, 3, -3.5], [5, 2, 5], _VR, "nozzle"), ([-16, 9, -4.5], [7, 2, 7], _VS, None)]),
    "tip_r1": ([-14.5, 5, -1], "claw_r", [([-16, -0.2, -2.2], [2, 5.5, 2.4], _VS, "claw_teeth", [0, 0, -6])]),
    "tip_r2": ([-10.5, 5, -1], "claw_r", [([-11, -0.2, -2.2], [2, 5.5, 2.4], _VS, "claw_teeth", [0, 0, 6])]),
}
# Echo hunter: umbrella and spear. Eyeless, it hangs upright in the water, nose up. Eight rib plates lie along its body, dark outside,
# lit inside; to click it opens them into a bowl, to strike it folds them tight and tips over into a spear.
MOBS["echo_hunter"] = {
    "body": ([0, 20, 0], None, []),
    "core": ([0, 20, 0], "body", [*_layer(25, 9, 2.5, 1.5, 1.5, 2.5, _EH, "echo_skin"), *_layer(14, 11, 3, 2, 2, 3, _EH, "echo_skin"), *_layer(7, 7, 2.25, 1.25, 1.25, 2.25, _EH, "echo_skin"),
                                 ([-1.25, 34, -1.25], [2.5, 4, 2.5], _EHP, "echo_plate"), ([-0.75, 38, -0.75], [1.5, 5, 1.5], _EHS, None), ([-0.4, 43, -0.4], [0.8, 4, 0.8], _EHS, "echo_tip")]),
    "tail": ([0, 7, 0], "core", [([-1, 1, -1], [2, 6, 2], _EH, "echo_skin")]),
    **{f"fluke{i}": ([0, 2, 0], "tail", [([-0.4, -5, 0.5], [0.8, 8, 3.5], _EHP, "echo_plate"), ([-0.4, -7, 2.5], [0.8, 6, 2.5], _EHP, "echo_plate")], [0, 120 * i, 0]) for i in range(3)},
    **{f"rib{i}": ([0, 33, 0], "core", [], [0, 45 * i, 0]) for i in range(8)},
    **{f"plate{i}": ([0, 33, -2], f"rib{i}", [([-1.75, 21, -3.4], [3.5, 12.5, 0.8], _EHP, "echo_plate"), ([-0.4, 21, -4], [0.8, 12, 0.7], _EHS, None)]) for i in range(8)},
    **{f"fan{i}": ([0, 21.5, -3], f"plate{i}", [([-3, 11, -3.3], [6, 10.5, 0.6], _EHP, "echo_web"), ([-0.3, 9.5, -3.7], [0.6, 12, 0.6], _EHS, None)]) for i in range(8)},
}
# Rift eel: a jack-in-the-box. A flat broad ribbon folded like an accordion under the ice, on top a mouth like a bear trap that points
# straight up; when the ice breaks it unfolds with a jerk. Built upright, tail at the bottom.
_RN, _RL = 6, 10
MOBS["rift_eel"] = {
    "body": ([0, 8, 0], None, []),
    "chain": ([0, 0, 0], "body", []),
    "tail": ([0, 1, 0], "chain", [([-2.5, -7, -0.5], [5, 8, 1], _REF, "rift_fin"), ([-1.5, -10, -0.5], [3, 3, 1], _REF, "rift_fin")]),
    **{f"b{i}": ([0, 1 + i * _RL, 0], "chain" if i == 0 else f"b{i - 1}", [
        ([-w, 1 + i * _RL, -1.1], [2 * w, _RL, 2.2], _RE, "rift_ribbon"),
        *[([w if sx > 0 else -w - f_, 1.5 + i * _RL, -0.35], [f_, _RL - 1, 0.7], _REF, "rift_fin") for sx in (1, -1)]])
       for i, (w, f_) in enumerate(((3, 2), (4, 2.5), (5, 3), (5.5, 3), (5.5, 2.5), (4.5, 2)))},
    "head": ([0, 1 + _RN * _RL, 0], f"b{_RN - 1}", [([-4.5, 61, -2.5], [9, 5, 5], _RE, "rift_head"), ([-2.5, 64.5, -2], [5, 2, 4], ("5a1420", "8a2a34", "2a060c"), "gullet"),
                                                   *[([sx * 4.75 - 1, 62, -1.25], [2, 2.5, 2.5], _RE, "rift_eye") for sx in (1, -1)]]),
    # the trap: two half rings hinged at the back of the head, teeth standing on them
    **{f"jaw_{n}": ([0, 65, sz * 1.5], "head", [
        ([-6, 65, sz * 2 - 0.75], [1.75, 8, 1.5], _REJ, "bone"), ([4.25, 65, sz * 2 - 0.75], [1.75, 8, 1.5], _REJ, "bone"), ([-6, 72, sz * 2 - 0.75], [12, 1.75, 1.5], _REJ, "bone"),
        *[([x - 0.5, 72, sz * 2 - 0.5 - sz * 1.6], [1, 1, 2.6], ("ffffff", "ffffff", "cfc8b0"), None) for x in (-4.5, -1.5, 1.5, 4.5)],
        *[([sx * 5.1 - 0.4, y, sz * 2 - 0.5 - sz * 1.4], [0.8, 0.8, 2.2], ("ffffff", "ffffff", "cfc8b0"), None) for sx in (1, -1) for y in (67, 69.5)],
        ([-4.25, 65, sz * 2 - 0.2], [8.5, 7, 0.4], ("4a1626", "74283a", "240810"), "gullet")]) for n, sz in (("f", -1), ("b", 1))},
}
# Plume colony: one creature, many pipes. Eight chitin tubes of different heights like organ pipes in a mound of silt, each with a red
# feather plume, round a wider one with a crown of six long petals that claps shut.
_PTUBES = ((-7, -4, 15), (-3, -8, 9), (4, -7, 12), (8, -2, 18), (7, 5, 10), (1, 8, 20), (-5, 6, 24), (-9, 2, 11))
MOBS["plume_colony"] = {
    "mound": ([0, 0, 0], None, [([-10, 0, -8], [20, 1.5, 16], _PM, "silt"), ([-8, 0, -11], [16, 1.5, 22], _PM, "silt"), ([-7, 1.5, -6], [14, 1.5, 12], _PM, "silt"), ([-5, 1.5, -8], [10, 1, 16], _PM, "silt")]),
    **{f"t{i}": ([x, 0, z], "mound", [([x - 1.5, 0, z - 1.5], [3, h, 3], _PT, "tube"), ([x - 1.9, h - 1.5, z - 1.9], [3.8, 1.5, 3.8], _PT, "tube_rim")],
                 [-z * 0.9, 0, x * 0.9]) for i, (x, z, h) in enumerate(_PTUBES)},
    **{f"p{i}": ([x, h - 1, z], f"t{i}", [([x - 0.75, h - 1, z - 0.75], [1.5, 4, 1.5], _PR, None),
                                         *[([x - 3, h + 1, z - 0.25], [6, 6, 0.5], _PR, "plume", [0, a, 0]) for a in (0, 60, 120)]]) for i, (x, z, h) in enumerate(_PTUBES)},
    "crown": ([0, 3, 0], "mound", [([-3, 2, -3], [6, 7, 6], _PT, "tube"), ([-3.6, 8, -3.6], [7.2, 1.5, 7.2], _PT, "tube_rim"), ([-2.2, 9.2, -2.2], [4.4, 0.6, 4.4], _PR, "gullet")]),
    **{f"o{i}": ([0, 9.5, 0], "crown", [], [0, 60 * i, 0]) for i in range(6)},
    **{f"petal{i}": ([0, 9.5, -2.6], f"o{i}", [([-1.75, 9.5, -3.2], [3.5, 8, 1.2], _PR, "petal")]) for i in range(6)},
    **{f"hook{i}": ([0, 17, -2.6], f"petal{i}", [([-1.25, 17, -3.1], [2.5, 5, 1], _PR, "petal"), ([-0.5, 21.5, -2.9], [1, 2.5, 0.7], ("fff4e4", "ffffff", "d8c0a8"), "petal_tip")]) for i in range(6)},
}
# Boss of the vent field under Conamara: the vent kraken, a living field of vents (drawn 4 times its model size). Its mantle is a crag with five
# smoking chimneys; a single huge slit eye opens behind an armoured lid only when it can be hurt. Eight arms of seven pieces, posed by the
# renderer (client/KrakenRenderer), end in claw, club, shovel and lure in turn.
KRAKEN_ENDS = ("claw", "club", "shovel", "lure")
_KW = (7.5, 6.6, 5.8, 5, 4.2, 3.4, 2.6)
_KROOT, _KSEG = 8, 9


def _kraken_end(kind, z):
    """What an arm ends in, from z outwards (to -z), the arm's middle at y 4."""
    if kind == "claw":
        return [([-1.5, 2.5, z - 3], [3, 3, 3], _KH, "kraken_hide"), *[([sx * 1.5 - 0.75, 3, z - 8.5], [1.5, 2, 6.5], _VS, "claw_teeth", [0, -sx * 16, 0]) for sx in (1, -1)],
                ([-0.75, 4.6, z - 8], [1.5, 1.5, 6], _VS, "claw_teeth", [14, 0, 0])]
    if kind == "club":
        return [([-3, 1, z - 6], [6, 6, 6], _VR, "vent_rock"), ([-2, 0, z - 7], [4, 8, 8], _VR, "vent_rock"),
                *[([x - 0.6, y - 0.6, zz - 0.6], [1.2, 1.2, 1.2], _VS, None, [45, 0, 45]) for x, y, zz in ((3, 4, z - 3), (-3, 4, z - 3), (0, 8, z - 3), (0, 4, z - 7), (0, 0, z - 3))]]
    if kind == "shovel":
        return [([-2, 3, z - 3], [4, 2, 3], _KH, "kraken_hide"), ([-4.5, 3.4, z - 9], [9, 1.2, 6.5], _KA, "kraken_plate"), ([-3.5, 3.4, z - 11], [7, 1.2, 2], _KA, "kraken_plate"),
                *[([sx * 4.5 - 0.5, 3.4, z - 9], [1, 2.4, 6], _KA, "kraken_plate") for sx in (1, -1)]]
    return [([-0.6, 3.4, z - 4], [1.2, 1.2, 4], _KH, None), ([-0.5, 3.4, z - 4.6], [1, 7, 1], _KH, None), ([-0.5, 9.6, z - 9], [1, 1, 5], _KH, None), ([-0.3, 8.6, z - 8.6], [0.6, 1.2, 0.6], _KH, None),
            ([-2, 7.8, z - 10.3], [4, 1, 4], _KH, "lantern_cap"), ([-1.75, 3.8, z - 10], [3.5, 4, 3.5], _LJB, "lantern"),
            *[([dx - 0.2, 0.8, z - 8.4 + dz], [0.4, 3, 0.4], _KH, "cord") for dx, dz in ((-1, 0), (1, 0.4), (0, -1))]]


def _pipe(x, y, z, h, r, cols, detail):
    """An eight-sided pipe standing at x, z: two crossed boxes."""
    return [([x - a, y, z - b], [2 * a, h, 2 * b], cols, detail) for a, b in ((r, r * 0.65), (r * 0.65, r))]


# x, y, z of the foot, height, radius: the chimneys on its mantle (smoke: mob/VentKraken.CHIMNEYS)
_KCHIM = ((0, 41, 2, 12, 3.5), (10, 33, 0, 9, 2.75), (-10.5, 31, 2, 12, 2.75), (6, 36, 9, 9, 2.5), (-4, 35, 11, 11, 2.5))
MOBS["vent_kraken"] = {
    # low ring the arms come from with the webs between them, a narrower head with the eye, and over it the pear-shaped mantle leaning back
    "body": ([0, 2, 0], None, [
        *_layer(0, 6, 10.5, 7, 7, 10.5, _KH, "kraken_hide"), *_layer(6, 13, 9.5, 6.5, 6.5, 9.5, _KH, "kraken_hide"),
        ([-7, 5.5, -11.4], [14, 13.5, 2.5], ("2a1420", "44202e", "140810"), None),                          # the socket
        ([-8, 18, -12.4], [16, 2.5, 5], _KA, "kraken_plate"), ([-7.5, 3.4, -12.2], [15, 2.5, 4], _KA, "kraken_plate")]),
    **{f"web{i}": ([0, 3, 0], "body", [([-4, 2.2, -15.5], [8, 1.2, 6], _KU, "kraken_web"), ([-2.5, 2.4, -18.5], [5, 0.9, 3], _KU, "kraken_web")], [0, 45 * i, 0]) for i in range(8)},
    "mantle": ([0, 18, 2], "body", [
        *_layer(17, 4, 11, 7.5, 7.5, 11, _KH, "kraken_hide"), *_layer(21, 5, 14, 9.5, 9.5, 14, _KH, "kraken_hide"), *_layer(26, 9, 15.5, 10.5, 10.5, 15.5, _KH, "kraken_hide"),
        *_layer(35, 5, 13, 8.5, 8.5, 13, _KH, "kraken_hide"), *_layer(40, 3, 8.5, 5.5, 5.5, 8.5, _KH, "kraken_hide"),
        *[([x - 2.5, y, z - 2.5], [5, h, 5], _VR, "vent_rock", [0, r, 0]) for x, y, z, h, r in ((13.5, 22, 5, 8, 20), (-13.5, 23, -2, 7, -15), (8, 20, 12, 9, 40), (-7, 19, 13, 9, 30), (3, 27, -14.5, 5, 45), (-6, 33, -11, 6, 20))]],
        [-13, 0, 0]),
    "eye": ([0, 12, -9], "body", [([-5.5, 6.5, -13], [11, 11, 4], (KRAKEN_EYE, "ffe9a0", "b0541a"), "kraken_eye"), ([-4, 8, -13.8], [8, 8, 1], (KRAKEN_EYE, "ffe9a0", "b0541a"), "kraken_eye")]),
    "lid_up": ([0, 18.5, -9.5], "body", [([-6.75, 11.8, -14.8], [13.5, 7, 1.6], _KA, "kraken_plate"), ([-5, 14, -15.6], [10, 4.5, 1], _KA, "kraken_plate")]),
    "lid_low": ([0, 5.5, -9.5], "body", [([-6.75, 5, -14.8], [13.5, 7, 1.6], _KA, "kraken_plate"), ([-5, 5.2, -15.4], [10, 4, 1], _KA, "kraken_plate")]),
    **{f"vent{i}": ([x, y, z], "mantle", [*_pipe(x, y - 4, z, h * 0.55 + 4, r, _VR, "vent_rock"), *_pipe(x, y + h * 0.55, z, h * 0.45, r * 0.75, _VR, "vent_rock"),
                                          ([x - r * 0.55, y + h - 0.1, z - r * 0.55], [r * 1.1, 0.4, r * 1.1], _VR, "vent_mouth")], [-z * 0.8, 0, x * 1.6])
       for i, (x, y, z, h, r) in enumerate(_KCHIM)},
    # each arm: a{i} its fixed direction, aim{i} turns it to its target, a{i}_0..6 the pieces (client/KrakenRenderer, mob/KrakenArm)
    **{f"a{i}": ([0, 4, 0], "body", [], [0, 45 * i + 22.5, 0]) for i in range(8)},
    **{f"aim{i}": ([0, 4, -_KROOT], f"a{i}", []) for i in range(8)},
    **{f"a{i}_{j}": ([0, 4, -_KROOT - _KSEG * j], f"aim{i}" if j == 0 else f"a{i}_{j - 1}", [
        ([-w / 2, 4 - w / 2, -_KROOT - _KSEG * (j + 1) - 0.4], [w, w, _KSEG + 0.8], _KH, "kraken_hide"),
        ([-w * 0.32, 4 - w / 2 - 0.5, -_KROOT - _KSEG * (j + 1)], [w * 0.64, 0.6, _KSEG], _KU, "suckers"),
        *([([-w * 0.25, 4 + w / 2 - 0.3, -_KROOT - _KSEG * j - 6], [w * 0.5, 1.6, 3], _VR, "vent_rock")] if j < 5 else [])]) for i in range(8) for j, w in enumerate(_KW)},
    **{f"end{i}": ([0, 4, -_KROOT - _KSEG * 7], f"a{i}_6", _kraken_end(KRAKEN_ENDS[i % 4], -_KROOT - _KSEG * 7)) for i in range(8)},
}


def _string(length, theta, alpha, wave, turns, tilt=0):
    """The jelly's string as a coil that breathes, turns round itself (turns per loop) and passes a wave of light down its lanterns."""
    coil = lambda t: _coil(theta + 5 * _s(t, length), alpha + 2 * _s(t, length, 0.3), _LL)
    return {"spin": {"rotation": lambda t: [tilt, 360 * turns * t / length, 0]},
            "s0": {"rotation": lambda t: coil(t)[0], "position": lambda t: [a + b for a, b in zip(coil(t)[1], [0, 46 if alpha else 0, 0])]},
            **{f"s{i}": {"rotation": lambda t: coil(t)[2]} for i in range(1, _LN)},
            "float": {"scale": lambda t: [1 + 0.12 * _b(t, length / 4)] * 3},
            **{f"l{i}": {"rotation": lambda t, i=i: [-alpha + 9 * _s(t, length / 2, -0.09 * i), 0, 8 * _s(t, length / 3, -0.13 * i)],
                         "scale": lambda t, i=i: [0.82 + 0.5 * _b(t, wave, -i / _LN) ** 3] * 3} for i in range(_LN)}}


MOB_ANIMS["lantern_jelly"] = {
    # a corkscrew hanging in the water: turns slowly round itself, coils and uncoils, the light runs from the float down to the end
    "misc.idle": _anim(12.0, _string(12.0, 54, -30, 3, 1), n=48),
    "move.walk": _anim(6.0, _string(6.0, 46, -36, 2, 1, 18), n=36),
    # fed: closed into a ring round the diver
    "ring": _anim(8.0, _string(8.0, 30, 0, 2, 1), n=36),
}
_swing = lambda t, L_, ph=0: _s(t, L_, ph)
MOB_ANIMS["vent_crab"] = {
    # resting: the chimney breathes, the eyestalks look about one after the other, the pincers open and close, the mouthparts chew
    "misc.idle": _anim(5.0, {
        "body": {"position": lambda t: [0, 0.4 * _s(t, 2.5), 0], "rotation": lambda t: [0, 0, 1.2 * _s(t, 5)]},
        "stalk_l": {"rotation": lambda t: [12 * _bump(t, 1.2, 0.5), 0, 14 * _s(t, 5) + 20 * _bump(t, 3.6, 0.3)]},
        "stalk_r": {"rotation": lambda t: [-10 * _bump(t, 2.6, 0.5), 0, -12 * _s(t, 5, 0.2) - 18 * _bump(t, 1.5, 0.3)]},
        "face": {"position": lambda t: [0, 0, -0.6 * _bump(t, 3.2, 0.5)]},
        "thumb_l": {"rotation": lambda t: [0, 0, 14 * _bump(t, 2, 0.4)]},
        "tip_r1": {"rotation": lambda t: [0, 0, 16 * _bump(t, 4, 0.25)]}, "tip_r2": {"rotation": lambda t: [0, 0, -16 * _bump(t, 4, 0.25)]},
        "arm_l": {"rotation": lambda t: [0, 0, -1.2 * _s(t, 5)]}, "arm_r": {"rotation": lambda t: [0, 0, -1.2 * _s(t, 5)]},
    }, n=40),
    # on crutches: both claws reach forward (the big one a little later), plant, and the chimney swings through between them
    "move.walk": _anim(1.6, {
        "body": {"position": lambda t: [0, 1.6 * _b(t, 1.6, 0.05), -1.5 * _s(t, 1.6)], "rotation": lambda t: [-11 * _s(t, 1.6, 0.1), 0, 3 * _s(t, 1.6, 0.2)]},
        "arm_l": {"rotation": lambda t: [-26 * _s(t, 1.6, 0.42), 0, 10 * max(0, _s(t, 1.6, 0.2))]}, "fore_l": {"rotation": lambda t: [-14 * max(0, _s(t, 1.6, 0.2)), 0, 0]},
        "arm_r": {"rotation": lambda t: [-32 * _s(t, 1.6, 0.5), 0, -12 * max(0, _s(t, 1.6, 0.28))]}, "fore_r": {"rotation": lambda t: [-16 * max(0, _s(t, 1.6, 0.28)), 0, 0]},
        "stalk_l": {"rotation": lambda t: [14 * _s(t, 1.6, 0.6), 0, 6]}, "stalk_r": {"rotation": lambda t: [14 * _s(t, 1.6, 0.65), 0, -6]},
    }, n=16),
    # the nozzle claw comes up and points forward, the shield props the body; it trembles with the pressure
    "jet": _anim(1.0, {
        "body": {"rotation": lambda t: [-6, 14, 0], "position": lambda t: [0.15 * _s(t, 0.1), -1, 0]},
        "arm_r": {"rotation": lambda t: [-30 + 1.5 * _s(t, 0.125), -14, 0]}, "fore_r": {"rotation": lambda t: [-58, 0, 0]},
        "tip_r1": {"rotation": lambda t: [0, 0, 28]}, "tip_r2": {"rotation": lambda t: [0, 0, -28]},
        "arm_l": {"rotation": lambda t: [16, -14, 6]}, "stalk_l": {"rotation": lambda t: [22, 0, -10]}, "stalk_r": {"rotation": lambda t: [22, 0, 10]},
    }, n=16),
    # shut: sinks to the ground and lays the shield over the chimney's mouth, eyes pulled in
    "guard": _anim(2.0, {
        "body": {"position": lambda t: [0, -4.4 + 0.15 * _s(t, 1), 0]},
        "arm_l": {"rotation": lambda t: [0, 0, -28]}, "fore_l": {"rotation": lambda t: [0, 0, -176]}, "claw_l": {"rotation": lambda t: [-90, 0, -156], "position": lambda t: [7, -0.4, 3.5]},
        "arm_r": {"rotation": lambda t: [-12, 0, -34]}, "fore_r": {"rotation": lambda t: [-30, 0, 24]},
        "stalk_l": {"rotation": lambda t: [70, 0, -10]}, "stalk_r": {"rotation": lambda t: [70, 0, 10]}, "face": {"position": lambda t: [0, 0, 2]},
    }, n=8),
}


def _bowl(open_, curl, tremble=0):
    """The echo hunter's plates: opened by open_ degrees at the nose, their outer halves curled in by curl."""
    return {**{f"plate{i}": {"rotation": lambda t, i=i: [-open_ + tremble * _s(t, 0.25, i / 8), 0, 0]} for i in range(8)},
            **{f"fan{i}": {"rotation": lambda t: [curl, 0, 0]} for i in range(8)}}


MOB_ANIMS["echo_hunter"] = {
    # hanging nose up: sways like a buoy, the closed plates breathe one after the other, the flukes hardly stir
    "misc.idle": _anim(4.0, {
        "body": {"rotation": lambda t: [3 * _s(t, 4), 0, 3 * _s(t, 4, 0.25)], "position": lambda t: [0, 0.8 * _s(t, 4), 0]},
        "tail": {"rotation": lambda t: [6 * _s(t, 4, -0.2), 0, 6 * _s(t, 4, 0.05)]},
        **{f"plate{i}": {"rotation": lambda t, i=i: [-4 - 5 * _b(t, 2, -i / 8), 0, 0]} for i in range(8)},
        **{f"fan{i}": {"rotation": lambda t, i=i: [3 + 4 * _b(t, 2, -i / 8 - 0.1), 0, 0]} for i in range(8)}}, n=32),
    # the click: the umbrella flies open into a bowl, lit inside, and trembles with the sound
    "open": _anim(1.0, {"body": {"rotation": lambda t: [0, 0, 0]}, "tail": {"rotation": lambda t: [0, 0, 0]}, **_bowl(78, -42, 3)}, n=16),
    # the spear: everything folded tight, tipped over, the flukes beat
    "spear": _anim(0.5, {"body": {"rotation": lambda t: [90, 0, 0], "position": lambda t: [0, -12, 0]}, "tail": {"rotation": lambda t: [0, 0, 26 * _s(t, 0.5)]}, **_bowl(-1, -2)}, n=12),
}
MOB_ANIMS["echo_hunter"]["move.walk"] = MOB_ANIMS["echo_hunter"]["misc.idle"]
_ribbon = lambda length, amp: {f"b{i}": {"rotation": lambda t, i=i: [amp * (1.2 - 0.12 * i) * _s(t, length, 0.14 * i), 0, 0]} for i in range(_RN)}
_trap = lambda f: {"jaw_f": {"rotation": lambda t: [f(t), 0, 0]}, "jaw_b": {"rotation": lambda t: [-f(t), 0, 0]}}
MOB_ANIMS["rift_eel"] = {
    # lurking: folded in zigzag like an accordion, the trap wide open towards the ice; the folds breathe, now and then the jaws twitch
    "misc.idle": _anim(4.0, {
        "chain": {"position": lambda t: [0, 1, 0]},
        **{f"b{i}": {"rotation": lambda t, i=i: [(76 if i == 0 else 152 if i % 2 == 0 else -152) - (5 if i % 2 == 0 else -5) * _b(t, 2, -0.08 * i), 0, 0]} for i in range(_RN)},
        "head": {"rotation": lambda t: [76 - 3 * _b(t, 2), 0, 0]}, "tail": {"rotation": lambda t: [-70, 0, 14 * _s(t, 4)]},
        **_trap(lambda t: 74 + 8 * _bump(t, 2.6, 0.2))}, n=40),
    # swimming: stretched out flat, a wave runs down the ribbon, the trap half shut
    "move.walk": _anim(1.2, {"body": {"rotation": lambda t: [90, 0, 0]}, "chain": {"position": lambda t: [0, -30, 0]},
                             **_ribbon(1.2, 17), "head": {"rotation": lambda t: [-8 * _s(t, 1.2, 0.8), 0, 0]}, "tail": {"rotation": lambda t: [30 * _s(t, 1.2, -0.15), 0, 0]},
                             **_trap(lambda t: 24 + 6 * _s(t, 1.2))}, n=16),
    # the jack-in-the-box: shot up out of its folds, jaws agape
    "spring": _anim(1.0, {"chain": {"position": lambda t: [0, 1, 0]}, **{f"b{i}": {"rotation": lambda t, i=i: [(7 if i % 2 == 0 else -7) + 4 * _s(t, 0.5, 0.15 * i), 0, 0]} for i in range(_RN)},
                          "tail": {"rotation": lambda t: [0, 0, 10 * _s(t, 0.5)]}, **_trap(lambda t: 62)}, n=12),
    # holding on: the trap shut on its prey, the ribbon thrashing below it
    "grip": _anim(0.8, {"chain": {"position": lambda t: [0, -20, 0]}, **_ribbon(0.8, 22), "tail": {"rotation": lambda t: [35 * _s(t, 0.8, -0.15), 0, 0]}, **_trap(lambda t: -6 + 5 * _s(t, 0.4))}, n=16),
}


def _shrink(side):
    """The colony ducks: tube after tube, those on the side the danger comes from first (0 front, 1 its left, 2 back, 3 right)."""
    dx, dz = ((0, -1), (1, 0), (0, 1), (-1, 0))[side]
    late = lambda x, z: 0.3 * (1 - (x * dx + z * dz) / 9)  # seconds
    ease = lambda t, at: 0 if t < at else min(1, (t - at) / 0.18)
    return (1.0, {**{f"p{i}": {"position": _curve(1.0, lambda t, x=x, z=z: [0, -8 * ease(t, late(x, z)), 0], 20),
                               "scale": _curve(1.0, lambda t, x=x, z=z: [1 - 0.75 * ease(t, late(x, z)), 1 - 0.2 * ease(t, late(x, z)), 1 - 0.75 * ease(t, late(x, z))], 20)} for i, (x, z, h) in enumerate(_PTUBES)},
                  **{f"t{i}": {"position": _curve(1.0, lambda t, x=x, z=z, h=h: [0, -0.55 * h * ease(t, late(x, z) + 0.06), 0], 20)} for i, (x, z, h) in enumerate(_PTUBES)},
                  "crown": {"position": _curve(1.0, lambda t: [0, -4.5 * ease(t, 0.35), 0], 20)},
                  **{f"petal{i}": {"rotation": _curve(1.0, lambda t: [70 - 76 * ease(t, 0.3), 0, 0], 20)} for i in range(6)},
                  **{f"hook{i}": {"rotation": _curve(1.0, lambda t: [30 - 48 * ease(t, 0.3), 0, 0], 20)} for i in range(6)}})


MOB_ANIMS["plume_colony"] = {
    # filtering: the plumes nod one after the other as if in a slow current, the crown lies open and its petals curl
    "misc.idle": _anim(6.0, {
        **{f"p{i}": {"rotation": lambda t, i=i, x=x: [9 * _s(t, 3, 0.05 * x), 0, 7 * _s(t, 6, 0.3 + 0.05 * x)], "scale": lambda t, i=i: [1 + 0.1 * _b(t, 3, i / 8), 1, 1 + 0.1 * _b(t, 3, i / 8)]} for i, (x, z, h) in enumerate(_PTUBES)},
        **{f"t{i}": {"rotation": lambda t, x=x: [1.5 * _s(t, 3, 0.05 * x), 0, 0]} for i, (x, z, h) in enumerate(_PTUBES)},
        **{f"petal{i}": {"rotation": lambda t, i=i: [70 + 6 * _s(t, 3, i / 6), 0, 0]} for i in range(6)},
        **{f"hook{i}": {"rotation": lambda t, i=i: [25 + 14 * _s(t, 3, i / 6 - 0.1), 0, 0]} for i in range(6)}}, n=36),
    **{f"shrink_{side}": _shrink(side) for side in range(4)},
    # snap: the crown shoots up and claps shut over its prey, then holds
    "snap": (0.5, {"crown": {"position": _curve(0.5, lambda t: [0, 7 * min(1, t / 0.12), 0], 10)},
                   **{f"petal{i}": {"rotation": _curve(0.5, lambda t: [70 - 72 * min(1, max(0, t - 0.08) / 0.12), 0, 0], 10)} for i in range(6)},
                   **{f"hook{i}": {"rotation": _curve(0.5, lambda t: [25 - 50 * min(1, max(0, t - 0.1) / 0.12), 0, 0], 10)} for i in range(6)}}),
}
MOB_ANIMS["plume_colony"]["move.walk"] = MOB_ANIMS["plume_colony"]["misc.idle"]
_mantle = lambda length, amp: {
                               "mantle": {"rotation": lambda t: [3 * _s(t, length, 0.1), 0, 2.5 * _s(t, 2 * length)], "scale": lambda t: [1 + amp * _b(t, length), 1 + amp * _b(t, length, 0.5), 1 + amp * _b(t, length)]},
                               **{f"web{i}": {"rotation": lambda t, i=i: [5 * _s(t, length, i / 8), 0, 0]} for i in range(8)},
                               **{f"vent{i}": {"rotation": lambda t, i=i: [2 * _s(t, length, 0.15 * i), 0, 2 * _s(t, length, 0.15 * i + 0.25)]} for i in range(5)}}
MOB_ANIMS["vent_kraken"] = {
    # the mantle breathes, the chimneys sway; the lid shut. "gaze": lid drawn back, the eye searching. The arms are the renderer's.
    "misc.idle": _anim(12.0, _mantle(6.0, 0.04), n=48),
    "gaze": _anim(4.0, {**_mantle(2.0, 0.05), "lid_up": {"rotation": lambda t: [-30, 0, 0], "position": lambda t: [0, 6, 2]}, "lid_low": {"rotation": lambda t: [28, 0, 0], "position": lambda t: [0, -5, 2]},
                        "eye": {"rotation": lambda t: [3 * _s(t, 2), 6 * _s(t, 4), 0], "scale": lambda t: [1 - 0.12 * _bump(t, 3, 0.3), 1, 1]}}, n=32),
}
MOB_ANIMS["vent_kraken"]["move.walk"] = MOB_ANIMS["vent_kraken"]["misc.idle"]
MOB_BOUNDS.update({"lantern_jelly": (4, 1.6), "vent_crab": (3, 0.9), "echo_hunter": (4, 1.4), "rift_eel": (6, 2), "plume_colony": (3, 0.9), "vent_kraken": (12, 1.5)})


def _paint_europa(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """Paints one cube of Europa's creatures (over the painted ground of mobs()); False if the detail is not one of theirs."""
    every = [*sides, f["top"], f["bottom"]]
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    off = lambda x, y: (t.im.putpixel((x, y), (0, 0, 0, 0)))
    if detail == "lantern":  # a glass drop full of light, brightest in the middle, thin ribs
        for r in every:
            cx, cy, m = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2, max(r[2] - r[0], r[3] - r[1]) / 2 or 1
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy) / m
                glow(x, y, "ffffff" if d < 0.35 else LANTERN_HI if d < 0.65 else LANTERN if (x - r[0]) % 3 else _mix(LANTERN, lo, 0.5))
    elif detail == "lantern_cap":  # the hood over a lantern, its rim lit from below
        for r in sides:
            for x in range(r[0], r[2] + 1):
                glow(x, r[3], LANTERN if (x - r[0]) % 2 else LANTERN_HI)
    elif detail == "cord":  # a thread with a spark every few pixels
        for r in every:
            for x, y in cells(r):
                if (x * 3 + y * 5) % 8 == 0:
                    glow(x, y, LANTERN)
    elif detail == "float":
        for r in every:
            for x, y in cells(r):
                if (x - r[0]) % 4 == 1:
                    glow(x, y, LANTERN if (y - r[1]) % 3 else LANTERN_HI)
    elif detail == "vent_rock":  # the vents' own stone: mineral crusts in rust and sulphur, pits, glowing cracks
        for r in [*sides, f["top"]]:
            area = (r[2] - r[0] + 1) * (r[3] - r[1] + 1)
            for _ in range(area // 14):
                x, y, c = rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.choice(("7a4a2c", "a8783a", "26282c", "26282c", "5a4a3c", "8a8f98"))
                t.px(x, y, c).px(min(r[2], x + 1), y, _mix(c, lo, 0.4))
            for _ in range(max(1, area // 220) if area > 60 else 0):
                x, y = rnd.randint(r[0] + 1, max(r[0] + 1, r[2] - 1)), rnd.randint(r[1], (r[1] + r[3]) // 2)
                for i in range(rnd.randint(5, 13)):
                    if not (r[0] <= x <= r[2] and y <= r[3]):
                        break
                    if x < r[2]:
                        t.px(x + 1, y, "1a0e0a")
                    glow(x, y, MAGMA_HI if i % 5 == 2 else MAGMA if i % 3 else MAGMA_LO)
                    x, y = x + rnd.choice((-1, 0, 0, 1)), y + rnd.choice((0, 1, 1))
    elif detail in ("vent_mouth", "vent_mouth_small"):  # looking down into the glow
        for r in every:
            cx, cy, m = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2, min(r[2] - r[0], r[3] - r[1]) / 2 or 1
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy) / m + rnd.random() * 0.25
                if d < 1.05:
                    glow(x, y, "fff2c0" if d < 0.4 else MAGMA_HI if d < 0.65 else MAGMA if d < 0.9 else MAGMA_LO)
                else:
                    t.px(x, y, "1a0e0a")
    elif detail in ("crab_shell", "shield"):  # rust-red shell: knobs with a lit edge, crusts of vent mineral
        for r in [*sides, f["top"]]:
            for _ in range((r[2] - r[0] + 1) * (r[3] - r[1] + 1) // 26):
                x, y = rnd.randint(r[0], max(r[0], r[2] - 1)), rnd.randint(r[1], max(r[1], r[3] - 1))
                t.px(x, y, _mix(hi, "ffffff", 0.25)).px(min(r[2], x + 1), min(r[3], y + 1), _mix(lo, "000000", 0.3))
        if detail == "shield":  # growth rings and a pale rim on the plate
            for r in (f["front"], f["back"]):
                cx, top = (r[0] + r[2]) / 2, r[1]
                for x, y in cells(r):
                    d = math.hypot(x - cx, (r[3] - y) * 0.9)
                    if d % 5 < 1:
                        t.px(x, y, _mix(lo, "000000", 0.15))
                    elif d % 5 < 2:
                        t.px(x, y, _mix(hi, "ffffff", 0.2))
                for x in range(r[0] + 1, r[2], 3):
                    t.px(x, top, _VS[1])
    elif detail == "crab_eye":
        for r in [*sides, f["top"]]:
            t.rect(*r, "14100e")
            cx, cy = (r[0] + r[2]) // 2, (r[1] + r[3]) // 2
            for dx, dy in ((0, 0), (1, 0), (0, 1), (1, 1)):
                glow(cx + dx, cy + dy, MAGMA_HI if dx + dy else "fff2c0")
    elif detail == "nozzle":  # the barrel's end: hot inside, soot round it
        for r in sides:
            for x in range(r[0], r[2] + 1):
                glow(x, r[3], MAGMA if x % 2 else MAGMA_HI)
                t.px(x, r[3] - 1, "14100e")
        r = f["bottom"]
        for x, y in cells(r):
            edge = x in (r[0], r[2]) or y in (r[1], r[3])
            t.px(x, y, "14100e") if edge else glow(x, y, "fff2c0" if (x + y) % 4 == 0 else MAGMA_HI)
    elif detail == "claw_teeth":  # horn with a serrated dark edge
        for r in sides:
            for y in range(r[1], r[3] + 1, 3):
                t.px(r[0], y, "4a3c26").px(r[2], y, "4a3c26")
            t.rect(r[0], r[3], r[2], r[3], "ffffff")
    elif detail == "echo_skin":  # pale and smooth, a broken line of sense pits down each side, no eyes
        for r in sides:
            cx = (r[0] + r[2]) // 2
            for y in range(r[1] + 1, r[3], 3):
                t.px(cx, y, lo)
                glow(cx, y + 1, _mix(ECHO, base, 0.35))
    elif detail in ("echo_plate", "echo_web"):  # dark ridged outside; the inside is a lit reflector
        for r in [f["front"], f["left"], f["right"]]:
            for y in range(r[1] + 2, r[3], 4):
                t.rect(r[0], y, r[2], y, lo)
        r = f["back"]
        cx = (r[0] + r[2]) / 2
        for x, y in cells(r):
            glow(x, y, "ffffff" if abs(x - cx) < 0.8 else ECHO if (y - r[1]) % 4 < 2 else _mix(ECHO, "1a4a70", 0.65))
        if detail == "echo_web":  # the outer half widens like a petal, round at its end
            for r in (f["front"], f["back"]):
                n, cx = r[3] - r[1] + 1, (r[0] + r[2]) / 2
                for x, y in cells(r):
                    v = (y - r[1] + 0.5) / n
                    if abs(x - cx) > (r[2] - r[0] + 1) / 2 * (0.6 + 0.5 * v if v < 0.75 else math.sqrt(max(0, 1 - ((v - 0.75) / 0.27) ** 2))):
                        off(x, y), g.im.putpixel((x, y), (0, 0, 0, 0))
    elif detail == "echo_tip":
        for r in every:
            for x, y in cells(r):
                glow(x, y, "ffffff")
    elif detail in ("rift_ribbon", "rift_head"):  # night blue, darker bars across, a row of lights along both edges
        for r in (f["front"], f["back"]):
            for y in range(r[1] + 2, r[3] + 1, 5):
                for x in range(r[0] + 2, r[2] - 1):
                    if rnd.random() < 0.8:
                        t.px(x, y, lo)
            for y in range(r[1] + 2, r[3], 5):
                for x in (r[0] + 1, r[2] - 1):
                    glow(x, y, "e4d8ff")
                    glow(x, y + 1, RIFT_GLOW)
    elif detail == "rift_fin":  # a fin with rays, frayed along its outer edge
        for r in (f["front"], f["back"]):
            for y in range(r[1], r[3] + 1):
                if (y - r[1]) % 3 == 0:
                    t.rect(r[0], y, r[2], y, hi)
                elif (y - r[1]) % 3 == 1 and r[2] - r[0] < 8:
                    off(r[0], y), off(r[2], y)
    elif detail == "rift_eye":
        for r in every:
            for x, y in cells(r):
                glow(x, y, "fffbd0" if (x + y) % 3 else "e8d060")
            t.rect((r[0] + r[2]) // 2, r[1], (r[0] + r[2]) // 2, r[3], "141008")
            g.rect((r[0] + r[2]) // 2, r[1], (r[0] + r[2]) // 2, r[3], None)
    elif detail == "bone":
        for r in every:
            for x, y in cells(r):
                if rnd.random() < 0.08:
                    t.px(x, y, lo)
    elif detail == "gullet":  # wet dark flesh, folds
        for r in every:
            for x, y in cells(r):
                if (x + y // 2) % 4 == 0:
                    t.px(x, y, lo)
                elif (x + y // 2) % 4 == 2 and rnd.random() < 0.5:
                    t.px(x, y, hi)
    elif detail in ("tube", "tube_rim"):  # chitin pipe: growth rings, the rim with a lit edge
        for r in sides:
            for y in range(r[1] + 3, r[3], 5 if detail == "tube" else 9):
                t.rect(r[0], y, r[2], y, lo).rect(r[0], min(r[3], y + 1), r[2], min(r[3], y + 1), hi)
            if detail == "tube":
                for _ in range(3):
                    t.px(rnd.randint(r[0], r[2]), rnd.randint((r[1] + r[3]) // 2, r[3]), "8a6a4a")
        if detail == "tube_rim":
            r = f["top"]
            t.rect(r[0] + 1, r[1] + 1, r[2] - 1, r[3] - 1, "2a0c10")
    elif detail == "plume":  # a feather: a quill with barbs standing off it, tips glimmering
        for r in (f["front"], f["back"]):
            cx, n = (r[0] + r[2]) / 2, r[3] - r[1]
            for x, y in cells(r):
                d, v = abs(x - cx), (y - r[1]) / n  # v: 0 at the top
                if d > (r[2] - r[0] + 1) / 2 * math.sqrt(max(0, 1 - (1.15 * v - 0.25) ** 2)) or (int(d) + y) % 3 == 0 and d > 1:
                    off(x, y)
                elif d > (r[2] - r[0]) / 2 - 2 or v < 0.12:
                    glow(x, y, "ff9a8a")
                else:
                    t.px(x, y, _mix(base, lo, v))
        for r in (f["left"], f["right"], f["top"], f["bottom"]):
            for x, y in cells(r):
                off(x, y)
    elif detail in ("petal", "petal_tip"):  # leathery red outside, pale with suckers inside
        r = f["back"]
        for x, y in cells(r):
            t.px(x, y, "f4c0a8" if (x - r[0]) % 4 in (1, 2) and (y - r[1]) % 4 in (1, 2) else "a83040" if detail == "petal" else base)
        for y in range(r[1], r[3] + 1, 3):
            glow(r[0], y, "ff9a8a")
            glow(r[2], y, "ff9a8a")
    elif detail == "silt":
        for r in [*sides, f["top"]]:
            for _ in range((r[2] - r[0] + 1) * (r[3] - r[1] + 1) // 12):
                t.px(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.choice(("4a443a", "8a8270", "3a3c42")))
    elif detail == "kraken_hide":  # plum hide: mottles, wrinkles, barnacles; far apart a glowing crack as on the vents
        for r in [*sides, f["top"]]:
            area = (r[2] - r[0] + 1) * (r[3] - r[1] + 1)
            for _ in range(area // 30):
                x, y = rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3])
                for dx, dy in ((0, 0), (1, 0), (0, 1), (1, 1), (2, 1)):
                    if x + dx <= r[2] and y + dy <= r[3]:
                        t.px(x + dx, y + dy, _mix(lo, base, 0.35))
            for _ in range(area // 90):
                x, y = rnd.randint(r[0], max(r[0], r[2] - 1)), rnd.randint(r[1], max(r[1], r[3] - 1))
                t.px(x, y, "c8b8a8").px(min(r[2], x + 1), y, "8a7a74").px(x, min(r[3], y + 1), "8a7a74")
            for _ in range(area // 500):
                x, y = rnd.randint(r[0] + 1, r[2] - 1), rnd.randint(r[1], (r[1] + r[3]) // 2)
                for i in range(rnd.randint(6, 14)):
                    if r[0] <= x <= r[2] and y <= r[3]:
                        glow(x, y, MAGMA if i % 3 else MAGMA_LO)
                    x, y = x + rnd.choice((-1, 0, 1)), y + rnd.choice((0, 1, 1))
    elif detail == "suckers":
        r = f["bottom"]
        for x, y in cells(r):
            u, v = (x - r[0]) % 5, (y - r[1]) % 5
            t.px(x, y, lo if u in (1, 2, 3) and v in (1, 2, 3) and (u, v) != (2, 2) else hi if (u, v) == (2, 2) else base)
    elif detail == "kraken_web":  # skin between the arms: folds running outwards, a frayed hem
        for r in (f["top"], f["bottom"]):
            for x, y in cells(r):
                t.px(x, y, _mix(base, "5a3a52", 0.75) if (x - r[0]) % 4 < 2 else "3c2438")
        for r in every[:4]:
            t.rect(*r, "3c2438")
    elif detail == "kraken_plate":  # grey armour, chipped edges, a groove inside
        for r in every:
            t.frame(*r, _mix(hi, "ffffff", 0.15))
            if r[2] - r[0] > 5 and r[3] - r[1] > 5:
                t.frame(r[0] + 2, r[1] + 2, r[2] - 2, r[3] - 2, lo)
            for _ in range((r[2] - r[0] + 1) * (r[3] - r[1] + 1) // 40):
                t.px(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.choice((lo, "7a4a2c", "a8783a")))
    elif detail == "kraken_eye":  # burning amber iris with fibres, a tall black slit
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                a, d = math.atan2(y - cy, x - cx), math.hypot(x - cx, y - cy)
                glow(x, y, "fff4c8" if d < 3.5 else KRAKEN_EYE if (int(a * 9) + int(d)) % 3 else "e0701a" if d < 9 else "a83a14")
        r = f["front"]
        cx, cy, n = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2, (r[3] - r[1]) / 2
        for x, y in cells(r):
            if abs(x - cx) < 2.6 * (1 - ((y - cy) / n) ** 2) + 0.4:
                t.px(x, y, "0a0408")
                g.rect(x, y, x, y, None)
    else:
        return False
    return True


# The listening post's cage (Teil 13ze): a copper grating with a lip, four posts, a rail on three sides, a white hood drawn together to the hook;
# the rope (16 px long, stretched by its renderer) goes on from there.
MACHINES += ("winch_cage",)
_WCU, _WWH = ("c8714a", "e69a70", "8f4a2e"), ("d5dade", "f4f7f9", "9aa2a8")
MOBS["winch_cage"] = {
    "body": ([0, 0, 0], None, [
        ([-21, 1, -21], [42, 2, 42], _WCU, None), ([-19, 0, -19], [38, 1, 4], GUN, None), ([-19, 0, 15], [38, 1, 4], GUN, None),
        *[([sx * 20 - 1.5, 3, sz * 20 - 1.5], [3, 34, 3], GUN, None) for sx in (1, -1) for sz in (1, -1)],
        *[([-18.5, y, 19.2], [37, 2, 1.6], _WWH, None) for y in (11, 20)], *[([-18.5, y, -20.8], [37, 2, 1.6], _WWH, None) for y in (11, 20)],
        ([19.2, 11, -18.5], [1.6, 2, 37], _WWH, None), ([19.2, 20, -18.5], [1.6, 2, 37], _WWH, None), ([-20.8, 20, -18.5], [1.6, 2, 37], _WWH, None),
        ([-21.5, 36, -21.5], [43, 3, 3], _WWH, None), ([-21.5, 36, 18.5], [43, 3, 3], _WWH, None), ([-21.5, 36, -18.5], [3, 3, 37], _WWH, None), ([18.5, 36, -18.5], [3, 3, 37], _WWH, None),
        ([-18.5, 36.5, -1.5], [37, 2, 3], _WWH, None), ([-1.5, 36.6, -18.5], [3, 1.8, 37], _WWH, None),
        ([-4, 38, -4], [8, 2.5, 8], _WCU, None), ([-2, 40.5, -2], [4, 4.3, 4], GUN, None),
        ([-3, 34.6, -3], [6, 2, 6], ("ffd98a", "fff2cc", "b98a3a"), "led")]),
    "rope": ([0, 44.8, 0], "body", [([-0.7, 44.8, -0.7], [1.4, 16, 1.4], ("4a4f57", "7a818b", "2a2e34"), None)]),
}
MOB_ANIMS["winch_cage"] = {}
MOB_BOUNDS["winch_cage"] = (4, 1.5)

# The harbour's diving bell (Teil 13zs): a copper bell in eight staves, every other one with a window, open below; a floor hangs under its rim.
MACHINES += ("diving_bell",)
_BCU, _BBR = ("b86a44", "e29a6c", "7c4028"), ("c9a24a", "f0d890", "8a6a24")


def _stave(a, r, t, w, y, h, thick, cols, detail=None):
    """A plate of a ring: a degrees round the axis, r from it, shifted t along the ring."""
    c, s = math.cos(math.radians(a)), math.sin(math.radians(a))
    x, z = r * c - t * s, r * s + t * c
    return ([x - thick / 2, y, z - w / 2], [thick, h, w], cols, detail, [0, -a, 0])


MOBS["diving_bell"] = {
    "body": ([0, 0, 0], None, [
        *_round("y", (0, 0), 42, 0, 2.6, _BCU), *[_stave(45 * i + 22.5, 19, 0, 3, 2, 12, 3, GUN) for i in range(8)],
        *[_stave(45 * i, 22.4, 0, 19, 11, 4, 3, _BBR) for i in range(8)], *[_stave(45 * i, 21.6, 0, 18, 15, 5, 2, _BCU) for i in range(8)],
        *[_stave(45 * i, 21.6, 0, 18, 20, 12, 2, _BCU) for i in range(1, 8, 2)], *[_stave(45 * i, 21.6, s * 7.4, 3.4, 20, 12, 2, _BBR) for i in range(0, 8, 2) for s in (-1, 1)],
        *[_stave(45 * i, 21.6, 0, 18, 32, 5, 2, _BCU) for i in range(8)], *[_stave(45 * i, 21, 0, 17.6, 37, 2.4, 3, _BBR) for i in range(8)],
        *_round("y", (0, 0), 40, 39, 2, _BCU), *_round("y", (0, 0), 30, 41, 2, _BCU), *_round("y", (0, 0), 14, 43, 1.8, _BBR), ([-2, 44, -2], [4, 1.2, 4], GUN, None),
        ([-3.5, 36.4, -3.5], [7, 2.6, 7], ("ffd98a", "fff2cc", "b98a3a"), "flame"), *[_stave(45 * i, 23.4, 0, 3, 21, 3, 1.6, ("ffd98a", "fff2cc", "b98a3a"), "flame") for i in range(1, 8, 2)]]),
    "rope": ([0, 44.8, 0], "body", [([-0.7, 44.8, -0.7], [1.4, 16, 1.4], ("4a4f57", "7a818b", "2a2e34"), None)]),
}
MOB_ANIMS["diving_bell"] = {}
MOB_BOUNDS["diving_bell"] = (4, 1.5)


# Life of Io (Teil 13zl, docs/planeten/io-kreaturen.md): each looks like a piece of the land first - a plate of crust on the lava
# lake, three needles of rock on the plain, a lump thrown out by a vent, a tyre of cooled lava. "needle_walker_dim" is the walker
# standing still, "ember_star_dim" the star gone cold.
IO_MOBS = ("crust_raft", "needle_walker", "ember_star", "cinder_hoop")
_INR = ("4d443e", "83766a", "231d1a")
_IB, _IBR, _ISU, _IFL = ("332e2b", "57504a", "191615"), ("3d3532", "6a5e56", "1e1917"), ("d9c24a", "f6ec9c", "9c8428"), ("a8361a", "e8703a", "5a160c")
_IML = (MAGMA, MAGMA_HI, MAGMA_LO)


def _hexagon(z, y, h, a, cols, detail, lift=0.0):
    """A hexagon of rock round (0, z), flat sides towards -z and +z, a pixels from its middle to a side: three boxes across each other
    (their tops a hair apart, so they do not flicker)."""
    side = 2 * a / math.sqrt(3)
    return [([-side / 2, y, z - a], [side, h + lift + 0.06 * n, 2 * a], cols, detail, [0, 60 * n, 0]) for n in range(3)]


# Crust raft: a living mosaic. Seven six-sided plates of basalt, joined by glowing seams; no head, no legs: it moves as a wave through the
# whole body. In the rim of each outer plate an eye slit opens under a lid of stone.
_RAFT_TOP = (5.4, 4.6, 5.8, 4.2, 5.2, 6.2, 4.8)  # height of each plate (the middle one first)
_RAFT_AT = 16.2  # from the middle to the middle of an outer plate
MOBS["crust_raft"] = {
    "body": ([0, 0, 0], None, []),
    "mid": ([0, 2, 0], "body", [*_hexagon(0, -2, 4.6, 8.6, _IML, "melt"), *_hexagon(0, -1, 6.4, 7.2, _IB, "crust"), *_hexagon(0, 5, 0.7, 4.6, _IBR, "crust")]),
    **{f"h{i}": ([0, 2, 0], "body", [], [0, 60 * i, 0]) for i in range(6)},
    **{f"p{i}": ([0, 2, -_RAFT_AT], f"h{i}", [
        *_hexagon(-_RAFT_AT, -2, 4.4, 8.4, _IML, "melt"), *_hexagon(-_RAFT_AT, -1.5, _RAFT_TOP[i + 1] + 1.5, 7.2, _IB, "crust"),
        *(_hexagon(-_RAFT_AT + 1, _RAFT_TOP[i + 1] - 0.2, 1.1, 4.4, _IBR, "crust") if i % 2 else []),
        ([-3.4, 2.3, -_RAFT_AT - 9], [6.8, 2.2, 2.4], ("ffd95a", "fff8d8", "8a3a08"), "slit_eye")]) for i in range(6)},
    **{f"lid{i}": ([0, 4.9, -_RAFT_AT - 6.6], f"p{i}", [([-4, 2.1, -_RAFT_AT - 9.4], [8, 2.9, 3], _IBR, "crust")]) for i in range(6)},
    # sulphur grown on two of the plates, a chimney no bigger than a finger on a third
    "salt0": ([0, 5, -_RAFT_AT], "p0", [([-3, 4.4, -_RAFT_AT - 2], [2.4, 3.2, 2.4], _ISU, "sulphur", [10, 30, 14]), ([0.4, 4.2, -_RAFT_AT + 0.4], [1.8, 2.4, 1.8], _ISU, "sulphur", [-12, 10, -10]),
                                        ([-1.6, 4.2, -_RAFT_AT + 2.6], [1.4, 1.6, 1.4], _ISU, "sulphur", [0, 45, 8])]),
    "salt3": ([0, 5, -_RAFT_AT], "p3", [([1, 5, -_RAFT_AT - 1], [2.6, 2.6, 2.6], _ISU, "sulphur", [8, 20, -12]), ([-2.4, 5, -_RAFT_AT + 1.6], [1.6, 1.8, 1.6], _ISU, "sulphur", [-6, 40, 10])]),
    "vent4": ([0, 6, -_RAFT_AT], "p4", [([-1.5, 5, -_RAFT_AT - 0.5], [3, 2.6, 3], _IBR, "crust", [0, 20, 0]), ([-0.9, 7.5, -_RAFT_AT + 0.1], [1.8, 0.3, 1.8], _IML, "melt", [0, 20, 0])]),
}

# Needle walker: a tripod. Three needles of rock, five blocks and a half high, each a spear with its point down; between their tops a small
# glowing core hangs like a pendulum on three sinews. Still, it has sunk its points into the ground and is a group of rocks.
_NR, _NKNOT, _NCORE = 22, 91, 81  # from the middle to a needle; where the sinews meet; the core (pixels up)
_NEEDLE = ((0, 7, 2.6, 0, 0, 0), (5, 9, 5.4, 30, 0.2, 0), (12, 15, 8.6, 10, 0, 0.4), (25, 18, 10, 50, -0.4, 0), (41, 17, 8.4, 20, 0.5, -0.4), (56, 15, 6.8, 65, -0.3, 0.4),
           (69, 13, 5, 35, 0.4, 0), (80, 11, 3.4, 5, 0, -0.3), (89, 8, 1.8, 40, 0.3, 0))  # y, height, width, turn about y, offset x and z
_NLEG = [(round(_NR * math.sin(2 * math.pi * i / 3), 3), round(-_NR * math.cos(2 * math.pi * i / 3), 3)) for i in range(3)]  # in front, left behind, right behind
_NLEAN = ([-4.5, 0, 1.5], [3.5, 0, -4], [1.5, 0, 5.5])  # how each needle leans (degrees), mostly inwards


def _needle(x, z, n):
    out = [([x - w / 2 + dx, y, z - w / 2 + dz], [w, h, w], _INR, "needle", [0, turn + 40 * n, 0]) for y, h, w, turn, dx, dz in _NEEDLE]
    # shards that stick off it, crusted with sulphur, others on each needle: x, y, z of the middle, height, width, tilt about x and z
    for dx, y, dz, h, w, tx, tz in (((4.5, 26, 1, 17, 5, 0, -12), (-4.5, 42, -1, 14, 4.6, 6, 14), (2.5, 63, -2.5, 12, 3.4, -10, -9)),
                                    ((-4.6, 31, 1, 18, 5, 0, 12), (3.8, 50, 2, 14, 4.4, 8, -13), (-2.2, 68, -2, 11, 3.2, -8, 9)),
                                    ((1, 21, 4.6, 14, 5.2, -13, 0), (4, 37, -3.4, 16, 4.8, 12, -9), (-3.6, 58, 1, 13, 3.8, 0, 13)))[n]:
        out.append(([x + dx - w / 2, y - h / 2, z + dz - w / 2], [w, h, w], _INR, "shard", [tx, 25 * n, tz]))
    return out


def _sinew(i):
    """From the knot (0, _NKNOT, 0) to its needle, just below the needle's top: drawn to -z and turned there by its bone."""
    r = math.radians
    x, z = _NLEG[i][0] + _NKNOT * math.sin(r(_NLEAN[i][2])), _NLEG[i][1] - _NKNOT * math.sin(r(_NLEAN[i][0]))
    n = math.hypot(x, z)
    return ([0, _NKNOT, 0], "body", [([-0.7, _NKNOT - 0.7, -n], [1.4, 1.4, n], _IFL, "sinew"), ([-1.6, _NKNOT - 2.4, -n - 1.6], [3.2, 4.8, 3.2], _IFL, "sinew")],
            [0, math.degrees(math.atan2(-x, -z)), 0])


MOBS["needle_walker"] = {
    "body": ([0, 0, 0], None, []),
    **{f"leg{i}": ([x, 0, z], "body", _needle(x, z, i), _NLEAN[i]) for i, (x, z) in enumerate(_NLEG)},
    **{f"sinew{i}": _sinew(i) for i in range(3)},
    "core": ([0, _NKNOT, 0], "body", [
        ([-0.8, _NCORE + 3, -0.8], [1.6, 8, 1.6], _IFL, "sinew"),
        ([-4, _NCORE - 4, -4], [8, 8, 8], _IML, "heart"), ([-2.2, _NCORE - 5.4, -2.2], [4.4, 1.6, 4.4], _IML, "heart"),
        # a shell of rock burst open round it: a chip before each side, a cap above, two splinters below
        *[(o, d, _INR, "shell") for o, d in (([-2.6, _NCORE - 0.6, -4.7], [4, 3.6, 0.8]), ([-1, _NCORE - 3, 3.9], [3.6, 4.4, 0.8]), ([-4.7, _NCORE - 3, -1], [0.8, 4, 3.8]), ([3.9, _NCORE - 1, -2.8], [0.8, 4, 3.6]))],
        ([-3, _NCORE + 3.4, -3], [6, 1.4, 6], _INR, "shell", [0, 45, 0]),
        *[([sx * 3.4 - 0.7, _NCORE - 6.2, -sx * 3.4 - 0.7], [1.4, 4, 1.4], _INR, "shell", [sx * 12, 0, sx * 12]) for sx in (1, -1)]]),
}

# Ember star: a lump of magma whose four sides are arms. Closed, each arm covers one side and its three-cornered tip a quarter of the top; open they
# lie flat, a star with the mouth in its middle. Standing on edge it turns cartwheels.
MOBS["ember_star"] = {
    "body": ([0, 6.5, 0], None, []),
    "hub": ([0, 6.5, 0], "body", [([-4.6, 0.4, -4.6], [9.2, 9, 9.2], _IFL, "ember_flesh"), ([-3.6, 9.2, -3.6], [7.2, 0.7, 7.2], _IFL, "ember_maw"),
                                  *[([sx * 3.9 - 0.7, 8.8, sz * 3.9 - 0.7], [1.4, 2.4, 1.4], ("f0dcb0", "fff6dc", "a8885a"), None, [0, 45, 0]) for sx in (1, -1) for sz in (1, -1)]]),
    **{f"a{i}": ([0, 0, 0], "hub", [], [0, 90 * i, 0]) for i in range(4)},
    **{f"tooth{i}": ([0, 9.4, -3.8], f"a{i}", [([-0.8, 9.2, -4.4], [1.6, 2.8, 1.2], ("f0dcb0", "fff6dc", "a8885a"), None)]) for i in range(4)},
    **{f"arm{i}": ([0, 0.6, -5.4], f"a{i}", [
        ([-6.3, 0, -6.5], [12.6, 4, 1.8], _IBR, "ember_shell"), ([-6.4, 4, -6.5], [12.8, 7, 1.8], _IBR, "ember_shell"),
        ([-4.6, 0.8, -4.9], [9.2, 9.8, 0.9], _IFL, "ember_hooks")]) for i in range(4)},
    **{f"tip{i}": ([0, 11.4, -5.6], f"arm{i}", [
        ([-6.3, 11, -6.5], [12.6, 1.9, 2.8], _IBR, "ember_shell"), ([-4.2, 11.1, -3.8], [8.4, 1.8, 2], _IBR, "ember_shell"), ([-2.2, 11.2, -1.9], [4.4, 1.7, 1.9], _IBR, "ember_shell"),
        ([-2.4, 10.5, -5.2], [4.8, 0.7, 4], _IFL, "ember_hooks")]) for i in range(4)},
}

# Cinder hoop: a tyre of twelve links of cooled lava, embers on its inner side, no front and no back. Every other link carries a cleat.
_HR, _HL = 16, 12
MOBS["cinder_hoop"] = {
    "body": ([0, _HR, 0], None, []),
    "tilt": ([0, _HR, 0], "body", []),
    "wheel": ([0, _HR, 0], "tilt", []),
    **{f"s{i}": ([0, _HR, 0], "wheel", [], [30 * i, 0, 0]) for i in range(_HL)},
    **{f"l{i}": ([0, _HR + 12, 0], f"s{i}", [
        ([-4.5, _HR + 10.6, -3.7], [9, 3.6, 7.4], _IB, "hoop_link"), ([-3, _HR + 9.7, -3.2], [6, 1, 6.4], _IML, "melt"),
        ([-5.4, _HR + 11.3, -2.7], [1.4, 3, 5.4], _IBR, "hoop_side"), ([4, _HR + 11.3, -2.7], [1.4, 3, 5.4], _IBR, "hoop_side"),
        *([([-2.6, _HR + 13.8, -2.2], [5.2, 2, 4.4], _IBR, "crust")] if i % 2 else [([-3.8, _HR + 13.9, -3], [7.6, 1, 6], _IBR, "crust")])]) for i in range(_HL)},
}


def _fall(k, a, bounce=0.0):
    """The needle walker tipped over by a degrees towards its lost needle k, about the line between the points of the other two: rotation and
    position of its body, and how far its core has to be lifted out of the ground (all as keyframes)."""
    dx, dz = -_NLEG[k][0] / _NR, _NLEG[k][1] / _NR  # x mirrored, as GeckoLib draws it
    m = _axis_rot((dz, 0, -dx), a)
    px, pz = -dx * _NR / 2, -dz * _NR / 2
    move = [px - (m[0][0] * px + m[0][2] * pz), -(m[1][0] * px + m[1][2] * pz), pz - (m[2][0] * px + m[2][2] * pz)]
    keys = [-math.degrees(math.atan2(m[2][1], m[2][2])), math.degrees(math.asin(max(-1, min(1, m[2][0])))), math.degrees(math.atan2(m[1][0], m[0][0]))]
    up = (_NR / 2 + 5) * math.sin(math.radians(a)) + bounce
    return keys, [-move[0], move[1], move[2]], [dx * up, 0, -dz * up]


def _fallen(k, length, angle, n, lost):
    """Falling and lying (angle(t) degrees), needle k gone while lost(t) is 1."""
    swing = lambda t: 1 - lost(t)
    return (length, {
        "body": {"rotation": _curve(length, lambda t: _fall(k, angle(t))[0], n), "position": _curve(length, lambda t: _fall(k, angle(t))[1], n)},
        "core": {"position": _curve(length, lambda t: _fall(k, angle(t))[2], n), "rotation": _curve(length, lambda t: [0, 14 * _s(t, 0.7) * min(1, angle(t) / 80), 0], n)},
        f"leg{k}": {"scale": _curve(length, lambda t: [max(0.001, swing(t))] * 3, n)},
        **{f"sinew{i}": {"scale": _curve(length, lambda t: [max(0.001, 1 - min(1, angle(t) / 30))] * 3, n)} for i in range(3)}})


_smooth = lambda v: v * v * (3 - 2 * v)
_ramp = lambda t, a, b: max(0.0, min(1.0, (t - a) / (b - a)))


def _raft(length, rise, tip, lids):
    """The wave that runs through the raft from front to back: plates rise by rise pixels and tip by tip degrees; lids: how far lid i is open."""
    ph = lambda i: -0.22 * math.cos(math.radians(60 * i))  # an outer plate further ahead goes first
    return {"mid": {"position": lambda t: [0, 0.35 * rise * _s(t, length), 0], "rotation": lambda t: [0.5 * tip * _s(t, length, 0.25), 0, 0]},
            **{f"p{i}": {"position": lambda t, i=i: [0, rise * _s(t, length, ph(i)), 0],
                         "rotation": lambda t, i=i: [tip * math.cos(math.radians(60 * i)) * _s(t, length, ph(i) + 0.25), 0, tip * math.sin(math.radians(60 * i)) * _s(t, length, ph(i) + 0.25)]} for i in range(6)},
            **{f"lid{i}": {"rotation": lambda t, i=i: [-105 * lids(i, t), 0, 0]} for i in range(6)}}


MOB_ANIMS["crust_raft"] = {
    # adrift: a slow swell from edge to edge; one eye after the other opens round the rim, looks, and shuts
    "misc.idle": _anim(9.0, _raft(4.5, 0.9, 2.5, lambda i, t: _bump(t, 1 + 1.3 * i, 0.9)), n=54),
    # on its way: the wave runs fast and high, the eyes in front stay open
    "move.walk": _anim(1.6, _raft(1.6, 1.8, 7, lambda i, t: 0.85 if i in (0, 1, 5) else 0), n=16),
    # going under: every plate sags outwards, all eyes wide open and trembling
    "sink": _anim(0.8, {**_raft(0.8, 0.5, 2, lambda i, t: 1 + 0.08 * _s(t, 0.4, i / 6)), "body": {"rotation": lambda t: [2 * _s(t, 0.8), 0, 2 * _s(t, 0.8, 0.25)]}}, n=12),
}


def _gait(i, t, length, stride, lift):
    """One needle's step: planted for two thirds of the round and drawn back under the body, then lifted and swung ahead."""
    u = (t / length + i / 3) % 1
    if u < 2 / 3:
        return [0, 0, stride * (u * 1.5 - 0.5)]
    v = (u - 2 / 3) * 3
    return [0, lift * math.sin(math.pi * v), stride * (0.5 - _smooth(v))]


MOB_ANIMS["needle_walker"] = {
    # a group of rocks: sunk in to the thick of the needles, quite still; only the core draws a breath now and then
    "still": _anim(8.0, {**{f"leg{i}": {"position": lambda t, i=i: [0, (-13, -11, -15)[i], 0]} for i in range(3)}, "core": {"position": lambda t: [0, -13, 0], "scale": lambda t: [1 + 0.05 * _bump(t, 5, 0.6)] * 3},
                         **{f"sinew{i}": {"position": lambda t, i=i: [0, -13, 0]} for i in range(3)}}, n=24),
    # awake and waiting: the needles shift their weight in turn, the core swings
    "misc.idle": _anim(4.0, {
        "body": {"rotation": lambda t: [0.8 * _s(t, 4), 0, 0.8 * _s(t, 4, 0.25)]},
        **{f"leg{i}": {"position": lambda t, i=i: [0, 1.6 * _bump(t, 0.7 + 1.3 * i, 0.35), 0]} for i in range(3)},
        "core": {"rotation": lambda t: [16 * _s(t, 2), 0, 16 * _s(t, 2, 0.25)]}}, n=40),
    # walking: one needle after the other lifts out and swings ahead, two always stand; the core swings after
    "move.walk": _anim(1.0, {**{f"leg{i}": {"position": lambda t, i=i: _gait(i, t, 1.0, 24, 9), "rotation": lambda t, i=i: [0.35 * _gait(i, t, 1.0, 24, 9)[2], 0, 0]} for i in range(3)},
                             "body": {"rotation": lambda t: [2 * _s(t, 0.5), 0, 2.4 * _s(t, 1)]}, "core": {"rotation": lambda t: [22 * _s(t, 0.5), 0, 14 * _s(t, 1, 0.2)]}}, n=30),
    **{f"fall_{k}": _fallen(k, 0.7, lambda t: 90 * min(1, (t / 0.5) ** 2) - (6 * _bump(t, 0.58, 0.08)), 14, lambda t: _ramp(t, 0, 0.05)) for k in range(3)},
    # gets up again: swings upright, and a new needle grows down out of the old stump
    **{f"rise_{k}": _fallen(k, 1.5, lambda t: 90 * (1 - _smooth(_ramp(t, 0.1, 1.1))), 24, lambda t: 1 - _smooth(_ramp(t, 0.8, 1.5))) for k in range(3)},
}


def _star(arm, tip, tooth=0.0):
    """The star's pose: arms let down by arm degrees (0 closed, 90 flat), tips by tip more."""
    return {**{f"arm{i}": {"rotation": lambda t, i=i: [arm(t, i), 0, 0]} for i in range(4)}, **{f"tip{i}": {"rotation": lambda t, i=i: [tip(t, i), 0, 0]} for i in range(4)},
            **{f"tooth{i}": {"rotation": lambda t, i=i: [tooth * (0.5 + 0.5 * _s(t, 0.5)) - 12, 0, 0]} for i in range(4)}}


MOB_ANIMS["ember_star"] = {
    # a lump among lumps
    "closed": _anim(4.0, _star(lambda t, i: 0, lambda t, i: 0), n=4),
    # open and lying in wait: arms ripple one after the other, the mouth works
    "misc.idle": _anim(2.0, _star(lambda t, i: 74 + 7 * _s(t, 2, i / 4), lambda t, i: 62 + 16 * _s(t, 2, i / 4 - 0.15), 30), n=20),
    # cartwheels: on edge, the mouth to the side, round and round over the tips of its arms
    "move.walk": _anim(0.6, {**_star(lambda t, i: 78, lambda t, i: 66, 20), "body": {"rotation": lambda t: [0, 360 * t / 0.6, 90], "position": lambda t: [0, 15 + 1.2 * abs(_s(t, 0.6)), 0]}}, n=12),
    # hanging on: the mouth to its prey, the arms bent round it, squeezing
    "cling": _anim(0.8, {**_star(lambda t, i: 52 - 8 * _b(t, 0.8), lambda t, i: 24 - 12 * _b(t, 0.8), 40), "body": {"rotation": lambda t: [-90, 0, 45 + 4 * _s(t, 0.8)]}}, n=12),
    # gone cold with its arms half drawn up: a dead star of stone
    "stone": _anim(4.0, _star(lambda t, i: (48, 62, 40, 56)[i], lambda t, i: (20, 48, 34, 12)[i]), n=4),
}

_coin = lambda t, length: _smooth(_ramp(t, 0.15, length))  # 0 on edge .. 1 flat


def _spun(tilt, turn):
    """The hoop like a coin: leaning by tilt degrees towards a side that has gone round by turn degrees."""
    r = math.radians
    return {"body": {"rotation": lambda t: [0, turn(t), 0], "position": lambda t: [0, _HR * math.cos(r(tilt(t))) + 5 * math.sin(r(tilt(t))) - _HR, 0]},
            "tilt": {"rotation": lambda t: [0, 0, tilt(t)]}, "wheel": {"rotation": lambda t: [0, -turn(t), 0]}}


_links = lambda length, out, n=2: {f"l{i}": {"position": lambda t, i=i: [0, out * _s(t, length, n * i / _HL), 0]} for i in range(_HL)}
MOB_ANIMS["cinder_hoop"] = {
    # standing on edge: it sways like a coin held up by nobody, a breath runs round its links
    "misc.idle": _anim(3.0, {**_links(3.0, 0.5), "tilt": {"rotation": lambda t: [0, 0, 5 * _s(t, 3) + 2 * _s(t, 1.5, 0.3)]}, "wheel": {"rotation": lambda t: [7 * _s(t, 3, 0.2), 0, 0]}}, n=24),
    # rolling (how far it has turned is the renderer's): the links work, it sways a little
    "move.walk": _anim(0.8, {**_links(0.8, 0.45, 3), "tilt": {"rotation": lambda t: [0, 0, 2.5 * _s(t, 0.8)]}}, n=12),
    # missed: runs out like a coin on a table, ever flatter and faster
    "spin": (1.5, {b: {ch: _curve(1.5, f, 45) for ch, f in chans.items()} for b, chans in _spun(lambda t: 90 * _coin(t, 1.5), lambda t: 1080 * _smooth(t / 1.5) * (0.4 + 0.4 * t)).items()}),
    # flat on its side, helpless: the links heave out of turn, trying to find the ground
    "flat": _anim(1.0, {**_spun(lambda t: 90, lambda t: 0), **{f"l{i}": {"position": lambda t, i=i: [0, 0.9 * _s(t, 1.0, 5 * i / _HL), 0], "rotation": lambda t, i=i: [0, 0, 9 * _s(t, 1.0, 7 * i / _HL)]} for i in range(_HL)}}, n=16),
    # rolls itself up on edge again
    "up": (0.6, {b: {ch: _curve(0.6, f, 12) for ch, f in chans.items()} for b, chans in _spun(lambda t: 90 * (1 - _smooth(t / 0.6)), lambda t: 0).items()}),
}
MOB_BOUNDS.update({"crust_raft": (4, 0.5), "needle_walker": (13, 3), "ember_star": (4, 1), "cinder_hoop": (3, 1)})


def _paint_io(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """Paints one cube of Io's creatures (over the painted ground of mobs()); False if the detail is not one of theirs."""
    every = [*sides, f["top"], f["bottom"]]
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    size = lambda r: (r[2] - r[0] + 1) * (r[3] - r[1] + 1)

    def crack(r, x, y, n, hot=True, down=0.6):
        """A crack of n pixels from x, y, its lower lip dark; glowing if hot."""
        for i in range(n):
            if not (r[0] <= x <= r[2] and r[1] <= y <= r[3]):
                return
            if y < r[3]:
                t.px(x, y + 1, "120e0d")
            glow(x, y, MAGMA_HI if i % 5 == 2 else MAGMA if i % 3 else MAGMA_LO) if hot else t.px(x, y, "120e0d")
            x, y = x + rnd.choice((-1, 0, 1, 1) if rnd.random() < 0.5 else (-1, -1, 0, 1)), y + (rnd.random() < down)

    def spots(r, share, colours):
        for _ in range(int(size(r) * share)):
            t.px(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.choice(colours))

    if detail == "melt":  # flowing magma: bright veins between darker skin
        a, b = rnd.random() * 6, rnd.random() * 6
        for r in every:
            for x, y in cells(r):
                v = math.sin(x * 0.55 + a + 1.7 * math.sin(y * 0.33)) + math.sin(y * 0.6 + b + 1.4 * math.sin(x * 0.27)) + 0.5 * (rnd.random() - 0.5)
                glow(x, y, "fff2c0" if abs(v) < 0.14 else MAGMA_HI if abs(v) < 0.4 else MAGMA if abs(v) < 1.05 else MAGMA_LO)
    elif detail == "crust":  # basalt with ropes of old lava, chipped pale edges; its foot still glows
        for r in [*sides, f["top"]]:
            for y in range(r[1] + 2, r[3], 4):
                ph = rnd.random() * 6
                for x in range(r[0], r[2] + 1):
                    yy = y + round(1.1 * math.sin(x * 0.45 + ph))
                    if r[1] < yy < r[3] and rnd.random() < 0.7:
                        t.px(x, yy, _mix(base, hi, 0.55)).px(x, yy + 1, lo)
            spots(r, 0.03, (hi, "6d655e", lo))
        r = f["top"]
        t.frame(*r, _mix(hi, "a09488", 0.25))
        if size(r) > 150:
            for _ in range(2):
                crack(r, rnd.randint(r[0] + 3, r[2] - 3), rnd.randint(r[1] + 3, r[3] - 6), rnd.randint(5, 10), rnd.random() < 0.45, 0.8)
            spots(r, 0.02, (_ISU[0], _ISU[2]))
        for r in sides:
            for x in range(r[0], r[2] + 1):
                if rnd.random() < 0.75 and r[3] - r[1] > 4:
                    glow(x, r[3], MAGMA if rnd.random() < 0.6 else MAGMA_LO)
    elif detail == "slit_eye":  # amber with upright pupils like a goat's, brightest in the middle
        for r in every:
            cy = (r[1] + r[3]) / 2
            for x, y in cells(r):
                glow(x, y, "fff8d8" if abs(y - cy) < 0.8 else "ffe27a" if (x + y) % 3 else "ffc23a")
        r = f["front"]
        cx = (r[0] + r[2]) // 2
        for y in range(r[1], r[3] + 1):
            for x in range(cx - (1 if r[1] < y < r[3] else 0), cx + 2 + (1 if r[1] < y < r[3] else 0)):
                for xx, yy in ((x, y), (x, f["top"][3] - (y - r[1]))):  # the pupil runs on over the top: seen from above too
                    t.px(xx, yy, "140a06")
                    g.rect(xx, yy, xx, yy, None)
    elif detail == "sulphur":  # crystals: lit edges, clear yellow
        for r in every:
            for x, y in cells(r):
                if (x - r[0] + y - r[1]) % 5 == 0:
                    t.px(x, y, _mix(hi, "ffffff", 0.4))
    elif detail in ("needle", "shard"):  # columns of basalt, sulphur lying on every ledge and running down in streaks, embers in the cracks
        for r in sides:
            for x in range(r[0] + 1, r[2], 4):
                for y in range(r[1], r[3] + 1):
                    if rnd.random() < 0.8:
                        t.px(min(r[2], x + (y // 9) % 2), y, lo)
            for x in range(r[0], r[2] + 1):
                n = rnd.choice((1, 2, 2, 3, 5, 9))
                for y in range(r[1], min(r[3], r[1] + n) + 1):
                    t.px(x, y, _mix(_ISU[1], _ISU[0], min(1, (y - r[1]) / 3)) if y < r[1] + n else _ISU[2])
            spots(r, 0.03, (hi, "6d655e", _ISU[2], "a8602c"))
            if detail == "needle" and r[3] - r[1] > 12:
                crack(r, rnd.randint(r[0] + 1, max(r[0] + 1, r[2] - 1)), rnd.randint(r[1] + 4, r[1] + 8), rnd.randint(8, 20), True, 0.92)
        r = f["top"]
        for x, y in cells(r):
            t.px(x, y, rnd.choice((_ISU[0], _ISU[0], _ISU[1], _ISU[2])))
    elif detail == "shell":  # chipped rock with a pale edge
        for r in every:
            t.frame(*r, _mix(hi, "a09488", 0.35))
            spots(r, 0.12, (lo, hi, _ISU[2]))
    elif detail == "sinew":  # wet red cords, a lit fibre along them
        for r in every:
            for x, y in cells(r):
                k = (x - r[0] + (y - r[1]) // 3) % 4
                if k == 0:
                    glow(x, y, "ff8a4a")
                elif k == 2:
                    t.px(x, y, lo)
    elif detail == "heart":  # white-hot in the middle of each side, dark scales swimming on it
        for r in every:
            cx, cy, m = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2, max(r[2] - r[0], r[3] - r[1]) / 2 or 1
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy) / m + 0.25 * (rnd.random() - 0.5)
                glow(x, y, "fffbe8" if d < 0.3 else "fff2c0" if d < 0.5 else MAGMA_HI if d < 0.8 else MAGMA if d < 1.1 else MAGMA_LO)
            for _ in range(size(r) // 40):
                x, y = rnd.randint(r[0], r[2] - 1), rnd.randint(r[1], r[3])
                for xx in (x, x + 1):
                    t.px(xx, y, "4a1a0c")
                    g.rect(xx, y, xx, y, None)
    elif detail == "ember_shell":  # like a magma block: dark plates, a net of glowing joints
        pts = [(rnd.uniform(-2, 30), rnd.uniform(-2, 30)) for _ in range(26)]
        for r in [*sides, f["top"], f["bottom"]]:
            for x, y in cells(r):
                a, b = sorted(math.hypot(x - r[0] - px, (y - r[1]) * 1.15 - py) for px, py in pts)[:2]
                if b - a < 0.75:
                    glow(x, y, MAGMA_HI if rnd.random() < 0.3 else MAGMA)
                elif b - a < 1.6:
                    t.px(x, y, _mix("5a2414", base, 0.35))
                elif rnd.random() < 0.12:
                    t.px(x, y, _mix(hi, "8a4a34", 0.4))
    elif detail in ("ember_flesh", "ember_hooks"):  # the inside: raw red, glowing pores; on the arms two rows of small hooks
        for r in every:
            for x, y in cells(r):
                if (x - r[0]) % 4 == 1 and (y - r[1]) % 4 == 1:
                    glow(x, y, MAGMA_HI)
                    if x < r[2]:
                        glow(x + 1, y, MAGMA)
                elif rnd.random() < 0.3:
                    glow(x, y, "c2410c")
        if detail == "ember_hooks":
            for r in (f["back"], f["bottom"]):
                for y in range(r[1] + 2, r[3], 4):
                    for x in (r[0] + 2, r[2] - 2):
                        t.px(x, y, "fff6dc").px(x, y + 1, "a8885a")
    elif detail == "ember_maw":  # looking down its throat: rings, white-hot at the bottom
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy)
                if d > 7:
                    t.px(x, y, "3a0e08")
                else:
                    glow(x, y, "fffbe8" if d < 2 else MAGMA_HI if d < 3.6 else "8a1c0c" if int(d) % 2 else MAGMA)
    elif detail == "hoop_link":  # worn tread: scratches along the way it rolls, glowing at the joint to the next link
        for r in (f["top"], f["bottom"], f["left"], f["right"]):
            for x in range(r[0] + 1, r[2], 3):
                for y in range(r[1], r[3] + 1):
                    if rnd.random() < 0.55:
                        t.px(x, y, lo if x % 2 else hi)
            spots(r, 0.04, (hi, "6d655e"))
        for r in (f["front"], f["back"]):
            for x, y in cells(r):
                if rnd.random() < 0.85:
                    glow(x, y, MAGMA_HI if rnd.random() < 0.2 else MAGMA if rnd.random() < 0.7 else MAGMA_LO)
    elif detail == "hoop_side":  # each link looks out to both sides with one ember eye
        for r in (f["left"], f["right"]):
            cx, cy = (r[0] + r[2]) // 2, (r[1] + r[3]) // 2
            t.rect(max(r[0], cx - 2), max(r[1], cy - 1), min(r[2], cx + 3), min(r[3], cy + 2), "140e0c")
            for x, c in ((cx - 1, MAGMA), (cx, "fff2c0"), (cx + 1, "fff2c0"), (cx + 2, MAGMA)):
                glow(x, cy, c)
                glow(x, cy + 1, _mix(c, MAGMA_LO, 0.4))
    else:
        return False
    return True


# Life of Ganymede (Teil 13zf, docs/planeten/ganymed-kreaturen.md): two live off the magnetic field, two off the broken ground. A living hammock
# across a rift, a swarm of iron filings round a magnet, a trapdoor of ice, a kite in the aurora. None has a body plan another creature has.
GANYMEDE_MOBS = ("rift_spanner", "filing_swarm", "tipping_slab", "light_kite")
_GSK, _GBW = ("7fb0c4", "d4f2f4", "45688c"), ("b9c4c0", "eef4ee", "6f7d80")
_GFE, _GICE, _GFL = ("3c4048", "8b929c", "15161a"), ("a5b9c6", "e6eef2", "7089a0"), ("70506a", "a87c98", "3e2a40")
_GRK, _GHN = ("544c44", "80776a", "2c2723"), ("4a4650", "a8a4b0", "201d26")
_GHEART = ("ff7ab0", "ffe0f0", "b02a6a")

# Rift spanner: a hammock. A knot with the heart in the middle, two eyes beside it; from there a band of six strips to each side, each ending in a
# bow of horn, out to two feet clawed into the ice. Its renderer lays the strips along the sagging line between the walls and stretches them.
_SP_N, _SP_KNOT = 6, 7  # strips each side; half width of the knot (pixels)
_SP_HALF = (20, 19, 17.5, 15.5, 13, 10)  # half the band's width at each strip


def _strip(side, i):
    x0 = _SP_KNOT + 16 * i if side > 0 else -_SP_KNOT - 16 * (i + 1)
    out = x0 + 16 if side > 0 else x0
    w = _SP_HALF[i]
    return ([side * (_SP_KNOT + 16 * i), 8, 0], "body", [
        ([x0, 7.5, -w], [16, 1, 2 * w], _GSK, "band"),
        ([out - 1.2, 6.9, -w - 1.4], [2.4, 2.2, 2 * w + 2.8], _GBW, "bow"),
        ([out - 0.9, 5.4, -w - 1.8], [1.8, 1.8, 3], _GBW, "bow"), ([out - 0.9, 5.4, w - 1.2], [1.8, 1.8, 3], _GBW, "bow"),
        ([x0 + 1, 2.5, -w - 0.1], [14, 5, 0.2], _GSK, "fringe"), ([x0 + 1, 2.5, w - 0.1], [14, 5, 0.2], _GSK, "fringe")])


def _anchor(side):
    """A foot: a fleshy pad against the wall, six claws round it driven into the ice."""
    x = side * (_SP_KNOT + 16 * _SP_N)
    cubes = [([min(x, x + side * 6), 2, -7], [6, 12, 14], _GSK, "strap"), ([min(x + side * 4, x + side * 8), 0.5, -8.5], [4, 15, 17], _GSK, "pad")]
    for k in range(6):
        a = math.radians(30 + 60 * k)
        cy, cz = 8 + 9 * math.cos(a), 9.5 * math.sin(a)
        cubes.append(([min(x + side * 3, x + side * 14), cy - 1.5, cz - 1.5], [11, 3, 3], _GHN, "claw", [math.degrees(a), 0, side * 14]))
        cubes.append(([min(x + side * 11, x + side * 18), cy - 2.6 - 0.8, cz * 0.86 - 0.9], [7, 1.8, 1.8], _GHN, "claw", [math.degrees(a), 0, side * -10]))
    return ([x, 8, 0], "body", cubes)


MOBS["rift_spanner"] = {
    "body": ([0, 0, 0], None, []),
    "knot": ([0, 8, 0], "body", [
        ([-7, 7.5, -20], [14, 1, 40], _GSK, "band"), ([-7.5, 5, -9], [15, 6, 18], _GSK, "strap"), ([-6, 4.4, -13], [12, 5, 26], _GSK, "strap"),
        *[([-11, 6.4, z - 2], [22, 3.6, 4], _GSK, "strap", [0, sy, 0]) for z, sy in ((-3, 28), (3, -28), (-7, -20), (7, 20))]]),
    "heart": ([0, 9, 0], "knot", [([-5, 4, -5], [10, 10, 10], _GHEART, "pink_heart", [0, 45, 0]), ([-3.6, 2.6, -3.6], [7.2, 12.8, 7.2], _GHEART, "pink_heart")]),
    **{f"eye{i}": ([0, 11, s * 10], "knot", [([-3, 8.6, s * 10 - 2.2], [6, 4.4, 4.4], _GSK, "calm_eye"), ([-3.6, 11.6, s * 10 - 2.8], [7.2, 2, 5.6], _GBW, "bow")]) for i, s in enumerate((-1, 1))},
    **{f"tassel{i}": ([x, 4, z], "knot", [([x - 1.2, -3, z - 1.2], [2.4, 7.5, 2.4], _GSK, "strap"), ([x - 1.8, -7, z - 1.8], [3.6, 4.5, 3.6], _GHEART, "pink_heart")])
       for i, (x, z) in enumerate(((-3, -6), (2.5, 0), (-2, 6.5)))},
    **{f"r{i}": _strip(1, i) for i in range(_SP_N)}, **{f"l{i}": _strip(-1, i) for i in range(_SP_N)},
    "foot_r": _anchor(1), "foot_l": _anchor(-1),
}

# Filing swarm: forty splinters of iron with nothing between them but a magnetic field, a small magnet in the middle, one end red, one blue.
_FN = 40
_fib = lambda i, n=_FN: (lambda y, a: (math.sqrt(1 - y * y) * math.cos(a), y, math.sqrt(1 - y * y) * math.sin(a)))(1 - (2 * i + 1) / n, i * 2.39996)
_frnd = random.Random(1307)
_FLEN = [6.5 + 5.5 * _frnd.random() for _ in range(_FN)]


def _splinter(i):
    n, w = _FLEN[i], 1.5 + 0.9 * _frnd.random()
    return ([0, 12, 0], "field", [([-w / 2, 12 - n / 2, -w / 2], [w, n, w], _GFE, "filing", [0, 45, 0]), ([-w / 4, 12 + n / 2 - 0.3, -w / 4], [w / 2, 3, w / 2], _GFE, "filing", [0, 45, 0]),
                                  *([([-w / 2 - 0.9, 12 - n / 4, -0.5], [1.4, n / 2, 1], _GFE, "filing", [0, 20, 8])] if i % 3 == 0 else [])])


MOBS["filing_swarm"] = {
    "body": ([0, 12, 0], None, []),
    "field": ([0, 12, 0], "body", []),
    "core": ([0, 12, 0], "body", [([-2.6, 9.4, -5], [5.2, 5.2, 5], ("ff5a3a", "ffd0b0", "a01a10"), "pole"), ([-2.6, 9.4, 0], [5.2, 5.2, 5], ("7ac8ff", "e8f8ff", "1a5ab0"), "pole"),
                                  ([-3.2, 8.8, -1], [6.4, 6.4, 2], _GFE, "filing")]),
    **{f"s{i}": _splinter(i) for i in range(_FN)},
}

# Tipping slab: a trapdoor. A tilted slab of ice with the layers and the dust of the land on it, under it a flat body with a mouth as wide as itself;
# it walks by tipping over its corners, like a wardrobe that is being moved. Its pivot is the low edge behind.
_TZ = 24  # the low edge
MOBS["tipping_slab"] = {
    "body": ([0, 0, _TZ], None, []),
    "slab": ([0, 0, _TZ], "body", [
        ([-23, 5, -21], [46, 7, 42], _GICE, "ice_layers"), ([-15, 5.2, -30], [30, 6.6, 12], _GICE, "ice_layers"), ([-17, 4.8, 18], [34, 6.6, 7], _GICE, "ice_layers"),
        ([-26, 5.4, -11], [7, 6, 24], _GICE, "ice_layers", [0, 8, 0]), ([19.5, 5.4, -13], [7, 6, 25], _GICE, "ice_layers", [0, -7, 0]),
        ([-19, 12, -20], [38, 2.6, 33], _GICE, "ice_dust"), ([-12, 14.6, -17], [27, 2.2, 20], _GICE, "ice_dust"), ([-15, 11.6, -26], [20, 2.4, 8], _GICE, "ice_dust", [0, 6, 0]),
        ([9, 16, -12], [7, 5, 6], _GICE, "ice_layers", [6, 32, -9]), ([-15, 14, 4], [6, 4, 7], _GICE, "ice_layers", [-5, 20, 8]), ([13, 13, 8], [4, 3, 4], _GRK, "stone_rough", [0, 40, 0])], [-12, 0, 0]),
    # teeth: icicles under the high edge
    **{f"fang{i}": ([x, 5, -26 + abs(x) * 0.28], "slab", [([x - w / 2, 5 - n, -26 - w / 2 + abs(x) * 0.28], [w, n + 0.5, w], ("c4dcec", "ffffff", "7aa4c8"), "icicle", [0, 45, 0])])
       for i, (x, n, w) in enumerate(((-18, 5, 2.6), (-12.5, 7.5, 3), (-7, 5.5, 2.4), (-1.5, 9, 3.4), (4.5, 6, 2.6), (10, 8, 3), (16.5, 5.5, 2.6)))},
    "belly": ([0, 3, _TZ - 4], "slab", [
        ([-19, 0.6, -14], [38, 4.8, 34], _GFL, "under_flesh"), ([-15, -0.8, -6], [30, 2, 22], _GFL, "under_flesh"),
        ([-13.5, 1.4, -22], [27, 3.8, 10], ("5a1a2c", "a03a50", "1c060e"), "slab_maw")]),
    **{f"spy{i}": ([x, 3, -21], "belly", [([x - 1.8, 1.6, -23.4], [3.6, 2.8, 2.6], ("9ff4ff", "ffffff", "2a7a9a"), "cold_eye")]) for i, x in enumerate((-16.5, -11, 11, 16.5))},
    "jaw": ([0, 1, 8], "belly", [([-15, -1.6, -20], [30, 2.6, 26], _GFL, "under_flesh"),
                                 *[([x - 1, 0.4, -19.6 + abs(x) * 0.2], [2, 3.6, 2], ("e8dcc8", "fff8e8", "a08c70"), None, [0, 45, 0]) for x in (-12, -7, -2.2, 2.6, 7.4, 12)]]),
    **{f"foot{i}": ([sx * 17, 1, z], "body", [([sx * 17 - 4, 0, z - 4], [8, 4, 8], _GFL, "under_flesh", [0, 20 * sx, 0]),
                                              *[([sx * 17 + dx - 1, 0, z + dz - 1], [2, 2, 4.4], _GHN, "claw", [0, turn, 0]) for dx, dz, turn in ((-2.6, -5, 12), (0.4, -5.8, 0), (3.2, -4.8, -14))]])
       for i, (sx, z) in enumerate(((-1, -9), (1, -9), (-1, 15), (1, 15)))},
}

# Light kite: a rock with a mouth, a thread and a sail in the sky. The renderer puts the sail up in the wind and draws the thread to it, half as
# thick (a cube less than a pixel wide gets no texture).
_KROWS = [(-28, 3), (-24, 9), (-20, 15), (-16, 21), (-12, 27), (-8, 33), (-4, 39), (0, 45), (4, 49), (8, 43), (12, 33), (16, 23), (20, 13), (24, 5)]  # y, width: the rhombus
_kcol = lambda y: tuple(_mix(*pair, (y + 28) / 56) for pair in (("4affc0", "ff3a6a"), ("d0fff0", "ffc0d8"), ("1a8a8a", "7a1aa0")))
MOBS["light_kite"] = {
    "stone": ([0, 0, 0], None, [
        ([-8.5, 1, -7], [17, 9, 15], _GRK, "stone_rough"), ([-7, 9, -5], [14, 4.5, 12], _GRK, "stone_frost"), ([-10, 0, -3], [6, 8, 9], _GRK, "stone_rough", [0, 18, 6]),
        ([4.5, 0, -4], [6, 9, 9], _GRK, "stone_rough", [0, -14, -7]), ([-4, 12.6, -2], [8, 2.4, 7], _GRK, "stone_frost", [0, 24, 0]),
        ([-6.4, 3, -7.6], [12.8, 5.6, 2], ("3a0a2a", "8a2a6a", "10040c"), "kite_maw")]),
    "lip": ([0, 9, -6], "stone", [([-7.4, 7.6, -9.6], [14.8, 3.4, 5], _GRK, "stone_frost"), *[([x - 0.9, 5, -9], [1.8, 3.2, 1.8], ("e8dcc8", "fff8e8", "a08c70"), None, [0, 45, 0]) for x in (-5, -1.8, 1.6, 4.9)]]),
    "chin": ([0, 3, -6], "stone", [([-7, 0.4, -9.4], [14, 3, 5], _GRK, "stone_rough"), *[([x - 0.9, 3, -9], [1.8, 2.8, 1.8], ("e8dcc8", "fff8e8", "a08c70"), None, [0, 45, 0]) for x in (-3.4, 0, 3.3)]]),
    **{f"root{i}": ([math.cos(a) * 7, 2, math.sin(a) * 7], "stone", [([math.cos(a) * 9 - 1.6, -2, math.sin(a) * 9 - 3.5], [3.2, 4, 7], _GHN, "claw", [24, 90 - math.degrees(a), 0])])
       for i, a in enumerate(math.radians(d) for d in (30, 90, 150, 215, 325))},
    "reel": ([0, 15, 1], "stone", [([-1.5, 14, -0.5], [3, 3, 3], ("6affd0", "e0fff4", "1a8a70"), "pink_heart", [0, 45, 0])]),
    "string": ([0, 16, 1], None, [([-0.5, 16, 0.5], [1, 16, 1], ("8affe0", "e8fff8", "3ac0a0"), "glow_all")]),
    "sail": ([0, 0, 0], None, [
        *[([-w / 2, y, -0.3], [w, 4, 0.6], _kcol(y), "sail") for y, w in _KROWS],
        ([-0.9, -29, -1.3], [1.8, 58, 2.6], _GBW, "bow"), ([-24, 5.2, -1.2], [48, 1.6, 2.4], _GBW, "bow"),
        *[([s * 11 - 3.5, 3.5, -1.5], [7, 5, 0.6], ("fff8e0", "ffffff", "ff9ac0"), "sail_eye") for s in (-1, 1)]]),
    **{f"tail{i}": ([0, -28 - 9 * i, 0], f"tail{i - 1}" if i else "sail", [([-0.5, -37 - 9 * i, -0.5], [1, 9, 1], ("8affe0", "e8fff8", "3ac0a0"), "glow_all"),
                                                                       ([-6 + 0.6 * i, -35 - 9 * i, -0.3], [12 - 1.2 * i, 4, 0.6], _kcol(28 - 11 * i), "bow_tie")]) for i in range(5)},
}

_deg = math.degrees


def _aim(d):
    """Keyframe rotation that turns a splinter from upright to direction d (model axes)."""
    n = math.sqrt(sum(v * v for v in d)) or 1
    x, y, z = (v / n for v in d)
    return [-_deg(math.asin(max(-1, min(1, z)))), 0, _deg(math.atan2(x, y))]


def _swarm(length, place, n=10, field=None, core=None):
    """An animation of the swarm: place(i, t) -> (position from the core, direction) of each splinter, in pixels and model axes."""
    bones = {f"s{i}": {"position": lambda t, i=i: list(place(i, t)[0]), "rotation": lambda t, i=i: _aim(place(i, t)[1])} for i in range(_FN)}
    if field:
        bones["field"] = field
    if core:
        bones["core"] = core
    return _anim(length, bones, n)


def _urchin(i, t, r=8.5, flat=1.0, breath=0.7):
    x, y, z = _fib(i)
    k = r + breath * _s(t, 2.0, i * 0.37)
    return (x * k, y * k * flat, z * k), (x, y * (0.35 + 0.65 * flat) + (0.35 if flat < 1 else 0), z)


def _heap(i, t):
    x, y, z = _fib(i)
    return (x * 10.5, -11 + 5.5 * max(0, y) + 1.5 * (i % 3) * 0.5, z * 10.5), (x + 0.4 * math.sin(i * 7), 0.12 + 0.5 * max(0, y) ** 2, z + 0.4 * math.cos(i * 5))


def _spear(i, t):
    """A lance along -z: rings of splinters, tight at the point, flaring behind."""
    ring, k = divmod(i, 5)
    z = -31 + 7.2 * ring
    r = 0.7 + 0.62 * ring + (1.6 if ring > 5 else 0)
    a = 2 * math.pi * k / 5 + 0.6 * ring
    return (r * math.cos(a), r * math.sin(a), z + 0.8 * _s(t, 0.4, i / 9)), (0.16 * math.cos(a), 0.16 * math.sin(a), -1)


def _wall(i, t):
    col, row = i % 8, i // 8
    x, y = -15.6 + 4.2 * col + (2.1 if row % 2 else 0), -9 + 6.4 * row
    return (x, y + 0.7 * _s(t, 0.8, col / 8), 3 * math.cos(x / 9) * -1 + 1.3 * (row % 2)), (0.16 * math.sin(i * 3), 1, 0.1 * math.cos(i * 5))


def _burst(i, t):
    a, r = i * 2.39996, 12 + 19 * ((i * i * 0.137) % 1)
    return (r * math.cos(a), -11.2 + 0.3 * (i % 2), r * math.sin(a)), (math.cos(a * 3 + i), 0.05 + 0.5 * _bump((t + i * 0.11) % 1.6, 0.5, 0.12), math.sin(a * 3 + i))


MOB_ANIMS["filing_swarm"] = {
    # a dark heap in the dust; now and then one splinter stands up
    "heap": _swarm(6.0, lambda i, t: _heap(i, t) if i % 9 or abs(t - 3) > 0.6 else (_heap(i, t)[0], (0.1, 1, 0.1)), 12, core={"position": lambda t: [0, -9, 0]}),
    "misc.idle": _swarm(2.0, _urchin, 10, field={"rotation": lambda t: [0, 180 * t, 0]}, core={"rotation": lambda t: [12 * _s(t, 2), -180 * t, 0]}),
    "spear": _swarm(0.4, _spear, 6, field={"rotation": lambda t: [0, 0, 900 * t]}, core={"position": lambda t: [0, 0, -4]}),
    "wall": _swarm(0.8, _wall, 8, core={"position": lambda t: [0, 2, 5], "rotation": lambda t: [0, 90, 0]}),
    "burst": _swarm(1.6, _burst, 16, core={"position": lambda t: [0, -5 + 1.5 * _s(t, 0.8), 0], "rotation": lambda t: [0, 225 * t, 10 * _s(t, 0.4)]}),
}

_tw = lambda i, length: {"rotation": lambda t: [10 * _s(t, length, 0.12 * i), 0, 8 * _s(t, length, 0.12 * i + 0.25)]}
MOB_ANIMS["rift_spanner"] = {
    # asleep over the drop: the heart beats, the tassels swing, one eye blinks after the other (the band itself is the renderer's)
    "misc.idle": _anim(4.0, {"heart": {"scale": lambda t: [1 + 0.13 * _bump(t % 1.33, 0.2, 0.18) + 0.08 * _bump(t % 1.33, 0.5, 0.15)] * 3},
                             **{f"tassel{i}": _tw(i, 4) for i in range(3)}, "eye0": {"scale": lambda t: [1, 1 - 0.85 * _bump(t, 1.1, 0.12), 1]}, "eye1": {"scale": lambda t: [1, 1 - 0.85 * _bump(t, 1.4, 0.12), 1]}}, n=48),
    # drawn: the heart races, eyes wide
    "tense": _anim(0.5, {"heart": {"scale": lambda t: [1.15 + 0.15 * _s(t, 0.25)] * 3}, **{f"tassel{i}": _tw(i, 0.5) for i in range(3)},
                         **{f"eye{i}": {"scale": lambda t: [1.15, 1.25, 1.15]} for i in range(2)}}, n=12),
}

_fang = lambda f: {f"fang{i}": {"rotation": lambda t, i=i: [f(t, i), 0, 0]} for i in range(7)}
_paddle = lambda k: {f"foot{i}": {"rotation": lambda t, i=i: [k * _s(t, 0.5, i * 0.27), 0, 0.6 * k * _s(t, 0.5, i * 0.31)]} for i in range(4)}
_up = lambda t, a, b: _smooth(_ramp(t, a, b))
MOB_ANIMS["tipping_slab"] = {
    # a slab among slabs: quite still, only the eyes in the gap move a little
    "still": _anim(6.0, {"body": {"position": lambda t: [0, -5, 0]}, **{f"spy{i}": {"position": lambda t, i=i: [0.6 * _s(t, 6), 0, 0], "scale": lambda t, i=i: [1, 1 - 0.8 * _bump(t, 2 + 0.3 * i, 0.15), 1]} for i in range(4)}}, n=36),
    # awake: breathes, licks its teeth
    "misc.idle": _anim(2.4, {"body": {"rotation": lambda t: [-3 - 2.5 * _b(t, 2.4), 0, 1.2 * _s(t, 2.4)]}, "jaw": {"rotation": lambda t: [7 + 7 * _b(t, 1.2), 0, 0]}, **_paddle(5), **_fang(lambda t, i: 4 * _s(t, 2.4, i * 0.1))}, n=24),
    # like a wardrobe being moved: over one front corner, then over the other
    "move.walk": _anim(1.4, {"body": {"rotation": lambda t: [-5 - 5 * abs(_s(t, 1.4)), 13 * _s(t, 1.4), 9 * _s(t, 1.4, 0.25)], "position": lambda t: [3 * _s(t, 1.4), 2.4 * abs(_s(t, 1.4)), 0]},
                             "jaw": {"rotation": lambda t: [5 + 5 * _s(t, 0.7), 0, 0]}, **_paddle(16), **_fang(lambda t, i: 5 * _s(t, 0.7, i * 0.13))}, n=28),
    # lifts its front high, the mouth wide open, and comes down with all its weight
    "slam": (1.1, {b: {ch: _curve(1.1, f, 44) for ch, f in chans.items()} for b, chans in {
        "body": {"rotation": lambda t: [-58 * _up(t, 0, 0.5) + 70 * _ramp(t, 0.68, 0.78) ** 2 - 12 * _up(t, 0.85, 1.1), 0, 0]},
        "jaw": {"rotation": lambda t: [34 * _up(t, 0, 0.45) - 34 * _ramp(t, 0.68, 0.76), 0, 0]}, **_fang(lambda t, i: -14 * _up(t, 0.1, 0.4) + 14 * _ramp(t, 0.68, 0.76))}.items()}),
    # flings up whoever climbed on it and goes right over on its back, on top of them
    "flip": (0.9, {b: {ch: _curve(0.9, f, 36) for ch, f in chans.items()} for b, chans in {
        "body": {"rotation": lambda t: [-96 * _up(t, 0, 0.28) - 55 * _ramp(t, 0.5, 0.72) ** 2, 0, 0]}, "jaw": {"rotation": lambda t: [30 * _up(t, 0.1, 0.4), 0, 0]}, **_paddle(20)}.items()}),
    # on its back: helpless, feet in the air, the soft side up
    "back": _anim(1.0, {"body": {"rotation": lambda t: [-151 + 1.6 * _s(t, 0.5), 0, 2.5 * _s(t, 1)]}, "jaw": {"rotation": lambda t: [14 + 14 * _s(t, 0.5), 0, 0]}, **_paddle(34)}, n=20),
    # heaves itself over again
    "right": (0.9, {b: {ch: _curve(0.9, f, 24) for ch, f in chans.items()} for b, chans in {
        "body": {"rotation": lambda t: [-151 * (1 - _up(t, 0.1, 0.85)), 0, 0]}, "jaw": {"rotation": lambda t: [14 * (1 - _up(t, 0, 0.5)), 0, 0]}, **_paddle(20)}.items()}),
}

_ktail = lambda length, k: {f"tail{i}": {"rotation": lambda t, i=i: [0.6 * k * _s(t, length, 0.1 - 0.13 * i), 0, k * _s(t, length, -0.13 * i)]} for i in range(5)}
_grip = lambda f: {f"root{i}": {"rotation": lambda t, i=i: [f(t, i), 0, 0]} for i in range(5)}
MOB_ANIMS["light_kite"] = {
    # waiting: the mouth all but shut, a slow breath; the sail turns its colours to the wind
    "misc.idle": _anim(5.0, {"lip": {"rotation": lambda t: [-5 * _b(t, 5), 0, 0]}, "chin": {"rotation": lambda t: [4 * _b(t, 5), 0, 0]}, "sail": {"rotation": lambda t: [5 * _s(t, 5), 9 * _s(t, 2.5), 7 * _s(t, 5, 0.2)]}, **_ktail(2.5, 16)}, n=40),
    # someone in the thread: chewing, the sail jerks
    "hold": _anim(0.6, {"lip": {"rotation": lambda t: [-26 - 16 * _s(t, 0.6), 0, 0]}, "chin": {"rotation": lambda t: [16 + 10 * _s(t, 0.6), 0, 0]}, "stone": {"rotation": lambda t: [2.5 * _s(t, 0.3), 0, 2 * _s(t, 0.6)]},
                        "sail": {"rotation": lambda t: [12 * _s(t, 0.3), 8 * _s(t, 0.6), 14 * _s(t, 0.6)]}, **_ktail(0.6, 24)}, n=16),
    # torn loose: the stone dangles, roots spread
    "adrift": _anim(2.0, {"stone": {"rotation": lambda t: [9 * _s(t, 2), 16 * _s(t, 2, 0.3), 9 * _s(t, 2, 0.25)]}, "lip": {"rotation": lambda t: [-20 - 6 * _s(t, 1), 0, 0]}, "chin": {"rotation": lambda t: [18, 0, 0]},
                          **_grip(lambda t, i: 38 + 16 * _s(t, 1, i * 0.2)), "sail": {"rotation": lambda t: [-14 + 5 * _s(t, 2), 0, 8 * _s(t, 2, 0.2)]}, **_ktail(1.0, 20)}, n=24),
}
MOB_BOUNDS.update({"rift_spanner": (24, 1), "filing_swarm": (4, 1), "tipping_slab": (8, 1), "light_kite": (4, 1)})


def _paint_ganymede(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """Paints one cube of Ganymede's creatures (over the painted ground of mobs()); False if the detail is not one of theirs."""
    every = [*sides, f["top"], f["bottom"]]
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    size = lambda r: (r[2] - r[0] + 1) * (r[3] - r[1] + 1)

    def spots(r, share, colours):
        for _ in range(int(size(r) * share)):
            t.px(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.choice(colours))

    if detail == "band":  # a skin one sees through: fibres along it, glowing veins that run out from the heart, a firm hem
        for r in (f["top"], f["bottom"]):
            h = r[3] - r[1]
            for x, y in cells(r):
                v = (y - r[1]) / h
                c = _mix(base, hi, 0.5 + 0.35 * math.sin(y * 1.9 + 0.8 * math.sin(x * 0.2)))
                t.px(x, y, (_mix(hi, "ffffff", 0.3) + "e8") if min(v, 1 - v) < 0.045 else _mix(c, lo, 0.45 * abs(2 * v - 1)) + ("78" if rnd.random() < 0.8 else "a0"))
            for k in (0.18, 0.38, 0.5, 0.64, 0.83):
                for x in range(r[0], r[2] + 1):
                    y = round(r[1] + h * k + 1.6 * math.sin((x - r[0]) * 2 * math.pi / (r[2] - r[0] + 1) + k * 9))
                    glow(x, y, "ffb0d8" if k == 0.5 else "8af0f0")
                    if rnd.random() < 0.12:
                        for d in range(1, rnd.randint(2, 4)):
                            if r[1] < y + d < r[3]:
                                glow(x, y + d, "5ac8d8")
        for r in sides:
            t.rect(*r, _mix(hi, "ffffff", 0.2) + "d0")
    elif detail == "fringe":  # threads of all lengths hanging off the hem, a drop of light at the end
        for r in every:
            t.rect(*r, None)
        for r in (f["front"], f["back"]):
            for x in range(r[0], r[2] + 1, 2):
                n = rnd.randint(3, r[3] - r[1])
                t.rect(x, r[1], x, r[1] + n - 1, _mix(base, hi, 0.5) + "c0")
                if rnd.random() < 0.6:
                    glow(x, r[1] + n, "a8fff0")
    elif detail == "bow":  # horn: rings along it, worn pale edges
        for r in every:
            long = r[3] - r[1] > r[2] - r[0]
            for x, y in cells(r):
                k = (y - r[1] if long else x - r[0]) % 7
                t.px(x, y, lo if k == 0 else _mix(base, hi, 0.75) if k in (1, 2) else _mix(base, lo, 0.12 * (k - 3)))
    elif detail in ("strap", "pad"):  # muscle: lengthwise fibres, in between a lit one
        for r in every:
            for x, y in cells(r):
                k = (y - r[1] + (x - r[0]) // 6) % 5
                if k == 0:
                    t.px(x, y, lo)
                elif k == 2 and rnd.random() < 0.7:
                    t.px(x, y, _mix(hi, "ffffff", 0.25))
            if detail == "pad":
                spots(r, 0.05, ("3a5070", "a8e0e8"))
    elif detail == "claw":  # dark horn, paler towards one end
        for r in every:
            n = max(1, r[2] - r[0])
            for x, y in cells(r):
                t.px(x, y, _mix(_mix(lo, base, 0.6), hi, abs(x - r[0]) / n * 0.8) if (x + y) % 5 else lo)
    elif detail == "pink_heart":
        for r in every:
            cx, cy, m = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2, max(r[2] - r[0], r[3] - r[1]) / 2 or 1
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy) / m + 0.2 * (rnd.random() - 0.5)
                glow(x, y, "ffffff" if d < 0.3 else hi if d < 0.62 else base if d < 1.05 else lo)
    elif detail in ("calm_eye", "cold_eye"):  # a wide, dark pupil in a ring of light; the slab's have a slit
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                d = math.hypot((x - cx) * 0.8, y - cy)
                if detail == "calm_eye":
                    glow(x, y, "fff0b0" if d > 1.9 else "ffb84a")
                    if d < 1.7:
                        t.px(x, y, "1a1024")
                        g.rect(x, y, x, y, None)
                else:
                    glow(x, y, hi if abs(y - cy) < 1 else base)
                    if abs(x - cx) < 0.9:
                        t.px(x, y, "06141c")
                        g.rect(x, y, x, y, None)
    elif detail == "filing":  # iron: black with one bright edge, here and there rust
        for r in every:
            for y in range(r[1], r[3] + 1):
                t.px(r[0], y, _mix(hi, "ffffff", 0.35 if y % 4 else 0.7))
            spots(r, 0.07, (hi, "7a3a22", lo))
    elif detail == "pole":
        for r in every:
            for x, y in cells(r):
                glow(x, y, hi if rnd.random() < 0.25 or (x + y) % 6 == 0 else base if rnd.random() < 0.8 else lo)
    elif detail in ("ice_layers", "ice_dust"):  # the land's own ice: thin tilted layers, a dark one now and then; on top dust and frost, footworn steps
        for r in sides:
            for y in range(r[1] + 1, r[3] + 1):
                c = ("c0d1dc", "8ea5b5", "b3c6d2", "5c544c", "a9bfcd", "d8e6ee")[(y - r[1]) % 6 if (y - r[1]) % 12 != 3 else 3]
                for x in range(r[0], r[2] + 1):
                    if rnd.random() < 0.6:
                        t.px(x, min(r[3], y + (x - r[0]) // 14 % 2), c)
            for x in range(r[0], r[2] + 1):
                t.px(x, r[1], "f4f9fc" if rnd.random() < 0.8 else hi)
        r = f["top"]
        a, b = rnd.random() * 6, rnd.random() * 6
        for x, y in cells(r):
            v = math.sin(x * 0.19 + a + math.sin(y * 0.13)) + math.sin(y * 0.23 + b) + 0.7 * (rnd.random() - 0.5)
            if detail == "ice_dust" and v > 0.75:
                t.px(x, y, rnd.choice(("4a433b", "585047", "3b352e", "7a7064")))
            elif v < -0.9:
                t.px(x, y, rnd.choice(("f4f9fc", "e6eef2", "dbe6ec")))
            elif rnd.random() < 0.5:
                t.px(x, y, rnd.choice(("bab09f", "cbc2b2", "c4d2da", "aebfca")))
        t.frame(*r, "f0f6fa")
    elif detail == "icicle":
        for r in sides:
            w = r[2] - r[0] + 1
            for x, y in cells(r):
                v = (y - r[1]) / max(1, r[3] - r[1])
                if abs(x - (r[0] + r[2]) / 2) > w / 2 * (1.15 - v):
                    t.rect(x, y, x, y, None)
                else:
                    t.px(x, y, _mix(hi, base, v) if (x + y) % 4 else "ffffff")
        t.rect(*f["bottom"], None)
    elif detail == "under_flesh":  # cold flesh: folds across it, pale pores, blue lights along the folds
        for r in every:
            for x, y in cells(r):
                k = (y - r[1] + round(1.5 * math.sin((x - r[0]) * 0.3))) % 6
                if k == 0:
                    t.px(x, y, lo)
                elif k == 1:
                    t.px(x, y, _mix(hi, "ffffff", 0.15))
                elif k == 3 and (x - r[0]) % 7 == 3:
                    glow(x, y, "6ac8ff")
    elif detail in ("slab_maw", "kite_maw"):  # into the throat: rings, darker inwards, a glimmer at the bottom
        for r in every:
            cx, cy, m = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2, max(r[2] - r[0], r[3] - r[1]) / 2 or 1
            for x, y in cells(r):
                d = math.hypot((x - cx) / m, (y - cy) / m * 1.8)
                if d < 0.3 and detail == "kite_maw":
                    glow(x, y, "ff8ad0" if d < 0.14 else "c03a90")
                else:
                    t.px(x, y, lo if int(d * 7) % 2 else _mix(lo, base, min(1, d)))
    elif detail in ("stone_rough", "stone_frost"):
        for r in every:
            spots(r, 0.16, ("443d36", "655c52", lo, "8b979e"))
            for _ in range(size(r) // 60):
                x, y = rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3])
                for i in range(rnd.randint(3, 6)):
                    if r[0] <= x <= r[2] and r[1] <= y <= r[3]:
                        t.px(x, y, "1c1815")
                    x, y = x + 1, y + rnd.choice((0, 1, -1))
        if detail == "stone_frost":
            for x, y in cells(f["top"]):
                if rnd.random() < 0.75:
                    t.px(x, y, rnd.choice(("e6eef2", "d2dadd", "f4f9fc")))
            for r in sides:
                for x in range(r[0], r[2] + 1):
                    for y in range(r[1], min(r[3], r[1] + rnd.choice((0, 1, 1, 2, 4))) + 1):
                        t.px(x, y, "dce6ec")
    elif detail == "glow_all":
        for r in every:
            for x, y in cells(r):
                glow(x, y, hi if rnd.random() < 0.3 else base)
    elif detail in ("sail", "bow_tie"):  # the aurora's own cloth: curtains of light side by side, a bright hem
        for r in every:
            for x, y in cells(r):
                v = math.sin((x - (r[0] + r[2]) / 2) * 0.55) + 0.5 * math.sin((x - (r[0] + r[2]) / 2) * 1.7 + 1)
                glow(x, y, hi if x - r[0] < 2 or r[2] - x < 2 else _mix(base, hi, 0.45) if v > 0.7 else base if v > -0.5 else _mix(base, lo, 0.6))
    elif detail == "sail_eye":  # the false eyes that look down from the sky
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                d = math.hypot((x - cx) * 0.75, y - cy)
                if d < 1.8:
                    t.px(x, y, "14061c")
                elif d < 5.2:
                    glow(x, y, hi if d > 3.6 else base)
                else:
                    t.rect(x, y, x, y, None)
    else:
        return False
    return True


# ---- the life of Saturn's rings (docs/planeten/saturn-kreaturen.md, Teil 13zp): nothing walks, everything drifts, spins or shoots along ----
RING_MOBS = ("shepherd_moon", "bolas", "spoke_fan", "helmling")
_RIC, _RDI, _RGO = ("d3dbde", "f8fbfa", "9aa8b2"), ("93877a", "bcb0a0", "655a4e"), ("f0b848", "fff0b8", "a86a1c")
_RSI, _RMW, _RBO = ("c08a8a", "ecc4bc", "7a4a54"), ("6a1828", "b84a50", "24060e"), ("c8c4b4", "f4f0e2", "87816f")
_RFR, _RFW = ("3a3448", "8a80a8", "16121f"), ("2c2258", "6a54c0", "120c28")
_RHS, _RHV, _RHO = ("d8dad6", "ffffff", "9a9e9c"), ("141a2a", "3a4a70", "06080f"), ("d77942", "ffb27a", "8f4a22")
_RRB, _RGA = ("6f8f7c", "b8dcc0", "3d5648"), ("9f8ce6", "e0d8ff", "6450b4")


def _ball(c, r, cols, detail, step=4):
    """A ball of stepped layers round c."""
    out, y = [], -r
    while y < r - 0.01:
        h = min(step, r - y)
        out += _round("y", (c[0], c[2]), 2 * math.sqrt(max(0.5, r * r - min(abs(y + h * 0.35), abs(y + h * 0.65)) ** 2)), c[1] + y, h, cols, detail)
        y += step
    return out


# Shepherd moon: a little Pan with a ring of its own. A cratered ball with a ridge round its waist and one great eye; a thin disc of dust with
# gaps, and in it twelve lumps on their orbit.
_MRND = random.Random(1310)
_MLUMP = [(26 + 5 * (i % 3) / 2, 2.6 + 2.6 * _MRND.random(), i * 30 + 9 * _MRND.random()) for i in range(12)]


def _lump(r, w, a, y=16):
    x, z = r * math.cos(math.radians(a)), r * math.sin(math.radians(a))
    cols = _RDI if int(a) % 3 == 0 else _RIC
    return ([x, y, z], "ring", [([x - w / 2, y - w * 0.42, z - w / 2], [w, w * 0.84, w], cols, "lump"), ([x - w * 0.36, y - w * 0.6, z - w * 0.3], [w * 0.8, w * 1.1, w * 0.62], cols, "lump", [20, 35, 15])])


MOBS["shepherd_moon"] = {
    "body": ([0, 16, 0], None, []),
    "moon": ([0, 16, 0], "body", [*_ball((0, 17, 0), 15, _RIC, "crater", 3.75), *_round("y", (0, 0), 33.6, 14.8, 2.4, _RDI, "ridge"),
                                  ([-11, 26, 2], [7, 4, 7], _RDI, "crater", [0, 20, 14]), ([6, 5, 4], [7, 5, 7], _RIC, "crater", [10, -15, 0]), ([5, 28, -2], [6, 3, 6], _RIC, "crater", [-8, 30, -12])]),
    # the eye looks out over the ring; its corners are painted away, so that it is round
    "eye": ([0, 22.5, -12], "moon", [*_round("z", (0, 22.5), 16, -15.4, 6, _RDI, "eye_rim"), ([-6, 16.5, -16.2], [12, 12, 1.4], _RGO, "moon_eye")]),
    "lid_up": ([0, 27, -13], "eye", [([-6.4, 28.6, -17.4], [12.8, 3, 7], _RDI, "ridge"), ([-8.6, 25.8, -16.8], [2.6, 4.6, 6], _RDI, "ridge", [0, 0, 24]), ([6, 25.8, -16.8], [2.6, 4.6, 6], _RDI, "ridge", [0, 0, -24])]),
    "lid_low": ([0, 16, -13], "eye", [([-6, 13.6, -17], [12, 2.8, 6.4], _RDI, "ridge")]),
    "ring": ([0, 16, 0], "body", [([-35, 15.6, -35], [70, 0.8, 70], _RDI, "ring_disc")], [9, 0, 7]),
    **{f"r{i}": _lump(*_MLUMP[i]) for i in range(12)},
}

# Bolas: two heads of ice at the ends of a sinew. The great one is all mouth, the small one a spiked weight; they whirl round the middle of the sinew.
_BL = 20  # pixels from the middle to each head


def _cord(half, i):
    """Link i of one half of the sinew, from its head to the middle: "s" from the small head (-x), "b" from the great one."""
    x = (-_BL + 5 * i) if half == "s" else (_BL - 5 * i)
    at = x if half == "s" else x - 5
    return ([x, 8, 0], f"{half}{i - 1}" if i else {"s": "small", "b": "big"}[half], [([at - 0.3, 7, -1], [5.6, 2, 2], _RSI, "sinew"), ([at + 1.6, 6.5, -1.5], [2, 3, 3], _RSI, "knot")])


def _wound(k):
    """Link k of the three turns the sinew takes round whom it caught."""
    a = 36 * k
    x, z = 8 * math.cos(math.radians(a)), 8 * math.sin(math.radians(a))
    return ([x - 1, 1.5 + 5 * (k // 10) + 0.5 * (k % 10), z - 2.8], [2, 2, 5.6], _RSI, "sinew", [0, -a, 0])


MOBS["bolas"] = {
    "spin": ([0, 8, 0], None, []),
    "small": ([-_BL, 8, 0], "spin", [*_ball((-_BL - 4, 8, 0), 5, _RDI, "bola_ice", 3.4),
                                     *[([-_BL - 4 + 5.6 * dx - 1, 8 + 5.6 * dy - 1, 5.6 * dz - 1], [2, 2, 2], _RIC, "spike", [45, 0, 45]) for dx, dy, dz in ((-1, 0, 0), (-0.4, 0.9, 0), (-0.4, -0.9, 0), (-0.4, 0, 0.9), (-0.4, 0, -0.9))],
                                     *[([-_BL - 4 - 2.2 + 0.2 * s, 9.4, s * 4.6 - 1], [2, 1.6, 2], _RGO, "bola_eye") for s in (-1, 1)]]),
    **{f"{h}{i}": _cord(h, i) for h in "sb" for i in range(4)},
    "coil": ([0, 8, 0], None, [_wound(k) for k in range(30)]),
    "big": ([_BL, 8, 0], "spin", [
        ([_BL, 9, -7], [9, 6.4, 14], _RIC, "bola_ice"), ([_BL + 2, 15, -5], [7, 2.6, 10], _RIC, "bola_ice"), ([_BL + 7, 9.4, -6], [6, 5, 12], _RIC, "bola_ice"), ([_BL - 1.5, 5.6, -4.6], [5, 6.6, 9.2], _RDI, "bola_ice"),
        ([_BL + 3.4, 7, -6], [8, 3, 12], _RMW, "bola_maw"), *[([_BL + 6.2, 12.4, s * 6.6 - 1.2], [3, 2.6, 2.4], _RGO, "bola_eye") for s in (-1, 1)],
        *[([_BL + 1 + 2 * i, 16.6 - 0.3 * i, z], [2.4, 4 - i, 2.4], _RIC, "spike", [0, 45, -24]) for i, z in ((0, -3.2), (0, 1), (1, -1.2), (1, 3))]]),
    "upper": ([_BL + 2, 9, 0], "big", [*[([_BL + 11.6 - 0.5 * abs(z), 5.2, z - 0.9], [1.8, 4.6, 1.8], _RBO, "tooth", [0, 45, 8]) for z in (-5, -2.5, 0, 2.5, 5)], *[([_BL + x, 5.8, s * 6.4 - 0.8], [1.6, 3.6, 1.6], _RBO, "tooth", [0, 45, 0]) for x in (5, 8.4) for s in (-1, 1)]]),
    "jaw": ([_BL + 2, 7, 0], "big", [([_BL + 1, 0.6, -6.4], [10.6, 4.8, 12.8], _RDI, "bola_ice"), ([_BL + 2.6, 4.6, -5.4], [8.4, 1.2, 10.8], _RMW, "bola_maw"), ([_BL + 3, -1, -4], [6, 2.2, 8], _RDI, "bola_ice"),
                                     *[([_BL + 10.4 - 0.5 * abs(z), 4.4, z - 0.9], [1.8, 4, 1.8], _RBO, "tooth", [0, 45, -8]) for z in (-3.8, -1.3, 1.3, 3.8)]]),
}

# Spoke fan: nine ribs on one joint with skin between them, a face at the joint. Folded a thin staff; open it stands up like a cockscomb and a
# spark climbs from rib to rib.
_FR, _FLEN2, _FOPEN = 9, 34, 158  # ribs, their length, degrees from the first to the last
_fan = lambda i: _FOPEN * (0.5 - i / (_FR - 1))  # where rib i stands when open


def _rib(i):
    n = _FLEN2 - 2.2 * abs(i - 4) * 0.8
    return ([0, 9, 0], "body", [([-0.9, 9, -0.9], [1.8, n * 0.55, 1.8], _RFR, "fan_rib"), ([-0.6, 9 + n * 0.5, -0.6], [1.2, n * 0.5, 1.2], _RFR, "fan_rib"),
                                ([-1.3, 9 + n * 0.52, -1.3], [2.6, 1.6, 2.6], _RFR, "fan_rib")])


def _web(i):
    """The skin right of rib i, in strips that widen outwards; laid for the open fan."""
    half, cubes = math.radians(_FOPEN / (_FR - 1) / 2), []
    n = _FLEN2 - 1.76 * max(abs(i - 4), abs(i - 3)) - 3
    for k in range(5):
        a, b = 5 + (n - 5) * k / 5, 5 + (n - 5) * (k + 1) / 5
        w = 2 * math.tan(half) * (a + b) / 2 + 0.6
        cubes.append(([-w / 2, 9 + a, -0.3], [w, b - a, 0.6], _RFW, "fan_web"))
    return ([0, 9, 0], "body", cubes)


MOBS["spoke_fan"] = {
    "body": ([0, 9, 0], None, []),
    "knob": ([0, 9, 0], "body", [*_ball((0, 8, 0), 5, _RFR, "fan_knob", 3.4), ([-6.4, 5.4, -2], [12.8, 4.6, 4], _RFR, "fan_knob"), ([-2.2, 4.6, -6.2], [4.4, 7, 2.4], _RGO, "fan_eye"),
                                 ([-3.4, 11.2, -5.6], [6.8, 1.8, 3], _RFR, "fan_rib", [16, 0, 0]), ([-3, 3, -5.4], [6, 1.6, 3], _RFR, "fan_rib", [-14, 0, 0])]),
    **{f"claw{i}": ([s * 5.4, 7, 0], "knob", [([s * 5.4 - 1, 1, -1], [2, 6.4, 2], _RFR, "fan_rib", [0, 0, s * 14]), ([s * 6.8 - 0.7, -2.6, -2.2], [1.4, 4.6, 1.4], _RBO, "tooth", [26, 0, s * -10])]) for i, s in enumerate((-1, 1))},
    **{f"tail{i}": ([0, 3 - 5 * i, 0], f"tail{i - 1}" if i else "knob", [([-1.2 + 0.25 * i, -2 - 5 * i, -1.2 + 0.25 * i], [2.4 - 0.5 * i, 5.4, 2.4 - 0.5 * i], _RFR, "fan_rib")]) for i in range(3)},
    **{f"rib{i}": _rib(i) for i in range(_FR)}, **{f"web{i}": _web(i) for i in range(_FR - 1)},
    **{f"bead{i}": ([0, 9 + _FLEN2 - 1.76 * abs(i - 4), 0], f"rib{i}", [([-1.6, 7.6 + _FLEN2 - 1.76 * abs(i - 4), -1.6], [3.2, 3.2, 3.2], ("b8a0ff", "ffffff", "7a50ff"), "bead", [45, 0, 45])]) for i in range(_FR)},
}

# Helmling: a hermit in a space helmet. Two eyes in the dark of the visor, a beard of grasping ribbons under the neck ring, and behind it a bladder
# that swells with stolen hydrogen.


def _ribbon(i, k):
    a = math.radians(30 + 60 * i)
    x, z = 4.2 * math.cos(a), 4.2 * math.sin(a)
    w = 3 - 0.6 * k
    return ([x, 10 - 4.4 * k, z], f"rib{i}_{k - 1}" if k else "beard", [([x - w / 2, 5.4 - 4.4 * k, z - 0.6], [w, 4.8, 1.2], _RRB, "ribbon", [0, 90 - math.degrees(a), 0])]
            + ([([x - 1.4, 4.6 - 4.4 * k, z - 0.8], [2.8, 1.4, 1.6], _RRB, "sucker", [0, 90 - math.degrees(a), 0])] if k == 2 else []))


MOBS["helmling"] = {
    "body": ([0, 14, 0], None, []),
    "helmet": ([0, 12, 0], "body", [
        ([-7, 12, -6.6], [14, 11, 13.6], _RHS, "helm_shell"), ([-6, 23, -5.4], [12, 2.2, 11.4], _RHS, "helm_shell"), ([-8, 13.6, -4.6], [16, 7.6, 9.6], _RHS, "helm_shell"), ([-5.6, 13, 6], [11.2, 8.6, 2.4], _RHS, "helm_shell"),
        ([-6, 13.4, -8.2], [12, 8.6, 2.4], _RHV, "helm_visor"), ([-6.8, 21.4, -8.6], [13.6, 2, 3], _RHO, "helm_trim"), ([-6.8, 12, -8.4], [13.6, 1.6, 3], _RHO, "helm_trim"),
        *[([s * 8.6 - 1, 15, -2], [2, 4.4, 4.4], _RHO, "helm_trim") for s in (-1, 1)], ([6.4, 21, 3], [1, 7, 1], _RHS, "helm_trim", [-8, 0, 6]), ([6.5, 27.4, 1.8], [1.8, 1.8, 1.8], ("e05a5a", "ffb0a0", "8a2020"), "bead")]),
    "ring": ([0, 11, 0], "helmet", _round("y", (0, 0), 15, 10, 2.2, ("8a9098", "c8ced4", "4c5258"), "helm_ring")),
    **{f"eye{i}": ([s * 2.8, 17.6, -8.2], "helmet", [([s * 2.8 - 1.4, 16, -8.5], [2.8, 3.2, 0.8], ("7dffb0", "f0fff4", "2a9a5a"), "bead")]) for i, s in enumerate((-1, 1))},
    "bladder": ([0, 10.5, 2], "body", [*_ball((0, 7.4, 2.4), 4.2, _RGA, "bladder", 2.8)]),
    "beard": ([0, 10, 0], "body", [([-3.4, 7.6, -3.4], [6.8, 3, 6.8], _RRB, "ribbon")]),
    **{f"rib{i}_{k}": _ribbon(i, k) for i in range(6) for k in range(3)},
}

MOB_ANIMS["shepherd_moon"] = {n: _anim(8.0, {
    "ring": {"rotation": lambda t, turns=turns: [0, 45 * turns * t, 0], **({"scale": lambda t, sc=sc: [sc] * 3} if sc != 1 else {})},
    **{f"r{i}": {"rotation": lambda t, i=i: [45 * t * (1 + i % 2), 0, 45 * t * (1 + i % 3)], "position": lambda t, i=i: [0, 0.8 * _s(t, 4, i * 0.21), 0]} for i in range(12)},
    "moon": {"rotation": lambda t: [3 * _s(t, 8), 4 * _s(t, 4), 0], "position": lambda t: [0, 0.8 * _s(t, 8, 0.25), 0]},
    "lid_up": {"position": lambda t, up=up: [0, up - (up + 5) * max(_bump(t, 2.2, 0.16), _bump(t, 2.6, 0.16), _bump(t, 6.3, 0.18)), 0]},
    "lid_low": {"position": lambda t, low=low: [0, low + (4.6 - low) * max(_bump(t, 2.2, 0.16), _bump(t, 2.6, 0.16), _bump(t, 6.3, 0.18)), 0]}}, n=64)
    # drifting, sleepy; fed: round its friend, smiling with the lower lid; towing: the ring close and fast, the eye wide
    for n, turns, sc, up, low in (("misc.idle", 1, 1, -2, 0), ("follow", 3, 0.92, 0, 2.2), ("tow", 6, 0.8, 1, -1))}

# both halves of the sinew swing as mirror images, so that they meet in the middle; torn they do not
_wave = lambda length, k, torn=0: {f"{h}{i}": {"rotation": lambda t, h=h, i=i: [0, (1 if h == "s" else -1) * k * _s(t, length, i / 8) + torn * (h == "b"), (1 if h == "s" else -1) * 0.6 * k * _s(t, length, i / 6 + 0.2) + torn * (h == "s")]}
                                   for h in "sb" for i in range(4)}
_bite = lambda length, k, base=4: {"jaw": {"rotation": lambda t: [0, 0, -base - k * _b(t, length)]}, "upper": {"rotation": lambda t: [0, 0, 0.35 * k * _b(t, length)]}}
_gone = {"scale": lambda t: [0.001] * 3}
MOB_ANIMS["bolas"] = {  # the whirling itself is the renderer's
    "misc.idle": _anim(4.0, {**_wave(4, 9), **_bite(4, 8), "coil": _gone}, n=32),
    "whirl": _anim(0.6, {**_wave(0.6, 2), **_bite(0.3, 18, 10), "coil": _gone}, n=12),
    # wound round someone: the heads close in, the sinew lies about them in three turns
    "wrap": _anim(0.4, {**{f"{h}0": _gone for h in "sb"}, "small": {"position": lambda t: [9, 0, 0]}, "big": {"position": lambda t: [-9, 0, 0]}, **_bite(0.4, 26, 6), "coil": {"scale": lambda t: [1 - 0.05 * _b(t, 0.4), 1, 1 - 0.05 * _b(t, 0.4)]}}, n=10),
    # wound round a rock: hangs there and gasps
    "stuck": _anim(1.6, {**_wave(1.6, 16), **_bite(0.8, 12, 16), "coil": _gone}, n=24),
    # the sinew torn: both heads drift apart, the ends curl
    "torn": _anim(1.2, {**_wave(1.2, 14, 32), **_bite(0.6, 20, 20), "coil": _gone, "small": {"position": lambda t: [-5, 2 * _s(t, 1.2), 0]}, "big": {"position": lambda t: [5, -2 * _s(t, 1.2), 0], "rotation": lambda t: [30 * _s(t, 1.2), 0, 14 * _s(t, 1.2, 0.2)]}}, n=20),
}


def _fold(o, sway=0.0, length=4.0, lit=lambda t, i: 0.001):
    """The fan's bones opened by o(t), 0 to 1; lit(t, i) is the size of the spark on rib i."""
    return {**{f"rib{i}": {"rotation": lambda t, i=i: [0, 0, _fan(i) * (0.035 + 0.965 * o(t)) + sway * _s(t, length, i * 0.07)]} for i in range(_FR)},
            **{f"web{i}": {"rotation": lambda t, i=i: [0, 0, (_fan(i) + _fan(i + 1)) / 2 * (0.035 + 0.965 * o(t)) + sway * _s(t, length, i * 0.07 + 0.03)],
                           "scale": lambda t, i=i: [0.05 + 0.95 * o(t), 0.6 + 0.4 * o(t), 1]} for i in range(_FR - 1)},
            **{f"bead{i}": {"scale": lambda t, i=i: [max(0.001, lit(t, i))] * 3} for i in range(_FR)}}


_ftail = lambda length, k: {f"tail{i}": {"rotation": lambda t, i=i: [k * _s(t, length, -0.15 * i), 0, 0.7 * k * _s(t, length, 0.25 - 0.15 * i)]} for i in range(3)}
_FCH = 2.5  # seconds from the first rib to the bolt (RingMob.SpokeFan.CHARGE)
MOB_ANIMS["spoke_fan"] = {
    "misc.idle": _anim(4.0, {**_fold(lambda t: 0.06 + 0.05 * _b(t, 4), 0.6), **_ftail(4, 16), "body": {"rotation": lambda t: [6 * _s(t, 4), 0, 8 * _s(t, 4, 0.25)]}}, n=16),
    # opens rib by rib; the spark climbs with it and stays on every rib it passed
    "charge": _anim(_FCH, {**_fold(lambda t: _smooth(min(1, t / 1.1)), 0.8, 0.5, lambda t, i: 0 if t < 0.25 + 0.25 * i else 1 + 1.1 * _bump(t, 0.25 + 0.25 * i, 0.2) + 0.2 * _s(t, 0.1, i * 0.3)),
                           **_ftail(0.6, 14), **{f"claw{i}": {"rotation": lambda t, s=s: [-30 * min(1, t), 0, s * 34 * min(1, t)]} for i, s in enumerate((-1, 1))}}, n=50),
    # spent: shut, limp, turning over
    "spent": _anim(3.0, {**_fold(lambda t: 0.0), **_ftail(1.5, 28), "body": {"rotation": lambda t: [0, 0, 120 * t]}, **{f"claw{i}": {"rotation": lambda t, s=s: [20 * _s(t, 1.5), 0, s * -12]} for i, s in enumerate((-1, 1))}}, n=16),
}

_beard = lambda length, k, curl=0, spread=0: {f"rib{i}_{j}": {"rotation": lambda t, i=i, j=j: [
    math.sin(math.radians(30 + 60 * i)) * ((spread if j == 0 else curl) + k * _s(t, length, 0.17 * i - 0.14 * j)), 0,
    -math.cos(math.radians(30 + 60 * i)) * ((spread if j == 0 else curl) + k * _s(t, length, 0.17 * i - 0.14 * j))]} for i in range(6) for j in range(3)}
_belly = lambda f: {"bladder": {"scale": lambda t: [f(t)] * 3}}
_blink = lambda length, *at: {f"eye{i}": {"scale": lambda t: [1, 1 - 0.9 * max(_bump(t, a, 0.09) for a in at), 1]} for i in range(2)}
MOB_ANIMS["helmling"] = {
    # rows along with its beard: spreads it, then claps it shut
    "misc.idle": _anim(2.0, {**_beard(2, 13, 6, 14), **_belly(lambda t: 0.8 + 0.06 * _s(t, 2)), **_blink(2, 0.8), "helmet": {"rotation": lambda t: [4 * _s(t, 2), 0, 3 * _s(t, 2, 0.25)]}, "body": {"position": lambda t: [0, 1.2 * _s(t, 2, 0.3), 0]}}, n=24),
    # sucking: the ribbons round the pack, the bladder pumps
    "sip": _anim(0.8, {**_beard(0.8, 6, 26, 40), **_belly(lambda t: 1.3 + 0.35 * _b(t, 0.8)), **_blink(0.8, 0.4), "helmet": {"rotation": lambda t: [-10 + 6 * _s(t, 0.8), 0, 0]}}, n=16),
    # full to bursting
    "full": _anim(1.2, {**_beard(1.2, 16, 4, 34), **_belly(lambda t: 2.1 + 0.1 * _s(t, 0.6)), **_blink(1.2, 0.5), "body": {"rotation": lambda t: [8, 0, 5 * _s(t, 1.2)]}}, n=20),
    # the gas goes: a balloon let loose, the ribbons trail behind
    "balloon": _anim(0.6, {**_beard(0.2, 22, -4, -12), **_belly(lambda t: 1.9 - 1.0 * t / 0.6 + 0.15 * _s(t, 0.1)), "body": {"rotation": lambda t: [600 * t, 0, 0]}, "eye0": {"scale": lambda t: [1.5] * 3}, "eye1": {"scale": lambda t: [1.5] * 3}}, n=24),
    "dazed": _anim(1.6, {**_beard(1.6, 8, -3, 4), **_belly(lambda t: 0.55), **{f"eye{i}": {"scale": lambda t: [1.2, 0.25, 1], "rotation": lambda t, s=s: [0, 0, s * 28]} for i, s in enumerate((-1, 1))},
                         "body": {"rotation": lambda t: [0, 0, 225 * t]}}, n=16),
}
MOB_BOUNDS.update({"shepherd_moon": (6, 1), "bolas": (6, 0.5), "spoke_fan": (6, 1.5), "helmling": (3, 1)})


def _paint_ring(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """Paints one cube of the ring creatures (over the painted ground of mobs()); False if the detail is not one of theirs."""
    every = [*sides, f["top"], f["bottom"]]
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    size = lambda r: (r[2] - r[0] + 1) * (r[3] - r[1] + 1)
    mid = lambda r: ((r[0] + r[2]) / 2, (r[1] + r[3]) / 2)

    def cracks(r, share, dark, pale):
        for _ in range(int(size(r) * share) + (rnd.random() < 0.5)):
            x, y, dx = rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.choice((-1, 1))
            for _ in range(rnd.randint(3, 8)):
                if not (r[0] <= x <= r[2] and r[1] <= y <= r[3]):
                    break
                t.px(x, y, dark)
                if x + 1 <= r[2]:
                    t.px(x + 1, y, pale)
                x, y = x + (dx if rnd.random() < 0.7 else 0), y + (rnd.random() < 0.7)

    if detail in ("crater", "lump", "bola_ice"):
        for r in every:
            cracks(r, 0.003 if detail == "crater" else 0.012, _mix(base, lo, 0.8), hi)
            if detail == "crater":  # bowls: dark on the side of the light, a bright rim opposite
                for _ in range(max(1, size(r) // 70)):
                    cx, cy, c = rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.uniform(1.6, 4.6)
                    for x, y in cells(r):
                        d = math.hypot(x - cx, y - cy)
                        if d < c:
                            t.px(x, y, _mix(lo, base, 0.1 + 0.8 * (y - cy + c) / (2 * c)))
                        elif d < c + 1.1:
                            t.px(x, y, "ffffff")
            for _ in range(size(r) // 60):
                t.px(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), "ffffff" if detail != "crater" else "a89a88")
    elif detail == "ridge":
        for r in every:
            for x, y in cells(r):
                if (x + 2 * y) % 7 == 0 or rnd.random() < 0.1:
                    t.px(x, y, _mix(base, lo, 0.6))
                elif rnd.random() < 0.12:
                    t.px(x, y, hi)
    elif detail == "ring_disc":  # Saturn's rings in little: dust in bands, two gaps, thin as a breath
        for r in sides:
            t.rect(*r, None)
        for r in (f["top"], f["bottom"]):
            cx, cy = mid(r)
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy) / 2  # pixels of the model
                if d < 19.5 or d > 34.5 or 27.6 < d < 29 or 32.4 < d < 33:
                    t.rect(x, y, x, y, None)
                    continue
                v = 0.5 + 0.3 * math.sin(d * 2.7) + 0.2 * math.sin(d * 6.1 + 1)
                c = _mix("b8a98f", "f6ecd6", v) if d < 28 else _mix("8f8474", "d8ccb4", v)
                t.px(x, y, c + ("5a" if v < 0.4 else "8c" if rnd.random() < 0.85 else "c8"))
    elif detail == "eye_rim":
        for r in every:
            for x, y in cells(r):
                t.px(x, y, _mix("2a1c14", lo, rnd.random() * 0.5))
    elif detail == "moon_eye":  # a calm golden iris, a wide pupil with two lights in it
        r = f["front"]
        cx, cy = mid(r)
        for x, y in cells(r):
            d, a = math.hypot(x - cx, y - cy), math.atan2(y - cy, x - cx)
            if d > 12.2:
                t.rect(x, y, x, y, None)
            elif d < 5 or d > 11.2:
                t.px(x, y, "140c06")
            else:
                glow(x, y, hi if math.sin(a * 13) > 0.75 else base if d > 7 else _mix(base, lo, 0.7))
        for dx, dy, n in ((-3, -3, 2), (1, 1, 1)):
            for i in range(n):
                for j in range(n):
                    glow(round(cx + dx + i), round(cy + dy + j), "ffffff")
        for r in (f["top"], f["bottom"], f["left"], f["right"]):
            t.rect(*r, None)
    elif detail == "bola_maw":
        for r in every:
            for x, y in cells(r):
                t.px(x, y, _mix(lo, base, 0.5 + 0.5 * math.sin(x * 1.3) * math.sin(y * 0.9)))
                if rnd.random() < 0.05:
                    glow(x, y, "ff7a6a")
    elif detail in ("bola_eye", "fan_eye"):
        for r in every:
            cx, cy = mid(r)
            for x, y in cells(r):
                slit = abs(x - cx) < (1.1 if detail == "bola_eye" else 1.4 - 0.15 * abs(y - cy))
                glow(x, y, hi if (x + y) % 3 == 0 else base)
                if slit and r in sides:
                    t.px(x, y, "1a0c04")
                    g.rect(x, y, x, y, None)
    elif detail in ("sinew", "knot"):  # twisted strands
        for r in every:
            for x, y in cells(r):
                k = (x + 2 * y) % 6
                t.px(x, y, hi if k == 0 else lo if k == 3 else base)
    elif detail == "spike":
        for r in every:
            for x, y in cells(r):
                t.px(x, y, _mix(hi, "ffffff", 0.6) if (x - r[0] + y - r[1]) % 4 == 0 else _mix(base, "bfe4ff", 0.5))
    elif detail == "tooth":
        for r in sides:
            for x, y in cells(r):
                t.px(x, y, _mix(hi, base, (y - r[1]) / max(1, r[3] - r[1])) if x > r[0] else lo)
    elif detail == "fan_rib":  # black horn with a violet edge, growth rings
        for r in every:
            for x, y in cells(r):
                t.px(x, y, _mix(base, hi, 0.5) if x == r[0] else lo if (y - r[1]) % 9 == 0 else _mix(base, lo, 0.3 + 0.4 * rnd.random()))
    elif detail == "fan_web":  # dark skin, veins of light that branch outwards
        for r in (f["front"], f["back"]):
            w = r[2] - r[0] + 1
            for x, y in cells(r):
                v = abs((x - r[0] + 0.5) / w - 0.5) * 2
                t.px(x, y, _mix(base, lo, 0.2 + 0.7 * v))
                if abs(((x - r[0]) / w + 0.13 * math.sin(y * 0.6)) % 0.5 - 0.25) < 0.7 / w:
                    glow(x, y, _mix(base, hi, 0.75))
            for _ in range(size(r) // 40):
                glow(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), "c8b8ff")
        for r in (f["top"], f["bottom"], f["left"], f["right"]):
            t.rect(*r, lo)
    elif detail == "fan_knob":
        for r in every:
            cracks(r, 0.02, lo, _mix(base, hi, 0.5))
    elif detail == "bead":
        for r in every:
            for x, y in cells(r):
                glow(x, y, hi if r[0] < x < r[2] and r[1] < y < r[3] else base)
    elif detail == "helm_shell":  # painted metal: scratches, a dent, dust gathered below
        for r in every:
            for x, y in cells(r):
                v = (y - r[1]) / max(1, r[3] - r[1])
                t.px(x, y, _mix(hi, base, min(1, 0.3 + 0.9 * v)) if rnd.random() < 0.94 else lo)
            for _ in range(size(r) // 220 + 1):
                x, y = rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3])
                for k in range(rnd.randint(3, 6)):
                    if x + k <= r[2] and y - k // 2 >= r[1]:
                        t.px(x + k, y - k // 2, "8d9496")
            if size(r) > 300 and r in sides:  # a plate's seam with rivets
                y = (r[1] + r[3]) // 2
                t.rect(r[0], y, r[2], y, lo).rect(r[0], y + 1, r[2], y + 1, hi)
                for x in range(r[0] + 2, r[2], 6):
                    t.px(x, y - 2, _mix(lo, "000000", 0.2))
            if r in sides:
                t.rect(r[0], r[3] - 1, r[2], r[3], _mix(lo, "6a6054", 0.6))
    elif detail == "helm_visor":  # black glass with the sky in it and a crack
        for r in every:
            for x, y in cells(r):
                t.px(x, y, _mix(lo, base, (r[3] - y) / max(1, r[3] - r[1])))
        r = f["front"]
        for i in range(5):
            t.px(r[0] + 2 + i, r[1] + 6 - i, "8aa0d0").px(r[0] + 3 + i, r[1] + 6 - i, "5a70a8")
        for x, y in ((18, 3), (17, 4), (17, 5), (16, 6), (17, 7), (18, 8), (19, 8), (15, 7), (14, 7)):
            t.px(min(r[2], r[0] + x), min(r[3], r[1] + y), "c8d8ff")
    elif detail in ("helm_trim", "helm_ring"):
        for r in every:
            for x, y in cells(r):
                if (x - r[0]) % 6 == 0:
                    t.px(x, y, lo)
                elif rnd.random() < 0.08:
                    t.px(x, y, hi)
    elif detail in ("ribbon", "sucker"):
        for r in every:
            for x, y in cells(r):
                t.px(x, y, _mix(base, hi, 0.7) if x in (r[0], r[2]) else lo if (y - r[1]) % 4 == 0 else base)
                if detail == "sucker" or (y - r[1]) % 4 == 2 and abs(x - mid(r)[0]) < 1:
                    glow(x, y, "bfffd8" if detail == "sucker" else "7dd8a0")
    elif detail == "bladder":  # a thin skin over the gas, veined, lighter where it bulges
        for r in every:
            cx, cy = mid(r)
            for x, y in cells(r):
                d = math.hypot((x - cx) / max(1, r[2] - cx), (y - cy) / max(1, r[3] - cy))
                t.px(x, y, _mix(hi, base, min(1, d)) + "d8")
            cracks(r, 0.02, lo + "e8", hi + "e0")
            for _ in range(size(r) // 30 + 1):
                glow(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), "f0eaff")
    else:
        return False
    return True


# ---- the life of Titan (docs/planeten/titan-kreaturen.md, Teil 13zt): the air carries here and the sea does not ----
TITAN_MOBS = ("dune_skiff", "samara", "magic_island", "canyon_piper", "spark_train")
_THU, _TBE, _TSA = ("5a3a26", "94694a", "2c1a10"), ("b89066", "e8cda4", "7c5a3a"), ("c07a34", "f4c078", "743f16")
_TEY, _TSP, _TVE = ("f0b23c", "fff0b0", "9a5a10"), ("e0cfa8", "fff6dc", "9c8a66"), "8ff0e0"
_TSE, _TWI, _TTH = ("5c2a22", "96503a", "2c100e"), ("b39a62", "e6d49c", "6e5a30"), ("d8ccb0", "fffaea", "8f8468")
_TFO, _TCR, _TMW = ("a9cfd2", "eefcfa", "6b9aa4"), ("8a6a46", "c0a077", "56402a"), ("7a1c2c", "d85a5c", "2e0a12")
_TBA, _THO, _TLI = ("2f5450", "5f8f80", "182f2e"), ("a98a5a", "e2c88e", "64502e"), ("7a4a3e", "b0786a", "442620")
_TGL, _TSK = ("2a2430", "5c5470", "121016"), "7ab8ff"

# Dune skiff: a living sailing boat. A slender hull on one runner, an outrigger on each side, a sail of skin on battens, and a figurehead that looks about.
_TSL = (15, 24, 30, 33, 33, 30, 25, 18, 9)  # length of the sail's strips from the foot to the top


def _sail(j):
    """A third of the sail: three strips of skin between battens, hung on mast j."""
    cubes = []
    for k in range(3 * j, 3 * j + 3):
        y, n = 16 + 6.8 * k, _TSL[k]
        cubes += [([-0.4, y, -3], [0.8, 7, n], _TSA, "sail"), ([-0.9, y - 0.5, -3], [1.8, 1.3, n + 1.5], _TSP, "spar")]
    return ([0, 16 + 20.4 * j, -3], f"mast{j}", cubes)


MOBS["dune_skiff"] = {
    "body": ([0, 5, 0], None, []),
    "hull": ([0, 5, 0], "body", [
        ([-5, 4, -14], [10, 5, 28], _THU, "plank"), ([-6, 6.4, -9], [12, 3.4, 19], _THU, "plank"), ([-3.8, 4.4, -22], [7.6, 4.6, 9], _THU, "plank"), ([-3.8, 4.6, 13], [7.6, 5, 7], _THU, "plank"),
        ([-2.8, 2.4, -18], [5.6, 3, 34], _TBE, "belly"), ([-4.4, 9.4, 1], [8.8, 1.4, 12], _TBE, "belly"), ([-4.8, 9.2, 12], [9.6, 4.4, 2.4], _THU, "plank", [-14, 0, 0]),
        ([-1.2, 0, -18], [2.4, 3, 36], _TSP, "spar"), ([-1.2, 0.9, -25], [2.4, 2, 8.4], _TSP, "spar", [24, 0, 0]),
        *[([s * 6.4 - 0.5, 5.6 + 0.3 * i, -7 + 5 * i], [1, 2, 3], ("8ff0e0", "e0fffa", "3a9a90"), "bead") for s in (-1, 1) for i in range(4)]]),
    "neck": ([0, 7, -19], "body", [_strut_yz((6, -17), (15, -27), 5, 0, _THU, "plank"), ([-2.8, 12, -34], [5.6, 5.4, 9], _THU, "plank"), ([-1.5, 12.6, -43], [3, 2.8, 10], _TSP, "spar"), ([-2, 14.6, -37], [4, 1.8, 6], _THU, "plank", [12, 0, 0]),
                                   *[([s * 2.9 - 0.7, 13.6, -32.4], [1.4, 2.8, 2.8], _TEY, "disc_eye") for s in (-1, 1)], ([-0.5, 16.8, -31], [1, 5, 8], _TSA, "sail", [-18, 0, 0])]),
    "jaw": ([0, 12.4, -34], "neck", [([-1.2, 11.2, -41.4], [2.4, 1.6, 8.4], _TBE, "belly")]),
    **{f"feeler_{n}{i}": ([s * (2.4 + 2.2 * i), 15.4 + 2.6 * i, -27 + 8.4 * i], f"feeler_{n}{i - 1}" if i else "neck", [_strut_yz((15.4 + 2.6 * i, -27 + 8.4 * i), (18 + 2.6 * i, -18 + 8.4 * i), 1.2 - 0.2 * i, s * (2.4 + 2.2 * i), _TSP, "spar")])
       for n, s in (("l", -1), ("r", 1)) for i in range(2)},
    "mast0": ([0, 9, -4], "body", [([-1.5, 8, -5.5], [3, 28, 3], _TSP, "spar"), ([-2.6, 8.4, -6.6], [5.2, 4, 5.2], _THU, "plank")]),
    "mast1": ([0, 36, -4], "mast0", [([-1.2, 35.6, -5.2], [2.4, 21, 2.4], _TSP, "spar")]),
    "mast2": ([0, 56.4, -4], "mast1", [([-0.9, 56, -4.9], [1.8, 24, 1.8], _TSP, "spar"), ([-1.6, 79, -5.6], [3.2, 3.2, 3.2], (_TVE, "ffffff", "3a9a90"), "bead", [45, 0, 45])]),
    **{f"sail{j}": _sail(j) for j in range(3)},
    **{f"arm_{n}": ([s * 4.5, 8, 0], "body", [c for z in (-7, 8) for c in (_strut((s * 4, 7.6), (s * 13, 12.4), 2.2, z, _THU, "plank"), _strut((s * 12.4, 12.6), (s * 20, 2.6), 1.9, z, _THU, "plank"), ([s * 12.8 - 1.5, 11, z - 1.5], [3, 3, 3], _TBE, "belly", [0, 0, 45]))])
       for n, s in (("l", -1), ("r", 1))},
    **{f"float_{n}": ([s * 20, 3, 0], f"arm_{n}", [([s * 20 - 1.7, 0, -12], [3.4, 3.2, 26], _THU, "plank"), ([s * 20 - 1.4, 0.8, -19], [2.8, 2.4, 8], _THU, "plank", [20, 0, 0]), ([s * 20 - 1.1, 0.8, 13.4], [2.2, 2, 6], _TBE, "belly", [-14, 0, 0])]) for n, s in (("l", -1), ("r", 1))},
    "tail": ([0, 6, 18], "body", [([-0.8, 3, 18], [1.6, 7, 8], _THU, "plank"), ([-0.5, 4, 25], [1, 11, 7], _TSA, "sail", [-12, 0, 0])]),
}

# Samara: a maple seed. One long wing at a heavy head with a single eye and a thorn below; nothing about it is symmetrical.
_TWZ = ((-3.4, 5), (-5.6, 10.6), (-6.4, 14.4), (-3.6, 11))  # front and back edge of the wing's four pieces


def _blade(i):
    x, (a, b) = 5 + 12 * i, _TWZ[i]
    return ([x, 9, 0], f"wing{i - 1}" if i else "seed", [
        ([x, 7.9, a], [12.6, 2.2 - 0.3 * i, 2.8 - 0.3 * i], _TSE, "wing_edge"), ([x, 8.4, a + 2], [12.6, 0.9, b - a - 2], _TWI, "wing"),
        *([([x + 12, 8.4, -1.4], [4.6, 0.9, 9], _TWI, "wing")] if i == 3 else [])])


MOBS["samara"] = {
    "spin": ([0, 8, 0], None, []),
    "seed": ([0, 8, 0], "spin", [*_round("y", (0, 0), 9, 2, 2.6, _TSE, "seed"), *_round("y", (0, 0), 14, 4.2, 3.6, _TSE, "seed"), *_round("y", (0, 0), 15, 7.4, 3.4, _TSE, "seed"), *_round("y", (0, 0), 11, 10.6, 2.4, _TSE, "seed"),
                                 ([-2, -1.4, -2], [4, 4, 4], _TTH, "thorn", [0, 45, 0]), ([-1.1, -6.6, -1.1], [2.2, 6, 2.2], _TTH, "thorn", [0, 45, 0]),
                                 ([4, 6.6, -4.4], [5, 4.6, 7], _TSE, "seed")]),
    "eye": ([-6, 7.4, 0], "seed", [([-9.2, 3.4, -4.2], [3.4, 8.4, 8.4], _TEY, "disc_eye")]),
    "lid_up": ([-6, 11, 0], "seed", [([-10, 10.8, -5], [5, 2.6, 10], _TSE, "seed", [0, 0, 14])]),
    "lid_low": ([-6, 4, 0], "seed", [([-9.8, 1.6, -4.6], [5, 2.2, 9.2], _TSE, "seed", [0, 0, -12])]),
    **{f"tuft{i}": ([-3, 12, z], "seed", [_strut((-3, 12), (-11 - 2 * (i == 1), 19 + 2 * (i == 1)), 1.3, z, _TWI, "spar")]) for i, z in enumerate((-3.4, 0, 3.4))},
    **{f"wing{i}": _blade(i) for i in range(4)},
}

# Magic island: a raft of nitrogen bubbles with a crust of pebbles on top, each bubble with a light in it. Four mouths under its rim, from each hangs
# a string of bubbles to the bottom of the sea (the renderer strings them, ten beads each).
_TRND = random.Random(2413)
_TB = [(0, 5, 0, 11)] + [(15.5 * math.cos(a), 3 + 1.6 * (i % 2), 15.5 * math.sin(a), 7.4 + 1.5 * (i % 3) / 2) for i, a in ((i, 2 * math.pi * i / 7) for i in range(7))] \
    + [(24.5 * math.cos(a), 0.6 + 1.4 * _TRND.random(), 24.5 * math.sin(a), 3.4 + 1.8 * _TRND.random()) for a in (2 * math.pi * (i + 0.5) / 12 for i in range(12))]
_TMX = [(28 * math.cos(math.radians(45 + 90 * i)), 28 * math.sin(math.radians(45 + 90 * i))) for i in range(4)]  # as in TitanMob.MagicIsland.RIM


def _drop(k):
    r = 2.7 - 0.09 * k + (0.7 if k % 3 == 1 else 0)
    return ([0, 0, 0], None, [([-r, -r, -r * 0.7], [2 * r, 2 * r, 1.4 * r], _TFO, "drop"), ([-r * 0.7, -r, -r], [1.4 * r, 2 * r, 2 * r], _TFO, "drop")])


MOBS["magic_island"] = {
    "raft": ([0, 0, 0], None, []),
    **{f"b{i}": ([x, y, z], "raft", _ball((x, y, z), r, _TFO, "foam", r * 0.55)) for i, (x, y, z, r) in enumerate(_TB)},
    "crust": ([0, 8, 0], "raft", [([-8, 14.6, -7], [15, 2.2, 13], _TCR, "crust", [3, 18, -4]), ([-22, 10.4, -9], [14, 2, 12], _TCR, "crust", [-5, -24, 12]), ([8, 10.6, -14], [13, 2, 13], _TCR, "crust", [9, 30, -12]), ([4, 10.6, 5], [14, 2, 11], _TCR, "crust", [-10, 12, -9]),
                                  ([-14, 10.8, 6], [13, 2, 11], _TCR, "crust", [-11, -10, 9]), ([-4, 16.4, -4], [5, 3, 5], _TCR, "crust", [0, 40, 10]), ([3, 16, 1], [3.6, 2.6, 3.6], _TCR, "crust", [12, 10, 0]), ([-15, 12.4, -4], [4, 2.6, 4], _TCR, "crust", [0, 25, 0])]),
    **{f"maw{i}": ([x, 0, z], "raft", [*_round("y", (x, z), 10, -5, 5, _TMW, "maw"), *[([x + 3.9 * math.cos(a) - 0.7, -8.4, z + 3.9 * math.sin(a) - 0.7], [1.4, 4, 1.4], _TTH, "thorn", [0, 45, 0]) for a in (2 * math.pi * n / 7 for n in range(7))]]) for i, (x, z) in enumerate(_TMX)},
    **{f"drop{i}_{k}": _drop(k) for i in range(4) for k in range(10)},
    **{f"cord{i}_{k}": ([0, 0, 0], None, [([-0.5, 0, -0.5], [1, 16, 1], _TFO, "drop")]) for i in range(4) for k in range(10)},
}

# Canyon piper: a set of bagpipes that squats like a toad. A fat bag with a weave of stripes, four horns of different lengths, a chanter for a trunk.
_TPI = ((-13, 27, 7, 25, -13, 6), (-4.5, 30, 11, 46, -4, 12), (5, 30, 9, 35, 6, 8), (14, 26, 4, 18, 15, 2))  # x, y, z of the foot, length, lean to the side, lean back


def _horn(i):
    x, y, z, n, a, b = _TPI[i]
    lower, w = n * 0.55, 6.4 - 0.4 * i % 2
    return {f"horn{i}": ([x, y, z], "bag", [*_round("y", (x, z), w + 2.6, y - 2, 4, _THO, "horn"), *_round("y", (x, z), w, y + 1.6, lower, _THO, "horn")], [b, 0, a]),
            f"bell{i}": ([x, y + lower, z], f"horn{i}", [*_round("y", (x, z), w + 1.4, y + lower - 0.4, 2.2, _THO, "horn"), *_round("y", (x, z), w - 1, y + lower + 1, n - lower - 4, _THO, "horn"),
                                                       *_round("y", (x, z), w + 2, y + n - 4, 2.6, _THO, "horn"), *_round("y", (x, z), w + 5.4, y + n - 1.8, 3.4, _THO, "bell")], [b * 0.5, 0, a * 0.7])}


MOBS["canyon_piper"] = {
    "body": ([0, 0, 0], None, [([s * 11 - 6, 0, -25], [12, 3.4, 15], _TLI, "web", [0, s * -14, 0]) for s in (-1, 1)] + [([s * 20 - 5.5, 0, 2], [11, 4.4, 17], _TLI, "web", [0, s * 18, 0]) for s in (-1, 1)]),
    "bag": ([0, 2, 2], "body", [c for w, y, h in ((26, 1, 3.6), (36, 4, 5), (42, 8.4, 9), (40, 17, 5.4), (33, 22, 4.4), (23, 26, 3.4)) for c in _round("y", (0, 2), w, y, h, _TBA, "tartan")]),
    **{f"brow{n}": ([s * 9, 21, -13], "bag", [*_ball((s * 9, 22, -13), 5.4, _TBA, "tartan", 3.6)]) for n, s in (("l", -1), ("r", 1))},
    **{f"eye{n}": ([s * 9.4, 22, -17], f"brow{n}", [([s * 9.4 - 3, 19.6, -19.2], [6, 5.4, 2], _TEY, "toad_eye")]) for n, s in (("l", -1), ("r", 1))},
    **{f"lid{n}": ([s * 9.4, 25, -15], f"brow{n}", [([s * 9.4 - 3.8, 23.6, -20], [7.6, 2.6, 6], _TBA, "tartan", [8, 0, s * -6])]) for n, s in (("l", -1), ("r", 1))},
    "lips": ([0, 13, -17], "bag", [([-11, 13.4, -21.4], [22, 2.8, 6], _TLI, "lip"), ([-10, 10.4, -20.8], [20, 2.8, 6], _TLI, "lip")]),
    "chant0": ([0, 13, -20], "bag", [*_round("z", (0, 13), 7, -27, 7, _THO, "horn")]),
    "chant1": ([0, 13, -26], "chant0", [*_round("y", (0, -27), 5.6, 3, 11.6, _THO, "holes")]),
    "chant2": ([0, 4, -27], "chant1", [*_round("y", (0, -27), 8, 0.6, 3, _THO, "horn")]),
    **_horn(0), **_horn(1), **_horn(2), **_horn(3),
}

# Spark train: six arches of melted sand in single file, like the humps of a sea serpent, nothing between them; the first carries a head with two electrodes.
_TAR = [(13 * math.sin(math.radians(a)), -13 * math.cos(math.radians(a))) for a in range(0, 181, 30)]  # y, z along an arch from its front foot to its back foot


def _arch(i):
    thick = (4.6, 6, 7.2, 7.2, 6, 4.6)
    cubes = [_strut_yz(_TAR[k], _TAR[k + 1], thick[k] - 0.35 * i, 0, _TGL, "fulgurite") for k in range(6)]
    cubes += [([-0.9 + dx, 13.6 + dy, dz - 0.9], [1.8, 6 - abs(dz) * 0.35 - 0.3 * i, 1.8], _TGL, "spine", [-dz * 5, 0, dx * -9]) for dx, dy, dz in ((0, 2, 0), (1.8, 0.6, -5), (-1.8, 0.6, 5), (-1.6, 0.8, -4), (1.6, 0.8, 4))]
    return ([0, 0, 0], None, cubes)


MOBS["spark_train"] = {
    **{f"h{i}": _arch(i) for i in range(6)},
    "head": ([0, 7, -13], "h0", [([-4.4, 3.4, -20], [8.8, 7.4, 9], _TGL, "fulgurite"), ([-3.4, 4, -25], [6.8, 4.6, 6], _TGL, "fulgurite"), ([-5.4, 8.4, -18], [10.8, 3.4, 6], _TGL, "fulgurite", [10, 0, 0]),
                                 *[([s * 4.5 - 0.6, 6.4, -18.4], [1.2, 2.2, 4.4], (_TSK, "ffffff", "2a5ab0"), "bead", [14, 0, 0]) for s in (-1, 1)]]),
    "maul": ([0, 4.4, -18], "head", [([-3, 1.4, -24.4], [6, 2.4, 8], _TGL, "fulgurite"), *[([x - 0.6, 3.2, -24], [1.2, 2, 1.2], (_TSK, "ffffff", "2a5ab0"), "bead", [0, 45, 0]) for x in (-2, 0, 2)]]),
    **{f"rod_{n}": ([s * 3, 11, -15], "head", [_strut_yz((10.6, -15), (20, -20), 1.4, s * 3.4, _TGL, "spine"), ([s * 3.4 - 1.5, 19.4, -21.8], [3, 3, 3], (_TSK, "ffffff", "2a5ab0"), "bead", [45, 0, 45])]) for n, s in (("l", -1), ("r", 1))},
}

_luff = lambda length, k, full=0.0: {f"sail{j}": {"rotation": lambda t, j=j: [0, full * (1 + 0.35 * j) + k * (1 + 0.6 * j) * _s(t, length, -0.12 * j), 0]} for j in range(3)}
_ride = lambda length, k: {**{f"arm_{n}": {"rotation": lambda t, s=s, ph=ph: [0, 0, s * k * _s(t, length, ph)]} for n, s, ph in (("l", 1, 0), ("r", -1, 0.35))},
                           **{f"float_{n}": {"rotation": lambda t, ph=ph: [1.6 * k * _s(t, length, ph + 0.2), 0, 0]} for n, ph in (("l", 0), ("r", 0.35))}}
_twitch = lambda length, k: {f"feeler_{n}{i}": {"rotation": lambda t, s=s, i=i: [k * _s(t, length, 0.1 * s - 0.15 * i), s * k * _s(t, length, 0.3 - 0.15 * i), 0]} for n, s in (("l", -1), ("r", 1)) for i in range(2)}
MOB_ANIMS["dune_skiff"] = {
    # at rest: the sail luffs, the head looks about, now and then it yawns
    "misc.idle": _anim(6.0, {**_luff(3, 5), **_ride(3, 1.6), **_twitch(2, 9), "body": {"position": lambda t: [0, 0.4 * _b(t, 3), 0]}, "neck": {"rotation": lambda t: [3 * _s(t, 3), 16 * _bump(t, 1.6, 0.8) - 20 * _bump(t, 4.2, 0.8), 0]},
                             "jaw": {"rotation": lambda t: [-22 * _bump(t, 3, 0.4), 0, 0]}, "tail": {"rotation": lambda t: [0, 12 * _s(t, 3), 0]}, "mast1": {"rotation": lambda t: [1.2 * _s(t, 3, 0.2), 0, 0]}}, n=36),
    # before the wind: heeled over, one float in the air, the sail full, the neck stretched
    "move.walk": _anim(1.6, {**_luff(0.8, 2.5, 15), "body": {"rotation": lambda t: [1.4 * _s(t, 0.8), 0, 7 + 1.5 * _s(t, 1.6)], "position": lambda t: [0, 1.6 + 0.5 * _s(t, 0.8), 0]}, **_ride(0.8, 2.4), **_twitch(0.8, 5),
                             "neck": {"rotation": lambda t: [15 + 2 * _s(t, 0.8), 0, -5]}, "tail": {"rotation": lambda t: [0, 9 * _s(t, 0.8), 0]}, "mast0": {"rotation": lambda t: [-2, 0, 0]}, "mast1": {"rotation": lambda t: [-3 + 0.8 * _s(t, 0.8), 0, 0]}, "mast2": {"rotation": lambda t: [-4 + 1.2 * _s(t, 0.8, -0.1), 0, 0]}}, n=20),
    # asleep: the mast laid back over the stern, the sail folded to a third, the head on the ground
    "sleep": _anim(4.0, {"mast0": {"rotation": lambda t: [-66 + 0.8 * _s(t, 4), 0, 0]}, "mast1": {"rotation": lambda t: [-9, 0, 0]}, "mast2": {"rotation": lambda t: [-6, 0, 0]}, **{f"sail{j}": {"scale": lambda t: [1, 1, 0.24], "rotation": lambda t: [0, 0, 0]} for j in range(3)},
                         "body": {"position": lambda t: [0, -0.6 + 0.6 * _b(t, 4), 0]}, "neck": {"rotation": lambda t: [27 - 2 * _b(t, 4), 14, 0]}, "tail": {"rotation": lambda t: [0, 34, 0]}, **{f"arm_{n}": {"rotation": lambda t, s=s: [0, 0, s * (3 - _b(t, 4))]} for n, s in (("l", 1), ("r", -1))}}, n=16),
}

_flex = lambda length, k, up: {f"wing{i}": {"rotation": lambda t, i=i: [0, 0, -up[i] - k * _s(t, length, -0.12 * i)]} for i in range(4)}  # up: degrees each piece is bent upwards
_lids = lambda f: {"lid_up": {"rotation": lambda t: [0, 0, -26 * f(t)]}, "lid_low": {"rotation": lambda t: [0, 0, 20 * f(t)]}}
_tufts = lambda length, k, base=0: {f"tuft{i}": {"rotation": lambda t, i=i: [0, 0, base + k * _s(t, length, 0.2 * i)]} for i in range(3)}
MOB_ANIMS["samara"] = {
    # hanging head up under a roof, its wing wrapped down round it, asleep
    "hang": _anim(5.0, {"spin": {"position": lambda t: [0, 2, 0], "rotation": lambda t: [180, 6 * _s(t, 5), 3 * _s(t, 5, 0.25)]}, **_flex(5, 2, (78, 14, 12, 10)), **_lids(lambda t: 1 - 0.8 * _bump(t, 3.4, 0.3)), **_tufts(2.5, 6, 30)}, n=24),
    # coming down out of the haze, slowly turning
    "misc.idle": _anim(1.2, {"spin": {"rotation": lambda t: [0, 300 * t, 0], "position": lambda t: [0, 0.8 * _s(t, 1.2), 0]}, "seed": {"rotation": lambda t: [0, 0, 7]}, **_flex(1.2, 3, (12, 5, 4, 3)), **_lids(lambda t: 0.35), **_tufts(0.6, 8, -20)}, n=16),
    # cutting: as fast as it can, flat out
    "dive": _anim(0.4, {"spin": {"rotation": lambda t: [0, 900 * t, 0]}, "seed": {"rotation": lambda t: [0, 0, 3]}, **_flex(0.4, 1.5, (4, 2, 1, -2)), **_lids(lambda t: -0.3), **_tufts(0.2, 8, -36)}, n=12),
    # its thorn in the ground, the wing up like a flag, shaking to get free
    "stuck": _anim(0.8, {"spin": {"position": lambda t: [0, -3.4, 0], "rotation": lambda t: [5 * _s(t, 0.4), 0, 12 + 4 * _s(t, 0.8)]}, **_flex(0.4, 6, (58, 10, 8, 8)), **_lids(lambda t: -0.5), **_tufts(0.2, 14, -10), "eye": {"rotation": lambda t: [18 * _s(t, 0.8), 0, 0]}}, n=16),
}

_foam = lambda length, k, base=1.0: {f"b{i}": {"scale": lambda t, i=i: [base + k * _s(t, length, 0.137 * i)] * 3} for i in range(len(_TB))}
_gape = lambda f: {f"maw{i}": {"scale": lambda t, i=i: [f(t, i), 1, f(t, i)]} for i in range(4)}
MOB_ANIMS["magic_island"] = {
    "misc.idle": _anim(6.0, {**_foam(3, 0.06), **_gape(lambda t, i: 0.8 + 0.12 * _s(t, 3, 0.25 * i)), "raft": {"position": lambda t: [0, 0.8 * _s(t, 6), 0], "rotation": lambda t: [1.4 * _s(t, 6, 0.2), 0, 1.4 * _s(t, 6)]}}, n=24),
    # a string has caught someone: it pants, the mouths open wide
    "feed": _anim(0.8, {**_foam(0.8, 0.12), **_gape(lambda t, i: 1.25 + 0.25 * _s(t, 0.8, 0.25 * i)), "raft": {"position": lambda t: [0, 0.8 * _s(t, 0.8), 0], "rotation": lambda t: [2 * _s(t, 0.8, 0.2), 0, 2 * _s(t, 0.8)]}}, n=16),
    # burst: a clot of small bubbles under the surface
    "gone": _anim(1.6, {**_foam(0.8, 0.08, 0.3), **_gape(lambda t, i: 0.35), "raft": {"scale": lambda t: [0.62] * 3}, "crust": {"scale": lambda t: [0.001] * 3}}, n=16),
}

_lid = lambda f: {f"lid{n}": {"rotation": lambda t: [38 * f(t), 0, 0]} for n in "lr"}
_horns = lambda length, k, lean=0: {**{f"horn{i}": {"rotation": lambda t, i=i: [lean + k * _s(t, length, 0.23 * i), 0, 0.7 * k * _s(t, length, 0.23 * i + 0.25)]} for i in range(4)},
                                    **{f"bell{i}": {"rotation": lambda t, i=i: [0.4 * lean + 1.3 * k * _s(t, length, 0.23 * i - 0.1), 0, 0]} for i in range(4)}}
_trunk = lambda length, k, lift=0: {f"chant{i}": {"rotation": lambda t, i=i: [(lift if i == 0 else 0.3 * lift) + k * _s(t, length, -0.15 * i), k * _s(t, length, 0.25 - 0.15 * i), 0]} for i in range(3)}
_bag = lambda f: {"bag": {"scale": lambda t: [f(t), 1 + 0.5 * (f(t) - 1), f(t)]}}
MOB_ANIMS["canyon_piper"] = {
    "misc.idle": _anim(5.0, {**_bag(lambda t: 1 + 0.03 * _s(t, 5)), **_horns(5, 2.2), **_trunk(5, 5), **_lid(lambda t: 0.55 + 0.45 * _bump(t, 2.2, 0.25))}, n=24),
    # breathing in: it swells, the horns spread, the eyes open
    "inhale": _anim(3.0, {**_bag(lambda t: 1 + 0.3 * _smooth(t / 3)), **_horns(0.5, 1.2, 6), **_trunk(0.5, 3, 24), **_lid(lambda t: 0.4 - 0.7 * t / 3), "lips": {"scale": lambda t: [1 - 0.25 * t / 3, 1, 1]}}, n=24),
    # the chord: the horns shake, the bag goes flat
    "blow": _anim(2.0, {**_bag(lambda t: 1.3 - 0.45 * _smooth(t / 2) + 0.015 * _s(t, 0.1)), **{f"horn{i}": {"rotation": lambda t, i=i: [-5 + 2.4 * _s(t, 0.2, 0.23 * i), 0, 2 * _s(t, 0.2, 0.23 * i + 0.25)], "scale": lambda t, i=i: [1 + 0.07 * _s(t, 0.1, 0.25 * i), 1, 1 + 0.07 * _s(t, 0.1, 0.25 * i)]} for i in range(4)},
                        **_trunk(0.4, 6, 40), **_lid(lambda t: 1.15)}, n=40),
    # struck: all four horns come down over its eyes and blow at whoever it was
    "angry": _anim(0.8, {**_bag(lambda t: 1.15 + 0.05 * _s(t, 0.2)), **{f"horn{i}": {"rotation": lambda t, i=i: [62 + 3 * _s(t, 0.2, 0.23 * i), 0, 0]} for i in range(4)}, **_trunk(0.2, 6, 55), **_lid(lambda t: -0.4)}, n=16),
}

_train = lambda length, lift, gap=27: {f"h{i}": {"position": lambda t, i=i: [0, -2 + lift * _s(t, length, 0.17 * i), gap * i], "rotation": lambda t, i=i: [0, 0, 5 * _s(t, length, 0.17 * i + 0.25)]} for i in range(6)}
_rods = lambda length, k: {f"rod_{n}": {"rotation": lambda t, s=s: [k * _s(t, length, 0.1 * s), 0, s * k * _s(t, length, 0.3)]} for n, s in (("l", -1), ("r", 1))}
MOB_ANIMS["spark_train"] = {  # where the arches stand is the renderer's; the first keyframes only serve the preview
    "misc.idle": _anim(2.0, {**_train(2, 2), **_rods(2, 8), "head": {"rotation": lambda t: [4 * _s(t, 2), 9 * _s(t, 4), 0]}, "maul": {"rotation": lambda t: [-8 * _b(t, 1), 0, 0]}}, n=16),
    "charge": _anim(0.4, {**_train(0.4, 1), **_rods(0.2, 12), "head": {"rotation": lambda t: [-12, 0, 3 * _s(t, 0.2)]}, "maul": {"rotation": lambda t: [-26 - 6 * _b(t, 0.2), 0, 0]}}, n=12),
}
MOB_BOUNDS.update({"dune_skiff": (7, 2.5), "samara": (7, 0.5), "magic_island": (8, 0.5), "canyon_piper": (8, 3), "spark_train": (12, 0.5)})


def _paint_titan(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """Paints one cube of Titan's creatures (over the painted ground of mobs()); False if the detail is not one of theirs."""
    every = [*sides, f["top"], f["bottom"]]
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    size = lambda r: (r[2] - r[0] + 1) * (r[3] - r[1] + 1)
    mid = lambda r: ((r[0] + r[2]) / 2, (r[1] + r[3]) / 2)

    def wander(r, share, put):
        """Crooked lines: put(x, y) on each of their pixels."""
        for _ in range(int(size(r) * share) + (rnd.random() < 0.5)):
            x, y, dx = rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.choice((-1, 1))
            for _ in range(rnd.randint(3, 9)):
                if not (r[0] <= x <= r[2] and r[1] <= y <= r[3]):
                    break
                put(x, y)
                x, y = x + (dx if rnd.random() < 0.6 else 0), y + (rnd.random() < 0.7)

    if detail == "plank":  # horn grown in long overlapping plates, like the strakes of a boat
        for r in every:
            wide = r[2] - r[0] >= r[3] - r[1]
            for x, y in cells(r):
                k = (y - r[1] + round(0.8 * math.sin(x * 0.23))) if wide else (x - r[0] + round(0.8 * math.sin(y * 0.23)))
                if k % 5 == 4:
                    t.px(x, y, _mix(lo, "000000", 0.25))
                elif k % 5 == 0:
                    t.px(x, y, _mix(base, hi, 0.7))
                elif rnd.random() < 0.08:
                    t.px(x, y, _mix(base, lo, 0.7))
    elif detail == "belly":
        for r in every:
            for x, y in cells(r):
                if (x + y) % 6 == 0 and rnd.random() < 0.6:
                    t.px(x, y, _mix(base, lo, 0.4))
                elif rnd.random() < 0.07:
                    t.px(x, y, hi)
    elif detail == "spar":  # pale horn, ringed
        for r in every:
            wide = r[2] - r[0] >= r[3] - r[1]
            for x, y in cells(r):
                if ((x - r[0]) if wide else (y - r[1])) % 9 == 8:
                    t.px(x, y, lo)
    elif detail == "sail":  # skin with the light behind it, veins that fork towards the edge, holes and a frayed leech
        for fn in ("left", "right"):
            r = f[fn]
            w, h = r[2] - r[0] + 1, r[3] - r[1] + 1
            for x, y in cells(r):
                u = (x - r[0]) / w if fn == "left" else (r[2] - x) / w  # 0 at the mast
                t.px(x, y, _mix(_mix(hi, base, min(1, 0.25 + u)), lo, 0.25 * rnd.random()) + "d0")
                if u > 0.94 and rnd.random() < 0.45:
                    t.rect(x, y, x, y, None)
            for n in range(max(1, h // 7)):  # veins
                y, x = r[1] + (n + 0.5) * h / max(1, h // 7), 0.0
                dy = rnd.uniform(-0.12, 0.12)
                while x < w * 0.92:
                    px, py = (r[0] + int(x)) if fn == "left" else (r[2] - int(x)), int(y)
                    if r[1] <= py <= r[3]:
                        glow(px, py, _mix(_TVE, base, min(0.75, x / w)))
                    x, y = x + 1, y + dy
                    if rnd.random() < 0.07:
                        dy = rnd.uniform(-0.35, 0.35)
        for fn in ("top", "bottom", "front", "back"):
            t.rect(*f[fn], lo + "d0")
    elif detail == "bead":
        for r in every:
            for x, y in cells(r):
                glow(x, y, hi if r[0] < x < r[2] and r[1] < y < r[3] else base)
    elif detail == "disc_eye":  # a round golden eye with a slit; its corners are painted away
        for fn, r in f.items():
            cx, cy = mid(r)
            rx, ry = (r[2] - r[0] + 1) / 2, (r[3] - r[1] + 1) / 2
            if fn in ("top", "bottom", "front", "back"):
                for x, y in cells(r):
                    t.px(x, y, _mix(lo, "000000", 0.4))
                continue
            for x, y in cells(r):
                d = math.hypot((x - cx) / rx, (y - cy) / ry)
                if d > 1.04:
                    t.px(x, y, "1c0c08")
                elif d > 0.86:
                    t.px(x, y, "2a120a")
                elif abs(x - cx) < 0.2 * rx and abs(y - cy) < 0.66 * ry:
                    t.px(x, y, "160806")
                else:
                    glow(x, y, hi if d < 0.42 or math.sin(9 * math.atan2(y - cy, x - cx)) > 0.6 else base)
            glow(round(cx - 0.4 * rx), round(cy - 0.45 * ry), "ffffff")
    elif detail == "seed":  # a hard shell in ridges that run from pole to pole
        for r in every:
            for x, y in cells(r):
                k = (x + round(1.2 * math.sin(y * 0.5))) % 6
                if k == 0:
                    t.px(x, y, _mix(lo, "000000", 0.2))
                elif k == 1:
                    t.px(x, y, _mix(base, hi, 0.8))
    elif detail == "wing_edge":  # the cutting edge: horn, its rim red-hot from the air
        for fn, r in f.items():
            for x, y in cells(r):
                if fn == "front" or fn == "top" and y >= r[3] - 1 or fn == "bottom" and y <= r[1]:
                    glow(x, y, "ffb08a" if (x * 3 + y) % 7 == 0 else "ff5a3c")
                elif (x + y) % 5 == 0:
                    t.px(x, y, lo)
    elif detail == "wing":  # parchment: veins sweep from the edge back to the tip
        for fn in ("top", "bottom"):
            r = f[fn]
            h = r[3] - r[1] + 1
            for x, y in cells(r):
                v = (y - r[1]) / h if fn == "bottom" else (r[3] - y) / h  # 0 at the cutting edge
                k = (x + 2.2 * h * v * v + 1.5 * math.sin(y * 0.3)) % 8
                t.px(x, y, _mix(lo, base, 0.2) if k < 1.2 else _mix(hi, base, min(1, 0.2 + v)) if k < 3 else _mix(base, lo, 0.35 * v))
                if v > 0.9 and (x // 2 + y) % 5 < 2:
                    t.rect(x, y, x, y, None)
        for fn in ("left", "right", "front", "back"):
            t.rect(*f[fn], lo)
    elif detail == "thorn":
        for r in sides:
            for x, y in cells(r):
                t.px(x, y, _mix(hi, base, (y - r[1]) / max(1, r[3] - r[1])) if (x - r[0]) % 4 else lo)
    elif detail in ("foam", "drop"):  # a bubble: nearly clear, a bright rim, a window of light, and its spark
        for r in every:
            cx, cy = mid(r)
            rx, ry = max(1, (r[2] - r[0]) / 2), max(1, (r[3] - r[1]) / 2)
            for x, y in cells(r):
                d = max(abs(x - cx) / rx, abs(y - cy) / ry)
                t.px(x, y, _mix(base, hi, 0.75) + "d8" if d > 0.9 else _mix(base, lo, 0.35 + 0.3 * math.sin(x * 0.7 + y * 0.4)) + ("84" if detail == "foam" else "a8"))
            if size(r) > 40:
                x0, y0 = round(cx - 0.5 * rx), round(cy - 0.5 * ry)
                t.px(x0, y0, "ffffff").px(x0 + 1, y0, "ffffff").px(x0, y0 + 1, "f4ffff")
        for r in sides:
            cx, cy = (round(v) for v in mid(r))
            if min(r[2] - r[0], r[3] - r[1]) > 4 and rnd.random() < 0.75:
                for dx, dy in ((0, 0), (1, 0), (0, 1), (1, 1)):
                    glow(cx + dx, cy + dy, "fff2b8")
                for dx, dy in ((-1, 0), (2, 1), (0, -1), (1, 2)):
                    if r[0] <= cx + dx <= r[2] and r[1] <= cy + dy <= r[3]:
                        glow(cx + dx, cy + dy, "e0b060")
            elif detail == "drop":
                glow(cx, cy, "fff2b8")
    elif detail == "crust":  # pebbles and organic dust baked together: what makes it look like an island
        for r in every:
            stones = [(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), rnd.uniform(1.4, 3.2), rnd.choice(("a7957a", "8d7b62", "c8bda9", "7f6f58"))) for _ in range(size(r) // 22 + 1)]
            for x, y in cells(r):
                for a, b, c, col in stones:
                    d = math.hypot(x - a, y - b)
                    if d < c:
                        t.px(x, y, _mix(col, "ffffff" if (x - a) + (y - b) < -0.8 else "2a1c10", 0.28))
                        break
                    if d < c + 0.9:
                        t.px(x, y, _mix(lo, "000000", 0.3))
    elif detail == "maw":
        for fn, r in f.items():
            cx, cy = mid(r)
            for x, y in cells(r):
                if fn == "bottom":
                    glow(x, y, "ff8a5a" if math.hypot(x - cx, y - cy) < 2.5 else "c02a34")
                else:
                    t.px(x, y, _mix(base, hi, 0.5) if (y - r[1]) % 4 == 0 else _mix(base, lo, 0.4 * rnd.random()))
    elif detail == "tartan":  # stripes both ways, woven: broad dark, narrow pale, a thin thread of gold
        for r in every:
            for x, y in cells(r):
                a, b = x % 18, y % 18
                c = t.im.getpixel((x, y))
                c = "%02x%02x%02x" % c[:3]
                over = (x + y) % 2
                if a in (0, 1, 2, 3) and over or b in (0, 1, 2, 3) and not over:
                    c = _mix(c, "10201f", 0.55)
                if a == 9 or b == 9:
                    c = _mix(c, "c8a24a", 0.65 if over else 0.4)
                if a in (13, 14) or b in (13, 14):
                    c = _mix(c, "a3472e", 0.4 if over else 0.2)
                t.px(x, y, c)
    elif detail in ("horn", "holes", "bell"):  # drawn horn in rings; the bells dark inside
        for fn, r in f.items():
            for x, y in cells(r):
                if fn in ("top", "bottom"):
                    if detail == "bell" and fn == "top":
                        t.px(x, y, "1c1208" if r[0] + 1 < x < r[2] - 1 and r[1] + 1 < y < r[3] - 1 else hi)
                elif (y - r[1]) % 8 == 7:
                    t.px(x, y, _mix(lo, "000000", 0.2))
                elif (y - r[1]) % 8 == 0:
                    t.px(x, y, hi)
        if detail == "holes":
            r = f["front"]
            cx = round(mid(r)[0])
            for y in range(r[1] + 3, r[3] - 1, 5):
                t.rect(cx - 1, y - 1, cx + 2, y + 2, lo)
                for dx in (0, 1):
                    for dy in (0, 1):
                        glow(cx + dx, y + dy, "ffcf70")
    elif detail == "toad_eye":  # sleepy: a long bar of a pupil
        for fn, r in f.items():
            cx, cy = mid(r)
            for x, y in cells(r):
                if fn == "front" and abs(y - cy) < 1.4 and abs(x - cx) < 4:
                    t.px(x, y, "1c0c04")
                elif x in (r[0], r[2]) or y in (r[1], r[3]):
                    t.px(x, y, "3a2010")
                else:
                    glow(x, y, hi if (x + 2 * y) % 5 == 0 else base)
    elif detail in ("lip", "web"):
        for r in every:
            for x, y in cells(r):
                if (x - r[0]) % (7 if detail == "web" else 5) == 0:
                    t.px(x, y, _mix(lo, base, 0.3))
                elif rnd.random() < 0.09:
                    t.px(x, y, hi)
    elif detail in ("fulgurite", "spine"):  # sand melted by lightning: black glass with grains in it and the charge running in its cracks
        for r in every:
            for x, y in cells(r):
                n = rnd.random()
                if n < 0.07:
                    t.px(x, y, _mix(hi, "ffffff", 0.35))
                elif n < 0.13:
                    t.px(x, y, "4a2f1d")
            wander(r, 0.012 if detail == "fulgurite" else 0.03, lambda x, y: glow(x, y, "d8ecff" if rnd.random() < 0.25 else _TSK))
    else:
        return False
    return True


# ---- the organist in the eye of Saturn's hexagon (docs/planeten/saturn-boss.md, Teil 13zw), drawn 3 times its model size: a hooded, tattered robe
# with nothing under its hem and no face but one pale eye; six arms far too long, posed by the renderer (mob/OrganistArm, client/OrganistRenderer): a{i}
# its fixed direction, aim{i} turns it to where its hand is, u{i} and f{i} the two bones, h{i} the hand. Lost arms are only scaled away. ----
SATURN_MOBS = ("organist", "organist_hand")
_ORB, _ORA, _ORH = ("1a1820", "34313e", "0b0a0e"), ("45424c", "6d6974", "25232a"), ("918d94", "c9c5c9", "56535b")
_ORV, _ORE = ("050407", "050407", "050407"), ("dcebe6", "ffffff", "9fb8b4")
_ORN = 14


def _org_hand(i, z, y=34.0, fingers=((-40, 11), (-19, 14), (0, 15), (19, 14), (62, 10)), up=14, down=-46):
    """A hand at the end of an arm at z, level, the palm down: five fingers of two bones each."""
    out = {}
    for n, (turn, long_) in enumerate(fingers):
        x = (n - 1.5) * 1.15 if n < 4 else 2.0
        z0 = z - 4.2 if n < 4 else z - 1.5
        a, b = long_ * 0.47, long_ * 0.53
        out[f"g{i}_{n}"] = ([x, y, z0], f"h{i}", [([x - 0.5, y - 0.5, z0 - a - 0.2], [1, 1, a + 0.4], _ORH, "arm_finger")], [-up, turn, 0])
        out[f"t{i}_{n}"] = ([x, y, z0 - a], f"g{i}_{n}", [([x - 0.4, y - 0.4, z0 - long_ * 0.86], [0.8, 0.8, long_ * 0.86 - a + 0.2], _ORH, "arm_finger"),
                                                           ([x - 0.25, y - 0.25, z0 - long_], [0.5, 0.5, b * 0.4], ("2c2a30", "57545c", "121114"), "arm_nail")], [-down, 0, 0])
    return out


MOBS["organist"] = {
    "body": ([0, 30, 0], None, [([-4.5, 26, -2.6], [9, 10, 5.6], _ORB, "robe"), ([-3, 17, -1.8], [6, 9, 4], _ORB, "robe"), ([-1.6, 9, -1], [3.2, 8, 2.4], _ORB, "tatter")]),
    "cape": ([0, 36, 0], "body", [([-7.5, 33.5, -5], [15, 3.6, 10], _ORB, "tatter"), ([-6, 36, -4.2], [12, 2.6, 8.4], _ORB, "robe"), ([-8.6, 31, -3.5], [2.6, 5, 7], _ORB, "tatter", [0, 0, 14]), ([6, 31, -3.5], [2.6, 5, 7], _ORB, "tatter", [0, 0, -14])]),
    "hollow": ([0, 25, -3], "body", [([-3.6, 14, -3.4], [7.2, 20, 0.8], _ORV, "void")]),
    **{f"e{n}": ([x, y, -3.6], "hollow", [([x - w / 2, y - w / 2, -4.4], [w, w, 1], _ORE, "pale_eye")]) for n, (x, y, w) in enumerate(((-1.8, 30.4, 2), (1.6, 28, 3), (-1.4, 24.6, 3), (1.9, 22.4, 2), (-0.5, 19, 2)))},
    **{f"r{i}": ([0, 35, 0], "body", [], [0, 360 * (i + 0.5) / _ORN, 0]) for i in range(_ORN)},
    **{f"s{i}_0": ([0, 35, -4.8], f"r{i}", [([-1.75, 23, -5.2], [3.5, 12.6, 0.8], _ORB, "robe")], [-5, 0, 0]) for i in range(_ORN)},
    **{f"s{i}_1": ([0, 23.2, -4.8], f"s{i}_0", [([-1.6, 12, -5.15], [3.2, 11.6, 0.7], _ORB, "robe")], [-2, 0, 0]) for i in range(_ORN)},
    **{f"s{i}_2": ([0, 12.2, -4.8], f"s{i}_1", [([-1.4, 5.5 - 2.5 * (i * 5 % 4) / 3, -5.1], [2.8, 7 + 2.5 * (i * 5 % 4) / 3, 0.6], _ORB, "tatter")], [3, 0, 0]) for i in range(_ORN)},
    "neck": ([0, 37, -0.5], "body", [([-1.3, 36, -2.2], [2.6, 8, 2.6], _ORA, "arm_bone")], [16, 0, 0]),
    "head": ([0, 43, -1], "neck", [
        ([-4, 41.5, -1.5], [8, 9.5, 5.5], _ORB, "robe"), ([-3, 50, 0.5], [6, 2.6, 4.5], _ORB, "robe", [-14, 0, 0]), ([-1.8, 51.5, 3], [3.6, 2, 4], _ORB, "robe", [-26, 0, 0]),
        ([-4.5, 39.5, -5.6], [1.2, 11.5, 5], _ORB, "tatter"), ([3.3, 39.5, -5.6], [1.2, 11.5, 5], _ORB, "tatter"), ([-4.5, 50.3, -6], [9, 1.3, 5.5], _ORB, "robe", [8, 0, 0]),
        ([-3.4, 40.5, -2.6], [6.8, 10, 1.2], _ORV, "void")], [-16, 0, 0]),
    "eye": ([0, 46, -2.8], "head", [([-2, 44, -3.4], [4, 4, 1], _ORE, "pale_eye")]),
    **{f"a{i}": ([0, 34, 0], "body", [], [0, 60 * i, 0]) for i in range(6)},
    **{f"aim{i}": ([0, 34, -5], f"a{i}", []) for i in range(6)},
    **{f"u{i}": ([0, 34, -5], f"aim{i}", [([-1.1, 32.9, -45.3], [2.2, 2.2, 40.8], _ORA, "arm_bone"), ([-2, 32, -23], [4, 4, 20], _ORB, "arm_sleeve"), ([-1.6, 32.4, -30], [3.2, 3.2, 8], _ORB, "arm_sleeve"),
                                          ([-1.6, 32.4, -46.4], [3.2, 3.2, 3.2], _ORA, "arm_bone")]) for i in range(6)},
    **{f"f{i}": ([0, 34, -45], f"u{i}", [([-0.95, 33.05, -77.4], [1.9, 1.9, 32.4], _ORA, "arm_bone"), ([-0.8, 33.2, -109.4], [1.6, 1.6, 32.4], _ORH, "arm_bone")]) for i in range(6)},
    **{f"h{i}": ([0, 34, -109], f"f{i}", [([-2.3, 33.1, -113.4], [4.6, 1.8, 5], _ORH, "arm_palm")]) for i in range(6)},
    **{k: v for i in range(6) for k, v in _org_hand(i, -109).items()},
}
# torn off, a hand crawls back by itself: up on its fingers, a stump of the arm trailing, an eye open on its back to find the way
MOBS["organist_hand"] = {
    "body": ([0, 8, 0], None, []),
    "h0": ([0, 8, 0], "body", [([-2.3, 7.1, -4.4], [4.6, 1.8, 5], _ORH, "arm_palm"), ([-1.5, 8.2, -3.6], [3, 1, 3], _ORE, "pale_eye_up")]),
    "stump": ([0, 8, 0.5], "h0", [([-0.8, 7.2, 0.3], [1.6, 1.6, 9], _ORH, "arm_bone"), ([-0.6, 7.4, 9], [1.2, 1.2, 3], _ORA, "tatter")], [-30, 0, 0]),
    **_org_hand(0, 0, 8.0, up=38, down=-92),
}
MOB_BOUNDS.update({"organist": (24, 4), "organist_hand": (4, 1)})


def _org_robe(length, swing, wind=0.0):
    """The strips of the robe swaying one after the other, more towards the hem; wind blows them out."""
    out = {}
    for i in range(_ORN):
        for j, a in enumerate((2, 5, 9)):
            out[f"s{i}_{j}"] = {"rotation": lambda t, i=i, j=j, a=a: [-(a * swing * _s(t, length / 2, -0.11 * j + 0.17 * i) + wind * (1 + j)), 0, 0.6 * a * swing * _s(t, length / 3, 0.23 * i - 0.1 * j)]}
    return out


def _org_fingers(length, hands, tap):
    return {f"t{i}_{n}": {"rotation": lambda t, i=i, n=n: [tap * _b(t, length / 4, -0.12 * n - 0.21 * i), 0, 0]} for i in range(hands) for n in range(5)}


def _org_part(wide):
    """The front of the robe drawn aside, {wide} degrees, so one sees into it."""
    return {f"r{i}": {"rotation": lambda t, side=side, k=k: [0, side * wide * k, 0]} for i, side, k in ((0, 1, 1), (_ORN - 1, -1, 1), (1, 1, 0.55), (_ORN - 2, -1, 0.55))}


_ORG_SHUT = {f"e{n}": {"scale": lambda t: [0.001] * 3} for n in range(5)}
MOB_ANIMS["organist"] = {
    # hangs in the air: the robe stirs, the fingers feel their way, now and then the hood tips to one side and the eye shuts
    "misc.idle": _anim(8.0, {**_org_robe(8.0, 1), **_org_fingers(8.0, 6, 12), **_ORG_SHUT, "head": {"rotation": lambda t: [3 * _s(t, 8), 0, 26 * _bump(t, 5.2, 1.1)]},
                             "eye": {"scale": lambda t: [1, 1 - 0.95 * _bump(t, 2.6, 0.18), 1]}, "cape": {"scale": lambda t: [1 + 0.03 * _b(t, 4), 1, 1 + 0.05 * _b(t, 4)]}}, n=48),
    # the last act: the robe stands open, five more eyes look out, each blinking on its own
    "open": _anim(6.0, {**_org_robe(6.0, 1.3, 3), **_org_part(58), "head": {"rotation": lambda t: [-14 + 4 * _s(t, 3), 0, 8 * _s(t, 6)]},
                        **{f"e{n}": {"scale": lambda t, n=n: [1, 1 - 0.95 * _bump(t, 0.7 + 1.1 * n, 0.16), 1]} for n in range(5)}}, n=48),
    # it draws everything in: the strips stream inwards, the eyes grow
    "inhale": _anim(2.0, {**_org_robe(2.0, 0.8, -7), **_org_part(74), "head": {"rotation": lambda t: [18 + 2 * _s(t, 0.25), 0, 0]},
                          **{f"e{n}": {"scale": lambda t, n=n: [1.35 + 0.15 * _s(t, 0.5, 0.2 * n)] * 3} for n in range(5)}}, n=24),
    "scream": _anim(1.0, {**_org_robe(1.0, 1.5, 22), **_org_part(86), "head": {"rotation": lambda t: [-34 + 3 * _s(t, 0.125), 0, 5 * _s(t, 0.2)]},
                          **{f"e{n}": {"scale": lambda t: [1.7] * 3} for n in range(5)}}, n=24),
}


def _org_crawl(length, reach, lift):
    out = {}
    for n in range(5):
        p = (0, 0.5, 0.2, 0.7, 0.35)[n]
        out[f"g0_{n}"] = {"rotation": lambda t, p=p: [-lift * max(0, _s(t, length, p)), reach * _s(t, length, p + 0.25) * 0.4, 0]}
        out[f"t0_{n}"] = {"rotation": lambda t, p=p: [reach * _s(t, length, p + 0.25), 0, 0]}
    return out


MOB_ANIMS["organist_hand"] = {
    "misc.idle": _anim(3.0, {**_org_crawl(1.5, 6, 6), "h0": {"rotation": lambda t: [3 * _s(t, 1.5), 0, 4 * _s(t, 3)]}}, n=24),
    "move.walk": _anim(0.6, {**_org_crawl(0.6, 24, 22), "h0": {"rotation": lambda t: [0, 5 * _s(t, 0.6), 4 * _s(t, 0.6, 0.25)]}, "stump": {"rotation": lambda t: [0, 14 * _s(t, 0.6, 0.4), 0]}}, n=12),
}


def _paint_saturn(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """Cloth in long folds, frayed where it ends; skin over sinews; a blind, pale eye that shines."""
    if detail in ("robe", "tatter", "arm_sleeve"):
        for x0, y0, x1, y1 in sides + [f["top"]]:
            phase = rnd.random() * 6
            for x in range(x0, x1 + 1):
                fold = math.sin(x * 1.1 + phase) + 0.6 * math.sin(x * 0.47 + phase * 2)
                for y in range(y0, y1 + 1):
                    c = _mix(base, hi, min(1, max(0, 0.42 * fold))) if fold > 0 else _mix(base, lo, min(1, -0.7 * fold))
                    c = _mix(c, lo, 0.55 * (y - y0) / max(1, y1 - y0))
                    t.px(x, y, _mix(c, hi, 0.3) if rnd.random() < 0.05 else c)
        if detail == "tatter":
            for x0, y0, x1, y1 in sides:
                depth = max(2, (y1 - y0) // 2)
                for x in range(x0, x1 + 1):
                    cut = int(depth * (0.25 + 0.75 * abs(math.sin(x * 0.9 + x0))) * rnd.uniform(0.3, 1))
                    for y in range(y1 - cut, y1 + 1):
                        t.im.putpixel((x, y), (0, 0, 0, 0))
            x0, y0, x1, y1 = f["bottom"]
            for x in range(x0, x1 + 1):
                for y in range(y0, y1 + 1):
                    t.im.putpixel((x, y), (0, 0, 0, 0))
        return True
    if detail == "void":
        for x0, y0, x1, y1 in f.values():
            t.rect(x0, y0, x1, y1, "050407")
        return True
    if detail in ("pale_eye", "pale_eye_up"):
        for x0, y0, x1, y1 in f.values():
            t.rect(x0, y0, x1, y1, "050407")
        x0, y0, x1, y1 = f["front" if detail == "pale_eye" else "top"]
        cx, cy, rad = (x0 + x1) / 2, (y0 + y1) / 2, (x1 - x0 + 1) / 2
        for x in range(x0, x1 + 1):
            for y in range(y0, y1 + 1):
                d = math.hypot(x - cx, y - cy) / rad
                if d < 1.1:
                    glow(x, y, "ffffff" if d < 0.35 else base if d < 0.75 else lo)
        return True
    if detail in ("arm_bone", "arm_finger", "arm_palm", "arm_nail"):
        for n, (x0, y0, x1, y1) in f.items():
            along_x = n in ("right", "left")  # the long way of a piece that lies along z
            for x in range(x0, x1 + 1):
                for y in range(y0, y1 + 1):
                    q, l = (y - y0, x - x0) if along_x else (x - x0, y - y0)
                    c = _mix(hi, base, 0.25 + 0.25 * q) if n != "bottom" else lo
                    if math.sin(l * 0.33 + 2.1 * math.sin(l * 0.071) + q) > 0.82:
                        c = _mix(c, lo, 0.6)
                    if (l // 2) % 17 == 0:
                        c = _mix(c, lo, 0.5)
                    t.px(x, y, _mix(c, lo, 0.3) if rnd.random() < 0.12 else c)
        return True
    return False


# ---- life on Uranus (docs/planeten/uranus-kreaturen.md, Teil 13zz3): each is known by one sign. The rivetling, a living blind rivet; the fold crane, a bird
# of flat triangles that folds up to a diamond; the mirror image, no body at all, only an outline lying in the ice. ----
URANUS_MOBS = ("rivetling", "fold_crane", "mirror_image", "toppler")
_URM, _URC, _URE = ("8d949e", "dfe5ea", "4c525c"), ("b8703f", "f0b07a", "6b3a1c"), ("ffc85a", "fff2c0", "b0761e")
_UCR, _UCV, _UGE = ("9fd8ea", "f2fdff", "4c8fb4"), ("b9b4f0", "f4f2ff", "6a62b8"), ("c8f4ff", "ffffff", "7cc4e0")
_UIM, _UIS = ("07080e", "0d0f1a", "030408"), "8f7bff"

MOBS["rivetling"] = {
    # it swims head first: a broad domed head with an eye on either rim, a short shank, and behind it the four split ends it paddles with
    "body": ([0, 5, 0], None, []),
    "head": ([0, 5, 0], "body", [*_round("z", (0, 5), 12, -2.6, 2.6, _URM, "rivet"), *_round("z", (0, 5), 9.6, -4.2, 1.8, _URM, "rivet"), *_round("z", (0, 5), 5.6, -5.2, 1.2, _URM, "rivet_cap")]),
    **{f"eye{n}": ([s * 4.6, 5.4, -3], "head", [([s * 4.7 - 1.5, 4, -4.3], [3, 3, 2.4], _URE, "rivet_eye")]) for n, s in (("l", -1), ("r", 1))},
    **{f"lid{n}": ([s * 4.7, 7, -2.6], f"eye{n}", [([s * 4.7 - 1.8, 6.4, -4.7], [3.6, 1.4, 3], _URM, "rivet", [0, 0, s * -10])]) for n, s in (("l", -1), ("r", 1))},
    "shank": ([0, 5, 0], "body", [*_round("z", (0, 5), 5, 0, 4.4, _URC, "shank")]),
    **{f"split{i}": ([1.3 * math.cos(math.radians(45 + 90 * i)), 5 + 1.3 * math.sin(math.radians(45 + 90 * i)), 4.2], "shank", [
        ([2 * math.cos(math.radians(45 + 90 * i)) - 0.9, 5 + 2 * math.sin(math.radians(45 + 90 * i)) - 0.9, 4], [1.8, 1.8, 5.4], _URC, "shank")]) for i in range(4)},
}


def _tri(x, y, z, w, d, corners, cols):
    """A flat panel, w by d, whose upper and lower side only show the triangle (or more) with these corners (0..1 to the left, 0..1 to the back)."""
    return ([x, y, z], [w, 1, d], cols, "fold:" + ";".join(f"{a},{b}" for a, b in corners))


def _fin(x, y, z, h, d, corners, cols):
    """The same standing on edge along the bird: corners (0..1 up, 0..1 to the back)."""
    return ([x, y, z], [1, h, d], cols, "fin:" + ";".join(f"{a},{b}" for a, b in corners))


_UW = lambda s, x, w: x if s > 0 else -x - w  # mirror a cube
_uw = lambda s, c: [(a if s > 0 else 1 - a, b) for a, b in c]
MOBS["fold_crane"] = {
    "body": ([0, 12, 0], None, []),
    # the hull: two long triangles leaning together to a keel, a ridge of paper over them
    "keel": ([0, 12, 0], "body", [([-3, 8.6, -7], [1, 7, 15], _UCR, "fin:0,0.5;1,0;1,1", [0, 0, 24]), ([2, 8.6, -7], [1, 7, 15], _UCV, "fin:0,0.5;1,0;1,1", [0, 0, -24]),
                                  _tri(-4.5, 14.4, -7, 9, 15, ((0.5, 0), (0, 0.5), (0.5, 1), (1, 0.5)), _UCR)]),
    "neck": ([0, 13, -6], "body", [_fin(-0.5, 12.5, -13, 5, 9, ((0, 1), (1, 1), (1, 0)), _UCR)], [-34, 0, 0]),
    "neck2": ([0, 16.6, -12.4], "neck", [_fin(-0.5, 14.6, -21, 3, 9, ((0, 1), (1, 1), (0.8, 0)), _UCV)], [-14, 0, 0]),
    "beak": ([0, 16.4, -20.4], "neck2", [_fin(-0.5, 14.4, -26.4, 3, 6.6, ((1, 1), (0, 1), (0.2, 0)), _UCR), ([-1.1, 15.8, -21.6], [2.2, 1.4, 1.4], _UGE, "gem_eye")], [58, 0, 0]),
    "tail": ([0, 13, 7], "body", [_fin(-0.5, 12, 6, 6, 15, ((0, 0), (1, 0), (1, 1)), _UCV), _tri(-4, 15, 7, 8, 11, ((0.5, 0), (0, 1), (1, 1)), _UCR)], [26, 0, 0]),
    **{f"wing_{n}": ([s * 1, 14.6, 0], "body", [_tri(_UW(s, 1, 13), 14.1, -7, 13, 15, _uw(s, ((0, 0), (1, 0.12), (1, 0.72), (0, 1))), a)]) for n, s, a in (("l", 1, _UCR), ("r", -1, _UCV))},
    **{f"tip_{n}": ([s * 14, 14.6, 0], f"wing_{n}", [_tri(_UW(s, 14, 18), 14.1, -5.2, 18, 9, _uw(s, ((0, 0), (1, 0.75), (0, 1))), a)]) for n, s, a in (("l", 1, _UCV), ("r", -1, _UCR))},
    "gem": ([0, 12, 0], None, [([-1.8, 10.2, -1.8], [3.6, 3.6, 3.6], _UGE, "gem", [45, 0, 45]), ([-1.4, 10.6, -1.4], [2.8, 2.8, 2.8], _UGE, "gem", [0, 45, 45])]),
}

MOBS["mirror_image"] = {
    # lies on its back in the ice, its feet at one's own, the head ahead (-z); as large as whoever stands on it
    "body": ([0, 0, 0], None, []),
    "chest": ([0, 0.5, -12], "body", [([-4, 0, -24], [8, 1, 12.4], _UIM, "outline")]),
    "head": ([0, 0.5, -24], "chest", [([-3.4, 0, -31.6], [6.8, 1, 7], _UIM, "outline_head"), ([-1.6, 0, -25], [3.2, 1, 1.4], _UIM, "outline")]),
    "eyes": ([0, 0.9, -28], "head", [([-2.8, 0.7, -28.8], [2, 0.6, 1.4], ("e8e2ff", "ffffff", _UIS), "slit"), ([0.8, 0.7, -28.8], [2, 0.6, 1.4], ("e8e2ff", "ffffff", _UIS), "slit")]),
    **{f"arm_{n}": ([s * 4, 0.5, -23], "chest", [([_UW(s, 4, 4), 0, -24], [4, 1, 6.6], _UIM, "outline")]) for n, s in (("l", 1), ("r", -1))},
    **{f"hand_{n}": ([s * 6, 0.5, -17.6], f"arm_{n}", [([_UW(s, 4, 4), 0, -17.6], [4, 1, 5.6], _UIM, "outline"), *[([_UW(s, 4.1 + 1.45 * k, 0.9), 0, -12.2], [0.9, 1, 3.4 - abs(k - 1) * 0.8], _UIM, "outline") for k in range(3)]]) for n, s in (("l", 1), ("r", -1))},
    **{f"leg_{n}": ([s * 2, 0.5, -12], "body", [([_UW(s, 0, 4), 0, -12], [4, 1, 6.2], _UIM, "outline")]) for n, s in (("l", 1), ("r", -1))},
    **{f"shin_{n}": ([s * 2, 0.5, -6], f"leg_{n}", [([_UW(s, 0, 4), 0, -6], [4, 1, 6], _UIM, "outline")]) for n, s in (("l", 1), ("r", -1))},
}

_splits = lambda f: {f"split{i}": {"rotation": lambda t, i=i: [f(t, i) * -math.sin(math.radians(45 + 90 * i)), f(t, i) * math.cos(math.radians(45 + 90 * i)), 0]} for i in range(4)}
_blink = lambda f: {f"lid{n}": {"position": lambda t: [0, -2.2 * f(t), 0]} for n in "lr"}
MOB_ANIMS["rivetling"] = {
    # paddles: the split ends open slowly and shut with a jerk, which drives the head on
    "misc.idle": _anim(2.0, {**_splits(lambda t, i: 10 + 26 * _b(t, 1.0) ** 2), **_blink(lambda t: _bump(t, 1.4, 0.14)), "body": {"position": lambda t: [0, 0.7 * _s(t, 2), 0.8 * _s(t, 1, 0.1)], "rotation": lambda t: [3 * _s(t, 2, 0.2), 0, 8 * _s(t, 2)]}}, n=24),
    # on a hull: the ends spread flat behind the plate, the eyes look about
    "sit": _anim(5.0, {**_splits(lambda t, i: 88), **_blink(lambda t: max(_bump(t, 1.1, 0.12), _bump(t, 3.9, 0.12))), "body": {"rotation": lambda t: [0, 0, 14 * _bump(t, 2.6, 0.7)]}, "head": {"position": lambda t: [0, 0, -0.25 * _b(t, 2.5)]}}, n=40),
}
_parts = ("keel", "neck", "tail", "wing_l", "wing_r")
_open = {"gem": {"scale": lambda t: [0.001] * 3}}
_wings = lambda f, g: {**{f"wing_{n}": {"rotation": lambda t, s=s: [0, 0, s * -f(t)]} for n, s in (("l", 1), ("r", -1))}, **{f"tip_{n}": {"rotation": lambda t, s=s: [0, 0, s * -g(t)]} for n, s in (("l", 1), ("r", -1))}}
MOB_ANIMS["fold_crane"] = {
    # a diamond among thousands: it only turns and glitters
    "folded": _anim(3.0, {"gem": {"rotation": lambda t: [0, 120 * t, 0], "scale": lambda t: [1 + 0.12 * _bump(t, 1.5, 0.3)] * 3}, **{b: {"scale": lambda t: [0.001] * 3} for b in _parts}, "wing_l": {"scale": lambda t: [0.001] * 3, "rotation": lambda t: [0, 0, -84]},
                          "wing_r": {"scale": lambda t: [0.001] * 3, "rotation": lambda t: [0, 0, 84]}, "tip_l": {"rotation": lambda t: [0, 0, 150]}, "tip_r": {"rotation": lambda t: [0, 0, -150]}, "neck": {"scale": lambda t: [0.001] * 3, "rotation": lambda t: [100, 0, 0]},
                          "tail": {"scale": lambda t: [0.001] * 3, "rotation": lambda t: [-90, 0, 0]}}, n=12),
    # beats its paper wings, stiff, creased in the middle
    "misc.idle": _anim(1.0, {**_open, **_wings(lambda t: 8 + 34 * _s(t, 1), lambda t: -10 + 30 * _s(t, 1, -0.18)), "body": {"position": lambda t: [0, -1.4 * _s(t, 1, 0.02), 0]}, "neck": {"rotation": lambda t: [5 * _s(t, 1, 0.3), 0, 0]}, "neck2": {"rotation": lambda t: [-6 * _s(t, 1, 0.2), 0, 0]},
                             "tail": {"rotation": lambda t: [7 * _s(t, 1, 0.4), 0, 0]}}, n=20),
    # stoops: wings laid back flat to a dart, neck straight, the edges sing
    "dive": _anim(0.4, {**_open, "wing_l": {"rotation": lambda t: [0, -52, -14 + 2 * _s(t, 0.2)]}, "wing_r": {"rotation": lambda t: [0, 52, 14 - 2 * _s(t, 0.2)]}, "tip_l": {"rotation": lambda t: [0, -16, 3 * _s(t, 0.2, 0.3)]}, "tip_r": {"rotation": lambda t: [0, 16, -3 * _s(t, 0.2, 0.3)]},
                        "neck": {"rotation": lambda t: [30, 0, 0]}, "neck2": {"rotation": lambda t: [12, 0, 0]}, "beak": {"rotation": lambda t: [-52, 0, 0]}, "tail": {"rotation": lambda t: [-22, 0, 0]}}, n=8),
}
_noeyes = {"eyes": {"scale": lambda t: [0.001] * 3}}
_flat = {"body": {"scale": lambda t: [1, 0.25, 1]}}


def _stride(length, k):
    """Walking as a flat figure shows it: legs and arms get shorter and longer in turn."""
    out = {}
    for n, s in (("l", 1), ("r", -1)):
        out[f"leg_{n}"] = {"scale": lambda t, s=s: [1, 1, 1 - k * max(0, s * _s(t, length))], "position": lambda t, s=s: [0, 0, 0]}
        out[f"shin_{n}"] = {"scale": lambda t, s=s: [1, 1, 1 - 1.3 * k * max(0, s * _s(t, length, 0.1))]}
        out[f"arm_{n}"] = {"scale": lambda t, s=s: [1, 1, 1 - k * max(0, -s * _s(t, length))], "rotation": lambda t, s=s: [0, s * (4 + 3 * _s(t, length)), 0]}
        out[f"hand_{n}"] = {"scale": lambda t, s=s: [1, 1, 1 - k * max(0, -s * _s(t, length, 0.1))]}
    return out


MOB_ANIMS["mirror_image"] = {
    # just what one's reflection would do
    "misc.idle": _anim(4.0, {**_noeyes, **_flat, "arm_l": {"rotation": lambda t: [0, 3 + 1.5 * _s(t, 4), 0]}, "arm_r": {"rotation": lambda t: [0, -3 - 1.5 * _s(t, 4), 0]}}, n=12),
    "move.walk": _anim(0.9, {**_noeyes, **_flat, **_stride(0.9, 0.45)}, n=16),
    # no longer: it swims after one through the ice, arm over arm
    "hunt": _anim(1.2, {**_flat, **{f"arm_{n}": {"rotation": lambda t, s=s, ph=ph: [0, s * (95 + 75 * _s(t, 1.2, ph)), 0]} for n, s, ph in (("l", 1, 0), ("r", -1, 0.5))}, **{f"hand_{n}": {"rotation": lambda t, s=s, ph=ph: [0, s * (20 + 25 * _s(t, 1.2, ph - 0.1)), 0]} for n, s, ph in (("l", 1, 0), ("r", -1, 0.5))},
                        **{f"leg_{n}": {"rotation": lambda t, s=s, ph=ph: [0, s * 6 + 12 * _s(t, 1.2, ph), 0]} for n, s, ph in (("l", 1, 0.2), ("r", -1, 0.2))}, **{f"shin_{n}": {"rotation": lambda t, ph=ph: [0, 16 * _s(t, 1.2, ph), 0]} for n, ph in (("l", 0.05), ("r", 0.05))},
                        "chest": {"rotation": lambda t: [0, 9 * _s(t, 1.2, 0.25), 0]}, "head": {"rotation": lambda t: [0, -12 * _s(t, 1.2, 0.2), 0]}}, n=24),
    # both hands closed round one's ankles
    "grab": _anim(0.4, {"body": {"position": lambda t: [0, 0, 36], "scale": lambda t: [1, 0.25, 1]}, "arm_l": {"rotation": lambda t: [0, 158 + 2 * _s(t, 0.2), 0]}, "arm_r": {"rotation": lambda t: [0, -158 - 2 * _s(t, 0.2), 0]}, "hand_l": {"rotation": lambda t: [-18, 34 + 4 * _s(t, 0.1), 0]}, "hand_r": {"rotation": lambda t: [-18, -34 - 4 * _s(t, 0.1, 0.5), 0]},
                        "head": {"position": lambda t: [0.3 * _s(t, 0.1), 0, 0]}, "eyes": {"scale": lambda t: [1.25, 1, 1.5 + 0.3 * _s(t, 0.2)]}, "leg_l": {"rotation": lambda t: [0, 14, 0]}, "leg_r": {"rotation": lambda t: [0, -14, 0]}}, n=12),
    # thrown out of the ice: flaps like a fish on dry land
    "stranded": _anim(0.7, {"body": {"position": lambda t: [0, 1 + 4 * abs(_s(t, 0.7)), 16], "rotation": lambda t: [0, 12 * _s(t, 0.7), 16 * _s(t, 0.7, 0.2)]}, "chest": {"rotation": lambda t: [26 * _s(t, 0.35), 0, 0]}, "head": {"rotation": lambda t: [34 * _s(t, 0.35, -0.1), 0, 0]},
                            **{f"leg_{n}": {"rotation": lambda t, s=s: [-26 * _s(t, 0.35, 0.05), s * 10, 0]} for n, s in (("l", 1), ("r", -1))}, **{f"shin_{n}": {"rotation": lambda t: [-34 * _s(t, 0.35, -0.05), 0, 0]} for n in "lr"},
                            **{f"arm_{n}": {"rotation": lambda t, s=s: [30 * _s(t, 0.35, 0.3), s * 60, 0]} for n, s in (("l", 1), ("r", -1))}}, n=24),
}
MOB_BOUNDS.update({"rivetling": (2, 0.3), "fold_crane": (5, 1), "mirror_image": (6, 0.5), "toppler": (14, 3)})

_URND = random.Random(1344)
# The boss (docs/planeten/uranus-boss.md, Teil 13zz4), drawn twice its model size: a ram of iron, hammered together from the debris of the planet that struck here.
# A fleece of plates, horns wound one and a third times that glow along their coil, and between its ribs the heart; the ribs fold open when it is spent.
_URF, _URD = ("7f8691", "cfd6de", "3b3f48"), ("565b66", "98a0ac", "26282f")
_URH, _URT = ("a08a6c", "ecdcbc", "5a4a36"), ("8a6246", "cf9a70", "472c1c")
_UHE, _URE2 = ("ff9a2e", "fff2b0", "b8320c"), ("ffc04a", "fff6cc", "d8521a")


def _uplates(y, z, r, angles, size, tilt, cols=_URF):
    """Plates of the fleece on a barrel along z: at these degrees from the top, r from its middle, standing off towards the tail."""
    w, h, d = size
    return [([r * math.sin(math.radians(a)) - w / 2, y + r * math.cos(math.radians(a)) - h / 2, z - d / 2], [w, h, d], cols, "forged", [tilt, 0, a]) for a in angles]


def _uhorn(s):
    cubes = []
    for i in range(23):
        a, r, w = 88 + 21.5 * i, 12.4 - 0.38 * i, 9.6 - 0.3 * i
        x, y, z = s * (6 + 0.62 * i + 0.01 * i * i), 34.6 + r * math.sin(math.radians(a)), -25.5 - r * math.cos(math.radians(a))
        k = w if i % 2 else w * 0.84
        cubes.append(([x - k / 2, y - k / 2, z - w * 0.36], [k, k, w * 0.72], _URH if i % 2 else _URT, "horn_ring", [-a, 0, 0]))
        if i % 2 == 0 and i < 21:
            cubes.append(([x + s * k / 2 - 0.7, y - k * 0.2, z - k * 0.2], [1.4, k * 0.4, k * 0.4], _UHE, "seam", [-a, 0, 0]))
    return cubes


def _uleg(n, s, z, hind):
    """Thigh, shin and cloven hoof; the hock of a hind leg points back."""
    x, k, f = s * 9.6, (z + 5.5 if hind else z + 0.5), (z + 1.5 if hind else z)
    return {f"{n}": ([x, 27, z], "body", [([x - 5, 17.5, z - 6.5], [10, 15, 13], _URF, "forged", [0, 0, s * 5]), ([x - 5.8, 20, z - 4.6], [11.6, 9, 9.2], _URD, "forged"), _strut_yz((20, z), (11.4, k), 7, x, _URD, "forged")]),
            f"{n}_shin": ([x, 11.4, k], n, [([x - 3.9, 9.2, k - 3.9], [7.8, 4.6, 7.8], _URF, "forged", [45, 0, 0]), ([x - 4.2, 10.3, k - 1.6], [8.4, 2.4, 3.2], _UHE, "seam"), _strut_yz((11, k), (3.4, f), 5, x, _URF, "forged")]),
            f"{n}_hoof": ([x, 4, f], f"{n}_shin", [([x - 3.6, 3.4, f - 3.6], [7.2, 2.6, 7.2], _URD, "forged"), *[([x + t * 2.2 - 2, 0, f - 6], [4, 4, 9.6], _URH, "horn_ring", [0, t * -7, 0]) for t in (-1, 1)], ([x - 0.8, 0.6, f - 5], [1.6, 2.4, 7], _UHE, "seam")])}


def _urib(s, i):
    z = -2.6 + 4.6 * i
    return ([s * 3, 38.4, z], "body", [_strut((s * 2.4, 38.8), (s * 11, 34.6), 3, z, _URF, "forged"), _strut((s * 11, 35), (s * 13.2, 26.4), 3.2, z, _URF, "forged"), _strut((s * 13.2, 27), (s * 10.6, 18.6), 2.8, z, _URF, "forged"), _strut((s * 10.8, 19), (s * 5, 15.6), 2.2, z, _URD, "forged")])


MOBS["toppler"] = {
    "roll": ([0, 20, 0], None, []),  # turns when it rolls (the renderer), curled up round this point
    "body": ([0, 26, 2], "roll", [
        ([-3.4, 36.6, -5], [6.8, 4.2, 14], _URD, "forged"), *[([-1.6, 39.6, z], [3.2, 4 - abs(z - 1) * 0.12, 2.6], _URF, "forged", [-16, 0, 0]) for z in (-4, 0.2, 4.4)], ([-4, 13.6, -5], [8, 3, 14], _URD, "forged")]),
    "heart": ([0, 26, 2], "body", _ball((0, 26, 2), 8.6, _UHE, "molten", 2.15)),
    **{f"rib_{n}{i}": _urib(s, i) for n, s in (("l", 1), ("r", -1)) for i in range(3)},
    "chest": ([0, 26, -12], "body", [
        *_round("z", (0, 26), 22, -7, 3, _URD, "forged"), *_round("z", (0, 26.5), 26, -19, 12, _URF, "forged"), *_round("z", (0, 27), 21, -23, 4, _URD, "forged"), ([-4.5, 14, -24.4], [9, 13, 4], _URD, "forged", [18, 0, 0]),
        *_uplates(26.5, -8.4, 14.2, range(-105, 106, 30), (7.6, 2.4, 8), -17), *_uplates(26.5, -14, 14.4, range(-90, 91, 30), (7.8, 2.4, 8), -17, _URT), *_uplates(27, -19.4, 13.4, range(-105, 106, 30), (7.4, 2.4, 7.6), -17)]),
    "rump": ([0, 26, 13], "body", [
        *_round("z", (0, 26), 21, 8.6, 2.6, _URD, "forged"), *_round("z", (0, 26), 24, 11, 10, _URF, "forged"), *_round("z", (0, 25.5), 18, 21, 3.4, _URD, "forged"),
        *_uplates(26, 14, 13.2, range(-90, 91, 30), (7.4, 2.4, 8), -17, _URT), *_uplates(26, 19.6, 12.2, range(-105, 106, 30), (7, 2.4, 8), -22)]),
    "tail": ([0, 34, 23], "rump", [([-2.4, 27, 22], [4.8, 9, 3.6], _URF, "forged", [-24, 0, 0]), ([-1.6, 23.4, 23.4], [3.2, 5, 3], _URD, "forged", [-34, 0, 0])]),
    "neck": ([0, 30, -20], "chest", [
        *_round("z", (0, 33), 17, -29, 11, _URD, "forged"), *_uplates(33, -23, 10, range(-120, 121, 34), (6.6, 2.2, 7.4), -20), *_uplates(33, -27.6, 9, range(-102, 103, 34), (6, 2.2, 7), -20, _URT)], [-9, 0, 0]),
    "skull": ([0, 36, -27], "neck", [
        ([-6.6, 32, -38], [13.2, 12, 12], _URF, "forged"), ([-4.6, 30.6, -44.4], [9.2, 9.6, 8.4], _URF, "plate", [9, 0, 0]), ([-3.8, 30.4, -49], [7.6, 7, 6.4], _URF, "plate", [9, 0, 0]), ([-4.3, 30.2, -50.6], [8.6, 4.8, 3], _URD, "plate"), ([-3, 38.4, -46], [6, 3.4, 13], _URD, "forged", [15, 0, 0]),
        ([-7, 42.4, -38.4], [14, 2.6, 9], _URD, "forged", [-7, 0, 0]),
        *[([s * 6.5 - 2.1, 36.4, -40.4], [4.2, 3.6, 4.6], _URE2, "ram_eye", [0, s * 14, 0]) for s in (-1, 1)], *[([s * 6 - 3.1, 39.7, -41.6], [6.2, 2.2, 7], _URF, "plate", [0, 0, s * 15]) for s in (-1, 1)],
        *[([s * 2.5 - 0.9, 32.6, -50.9], [1.8, 1, 0.8], ("a83a10", "d8521a", "4a1808"), "seam", [0, 0, s * 24]) for s in (-1, 1)], *[_strut((s * 7, 37), (s * 15, 33), 3, -30.4, _URD, "forged") for s in (-1, 1)]], [9, 0, 0]),
    "jaw": ([0, 31.6, -36], "skull", [([-3.4, 27, -48.4], [6.8, 3.6, 15], _URD, "plate"), ([-2, 23.8, -47.6], [4, 3.6, 3.6], _URF, "plate"), ([-1.2, 21.4, -47], [2.4, 2.8, 2.4], _URD, "plate")]),
    "horn_l": ([6, 45, -28], "skull", _uhorn(1)), "horn_r": ([-6, 45, -28], "skull", _uhorn(-1)),
    **_uleg("fore_l", 1, -13, False), **_uleg("fore_r", -1, -13, False), **_uleg("hind_l", 1, 15, True), **_uleg("hind_r", -1, 15, True),
}

_ubeat = lambda n, k=0.09: {"heart": {"scale": lambda t: [1 + k * _bump(t % n, 0.18 * n, 0.12 * n) + 0.6 * k * _bump(t % n, 0.42 * n, 0.12 * n)] * 3}}
_uribs = lambda f: {f"rib_{n}{i}": {"rotation": lambda t, s=s, i=i: [0, (i - 1) * -10 * f(t), s * f(t) * (58 - 5 * i)]} for n, s in (("l", 1), ("r", -1)) for i in range(3)}
_uopen = lambda n=0.7: {**_ubeat(n, 0.13), **_uribs(lambda t: 1 + 0.06 * _s(t, n))}


def _ulimb(n, thigh, shin, hoof, z=0):
    """One leg by its three joints, each a function of time: degrees forwards."""
    return {n: {"rotation": lambda t: [-thigh(t), 0, z]}, f"{n}_shin": {"rotation": lambda t: [-shin(t), 0, 0]}, f"{n}_hoof": {"rotation": lambda t: [-hoof(t), 0, 0]}}


def _ugait(length, swing, lift, phases):
    out = {}
    for n, ph in phases.items():
        back = 1 if n.startswith("hind") else -1
        out.update(_ulimb(n, lambda t, ph=ph: swing * _s(t, length, ph), lambda t, ph=ph, back=back: back * lift * max(0, _s(t, length, ph + 0.25)), lambda t, ph=ph, back=back: -back * 0.6 * lift * max(0, _s(t, length, ph + 0.25))))
    return out


_ufold = lambda f, z=0: {**{k: v for n in ("fore_l", "fore_r") for k, v in _ulimb(n, lambda t: 78 * f(t), lambda t: -138 * f(t), lambda t: 40 * f(t), z).items()}, **{k: v for n in ("hind_l", "hind_r") for k, v in _ulimb(n, lambda t: 74 * f(t), lambda t: -132 * f(t), lambda t: 40 * f(t), z).items()}}
_USCAT = {n: [_URND.uniform(-1, 1) for _ in range(5)] for n in ("chest", "rump", "neck", "skull", "horn_l", "horn_r", "fore_l", "fore_r", "hind_l", "hind_r", "rib_l1", "rib_r1")}
_URAMP = lambda t, a, b: _smooth(min(1, max(0, (t - a) / (b - a))))


def _uassemble(length):
    """Its twelve pieces lie about in the ice and come together round the heart, one after the other."""
    out = {}
    for i, (n, r) in enumerate(_USCAT.items()):
        a = 2.4 * i
        off = [(34 + 20 * abs(r[0])) * math.cos(a), -24 if n in ("chest", "rump") else -6, (34 + 20 * abs(r[1])) * math.sin(a)]
        t0 = 0.5 + 0.17 * i
        out[n] = {"position": lambda t, off=off, t0=t0: [o * (1 - _URAMP(t, t0, t0 + 1.1)) + (14 * _bump(t, t0 + 0.55, 0.55) if k == 1 else 0) for k, o in enumerate(off)],
                  "rotation": lambda t, r=r, t0=t0: [160 * r[2 + k] * (1 - _URAMP(t, t0, t0 + 1.2)) for k in range(3)]}
    return out


MOB_ANIMS["toppler"] = {
    # stands and breathes, looks about, an ear of iron; the heart beats slowly behind shut ribs
    "misc.idle": _anim(4.0, {**_ubeat(2.0), "body": {"position": lambda t: [0, -0.5 * _b(t, 4), 0]}, "neck": {"rotation": lambda t: [2.5 * _s(t, 4), 0, 0]}, "skull": {"rotation": lambda t: [-2 * _s(t, 4, 0.1), 0, 7 * _bump(t, 2.8, 0.6)]}, "jaw": {"rotation": lambda t: [9 * _bump(t, 1.2, 0.5), 0, 0]}, "tail": {"rotation": lambda t: [0, 0, 16 * _s(t, 1)]}}, n=40),
    "move.walk": _anim(1.4, {**_ubeat(1.4), **_ugait(1.4, 20, 34, {"fore_l": 0, "hind_r": 0.12, "fore_r": 0.5, "hind_l": 0.62}), "body": {"position": lambda t: [0, 0.8 * _s(t, 0.7), 0], "rotation": lambda t: [0, 0, 2 * _s(t, 1.4)]}, "neck": {"rotation": lambda t: [5 * _s(t, 0.7, 0.2), 0, 0]}, "tail": {"rotation": lambda t: [0, 0, 12 * _s(t, 0.7)]}}, n=28),
    # paws the ice, horns lowered, weight on its haunches
    "scrape": _anim(0.7, {**_ubeat(0.7), "body": {"position": lambda t: [0, -2.4, 3], "rotation": lambda t: [6, 0, 0]}, "neck": {"rotation": lambda t: [30 + 3 * _s(t, 0.7), 0, 0]}, "skull": {"rotation": lambda t: [26, 0, 0]}, "jaw": {"rotation": lambda t: [8, 0, 0]},
                          **_ulimb("fore_r", lambda t: 26 * _s(t, 0.7), lambda t: -46 * _b(t, 0.7, 0.3), lambda t: 20 * _b(t, 0.7, 0.3)), **_ulimb("fore_l", lambda t: 8, lambda t: -6, lambda t: 0), **_ulimb("hind_l", lambda t: -14, lambda t: 20, lambda t: -8), **_ulimb("hind_r", lambda t: -10, lambda t: 16, lambda t: -6)}, n=16),
    # full gallop, horns first
    "charge": _anim(0.45, {**_ubeat(0.45), **_ugait(0.45, 46, 52, {"fore_l": 0, "fore_r": 0.12, "hind_l": 0.5, "hind_r": 0.62}), "body": {"position": lambda t: [0, 1.6 * _s(t, 0.45), 0], "rotation": lambda t: [5 * _s(t, 0.45, 0.25), 0, 0]}, "neck": {"rotation": lambda t: [34, 0, 0]}, "skull": {"rotation": lambda t: [30, 0, 0]}, "tail": {"rotation": lambda t: [-50, 0, 0]}}, n=16),
    # its horns stuck in the ice, down on its knees, pulling; the ribs spring open
    "stuck": _anim(1.4, {**_uopen(), "body": {"position": lambda t: [0, -9, 0.8 * _s(t, 0.7)], "rotation": lambda t: [15 + 1.5 * _s(t, 0.7), 0, 2 * _s(t, 1.4)]}, "neck": {"rotation": lambda t: [16 + 3 * _s(t, 0.7), 0, 3 * _s(t, 1.4)]}, "skull": {"rotation": lambda t: [34, 0, 0]},
                         **{k: v for n in ("fore_l", "fore_r") for k, v in _ulimb(n, lambda t: 58, lambda t: -112, lambda t: 40).items()}, **{k: v for n, ph in (("hind_l", 0), ("hind_r", 0.5)) for k, v in _ulimb(n, lambda t, ph=ph: 4 + 7 * _s(t, 0.7, ph), lambda t, ph=ph: 22 - 9 * _s(t, 0.7, ph), lambda t: -8).items()}}, n=28),
    # rears up and comes down with both hooves (Toppler.TIP - SLIDES), and the ground tips
    "stomp": _anim(2.4, {**_ubeat(0.6), "body": {"position": lambda t: [0, 8 * _URAMP(t, 0.2, 1.1) * (1 - _URAMP(t, 1.35, 1.5)) - 4 * _bump(t, 1.56, 0.2), 7 * _URAMP(t, 0.2, 1.1) * (1 - _URAMP(t, 1.35, 1.5))], "rotation": lambda t: [-46 * _URAMP(t, 0.2, 1.1) * (1 - _URAMP(t, 1.35, 1.5)) + 5 * _bump(t, 1.56, 0.25), 0, 0]},
                         **{k: v for n, ph in (("fore_l", 0), ("fore_r", 0.4)) for k, v in _ulimb(n, lambda t, ph=ph: (62 + 12 * _s(t, 0.4, ph)) * _URAMP(t, 0.3, 0.9) * (1 - _URAMP(t, 1.36, 1.5)), lambda t, ph=ph: (-84 + 16 * _s(t, 0.4, ph)) * _URAMP(t, 0.3, 0.9) * (1 - _URAMP(t, 1.36, 1.5)), lambda t: 24 * _URAMP(t, 0.3, 0.9) * (1 - _URAMP(t, 1.36, 1.5))).items()},
                         **{k: v for n in ("hind_l", "hind_r") for k, v in _ulimb(n, lambda t: -40 * _URAMP(t, 0.2, 1.1) * (1 - _URAMP(t, 1.35, 1.5)), lambda t: -4 * _URAMP(t, 0.2, 1.1), lambda t: 0).items()},
                         "skull": {"rotation": lambda t: [-14 * _bump(t, 0.9, 0.5) + 22 * _URAMP(t, 1.4, 1.6), 0, 0]}, "jaw": {"rotation": lambda t: [20 * _bump(t, 0.9, 0.6), 0, 0]}}, n=48),
    # curled up, head and hooves drawn in, the horns its rims; the renderer turns it
    "roll": _anim(0.6, {**_ubeat(0.6), **_ufold(lambda t: 1), "body": {"position": lambda t: [0, -6, -2]}, "chest": {"rotation": lambda t: [30, 0, 0], "position": lambda t: [0, -1, 5]}, "rump": {"rotation": lambda t: [-34, 0, 0], "position": lambda t: [0, -1, -5]}, "neck": {"rotation": lambda t: [52, 0, 0], "position": lambda t: [0, -2, 6]}, "skull": {"rotation": lambda t: [56, 0, 0], "position": lambda t: [0, 1, 5]}, "tail": {"rotation": lambda t: [40, 0, 0]}}, n=4),
    # thrown on its side, kicking
    "fallen": _anim(0.9, {**_uopen(), "body": {"position": lambda t: [0, -12.5, 0], "rotation": lambda t: [0, 0, 84 + 2 * _s(t, 0.9)]}, "neck": {"rotation": lambda t: [10 + 8 * _s(t, 0.9), 0, 14 * _s(t, 0.9, 0.2)]}, "jaw": {"rotation": lambda t: [16 * _b(t, 0.45), 0, 0]}, **_ugait(0.9, 34, 60, {"fore_l": 0, "fore_r": 0.5, "hind_l": 0.3, "hind_r": 0.8})}, n=24),
    # gathers itself, springs, and is gone
    "leap": _anim(3.5, {**_ubeat(0.5), "body": {"position": lambda t: [0, -9 * _bump(t, 0.5, 0.5), 0], "rotation": lambda t: [-34 * _URAMP(t, 0.6, 0.9), 0, 0]}, **{k: v for n in ("fore_l", "fore_r") for k, v in _ulimb(n, lambda t: 40 * _bump(t, 0.5, 0.5) + 44 * _URAMP(t, 0.7, 1.0), lambda t: -72 * _bump(t, 0.5, 0.5) - 70 * _URAMP(t, 0.7, 1.0), lambda t: 20).items()},
                        **{k: v for n in ("hind_l", "hind_r") for k, v in _ulimb(n, lambda t: 34 * _bump(t, 0.5, 0.5) - 50 * _URAMP(t, 0.65, 0.85), lambda t: -40 * _bump(t, 0.5, 0.5) - 12 * _URAMP(t, 0.65, 0.85), lambda t: 0).items()}, "neck": {"rotation": lambda t: [-12 * _URAMP(t, 0.6, 0.9), 0, 0]}}, n=70),
    # comes down horns first
    "drop": _anim(0.5, {**_ubeat(0.5), **_ufold(lambda t: 0.6), "body": {"position": lambda t: [0, 6, 0], "rotation": lambda t: [58, 0, 0]}, "neck": {"rotation": lambda t: [18, 0, 0]}, "skull": {"rotation": lambda t: [30, 0, 0]}, "tail": {"rotation": lambda t: [-60, 0, 0]}}, n=4),
    # flat on its belly in the crater, all fours from under it
    "crater": _anim(1.6, {**_uopen(0.8), "body": {"position": lambda t: [0, -11.6 - 0.5 * _b(t, 1.6), 0]}, "neck": {"rotation": lambda t: [16 + 3 * _s(t, 1.6), 0, 0]}, "skull": {"rotation": lambda t: [-8, 0, 6 * _s(t, 1.6)]}, "jaw": {"rotation": lambda t: [14 * _b(t, 0.8), 0, 0]},
                          **{n: {"rotation": lambda t, a=a, s=s: [a, 0, s * -62]} for n, a, s in (("fore_l", 30, 1), ("fore_r", 24, -1), ("hind_l", -30, 1), ("hind_r", -22, -1))}, **{f"{n}_shin": {"rotation": lambda t, a=a: [a, 0, 0]} for n, a in (("fore_l", -26), ("fore_r", -40), ("hind_l", 30), ("hind_r", 40))}}, n=24),
    "rise": _anim(4.0, {**_ubeat(1.0, 0.16), **_uassemble(4.0), "body": {"position": lambda t: [0, -3 * (1 - _URAMP(t, 2.8, 3.8)), 0]}, "jaw": {"rotation": lambda t: [24 * _bump(t, 3.6, 0.35), 0, 0]}}, n=48),
}


def _paint_uranus(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """Polished steel with a scratch here and there; creased facets, clear at their edges; a black outline with sparks in its joints."""
    every = [*sides, f["top"], f["bottom"]]
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    if not detail:
        return False
    if detail in ("rivet", "rivet_cap", "shank"):
        for r in every:
            for x, y in cells(r):
                if detail == "shank" and (y if r in sides else x) % 4 == 3:
                    t.px(x, y, _mix(lo, "000000", 0.2))  # a thread
                elif rnd.random() < 0.05:
                    t.px(x, y, _mix(hi, "ffffff", 0.4))
        if detail == "rivet_cap":
            x0, y0, x1, y1 = f["front"]
            for x, y in cells(f["front"]):  # the mark every rivet of the yard carries
                d = math.hypot(x - (x0 + x1) / 2, y - (y0 + y1) / 2)
                if 2.6 < d < 3.8:
                    t.px(x, y, _mix(lo, "000000", 0.15))
        return True
    if detail == "rivet_eye":
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy)
                if d < 1.1:
                    t.px(x, y, "14100a")
                else:
                    glow(x, y, hi if x + y < cx + cy - 1 else base)
        return True
    if detail in ("gem", "gem_eye"):
        for r in every:
            for x, y in cells(r):
                rim = x in (r[0], r[2]) or y in (r[1], r[3])
                glow(x, y, "ffffff" if rim else base if x - r[0] + y - r[1] < (r[2] - r[0] + r[3] - r[1]) / 2 else lo)
        return True
    if detail == "slit":
        for r in every:
            for x, y in cells(r):
                glow(x, y, hi)
        return True
    if detail in ("forged", "plate", "horn_ring"):  # hammered plate: light runs across it, a bright upper edge, rust; the rings of a horn are ridged
        for fn, (x0, y0, x1, y1) in f.items():
            for x, y in cells(f[fn]):
                k, edge = (x - x0 + y - y0) / max(1, x1 - x0 + y1 - y0), min(x - x0, x1 - x, y - y0, y1 - y)
                c = _mix(hi, base, min(1, k * 2.2)) if k < 0.45 else _mix(base, lo, min(1, (k - 0.45) * 1.5))
                c = _mix(c, hi, 0.45) if fn == "top" else _mix(c, lo, 0.6) if fn == "bottom" else c
                if edge == 0:
                    c = _mix(hi, "ffffff", 0.25) if y == y0 or x == x0 else _mix(lo, "000000", 0.4)
                elif detail == "horn_ring" and (x + y) % 4 == 0:
                    c = _mix(c, lo, 0.4)
                elif rnd.random() < 0.035:
                    c = _mix(c, _URT[0], 0.6)
                t.px(x, y, c)
            if detail == "forged" and x1 - x0 > 14 and y1 - y0 > 12 and rnd.random() < 0.6:  # a crack, still hot inside
                x, y = rnd.randint(x0 + 3, x1 - 7), rnd.randint(y0 + 3, y1 - 5)
                for _ in range(rnd.randint(6, 11)):
                    if x0 < x < x1 and y0 < y < y1:
                        glow(x, y, "ff7a2a" if rnd.random() < 0.7 else "ffd070")
                    x, y = x + rnd.choice((0, 1, 1)), y + rnd.choice((-1, 0, 1))
        return True
    if detail == "seam":
        for r in every:
            for x, y in cells(r):
                glow(x, y, hi if (x * 3 + y * 5) % 7 == 0 else base if min(x - r[0], r[2] - x, y - r[1], r[3] - y) > 0 else _mix(base, lo, 0.6))
        return True
    if detail == "ram_eye":  # a goat's: the pupil a bar
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                if abs(y - cy) < 0.9 and abs(x - cx) < (r[2] - r[0]) * 0.32:
                    t.px(x, y, "1a0a04")
                else:
                    glow(x, y, hi if min(x - r[0], r[2] - x, y - r[1], r[3] - y) > 0 else base)
        return True
    if detail == "molten":  # bright, with flakes of crust adrift on it
        for r in every:
            for x, y in cells(r):
                v = math.sin(x * 0.55 + 1.7 * math.sin(y * 0.31)) + math.sin(y * 0.6 + 1.3 * math.sin(x * 0.27 + 2))
                glow(x, y, lo if v > 1.35 else _mix(base, lo, 0.45) if v > 0.95 else hi if v < -0.9 else base)
        return True
    if detail in ("outline", "outline_head"):
        for r in every:
            for x, y in cells(r):
                t.px(x, y, _mix(base, hi, rnd.random()) if rnd.random() < 0.8 else lo)
            for x, y in cells(r):  # the seams where it is put together
                edge = min(y - r[1], r[3] - y)
                if edge == 0 and rnd.random() < 0.55:
                    glow(x, y, _UIS if rnd.random() < 0.7 else "d8ccff")
        x0, y0, x1, y1 = f["top"]
        for _ in range((x1 - x0) * (y1 - y0) // 90 + 1):  # sparks that creep over it
            x, y = rnd.randint(x0, x1), rnd.randint(y0, y1)
            for _ in range(rnd.randint(2, 5)):
                if x0 <= x <= x1 and y0 <= y <= y1:
                    glow(x, y, _mix(_UIS, "000000", 0.35))
                x, y = x + rnd.choice((-1, 0, 1)), y + rnd.choice((0, 1))
        return True
    if detail.startswith(("fold:", "fin:")):
        kind, spec = detail.split(":")
        pts = [tuple(float(v) for v in p.split(",")) for p in spec.split(";")]
        mx, my = sum(p[0] for p in pts) / len(pts), sum(p[1] for p in pts) / len(pts)
        for r in every:
            t.rect(*r, None)
        for fn in ("top", "bottom") if kind == "fold" else ("left", "right"):
            x0, y0, x1, y1 = f[fn]
            w, h = x1 - x0 + 1, y1 - y0 + 1
            for x, y in cells(f[fn]):
                if kind == "fold":  # a: to the left (+x of the model, which GeckoLib mirrors), b: to the back
                    a, b = (x - x0 + 0.5) / w, (y1 - y + 0.5) / h if fn == "top" else (y - y0 + 0.5) / h
                    px, py = w, h
                else:
                    a, b = (y1 - y + 0.5) / h, (x - x0 + 0.5) / w if fn == "left" else (x1 - x + 0.5) / w
                    px, py = h, w
                # signed distance inside the polygon, in pixels
                order = sorted(pts, key=lambda p: math.atan2(p[1] - my, p[0] - mx))
                dist = 1e9
                for i, p in enumerate(order):
                    q = order[(i + 1) % len(order)]
                    ex, ey = (q[0] - p[0]) * px, (q[1] - p[1]) * py
                    dist = min(dist, (ex * (b - p[1]) * py - ey * (a - p[0]) * px) / max(1e-6, math.hypot(ex, ey)))
                if dist < 0:
                    continue
                shade = (a - mx) * 0.9 + (b - my) * 1.3  # each facet runs from light to dark across
                c = _mix(base, hi, min(1, 0.5 - shade)) if shade < 0.5 else _mix(base, lo, min(1, shade - 0.4))
                if abs((a - pts[0][0]) * (my - pts[0][1]) - (b - pts[0][1]) * (mx - pts[0][0])) < 0.02:
                    c = _mix(c, "ffffff", 0.55)  # a crease from the first corner
                (glow if dist < 1.3 else t.px)(x, y, _mix(hi, "ffffff", 0.4) if dist < 1.3 else c)
        return True
    return False



# ---- life on Neptune (docs/planeten/neptun-kreaturen.md, Teil 13zz9): the front rider, a living surfboard; the shroud, a torn sail with two holes for eyes and
# nothing under it; the ice borer, a screw with its face at the thick end; the hippocamp of the sagas; the siren, a fan of hair round a borrowed light. ----
NEPTUNE_MOBS = ("front_rider", "shroud", "ice_borer", "hippocamp", "siren")
_NBD, _NBE = ("1f6f8c", "4fb3c8", "123f58"), ("ffb43c", "fff0b8", "b8661a")
_NCL = ("a3a9ac", "ced3d4", "63696e")
_NSC, _NSR, _NSF = ("d9cbbd", "fff6ea", "9a8478"), ("b0703c", "e8a868", "6a3c1c"), ("c2a894", "ecd8c6", "80685a")
_NHI, _NHB, _NHG, _NHM = ("1d5a66", "4c9aa0", "0e3038"), ("b8d8cc", "e8f8f0", "7aa49a"), ("c89a3c", "f4d482", "855f1c"), ("9ff4ff", "ffffff", "4cc4dc")
_NHR, _NLP = ("16202c", "34506a", "080c12"), ("ffc46a", "fff4d0", "c87a24")

MOBS["front_rider"] = {
    # swims nose first: a flat, pointed board, thinner to its rails, one swept fin, two tail tips, an eye on either rail close to the nose
    "body": ([0, 3.5, 0], None, []),
    "deck": ([0, 3.5, 0], "body", [([-6.5, 2, -7], [13, 3, 14], _NBD, "board"), ([-7.5, 2.7, -5], [15, 1.6, 10], _NBD, "rail")]),
    "nose": ([0, 3.5, -7], "deck", [([-5.5, 2, -12], [11, 3, 5], _NBD, "board"), ([-4, 2.1, -16.5], [8, 2.8, 4.5], _NBD, "board"), ([-2.4, 2.3, -20.5], [4.8, 2.3, 4], _NBD, "board"), ([-1, 2.6, -23.5], [2, 1.6, 3], _NBD, "board")], [-9, 0, 0]),
    **{f"eye_{n}": ([s * 5, 3.6, -10.5], "nose", [([s * 5.6 - 1.3, 2.4, -12.4], [2.6, 2.8, 3.4], _NBE, "bead_eye")]) for n, s in (("l", 1), ("r", -1))},
    "stern": ([0, 3.5, 7], "deck", [([-5.4, 2, 7], [10.8, 3, 5], _NBD, "board")]),
    **{f"tip_{n}": ([s * 2.8, 3.5, 12], "stern", [([s * 3 - 2.1, 2.3, 11.6], [4.2, 2.2, 6], _NBD, "board"), ([s * 3.4 - 1.1, 2.6, 17.4], [2.2, 1.6, 3.4], _NBD, "rail")], [0, s * 14, 0]) for n, s in (("l", 1), ("r", -1))},
    "fin": ([0, 5, 7], "stern", [([-0.7, 4.8, 3.5], [1.4, 4.2, 8], _NBD, "crest"), ([-0.6, 9, 4.6], [1.2, 3.4, 6], _NBD, "crest"), ([-0.5, 12.4, 6.2], [1, 2.8, 3.8], _NBD, "crest")], [-24, 0, 0]),
}

_NSW, _NSH = 8, 16  # width and height of one patch of the sheet
MOBS["shroud"] = {
    # a sheet three blocks wide and four high, sewn of six by four patches; columns hang on one another from the middle outwards, so it can close to a tube
    "body": ([0, 32, 0], None, []),
    **{f"c{i}_{j}": ([(i - 3) * _NSW if i >= 3 else (i - 2) * _NSW, 64 - _NSH * j, 0], "body" if j == 0 and i in (2, 3) else f"c{i + 1 if i < 2 else i - 1}_0" if j == 0 else f"c{i}_{j - 1}",
                     [([(i - 3) * _NSW, 48 - _NSH * j, -0.5], [_NSW, _NSH, 1], _NCL, f"sheet:{i},{j}")]) for i in range(6) for j in range(4)},
}

_NSEG = ((13, 7, 8.6), (6.5, 6.5, 7.6), (0.5, 6, 6.5), (-5, 5.5, 5.3), (-10, 5, 4.1), (-14.5, 4.5, 2.9), (-18.5, 4, 1.8), (-22.5, 4, 0.9))  # start, length, radius from the thick end on


def _thread():
    """The ridge that winds round it, two and a half turns, from the thick end to the tip."""
    out = []
    for k in range(40):
        z = 17 - k * 0.98
        r = next((sr for st, ln, sr in _NSEG if st <= z), 0.9)
        a = math.radians(k * 22.5)
        r += 0.5
        out.append(([r * math.cos(a) - 1.7, 9 + r * math.sin(a) - 1.3, z - 0.9], [3.4, 2.6, 1.9], _NSR, "ridge", [0, 0, math.degrees(a) + 90]))
    return out


MOBS["ice_borer"] = {
    # the tip goes ahead (-z) and turns, the face sits on the flat thick end behind and does not
    "body": ([0, 9, 0], None, []),
    "screw": ([0, 9, 0], "body", [*[c for st, ln, r in _NSEG for c in _round("z", (0, 9), 2 * r, st, ln, _NSC, "nacre")], *_thread()]),
    "face": ([0, 9, 19], "body", [*_round("z", (0, 9), 15.4, 19.4, 2.4, _NSF, "hide"), ([-4.6, 3.6, 21.2], [9.2, 2.6, 1.4], ("2a1418", "4a2a2c", "120608"), "gape")]),
    **{f"eye_{n}": ([s * 4, 11, 21.4], "face", [([s * 4 - 2, 9.4, 21], [4, 4, 2], ("fff2d0", "ffffff", "e0b070"), "wide_eye")]) for n, s in (("l", 1), ("r", -1))},
    **{f"lid_{n}": ([s * 4, 13.4, 21.6], f"eye_{n}", [([s * 4 - 2.3, 12.4, 20.9], [4.6, 1.8, 2.5], _NSF, "hide", [0, 0, s * -9])]) for n, s in (("l", 1), ("r", -1))},
    **{f"feeler_{n}": ([s * 3, 16, 20], "face", [([s * 3 - 0.6, 16, 19.6], [1.2, 5, 1.2], _NSF, "hide"), ([s * 3 - 1, 20.6, 19.2], [2, 2, 2], _NHM, "lit")], [16, 0, s * -20]) for n, s in (("l", 1), ("r", -1))},
}

_NTAIL = 9  # links of the hippocamp's tail
_nw = lambda i: 9.6 - 0.95 * i  # how thick each is
_NTZ = [9.0]
for _i in range(_NTAIL):
    _NTZ.append(_NTZ[-1] + 6.2 - 0.3 * _i)
MOBS["hippocamp"] = {
    "body": ([0, 20, 0], None, []),
    "chest": ([0, 20, -2], "body", [([-5.2, 14.4, -9], [10.4, 12, 11], _NHI, "scales"), ([-4.4, 13.4, -10], [8.8, 10.6, 5], _NHB, "belly"), ([-4.8, 15, 1], [9.6, 10.8, 9], _NHI, "scales"), ([-3.8, 14.2, 0], [7.6, 3, 9.6], _NHB, "belly")]),
    "neck": ([0, 23.5, -6.5], "chest", [([-3.2, 20.5, -11], [6.4, 11, 7], _NHI, "scales"), ([-2.4, 20.5, -12], [4.8, 10.4, 3], _NHB, "belly")], [24, 0, 0]),
    "neck2": ([0, 30.6, -8], "neck", [([-2.7, 29.6, -10.6], [5.4, 8.6, 6], _NHI, "scales")], [14, 0, 0]),
    "head": ([0, 37, -8], "neck2", [([-2.9, 34.4, -12], [5.8, 6, 6.6], _NHI, "scales"), ([-2, 34, -18.6], [4, 4, 7], _NHI, "scales"), ([-1.6, 33.6, -20.6], [3.2, 3.6, 2.4], _NHB, "belly"), *[([s * 2.6 - 0.6, 37, -11.6], [1.2, 2, 2.2], _NBE, "bead_eye") for s in (1, -1)]], [-22, 0, 0]),
    "jaw": ([0, 34.4, -12], "head", [([-1.5, 32.6, -18.4], [3, 1.6, 6.8], _NHB, "belly")]),
    **{f"ear_{n}": ([s * 2.2, 40, -8], "head", [([s * 2.4 - 0.5, 39.4, -9.2], [1, 5, 3.4], _NHG, "ray")], [10, 0, s * -24]) for n, s in (("l", 1), ("r", -1))},
    # the mane: a comb of light down its neck
    **{f"m{i}": ([0, (40.4, 37.4, 33.6, 29.4, 25.8)[i], (-6, -4.6, -4.2, -4, -3)[i]], ("head", "neck2", "neck2", "neck", "neck")[i],
                 [([-0.5, (38.6, 35.2, 31.2, 26.8, 22.6)[i], (-6.4, -5.2, -4.8, -4.8, -4.4)[i]], [1, (6, 6, 6.4, 6.4, 6)[i], (6, 7.4, 8, 7.6, 6)[i]], _NHM, "ray_lit")], [(-30, -16, -8, -6, 4)[i], 0, 0]) for i in range(5)},
    # forelegs that end in fans
    **{f"leg_{n}": ([s * 4, 17, -6], "chest", [([s * 4 - 1.9, 9, -8], [3.8, 9, 4.4], _NHI, "scales")], [-18, 0, 0]) for n, s in (("l", 1), ("r", -1))},
    **{f"shin_{n}": ([s * 4, 9.6, -5.6], f"leg_{n}", [([s * 4 - 1.4, 2.4, -7], [2.8, 7.6, 3], _NHI, "scales")], [46, 0, 0]) for n, s in (("l", 1), ("r", -1))},
    **{f"fan_{n}": ([s * 4, 3, -5.6], f"shin_{n}", [([s * 4 - 3, -2.6, -6.2], [6, 6, 1], _NHG, "ray")], [28, 0, 0]) for n, s in (("l", 1), ("r", -1))},
    # the tail of a fish, link by link, with a fin along its back and a fluke
    **{f"t{i}": ([0, 20.2, _NTZ[i]], "body" if i == 0 else f"t{i - 1}", [([-_nw(i) / 2, 20.2 - _nw(i) * 0.56, _NTZ[i] - 0.8], [_nw(i), _nw(i) * 1.12, _NTZ[i + 1] - _NTZ[i] + 1.6], _NHI, "scales"),
                 *([([-0.5, 20.2 + _nw(i) * 0.5, _NTZ[i]], [1, 4.4 - 0.5 * i, _NTZ[i + 1] - _NTZ[i]], _NHG, "ray")] if i < 6 else [])]) for i in range(_NTAIL)},
    "fluke": ([0, 20.2, _NTZ[-1]], f"t{_NTAIL - 1}", [([-0.5, 20, _NTZ[-1] - 0.4], [1, 8.5, 7], _NHG, "ray", [-24, 0, 0]), ([-0.5, 12, _NTZ[-1] - 0.4], [1, 8.5, 7], _NHG, "ray", [24, 0, 0])]),
}

_NRIB = 13  # ribbons of the siren's hair, five links each
_nra = lambda i: (i - (_NRIB - 1) / 2) * 12.5  # how far each leans out, degrees
_nrl = lambda i: 12.6 - 0.34 * abs(i - (_NRIB - 1) / 2)
MOBS["siren"] = {
    # no body and no face: hair that falls to all sides from a parting, wide as a fan, and in the middle of it a lamp like those of the station
    "body": ([0, 58, 0], None, [([-4, 56.6, -2], [8, 3.6, 4.4], _NHR, "hair"), ([-2.6, 59.8, -1.4], [5.2, 1.4, 3.2], _NHR, "hair")]),
    **{f"h{i}_{j}": ([0.62 * (i - (_NRIB - 1) / 2), 58 - j * _nrl(i), 0.9 * (i % 3) - 0.6], "body" if j == 0 else f"h{i}_{j - 1}",
                     [([0.62 * (i - (_NRIB - 1) / 2) - (3.4 + 0.35 * j), 58 - (j + 1) * _nrl(i) - 0.5, 0.9 * (i % 3) - 1.1], [6.8 + 0.7 * j, _nrl(i) + 1, 1], _NHR, "strand_end" if j == 4 else "strand")],
                     *([[13 * (i % 3 - 1) if abs(i - 6) > 2 else 14, 0, -_nra(i)]] if j == 0 else [])) for i in range(_NRIB) for j in range(5)},
    "thread": ([0, 57, -4], "body", [([-0.5, 37, -4.5], [1, 20, 1], _NHR, "hair")], [6, 0, 0]),
    "lamp": ([0, 37, -4], "thread", [([-3.4, 30.4, -7.4], [6.8, 6.8, 6.8], ("b0663a", "e09a68", "6e3a1c"), "cage"), ([-1.4, 36.8, -5.4], [2.8, 1.4, 2.8], ("b0663a", "e09a68", "6e3a1c"), None)]),
}


def _sheet(length, lean, wave, curl=0.0, squeeze=0.0):
    """The sheet: each row leans and waves a little after the one over it, {curl} degrees between the columns close it to a tube."""
    out = {}
    for i in range(6):
        side = -1 if i < 3 else 1
        for j in range(4):
            fold = lambda t, i=i, j=j: lean * (0.5 + 0.35 * j) + wave * (0.35 + 0.4 * j) * _s(t, length, -0.13 * j + 0.09 * abs(i - 2.5))
            turn = (lambda t, side=side, i=i: [fold0(t, i), side * (-curl * (0.5 if i in (2, 3) else 1) + squeeze * _s(t, length / 2) + (0 if curl else 9 * _s(t, length, 0.12 * i))), 0]) if j == 0 else None
            fold0 = lambda t, i=i: 0 if i not in (2, 3) else lean * 0.5 + wave * 0.35 * _s(t, length, 0.05)
            out[f"c{i}_{j}"] = {"rotation": turn if j == 0 else (lambda t, f=fold: [f(t), 0, 0])}
    return out


MOB_ANIMS["front_rider"] = {
    # rides: it banks from rail to rail, its nose feels the wave
    "misc.idle": _anim(1.6, {"body": {"rotation": lambda t: [4 * _s(t, 0.8), 6 * _s(t, 1.6, 0.25), 20 * _s(t, 1.6)], "position": lambda t: [1.2 * _s(t, 1.6, 0.1), 0.8 * _s(t, 0.8, 0.2), 0]}, "nose": {"rotation": lambda t: [5 * _s(t, 0.8, -0.1), 0, 0]}, "stern": {"rotation": lambda t: [-7 * _s(t, 0.8, 0.1), 0, 0]},
                             "tip_l": {"rotation": lambda t: [12 * _s(t, 0.8, 0.2), 0, 0]}, "tip_r": {"rotation": lambda t: [12 * _s(t, 0.8, 0.35), 0, 0]}, "fin": {"rotation": lambda t: [0, 0, -14 * _s(t, 1.6, 0.06)]}}, n=24),
    # on the bow of a ship: lies flat, its fin turns like a vane, now and then it looks about
    "sit": _anim(5.0, {"body": {"position": lambda t: [0, 0.3 * _b(t, 2.5), 0], "rotation": lambda t: [0, 8 * _bump(t, 3.4, 0.6), 0]}, "nose": {"rotation": lambda t: [-8 + 3 * _s(t, 2.5), 0, 0]}, "stern": {"rotation": lambda t: [-6 - 3 * _s(t, 2.5, 0.2), 0, 0]},
                       "fin": {"rotation": lambda t: [0, 0, 5 * _s(t, 1.25)]}, "eye_l": {"scale": lambda t: [1, 1 - 0.9 * _bump(t, 1.2, 0.12), 1]}, "eye_r": {"scale": lambda t: [1, 1 - 0.9 * _bump(t, 1.2, 0.12), 1]}}, n=40),
    # a front is close: nose up, fin on end and trembling
    "alert": _anim(0.5, {"nose": {"rotation": lambda t: [-22 + 2 * _s(t, 0.25), 0, 0]}, "stern": {"rotation": lambda t: [-14, 0, 0]}, "fin": {"rotation": lambda t: [-16, 0, 9 * _s(t, 0.125)], "scale": lambda t: [1, 1.25, 1]},
                         "tip_l": {"rotation": lambda t: [22 * _s(t, 0.25), 0, 0]}, "tip_r": {"rotation": lambda t: [-22 * _s(t, 0.25), 0, 0]}}, n=16),
}
MOB_ANIMS["shroud"] = {
    # among the sails: a sail
    "hang": _anim(6.0, _sheet(6.0, 0, 2.2), n=24),
    # comes with the wind, its hem trailing behind
    "misc.idle": _anim(2.4, {**_sheet(2.4, 7, 11), "body": {"rotation": lambda t: [6, 0, 6 * _s(t, 2.4)]}}, n=24),
    # drawn shut round someone, tighter with every breath
    "wrap": _anim(1.0, _sheet(1.0, 0, 2.5, curl=60, squeeze=3.5), n=16),
}
_nblink = lambda f: {f"lid_{n}": {"position": lambda t: [0, -2.6 * f(t), 0]} for n in "lr"}
MOB_ANIMS["ice_borer"] = {
    "misc.idle": _anim(6.0, {"screw": {"rotation": lambda t: [0, 0, -60 * t]}, "face": {"rotation": lambda t: [0, 0, 5 * _s(t, 6)]}, **_nblink(lambda t: max(_bump(t, 1.4, 0.16), _bump(t, 4.4, 0.16))),
                             **{f"feeler_{n}": {"rotation": lambda t, ph=ph: [10 * _s(t, 3, ph), 0, 8 * _s(t, 2, ph)]} for n, ph in (("l", 0), ("r", 0.3))}}, n=48),
    # angry: it whirls, the eyes wide
    "bore": _anim(0.5, {"screw": {"rotation": lambda t: [0, 0, -720 * t]}, "body": {"position": lambda t: [0.3 * _s(t, 0.125), 0.3 * _s(t, 0.1), 0]}, "eye_l": {"scale": lambda t: [1.25] * 3}, "eye_r": {"scale": lambda t: [1.25] * 3}, "lid_l": {"position": lambda t: [0, 1, 0], "rotation": lambda t: [0, 0, -16]},
                        "lid_r": {"position": lambda t: [0, 1, 0], "rotation": lambda t: [0, 0, 16]}, "feeler_l": {"rotation": lambda t: [50, 0, 0]}, "feeler_r": {"rotation": lambda t: [50, 0, 0]}}, n=16),
}


def _ntail(length, curl, swing, side=0.0):
    return {f"t{i}": {"rotation": lambda t, i=i: [curl * (0.35 + 0.16 * i) + swing * (0.4 + 0.12 * i) * _s(t, length, -0.09 * i), side * _s(t, length, -0.1 * i), 0]} for i in range(_NTAIL)}


_nmane = lambda length, a: {f"m{i}": {"rotation": lambda t, i=i: [0, a * _s(t, length, -0.1 * i), 0]} for i in range(5)}
MOB_ANIMS["hippocamp"] = {
    # stands in the water, its tail rolled up under it like a sea horse's
    "misc.idle": _anim(5.0, {**_ntail(5.0, -34, 2.5), **_nmane(2.5, 9), "body": {"position": lambda t: [0, 1.2 * _s(t, 5), 0]}, "neck": {"rotation": lambda t: [3 * _s(t, 5, 0.1), 0, 0]}, "head": {"rotation": lambda t: [4 * _s(t, 5, 0.3) - 16 * _bump(t, 3.3, 0.4), 0, 6 * _bump(t, 1.4, 0.5)]},
                             "jaw": {"rotation": lambda t: [-12 * _bump(t, 3.3, 0.3), 0, 0]}, "ear_l": {"rotation": lambda t: [-26 * _bump(t, 2.2, 0.15), 0, 0]}, "ear_r": {"rotation": lambda t: [-26 * _bump(t, 4.1, 0.15), 0, 0]},
                             "leg_l": {"rotation": lambda t: [9 * _s(t, 2.5), 0, 0]}, "leg_r": {"rotation": lambda t: [9 * _s(t, 2.5, 0.5), 0, 0]}, "shin_l": {"rotation": lambda t: [10 * _s(t, 2.5, -0.15), 0, 0]}, "shin_r": {"rotation": lambda t: [10 * _s(t, 2.5, 0.35), 0, 0]}}, n=40),
    # gallops: the forelegs reach out in turn, the tail beats up and down
    "move.walk": _anim(0.9, {**_ntail(0.9, 2, 17), **_nmane(0.45, 16), "body": {"rotation": lambda t: [5 * _s(t, 0.9, 0.2), 0, 0], "position": lambda t: [0, 1.4 * _s(t, 0.9), 0]}, "neck": {"rotation": lambda t: [16 - 6 * _s(t, 0.9, 0.15), 0, 0]}, "head": {"rotation": lambda t: [-10 + 5 * _s(t, 0.9, 0.05), 0, 0]},
                             **{f"leg_{n}": {"rotation": lambda t, ph=ph: [-34 + 46 * _s(t, 0.9, ph), 0, 0]} for n, ph in (("l", 0), ("r", 0.22))}, **{f"shin_{n}": {"rotation": lambda t, ph=ph: [14 + 40 * _b(t, 0.9, ph + 0.35), 0, 0]} for n, ph in (("l", 0), ("r", 0.22))},
                             **{f"fan_{n}": {"rotation": lambda t, ph=ph: [34 * _s(t, 0.9, ph + 0.2), 0, 0]} for n, ph in (("l", 0), ("r", 0.22))}}, n=24),
}


def _nhair(length, sway, curl, fan=1.0, tremble=0.0):
    """The ribbons sway one after the other; {curl} bends them forward link by link, {fan} below 1 draws them together."""
    out = {}
    for i in range(_NRIB):
        lean = _nra(i)
        for j in range(5):
            out[f"h{i}_{j}"] = {"rotation": lambda t, i=i, j=j, lean=lean: [curl * (0.3 if j == 0 else 1) + tremble * _s(t, length / 4, 0.2 * j + 0.3 * i), 0,
                                                                         (lean * (1 - fan) if j == 0 else 0) + sway * (0.4 + 0.3 * j) * _s(t, length, -0.12 * j + 0.07 * i) + (0 if j == 0 else 0.16 * lean * fan)]}
    return out


MOB_ANIMS["siren"] = {
    # hangs in the dark, spread wide, its lamp sways
    "misc.idle": _anim(8.0, {**_nhair(8.0, 5, 0.6), "thread": {"rotation": lambda t: [3 * _s(t, 4), 0, 5 * _s(t, 8, 0.2)]}, "lamp": {"rotation": lambda t: [0, 14 * _s(t, 8), 0]}}, n=32),
    # swims after someone: all of it streams behind
    "hunt": _anim(1.6, {**_nhair(1.6, 6, -13, fan=0.45), "body": {"rotation": lambda t: [-18, 0, 0]}, "thread": {"rotation": lambda t: [-20, 0, 0]}}, n=20),
    # has someone: every ribbon closes in, the lamp goes dark behind them
    "grab": _anim(1.2, {**_nhair(1.2, 2.5, 27, fan=0.95, tremble=3), "thread": {"scale": lambda t: [0.001] * 3}}, n=16),
}
MOB_BOUNDS.update({"front_rider": (3, 0.5), "shroud": (6, 2), "ice_borer": (4, 0.8), "hippocamp": (7, 1.4), "siren": (8, 2)})


def _paint_neptune(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """A waxed board with stripes; sailcloth, torn; mother-of-pearl; scales; wet hair and a lamp of copper."""
    every = [*sides, f["top"], f["bottom"]]
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    if not detail:
        return False
    if detail in ("board", "rail"):
        for fn, r in f.items():
            x0, y0, x1, y1 = r
            mid = (x0 + x1) / 2
            for x, y in cells(r):
                c = _mix(base, hi, 0.35) if fn == "top" else "e8efe6" if fn == "bottom" else base
                if fn in ("top", "bottom"):
                    d = abs(x - mid)
                    if d < 1.6:
                        c = "fff6e0"
                    elif d < 4.2:
                        c = "f0643c" if fn == "top" else "f4a27a"
                    elif d < 5.2:
                        c = "fff6e0"
                    elif min(x - x0, x1 - x) < 2:
                        c = _mix(c, lo, 0.5)
                    if fn == "top" and d >= 5.2 and rnd.random() < 0.08:
                        c = _mix(hi, "ffffff", 0.4)
                elif y - y0 <= 1:
                    glow(x, y, "7ff0ff" if (x + y) % 5 else "d8ffff")  # a thin line of light along its rails
                    continue
                t.px(x, y, c)
        return True
    if detail == "crest":
        for r in every:
            for x, y in cells(r):
                k = (y - r[1]) / max(1, r[3] - r[1])
                t.px(x, y, _mix(_mix(hi, "ffffff", 0.2), base, k) if (x + y // 2) % 4 else _mix(lo, base, 0.4))
            for x in range(r[0], r[2] + 1):
                glow(x, r[1], "7ff0ff")
        return True
    if detail == "bead_eye":
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy)
                if d < 1.4:
                    t.px(x, y, "120c08")
                else:
                    glow(x, y, hi if x + y < cx + cy - 1.4 else base)
        return True
    if detail.startswith("sheet:"):
        i, j = (int(v) for v in detail[6:].split(","))
        for r in every:
            t.rect(*r, lo)
        for fn in ("front", "back"):
            x0, y0, x1, y1 = f[fn]
            for x, y in cells(f[fn]):
                # place on the whole sheet, px along x (which GeckoLib mirrors) and from its top
                u = (x - x0 if fn == "front" else x1 - x) + i * (x1 - x0 + 1)
                v = y - y0 + j * (y1 - y0 + 1)
                w, h = 6 * (x1 - x0 + 1), 4 * (y1 - y0 + 1)
                fold = math.sin(u * 0.23 + 0.6 * math.sin(v * 0.05)) + 0.5 * math.sin(u * 0.51 + 1)
                c = _mix(base, hi, min(1, 0.55 * fold)) if fold > 0 else _mix(base, lo, min(1, -0.5 * fold))
                c = _mix(c, "3c4146", 0.5 * (v / h) ** 2)
                if u % 32 in (14, 15, 16, 17):
                    c = _mix("4b5157", c, 0.25)  # the seams of the sails
                rag = h * (0.86 + 0.13 * math.sin(u * 0.33) * math.sin(u * 0.11 + 2)) - 7 * abs(math.sin(u * 1.7 + 0.4 * u % 3))
                gone = v > rag or min(u, w - 1 - u) < 3 * abs(math.sin(v * 0.21)) * abs(math.sin(v * 0.07 + (u > w / 2)))
                for hu, hv, hr in ((20, 86, 5.5), (70, 70, 4.5), (58, 104, 6)):  # torn
                    gone |= math.hypot((u - hu) / 1.0, (v - hv) / 1.5) < hr + math.sin(math.atan2(v - hv, u - hu) * 5)
                for side in (-1, 1):  # the two holes it looks out of, drawn down at their outer ends
                    eu, ev = w / 2 + side * 11, 24 + 0.0 * side
                    e = math.hypot((u - eu) / 5.4, (v - ev - 0.32 * abs(u - eu)) / 8.6)
                    if e < 1:
                        gone = True
                    elif e < 1.24:
                        glow(x, y, "9fe4f0" if rnd.random() < 0.75 else "e8ffff")
                        c = None
                    elif e < 1.7 and c:
                        c = _mix(c, "2a3036", 0.55)
                if gone:
                    t.im.putpixel((x, y), (0, 0, 0, 0))
                    g.im.putpixel((x, y), (0, 0, 0, 0))
                elif c:
                    t.px(x, y, _mix(c, hi, 0.3) if rnd.random() < 0.04 else c)
        for r in [f["top"], f["bottom"], f["right"], f["left"]]:
            if j > 0 or r is not f["top"]:
                for x, y in cells(r):
                    t.im.putpixel((x, y), (0, 0, 0, 0))
        return True
    if detail in ("nacre", "hide"):
        for r in every:
            for x, y in cells(r):
                v = math.sin(x * 0.21 + 1.8 * math.sin(y * 0.17)) + math.sin(y * 0.29 + x * 0.08)
                tint = "e6b8cc" if v > 0.7 else "b8d8e0" if v < -0.7 else base
                c = _mix(base, tint, 0.55 if detail == "nacre" else 0.12)
                c = _mix(c, hi, 0.5) if y - r[1] < 2 else _mix(c, lo, 0.5) if r[3] - y < 2 else c
                t.px(x, y, _mix(c, "ffffff", 0.35) if detail == "nacre" and rnd.random() < 0.03 else c)
        return True
    if detail == "ridge":
        for r in every:
            for x, y in cells(r):
                if y - r[1] < 1 and r in sides:
                    glow(x, y, "8ff0ff" if (x % 3) else "e8ffff")  # where it grinds, the ice glows
                else:
                    t.px(x, y, _mix(base, hi, 0.5) if (x + y) % 5 == 0 else base if y < r[3] else lo)
        return True
    if detail == "gape":
        for r in every:
            t.rect(*r, lo)
            for x in range(r[0] + 1, r[2], 3):
                t.rect(x, r[1], x + 1, r[1] + 1, "f0e4cc")
                t.rect(x, r[3] - 1, x + 1, r[3], "d8c8a8")
        return True
    if detail == "wide_eye":
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                d = math.hypot(x - cx, y - cy)
                if d < 1.9:
                    t.px(x, y, "1a1014" if d > 0.8 or x > cx else "ffffff")
                else:
                    glow(x, y, "7fd8ea" if d < 3 else hi)
        return True
    if detail in ("lit", "ray_lit", "ray"):
        for fn, r in f.items():
            for x, y in cells(r):
                k = (y - r[1]) / max(1, r[3] - r[1])
                spine = (x - r[0] if r[2] - r[0] > 3 else y) % 4 == 0
                if detail == "ray":
                    t.px(x, y, _mix(hi, "ffffff", 0.1) if spine else _mix(base, lo, 0.5 * k))
                else:
                    glow(x, y, "ffffff" if spine else _mix(base, lo, 0.8 * k))
            if detail == "ray" and r[2] - r[0] > 6 and fn in ("left", "right", "front", "back"):  # its edge is notched between the rays
                for x in range(r[0], r[2] + 1):
                    if (x - r[0]) % 4 == 2:
                        for y in (r[1], r[1] + 1):
                            t.im.putpixel((x, y), (0, 0, 0, 0))
        return True
    if detail in ("scales", "belly"):
        for fn, r in f.items():
            for x, y in cells(r):
                row, off = (y - r[1]) // 4, 3 * (((y - r[1]) // 4) % 2)
                sx, sy = (x - r[0] + off) % 6 - 2.5, (y - r[1]) % 4
                edge = abs(math.hypot(sx, sy - 0.5) - 3) < 0.75
                k = (y - r[1]) / max(1, r[3] - r[1]) if r in sides else 0.0 if fn == "top" else 1.0
                c = _mix(_mix(base, hi, 0.45 * (1 - k)), lo, 0.45 * k)
                if detail == "scales":
                    c = _mix(c, hi, 0.55) if edge else _mix(c, lo, 0.25) if sy == 0 else c
                elif (y - r[1]) % 5 == 4:
                    c = _mix(c, lo, 0.55)
                t.px(x, y, c)
            if detail == "scales" and r in sides:
                for _ in range((r[2] - r[0]) * (r[3] - r[1]) // 70):
                    glow(rnd.randint(r[0], r[2]), rnd.randint(r[1], r[3]), "7fe8f4")
        return True
    if detail in ("hair", "strand", "strand_end"):
        for fn, r in f.items():
            x0, y0, x1, y1 = r
            tone = [rnd.random() for _ in range(x0, x1 + 1)]
            light = {x for x in range(x0, x1 + 1) if rnd.random() < 0.09}
            for x, y in cells(r):
                v = tone[x - x0]
                c = _mix(lo, base, min(1, 2 * v)) if v < 0.5 else _mix(base, hi, 2 * v - 1)
                if detail != "hair" and x in light and fn in ("front", "back") and (y + 3 * x) % 23 < 9:
                    glow(x, y, "3f8f9c")
                else:
                    t.px(x, y, _mix(c, hi, 0.25) if (y + 5 * x) % 19 == 0 else c)
            if detail == "strand_end" and fn in ("front", "back"):
                for x in range(x0, x1 + 1):
                    for y in range(y1 - int((y1 - y0) * (0.15 + 0.8 * rnd.random())), y1 + 1):
                        t.im.putpixel((x, y), (0, 0, 0, 0))
                        g.im.putpixel((x, y), (0, 0, 0, 0))
            if detail != "hair" and fn not in ("front", "back"):
                for x, y in cells(r):
                    t.im.putpixel((x, y), (0, 0, 0, 0))
            elif detail != "hair":  # the edge of each ribbon is loose hairs
                for x in (x0, x1):
                    for y in range(y0, y1 + 1):
                        if rnd.random() < 0.45:
                            t.im.putpixel((x, y), (0, 0, 0, 0))
        return True
    if detail == "cage":
        for r in every:
            cx, cy = (r[0] + r[2]) / 2, (r[1] + r[3]) / 2
            for x, y in cells(r):
                d = max(abs(x - cx), abs(y - cy))
                if d > 5.4 or abs(abs(x - cx) - 1.8) < 0.6 and d > 2 or abs(abs(y - cy) - 1.8) < 0.6 and d > 2:
                    t.px(x, y, hi if x + y < cx + cy - 4 else base)
                else:
                    glow(x, y, _mix("fffbe8", _NLP[0], min(1, math.hypot(x - cx, y - cy) / 6)))
        return True
    return False


# The god of the sea (docs/planeten/neptun-boss.md, Teil 13zz10), drawn four times its model size, 22 blocks tall without his crown: skin like stone of the deep with veins that
# light up along a limb when he moves it, beard and hair of foam, a crown of ice, a trident of heavy ice. The model stands; that he sits is an animation of its legs.
GOD_MOBS = ("sea_god", "sea_trident")
_DSK, _DBD, _DCR = ("5c8f98", "b6dcd4", "28505e"), ("c4dcd6", "ffffff", "6f979c"), ("b4e6fb", "ffffff", "4f9fd0")
_DCL, _DGO, _DTR = ("2a3170", "5a68c0", "121638"), ("d4a83e", "ffeaa4", "7e5a1c"), ("8ff0ff", "f0ffff", "3aa6d8")
_DSI = (("l", 1), ("r", -1))


def _god_trident(x, y, z, k=1.0):
    """A trident standing at x/z, its butt at y: 62 pixels of shaft, 22 of prongs."""
    out = [([x - 1.3, y, z - 1.3], [2.6, 62, 2.6], _DTR, "shaft"), ([x - 1.3, y, z - 1.3], [2.6, 62, 2.6], _DTR, "shaft", [0, 45, 0]),
           ([x - 2.2, y - 2, z - 2.2], [4.4, 5, 4.4], _DGO, "gold"), *[([x - 1.9, y + h, z - 1.9], [3.8, 1.8, 3.8], _DGO, "gold") for h in (26, 31, 36, 41)],
           ([x - 2.8, y + 58, z - 2.8], [5.6, 5, 5.6], _DGO, "gold"), ([x - 2.2, y + 62.6, z - 2.2], [4.4, 3.4, 4.4], _DGO, "gold", [0, 45, 0]),
           ([x - 1.6, y + 64, z - 1.6], [3.2, 17, 3.2], _DTR, "prong"), ([x - 1, y + 79, z - 1], [2, 6, 2], _DTR, "prong")]
    for s in (1, -1):
        out += [_strut((x + s * 1.5, y + 63), (x + s * 8.4, y + 65.6), 3, z, _DTR, "prong"), _strut((x + s * 7.8, y + 64.6), (x + s * 9.6, y + 72), 2.9, z, _DTR, "prong"),
                _strut((x + s * 9.5, y + 71), (x + s * 8.2, y + 78.6), 2.5, z, _DTR, "prong"), _strut((x + s * 8.3, y + 77.6), (x + s * 6.9, y + 82.6), 1.6, z, _DTR, "prong"),
                _strut((x + s * 8.2, y + 77), (x + s * 11.4, y + 73.4), 1.4, z, _DTR, "prong"), _strut((x + s * 1, y + 80), (x + s * 3.8, y + 76), 1.4, z, _DTR, "prong")]
    return out


_DSTR = ((-4.9, 24, 3.0), (-3.4, 31, 3.4), (-1.7, 36, 3.6), (0, 40, 3.8), (1.7, 37, 3.6), (3.4, 30, 3.4), (4.9, 25, 3.0))  # the beard's strands: x, length, width
_DHAIR = ((-6.4, -2.5, 30), (-6.2, 2.4, 36), (-3.8, 5.6, 40), (0, 6.4, 42), (3.8, 5.6, 40), (6.2, 2.4, 36), (6.4, -2.5, 30))  # the hair's: x, z, length
_DLINK = 4


def _god_strand(name, parent, x, y, z, length, width, thick, shift):
    """A strand of _DLINK links hanging from x/y/z, thinner towards its end."""
    out, n = {}, length / _DLINK
    for j in range(_DLINK):
        w = width * (1 - 0.17 * j)
        out[f"{name}_{j}"] = ([x, y - j * n, z], parent if j == 0 else f"{name}_{j - 1}", [([x - w / 2, y - (j + 1) * n - 0.7, z - thick / 2], [w, n + 1.4, thick * (1 - 0.12 * j)], _DBD, f"foam:{(j + shift) / (_DLINK + 1):.2f}" + (":end" if j == _DLINK - 1 else ""))])
    return out


_DSPK = [(a, (19, 13, 15, 11, 12)[min(4, abs(i))]) for i, a in ((i, 40 * i) for i in range(-4, 5))]  # the crown's nine spikes: degrees from the front, height


def _god_spike(a, start, length, w, r=7.2, lean=19):
    """A piece of a spike of his crown, {start} pixels from its foot, leaning outwards; {a} degrees round from the front."""
    out, up = math.sin(math.radians(lean)), math.cos(math.radians(lean))
    d, y = r + (start + length / 2) * out, 87.4 + (start + length / 2) * up
    return ([d * math.sin(math.radians(a)) - w / 2, y - length / 2, -d * math.cos(math.radians(a)) - w * 0.35], [w, length, w * 0.7], _DCR, "spike", [lean, -a, 0])


MOBS["sea_god"] = {
    "body": ([0, 42, 0], None, [([-9, 37.5, -6], [18, 9, 12], _DCL, "cloth"), ([-9.6, 44.4, -6.6], [19.2, 3.2, 13.2], _DGO, "gold"), ([-3, 43, -7.8], [6, 6, 2], _DGO, "gold", [0, 0, 45])]),
    "skirt0": ([0, 44, -6], "body", [([-5, 30, -7.4], [10, 14.6, 1.6], _DCL, "cloth")]),
    "skirt1": ([0, 30, -6.4], "skirt0", [([-4.6, 14, -7.4], [9.2, 16.6, 1.6], _DCL, "hem")]),
    **{f"thigh_{n}": ([s * 5.6, 42, 0], "body", [([s * 5.6 - 4.6, 21, -4.8], [9.2, 20, 9.6], _DSK, "skin:0.45,0.65"), ([s * 5.6 - 5.4, 27, -5.6], [10.8, 16, 11.2], _DCL, "hem")]) for n, s in _DSI},
    **{f"shin_{n}": ([s * 5.6, 22, 0], f"thigh_{n}", [([s * 5.6 - 4, 3, -3.6], [8, 19, 7.6], _DSK, "skin:0.65,0.9"), ([s * 5.6 - 3.4, 10, 2], [6.8, 9.6, 3.4], _DSK, "skin:0.7,0.8"), ([s * 5.6 - 3.8, 18.6, -5.2], [7.6, 6, 4], _DSK, "skin:0.65,0.7"),
                                                      ([s * 5.6 - 4.5, 6, -4.2], [9, 2, 8.6], _DGO, "gold"), ([s * 5.6 - 4.5, 13, -4.2], [9, 2, 8.6], _DGO, "gold")]) for n, s in _DSI},
    **{f"foot_{n}": ([s * 5.6, 4, 0], f"shin_{n}", [([s * 5.6 - 4, 0, -7], [8, 4.4, 11.4], _DSK, "skin:0.9,1"), *[([s * 5.6 - 4 + 2.7 * i, 0, -10.4 + 0.5 * abs(i - (0 if s < 0 else 2))], [2.5, 2.8, 4.4], _DSK, "skin:0.95,1") for i in range(3)], ([s * 5.6 - 4.4, 1.4, -4], [8.8, 3.4, 2.4], _DGO, "gold")]) for n, s in _DSI},
    "spine": ([0, 46, 0], "body", [([-7.6, 46, -5], [15.2, 11, 10], _DSK, "skin:0.35,0.45"), *[([s * 3.7 - 3.2, 47 + 3.6 * i, -6.2], [6.4, 3.1, 2.4], _DSK, "skin:0.3,0.4") for s in (1, -1) for i in range(3)], *[([s * 7.4 - 1.4, 47, -3.6], [2.8, 9.6, 7.4], _DSK, "skin:0.35,0.45", [0, 0, s * -9]) for s in (1, -1)]]),
    "chest": ([0, 56, 0], "spine", [([-11.6, 56, -6], [23.2, 15.6, 12.4], _DSK, "skin:0.1,0.3"), ([-10, 54.4, -5.4], [20, 3, 11], _DSK, "skin:0.25,0.35"), *[([s * 5.6 - 5.1, 60, -8.2], [10.2, 8.8, 4], _DSK, "skin:0.05,0.2", [6, 0, s * 4]) for s in (1, -1)],
                                    ([-9, 70, -4.4], [18, 4, 9.4], _DSK, "skin:0.05,0.15"), *[([s * 8 - 5, 70.4, -3.8], [10, 3.6, 8], _DSK, "skin:0.1,0.2", [0, 0, s * 20]) for s in (1, -1)],
                                    # the cloth over his left shoulder, held by a shell of gold
                                    ([-3.4, 47.4, -9.4], [6.8, 30, 2.4], _DCL, "cloth", [0, 0, -36]), ([5.6, 62, -7.6], [9, 12, 15.4], _DCL, "cloth", [0, 0, -14]), *[_strut((10, 65.6), (10 + 6 * math.sin(math.radians(q)), 65.6 + 6 * math.cos(math.radians(q))), 2.2, -9.4 - 0.1 * abs(q) / 32, _DGO, "gold") for q in (-64, -32, 0, 32, 64)], ([8.4, 64, -10.8], [3.2, 2.6, 2.8], _DGO, "gold")]),
    **{f"cape{i}_{j}": ([-8.4 + 5.6 * i, 71 - 13 * j, 7.4], "chest" if j == 0 else f"cape{i}_{j - 1}", [([-11.4 + 5.6 * i, 57.4 - 13 * j, 6.8], [6, 14.2, 1.4], _DCL, "cloth" if j < 2 else "hem")]) for i in range(4) for j in range(3)},
    "neck": ([0, 73, 0], "chest", [([-4.2, 71, -3.8], [8.4, 7, 8], _DSK, "skin:0,0.05")]),
    "head": ([0, 77, -0.5], "neck", [
        ([-5.6, 76, -6.4], [11.2, 12.4, 12.4], _DSK, "face"), *[([s * 3 - 3.2, 82.9, -8], [6.4, 2, 2.6], _DBD, "foam:0.1", [0, 0, s * 13]) for s in (1, -1)], ([-1.4, 79.2, -8.8], [2.8, 5, 3], _DSK, "skin:0,0", [-8, 0, 0]), ([-1.9, 78.8, -8.4], [3.8, 1.8, 2.4], _DSK, "skin:0,0"),
        *[([s * 3.1 - 1.6, 80.8, -6.9], [3.2, 1.4, 0.8], ("7ff6ff", "ffffff", "2aa8d8"), "god_eye") for s in (1, -1)], *[([s * 4.6 - 1.4, 78, -7], [2.8, 2.4, 2], _DSK, "skin:0,0") for s in (1, -1)],
        ([-6.4, 85, -5.6], [12.8, 4.4, 12.4], _DBD, "foam:0.05"), ([-6.2, 78, 3], [12.4, 8, 4], _DBD, "foam:0.1"), *[([s * 5.9 - 0.8, 76, -4], [1.6, 10, 8], _DBD, "foam:0.1") for s in (1, -1)]]),
    "hair": ([0, 84, 2], "head", []),
    "beard": ([0, 77.6, -5], "head", [([-6, 72.4, -8.6], [12, 5.4, 7], _DBD, "foam:0.15"), ([-5, 70, -8.8], [10, 4, 5.4], _DBD, "foam:0.2"), *[([s * 2.9 - 3.2, 75.9, -9.4], [6.4, 2.6, 2.6], _DBD, "foam:0.12", [0, 0, s * -17]) for s in (1, -1)]]),
    **{k: v for i, (x, n, w) in enumerate(_DSTR) for k, v in _god_strand(f"b{i}", "beard", x, 73.5, -8.2 + 0.22 * abs(x) - 0.5 * (i % 2), n, w, 2.6, 1).items()},
    **{k: v for i, (x, z, n) in enumerate(_DHAIR) for k, v in _god_strand(f"h{i}", "hair", x, 84, z, n, 4.6, 2.2, 0).items()},
    "crown": ([0, 87, 0], "head", [
        *_round("y", (0, 0), 15.4, 86, 3, _DGO, "gold"), ([-1.8, 86, -8.8], [3.6, 3.6, 1.8], ("7ff6ff", "ffffff", "2aa8d8"), "god_eye", [0, 0, 45]),
        *[c for a, h in _DSPK for c in (_god_spike(a, 0, h * 0.6, 3.6), _god_spike(a, h * 0.5, h * 0.55, 2.1))]]),
    **{f"arm_{n}": ([s * 13.4, 69, 0], "chest", [*[([s * 14.4 - 4.7, 63.2, -4.7], [9.4, 9.4, 9.4], _DSK, "skin:0.2,0.3", r) for r in ([0, 0, s * 20], [45, 0, s * 20], [0, 0, s * 65], [0, 45, s * 20])], ([s * 15 - 3.9, 51.4, -3.9], [7.8, 15, 7.8], _DSK, "skin:0.3,0.5"), ([s * 15 - 3.5, 55, -5.2], [7, 8.4, 4], _DSK, "skin:0.35,0.45")]) for n, s in _DSI},
    **{f"fore_{n}": ([s * 15, 52, 0], f"arm_{n}", [([s * 15 - 3.8, 44, -3.9], [7.6, 9.4, 7.8], _DSK, "skin:0.5,0.65"), ([s * 15 - 3.1, 36, -3.1], [6.2, 9, 6.2], _DSK, "skin:0.65,0.8"), ([s * 15 - 3.9, 36.6, -3.9], [7.8, 5, 7.8], _DGO, "gold")]) for n, s in _DSI},
    **{f"hand_{n}": ([s * 15, 36, 0], f"fore_{n}", [([s * 15 - 2.6, 30.4, -3.2], [5.2, 6, 6.4], _DSK, "skin:0.8,0.9"), *[([s * 15 - 2.9 + (0 if s > 0 else 0.9), 27.2, -3.2 + 1.65 * i], [4.9, 3.6, 1.45], _DSK, "skin:0.9,1") for i in range(4)],
                                                    ([s * 15 - (3.8 if s > 0 else -1.6), 29.4, -4.2], [2.2, 4.6, 2.4], _DSK, "skin:0.9,1", [24, 0, 0])]) for n, s in _DSI},
    "trident": ([-15, 29.4, 0], "hand_r", _god_trident(-15, -8.6, 0)),
}
MOBS["sea_trident"] = {"shaft": ([0, 0, 0], None, _god_trident(0, 0, 0))}  # its butt at the origin, its prongs up
MOB_ANIMS["sea_trident"] = {}


def _god_mat(r):
    """The matrix of a keyframe's rotation in the game's space (x mirrored)."""
    a = [_axis_rot(ax, d) for ax, d in (((1, 0, 0), -r[0]), ((0, 1, 0), -r[1]), ((0, 0, 1), r[2]))]
    mul = lambda p, q: [[sum(p[i][k] * q[k][j] for k in range(3)) for j in range(3)] for i in range(3)]
    return mul(a[2], mul(a[1], a[0]))


_god_at = lambda v, t: v(t) if callable(v) else v


def _god_hold(pose, up, bones=("spine", "chest", "arm_r", "fore_r", "hand_r")):
    """Turns the trident in his hand so that it points along {up} (model axes) whatever the arm does: its rotation for each moment."""
    def at(t):
        m = [[1, 0, 0], [0, 1, 0], [0, 0, 1]]
        for b in bones:
            r = _god_mat(_god_at(pose.get(b, [0, 0, 0]), t))
            m = [[sum(m[i][k] * r[k][j] for k in range(3)) for j in range(3)] for i in range(3)]
        x, y, z = _god_at(up, t)
        n = math.sqrt(x * x + y * y + z * z)
        d = [sum(m[k][i] * v for k, v in enumerate((-x / n, y / n, z / n))) for i in range(3)]  # into the hand's frame, x mirrored
        ax = (d[2], 0, -d[0])  # y × d
        s = math.hypot(ax[0], ax[2])
        q = _axis_rot((ax[0] / s, 0, ax[2] / s), math.degrees(math.atan2(s, d[1]))) if s > 1e-6 else [[1, 0, 0], [0, 1, 0], [0, 0, 1]]
        return [-math.degrees(math.atan2(q[2][1], q[2][2])), math.degrees(math.asin(max(-1, min(1, q[2][0])))), math.degrees(math.atan2(q[1][0], q[0][0]))]
    return at


def _god_pose(length, n=24, up=(0, 1, 0), **pose):
    """An animation of his upper body; the beard always hangs down, and the trident points along {up}."""
    pose.setdefault("neck", [0, 0, 0])
    down = lambda t: [-0.86 * sum(_god_at(pose.get(b, [0, 0, 0]), t)[0] for b in ("spine", "chest", "neck", "head")), 0, 0]
    turn = {b: {"rotation": (lambda t, v=v: _god_at(v, t))} for b, v in pose.items()}
    turn["head"]["scale"] = lambda t: [1.18] * 3  # the face is what one looks at
    return _anim(length, {**turn, "beard": {"rotation": down}, "hair": {"rotation": lambda t: [0.6 * v for v in down(t)]}, "trident": {"rotation": _god_hold(pose, up)}}, n)


def _god_legs(length, hip, knee, foot, drop, back, skirt, n=16):
    """His legs by hip, knee and foot (degrees forwards for left and right), the body {drop} pixels down and {back}."""
    out = {"body": {"position": lambda t: [0, -drop(t), back(t)]}, "skirt0": {"rotation": lambda t: [skirt(t), 0, 0]}, "skirt1": {"rotation": lambda t: [-0.96 * min(0, skirt(t) + 6), 0, 0]}}
    for i, (s, _) in enumerate(_DSI):
        out[f"thigh_{s}"] = {"rotation": lambda t, i=i: [-hip(t, i), 0, 0]}
        out[f"shin_{s}"] = {"rotation": lambda t, i=i: [-knee(t, i), 0, 0]}
        out[f"foot_{s}"] = {"rotation": lambda t, i=i: [-foot(t, i), 0, 0]}
    return _anim(length, out, n)


_DR = _URAMP
_DARM = {"arm_l": [-26, 0, -27], "fore_l": [-58, 0, 6], "hand_l": [4, 0, 0]}  # the left arm along the arm of the throne
_DREST = {"arm_r": [-34, 0, 24], "fore_r": [-50, 0, -10], "hand_r": [0, 0, 0]}  # the right holds the trident upright
MOB_ANIMS["sea_god"] = {
    # the legs, whatever the rest of him does
    "sit": _god_legs(4.0, lambda t, i: 90 if i else 87, lambda t, i: -88 if i else -92, lambda t, i: -2 if i else 5, lambda t: 19.4, lambda t: 20, lambda t: -84),
    "stand": _god_legs(4.0, lambda t, i: 7 if i else -5, lambda t, i: -4 if i else -6, lambda t, i: -3 if i else 11, lambda t: 0.4 + 0.3 * _b(t, 4), lambda t: 0, lambda t: 3 * _s(t, 4)),
    "walk": _god_legs(2.4, lambda t, i: 4 + 24 * _s(t, 2.4, 0.5 * i), lambda t, i: -6 - 34 * max(0, _s(t, 2.4, 0.5 * i + 0.22)), lambda t, i: 4 + 12 * _s(t, 2.4, 0.5 * i + 0.3), lambda t: 0.8 + 0.8 * _s(t, 1.2, 0.3), lambda t: 0, lambda t: -14 + 9 * _s(t, 1.2), 24),
    # beard, hair and cape in the current; always
    "flow": _anim(6.0, {**{f"b{i}_{j}": {"rotation": lambda t, i=i, j=j: [(1.4 + 1.6 * j) * _s(t, 6, 0.09 * i - 0.13 * j) - 1.5 * j, 0, 0.4 * (3 - i) + (1.2 + 1.8 * j) * _s(t, 3, 0.16 * i - 0.14 * j)]} for i in range(7) for j in range(_DLINK)},
                        **{f"h{i}_{j}": {"rotation": lambda t, i=i, j=j: [(9 if j == 0 else 4) + (2 + 2.2 * j) * _s(t, 6, 0.11 * i - 0.12 * j), 0, (i - 3) * (-3.4 if j == 0 else -1.6) + (1.6 + 1.6 * j) * _s(t, 3, 0.19 * i - 0.13 * j)]} for i in range(7) for j in range(_DLINK)},
                        **{f"cape{i}_{j}": {"rotation": lambda t, i=i, j=j: [(7 if j == 0 else 3) + (1.6 + 1.6 * j) * _s(t, 6, 0.12 * i - 0.12 * j), 0, 1.5 * _s(t, 6, 0.2 * i)]} for i in range(4) for j in range(3)}}, n=24),
    # asleep, his chin on his chest: nothing moves but his breath, once in a while
    "sleep": _god_pose(10.0, n=24, spine=lambda t: [5 - 3 * _b(t, 10), 0, 0], chest=lambda t: [6 - 4 * _b(t, 10), 0, 0], neck=[13, 0, 0], head=lambda t: [15 + 2 * _b(t, 10), 0, 5], arm_l=[-32, 0, -27], fore_l=[-56, 0, 6], hand_l=[0, 0, 0], **{**_DREST, "arm_r": [-44, 0, 22]}),
    # awake: sits or stands there and looks at one
    "misc.idle": _god_pose(5.0, n=24, spine=lambda t: [-1.5 * _b(t, 5), 0, 0], chest=lambda t: [-2 * _b(t, 5), 0, 0], head=lambda t: [2 + 1.5 * _s(t, 5), 0, 3 * _bump(t, 3.4, 0.7)], **_DARM, **_DREST),
    # wakes (SeaGod.WAKES): raises his head slowly, then sits up
    "wake": _god_pose(4.0, n=40, spine=lambda t: [5 * (1 - _DR(t, 1.6, 3)) - 5 * _bump(t, 3.2, 0.6), 0, 0], chest=lambda t: [6 * (1 - _DR(t, 1.6, 3)) - 7 * _bump(t, 3.2, 0.6), 0, 0], neck=lambda t: [13 * (1 - _DR(t, 0.4, 2.2)), 0, 0], head=lambda t: [15 * (1 - _DR(t, 0.4, 2.4)) - 9 * _bump(t, 3.1, 0.8), 0, 5 * (1 - _DR(t, 0.4, 1.4))],
                      arm_l=lambda t: [-32 + 6 * _DR(t, 2, 3), 0, -27], fore_l=lambda t: [-56 - 2 * _DR(t, 2, 3), 0, 6], hand_l=[0, 0, 0], **{**_DREST, "arm_r": lambda t: [-44 + 10 * _DR(t, 2, 3), 0, 24 - 2 * (1 - _DR(t, 2, 3))]}),
    # aims: the arm far back, the trident level over his shoulder (SeaGod.AIMS)
    "aim": _god_pose(2.2, n=32, up=lambda t: [-0.35 + 0.35 * _DR(t, 0, 0.7), 1 - 0.86 * _DR(t, 0.1, 0.9), -1.2 * _DR(t, 0.1, 0.9)], spine=lambda t: [-6 * _DR(t, 0.2, 1), 14 * _DR(t, 0.2, 1), 0], chest=lambda t: [-8 * _DR(t, 0.2, 1), 22 * _DR(t, 0.2, 1), 0], head=lambda t: [10 * _DR(t, 0.2, 1), -34 * _DR(t, 0.2, 1), 0],
                     arm_r=lambda t: [-34 + 12 * _DR(t, 0, 1), 0, 24 + 74 * _DR(t, 0, 1)], fore_r=lambda t: [-50 - 52 * _DR(t, 0, 1), 0, -10 + 10 * _DR(t, 0, 1)], hand_r=[0, 0, 0], arm_l=lambda t: [-26 - 48 * _DR(t, 0.3, 1.1), 0, -27 + 10 * _DR(t, 0.3, 1.1)], fore_l=lambda t: [-58 + 44 * _DR(t, 0.3, 1.1), 0, 6], hand_l=[4, 0, 0]),
    # lets go: the whole body snaps forward and stays there a moment
    "throw": _god_pose(1.2, n=30, up=[0, 0.1, -1], spine=lambda t: [-6 + 20 * _DR(t, 0, 0.18) - 12 * _DR(t, 0.6, 1.2), 14 - 32 * _DR(t, 0, 0.18) + 18 * _DR(t, 0.6, 1.2), 0], chest=lambda t: [-8 + 20 * _DR(t, 0, 0.16) - 12 * _DR(t, 0.6, 1.2), 22 - 50 * _DR(t, 0, 0.16) + 28 * _DR(t, 0.6, 1.2), 0], head=lambda t: [10 - 24 * _DR(t, 0, 0.16) + 14 * _DR(t, 0.6, 1.2), -34 + 60 * _DR(t, 0, 0.16) - 26 * _DR(t, 0.6, 1.2), 0],
                       arm_r=lambda t: [-22 - 78 * _DR(t, 0, 0.16) + 66 * _DR(t, 0.6, 1.2), 0, 98 - 84 * _DR(t, 0, 0.16) + 10 * _DR(t, 0.6, 1.2)], fore_r=lambda t: [-102 + 88 * _DR(t, 0.02, 0.18) - 36 * _DR(t, 0.6, 1.2), 0, -10 * _DR(t, 0.6, 1.2)], hand_r=[0, 0, 0],
                       arm_l=lambda t: [-74 + 74 * _DR(t, 0, 0.2) - 26 * _DR(t, 0.6, 1.2), 0, -17 - 14 * _DR(t, 0, 0.2) + 4 * _DR(t, 0.6, 1.2)], fore_l=lambda t: [-14 - 44 * _DR(t, 0.5, 1.2), 0, 6], hand_l=[4, 0, 0]),
    # both hands lift the trident and ram its butt into the floor (SeaGod.STRIKES)
    "quake": _god_pose(3.0, n=48, up=[0, 1, 0], spine=lambda t: [-9 * _DR(t, 0.2, 1.2) + 24 * _DR(t, 1.35, 1.5) - 15 * _DR(t, 2.3, 3), 0, 0], chest=lambda t: [-11 * _DR(t, 0.2, 1.2) + 22 * _DR(t, 1.35, 1.5) - 11 * _DR(t, 2.3, 3), 10 * _DR(t, 0.2, 1) - 10 * _DR(t, 2.3, 3), 0], head=lambda t: [-12 * _DR(t, 0.2, 1.2) + 2 * _DR(t, 1.35, 1.5) + 10 * _DR(t, 2.3, 3), 0, 0],
                       arm_r=lambda t: [-34 - 74 * _DR(t, 0.1, 1.1) + 62 * _DR(t, 1.35, 1.5) + 12 * _DR(t, 2.3, 3), 0, 24 - 14 * _DR(t, 0.1, 1.1) + 14 * _DR(t, 2.3, 3)], fore_r=lambda t: [-50 - 14 * _DR(t, 0.1, 1.1) + 30 * _DR(t, 1.35, 1.5) - 16 * _DR(t, 2.3, 3), 0, -10], hand_r=[0, 0, 0],
                       arm_l=lambda t: [-26 - 70 * _DR(t, 0.2, 1.1) + 46 * _DR(t, 1.35, 1.5) + 24 * _DR(t, 2.3, 3), 0, -27 + 54 * _DR(t, 0.2, 1.1) - 54 * _DR(t, 2.3, 3)], fore_l=lambda t: [-58 - 6 * _DR(t, 0.2, 1.1) + 24 * _DR(t, 1.35, 1.5) - 18 * _DR(t, 2.3, 3), 0, 6], hand_l=[4, 0, 0]),
    # calls his team: the left hand raised, open
    "call": _god_pose(3.0, n=36, spine=lambda t: [-5 * _bump(t, 1.4, 1.4), 0, 0], chest=lambda t: [-8 * _bump(t, 1.4, 1.4), 0, 0], head=lambda t: [-14 * _bump(t, 1.4, 1.4), 0, 0], arm_l=lambda t: [-26 - 40 * _bump(t, 1.4, 1.4), 0, -27 - 96 * _bump(t, 1.4, 1.4)], fore_l=lambda t: [-58 + 34 * _bump(t, 1.4, 1.4), 0, 6], hand_l=[4, 0, 0], **_DREST),
    # sweeps whoever is too close away with his left hand (SeaGod.SWEEPS)
    "swat": _god_pose(1.4, n=28, spine=lambda t: [6 * _bump(t, 0.6, 0.6), -20 * _DR(t, 0, 0.4) + 52 * _DR(t, 0.45, 0.7) - 32 * _DR(t, 0.9, 1.4), 0], chest=lambda t: [8 * _bump(t, 0.6, 0.6), -18 * _DR(t, 0, 0.4) + 44 * _DR(t, 0.45, 0.7) - 26 * _DR(t, 0.9, 1.4), 0], head=lambda t: [8 * _bump(t, 0.6, 0.6), 30 * _DR(t, 0, 0.4) - 60 * _DR(t, 0.45, 0.7) + 30 * _DR(t, 0.9, 1.4), 0],
                      arm_l=lambda t: [-26 - 18 * _DR(t, 0, 0.4) + 18 * _DR(t, 0.9, 1.4), 0, -27 - 50 * _DR(t, 0, 0.4) + 66 * _DR(t, 0.45, 0.7) - 16 * _DR(t, 0.9, 1.4)], fore_l=lambda t: [-58 + 44 * _DR(t, 0, 0.4) - 44 * _DR(t, 0.9, 1.4), 0, 6], hand_l=[4, 0, 0], **_DREST),
    # struck by his own trident: thrown back, a hand on the wound
    "struck": _god_pose(2.4, n=32, spine=lambda t: [-24 * _bump(t, 0.25, 0.5) + 12 * _bump(t, 1.2, 1), 0, 6 * _bump(t, 0.4, 0.7)], chest=lambda t: [-20 * _bump(t, 0.25, 0.5) + 14 * _bump(t, 1.2, 1), 10 * _bump(t, 0.4, 0.7), 0], head=lambda t: [-22 * _bump(t, 0.3, 0.5) + 18 * _bump(t, 1.2, 1), 0, 8 * _bump(t, 0.6, 1)],
                        arm_l=lambda t: [-26 - 30 * _bump(t, 1, 1.2), 0, -27 + 34 * _bump(t, 1, 1.2)], fore_l=lambda t: [-58 - 50 * _bump(t, 1, 1.2), 0, 6 + 20 * _bump(t, 1, 1.2)], hand_l=[4, 0, 0], arm_r=lambda t: [-34 + 20 * _bump(t, 0.3, 0.6), 0, 24 + 34 * _bump(t, 0.3, 0.6)], fore_r=[-50, 0, -10], hand_r=[0, 0, 0]),
    # it is over: he reaches for his crown, holds it out, and looks at one (SeaGod.YIELDS)
    "yield": _god_pose(6.0, n=48, spine=lambda t: [10 * _bump(t, 3.6, 2.2), 0, 0], chest=lambda t: [10 * _bump(t, 3.6, 2.2), 0, 0], head=lambda t: [12 * _bump(t, 1, 1) + 10 * _bump(t, 3.8, 2), 0, 6 * _bump(t, 4.4, 1.2)],
                       arm_l=lambda t: [-26 - 122 * _bump(t, 1.2, 1.2) - 40 * _bump(t, 3.4, 1.6), 0, -27 + 20 * _bump(t, 1.2, 1.2)], fore_l=lambda t: [-58 - 34 * _bump(t, 1.2, 1.2) + 34 * _bump(t, 3.4, 1.6), 0, 6 + 10 * _bump(t, 1.2, 1.2)], hand_l=[4, 0, 0], **_DREST),
}
MOB_BOUNDS.update({"sea_god": (40, 14), "sea_trident": (30, 10)})


# The six of the winter camp on Triton (docs/planeten/triton-winterlager.md, Teil 13zz14): people, 30 pixels tall, all on the same bones so that they share their animations; what tells
# them apart is build, colours and one thing each of them always has on. "_dim" has their eyes shut.
CREW_MOBS = ("crew_jana", "crew_aurel", "crew_ines", "crew_kofi", "crew_noor", "crew_pavel")
_shades = lambda c, d=0.32: (c, _mix(c, "ffffff", d), _mix(c, "10141c", 0.42))


def _person(skin, suit, trim, extras, wide=0.0, deep=0.0, boots="2c2a30"):
    """Bones of one of them. {suit}, {trim}: colours of overalls and collar; {extras}: more cubes by bone; {wide}, {deep}: pixels more across and through."""
    sk, su, tr, bo = _shades(skin, 0.18), _shades(suit), _shades(trim), _shades(boots, 0.2)
    w, d = 8 + wide, 4.4 + deep
    out = {
        "body": ([0, 12, 0], None, [([-w / 2, 12, -d / 2], [w, 11, d], su, "suit"), ([-w / 2 - 0.25, 12.2, -d / 2 - 0.25], [w + 0.5, 1.6, d + 0.5], tr, "belt"), ([-2.6, 14.5, d / 2 - 0.2], [5.2, 6.4, 1.8], tr, "pack")]),
        "head": ([0, 23.2, 0], "body", [([-1.6, 22.4, -1.6], [3.2, 1.8, 3.2], sk, "skin"), ([-4, 23.4, -4], [8, 8, 8], sk, "face")]),
    }
    for n, q in _DSI:
        x, a, g = q * (w / 2 + 1.5), 3 + wide * 0.2, q * 2.05
        out[f"arm_{n}"] = ([x, 22, 0], "body", [([x - a / 2, 16.4, -1.9], [a, 6.4, 3.8], su, "sleeve"), ([x - a / 2 - 0.2, 21.4, -2.1], [a + 0.4, 1.6, 4.2], tr, "cloth")])
        out[f"fore_{n}"] = ([x, 16.8, 0], f"arm_{n}", [([x - a / 2 + 0.1, 11.8, -1.8], [a - 0.2, 5.2, 3.6], su, "sleeve"), ([x - a / 2 + 0.3, 10, -1.5], [a - 0.6, 2.2, 3], sk, "skin")])
        out[f"thigh_{n}"] = ([g, 12.2, 0], "body", [([g - 1.95, 6.2, -2], [3.9, 6.4, 4], su, "leg")])
        out[f"shin_{n}"] = ([g, 6.6, 0], f"thigh_{n}", [([g - 1.85, 1.8, -1.9], [3.7, 5, 3.8], su, "leg"), ([g - 2, 0, -2.7], [4, 2.6, 4.8], bo, "boot")])
    for bone, cubes in extras.items():
        out[bone] = (*out[bone][:2], out[bone][2] + cubes)
    return out


def _hairdo(col, cap=2.0, back=5.0, side=3.0, fringe=1.2):
    """Hair over the head: how far it comes down at the back, the sides and the front."""
    h, top = _shades(col, 0.22), 31.4
    return [([-4.4, top - cap, -4.3], [8.8, cap + 0.5, 8.6], h, "hair"), ([-4.35, top - back, 2.2], [8.7, back, 2.2], h, "hair"), ([-4.4, top - fringe - 1, -4.45], [8.8, fringe + 1, 1.2], h, "hair"),
            *[([q * 4.05 - 0.45, top - side, -2.4], [0.9, side, 5], h, "hair") for q in (1, -1)]]


_LED, _LAMPY, _STEEL = ("5ff0c0", "d8fff0", "2a9a78"), ("ffe9a8", "fffbe8", "d8a850"), _shades("9aa4b0")
MOBS.update({
    # the pilot: ponytail, goggles pushed up, a red scarf
    "crew_jana": _person("e0ac86", "4a6078", "8a5a36", {
        "head": _hairdo("7a4e28", 2, 5.5, 4, 1.4) + [([-1, 26.4, 4.3], [2, 3.4, 2], _shades("7a4e28"), "hair", [-24, 0, 0]), ([-0.9, 22.6, 5.3], [1.8, 4.4, 1.6], _shades("7a4e28"), "hair", [-8, 0, 0]),
                                                    ([-4.6, 29.8, -4.7], [9.2, 1, 9.4], _shades("3a2c22"), "cloth"), *[([q * 2 - 1.5, 29.2, -5.4], [3, 2, 1], _shades("c08a3a"), "glass") for q in (1, -1)]],
        "body": [([-3.4, 21.6, -3], [6.8, 2.2, 6], _shades("b83a30"), "cloth"), ([1.2, 17, -2.9], [1.8, 5, 0.8], _shades("b83a30"), "cloth"), ([-3, 19.6, -2.45], [2, 1, 1], _LED, "led")]}),
    # the doctor: grey, a beard, glasses, a long white coat
    "crew_aurel": _person("c98f6a", "5a7a74", "e8ecec", {
        "head": _hairdo("9a9a9a", 1.6, 4.4, 3.4, 0.4) + [([-3.6, 22.8, -4.6], [7.2, 3.2, 2.4], _shades("a8a8a6"), "hair"), *[([q * 2 - 1.5, 27, -5.02], [3, 2, 1], _STEEL, "glasses") for q in (1, -1)], ([-0.5, 28, -4.5], [1, 0.5, 0.5], _STEEL, "cloth")],
        "body": [([-4.3, 8.2, 0.9], [8.6, 14.4, 1.8], _shades("eef2f2", 0.5), "coat"), *[([q * 3.2 - 1.3, 8.2, -2.6], [2.6, 14.4, 4], _shades("eef2f2", 0.5), "coat") for q in (1, -1)], ([-3.4, 18.8, -2.9], [2, 1, 1], _LED, "led")],
        "arm_l": [([3.9, 16.2, -2.05], [3.2, 6.8, 4.1], _shades("eef2f2", 0.5), "coat")], "arm_r": [([-7.1, 16.2, -2.05], [3.2, 6.8, 4.1], _shades("eef2f2", 0.5), "coat")],
        "fore_l": [([4, 12.4, -1.95], [3, 4.6, 3.9], _shades("eef2f2", 0.5), "coat")], "fore_r": [([-7, 12.4, -1.95], [3, 4.6, 3.9], _shades("eef2f2", 0.5), "coat")]}),
    # the geologist: a woollen cap with a lamp on it, orange overalls, a hammer in her belt
    "crew_ines": _person("b97a52", "d0702a", "3c3e46", {
        "head": _hairdo("241a18", 1.4, 8, 5, 0.8) + [([-4.7, 29.1, -4.7], [9.4, 3.4, 9.4], _shades("2f8a86"), "knit"), ([-5, 28.6, -5], [10, 1.6, 10], _shades("d8d4c4"), "knit"), ([-1.3, 29.2, -6.2], [2.6, 2.4, 1.4], _STEEL, "cloth"), ([-0.9, 29.6, -6.6], [1.8, 1.6, 0.6], _LAMPY, "led")],
        "body": [([4, 8.6, -0.8], [0.9, 5, 0.9], _shades("7a5230"), "cloth"), ([3.7, 12.8, -2.2], [1.5, 1.4, 3.6], _STEEL, "cloth"), ([-4.1, 17.4, -2.35], [8.2, 1.1, 4.9], _shades("e8e4b0"), "cloth")]}),
    # the mechanic: the tallest and broadest, bald, a short beard, a belt full of tools
    "crew_kofi": _person("6a4430", "3c5a8c", "c89030", {
        "head": [([-3.7, 22.9, -4.35], [7.4, 2.7, 2], _shades("1c1614"), "hair"), *[([q * 4 - 0.4, 24, -2.6], [0.8, 3.6, 2], _shades("1c1614"), "hair") for q in (1, -1)]],
        "body": [([-3.4, 13.4, -3.1], [6.8, 7.6, 1], _shades("3c5a8c"), "bib"), *[([q * 2.6 - 0.8, 20, -2.95], [1.6, 3.4, 5.9], _shades("c89030"), "cloth") for q in (1, -1)],
                 *[([x, 9.8, -3], [1.6, 3.2, 1.2], _shades("7a5230"), "cloth") for x in (-4.4, -2.2, 2.8)], ([3.2, 11.8, -3.2], [0.8, 3, 0.8], _STEEL, "cloth"), ([-0.8, 18.6, -3.4], [2, 1, 1], _LED, "led")]}, 1.6, 0.8),
    # the radio operator: a cloud of dark curls, big headphones round her neck
    "crew_noor": _person("a8714c", "3a8f8c", "2a2c3a", {
        "head": [c for q in (1, -1) for c in (([q * 3.3 - 2.2, 26, -2], [4.4, 5.6, 6.6], _shades("2a1c1c", 0.2), "curl"),)] + [([-4.6, 29.4, -4.6], [9.2, 3.8, 8.8], _shades("2a1c1c", 0.2), "curl"), ([-3, 31.6, -2.6], [6, 2.2, 6], _shades("2a1c1c", 0.2), "curl"), ([-4, 25, 2.6], [8, 6.4, 3], _shades("2a1c1c", 0.2), "curl")],
        "body": [([-3.7, 21.8, 1.6], [7.4, 1.6, 1.6], _shades("2c2e36"), "cloth"), *[([q * 3.4 - 1.1, 20.8, -2.9], [2.2, 3, 5], _shades("e8e8e8"), "cloth") for q in (1, -1)], *[([q * 4.2 - 0.5, 21.6, -1.4], [1, 1, 2], _LED, "led") for q in (1, -1)],
                 ([-2.6, 14, -2.7], [5.2, 3.4, 0.9], _shades("327c7a"), "cloth")]}),
    # the cook: stout, a red moustache, an apron over his suit, a little white cap
    "crew_pavel": _person("e6b898", "6a6e78", "f0ece0", {
        "head": _hairdo("a8481e", 0.6, 4.6, 3.6, 0) + [([-2.7, 25.3, -4.9], [5.4, 1.4, 1.4], _shades("a8481e"), "hair"), *[([q * 2.9 - 0.6, 24.5, -4.8], [1.2, 1.4, 1.2], _shades("a8481e"), "hair") for q in (1, -1)], ([-4.6, 30.8, -4.4], [9.2, 2.6, 8.8], _shades("f4f2ea", 0.6), "cloth")],
        "body": [([-3.8, 12.4, -3.9], [7.6, 6.8, 2.6], _shades("f0ece0", 0.6), "apron"), ([-4, 6.6, -3.2], [8, 6.4, 1], _shades("f0ece0", 0.6), "apron"), ([-2.6, 18.8, -3.2], [5.2, 3.6, 1], _shades("f0ece0", 0.6), "apron"), ([1.4, 20.4, -3.5], [2, 1, 1], _LED, "led")]}, 1.2, 1.2),
})


def _pose(length, n=24, **parts):
    """Rotations by bone (a list, or a function of the time); names ending in _p move the bone."""
    out = {}
    for b, v in parts.items():
        bone, ch = (b[:-2], "position") if b.endswith("_p") else (b, "rotation")
        out.setdefault(bone, {})[ch] = lambda t, v=v: _god_at(v, t)
    return _anim(length, out, n)


_toward = lambda a, b, k: [p + (q - p) * k for p, q in zip(a, b)]
_FOLD = {"arm_l": [-34, 0, 14], "arm_r": [-34, 0, -14], "fore_l": [-88, 62, 0], "fore_r": [-80, -66, 0], "head": [12, 0, 0]}  # arms crossed on the chest
for _who in CREW_MOBS:
    MOB_BOUNDS[_who] = (3, 1)
    MOB_ANIMS[_who] = {
        "misc.idle": _pose(6.0, 36, body=lambda t: [0, 0, 0.8 * _s(t, 6)], body_p=lambda t: [0.3 * _s(t, 6), 0, 0], head=lambda t: [2 * _s(t, 3) + 8 * _bump(t, 4.6, 0.5), 16 * _bump(t, 2, 0.9), 0], arm_l=lambda t: [2 * _s(t, 3), 0, -4 - 1.5 * _b(t, 3)], arm_r=lambda t: [-2 * _s(t, 3) - 30 * _bump(t, 4.8, 0.6), 0, 4 + 1.5 * _b(t, 3)],
                           fore_l=[-8, 0, 0], fore_r=lambda t: [-8 - 70 * _bump(t, 4.8, 0.6), 0, 0]),
        "move.walk": _pose(0.95, 20, body=lambda t: [3, 5 * _s(t, 0.95), 0], body_p=lambda t: [0, 0.4 * _b(t, 0.475), 0], head=lambda t: [-2, -5 * _s(t, 0.95), 0], thigh_l=lambda t: [-30 * _s(t, 0.95), 0, 0], thigh_r=lambda t: [30 * _s(t, 0.95), 0, 0],
                           shin_l=lambda t: [42 * max(0, _s(t, 0.95, 0.3)), 0, 0], shin_r=lambda t: [42 * max(0, _s(t, 0.95, 0.8)), 0, 0], arm_l=lambda t: [26 * _s(t, 0.95), 0, -4], arm_r=lambda t: [-26 * _s(t, 0.95), 0, 4], fore_l=[-18, 0, 0], fore_r=[-18, 0, 0]),
        "work": _pose(3.0, 30, body=[7, 0, 0], head=lambda t: [14 + 3 * _s(t, 3), 7 * _s(t, 3), 0], arm_l=lambda t: [-42 + 8 * _s(t, 1), 0, 6], arm_r=lambda t: [-44 + 9 * _s(t, 1, 0.4), 0, -6], fore_l=lambda t: [-38 + 10 * _s(t, 1, 0.2), 0, 10], fore_r=lambda t: [-36 + 12 * _s(t, 1, 0.7), 0, -10]),
        "sit": _pose(6.0, 36, body_p=[0, -2.4, 0], head=lambda t: [6 - 14 * _bump(t, 3, 0.8), 14 * _s(t, 6), 0], thigh_l=[-86, 0, -4], thigh_r=[-86, 0, 4], shin_l=[84, 0, 0], shin_r=[84, 0, 0], arm_l=[-34, 0, 4], fore_l=[-44, 0, 16], arm_r=lambda t: [-34 - 22 * _bump(t, 3, 0.8), 0, -4], fore_r=lambda t: [-44 - 62 * _bump(t, 3, 0.8), 0, -16 - 8 * _bump(t, 3, 0.8)]),
        "sleep": _pose(5.0, 20, body=lambda t: [-90, 0, 0], body_p=lambda t: [0, -0.6 + 0.25 * _b(t, 5), 0], head=[6, 14, 0], arm_l=[-6, 0, -3], arm_r=[-14, 0, 4], fore_r=[-74, -62, 0], fore_l=[-4, 0, 0], thigh_l=[0, 0, -2], thigh_r=[-3, 0, 3], shin_r=[6, 0, 0]),
        "frozen": _pose(4.0, 4, **_FOLD),
        "wake": _pose(5.0, 60, head=lambda t: _toward(_FOLD["head"], [0, 0, 0], _DR(t, 0.6, 1.6))[:1] + [22 * _s(t, 1.6) * _bump(t, 2.6, 1), 0], arm_l=lambda t: _toward(_toward(_FOLD["arm_l"], [-6, 0, -58], _DR(t, 1, 2.4)), [0, 0, -4], _DR(t, 3.4, 4.6)), arm_r=lambda t: _toward(_toward(_FOLD["arm_r"], [-6, 0, 58], _DR(t, 1, 2.4)), [0, 0, 4], _DR(t, 3.4, 4.6)),
                      fore_l=lambda t: _toward(_toward(_FOLD["fore_l"], [-64, 0, 0], _DR(t, 1, 2.4)), [-8, 0, 0], _DR(t, 3.4, 4.6)), fore_r=lambda t: _toward(_toward(_FOLD["fore_r"], [-64, 0, 0], _DR(t, 1, 2.4)), [-8, 0, 0], _DR(t, 3.4, 4.6)), body=lambda t: [5 * _bump(t, 1, 0.9) - 9 * _bump(t, 2.8, 0.9), 0, 0]),
        "talk": _pose(2.2, 26, head=lambda t: [7 * _bump(t, 0.5, 0.3) + 6 * _bump(t, 1.4, 0.3), 5 * _s(t, 2.2), 0], arm_r=lambda t: [-34 * _bump(t, 1.1, 1.1), 0, 14 * _bump(t, 1.1, 1.1)], fore_r=lambda t: [-46 * _bump(t, 1.1, 1.1) + 12 * _s(t, 0.7) * _bump(t, 1.1, 1), 0, 0]),
    }


def _paint_crew(detail, f, sides, t, g, glow, rnd, base, hi, lo, eyes):
    """Cloth with folds, seams and pockets, skin, hair in strands, faces. {eyes} collects the pixels that are lids when they sleep."""
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    if detail == "led":
        for r in f.values():
            for x, y in cells(r):
                glow(x, y, hi if (x + y) % 3 else base)
        return True
    for fn, r in f.items():
        x0, y0, x1, y1 = r
        for x, y in cells(r):
            u, v = (x - x0) / max(1, x1 - x0), (y - y0) / max(1, y1 - y0)
            k = 0.78 if fn == "top" else 0.1 if fn == "bottom" else 0.66 - 0.3 * v
            k += 0.05 * (rnd.random() - 0.5)
            if detail in ("hair", "knit"):
                k += 0.16 * math.sin(x * (1.9 if detail == "hair" else 3.14)) + (0.12 * math.sin(y * 2.1) if detail == "knit" else 0)
            elif detail == "curl":
                k += 0.22 * math.sin(x * 1.3 + 2 * math.sin(y * 0.9)) * math.cos(y * 1.2 + x * 0.4)
            elif detail in ("suit", "sleeve", "leg", "coat", "apron", "cloth"):
                k += 0.1 * math.sin(math.pi * u) - 0.05 + 0.05 * math.sin(x * 0.7 + y * 0.45)  # folds
            c = _mix(lo, base, 2 * k) if k < 0.5 else _mix(base, hi, min(1, 2 * k - 1))
            t.px(x, y, _mix(c, lo, 0.35) if fn not in ("top", "bottom") and x in (x0, x1) and detail != "face" else c)
    x0, y0, x1, y1 = f["front"]
    if detail == "suit":
        m = (x0 + x1) // 2
        t.rect(m, y0, m, y1, lo).rect(m + 1, y0, m + 1, y1, hi)
        for px in (x0 + 2, x1 - 6):
            t.rect(px, y0 + 6, px + 4, y0 + 6, lo).rect(px, y0 + 7, px + 4, y0 + 7, hi)
    elif detail == "belt":
        t.rect((x0 + x1) // 2 - 1, y0, (x0 + x1) // 2 + 2, y1, "d0d4d8")
    elif detail == "pack":
        bx0, by0, bx1, by1 = f["back"]
        t.frame(bx0 + 1, by0 + 1, bx1 - 1, by1 - 1, lo).rect(bx0 + 3, by0 + 4, bx1 - 3, by0 + 4, hi).rect(bx0 + 3, by0 + 7, bx1 - 3, by0 + 7, hi)
    elif detail == "glass":
        t.rect(x0 + 1, y0 + 1, x1 - 1, y1 - 1, "5a90b8").rect(x0 + 1, y0 + 1, x0 + 2, y0 + 1, "e8f8ff")
    elif detail == "glasses":  # only the rims
        for x, y in cells(f["front"]):
            if x not in (x0, x1) and y not in (y0, y1):
                t.im.putpixel((x, y), (0, 0, 0, 0))
        for n in ("back", "top", "bottom"):
            for x, y in cells(f[n]):
                t.im.putpixel((x, y), (0, 0, 0, 0))
    elif detail == "face":  # every feature and its mirror image
        both = lambda x, y, c: t.px(x0 + x, y0 + y, c).px(x1 - x, y0 + y, c)
        lid, brow = _mix(lo, base, 0.55), _mix(lo, "20140e", 0.5)
        for x in range(3, 6):
            for y in (7, 8):
                both(x, y, "2c2420" if x == 4 else "f4f2ee")
                for e in (x0 + x, x1 - x):
                    eyes[(e, y0 + y)] = lid if y == 7 else _mix(lo, "20140e", 0.45)
        for x in range(2, 6):
            both(x, 5, brow)
        both(7, 8, _mix(base, lo, 0.25))
        both(7, 9, _mix(base, lo, 0.4))
        both(2, 10, _mix(base, "e06050", 0.25))
        both(6, 12, _mix(lo, "803030", 0.4))
        both(7, 12, _mix(lo, "803030", 0.55))
    elif detail == "bib":
        t.frame(x0 + 1, y0 + 1, x1 - 1, y1 - 1, hi).rect(x0 + 4, y0 + 7, x1 - 4, y0 + 7, lo)
    elif detail == "boot":
        for r in sides:
            t.rect(r[0], r[3], r[2], r[3], "0c0c10")
    return True



# The water spirits of Triton (docs/planeten/triton-kreaturen.md, Teil 13zz15): a catfish of which one only sees the barbels, a tortoise with a garden on its back (its shell are the blocks
# of a ship, mob/TritonMob.Akupara), a fat old man of the water with a rack of cups, a snake that wears one's own face. Painted on what GeckoLib shows of a cube (sizes rounded down).
TRITON_MOBS = ("namazu", "akupara", "vodyanoy", "ilomba")
_NZ, _NZB, _NZL, _NZE = _shades("4a4450", 0.3), _shades("c9b4b8", 0.4), _shades("7a5a66", 0.3), ("ffd24a", "fff3b8", "b07a18")
_AK, _AKN, _AKM = _shades("6e7a62", 0.3), _shades("d8cfa8", 0.3), _shades("5a8a4a", 0.3)
_VO, _VOB, _VOG, _VOS, _VOW, _VOC = _shades("5f8a5a", 0.3), _shades("c6cf9a", 0.35), _shades("3f7a3a", 0.35), _shades("c8a860", 0.3), _shades("6a4a30", 0.25), _shades("f0f2f4", 0.6)
_IL, _ILD, _ILB = _shades("a8cfe6", 0.5), _shades("3a5a86", 0.3), _shades("e6f2fa", 0.5)
_DSIX = (("l", 1), ("r", -1))


def _barbel(n, s):
    """One of the two long barbels: five links standing up from the lip."""
    out, x, z = {}, s * 8.5, -13
    for j in range(5):
        w = 2 - 0.25 * j
        out[f"barb_{n}{j}"] = ([x, 8 + 5 * j, z], "head" if j == 0 else f"barb_{n}{j - 1}", [([x - w / 2, 8 + 5 * j, z - w / 2], [w, 5.4, w], _NZ, "barb" + str(j))])
    return out


def _spirit_links(path, thick, first=0):
    """Pieces of the snake's body along a path of (x, y, z), each lying from one point to the next and running into it."""
    out = []
    for i, ((x0, y0, z0), (x1, y1, z1)) in enumerate(zip(path, path[1:])):
        w, n = thick(i) if callable(thick) else thick, math.hypot(x1 - x0, z1 - z0)
        out.append(([(x0 + x1) / 2 - w / 2, (y0 + y1) / 2 - w / 2, (z0 + z1) / 2 - n / 2 - 0.22 * w], [w, w * 0.95, n + 0.44 * w], _ILD if (i + first) % 4 == 0 else _IL, "scale", [0, math.degrees(math.atan2(-(x1 - x0), -(z1 - z0))), 0]))
    return out


def _spirit_ring(y, r, thick, n=14, shift=0.0):
    """A ring of the snake's body lying at height y, climbing a little as it goes round."""
    return _spirit_links([(r * math.cos(2 * math.pi * (i + shift) / n), y + thick / 2 + 1.6 * i / n, r * math.sin(2 * math.pi * (i + shift) / n)) for i in range(n + 1)], thick)


MOBS.update({
    "namazu": {
        "body": ([0, 5, 2], None, [([-8.5, 1, 0], [17, 9, 9], _NZ, "wet"), ([-7, 0, 0], [14, 2, 9], _NZB, "belly"), ([-7, 9.6, 0], [14, 1.4, 8], _NZ, "wet")]),
        "head": ([0, 5, 1], "body", [([-11, 2, -13], [22, 7, 14], _NZ, "wet"), ([-9, 8, -11], [18, 3, 12], _NZ, "wet"), ([-12, 3.4, -9], [24, 4, 9], _NZ, "wet"), ([-11.4, 3.6, -14.2], [22.8, 2.4, 3], _NZL, "lip"),
                                     *[([s * 8.6 - 1.5, 9, -9.6], [3, 3, 3], _NZ, "wet") for _, s in _DSIX], *[([s * 9.2 - 1, 10, -10], [2, 2, 2], _NZE, "eye") for _, s in _DSIX]]),
        "jaw": ([0, 3, -1], "head", [([-10.5, 0, -13.6], [21, 3.4, 13], _NZB, "belly"), ([-11, 1.6, -14], [22, 2, 3], _NZL, "lip"), *[([x, -2.6, -11], [1, 3, 1], _NZ, "barb1") for x in (-5, 4)]]),
        **_barbel("l", 1), **_barbel("r", -1),
        **{f"fin_{n}": ([s * 9, 3, 3], "body", [([min(s * 9, s * 20), 2.6, 0], [11, 1, 8], _NZL, "fin:" + ("l" if s > 0 else "r"), [0, s * -14, 0])]) for n, s in _DSIX},
        "seg1": ([0, 5, 9], "body", [([-6.5, 1.4, 8.4], [13, 8, 9], _NZ, "wet"), ([-5.5, 0.6, 8.4], [11, 2, 9], _NZB, "belly"), ([-0.6, 9, 9.4], [1, 5, 7], _NZL, "fin:u")]),
        "seg2": ([0, 5, 17], "seg1", [([-4.6, 2, 16.6], [9, 7, 9], _NZ, "wet")]),
        "seg3": ([0, 5, 25], "seg2", [([-3, 2.4, 24.6], [6, 6, 8], _NZ, "wet")]),
        "tail": ([0, 5, 32], "seg3", [([-0.5, -2, 31.4], [1, 14, 10], _NZL, "fin:t")]),
    },
    "akupara": {
        "body": ([0, 8, 0], None, [([-14, 6.6, -17], [28, 3, 34], _AKN, "belly")]),
        "neck": ([0, 10, -16], "body", [([-4, 7, -24], [8, 7, 9], _AK, "wrinkle"), ([-3.4, 13.4, -23], [7, 1, 6], _AKM, "moss")]),
        "neck1": ([0, 11, -23], "neck", [([-3.4, 8, -30], [7, 6, 8], _AK, "wrinkle")]),
        "head": ([0, 12, -29], "neck1", [([-4.4, 8.4, -38], [9, 7, 10], _AK, "wrinkle"), ([-3.4, 14.8, -36], [7, 2, 7], _AK, "wrinkle"), ([-3, 8.8, -41], [6, 5, 4], _AKN, "beak"), *[([s * 4.4 - 1, 11, -36.4], [2, 3, 3], ("ffcf70", "fff2c4", "a8722a"), "eye") for _, s in _DSIX],
                                          *[([s * 4.6 - 1.5, 13.6, -37], [3, 1, 4], _AK, "wrinkle") for _, s in _DSIX], ([-2.4, 16.2, -34], [5, 1, 5], _AKM, "moss")]),
        "jaw": ([0, 9, -30], "head", [([-3.4, 6.8, -39.6], [7, 2, 9], _AK, "wrinkle"), *[([x, 3.4 - 0.5 * abs(x), -37 + abs(x)], [1, 4, 1], _AKM, "moss") for x in (-2, 0, 2)]]),
        **{f"leg_{a}{n}": ([s * 13, 10, z], "body", [([s * 13 - 4.5, 3, z - 4.5], [9, 8, 9], _AK, "wrinkle"), ([s * 13 - 5, 0, z - 5.4], [10, 4, 10], _AK, "wrinkle"), *[([s * 13 - 4 + 3 * i, 0, z - 6.6], [2, 2, 2], _AKN, "beak") for i in range(3)]]) for a, z in (("f", -12), ("b", 12)) for n, s in _DSIX},
        "tail": ([0, 9, 17], "body", [([-2, 7, 16.4], [4, 3, 6], _AK, "wrinkle"), ([-1, 7.4, 22], [2, 2, 5], _AK, "wrinkle")]),
    },
    "vodyanoy": {
        "body": ([0, 6, 0], None, [([-11, 5, -8], [22, 13, 16], _VO, "wet"), ([-9, 3, -9], [18, 16, 18], _VO, "wet"), ([-12, 7, -6], [24, 9, 12], _VO, "wet"), ([-7, 4.4, -10.4], [14, 12, 3], _VOB, "belly"),
                                    *[([s * 8.4 - 3, 6, -9.8], [6, 11, 3], _VOW, "cloth", [0, s * 10, 0]) for _, s in _DSIX]]),
        "head": ([0, 18, -1], "body", [([-9, 18, -10.4], [18, 7, 16], _VO, "wet"), ([-7, 24, -7], [14, 2, 11], _VO, "wet"), ([-9.4, 18.4, -11.4], [19, 1, 6], _VOB, "belly"), *[([s * 5.6 - 2.5, 24, -10], [5, 5, 6], _VO, "wet") for _, s in _DSIX],
                                         *[([s * 5.6 - 2, 25, -10.6], [4, 3, 1], _NZE, "slit") for _, s in _DSIX]]),
        "hat": ([0, 28, 0], "head", [([-8, 27.4, -4], [16, 1, 14], _VOS, "straw", [-10, 0, 0]), ([-5, 28, -1], [10, 3, 9], _VOS, "straw", [-10, 0, 0]), ([-2.4, 30.6, 1], [5, 2, 5], _VOS, "straw", [-10, 0, 0])]),
        "jaw": ([0, 19, 2], "head", [([-8.6, 15.6, -11.2], [17, 3, 15], _VOB, "belly")]),
        **{f"beard{i}_{j}": ([-6.4 + 3.2 * i, 16.4 - 5 * j, -11.4], "jaw" if j == 0 else f"beard{i}_0", [([-8 + 3.2 * i, 11 - 5 * j + 0.5 * abs(i - 2), -12.6 - 0.5 * (i % 2)], [3, 6, 2], _VOG, "weed" + (":end" if j else ""))]) for i in range(5) for j in range(2)},
        **{f"arm_{n}": ([s * 11, 15, -1], "body", [([s * 12.6 - 2, 7, -3], [4, 9, 4], _VO, "wet")]) for n, s in _DSIX},
        **{f"fore_{n}": ([s * 12.6, 8, -1], f"arm_{n}", [([s * 12.6 - 1.5, 1, -2.6], [3, 8, 3], _VO, "wet"), *[([s * 12.6 - 2.5 + 2 * i, -1, -3.6 + 0.6 * abs(i - 1)], [1, 3, 3], _VOB, "belly") for i in range(3)]]) for n, s in _DSIX},
        **{f"leg_{n}": ([s * 6, 5, 0], "body", [([s * 6 - 2.5, 1, -2.5], [5, 5, 5], _VO, "wet"), ([s * 6.6 - 4, 0, -8], [8, 1, 9], _VO, "web", [0, s * -14, 0])]) for n, s in _DSIX},
        "rack": ([0, 10, 9], "body", [*[([s * 8 - 0.5, 5, 9], [1, 20, 1], _VOW, "wood") for _, s in _DSIX], *[([-9, y, 8.6], [18, 1, 6], _VOW, "wood") for y in (8, 15, 22)], ([-8, 24.4, 9], [16, 1, 1], _VOW, "wood")]),
        **{f"c{i + 1}": ([-5.4 + 5.4 * (i % 3), 9 + 7 * (i // 3), 11.6], "rack", [([-7.4 + 5.4 * (i % 3), 9 + 7 * (i // 3), 9.8], [4, 4, 4], _VOC, "cup"), ([-7.9 + 5.4 * (i % 3), 12.8 + 7 * (i // 3), 9.3], [5, 1, 5], _VOC, "lid"), ([-5.9 + 5.4 * (i % 3), 13.6 + 7 * (i // 3), 11.3], [1, 1, 1], ("d8a838", "ffe08a", "8a6018"), "lid")]) for i in range(6)},
    },
    "ilomba": {
        "body": ([0, 0, 0], None, _spirit_ring(0, 11.5, 7, 16)),
        "coil1": ([0, 6, 0], "body", _spirit_ring(6, 9, 6.6, 14, 0.5)),
        "coil2": ([0, 12, 0], "coil1", _spirit_ring(12, 6, 6, 11)),
        "tail": ([10, 3, 8], "body", _spirit_links([(9, 3.4, 7), (15, 2.8, 12), (21, 2.2, 14), (27, 1.7, 13), (32, 1.3, 9), (35, 1, 4)], lambda i: 6 - 0.95 * i, 2)),
        "neck": ([0, 17, 1], "coil2", [([-4, 15, -3], [8, 11, 8], _IL, "scale"), ([-2.6, 15, -3.8], [5, 11, 2], _ILB, "plate")]),
        "neck1": ([0, 25, 1], "neck", [([-3.6, 24, -3.4], [7, 11, 7], _IL, "scale"), ([-2.4, 24, -4.2], [5, 11, 2], _ILB, "plate"), ([-9, 29, -1.6], [18, 5, 4], _ILD, "scale"), *[([s * 9.4 - 2, 17, -1.4], [4, 14, 4], _ILD, "scale", [0, 0, s * 5]) for _, s in _DSIX]]),
        "neck2": ([0, 34, 0], "neck1", [([-2.4, 33, -2.6], [5, 5, 5], _IL, "scale")]),
        "face": ([0, 45.5, 0], "neck2", []),
        "snake": ([0, 37, 0], "neck2", [([-4.4, 37, -8], [9, 5, 12], _IL, "scale"), ([-3.4, 41, -6], [7, 2, 9], _ILD, "scale"), *[([s * 3.6 - 1.5, 40, -6.4], [3, 2, 3], ("ff5a4a", "ffd0b0", "8a1a1a"), "eye") for _, s in _DSIX]]),
        "jaw": ([0, 37.6, 2], "snake", [([-3.6, 35.4, -7.4], [7, 2, 10], _ILB, "plate"), *[([s * 2.4 - 0.5, 35, -7], [1, 3, 1], _ILB, "plate") for _, s in _DSIX]]),
    },
})
MOB_BOUNDS.update({"namazu": (14, 2), "akupara": (18, 4), "vodyanoy": (4, 1.2), "ilomba": (5, 1.8)})
_wig = lambda amp, f: {f"barb_{n}{j}": (lambda t, j=j, s=s: [amp * (0.5 + 0.35 * j) * _s(t, f, -0.13 * j + (0.2 if s > 0 else 0)), 0, s * (2 + 1.6 * j) + amp * 0.5 * _s(t, f * 1.5, -0.1 * j)]) for n, s in _DSIX for j in range(5)}
MOB_ANIMS["namazu"] = {
    "buried": _pose(6.0, 36, **_wig(4, 6)),
    "twitch": _pose(0.8, 32, **_wig(17, 0.4)),
    "calm": _pose(8.0, 24, **{f"barb_{n}{j}": (lambda t, j=j, s=s: [(-34 if j < 3 else -6) + _s(t, 8, 0.1 * j), 0, s * 8]) for n, s in _DSIX for j in range(5)}),
    "misc.idle": _pose(4.0, 32, jaw=lambda t: [7 * _b(t, 4), 0, 0], fin_l=lambda t: [0, 0, 8 * _s(t, 4)], fin_r=lambda t: [0, 0, -8 * _s(t, 4)], seg1=lambda t: [0, 5 * _s(t, 4), 0], seg2=lambda t: [0, 7 * _s(t, 4, -0.12), 0], seg3=lambda t: [0, 9 * _s(t, 4, -0.24), 0], tail=lambda t: [0, 14 * _s(t, 4, -0.36), 0],
                       **{f"barb_{n}{j}": (lambda t, j=j, s=s: [(-52 if j == 0 else 10) + 4 * _s(t, 4, 0.1 * j), 0, s * (14 if j == 0 else 5)]) for n, s in _DSIX for j in range(5)}),
    "thrash": _pose(1.6, 48, body=lambda t: [-13 * _bump(t, 0.35, 0.35) + 9 * _bump(t, 0.85, 0.2), 0, 7 * _s(t, 1.6)], body_p=lambda t: [0, 5 * _bump(t, 0.4, 0.4), 0], jaw=lambda t: [30 * _bump(t, 0.5, 0.4), 0, 0], seg1=lambda t: [-12 * _bump(t, 0.4, 0.4) + 10 * _bump(t, 0.9, 0.2), 16 * _s(t, 0.8), 0],
                    seg2=lambda t: [-18 * _bump(t, 0.45, 0.4) + 14 * _bump(t, 0.92, 0.2), 20 * _s(t, 0.8, -0.1), 0], seg3=lambda t: [-22 * _bump(t, 0.5, 0.4) + 18 * _bump(t, 0.94, 0.2), 24 * _s(t, 0.8, -0.2), 0], tail=lambda t: [-20 * _bump(t, 0.55, 0.4), 30 * _s(t, 0.8, -0.3), 0], fin_l=lambda t: [0, 0, 30 * _s(t, 0.4)], fin_r=lambda t: [0, 0, -30 * _s(t, 0.4)], **_wig(24, 0.8)),
}
_plod = lambda t, ph: 17 * _s(t, 5, ph)
MOB_ANIMS["akupara"] = {
    "misc.idle": _pose(10.0, 40, neck=lambda t: [2 * _s(t, 10), 6 * _s(t, 10, 0.1), 0], neck1=lambda t: [3 * _s(t, 10, -0.1), 7 * _s(t, 10), 0], head=lambda t: [-3 * _s(t, 10, -0.2), 9 * _s(t, 10, -0.1), 4 * _bump(t, 7, 1.2)], jaw=lambda t: [9 * _bump(t, 3.4, 1) + 2 * _b(t, 5), 0, 0], tail=lambda t: [0, 12 * _s(t, 5), 0]),
    "move.walk": _pose(5.0, 50, neck=lambda t: [3 * _s(t, 2.5), 4 * _s(t, 5), 0], neck1=lambda t: [3 * _s(t, 2.5, -0.15), 0, 0], head=lambda t: [-5 * _s(t, 2.5, -0.2), 0, 0], tail=lambda t: [0, 14 * _s(t, 5), 0],
                       **{f"leg_{a}": (lambda t, ph=ph: [_plod(t, ph), 0, 0]) for a, ph in (("fl", 0), ("br", 0.08), ("fr", 0.5), ("bl", 0.58))}, **{f"leg_{a}_p": (lambda t, ph=ph: [0, 1.8 * max(0, _s(t, 5, ph + 0.25)), 0]) for a, ph in (("fl", 0), ("br", 0.08), ("fr", 0.5), ("bl", 0.58))}),
    "hide": _pose(6.0, 24, neck_p=[0, -1, 13], neck1_p=[0, 0, 5], head_p=[0, 0, 4], head=lambda t: [4 + 1.5 * _s(t, 6), 0, 0], tail=[0, 60, 0]),
}
_CUPS = {f"cups_{n}": _anim(1.0, {f"c{i + 1}": {"scale": lambda t, v=1 if i < n else 0.001: [v, v, v]} for i in range(6)}, 2) for n in range(7)}
_BEARD = lambda f, a: {f"beard{i}_{j}": (lambda t, i=i, j=j: [a * _s(t, f, 0.12 * i - 0.15 * j), 0, a * 0.6 * _s(t, f, 0.2 * i)]) for i in range(5) for j in range(2)}
MOB_ANIMS["vodyanoy"] = {
    "misc.idle": _pose(7.0, 42, body=lambda t: [1.5 * _s(t, 3.5), 0, 0], head=lambda t: [2 * _s(t, 3.5, 0.1), 16 * _bump(t, 2, 0.9) - 14 * _bump(t, 5, 0.8), 6 * _bump(t, 5, 0.8)], jaw=lambda t: [3 * _b(t, 3.5) + 16 * _bump(t, 3.6, 0.35), 0, 0], hat=lambda t: [-9 * _bump(t, 3.7, 0.3), 0, 0], arm_l=lambda t: [-16 + 3 * _s(t, 3.5), 0, -7], arm_r=lambda t: [-16 - 3 * _s(t, 3.5) - 46 * _bump(t, 5, 0.8), 0, 7], fore_l=[-28, 0, 14],
                       fore_r=lambda t: [-28 - 40 * _bump(t, 5, 0.8), 0, -14], **_BEARD(3.5, 4)),
    "move.walk": _pose(0.9, 24, body=lambda t: [6, 6 * _s(t, 0.9), 8 * _s(t, 0.9)], body_p=lambda t: [0, 0.9 * _b(t, 0.45), 0], head=lambda t: [-5, -5 * _s(t, 0.9), -6 * _s(t, 0.9)], hat=lambda t: [3 * _s(t, 0.45), 0, 0], leg_l=lambda t: [-32 * _s(t, 0.9), 0, 0], leg_r=lambda t: [32 * _s(t, 0.9), 0, 0], arm_l=lambda t: [22 * _s(t, 0.9), 0, -14], arm_r=lambda t: [-22 * _s(t, 0.9), 0, 14], fore_l=[-20, 0, 0], fore_r=[-20, 0, 0], rack=lambda t: [2 * _s(t, 0.45, 0.2), 0, 0], **_BEARD(0.9, 9)),
    **_CUPS,
}
_SLITHER = lambda f, k: {"body": lambda t: [0, k * 14 * _s(t, f), 0], "coil1": lambda t: [0, -k * 20 * _s(t, f, 0.1), 2 * _s(t, f)], "coil2": lambda t: [0, k * 24 * _s(t, f, 0.2), -2 * _s(t, f)], "tail": lambda t: [0, 16 * _s(t, f, 0.3), 0]}
MOB_ANIMS["ilomba"] = {
    "misc.idle": _pose(6.0, 36, neck=lambda t: [2 * _s(t, 6), 0, 2.5 * _s(t, 6, 0.2)], neck1=lambda t: [-2 * _s(t, 6, 0.1), 0, -2.5 * _s(t, 6, 0.3)], neck2=lambda t: [1.5 * _s(t, 6, 0.2), 0, 10 * _bump(t, 4.2, 0.7)], tail=lambda t: [0, 8 * _s(t, 6), 0]),  # stands there like somebody waiting, only the head tips a little too far
    "move.walk": _pose(1.6, 32, neck=lambda t: [8, 0, 7 * _s(t, 1.6)], neck1=lambda t: [-4, 0, -9 * _s(t, 1.6, 0.12)], neck2=lambda t: [-3, 0, 5 * _s(t, 1.6, 0.2)], **_SLITHER(1.6, 1)),
    "bite": _pose(0.7, 24, neck=lambda t: [-22 * _bump(t, 0.15, 0.15) + 46 * _bump(t, 0.38, 0.16), 0, 0], neck1=lambda t: [-18 * _bump(t, 0.15, 0.15) + 30 * _bump(t, 0.38, 0.16), 0, 0], neck2=lambda t: [20 * _bump(t, 0.15, 0.15) - 34 * _bump(t, 0.38, 0.16), 0, 0], jaw=lambda t: [44 * _bump(t, 0.3, 0.2), 0, 0]),
    "worn": _anim(1.0, {"snake": {"scale": lambda t: [0.001] * 3}, "face": {"scale": lambda t: [1.2] * 3, "rotation": lambda t: [0, 180, 0]}}, 2),
    "melted": _anim(1.0, {"snake": {"scale": lambda t: [1] * 3}, "face": {"scale": lambda t: [0.001] * 3}}, 2),
}


# Triton, Neptune's son (docs/planeten/triton-boss.md, Teil 13zz16), drawn 2.5 times its model size, 14 blocks tall: young, beardless, his hair a wave blown back, coral in it, two long
# fishes' tails to stand on, and a triton's trumpet as long as his trunk. The horn stands on its tip before his mouth; animations lay it where he holds it.
TRITON_MOBS += ("triton",)
_TS, _TT, _TBL, _TF, _TH = _shades("e2b8c6", 0.5), _shades("3f7fb0", 0.45), _shades("eed6dc", 0.5), _shades("7fd4e8", 0.5), _shades("bfeaf4", 0.6)
_TC, _TO, _TO2, _TP, _TG = _shades("f07a6a", 0.4), _shades("f0dcc0", 0.5), _shades("d8a878", 0.4), _shades("f0a8a8", 0.5), _shades("a8643c", 0.4)
_TLINE = [(0, 41), (6, 35), (11, 26), (16, 16), (23, 8.6), (32, 6), (40, 8), (45, 15), (45.5, 24), (42, 31)]
_TWIDE = [15, 14, 13, 12, 10.5, 9, 7.5, 6, 5]


def _merman_tail(n, s):
    """One of his tails: nine pieces in a plane that is turned a little to the front, the last with the fluke."""
    out = {f"tail_{n}": ([s * 4, 41, 0], "body", [], [0, s * 26, 0])}
    for i, ((u0, y0), (u1, y1)) in enumerate(zip(_TLINE, _TLINE[1:])):
        a, b, w = (s * (4 + u0), y0), (s * (4 + u1), y1), _TWIDE[i]
        mx, my, ang = (a[0] + b[0]) / 2, (a[1] + b[1]) / 2, math.degrees(math.atan2(b[0] - a[0], b[1] - a[1]))
        ln = math.hypot(b[0] - a[0], b[1] - a[1]) + 0.3 * w
        cubes = [([mx - w / 2, my - ln / 2, -w / 2], [w, ln, w], _TT, "tail", [0, 0, ang]), ([mx - 0.36 * w, my - ln / 2, -w / 2 - 1], [0.72 * w, ln, 2], _TBL, "plate", [0, 0, ang])]
        if i in (1, 3, 5):  # fins along its back
            cubes.append(([mx - 0.5, my - ln / 2, w / 2 - 0.5], [1, ln, 5], _TF, "ear", [0, 0, ang]))
        if i == 8:
            for q, l in ((-62, 17), (-31, 20), (0, 15), (31, 20), (62, 17)):
                t = math.atan2(b[0] - a[0], b[1] - a[1]) + math.radians(q)
                cubes.append(([b[0] + l / 2 * math.sin(t) - 2.5, b[1] + l / 2 * math.cos(t) - l / 2, -0.5], [5, l, 1], _TF, "ray", [0, 0, math.degrees(t)]))
        out[f"tail_{n}{i}"] = ([a[0], a[1], 0], f"tail_{n}" if i == 0 else f"tail_{n}{i - 1}", cubes)
    return out


def _trumpet(x, y, z, length, w, k=10):
    """A triton's trumpet standing on its tip: whorls that grow to the wide, pink mouth on top."""
    out = []
    for i in range(k):
        t0, t1 = (i / k) ** 1.25, ((i + 1) / k) ** 1.25
        d, h, ym = max(2, w * (0.1 + 0.9 * t1)), length * (t1 - t0) * 1.14, y + length * (t0 + t1) / 2
        out += [([x - d / 2, ym - h / 2, z - d / 2], [d, h, d], _TO if i % 2 else _TO2, "shell", [0, 33 * i + r, 0]) for r in (0, 45)]
        out.append(([x - d * 0.56, y + length * t1 - 0.6, z - d * 0.56], [d * 1.12, 1.2, d * 1.12], _TG, "shell", [0, 33 * i + 20, 0]))
    for v, h, up, cols, kind in ((1.36, length * 0.07, 0.99, _TP, "lipshell"), (1.04, 1, 1.05, _shades("8c3a4c", 0.3), "plate")):  # its mouth, eight-sided
        out += [([x - w * v / 2, y + length * up + 0.02 * r, z - w * v * 0.207], [w * v, h, w * v * 0.414], cols, kind, [0, 45 * r, 0]) for r in range(4)]
    return out


def _lock(i, x, y, z=1):
    """One lock of his hair: four pieces that sweep back and up."""
    out = {}
    for j, (ln, w, up) in enumerate(((11, 2.6, 6), (10, 2.4, 20), (9, 2, 36), (8, 1.4, 54))):
        dy, dz = ln * math.sin(math.radians(up)), ln * math.cos(math.radians(up))
        out[f"hair{i}_{j}"] = ([x, y, z], f"hair{i}_{j - 1}" if j else "head", [([x - w / 2, y + dy / 2 - w / 2, z + dz / 2 - ln / 2 - 1], [w, w * 1.2, ln + 2], _TH, "hair", [-up, 0, 0])])
        y, z = y + dy, z + dz
    return out


MOBS["triton"] = {
    "body": ([0, 42, 0], None, [([-9.5, 37, -6.5], [19, 9, 13], _TT, "tail"), ([-10, 44.6, -7], [20, 3, 14], _TO, "shell"), ([-3, 42.6, -8.4], [6, 6, 2], _TO2, "shell", [0, 0, 45]),
                                *[([x - 2, 31 - 0.35 * abs(x), -9.6 + 0.04 * x * x], [4, 13, 1], _TF, "ray", [0, 0, -2.2 * x]) for x in (-8, -4, 0, 4, 8)]]),
    **_merman_tail("l", 1), **_merman_tail("r", -1),
    "spine": ([0, 47, 0], "body", [([-7, 47, -4.6], [14, 11, 9], _TS, "marble"), *[([q * 3.4 - 3, 47.6 + 3.5 * i, -5.4], [6, 3, 2], _TS, "marble") for q in (1, -1) for i in range(3)]]),
    "chest": ([0, 57, 0], "spine", [([-10.5, 57, -5.6], [21, 14, 11], _TS, "marble"), *[([q * 5.2 - 4.8, 61, -7.4], [9.6, 8, 3], _TS, "marble", [5, 0, q * 3]) for q in (1, -1)], ([-8, 70.4, -4], [16, 4, 8], _TS, "marble"),
                                    *[([q * 7.6 - 4.5, 70.2, -3.6], [9, 3.4, 7], _TS, "marble", [0, 0, q * 18]) for q in (1, -1)], ([-7, 68.6, -7.6], [14, 2, 2], _TO2, "shell", [0, 0, 0]), ([-1.5, 65.6, -8.4], [3, 4, 2], _TP, "lipshell")]),
    "neck": ([0, 73, 0], "chest", [([-3.6, 71, -3.4], [7, 6, 7], _TS, "marble")]),
    "head": ([0, 76, 0], "neck", [([-6, 75.4, -6.4], [12, 12, 12], _TS, "youth"), ([-1, 79.4, -7.6], [2, 3, 2], _TS, "marble"), *[([q * 7.6 - 0.5, 77.4, -2], [1, 9, 8], _TF, "ear", [0, q * -30, q * -14]) for q in (1, -1)],
                                  ([-6.4, 85.6, -6.8], [13, 3, 13], _TH, "hair"), ([-6.6, 79, 1], [13, 9, 6], _TH, "hair"), *[([q * 6.2 - 0.6, 82, -4], [1.2, 6, 6], _TH, "hair") for q in (1, -1)],
                                  # coral, a branch over each temple
                                  *[c for q in (1, -1) for c in (([q * 6 - 1, 86, -5], [2, 8, 2], _TC, "coral", [0, 0, q * -24]), ([q * 9.4 - 0.75, 91.6, -5], [1.5, 6, 1.5], _TC, "coral", [0, 0, q * -52]), ([q * 7.6 - 0.75, 92.6, -5], [1.5, 6, 1.5], _TC, "coral", [0, 0, q * 8]), ([q * 5.4 - 0.5, 88.6, -6.4], [1, 5, 1], _TC, "coral", [28, 0, q * 14]))]]),
    **{k: v for i, x in enumerate((-5.2, -3.5, -1.8, 0, 1.8, 3.5, 5.2)) for k, v in _lock(i, x, 87.4 - 0.12 * x * x).items()},
    **{f"arm_{n}": ([s * 12.4, 68.6, 0], "chest", [*[([s * 13.2 - 4, 63.6, -4], [8, 8, 8], _TS, "marble", r) for r in ([0, 0, s * 20], [45, 0, s * 20])], ([s * 13.8 - 3.2, 52, -3.2], [6.4, 14, 6.4], _TS, "marble")]) for n, s in _DSIX},
    **{f"fore_{n}": ([s * 13.8, 52.6, 0], f"arm_{n}", [([s * 13.8 - 3, 44, -3.2], [6, 9.4, 6.4], _TS, "marble"), ([s * 13.8 - 2.5, 38, -2.6], [5, 7, 5], _TS, "marble"), ([s * 13.8 - 3.4, 39, -3.4], [6.8, 3, 6.8], _TO, "shell"), ([s * 13.8 + s * 3 - 0.5, 41, -1], [1, 9, 6], _TF, "ear", [0, s * -20, 0])]) for n, s in _DSIX},
    **{f"hand_{n}": ([s * 13.8, 38, 0], f"fore_{n}", [([s * 13.8 - 2.4, 32.4, -2.8], [4.8, 6, 5.6], _TS, "marble"), *[([s * 13.8 - 2.4 + (0 if s > 0 else 0.8), 29.6, -2.8 + 1.5 * i], [4, 3.4, 1.3], _TS, "marble") for i in range(4)]]) for n, s in _DSIX},
    "horn": ([0, 79, -8], "neck", _trumpet(0, 79, -8, 42, 19)),
}
MOB_BOUNDS["triton"] = (44, 7)


def _merman(length, n=24, horn=(0, 0, 0), at=(0, 0, 0), **pose):
    """An animation of his upper body with the horn turned by {horn} and carried to {at}."""
    return _pose(length, n, horn=horn, horn_p=at, **pose)


def _merman_tails(length, f, n=24, **more):
    """His tails: f(t, i, s) turns piece i of the tail on side s (1 left, -1 right) by [x, y, z]."""
    return _pose(length, n, **{f"tail_{k}{i}": (lambda t, i=i, s=s: f(t, i, s)) for k, s in _DSIX for i in range(9)}, **more)


_TCARRY = {"arm_r": [-16, 0, 16], "fore_r": [-30, 0, 0], "arm_l": [-6, 0, -9], "fore_l": [-22, 0, 0]}
_TCH, _TCA = [152, 0, 14], [-15, -44, -2]  # the horn at his side, mouth down, in his right hand
_TARMS = {"arm_r": [-86, 0, 8], "fore_r": [-34, 0, -24], "arm_l": [-74, 0, 6], "fore_l": [-44, 0, 26]}  # both hands at the horn before his mouth
_lift = lambda t, a, b, c, d: _DR(t, a, b) * (1 - _DR(t, c, d))
_between = lambda p, q: {k: (lambda k: lambda f: (lambda t: _toward(p[k], q[k], f(t))))(k) for k in p}
_blown = lambda length, f, down, arms=_TARMS, **more: _merman(length, 48, horn=lambda t: _toward(_TCH, down, f(t)), at=lambda t: _toward(_TCA, [0, 0, 0], f(t)), **{**{k: v(f) for k, v in _between(_TCARRY, arms).items()}, **more})
MOB_ANIMS["triton"] = {
    "flow": _pose(5.0, 30, **{f"hair{i}_{j}": (lambda t, i=i, j=j: [(2 + 3 * j) * _s(t, 5, 0.09 * i - 0.16 * j), (1 + 2 * j) * _s(t, 2.5, 0.14 * i - 0.1 * j), 0]) for i in range(7) for j in range(4)}),
    # what his tails do
    "coil": _merman_tails(6.0, lambda t, i, s: [0, 2.2 * _s(t, 6, 0.09 * i + (0.5 if s < 0 else 0)), s * (0.7 + 0.35 * i) * _s(t, 6, -0.08 * i)]),
    "slither": _merman_tails(1.8, lambda t, i, s: [0, 9 * _s(t, 1.8, -0.11 * i + (0.5 if s < 0 else 0)), s * 3.4 * _s(t, 1.8, -0.11 * i)], 30, body_p=lambda t: [0, 1.2 * _b(t, 0.9), 0]),
    "sweeps": _merman_tails(1.5, lambda t, i, s: [0, (7 + 1.4 * i) * (-1.1 * _bump(t, 0.35, 0.35) + 2.2 * _bump(t, 0.75, 0.25)), s * 2 * _bump(t, 0.7, 0.5)], 36, body=lambda t: [0, -30 * _bump(t, 0.35, 0.35) + 58 * _bump(t, 0.78, 0.3), 0]),
    "held": _merman_tails(1.2, lambda t, i, s: [0, (2 + 1.2 * i) * _s(t, 0.6, -0.1 * i + (0.5 if s < 0 else 0)), s * (6 if i < 4 else 2)], 24),
    "leaps": _merman_tails(1.6, lambda t, i, s: [0, 5 * _s(t, 0.8, -0.12 * i), s * (-20 if i in (3, 4, 5) else -14 if i in (6, 7) else 4 if i < 2 else 0)], 24),
    # what the rest of him does
    "misc.idle": _merman(6.0, 36, horn=_TCH, at=_TCA, spine=lambda t: [1.5 * _s(t, 6), 0, 1.2 * _s(t, 6, 0.2)], chest=lambda t: [-1.5 * _b(t, 3), 0, 0], head=lambda t: [2 * _s(t, 6, 0.1), 4 * _s(t, 6), 2 * _s(t, 6, 0.3)], **{**_TCARRY, "arm_l": lambda t: [-6 + 3 * _s(t, 6), 0, -9 - 2 * _b(t, 3)]}),
    "gaze": _merman(8.0, 32, horn=_TCH, at=_TCA, spine=[-4, 0, 0], chest=lambda t: [-7 - 1.5 * _b(t, 4), 0, 0], neck=[-10, 0, 0], head=lambda t: [-20 + 2 * _s(t, 8), 3 * _s(t, 8), 0], **_TCARRY),  # up at his father
    "call": _blown(6.0, lambda t: _lift(t, 0, 0.7, 5.2, 6.0), [124, 0, 0], spine=lambda t: [-8 * _bump(t, 0.7, 0.5) + 20 * _lift(t, 0.8, 1.1, 5.0, 5.7), 0, 0], chest=lambda t: [-10 * _bump(t, 0.7, 0.5) + 16 * _lift(t, 0.8, 1.1, 5.0, 5.7), 0, 0], head=lambda t: [10 * _lift(t, 0.8, 1.1, 5.0, 5.7), 0, 0]),
    "surge": _blown(3.0, lambda t: _lift(t, 0, 0.7, 2.4, 3.0), [38, 0, 0], {"arm_r": [-132, 0, 10], "fore_r": [-30, 0, -22], "arm_l": [-122, 0, -4], "fore_l": [-38, 0, 24]}, spine=lambda t: [-12 * _lift(t, 0.6, 1.1, 2.3, 2.9), 0, 0], chest=lambda t: [-18 * _lift(t, 0.6, 1.1, 2.3, 2.9), 0, 0], head=lambda t: [-8 * _lift(t, 0.6, 1.1, 2.3, 2.9), 0, 0]),
    "puff": _blown(2.0, lambda t: _lift(t, 0, 0.45, 1.5, 2.0), [96, 0, 0], spine=lambda t: [8 * _lift(t, 0.4, 0.6, 1.4, 1.9), 22 * _s(t, 2, 0.1) * _lift(t, 0.4, 0.6, 1.4, 1.9), 0], chest=lambda t: [6 * _lift(t, 0.4, 0.6, 1.4, 1.9), 18 * _s(t, 2, 0.1) * _lift(t, 0.4, 0.6, 1.4, 1.9), 0]),
    "sweep": _merman(1.5, 36, horn=_TCH, at=_TCA, spine=lambda t: [6 * _bump(t, 0.75, 0.5), 16 * _bump(t, 0.35, 0.35) - 22 * _bump(t, 0.8, 0.3), 0], **{**_TCARRY, "arm_l": lambda t: [-6 - 50 * _bump(t, 0.7, 0.6), 0, -9 - 44 * _bump(t, 0.7, 0.6)]}),
    "stuck": _merman(1.6, 32, horn=[150, 0, 26], at=[-22, -46, -6], spine=lambda t: [24 + 7 * _s(t, 0.8), 0, 5 * _s(t, 1.6)], chest=lambda t: [12 + 5 * _s(t, 0.8, 0.1), 0, 0], head=lambda t: [-34 + 6 * _s(t, 0.8, 0.2), 9 * _s(t, 1.6), 0], arm_l=lambda t: [-52 + 8 * _s(t, 0.8), 0, -26], fore_l=[-20, 0, 0], arm_r=lambda t: [-46 + 8 * _s(t, 0.8, 0.1), 0, 22], fore_r=[-26, 0, 0]),
    "plunge": _merman(1.0, 16, horn=[176, 0, 0], at=[0, -8, -12], spine=[16, 0, 0], chest=[14, 0, 0], head=[-24, 0, 0], arm_l=[-88, 0, 10], fore_l=[-24, 0, 26], arm_r=[-88, 0, -10], fore_r=[-24, 0, -26]),
    "yield": _merman(4.0, 32, horn=[-104, 0, 0], at=[0, -13, -52], spine=lambda t: [20 + _s(t, 4), 0, 0], chest=[14, 0, 0], head=lambda t: [-8 + 2 * _s(t, 4), 0, 0], arm_l=[-68, 0, 8], fore_l=[-16, 0, 20], arm_r=[-68, 0, -8], fore_r=[-16, 0, -20]),  # the mouthpiece to whoever beat him
}


def _paint_triton(detail, f, sides, t, g, glow, rnd, base, hi, lo):
    """Wet skin with blotches, pale bellies, wrinkled hide, scales, moss and weed, straw, porcelain with a blue pattern."""
    kind, _, rest = (detail or "").partition(":")
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    if kind == "eye":
        for r in f.values():
            for x, y in cells(r):
                glow(x, y, hi if (x - r[0]) + (y - r[1]) < 2 else base)
        return True
    seed = rnd.random() * 9
    for fn, r in f.items():
        x0, y0, x1, y1 = r
        for x, y in cells(r):
            u, v = (x - x0) / max(1, x1 - x0), (y - y0) / max(1, y1 - y0)
            k = 0.8 if fn == "top" else 0.08 if fn == "bottom" else 0.7 - 0.45 * v
            k += 0.05 * (rnd.random() - 0.5)
            if kind in ("wet", "web"):
                k += 0.2 * math.sin(x * 0.42 + seed + 1.6 * math.sin(y * 0.33)) * math.sin(y * 0.5 + seed) + (0.22 if fn == "top" and rnd.random() < 0.06 else 0)
            elif kind == "marble":
                k = 0.5 + 0.55 * (k - 0.5) + 0.12 * math.sin(math.pi * u) - 0.06 + 0.03 * math.sin(x * 0.4 + 2 * math.sin(y * 0.2 + seed))
            elif kind == "tail":  # large round scales, their edges dark, paler in the middle
                a, b = (x + 3 * (y // 4 % 2)) % 6 - 2.5, y % 4
                k += -0.3 if abs(math.hypot(a, b - 0.5) - 3) < 0.55 else 0.14 * (1 - abs(a) / 3)
            elif kind in ("shell", "lipshell"):
                k += 0.13 * math.sin(y * 1.7 + 0.5 * math.sin(x * 0.5)) + (0.1 * math.sin(x * 1.1 + y * 0.3) if kind == "shell" else 0)
            elif kind == "coral":
                k += 0.34 * (rnd.random() - 0.5)
            elif kind == "hair":
                k += 0.2 * math.sin((x if fn in ("top", "bottom", "front", "back") else y) * 1.7 + 0.8 * math.sin(y * 0.25))
            elif kind in ("ray", "ear"):
                k += -0.25 if (x if kind == "ray" else y) % 4 == 0 else 0.06
            elif kind == "wrinkle":
                k += 0.17 * math.sin(y * 1.25 + 1.3 * math.sin(x * 0.35 + seed)) + 0.07 * math.sin(x * 0.9)
            elif kind == "scale":
                k += -0.22 if (x + 2 * y) % 8 == 0 or (x - 2 * y) % 8 == 0 else 0.1 if (x + 2 * y) % 8 == 2 else 0.02
            elif kind == "plate":
                k += 0.2 if y % 4 == 0 else -0.12 if y % 4 == 3 else 0.05
            elif kind in ("moss", "weed"):
                k += 0.3 * (rnd.random() - 0.5) + (0.14 * math.sin(x * 2.2) if kind == "weed" else 0)
            elif kind == "straw":
                k += 0.18 * math.sin(x * 1.9 + (y * 0.8 if fn == "top" else 0)) + 0.08 * math.sin(y * 2.5)
            elif kind == "wood":
                k += 0.14 * math.sin((y if x1 - x0 > y1 - y0 else x) * 1.6 + seed)
            elif kind in ("belly", "beak"):
                k += 0.1 * math.sin(y * 0.9 + seed)
            c = _mix(lo, base, 2 * max(0, k)) if k < 0.5 else _mix(base, hi, min(1, 2 * k - 1))
            t.px(x, y, _mix(c, lo, 0.35) if fn not in ("top", "bottom") and x in (x0, x1) and x1 - x0 > 3 else c)
        if kind == "fin":  # rays, a frayed edge away from the body
            for x, y in cells(r):
                a = {"l": (x - x0) / max(1, x1 - x0), "r": (x1 - x) / max(1, x1 - x0)}.get(rest)
                if rest in ("l", "r"):
                    if fn == "bottom":
                        a = 1 - a if rest == "l" else a
                        a = (x - x0) / max(1, x1 - x0) if rest == "l" else (x1 - x) / max(1, x1 - x0)
                    ray = (y - y0) % 4 == 0
                    if fn in ("top", "bottom") and a > 0.72 + 0.2 * math.sin((y - y0) * 1.1):
                        t.im.putpixel((x, y), (0, 0, 0, 0))
                        continue
                elif rest == "u":
                    ray = (x - x0) % 3 == 0
                    if fn in ("left", "right") and (y - y0) < 3 + 3 * math.sin((x - x0) * 0.9):
                        t.im.putpixel((x, y), (0, 0, 0, 0))
                        continue
                else:  # the tail: forked
                    b = (x - x0) / max(1, x1 - x0) if fn == "left" else (x1 - x) / max(1, x1 - x0)
                    b, h = 1 - b, abs((y - y0) / max(1, y1 - y0) - 0.5) * 2
                    ray = (y - y0) % 4 == 0
                    if fn in ("left", "right") and (h > 0.35 + 0.75 * b or b > 0.62 + 0.4 * h):
                        t.im.putpixel((x, y), (0, 0, 0, 0))
                        continue
                if ray:
                    t.px(x, y, lo)
    if kind == "fin":  # thin as paper: nothing round its edges
        for fn in ("front", "back", "left", "right") if rest in ("l", "r") else ("front", "back", "top", "bottom"):
            for x, y in cells(f[fn]):
                t.im.putpixel((x, y), (0, 0, 0, 0))
    if kind in ("ray", "ear"):  # fins: thin as paper, frayed at the end
        for fn in ("left", "right", "top", "bottom") if kind == "ray" else ("front", "back", "top", "bottom"):
            for x, y in cells(f[fn]):
                t.im.putpixel((x, y), (0, 0, 0, 0))
        for fn in ("front", "back") if kind == "ray" else ("left", "right"):
            r = f[fn]
            for x, y in cells(r):
                away = y - r[1] if kind == "ray" else (r[2] - x if fn == "left" else x - r[0])
                if away < 2.5 + 2.5 * math.sin((x if kind == "ray" else y) * 1.57 + 1.2):
                    t.im.putpixel((x, y), (0, 0, 0, 0))
    if kind == "tail":  # points of light, as things of the deep have them
        for r in sides:
            for x, y in cells(r):
                if y % 8 == 2 and (x + 3 * (y // 4 % 2)) % 12 == 2:
                    glow(x, y, "bff6ff")
    x0, y0, x1, y1 = f["front"]
    if kind == "youth":  # his face: every feature and its mirror image
        both = lambda x, y, c: t.px(x0 + x, y0 + y, c).px(x1 - x, y0 + y, c)
        for x in range(3, 10):
            both(x, 8, _mix(lo, "20141c", 0.45) if x > 3 else _mix(base, lo, 0.6))  # brows
        for x in range(4, 9):
            for y in range(10, 14):
                if (x, y) in ((4, 10), (8, 13), (4, 13)):
                    continue
                both(x, y, _mix(lo, "20141c", 0.5) if y == 10 else "f6fbff")
        for x in (6, 7):
            for y in (11, 12, 13):
                both(x, y, "2a8fc0" if y > 11 else "1a5a88")
                for e in (x0 + x, x1 - x):
                    glow(e, y0 + y, "5fd8ff" if y > 11 else "2f9fd8")
        for y in (13, 14, 15):
            both(11, y, _mix(base, lo, 0.22 if y < 15 else 0.45))
        for x in (3, 4, 5):
            both(x, 16, _mix(base, "f08090", 0.3))
        for x in range(8, 12):
            both(x, 19, _mix(lo, "8a3040", 0.45))
        both(8, 18, _mix(base, lo, 0.3))
        for x in range(9, 12):
            both(x, 20, _mix(base, "f0a0a0", 0.35))
    if kind == "barb0" or kind.startswith("barb") and kind != "barb":
        tip = int(kind[4:] or 0)
        if tip == 4:
            for r in sides:
                for x, y in cells(r):
                    if y < r[1] + 4:
                        glow(x, y, "ffd24a")
    elif kind == "slit":
        for x, y in cells(f["front"]):
            glow(x, y, "1c1408" if abs(x - (x0 + x1) / 2) < 1 and y0 < y < y1 else hi if y == y0 else base)
    elif kind == "lip":
        t.rect(x0, y1, x1, y1, "1c1218")
    elif kind == "cup":
        for r in sides:
            for x, y in cells(r):
                if y - r[1] in (1, 5) or (x - r[0]) % 4 == 1 and 2 <= y - r[1] <= 4:
                    t.px(x, y, "3a62b8")
    elif kind == "lid":
        for r in sides:
            t.rect(r[0], r[3], r[2], r[3], "3a62b8" if base != "d8a838" else lo)
    elif kind == "weed" and rest == "end":
        for n in ("front", "back", "left", "right"):
            r = f[n]
            for x in range(r[0], r[2] + 1):
                for y in range(r[3] - (3 * x + 1) % 5, r[3] + 1):
                    t.im.putpixel((x, y), (0, 0, 0, 0))
    elif kind == "scale":
        for r in sides[:2]:  # frost glitters
            for x, y in cells(r):
                if rnd.random() < 0.015:
                    glow(x, y, "ffffff")
    elif kind == "web":
        r = f["top"]
        for x in range(r[0], r[2] + 1, 5):
            t.rect(x, r[1], x, r[3], hi)
    return True


def _paint_god(detail, f, sides, t, g, glow, rnd, base, hi, lo, veins):
    """Stone of the deep with veins, foam, ice, gold, cloth with a hem of foam. {veins} collects the pixels that light up when he moves: how far out along his limbs each is, 0..1."""
    cells = lambda r: ((x, y) for y in range(r[1], r[3] + 1) for x in range(r[0], r[2] + 1))
    kind, _, rest = (detail or "").partition(":")
    if kind in ("skin", "face"):
        a, b = (float(v) for v in rest.split(",")) if rest else (0, 0)
        for fn, r in f.items():
            x0, y0, x1, y1 = r
            for x, y in cells(r):
                u, v = (x - x0) / max(1, x1 - x0), (y - y0) / max(1, y1 - y0)
                k = 0.75 if fn == "top" else 0.05 if fn == "bottom" else 0.62 - 0.5 * v
                k += 0.16 * math.sin(math.pi * u) - 0.1 + 0.07 * math.sin(x * 0.31 + 2 * math.sin(y * 0.13)) + 0.05 * (rnd.random() - 0.5)  # round, and like worn stone
                t.px(x, y, _mix(lo, base, 2 * k) if k < 0.5 else _mix(base, hi, 2 * k - 1))
            if fn in ("top", "bottom") or x1 - x0 < 5 or a == b:
                continue
            if y1 - y0 > 14:
                t.rect(x0, y0, x1, y0, _mix(hi, base, 0.35))
            for _ in range(max(1, (x1 - x0) // 9)):  # veins run down each side
                x = rnd.randint(x0 + 1, x1 - 1)
                for y in range(y0, y1 + 1):
                    if rnd.random() < 0.36:
                        x = min(x1, max(x0, x + rnd.choice((-1, 1))))
                    t.px(x, y, _mix(base, "1c5a74", 0.6))
                    veins[(x, y)] = a + (b - a) * (y - y0) / max(1, y1 - y0)
        if kind == "face":
            x0, y0, x1, y1 = f["front"]
            for s in (0.22, 0.78):  # deep sockets
                cx = x0 + s * (x1 - x0)
                for x, y in cells(f["front"]):
                    d = math.hypot((x - cx) / 4.4, (y - y0 - 12) / 3.6)
                    if d < 1.25:
                        t.px(x, y, _mix("0c1c26", lo, max(0, d - 0.4)))
        return True
    if kind == "foam":
        phase, end = float(rest.split(":")[0]), rest.endswith("end")
        for fn, r in f.items():
            x0, y0, x1, y1 = r
            tone = [rnd.random() for _ in range(x0, x1 + 1)]
            for x, y in cells(r):
                v, w = tone[x - x0], (y - y0) / max(1, y1 - y0)
                c = _mix(lo, base, 2 * v) if v < 0.5 else _mix(base, hi, 2 * v - 1)
                c = _mix(c, hi, 0.25) if (x * 3 + y) % 11 == 0 else c
                t.px(x, y, _mix(c, lo, 0.55 if fn == "bottom" else 0.18 * w))
                if v > 0.86 and fn in ("front", "back"):
                    veins[(x, y)] = phase + 0.18 * w
                    if end and w > 0.55:
                        glow(x, y, "a6f4f4")
            if end and fn not in ("top", "bottom"):
                for x in range(x0, x1 + 1):
                    for y in range(y1 - int((y1 - y0) * 0.55 * rnd.random()), y1 + 1):
                        t.im.putpixel((x, y), (0, 0, 0, 0))
                        g.im.putpixel((x, y), (0, 0, 0, 0))
                        veins.pop((x, y), None)
        return True
    if kind in ("cloth", "hem"):
        for fn, r in f.items():
            x0, y0, x1, y1 = r
            for x, y in cells(r):
                fold = math.sin(x * 0.55 + 0.7 * math.sin(y * 0.09)) + 0.5 * math.sin(x * 1.3 + y * 0.03)
                c = _mix(base, hi, 0.5 * fold) if fold > 0 else _mix(base, lo, -0.7 * fold)
                left = y1 - y
                if kind == "hem" and fn not in ("top", "bottom") and left < 7:  # waves of foam and a line of gold
                    crest = 2.5 + 1.6 * math.sin(x * 0.8)
                    c = "e8fbf8" if abs(left - crest) < 0.9 else _mix("6fd0dc", base, 0.4) if left < crest else _DGO[0] if left == 6 else c
                t.px(x, y, c)
        return True
    if kind in ("gold", "shell"):
        for fn, r in f.items():
            x0, y0, x1, y1 = r
            for x, y in cells(r):
                c = _mix(hi, base, (y - y0) / max(1, y1 - y0) * 1.4) if fn != "bottom" else lo
                if kind == "shell" and abs(((math.atan2(x - (x0 + x1) / 2, y1 + 2 - y) * 6) % 1.6) - 0.8) < 0.2:
                    c = lo
                t.px(x, y, _mix(lo, "000000", 0.2) if x in (x0, x1) and fn in ("front", "back") or y == y1 else hi if y == y0 else _mix(c, lo, 0.35) if (x + 2 * y) % 7 == 0 else c)
        return True
    if kind == "god_eye":
        for r in f.values():
            for x, y in cells(r):
                glow(x, y, hi if abs(x - (r[0] + r[2]) / 2) < 1 else base)
        return True
    if kind == "spike":
        for fn, r in f.items():
            x0, y0, x1, y1 = r
            for x, y in cells(r):
                v = (y - y0) / max(1, y1 - y0)
                c = _mix(hi, base, 1.2 * v) if x - x0 < (x1 - x0) * 0.55 else _mix(base, lo, 0.4 + 0.6 * v)
                if x in (x0, x1) or y - y0 < 3:
                    glow(x, y, "d8ffff" if (x + y) % 3 else "8ff0ff")  # its edges catch the light
                else:
                    t.px(x, y, c)
        return True
    if kind in ("shaft", "prong"):
        for fn, r in f.items():
            x0, y0, x1, y1 = r
            for x, y in cells(r):
                v = 0.5 + 0.5 * math.sin((x - x0) * 1.1 + (y - y0) * 0.42)
                c = _mix(base, hi, v) if kind == "prong" else _mix(lo, hi, v * v)
                if kind == "prong" or v > 0.6:
                    glow(x, y, c)
                else:
                    t.px(x, y, _mix(lo, "0c3050", 0.4))
        return True
    return False


def mobs():
    """GeckoLib models, textures and animations of the dungeon mobs: geckolib/models/entity/<id>.geo.json,
    textures/entity/<id>.png (+ <id>_glowmask.png for glowing pixels), geckolib/animations/entity/<id>.animation.json."""
    import json
    import math
    k = 2
    for name, bones in MOBS.items():
        cubes_all = [(bone, cube) for bone, (_, _, cubes, *_) in bones.items() for cube in cubes]
        # the core's plates share one UV rectangle each, so do the organist's six arms; every other cube gets its own
        same = lambda c: (c[3], tuple(c[1]), c[2]) if c[3] and c[3].startswith(("core_", "arm_")) else id(c)
        widest = max(2 * (math.ceil(c[1][0]) + math.ceil(c[1][2])) for _, c in cubes_all)
        grid = 128 if len(cubes_all) > 12 or widest > 64 else 64
        while widest > grid:  # big machine parts (oil rigs)
            grid *= 2
        # shelf packing of the box-UV rectangles (w = 2(d+w), h = d+h), tallest first
        u = v = row = 0
        placed, uvs = [], {}
        for bone, cube in sorted(cubes_all, key=lambda bc: -sum(math.ceil(x) for x in (bc[1][1][1], bc[1][1][2]))):
            w, h, d = (math.ceil(x) for x in cube[1])
            if same(cube) in uvs:
                placed.append((bone, cube, uvs[same(cube)], (w, h, d)))
                continue
            bw, bh = 2 * (d + w), d + h
            if u + bw > grid:
                u, v, row = 0, v + row, 0
            uvs[same(cube)] = [u, v]
            placed.append((bone, cube, [u, v], (w, h, d)))
            u, row = u + bw, max(row, bh)
        height = 1 << (v + row - 1).bit_length()
        geo_bones = []
        for bone, (pivot, parent, _, *rot) in bones.items():
            cs = []
            for bn, c, uv, _ in placed:
                if bn != bone:
                    continue
                cube = {"origin": c[0], "size": c[1], "uv": uv}
                if len(c) > 4:  # rotated around its own centre
                    cube["rotation"] = c[4]
                    cube["pivot"] = [c[0][i] + c[1][i] / 2 for i in range(3)]
                cs.append(cube)
            b = {"name": bone, "pivot": pivot, "cubes": cs}
            if rot:
                b["rotation"] = rot[0]
            if parent:
                b["parent"] = parent
            geo_bones.append(b)
        geo = {"format_version": "1.12.0", "minecraft:geometry": [{"description": {
            "identifier": f"geometry.{name}", "texture_width": grid, "texture_height": height, "visible_bounds_width": MOB_BOUNDS.get(name, (4, 1.5))[0],
            "visible_bounds_height": MOB_BOUNDS.get(name, (4, 1.5))[0], "visible_bounds_offset": [0, MOB_BOUNDS.get(name, (4, 1.5))[1], 0]}, "bones": geo_bones}]}
        folder = MOB_FOLDER.get(name, "entity")
        model = OUT.parent / f"geckolib/models/{folder}/{name}.geo.json"
        model.parent.mkdir(parents=True, exist_ok=True)
        model.write_text(json.dumps(geo, indent=2) + "\n")
        anims = {a: {"loop": True, "animation_length": length,
                     "bones": {bn: {ch: dict(kf) for ch, kf in chans.items()} for bn, chans in bs.items()}}
                 for a, (length, bs) in MOB_ANIMS[name].items()}
        anim = OUT.parent / f"geckolib/animations/{folder}/{name}.animation.json"
        if anims:  # GeckoLib logs an error for a file without any
            anim.parent.mkdir(parents=True, exist_ok=True)
            anim.write_text(json.dumps({"format_version": "1.8.0", "animations": anims}, indent=2) + "\n")

        t = Tex(grid * k, height * k, fill=None)
        g = Tex(grid * k, height * k, fill=None)  # glow mask: these pixels are drawn full bright

        def glow(x, y, c):
            t.px(x, y, c)
            g.px(x, y, c)

        rnd = random.Random(name)
        painted, veins = set(), {}
        for bone, (origin, size, (base, hi, lo), detail, *_), (cu, cv), (w, h, d) in placed:
            if (cu, cv) in painted:
                continue
            painted.add((cu, cv))
            if name in CREW_MOBS or name in TRITON_MOBS:  # only what GeckoLib shows of it: it rounds sizes down
                w, h, d = (math.floor(v) for v in size)
            r = lambda a, b, c, e: (a * k, b * k, c * k - 1, e * k - 1)
            f = {"top": r(cu + d, cv, cu + d + w, cv + d), "bottom": r(cu + d + w, cv, cu + d + 2 * w, cv + d),
                 "right": r(cu, cv + d, cu + d, cv + d + h), "front": r(cu + d, cv + d, cu + d + w, cv + d + h),
                 "left": r(cu + d + w, cv + d, cu + 2 * d + w, cv + d + h),
                 "back": r(cu + 2 * d + w, cv + d, cu + 2 * d + 2 * w, cv + d + h)}
            for fn, (x0, y0, x1, y1) in f.items():
                if name in MARS_MOBS or name in PHOBOS_MOBS or name in MERCURY_MOBS or name in VENUS_MOBS or name in MOON_MOBS or name in JUPITER_MOBS or name in CALLISTO_MOBS or name in EUROPA_MOBS or name in IO_MOBS or name in GANYMEDE_MOBS or name in RING_MOBS or name in TITAN_MOBS or name in SATURN_MOBS or name in URANUS_MOBS or name in NEPTUNE_MOBS:
                    # painted: light from above, a gradient down each side, a dark contour and contact shadow
                    for y in range(y0, y1 + 1):
                        tt = (y - y0) / max(1, y1 - y0)
                        for x in range(x0, x1 + 1):
                            c = (_mix(base, hi, 0.6) if fn == "top" else lo if fn == "bottom"
                                 else _mix(hi, base, tt * 2) if tt < 0.5 else _mix(base, lo, tt * 2 - 1))
                            n = rnd.random()
                            c = _mix(c, hi, 0.35) if n < 0.1 else _mix(c, lo, 0.45) if n < 0.22 else c
                            if x in (x0, x1) and fn != "top":
                                c = _mix(c, lo, 0.5)
                            t.px(x, y, c)
                    if fn not in ("top", "bottom"):
                        t.rect(x0, y0, x1, y0, _mix(hi, "ffffff", 0.2)).rect(x0, y1, x1, y1, _mix(lo, "000000", 0.35))
                    continue
                if name in MACHINES:  # clean plates: dark outline, light upper edge, a seam per block, rivets
                    t.rect(x0, y0, x1, y1, _mix(base, hi, 0.4) if fn == "top" else lo if fn == "bottom" else base)
                    if x1 - x0 >= 3 and y1 - y0 >= 3:
                        t.frame(x0, y0, x1, y1, _mix(lo, "000000", 0.35)).rect(x0 + 1, y0 + 1, x1 - 1, y0 + 1, hi)
                    for sx in range(x0 + 32, x1 - 2, 32):
                        t.rect(sx, y0 + 1, sx, y1 - 1, lo).rect(sx + 1, y0 + 2, sx + 1, y1 - 1, _mix(base, hi, 0.5))
                    if x1 - x0 >= 12 and y1 - y0 >= 12:
                        for rx, ry in ((x0 + 3, y0 + 3), (x1 - 4, y0 + 3), (x0 + 3, y1 - 4), (x1 - 4, y1 - 4)):
                            t.px(rx, ry, hi).px(rx + 1, ry + 1, lo)
                    continue
                t.rect(x0, y0, x1, y1, hi if fn == "top" else lo if fn in ("bottom", "left") else base)
                for _ in range((x1 - x0 + 1) * (y1 - y0 + 1) // 6):  # grain
                    t.px(rnd.randint(x0, x1), rnd.randint(y0, y1), rnd.choice((hi, lo)))
                if fn not in ("top", "bottom"):
                    t.rect(x0, y0, x1, y0, hi)
            sides = [f[n] for n in ("right", "front", "left", "back")]

            def bevel(x0, y0, x1, y1):
                t.rect(x0, y0, x1, y0, hi).rect(x0, y0, x0, y1, hi).rect(x0, y1, x1, y1, lo).rect(x1, y0, x1, y1, lo)

            def vein(x0, y0, x1, y1):
                x, y = rnd.randint(x0 + 2, max(x0 + 2, x1 - 3)), y0 + 1
                while y < y1 and x0 < x < x1:
                    glow(x, y, GLOW)
                    if rnd.random() < 0.5:
                        glow(x + 1, y, GLOW_HI)
                    x, y = x + rnd.choice((-1, 0, 1)), y + 1

            if name in EUROPA_MOBS and _paint_europa(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if name in IO_MOBS and _paint_io(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if name in RING_MOBS and _paint_ring(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if name in TITAN_MOBS and _paint_titan(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if name in SATURN_MOBS and _paint_saturn(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if name in URANUS_MOBS and _paint_uranus(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if name in NEPTUNE_MOBS and _paint_neptune(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if name in GOD_MOBS and _paint_god(detail, f, sides, t, g, glow, rnd, base, hi, lo, veins):
                continue
            if name in TRITON_MOBS and _paint_triton(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if name in CREW_MOBS and _paint_crew(detail, f, sides, t, g, glow, rnd, base, hi, lo, veins):
                continue
            if name in GANYMEDE_MOBS and _paint_ganymede(detail, f, sides, t, g, glow, rnd, base, hi, lo):
                continue
            if detail == "segments":
                x0, y0, x1, y1 = f["top"]
                for y in range(y0 + 2, y1, 3):
                    t.rect(x0, y, x1, y, lo)
                    if (name in MARS_MOBS or name in MERCURY_MOBS or name in MOON_MOBS or name in ("boulder_roller", "dust_hopper")) and y + 1 < y1:
                        t.rect(x0, y + 1, x1, y + 1, _mix(hi, "ffffff", 0.15))
                for x0, y0, x1, y1 in sides:
                    t.rect(x0, y1, x1, y1, lo)
            elif detail == "eyes":
                x0, y0, x1, y1 = f["front"]
                t.rect(x0 + 1, y0 + 1, x0 + 2, y0 + 2, AMBER).rect(x1 - 2, y0 + 1, x1 - 1, y0 + 2, AMBER)
            elif detail in ("plates", "forearm", "face", "jaw"):
                # stacked basalt slabs: seams with a light lip, staggered vertical joints, the odd crack
                for x0, y0, x1, y1 in sides + [f["top"]]:
                    for i, y in enumerate(range(y0 + 6, y1, 7)):
                        t.rect(x0, y, x1, y, "1d1d22").rect(x0, y + 1, x1, y + 1, hi)
                        jx = x0 + 3 + (i * 5) % max(1, x1 - x0 - 4)
                        t.rect(jx, y - 5, jx, y - 1, "1d1d22")
                    if rnd.random() < 0.6 and x1 - x0 > 4:
                        cx, cy = rnd.randint(x0 + 1, x1 - 1), rnd.randint(y0 + 1, y1 - 1)
                        for _ in range(4):
                            t.px(cx, cy, "1d1d22")
                            cx, cy = min(x1, max(x0, cx + rnd.choice((-1, 1)))), min(y1, cy + 1)
                if detail == "forearm":
                    vein(*f["front"])
                    vein(*f["right"])
                if detail == "face":
                    x0, y0, x1, y1 = f["front"]
                    for ex in (x0 + 2, x1 - 5):  # deep sockets, glowing eyes
                        t.rect(ex - 1, y0 + 5, ex + 4, y0 + 8, "141417")
                        glow(ex, y0 + 6, GLOW)
                        glow(ex + 1, y0 + 6, GLOW_HI)
                        glow(ex + 2, y0 + 6, GLOW)
                        glow(ex + 1, y0 + 7, GLOW)
                    t.rect(x0 + 6, y0 + 9, x1 - 6, y0 + 10, BAS_LO)  # nose ridge
                if detail == "jaw":
                    x0, y0, x1, y1 = f["front"]
                    for x in range(x0 + 1, x1, 2):
                        t.rect(x, y0 + 1, x, y1 - 1, "141417")
            elif detail in ("plate", "pad", "chestplate"):
                for x0, y0, x1, y1 in sides + [f["top"]]:
                    bevel(x0, y0, x1, y1)
                    if x1 - x0 > 6 and y1 - y0 > 4:
                        t.rect(x0 + 2, y0 + 2, x1 - 2, y0 + 2, PLATE_HI)
                        for rx, ry in ((x0 + 2, y1 - 2), (x1 - 2, y1 - 2)):
                            t.px(rx, ry, "1d1d22").px(rx, ry - 1, PLATE_HI)  # rivets
                if detail == "pad":
                    for x0, y0, x1, y1 in sides:
                        t.rect(x0, y1 - 2, x1, y1 - 1, BAS_LO)
                if detail == "chestplate":
                    x0, y0, x1, y1 = f["front"]
                    cx = (x0 + x1) // 2
                    t.rect(cx - 3, y0 + 4, cx + 3, y1 - 4, "1d1d22")  # socket with a selenite heart
                    for y in range(y0 + 5, y1 - 4):
                        for x in range(cx - 2, cx + 3):
                            glow(x, y, GLOW_HI if (x + y) % 3 == 0 else GLOW)
                    vein(x0 + 1, y0 + 1, cx - 4, y1 - 1)
                    vein(cx + 4, y0 + 1, x1 - 1, y1 - 1)
            elif detail == "core":
                x0, y0, x1, y1 = f["front"]
                for y in range(y0 + 1, y1):
                    for x in range(x0 + 3, x1 - 2):
                        glow(x, y, GLOW_HI if (x * 3 + y) % 4 == 0 else GLOW)
            elif detail == "fist":
                x0, y0, x1, y1 = f["front"]
                for x in range(x0 + 2, x1, 3):
                    t.rect(x, y0, x + 1, y0 + 1, hi)
            elif detail == "glow_eyes":
                x0, y0, x1, y1 = f["front"]
                for ex in (x0 + 3, x1 - 5):
                    t.rect(ex, y0 + 6, ex + 2, y0 + 7, GLOW).px(ex + 1, y0 + 6, GLOW_HI)
            elif detail in ("facets", "crystal", "core_spike"):
                paint = glow if detail in ("crystal", "core_spike") else t.px
                for x0, y0, x1, y1 in sides + [f["top"]]:
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            edge = (x - x0 + y - y0) % 5 == 0  # the wisp: only these light lines glow, the heart shows through the rest
                            (glow if edge and name == "selenite_wisp" else paint)(x, y, SEL_HI if edge else SEL if (x - x0) % 4 else SEL_LO)
            elif detail == "core_plate":
                x0, y0, x1, y1 = f["top"]  # outside: dark slab with a raised rim and a faint glowing rune
                bevel(x0, y0, x1, y1)
                cx, cy = (x0 + x1) // 2, (y0 + y1) // 2
                for i in range(-3, 4):
                    glow(cx + i, cy, GLOW if abs(i) < 3 else "5fa898")
                    glow(cx, cy + i, GLOW if abs(i) < 3 else "5fa898")
                for x0, y0, x1, y1 in sides:  # the joints between the plates glow
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, GLOW_HI if (x + y) % 4 == 0 else GLOW)
            elif detail == "core_base":
                x0, y0, x1, y1 = f["top"]  # dark slab, radial seams; its edges are the glowing joints
                bevel(x0, y0, x1, y1)
                for i in range(x0 + 3, x1 - 2, 6):
                    t.rect(i, y0 + 1, i, y0 + 4, "121215").rect(i, y1 - 4, i, y1 - 1, "121215")
                for x0, y0, x1, y1 in sides:
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, GLOW_HI if (x + y) % 4 == 0 else GLOW)
            elif detail == "core_layer":
                x0, y0, x1, y1 = f["top"]  # raised armour slab with rivets and an inner groove
                bevel(x0, y0, x1, y1)
                t.rect(x0 + 4, y0 + 4, x1 - 4, y0 + 4, lo).rect(x0 + 4, y1 - 4, x1 - 4, y1 - 4, lo)
                t.rect(x0 + 4, y0 + 4, x0 + 4, y1 - 4, lo).rect(x1 - 4, y0 + 4, x1 - 4, y1 - 4, lo)
                for x, y in ((x0 + 2, y0 + 2), (x1 - 2, y0 + 2), (x0 + 2, y1 - 2), (x1 - 2, y1 - 2)):
                    t.px(x, y, hi).px(x + 1, y + 1, "1d1d22")
                for x0, y0, x1, y1 in sides:
                    t.rect(x0, y0, x1, y0, hi).rect(x0, y1, x1, y1, lo)
            elif detail == "shade":  # dark crystal, only the edges glow violet
                for x0, y0, x1, y1 in f.values():
                    for x in range(x0, x1 + 1):
                        glow(x, y0, "7a4fe0")
                    for y in range(y0, y1 + 1):
                        glow(x0, y, "5a38b0")
            elif detail == "core_light":  # solid glowing colour (orbit track, comet)
                for x0, y0, x1, y1 in f.values():
                    g.rect(x0, y0, x1, y1, base)
                    t.rect(x0, y0, x1, y1, base)
            elif detail == "core_knob":
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, GLOW_HI if (x + y) % 3 == 0 else GLOW)
            elif detail in ("core_heart", "core_heart_hi"):
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            v_ = (x * 7 + y * 3) % 11
                            glow(x, y, "ffffff" if v_ == 0 else hi if v_ < 4 else base if (x + y) % 3 else lo)
            elif detail == "heart":
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, "ffffff" if (x * 7 + y * 3) % 11 == 0 else GLOW_HI if (x + y) % 3 else GLOW)
            elif detail == "maw":  # the worm's mouth on top: dark throat ringed with pale teeth, magma glowing deep inside
                x0, y0, x1, y1 = f["top"]
                t.rect(x0 + 1, y0 + 1, x1 - 1, y1 - 1, "3a1414").rect(x0 + 4, y0 + 4, x1 - 4, y1 - 4, "1a0808")
                for x in range(x0 + 1, x1, 2):
                    t.px(x, y0 + 1, "f0e6d2").px(x, y1 - 1, "f0e6d2")
                cx, cy = (x0 + x1) // 2, (y0 + y1) // 2
                for x, y in ((cx, cy), (cx + 1, cy), (cx, cy + 1), (cx + 1, cy + 1)):
                    glow(x, y, "ffb04a")
                for x, y in ((cx - 1, cy), (cx + 2, cy + 1), (cx, cy - 1), (cx + 1, cy + 2)):
                    glow(x, y, "e0561a")
            elif detail == "beetle_eyes":  # two glowing amber eyes with a hot centre
                x0, y0, x1, y1 = f["front"]
                for ex in (x0 + 1, x1 - 3):
                    t.rect(ex - 1, y0 + 1, ex + 2, y0 + 4, "1e1d20")
                    for x, y in ((ex, y0 + 2), (ex + 1, y0 + 2), (ex, y0 + 3), (ex + 1, y0 + 3)):
                        glow(x, y, AMBER)
                    glow(ex, y0 + 2, "ffe2a0")
            elif detail == "rock":  # weathered Phobos stone like block/phobos_stone: pits with a lit lower lip, the odd crack
                for x0, y0, x1, y1 in sides + [f["top"]]:
                    for _ in range(max(1, (x1 - x0) * (y1 - y0) // 36)):
                        px, py = rnd.randint(x0 + 1, max(x0 + 1, x1 - 2)), rnd.randint(y0 + 1, max(y0 + 1, y1 - 2))
                        t.px(px, py, "221e1b").px(px + 1, py, "2b2622").px(px, py + 1, "5e544d")
                    if rnd.random() < 0.6 and x1 - x0 > 6:
                        cx, cy = rnd.randint(x0 + 2, x1 - 2), y0
                        for _ in range(min(10, y1 - y0)):
                            t.px(cx, cy, "1a1613")
                            cx, cy = min(x1, max(x0, cx + rnd.choice((-1, 0, 1)))), min(y1, cy + 1)
            elif detail == "roller_eyes":  # the visor behind the front plate: a dark slot with two glowing slit eyes
                x0, y0, x1, y1 = f["front"]
                cx = (x0 + x1) // 2
                t.rect(x0 + 1, y0 + 2, x1 - 1, y1 - 2, "120b09")
                for ex in (cx - 8, cx + 3):
                    for x in range(ex, ex + 5):
                        glow(x, y0 + 5, MAGMA_HI if ex + 1 <= x <= ex + 3 else MAGMA)
                        glow(x, y0 + 6, MAGMA_LO if ex + 1 <= x <= ex + 3 else MAGMA)
                    glow(ex + 2, y0 + 4, MAGMA_LO)
            elif detail == "hopper_eyes":  # two big pale-blue eyes in dark sockets
                x0, y0, x1, y1 = f["front"]
                for ex in (x0 + 1, x1 - 4):
                    t.rect(ex - 1, y0 + 2, ex + 2, y0 + 5, "141a22")
                    for x, y in ((ex, y0 + 3), (ex + 1, y0 + 3), (ex, y0 + 4), (ex + 1, y0 + 4)):
                        glow(x, y, HOP_EYE)
                    glow(ex, y0 + 3, "e8f6ff")
            elif detail == "fur":  # short light strokes with a dark root
                for x0, y0, x1, y1 in sides + [f["top"]]:
                    for _ in range((x1 - x0 + 1) * (y1 - y0 + 1) // 14):
                        x, y = rnd.randint(x0, x1), rnd.randint(y0, max(y0, y1 - 1))
                        t.px(x, y, _mix(hi, "ffffff", 0.1)).px(x, min(y1, y + 1), lo)
            elif detail == "spider_eyes":  # two big and four small red eyes
                x0, y0, x1, y1 = f["front"]
                cx = (x0 + x1) // 2
                for ex in (cx - 3, cx + 2):
                    t.rect(ex - 1, y0 + 1, ex + 2, y0 + 4, "2a1e14")
                    for x, y in ((ex, y0 + 2), (ex + 1, y0 + 2), (ex, y0 + 3), (ex + 1, y0 + 3)):
                        glow(x, y, "e0402a")
                    glow(ex, y0 + 2, "ffb09a")
                for x, y in ((cx - 4, y0 + 5), (cx - 1, y0 + 5), (cx, y0 + 5), (cx + 3, y0 + 5)):
                    glow(x, y, "c83020")
            elif detail == "newt_eyes":  # glossy black eyes with a white glint
                x0, y0, x1, y1 = f["front"]
                for ex in (x0, x1 - 1):
                    t.rect(ex, y0 + 1, ex + 1, y0 + 2, "1a1412").px(ex, y0 + 1, "ffffff")
                t.rect(x0 + 3, y1 - 1, x1 - 3, y1 - 1, NEWT_LO)  # mouth line
            elif detail == "moth_eyes":  # big pale compound eyes that glow a little
                x0, y0, x1, y1 = f["front"]
                for ex in (x0, x1 - 1):
                    t.rect(ex, y0 + 1, ex + 1, y0 + 3, "2a2420")
                    glow(ex, y0 + 2, VEIN)
                    glow(ex + 1, y0 + 2, VEIN_HI)
            elif detail in ("wing_l", "wing_r"):  # rounded wing, dark membrane, glowing veins fanning out from the root
                for fn in ("top", "bottom"):
                    x0, y0, x1, y1 = f[fn]
                    w_, h_ = x1 - x0, y1 - y0
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            u = (x - x0) / w_ if detail == "wing_l" else (x1 - x) / w_  # 0 at the root, 1 at the tip
                            v = (y - y0) / h_
                            inside = u < 0.4 or ((u - 0.4) / 0.6) ** 2 + ((v - 0.5) / 0.5) ** 2 <= 1
                            if not inside:
                                t.im.putpixel((x, y), (0, 0, 0, 0))
                                continue
                            ang = math.atan2(v - 0.5, max(u, 0.02) * w_ / h_ * 0.9)
                            edge = u > 0.4 and ((u - 0.4) / 0.6) ** 2 + ((v - 0.5) / 0.5) ** 2 > 0.8
                            vein = abs((ang * 10 / math.pi) % 1 - 0.5) > 0.38 and u > 0.2
                            if edge or vein:
                                glow(x, y, VEIN_HI if (x + y) % 5 == 0 else VEIN)
            elif detail == "gills":  # feathery gills, the filaments glow faintly
                for x0, y0, x1, y1 in sides:
                    for x in range(x0, x1 + 1):
                        if (x - x0) % 2 == 0:
                            for y in range(y0, y1 + 1):
                                glow(x, y, GILL_HI if (y - y0) % 3 else "e8fbff")
            elif detail == "ice_heart":  # frozen glowing heart: ice blue with white sparkles
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, "ffffff" if (x * 7 + y * 3) % 11 == 0 else base if (x + y) % 3 else lo)
            elif detail == "embers":  # dark flesh speckled with embers: glows through the gaps between the burrower's bands
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            if rnd.random() < 0.4:
                                glow(x, y, MAGMA_HI if rnd.random() < 0.25 else MAGMA if rnd.random() < 0.7 else MAGMA_LO)
            elif detail == "strider_eyes":  # four small pale eyes in a dark band across the armoured head
                x0, y0, x1, y1 = f["front"]
                t.rect(x0 + 1, y0 + 3, x1 - 1, y0 + 6, "141416")
                for i, ex in enumerate(range(x0 + 2, x1 - 2, max(2, (x1 - x0 - 3) // 4))):
                    glow(ex, y0 + 4, "fff0b0")
                    glow(ex + 1, y0 + 4, "ffffff" if i % 2 else "fff0b0")
                    glow(ex, y0 + 5, "d8c070")
            elif detail == "eater_eyes":  # two violet glowing eyes, a dark mouth slit below
                x0, y0, x1, y1 = f["front"]
                for ex in (x0 + 1, x1 - 3):
                    t.rect(ex - 1, y0 + 1, ex + 2, y0 + 4, "0e0e10")
                    for x, y in ((ex, y0 + 2), (ex + 1, y0 + 2), (ex, y0 + 3), (ex + 1, y0 + 3)):
                        glow(x, y, EATER_EYE)
                    glow(ex, y0 + 2, "f0eaff")
                t.rect(x0 + 3, y1 - 1, x1 - 3, y1 - 1, "0e0e10")
            elif detail == "crystal":  # graphite crystal: light diagonal facets, a few glinting pixels
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            if (x - y) % 4 == 0:
                                t.px(x, y, hi)
                            if (x * 5 + y * 3) % 13 == 0:
                                glow(x, y, "d8dcff")
            elif detail == "spiral":  # shell: rings round the centre of each side, the light ones glow faintly
                for fn, (x0, y0, x1, y1) in f.items():
                    cx, cy = (x0 + x1) / 2, (y0 + y1) / 2
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            a = math.atan2(y - cy, x - cx) / (2 * math.pi)
                            ring = (math.hypot(x - cx, y - cy) + 3 * a) % 5
                            if fn in ("left", "right") and ring < 1:
                                glow(x, y, _mix(hi, SNAIL_GLOW, 0.5))
                            elif fn in ("left", "right") and ring < 1.8:
                                t.px(x, y, lo)
                            elif fn not in ("left", "right") and (y - y0) % 5 == 0:
                                t.px(x, y, lo)
            elif detail == "snail_eye":
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, "ffffff" if (x + y) % 3 == 0 else SNAIL_GLOW)
            elif detail == "spitter_maw":  # the jaw: embers glowing in the throat (seen when it gapes), a dark lip in front
                x0, y0, x1, y1 = f["top"]
                t.rect(x0, y0, x1, y1, "2a120c")
                for y in range(y0 + 1, y1):
                    for x in range(x0 + 1, x1):
                        if rnd.random() < 0.55:
                            glow(x, y, MAGMA_HI if rnd.random() < 0.3 else MAGMA if rnd.random() < 0.7 else MAGMA_LO)
                x0, y0, x1, y1 = f["front"]
                t.rect(x0, y0, x1, y0 + 1, "1a0c08")
                for x in range(x0 + 1, x1, 3):
                    t.px(x, y0 + 2, "d8c4a8")
            elif detail == "vent":  # a smoking chimney: glowing mouth on top, soot streaks down the sides
                x0, y0, x1, y1 = f["top"]
                t.rect(x0, y0, x1, y1, "1a0c08")
                for y in range(y0 + 1, y1):
                    for x in range(x0 + 1, x1):
                        glow(x, y, MAGMA_HI if (x + y) % 3 == 0 else MAGMA)
                for x0, y0, x1, y1 in sides:
                    for x in range(x0, x1 + 1, 2):
                        t.rect(x, y0, x, min(y1, y0 + 2), "1e1712")
            elif detail == "jelly":  # see-through bell: glowing spots and a ring of light along the lower rim
                for fn, (x0, y0, x1, y1) in f.items():
                    if fn == "bottom":
                        continue
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            if (x * 7 + y * 13) % 23 == 0:
                                glow(x, y, JELLY_GLOW_HI if (x + y) % 2 else JELLY_GLOW)
                    if fn != "top":
                        for x in range(x0, x1 + 1, 2):
                            glow(x, y1, JELLY_GLOW)
            elif detail == "jbands":  # Jupiter's bands: broad cream, ochre and rust belts with wavy, slightly darker edges
                belts = (None, "c88850", None, "9a5236")
                for fn, (x0, y0, x1, y1) in f.items():
                    if fn in ("top", "bottom"):
                        continue
                    bh = max(4, (y1 - y0 + 1) // 4)
                    for x in range(x0, x1 + 1):
                        wob = 1.3 * math.sin(x * 0.35) + 0.7 * math.sin(x * 0.9 + 1)
                        for y in range(y0 + 1, y1):
                            i = int((y - y0 + wob) // bh) % 4
                            if belts[i]:
                                c = _mix("%02x%02x%02x" % t.im.getpixel((x, y))[:3], belts[i], 0.7)
                                edge = int((y - 1 - y0 + wob) // bh) % 4 != i
                                t.px(x, y, _mix(c, lo, 0.35) if edge else c)
            elif detail == "floater_back":  # the back, worn pale where things stood on it, a few dark scars
                x0, y0, x1, y1 = f["top"]
                for _ in range((x1 - x0) * (y1 - y0) // 40):
                    cx, cy = rnd.randint(x0 + 2, x1 - 4), rnd.randint(y0 + 2, y1 - 3)
                    t.rect(cx, cy, cx + rnd.randint(1, 3), cy, _mix(lo, base, 0.4)).px(cx, cy + 1, hi)
            elif detail == "floater_spots":  # a row of glowing spots round the lower bag
                for x0, y0, x1, y1 in sides:
                    for x in range(x0 + 3, x1 - 1, 6):
                        y = (y0 + y1) // 2
                        glow(x, y, FLOAT_GLOW_HI)
                        for dx, dy in ((1, 0), (0, 1), (1, 1)):
                            glow(x + dx, y + dy, FLOAT_GLOW)
            elif detail == "floater_eye":  # a big gentle eye on the front and the outer side: cyan iris, black pupil, glint, pale lid
                for fn in ("front", "right", "left"):
                    x0, y0, x1, y1 = f[fn]
                    t.rect(x0, y0, x1, y1, lo).rect(x0, y0, x1, y0 + 1, hi)
                    for y in range(y0 + 2, y1):
                        for x in range(x0 + 1, x1):
                            glow(x, y, FLOAT_GLOW if (x + y) % 3 else FLOAT_GLOW_HI)
                    cx, cy = (x0 + x1) // 2, (y0 + y1) // 2 + 1
                    t.rect(cx - 1, cy - 1, cx, cy, "10141a")
                    g.rect(cx - 1, cy - 1, cx, cy, None)
                    glow(cx - 2, cy - 2, "ffffff")
            elif detail == "baleen":  # dark gape behind pale plates of baleen, a faint glow deep inside
                x0, y0, x1, y1 = f["front"]
                t.rect(x0, y0, x1, y1, "2a1a12")
                for x in range(x0 + 1, x1, 2):
                    t.rect(x, y0, x, y1 - 1, "e8d8bc").px(x, y1, "b8a284")
                glow((x0 + x1) // 2, (y0 + y1) // 2, FLOAT_GLOW)
            elif detail == "sail":  # thin membrane over darker ribs, glowing dots at the rim
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0 + 2, y1, 5):
                        t.rect(x0, y, x1, y, _mix(lo, base, 0.3))
                    if fn == "top":
                        for y in range(y0 + 1, y1, 4):
                            glow(x1 if (y // 4) % 2 else x0, y, FLOAT_GLOW)
            elif detail == "gas_vent":  # a ring of glowing lips round a dark hole
                x0, y0, x1, y1 = f["top"]
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        glow(x, y, FLOAT_GLOW_HI if (x + y) % 2 else FLOAT_GLOW)
                t.rect(x0 + 2, y0 + 2, x1 - 2, y1 - 2, "1a1210")
                g.rect(x0 + 2, y0 + 2, x1 - 2, y1 - 2, None)
            elif detail == "sinkling":  # glowing jelly, a dim rim
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            if x0 < x < x1 and y0 < y < y1 or x1 - x0 < 2:
                                glow(x, y, hi if (x * 3 + y) % 4 == 0 else base)
            elif detail == "hunter_bands":  # cream belt stripes across the dark back, a row of cyan lights along each flank
                for fn, (x0, y0, x1, y1) in f.items():
                    if fn == "top":
                        for y in range(y0 + 3, y1, 7):
                            t.rect(x0, y, x1, min(y1, y + 1), _mix("e8d0a8", base, 0.25)).rect(x0, min(y1, y + 2), x1, min(y1, y + 2), lo)
                    elif fn in ("right", "left"):
                        for x in range(x0 + 3, x1, 7):
                            t.rect(x, y0, min(x1, x + 1), y1 - 2, _mix("e8d0a8", base, 0.35))
                        for x in range(x0 + 1, x1, 3):
                            glow(x, y1 - 1, "7fe8ff")
            elif detail == "hunter_fin":  # ochre membrane, paler at the rim, cyan dots along the trailing edge
                for x0, y0, x1, y1 in f.values():
                    t.rect(x0, y0, x1, y0, _mix(hi, "ffffff", 0.3))
                    for y in range(y0 + 2, y1, 3):
                        glow(x1 - 1, y, "7fe8ff") if (y // 3) % 2 else None
            elif detail == "hunter_eye":  # bulging eye: cyan all round, a black slit, a white glint
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, "bff6ff" if (x - x0, y - y0) == (1, 1) else "7fe8ff" if x0 < x < x1 and y0 < y < y1 else "3aa8c0")
                    cx = (x0 + x1) // 2
                    t.rect(cx, y0 + 1, cx, y1 - 1, "05080a")
                    g.rect(cx, y0 + 1, cx, y1 - 1, None)
            elif detail == "bulb":  # glowing knob at the end of a tendril
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, FLOAT_GLOW_HI if (x + y) % 2 else FLOAT_GLOW)
            elif detail == "hunter_arm":  # pale suckers along the underside
                for fn, (x0, y0, x1, y1) in f.items():
                    if fn in ("bottom", "front"):
                        continue
                    for y in range(y0 + 1, y1, 2):
                        t.px((x0 + x1) // 2, y, _mix(hi, "ffffff", 0.3))
            elif detail == "hook":  # bone hook, pale at the point
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            t.px(x, y, _mix("e8dcc4", "7a6a58", (y - y0) / max(1, y1 - y0)))
            elif detail == "deep_plate":  # basalt armour plate: pitted, a pale rim, a seam of heat glowing at the bottom of each side
                x0, y0, x1, y1 = f["top"]
                t.rect(x0, y0, x1, y0, hi)
                for _ in range((x1 - x0) * (y1 - y0) // 12):
                    t.px(rnd.randint(x0, x1), rnd.randint(y0 + 1, y1), lo)
                for x in range(x0 + 1, x1, 3):
                    glow(x, y1, MAGMA if (x // 3) % 2 else MAGMA_LO)
                for x0, y0, x1, y1 in sides:
                    for x in range(x0, x1 + 1):
                        glow(x, y1, MAGMA_HI if x % 4 == 0 else MAGMA)
                        t.px(x, y1 - 1, lo)
            elif detail == "deep_belly":  # soft ribbed underside, warmer between the ribs
                for x0, y0, x1, y1 in [f["bottom"]] + sides:
                    for y in range(y0 + 1, y1, 3):
                        t.rect(x0, y, x1, y, lo)
                x0, y0, x1, y1 = f["bottom"]
                for y in range(y0 + 2, y1, 3):
                    for x in range(x0 + 2, x1 - 1, 4):
                        glow(x, y, MAGMA_LO)
            elif detail == "deep_head":  # a row of six ember eyes under the brow, a dark gape below
                x0, y0, x1, y1 = f["front"]
                w_ = x1 - x0
                for i in range(6):
                    ex = x0 + 1 + round(i * (w_ - 3) / 5)
                    ey = y0 + 1 + (0 if i in (0, 5) else 1 if i in (1, 4) else 2) // 1
                    t.rect(ex - 1, ey - 1, ex + 2, ey + 2, "140a06")
                    glow(ex, ey, MAGMA_HI)
                    glow(ex + 1, ey, MAGMA)
                    glow(ex, ey + 1, MAGMA)
                    glow(ex + 1, ey + 1, MAGMA_LO)
                t.rect(x0 + 3, y1 - 2, x1 - 3, y1, "1a0c06")
                for fn in ("right", "left"):
                    x0, y0, x1, y1 = f[fn]
                    for y in range(y0 + 2, y1 - 1, 2):
                        glow(x1 - 1 if fn == "right" else x0 + 1, y, MAGMA_LO)  # gill slits behind the eyes
            elif detail == "deep_maw":  # hot throat behind a row of blunt grinding teeth
                x0, y0, x1, y1 = f["top"]
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        glow(x, y, MAGMA_HI if (x + y) % 5 == 0 else MAGMA if y > y0 + 1 else MAGMA_LO)
                for x in range(x0, x1 + 1, 2):
                    t.px(x, y0, "e8dcc4")
                    g.rect(x, y0, x, y0, None)
            elif detail == "feeler":  # jointed feeler, glowing tip
                for x0, y0, x1, y1 in sides:
                    for y in range(y0, y1 + 1, 3):
                        t.px(x0, y, hi)
                x0, y0, x1, y1 = f["front"]
                t.rect(x0, y0, x1, y1, MAGMA)
                g.rect(x0, y0, x1, y1, MAGMA)
            elif detail == "paddle":  # feathered swimming paddle: dark barbs across, the rim glowing faintly
                for x0, y0, x1, y1 in (f["top"], f["bottom"]):
                    for x in range(x0 + 1, x1, 2):
                        t.rect(x, y0, x, y1, lo)
                    for x in range(x0, x1 + 1, 3):
                        glow(x, y1, MAGMA_LO)
            elif detail == "deep_fan":  # tail fan: ribs spreading back, glowing dots at the rim
                for x0, y0, x1, y1 in (f["top"], f["bottom"]):
                    for x in range(x0 + 1, x1, 2):
                        t.rect(x, y0, x, y1, lo)
                    for x in range(x0, x1 + 1, 2):
                        glow(x, y1, MAGMA)
            elif detail == "hull_plate":  # a plate of eaten ship hull: brushed metal, rivets, a rust run
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0, y1 + 1, 2):
                        t.rect(x0, y, x1, y, _mix(base, hi, 0.3))
                    for x_, y_ in ((x0 + 1, y0 + 1), (x1 - 1, y0 + 1), (x0 + 1, y1 - 1), (x1 - 1, y1 - 1)):
                        t.px(x_, y_, lo).px(x_, y_ - 1, hi)
                    if fn in ("right", "left") and x1 - x0 > 4:
                        rx = rnd.randint(x0 + 2, x1 - 2)
                        t.rect(rx, y0 + 2, rx, y1, "8a4a2a").px(rx + 1, y1 - 1, "a85a30")
            elif detail in ("storm_back", "storm_head"):  # the Great Red Spot on its back: cream and orange streaks swirling round
                x0, y0, x1, y1 = f["top"]
                cx, cy = (x0 + x1) / 2, (y0 + y1) / 2
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        dx, dy = (x - cx) / max(1, x1 - x0) * 2, (y - cy) / max(1, y1 - y0) * 2
                        rr, aa = math.hypot(dx, dy), math.atan2(dy, dx)
                        v = math.sin(aa * 2 + rr * 9)
                        if v > 0.8:
                            t.px(x, y, _mix("ecd2a8", base, 0.2 + 0.4 * min(1, rr)))
                        elif v < -0.9:
                            t.px(x, y, _mix("e0884a", base, 0.3))
                for x0, y0, x1, y1 in sides:
                    t.rect(x0, y0, x1, y0, _mix(hi, "ecd2a8", 0.5))
                    if detail == "storm_head":  # pale freckles along the brow
                        for x in range(x0 + 1, x1, 3):
                            t.px(x, y0 + 2, "ecd2a8")
            elif detail == "gill_slits":  # pale belly, two rows of dark gill slits behind the mouth
                x0, y0, x1, y1 = f["bottom"]
                t.rect(x0, y0, x1, y1, _mix(base, hi, 0.3))
                for y in range(y0, y1 + 1):  # darker towards the rim, a scatter of dusky spots like a manta's
                    for x in range(x0, x1 + 1):
                        e = min(x - x0, x1 - x, y - y0, y1 - y)
                        if e < 4:
                            t.px(x, y, _mix(base, lo, 0.5 - 0.1 * e))
                for _ in range((x1 - x0) * (y1 - y0) // 60):
                    cx, cy = rnd.randint(x0 + 4, x1 - 5), rnd.randint(y0 + (y1 - y0) // 3, y1 - 5)
                    t.rect(cx, cy, cx + rnd.randint(1, 2), cy + rnd.randint(0, 1), _mix(lo, "5a3a2c", 0.5))
                for i in range(5):
                    yy = y0 + int((y1 - y0) * 0.12) + 3 * i
                    for xa, xb in ((x0 + int((x1 - x0) * 0.12), x0 + int((x1 - x0) * 0.32)), (x0 + int((x1 - x0) * 0.68), x0 + int((x1 - x0) * 0.88))):
                        t.rect(xa, yy, xb, yy, "5a3a2c").rect(xa, yy + 1, xb, yy + 1, _mix(base, lo, 0.5))
            elif detail == "storm_organ":  # crystal blisters full of lightning
                for fn, (x0, y0, x1, y1) in f.items():
                    if fn == "bottom":
                        continue
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, STORM_GLOW_HI if (x + 2 * y) % 5 == 0 else STORM_GLOW)
            elif detail == "storm_eye":  # a glowing eye with a dark slit pupil
                for fn in ("front", "right", "left"):
                    x0, y0, x1, y1 = f[fn]
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, STORM_GLOW if (x + y) % 3 else STORM_GLOW_HI)
                    cx = (x0 + x1) // 2
                    t.rect(cx, y0 + 1, cx, y1 - 1, "10141a")
                    g.rect(cx, y0 + 1, cx, y1 - 1, None)
            elif detail == "storm_maw":  # a dark gape with a row of pale teeth, a glow deep inside
                x0, y0, x1, y1 = f["front"]
                t.rect(x0, y0, x1, y1, "1a0a06")
                for x in range(x0, x1 + 1, 2):
                    t.px(x, y0, "f0e6d0")
                cx = (x0 + x1) // 2
                for x in range(cx - 3, cx + 4):
                    glow(x, y1, STORM_GLOW if abs(x - cx) < 2 else "3a6a80")
                x0, y0, x1, y1 = f["top"]
                t.rect(x0, y0, x1, y1, "2a120c")
            elif detail == "storm_lobe":  # a rolled head fin: dark ridges across
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0 + 1, y1, 3):
                        t.rect(x0, y, x1, y, _mix(lo, base, 0.4))
            elif detail == "storm_wing":  # cream bands along the span, lights along the edge; the underside pale with a dark margin
                x0, y0, x1, y1 = f["top"]
                for x in range(x0, x1 + 1):
                    wob = 1.2 * math.sin(x * 0.4)
                    for y in range(y0, y1 + 1):
                        if int((y - y0 + wob) // 4) % 3 == 1:
                            t.px(x, y, _mix("%02x%02x%02x" % t.im.getpixel((x, y))[:3], "ecd2a8", 0.45))
                for x in range(x0 + 1, x1, 3):
                    glow(x, y0, STORM_GLOW)
                x0, y0, x1, y1 = f["bottom"]
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        t.px(x, y, _mix(_SP[0], _SP[2], 0.15 if x0 < x < x1 and y0 < y < y1 else 0.7))
            elif detail == "storm_tail":  # pale rings round the whip
                x0, y0, x1, y1 = f["top"]
                for y in range(y0 + 2, y1, 4):
                    t.rect(x0, y, x1, y, _mix("ecd2a8", base, 0.3))
                for fn in ("right", "left"):
                    x0, y0, x1, y1 = f[fn]
                    for x in range(x0 + 2, x1, 4):
                        t.rect(x, y0, x, y1, _mix("ecd2a8", base, 0.3))
            elif detail == "eel_cells":  # flanks lined with two rows of electric cells, a lit dotted ridge on the back
                for fn in ("right", "left"):
                    x0, y0, x1, y1 = f[fn]
                    for row, yy in enumerate((y0 + (y1 - y0) // 3, y0 + 2 * (y1 - y0) // 3)):
                        for x in range(x0 + 1 + row, x1, 3):
                            t.rect(x - 1, yy - 1, x + 1, yy + 1, lo)
                            glow(x, yy, EEL_GLOW_HI if (x + row) % 2 else EEL_GLOW)
                    t.rect(x0, y1, x1, y1, _mix(_EB[0], base, 0.4))
                x0, y0, x1, y1 = f["top"]
                for y in range(y0, y1 + 1, 2):
                    glow((x0 + x1) // 2, y, EEL_GLOW)
            elif detail == "eel_fin":  # thin membrane, rays, a glowing rim
                for fn, (x0, y0, x1, y1) in f.items():
                    for x in range(x0 + 1, x1, 2):
                        t.rect(x, y0, x, y1, lo)
                    if fn in ("right", "left"):
                        for x in range(x0, x1 + 1):
                            glow(x, y0, EEL_GLOW if x % 2 else EEL_GLOW_HI)
            elif detail == "eel_head":  # a big round eye on each side, cells along the cheek
                for fn in ("right", "left"):
                    x0, y0, x1, y1 = f[fn]
                    ex = x0 + 2 if fn == "right" else x1 - 3
                    t.rect(ex - 1, y0 + 1, ex + 2, y0 + 4, lo)
                    for dx, dy in ((0, 0), (1, 0), (0, 1), (1, 1)):
                        glow(ex + dx, y0 + 2 + dy, EEL_GLOW_HI if (dx, dy) == (0, 0) else EEL_GLOW)
                    t.px(ex + 1, y0 + 3, "05080c")
                    g.rect(ex + 1, y0 + 3, ex + 1, y0 + 3, None)
                    for x in range(x0 + 1, x1, 3):
                        glow(x, y1 - 1, EEL_GLOW)
            elif detail == "eel_rod":  # a little lightning rod of horn, its tip glowing
                for x0, y0, x1, y1 in sides:
                    for y in range(y0, y0 + 3):
                        for x in range(x0, x1 + 1):
                            glow(x, y, EEL_GLOW_HI if y == y0 else EEL_GLOW)
                x0, y0, x1, y1 = f["top"]
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        glow(x, y, EEL_GLOW_HI)
            elif detail == "eel_snout":  # two nostrils
                x0, y0, x1, y1 = f["front"]
                t.px(x0 + 1, y0 + 1, lo).px(x1 - 1, y0 + 1, lo)
            elif detail == "eel_teeth":  # needle teeth along the jaw
                x0, y0, x1, y1 = f["top"]
                t.rect(x0 + 1, y0 + 1, x1 - 1, y1, "2a1a20")
                for y in range(y0, y1 + 1, 2):
                    t.px(x0, y, "ffffff").px(x1, y, "ffffff")
                for x in range(x0, x1 + 1, 2):
                    t.px(x, y0, "ffffff")
            elif detail == "eel_barbel":  # glowing tip
                for x0, y0, x1, y1 in sides:
                    for y in range(y1 - 2, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, EEL_GLOW_HI)
            elif detail == "ice_body":  # clear ammonia ice: light diagonal facets, glinting edges
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            if (x - y) % 4 == 0:
                                t.px(x, y, hi)
                            elif (x + y) % 6 == 0:
                                t.px(x, y, lo)
                    glow(x0, y0, "ffffff")
            elif detail == "ice_wing":  # crystal wing: frosted veins, a glinting rim
                for x0, y0, x1, y1 in (f["top"], f["bottom"]):
                    t.rect(x0, y0, x1, y0, hi).rect(x0, y1, x1, y1, hi)
                    for x in range(x0 + 1, x1, 3):
                        t.rect(x, y0 + 1, x, y1 - 1, _mix(lo, base, 0.5))
                    glow(x1, (y0 + y1) // 2, "ffffff")
            elif detail == "leech_skin":
                def gas_patch(x0, y0, x1, y1):  # the bladder shines through the skin: a glowing patch, brightest in the middle
                    cx, cy, ax, ay = (x0 + x1) / 2, (y0 + y1) / 2, (x1 - x0) / 2 * 0.8 + 0.5, (y1 - y0) / 2 * 0.75 + 0.5
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            dd = ((x - cx) / ax) ** 2 + ((y - cy) / ay) ** 2
                            if dd < 1:
                                glow(x, y, GAS_GLOW_HI if dd < 0.2 or (x * 5 + y * 7) % 11 == 0 else _mix(GAS_GLOW_HI, GAS_GLOW, dd))
  # see-through skin: pale rings round each segment, a darker back stripe, fine veins
                for x0, y0, x1, y1 in sides:
                    for y in range(y0 + 2, y1, 3):
                        t.rect(x0, y, x1, y, _mix(lo, base, 0.4))
                    for x in range(x0, x1 + 1, 4):
                        t.rect(x, y0, x, y0 + 1, lo)
                    if name == "gas_leech":
                        gas_patch(x0, y0, x1, y1)
                x0, y0, x1, y1 = f["top"]
                t.rect((x0 + x1) // 2 - 1, y0, (x0 + x1) // 2, y1, lo)
                if name == "gas_leech":
                    gas_patch(x0 + 1, y0, x1 - 1, y1)
            elif detail == "leech_gas":  # the bladder: glowing orange-yellow gas with pale bubbles
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, GAS_GLOW_HI if (x * 5 + y * 7) % 13 == 0 else base if (x + y) % 3 else GAS_GLOW)
            elif detail == "leech_vent":  # a vent tube: the tip glows
                for x0, y0, x1, y1 in sides:
                    t.rect(x0, y0, x1, y0 + 1, GAS_GLOW)
                    glow(x0, y0, GAS_GLOW_HI)
            elif detail == "leech_mouth":  # red lips with a ring of white teeth round a dark throat
                for x0, y0, x1, y1 in (f["front"], f["back"]):
                    t.rect(x0, y0, x1, y1, base).rect(x0 + 1, y0 + 1, x1 - 1, y1 - 1, "2a0a0a")
                    for x in range(x0, x1 + 1, 2):
                        t.px(x, y0, "ffffff").px(x, y1, "ffffff")
                    for y in range(y0, y1 + 1, 2):
                        t.px(x0, y, "ffffff").px(x1, y, "ffffff")
            elif detail == "leech_eye":  # tiny dark eye spots
                for x0, y0, x1, y1 in sides:
                    t.rect(x0, y0, x1, y1, "0a0806")
            elif detail == "swarm_eyes":  # two deep blue glowing eyes
                x0, y0, x1, y1 = f["front"]
                for ex in (x0, x1 - 1):
                    t.rect(ex, y0 + 1, ex + 1, y0 + 2, "1a4aa0")
                    glow(ex, y0 + 1, "6ac8ff")
            elif detail == "aurora":  # curtain of the aurora: green above, blue, violet, a pink hem; brighter rays
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0, y1 + 1):
                        tt = (y - y0) / max(1, y1 - y0) if fn not in ("top", "bottom") else 0.3
                        i_ = min(len(AURORA) - 2, int(tt * (len(AURORA) - 1)))
                        c = _mix(AURORA[i_], AURORA[i_ + 1], tt * (len(AURORA) - 1) - i_)
                        for x in range(x0, x1 + 1):
                            ray = (x + int(2 * math.sin(y * 0.4))) % 4 == 0
                            glow(x, y, _mix(c, "ffffff", 0.45) if ray else c)
            elif detail == "aurora_hem":  # the lowest curtain: aurora colours, a ragged hem that thins away
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0, y1 + 1):
                        tt = (y - y0) / max(1, y1 - y0) if fn not in ("top", "bottom") else 0.3
                        c = _mix(AURORA[2], AURORA[4], tt)
                        for x in range(x0, x1 + 1):
                            glow(x, y, _mix(c, "ffffff", 0.45) if (x + int(2 * math.sin(y * 0.4))) % 4 == 0 else c)
                    if fn not in ("top", "bottom"):
                        for x in range(x0, x1 + 1):
                            for y in range(y1 - int(3 + 2.5 * math.sin(x * 0.9) + 2 * math.sin(x * 0.37)), y1 + 1):
                                t.im.putpixel((x, y), (0, 0, 0, 0))
                                g.im.putpixel((x, y), (0, 0, 0, 0))
            elif detail == "wraith_hood":  # dark cloth, aurora light at the rim; in front a hollow with two pale eyes
                for x0, y0, x1, y1 in sides:
                    for x in range(x0, x1 + 1):
                        glow(x, y1, AURORA[0] if x % 2 else AURORA[1])
                x0, y0, x1, y1 = f["front"]
                if x1 - x0 > 8:
                    t.rect(x0 + 2, y0 + 2, x1 - 2, y1, "05040c")
                    for ex in (x0 + 3, x1 - 4):
                        glow(ex, y0 + 5, "e8fff8")
                        glow(ex + 1, y0 + 5, "e8fff8")
                        glow(ex, y0 + 6, "9affd8")
                        glow(ex + 1, y0 + 6, "9affd8")
            elif detail == "wraith_claw":  # pale claw, glowing tip
                for x0, y0, x1, y1 in sides:
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            (glow if y > y1 - 2 else t.px)(x, y, "e8fff8" if y > y1 - 2 else _mix("6a5a9a", "c8b8f0", (y - y0) / max(1, y1 - y0)))
            elif detail == "tendril":  # a string of glowing beads
                for x0, y0, x1, y1 in sides:
                    for y in range(y0 + 2, y1 + 1, 4):
                        for x in range(x0, x1 + 1):
                            glow(x, y, JELLY_GLOW if name == "cloud_jelly" else FLOAT_GLOW if name == "floater" else MAGMA)
            elif detail == "warts":  # crusty back: warts with a glowing core, dark crust between
                for x0, y0, x1, y1 in sides + [f["top"]]:
                    for _ in range(max(2, (x1 - x0) * (y1 - y0) // 40)):
                        px, py = rnd.randint(x0 + 1, max(x0 + 1, x1 - 2)), rnd.randint(y0 + 1, max(y0 + 1, y1 - 2))
                        t.px(px - 1, py, lo).px(px + 1, py + 1, lo)
                        glow(px, py, MAGMA if rnd.random() < 0.7 else MAGMA_HI)
                        if rnd.random() < 0.5:
                            glow(px + 1, py, MAGMA_LO)
            elif detail == "tongue":  # hot sticky tongue: glowing tip, glossy streak
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            if (x + y) % 3 == 0:
                                t.px(x, y, hi)
                x0, y0, x1, y1 = f["front"]
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        glow(x, y, "ffb08a")
            elif detail == "basalt_plate":  # the Venus basalt block itself, so that the hidden lurker looks like the floor
                rock_im = Image.open(OUT / "block/venus_basalt.png").convert("RGBA")
                x0, y0, x1, y1 = f["top"]
                t.im.paste(rock_im.crop((0, 0, x1 - x0 + 1, y1 - y0 + 1)), (x0, y0))
                for x0, y0, x1, y1 in sides:
                    t.im.paste(rock_im.crop((0, 0, x1 - x0 + 1, y1 - y0 + 1)), (x0, y0))
                    for x in range(x0, x1 + 1):  # a jagged, darker underside edge
                        for y in range(y1 - rnd.randint(1, 3), y1 + 1):
                            t.px(x, y, "241d19" if y == y1 else "2f2722")
                x0, y0, x1, y1 = f["top"]  # the tell: a faint glow every few pixels along the seam
                for x in range(x0, x1 + 1, 5):
                    glow(x, y0, MAGMA_LO)
                    glow(x1 - (x - x0), y1, MAGMA_LO)
                for y in range(y0 + 2, y1 + 1, 5):
                    glow(x0, y, MAGMA_LO)
                    glow(x1, y, MAGMA_LO)
            elif detail == "seam":  # a thin glowing line, broken here and there
                for x0, y0, x1, y1 in sides:
                    for x in range(x0, x1 + 1):
                        if (x * 5) % 7 < 5:
                            glow(x, y0, MAGMA if (x * 3) % 5 else MAGMA_HI)
            elif detail == "lurker_eyes":  # two big amber eyes and two small ones under the brow
                x0, y0, x1, y1 = f["front"]
                t.rect(x0 + 1, y0, x1 - 1, y0 + 4, "120e0c")
                for ex, big in ((x0 + 2, True), (x1 - 4, True), (x0 + 6, False), (x1 - 7, False)):
                    for dx in range(2 if big else 1):
                        for dy in range(2 if big else 1):
                            glow(ex + dx, y0 + 1 + dy + (0 if big else 1), AMBER)
                    glow(ex, y0 + 1, "ffe2a0")
                t.rect(x0 + 3, y1 - 1, x1 - 3, y1 - 1, "120e0c")
            elif detail == "fang":  # hooked tip glowing hot at the point
                x0, y0, x1, y1 = f["front"]
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        glow(x, y, (FROST_GLOW if (x + y) % 2 else "ffffff") if name == "frost_eater" else MAGMA_HI if (x + y) % 2 else MAGMA)
            elif detail == "toad_eye":  # glowing amber dome, a black vertical slit
                for fn, (x0, y0, x1, y1) in f.items():
                    if fn == "bottom":
                        continue
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, "ffe2a0" if (x - x0, y - y0) == (1, 1) else AMBER if y < y1 else "c07020")
                    if fn in ("front", "top", "back"):
                        mid = (x0 + x1) // 2
                        t.rect(mid, y0, mid, y1, "120806")
                        g.rect(mid, y0, mid, y1, None)
            elif detail == "fangs":
                for x0, y0, x1, y1 in sides:
                    for x in range(x0, x1 + 1, 2):
                        t.px(x, y1, "f0e6d2").px(x, y1 - 1, "f0e6d2")
            elif detail in ("acid_spots", "acid_glands"):  # yellow hide with dark blotches; the sacs glow acid green
                for x0, y0, x1, y1 in sides + [f["top"]]:
                    for _ in range(max(2, (x1 - x0 + 1) * (y1 - y0 + 1) // 18)):
                        px, py = rnd.randint(x0, max(x0, x1 - 1)), rnd.randint(y0, max(y0, y1 - 1))
                        if detail == "acid_glands" and rnd.random() < 0.6:
                            glow(px, py, ACID if rnd.random() < 0.7 else ACID_HI)
                            glow(min(x1, px + 1), py, ACID)
                        else:
                            t.px(px, py, lo).px(min(x1, px + 1), py, lo).px(px, min(y1, py + 1), _mix(lo, base, 0.4))
            elif detail == "acid_eyes":  # a cluster of green eyes over a dark mouth
                x0, y0, x1, y1 = f["front"]
                cx = (x0 + x1) // 2
                for ex, ey, big in ((cx - 3, y0 + 2, True), (cx + 2, y0 + 2, True), (cx - 4, y0 + 5, False), (cx + 4, y0 + 5, False)):
                    for dx in range(2 if big else 1):
                        for dy in range(2 if big else 1):
                            glow(ex + dx, ey + dy, ACID)
                    glow(ex, ey, ACID_HI)
                t.rect(cx - 2, y1 - 2, cx + 2, y1 - 1, "120e06")
            elif detail == "acid_fang":  # dark horn with a drop of glowing acid at the tip
                for fn, (x0, y0, x1, y1) in f.items():
                    if fn not in ("top", "bottom"):
                        glow(x0, y1, ACID)
                        glow(x1, y1, ACID_HI)
            elif detail == "brood_eyes":
                x0, y0, x1, y1 = f["front"]
                for ex in (x0 + 1, x1 - 2):
                    glow(ex, y0 + 1, AMBER)
                    glow(ex + 1, y0 + 1, "ffe2a0")
            elif detail == "mirror":  # polished metal frost: a bright diagonal sheen, pale glints, dark seam at the ring's end
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            d_ = (x - x0 + y - y0) % 9
                            if d_ in (0, 1):
                                t.px(x, y, _mix(hi, "ffffff", 0.5) if d_ == 0 else hi)
                            if (x * 7 + y * 5) % 29 == 0:
                                glow(x, y, "ffffff")
                    if fn not in ("top", "bottom"):
                        t.rect(x0, y1, x1, y1, "20242e")
            elif detail == "frost_crystal":
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, "ffffff" if (x + y) % 3 == 0 else FROST_GLOW if (x - y) % 2 else base)
            elif detail == "frost_maw":  # round throat: teeth around a dark hole with a cold glow inside
                x0, y0, x1, y1 = f["front"]
                cx, cy, rr = (x0 + x1) / 2, (y0 + y1) / 2, min(x1 - x0, y1 - y0) / 2
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        d_ = math.hypot(x - cx, y - cy) / rr
                        if d_ < 0.45:
                            glow(x, y, FROST_GLOW if d_ < 0.25 else "4aa8c8")
                        elif d_ < 0.8:
                            t.px(x, y, "0c0e14")
                        elif (x + y) % 2 == 0:
                            t.px(x, y, "eef4ff")
            elif detail == "mantis_eye":  # big compound eye: glowing facets in a dark grid, a bright pseudo-pupil
                for fn, (x0, y0, x1, y1) in f.items():
                    if fn == "bottom":
                        continue
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            if (x + y) % 3 == 0 or y % 3 == 0:
                                t.px(x, y, "0c0e14")
                            else:
                                glow(x, y, FROST_GLOW if (x * 3 + y) % 5 else "ffffff")
                    cx, cy = (x0 + x1) // 2, (y0 + y1) // 2
                    t.rect(cx, cy, cx + 1, cy + 1, "0c0e14")
            elif detail == "scythe":  # blade of a scythe arm: crystal with a white glowing cutting edge and teeth
                for x0, y0, x1, y1 in sides:
                    t.rect(x0, y0, x0, y1, "ffffff")
                    for y in range(y0, y1 + 1):
                        glow(x0, y, "ffffff" if y % 2 else FROST_GLOW)
                        if y % 4 == 0:
                            glow(x0 + 1, y, "ffffff")
            elif detail == "frost_heart":  # a cold core with tellurium crystals showing through the plates
                x0, y0, x1, y1 = f["front"]
                cx, cy = (x0 + x1) / 2, (y0 + y1) / 2
                for y in range(y0, y1 + 1):
                    for x in range(x0, x1 + 1):
                        d_ = math.hypot(x - cx, (y - cy) * 1.1) + rnd.random() * 2
                        if d_ < 4:
                            glow(x, y, "ffffff" if d_ < 2 else FROST_GLOW)
                        elif d_ < 8:
                            glow(x, y, "4aa8c8" if rnd.random() < 0.75 else "2c6e8a")
                        elif d_ < 10:
                            t.px(x, y, "0c0e14")
            elif detail in ("cracks", "magma_face", "magma_mouth", "magma_heart"):
                def crack(x0, y0, x1, y1, n):
                    """A glowing fissure: wanders mostly downwards, dark lips beside the hot core."""
                    x, y = rnd.randint(x0 + 1, max(x0 + 1, x1 - 1)), rnd.randint(y0, max(y0, (y0 + y1) // 2))
                    for i in range(n):
                        if not (x0 <= x <= x1 and y0 <= y <= y1):
                            break
                        if x + 1 <= x1:
                            t.px(x + 1, y, "2a120c")
                        glow(x, y, MAGMA_HI if i % 5 == 2 else MAGMA if i % 3 else MAGMA_LO)
                        x, y = x + rnd.choice((-1, 0, 0, 1)), y + rnd.choice((0, 1, 1))
                for x0, y0, x1, y1 in sides + [f["top"]]:
                    for _ in range(max(1, (x1 - x0) * (y1 - y0) // 180)):
                        crack(x0, y0, x1, y1, rnd.randint(6, 16))
                if detail == "magma_face":  # deep sockets with slit eyes, a crack down the brow
                    x0, y0, x1, y1 = f["front"]
                    cx = (x0 + x1) // 2
                    for ex in (cx - 9, cx + 4):
                        t.rect(ex - 1, y0 + 9, ex + 6, y0 + 13, "1a0c08")
                        for x in range(ex, ex + 5):
                            glow(x, y0 + 11, MAGMA_HI if ex + 1 <= x <= ex + 3 else MAGMA)
                        glow(ex + 2, y0 + 10, MAGMA)
                elif detail == "magma_mouth":  # a glowing gap between broken teeth
                    x0, y0, x1, y1 = f["front"]
                    t.rect(x0 + 2, y0, x1 - 2, y0 + 3, "1a0c08")
                    for x in range(x0 + 3, x1 - 2):
                        glow(x, y0 + 2, MAGMA if x % 3 else MAGMA_HI)
                    for x in range(x0 + 3, x1 - 2, 3):
                        t.px(x, y0, "8a7a6a").px(x, y0 + 1, "6e5e50")
                elif detail == "magma_heart":  # molten core showing through the broken plate
                    x0, y0, x1, y1 = f["front"]
                    cx, cy = (x0 + x1) // 2, (y0 + y1) // 2
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            d = ((x - cx) ** 2 + ((y - cy) * 1.2) ** 2) ** 0.5 + rnd.random() * 2.5
                            if d < 5:
                                glow(x, y, "fff2c0" if d < 2 else MAGMA_HI)
                            elif d < 9:
                                glow(x, y, MAGMA if rnd.random() < 0.8 else MAGMA_LO)
                            elif d < 10.5:
                                t.px(x, y, "2a120c")
            elif detail == "screen":  # controller panel: dark screen, green running light (oil rigs)
                x0, y0, x1, y1 = f["front"]
                t.rect(x0 + 2, y0 + 2, x1 - 2, y1 - 6, DEEP)
                for y in range(y0 + 4, y1 - 7, 2):  # lines of green text
                    for x in range(x0 + 4, x1 - 4 - rnd.randint(0, 6)):
                        if rnd.random() < 0.75:
                            glow(x, y, "2fae68")
                glow(x1 - 4, y1 - 3, GREEN)
                glow(x1 - 5, y1 - 3, GREEN)
                glow(x0 + 3, y1 - 3, AMBER)
            elif detail and detail.startswith("socket_"):  # port marker: coloured ring around a dark socket
                ring, mid = {"socket_energy": (RED, "ffe27a"), "socket_oil": ("4a3524", "141110"),
                             "socket_fuel": (FUEL_LO, FUEL), "socket_oxygen": ("e4e7ec", "8fb8ff"),
                             "socket_water": ("3a78c9", BLUE)}[detail]
                for x0, y0, x1, y1 in (f["front"], f["back"]) if detail != "socket_water" else (f["top"],):
                    cx, cy = (x0 + x1) // 2, (y0 + y1) // 2
                    t.rect(cx - 5, cy - 5, cx + 5, cy + 5, EDGE).rect(cx - 4, cy - 4, cx + 4, cy + 4, ring)
                    t.rect(cx - 2, cy - 2, cx + 2, cy + 2, mid)
            elif detail == "stripes":  # hazard stripes along the top of the sides
                for x0, y0, x1, y1 in sides:
                    for x in range(x0, x1 + 1):
                        for y in range(y0, min(y1, y0 + 5) + 1):
                            t.px(x, y, AMBER if (x + y) // 3 % 2 else "26282c")
            elif detail == "grate":  # walkway grating: light bars over dark holes
                for x0, y0, x1, y1 in (f["top"], f["bottom"]):
                    for y in range(y0 + 1, y1):
                        for x in range(x0 + 1, x1):
                            t.px(x, y, hi if x % 3 == 0 or y % 3 == 0 else lo)
            elif detail == "vents":  # cooling slats on the sides
                for x0, y0, x1, y1 in sides:
                    for y in range(y0 + 4, y1 - 3, 3):
                        t.rect(x0 + 3, y, x1 - 3, y, "1d2026")
            elif detail == "fire":  # burner window on the front: glowing grate
                x0, y0, x1, y1 = f["front"]
                t.rect(x0 + 6, y0 + 6, x1 - 6, y1 - 10, DEEP)
                for x in range(x0 + 7, x1 - 6):
                    for y in range(y0 + 7, y1 - 10):
                        glow(x, y, "ffb347" if (x + y) % 3 else "ff6a2a")
                for x in range(x0 + 9, x1 - 6, 4):
                    t.rect(x, y0 + 7, x, y1 - 11, "2a2a2e")
            elif detail == "flame":  # flare flame, every face glowing
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, "fff2a8" if (y - y0) > (y1 - y0) * 0.6 else "ffb347" if (x + y) % 2 else "ff7a2a")
            elif detail == "water":  # see-through water (the electrolyzer renders translucent), a bright rippled surface
                for fn, (x0, y0, x1, y1) in f.items():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            c = hi if fn == "top" and (x * 3 + y * 5) % 11 < 3 else base
                            t.px(x, y, c + ("b4" if fn == "top" else "78"))
                    if fn not in ("top", "bottom"):
                        t.rect(x0, y0, x1, y0 + 1, hi + "d0")
            elif detail == "bubble":
                for x0, y0, x1, y1 in f.values():
                    t.rect(x0, y0, x1, y1, base + "c8")
                    t.px(x0, y0, "ffffff")
            elif detail == "coils":  # copper pipe wound round and round, the heat glowing between the turns
                for x0, y0, x1, y1 in sides:
                    for y in range(y0 + 1, y1):
                        for x in range(x0, x1 + 1):
                            turn = (y - y0) % 6
                            if turn == 0:
                                glow(x, y, "ff8a2a" if (x + y) % 5 else "ffc060")
                            else:
                                t.px(x, y, (hi, base, base, lo, _mix(lo, "000000", 0.3))[turn - 1])
            elif detail == "led":  # warning light: every face glowing
                for x0, y0, x1, y1 in f.values():
                    for y in range(y0, y1 + 1):
                        for x in range(x0, x1 + 1):
                            glow(x, y, "ff6a5a" if (x + y) % 2 else "e0402a")
            elif detail == "seismo":  # recorder screen: a green trace with one big spike
                x0, y0, x1, y1 = f["front"]
                t.rect(x0, y0, x1, y1, DEEP)
                mid = (y0 + y1) // 2
                for x in range(x0 + 1, x1):
                    glow(x, mid + (x - x0) % 2, "46c46a")
                    if x - x0 == 3:
                        for y in range(y0 + 1, y1):
                            glow(x, y, "46c46a")
            elif detail == "bands":  # horizontal tank: welded rings around it
                for fn in ("right", "left", "top", "bottom"):
                    x0, y0, x1, y1 = f[fn]
                    for i in range(15, (x1 - x0 if fn in ("right", "left") else y1 - y0) - 4, 16):
                        if fn in ("right", "left"):
                            t.rect(x0 + i, y0 + 1, x0 + i, y1 - 1, lo).rect(x0 + i + 1, y0 + 1, x0 + i + 1, y1 - 1, hi)
                        else:
                            t.rect(x0 + 1, y0 + i, x1 - 1, y0 + i, lo).rect(x0 + 1, y0 + i + 1, x1 - 1, y0 + i + 1, hi)
            elif detail == "rings":  # upright column: welded rings, a hazard band at the foot
                for x0, y0, x1, y1 in sides:
                    for y in range(y0 + 23, y1 - 4, 24):
                        t.rect(x0 + 1, y, x1 - 1, y, lo).rect(x0 + 1, y + 1, x1 - 1, y + 1, hi)
                    for x in range(x0, x1 + 1):
                        for y in range(y1 - 5, y1 + 1):
                            t.px(x, y, AMBER if (x + y) // 3 % 2 else "26282c")
            elif detail == "ladder":  # rails and rungs, open in between
                for x0, y0, x1, y1 in (f["front"], f["back"]):
                    t.rect(x0, y0, x1, y1, None)
                    t.rect(x0, y0, x0 + 1, y1, hi).rect(x1 - 1, y0, x1, y1, lo)
                    for y in range(y0 + 2, y1, 6):
                        t.rect(x0 + 2, y, x1 - 2, y, base)
            elif detail in ("rags", "hood"):
                for x0, y0, x1, y1 in sides:
                    for x in range(x0, x1 + 1):
                        for y in range(y1 - rnd.randint(0, 3), y1 + 1):
                            t.im.putpixel((x, y), (0, 0, 0, 0))  # frayed hem
                if detail == "hood":
                    x0, y0, x1, y1 = f["front"]
                    t.rect(x0 + 2, y0 + 3, x1 - 2, y1 - 1, "1d1b18")
                    for ex in (x0 + 3, x1 - 4):  # two cold eyes deep in the hood
                        for ey in (y0 + 6, y0 + 7):
                            glow(ex, ey, "bfe6ff")
                            glow(ex + 1, ey, "bfe6ff")
        if name == "dust_wraith":  # half see-through dust, the eyes stay solid
            for y in range(t.im.height):
                for x in range(t.im.width):
                    r_, g_, b_, a_ = t.im.getpixel((x, y))
                    if a_ and (r_, g_, b_) != (0xbf, 0xe6, 0xff):
                        t.im.putpixel((x, y), (r_, g_, b_, 150))
        if name in ("ice_swarmer", "aurora_wraith"):  # 13z2: ice and aurora are see-through, eyes and heart stay solid
            for y in range(t.im.height):
                for x in range(t.im.width):
                    r_, g_, b_, a_ = t.im.getpixel((x, y))
                    if a_ and (r_, g_, b_) not in ((0xe8, 0xff, 0xf8), (0xbf, 0xf4, 0xff), (0xff, 0xff, 0xff), (0x6a, 0xc8, 0xff), (0x1a, 0x4a, 0xa0)):
                        t.im.putpixel((x, y), (r_, g_, b_, 130 if name == "aurora_wraith" else 170))
        if name == "rime_drifter":  # ice jelly: see-through except the glowing heart
            for y in range(t.im.height):
                for x in range(t.im.width):
                    r_, g_, b_, a_ = t.im.getpixel((x, y))
                    if a_ and not g.im.getpixel((x, y))[3]:
                        t.im.putpixel((x, y), (r_, g_, b_, 160))
        if name in ("glow_moth", "glow_burrower", "lightning_eel", "storm_leviathan", "knob_lurker", "lantern_jelly", "needle_walker", "ember_star", "filing_swarm", "tipping_slab", "spoke_fan", "shroud"):  # spent moth, burrower cooled in the night: the glow only smoulders, one pixel in four
            td, gd = Tex(grid * k, height * k, fill=None), Tex(grid * k, height * k, fill=None)
            td.im = t.im.copy()
            if name == "ember_star":  # cooled through: grey stone inside and out
                td.im.paste(Image.merge("RGBA", [*[ImageEnhance.Brightness(t.im.convert("L")).enhance(v) for v in (0.8, 0.75, 0.72)], t.im.getchannel("A")]))
            for y in range(t.im.height):
                for x in range(t.im.width):
                    if g.im.getpixel((x, y))[3]:
                        c = _mix("%02x%02x%02x" % t.im.getpixel((x, y))[:3], WING if name == "glow_moth" else "18202e" if name in ("lightning_eel", "storm_leviathan", "knob_lurker", "lantern_jelly", "shroud") else "2e2a28" if name == "ember_star" else "3a1a10", 0.75 if name != "ember_star" else 0.95)
                        td.px(x, y, c)
                        if (x + y) % 4 == 0:
                            gd.px(x, y, c)
            td.save(f"{folder}/{name}_dim")
            gd.save(f"{folder}/{name}_dim_glowmask")
        if name in ("colossus", "crust_raft"):  # the hungry raft: its seams flare. 17l: the cracks glow stronger each phase - cooled dark red (1), as painted (2), white-hot and wider (3)
            hexc = lambda px: "%02x%02x%02x" % px[:3]
            rims = [_mix(c[1], "a09488", 0.25) for c in (_IB, _IBR)]
            for suffix, hot in ((("_cool", False), ("_hot", True)) if name == "colossus" else (("_hot", True),)):
                tp, gp = Tex(grid * k, height * k, fill=None), Tex(grid * k, height * k, fill=None)
                tp.im = t.im.copy()
                for y in range(t.im.height):
                    for x in range(t.im.width):
                        if not g.im.getpixel((x, y))[3]:
                            if name == "crust_raft" and hexc(t.im.getpixel((x, y))) in rims:  # the edge of every plate lights up: get off or feed it
                                tp.px(x, y, MAGMA_HI if (x + y) % 3 else MAGMA)
                                gp.px(x, y, MAGMA_HI if (x + y) % 3 else MAGMA)
                            continue
                        c = _mix(hexc(t.im.getpixel((x, y))), "fff2c0" if hot else "4a1408", 0.45 if hot else 0.7)
                        tp.px(x, y, c)
                        if hot or (x + y) % 2 == 0:  # cooled: only every other pixel still glows
                            gp.px(x, y, c)
                        lip = (x + 1, y)  # crack() darkens the pixel right of each hot one: phase 3 opens it up
                        if hot and lip[0] < t.im.width and not g.im.getpixel(lip)[3] and hexc(t.im.getpixel(lip)) == "2a120c":
                            tp.px(*lip, MAGMA_LO)
                            gp.px(*lip, MAGMA_LO)
                tp.save(f"{folder}/{name}{suffix}")
                gp.save(f"{folder}/{name}{suffix}_glowmask")
        if name == "hippocamp":  # the team of the god of the sea: the same of light and foam
            tl, gl = Tex(grid * k, height * k, fill=None), Tex(grid * k, height * k, fill=None)
            for y in range(t.im.height):
                for x in range(t.im.width):
                    r_, g_, b_, a_ = t.im.getpixel((x, y))
                    if a_:
                        c = _mix("1f7fb0", "f2ffff", (r_ * 3 + g_ * 5 + b_ * 2) / 2550 * 1.25 - 0.1)
                        tl.px(x, y, c + "d0")
                        gl.px(x, y, c + "b0")
            tl.save(f"{folder}/sea_steed")
            gl.save(f"{folder}/sea_steed_glowmask")
        if name == "sea_god":  # asleep (_dim) nothing on him glows; when he moves, light runs out along his veins (_run0 to _run3)
            hexc = lambda px: "%02x%02x%02x" % px[:3]
            td, gd = Tex(grid * k, height * k, fill=None), Tex(grid * k, height * k, fill=None)
            td.im = t.im.copy()
            for y in range(t.im.height):
                for x in range(t.im.width):
                    if g.im.getpixel((x, y))[3]:
                        td.px(x, y, _mix(hexc(t.im.getpixel((x, y))), "0e2a3c", 0.66))
            gd.px(0, 0, "0e2a3c")  # GeckoLib wants a mask for every texture
            td.save(f"{folder}/{name}_dim")
            gd.save(f"{folder}/{name}_dim_glowmask")
            for i in range(4):
                tr, gr = Tex(grid * k, height * k, fill=None), Tex(grid * k, height * k, fill=None)
                tr.im, gr.im = t.im.copy(), g.im.copy()
                for (x, y), at in veins.items():
                    near = 1 - min(abs(at - i / 4), abs(at - 1 - i / 4), abs(at + 1 - i / 4)) / 0.2
                    if near > 0 and t.im.getpixel((x, y))[3]:
                        c = _mix("2f9cb8", "d8ffff", near)
                        tr.px(x, y, c)
                        gr.px(x, y, c)
                tr.save(f"{folder}/{name}_run{i}")
                gr.save(f"{folder}/{name}_run{i}_glowmask")
        if name in CREW_MOBS:  # asleep (_dim): eyes shut
            td = Tex(grid * k, height * k, fill=None)
            td.im = t.im.copy()
            for (x, y), c in veins.items():
                td.px(x, y, c)
            td.save(f"{folder}/{name}_dim")
            g.save(f"{folder}/{name}_dim_glowmask")
        if name in TRANSLUCENT_MOBS:  # see-through except where it glows
            for y in range(t.im.height):
                for x in range(t.im.width):
                    c = t.im.getpixel((x, y))
                    if c[3] == 255 and g.im.getpixel((x, y))[3] == 0:
                        t.im.putpixel((x, y), c[:3] + (215 if name == "gas_leech" else 150,))  # the leech: swollen skin, see-through only a little (dark on the deck at 150)
        t.save(f"{folder}/{name}")
        mask = OUT / f"{folder}/{name}_glowmask.png"
        if g.im.getbbox():
            g.save(f"{folder}/{name}_glowmask")
        elif mask.exists():
            mask.unlink()

# spawn eggs: (shell, light, dark, spots) per dungeon mob; 26.3 draws every egg from its own texture
EGGS = {"shadow_shard": (SHADE, SHADE_HI, SHADE_LO, "8a5cff"), "regolith_mite": (MITE, MITE_HI, MITE_LO, AMBER), "basalt_guardian": (BAS, BAS_HI, BAS_LO, GLOW),
        "selenite_wisp": (SEL, SEL_HI, SEL_LO, "7fc9b4"), "dust_wraith": (DUST, DUST_HI, DUST_LO, "bfe6ff"),
        "rust_crawler": (HEM, HEM_HI, HEM_LO, RUST), "tube_worm": (WORM, WORM_HI, WORM_LO, "3a1414"),
        "dust_weaver": (WEAV, WEAV_HI, WEAV_LO, "3a2a1e"), "rime_drifter": (RIME, RIME_HI, RIME_LO, "4f9cb8"),
        "air_newt": (NEWT, NEWT_HI, NEWT_LO, GILL), "glow_moth": (MOTH, MOTH_HI, MOTH_LO, VEIN),
        "boulder_roller": (PRK, PRK_HI, PRK_LO, MAGMA), "dust_hopper": (HOP, HOP_HI, HOP_LO, HOP_EYE),
        "glow_burrower": (*_GS, MAGMA), "cliff_strider": (*_SS, _SH[0]), "ash_spitter": (*_AA, MAGMA),
        "graphite_eater": (*_EG, EATER_EYE), "hollow_snail": (*_SC, _SB[0]),
        "cloud_jelly": (*_JB, JELLY_GLOW), "glow_ray": (*_RB, MAGMA), "lava_slinger": (*_LB, MAGMA), "crevice_lurker": (*_KS, MAGMA_LO),
        "acid_runner": (*_AY, ACID), "rift_brood": (*_BS, AMBER), "frost_eater": (*_FS, FROST_GLOW),
        "floater": (*_FB, FLOAT_GLOW), "sinkling": (*_SK, "ffffff"), "cloud_hunter": (*_HB, "7fe8ff"),
        "deep_eater": (*_DP, MAGMA), "lightning_eel": (*_EE, EEL_GLOW), "ice_swarmer": (*_IC, "6ac8ff"), "aurora_wraith": (*_AV, AURORA[0]), "gas_leech": (*_GL, GAS_GLOW),
        "knob_lurker": (*_KI, "6ac8ff"), "mirror_beetle": (*_MRS, _MRB[0]), "frost_tick": (*_TKS, _TKB[0]), "crater_leaper": (*_CLF, _CLH[0]),
        "lantern_jelly": (*_LJ, LANTERN_HI), "vent_crab": (*_VR, _VC[1]), "echo_hunter": (*_EHP, ECHO), "rift_eel": (*_RE, _REJ[1]), "plume_colony": (*_PT, _PR[0]),
        "crust_raft": (*_IB, MAGMA), "needle_walker": (*_INR, _ISU[0]), "ember_star": (*_IFL, MAGMA_HI), "cinder_hoop": (*_IBR, MAGMA_LO),
        "rift_spanner": (*_GSK, _GHEART[0]), "filing_swarm": (*_GFE, "ff5a3a"), "tipping_slab": (*_GICE, _GFL[0]), "light_kite": (*_GRK, "ff3a6a"),
        "shepherd_moon": (*_RIC, _RGO[0]), "bolas": (*_RSI, _RIC[1]), "spoke_fan": (*_RFR, "b8a0ff"), "helmling": (*_RHS, _RHO[0]),
        "dune_skiff": (*_TSA, _TVE), "samara": (*_TWI, "ff5a3c"), "magic_island": (*_TFO, "e0b060"), "canyon_piper": (*_TBA, _THO[1]), "spark_train": (*_TGL, _TSK),
        "rivetling": (*_URM, _URE[0]), "fold_crane": (*_UCR, _UCV[0]), "mirror_image": (*_UIM, _UIS), "toppler": (*_URF, _UHE[0]),
        "front_rider": (*_NBD, "f0643c"), "shroud": (*_NCL, "9fe4f0"), "ice_borer": (*_NSC, _NSR[1]), "hippocamp": (*_NHI, _NHM[0]), "siren": (*_NHR, _NLP[0]), "sea_god": (*_DSK, _DGO[0]),
        "namazu": (*_NZ, _NZE[0]), "akupara": (*_AK, _AKN[0]), "vodyanoy": (*_VO, _VOG[0]), "ilomba": (*_IL, _ILD[0]), "triton": (*_TT, _TO[1])}


def eggs():
    """Spawn egg textures plus their item model and model definition (items/, models/item/)."""
    import json
    for name, (shell, light, dark, spot) in EGGS.items():
        t = Tex(fill=None)
        rnd = random.Random(name)
        def inside(x, y):
            """Egg outline: ellipse 2..31 high, narrower towards the top."""
            t_ = (y + 0.5 - 16.5) / 15
            if abs(t_) >= 1:
                return False
            half = 12 * (1 - t_ * t_) ** 0.5 * min(1, 0.78 + 0.3 * (y - 1) / 30)
            return abs(x + 0.5 - 16) <= half
        for y in range(S):
            for x in range(S):
                if not inside(x, y):
                    continue
                edge = not all(inside(x + dx, y + dy) for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)))
                c = dark if edge else light if (x - 11) ** 2 + (y - 9) ** 2 < 20 else dark if x + y > 40 else shell
                t.px(x, y, c)
        for _ in range(7):  # spots
            cx, cy = rnd.randint(7, 24), rnd.randint(8, 28)
            for dx, dy in ((0, 0), (1, 0), (0, 1), (1, 1)):
                if inside(cx + dx, cy + dy) and inside(cx + dx + 1, cy + dy + 1) and inside(cx + dx - 1, cy + dy - 1):
                    t.px(cx + dx, cy + dy, spot)
        t.px(10, 7, "ffffff").px(9, 8, "ffffff")  # gloss
        item = f"{name}_spawn_egg"
        t.save(f"item/{item}")
        a = OUT.parent
        (a / f"items/{item}.json").write_text(json.dumps({"model": {"type": "minecraft:model", "model": f"spacers:item/{item}"}}, indent=2) + "\n")
        (a / f"models/item/{item}.json").write_text(json.dumps({"parent": "minecraft:item/generated", "textures": {"layer0": f"spacers:item/{item}"}}, indent=2) + "\n")


def heat_shield():
    """Teil 11b: black ceramic tiles (like a shuttle's belly) in a thin titanium frame."""
    rnd = random.Random(31)
    t = Tex(fill="b9c2cc")
    t.rect(0, 0, S - 1, 0, "dfe6ee").rect(0, 0, 0, S - 1, "dfe6ee").rect(0, S - 1, S - 1, S - 1, "6f7a87").rect(S - 1, 0, S - 1, S - 1, "6f7a87")
    for ty in range(2):
        for tx in range(2):
            x0, y0 = 2 + tx * 14, 2 + ty * 14
            base = rnd.choice(("1d1f23", "202328", "1a1c20"))
            t.rect(x0, y0, x0 + 13, y0 + 13, base)
            t.rect(x0, y0, x0 + 13, y0, "3a3e45").rect(x0, y0, x0, y0 + 13, "3a3e45")
            t.rect(x0, y0 + 13, x0 + 13, y0 + 13, "0e0f12").rect(x0 + 13, y0, x0 + 13, y0 + 13, "0e0f12")
            for _ in range(6):  # scorch specks
                t.px(rnd.randrange(x0 + 2, x0 + 12), rnd.randrange(y0 + 2, y0 + 12), rnd.choice(("2b2e34", "15171a")))
    t.save("block/heat_shield")


def core_items():
    """Teil 12b rewards: moon core (glowing purple heart in a cage of dark plates) and the core trophy's icon."""
    import json
    for name, foot in (("moon_core", False), ("core_trophy", True)):
        t = Tex(fill=None)
        cy = 13 if foot else 16
        r = 10 if foot else 12
        for y in range(S):
            for x in range(S):
                d = ((x + 0.5 - 16) ** 2 + (y + 0.5 - cy) ** 2) ** 0.5
                if d > r:
                    continue
                if d < r * 0.55:  # the heart
                    t.px(x, y, "ffffff" if d < r * 0.12 else PURPLE_HI if d < r * 0.3 else PURPLE)
                elif (x + y) % 7 == 0 or (x - y) % 7 == 0:  # glowing joints of the plates
                    t.px(x, y, GLOW)
                else:
                    t.px(x, y, "4a4b52" if x + y < 30 else "2b2b31" if d < r - 1 else "1b1b1f")
        if foot:
            t.rect(9, 25, 22, 26, "45454c").rect(7, 27, 24, 29, "34343a").rect(7, 29, 24, 29, "26262b")
        else:
            t.px(11, 9, "ffffff").px(12, 10, "f4fffb")  # gloss
        t.save(f"item/{name}")
        a = OUT.parent
        (a / f"items/{name}.json").write_text(json.dumps({"model": {"type": "minecraft:model", "model": f"spacers:item/{name}"}}, indent=2) + "\n")
        (a / f"models/item/{name}.json").write_text(json.dumps({"parent": "minecraft:item/generated", "textures": {"layer0": f"spacers:item/{name}"}}, indent=2) + "\n")


def mars():
    """Mars surface (docs/planeten/mars.md): rust-red dust, dark basalt sand, red-brown basalt, pale layered mudstone, polar ices."""
    rock("mars_sand", "b5603a", 8, 21, ("9c4e2e", "c9774f"))
    rock("basalt_sand", "3d3a3a", 6, 22, ("2c2a2a", "565151"))
    rock("mars_stone", "8a4a33", 8, 23, ("6f3a28", "a35d42"))
    rock("polar_ice", "dce8ef", 5, 24, ("c4d6e2", "f2f7fa"))
    rock("dry_ice", "eef3f7", 4, 25, ("ffffff", "d4dee8", "e2ebf2"))
    rnd = random.Random(26)
    m = Tex()  # mudstone: thin pale layers
    for y in range(S):
        base = rgb(("c4926b", "b07e58", "caa07c", "a8744f")[(y // 3 + (y // 7)) % 4])
        for x in range(S):
            d = rnd.randint(-5, 5)
            m.im.putpixel((x, y), (base[0] + d, base[1] + d, base[2] + d, 255))
    m.save("block/mars_mudstone")
    c = Tex()  # cobblestone: rounded stones with dark joints, rows offset
    c.im = Image.open(OUT / "block/mars_stone.png").convert("RGBA")
    for row in range(4):
        y0, off = row * 8, (row % 2) * 5
        c.rect(0, y0, S - 1, y0, "4f2a1d")
        for k in range(4):
            x = (k * 9 + off + rnd.randint(-1, 1)) % S
            c.rect(x, y0, x, y0 + 7, "4f2a1d")
            c.px((x + 1) % S, y0 + 1, "b56d50")
    c.save("block/mars_cobblestone")
    b = Tex(fill="7d4430")  # bricks
    for row in range(4):
        y0, off = row * 8, (row % 2) * 8
        b.rect(0, y0, S - 1, y0, "4a261a").rect(0, y0 + 1, S - 1, y0 + 1, "96563d")
        for k in range(2):
            x = (k * 16 + off) % S
            b.rect(x, y0, x, y0 + 7, "4a261a")
    b.save("block/mars_bricks")
    ore("hematite_ore", "mars_stone", ("3b3b45", "5a5a66", "8a8a99"), 27)
    ore("olivine_ore", "mars_stone", ("6b8e23", "8fae3a", "4f6b1a"), 28)
    ore("perchlorate_sand", "mars_sand", ("f2f2e6", "dcdcd0", "ffffff"), 29)
    g = Tex(fill=None)  # olivine: green gem
    g.rect(11, 8, 20, 23, "6b8e23").rect(8, 11, 23, 20, "6b8e23").rect(12, 9, 15, 12, "a9c94f").rect(9, 12, 11, 15, "8fae3a")
    g.rect(19, 19, 22, 20, "4f6b1a").rect(17, 21, 20, 22, "4f6b1a").px(13, 10, "e6f5b0")
    g.save("item/olivine")
    q = Tex(fill=None)  # perchlorate: small white crystals
    for x, y, h in ((9, 14, 9), (14, 10, 13), (19, 13, 10), (12, 18, 6), (21, 19, 5)):
        q.rect(x, y, x + 2, y + h, "e8e8dc").rect(x, y, x, y + h, "ffffff").rect(x + 2, y + 1, x + 2, y + h, "c4c4b6")
    q.save("item/perchlorate")
    w = Tex(fill=None)  # dust web: rust-coloured strands, radial and in rings
    for a in range(8):
        ang = a * math.pi / 4 + 0.2
        for r in range(2, 16):
            w.px(int(16 + r * math.cos(ang)), int(16 + r * math.sin(ang)), "c9a27a")
    for r in (5, 9, 13):
        for a in range(64):
            ang = a * 2 * math.pi / 64
            if a % 8 != 3:
                w.px(int(16 + r * math.cos(ang)), int(16 + r * math.sin(ang)), "b88a5e")
    w.save("block/dust_web")


def phobos():
    """Phobos and Deimos (docs/planeten/phobos.md): very dark red-grey dust, bluish fresh dust, dark porous rock, chondrite."""
    rock("phobos_dust", "5c4f47", 6, 41, ("4a3f39", "6e6058"))
    rock("phobos_blue_dust", "53575c", 6, 42, ("44484d", "65696f"))
    rock("phobos_stone", "443c37", 7, 44, ("352f2b", "554b45"))
    rnd = random.Random(43)
    t = Tex()  # porous rock: dark pits with a lit lower lip
    t.im = Image.open(OUT / "block/phobos_stone.png").convert("RGBA")
    for _ in range(14):
        x, y = rnd.randrange(S - 1), rnd.randrange(S - 1)
        t.px(x, y, "221e1b")
        t.px(x + 1, y, "2b2622")
        t.px(x, y + 1, "5e544d")
    t.save("block/phobos_stone")
    ore("chondrite_ore", "phobos_stone", ("151515", "262626", "a39a8a"), 45)


def lava_blob():
    """Glowing lava blobs of a Venus eruption (Teil 13m, client/LavaParticles): a white-hot core, orange body and a
    dark crusty rim, ragged so a stream of them reads as liquid; tinted darker in game as they cool."""
    import numpy as np
    rnd = np.random.default_rng(77)
    n = 16
    ys, xs = (np.mgrid[0:n, 0:n] + 0.5) / n * 2 - 1
    ang = np.arctan2(ys, xs)
    for k in range(4):
        wob = sum(rnd.uniform(0.04, 0.1) * np.cos(m * ang + rnd.uniform(0, 6.3)) for m in (2, 3, 5))
        r = np.sqrt(xs ** 2 + ys ** 2) / (0.86 + wob)
        heat = np.clip(1 - r, 0, 1) + rnd.normal(0, 0.08, (n, n))
        core, mid, rim, crust = (np.array(c, float) for c in ((255, 244, 170), (255, 150, 35), (205, 62, 12), (95, 28, 10)))
        col = np.where(heat[..., None] > 0.4, core, np.where(heat[..., None] > 0.15, mid, rim))
        col = np.where((heat[..., None] < 0.08) & (rnd.random((n, n, 1)) < 0.3), crust, col)
        a = (r < 1).astype(float) * 255
        im = np.dstack([col, a]).astype(np.uint8)
        Image.fromarray(im, "RGBA").save(OUT / f"particle/lava_blob_{k}.png")


def ash_puff():
    """Billows of a Venus ash plume (Teil 13m, client/LavaParticles.Puff): white (tinted in game), lumpy, and fading
    to nothing well inside the square so no hard rim shows even at full opacity."""
    import numpy as np
    rnd = np.random.default_rng(91)
    n = 32
    ys, xs = (np.mgrid[0:n, 0:n] + 0.5) / n * 2 - 1
    ang = np.arctan2(ys, xs)
    for k in range(4):
        wob = sum(rnd.uniform(0.03, 0.08) * np.cos(m * ang + rnd.uniform(0, 6.3)) for m in (2, 3, 5))
        r = np.sqrt(xs ** 2 + ys ** 2) / (0.85 + wob)
        lumps = np.zeros((n, n))
        for _ in range(7):  # a few overlapping round lumps make it look like a billow, not a disc
            cx, cy, rr = rnd.uniform(-0.4, 0.4), rnd.uniform(-0.4, 0.4), rnd.uniform(0.3, 0.55)
            lumps = np.maximum(lumps, np.clip(1 - ((xs - cx) ** 2 + (ys - cy) ** 2) / rr ** 2, 0, 1))
        a = np.clip(1 - r ** 2, 0, 1) ** 2 * (0.55 + 0.45 * lumps)
        lum = 0.78 + 0.22 * lumps - 0.12 * np.clip(ys, 0, 1)  # lit from above, a little darker underneath
        im = np.dstack([np.clip(lum, 0, 1) * 255] * 3 + [a * 255]).astype(np.uint8)
        Image.fromarray(im, "RGBA").save(OUT / f"particle/ash_puff_{k}.png")


def venus():
    """Venus (docs/planeten/venus.md, Teil 13l): dark brown dust, grey-brown basalt breaking in flat plates, its cobble
    and bricks, pale silica rock of the pancake domes, silvery metal frost, tellurium ore, yellow sulphur crust, items."""
    rock("venus_dust", "4a3528", 6, 61, ("3a291f", "5c4434"))
    rock("venus_basalt", "5a4d45", 6, 62, ("483d36", "6b5d54"))
    t = Tex()  # basalt plates: long horizontal cracks, the plate tops a little lighter (as on the Venera photos)
    t.im = Image.open(OUT / "block/venus_basalt.png").convert("RGBA")
    rnd = random.Random(63)
    for y0 in (0, 7, 15, 22):
        x = rnd.randrange(S)
        for k in range(S):
            yy = y0 + (1 if (k + x) % 13 < 4 else 0)
            t.px(k, yy % S, "2f2722")
            t.px(k, (yy + 1) % S, "776a60")
        t.px((x + 5) % S, (y0 + 2) % S, "2f2722")
    t.save("block/venus_basalt")
    rock("silica_rock", "c4b08c", 7, 64, ("ad9a77", "d8c7a6"))
    rock("metal_frost", "a3b4d0", 8, 65, ("8394b3", "dbe6f7", "f4f8ff"))
    rock("sulfur_crust", "d9c23a", 10, 66, ("b89f22", "efe07a", "8c7a2a"))
    ore("tellurium_ore", "venus_basalt", ("c9ccd4", "e8eaef", "8f939c"), 67)
    c = Tex()  # cobblestone, as mercury_cobblestone
    c.im = Image.open(OUT / "block/venus_basalt.png").convert("RGBA")
    for row in range(4):
        y0, off = row * 8, (row % 2) * 5
        c.rect(0, y0, S - 1, y0, "2f2722")
        for k in range(4):
            x = (k * 9 + off + rnd.randint(-1, 1)) % S
            c.rect(x, y0, x, y0 + 7, "2f2722")
            c.px((x + 1) % S, y0 + 1, "857668")
    c.save("block/venus_cobblestone")
    b = Tex(fill="54483f")  # bricks
    for row in range(4):
        y0, off = row * 8, (row % 2) * 8
        b.rect(0, y0, S - 1, y0, "2f2722").rect(0, y0 + 1, S - 1, y0 + 1, "6e6157")
        for k in range(2):
            x = (k * 16 + off) % S
            b.rect(x, y0, x, y0 + 7, "2f2722")
    b.save("block/venus_bricks")
    v = Tex()  # acid geyser vent, top: sulphur crust around a dark, wet throat
    v.im = Image.open(OUT / "block/sulfur_crust.png").convert("RGBA")
    v.rect(11, 11, 20, 20, "8c7a2a").rect(12, 10, 19, 21, "8c7a2a").rect(10, 12, 21, 19, "8c7a2a")
    v.rect(13, 13, 18, 18, "3a3214").rect(14, 12, 17, 19, "3a3214").rect(12, 14, 19, 17, "3a3214")
    v.rect(14, 14, 17, 17, "1c180a").px(13, 12, "efe07a").px(19, 16, "efe07a").px(15, 20, "b8d04a")
    v.save("block/acid_vent_top")
    g = Tex(fill=None)  # tellurium: silvery-white brittle crystal chunk
    g.rect(10, 9, 21, 22, "8f939c").rect(8, 12, 23, 19, "8f939c").rect(11, 10, 17, 12, "e8eaef").rect(9, 13, 11, 16, "c9ccd4")
    g.rect(18, 16, 22, 18, "6c7079").rect(13, 20, 19, 21, "6c7079").px(12, 10, "ffffff").px(16, 15, "e8eaef")
    g.save("item/tellurium")
    y = Tex(fill=None)  # sulfur: bright yellow lumps
    y.rect(8, 12, 15, 19, "d9c23a").rect(16, 10, 24, 18, "d9c23a").rect(12, 18, 20, 24, "d9c23a")
    y.rect(9, 12, 12, 13, "efe07a").rect(17, 10, 21, 11, "efe07a").rect(13, 18, 15, 19, "efe07a")
    y.rect(14, 17, 15, 19, "b89f22").rect(22, 15, 24, 18, "b89f22").rect(18, 23, 20, 24, "8c7a2a")
    y.save("item/sulfur")
    b = Tex(fill=None)  # sulfuric acid: glass bottle (like a potion) with pale yellow liquid
    b.rect(13, 4, 18, 6, "8a6a3a").rect(14, 7, 17, 9, "c9d6e3").rect(10, 10, 21, 25, "c9d6e3").rect(9, 12, 22, 23, "c9d6e3")
    b.rect(11, 15, 20, 24, "d9d23a").rect(10, 17, 21, 22, "d9d23a").rect(11, 15, 20, 15, "efe98a")
    b.rect(11, 12, 12, 14, "ffffff").rect(19, 12, 20, 13, "8fa3b8").rect(11, 25, 20, 25, "8fa3b8")
    b.save("item/sulfuric_acid")



def europa():
    """Europa (docs/planeten/europa.md, Teil 13zg): bright ice with hairline cracks, ice stained red-brown by salt, silt and
    dark rock of the sea floor, the glowing mouth of a vent."""
    rnd = random.Random(231)
    for name, base, spread, lines in (("europa_ice", "dfe6ea", 3, ("d3dee5", "e9eff2")), ("salt_ice", "a47456", 8, ("8f5f45", "b98a6c"))):
        rock(name, base, spread, 230 + len(name), lines)
        t = Tex()
        t.im = Image.open(OUT / "block" / f"{name}.png").convert("RGBA")
        for c in lines:  # long hairline cracks, wrapping round the edges
            for _ in range(2):
                x, y, dx = rnd.randrange(S), rnd.randrange(S), rnd.choice((-1, 1))
                for _ in range(26):
                    t.px(x % S, y % S, c)
                    x += dx * (rnd.random() < 0.8)
                    y += rnd.random() < 0.45
        t.save(f"block/{name}")
    rock("seafloor_silt", "6b6357", 5, 233, ("5b5449", "7d7568"))
    rock("seafloor_rock", "34363b", 7, 234, ("26282c", "474a50", "5a4a3c"))
    for part in ("top", "side"):
        t = Tex()
        t.im = Image.open(OUT / "block/seafloor_rock.png").convert("RGBA")
        for _ in range(60 if part == "side" else 40):
            x, y = rnd.randrange(S), int(S * rnd.random() ** 2.2) if part == "side" else rnd.randrange(S)
            t.px(x, y, rnd.choice(("b5451c", "e07a2a", "7a2a14")))
        if part == "top":
            for r, c in ((10, "7a2a14"), (8, "c9541f"), (6, "f0a04a"), (3, "ffe2a0")):
                for y in range(S):
                    for x in range(S):
                        if math.hypot(x - 15.5, y - 15.5) + rnd.random() * 1.5 < r:
                            t.px(x, y, c)
        t.save(f"block/seafloor_vent_{part}")


def lumps(name, base, spread, seed, light, dark, spark):
    """Soft ground lying in lumps, with a few sparkling grains."""
    rock(name, base, spread, seed)
    t = Tex()
    t.im = Image.open(OUT / "block" / f"{name}.png").convert("RGBA")
    rnd = random.Random(seed)
    for _ in range(11):  # lumps: lit above, shaded below, wrapping round the edges
        cx, cy, w = rnd.randrange(S), rnd.randrange(S), rnd.randint(3, 6)
        for k in range(-w, w + 1):
            rise = round(math.sqrt(w * w - k * k) * 0.55)
            if rnd.random() < 0.85:
                t.px((cx + k) % S, (cy - rise) % S, light)
            if rnd.random() < 0.85:
                t.px((cx + k) % S, (cy + rise) % S, dark)
    for _ in range(10):
        t.px(rnd.randrange(S), rnd.randrange(S), spark)
    t.save(f"block/{name}")


def io():
    """Io (docs/planeten/io.md, Teil 13zj): sulphur in three colours lying in soft crusted lumps, sparkling sulphur dioxide frost,
    black basalt with the ropes of flowing lava."""
    for name, base, spread, seed, light, dark, spark in (
            ("yellow_sulfur", "d9c24a", 5, 241, "e9d76c", "c3a837", "f4e892"), ("orange_sulfur", "c98236", 5, 242, "dc9a4c", "ad6a28", "e9b56c"),
            ("red_sulfur", "9c4429", 5, 243, "b35838", "823420", "c8744e"), ("sulfur_dioxide_frost", "ece9da", 3, 244, "f7f5ea", "dcd6bd", "ffffff")):
        lumps(name, base, spread, seed, light, dark, spark)
    rock("io_basalt", "2d2927", 4, 245, ("231f1e", "3a3431"))
    t = Tex()
    t.im = Image.open(OUT / "block/io_basalt.png").convert("RGBA")
    for row in range(8):  # ropes: wavy ridges, light above, dark below; whole waves across, so it tiles
        for x in range(S):
            y = round(row * 4 + 2.2 * math.sin(2 * math.pi * x / S + row * 1.9) + 1.1 * math.sin(4 * math.pi * x / S + row * 0.8))
            t.px(x, y % S, "443c38")
            t.px(x, (y + 1) % S, "1c1918")
    t.save("block/io_basalt")


def callisto():
    """Callisto (docs/planeten/kallisto.md, Teil 13za): dark dust, ice rock (rock and ice mixed), hoarfrost, bright basin ice."""
    rock("callisto_dust", "3f3a35", 6, 201, ("332f2b", "4d4741"))
    rock("ice_rock", "6d675f", 9, 202, ("4f4a44", "a9b4c0", "8a8f94"))
    rock("hoarfrost", "e3e9f1", 5, 203, ("cfd9e6", "f8fbff", "c2cedc"))
    rock("basin_ice", "c4c1b9", 6, 204, ("b0ada5", "dad8d1", "9ea6ae"))


def ganymede():
    """Ganymede (docs/planeten/ganymed.md): bright and dark dust, clean ice in thin tilted layers, smooth ice, dark rock with ice in it."""
    lumps("ganymede_dust", "bab09f", 4, 211, "cbc2b2", "a69c8b", "dcd5c8")
    lumps("ganymede_dark_dust", "4a433b", 4, 212, "585047", "3b352e", "7a7064")
    rock("ganymede_ice", "a5b9c6", 4, 213)
    rock("ganymede_smooth_ice", "d2dadd", 2, 214)
    rock("ganymede_rock", "544c44", 6, 215, ("443d36", "655c52"))
    for name, rows, fall, colors in (("ganymede_ice", 8, 0.25, ("c0d1dc", "8ea5b5", "b3c6d2")), ("ganymede_smooth_ice", 5, 0, ("dfe6e8", "c3cdd1", "e9eef0"))):
        t = Tex()
        t.im = Image.open(OUT / "block" / f"{name}.png").convert("RGBA")
        rnd = random.Random(len(name))
        for row in range(rows):  # layers, broken here and there; the fall comes to whole rows across, so they tile
            c, wave = colors[row % 3], rnd.random() * 6.28
            y0 = row * S // rows
            for x in range(S):
                if rnd.random() < 0.88:
                    t.px(x, (y0 + int(x * fall) + round(0.8 * math.sin(2 * math.pi * x / S + wave))) % S, c)
        t.save(f"block/{name}")
    t = Tex()
    t.im = Image.open(OUT / "block/ganymede_rock.png").convert("RGBA")
    rnd = random.Random(216)
    for _ in range(9):  # splinters of ice in the rock
        x, y = rnd.randrange(S), rnd.randrange(S)
        for step in range(rnd.randint(2, 5)):
            t.px((x + step) % S, (y + step // 2) % S, rnd.choice(("8b979e", "76817f", "6a6f6f")))
            t.px((x + step) % S, (y + step // 2 + 1) % S, "3e3731")
    t.save("block/ganymede_rock")


def titan():
    """Titan (docs/planeten/titan.md, Teil 13zq): dirty ice rock in broken layers, round pebbles of ice, dark organic sand in fine ripples,
    bright organic soil, black methane that hardly moves, its bucket and its big raindrops."""
    rock("titan_ice_rock", "a8977c", 6, 251, ("93836a", "b9a98f", "c9bda6"))
    t, rnd = Tex(), random.Random(252)
    t.im = Image.open(OUT / "block/titan_ice_rock.png").convert("RGBA")
    for row in range(5):  # layers, broken here and there; whole waves across, so they tile
        wave = rnd.random() * 6.28
        for x in range(S):
            y = row * S // 5 + round(1.2 * math.sin(2 * math.pi * x / S + wave))
            if rnd.random() < 0.8:
                t.px(x, y % S, "8a7a62")
            if rnd.random() < 0.6:
                t.px(x, (y + 1) % S, "bfb199")
    t.save("block/titan_ice_rock")
    t, rnd = Tex(), random.Random(253)
    cols = (("8d7b62", "a7957a", "6f604b"), ("9c8d76", "b9ab93", "7b6d57"), ("7f6f58", "988770", "63553f"), ("aca08c", "c8bda9", "8a7d68"))
    stones = [((i + 0.5 * (k % 2) + 0.25 * rnd.random()) * 8, (k + 0.3 * rnd.random()) * 5.4, 3.0 + 1.1 * rnd.random(), rnd.choice(cols)) for i in range(4) for k in range(6)]
    for y in range(S):
        for x in range(S):  # the stone whose middle lies nearest, by its size; dark between them
            d, (cx, cy, r, c) = min((math.hypot((x - a + S / 2) % S - S / 2, (y - b + S / 2) % S - S / 2) / r, (a, b, r, c)) for a, b, r, c in stones)
            lit = ((x - cx + S / 2) % S - S / 2 + (y - cy + S / 2) % S - S / 2) / r
            t.px(x, y, "4a3d2c" if d > 1.04 else c[1] if lit < -0.5 else c[2] if lit > 0.6 else c[0])
    t.save("block/titan_pebbles")
    rock("organic_sand", "4a2f1d", 4, 254, ("3e2616", "583a25"))
    t, rnd = Tex(), random.Random(255)
    t.im = Image.open(OUT / "block/organic_sand.png").convert("RGBA")
    for row in range(4):  # ripples
        for x in range(S):
            y = round(row * 8 + 1.5 * math.sin(2 * math.pi * x / S + row * 1.7) + 0.7 * math.sin(6 * math.pi * x / S + row))
            if rnd.random() < 0.85:
                t.px(x, y % S, "5b3c26")
                t.px(x, (y + 1) % S, "3c2515")
    t.save("block/organic_sand")
    lumps("organic_soil", "a2794a", 6, 256, "b38a59", "8d673b", "c9a473")
    for name, w, h in (("block/methane_still", S, S), ("block/methane_flow", 2 * S, 2 * S)):
        t = Tex(w, h, "0e0906")
        for y in range(h):
            for x in range(w):  # a faint sheen in wide bands, whole waves both ways
                k = math.sin(2 * math.pi * (x / S + 0.6 * math.sin(2 * math.pi * y / S)) + 2 * math.pi * 2 * y / S)
                r, g, b = rgb("150e09" if k > 0.86 else "110b07" if k > 0.5 else "0e0906")[:3]
                t.im.putpixel((x, y), (r, g, b, 236))
        t.save(name)
    b = Tex()
    b.im = Image.open(OUT / "item/crude_oil_bucket.png").convert("RGBA")
    b.rect(8, 10, 23, 11, "3a281a").rect(8, 12, 23, 13, "140d08").rect(10, 17, 21, 18, "d29a45")
    b.save("item/methane_bucket")
    d = Tex(8, 8, None)
    for y, (x0, x1) in enumerate(((3, 4), (3, 4), (2, 5), (1, 6), (1, 6), (1, 6), (2, 5), (3, 4))):
        for x in range(x0, x1 + 1):
            d.im.putpixel((x, y), (*rgb("f0d8a8" if (x, y) in ((2, 3), (2, 4), (3, 2)) else "b08d60")[:3], 190))
    d.save("particle/methane_drop")


def triton():
    """Triton (docs/planeten/triton.md, Teil 13zz11): nitrogen ice, rosy white and sugary with soft facets; clear nitrogen ice, a pane with fine
    cracks and rising bubbles; dirty water ice in slanting streaks; ice lava, smooth and pale green in flowing folds; soot of tholin."""
    lumps("nitrogen_ice", "ecdcd8", 3, 301, "f7ecea", "ddc8c4", "ffffff")
    t, rnd = Tex(), random.Random(302)
    t.im = Image.open(OUT / "block/nitrogen_ice.png").convert("RGBA")
    for _ in range(5):  # facets: a short light edge with its shadow
        x, y, n = rnd.randrange(S), rnd.randrange(S), rnd.randint(5, 9)
        for i in range(n):
            t.px((x + i) % S, (y - i // 2) % S, "fbf4f2")
            t.px((x + i) % S, (y - i // 2 + 1) % S, "d8c1bf")
    t.save("block/nitrogen_ice")
    t, rnd = Tex(S, S, None), random.Random(303)
    for y in range(S):
        for x in range(S):
            k = math.sin(2 * math.pi * (x + 2 * y) / S) + math.sin(2 * math.pi * (2 * x - y) / S + 1.7)
            t.im.putpixel((x, y), (138, 186, 226, int(62 + 5 * k)))
    for _ in range(3):  # cracks, faint, or a pond of it would look like chain mail
        x, y, turn = rnd.randrange(S), rnd.randrange(S), rnd.random() * 6.28
        for i in range(rnd.randint(9, 20)):
            t.im.putpixel((int(x) % S, int(y) % S), (196, 224, 246, 84))
            turn += rnd.uniform(-0.3, 0.3)
            x, y = x + math.cos(turn), y + math.sin(turn)
    for _ in range(4):  # bubbles
        x, y = rnd.randrange(S), rnd.randrange(S)
        t.im.putpixel((x, y), (220, 238, 252, 100))
    t.save("block/clear_nitrogen_ice")
    rock("triton_ice", "8f8a88", 5, 304, ("7d7674", "a49f9d", "b9b5b4"))
    t, rnd = Tex(), random.Random(305)
    t.im = Image.open(OUT / "block/triton_ice.png").convert("RGBA")
    for _ in range(9):  # slanting streaks of dirt and of clean ice
        x, y, n, c = rnd.randrange(S), rnd.randrange(S), rnd.randint(8, 16), rnd.choice(("6f6765", "7a7270", "aeb0b4", "c0c3c8"))
        for i in range(n):
            t.px((x + i) % S, (y + i // 3) % S, c)
    t.save("block/triton_ice")
    t, rnd = Tex(), random.Random(307)
    waves = [(rnd.randint(-2, 2), rnd.randint(1, 3), rnd.random() * 6.28) for _ in range(6)]
    for y in range(S):
        for x in range(S):  # a glassy flow: soft clouds, and faint lines where it is folded; whole waves both ways
            k = sum(math.sin(2 * math.pi * (i * x + j * y) / S + p) for i, j, p in waves) / 6
            fold = abs(k * 5 - round(k * 5)) < 0.09
            t.px(x, y, "b4c9c7" if fold else "d0dfdc" if k > 0.3 else "c8d8d5" if k > 0 else "c0d2cf" if k > -0.3 else "bacdcb")
    t.save("block/cryolava")
    lumps("tholin_dust", "35272300"[:6], 3, 306, "45332e", "281d1a", "5b443c")


def triton_plume():
    """The gas of Triton's geysers (TritonSkyFx): billows of dust, tiling both ways; alpha is how thick, grey how bright."""
    import numpy as np
    w, h = 128, 256

    def clouds(seed, nx, ny, octaves):
        """Tiling value noise, about -1..1."""
        rnd, out, amp = np.random.default_rng(seed), np.zeros((h, w)), 1.0
        for o in range(octaves):
            a, b = nx << o, ny << o
            g = rnd.uniform(-1, 1, (b, a))
            x, y = np.arange(w) * a / w, np.arange(h) * b / h
            ix, iy = x.astype(int), y.astype(int)
            fx, fy = (t * t * (3 - 2 * t) for t in (x - ix, (y - iy)[:, None]))
            iy = iy[:, None]
            out += amp * ((g[iy, ix] * (1 - fx) + g[iy, (ix + 1) % a] * fx) * (1 - fy) + (g[(iy + 1) % b, ix] * (1 - fx) + g[(iy + 1) % b, (ix + 1) % a] * fx) * fy)
            amp *= 0.55
        return out / 1.9
    puffs = 1 - np.abs(clouds(311, 2, 2, 5)) * 1.6  # rounded lumps with darker seams between
    alpha = np.clip(0.66 + 0.6 * clouds(312, 2, 2, 6) + 0.15 * puffs, 0, 1)
    grey = np.clip(0.68 + 0.2 * puffs + 0.34 * clouds(313, 2, 3, 6), 0.3, 1)
    im = np.dstack([grey * 255] * 3 + [alpha * 255]).astype(np.uint8)
    Image.fromarray(im, "RGBA").save(OUT / "celestial" / "plume.png")


def saturn():
    """Saturn itself (docs/planeten/saturn.md, Teil 13zu): a long, shining drop of the helium rain."""
    d = Tex(8, 8, None)
    for y in range(8):
        for x in (3, 4):
            d.im.putpixel((x, y), (*rgb("ffffff" if y > 5 else "e6dcff" if x == 3 else "b9a8e8")[:3], 40 + 27 * y))
    d.save("particle/helium_drop")
    for n in range(1, 7):  # the organ in the skeleton: a hollow bone's mouth over one to six notches
        t, rnd = Tex(fill="ddd8c0"), random.Random(400)
        for x in range(S):
            for y in range(S):
                v = 0.92 + 0.10 * math.sin(x * 0.9 + 0.5 * math.sin(y / 5)) + rnd.uniform(-0.03, 0.03) - 0.10 * (x in (0, 31))
                t.im.putpixel((x, y), (*[int(min(255, c * v)) for c in rgb("ddd8c0")[:3]], 255))
        for y in range(5, 16):
            w = int(8.5 * math.sqrt(max(0, 1 - ((y - 10) / 5.6) ** 2)))
            t.rect(16 - w, y, 15 + w, y, "0c0a0c").px(15 - w, y, "8e866c").px(16 + w, y, "f2eedb")
        t.rect(9, 16, 22, 16, "f2eedb")
        for k in range(n):
            y = 20 + 2 * k
            t.rect(10, y, 21, y, "3a3022").rect(11, y + 1, 20, y + 1, "f2eedb")
        t.save(f"block/organ_pipe_{n}")
    # trophy sheet: cloth, pale skin, eye, stone, one band each; the bust in his hood, two of his arms reaching round it
    import json
    t, rnd = Tex(fill=None), random.Random(1323)
    for y in range(S):
        for x in range(S):
            c = _mix(_ORB[1], _ORB[0], 0.5 + 0.5 * math.sin(x * 1.3)) if y < 12 else _ORH[0] if y < 18 else "050407" if y < 24 else "c9bfa4"
            t.px(x, y, _mix(c, "101014", 0.35) if rnd.random() < 0.15 and not 18 <= y < 24 else c)
    for x in range(1, 5):
        for y in range(19, 23):
            t.px(x, y, "ffffff" if x in (2, 3) and y in (20, 21) else "dcebe6")
    t.save("block/organist_trophy")
    box = lambda f, to, uv, **rot: {"from": f, "to": to, "faces": {d: {"uv": uv, "texture": "#t"} for d in ("north", "east", "south", "west", "up", "down")}, **rot}
    cloth, skin, dark, bone = [0, 0, 8, 6], [0, 6, 8, 9], [8, 9, 12, 12], [0, 12, 8, 16]
    turn = lambda angle, axis, origin: {"rotation": {"angle": angle, "axis": axis, "origin": origin}}
    (OUT.parent / "models/block/organist_trophy.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {"t": "spacers:block/organist_trophy",
        "particle": "spacers:block/organist_trophy"}, "elements": [
        box([2, 0, 2], [14, 2, 14], bone), box([4, 2, 5.5], [12, 6, 11], cloth), box([5, 6, 6], [11, 8, 11], cloth),
        box([5.5, 8, 6.5], [10.5, 14, 11], cloth), box([5.5, 8, 5], [6.3, 14, 6.5], cloth), box([9.7, 8, 5], [10.5, 14, 6.5], cloth), box([5.5, 13.2, 4.7], [10.5, 14, 6.6], cloth), box([6.3, 14, 8], [9.7, 15.2, 11], cloth),
        box([6.3, 8, 6.3], [9.7, 13.2, 6.6], dark), box([7.2, 10.4, 6], [8.8, 12, 6.35], [0.5, 9.5, 2.5, 11.5]),
        *[e for sx, x in ((1, 11.5), (-1, 3.5)) for e in (box([x, 5, 7.5], [x + 1, 11, 8.5], skin, **turn(-22.5 * sx, "z", [x + 0.5, 5, 8])), box([x + 0.1, 2, 2.5], [x + 0.9, 2.8, 8], skin), box([x - 0.4, 2, 1.4], [x + 0.1, 2.6, 3], skin), box([x + 0.9, 2, 1.4], [x + 1.4, 2.6, 3], skin))]]}, indent=2) + "\n")
    d = Tex(32, 32, None)  # a shred of cloud in the wind: a soft streak
    for y in range(32):
        for x in range(32):
            u, v = (x - 15.5) / 16, (y - 15.5 - 1.5 * math.sin(x / 5)) / 16
            d.im.putpixel((x, y), (255, 255, 255, int(255 * max(0, 1 - u * u) ** 1.5 * math.exp(-(v / 0.16) ** 2))))
    d.save("particle/cloud_shred")
    # wisps over the cloud tops (client/SaturnSkyFx): white with alpha, tiling both ways, drawn out along the wind
    import numpy as np
    n, rnd = 512, np.random.default_rng(1301)
    y, x = np.mgrid[0:n, 0:n] * 2 * math.pi / n

    def waves(lo, hi, count, stretch):
        out = np.zeros((n, n))
        for _ in range(count):
            kx, ky = rnd.integers(-hi, hi + 1), rnd.integers(lo, hi + 1) * rnd.choice((-1, 1))
            kx = int(round(kx / stretch))
            out += np.sin(kx * x + ky * y + rnd.uniform(0, 6.3)) / math.hypot(kx * stretch, ky) ** 0.9
        return out / out.std()

    dx, dy = waves(1, 4, 14, 2) * 0.22, waves(1, 4, 14, 2) * 0.22
    x, y = x + dx, y + dy
    soft = waves(3, 7, 40, 2.2) * 0.55 + waves(6, 16, 60, 2.5) * 0.55 + waves(14, 44, 70, 2.5) * 0.3
    soft = np.clip((soft + 0.55) / 2.6, 0, 1) ** 1.3
    im = np.dstack([np.full((n, n, 3), 255.0), soft * 255]).astype(np.uint8)
    (OUT / "celestial").mkdir(parents=True, exist_ok=True)
    Image.fromarray(im, "RGBA").save(OUT / "celestial" / "wisps.png")


def saturn_hexagon(col, lat, lon, hexc, mix):
    """The hexagon on Saturn's north pole as SaturnAir has it (HEX_ANGLE 14° from the pole to its walls, eye 350 of 1,500), blue-green in the
    gold, drawn in a flat view of the pole; longitude as in the world: two walls face along ±90°."""
    import numpy as np
    c = (math.pi / 2 - lat) / math.radians(14)  # 1 = the distance of a wall
    wall = c * np.cos((lon % (math.pi / 3)) - math.pi / 6)  # below 1 inside
    for k, tint in ((1.5, "b98f58"), (1.32, "f0dcae"), (1.16, "a97f4c")):  # the bands round it still follow its shape
        col = mix(col, hexc(tint), 0.55 * np.exp(-((wall * 0.6 + c * 0.4 - k) / 0.06) ** 2))
    arms = 0.5 + 0.5 * np.cos(5 * (lon + 1.8 * np.log(c + 0.1)))
    inside = mix(mix(hexc("2f6b6c"), hexc("6fb0a2"), c), hexc("9ccdbd"), 0.35 * arms * np.clip(c * 2 - 0.5, 0, 1))
    inside = mix(inside, hexc("0f2a30"), np.clip((0.25 - c) / 0.04, 0, 1) * 0.9)
    col = mix(col, inside, np.clip((1 - wall) / 0.03, 0, 1))
    return mix(col, hexc("f7ecc8"), 0.8 * np.exp(-((wall - 1.01) / 0.02) ** 2))


_UIR = ("a6836c", "d8af93", "5e483b")  # Vanilla's raw iron


def toppler_blocks():
    """The altar in the impact scar and the toppler's trophy (docs/planeten/uranus-boss.md, Teil 13zz4)."""
    import json
    rnd, top, side = random.Random(1345), Tex(fill=_UIR[0]), Tex(fill=_UIR[0])
    for t in (top, side):
        for _ in range(42):
            x0, y0, n, c = rnd.randint(0, S - 1), rnd.randint(0, S - 1), rnd.randint(2, 4), rnd.choice((_UIR[1], _UIR[2], "bf9a80", "8a6a56"))
            for x in range(x0, min(S - 1, x0 + n) + 1):
                for y in range(y0, min(S - 1, y0 + n - 1) + 1):
                    t.px(x, y, _mix(c, "ffffff", 0.16) if x == x0 or y == y0 else c)
    for y in range(S):  # a square bed for a block of diamond, embers in its corners, cracks running out of it
        for x in range(S):
            d = max(abs(x - 15.5), abs(y - 15.5))
            if d < 8:
                top.px(x, y, "2a1c16" if d < 7 else "120b08")
            elif d < 9:
                top.px(x, y, "f0c9a8")
    for sx, sy in ((-1, -1), (1, -1), (-1, 1), (1, 1)):
        x, y = 15.5 + 6 * sx, 15.5 + 6 * sy
        for k in range(10):
            top.px(int(x), int(y), "ffd070" if k < 3 else "ff6a1e")
            x, y = x + sx * rnd.random() * 1.6, y + sy * rnd.random() * 1.6
    for x0 in (4, 12, 21, 28):
        x = x0
        for y in range(1, rnd.randint(14, 28)):
            side.px(x, y, "ffd070" if rnd.random() < 0.25 else "ff6a1e")
            x = min(S - 1, max(0, x + rnd.choice((-1, 0, 0, 1))))
    top.save("block/toppler_altar_top")
    side.save("block/toppler_altar_side")
    a = OUT.parent
    dump = lambda p, o: (a / p).write_text(json.dumps(o, indent=2) + "\n")
    dump("models/block/toppler_altar.json", {"parent": "minecraft:block/cube_bottom_top", "textures": {"top": "spacers:block/toppler_altar_top", "side": "spacers:block/toppler_altar_side", "bottom": "minecraft:block/raw_iron_block"}})
    t = Tex(fill=None)  # trophy sheet: plate, horn, embers, black ice, one band each
    for y in range(S):
        for x in range(S):
            c = _mix(_URF[1], _URF[2], (x % 16 + y) / 24) if y < 10 else (_URH[0] if x % 4 else _URH[2]) if y < 18 else rnd.choice(("ff9a2e", "ffc85a", "fff2b0")) if y < 22 else "1b1d2e" if (x + y) % 9 else "8a90c8"
            t.px(x, y, _mix(c, _URT[0], 0.5) if y < 10 and rnd.random() < 0.06 else c)
    t.save("block/toppler_trophy")
    box = lambda f, to, uv, **rot: {"from": [round(v, 2) for v in f], "to": [round(v, 2) for v in to], "faces": {d: {"uv": uv, "texture": "#t"} for d in ("north", "east", "south", "west", "up", "down")}, **rot}
    plate, dark, horn, ember, ice = [0, 0, 5, 5], [5, 1, 8, 5], [0, 5, 4, 9], [0, 9, 2, 11], [0, 11, 16, 16]
    coils = []
    for sx in (-1, 1):  # the horns: once round and a bit
        for i in range(12):
            b, r, w = math.radians(80 + 40 * i), 3.6 - 0.18 * i, 2.7 - 0.13 * i
            x, y, z = 8 + sx * (2.7 + 0.3 * i), 9.6 + r * math.sin(b), 8.6 - r * math.cos(b)
            coils.append(box([x - w / 2, y - w / 2, z - w / 2], [x + w / 2, y + w / 2, z + w / 2], horn))
    dump("models/block/toppler_trophy.json", {"parent": "minecraft:block/block", "textures": {"t": "spacers:block/toppler_trophy", "particle": "spacers:block/toppler_trophy"}, "elements": [
        box([2, 0, 2], [14, 2, 14], ice), box([5.5, 2, 8], [10.5, 9, 12.5], dark), box([5.4, 7.2, 5], [10.6, 12, 10], plate), box([6.2, 6, 1.6], [9.8, 9.8, 5.4], plate), box([5.9, 6.4, 0.8], [10.1, 8.8, 2], dark), box([6.6, 4.9, 2], [9.4, 6.1, 6], dark),
        box([5, 11.4, 4.6], [11, 12.6, 8.4], dark), *[box([8 + s * 2.4 - 0.65, 9.3, 4.5], [8 + s * 2.4 + 0.65, 10.6, 6], ember) for s in (-1, 1)], *[box([8 + s * 1.1 - 0.35, 7.3, 0.6], [8 + s * 1.1 + 0.35, 8, 1], ember) for s in (-1, 1)], *coils]})


def uranus():
    """Uranus (docs/planeten/uranus.md, Teil 13zx): a falling diamond, white with blue edges."""
    d = Tex(8, 8, None)
    for y in range(8):
        for x in range(8):
            r = abs(x - 3.5) + abs(y - 3.5)
            if r <= 4:
                d.im.putpixel((x, y), (*rgb("ffffff" if r <= 2 else "c8f4ff")[:3], 255))
    d.save("particle/diamond_drop")
    toppler_blocks()
    # Teil 13zy, the land on the core: black ice with a deep violet sheen and white hairline cracks, dark folded rock, glittering grit
    t, rnd = Tex(), random.Random(271)
    for y in range(S):
        for x in range(S):  # a soft gloss in slanting bands, whole waves both ways
            k = 0.5 + 0.5 * math.sin(2 * math.pi * (x + y) / S + 1.3 * math.sin(2 * math.pi * (x - y) / S))
            t.im.putpixel((x, y), (int(9 + 13 * k), int(9 + 14 * k), int(17 + 27 * k), 255))
    for _ in range(3):
        x, y, turn = rnd.randrange(S), rnd.randrange(S), rnd.random() * 6.28
        for i in range(rnd.randint(6, 13)):
            t.px(int(x) % S, int(y) % S, "39406a" if i % 6 else "7f8ad0")
            turn += rnd.uniform(-0.5, 0.5)
            x, y = x + math.cos(turn), y + math.sin(turn)
    t.save("block/black_ice")
    rock("core_rock", "2f2a2e", 4, 272, ("26222a", "3d363a"))
    t, rnd = Tex(), random.Random(273)
    t.im = Image.open(OUT / "block/core_rock.png").convert("RGBA")
    for row in range(6):  # thin layers, squeezed into folds
        for x in range(S):
            y = round(row * S / 6 + 2.2 * math.sin(2 * math.pi * x / S + row * 0.5) + 0.8 * math.sin(6 * math.pi * x / S + row))
            if rnd.random() < 0.8:
                t.px(x, y % S, "4a4146")
            if rnd.random() < 0.7:
                t.px(x, (y + 1) % S, "1f1b20")
    t.save("block/core_rock")
    rock("diamond_grit", "b4d6dd", 9, 274, ("8fbcc9", "d6eef2", "a3c9d3"))
    t, rnd = Tex(), random.Random(275)
    t.im = Image.open(OUT / "block/diamond_grit.png").convert("RGBA")
    for _ in range(16):  # single stones that catch the light
        x, y = rnd.randrange(S), rnd.randrange(S)
        t.px(x, y, "ffffff").px((x + 1) % S, y, "c9f6ff").px(x, (y + 1) % S, "7fd6e6")
    t.save("block/diamond_grit")
    t, rnd = Tex(), random.Random(276)
    seeds = [(rnd.random() * S, rnd.random() * S, rnd.choice(("6fcfe0", "8fe3ef", "58b9cf", "a9eef6", "7cd8e6"))) for _ in range(9)]
    for y in range(S):
        for x in range(S):  # cut faces, bright along their upper edges
            near = sorted((abs((x - a + 0.35 * (y - b) + S / 2) % S - S / 2) + 0.38 * abs((y - b + S / 2) % S - S / 2), i) for i, (a, b, _) in enumerate(seeds))  # long and slanting
            (d0, i), (d1, _) = near[:2]
            slope = ((x - seeds[i][0] + S / 2) % S - S / 2 + (y - seeds[i][1] + S / 2) % S - S / 2) / 18
            r, g, b = rgb(seeds[i][2])[:3]
            f = 0.9 - 0.28 * slope + (0.3 if d1 - d0 < 1.0 and slope < 0.1 else -0.2 if d1 - d0 < 1.0 else 0)
            t.im.putpixel((x, y), (*(max(0, min(255, int(v * f))) for v in (r, g, b)), 255))
    t.save("block/raw_diamond_crystal")
    c = Tex(fill=None)  # a splinter: long, sharp, one face in the light
    for i in range(20):
        w = min(i // 3, 4, (22 - i) // 2)
        x, y = 8 + i * 3 // 4, 25 - i
        for k in range(-w // 2, w // 2 + 1):
            c.px(x + k, y, "f2ffff" if k <= -w // 4 else "8fe6f2" if k <= w // 4 else "4aa9c0")
        c.px(x - w // 2 - 1, y, "2b7488").px(x + w // 2 + 1, y, "1f5a6c")
    c.save("item/diamond_splinter")
    h = Tex(fill=None)  # pressure protection: a bolted titanium plate with ribs, pressed on from all four sides
    h.rect(5, 5, 26, 26, "2a2f36").rect(6, 6, 25, 25, "8a929c").rect(6, 6, 25, 6, "c9d0d8").rect(6, 6, 6, 25, "b2bac3").rect(25, 7, 25, 25, "5d656e").rect(7, 25, 25, 25, "5d656e")
    for x in (11, 15, 19):
        h.rect(x, 9, x, 22, "c9d0d8").rect(x + 1, 9, x + 1, 22, "5d656e")
    h.rect(9, 14, 22, 17, "2b7488").rect(9, 14, 22, 14, "8fe6f2").rect(10, 15, 21, 16, "4aa9c0")
    for cx, cy in ((8, 8), (23, 8), (8, 23), (23, 23)):
        h.px(cx, cy, "3a4048")
    for x, y, dx, dy in ((15, 1, 0, 1), (15, 30, 0, -1), (1, 15, 1, 0), (30, 15, -1, 0)):  # arrowheads
        for i in range(3):
            for k in range(-2 + i, 3 - i):
                h.px(x + dx * i + (k if dy else 0), y + dy * i + (k if dx else 0), "e8a33d")
    h.save("item/pressure_protection")
    # Teil 13zz1, the solid state battery: one thick slab of black ice behind glass in a titanium frame, sparks running through it
    b, rnd = Tex().panel(), random.Random(277)
    b.rect(5, 5, 26, 26, EDGE)
    b.im.paste(Image.open(OUT / "block/black_ice.png").convert("RGBA").crop((0, 0, 20, 20)), (6, 6))
    for x0, up in ((9, 1), (15, -1), (21, 1)):
        x = x0
        for y in (range(7, 25) if up > 0 else range(24, 6, -1)):
            x = max(x0 - 2, min(x0 + 2, x + rnd.choice((-1, 0, 0, 1))))
            b.px(x, y, "b9a8ff" if rnd.random() < 0.65 else "ffffff").px(x + 1, y, "5b49c4")
    b.rect(6, 15, 25, 16, GUN[1]).rect(6, 15, 25, 15, HI)
    b.save("block/solid_state_battery_side")
    f = Tex().panel()  # its front: the battery's socket, violet
    f.rect(8, 8, 23, 23, EDGE).rect(9, 9, 22, 22, "7a63f0").rect(11, 11, 20, 20, DEEP).rect(13, 13, 18, 18, "d6ccff").rect(15, 15, 16, 16, DEEP)
    f.rect(24, 4, 26, 6, EDGE).px(25, 5, "b9a8ff")
    f.save("block/solid_state_battery_front")


def saturn_rings():
    """Saturn's rings (docs/planeten/saturn.md, Teil 13zm): broken faces of clean and of dirty ice, fine beige dust."""
    for name, seed, faces, edge, crack, glint in (("ring_ice", 231, ("e2e6e6", "ecefed", "d6dcde", "e7eae8"), "fafbf8", "bcc6ca", "ffffff"),
                                                  ("dirty_ring_ice", 232, ("8f8373", "9f9484", "81766a", "a3a5a2"), "b3aa9c", "746859", "dbe4ea")):
        t, rnd = Tex(), random.Random(seed)
        seeds = [(rnd.random() * S, rnd.random() * S, rnd.choice(faces)) for _ in range(11)]
        near = {}
        for y in range(S):
            for x in range(S):  # nearest two points on the torus, so the faces tile
                near[x, y] = sorted((math.hypot((x - a + S / 2) % S - S / 2, (y - b + S / 2) % S - S / 2), i) for i, (a, b, _) in enumerate(seeds))[:2]
        for (x, y), ((d0, i), (d1, _)) in near.items():
            up = near[x, (y - 1) % S][0][1] != i or near[(x - 1) % S, y][0][1] != i
            t.px(x, y, crack if near[x, (y + 1) % S][0][1] != i else edge if up else faces[(faces.index(seeds[i][2]) + (rnd.random() < 0.12)) % 4])
        for _ in range(7):
            t.px(rnd.randrange(S), rnd.randrange(S), glint)
        t.save(f"block/{name}")
    lumps("ring_dust", "c3b6a2", 4, 233, "d3c8b6", "ab9d89", "e6ddce")


def harbour():
    """Teil 13zs: the lens of the beacon, dull and burning, and its brass frame."""
    for lit in (False, True):
        t = Tex(fill="fff0c0" if lit else "8fa8a8")
        for y in range(S):  # stepped rings of a Fresnel lens
            for x in range(S):
                d = abs(y - 15.5) + 0.35 * abs(x - 15.5)
                ring = int(d) % 4
                t.px(x, y, (("ffffff", "fff4c8", "ffdc88", "e8b050") if lit else ("c4dcdc", "9cb8b8", "7c9898", "5c7474"))[ring])
        t.rect(0, 0, S - 1, 0, "8a6a24").rect(0, S - 1, S - 1, S - 1, "8a6a24").save("block/harbour_light" + ("_lit" if lit else ""))
    f, rnd = Tex(fill="b08c3c"), random.Random(1313)
    for _ in range(140):
        f.px(rnd.randrange(S), rnd.randrange(S), rnd.choice(("9a7830", "c8a450", "7c8a58")))  # verdigris
    f.frame(0, 0, S - 1, S - 1, "7a5c20").rect(1, 1, S - 2, 1, "e0c070")
    for x, y in ((4, 4), (27, 4), (4, 27), (27, 27)):
        f.rect(x - 1, y - 1, x + 1, y + 1, "7a5c20").px(x, y, "f0d890")
    f.save("block/harbour_light_frame")


def drift_station():
    """Teil 13zz8: the furnace that burns ice (a round window, blue fire behind it once it is lit), the hydrophone (a dial with its needle, one top for each way
    it points and one at rest) and the speaker of the station in Neptune's drift ice."""
    c = (S - 1) / 2
    for lit in (False, True):
        suffix = "_lit" if lit else ""
        f = Tex().panel(rivets=True)
        for y in range(S):
            for x in range(S):
                d = math.hypot(x - c, y - c)
                if d < 12.6:
                    f.px(x, y, COPPER[1] if d > 11.4 else COPPER[0] if d > 9.8 else DEEP)
                if d < 9:
                    v = math.sin(x * 0.9 + 1.4 * math.sin(y * 0.5)) + math.sin(y * 0.7 + x * 0.3)
                    cold = _mix("16242c", "2f4a58", 0.5 + 0.25 * v)
                    f.px(x, y, _mix(_mix("38d8f0", "f4ffff", max(0, 1 - d / 7)), "1c86c8", max(0, 0.35 * v)) if lit else cold)
        for a in range(0, 360, 45):
            f.px(round(c + 10.7 * math.cos(math.radians(a))), round(c + 10.7 * math.sin(math.radians(a))), COPPER[2])
        for x in (12, 19):  # bars before the glass
            f.rect(x, 8, x, 23, "2a2e34")
        f.save("block/ice_furnace_front" + suffix)
    side = Tex().panel(rivets=True)
    for x in (9, 15, 21):
        side.rect(x, 5, x + 2, 26, COPPER[0]).rect(x, 5, x, 26, COPPER[1]).rect(x + 2, 5, x + 2, 26, COPPER[2])
    side.rect(6, 9, 25, 10, DEEP).rect(6, 21, 25, 22, DEEP)
    side.save("block/ice_furnace_side")
    top = Tex().panel(rivets=True)
    top.rect(8, 8, 23, 23, DEEP).rect(9, 9, 22, 22, "16242c").rect(10, 10, 21, 21, "8fd4ea").rect(10, 10, 21, 11, "d8f6ff").rect(10, 20, 21, 21, "4a93b4")
    top.save("block/ice_furnace_top")
    for way in range(9):
        t = Tex().panel(rivets=True)
        for y in range(S):
            for x in range(S):
                d, a = math.hypot(x - c, y - c), math.degrees(math.atan2(y - c, x - c)) % 45
                if d < 13.4:
                    t.px(x, y, COPPER[1] if d > 12.4 else "0b1a24" if d < 11.6 else COPPER[2])
                if 9.4 < d < 11 and min(a, 45 - a) < 3.4:
                    t.px(x, y, "7bd4ff")  # the eight ways
                elif 5.4 < d < 6.2 or 2.6 < d < 3.2:
                    t.px(x, y, "15384a")
        if way < 8:
            dx, dy = math.cos(math.radians(45 * way)), math.sin(math.radians(45 * way))
            for k in range(-12, 34):
                x, y = c + dx * k / 3.4, c + dy * k / 3.4
                t.px(round(x), round(y), "fff2b0" if k > 24 else AMBER if k > 0 else "8a94a0")
                if k < 22:
                    t.px(round(x - dy * 0.8), round(y + dx * 0.8), AMBER if k > 0 else "8a94a0")
        t.rect(15, 15, 16, 16, "dfe3e6")
        t.save(f"block/hydrophone_top_{way}")
    s = Tex().panel(rivets=True)  # its side: a grille over the coil
    s.rect(6, 7, 25, 24, DEEP)
    for y in range(8, 24, 3):
        s.rect(7, y, 24, y + 1, COPPER[0]).rect(7, y, 24, y, COPPER[1])
    s.save("block/hydrophone_side")
    f = Tex().panel(rivets=True)  # the speaker: one wide cone
    for y in range(S):
        for x in range(S):
            d = math.hypot(x - c, y - c)
            if d < 13:
                f.px(x, y, "2a2e34" if d > 11.8 else "14171b" if d > 4.6 and int(d) % 3 == 0 else "1f2328" if d > 4.6 else _mix("4a5059", "8a94a0", max(0, 1 - math.hypot(x - 13, y - 13) / 5)))
    f.save("block/sea_speaker_front")
    tea = Tex(16, 16, fill="7a3f1c")  # in the mugs on the ghost ship
    tea.rect(3, 4, 7, 5, "a8642e").rect(9, 9, 12, 10, "8f5224").rect(5, 12, 6, 12, "a8642e")
    tea.save("block/tea")


def sea_god_trophy():
    """The crown of the god of the sea on a cushion of cloth (docs/planeten/neptun-boss.md, Teil 13zz10)."""
    import json
    t = Tex(fill=None)  # one sheet: gold, ice, cloth, the stone in front
    for y in range(S):
        for x in range(S):
            t.px(x, y, (_mix(_DGO[1], _DGO[2], (y + (x % 5 == 0) * 3) / 12) if y < 10 else _mix("f4ffff", _DCR[2], (y - 10) / 13 + (0.2 if x % 4 == 3 else 0)) if y < 22 else _mix(_DCL[2], _DCL[1], 0.45 + 0.35 * math.sin(x * 0.5) - 0.03 * (y - 22))) if x < 26 else "9ff8ff")
    t.save("block/sea_god_trophy")
    a = OUT.parent
    dump = lambda p, o: (a / p).write_text(json.dumps(o, indent=2) + "\n")
    box = lambda f, to, uv: {"from": [round(v, 2) for v in f], "to": [round(v, 2) for v in to], "faces": {d: {"uv": uv, "texture": "#t"} for d in ("north", "east", "south", "west", "up", "down")}}
    gold, ice, cloth, gem = [0, 0, 6, 5], [0, 5, 3, 11], [0, 11, 12, 16], [13, 0, 16, 3]
    parts = [box([2.4, 0, 2.4], [13.6, 2.6, 13.6], cloth), box([3.4, 2.6, 3.4], [12.6, 3.4, 12.6], cloth), box([1.8, 0.8, 1.8], [14.2, 1.8, 14.2], gold)]
    for i in range(16):  # the ring
        x, z = 8 + 4 * math.sin(math.radians(22.5 * i)), 8 - 4 * math.cos(math.radians(22.5 * i))
        parts.append(box([x - 0.9, 3.4, z - 0.9], [x + 0.9, 5.4 + 0.01 * (i % 2), z + 0.9], gold))
    for i, (deg, h) in enumerate(_DSPK):  # its nine spikes, stepping outwards
        n = h * 0.42
        for j in range(4):
            r, w = 4 + 0.5 * j, 0.72 - 0.13 * j
            x, z = 8 + r * math.sin(math.radians(deg)), 8 - r * math.cos(math.radians(deg))
            parts.append(box([x - w, 5.2 + n * j / 4, z - w], [x + w, 5.4 + n * (j + 1) / 4, z + w], ice))
    parts.append(box([7, 3.5, 2.6], [9, 5.5, 3.4], gem))
    dump("models/block/sea_god_trophy.json", {"parent": "minecraft:block/block", "textures": {"t": "spacers:block/sea_god_trophy", "particle": "spacers:block/sea_god_trophy"}, "elements": parts})


def triton_trophy():
    """The horn of Neptune's son, lying on a cushion of ice with a sprig of coral, its mouth to the front (docs/planeten/triton-boss.md, Teil 13zz16)."""
    import json
    t = Tex(fill=None)  # one sheet: light and dark whorls, the pink lip, the throat, ice, coral
    for y in range(S):
        for x in range(S):
            k = 0.5 + 0.3 * math.sin(y * 1.7 + 0.5 * math.sin(x * 0.5)) + 0.12 * math.sin(x * 1.1 + y * 0.3)
            c = (_TO if x < 10 else _TO2) if y < 16 and x < 20 else _TP if y < 16 else _TT if x < 10 else _TF if x < 20 else _TC
            t.px(x, y, "6e2a3a" if y < 8 and x >= 26 else _mix(c[2], c[1], k))
    t.save("block/triton_trophy")
    a = OUT.parent
    dump = lambda p, o: (a / p).write_text(json.dumps(o, indent=2) + "\n")
    light, dark, lip, throat, scale, ice, coral = [0, 0, 5, 8], [5, 0, 10, 8], [10, 4, 13, 8], [13, 0, 16, 4], [0, 8, 5, 16], [5, 8, 10, 16], [10, 8, 16, 16]

    def box(f, to, uv, turn=0, about=None, axis="z"):
        e = {"from": [round(v, 2) for v in f], "to": [round(v, 2) for v in to], "faces": {d: {"uv": uv, "texture": "#t"} for d in ("north", "east", "south", "west", "up", "down")}}
        if turn:
            e["rotation"] = {"origin": [round(v, 2) for v in about], "axis": axis, "angle": turn}
        return e

    parts = [box([2.5, 0, 2.5], [13.5, 1.6, 13.5], scale), box([3.5, 1.6, 3.5], [12.5, 2.6, 12.5], ice)]
    n = 8
    for i in range(n):  # from the tip behind to the mouth in front
        z1, z0, d = 15.6 - 13.6 * (i / n) ** 1.15, 15.6 - 13.6 * ((i + 1) / n) ** 1.15, 1.4 + 6.4 * ((i + 1) / n) ** 1.2
        y = 2.6 + 0.62 * 7.8 - 0.12 * (n - 1 - i)
        for turn in (0, 45):
            h = d / 2 if turn == 0 else d / 2 - 0.05
            parts.append(box([8 - h, y - h, z0 - 0.02 * (turn > 0)], [8 + h, y + h, z1 + 0.25], dark if i % 2 else light, turn, [8, y, z0]))
    y = 2.6 + 0.62 * 7.8
    for turn in (0, 45):
        parts.append(box([8 - 4.6, y - 1.9, 1.2 + 0.03 * (turn > 0)], [8 + 4.6, y + 1.9, 2.1], lip, turn, [8, y, 2]))
        parts.append(box([8 - 1.9, y - 4.6, 1.22 + 0.03 * (turn > 0)], [8 + 1.9, y + 4.6, 2.1], lip, turn, [8, y, 2]))
        parts.append(box([8 - 3.2, y - 1.4, 1.1 + 0.03 * (turn > 0)], [8 + 3.2, y + 1.4, 1.2], throat, turn, [8, y, 2]))
        parts.append(box([8 - 1.4, y - 3.2, 1.12 + 0.03 * (turn > 0)], [8 + 1.4, y + 3.2, 1.22], throat, turn, [8, y, 2]))
    for x, h, turn in ((3.4, 6, 22.5), (4.4, 4.4, -22.5), (12.6, 5, -22.5)):
        parts.append(box([x - 0.45, 1.6, 11], [x + 0.45, 1.6 + h, 11.9], coral, turn, [x, 1.6, 11.5]))
    dump("models/block/triton_trophy.json", {"parent": "minecraft:block/block", "textures": {"t": "spacers:block/triton_trophy", "particle": "spacers:block/triton_trophy"}, "elements": parts})


def ice_mine():
    """Teil 13zo: the ice mines' saw blade, three blocks wide (docs/planeten/saturn-eismine.md): rusty with six slots at rest; running, its
    slots blur to rings and the teeth run on, a quarter of a tooth a frame."""
    n, teeth, frames = 3 * S, 36, 4
    c, lit = (n - 1) / 2, Tex(n, n * frames, None)
    rest, rnd = Tex(n, n, None), random.Random(241)
    rust = {(rnd.randrange(n), rnd.randrange(n)) for _ in range(420)}
    for y in range(n):
        for x in range(n):
            d, a = math.hypot(x - c, y - c), math.atan2(y - c, x - c)
            for f in range(-1, frames):
                turn = (a * teeth / (2 * math.pi) + f / frames) % 1
                if d > 42.5 + 5 * (1 - turn):  # a tooth: steep in front, slanting off behind
                    continue
                steel = "d9dee2" if d > 41 else "8d959c" if 36 < d <= 38 else "aab1b7" if int(d / 3) % 2 else "9fa6ad"
                if f < 0:
                    slot = 17 < d < 33 and abs((a * 6 / (2 * math.pi) + d / 60) % 1 - 0.5) < 0.09
                    if slot:
                        continue
                    if (x, y) in rust or (x, y - 1) in rust:
                        steel = "8a5a3c"
                    rest.px(x, y, _mix(steel, "ffffff", 0.18 if math.cos(2 * a - 1.4) > 0.8 else 0))
                else:
                    shine = 0.3 if math.cos(2 * a - 1.4 + f * 0.25) > 0.85 else 0
                    lit.px(x, y + f * n, _mix("6f767d" if 17 < d < 33 and int(d) % 4 == 0 else steel, "ffffff", shine))
    rest.save("block/ice_saw")
    lit.save("block/ice_saw_lit")
    hub = Tex().panel(rivets=False)
    hub.rect(9, 9, 22, 22, EDGE).rect(10, 10, 21, 21, ORANGE).rect(13, 13, 18, 18, DEEP)
    hub.save("block/ice_saw_hub")


def mercury():
    """Mercury (docs/planeten/merkur.md): dark grey-brown dust, grey rock with cobble and bricks, graphite rock and ore,
    pale blue hollow dust, reddish-beige vent ash, the graphite item, carbon fibre, heat protection, carbon engine
    (Teil 13i; needs the titanium engine textures from the machine step first)."""
    rock("mercury_dust", "5f5a55", 6, 51, ("4d4844", "716b65"))
    rock("mercury_stone", "8a8784", 8, 52, ("6f6c69", "a19e9a"))
    rock("graphite_stone", "2e2e30", 5, 53, ("232325", "3c3c40", "4a4a50"))
    rock("hollow_dust", "c9d6e3", 5, 54, ("b4c3d3", "e2ebf4"))
    rock("bright_ash", "c9a68a", 6, 55, ("b38f73", "dbbda3"))
    ore("graphite_ore", "graphite_stone", ("6e7078", "8c8f99", "50525a"), 56)
    rnd = random.Random(57)
    c = Tex()  # cobblestone: rounded stones with dark joints, rows offset (as mars_cobblestone)
    c.im = Image.open(OUT / "block/mercury_stone.png").convert("RGBA")
    for row in range(4):
        y0, off = row * 8, (row % 2) * 5
        c.rect(0, y0, S - 1, y0, "4a4846")
        for k in range(4):
            x = (k * 9 + off + rnd.randint(-1, 1)) % S
            c.rect(x, y0, x, y0 + 7, "4a4846")
            c.px((x + 1) % S, y0 + 1, "b3b0ac")
    c.save("block/mercury_cobblestone")
    b = Tex(fill="7c7976")  # bricks
    for row in range(4):
        y0, off = row * 8, (row % 2) * 8
        b.rect(0, y0, S - 1, y0, "45433f").rect(0, y0 + 1, S - 1, y0 + 1, "96938f")
        for k in range(2):
            x = (k * 16 + off) % S
            b.rect(x, y0, x, y0 + 7, "45433f")
    b.save("block/mercury_bricks")
    g = Tex(fill=None)  # graphite: dark, flat, metallic flakes
    g.rect(9, 10, 22, 21, "3a3b40").rect(11, 8, 20, 23, "3a3b40").rect(11, 10, 19, 12, "8c8f99").rect(10, 13, 12, 16, "6e7078")
    g.rect(13, 15, 21, 16, "50525a").rect(12, 19, 18, 20, "6e7078").rect(20, 18, 21, 21, "2a2b2f").px(12, 9, "c4c7d0")
    g.save("item/graphite")
    cf = Tex(fill="2a2b30")  # carbon fibre: woven dark check with bright glints
    for y in range(0, S, 4):
        for x in range(0, S, 4):
            if (x // 4 + y // 4) % 2 == 0:
                cf.rect(x, y, x + 3, y + 3, "3a3b40")
            cf.px(x + 1, y + 1, "6e7078")
    cf2 = Tex(fill=None)  # item: a small folded sheet of the weave
    cf2.im.paste(cf.im.crop((4, 4, 28, 28)).resize((24, 24)), (4, 4))
    cf2.rect(4, 4, 27, 4, "1a1b1e").rect(4, 27, 27, 27, "1a1b1e").rect(4, 4, 4, 27, "1a1b1e").rect(27, 4, 27, 27, "1a1b1e")
    cf2.save("item/carbon_fiber")
    h = Tex(fill=None)  # heat protection: glowing orange plate in a graphite frame
    h.rect(5, 5, 26, 26, "2a2b2f").rect(6, 6, 25, 25, "50525a").rect(8, 8, 23, 23, "2a2b2f")
    h.rect(9, 9, 22, 22, "c2410c").rect(11, 11, 20, 20, "f97316").rect(13, 13, 18, 18, "fbbf24").rect(15, 15, 16, 16, "fff3b0")
    h.rect(9, 9, 22, 9, "e0581a").rect(6, 6, 25, 6, "6e7078")
    for cx, cy in ((7, 7), (24, 7), (7, 24), (24, 24)):
        h.px(cx, cy, "8c8f99")
    h.save("item/heat_protection")
    # carbon engine: the titanium engine's parts in dark carbon grey (LED, rings and glow keep their colour)
    for part in ("housing", "back", "bell", "nozzle"):
        im = Image.open(OUT / f"block/titanium_engine_{part}.png").convert("RGBA")
        for y in range(im.height):
            for x in range(im.width):
                r, g, b, a = im.getpixel((x, y))
                if a and abs(r - g) < 40 and abs(g - b) < 50:
                    r, g, b = int(r * 0.42), int(g * 0.42), int(b * 0.45)
                    if (x * 3 + y * 5) % 7 == 0 and part != "nozzle":
                        r, g, b = r + 14, g + 14, b + 16
                im.putpixel((x, y), (r, g, b, a))
        im.save(OUT / f"block/carbon_engine_{part}.png")
    # fusion engine (Teil 13zz7): the same parts in white ceramic; rings, lamps and the glow in the throat violet
    for part in ("housing", "back", "bell", "nozzle"):
        im = Image.open(OUT / f"block/titanium_engine_{part}.png").convert("RGBA")
        for y in range(im.height):
            for x in range(im.width):
                r, g, b, a = im.getpixel((x, y))
                light, throat = (r + g + b) / 765, math.hypot(x - 15.5, y - 15.5)
                if part == "nozzle" and throat < 6.5:  # the glow in the throat
                    k = 1 - throat / 8
                    r, g, b = int(60 + 190 * k), int(20 + 215 * k ** 2.5), int(110 + 145 * min(1, 1.6 * k))
                elif max(r, g, b) > 110 and (max(r, g, b) - min(r, g, b)) / max(r, g, b) > 0.42:  # rings, stripes, lamps
                    r, g, b = int(90 + 130 * light), int(45 + 130 * light), int(170 + 85 * light)
                else:
                    r, g, b = (int(255 * min(1, 1.25 * light ** 0.6) * v) for v in (0.99, 0.97, 1.0))
                im.putpixel((x, y), (r, g, b, a))
        im.save(OUT / f"block/fusion_engine_{part}.png")


def dust():
    """Mars dust storm (Teil 13b): white, soft-edged particle sprites (tinted in game), the dusty veil and streaks laid over
    the screen in a storm, and the oxygen candle."""
    import numpy as np
    rnd = np.random.default_rng(31)

    def save_alpha(a, name, lum=None):
        a = np.clip(a, 0, 1)
        l = np.ones_like(a) if lum is None else np.clip(lum, 0, 1)
        im = np.dstack([l * 255, l * 255, l * 255, a * 255]).astype(np.uint8)
        p = OUT / f"{name}.png"
        p.parent.mkdir(parents=True, exist_ok=True)
        Image.fromarray(im, "RGBA").save(p)

    def noise(n, octaves, wrap_x=False):
        """Value noise summed over octaves, 0..1; tileable along x if asked."""
        out = np.zeros((n, n))
        for o in range(octaves):
            k = 2 ** (o + 2)
            g = rnd.random((k + 1, k + 1))
            if wrap_x:
                g[:, -1] = g[:, 0]
            ys, xs = np.mgrid[0:n, 0:n] * (k / n)
            x0, y0 = xs.astype(int), ys.astype(int)
            fx, fy = xs - x0, ys - y0
            fx, fy = fx * fx * (3 - 2 * fx), fy * fy * (3 - 2 * fy)
            v = (g[y0, x0] * (1 - fx) + g[y0, x0 + 1] * fx) * (1 - fy) + (g[y0 + 1, x0] * (1 - fx) + g[y0 + 1, x0 + 1] * fx) * fy
            out += v / 2 ** o
        return out / (2 - 2 ** (1 - octaves))

    # grains: streaks (turned along their flight in game, DustParticles.Grain) and a soft speck
    n = 16
    ys, xs = (np.mgrid[0:n, 0:n] + 0.5 - n / 2) / (n / 2)
    for k, (width, head) in enumerate(((0.10, 0.25), (0.16, 0.0))):
        along = np.clip(1 - np.abs(xs - head * 0.3) / 0.95, 0, 1) ** 0.8 * (0.6 + 0.4 * (xs + 1) / 2)  # brighter head
        save_alpha(np.exp(-(ys / width) ** 2) * along, f"particle/dust_grain_{k}")
    save_alpha(np.exp(-(xs ** 2 + ys ** 2) * 4.0), "particle/dust_grain_2")
    # billows: lumps of dust in a soft round cloud, thinning out smoothly to the edge (the sprites are blown up to
    # several blocks with nearest filtering: any step in alpha shows as a hard edge), wispy noise, darker underside
    n = 128
    ys, xs = (np.mgrid[0:n, 0:n] + 0.5 - n / 2) / (n / 2)
    r = np.hypot(xs, ys)
    edge = np.clip((1 - r) / 0.35, 0, 1) ** 2 * (3 - 2 * np.clip((1 - r) / 0.35, 0, 1))
    for k in range(4):
        a = np.zeros((n, n))
        for _ in range(7):
            cx, cy, rr = rnd.uniform(-0.35, 0.35), rnd.uniform(-0.3, 0.35), rnd.uniform(0.25, 0.45)
            a += np.exp(-((xs - cx) ** 2 + (ys - cy) ** 2) / (rr * rr))
        a = (1 - np.exp(-a * 0.9)) * np.exp(-r * r * 1.6) * edge * (0.55 + 0.45 * noise(n, 4))
        save_alpha(a / a.max() * 0.9, f"particle/dust_cloud_{k}", lum=0.82 + 0.18 * (1 - (ys + 1) / 2) + 0.05 * noise(n, 3))
    # veil over the screen: clear in the middle, thick dust at the edges and corners, cloudy
    n = 256
    ys, xs = (np.mgrid[0:n, 0:n] + 0.5 - n / 2) / (n / 2)
    edge = np.clip((np.hypot(xs * 0.9, ys) - 0.45) / 0.75, 0, 1)
    save_alpha(edge ** 1.6 * (0.45 + 0.55 * noise(n, 5)), "misc/dust_veil")
    # streaks blowing across: thin horizontal lines of uneven length, tapering, tileable along x
    a = np.zeros((n, n))
    for _ in range(260):
        y, x, length = rnd.integers(0, n), rnd.integers(0, n), rnd.integers(12, 70)
        strength = rnd.uniform(0.15, 0.6)
        for i in range(length):
            t = i / length
            a[y, (x + i) % n] = max(a[y, (x + i) % n], strength * np.sin(np.pi * t) ** 0.7)
    save_alpha(a, "misc/dust_streaks")

    c = Tex(fill=None)  # oxygen candle: steel canister with an orange O2 band and a striker cap
    c.rect(11, 9, 20, 27, "8e98a5").rect(11, 9, 12, 27, "b8c1cc").rect(19, 9, 20, 27, "5d6570")
    c.rect(11, 14, 20, 18, ORANGE).rect(11, 14, 12, 18, "f09a63").rect(19, 14, 20, 18, "a85a2e")
    c.rect(14, 15, 15, 17, "fff3e6").rect(17, 16, 17, 17, "fff3e6")  # "O2"
    c.rect(10, 26, 21, 28, EDGE).rect(10, 8, 21, 9, EDGE)
    c.rect(13, 5, 18, 7, "4a525c").rect(13, 5, 18, 5, HI).rect(15, 3, 16, 4, RED)
    c.save("item/oxygen_candle")


def magma_chamber():
    """Teil 13c: chamber rock (basalt with faint glowing seams), magma altar, colossus trophy, magma core, glowing rock."""
    import json
    rnd = random.Random(41)
    rock("chamber_rock", "2e2523", 5, 42, ("231b19", "3d302c"))
    r = Tex()
    r.im = Image.open(OUT / "block/chamber_rock.png").convert("RGBA")
    for x0, y0, n in ((3, 2, 12), (20, 9, 14), (9, 19, 10)):  # thin seams of dull glow
        x, y = x0, y0
        for _ in range(n):
            r.px(x % S, y % S, "8a3a14").px((x + 1) % S, y % S, "1a1210")
            x, y = x + rnd.choice((-1, 0, 1)), y + 1
    r.save("block/chamber_rock")
    top = Tex(fill=None)  # altar top: basalt rim around a pool of magma with an olivine socket in its middle
    top.im = Image.open(OUT / "block/chamber_rock.png").convert("RGBA")
    for y in range(S):
        for x in range(S):
            d = ((x - 15.5) ** 2 + (y - 15.5) ** 2) ** 0.5
            if d < 11:
                top.px(x, y, "fff2c0" if d < 2.5 else "ffd070" if d < 5 + rnd.random() * 2 else "ff7a1f" if d < 9 + rnd.random() else "c2410c")
            elif d < 12.5:
                top.px(x, y, "1a1210")
    top.rect(14, 14, 17, 17, "6b8e23").rect(14, 14, 15, 15, "a9c94f")  # where the olivine goes
    top.save("block/magma_altar_top")
    side = Tex(fill=None)
    side.im = Image.open(OUT / "block/chamber_rock.png").convert("RGBA")
    side.rect(0, 0, S - 1, 2, "57413a").rect(0, 3, S - 1, 3, "1a1210").rect(0, S - 3, S - 1, S - 1, "241815")
    for x in range(3, S - 3, 7):  # glowing runnels down the sides
        for y in range(4, S - 4):
            side.px(x + (y // 6) % 2, y, "ff7a1f" if y % 4 else "ffd070")
    side.save("block/magma_altar_side")
    a = OUT.parent
    (a / "models/block/magma_altar.json").write_text(json.dumps({"parent": "minecraft:block/cube_bottom_top", "textures": {
        "top": "spacers:block/magma_altar_top", "side": "spacers:block/magma_altar_side", "bottom": "spacers:block/chamber_rock"}}, indent=2) + "\n")
    # trophy: the colossus' head and shoulders on a basalt plinth
    t = Tex(fill=None)
    for y in range(S):
        for x in range(S):
            c = _mix(COL_HI, COL_LO, y / S)
            n = rnd.random()
            t.px(x, y, _mix(c, COL_HI, 0.3) if n < 0.1 else _mix(c, COL_LO, 0.4) if n < 0.2 else c)
    for x0, n in ((4, 9), (13, 12), (24, 8)):
        x, y = x0, rnd.randint(0, 8)
        for _ in range(n):
            t.px(x, y, MAGMA).px(min(S - 1, x + 1), y, "2a120c")
            x, y = min(S - 2, max(0, x + rnd.choice((-1, 0, 1)))), min(S - 1, y + 1)
    t.rect(0, 24, S - 1, S - 1, CBAS).rect(0, 24, S - 1, 24, CBAS_HI)  # plinth rows (lower part of the sheet)
    t.rect(9, 6, 13, 7, "1a0c08").rect(18, 6, 22, 7, "1a0c08").rect(10, 7, 12, 7, MAGMA_HI).rect(19, 7, 21, 7, MAGMA_HI)  # eyes
    t.save("block/colossus_trophy")
    box = lambda f, to, uv: {"from": f, "to": to, "faces": {d: {"uv": uv, "texture": "#t"} for d in ("north", "east", "south", "west", "up", "down")}}
    (a / "models/block/colossus_trophy.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {"t": "spacers:block/colossus_trophy",
        "particle": "spacers:block/colossus_trophy"}, "elements": [
        box([2, 0, 2], [14, 3, 14], [0, 12, 16, 16]),        # plinth
        box([3, 3, 4], [13, 8, 11], [0, 6, 16, 12]),         # shoulders
        box([5, 8, 3], [11, 14, 9], [3, 0, 13, 8])]}, indent=2) + "\n")   # head, a little forward (north)
    (a / "models/item/colossus_trophy.json").write_text(json.dumps({"parent": "spacers:block/colossus_trophy"}, indent=2) + "\n")
    # magma core: molten sphere in a crust of dark rock; glowing rock: lumpy rock with hot cracks
    m = Tex(fill=None)
    g = Tex(fill=None)
    for y in range(S):
        for x in range(S):
            d = ((x + 0.5 - 16) ** 2 + (y + 0.5 - 16) ** 2) ** 0.5
            if d < 12:
                m.px(x, y, "fff2c0" if d < 3 else MAGMA_HI if d < 6 else MAGMA if d < 9 else "2a1a16" if (x * 3 + y) % 5 else MAGMA_LO)
            dr = ((x + 0.5 - 16) ** 2 + ((y + 0.5 - 17) * 1.3) ** 2) ** 0.5 + 2 * math.sin(x * 0.9) * math.cos(y * 0.7)
            if dr < 9:
                g.px(x, y, CBAS_HI if x + y < 28 else CBAS if dr < 7.5 else CBAS_LO)
    m.px(11, 10, "ffffff").px(12, 11, "fff2c0")
    for x, y in ((12, 13), (13, 14), (14, 14), (15, 15), (16, 16), (17, 16), (18, 17), (16, 18), (15, 19), (19, 15), (20, 14)):
        g.px(x, y, MAGMA_HI if (x + y) % 3 == 0 else MAGMA)
    m.save("item/magma_core")
    g.save("item/glowing_rock")
    for name in ("magma_core", "glowing_rock"):
        (a / f"items/{name}.json").write_text(json.dumps({"model": {"type": "minecraft:model", "model": f"spacers:item/{name}"}}, indent=2) + "\n")
        (a / f"models/item/{name}.json").write_text(json.dumps({"parent": "minecraft:item/generated", "textures": {"layer0": f"spacers:item/{name}"}}, indent=2) + "\n")


# Rows of the surface atlas (textures/celestial/bodies.png), top to bottom; SystemRenderer.ATLAS lists the same.
# Size of one atlas row (one body's map); SystemRenderer.ROW_EDGE is half a pixel of MAP_H.
MAP_W, MAP_H = 1024, 512
def europa_globe(col, grain, lon, lat, hexc, mix):
    """Teil 13zg: the great double ridges, Conamara Chaos and Pwyll where EuropaTerrain has them (GREAT, CONAMARA, PWYLL; same
    SplitMix hash), drawn wider than they are so that they show from space."""
    import numpy as np
    m64 = (1 << 64) - 1

    def scramble(v):
        v = (v ^ (v >> 30)) * 0xBF58476D1CE4E5B9 & m64
        v = (v ^ (v >> 27)) * 0x94D049BB133111EB & m64
        return v ^ (v >> 31)

    def draws(salt, i):  # EuropaTerrain: hash(salt, i, 0), then mix after mix, each as unit
        v = scramble(salt ^ (i * 0x9E3779B97F4A7C15 & m64))
        while True:
            yield (v >> 11) / (1 << 53)
            v = scramble(v)

    around = 22_500
    wx, wz = lon * around / (2 * math.pi), -lat * around / (2 * math.pi)

    def far(x, z):  # blocks to x, z along the globe
        l0, b0 = 2 * math.pi * x / around, -2 * math.pi * z / around
        return np.arccos(np.clip(np.sin(lat) * math.sin(b0) + np.cos(lat) * math.cos(b0) * np.cos(lon - l0), -1, 1)) * around / (2 * math.pi)

    salt = np.array(hexc("8a5a3a"), dtype=float)
    for j in range(70):
        d = draws(0x4575726F7061, j)
        x, z, a = (next(d) - 0.5) * 22_500, (next(d) - 0.5) * 11_250, math.pi * next(d)
        half, size, arcs = (3_000 + 9_000 * next(d)) / 2, next(d), next(d) < 0.3
        wave = (700 + 500 * next(d)) if arcs else (3_000 + 3_000 * next(d))
        amp = 0.13 * wave if arcs else 60 + 240 * next(d)
        for shift in (-around, 0, around):  # on round the globe
            u, v = (wx - x - shift) * math.cos(a) + (wz - z) * math.sin(a), (wz - z) * math.cos(a) - (wx - x - shift) * math.sin(a)
            off = np.sin(math.pi * u / wave)
            dist = np.abs(v - amp * (np.abs(off) if arcs else off))
            col = mix(col, salt, np.where(np.abs(u) < half, 0.85 * np.clip(1.6 - dist / (22 + 26 * size), 0, 1), 0))
    d = far(5_437, -625) / (330 * (1 + 0.5 * grain))
    col = mix(col, hexc("a87b5c"), np.clip((1 - d) * 4, 0, 0.8))
    d, turn = far(5_562, 1_562), np.arctan2(wz - 1_562, wx - 5_562) / (2 * math.pi) * 18
    k = np.round(turn)
    length, side = np.zeros(d.shape), np.zeros(d.shape)
    for i in range(18):
        r = draws(0x4575726F7061 ^ 1, i)
        ray = k % 18 == i
        length = np.where(ray, 500 + 1_500 * next(r), length)
        side = np.where(ray, 0.5 * (next(r) - 0.5), side)
    off = np.abs(turn - k - side) * 2 * math.pi / 18 * d
    white = np.where(d < length, np.clip(1.5 - off / (22 + 0.012 * d), 0, 1) * (1 - 0.6 * d / np.maximum(length, 1)), 0)
    return mix(col, hexc("ffffff"), np.maximum(white, np.clip((120 - d) / 40, 0, 1)))


def np_mix(v):
    """MarsTerrain.mix on numpy uint64 (wraps round)."""
    import numpy as np
    U = np.uint64
    with np.errstate(over="ignore"):
        v = (v ^ (v >> U(30))) * U(0xBF58476D1CE4E5B9)
        v = (v ^ (v >> U(27))) * U(0x94D049BB133111EB)
    return v ^ (v >> U(31))


def np_hash(s, i, k):
    """MarsTerrain.hash."""
    import numpy as np
    U = np.uint64
    i, k = (np.asarray(v).astype(np.int64).astype(U) for v in (i, k))
    with np.errstate(over="ignore"):
        return np_mix(np.asarray(s, U) ^ (i * U(0x9E3779B97F4A7C15)) ^ (k * U(0xC2B2AE3D27D4EB4F)))


def np_unit(s):
    """MarsTerrain.unit."""
    return (s >> s.dtype.type(11)).astype(float) / (1 << 53)


def np_noise(x, z, s):
    """MarsTerrain.noise."""
    import numpy as np
    ix, iz = np.floor(x), np.floor(z)
    fx, fz = ((t * t * t * (t * (t * 6 - 15) + 10)) for t in (x - ix, z - iz))
    a, b, c, d = (np_unit(np_hash(s, ix + i, iz + k)) * 2 - 1 for i, k in ((0, 0), (1, 0), (0, 1), (1, 1)))
    return a + (b - a) * fx + (c - a) * fz + (a - b - c + d) * fx * fz


def ring_row():
    """Saturn's ring from its inner to its outer edge, RGBA: zones, gaps and ringlets where RingTerrain.density has them."""
    import numpy as np
    r = 27_480 + 23_000 * (np.arange(MAP_W) + 0.5) / MAP_W
    n = sum(0.5 ** o * np_noise(r / 420 * 2.03 ** o, np.full_like(r, 0.5 * 2.03 ** o), 0x53617475726E + o) for o in range(3)) / 1.75
    c, b, cassini = r < 33_960, r < 43_400, r < 45_090
    dens = np.where(c, 0.22 + 0.2 * n + 0.25 * (n > 0.33), np.where(b, np.clip(0.95 + 0.25 * n, 0, 1), np.where(cassini, 0.05 + 0.2 * (n > 0.33), 0.72 + 0.35 * n)))
    dens = np.where((np.abs(r - 49_300) < 120) | (np.abs(r - 50_240) < 45), 0, dens)
    dens *= np.clip((r - 27_480) / 300, 0, 1) * np.clip((50_480 - r) / 45, 0, 1)
    tone = np.where(c[:, None], (128, 114, 98), np.where(b[:, None], (232, 217, 184), np.where(cassini[:, None], (138, 122, 104), (204, 191, 166))))
    row = np.zeros((MAP_H, MAP_W, 4))
    row[..., :3] = np.clip(tone * (1 + 0.16 * n)[:, None], 0, 255)
    row[..., 3] = np.clip(dens, 0, 1) * 255
    return row


def neptune():
    """Neptune's drift ice (docs/planeten/neptun.md, Teil 13zz6): clouded, blue-green pressed ice with fine white cracks; heavy ice, deep teal with
    glimmering crystals; and a speck of the sea's light."""
    for name, seed, lo, hi, cracks, glint in (("hot_ice", 291, "86b4c8", "c9e6ee", "eefaff", None), ("heavy_ice", 292, "0f4a63", "1f86a0", "49c4d8", "b8fbff")):
        t, rnd = Tex(), random.Random(seed)
        a, b = rgb(lo)[:3], rgb(hi)[:3]
        waves = [(rnd.randint(-2, 2), rnd.randint(-2, 2) or 1, rnd.random() * 6.28) for _ in range(5)]
        for y in range(S):
            for x in range(S):  # soft clouds, whole waves both ways so that it tiles
                k = 0.5 + sum(math.sin(2 * math.pi * (i * x + j * y) / S + p) for i, j, p in waves) / 9 + rnd.uniform(-0.05, 0.05)
                k = min(1, max(0, k))
                t.im.putpixel((x, y), tuple(int(u + (v - u) * k) for u, v in zip(a, b)) + (255,))
        for _ in range(4 if glint is None else 3):  # cracks
            x, y, turn = rnd.randrange(S), rnd.randrange(S), rnd.random() * 6.28
            for i in range(rnd.randint(8, 18)):
                t.px(int(x) % S, int(y) % S, cracks)
                turn += rnd.uniform(-0.35, 0.35)
                x, y = x + math.cos(turn), y + math.sin(turn)
        if glint:
            for _ in range(7):  # six-sided glimmering crystals
                x, y, r = rnd.randrange(S), rnd.randrange(S), rnd.choice((1, 2, 2, 3))
                for dy in range(-r, r + 1):
                    for dx in range(-r, r + 1):
                        if abs(dx) + abs(dy) / 2 <= r * 0.9:
                            t.px((x + dx) % S, (y + dy) % S, glint if abs(dx) + abs(dy) < r else "57dbe8")
        t.save(f"block/{name}")
    d = Tex(8, 8, None)
    for y in range(8):
        for x in range(8):
            r = math.hypot(x - 3.5, y - 3.5)
            if r < 4:
                d.im.putpixel((x, y), (255, 255, 255, int(255 * min(1, (1 - r / 4) * 1.6))))
    d.save("particle/sea_glimmer")


def uranus_ring_row():
    """Uranus' rings (Teil 13zx) from 1.25 to 2 planet radii, RGBA: narrow dark ringlets at their real distances (6, 5, 4, alpha, beta, eta,
    gamma, delta, and the wide bright epsilon), drawn wider than they are, in a veil of dust, so that they show from far away."""
    import numpy as np
    r = 1.25 + 0.75 * (np.arange(MAP_W) + 0.5) / MAP_W
    dens = 0.14 * np.clip((r - 1.6) / 0.03, 0, 1)
    tone = np.full(MAP_W, 92.0)
    for at, wide, strength in ((1.637, 3, 0.5), (1.652, 3, 0.45), (1.666, 3, 0.45), (1.750, 5, 0.7), (1.786, 5, 0.75), (1.834, 3, 0.5), (1.863, 4, 0.65),
                               (1.900, 4, 0.7), (1.988, 14, 0.95)):
        line = np.clip(wide / 2 + 0.5 - np.abs(r - at) * MAP_W / 0.75, 0, 1) * strength
        dens, tone = np.maximum(dens, line), np.maximum(tone, line * (200 if wide == 14 else 150))
    row = np.zeros((MAP_H, MAP_W, 4))
    row[..., :3] = tone[:, None] * np.array([1.0, 1.02, 1.05])
    row[..., 3] = np.clip(dens, 0, 1) * 255
    return row


def neptune_ring_row():
    """Neptune's rings (Teil 13zz5) from 1.25 planet radii (2,625 blocks) to 5,400 blocks, RGBA: the wide faint Galle ring, the narrow Le Verrier ring with the
    veil of Lassell outside it, and the Adams ring, whose five arcs SystemRenderer adds; dark and reddish, drawn wider than they are."""
    import numpy as np
    r = 2_625 + 2_775 * (np.arange(MAP_W) + 0.5) / MAP_W
    line = lambda at, wide, strength: np.clip((wide / 2 - np.abs(r - at)) / 6 + 0.5, 0, 1) * strength
    dens = np.maximum.reduce([0.05 * np.clip((r - 3_300) / 200, 0, 1), line(3_560, 170, 0.2), line(4_510, 22, 0.6), line(4_680, 340, 0.13), line(5_340, 24, 0.7)])
    row = np.zeros((MAP_H, MAP_W, 4))
    row[..., :3] = np.array([150, 128, 118])
    row[..., 3] = dens * np.clip((5_400 - r) / 10, 0, 1) * 255
    return row


def ganymede_globe(field, lon, lat, hexc, mix):
    """The broken crust exactly where GanymedeTerrain has it (LAYOUT, same hash and noise): dark pieces, bright ones, bands and smooth
    ice, the ray craters, Memphis Facula, Gilgamesh and the frost of the poles. Ridges are drawn wider, so that they show from space."""
    import numpy as np
    around, salt, cell, patch = 37_500, 0x47616E796D656465, 2_800, 1_100
    U, mixed, hashed, unit, noise = np.uint64, np_mix, np_hash, np_unit, np_noise

    def fbm2(x, z, s):  # MarsTerrain.fbm with two octaves
        return (noise(x, z, s) + 0.5 * noise(x * 2.03, z * 2.03, s + 1)) / 1.5

    def style(r, *limits):  # 0 tilted blocks, 1 flat-topped ridges, 2 smooth ice, 3 fine ridges
        return sum((r >= v).astype(int) for v in limits)

    def far(x, z):  # blocks to x, z along the globe
        l0, b0 = 2 * math.pi * x / around, -2 * math.pi * z / around
        return np.arccos(np.clip(np.sin(lat) * math.sin(b0) + np.cos(lat) * math.cos(b0) * np.cos(lon - l0), -1, 1)) * around / (2 * math.pi)

    x, z = lon * around / (2 * math.pi), -lat * around / (2 * math.pi)
    wx, wz = x + 260 * fbm2(x / 2_200, z / 2_200, salt ^ 11), z + 260 * fbm2(x / 2_200, z / 2_200, salt ^ 12)

    def centre(i, k):
        return (i + 0.12 + 0.76 * unit(hashed(salt ^ 25, i, k))) * cell, (k + 0.12 + 0.76 * unit(hashed(salt ^ 26, i, k))) * cell

    def galileo(cx, cz):
        return np.hypot(cx + 14_375, cz + 3_750) < 3_300

    def is_dark(i, k, cx, cz):
        return galileo(cx, cz) | (unit(mixed(hashed(salt ^ 21, i, k) ^ U(5))) < 0.6)

    best, ai, ak = np.full(x.shape, 1e18), np.zeros(x.shape), np.zeros(x.shape)
    for di in (-1, 0, 1):
        for dk in (-1, 0, 1):
            i, k = np.floor(wx / cell) + di, np.floor(wz / cell) + dk
            cx, cz = centre(i, k)
            d = (wx - cx) ** 2 + (wz - cz) ** 2
            ai, ak, best = np.where(d < best, i, ai), np.where(d < best, k, ak), np.minimum(d, best)
    ax, az = centre(ai, ak)
    gal, dark = galileo(ax, az), is_dark(ai, ak, ax, az)
    band, kind, across = np.zeros(x.shape, U), np.full(x.shape, -1), np.zeros(x.shape)
    for di in range(-2, 3):
        for dk in range(-2, 3):
            if di == dk == 0:
                continue
            i, k = ai + di, ak + dk
            bx, bz = centre(i, k)
            length = np.hypot(bx - ax, bz - az)
            d = (((ax + bx) / 2 - wx) * (bx - ax) + ((az + bz) / 2 - wz) * (bz - az)) / length
            first = di > 0 or di == 0 and dk > 0
            s = hashed(hashed(salt ^ 22, ai, ak), i, k) if first else hashed(hashed(salt ^ 22, i, k), ai, ak)
            here = (d < 110 + 480 * unit(mixed(s ^ U(1))) ** 2) & (unit(mixed(s ^ U(9))) >= 0.42) & ~(gal & galileo(bx, bz)) & (s > band)
            band, across = np.where(here, s, band), np.where(here, d if first else -d, across)
            kind = np.where(here, style(unit(mixed(s ^ U(2))), 0.45, 0.72, 0.9), kind)
    bands = []
    for j in range(14):
        s = [hashed(salt ^ 27, j, 0)]
        for _ in range(5):
            s.append(mixed(s[-1]))
        r = [float(unit(v)) for v in s]
        bands.append(((r[0] - 0.5) * 37_500, (r[1] - 0.5) * 15_000, math.pi * r[2], 1_800 + 3_500 * r[3], 110 + 260 * r[4] ** 2, int(style(np.array(r[5]), 0.4, 0.6, 0.9))))
    for j, (bx, bz, a, length, width, st) in enumerate(bands + [(-16_700, -80, 0.35, 2_500, 620, 0), (1_062, 2_198, 1.25, 2_300, 260, 2)]):
        u, v = (wx - bx) * math.cos(a) + (wz - bz) * math.sin(a), (wz - bz) * math.cos(a) - (wx - bx) * math.sin(a)
        here = (np.abs(v) < width * np.sqrt(np.clip(1 - (u / length) ** 4, 0, 1))) & (~gal | (j >= 14))
        band, kind, across = np.where(here, U(j + 1), band), np.where(here, st, kind), np.where(here, v, across)
    # the mosaic of the bright pieces
    best, seed = np.full(x.shape, 1e18), np.zeros(x.shape, U)
    for di in (-1, 0, 1):
        for dk in (-1, 0, 1):
            i, k = np.floor(wx / patch) + di, np.floor(wz / patch) + dk
            s = hashed(salt ^ 24, i, k)
            d = (wx - (i + unit(s)) * patch) ** 2 + (wz - (k + unit(mixed(s))) * patch) ** 2
            seed, best = np.where(d < best, mixed(s ^ U(7)), seed), np.minimum(d, best)
    a = math.pi * unit(mixed(seed ^ U(4)))
    own = (band == 0) & ~dark
    kind, across = np.where(own, style(unit(mixed(seed ^ U(2))), 0.35, 0.55, 0.7), kind), np.where(own, wz * np.cos(a) - wx * np.sin(a), across)

    grain = field(110, 4, 10)
    col = mix(hexc("463f38"), hexc("5b5249"), grain + 0.5)
    ridges = mix(hexc("8d8475"), hexc("cbc3b5"), 0.5 + 0.5 * np.sin(2 * math.pi * across / 190) + 0.3 * grain)
    col = mix(col, ridges, kind >= 0)
    col = mix(col, hexc("d3dadd"), kind == 2)
    facula = np.clip((390 - far(-13_740, -1_470)) / 40, 0, 1)
    col = mix(col, hexc("aaa294"), facula * (kind < 0))
    g = far(-13_000, 6_545)
    col = mix(col, mix(hexc("8f8a82"), hexc("dfe3e6"), 0.5 + 0.5 * np.cos(2 * math.pi * g / 190)), np.clip((760 - g) / 90, 0, 1))
    rays = [(-17_300, 3_950, 150, 0)]
    for i in range(-4, 4):
        for k in range(-2, 2):
            s = hashed(salt ^ 91, i, k)
            if unit(s) < 0.5:
                s1 = mixed(s)
                s2 = mixed(s1)
                rays.append(((i + float(unit(s1))) * 5_000, (k + float(unit(s2))) * 5_000, 45 + 50 * float(unit(mixed(s2))), len(rays)))
    for rx, rz, r, n in rays:
        d, turn = far(rx, rz), np.arctan2(z - rz, x - rx)
        streak = np.clip(2.2 * np.sin(turn * 7 + n) * np.sin(turn * 11 + 2 * n), 0, 1) * np.clip(1.2 - d / (9 * r), 0, 1)
        col = mix(col, hexc("f1f4f6"), np.maximum(streak, np.clip((1.9 * r - d) / (0.4 * r), 0, 1)))
    frost = np.clip((np.abs(z) - 4_300 + 1_100 * grain) / 1_600, 0, 0.88) * np.where(kind >= 0, 0.75 + 0.25 * np.sin(2 * math.pi * across / 190), 0.95)
    return mix(col, hexc("e6ebf2"), frost)


def io_globe(col, field, lon, lat, hexc, mix):
    """Teil 13zj: no craters, but red-brown poles, white frost, dark volcanoes (some in rings of fallout), and Loki and Pele where IoTerrain
    has them (LOKI, PELE), a little larger than they are so that they show from space."""
    import numpy as np
    around = 25_000

    def far(x, z):  # blocks to x, z along the globe
        l0, b0 = 2 * math.pi * x / around, -2 * math.pi * z / around
        return np.arccos(np.clip(np.sin(lat) * math.sin(b0) + np.cos(lat) * math.cos(b0) * np.cos(lon - l0), -1, 1)) * around / (2 * math.pi)

    grain = field(92, 5, 14)
    col = mix(col, hexc("cf8a3a"), (field(93, 5, 3) + 0.2 * grain - 0.25) * 4)
    col = mix(col, hexc("f3f0e0"), (field(94, 5, 4) + 0.3 * grain - 0.3) * 4)
    pole = np.abs(lat) * around / (2 * math.pi) + 700 * field(95, 3, 3) + 250 * grain
    col = mix(col, hexc("a5502e"), 0.85 * np.clip((pole - 3_400) / 1_000, 0, 1))
    rnd = np.random.default_rng(96)
    spots = [(rnd.uniform(-0.5, 0.5) * around, math.asin(rnd.uniform(-0.95, 0.95)) * around / (2 * math.pi), rnd.uniform(60, 150), rnd.random()) for _ in range(90)]
    for x, z, r, kind in [s for s in spots if math.hypot(s[0] - 7_292, s[1] - 1_319) > 1_900] + [(7_292, 1_319, 120, 0)]:
        d = far(x, z)
        if kind < 0.3:  # erupting: a red or white ring of fallout
            out = 1_300 if x == 7_292 else 6 * r
            ring = np.clip(1.6 - np.abs(d / out + 0.12 * grain - 0.75) / 0.16, 0, 1)
            col = mix(mix(col, hexc("cf8a3a"), 0.6 * np.clip(4 * (0.6 - d / out), 0, 1)), hexc("b03e22" if kind < 0.15 else "f6f3e6"), 0.9 * ring)
        col = mix(col, hexc("2b211c"), 0.95 * np.clip((r - d + 25 * grain) / 25, 0, 1))
    d = far(3_542, -903)
    col = mix(col, hexc("1f1a18"), np.clip((290 - d + 20 * grain) / 25, 0, 1))
    return mix(col, hexc("d8a748"), np.clip((120 - d) / 25, 0, 1))


CELESTIAL_ATLAS = ["sun", "mercury", "venus", "earth", "moon", "mars", "phobos", "deimos", "jupiter", "io", "europa", "ganymede",
                   "callisto", "saturn", "titan", "uranus", "miranda", "ariel", "umbriel", "titania", "oberon", "neptune", "triton",
                   "plain", "ring", "uranus_ring", "neptune_ring"]  # at most 32 rows of MAP_H: 16,384 pixels is what most graphics cards take


def polar_cyclones(col, lat, lon, hexc, mix):
    """Jupiter's polar cyclones on the map (JupiterAir.CYCLONE_*, Teil 13x), drawn in a flat view of each pole so they are
    true to shape on the sphere: spiral storms packed edge to edge round the pole, eight in the north (an octagon), five
    in the south (a pentagon), one on each pole; turning against the clock in the north, with it in the south, as in
    the Juno pictures. Drawn wider than in the world (radius 750/1,100) so they touch; their middles are where they are."""
    import numpy as np
    for count, offset, north in ((8, 9375, 1), (5, 0, -1)):
        c0 = 2 * math.pi * (37_500 - 34_600) / 150_000  # radians from the pole
        r = c0 * math.sin(math.pi / count) * 1.05  # half the gap between neighbours: they touch
        c = math.pi / 2 - north * lat
        X, Y = c * np.cos(lon), c * np.sin(lon)
        middles = [(c0 * math.cos(a), c0 * math.sin(a)) for a in (2 * math.pi * (offset + k * 150_000 / count) / 150_000 for k in range(count))]
        for x0, y0 in middles + [(0, 0)]:
            d = np.hypot(X - x0, Y - y0) / r
            arms = 0.5 + 0.5 * np.cos(3 * (np.arctan2(Y - y0, X - x0) + north * 2.2 * np.log(d + 0.08)))
            storm = mix(hexc("6f8099"), hexc("f1ede4"), arms * np.clip(d * 3, 0, 1))  # dark eye, pale arms
            col = mix(col, storm, np.clip((1 - d) * 4, 0, 1) * 0.95)
    return col


def planets():
    """Map icons of the bodies for the navigation computer (64x64, lit from the upper left), drawn from noise on the sphere;
    from the same noise the surface atlas for the sky (Teil 17j): one MAP_W x MAP_H row per body, longitude along x (0 at the
    left, eastward), north pole at the top, unlit; then a plain white row (stars, glows, bodies without a map) and
    the rings of Saturn, Uranus and Neptune (x = inner to outer edge, alpha = density)."""
    import numpy as np
    rows = {}
    for view in ("icon", "map"):
        if view == "icon":
            n = 64
            ys, xs = (np.mgrid[0:n, 0:n] + 0.5 - n / 2) / (n / 2 - 1)
            r2 = xs ** 2 + ys ** 2
            inside = r2 < 1
            z = np.sqrt(np.clip(1 - r2, 0, 1))
            tilt = math.radians(20)  # poles tipped toward the viewer
            px, py, pz = xs, -ys * math.cos(tilt) + z * math.sin(tilt), ys * math.sin(tilt) + z * math.cos(tilt)
        else:
            # same axes as SystemRenderer.sphere: polar angle t from +y, longitude p from +x towards +z
            t, p = np.mgrid[0:MAP_H, 0:MAP_W] + 0.5
            t, p = t * math.pi / MAP_H, p * 2 * math.pi / MAP_W
            xs = px = np.sin(t) * np.cos(p)
            py, pz = np.cos(t), np.sin(t) * np.sin(p)
            z, ys = np.ones_like(t), np.zeros_like(t)  # only the icons use them (sun limb, light)
        lat = np.arcsin(np.clip(py, -1, 1))
        light = np.array([-0.55, 0.5, 0.67])
        light /= np.linalg.norm(light)
        lit = np.clip(xs * light[0] - ys * light[1] + z * light[2], 0, 1)

        def field(seed, octaves=5, scale=2.0):
            """Smooth noise on the sphere, about -1..1: random waves in 3D, higher ones weaker."""
            rnd = np.random.default_rng(seed)
            out = np.zeros_like(xs)
            for o in range(octaves):
                for _ in range(4):
                    k = rnd.normal(size=3)
                    k = k / np.linalg.norm(k) * scale * 2 ** o
                    out += math.pow(0.55, o) * np.sin(k[0] * px + k[1] * py + k[2] * pz + rnd.uniform(0, 6.3))
            return out / 2.2

        def mix(a, b, t):
            t = np.clip(t, 0, 1)[..., None]
            return np.array(a) * (1 - t) + np.array(b) * t

        def hexc(c):
            return [int(c[i:i + 2], 16) for i in (0, 2, 4)]

        def craters(col, seed, count, dark=0.75, size=0.18):
            rnd = np.random.default_rng(seed)
            for _ in range(count):
                c = rnd.normal(size=3)
                c /= np.linalg.norm(c)
                rad = size * rnd.uniform(0.3, 1)
                d = np.sqrt((px - c[0]) ** 2 + (py - c[1]) ** 2 + (pz - c[2]) ** 2)
                col *= np.where(d < rad, dark, 1)[..., None]
                col *= np.where((d >= rad) & (d < rad * 1.25), 1.12, 1)[..., None]
            return col

        def rocky(a, b, seed, crater_count=26):
            col = mix(hexc(a), hexc(b), field(seed) * 0.8 + 0.5)
            return craters(col, seed + 1, crater_count)

        def gas(colors, seed, turbulence=0.25, spot=None):
            t = (lat / (math.pi / 2) + 1) / 2 * (len(colors) - 1) + field(seed, 4, 1.5) * turbulence
            t = np.clip(t, 0, len(colors) - 1.001)
            lo = np.floor(t).astype(int)
            cs = np.array([hexc(c) for c in colors], dtype=float)
            f = (t - lo)[..., None]
            col = cs[lo] * (1 - f) + cs[lo + 1] * f
            col *= (1 + 0.08 * np.sin(lat * 38 + field(seed + 5, 3, 2) * 2))[..., None]  # fine bands
            if spot:
                d = ((px - spot[0]) / 0.28) ** 2 + ((py - spot[1]) / 0.14) ** 2
                front = pz > 0
                if view == "map" and len(spot) > 3:  # where the dimension has it: longitude, latitude, half widths (radians)
                    dl = (np.arctan2(pz, px) - spot[3] + math.pi) % (2 * math.pi) - math.pi
                    d, front = (dl / spot[5]) ** 2 + ((lat - spot[4]) / spot[6]) ** 2, True
                elif view == "map":
                    d = np.where(pz > 0, d, 9)  # only on the front, as in the icon
                col = mix(col, hexc(spot[2]), (1 - d) * 3) if pz.any() else col
                col = np.where(((d < 1) & front)[..., None], mix(col, hexc(spot[2]), 1 - d), col)
            return col

        def earth(seed):
            land = field(seed, 5, 1.6) > -0.12
            col = np.where(land[..., None], mix(hexc("4f8a3a"), hexc("a08a58"), field(seed + 2) + 0.5), mix(hexc("1d4f9a"), hexc("2a6cc0"), field(seed + 3) + 0.5))
            ice = np.abs(lat) > 1.2
            col = np.where(ice[..., None], np.array(hexc("f2f6fa"), dtype=float), col)
            clouds = np.clip(field(seed + 7, 5, 2.5) * 1.6 - 0.2, 0, 0.9)
            return mix(col, [250, 252, 255], clouds)

        def mars(seed):
            col = mix(hexc("b6532d"), hexc("d98a52"), field(seed) * 0.9 + 0.5)
            col = mix(col, hexc("5e2c1c"), (field(seed + 4, 4, 1.4) - 0.25) * 2.5)  # dark plains
            col = craters(col, seed + 1, 14, 0.85, 0.12)
            return np.where((lat > 1.28)[..., None], np.array(hexc("f4efe8"), dtype=float), col)

        def save(name, col, glow=False):
            if view == "map":
                rows[name] = col
                return
            col = col * (0.22 + 0.78 * lit)[..., None] if not glow else col
            limb = np.clip((1 - np.sqrt(r2)) * (n / 2), 0, 1)
            col = col * (0.75 + 0.25 * z)[..., None]  # darker towards the rim
            a = np.where(inside, limb, 0)
            im = np.dstack([np.clip(col, 0, 255), a * 255]).astype(np.uint8)
            out = OUT / "gui" / "body" / f"{name}.png"
            out.parent.mkdir(parents=True, exist_ok=True)
            Image.fromarray(im, "RGBA").save(out)

        sun = mix(hexc("ffb43a"), hexc("fff1b0"), field(1, 6, 4) * 0.7 + 0.6)
        save("sun", sun * (0.8 + 0.25 * z)[..., None], glow=True)
        save("mercury", rocky("6f6863", "a39a92", 10, 40))
        save("venus", mix(hexc("d9b56a"), hexc("f3e3b5"), field(20, 4, 1.2) * 0.8 + 0.5 + 0.2 * np.sin(lat * 6)))
        save("earth", earth(30))
        save("moon", rocky("7c7c7c", "b9b9b6", 40, 34))
        save("mars", mars(50))
        save("phobos", rocky("4f4741", "7a6e63", 60, 18))
        save("deimos", rocky("6a5f55", "8f8376", 70, 12))
        # the Great Red Spot on the map where JupiterAir.SPOT_* puts it (x 0, z 9200, half axes 2700 x 1800 of 150,000)
        grs = [2 * math.pi * v / 150_000 for v in (0, -9200, 2700, 1800)]
        jupiter = gas(["c9a77a", "e8d8b8", "a8714a", "f0e4c8", "b98b5e", "efe2c4", "a8714a", "e8d8b8", "c9a77a"], 80, 0.3, (0.35, -0.3, "c0563a", *grs))
        if view == "map":  # Teil 13x: blue-grey past 65°, the cyclones where JupiterAir puts them
            jupiter = mix(jupiter, hexc("9eadbf"), 0.85 * np.clip((np.abs(lat) - math.radians(60)) / math.radians(4.8), 0, 1))  # JupiterAir.polar
            jupiter = polar_cyclones(jupiter, lat, np.arctan2(pz, px), hexc, mix)
        save("jupiter", jupiter)
        save("io", io_globe(mix(hexc("dcc64c"), hexc("ecdf83"), field(90) + 0.5), field, np.arctan2(pz, px), lat, hexc, mix))
        save("europa", europa_globe(mix(hexc("cdbfa6"), hexc("efe9de"), field(100) + 0.5), field(101, 4, 3), np.arctan2(pz, px), lat, hexc, mix))
        save("ganymede", ganymede_globe(field, np.arctan2(pz, px), lat, hexc, mix))
        # Teil 13za: the ring basins where CallistoTerrain.BASINS puts them (x, z, centre, outer ring, rings of 35,000)
        callisto = rocky("3f3a35", "6d655c", 120, 50)
        lon = np.arctan2(pz, px)
        for bx, bz, inner, outer, count in ((-5450, -1350, 700, 4000, 10), (-13600, -3100, 350, 1850, 6)):
            l0, b0 = 2 * math.pi * bx / 35_000, -2 * math.pi * bz / 35_000
            ang = np.arccos(np.clip(np.sin(lat) * math.sin(b0) + np.cos(lat) * math.cos(b0) * np.cos(lon - l0), -1, 1)) * 35_000 / (2 * math.pi)
            callisto = mix(callisto, hexc("b9b4aa"), np.clip((inner * 1.1 - ang) / (0.3 * inner), 0, 0.85))
            for k in range(1, count + 1):
                rk = inner * (outer / inner) ** (k / count)
                callisto = mix(callisto, hexc("8c857b"), 0.5 * np.exp(-((ang - rk) / (0.012 * outer)) ** 2))
        save("callisto", callisto)
        saturn_col = gas(["d8c08a", "eadbb0", "c9a874", "f1e6c4", "d2b680", "eadbb0", "d8c08a"], 130, 0.15)
        save("saturn", saturn_hexagon(saturn_col, lat, np.arctan2(pz, px), hexc, mix))
        save("titan", mix(hexc("c98a3a"), hexc("e8b45e"), field(140, 3, 1) * 0.5 + 0.5 + 0.15 * np.sin(lat * 4)))
        # Teil 13zx: almost without a feature, a brighter cap of haze round the pole that has the sun (north), darker in the south
        uranus = mix(hexc("7cc4ce"), hexc("aee4e7"), 0.5 + 0.35 * lat + 0.05 * field(150, 3, 1.2)) * (1 + 0.012 * np.sin(lat * 26))[..., None]
        save("uranus", mix(uranus, hexc("d6f3f2"), 0.75 * np.clip((lat - 0.75) / 0.35, 0, 1)))
        lon = np.arctan2(pz, px)

        def spot(col, lon0, lat0, rad, color, strength=0.9, edge=0.25):
            """A round patch (degrees), soft over its outer quarter."""
            l0, b0 = math.radians(lon0), math.radians(lat0)
            ang = np.degrees(np.arccos(np.clip(np.sin(lat) * math.sin(b0) + np.cos(lat) * math.cos(b0) * np.cos(lon - l0), -1, 1)))
            return mix(col, hexc(color), strength * np.clip((rad - ang) / (edge * rad), 0, 1))

        def cracks(col, seed, color, wide, scale=1.4):
            """Long winding canyons: where a smooth noise crosses zero."""
            return mix(col, hexc(color), 0.85 * np.clip(1 - np.abs(field(seed, 4, scale)) / wide, 0, 1))
        # the five big moons, only to look at: Miranda pieced together from three grooved coronae, Ariel bright with canyons, Umbriel
        # the darkest with one bright ring (Wunda), Titania with a long rift, Oberon with dark crater floors and one high peak
        miranda = craters(mix(hexc("8f9294"), hexc("b9bbbb"), field(151) * 0.8 + 0.5), 152, 46, 0.8, 0.16)
        for lon0, lat0, size in ((75, -6, 34), (200, -62, 30), (290, 12, 36)):
            l0, b0 = math.radians(lon0), math.radians(lat0)
            u, v = (np.degrees((lon - l0 + math.pi) % (2 * math.pi) - math.pi) * np.cos(lat)), np.degrees(lat - b0)
            box = (np.abs(u) ** 3 + np.abs(v) ** 3) ** (1 / 3) + 3 * field(153, 3, 2)  # rounded squares, as the real ones
            grooves = mix(hexc("6d7072"), hexc("cfd1d0"), 0.5 + 0.5 * np.sin(box * 1.1))
            miranda = np.where((box < size)[..., None], grooves, miranda)
        save("miranda", miranda)
        save("ariel", cracks(cracks(rocky("b3aea8", "dad6d0", 154, 24), 156, "8a857f", 0.05), 157, "eeebe6", 0.03))
        umbriel = rocky("4f4f54", "6e6e72", 158, 44)
        umbriel = spot(spot(umbriel, 90, -8, 13, "d9dadb"), 90, -8, 8, "606065")
        save("umbriel", umbriel)
        save("titania", cracks(rocky("8e8074", "b9aa9c", 160, 40), 162, "d3c7bb", 0.035, 1.0))
        oberon = rocky("75665c", "9c8a7d", 163, 48)
        for k, (lon0, lat0, rad) in enumerate(((40, -40, 9), (200, 15, 8), (300, -20, 10), (120, 35, 7))):
            oberon = spot(spot(oberon, lon0, lat0, rad * 1.5, "bfb0a4", 0.6), lon0, lat0, rad, "3c322c")
        save("oberon", oberon)
        # Teil 13zz5: on the map no dark spot, SystemRenderer draws it where it is just now; white streaks of high cloud along the bands
        neptune = gas(["2f56c0", "3d6ad6", "2a4cae", "4774e0", "2f56c0"], 160, 0.2, (-0.25, -0.2, "1c3482") if view == "icon" else None)
        cx, cz = np.cos(lon), np.sin(lon)

        def torn(along, across, seed):
            """Noise stretched along the bands, without a seam at longitude 0."""
            return 0.5 * (np_noise(cx * along + 100, cz * along + lat * across, seed) + np_noise(cx * along - lat * across, cz * along - 100, seed + 1))
        streaks = np.clip(2.2 * (torn(2.2, 26, 164) + 0.5 * torn(7, 75, 166)) - 0.95, 0, 1) * np.clip(1.6 - 1.5 * np.abs(np.abs(lat) - 0.55), 0, 1)
        save("neptune", mix(neptune, hexc("eaf3ff"), 0.85 * streaks))
        # Teil 13zz11: the terrain itself, seen from above (tools/TritonMap.java writes the picture)
        flat = np.asarray(Image.open(Path(__file__).parent / "triton_map.png").convert("RGB"), dtype=float)
        save("triton", flat[np.clip(((0.5 - lat / math.pi) * flat.shape[0]).astype(int), 0, flat.shape[0] - 1), ((np.arctan2(pz, px) / (2 * math.pi) + 0.5) * flat.shape[1]).astype(int) % flat.shape[1]])
    plain = np.full((MAP_H, MAP_W, 3), 255.0)
    atlas = [np.dstack([np.clip(rows[k], 0, 255), np.full((MAP_H, MAP_W), 255.0)]) for k in CELESTIAL_ATLAS[:-4]]
    atlas += [np.dstack([plain, np.full((MAP_H, MAP_W), 255.0)]), ring_row(), uranus_ring_row(), neptune_ring_row()]
    out = OUT / "celestial" / "bodies.png"
    out.parent.mkdir(parents=True, exist_ok=True)
    Image.fromarray(np.vstack(atlas).astype(np.uint8), "RGBA").save(out)


def jump_drive():
    """Teil 14c: the jump crystal (violet-blue shard); the drive itself is in ship_blocks()."""
    c = Tex(fill=None)  # crystal: tall shard leaning right, light left face, dark right face
    for y in range(4, 29):
        w = min(y - 3, 28 - y, 6)
        mid = 16 + (y - 16) // 6
        c.rect(mid - w, y, mid - 1, y, "8f9cff").rect(mid, y, mid + w, y, "4b55d6")
        c.px(mid - w, y, "3a3fb0").px(mid + w, y, "2c2f8a")
    c.rect(13, 9, 14, 16, "d4dbff").px(13, 8, "ffffff").px(19, 22, "6f7cf0").px(18, 23, "6f7cf0")
    c.save("item/jump_crystal")

    def shard(t, foot, tip, wide):
        """A crystal from its foot to its tip: a lit left face, a dark right one, an edge between them."""
        n = foot[1] - tip[1]
        for i in range(n + 1):
            y, mid, w = foot[1] - i, foot[0] + (tip[0] - foot[0]) * i / n, max(0, min(wide, (n - i) * 0.9))
            for k in range(-math.ceil(w), math.ceil(w) + 1):
                if abs(k) <= w + 0.3:
                    t.px(round(mid + k), y, "3a3fb0" if k <= -w else "2c2f8a" if k >= w else "d4dbff" if k == 0 and i > n // 3 else "8f9cff" if k < 1 else "4b55d6")
    c = Tex(fill=None)  # Teil 13zz13: the cluster in a dead vent, soot at its foot
    for foot, tip, wide in (((9, 30), (3, 15), 2), ((23, 30), (29, 13), 2), ((12, 30), (10, 7), 2), ((20, 30), (22, 9), 2.4), ((16, 31), (16, 2), 3), ((7, 31), (6, 23), 1.4), ((25, 31), (26, 22), 1.4)):
        shard(c, foot, tip, wide)
    c.px(14, 9, "ffffff").px(14, 10, "ffffff").px(21, 14, "ffffff").px(10, 12, "ffffff")
    c.save("block/jump_crystal_cluster")
    c = Tex(fill=None)  # a splinter of it
    shard(c, (12, 25), (20, 6), 2.6)
    c.px(17, 11, "ffffff").px(16, 13, "ffffff")
    c.save("item/jump_crystal_splinter")


def winter_camp():
    """Teil 13zz14: the chambers the six sleep in: white shells with a padded back, their glass frozen over, then thawing."""
    t = Tex(fill="d6dde2")
    t.frame(0, 0, 31, 31, "9aa6b0").rect(1, 1, 30, 1, "f4f8fa").rect(1, 1, 1, 30, "eef3f5").rect(0, 15, 31, 16, "3f9aa6").rect(0, 15, 31, 15, "7fd0d8")
    for x, y in ((4, 4), (27, 4), (4, 27), (27, 27)):
        t.px(x, y, "7c8892").px(x + 1, y + 1, "ffffff")
    t.save("block/cryo_frame")
    for half in ("lower", "upper"):
        t = Tex(fill="1f4650")
        for y in range(0, 32, 8):  # quilted
            for x in range(0, 32, 8):
                t.rect(x, y, x + 7, y + 7, "2b5c68").rect(x + 1, y + 1, x + 5, y + 2, "3d7886").rect(x, y + 7, x + 7, y + 7, "16343c").rect(x + 7, y, x + 7, y + 7, "16343c")
        if half == "upper":
            t.rect(6, 6, 25, 15, "17323a").rect(7, 7, 24, 14, "356c78")  # the head rest
        else:
            t.rect(12, 24, 19, 27, "10262c").rect(13, 25, 14, 26, GREEN).rect(16, 25, 18, 25, BLUE)
        t.save(f"block/cryo_pad_{half}")
        for n, thick in (("frozen", 1.0), ("thawing", 0.35)):
            t, rnd = Tex(fill=None), random.Random(half)
            for y in range(S):
                for x in range(S):
                    yy = y if half == "upper" else y + S
                    edge = max(0, 1 - min(x, S - 1 - x, yy if half == "upper" else 2 * S - 1 - yy) / 11)  # frost grows in from the frame; one sees the face
                    k = thick * (0.32 + 0.9 * edge ** 0.8 + 0.14 * math.sin(x * 0.9 + 1.7 * math.sin(yy * 0.35)) + 0.16 * (rnd.random() - 0.5))
                    t.im.putpixel((x, y), (*rgb(_mix("a8d4e6", "ffffff", min(1, max(0, k))))[:3], int(34 + 205 * min(1, max(0, k)))))
            for _ in range(5 if n == "frozen" else 0):  # ferns of frost
                x, y, a = rnd.choice((0, S - 1)), rnd.randrange(S), rnd.uniform(-0.6, 0.6)
                q = 1 if x == 0 else -1
                for i in range(rnd.randint(8, 14)):
                    for d in (0, -(i % 3), i % 3):
                        px, py = int(x + q * i - q * abs(d)), int(y + a * i + d)
                        if 0 <= px < S and 0 <= py < S:
                            t.im.putpixel((px, py), (255, 255, 255, 235))
            t.save(f"block/cryo_glass_{half}_{n}")
    t = Tex(fill="bff4ff")
    t.frame(0, 0, 31, 31, "8ad0de").rect(4, 4, 27, 27, "eefdff")
    t.save("block/cryo_light")


def heat_shield_machine():
    """Heat shield multiblock: controller front (shield arc on a screen), emitter mast, dish and crystal."""
    for name, led, arc in (("formed", GREEN, BLUE), ("unformed", RED, "3a5f80")):
        f = Tex().panel()  # screen: a ship under a glowing arc
        f.rect(5, 5, 26, 20, RECESS).rect(6, 6, 25, 19, DEEP)
        for x in range(7, 25):
            y = round(17 - 9 * math.sqrt(max(0.0, 1 - ((x - 15.5) / 9) ** 2)))
            f.px(x, y, arc).px(x, y + 1, arc if name == "formed" and 10 < x < 21 else DEEP)
        f.rect(13, 15, 18, 17, HI).rect(14, 14, 17, 14, HI)
        f.rect(6, 23, 25, 23, SEAM).rect(6, 24, 25, 24, FACE2)
        f.rect(22, 25, 26, 27, EDGE).rect(23, 26, 25, 26, led)
        f.save(f"block/heat_shield_controller_front_{name}")
    m = Tex(fill="8a929c")  # mast: titanium with copper coil bands
    for y in range(2, S - 2, 6):
        m.rect(0, y, S - 1, y + 2, "b86b2e").rect(0, y, S - 1, y, "d88a4a").rect(0, y + 2, S - 1, y + 2, "7a4520")
    m.rect(0, 0, 0, S - 1, "a9b1ba").rect(S - 1, 0, S - 1, S - 1, "5d656e")
    m.save("block/heat_shield_emitter_mast")
    for name, inner, mid, outer in (("on", "ffffff", "bff0ff", BLUE), ("off", "6f8796", "4c6272", "34444f")):
        c = Tex(fill=outer)  # crystal: bright core fading out to the edges
        for y in range(S):
            for x in range(S):
                r = abs(x - 15.5) / 16 + abs(y - 15.5) / 40
                if r < 0.25:
                    c.px(x, y, inner)
                elif r < 0.55:
                    c.px(x, y, mid)
        c.save(f"block/heat_shield_emitter_core_{name}")



def gantry():
    """Teil 15c: shipyard gantry blocks: rail (steel head over a bolted base), the bridge's truss piece (yellow lattice,
    see-through) and the controller (console with the hull being welded on screen)."""
    r = Tex(fill=GUN[0])  # rail head and web: polished top, dark sides
    r.rect(0, 0, S - 1, 1, CHROME[1]).rect(0, 2, S - 1, 3, CHROME[0]).rect(0, S - 2, S - 1, S - 1, GUN[2])
    for x in range(0, S, 8):
        r.rect(x, 4, x, S - 3, GUN[2])
    r.save("block/gantry_rail")
    b = Tex().panel()  # rail base: bolted plate with hazard edges
    for y in range(S):
        for x in list(range(0, 3)) + list(range(S - 3, S)):
            b.px(x, y, AMBER if (x + y) // 3 % 2 else "26282c")
    for y in (6, 25):
        b.rect(7, y, 8, y + 1, HI).rect(23, y, 24, y + 1, HI)
    b.save("block/gantry_rail_base")
    t = Tex(fill=None)  # truss: frame and an X brace, holes between
    t.frame(0, 0, S - 1, S - 1, YELLOW[2]).frame(1, 1, S - 2, S - 2, YELLOW[0]).frame(2, 2, S - 3, S - 3, YELLOW[1])
    for i in range(3, S - 3):
        for d in (0, 1):
            t.px(i, min(S - 4, i + d), YELLOW[0]).px(S - 1 - i, min(S - 4, i + d), YELLOW[0])
    t.save("block/gantry_truss")
    f = Tex().panel()  # controller front: hull outline being welded, progress bar, status lights
    f.rect(4, 4, 27, 21, RECESS).rect(5, 5, 26, 20, DEEP)
    f.rect(8, 14, 23, 15, "2fae68").rect(10, 11, 20, 13, "2fae68").rect(13, 8, 16, 10, "2fae68")  # hull
    f.rect(6, 18, 25, 18, EDGE).rect(6, 18, 17, 18, AMBER)
    f.px(20, 12, "fff2c0").px(19, 11, AMBER).px(21, 11, AMBER)  # spark
    f.rect(5, 24, 26, 26, "26282c")
    for x in range(5, 27):
        if (x // 3) % 2:
            f.rect(x, 24, x, 26, AMBER)
    f.rect(23, 28, 24, 29, GREEN).rect(19, 28, 20, 29, RED)
    f.save("block/gantry_controller_front")
    s_ = Tex().panel()  # side: plate with a hazard band at the foot
    for y in range(25, 29):
        for x in range(3, S - 3):
            s_.px(x, y, AMBER if (x + y) // 3 % 2 else "26282c")
    s_.save("block/gantry_controller_side")
    top = Tex().panel()  # top: two joysticks and buttons
    for cx in (10, 21):
        top.rect(cx - 3, 12, cx + 3, 18, EDGE).rect(cx - 1, 14, cx + 1, 16, "26282c").px(cx, 15, RED)
    top.rect(7, 23, 9, 24, GREEN).rect(13, 23, 15, 24, AMBER).rect(19, 23, 21, 24, RED)
    top.save("block/gantry_controller_top")

def _titanium(im):
    """Titanium tier: greys lighter and bluish, LEDs and coloured marks keep their colour."""
    for y in range(im.height):
        for x in range(im.width):
            r, g, b, a = im.getpixel((x, y))
            if a and abs(r - g) < 20 and abs(g - b) < 30:
                r, g, b = min(255, int(r * 1.6) + 10), min(255, int(g * 1.65) + 14), min(255, int(b * 1.7) + 22)
            im.putpixel((x, y), (r, g, b, a))
    return im


def _plate(cols=GUN, rivets=True):
    """Machine-style plate (Skill spacers-style): flat colour, dark outline, light upper edge, rivets, no grain."""
    t = Tex(fill=cols[0])
    t.frame(0, 0, S - 1, S - 1, _mix(cols[2], "000000", 0.35)).rect(1, 1, S - 2, 1, cols[1])
    if rivets:
        for x, y in ((3, 3), (S - 5, 3), (3, S - 5), (S - 5, S - 5)):
            t.px(x, y, cols[1]).px(x + 1, y + 1, cols[2])
    return t


def _stripes(t, y0, y1, x0=0, x1=S - 1):
    for y in range(y0, y1 + 1):
        for x in range(x0, x1 + 1):
            t.px(x, y, YELLOW[0] if (x + y) // 3 % 2 else "26282c")
    return t


def _elements(boxes):
    """Block model elements from (from, to, {face: texture}) boxes; UVs follow the position (vanilla default), faces
    on the block's outside are culled against the neighbour."""
    out = []
    for f, t, faces in boxes:
        fs = {}
        for d, tex in faces.items():
            fs[d] = {"texture": "#" + tex}
            edge = {"north": f[2] == 0, "south": t[2] == 16, "west": f[0] == 0, "east": t[0] == 16, "down": f[1] == 0, "up": t[1] == 16}[d]
            if edge:
                fs[d]["cullface"] = d
        out.append({"from": f, "to": t, "faces": fs})
    return out


def _cross(axis, c, w, start, end, faces):
    """Round part along an axis in block units: the stepped cross of _round, as model boxes."""
    out = []
    for o, size, *_ in _round(axis, c, w, start, end - start, None):
        out.append((o, [o[i] + size[i] for i in range(3)], faces))
    return out


SIDES = ("north", "south", "east", "west", "up", "down")


def ship_blocks():
    """Teil 15b: engines, fuel tanks and cables in the machine style (block models with shapes, Skill spacers-style)."""
    import json
    models = OUT.parent / "models/block"
    # --- engine: housing at the back, a stepped bell widening to the nozzle (north, FACING), fuel lines ---
    housing = _plate()
    for y in (7, 12, 17, 22):  # cooling slots
        housing.rect(6, y, 25, y + 1, GUN[2]).rect(6, y + 2, 25, y + 2, GUN[1])
    back = _plate()  # feed port: kerosene ring (yellow), status LEDs
    back.rect(9, 9, 22, 22, _mix(GUN[2], "000000", 0.35)).rect(10, 10, 21, 21, YELLOW[0]).rect(10, 10, 21, 10, YELLOW[1])
    back.rect(12, 12, 19, 19, DEEP).rect(14, 14, 17, 17, "15171a").rect(5, 26, 6, 27, GREEN).rect(25, 26, 26, 27, BLUE)
    bell = Tex(fill=STEEL[0])  # bell: steel, lighter in the middle of each face, heat tint toward the rim
    for x in range(S):
        for y in range(S):
            m = 1 - abs(x - 15.5) / 16
            bell.px(x, y, _mix(_mix(STEEL[2], STEEL[1], m), "8a6a4a", 0.18 if (x + y) % 9 == 0 else 0))
    nozzle = Tex(fill=STEEL[2])  # exhaust: chrome rim, dark throat, a glow deep inside
    for y in range(S):
        for x in range(S):
            r = math.hypot(x - 15.5, y - 15.5)
            c = CHROME[1] if r > 11 else CHROME[0] if r > 10 else DEEP if r > 6 else "2a1c14" if r > 4 else ORANGE if r > 2 else AMBER
            nozzle.px(x, y, c)
    _stripes(housing, 28, 29, 2, S - 3)
    for tier, ring, tint in (("engine", YELLOW, False), ("titanium_engine", ("5fb4e6", BLUE, "3a7fae"), True)):
        tex = {"housing": housing, "back": back, "bell": bell, "nozzle": nozzle}
        if tier == "titanium_engine":  # hydrogen: blue ring
            back_t = _plate()
            back_t.im = back.im.copy()
            back_t.rect(10, 10, 21, 21, ring[0]).rect(10, 10, 21, 10, ring[1]).rect(12, 12, 19, 19, DEEP).rect(14, 14, 17, 17, "15171a")
            tex = {**tex, "back": back_t}
        for name, t in tex.items():
            im = t.im.copy()
            if tint and name != "nozzle":
                im = _titanium(im)
            im.save(OUT / f"block/{tier}_{name}.png")
        boxes = [([0, 0, 9], [16, 16, 16], {"north": "housing", "south": "back", "east": "housing", "west": "housing", "up": "housing", "down": "housing"})]
        boxes += _cross("z", (8, 8), 8, 7, 9, {d: "bell" for d in ("north", "east", "west", "up", "down")})       # throat
        boxes += _cross("z", (8, 8), 10, 4, 7, {d: "bell" for d in ("north", "east", "west", "up", "down")})
        boxes += _cross("z", (8, 8), 12, 2, 4, {d: "bell" for d in ("south", "east", "west", "up", "down")})
        boxes += _cross("z", (8, 8), 14, 0, 2, {"north": "nozzle", "south": "bell", "east": "bell", "west": "bell", "up": "bell", "down": "bell"})
        for x in (2, 13):  # fuel lines from the housing to the throat
            boxes.append(([x, 12, 5], [x + 1, 13, 9], {d: "line" for d in ("east", "west", "up", "down", "north")}))
        (models / f"{tier}.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {
            "particle": f"spacers:block/{tier}_housing", **{n: f"spacers:block/{tier}_{n}" for n in tex},
            "line": "spacers:block/cable_collar"}, "elements": _elements(boxes)}, indent=2) + "\n")
    # --- fuel tank: a round tank in a square frame (plates top and bottom, four posts), sight glass and a band ---
    for tier, fluid, tint in (("fuel_tank", (FUEL, FUEL_HI, FUEL_LO), False), ("titanium_fuel_tank", ("4f9fd6", "8fd0f5", "2f6f9e"), True)):
        body = Tex(fill=STEEL[0])
        for x in range(S):  # round: light in the middle, dark at the sides
            m = 1 - abs(x - 15.5) / 16
            body.rect(x, 0, x, S - 1, _mix(STEEL[2], STEEL[1], m ** 0.7))
        body.rect(0, 6, S - 1, 8, fluid[0]).rect(0, 6, S - 1, 6, fluid[1]).rect(0, 8, S - 1, 8, fluid[2])  # band: what is inside
        body.rect(13, 11, 18, 27, _mix(GUN[2], "000000", 0.35)).rect(14, 12, 17, 26, DEEP)  # sight glass, half full
        body.rect(14, 19, 17, 26, fluid[0]).rect(14, 19, 14, 26, fluid[1]).rect(17, 19, 17, 26, fluid[2])
        frame = _plate()
        top = _plate()
        top.rect(10, 10, 21, 21, _mix(GUN[2], "000000", 0.35)).rect(11, 11, 20, 20, GUN[1]).rect(12, 12, 19, 19, GUN[0])
        top.rect(14, 15, 17, 16, GUN[2]).rect(25, 25, 26, 26, AMBER)  # filler cap, LED
        post = Tex(fill=GUN[0])
        post.rect(0, 0, S - 1, 1, GUN[1])
        for name, t in (("side", body), ("frame", frame), ("top", top), ("post", post)):
            (_titanium(t.im.copy()) if tint and name != "side" else t.im).save(OUT / f"block/{tier}_{name}.png")
        if tint:
            _titanium(Image.open(OUT / f"block/{tier}_side.png").convert("RGBA")).save(OUT / f"block/{tier}_side.png")
        plate = {"up": "top", "down": "top", "north": "frame", "south": "frame", "east": "frame", "west": "frame"}
        boxes = [([0, 0, 0], [16, 2, 16], plate), ([0, 14, 0], [16, 16, 16], plate)]
        boxes += [([x, 2, z], [x + 2, 14, z + 2], {d: "post" for d in ("north", "south", "east", "west")}) for x in (0, 14) for z in (0, 14)]
        boxes += _cross("y", (8, 8), 12, 2, 14, {d: "side" for d in ("north", "south", "east", "west")})
        (models / f"{tier}.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {
            "particle": f"spacers:block/{tier}_frame", **{n: f"spacers:block/{tier}_{n}" for n in ("side", "frame", "top", "post")}},
            "elements": _elements(boxes)}, indent=2) + "\n")
    # --- jump drive: frame like the tank, a glowing field core (the coil rings around it turn: GeckoLib) ---
    lit = {"light_emission": 15}
    frame = _plate()
    for x in (6, 11, 20, 25):
        frame.rect(x, 27, x + 1, 28, BLUE)
    frame.save("block/jump_drive_frame")
    top = _plate()
    top.rect(10, 10, 21, 21, _mix(GUN[2], "000000", 0.35)).rect(11, 11, 20, 20, RED).rect(13, 13, 18, 18, DEEP)  # power in: red ring
    top.save("block/jump_drive_top")
    core = Tex(fill=BLUE)
    for y in range(S):
        for x in range(S):
            r = math.hypot(x - 15.5, y - 15.5)
            core.px(x, y, "ffffff" if r < 1.5 else "d6f2ff" if r < 2.5 else BLUE if r < 3.5 else "3f6fd0")  # the rod shows the middle 8 px
    core.save("block/jump_drive_core")
    full = Tex(fill="d6f2ff")  # fully charged (LIT): the rod glows white-hot
    for y in range(S):
        for x in range(S):
            r = math.hypot(x - 15.5, y - 15.5)
            full.px(x, y, "ffffff" if r < 3.5 else "eaf8ff" if r < 5 else "d6f2ff" if r < 6.5 else BLUE)
    full.save("block/jump_drive_core_full")
    plate = {"up": "top", "down": "top", "north": "frame", "south": "frame", "east": "frame", "west": "frame"}
    boxes = [([0, 0, 0], [16, 2, 16], plate), ([0, 14, 0], [16, 16, 16], plate)]
    boxes += [([x, 2, z], [x + 2, 14, z + 2], {d: "post" for d in ("north", "south", "east", "west")}) for x in (0, 14) for z in (0, 14)]
    els = _elements(boxes) + [{**e, **lit} for e in _elements(_cross("y", (8, 8), 4, 5, 11, {d: "core" for d in SIDES}))]
    els += _elements([([7.5, 2, 7.5], [8.5, 5, 8.5], {d: "post" for d in ("north", "south", "east", "west")}),
                      ([7.5, 11, 7.5], [8.5, 14, 8.5], {d: "post" for d in ("north", "south", "east", "west")})])
    for name, c in (("jump_drive", "jump_drive_core"), ("jump_drive_full", "jump_drive_core_full")):
        (models / f"{name}.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {
            "particle": "spacers:block/jump_drive_frame", "frame": "spacers:block/jump_drive_frame", "top": "spacers:block/jump_drive_top",
            "post": "spacers:block/fuel_tank_post", "core": f"spacers:block/{c}"}, "elements": els}, indent=2) + "\n")
    # --- cockpit (pilot looks north): plinth, seat with back and arm rests, a stick, the console with a tilted screen;
    # the attitude ball on the desk turns (GeckoLib) ---
    side = _plate()
    _stripes(side, 26, 28, 2, S - 3)
    side.save("block/cockpit_side")
    seat = Tex(fill=CUSHION)
    seat.frame(0, 0, S - 1, S - 1, "1f2633").rect(0, 14, S - 1, 15, "26303f")
    for x in range(4, S - 3, 6):
        seat.px(x, 7, "3d4a63").px(x, 23, "3d4a63")
    seat.save("block/cockpit_seat")
    sc = Tex(fill=DEEP)  # screen: flight readout, lit
    sc.frame(0, 0, S - 1, S - 1, _mix(GUN[2], "000000", 0.35)).rect(1, 1, S - 2, 1, GUN[1])
    sc.rect(4, 24, 27, 24, BLUE).rect(4, 6, 4, 24, BLUE)
    for x, y in ((6, 20), (9, 18), (12, 15), (15, 16), (18, 12), (21, 13), (24, 9)):
        sc.rect(x, y, x + 2, y + 1, GREEN)
    sc.rect(20, 4, 27, 5, AMBER)
    sc.save("block/cockpit_screen")
    stick = Tex(fill=STEEL[0])
    stick.rect(0, 0, S - 1, 7, RED)
    stick.save("block/cockpit_stick")
    body = {d: "side" for d in SIDES}
    boxes = [([0, 0, 0], [16, 3, 16], body),                                          # plinth
             ([3, 3, 6], [13, 6, 15], {**body, "up": "seat"}),                        # seat
             ([3, 6, 14], [13, 14, 16], {**body, "north": "seat"}),                   # back rest
             ([1, 3, 7], [3, 8, 15], body), ([13, 3, 7], [15, 8, 15], body),          # arm rests
             ([13.5, 8, 8], [14.5, 11, 9], {d: "stick" for d in SIDES}),              # stick
             ([1, 3, 0], [15, 9, 6], body)]                                           # console desk
    els = _elements(boxes)
    els.append({"from": [2, 9, 0.5], "to": [14, 15, 2], "rotation": {"origin": [8, 9, 2], "axis": "x", "angle": 22.5},
                "faces": {"south": {"texture": "#screen"}, "up": {"texture": "#side"}, "east": {"texture": "#side"},
                          "west": {"texture": "#side"}, "north": {"texture": "#side"}}, "light_emission": 12})
    (models / "cockpit.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {
        "particle": "spacers:block/cockpit_side", "side": "spacers:block/cockpit_side", "seat": "spacers:block/cockpit_seat",
        "screen": "spacers:block/cockpit_screen", "stick": "spacers:block/cockpit_stick"}, "elements": els}, indent=2) + "\n")

    # --- cable: insulated line with a red energy stripe, copper couplings at the block faces, a junction box ---
    c = Tex(fill="2b2f36")
    c.rect(0, 13, S - 1, 18, "353a42").rect(0, 15, S - 1, 16, RED)
    c.save("block/cable")
    collar = Tex(fill=COPPER[0])
    collar.frame(0, 0, S - 1, S - 1, COPPER[2]).rect(1, 1, S - 2, 1, COPPER[1])
    collar.save("block/cable_collar")
    core = _plate(rivets=False)
    core.rect(15, 15, 16, 16, RED).px(15, 15, "ff9a9a")
    core.save("block/cable_core")
    (models / "cable_core.json").write_text(json.dumps({"textures": {"c": "spacers:block/cable_core", "particle": "spacers:block/cable"},
        "elements": _elements([([5, 5, 5], [11, 11, 11], {d: "c" for d in SIDES})])}, indent=2) + "\n")
    arm = [([6, 6, 0], [10, 10, 5], {d: "c" for d in ("east", "west", "up", "down")}),
           ([5, 5, 0], [11, 11, 1], {d: "k" for d in SIDES})]
    (models / "cable_arm.json").write_text(json.dumps({"textures": {"c": "spacers:block/cable", "k": "spacers:block/cable_collar",
        "particle": "spacers:block/cable"}, "elements": _elements(arm)}, indent=2) + "\n")


def cleopatra():
    """Teil 13q: tellurium altar (metal frost with a ring of tellurium and a cold glow) and the guardian trophy (mantis head)."""
    import json
    rnd = random.Random(13)
    frost = Image.open(OUT / "block/metal_frost.png").convert("RGBA")
    top = Tex(fill=None)
    top.im = frost.copy()
    for y in range(S):
        for x in range(S):
            d = ((x - 15.5) ** 2 + (y - 15.5) ** 2) ** 0.5
            if 9 < d < 12:
                top.px(x, y, "dbe6f7" if (x + y) % 3 else "ffffff")       # tellurium inlay
            elif 12 <= d < 13 or 8 < d <= 9:
                top.px(x, y, "20242e")
            elif d <= 8:
                top.px(x, y, FROST_GLOW if d < 3 + rnd.random() * 2 else "4aa8c8" if d < 6 else "2c6e8a")
    top.rect(14, 14, 17, 17, "0c0e14").rect(15, 15, 16, 16, "ffffff")  # where the tellurium goes
    top.save("block/cleopatra_altar_top")
    side = Tex(fill=None)
    side.im = frost.copy()
    side.rect(0, 0, S - 1, 2, "e8f0ff").rect(0, 3, S - 1, 3, "20242e").rect(0, S - 3, S - 1, S - 1, "3c4252")
    for x in range(4, S - 3, 8):  # cold runnels down the sides
        for y in range(5, S - 4):
            side.px(x + (y // 7) % 2, y, FROST_GLOW if y % 3 else "ffffff")
    side.save("block/cleopatra_altar_side")
    a = OUT.parent
    (a / "models/block/cleopatra_altar.json").write_text(json.dumps({"parent": "minecraft:block/cube_bottom_top", "textures": {
        "top": "spacers:block/cleopatra_altar_top", "side": "spacers:block/cleopatra_altar_side", "bottom": "spacers:block/metal_frost"}}, indent=2) + "\n")
    (a / "models/item/cleopatra_altar.json").write_text(json.dumps({"parent": "spacers:block/cleopatra_altar"}, indent=2) + "\n")
    # trophy sheet: polished plates above (head, neck), compound eyes and crystal in the middle rows, plinth below
    t = Tex(fill=None)
    for y in range(S):
        for x in range(S):
            c = _mix(_FS[1], _FS[2], y / 12) if y < 12 else _FD[0]
            if y < 12 and (x + y) % 9 in (0, 1):
                c = _mix(c, "ffffff", 0.5)
            t.px(x, y, c)
    for y in range(12, 18):
        for x in range(0, 8):
            t.px(x, y, "0c0e14" if (x + y) % 3 == 0 else FROST_GLOW if (x * 3 + y) % 5 else "ffffff")
        for x in range(16, 20):
            t.px(x, y, "ffffff" if (x + y) % 3 == 0 else FROST_GLOW)
    t.rect(0, 24, S - 1, S - 1, _FD[0]).rect(0, 24, S - 1, 24, _FD[1]).rect(0, S - 1, S - 1, S - 1, _FD[2])
    t.save("block/guardian_trophy")
    box = lambda f, to, uv: {"from": f, "to": to, "faces": {d: {"uv": uv, "texture": "#t"} for d in ("north", "east", "south", "west", "up", "down")}}
    (a / "models/block/guardian_trophy.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {"t": "spacers:block/guardian_trophy",
        "particle": "spacers:block/guardian_trophy"}, "elements": [
        box([2, 0, 2], [14, 3, 14], [0, 12, 16, 16]),            # plinth
        box([6.5, 3, 7], [9.5, 9, 10], [0, 0, 6, 6]),            # neck
        box([4, 8, 4], [12, 12, 10], [4, 0, 16, 6]),             # triangular head, facing north
        box([2.5, 9, 4.5], [5, 12.5, 8], [0, 6, 4, 9]),          # compound eyes
        box([11, 9, 4.5], [13.5, 12.5, 8], [0, 6, 4, 9]),
        box([7, 6.5, 3.5], [9, 8, 5], [0, 4, 2, 6]),             # mouthparts
        box([7.5, 12, 6.5], [8.5, 15.5, 7.5], [8, 6, 10, 9])]}, indent=2) + "\n")   # tellurium crest
    (a / "models/item/guardian_trophy.json").write_text(json.dumps({"parent": "spacers:block/guardian_trophy"}, indent=2) + "\n")


def storm():
    """Teil 13z4: storm altar on the refinery deck (titanium, an orange ring, a cold storm glow where the helium-3 goes)
    and the leviathan trophy (a little storm ray on a titanium plinth)."""
    import json
    ti = Image.open(OUT / "block/titanium_hull.png").convert("RGBA")
    top = Tex(fill=None)
    top.im = ti.copy()
    for y in range(S):
        for x in range(S):
            d = ((x - 15.5) ** 2 + (y - 15.5) ** 2) ** 0.5
            a = math.atan2(y - 15.5, x - 15.5)
            if 9 < d < 12:
                top.px(x, y, "e0884a" if math.sin(a * 3 + d * 0.8) > 0 else "c0602e")   # orange ring, swirling
            elif 12 <= d < 13 or 8 < d <= 9:
                top.px(x, y, "1a1c22")
            elif d <= 8:
                top.px(x, y, STORM_GLOW_HI if d < 2.5 else STORM_GLOW if math.sin(a * 2 - d) > 0.3 else "3a6a80")
    top.save("block/storm_altar_top")
    side = Tex(fill=None)
    side.im = ti.copy()
    side.rect(0, 0, S - 1, 2, "e0884a").rect(0, 3, S - 1, 3, "1a1c22").rect(0, S - 3, S - 1, S - 1, "3a3e48")
    for x0 in (6, 22):  # a zigzag of lightning down each face
        for y in range(5, S - 4):
            side.px(x0 + (2 if (y // 3) % 2 else 0), y, STORM_GLOW if y % 4 else STORM_GLOW_HI)
    side.save("block/storm_altar_side")
    a = OUT.parent
    (a / "models/block/storm_altar.json").write_text(json.dumps({"parent": "minecraft:block/cube_bottom_top", "textures": {
        "top": "spacers:block/storm_altar_top", "side": "spacers:block/storm_altar_side", "bottom": "spacers:block/titanium_hull"}}, indent=2) + "\n")
    # trophy sheet: brick back swirled with cream above, pale belly and a glowing organ row in the middle, plinth below
    t = Tex(fill=None)
    for y in range(S):
        for x in range(S):
            if y < 12:
                c = _mix(_SR[1], _SR[0], y / 12)
                if math.sin(math.atan2(y - 6, x - 16) * 2 + math.hypot(x - 16, y - 6) * 0.7) > 0.75:
                    c = _mix(c, "ecd2a8", 0.6)
            elif y < 18:
                c = _SP[0] if x >= 8 else STORM_GLOW if (x + y) % 2 else STORM_GLOW_HI
            elif y < 24:
                c = _SK2[0]
            else:
                c = "5a606c" if y > 24 else "8a92a0"
            t.px(x, y, c)
    t.save("block/leviathan_trophy")
    box = lambda f, to, uv: {"from": f, "to": to, "faces": {d: {"uv": uv, "texture": "#t"} for d in ("north", "east", "south", "west", "up", "down")}}
    (a / "models/block/leviathan_trophy.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {"t": "spacers:block/leviathan_trophy",
        "particle": "spacers:block/leviathan_trophy"}, "elements": [
        box([3, 0, 3], [13, 3, 13], [0, 12, 16, 16]),            # plinth
        box([7.5, 3, 7.5], [8.5, 6, 8.5], [0, 12, 2, 16]),        # stand
        box([5, 6, 3], [11, 8, 12], [2, 0, 14, 6]),               # body, facing north
        box([1, 6.5, 6], [5, 7.25, 11], [0, 0, 8, 4]),            # wings
        box([11, 6.5, 6], [15, 7.25, 11], [0, 0, 8, 4]),
        box([0, 6.75, 9], [1, 7.25, 12], [0, 0, 2, 4]),           # sickle tips
        box([15, 6.75, 9], [16, 7.25, 12], [0, 0, 2, 4]),
        box([5.5, 6.5, 1.5], [6.5, 7.75, 3], [0, 6, 2, 8]),       # head lobes
        box([9.5, 6.5, 1.5], [10.5, 7.75, 3], [0, 6, 2, 8]),
        box([7, 8, 5], [9, 8.75, 10], [0, 6, 8, 9]),              # storm organs
        box([7.75, 6.75, 12], [8.25, 7.25, 16], [0, 9, 4, 12])]}, indent=2) + "\n")   # whip tail


def titanium_blocks():
    """Teil 17p: titanium block, light hull plate and the airtight pressure door, pale bluish like the titanium tier."""
    b = Tex().panel(rivets=False)  # storage block: four thick plates
    for x0, y0 in ((4, 4), (17, 4), (4, 17), (17, 17)):
        b.panel(x0, y0, x0 + 10, y0 + 10, FACE2, rivets=False)
    b.im = _titanium(b.im)
    b.save("block/titanium_block")
    h = Tex().panel(rivets=False)  # hull plate: thin sheet, one seam, rivet rows along the edges
    h.rect(3, 15, S - 4, 15, EDGE).rect(3, 16, S - 4, 16, HI)
    for x in range(5, S - 5, 4):
        for y in (4, 12, 19, 27):
            h.px(x, y, HI).px(x + 1, y + 1, EDGE)
    h.im = _titanium(h.im)
    h.save("block/titanium_hull")
    top = Tex().panel(rivets=False)  # door top: round-cornered window in a thick frame
    top.rect(7, 6, 24, 25, DEEP).rect(9, 8, 22, 23, "2b4a5e").rect(10, 9, 14, 10, "6fa6c4").rect(10, 11, 11, 14, "6fa6c4")
    top.rect(7, 6, 7, 6, FACE).rect(24, 6, 24, 6, FACE).rect(7, 25, 7, 25, FACE).rect(24, 25, 24, 25, FACE)
    top.rect(3, 29, S - 4, 29, EDGE)  # gasket line to the lower half
    bottom = Tex().panel(rivets=False)  # door bottom: locking wheel, warning stripes at the foot
    bottom.rect(3, 2, S - 4, 2, EDGE)
    bottom.frame(10, 6, 21, 17, EDGE).frame(11, 7, 20, 16, HI).rect(15, 7, 16, 16, HI).rect(11, 11, 20, 12, HI).rect(14, 10, 17, 13, EDGE)
    for x in range(3, S - 3):
        for y in range(22, 28):
            bottom.px(x, y, ORANGE if (x + y) // 3 % 2 else "26282c")
    bottom.px(25, 4, GREEN)  # seal light
    for t, name in ((top, "block/pressure_door_top"), (bottom, "block/pressure_door_bottom")):
        t.im = _titanium(t.im)
        t.save(name)
    item = Tex(fill=None)  # item: both halves side by side scaled to a door shape
    item.im.paste(top.im.resize((16, 16)), (8, 0)); item.im.paste(bottom.im.resize((16, 16)), (8, 16))
    item.save("item/pressure_door")


def gas_scoop():
    """Teil 13v: gas scoop, titanium block with a round intake (top and bottom) and louvred sides; ammonia ice item."""
    side = Tex().panel(rivets=False)
    for x0 in (4, 10, 16, 22):  # four intake louvres, dark slot with a lit lip
        side.rect(x0, 4, x0 + 5, 25, DEEP).rect(x0, 4, x0 + 5, 4, EDGE).rect(x0, 25, x0 + 5, 25, HI)
        for y in range(7, 25, 3):
            side.rect(x0 + 1, y, x0 + 4, y, RECESS).rect(x0 + 1, y + 1, x0 + 4, y + 1, EDGE)
    side.rect(4, 27, S - 5, 28, BLUE).rect(4, 27, S - 5, 27, "b9e8ff")  # hydrogen line
    side.im = _titanium(side.im)
    side.save("block/gas_scoop_side")
    top = Tex().panel(rivets=True)
    c = (S - 1) / 2
    for y in range(S):
        for x in range(S):
            d = ((x - c) ** 2 + (y - c) ** 2) ** 0.5
            if d < 3:
                top.px(x, y, EDGE)       # hub
            elif d < 11:
                top.px(x, y, RECESS if int(d) % 3 else DEEP)  # throat, rings going in
            elif d < 12.5:
                top.px(x, y, HI if y < c else EDGE)  # rim
            elif d < 13.5:
                top.px(x, y, FACE2)
    for i in range(3, 11):  # grille cross in the throat
        for x, y in ((c + i, c), (c - i, c), (c, c + i), (c, c - i)):
            top.px(int(x), int(y), EDGE)
    top.im = _titanium(top.im)
    top.save("block/gas_scoop_intake")
    a = Tex(fill=None)  # ammonia ice: pale cyan crystal clump
    for x0, y0, x1, y1 in ((9, 12, 15, 26), (15, 7, 21, 26), (20, 14, 25, 26), (6, 19, 10, 26)):
        a.rect(x0, y0, x1, y1, "c9eef2").rect(x0, y0, x0, y1, "f2fdff").rect(x1, y0, x1, y1, "8fc6cf").rect(x0, y1, x1, y1, "6fa5ae")
        a.rect(x0 + 1, y0 - 2, x1 - 1, y0 - 1, "e3f8fb")
    a.px(17, 11, "ffffff").px(11, 16, "ffffff").px(22, 18, "ffffff")
    a.save("item/ammonia")


def lightning_collector():
    """Teil 13y1: lightning collector, a titanium post wound with copper coils between glass insulator rings; copper star on top."""
    side = Tex().panel(rivets=False)
    side.rect(11, 0, 20, S - 1, DEEP)  # the core
    for y0 in range(3, S - 3, 4):  # copper windings with a lit upper edge
        side.rect(7, y0, 24, y0 + 2, COPPER[0]).rect(7, y0, 24, y0, COPPER[1]).rect(7, y0 + 2, 24, y0 + 2, COPPER[2])
    for y0 in (0, S - 2):  # insulator rings
        side.rect(3, y0, S - 4, y0 + 1, "7fc8e8").rect(3, y0, S - 4, y0, "c8ecff")
    side.im = _titanium(side.im)
    side.save("block/lightning_collector_side")
    top = Tex().panel(rivets=True)
    c = (S - 1) / 2
    for y in range(S):
        for x in range(S):
            dx, dy = abs(x - c), abs(y - c)
            d = (dx * dx + dy * dy) ** 0.5
            if d < 3.5:
                top.px(x, y, COPPER[1])  # the tip
            elif min(dx, dy) < 1.6 and d < 12 or abs(dx - dy) < 1.2 and d < 9:
                top.px(x, y, COPPER[0] if d % 4 > 1 else COPPER[2])  # eight spokes
    top.save("block/lightning_collector_top")


def refinery_burner():
    """Teil 13y2: the refinery burner, a dark casing with a grilled fire window and a nozzle ring on top; glowing embers, lit a bright fire."""
    for lit in (False, True):
        hot = ("fff3a8", "ffc23a", "f07818", "b8380c") if lit else ("c8501a", "8e2a0e", "5e1808", "3a1006")
        suffix = "_lit" if lit else ""
        side = Tex(fill=DEEP).panel(inner="3a3b42", rivets=True)
        side.rect(6, 9, S - 7, S - 7, "141418")
        for y in range(10, S - 7):
            for x in range(7, S - 7):
                t = (S - 7 - y) / (S - 17) + 0.25 * ((x * 7 + y * 3) % 5) / 5  # hotter at the bottom
                side.px(x, y, hot[min(3, int(t * 3))] if lit or (x + y) % 3 else "141418")
        for x in range(8, S - 7, 3):  # the grille
            side.rect(x, 9, x, S - 7, "55565e")
        side.save("block/refinery_burner_side" + suffix)
        top = Tex(fill=DEEP).panel(inner="3a3b42", rivets=False)
        c = (S - 1) / 2
        for y in range(S):
            for x in range(S):
                d = ((x - c) ** 2 + (y - c) ** 2) ** 0.5
                if d < 4:
                    top.px(x, y, hot[0] if lit else hot[1])
                elif d < 7:
                    top.px(x, y, hot[1] if lit else hot[2])
                elif d < 9.5:
                    top.px(x, y, "6a6b73" if d < 8.5 else "1c1c21")  # the nozzle ring
                elif d < 13 and int((x + y) / 2) % 3 == 0:
                    top.px(x, y, "55565e")  # grate
        top.save("block/refinery_burner_top" + suffix)
    Tex(fill=DEEP).panel(inner="2c2d33", rivets=True).save("block/refinery_burner_bottom")


def europa_station():
    """Teil 13zh: console of Europa's drilling station (dark screen, green with the shaft's depth when it has power) and the sonar
    (screen on top, round transducer below)."""
    for lit in (False, True):
        suffix = "_lit" if lit else ""
        f = Tex().panel(rivets=True)
        f.rect(5, 5, 26, 17, DEEP).rect(6, 6, 25, 16, "10261a" if lit else "17191d")
        if lit:
            f.rect(8, 7, 9, 15, "43e88d").rect(20, 7, 21, 15, "43e88d")  # the shaft and the head in it
            f.rect(11, 7, 18, 7, "2a7a4c").rect(14, 7, 15, 11, "7bd4ff").rect(13, 12, 16, 13, "e8a33d")
        for i in range(5):
            f.rect(6 + 4 * i, 21, 8 + 4 * i, 23, ("43e88d", "7bd4ff", "e8a33d", "e05a5a", "43e88d")[i] if lit else "2a2e34")
        f.rect(6, 26, 25, 27, DEEP)
        f.save("block/station_console_front" + suffix)
        t = Tex().panel(rivets=False)
        t.rect(6, 6, 25, 14, DEEP).rect(7, 7, 24, 13, "1c5a3a" if lit else "1b1e23")
        for y in (18, 22):
            t.rect(8, y, 23, y + 1, DEEP)
        t.save("block/station_console_top" + suffix)
    s = Tex().panel(rivets=True)
    for y in range(9, 23, 3):
        s.rect(8, y, 23, y, DEEP)
    s.save("block/station_console_side")
    c = (S - 1) / 2
    for part in ("top", "bottom"):
        t = Tex().panel(rivets=True)
        for y in range(S):
            for x in range(S):
                d = math.hypot(x - c, y - c)
                if part == "top" and d < 12:  # screen with range rings and two echoes
                    t.px(x, y, "2a7a4c" if abs(d - 4) < 0.6 or abs(d - 8) < 0.6 or abs(d - 11.4) < 0.6 else "0d1f16")
                elif part == "bottom" and d < 13:  # transducer
                    t.px(x, y, ("c06a45", "8f4a30", "e09a70")[int(d / 1.6) % 3] if d < 11.5 else DEEP)
        if part == "top":
            t.rect(20, 9, 21, 10, "43e88d").rect(9, 19, 10, 20, "43e88d").rect(15, 15, 16, 16, "7bd4ff")
        t.save("block/sonar_" + part)
    s = Tex().panel(rivets=True)
    s.rect(4, 12, 27, 19, DEEP).rect(5, 13, 26, 18, "8f4a30").rect(5, 13, 26, 13, "c06a45")
    s.save("block/sonar_side")


def io_observatory():
    """Teil 13zk: seismograph: a paper drum behind glass with the trace of an eruption on every side, the pen's arm on top."""
    s = Tex().panel(rivets=True)
    s.rect(4, 6, 27, 22, DEEP).rect(5, 7, 26, 21, "d9d3bf").rect(5, 7, 26, 8, "b8b19a").rect(5, 20, 26, 21, "b8b19a")
    s.rect(5, 11, 26, 11, "c8c1ab").rect(5, 17, 26, 17, "c8c1ab")
    for x in range(5, 27):  # the trace swells to one great blow
        h = round(6 * math.exp(-((x - 17) / 3) ** 2)) if x % 2 else 0
        s.rect(x, 14 - h, x, 14 + h, "a8372d")
    s.rect(6, 25, 13, 26, DEEP).rect(6, 25, 9, 26, ORANGE).rect(24, 25, 25, 26, GREEN)
    s.save("block/seismograph_side")
    t = Tex().panel(rivets=True)
    t.rect(6, 6, 25, 25, DEEP).rect(7, 7, 24, 24, "33383f")
    for y in range(9, 24, 3):
        t.rect(8, y, 23, y, "2a2e34")
    t.rect(9, 10, 12, 13, CHROME[0]).rect(10, 11, 11, 12, CHROME[2])
    for i in range(10):
        t.rect(12 + i, 12 + i, 13 + i, 12 + i, "c06a45")
    t.save("block/seismograph_top")


def listening_post():
    """Teil 13ze: direction finder (a compass rose under glass, lit with power), radio rack (dials that always glow), winch and its call post."""
    c = (S - 1) / 2

    def dial(t, cx, cy, r, needle, face, mark, tip):
        """A round dial: scale marks round the edge, a needle at needle degrees."""
        for y in range(round(cy - r - 1), round(cy + r + 2)):
            for x in range(round(cx - r - 1), round(cx + r + 2)):
                d, a = math.hypot(x - cx, y - cy), math.degrees(math.atan2(y - cy, x - cx))
                if d <= r + 1:
                    t.px(x, y, DEEP if d > r else mark if d > r - 1.6 and round(a / 15) % 2 == 0 else face)
        for i in range(round(r - 1)):
            a = math.radians(needle)
            t.px(round(cx + i * math.cos(a)), round(cy + i * math.sin(a)), tip)

    for lit in (False, True):
        suffix = "_lit" if lit else ""
        green, amber = ("43e88d", "e8a33d") if lit else ("1f5a3c", "6a4c20")
        f = Tex().panel(rivets=True)
        dial(f, 15.5, 12.5, 8, -60, "10261a" if lit else "17191d", green, "e05a5a" if lit else "6a3030")
        for i in range(4):  # one lamp for each post
            f.rect(5 + 6 * i, 24, 8 + 6 * i, 26, DEEP).rect(6 + 6 * i, 25, 7 + 6 * i, 25, amber)
        f.save("block/direction_finder_front" + suffix)
        t = Tex().panel(rivets=False)
        for y in range(S):  # the rose: eight rays, the north one red, in a brass ring
            for x in range(S):
                d, a = math.hypot(x - c, y - c), math.degrees(math.atan2(x - c, c - y)) % 360
                if d < 12.6:
                    ray = min(a % 90, 90 - a % 90) * d / 57 < 2.4 * (1 - d / 11) or d < 7 and min((a + 45) % 90, 90 - (a + 45) % 90) * d / 57 < 1.6 * (1 - d / 7)
                    t.px(x, y, "b98a3a" if d > 11 else ("e05a5a" if lit else "7a3a3a") if ray and (a < 40 or a > 320) and d > 1.5 else green if ray else "0d1f16")
        t.save("block/direction_finder_top" + suffix)

    f = Tex().panel(rivets=False)
    for cy, dials in ((8, ((8, -120), (22, -35))), (23, ((8, -80),))):
        for cx, n in dials:
            dial(f, cx, cy, 5, n, "f0c878", "6a3a10", "3a1408")  # warm old scales
    f.rect(15, 18, 27, 21, DEEP).rect(16, 19, 26, 20, "1c5a3a")
    for x in range(16, 27, 2):
        f.px(x, 19 + (x // 2) % 2, GREEN)
    for i in range(4):
        f.rect(15 + 3 * i, 24, 16 + 3 * i, 25, (GREEN, AMBER, GREEN, "e05a5a")[i]).rect(15 + 3 * i, 27, 16 + 3 * i, 27, DEEP)
    f.save("block/radio_rack_front")
    s = Tex().panel(rivets=True)
    for y in range(8, 24, 3):
        s.rect(7, y, 24, y, DEEP).rect(7, y + 1, 24, y + 1, HI)
    s.save("block/radio_rack_side")

    f = Tex().panel(rivets=True)  # winch: the drum with its rope behind a guard, a lever
    f.rect(5, 6, 26, 19, DEEP)
    for x in range(6, 26):
        f.rect(x, 7, x, 18, ("8a8f95", "b7bcc2", "5a616b")[x % 3])
    f.rect(6, 12, 25, 12, ORANGE).rect(6, 13, 25, 13, "8f4a2e").rect(7, 23, 14, 25, DEEP).rect(8, 24, 13, 24, GREEN).rect(20, 21, 21, 27, "b7bcc2").rect(19, 20, 22, 22, "e05a5a")
    f.save("block/winch_front")
    s = Tex().panel(rivets=True)
    for y in range(S):  # end of the drum's axle
        for x in range(S):
            d = math.hypot(x - c, y - c)
            if d < 9:
                s.px(x, y, DEEP if d > 8 else "b7bcc2" if d < 2.5 else "5a616b" if (int(math.degrees(math.atan2(y - c, x - c))) // 45) % 2 else "3d434b")
    s.save("block/winch_side")
    t = Tex().panel(rivets=True)
    t.rect(6, 6, 25, 25, DEEP)
    for y in range(7, 25, 3):
        t.rect(7, y, 24, y + 1, "3d434b")
    t.save("block/winch_top")
    f = Tex().panel(rivets=True)  # call post: up and down
    for up in (True, False):
        y0 = 7 if up else 24
        f.rect(8, 6 if up else 17, 23, 14 if up else 25, DEEP)
        for i in range(6):
            y = y0 + i if up else y0 - i
            f.rect(15 - i, y, 16 + i, y, GREEN if up else AMBER)
    f.save("block/winch_call_front")


def kraken():
    """Teil 13zi2: the vent altar (sea floor rock with a cold light in its bowl), the lure lantern and the kraken trophy (a little
    kraken on a plinth, its eye open)."""
    import json
    rock_im = Image.open(OUT / "block/seafloor_rock.png").convert("RGBA")
    top, side = Tex(fill=None), Tex(fill=None)
    top.im, side.im = rock_im.copy(), rock_im.copy()
    for y in range(S):
        for x in range(S):
            d, a = math.hypot(x - 15.5, y - 15.5), math.atan2(y - 15.5, x - 15.5)
            if d < 8:
                top.px(x, y, LANTERN_HI if d < 3 else LANTERN if math.sin(a * 3 + d) > -0.2 else "1fa890")
            elif d < 9.5:
                top.px(x, y, "14161a")
            elif abs(((a * 8 / (2 * math.pi) + 0.35 * math.sin(d * 0.6)) % 1) - 0.5) < 0.12 and d < 15:
                top.px(x, y, _KU[0])  # eight arms carved round the bowl
    for x0 in (5, 14, 23):  # arms carved down the sides, hanging from a lit groove
        for y in range(6, S - 3):
            x = x0 + round(2.2 * math.sin(y * 0.45 + x0))
            side.px(x, y, _KU[0]).px(x + 1, y, _KU[2])
    side.rect(0, 2, S - 1, 3, "1fa890").rect(0, 4, S - 1, 4, "14161a")
    for x in range(0, S, 3):
        side.px(x, 2, LANTERN_HI)
    top.save("block/kraken_altar_top")
    side.save("block/kraken_altar_side")
    a = OUT.parent
    (a / "models/block/kraken_altar.json").write_text(json.dumps({"parent": "minecraft:block/cube_bottom_top", "textures": {
        "top": "spacers:block/kraken_altar_top", "side": "spacers:block/kraken_altar_side", "bottom": "spacers:block/seafloor_rock"}}, indent=2) + "\n")
    t = Tex(fill=None)  # the lure: a glass drop under a hood on a hook
    t.rect(15, 2, 16, 8, "8a8f98").rect(17, 2, 21, 3, "8a8f98").rect(20, 4, 21, 6, "5a5f68")
    t.rect(10, 9, 21, 11, _KA[0]).rect(10, 9, 21, 9, _KA[1]).rect(8, 12, 23, 12, _KA[2])
    for y in range(13, 26):
        for x in range(9, 23):
            d = math.hypot((x - 15.5) / 6.6, (y - 18.5) / 7)
            if d < 1:
                t.px(x, y, "ffffff" if d < 0.3 else LANTERN_HI if d < 0.55 else LANTERN if d < 0.85 else "1fa890")
    for x, n in ((12, 4), (15, 5), (19, 3)):
        t.rect(x, 26, x, 25 + n, LANTERN if x == 15 else "1fa890")
    t.save("item/kraken_lure")
    # trophy sheet: hide, armour, eye, stone, one band each
    t = Tex(fill=None)
    rnd = random.Random(1322)
    for y in range(S):
        for x in range(S):
            c = _mix(_KH[1], _KH[0], y / 12) if y < 12 else "3a3c42" if y < 20 else _KA[0] if y >= 28 else KRAKEN_EYE
            t.px(x, y, _mix(c, "101014", 0.35) if rnd.random() < 0.15 and not 20 <= y < 28 else c)
    t.rect(3, 20, 4, 27, "0a0408")
    t.save("block/kraken_trophy")
    box = lambda f, to, uv: {"from": f, "to": to, "faces": {d: {"uv": uv, "texture": "#t"} for d in ("north", "east", "south", "west", "up", "down")}}
    hide, stone = [0, 0, 8, 6], [0, 6, 8, 10]
    (a / "models/block/kraken_trophy.json").write_text(json.dumps({"parent": "minecraft:block/block", "textures": {"t": "spacers:block/kraken_trophy",
        "particle": "spacers:block/kraken_trophy"}, "elements": [
        box([2, 0, 2], [14, 2, 14], stone), box([6, 2, 6], [10, 6, 10], hide), box([4.5, 6, 5.5], [11.5, 11, 12.5], hide), box([5.5, 11, 6.5], [10.5, 12.5, 11.5], hide),
        box([6.25, 2.75, 5.5], [9.75, 5.75, 6], [0, 10, 4, 14]),                                                       # the eye
        box([5.75, 5.5, 5], [10.25, 6.5, 6.5], [0, 14, 8, 16]),                                                        # its raised lid
        box([7.25, 12.5, 8.25], [8.75, 15, 9.75], stone), box([9.5, 11, 8], [10.75, 13.5, 9.25], stone), box([5.25, 11, 9], [6.5, 14, 10.25], stone),  # chimneys
        *[box(f, to, hide) for f, to in (([1, 2, 7.25], [6, 3.25, 8.75]), ([10, 2, 7.25], [15, 3.25, 8.75]), ([7.25, 2, 10], [8.75, 3.25, 15]),
                                         ([2.5, 2, 3], [3.75, 3.25, 6.5]), ([3.75, 2, 5.25], [6.5, 3.25, 6.5]), ([12.25, 2, 3], [13.5, 3.25, 6.5]), ([9.5, 2, 5.25], [12.25, 3.25, 6.5]))]]},
        indent=2) + "\n")


def fusion_reactor():
    """Teil 13zb: core of the Callisto base's helium-3 fusion reactor, titanium plates round a round viewport onto the plasma ring; dark violet idle, bright cyan running."""
    for lit in (False, True):
        ring = ("e8ffff", "7fe8ff", "2aa8d8", "0f4f78") if lit else ("4a3a6a", "33284e", "221a36", "151022")
        suffix = "_lit" if lit else ""
        c = (S - 1) / 2
        side = Tex().panel(rivets=True)
        for y in range(S):
            for x in range(S):
                d = ((x - c) ** 2 + (y - c) ** 2) ** 0.5
                if d < 10.5:
                    t = abs(d - 6.5)  # the plasma ring sits at radius 6.5
                    side.px(x, y, ring[min(3, int(t * 1.1))] if lit or t < 2 else "0c0b12")
                elif d < 12.5:
                    side.px(x, y, DEEP if d < 11.5 else EDGE)  # viewport frame
        side.im = _titanium(side.im)
        side.save("block/fusion_reactor_side" + suffix)
        top = Tex().panel(rivets=False)
        top.rect(10, 10, S - 11, S - 11, DEEP).rect(13, 13, S - 14, S - 14, ring[1] if lit else ring[2])  # helium-3 inlet
        for x0, y0 in ((4, 4), (S - 8, 4), (4, S - 8), (S - 8, S - 8)):
            top.rect(x0, y0, x0 + 3, y0 + 3, EDGE)
        top.im = _titanium(top.im)
        top.save("block/fusion_reactor_top" + suffix)

def jetpack():
    """Teil 13zn: jetpack, an item model hung on the player's back (client/JetpackLayer: 8/16/4 is the neck, south the back). One
    32x32 sheet: plate, tank, nozzle, strap, screen; every box takes the corner of its region that fits its faces."""
    import json
    t = Tex(fill=None)
    t.rect(0, 0, 15, 15, GUN[0]).rect(0, 0, 15, 0, GUN[1]).rect(0, 15, 15, 15, GUN[2]).rect(0, 0, 0, 15, GUN[1]).rect(15, 0, 15, 15, GUN[2])
    for x, y in ((2, 2), (13, 2), (2, 13), (13, 13)):
        t.px(x, y, HI)
    t.rect(3, 8, 12, 8, GUN[2])
    for x, c in enumerate(("8e99a6", "c3cdd8", "eef2f6", "e4e7ec", "c3cdd8", "a5afbb", "8e99a6", "6f7a87")):  # tank: round, white
        t.rect(16 + x, 0, 16 + x, 23, c)
    t.rect(16, 4, 23, 6, "9f8ce6").rect(16, 4, 23, 4, "c7b8ff").rect(16, 17, 23, 17, "6f7a87").rect(16, 23, 23, 23, "6f7a87")  # hydrogen band, weld
    t.rect(24, 0, 31, 7, EDGE).frame(24, 0, 31, 7, "717b88").rect(26, 2, 29, 5, DEEP).rect(27, 3, 28, 4, "1a1428")  # nozzle
    t.rect(24, 8, 31, 31, "2a2e34").rect(25, 8, 25, 31, ORANGE).rect(30, 8, 30, 31, ORANGE)  # strap with stitching
    t.rect(0, 16, 15, 31, FACE).frame(0, 16, 15, 31, EDGE).rect(2, 18, 13, 23, RECESS)  # screen: tank level, lamps, warning stripe
    t.rect(3, 19, 9, 20, "9f8ce6").rect(3, 22, 7, 22, BLUE).px(11, 19, GREEN).px(11, 21, AMBER)
    for x in range(1, 15):
        t.rect(x, 27, x, 29, ORANGE if (x // 2) % 2 == 0 else DEEP)
    t.save("item/jetpack")

    regions = {"plate": (0, 0, 8, 8), "tank": (8, 0, 12, 12), "nozzle": (12, 0, 16, 4), "strap": (12, 4, 16, 16), "screen": (0, 8, 8, 16)}
    out = []

    def box(x0, y0, z0, x1, y1, z1, side, south=None, ends=None):
        """A box in the player's pixels: x from the middle, y from the feet, z behind the spine."""
        faces = {}
        for d in SIDES:
            region = (south if d == "south" else ends if d in ("up", "down") else None) or side
            u, v, u1, v1 = regions[region]
            w, h = {"x": (z1 - z0, y1 - y0), "y": (x1 - x0, z1 - z0), "z": (x1 - x0, y1 - y0)}[{"e": "x", "w": "x", "u": "y", "d": "y"}.get(d[0], "z")]
            # tanks, nozzles and the screen show their whole region, plates and straps at two pixels a unit
            full = region in ("tank", "nozzle", "screen")
            faces[d] = {"uv": [u, v, u1 if full else min(u1, u + w / 2), v1 if full else min(v1, v + h / 2)], "texture": "#0"}
        out.append({"from": [round(x0 + 8, 3), round(y0 - 8, 3), round(z0 + 4, 3)], "to": [round(x1 + 8, 3), round(y1 - 8, 3), round(z1 + 4, 3)], "faces": faces})

    box(-4, 12, 5.6, 4, 23, 7, "plate")
    box(-2.5, 14, 7, 2.5, 20, 8.4, "plate", south="screen")
    box(-1, 11.6, 7, 1, 13.4, 8.6, "nozzle")
    for s in (-1, 1):
        def side(x0, x1, *rest, **kw):
            lo, hi = sorted((s * x0, s * x1))
            y0, z0, y1, z1, tex = rest
            box(lo, y0, z0, hi, y1, z1, tex, **kw)
        side(3.6, 7.2, 12, 5.6, 22, 8.2, "tank", ends="plate")  # a round tank: two crossed boxes
        side(4.3, 6.5, 12, 4.9, 22, 8.9, "tank", ends="plate")
        side(4.6, 6.2, 22, 6.1, 23.2, 7.7, "nozzle")  # nozzles up, down and to the side
        side(4.4, 6.4, 10.4, 5.9, 12, 7.9, "nozzle")
        side(7.2, 8.2, 16, 6.1, 17.6, 7.7, "nozzle")
        side(2, 3.6, 24, -3.4, 24.7, 6.4, "strap")  # straps over the shoulders, down the chest
        side(2, 3.6, 22, 5.8, 24, 6.8, "strap")
        side(2, 3.6, 15.5, -3.5, 24, -2.9, "strap")
    model = {"gui_light": "side", "textures": {"0": "spacers:item/jetpack", "particle": "spacers:item/jetpack"}, "elements": out, "display": {
        "gui": {"rotation": [20, 30, 0], "translation": [0, -1.5, 0], "scale": [0.85, 0.85, 0.85]},
        "ground": {"translation": [0, 2, 0], "scale": [0.5, 0.5, 0.5]},
        "fixed": {"rotation": [0, 0, 0], "scale": [0.8, 0.8, 0.8]},
        "thirdperson_righthand": {"rotation": [75, 45, 0], "translation": [0, 2.5, 0], "scale": [0.45, 0.45, 0.45]},
        "firstperson_righthand": {"rotation": [0, 215, 0], "scale": [0.45, 0.45, 0.45]}}}
    (OUT.parent / "models/item/jetpack.json").write_text(json.dumps(model, indent=1) + "\n")
    e = Tex(16, 16, fill=None)  # the empty slot: outline of the pack, as vanilla's armour slots
    e.frame(5, 3, 10, 12, "555555").rect(2, 4, 3, 11, "555555").rect(12, 4, 13, 11, "555555").rect(7, 5, 8, 6, "555555")
    e.rect(2, 13, 3, 13, "555555").rect(12, 13, 13, 13, "555555").rect(4, 6, 4, 6, "555555").rect(11, 6, 11, 6, "555555")
    e.save("gui/sprites/container/slot/jetpack")


if __name__ == "__main__":
    nav_computer()
    fuel()
    moon()
    oxygen_generator()
    suit_icons()
    suit_armor()
    solar_panel()
    machines()
    moon_resources()
    power()
    dungeon()
    mobs()
    eggs()
    heat_shield()
    core_items()
    mars()
    phobos()
    mercury()
    callisto()
    ganymede()
    europa()
    io()
    saturn_rings()
    saturn()
    titan()
    triton()
    triton_plume()
    uranus()
    neptune()
    harbour()
    ice_mine()
    drift_station()
    sea_god_trophy()
    triton_trophy()
    venus()
    lava_blob()
    ash_puff()
    dust()
    magma_chamber()
    cleopatra()
    storm()
    planets()
    jump_drive()
    winter_camp()
    heat_shield_machine()
    oil()
    gantry()
    ship_blocks()
    titanium_blocks()
    gas_scoop()
    lightning_collector()
    refinery_burner()
    fusion_reactor()
    europa_station()
    io_observatory()
    listening_post()
    kraken()
    jetpack()
