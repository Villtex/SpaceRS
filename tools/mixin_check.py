#!/usr/bin/env python3
"""Checks our mixins against an unpatched vanilla jar (Fabric): does every target method exist, is every INVOKE target called in it?

  python3 tools/mixin_check.py [vanilla.jar] [mixin folder]     exit code 1 if something is missing

Default jar: the merged one Loom keeps in ~/.gradle (after any Gradle run of the Fabric module). Mixins into other mods
(GeckoLib, Iris) are listed as skipped. Not checked: @Shadow/@Accessor names, ordinals and locals; those need a real start.
"""
import os
import re
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path

NEOFORGE_ONLY = {'playWithoutEvent'}  # listed next to vanilla's method in the same injector
ROOT = Path(__file__).resolve().parent.parent
GRADLE = Path.home() / '.gradle'


def newest(pattern, base=GRADLE):
    found = sorted(base.glob(pattern), key=lambda p: p.stat().st_mtime)
    return found[-1] if found else None


def javap():
    jdk = newest('jdks/*/bin/javap')
    return str(jdk) if jdk else 'javap'


def methods(tool, jar, cls):
    """{(name, descriptor): bytecode text} of a class; empty if the jar does not have it."""
    env = {k: v for k, v in os.environ.items() if k not in ('JAVA_TOOL_OPTIONS', '_JAVA_OPTIONS')}
    out = subprocess.run([tool, '-p', '-c', '-s', '-cp', str(jar), cls], capture_output=True, text=True, env=env).stdout
    found, name, body = {}, None, None
    for line in out.splitlines():
        head = re.match(r'  \S[^(]*?([\w$.]+)\(.*\)', line)
        if head:
            name = head.group(1)
            name = '<init>' if name == cls else name
        elif line.startswith('    descriptor: (') and name:
            body = found.setdefault((name, line.split(': ')[1]), [])
        elif body is not None:
            body.append(line)
    return {k: '\n'.join(v) for k, v in found.items()}


def targets(src):
    """Vanilla classes and injectors of one mixin source: ([class], [(method, invoke target or None)])."""
    imports = {i.rsplit('.', 1)[-1]: i for i in re.findall(r'^import ([\w.]+);', src, re.M)}
    consts = dict(re.findall(r'String (\w+)\s*=\s*"([^"]+)"', src))
    head = re.search(r'@Mixin\((.*?)\)\s*\n', src, re.S).group(1)
    classes = [imports.get(c, c) for c in re.findall(r'(\w+)\.class', head)] or re.findall(r'"([^"]+)"', head)
    injectors = []
    for a in re.finditer(r'@(?:Inject|WrapOperation|WrapWithCondition|Redirect|Modify\w+)\((.*?)\)\s*\n\s+(?:private|public|protected|static)', src, re.S):
        names = re.search(r'method\s*=\s*(\{[^}]*\}|"[^"]*")', a.group(1)).group(1)
        inv = re.search(r'target\s*=\s*(?:"([^"]+)"|(\w+))', a.group(1))
        inv = inv and (inv.group(1) or consts[inv.group(2)])
        injectors += [(n, inv) for n in re.findall(r'"([^"]+)"', names) if n not in NEOFORGE_ONLY]
    return classes, injectors


def missing(found, method, invoke):
    name, _, desc = method.partition('(')
    bodies = [b for (n, d), b in found.items() if n == name and (not desc or d == '(' + desc)]
    if not bodies:
        return f'no method {method}'
    if invoke:
        call, _, desc = invoke.partition(';')[2].partition('(')
        if not any(f'{call}:({desc}' in b for b in bodies):
            return f'{name} does not call {call}'
    return None


def main():
    jar = Path(sys.argv[1]) if len(sys.argv) > 1 else newest('caches/fabric-loom/**/minecraft-merged*.jar')
    folder = Path(sys.argv[2]) if len(sys.argv) > 2 else ROOT / 'src/main/java/de/spacers/mixin'
    if not jar or not jar.exists():
        sys.exit('no vanilla jar found, give its path')
    mixins = {f.stem: targets(f.read_text()) for f in sorted(folder.glob('*.java')) if '@Mixin' in f.read_text()}
    vanilla = sorted({c for classes, _ in mixins.values() for c in classes if c.startswith('net.minecraft.')})
    tool = javap()
    with ThreadPoolExecutor(8) as pool:
        code = dict(zip(vanilla, pool.map(lambda c: methods(tool, jar, c), vanilla)))
    bad = checked = 0
    for name, (classes, injectors) in mixins.items():
        for c in classes:
            if c not in code:
                print(f'skipped {name}: {c}')
                continue
            problems = [p for m, i in injectors if (p := missing(code[c], m, i))] if code[c] else [f'no class {c}']
            checked += len(injectors)
            bad += len(problems)
            for p in problems:
                print(f'MISSING {name}: {p}')
    print(f'{checked} injection points checked against {jar.name}, {bad} missing')
    sys.exit(1 if bad else 0)


if __name__ == '__main__':
    main()
