#!/usr/bin/env python3
"""Collision heights of hidden casings (CasingBlock.HEIGHT, in 2 px) for a GeckoLib machine, layout like Multiblock.

For each cell: the median top of the model over the cell's area (2 px grid), clipped to the cell. Static cubes only.
Run from the repository root: python3 tools/casing_heights.py pumpjack 3   (model name, layers); prints the rows.
GeckoLib mirrors x, so layout column 0 (world +x for a north-facing controller) is model -x; z grows away from the front.
"""
import json
import statistics
import sys


def heights(model, layers):
    geo = json.load(open(f"src/main/resources/assets/spacers/geckolib/models/block/{model}.geo.json"))
    cubes = [(c["origin"], c["size"]) for b in geo["minecraft:geometry"][0]["bones"] for c in b.get("cubes", [])]
    out = []
    for layer in range(layers):
        rows = []
        for row in range(3):
            line = ""
            for col in range(3):
                x0, z0, y0, tops = -24 + 16 * col, -8 + 16 * row, 16 * layer, []
                for zz in range(z0, z0 + 16, 2):
                    for xx in range(x0, x0 + 16, 2):
                        t = max([o[1] + s[1] for o, s in cubes if o[0] <= xx + 1 < o[0] + s[0] and o[2] <= zz + 1 < o[2] + s[2]
                                 and o[1] < y0 + 16], default=0)
                        tops.append(min(16, max(0, t - y0)))
                line += str(round(statistics.median(tops) / 2))
            rows.append(line)
        out.append(rows)
    return out


if __name__ == "__main__":
    for rows in heights(sys.argv[1], int(sys.argv[2])):
        print(", ".join(f'"{r}"' for r in rows))
