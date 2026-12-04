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


def suit_armor():
    """Texture of the GeckoLib suit model, box-UV layout on a 64x64 grid drawn at 2x (128x128)."""
    t = Tex(128, 128, fill=None)

    def box(u, v, w, h, d, base=SUIT, seam=SUIT_SEAM):
        """Box-UV block of a w*h*d cube at (u, v) in 64-grid units, filled at 2x with shading per face."""
        k = 2
        top, bottom = (u + d, v, u + d + w, v + d), (u + d + w, v, u + d + 2 * w, v + d)
        faces = {"right": (u, v + d, u + d, v + d + h), "front": (u + d, v + d, u + d + w, v + d + h),
                 "left": (u + d + w, v + d, u + 2 * d + w, v + d + h), "back": (u + 2 * d + w, v + d, u + 2 * d + 2 * w, v + d + h)}
        for (x0, y0, x1, y1), c in ((top, SUIT_HI), (bottom, SUIT_LO)):
            t.rect(x0 * k, y0 * k, x1 * k - 1, y1 * k - 1, c)
        for name, (x0, y0, x1, y1) in faces.items():
            t.rect(x0 * k, y0 * k, x1 * k - 1, y1 * k - 1, base if name in ("front", "back") else SUIT_LO if name == "left" else SUIT)
            t.rect(x0 * k, y0 * k, x1 * k - 1, y0 * k, SUIT_HI).rect(x0 * k, y1 * k - 1, x1 * k - 1, y1 * k - 1, seam)
        return faces

    head = box(0, 0, 8, 8, 8)  # helmet
    x0, y0, x1, y1 = (c * 2 for c in head["front"])
    t.rect(x0 + 2, y0 + 4, x1 - 3, y1 - 5, VISOR).rect(x0 + 2, y0 + 4, x1 - 3, y0 + 5, VISOR_HI)
    t.rect(x0 + 2, y1 - 6, x1 - 3, y1 - 5, VISOR_LO).rect(x0 + 3, y0 + 7, x0 + 5, y0 + 8, "fff3c8")
    for side in ("right", "left"):
        a0, b0, a1, b1 = (c * 2 for c in head[side])
        t.rect(a0 + 4, b0 + 6, a1 - 5, b1 - 6, SUIT_SEAM).rect(a0 + 6, b0 + 8, a1 - 7, b1 - 8, FACE)
    body = box(16, 16, 8, 12, 4)  # torso
    x0, y0, x1, y1 = (c * 2 for c in body["front"])
    t.rect(x0 + 4, y0 + 4, x1 - 5, y0 + 11, FACE).frame(x0 + 4, y0 + 4, x1 - 5, y0 + 11, EDGE)
    t.px(x0 + 6, y0 + 6, GREEN).px(x0 + 8, y0 + 6, BLUE).px(x0 + 10, y0 + 6, AMBER).rect(x0 + 6, y0 + 9, x1 - 7, y0 + 9, RECESS)
    t.rect(x0, y1 - 6, x1 - 1, y1 - 5, SUIT_SEAM)  # belt
    for name in ("right", "front", "left", "back"):
        a = box(40, 16, 4, 12, 4)[name]  # arms (both use this block)
        t.rect(a[0] * 2, a[3] * 2 - 7, a[2] * 2 - 1, a[3] * 2 - 4, SUIT_SEAM)  # glove cuff
    for name in ("right", "front", "left", "back"):
        a = box(0, 16, 4, 12, 4)[name]  # legs
        t.rect(a[0] * 2, a[1] * 2 + 11, a[2] * 2 - 1, a[1] * 2 + 12, SUIT_SEAM)  # knee
    boot = box(0, 32, 4, 4, 4)
    for name in ("right", "front", "left", "back"):
        a = boot[name]
        t.rect(a[0] * 2, a[3] * 2 - 3, a[2] * 2 - 1, a[3] * 2 - 1, EDGE)  # sole
    tank = box(32, 0, 6, 8, 3, base=FACE, seam=EDGE)  # oxygen pack on the back
    x0, y0, x1, y1 = (c * 2 for c in tank["back"])
    t.rect(x0 + 2, y0 + 2, x1 - 3, y1 - 3, FACE2).rect(x0 + 2, y0 + 2, x1 - 3, y0 + 2, HI)
    t.rect(x0 + 4, y0 + 4, x0 + 5, y1 - 5, BLUE).rect(x1 - 6, y0 + 4, x1 - 5, y0 + 5, GREEN)
    t.save("armor/space_suit")


if __name__ == "__main__":
    cockpit()
    engine()
    fuel_tank()
    fuel()
    moon()
    oxygen_generator()
    suit_icons()
    suit_armor()
