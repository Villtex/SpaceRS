---
name: spacers-style
description: Beim Zeichnen von Texturen (Blöcke, Items, Flüssigkeiten) und beim Gestalten von GUI, HUD und Bildschirmen für SpaceRS benutzen – der vom Nutzer gewünschte „Modern“-Stil von SQ-Nuclear (flache graublaue Metallplatten, LEDs; GUI wie TermKit modern), Palette, Generator tools/textures.py, HUD-Farben.
---

# Stil: „Modern“ von SQ-Nuclear (Nutzerwunsch 04.12.2026)

Gilt für alle Texturen und GUIs von SpaceRS. Vorlage: `villtex/sq-nuclear-263` (lesend mit `add_repo`), Texturen
`src/main/resources/assets/*/textures/block/*_sqc*.png`, GUI `machine/client/TermKit.java` (Zweig `modern`).

## Texturen (32×32, flach, kaum Rauschen)

**Nutzerwunsch 04.12.2026: alle Texturen 32×32** (doppelte Vanilla-Auflösung; Fließtextur 64×64; Modell-UVs bleiben
0–16). Rüstung: Textur doppelt (128×128) bei `texture_width` 64 im Geo-Modell, Box-UV in 64er-Einheiten, gezeichnet ×2.
Koordinaten in `tools/textures.py` im 32er-Raster (`S = 32`); `panel()` hat Kante, Fuge und Nieten an den Ecken.

Generator: `python3 tools/textures.py` (Pillow), schreibt nach `src/main/resources/assets/spacers/textures/`.
Neue Textur = neue Funktion dort, mit `Tex().panel()` beginnen, dann Details mit `rect`/`px`.

| Rolle | Farbe |
|---|---|
| Kante hell (oben, links) | `717b88` |
| Kante dunkel (unten, rechts) | `353c45` |
| Fläche | `4f5762`, heller `545d68`, Fuge `4a525c` |
| Vertiefung / Bildschirm | `24292f`, tiefer `1d2026` |
| LEDs / Anzeigen | grün `43e88d`, blau `7bd4ff`, bernstein `e8a33d`, rot `e05a5a` |
| Warnstreifen / Akzent | orange `d77942` |
| Treibstoff | `d9a23a` (hell `f0c45e`, dunkel `a8741f`) |
| Raumanzug | Stoff `e4e7ec` (hell `f6f7f9`, Schatten `b9bec7`, Naht `9aa1ac`), Visier gold `d9a441` |

- Rahmen: 1 px helle Kante oben/links, 1 px dunkel unten/rechts, innen eine dunkle Linie oben/links (`panel()`).
- Funktion zeigen statt Muster: Düse (Ring + glühende Mitte), Lüftungsschlitze, Sichtfenster mit Füllstand, LEDs.
- Prüfen: `montage -label '%t' block/*.png -filter point -resize 128x128 -tile 6x -geometry +4+4 out.png`, ansehen;
  neben SQ-Texturen legen (`*_sqc.png`).

## GUI und HUD (wie `TermKit` modern)

| Rolle | Farbe (ARGB) |
|---|---|
| Fläche | `0xE0202022` (HUD leicht durchsichtig), Karte `0xFF2A2A2D` |
| Kopfzeile | `0xF019191B`, darunter 1 px Rand |
| Rand | `0xFF38383C`, Spur/Balkengrund `0xFF161618` |
| Text / gedämpft / weiß | `0xFFDDDDE0` / `0xFF8E8E96` / `0xFFFFFFFF` |
| gut / Warnung / schlecht | `0xFF46C46A` / `0xFFE8A33D` / `0xFFE05A5A` |

- Normale Schrift (keine Mono-/Uniform-Schrift), ohne Schatten in Panels; Beschriftung gedämpft links, Wert rechts
  bündig in Textfarbe oder Zustandsfarbe; Zustände als kleine farbige Plakette (an = grün mit dunkler Schrift `0xFF14171D`).
- Vorlage im Projekt: `client/ShipHud.java` (Panel, Kopfzeile mit Plakette, Zeilen, Balken).
- 26.3-GUI-API: Skill `client-render-263` (`GuiGraphicsExtractor.fill/text`, GUI-Ebenen über `RegisterGuiLayersEvent`).

## Lebewesen (Mars-Kreaturen, Teil 13c)

- Mobs sind nicht im Metallplatten-Stil, sondern gemalt: in `tools/textures.py` `mobs()` für Namen in `MARS_MOBS`
  je Seite ein Verlauf hell (oben) → Grundfarbe → dunkel (unten), helle Oberkante, dunkle Kontur an den Seitenkanten und
  als Bodenschatten, Oberseite heller, wenig Korn (`_mix`). Weitere Mobs in diesen Stil: Namen in `MARS_MOBS` aufnehmen.
- Leuchtende Akzente (Augen, Kiemen, Schlund, Herz) mit `glow(x, y, c)` – landet zugleich in `<id>_glowmask.png`.
- Animationen als Kurven statt Hand-Keyframes: `_anim(länge, {bone: {kanal: lambda t: [x, y, z]}})`, Hilfen `_s`
  (Welle), `_b` (Atemzug 0..1..0), `_bump` (seltene Leerlauf-Geste), `_tripod` (sechs Beine). Versetzte Phasen für
  nachschwingende Teile (Schwanz, Segmente, Tentakel).
