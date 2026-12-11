"""Minimal Anvil reader (stdlib only) for checking generated worlds: World(region_dir).block(x, y, z) -> block id.

Save first (`save-all flush`). Region dir e.g. run/server/world/dimensions/spacers/moon/region. Used for
structure checks (Teil 12b), see skill planet-datapack."""
import struct, zlib, os, math

def nbt(buf, i, t):
    if t == 1: return struct.unpack_from(">b", buf, i)[0], i + 1
    if t == 2: return struct.unpack_from(">h", buf, i)[0], i + 2
    if t == 3: return struct.unpack_from(">i", buf, i)[0], i + 4
    if t == 4: return struct.unpack_from(">q", buf, i)[0], i + 8
    if t == 5: return struct.unpack_from(">f", buf, i)[0], i + 4
    if t == 6: return struct.unpack_from(">d", buf, i)[0], i + 8
    if t == 7:
        n = struct.unpack_from(">i", buf, i)[0]; return buf[i + 4:i + 4 + n], i + 4 + n
    if t == 8:
        n = struct.unpack_from(">H", buf, i)[0]; return buf[i + 2:i + 2 + n].decode("utf-8", "replace"), i + 2 + n
    if t == 9:
        et = buf[i]; n = struct.unpack_from(">i", buf, i + 1)[0]; i += 5; out = []
        for _ in range(n):
            v, i = nbt(buf, i, et); out.append(v)
        return out, i
    if t == 10:
        out = {}
        while True:
            tt = buf[i]; i += 1
            if tt == 0: return out, i
            n = struct.unpack_from(">H", buf, i)[0]; name = buf[i + 2:i + 2 + n].decode("utf-8", "replace"); i += 2 + n
            out[name], i = nbt(buf, i, tt)
    if t == 11:
        n = struct.unpack_from(">i", buf, i)[0]; return list(struct.unpack_from(f">{n}i", buf, i + 4)), i + 4 + 4 * n
    if t == 12:
        n = struct.unpack_from(">i", buf, i)[0]; return list(struct.unpack_from(f">{n}q", buf, i + 4)), i + 4 + 8 * n
    raise ValueError(t)

class World:
    def __init__(self, region_dir):
        self.dir = region_dir; self.chunks = {}
    def tag(self, cx, cz):
        """The chunk's whole NBT (dict), or None if not saved."""
        p = os.path.join(self.dir, f"r.{cx >> 5}.{cz >> 5}.mca")
        if not os.path.exists(p): return None
        with open(p, "rb") as f: data = f.read()
        loc = struct.unpack_from(">I", data, 4 * ((cx & 31) + (cz & 31) * 32))[0]
        if not loc: return None
        o = (loc >> 8) * 4096
        n = struct.unpack_from(">i", data, o)[0]
        raw = zlib.decompress(data[o + 5:o + 4 + n])
        return nbt(raw, 3 + struct.unpack_from(">H", raw, 1)[0], 10)[0]
    def start(self, x, z, structure):
        """Saved data of the first piece of a structure starting in the chunk of block (x, z) (the spot `locate` names),
        e.g. {'X':…, 'Floor':…, 'Up':…}; None if there is none."""
        tag = self.tag(x >> 4, z >> 4)
        s = tag and tag.get("structures", {}).get("starts", {}).get(structure)
        return s["Children"][0] if s else None
    def chunk(self, cx, cz):
        k = (cx, cz)
        if k in self.chunks: return self.chunks[k]
        tag = self.tag(cx, cz); sections = None
        if tag is not None:
            sections = {}
            for s in tag.get("sections", []):
                bs = s.get("block_states")
                if not bs: continue
                pal = [e if isinstance(e, str) else (e.get("Name") or e.get("") or e.get("id")) for e in bs["palette"]]
                sections[s["Y"]] = (pal, bs.get("data"))
        self.chunks[k] = sections
        return sections
    def block(self, x, y, z):
        secs = self.chunk(x >> 4, z >> 4)
        if secs is None: return None
        s = secs.get(y >> 4)
        if s is None: return "minecraft:air"
        pal, data = s
        if not data: return pal[0]
        bits = max(4, math.ceil(math.log2(len(pal))))
        per = 64 // bits
        idx = ((y & 15) * 16 + (z & 15)) * 16 + (x & 15)
        v = (data[idx // per] & 0xFFFFFFFFFFFFFFFF) >> ((idx % per) * bits) & ((1 << bits) - 1)
        return pal[v]
