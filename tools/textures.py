#!/usr/bin/env python3
"""Draws the block and item textures of SpaceRS in the flat "modern" style of SQ-Nuclear (16x16, panel palette below).

Run from the repository root: python3 tools/textures.py  (needs Pillow). Overwrites the PNGs it draws.
"""
from pathlib import Path

from PIL import Image

OUT = Path("src/main/resources/assets/spacers/textures")

# SQ-Nuclear "sqc" palette
HI, EDGE, FACE, FACE2, SEAM, RECESS, DEEP = "717b88", "353c45", "4f5762", "545d68", "4a525c", "24292f", "1d2026"
GREEN, BLUE, ORANGE, AMBER, RED, CUSHION = "43e88d", "7bd4ff", "d77942", "e8a33d", "e05a5a", "2f3a4f"
FUEL, FUEL_HI, FUEL_LO = "d9a23a", "f0c45e", "a8741f"


def rgb(c):
    return tuple(int(c[i:i + 2], 16) for i in (0, 2, 4)) + (255,)


class Tex:
    def __init__(self, w=16, h=16, fill=FACE):
        self.im = Image.new("RGBA", (w, h), rgb(fill))

    def rect(self, x0, y0, x1, y1, c):
        """Fills x0..x1, y0..y1 inclusive."""
        for y in range(y0, y1 + 1):
            for x in range(x0, x1 + 1):
                self.im.putpixel((x, y), rgb(c) if c else (0, 0, 0, 0))
        return self

    def px(self, x, y, c):
        self.im.putpixel((x, y), rgb(c))
        return self

    def panel(self, x0=0, y0=0, x1=15, y1=15, inner=FACE):
        """Plate with a light top-left and dark bottom-right edge, like the sqc machine casings."""
        self.rect(x0, y0, x1, y1, inner)
        self.rect(x0, y0, x1, y0, HI).rect(x0, y0, x0, y1, HI)
        self.rect(x0, y1, x1, y1, EDGE).rect(x1, y0, x1, y1, EDGE)
        self.rect(x0 + 1, y0 + 1, x1 - 1, y0 + 1, EDGE).rect(x0 + 1, y0 + 1, x0 + 1, y1 - 1, EDGE)
        self.rect(x1 - 1, y0 + 1, x1 - 1, y1 - 1, FACE2).rect(x0 + 2, y1 - 1, x1 - 1, y1 - 1, FACE2)
        return self

    def save(self, name):
        p = OUT / f"{name}.png"
        p.parent.mkdir(parents=True, exist_ok=True)
        self.im.save(p)


def cockpit():
    t = Tex().panel()  # console outside and seat sides
    t.rect(3, 4, 12, 4, SEAM).rect(3, 11, 12, 11, SEAM)
    t.save("block/cockpit_side")
    s = Tex().panel()  # console face toward the pilot: screen with flight readout, LEDs
    s.rect(3, 3, 12, 9, RECESS).rect(4, 4, 11, 8, DEEP)
    s.rect(5, 7, 10, 7, BLUE).rect(5, 5, 5, 6, BLUE).px(7, 6, GREEN).px(8, 5, GREEN).px(9, 6, GREEN).px(10, 5, GREEN)
    s.px(4, 12, GREEN).px(6, 12, AMBER).px(8, 12, RED).rect(10, 12, 12, 12, RECESS)
    s.save("block/cockpit_screen")
    c = Tex().panel()  # seat cushion from above
    c.rect(3, 3, 12, 12, CUSHION).rect(3, 7, 12, 8, RECESS).rect(3, 3, 12, 3, "3d4a63")
    c.save("block/cockpit_seat")


def engine():
    n = Tex().panel()  # nozzle (thrust leaves here)
    n.rect(3, 3, 12, 12, EDGE).rect(4, 4, 11, 11, RECESS).rect(5, 5, 10, 10, DEEP)
    n.rect(6, 6, 9, 9, ORANGE).rect(7, 7, 8, 8, AMBER)
    for x, y in ((3, 3), (12, 3), (3, 12), (12, 12)):
        n.px(x, y, FACE)
    n.save("block/engine_nozzle")
    s = Tex().panel()  # side: cooling vents and a warning stripe toward the nozzle
    for y in (4, 7, 10):
        s.rect(3, y, 12, y, RECESS).rect(3, y + 1, 12, y + 1, FACE2)
    s.rect(2, 13, 13, 13, ORANGE)
    s.save("block/engine_side")
    b = Tex().panel()  # back: feed port with status LEDs
    b.rect(5, 5, 10, 10, RECESS).rect(6, 6, 9, 9, SEAM).rect(7, 7, 8, 8, DEEP)
    b.px(3, 3, GREEN).px(12, 3, BLUE)
    b.save("block/engine_back")


def fuel_tank():
    s = Tex().panel()  # side: sight glass showing fuel
    s.rect(6, 2, 9, 13, RECESS).rect(7, 3, 8, 12, DEEP).rect(7, 7, 8, 12, FUEL).rect(7, 7, 7, 12, FUEL_HI)
    s.rect(2, 4, 4, 4, SEAM).rect(11, 4, 13, 4, SEAM).rect(2, 11, 4, 11, SEAM).rect(11, 11, 13, 11, SEAM)
    s.save("block/fuel_tank_side")
    t = Tex().panel()  # top: filler cap
    t.rect(5, 5, 10, 10, EDGE).rect(6, 6, 9, 9, SEAM).rect(6, 6, 9, 6, HI).px(12, 3, AMBER)
    t.save("block/fuel_tank_top")


def fuel():
    # shortcut: still textures, no animation strip; animate with a .mcmeta if a moving surface matters
    for name, w, h in (("block/fuel_still", 16, 16), ("block/fuel_flow", 32, 32)):
        t = Tex(w, h, FUEL)
        for y in range(h):
            for x in range(w):
                k = (x * 7 + y * 3) % 11
                if k == 0:
                    t.px(x, y, FUEL_HI)
                elif k in (5, 6):
                    t.px(x, y, FUEL_LO)
        t.save(name)
    b = Tex()  # bucket in the same flat style, on a clear background
    b.rect(0, 0, 15, 15, None)
    b.rect(3, 4, 12, 4, EDGE).rect(4, 5, 11, 5, FUEL_HI).rect(4, 6, 11, 6, FUEL)
    b.rect(3, 5, 3, 12, HI).rect(12, 5, 12, 12, EDGE).rect(4, 7, 11, 12, FACE2).rect(4, 13, 11, 13, EDGE)
    b.rect(5, 8, 10, 8, ORANGE).rect(2, 2, 13, 2, SEAM).rect(2, 3, 2, 4, SEAM).rect(13, 3, 13, 4, SEAM)
    b.save("item/fuel_bucket")

def rock(name, base, spread, seed, specks=()):
    """Natural moon rock: per-pixel grey noise around base, a few lighter/darker specks; seeded, so reruns match."""
    import random
    rnd = random.Random(seed)
    t = Tex()
    r, g, b = rgb(base)[:3]
    for y in range(16):
        for x in range(16):
            d = rnd.randint(-spread, spread)
            t.im.putpixel((x, y), (r + d, g + d, b + d, 255))
    for c in specks:
        for _ in range(6):
            t.px(rnd.randrange(16), rnd.randrange(16), c)
    t.save(f"block/{name}")


def moon():
    rock("regolith", "a3a3a0", 7, 1, ("8a8a87", "bdbdb9"))
    rock("moon_stone", "8c8c8a", 9, 2, ("6e6e6c", "a6a6a3"))
    rock("mare_basalt", "4b4b4e", 6, 3, ("3a3a3d", "626266"))


if __name__ == "__main__":
    cockpit()
    engine()
    fuel_tank()
    fuel()
    moon()
