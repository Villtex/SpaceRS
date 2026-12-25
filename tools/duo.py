#!/usr/bin/env python3
"""NeoForge and Fabric side by side: the same commands to both dev servers, one picture of both clients (skill headless-client).

  python3 tools/duo.py scenes.txt OUTDIR     servers on RCON 25575 and 25576, clients on displays :99 and :98

One scene per line, `name | seconds to wait | command ; command ; ...`, saved as OUTDIR/name.png (NeoForge left, Fabric right);
a name starting with - takes no picture. A command goes to both servers; its reply is printed, both if they differ. With a !
it goes to the clients: `!key F1`, `!click 3 640 360`, `!move X Y`, `!down 1`, `!up 1`, `!keydown shift`, `!keyup shift`, `!wait 2`.
"""
import os
import socket
import subprocess
import sys
import time
from pathlib import Path

from rcon import packet

SIDES = {':99': 25575, ':98': 25576}
XDOTOOL = {'key': ['key', '--delay', '60'], 'move': ['mousemove'], 'down': ['mousedown'], 'up': ['mouseup'], 'keydown': ['keydown'], 'keyup': ['keyup']}


def on(display, *command):
    subprocess.run(command, env={**os.environ, 'DISPLAY': display}, check=True)


def client(display, what, *args):
    if what == 'click':
        button, *at = args
        on(display, 'xdotool', *(['mousemove', *at] if at else []), 'click', button)
    else:
        on(display, 'xdotool', *XDOTOOL[what], *args)


def connect(port):
    sock = socket.create_connection(('127.0.0.1', port), 20)
    packet(sock, 1, 3, 'dev')
    return sock


def main():
    scenes, out = Path(sys.argv[1]), Path(sys.argv[2])
    out.mkdir(parents=True, exist_ok=True)
    servers = [connect(port) for port in SIDES.values()]
    for line in filter(None, map(str.strip, scenes.read_text().splitlines())):
        name, wait, commands = (part.strip() for part in line.split('|', 2))
        print(name)
        for command in filter(None, map(str.strip, commands.split(' ; '))):
            if command.startswith('!wait'):
                time.sleep(float(command.split()[1]))
            elif command.startswith('!'):
                for display in SIDES:
                    client(display, *command[1:].split())
            else:
                replies = [packet(sock, 2, 2, command)[1].strip() for sock in servers]
                print('  ', command[:90], '->', replies[0] if replies[0] == replies[1] else ' || '.join(replies))
        time.sleep(float(wait))
        if name.startswith('-'):
            continue
        shots = [str(out / f'{name}{display[1:]}.png') for display in SIDES]
        for display, shot in zip(SIDES, shots):
            on(display, 'import', '-window', 'root', shot)
        subprocess.run(['convert', *shots, '+append', '-resize', '60%', str(out / f'{name}.png')], check=True)
        for shot in shots:
            os.remove(shot)


if __name__ == '__main__':
    main()
