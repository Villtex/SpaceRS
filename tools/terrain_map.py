#!/usr/bin/env python3
"""Shaded top-down height map of saved terrain (after `save-all flush`), basalt sand bluish, an optional block marked
blue if it lies within 4 blocks under the top:

  python3 tools/terrain_map.py <region_dir> <x0> <z0> <x1> <z1> <out.png> [block_id]

Uses tools/mca.py (stdlib) and PIL; 4 pixels per block. Skill planet-datapack ("Stellen offline finden")."""
import sys, os
sys.path.insert(0, os.path.dirname(__file__))
from mca import World
from PIL import Image

AIR = (None, "minecraft:air", "minecraft:cave_air")


def top(w, x, z, hi=320, lo=-64):
    for y in range(hi, lo, -1):
        b = w.block(x, y, z)
        if b not in AIR: return y, b
    return None, None


def main():
    reg, x0, z0, x1, z1, out = sys.argv[1], *map(int, sys.argv[2:6]), sys.argv[6]
    mark = sys.argv[7] if len(sys.argv) > 7 else None
    w = World(reg); H = {}; B = {}; marks = 0
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            y, b = top(w, x, z)
            H[x, z] = y or 0; B[x, z] = b
            if mark and any(w.block(x, (y or 0) - d, z) == mark for d in range(5)): marks += 1; B[x, z] = mark
    img = Image.new("RGB", (x1 - x0 + 1, z1 - z0 + 1))
    lo, hi = min(H.values()), max(H.values())
    for (x, z), y in H.items():
        shade = (y - H.get((x + 1, z), y)) * 18 + (y - H.get((x, z + 1), y)) * 18
        g = int(60 + 150 * (y - lo) / max(1, hi - lo) + shade)
        c = (80, 160, 255) if mark and B[x, z] == mark else (g // 2, g // 2, g // 2 + 30) if B[x, z] == "spacers:basalt_sand" else (g, g, g)
        img.putpixel((x - x0, z - z0), tuple(max(0, min(255, v)) for v in c))
    img.resize((img.width * 4, img.height * 4), Image.NEAREST).save(out)
    print("heights", lo, hi, "marked", marks)


if __name__ == "__main__":
    main()
