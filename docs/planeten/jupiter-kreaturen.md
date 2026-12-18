# Entwurf: Kreaturen auf dem Jupiter (Teil 13z)

Status: **freigegeben** (Nutzer, 18.12.2026): **alle acht Arten**, Boss **B (Sturmleviathan)**, Teilung wie
vorgeschlagen. Grundlage: Steckbrief [jupiter.md](jupiter.md) (Abschnitt „Später“:
Sinker, Floater, Hunter, Scavenger nach Sagan und Salpeter 1976; Entscheidung 5A: Floater als friedlicher Riese, auf
dem man stehen kann) und [jupiter-bauwerke.md](jupiter-bauwerke.md) (3C: Gegner für die Raffinerie).

Gebaut wie die Kreaturen von Mars, Phobos, Merkur und Venus (Skill `spacers-creatures`): GeckoLib-Modell, gemalte
Textur in gleicher Auflösung, Leuchten und Partikel, Kopf folgt dem Spieler, versetzte Bewegungen, seltene
Leerlauf-Gesten. Beute nur aus vorhandenen Items (Wasserstoff, Wasserstoffeimer, Helium-3, Ammoniak, Kupfer, Redstone,
Titan, Kohlefaser …).

## Wo sie leben

Jupiter hat keinen Boden: **alle Wesen fliegen oder treiben**, der Wind der Bänder schiebt sie mit (wie Schiffe). Sie
leben je in ihrer Schicht (Dunst, Ammoniakwolken, braune Wolken, Wasserwolken, Druckgrenze) und an den Bauwerken.
Vanillas Spawner findet ohne Boden keinen Platz, deshalb ein **eigener Spawner um die Spieler** (wie
`VenusMob.tickJellies`): je Schicht die passenden Arten, Dichte begrenzt; Gegner nachts häufiger, am Tag selten
(`DungeonMob.rareByDay`). Man trifft sie also im Nebel rund ums Schiff, nie in leeren Gegenden ohne Spieler.

**Gefahr Absturz:** Wer vom Schiff fällt, stirbt. Gegner stoßen deshalb nur schwach zurück (kein Wegschleudern); sie
schaden lieber dem Schiff oder dem Anzug.

## Kandidaten

| Kreatur | Lebensraum | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|
| **Floater** (friedlich, Riese) | Ammoniak- und braune Wolken, y 350–700 | Riesige Gasblase (≈ 12 × 7 × 12) mit Segelflossen und hängenden Fangfäden, treibt langsam mit dem Wind, frisst Sinklinge. **Auf dem Rücken kann man stehen** (der einzige „Boden“ des Jupiters, Rast ohne Schiff). Nutzen: mit leerem Eimer an den Gaskammern **anzapfen → Wasserstoffeimer** (alle 5 min, aufsteigende Blasen zeigen: bereit). Wird er getroffen, sinkt er langsam ab | 200 Leben, wehrt sich nicht | Wasserstoffeimer, Ammoniak |
| **Sinkling** (friedlich, klein) | alle Wolken, Schwärme zu 6–10 | Fingergroße, schwach leuchtende Schwebkugeln, die langsam sinken und mit einem Ruck wieder steigen. Kulisse und Futter der Floater: Wo Sinklinge sind, ist ein Floater nicht weit | 2 Leben | Ammoniak (selten) |
| **Wolkenjäger** (Hunter) | Ammoniak- und braune Wolken, Gruppen zu 2–3 | Schlanker Raubflieger mit Rückstoßdüse wie ein Tintenfisch. Kreist außer Sicht im Nebel (nur leuchtende Augen), **stößt aus dem Nebel herab**, beißt und taucht wieder ab. Jagt auch Floater (man kann sie verteidigen) | 24 Leben, 5 Schaden | Ammoniak, Kohlefaser (selten) |
| **Tiefenfresser** (Scavenger) | Druckgrenze und Wasserwolken, y 80–200, um die versunkene Sonde | Gepanzerter Aasfresser aus der heißen Tiefe, hitzefest. **Frisst am Schiff:** hängt sich an die Hülle und beißt Außenblöcke heraus; mit jedem Bissen wachsen Panzerplatten (Stufen wie der Graphitfresser). Flieht verletzt unter die Druckgrenze, wohin man nicht folgen kann | 30 Leben, 4 Schaden | Titan, Kohlefaser, gefressene Blöcke |
| **Blitzaal** | Wasserwolken, y 120–250, am Blitzkraftwerk | Langer, gegliederter Aal, der in Gewitterwolken schwimmt. **Lädt sich an Blitzen auf** (Körper leuchtet, Funken), entlädt dann einen Schlag auf Spieler und Wesen in 4 Blöcken (Schaden, kurz Langsamkeit). Ungeladen schwach. Leert Schiffsakkus, an denen er sich reibt | 20 Leben, 3 / geladen 8 Schaden | Kupfer, Redstone |
| **Eisschwärmer** | Ammoniakwolken, y 500–700, Schwärme zu 6–10 | Kleine Wesen aus Ammoniakeis mit Kristallflügeln. Umschwirren den Spieler und **frieren ihn ein** (Frost wie Pulverschnee, Bildrand vereist); zerspringen beim Tod zu Hagel. Einzeln harmlos, im Schwarm lästig | je 4 Leben, 1 Schaden + Frost | Ammoniak |
| **Gasegel** (Raffinerie, 3C) | in der Gasraffinerie im Roten Fleck | Aufgeblähte, durchscheinende Egel, die in den Tanks und Rohren nisten und **Wasserstoff saufen**. Kriechen über Deck und Ketten; brennt der Brenner, kommen sie heraus und greifen an. **Platzen beim Tod** mit einer kleinen Stichflamme (Feuer, keine Blockschäden) | 16 Leben, 3 Schaden, Stichflamme | Wasserstoff, Helium-3 (selten) |
| **Polarlichtgeist** | Dunst über den Polen, y 800–1.000, am Observatorium | Durchscheinendes, schleierartiges Wesen in den Farben des Polarlichts, nachts häufiger. Gleitet lautlos heran und **saugt Sauerstoff aus dem Anzug** (Flasche leert sich), springt bei Treffern ein Stück weiter | 20 Leben, 2 Schaden + Sauerstoff | Helium-3 (selten), Glowstone-Staub |

## Boss (zur Wahl)

- **A – Kein Boss** (wie Merkur).
- **B – Sturmleviathan im Großen Roten Fleck** (empfohlen, an einen echten Ort gebunden): Ein riesiger Jäger
  (≈ 30 Blöcke lang) zieht im Ring des Flecks seine Kreise. Rufbar an einem Altar auf dem Deck der Raffinerie mit
  Helium-3. Kampf um die Raffinerie herum: Phase 1 Sturzangriffe aufs Deck und Wolkenjäger-Brut; Phase 2 peitscht er
  den Wirbel auf (Wind stößt Spieler und Schiffe nach außen, man muss sich an den Ketten halten); Phase 3 Blitzatem und
  Hagel aus der Wolke, die er hinter sich herzieht. Beute: Trophäe, viel Helium-3, Erfolg.
- **C – Zyklonkrake am Tankerwrack:** In einem polaren Zyklon (13x) hält ein Krake das Tankerwrack mit seinen Armen in
  der Schwebe; rufbar am Wrack. Arme packen und ziehen, der Aufwind trägt Spieler hoch. Wrack liegt aber 13-mal in der
  Welt (ein Boss je Ort heißt hier: viele).

## Entschieden (Nutzer, 18.12.2026)

1. **Acht Arten:** Floater, Sinkling (friedlich), Wolkenjäger, Eisschwärmer, Tiefenfresser, Blitzaal, Gasegel,
   Polarlichtgeist.
2. **Boss:** B, Sturmleviathan im Großen Roten Fleck, rufbar mit Helium-3 am Altar auf der Raffinerie.
3. **Teilung:** 13z1 Floater, Sinkling, Wolkenjäger und der Spawner; 13z2 Tiefenfresser, Blitzaal,
   Eisschwärmer, Polarlichtgeist; 13z3 Gasegel in der Raffinerie; 13z4 Boss.

Quellen: [Sagan und Salpeter 1976 (NASA NTRS)](https://ntrs.nasa.gov/citations/19770038871).
