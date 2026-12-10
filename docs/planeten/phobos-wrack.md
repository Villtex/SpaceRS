# Entwurf: Gestrandeter Frachter (ersetzt das Sondenwrack)

Status: **Entwurf, nicht freigegeben** (10.12.2026). Ersetzt `spacers:probe_wreck` auf Phobos und Deimos.
Quellen der Gestaltung: Minecraft-Builds (Planet Minecraft „Crashed spaceship“, Greebling-Tutorial, Superstruktur-Tutorial,
minecraft.how-Wrackanleitung, Vanilla-Schiffswracks) – bewusst **nicht realistisch**, sondern wie ein Spieler-Build.

## Was die Builds gemeinsam haben (Regeln für unser Wrack)
- **Neigung 20–30°**, nie waagerecht: Bug im Boden, Heck ragt schräg hoch. Nie ein sauberes Rechteck.
- **Unsymmetrisch gebrochen:** ganze Abschnitte fehlen, Ränder zackig, Spanten (Eisengitter/Ketten) liegen frei.
- **Vanilla-Schiffswrack als Vorbild:** drei Lagen je nach Seed (aufrecht, auf der Seite, auf dem Kopf).
- **Paneele:** dunklerer Block als Kante der hellen Hülle, Überhänge, Etagen unterschiedlich groß, ein Block nur für Akzente.
- **Licht:** Seelaternen/Glut nur an *einer* noch glühenden Stelle (Triebwerk oder Kabine), der Rest tot; das fällt auf.
- **Trümmerspur** vor dem Einschlag und ein Krater mit verbranntem Rand; Größe lesbar machen durch Einzelteile daneben.

## Gestalt (ein Frachter, ≈ 28 × 11 × 10 Blöcke, in drei Teilen)
1. **Bug mit Kanzel** im Krater: Hülle aus `spacers:machine_casing` mit Kanten aus grauem Beton, Kanzelglas
   (`minecraft:glass`, zerbrochen), Kiste 1 (Kapitän, bessere Beute).
2. **Mittelteil aufgerissen:** Rumpf nur zur Hälfte, Spanten aus `iron_bars` und `chain`, Laderaum mit Kiste 2, lose
   Fracht (Fässer = `minecraft:barrel`), Falltüren als Hüllenfetzen.
3. **Heck 8–12 Blöcke abgesetzt**, schräg nach oben: zwei Triebwerksglocken (`blast_furnace`/Kessel mit Gitter), eine
   glimmt (`shroomlight`), ein Leitwerk ragt senkrecht, ein Solarflügel (`minecraft:blue_stained_glass`-Art, 26.3:
   `Blocks.STAINED_GLASS.blue()`) liegt flach daneben.
- Krater 14 Blöcke breit, Rand `minecraft:blackstone`/`basalt` (verbrannt), Phobos-Staub aufgeworfen.
- Schleifspur 20–30 Blöcke lang mit Einzelteilen (Tank, Antennenschüssel, Gitter).
- Vier Seeds: Lage (aufrecht / Seite / Kopf) × Spiegelung × Drehung in 8 Richtungen.

## Beute
Zwei Kisten, nur vorhandene Items: Kapitän (Titan, Sauerstoffflasche, Helium-3, Treibstoffeimer, selten), Laderaum
(Eisen, Kupfer, Redstone, Sauerstoffkerzen). Keine Kreaturen, keine neuen Items.

## Technik
- Ein Wrack ist ≈ 40 Blöcke lang, größer als ein Feature (3×3 Chunks): als **Structure** mit einem Bauteil wie
  `LavaTube` (Plan als reine Rechnung, Writer je Chunk), Reichweite ≤ 40 Blöcke. Seltenheit über `random_spread`.
- Form als Funktion `(dx, dy, dz) → Block` im Wrack-Koordinatensystem, gedreht/gespiegelt/geneigt; so bleibt sie über
  Chunkgrenzen nahtlos (wie `MonolithFeature.inside`). JUnit: Anzahl Blöcke, Kisten genau 2, alles innerhalb der Reichweite.
- Aufgaben danach als Sonnet-Auftrag (Aufwand hoch).
