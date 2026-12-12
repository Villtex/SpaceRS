---
name: spacers-style
description: "Texturen, GUI, HUD im „Modern“-Stil zeichnen (tools/textures.py); Maschinenstil für große GeckoLib-Maschinen, tools/model_preview.py."
---

# Stil: „Modern“ von SQ-Nuclear (Nutzerwunsch 04.12.2026)

Gilt für alle Texturen und GUIs von SpaceRS. Vorlage: `villtex/sq-nuclear-263` (lesend mit `add_repo`), Texturen
`src/main/resources/assets/*/textures/block/*_sqc*.png`, GUI `machine/client/TermKit.java` (Zweig `modern`).

## Texturen (32×32, flach, kaum Rauschen)

**Nutzerwunsch 04.12.2026: alle Texturen 32×32** (doppelte Vanilla-Auflösung; Fließtextur 64×64; Modell-UVs bleiben
0–16). Rüstung: Textur doppelt (128×128) bei `texture_width` 64 im Geo-Modell, Box-UV in 64er-Einheiten, gezeichnet ×2.
Koordinaten in `tools/textures.py` im 32er-Raster (`S = 32`); `panel()` hat Kante, Fuge und Nieten an den Ecken.

Generator: `python3 tools/textures.py` (Pillow), schreibt nach `src/main/resources/assets/spacers/textures/`.
Neue Textur = neue Funktion dort, mit `Tex().panel()` beginnen, dann Details mit `rect`/`px`. Nur eine Funktion
erzeugen (aus dem Repo-Wurzelverzeichnis, `OUT` ist relativ): `python3 -c "import sys; sys.path.insert(0,'tools'); import textures; textures.<fn>()"`.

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
- Vorlage im Projekt: `client/ShipHud.java` (Panel, Kopfzeile mit Plakette, Zeilen, Balken); für Maschinenfenster
  `client/ModernGui.java` (`panel`, `well` für Slots, `gauge` stehende Füllanzeige, `bar`), Beispiel `ElectrolyzerScreen`.
- 26.3-GUI-API: Skill `client-render-263` (`GuiGraphicsExtractor.fill/text`, GUI-Ebenen über `RegisterGuiLayersEvent`).

## Große Maschinen als GeckoLib-Modell (Nutzerwunsch 06.12.2026)

**Verbindlich für alle Maschinen mit eigenem Modell** (Nutzer: „Merke dir diesen Style für Maschinen“): neue und
überarbeitete Maschinen sehen aus wie Pumpe und Raffinerie. Einfache Ein-Block-Maschinen behalten die 32×32-Platten
von oben, in denselben Farben.

Abgeleitet aus SQ-Nuclear (`geckolib/models/oil_derrick`, `distillation_column`, `coal_generator`) und Immersive
Engineering (`refinery.obj`, `diesel_generator.obj`), nichts davon kopiert. Vorbild: Pumpe und Raffinerie in
`tools/textures.py` (`MOBS["pumpjack"]`, `MOBS["refinery"]`, Namen in `MACHINES` → saubere Platten statt Körnung).

- **Körper** dunkles Stahlgrau `GUN` (`3d434b`/`5a616b`/`2a2e34`), glatte Platten: dunkle Kontur, helle Oberkante,
  je Block eine Plattenfuge, Nieten in den Ecken. Kein Rauschen.
- **Gelb `YELLOW`** nur für bewegte Teile, Geländer und Warnkanten (Streifen `stripes`); **Stahl `STEEL`/`CHROME`**
  für Rohre, Stangen, Lager; **Kupfer** für Flansche; Rot für Gegengewichte und Ventile.
- **Rundes** als gestuftes Kreuz aus 2–3 Kästen (`_round(axis, centre, w, start, length, cols)`), keine gedrehten
  Kästen; Rohre mit Flanschen (`_pipe`), Bühnen aus Gitterrost (`grate`) mit Geländer (`_railing`), Leitern (`ladder`,
  durchsichtig: GeckoLib zeichnet `entityCutout`).
- **Leuchten** nur Bildschirme (grüne Textzeilen), LEDs, Feuer und Flammen (Glowmask). Anschlüsse vorn als farbiger
  Ring (Energie rot, Öl braun, Kerosin gelb), auch auf der Rückseite gemalt.
- **Bewegte Gelenke** ausrechnen statt schätzen: Pumpe als Viergelenk (`_pumpjack_linkage`, Balken, Pleuel und Kurbel
  aus einem Kurbelwinkel), sonst schweben Teile in der Luft.
- **Durchsichtiges** (Wasser hinter Glas): Pixel mit Alpha (`rgb("rrggbbaa")`, Detail `water`) und im Renderer
  `getRenderType` → `RenderTypes.entityTranslucent`; Füllhöhe per Knochen-Skalierung aus einem DataTicket
  (`client/ElectrolyzerRenderer`, Pivot am Boden, Kinder wie Blasen skalieren mit).
- **Ansehen ohne Client:** `python3 tools/model_preview.py <geo.json|obj> <textur.png> out.png [--bones beam=-11,0,0 …]`
  zeichnet vier Ansichten (von vorn links, vorn rechts, hinten); mit `--bones` eine Pose der Animation. Danach einmal
  im Testclient (Skill `headless-client`) mit Bildserie.

## Ein-Block-Teile als Blockmodell (Schiffsblöcke, Teil 15b)

Was auf Schiffen liegt (Triebwerk, Tank, Kabel), ist ein JSON-Blockmodell mit Elementen (Teil des Schiffs-Meshes,
Sodium-freundlich), erzeugt in `tools/textures.py` `ship_blocks()` mit `_elements`, `_cross` (rund als gestuftes
Kreuz), `_plate`, `_stripes`, `_titanium`. Nur Bewegtes kommt in GeckoLib (Sprungantrieb: Ringe; Steuerstand:
Kugel im Kardanring), der feste Teil bleibt Blockmodell, der Block bekommt `noOcclusion()`.
- Leuchten je Element: `"light_emission": 15` (gibt es in 26.3); schräg: klassisch `rotation {origin, axis, angle}`
  mit 22,5°-Schritten.
- Vorschau ohne Client: `python3 tools/model_preview.py assets/.../models/block/<x>.json - out.png
  [--with <weiteres Blockmodell> …]` (Vanilla-Auto-UV; `--with` z. B. Kabelarme zum Kern); GeckoLib-Teil getrennt.

## Lebewesen

Mobs werden nicht im Metallplatten-Stil gemalt: Wünsche und Vorgehen im Skill `spacers-creatures`.
