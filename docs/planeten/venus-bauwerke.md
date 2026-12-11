# Entwurf: Venus-Bauwerke (Teil 13r)

Status: **freigegeben** (Nutzer, 11.12.2026: Frage 1 A – unter der Decke, Frage 2 A – Stollennetz, Frage 3 A –
Säureläufer-Spawner, Frage 4 A – mehrere). Auswahl des Nutzers (11.12.2026): Wolkenstation, geschmolzene Landekapseln,
Schwefelmine am Vulkan; der Lavaröhren-Dungeon am Maat Mons entfällt (zu nah am Mond-Dungeon). Idee aus dem
Steckbrief `venus.md`, Zeile „Bauwerke“.

Eine frühere Expedition hat die Venus erkundet und ausgebeutet: erst Sonden, die beim Landen halb geschmolzen sind,
dann eine Mine am Vulkan, zuletzt eine schwebende Station unter den Wolken. Alles ist verlassen. Die Bauwerke sind
Spieler-Builds wie Eisstation und Frachter, gebaut nach „Schön bauen“ (Skill `spacers-structures`): keine Kästen,
Palette aus wenigen Blöcken, Tiefe, nur ein Licht.

## 1. Geschmolzene Landekapseln (klein, häufig)

Vorbild: die Venera-Sonden (Kugel mit Landering, Fallschirm, abgesprengter Hitzeschild).
- **Lage:** Ebenen, Lavaströme, Dünen, Coronae; Struktur mit einem Bauteil, etwa **eine je 800 × 800 Blöcke**, damit
  man nach der Landung eine in Reichweite findet. Alles ≤ 24 Blöcke vom Mittelpunkt.
- **Gestalt (≈ 7 × 8 × 7):** Kugelrumpf aus gewachstem, angelaufenem Kupfer (färbt sich nicht weiter), Landering aus
  poliertem Tiefenschiefer, oben ein Antennenteller; die Unterseite ist in den Basalt eingesunken, an einer Seite
  zu Magma und Venusbasalt zerlaufen. **Heckschild** (Hitzeschild-Kacheln) 10–20 Blöcke entfernt im Boden, der
  **Fallschirm** liegt als weiße Woll-/Teppichbahn in Windrichtung über dem Boden.
- **Abwechslung:** aufrecht, gekippt oder auf der Seite; Heckschild und Fallschirm in 8 Richtungen.
- **Das eine Licht:** eine Seelaterne an der Luke.
- **Beute** (Kiste im Rumpf, `chests/venus_probe`): Tellur 2–5, Schwefel, Sauerstoffkerzen, Hitzeschild-Kacheln,
  Kupfer, Redstone; selten Hochleistungs-Solarpanel.

## 2. Schwefelmine am Vulkan (mittel, selten)

- **Lage:** Flanke eines Schildvulkans (Biom `venus_volcano`) oder Schwefelfelder (`venus_sulfur`), am Hang wie die
  Eisstation (steilster Anstieg im Raster). Etwa **eine je 3.000 × 3.000 Blöcke**.
- **Über Tage:** schiefer **Förderturm** (Eisengitter, Ketten, Seilscheibe), **Maschinenhaus** (achteckig, auf
  Mauerbeinen, dicht mit Schleuse wie die Eisstation, toter Sauerstofferzeuger), Förderband als Schienenstrang mit
  Loren zum Stolleneingang; Schwefelhalden (Schwefelkruste) und Fässer machen die Größe lesbar.
- **Unter Tage:** Stollen aus Venusziegeln mit Holz-/Eisenstützen alle 5 Blöcke, Schienen, ein paar Loren mit Kisten
  (Vanilla-Kistenlore). Kammern mit freigelegter Schwefelkruste und Tellur-Erz. In der hintersten Kammer ein
  **Säuregeysir** (vorhandener Schlot), um den Säureläufer leben.
- **Beute** (`chests/venus_mine`): Schwefel, Tellur, Schwefelsäure, Schießpulver, TNT (selten), beschädigte
  Eisen-/Diamantspitzhacke, Schienen.

## 3. Wolkenstation (groß, selten)

Vorbild: die NASA-Idee HAVOC (bemannte Luftschiffe in der Venusatmosphäre).
- **Problem:** Die Wolkendecke liegt bei y 400–750, über der Bauhöhe (320); dort kann kein Block stehen. Siehe Frage 1.
- **Gestalt (≈ 40 × 30 × 40):** drei bis vier große **Traggasballons** (Kugeln aus weißem und hellgrauem Beton mit
  Gurten aus Ketten), darunter eine Plattform mit Laborröhre (Maschinengehäuse, achteckig wie die Eisstation, dicht
  mit Schleuse), Landefeld für ein kleines Schiff mit gelbem Rand, Solarflügel aus echten Hochleistungs-Solarpanelen,
  Sammeltrichter für Schwefelsäure (Kessel, Trichter). Ein Ballon ist geplatzt: Hülle hängt schlaff herab, die
  Plattform hängt schief.
- **Ankerseil:** eine lange Kette von der Plattform bis zum Boden zu einem kleinen Anker mit Winde. So findet man die
  Station vom Boden aus: dem Seil nach oben folgen (mit dem Schiff).
- **Beute** (`chests/cloud_station`): Schwefelsäure, Tellur, Hochleistungs-Solarpanel, Sauerstoffflasche,
  Kerosineimer, Kohlefaser.
- **Wolkenquallen** treiben bisher nur in der Decke (y 400–750); um die Station sollen auch welche treiben.

## Frage 1 – Höhe der Wolkenstation

- (A, empfohlen) **Unter der Decke, y ≈ 280–315**, als normales Bauwerk aus Blöcken, mit Ankerseil zum Boden. Die
  Wolkenquallen bekommen zusätzlich ein paar Spawns um die Station. Wer aus den Wolken herabsinkt, sieht sie im Nebel.
- (B) **In der Decke, y ≈ 450–600**, als festes Schiff aus dem Schiffssystem (die Werft kann Blöcke über 320 zeigen):
  echt „in den Wolken“, aber deutlich mehr Arbeit, und die Station wäre ein Schiff, das man zerlegen und fliegen
  könnte.

## Frage 2 – Größe der Mine

- (A, empfohlen) **Stollennetz** wie der Mond-Dungeon, kleiner (≈ 80 Blöcke): Abzweigungen, Sackgassen, 3–5 Kammern,
  eine mit dem Geysir am Ende.
- (B) Nur Förderturm, Maschinenhaus und ein gerader Stollen mit zwei Kammern.

## Frage 3 – Gegner in der Mine

- (A, empfohlen) **Säureläufer-Spawner** in zwei Kammern, dazu die freien Säureläufer am Geysir.
- (B) Keine Spawner, nur die Säureläufer am Geysir.

## Frage 4 – Häufigkeit der Wolkenstation

- (A, empfohlen) Mehrere: eine je 5.000 × 5.000 Blöcke.
- (B) Genau eine, nahe x = 0 über den Ebenen, per `/locate` auffindbar.

## Teilung (Vorschlag)

- **13r** Landekapseln (klein, zum Einarbeiten in die Palette), **13s** Schwefelmine, **13t** Wolkenstation; je
  eigene Session, je mit Bildern von drei Seiten an den Nutzer.

## Technik

- Je Bauwerk Struktur mit einem Bauteil wie `world/IceStation`/`FreighterWreck`, Form als reine Rechnung
  (`…Layout`, JUnit: Kisten vorhanden, Schleusen dicht, Reichweite); Mine mit Netz wie `LavaTubeLayout`.
- Nur vorhandene Blöcke und Items, keine neuen Gegner.
