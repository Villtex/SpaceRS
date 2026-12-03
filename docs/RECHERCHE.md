# Recherche: Weltraum- und Schiffsbau-Mods

Stand: 03.12.2026. Modrinth und CurseForge waren aus der Cloud-Umgebung nicht direkt lesbar; Angaben stammen aus
Websuche, GitHub-Quellen (README, Lizenz, Code) und Mod-Seiten-Auszügen. Versionen vor Nutzung erneut prüfen.

## Was es für 26.3 gibt – und was nicht

| Mod / Bibliothek | 26.3? | Bemerkung |
|---|---|---|
| Create | nein (offiziell) | nur inoffizielle Ports (z. B. „Create: Adapted“, Create-Fly-Port) |
| Create Aeronautics / Simulated / Offroad | nein | 1.21.1 NeoForge, braucht Sable |
| Sable | nein | 1.21.1 (2.0.6), PolyForm Shield (Konkurrenzverbot) |
| Valkyrien Skies 2 | nein | inoffizielle Ports bis 26.2 / 26.1.2; LGPL-3.0 |
| Veil (Render-Bibliothek) | nein | 1.21.1 |
| Ad Astra | nein | inoffiziell „Ad Astra: Adapted“ für 26.2 |
| **Nerospace** | **ja** | eigenständig, Raketen in Stufen, Startrampe 3×3, Orbitalstation, Terraforming |
| **NTM NEXT: Space** | **ja** | Port von NTM: Space, zehn KSP-artige Planeten/Monde, Raketen, Orbitalstationen |
| GeckoLib | ja | 5.5.7 |
| JEI, Jade, CC:Tweaked, TerraBlender, Sodium, Distant Horizons | ja | siehe SQ-Nuclear-263 / HeroMC `gradle.properties` |

Gegengeprüft per Modrinth-API (03.12.2026, Loader NeoForge, Version 26.3): **keine** Version von Sable,
Valkyrien Skies, Create, Create Aeronautics, Veil, Pehkui. Vorhanden: GeckoLib 5.5.7, JEI 31.24.0.132, Jade 26.3.5,
CC:Tweaked 1.122.0, TerraBlender 26.3.0.0.9, Sodium mc26.3-0.9.4-beta.2, Distant Horizons 3.3.4-26.3, Nerospace
1.6.0. Neueste NeoForge: 26.3.0.119.

→ Es gibt auf 26.3 keinen Mod mit frei gebauten, fliegenden Blockschiffen. Wir brauchen ein eigenes Schiffssystem.

## Schiffe aus Blöcken (Technik-Vorbilder)

**Sable** (ryanhcode, Basis von Create Aeronautics) – „Sub-Levels“: normale Chunks, Entities und Block-Entities mit
eigener, dynamischer Lage in der Welt. Physik mit **Rapier** (Rust, native Bibliothek), eigener Renderer (Veil).
Selbst als „incredibly intrusive“ beschrieben (viele Mixins, Kompatibilitätsprobleme). Lizenz **PolyForm Shield 1.0.0**:
Ändern/Verteilen erlaubt, aber nicht für ein konkurrierendes Produkt → **keinen Code übernehmen**, nur Ideen.
Wiki: Block-Physik-Eigenschaften und Dimensions-Physikdaten als Daten. Erweiterung „Dimensional Sable“ teleportiert
Sub-Levels zwischen Dimensionen (Befehl `/sable dimension_set`).

**Valkyrien Skies 2** – Werft-Ansatz (Schiffsblöcke in reservierten Chunks, Lage + Transformation), versionsabhängiger
Teil im Mod (LGPL-3.0), versionsunabhängiger Teil in `vs-core`. Bibliothek, Spielinhalt kommt über Addons (Eureka,
Clockwork, …). Inoffizielle 26.x-Ports zeigen: 26.2 hat das Level-Extrahieren in `LevelExtractor` verschoben – genau die
Stelle, an der ein Schiffs-Renderer andockt.

**Starflight Innovation** (nanorover59, Fabric 1.21.1, **MIT**, Code im Scratchpad gelesen) – Kontraption-Ansatz:
`MovingCraftEntity` sammelt Blöcke per Flood-Fill ein (`captureBlocks`, `removeBlocksFromWorld`), hält Masse, Volumen und
Trägheitstensor, rechnet Kräfte an Positionen (`forceAtPosition`) und Drehmomente, Quaternion-Lage, nimmt Passagiere
mit (`pickUpEntities`), wechselt Dimension mit Ankunftsposition und setzt die Blöcke beim Landen zurück
(`releaseBlocks`). Raketen: Steuerblock, Tanks aus Hohlstrukturen mit Ventil, Triebwerke (Schub, ISP), Delta-v,
Masse pauschal 50 kg/m³, Reaktionsräder, RCS, kardanische Triebwerke, Atmosphärengenerator mit Flood-Fill,
Solarleistung ~ 1/r². Reisen zwischen Planeten über ein Reise-Menü („Planetarium“) → genau das wollen wir vermeiden.
Gut als **Referenz für Starrkörper-Mathematik** (MIT erlaubt Übernahme mit Lizenzhinweis).

**Create-Kontraptionen / Archimedes' Ships** – Blöcke werden zur Entity, beim Anhalten wieder Blöcke. Bewährt, aber
Innenleben „tot“ während der Bewegung.

## Weltraum ohne Auswahlmenü (Ideen-Vorbilder)

| Mod | Wie man reist | Was wir mitnehmen |
|---|---|---|
| **VS Genesis** (VS2-Addon) | Schiff fliegt auf y = 2048 (ältere Version 4096) → Schiff + Spieler in den Weltraum; Planeten im All anfliegen → deren Dimension. Pehkui verkleinert den Raum, damit Schiffe schneller wirken. Planeten per Datapack, mit Dimensionen beliebiger Mods verknüpfbar | Höhengrenze, Einflug = Landung, datapack-Planeten, Verknüpfung mit fremden Dimensionen |
| **Dataplanets** (Genesis-Addon) | unendlich viele prozedurale Planeten und Systeme | prozedurale Systeme fürs Endgame |
| **Starlance** | verbindet VS-Schiffe mit Cosmic Horizons / Ad Astra; Schub + optionaler Luftwiderstands-Block | Luftwiderstand als Block-Eigenschaft |
| **Create Universal** (Aeronautics-Addon) | Sonnensystem in voller Größe, Weltraum ab ca. Y 15.000; Sonne, acht Planeten, große Monde; Mond/Mars mit NASA-Höhendaten; Wiedereintrittshitze, Atmosphären je Welt, Autopilot über Create Propulsion | Wiedereintritt, Atmosphäre je Welt, echte Höhendaten als Option |
| **Star Wars Worlds** (Aeronautics-Addon) | Weltraum ab Y 300 in der Overworld; im All schwerelos, dünne Luft: Propeller schwach, Triebwerke wirken; Planeten durch Hineinfliegen erreichen (Ankunft mit Slow Falling) | Antriebsarten wirken je nach Luftdichte unterschiedlich |
| **NextSpace** (Aeronautics-Addon, Alpha) | Planeten, Satelliten, Mond, „Zyron-7“; Umlaufbahnen und Rotation konfigurierbar; JourneyMap optional | Kartenintegration |
| **Far Skies** (Create, 1.21.1) | Mond: Vakuum, eisige Nächte, geringe Schwerkraft, abgedichtete Basen, EVA-Anzüge | Tag-Nacht-Temperatur |
| **Create Cosmonautics / Warp Drive** | Raketentriebwerke, Bahnmechanik; Warp über Dimensional Sable | Warp als Endgame |
| **Create: AeroStar / Northstar-Aeronautics-Compat** | „Dimensional Drive“ bringt Schiffe zu Northstar-Planeten, Raumstationen | Stationen |
| **Valkyrien Space War** (Forge 1.20.1) | Reisen zwischen Planeten, Monden, Asteroidengürteln | Asteroidengürtel |
| **Cosmic Horizons** (1.20.1, Alpha) | eigenes Rendersystem: Planeten unabhängig von der Sichtweite sichtbar; „Space Nodules“ als Fahrzeuge | Planeten unabhängig von der Render-Distanz zeichnen |

## Klassische Weltraum-Mods (Inhalte, Fortschritt)

- **Advanced Rocketry** – Rakete aus Blöcken auf Startrampe, Montagemaschine scannt sie; jeder Block ändert Gewicht,
  Treibstoff, Schub. Leitcomputer mit Planeten-Chip, Tankstation per Linker. Raumstationen als eigene Dimension,
  per Warpkern (Dilithium) zwischen Planeten verschiebbar. Mehrstufen-Analyse experimentell.
- **Galacticraft** – Klassiker: Raumstationen, Anzüge, Sauerstoff-Versiegelung von Räumen.
- **Ad Astra** – Raketen in Stufen, Raumanzüge, Sauerstoffverteiler (bis 6.000 Blöcke, Anzeige der versorgten Blöcke),
  Schwerkraft-Normalisierer (lokale Schwerkraft), mehrere Sonnensysteme, eigene Planeten, Treibstoff je Rakete per Tag.
- **Northstar / Northstar Redux** (Create) – Stufen: Mond (T1), Mars (T2), Venus und Merkur (T3); Orbit-Dimensionen je
  Planet.
- **Stellaris** – Entdecken von Planeten, Monden, Galaxien; Raketen aus Komponenten mit Upgrades.
- **Futurepack** – eigene Raumschiffe entwerfen, zu anderen Planeten fliegen.
- **NTM: Space** – KSP-artige Planeten (Mun, Minmus, Duna, Eve, Laythe), eigene Raketentechnik.

## Folgerungen für SpaceRS

1. Eigenes Schiffssystem ist Pflicht (keine Bibliothek auf 26.3). Ansatz A oder B → `ENTWURF.md` Abschnitt 5.
2. Reisen wie VS Genesis / Star Wars Worlds: Höhengrenze nach oben, Einflug in die Atmosphäre nach unten.
   Zusätzlich: Landeort = angeflogener Punkt (Breite/Länge ↔ x/z).
3. Physik-Mathematik bei Starflight (MIT) abschauen; Sable-Code nicht anfassen.
4. Lebenserhaltung nach Galacticraft/Ad Astra (versiegelte Räume per Flood-Fill), Wiedereintritt nach Create Universal.
5. Planeten datengetrieben (VS Genesis, Starflight), Fortschritt in Stufen (Northstar, Ad Astra).

## Quellen

- Sable: https://github.com/ryanhcode/sable (README, LICENSE.md, Wiki)
- Valkyrien Skies 2: https://github.com/ValkyrienSkies/Valkyrien-Skies-2 · 26.2-Port: https://www.curseforge.com/minecraft/mc-mods/vs-unofficial-port · 26.1.2-Port: https://github.com/GeddyLifeson/diaithir-ports/pull/8
- Starflight Innovation: https://github.com/nanorover59/Starflight-Innovation (Wiki, LICENSE.txt, Quellcode)
- Create Aeronautics: https://www.curseforge.com/minecraft/mc-mods/create-aeronautics
- VS Genesis: https://modrinth.com/mod/vs-genesis · Starlance: https://modrinth.com/mod/starlance · Dataplanets: https://www.curseforge.com/minecraft/mc-mods/dataplanets
- Create Universal: https://www.curseforge.com/minecraft/mc-mods/create-universal
- Star Wars Worlds: https://www.curseforge.com/minecraft/mc-mods/star-wars-worlds
- NextSpace: https://www.curseforge.com/minecraft/mc-mods/nextspace
- Far Skies: https://www.curseforge.com/minecraft/mc-mods/create-far-skies · Create Cosmonautics: https://www.curseforge.com/minecraft/mc-mods/create-cosmonautics
- Dimensional Sable: https://modrinth.com/mod/Iq9c4mLa · Create: AeroStar: https://modrinth.com/mod/create-aerostar
- Valkyrien Space War: https://www.curseforge.com/minecraft/mc-mods/valkyrien-space-war
- Cosmic Horizons: https://cosmic-mod.github.io/
- Northstar Redux: https://www.curseforge.com/minecraft/mc-mods/northstar-redux
- Ad Astra: https://modrinth.com/mod/ad-astra/changelog
- Advanced Rocketry: https://www.curseforge.com/minecraft/mc-mods/advanced-rocketry-continuation
- Nerospace: https://github.com/Iwandes/nerospace · https://www.curseforge.com/minecraft/mc-mods/nerospace
- NTM NEXT: Space: https://www.curseforge.com/minecraft/mc-mods/ntm-next-space
- Create auf 26.3 (inoffiziell): https://github.com/umuwi/create-26.3-neoforge · https://modshift.app/mod/create
- Überblick: https://blog.curseforge.com/best-minecraft-space-mods/
- Jolt-JNI (MIT): https://stephengold.github.io/jolt-jni-docs/jolt-jni-en/English/overview.html · Rapier (Apache-2.0): https://github.com/dimforge/rapier
