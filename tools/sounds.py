#!/usr/bin/env python3
"""Synthesises the sounds of SpaceRS (needs numpy and ffmpeg). Run from the repository root: python3 tools/sounds.py

dust_storm: the howl of a Mars dust storm (Teil 13b), 16 s, looped seamlessly by cross-fading its end into its start.
"""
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
    loop = x[:n - fade].copy()
    w = np.linspace(0, 1, fade)
    loop[:fade] = x[:fade] * np.sqrt(w) + x[n - fade:] * np.sqrt(1 - w)
    loop = loop / np.max(np.abs(loop)) * 0.8
    write("dust_storm", loop)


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


if __name__ == "__main__":
    dust_storm()
