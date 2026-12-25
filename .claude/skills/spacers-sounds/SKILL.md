---
name: spacers-sounds
description: "Sounds erzeugen (tools/sounds.py), sounds.json, Musik/Umgebung je Dimension, Maschinen- und Triebwerksgeräusche, mitfahrende Schleifen (26.3)."
---

# Sounds in SpaceRS (Teil 15b)

## Erzeugen

Alle eigenen Geräusche sind synthetisch: `tools/sounds.py` (numpy + ffmpeg → Ogg Vorbis, mono, 44,1 kHz) nach
`assets/spacers/sounds/<name>.ogg`. `python3 tools/sounds.py [namen…]` (ohne Namen alle aus `ALL`).

- Bausteine: `brown`/`lowpass` (Rauschen, Rumpeln), `tone` (Brummen mit Obertönen), `env` (Hüllkurve), `place`
  (Ereignis an Zeitpunkt), `looped` (Schleife mit nahtlosem Übergang), `norm`, `squash` (tanh-Begrenzer).
- **Knistern/Spitzen machen leise:** `norm` richtet sich nach der Spitze; bei Knistern (Triebwerk, Schweißen) erst
  `squash`, sonst RMS ~0,03 → kaum hörbar. Ziel RMS 0,1–0,2, Spitze ≤ 0,92.
- Schleifen prüfen: Sprung zwischen Ende und Anfang klein (Spektrum/Pegel mit numpy ansehen).

## Eintragen

1. `assets/spacers/sounds.json`: `"<name>": {"subtitle": "subtitles.spacers.<name>", "sounds": ["spacers:<name>"]}`;
   lange Schleifen `{"name": "spacers:…", "stream": true}`. Untertitel in `en_us` und `de_de`.
2. `Content.java`: `sound("<name>")` (`SoundEvent.createVariableRangeEvent`). Reichweite = `max(volume, 1) × 16`
   Blöcke (javap `Sound.getAttenuationDistance`): Lautstärke 3 → 48 Blöcke.
3. Vanilla-Stücke ohne eigene Datei: Eintrag mit `{"name": "minecraft:music.end", "type": "event"}`; jeder Name muss im
   Vanilla-`sounds.json` stehen (Asset-Index `~/.gradle/caches/…/assets/indexes/<n>.json` → Hash → Datei).

## Musik und Umgebung je Dimension

Im Dimensionstyp (`data/spacers/dimension_type/<x>.json`) unter `attributes`:
```json
"minecraft:audio/background_music": {"default": {"sound": "spacers:music.moon", "min_delay": 12000, "max_delay": 24000}},
"minecraft:audio/ambient_sounds": {"loop": "spacers:ambient.moon.loop",
  "additions": {"sound": "spacers:ambient.moon.additions", "tick_chance": 0.002},
  "mood": {"sound": "minecraft:ambient.cave", "tick_delay": 6000, "block_search_extent": 8, "offset": 2.0}}
```
Musik je Körper = eigenes Event in `sounds.json`, das Vanilla-Events bündelt (Mond: End/Deep Dark/Kreativ). Die
Events müssen in `Content` registriert sein (static-Block mit `music.*`, `ambient.*`), sonst lädt der Typ nicht.

## Maschinen

`RigBlockEntity.sound()`/`soundTicks()`: spielt nur im Betrieb alle `soundTicks()` Ticks (`gameTime %`). Andere
Maschinen genauso im eigenen Tick (`level.playSound(null, pos, …, SoundSource.BLOCKS, 0.5–0.8, 1)`).

## Schleife, die etwas folgt (Triebwerk)

Server schickt je Tick ein kleines Payload (`ship/EnginePayload`: Platz, Schub, lokaler Punkt); Client
`client/EngineSound` (`AbstractTickableSoundInstance`, `looping`, `canStartSilent`), eine Instanz je Schiff in einer
Map, Lage je Tick aus `ClientShips`, ausblenden nach 6 Ticks ohne Payload.
- **`SoundManager.isActive(s)` statt `s.isStopped()`** prüfen, bevor man eine Instanz weiterverwendet: ein
  Dimensionswechsel stoppt alle Sounds, ohne `stop()` der Instanz zu rufen → sonst bleibt es für immer still.

## Prüfen

Server: Start ohne Fehler (unbekanntes Event im Dimensionstyp bricht das Laden ab). Testclient: Log auf
`Unable to play unknown soundEvent` / `Missing sound` greppen. Ohne Weiteres startet im Container kein OpenAL („Failed to open OpenAL device“).

**Ton messen ohne Lautsprecher:** OpenAL schreibt in eine WAV-Datei, in Echtzeit. Client mit `ALSOFT_DRIVERS=wave ALSOFT_CONF=<datei>` starten, darin:
```
[general]
drivers=wave
frequency=44100
[wave]
file=/pfad/client.wav
```
Dateigröße vor und nach dem Geräusch merken (32-Bit-Float, stereo, Kopf 68 Byte), das Stück mit numpy lesen: RMS, Spitze, Schwerpunkt des Spektrums. Stille ist genau 0.
Vorher `stopsound Dev`; Spieler und Quelle müssen stillstehen, sonst ändert der Abstand den Pegel. Ob es gut klingt, bleibt für den Nutzer.
