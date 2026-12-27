#!/usr/bin/env python3
"""Synthesises the sounds of SpaceRS (needs numpy and ffmpeg). Run from the repository root: python3 tools/sounds.py

dust_storm: the howl of a Mars dust storm (Teil 13b), 16 s, looped seamlessly by cross-fading its end into its start.
Teil 15b: engine roar (loop), cockpit power-up and beep, jump drive, machine loops (pumpjack, refinery, seismic station,
generator, electrolyzer, oxygen generator, gantry motor and welding arc) and the ambience of Moon and Mars.
Each is named like its sound event; run with names to make only those: python3 tools/sounds.py engine jump
"""
import sys
import subprocess
import wave
from pathlib import Path

import numpy as np

OUT = Path("src/main/resources/assets/spacers/sounds")
RATE = 44100


def bandpass(x, centre, q):
    """State-variable band-pass with a centre frequency per sample (Hz)."""
    out = np.empty_like(x)
    low = band = 0.0
    damp = 1 / q
    for i in range(len(x)):
        f = 2 * np.sin(np.pi * centre[i] / RATE)
        high = x[i] - low - damp * band
        band += f * high
        low += f * band
        out[i] = band
    return out


def slow(n, rng, scale_s, parts=4):
    """Smooth random curve around 0, wavelengths around scale_s seconds."""
    t = np.arange(n) / RATE
    return sum(np.sin(2 * np.pi * t / (scale_s * rng.uniform(0.6, 1.6)) + rng.uniform(0, 6.3)) for _ in range(parts)) / parts


def dust_storm():
    rng = np.random.default_rng(13)
    n, fade = 18 * RATE, 2 * RATE
    white = rng.standard_normal(n)
    gust = 0.6 + 0.4 * slow(n, rng, 3.5)
    # two whistling howls sliding up and down, a hiss of sand and a deep rumble
    howl = bandpass(white, 420 + 220 * slow(n, rng, 4.0), 7) + 0.6 * bandpass(rng.standard_normal(n), 760 + 300 * slow(n, rng, 2.7), 9)
    hiss = bandpass(rng.standard_normal(n), np.full(n, 1800.0), 1.2)
    rumble = np.cumsum(rng.standard_normal(n))
    rumble -= np.convolve(rumble, np.ones(4410) / 4410, mode="same")  # brown noise without its drift
    x = gust * (howl * 1.0 + hiss * 0.15 * gust) + rumble * 0.01
    write("dust_storm", looped(x, fade, 0.8))


def looped(x, fade, peak):
    """Cuts {fade} samples off the end and cross-fades them into the start, so the result loops without a click."""
    n = len(x)
    loop = x[:n - fade].copy()
    w = np.linspace(0, 1, fade)
    loop[:fade] = x[:fade] * np.sqrt(w) + x[n - fade:] * np.sqrt(1 - w)
    return loop / np.max(np.abs(loop)) * peak


def brown(n, rng, smooth=4410):
    """Brown noise without its drift: a deep rumble."""
    b = np.cumsum(rng.standard_normal(n))
    b -= np.convolve(b, np.ones(smooth) / smooth, mode="same")
    return b / np.max(np.abs(b))


def lowpass(x, hz):
    """One-pole low-pass."""
    a = np.exp(-2 * np.pi * hz / RATE)
    out = np.empty_like(x)
    y = 0.0
    for i in range(len(x)):
        y = (1 - a) * x[i] + a * y
        out[i] = y
    return out


def tone(t, hz, harmonics=(1,), decay=None):
    """Sine (and its harmonics, 1/k loud) at hz, which may be a curve per sample; optional exponential decay (s)."""
    phase = 2 * np.pi * np.cumsum(np.broadcast_to(hz, t.shape)) / RATE
    x = sum(np.sin(k * phase) / k for k in harmonics)
    return x * np.exp(-t / decay) if decay else x


def env(t, attack, release, length):
    """Linear attack, flat, linear release, all in seconds."""
    return np.clip(np.minimum(t / attack, (length - t) / release), 0, 1)


def place(out, clip, at):
    """Adds clip into out from second {at} on."""
    i = int(at * RATE)
    m = min(len(clip), len(out) - i)
    out[i:i + m] += clip[:m]


def norm(x, peak):
    return x / np.max(np.abs(x)) * peak


def squash(x, rms):
    """Soft limiter: scales to the given loudness, then rounds off the peaks (single crackles would set the level)."""
    return np.tanh(x / np.sqrt(np.mean(x ** 2)) * rms)


def engine():
    """Rocket roar for a burning ship (loops, Teil 15b): deep rumble, a broad roar, crackle."""
    rng = np.random.default_rng(1)
    n, fade = int(2.5 * RATE), int(0.5 * RATE)
    t = np.arange(n) / RATE
    rumble = brown(n, rng, 2205)
    roar = bandpass(rng.standard_normal(n), 300 + 80 * slow(n, rng, 0.7), 0.9)
    crackle = lowpass(np.where(rng.random(n) < 0.0015, rng.standard_normal(n) * 6, 0.0), 2500)
    flutter = 0.85 + 0.15 * slow(n, rng, 0.12)
    write("engine", looped(squash((rumble * 1.4 + roar * 0.5 + crackle * 0.4) * flutter, 0.35), fade, 0.85))


def geyser():
    """Gas roaring out of Triton's ice (loops, Teil 13zz12): a wide hiss that swells and drops, over a hollow rumble in the shaft."""
    rng = np.random.default_rng(13)
    n, fade = int(4.5 * RATE), int(0.8 * RATE)
    hiss = bandpass(rng.standard_normal(n), 1500 + 500 * slow(n, rng, 0.9), 0.8)
    shaft = bandpass(rng.standard_normal(n), 210 + 40 * slow(n, rng, 1.2), 0.35)
    swell = 0.75 + 0.25 * slow(n, rng, 0.35)
    write("geyser", looped(squash((hiss * 0.55 * swell + shaft * 0.7 + brown(n, rng, 2205) * 0.6), 0.4), fade, 0.85))


def cockpit_on():
    """Sitting down at the cockpit: a power-up hum and three rising beeps."""
    n = int(1.3 * RATE)
    t = np.arange(n) / RATE
    hum = tone(t, 70 + 90 * np.clip(t / 0.8, 0, 1), (1, 2, 3)) * env(t, 0.3, 0.3, 1.3) * 0.5
    x = hum.copy()
    for i, hz in enumerate((880, 1175, 1568)):
        bt = np.arange(int(0.12 * RATE)) / RATE
        place(x, tone(bt, hz, (1, 3)) * env(bt, 0.005, 0.04, 0.12) * 0.35, 0.45 + 0.18 * i)
    write("cockpit_on", norm(x, 0.7))


def cockpit_beep():
    """A switch on the cockpit (flight assist, travel drive, autopilot): two short tones."""
    x = np.zeros(int(0.25 * RATE))
    for i, hz in enumerate((1320, 1760)):
        bt = np.arange(int(0.08 * RATE)) / RATE
        place(x, tone(bt, hz, (1, 3)) * env(bt, 0.004, 0.03, 0.08), 0.1 * i)
    write("cockpit_beep", norm(x, 0.6))


def jump():
    """The jump drive fires: a rising whine, a deep boom and a falling whoosh."""
    rng = np.random.default_rng(7)
    n = int(3.2 * RATE)
    t = np.arange(n) / RATE
    rise = np.clip(t / 1.2, 0, 1)
    whine = tone(t, 180 + 1700 * rise ** 2, (1, 2)) * rise * (t < 1.2) * 0.3
    hiss = bandpass(rng.standard_normal(n), 600 + 3000 * rise, 3) * rise * (t < 1.2) * 0.25
    bt = np.maximum(t - 1.2, 0)
    boom = (tone(bt, 55 * np.exp(-bt * 0.8), (1, 2)) + brown(n, rng, 882) * 0.8) * np.exp(-bt / 0.6) * (t >= 1.2)
    whoosh = bandpass(rng.standard_normal(n), 2500 * np.exp(-bt * 2) + 150, 2) * np.exp(-bt / 0.9) * (t >= 1.2) * 0.4
    write("jump", norm(whine + hiss + boom + whoosh, 0.9))


def pumpjack():
    """Pumpjack, one 3 s stroke: motor hum, the beam creaking up and down, a soft knock at the bottom."""
    rng = np.random.default_rng(3)
    n = 3 * RATE
    t = np.arange(n) / RATE
    hum = tone(t, 50, (1, 2, 3, 4)) * 0.25
    x = hum + brown(n, rng, 2205) * 0.15
    for at, hz in ((0.6, 520), (2.1, 430)):
        ct = np.arange(int(0.7 * RATE)) / RATE
        creak = bandpass(rng.standard_normal(len(ct)), hz + 120 * np.sin(2 * np.pi * ct * 3), 25)
        place(x, creak * np.sin(np.pi * ct / 0.7) * 0.9, at)
    kt = np.arange(int(0.4 * RATE)) / RATE
    place(x, tone(kt, 70 * np.exp(-kt * 2), (1, 2)) * np.exp(-kt / 0.08) * 0.8, 1.45)
    write("pumpjack", norm(x, 0.6))


def refinery():
    """Refinery (loops): burner roar, a hum and bubbles in the column."""
    rng = np.random.default_rng(4)
    n, fade = int(2.5 * RATE), int(0.5 * RATE)
    t = np.arange(n) / RATE
    x = bandpass(rng.standard_normal(n), np.full(n, 250.0), 1.5) * 0.4 + tone(t, 60, (1, 2, 3)) * 0.15
    for _ in range(26):
        bt = np.arange(int(0.06 * RATE)) / RATE
        hz = rng.uniform(250, 700)
        place(x, tone(bt, hz * (1 + bt * 8)) * np.exp(-bt / 0.015) * rng.uniform(0.2, 0.5), rng.uniform(0, 2.4))
    write("refinery", looped(x, fade, 0.5))


def seismic_station():
    """Seismic station, one 2 s cycle: the weight is winched up, then drops with a deep thud."""
    rng = np.random.default_rng(5)
    n = 2 * RATE
    t = np.arange(n) / RATE
    winch = (tone(t, 90 + 40 * np.clip(t / 1.4, 0, 1), (1, 2, 3, 5)) * 0.15
             + bandpass(rng.standard_normal(n), np.full(n, 1400.0), 8) * 0.05) * (t < 1.4) * env(t, 0.1, 0.1, 1.4)
    tt = np.maximum(t - 1.5, 0)
    thud = (tone(tt, 45 * np.exp(-tt * 1.5), (1, 2)) + brown(n, rng, 441) * 0.5) * np.exp(-tt / 0.18) * (t >= 1.5)
    write("seismic_station", norm(winch + thud, 0.8))


def generator():
    """Combustion generator (loops): an engine chugging at 12 strokes a second."""
    rng = np.random.default_rng(6)
    n, fade = int(2.0 * RATE), int(0.25 * RATE)
    t = np.arange(n) / RATE
    stroke = np.maximum(np.sin(2 * np.pi * 12 * t), 0) ** 6
    x = bandpass(rng.standard_normal(n), np.full(n, 180.0), 1.2) * stroke * 0.8 + tone(t, 48, (1, 2, 3)) * 0.2
    write("generator", looped(x, fade, 0.5))


def electrolyzer():
    """Electrolyzer (loops): mains hum and the fizz of gas bubbles."""
    rng = np.random.default_rng(8)
    n, fade = int(2.5 * RATE), int(0.5 * RATE)
    t = np.arange(n) / RATE
    hum = tone(t, 100, (1, 2, 3)) * 0.2
    fizz = bandpass(rng.standard_normal(n), np.full(n, 4500.0), 1.5) * (0.4 + 0.3 * slow(n, rng, 0.3))
    pops = lowpass(np.where(rng.random(n) < 0.002, rng.standard_normal(n) * 3, 0.0), 6000)
    write("electrolyzer", looped(hum + fizz * 0.3 + pops * 0.4, fade, 0.45))


def oxygen_generator():
    """Oxygen generator (loops): a soft hiss of air with a fan hum."""
    rng = np.random.default_rng(9)
    n, fade = int(2.5 * RATE), int(0.5 * RATE)
    t = np.arange(n) / RATE
    hiss = bandpass(rng.standard_normal(n), np.full(n, 3000.0), 0.8) * (0.8 + 0.2 * slow(n, rng, 0.8))
    write("oxygen_generator", looped(hiss * 0.4 + tone(t, 120, (1, 2, 4)) * 0.12, fade, 0.4))


def gantry_motor():
    """Gantry crane moving (1 s, repeated): electric motor whine and gear rattle."""
    rng = np.random.default_rng(10)
    n, fade = int(1.25 * RATE), int(0.25 * RATE)
    t = np.arange(n) / RATE
    whine = tone(t, 220, (1, 2, 3, 4)) * 0.2 + tone(t, 660) * 0.05
    rattle = bandpass(rng.standard_normal(n), np.full(n, 900.0), 6) * (np.sin(2 * np.pi * 24 * t) > 0.6) * 0.3
    write("gantry_motor", looped(whine + rattle, fade, 0.5))


def weld():
    """Welding arc (0.3 s): buzzing crackle."""
    rng = np.random.default_rng(11)
    n = int(0.35 * RATE)
    t = np.arange(n) / RATE
    crackle = lowpass(np.where(rng.random(n) < 0.03, rng.standard_normal(n) * 4, 0.0), 7000)
    buzz = bandpass(rng.standard_normal(n), np.full(n, 2500.0), 2) * (0.6 + 0.4 * np.sin(2 * np.pi * 100 * t))
    write("weld", norm(squash(crackle + buzz * 0.5, 0.4) * env(t, 0.01, 0.08, 0.35), 0.7))


def jetpack():
    """Jetpack nozzle (0.45 s, repeated while it pushes): a soft burst of cold gas."""
    rng = np.random.default_rng(17)
    n = int(0.45 * RATE)
    t = np.arange(n) / RATE
    gas = bandpass(rng.standard_normal(n), 2600 - 1800 * t, 0.9) + lowpass(rng.standard_normal(n), 300) * 0.5
    write("jetpack", norm(squash(gas, 0.25) * env(t, 0.03, 0.2, 0.45), 0.6))


def organ_pipe():
    """A hollow bone blown by the wind (Teil 13zv, 3.6 s): a breath that finds its note, a little off with itself, and lets it go."""
    rng = np.random.default_rng(18)
    n = int(3.6 * RATE)
    t = np.arange(n) / RATE
    wobble = 1 + 0.004 * np.sin(2 * np.pi * 4.3 * t) * np.clip(t - 0.6, 0, 1)
    pitch = 196 * wobble * (1 - 0.05 * np.exp(-t / 0.12))
    note = tone(t, pitch, (1, 2, 3)) + 0.7 * tone(t, pitch * 1.006, (1, 3)) + 0.35 * tone(t, pitch / 2)
    breath = bandpass(rng.standard_normal(n), np.full(n, 392.0), 5) * 0.35 + bandpass(rng.standard_normal(n), np.full(n, 1500.0), 0.8) * 0.05
    write("organ_pipe", norm((lowpass(note, 900) * env(t, 0.45, 1.8, 3.6) ** 1.5 + breath * env(t, 0.1, 1.2, 3.6)), 0.7))


def sea_breath():
    """What they recorded under Neptune's drift ice (Teil 13zz8, 7 s): something enormous breathes in, holds it, and lets it go with a groan."""
    rng = np.random.default_rng(1989)
    n = int(7.0 * RATE)
    t = np.arange(n) / RATE
    draw = np.clip(np.sin(np.pi * np.clip(t / 2.6, 0, 1)), 0, 1) ** 1.5
    leave = np.clip((t - 3.0) / 0.5, 0, 1) * np.exp(-np.clip(t - 3.5, 0, None) / 1.5)
    air = bandpass(rng.standard_normal(n), 170 + 130 * np.clip(t / 2.6, 0, 1) - 190 * np.clip((t - 3) / 3, 0, 1), 1.6)
    pitch = 52 - 16 * np.clip((t - 3) / 3.5, 0, 1) + 1.2 * np.sin(2 * np.pi * 2.1 * t)
    groan = tone(t, pitch, (1, 2, 3, 4, 5)) + 0.6 * tone(t, pitch * 1.5 + 0.7, (1, 2))
    rumble = lowpass(brown(n, rng), 90)
    x = norm(air, 1) * (0.55 * draw + 0.8 * leave) + norm(lowpass(groan, 420), 1) * (0.12 * draw + 0.9 * leave) + norm(rumble, 1) * 0.5 * (0.4 * draw + leave)
    write("sea_breath", norm(squash(x, 0.3) * env(t, 0.1, 0.8, 7.0), 0.9))


def moon_loop():
    """Moon ambience (loops, 20 s): no air, so only what the suit hears: a low hum that slowly beats, a faint hiss."""
    rng = np.random.default_rng(12)
    n, fade = 22 * RATE, 2 * RATE
    t = np.arange(n) / RATE
    hum = tone(t, 55) * 0.5 + tone(t, 55.3) * 0.5 + tone(t, 82.4) * 0.25 * (0.6 + 0.4 * slow(n, rng, 6))
    air = bandpass(rng.standard_normal(n), np.full(n, 1200.0), 0.7) * 0.04
    write("moon_loop", looped(hum + air, fade, 0.35))


def mars_loop():
    """Mars ambience (loops, 20 s): thin wind, now and then rising to a soft whistle."""
    rng = np.random.default_rng(14)
    n, fade = 22 * RATE, 2 * RATE
    gust = 0.5 + 0.5 * slow(n, rng, 5)
    wind = bandpass(rng.standard_normal(n), 380 + 150 * slow(n, rng, 4), 3) * gust
    whistle = bandpass(rng.standard_normal(n), 900 + 200 * slow(n, rng, 3), 14) * np.maximum(gust - 0.6, 0) * 2
    write("mars_loop", looped(wind + whistle * 0.5, fade, 0.4))


def moon_additions():
    """Moon, now and then: a far-off metallic tick through the ground, the suit's radio crackling."""
    rng = np.random.default_rng(15)
    n = int(1.5 * RATE)
    t = np.arange(n) / RATE
    ping = tone(t, 1900, (1, 2.76, 5.4)) * np.exp(-t / 0.4) * 0.3
    radio = bandpass(rng.standard_normal(n), np.full(n, 2000.0), 1) * (t < 0.25) * env(t, 0.01, 0.05, 0.25) * 0.3
    write("moon_additions", norm(ping + radio, 0.4))


def mars_additions():
    """Mars, now and then: pebbles rolling down a slope."""
    rng = np.random.default_rng(16)
    n = int(1.8 * RATE)
    x = np.zeros(n)
    for _ in range(14):
        ct = np.arange(int(0.05 * RATE)) / RATE
        place(x, bandpass(rng.standard_normal(len(ct)), np.full(len(ct), rng.uniform(1500, 3500)), 4) * np.exp(-ct / 0.01) * rng.uniform(0.3, 1),
              rng.uniform(0, 1.6) ** 1.3)
    write("mars_additions", norm(x, 0.4))


def write(name, samples):
    OUT.mkdir(parents=True, exist_ok=True)
    wav = OUT / f"{name}.wav"
    with wave.open(str(wav), "wb") as f:
        f.setnchannels(1)
        f.setsampwidth(2)
        f.setframerate(RATE)
        f.writeframes((samples * 32767).astype("<i2").tobytes())
    subprocess.run(["ffmpeg", "-y", "-loglevel", "error", "-i", str(wav), "-c:a", "libvorbis", "-q:a", "4", str(OUT / f"{name}.ogg")], check=True)
    wav.unlink()


ALL = [dust_storm, engine, cockpit_on, cockpit_beep, jump, pumpjack, refinery, seismic_station, generator, electrolyzer,
       oxygen_generator, gantry_motor, weld, moon_loop, mars_loop, moon_additions, mars_additions, jetpack, organ_pipe, sea_breath, geyser]

if __name__ == "__main__":
    for f in ALL:
        if len(sys.argv) < 2 or f.__name__ in sys.argv[1:]:
            f()
