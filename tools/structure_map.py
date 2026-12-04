#!/usr/bin/env python3
"""Top-down map of a generated structure from the saved region files (after `save-all flush`).

  python3 tools/structure_map.py <region_dir> <x> <z> <floor_y> <radius> <out.png>

Grey: rock at floor+1, dark: air (tubes, rooms), blue: pits, coloured: special blocks seen from floor+20 down to
floor-8 (legend in COLOURS). Uses tools/mca.py (stdlib) and PIL. Skill spacers-structures.
"""
import sys, os
sys.path.insert(0, os.path.dirname(__file__))
from mca import World
from PIL import Image

COLOURS = {"spacers:seal_basalt": (60, 220, 240), "spacers:chamber_basalt": (90, 40, 120), "spacers:selenite": (255, 255, 160),
           "minecraft:basalt": (150, 110, 80), "minecraft:chest": (230, 140, 20), "spacers:ilmenite_ore": (200, 60, 60),
           "spacers:moon_ice": (120, 180, 255), "minecraft:iron_door": (240, 240, 240), "minecraft:spawner": (255, 0, 160),
           "minecraft:redstone_wire": (255, 0, 0), "minecraft:oak_pressure_plate": (160, 120, 60)}

def main():
    region, cx, cz, floor, r, out = sys.argv[1], *map(int, sys.argv[2:6]), sys.argv[6]
    w = World(region)
    img = Image.new("RGB", (2 * r + 1, 2 * r + 1))
    for dx in range(-r, r + 1):
        for dz in range(-r, r + 1):
            x, z = cx + dx, cz + dz
            b = w.block(x, floor + 1, z)
            col = (255, 0, 255) if b is None else (40, 40, 40) if b == "minecraft:air" else (110, 110, 115)
            for y in range(floor + 20, floor - 9, -1):
                if w.block(x, y, z) in COLOURS:
                    col = COLOURS[w.block(x, y, z)]
                    break
            if w.block(x, floor - 1, z) == "minecraft:air":
                col = (0, 0, 120)
            img.putpixel((dx + r, dz + r), col)
    img.resize((img.width * 3, img.height * 3), Image.NEAREST).save(out)

if __name__ == "__main__":
    main()
