# Entwurf: Verlassene Eisstation (Merkur, Polkrater)

Status: **gebaut** (Teil 13k, 11.12.2026), **freigegeben** (Nutzer, 11.12.2026: Frage 1 A – mehrere, Frage 2 B – Glutgräber-Spawner). Idee aus dem Steckbrief `merkur.md`, Zeile „Bauwerke“.

Eine Bergbaustation, die das Eis in einem Polkrater abbaute und verlassen wurde. Sie ist der Ort, an dem man auf dem
Merkur **tanken und überleben** lernt: Eis → Wasser, ein dichter Raum mit Sauerstofferzeuger, Schatten vor der Sonne.
Wie der Frachter auf Phobos ein Spieler-Build, nicht realistisch: gebrochen, schief, nur eine Stelle leuchtet noch.

## Lage

- Nur im Biom `mercury_polar` (|z| > 11.000), am Rand eines Polkraters, halb in die Kraterwand gebaut, mit einem
  Förderarm hinunter auf den Eisboden. Struktur mit einem Bauteil (wie `FreighterWreck`), `random_spread`, selten:
  etwa **eine je 3.000 × 3.000 Blöcke** im Polgebiet (A) bzw. **eine feste Station** nahe x = 0 am Nordpol (B).
- Reichweite ≤ 40 Blöcke vom Mittelpunkt (ein Bauteil, keine 8-Chunk-Grenze nötig).

## Gestalt (≈ 30 × 14 × 24 Blöcke)

1. **Wohnmodul** in der Kraterwand: Röhre aus `spacers:machine_casing` mit Betonkanten, Luftschleuse aus zwei
   Eisentüren mit Knopf. Innen dicht (Luft bleibt, wenn man den Erzeuger mit Strom füttert): Betten, Kiste
   (Vorräte), ein toter Sauerstofferzeuger (ohne Strom), Fenster zur Kraterseite.
2. **Bohrturm** auf dem Kraterrand, schief geknickt (Eisengitter, Ketten), Solarflügel daneben, einer abgebrochen.
3. **Förderarm** schräg hinunter zum Eis: Schiene/Gitter, am Ende ein angebohrtes Eisfeld mit freigelegtem Polareis
   und einer zweiten Kiste (Werkzeug).
4. **Das eine Licht:** im Wohnmodul glimmt eine Seelaterne über dem Funkpult; sonst alles tot.
- Drei Lagen je nach Seed: Modul links/rechts vom Bohrturm, Förderarm in 8 Richtungen zum Kraterboden.

## Gestaltung nach Bauregeln (Nachtrag 11.12.2026, Nutzerwunsch „schön bauen“)

Nach gängigen Minecraft-Bauregeln ([Grian/Mojang: Mega-Builds](https://www.minecraft.net/en-us/article/how-do-mega-builds),
[Craftdex: Architektur von Builds](https://craftdex.net/ru/articles/the-architecture-of-builds),
[Sportskeeda: Tiefe](https://sportskeeda.com/minecraft/4-best-ways-add-depth-minecraft-build)): erst die Silhouette (kein
Kasten), Palette aus wenigen Blöcken mit Varianten, Tiefe durch vorstehende Teile, große Flächen unterbrechen.
- **Palette:** Maschinengehäuse (Fläche), poliertes Tiefenschiefer mit Treppen, Stufen und Mauern (Rahmen), gelber
  Beton (nur um die Schleuse), Eisen (Gitter, Kette), Glas.
- **Silhouette:** Modul als achteckige Röhre (Längskanten mit Treppen abgeschrägt), drei vorstehende Rahmenrippen an
  Stirnseiten und Mitte, auf Mauerbeinen statt auf einem Sockel.
- **Tiefe und Unterbrechung:** dunkles Sockelband, Fensterband, Stirnseiten als Gehäuse-Paneel im Rippenrahmen;
  Schleuse gelb eingefasst unter einem Vordach auf Pfosten; Förderarm mit drei Rahmenbögen.
- **Dach in Ebenen:** eine Reihe echter Solarpanele des Mods (`spacers:solar_panel`, einige nur noch als nackter
  Mast), Lüftungskasten, Antennenmast. (Vorher blaues Glas als Solarflügel: war nicht erkennbar, Nutzer.)
- **Fenster:** dünne Fensterbank (obere Stufe) und Vordach (untere Stufe) aus Tiefenschiefer.
- **Verlassen:** Merkurstaub an den Modulwänden verweht; daneben ein kleines Solarfeld, ein Mast abgebrochen.
- **Innen:** grauer Teppichläufer, gestapelte Fässer neben dem Erzeuger.
- **Größe lesbar:** Fässer am Eisfeld und am Fuß des Moduls, Turmbeine aus Mauern.

## Beute (nur vorhandene Items)

- Vorräte: Sauerstoffkerzen, Sauerstoffflasche, Brot/Konserven (Vanilla), Treibstoffeimer (selten).
- Werkzeug: Eisen-/Diamantspitzhacke (beschädigt), Graphit, Kohlefaser (selten), Kupfer, Redstone.

## Frage 1 – Häufigkeit

- (A, empfohlen) Mehrere: etwa eine je 3.000 × 3.000 Blöcke Polgebiet, so findet man eine, wo man landet.
- (B) Genau eine, nahe x = 0 am Nordpol (per `/locate` auffindbar), als festes Ziel.

## Frage 2 – Bewohner

- (A, empfohlen) Keine eigenen Gegner; die Merkur-Kreaturen spawnen nachts ohnehin in der Gegend.
- (B) Ein Spawner mit Glutgräbern im Förderschacht (die haben die Station „übernommen“).

## Technik

- Structure + Bauteil wie `world/FreighterWreck`, Form als Funktion `(dx, dy, dz) → Block` (`…Layout`, reine
  Rechnung, JUnit: genau 2 Kisten, Luftschleuse vorhanden, Wohnmodul dicht bis auf die Tür, alles ≤ 40 Blöcke).
- Beutetabellen `chests/ice_station_supplies`, `chests/ice_station_tools`.
- Bau danach als Sonnet-Auftrag (Aufwand hoch).
