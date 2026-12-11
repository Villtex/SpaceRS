"""Converts loot tables from the old format (functions/function, conditions/condition) to 26.3
(modifier/type, one condition object). 26.3 ignores the old keys without a warning.
Usage: python3 tools/loot_263.py <files...>"""
import json
import sys

def cond(c):
    c = conv(c)
    if "condition" in c and isinstance(c["condition"], str) and "type" not in c:
        c = {"type": c.pop("condition"), **c}
    return c

def conv(o):
    if isinstance(o, list):
        return [conv(x) for x in o]
    if not isinstance(o, dict):
        return o
    out = {}
    for k, v in o.items():
        if k == "functions":
            out["modifier"] = [{"type": f.pop("function"), **conv(f)} if "function" in f else conv(f) for f in v]
        elif k == "conditions":
            cs = [cond(c) for c in v]
            out["condition"] = cs[0] if len(cs) == 1 else {"type": "minecraft:all_of", "terms": cs}
        elif k in ("term",):
            out[k] = cond(v)
        elif k == "terms":
            out[k] = [cond(c) for c in v]
        elif k == "bonus_rolls" and not v:
            continue
        else:
            out[k] = conv(v)
    return out

def test():
    old = {"pools": [{"conditions": [{"condition": "minecraft:killed_by_player"}],
                      "entries": [{"type": "minecraft:item", "functions": [{"function": "minecraft:set_count", "count": 2}]}]}]}
    new = conv(old)
    assert new["pools"][0]["condition"] == {"type": "minecraft:killed_by_player"}
    assert new["pools"][0]["entries"][0]["modifier"] == [{"type": "minecraft:set_count", "count": 2}]
    two = conv({"conditions": [{"condition": "a"}, {"condition": "b"}]})
    assert two == {"condition": {"type": "minecraft:all_of", "terms": [{"type": "a"}, {"type": "b"}]}}

if __name__ == "__main__":
    test()
    for p in sys.argv[1:]:
        with open(p) as f:
            data = conv(json.load(f))
        with open(p, "w") as f:
            json.dump(data, f, indent=2, ensure_ascii=False)
            f.write("\n")
