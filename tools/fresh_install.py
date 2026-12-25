#!/usr/bin/env python3
"""A fresh server and client of one loader with the release jar, as players have them (skill server-tests-263).

  python3 tools/fresh_install.py neoforge|fabric DIR [MOD.jar ...]     after `./gradlew build`; further mods go to both sides

Then `DIR/server/start.sh` and `DIR/client/start.sh [--quickPlayMultiplayer localhost:PORT ...]`. RCON (tools/rcon.py, password dev)
and ports as tools/duo.py wants them: NeoForge 25565/25575, Fabric 25566/25576.
"""
import json
import os
import shlex
import shutil
import subprocess
import sys
import urllib.request
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
PROPS = dict(line.split('=', 1) for line in (ROOT / 'gradle.properties').read_text().splitlines() if '=' in line and line[0] != '#')
JAVA = str(max(Path.home().glob('.gradle/jdks/*25*/bin/java')))  # the JDK Gradle downloaded
MODRINTH = 'https://api.modrinth.com/v2/version/'


def fetch(url):
    with urllib.request.urlopen(urllib.request.Request(url, headers={'User-Agent': 'fresh-install'}), timeout=120) as reply:
        return reply.read()


def save(url, path):
    if not path.exists():
        path.parent.mkdir(parents=True, exist_ok=True)
        part = path.with_name(path.name + '.part')
        part.write_bytes(fetch(url))
        part.rename(path)
    return path


def modrinth(version, mods):
    file = json.loads(fetch(MODRINTH + version))['files'][0]
    save(file['url'], mods / file['filename'])


def allowed(entry):
    verdict = 'rules' not in entry
    for rule in entry.get('rules', []):
        if 'features' not in rule and rule.get('os', {}).get('name', 'linux') == 'linux' and 'arch' not in rule.get('os', {}):
            verdict = rule['action'] == 'allow'
    return verdict


def script(folder, command):
    start = folder / 'start.sh'
    start.write_text(f'#!/bin/sh\ncd {shlex.quote(str(folder))} && exec {shlex.join(command)} "$@"\n')
    start.chmod(0o755)


def client(home, profile):
    """Command line of the vanilla launcher: Mojang's version json, overlaid with the loader's."""
    manifest = json.loads(fetch('https://piston-meta.mojang.com/mc/game/version_manifest_v2.json'))
    minecraft = PROPS['minecraft_version']
    vanilla = json.loads(fetch(next(v['url'] for v in manifest['versions'] if v['id'] == minecraft)))
    libraries, files = home / 'libraries', {}
    for lib in filter(allowed, vanilla['libraries'] + profile['libraries']):
        group, name, version, *classifier = lib['name'].split(':')
        artifact = lib.get('downloads', {}).get('artifact')
        path = artifact['path'] if artifact else f'{group.replace(".", "/")}/{name}/{version}/{name}-{version}.jar'
        # the loader's version of a library replaces Mojang's
        files[group, name, *classifier] = (artifact['url'] if artifact else lib['url'] + path, libraries / path)
    jar = home / 'versions' / minecraft / f'{minecraft}.jar'
    index = vanilla['assetIndex']
    objects = json.loads(save(index['url'], home / 'assets/indexes' / f'{index["id"]}.json').read_text())['objects']
    hashes = {o['hash'] for o in objects.values()}
    with ThreadPoolExecutor(32) as pool:
        list(pool.map(lambda job: save(*job), [
            *((url, path) for url, path in files.values() if url), (vanilla['downloads']['client']['url'], jar),
            *((f'https://resources.download.minecraft.net/{h[:2]}/{h}', home / 'assets/objects' / h[:2] / h) for h in hashes)]))
    values = {
        'classpath': ':'.join(str(path) for _, path in files.values()) + f':{jar}', 'classpath_separator': ':',
        'library_directory': str(libraries), 'natives_directory': str(home / 'natives'), 'version_name': profile['id'],
        'game_directory': str(home), 'assets_root': str(home / 'assets'), 'assets_index_name': index['id'],
        'launcher_name': 'fresh', 'launcher_version': '1', 'version_type': 'release', 'auth_player_name': 'Dev',
        'auth_uuid': '0' * 32, 'auth_access_token': '0', 'clientid': '0', 'auth_xuid': '0', 'user_type': 'legacy'}

    def arguments(kind):
        for argument in vanilla['arguments'][kind] + profile.get('arguments', {}).get(kind, []):
            if isinstance(argument, dict):
                if not allowed(argument):
                    continue
                argument = argument['value']
            for word in [argument] if isinstance(argument, str) else argument:
                for key, value in values.items():
                    word = word.replace('${' + key + '}', value)
                yield word

    # no early window: it finds no GLX visual under Xvfb (skill headless-client)
    (home / 'config').mkdir(exist_ok=True)
    (home / 'config/fml.toml').write_text('earlyWindowControl = false\n')
    (home / 'options.txt').write_text('onboardAccessibility:false\nskipMultiplayerWarning:true\ntutorialStep:none\n'
                                      'pauseOnLostFocus:false\nrenderDistance:10\nguiScale:2\n')
    script(home, [JAVA, '-Xmx3G', *arguments('jvm'), profile['mainClass'], *arguments('game'), '--width', '1280', '--height', '720'])


def main():
    loader, home, extra = sys.argv[1], Path(sys.argv[2]).resolve(), sys.argv[3:]
    server, play = home / 'server', home / 'client'
    for side in (server, play):
        (side / 'mods').mkdir(parents=True)  # fails if it is not fresh
    minecraft, fabric = PROPS['minecraft_version'], loader == 'fabric'
    if fabric:
        meta = f'https://meta.fabricmc.net/v2/versions/loader/{minecraft}/{PROPS["fabric_loader_version"]}'
        installer = next(i['version'] for i in json.loads(fetch('https://meta.fabricmc.net/v2/versions/installer')) if i['stable'])
        save(f'{meta}/{installer}/server/jar', server / 'server.jar')
        script(server, [JAVA, '-Xmx3G', '-jar', 'server.jar', 'nogui'])
        client(play, json.loads(fetch(f'{meta}/profile/json')))
    else:
        neo = PROPS['neo_version']
        installer = save(f'https://maven.neoforged.net/releases/net/neoforged/neoforge/{neo}/neoforge-{neo}-installer.jar', home / 'installer.jar')
        (play / 'launcher_profiles.json').write_text('{"profiles":{}}')  # the installer wants a launcher's folder
        for option, side in (('--install-server', server), ('--install-client', play)):
            with open(home / f'installer{option}.log', 'w') as log:
                subprocess.run([JAVA, '-jar', installer, option, side], cwd=home, stdout=log, stderr=log, check=True)
        script(server, ['env', f'PATH={Path(JAVA).parent}:{os.environ["PATH"]}', './run.sh', 'nogui'])
        client(play, json.loads((play / f'versions/neoforge-{neo}/neoforge-{neo}.json').read_text()))
    port = 25566 if fabric else 25565
    (server / 'eula.txt').write_text('eula=true\n')
    (server / 'server.properties').write_text(
        f'online-mode=false\nserver-port={port}\nenable-rcon=true\nrcon.password=dev\nrcon.port={port + 10}\n'
        'white-list=false\npause-when-empty-seconds=-1\nlevel-seed=1234\nspawn-protection=0\nview-distance=10\n')
    jar = ROOT / ('fabric/' if fabric else '') / 'build/libs' / f'{PROPS["mod_id"]}-{loader}-{minecraft}-{PROPS["mod_version"]}.jar'
    for side in (server, play):
        modrinth(PROPS['geckolib_modrinth' + ('_fabric' if fabric else '')], side / 'mods')
        if fabric:
            version = json.loads(fetch(f'https://api.modrinth.com/v2/project/fabric-api/version/{PROPS["fabric_api_version"].replace("+", "%2B")}'))
            save(version['files'][0]['url'], side / 'mods' / version['files'][0]['filename'])
        for mod in (jar, *extra):
            shutil.copy(mod, side / 'mods')


if __name__ == '__main__':
    main()
