#!/usr/bin/env python3
"""Renders a GeckoLib model (.geo.json) or an OBJ model to a PNG, from a few angles side by side, so models can be
looked at without the game client (software z-buffer, nearest texture sampling, Minecraft-like face shading).

  python3 tools/model_preview.py MODEL TEXTURE OUT.png [--views 4] [--size 400] [--bones bone=rx,ry,rz ...] [--anim FILE NAME SECONDS]

MODEL: path to a .geo.json (Bedrock/GeckoLib, box or per-face UV), .obj (UVs in 0..1, one texture) or a block model
(models/block or item/*.json with elements; TEXTURE is ignored, use -: its own textures are read, missing uv as in vanilla).
--bones poses a bone (degrees, as in an animation keyframe), e.g. --bones beam=-11,0,0 to check a pose;
--anim poses the model as an animation has it at that second (rotation, position and scale of every bone).
GeckoLib conventions: model x is mirrored, bone rotations x and y are negated, applied Z·Y·X about the pivot.
"""
import argparse
import json
import math
import re

from pathlib import Path

import numpy as np
from PIL import Image


def rot(rx, ry, rz):
    """Rotation matrix applying X, then Y, then Z (radians)."""
    cx, sx, cy, sy, cz, sz = math.cos(rx), math.sin(rx), math.cos(ry), math.sin(ry), math.cos(rz), math.sin(rz)
    X = np.array([[1, 0, 0], [0, cx, -sx], [0, sx, cx]])
    Y = np.array([[cy, 0, sy], [0, 1, 0], [-sy, 0, cy]])
    Z = np.array([[cz, -sz, 0], [sz, cz, 0], [0, 0, 1]])
    return Z @ Y @ X


def gecko_rot(r):
    return rot(math.radians(-r[0]), math.radians(-r[1]), math.radians(r[2]))


def anim_pose(path, name, t):
    """{bone: {channel: [x, y, z]}} of a GeckoLib animation file at t seconds, linear between keyframes."""
    out = {}
    for bone, chans in json.load(open(path))["animations"][name]["bones"].items():
        for ch, frames in chans.items():
            ks = sorted((float(k), v) for k, v in frames.items())
            a = max((k for k in ks if k[0] <= t), default=ks[0])
            b = min((k for k in ks if k[0] >= t), default=ks[-1])
            f = 0 if b[0] == a[0] else (t - a[0]) / (b[0] - a[0])
            out.setdefault(bone, {})[ch] = [p + (q - p) * f for p, q in zip(a[1], b[1])]
    return out


def load_geo(path, tw_th, pose):
    """Quads (4 corners in MC space, pixels; 4 uv in 0..1) of all cubes."""
    geo = json.load(open(path))["minecraft:geometry"][0]
    desc = geo["description"]
    tw, th = desc.get("texture_width", tw_th[0]), desc.get("texture_height", tw_th[1])
    bones = {b["name"]: b for b in geo["bones"]}

    def mirror(p):
        return np.array([-p[0], p[1], p[2]], float)

    def bone_transform(name):
        """Point transform of a bone (and its parents): returns f(p) on MC-space points."""
        b = bones[name]
        piv = mirror(b.get("pivot", [0, 0, 0]))
        at = pose.get(name, {})
        r = [a + d for a, d in zip(b.get("rotation", [0, 0, 0]), at.get("rotation", [0, 0, 0]))]
        R = gecko_rot(r) @ np.diag(at.get("scale", [1, 1, 1]))
        move = mirror(at.get("position", [0, 0, 0]))
        parent = bone_transform(b["parent"]) if b.get("parent") in bones else (lambda p: p)
        return lambda p: parent(R @ (p - piv) + piv + move)

    quads = []
    for name, b in bones.items():
        T = bone_transform(name)
        for c in b.get("cubes", []):
            o, s, inf = c["origin"], c["size"], c.get("inflate", 0)
            x0, y0, z0 = -(o[0] + s[0]) - inf, o[1] - inf, o[2] - inf
            x1, y1, z1 = -o[0] + inf, o[1] + s[1] + inf, o[2] + s[2] + inf
            cr = gecko_rot(c["rotation"]) if "rotation" in c else None
            cp = mirror(c.get("pivot", [0, 0, 0]))
            w, h, d = s
            uv = c.get("uv", [0, 0])
            if isinstance(uv, list):  # box UV, Bedrock layout; GeckoLib rounds the size down for it (GeometryUvPair.bakeQuad)
                u, v = uv
                w, h, d = (math.floor(a) for a in s)
                faces = {"east": (u, v + d, d, h), "north": (u + d, v + d, w, h), "west": (u + d + w, v + d, d, h),
                         "south": (u + 2 * d + w, v + d, w, h), "up": (u + d, v, w, d), "down": (u + d + w, v, w, d)}
            else:
                faces = {k: (f["uv"][0], f["uv"][1], f["uv_size"][0], f["uv_size"][1]) for k, f in uv.items() if "uv" in f}
            # corners per face, counter-clockwise seen from outside, starting top-left of the texture rectangle
            corners = {
                "north": [(x1, y1, z0), (x0, y1, z0), (x0, y0, z0), (x1, y0, z0)],
                "south": [(x0, y1, z1), (x1, y1, z1), (x1, y0, z1), (x0, y0, z1)],
                "east": [(x0, y1, z0), (x0, y1, z1), (x0, y0, z1), (x0, y0, z0)],
                "west": [(x1, y1, z1), (x1, y1, z0), (x1, y0, z0), (x1, y0, z1)],
                "up": [(x1, y1, z1), (x0, y1, z1), (x0, y1, z0), (x1, y1, z0)],
                "down": [(x1, y0, z0), (x0, y0, z0), (x0, y0, z1), (x1, y0, z1)],
            }
            for f, (fu, fv, fw, fh) in faces.items():
                pts = []
                for p in corners[f]:
                    p = np.array(p, float)
                    if cr is not None:
                        p = cr @ (p - cp) + cp
                    pts.append(T(p))
                uvs = [(fu / tw, fv / th), ((fu + fw) / tw, fv / th), ((fu + fw) / tw, (fv + fh) / th), (fu / tw, (fv + fh) / th)]
                quads.append((pts, uvs))
    return quads


def load_obj(path):
    """Polygons of an OBJ (positions in blocks → pixels, uv flipped to image rows)."""
    vs, vts, polys = [], [], []
    for line in open(path, errors="ignore"):
        p = line.split()
        if not p:
            continue
        if p[0] == "v":
            vs.append(np.array([float(a) * 16 for a in p[1:4]]))
        elif p[0] == "vt":
            vts.append((float(p[1]), 1 - float(p[2])))
        elif p[0] == "f":
            idx = [q.split("/") for q in p[1:]]
            polys.append(([vs[int(i[0]) - 1] for i in idx], [vts[int(i[1]) - 1] if len(i) > 1 and i[1] else (0, 0) for i in idx]))
    return polys


def load_block(path, extra=()):
    """Quads of a block model's elements (and of the models in extra, e.g. cable arms) in one atlas: textures stacked."""
    root = Path(path).parents[2]  # assets/spacers
    texs, polys = [], []
    for mp in (path, *extra):
        m = json.load(open(mp))
        names = m["textures"]
        for e in m["elements"]:
            (X0, Y0, Z0), (X1, Y1, Z1) = e["from"], e["to"]
            corners = {  # top-left of the texture first, seen from outside
                "north": [(X1, Y1, Z0), (X0, Y1, Z0), (X0, Y0, Z0), (X1, Y0, Z0)],
                "south": [(X0, Y1, Z1), (X1, Y1, Z1), (X1, Y0, Z1), (X0, Y0, Z1)],
                "east": [(X1, Y1, Z1), (X1, Y1, Z0), (X1, Y0, Z0), (X1, Y0, Z1)],
                "west": [(X0, Y1, Z0), (X0, Y1, Z1), (X0, Y0, Z1), (X0, Y0, Z0)],
                "up": [(X0, Y1, Z0), (X1, Y1, Z0), (X1, Y1, Z1), (X0, Y1, Z1)],
                "down": [(X0, Y0, Z1), (X1, Y0, Z1), (X1, Y0, Z0), (X0, Y0, Z0)]}
            auto = {"north": (16 - X1, 16 - Y1, 16 - X0, 16 - Y0), "south": (X0, 16 - Y1, X1, 16 - Y0),
                    "east": (16 - Z1, 16 - Y1, 16 - Z0, 16 - Y0), "west": (Z0, 16 - Y1, Z1, 16 - Y0),
                    "up": (X0, Z0, X1, Z1), "down": (X0, 16 - Z1, X1, 16 - Z0)}
            for f, face in e["faces"].items():
                ref = face["texture"]
                while ref.startswith("#"):
                    ref = names[ref[1:]]
                file = root / "textures" / (ref.split(":")[1] + ".png")
                if file not in texs:
                    texs.append(file)
                i = texs.index(file)
                u0, v0, u1, v1 = face.get("uv", auto[f])
                uvs = [(u0, v0), (u1, v0), (u1, v1), (u0, v1)]
                uvs = [(u / 16, (i + v / 16)) for u, v in uvs]  # v in atlas rows, fixed below
                pts = [np.array(c, float) for c in corners[f]]
                polys.append((pts[::-1], uvs[::-1]))  # reversed: outward normals in this unmirrored space
    ims = [Image.open(t).convert("RGBA") for t in texs]
    w = max(im.width for im in ims)
    atlas = Image.new("RGBA", (w, w * len(ims)))
    for i, im in enumerate(ims):
        atlas.paste(im.resize((w, w), Image.NEAREST), (0, i * w))
    polys = [(pts, [(u, v / len(ims)) for u, v in uvs]) for pts, uvs in polys]
    return polys, atlas


def render(polys, tex, yaw, pitch, size, centre, scale):
    tex = np.asarray(tex.convert("RGBA"), dtype=np.float32)
    th, tw = tex.shape[:2]
    R = rot(math.radians(pitch), 0, 0) @ rot(0, math.radians(yaw), 0)
    img = np.zeros((size, size, 4), np.float32)
    zbuf = np.full((size, size), np.inf)
    light = np.array([0.3, 1.0, -0.5]) / np.linalg.norm([0.3, 1.0, -0.5])
    for pts, uvs in polys:
        cam = [R @ (p - centre) for p in pts]
        n = np.cross(pts[1] - pts[0], pts[2] - pts[0])
        if np.linalg.norm(n) < 1e-9 and len(pts) > 3:
            n = np.cross(pts[2] - pts[1], pts[3] - pts[1])
        nn = n / (np.linalg.norm(n) or 1)
        shade = 0.55 + 0.45 * max(0.0, float(nn @ light)) + (0.1 if nn[1] > 0.5 else 0)
        scr = [(size / 2 - c[0] * scale, size / 2 - c[1] * scale, c[2]) for c in cam]
        for a, b, c in [(0, i, i + 1) for i in range(1, len(pts) - 1)]:
            raster(img, zbuf, tex, tw, th, scr[a], scr[b], scr[c], uvs[a], uvs[b], uvs[c], shade)
    out = Image.fromarray(np.clip(img, 0, 255).astype(np.uint8), "RGBA")
    bg = Image.new("RGBA", out.size, (150, 185, 225, 255))
    return Image.alpha_composite(bg, out)


def raster(img, zbuf, tex, tw, th, p0, p1, p2, t0, t1, t2, shade):
    size = img.shape[0]
    xs, ys = (p0[0], p1[0], p2[0]), (p0[1], p1[1], p2[1])
    x0, x1 = max(0, int(min(xs))), min(size - 1, int(max(xs)) + 1)
    y0, y1 = max(0, int(min(ys))), min(size - 1, int(max(ys)) + 1)
    if x0 > x1 or y0 > y1:
        return
    den = (p1[1] - p2[1]) * (p0[0] - p2[0]) + (p2[0] - p1[0]) * (p0[1] - p2[1])
    if abs(den) < 1e-9:
        return
    X, Y = np.meshgrid(np.arange(x0, x1 + 1) + 0.5, np.arange(y0, y1 + 1) + 0.5)
    a = ((p1[1] - p2[1]) * (X - p2[0]) + (p2[0] - p1[0]) * (Y - p2[1])) / den
    b = ((p2[1] - p0[1]) * (X - p2[0]) + (p0[0] - p2[0]) * (Y - p2[1])) / den
    c = 1 - a - b
    inside = (a >= -1e-6) & (b >= -1e-6) & (c >= -1e-6)
    z = a * p0[2] + b * p1[2] + c * p2[2]
    u = a * t0[0] + b * t1[0] + c * t2[0]
    v = a * t0[1] + b * t1[1] + c * t2[1]
    tu = np.clip((u * tw).astype(int), 0, tw - 1)
    tv = np.clip((v * th).astype(int), 0, th - 1)
    col = tex[tv, tu]
    zb = zbuf[y0:y1 + 1, x0:x1 + 1]
    ok = inside & (col[..., 3] > 8) & (z < zb)
    zb[ok] = z[ok]
    region = img[y0:y1 + 1, x0:x1 + 1]
    region[ok] = np.concatenate([col[ok][:, :3] * shade, np.full((ok.sum(), 1), 255.0)], axis=1)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("model")
    ap.add_argument("texture")
    ap.add_argument("out")
    ap.add_argument("--views", type=int, default=4)
    ap.add_argument("--size", type=int, default=400)
    ap.add_argument("--bones", nargs="*", default=[])
    ap.add_argument("--anim", nargs=3, metavar=("FILE", "NAME", "SECONDS"))
    ap.add_argument("--yaws", help="view angles instead of --views, e.g. 0,90,-35 (0 = from the front, 90 = from the left side)")
    ap.add_argument("--with", nargs="*", default=[], dest="extra", help="block models drawn with MODEL (cable arms)")
    a = ap.parse_args()
    pose = anim_pose(a.anim[0], a.anim[1], float(a.anim[2])) if a.anim else {}
    for k, v in (s.split("=") for s in a.bones):
        pose.setdefault(k, {})["rotation"] = [float(x) for x in v.split(",")]
    if re.search("/models/(block|item)/", a.model) and not a.model.endswith(".geo.json"):
        polys, tex = load_block(a.model, a.extra)
    else:
        tex = Image.open(a.texture)
        polys = load_obj(a.model) if a.model.endswith(".obj") else load_geo(a.model, tex.size, pose)
    allp = np.array([p for pts, _ in polys for p in pts])
    lo, hi = allp.min(0), allp.max(0)
    centre = (lo + hi) / 2
    scale = a.size * 0.9 / (np.linalg.norm(hi - lo) or 1)
    # front-left, front-right, back-right, back-left; front = north (-z), seen from slightly above
    yaws = [float(y) for y in a.yaws.split(",")] if a.yaws else [-35, 35, 145, 215][:a.views]
    imgs = [render(polys, tex, y, -25, a.size, centre, scale) for y in yaws]
    sheet = Image.new("RGBA", (a.size * len(imgs), a.size))
    for i, im in enumerate(imgs):
        sheet.paste(im, (i * a.size, 0))
    sheet.save(a.out)


if __name__ == "__main__":
    main()
