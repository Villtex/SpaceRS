#!/usr/bin/env python3
"""Pictures of a building plan (JupiterArt.Plan and the like) without the game: one ray per pixel through its cells, in a few seconds.

  python3 tools/plan_preview.py DUMP OUT.png YAW PITCH [--cam U Y W] [--center U Y W] [--scale 6] [--size 800 640]

DUMP.bin holds one byte (enum ordinal) per cell, u outermost, then w, then y; DUMP.txt "REACH DOWN UP" and below it the enum's names. To write them,
compile a few lines of Java against the plan with the JDK in ~/.gradle/jdks (javac -sourcepath src/main/java, the plans need no Minecraft):
  for u -R..R, for w -R..R, for y -DOWN..UP: out[i++] = (byte) plan.block(u, y, w).ordinal();
YAW 0 looks along +u, 90 along +w. With --cam the picture is taken from there (inside a room), else from far off round --center.
"""
import argparse

import numpy as np
from PIL import Image

EMPTY, GROUND = ("NONE", "AIR"), (70, 84, 96)
COLOURS = dict(TITANIUM="b0b6be", HULL="969aa0", FRAME="3e3e46", BAND="b07054", GLASS="bedceb", LENS="6ebee1", PETAL="6ebee1", PETAL_RIB="c8cdd4", GRIT="bee6ee", ROCK="2c282e", LAVA="ff7814", MELT="be5014", BLACK_ICE="141622",
               LAMP="f0c878", LIGHT="f0c878", ACCENT="f0c828", CHEST="c8963c", CONSOLE="3cdc8c", DECK="868a88", GRATE="789678", PAD="828688", CONDUCTOR="c87850", CREASE="60626c", BONE_Y="d8d2b8", SKIN="4a3a34",
               ICE="7fb6d8", PANE="a8dcf0", SHELL="eceae4", COLLAR="b0663a", PLANK="8a6a42", PAD_MARK="d8b030", DOOR_LOWER="c8ccd2", DOOR_UPPER="c8ccd2", CALL="d88a30", FURNACE="50e8e0", WATER="3050c0",
               DOME="f0f0ee", CHUTE_BLUE="2f5fc0", CHUTE_WHITE="f0f0f0", FOIL="e0a83a", SOCKET="1c1c20", BOOM="8a8f98", BOOM_W="8a8f98", CHAIN="60656e", PLAQUE="a07040",
               KEEL="2e2218", WALE="6b4a30", MAST="cfc4b8", YARD="b8ab9c", SAIL="c4c8c8", SEAM="5a94a0", ROPE="54402c", RAIL="3a2a1c", POST="54402c", CASE="3e3e46", HELM="50e080", TIMBER="4a3322")


def colour(name):
    h = COLOURS.get(name) or "%06x" % (0x505050 + hash(name) % 0x707070)  # any, but the same within a picture
    return [int(h[i:i + 2], 16) for i in (0, 2, 4)]


def render(dump, yaw, pitch, cam=None, center=(0, 0, 0), scale=6, size=(800, 640), fov=90):
    head = open(dump + ".txt").read().split("\n")
    (reach, down, up), names = map(int, head[0].split()), head[1].split()
    n, high = 2 * reach + 1, down + up + 1
    cells = np.fromfile(dump + ".bin", np.uint8).reshape(n, n, high).astype(int)
    ground = cells == names.index("NONE")
    ground[:, :, down:] = False
    full = ~np.isin(cells, [names.index(e) for e in EMPTY]) | ground
    cells[ground] = len(names)
    lut = np.array([colour(x) for x in names] + [GROUND], float)
    y, q = np.radians(yaw), np.radians(pitch)
    ahead, right = np.array([np.cos(q) * np.cos(y), np.sin(q), np.cos(q) * np.sin(y)]), np.array([-np.sin(y), 0, np.cos(y)])
    above = np.cross(ahead, right)
    above = above if above[1] >= 0 else -above
    w, h = size
    px, py = (v.ravel()[:, None] for v in np.meshgrid(np.arange(w) - w / 2 + 0.5, h / 2 - np.arange(h) - 0.5))
    if cam is not None:
        d, o = ahead * (w / 2 / np.tan(np.radians(fov / 2))) + px * right + py * above, np.tile(np.array(cam, float), (w * h, 1))
    else:
        d, o = np.tile(ahead, (w * h, 1)), np.array(center, float) + px / scale * right + py / scale * above - ahead * 2 * reach
    d /= np.linalg.norm(d, axis=1)[:, None]
    d[np.abs(d) < 1e-9] = 1e-9
    o, dim = o + [reach + 0.5, down, reach + 0.5], np.array([n, high, n])
    if cam is None:
        o = o + d * (np.maximum(np.minimum(-o / d, (dim - o) / d).max(1), 0) + 1e-4)[:, None]
    at, step, each = np.floor(o).astype(int), np.sign(d).astype(int), np.abs(1 / d)
    after = np.where(d > 0, (at + 1 - o) / d, (at - o) / d)
    far, axis, out = np.zeros(w * h), np.zeros(w * h, int), np.tile(np.array([18.0, 20, 30]), (w * h, 1))
    live = np.arange(w * h)
    for k in range(n + n + high):
        live = live[((at[live] >= 0) & (at[live] < dim)).all(1)]
        if not len(live):
            break
        c = at[live]
        hit = full[c[:, 0], c[:, 2], c[:, 1]] & (k > 0)
        i, c = live[hit], c[hit]
        spot = (o[i] + d[i] * far[i][:, None]) % 1
        edge = np.zeros(len(i), bool)
        for a in range(3):
            edge |= (axis[i] != a) & (np.abs(spot[:, a] - 0.5) > 0.46)
        shade = np.choose(axis[i], [0.78, 1.0, 0.62]) * np.where((axis[i] == 1) & (d[i, 1] > 0), 0.5, 1) * np.where(edge, 0.82, 1) * np.clip(1.1 - far[i] / (70 if cam is not None else 500), 0.35, 1)
        out[i] = lut[cells[c[:, 0], c[:, 2], c[:, 1]]] * shade[:, None]
        live = live[~hit]
        a = after[live].argmin(1)
        far[live], axis[live] = after[live, a], a
        at[live, a] += step[live, a]
        after[live, a] += each[live, a]
    return Image.fromarray(np.clip(out, 0, 255).astype(np.uint8).reshape(h, w, 3))


if __name__ == "__main__":
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("dump")
    ap.add_argument("out")
    ap.add_argument("yaw", type=float)
    ap.add_argument("pitch", type=float)
    ap.add_argument("--cam", type=float, nargs=3)
    ap.add_argument("--center", type=float, nargs=3, default=(0, 0, 0))
    ap.add_argument("--scale", type=float, default=6)
    ap.add_argument("--size", type=int, nargs=2, default=(800, 640))
    a = ap.parse_args()
    render(a.dump, a.yaw, a.pitch, a.cam, a.center, a.scale, a.size).save(a.out)
