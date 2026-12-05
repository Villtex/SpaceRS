# Entwurf: Mars-Kreaturen und Lavaröhren

Status: **freigegeben** (Nutzer, 05.12.2026; alle vier Feinde, Luftmolch, Boss im großen Vulkan, Spawnen im Dunkeln). Gebaut in Teil 13c (erledigt 05.12.2026). Ergänzt den Steckbrief [`mars.md`](mars.md) (Entscheidung C:
eigenes Höhlenleben mit mehreren Arten).

## Idee in einem Satz

Die Marsoberfläche ist tot und still; das Leben hat sich unter die Erde zurückgezogen, in die Vanilla-Höhlen, in die
Eishöhlen der Polkappen und vor allem in die alten **Lavaröhren unter den Grubenketten** der Vulkane. Wer Olivin will,
muss hinunter.

## Lebensräume

| Ort | Wo | Wer lebt dort (Vorschlag) |
|---|---|---|
| **Höhlen** | wenige flache Vanilla-Höhlen überall unter dem Mars | Rostkriecher, Staubweber |
| **Lavaröhren** | unter jeder Grubenkette der Vulkanflanken (je Vulkan 1–3 Ketten, je Kette ≈ 800–1.400 Blöcke lang) | Röhrenwurm, Staubweber, Luftmolch |
| **Eishöhlen** | in der Eiskuppel der Nordkappe (y ≈ 74–92, Tröge schneiden manche an) | Reifschweber |

Alle Arten erscheinen nur **ohne Himmel über sich** (unter der Erde, im Dunkeln wie Vanilla-Höhlenmonster); die
Oberfläche bleibt leer, auch nachts. Sie atmen die dünne Marsluft, frieren nicht und brauchen keinen Anzug.
Vanilla-Kreaturen spawnen auf dem Mars weiter nicht.

## Die Lavaröhren

Echtes Vorbild: die Grubenketten an Arsia und Pavonis Mons, eingestürzte Decken langer Lavaröhren („Skylights“).

```
 Flanke ─────╮   ╭────────────╮   ╭──────────────── Flanke (≈ 5 % geneigt)
  Schacht ►  │   │            │   │  ◄ nächster Schacht (alle ≈ 60 Blöcke, 70 % besetzt)
 ════════════╧═══╧════════════╧═══╧════════════════ Röhre, 7–11 breit, 6–9 hoch
      Schutthügel aus Marssand unter jedem Schacht, dazwischen dunkel
```

- Die Röhre folgt der Grubenkette den Hang hinunter in gleicher Tiefe unter der Flanke (≈ 30 Blöcke), leicht
  gewunden; ihr Boden liegt auf Höhe der Schachtböden. Jeder Schacht ist ein Ein- und Ausgang mit Licht.
- Wände aus **Marsgestein**, Boden aus Mars- und Basaltsand, keine flüssige Lava (der Mars ist erloschen).
  **Olivin-Erz** an den Röhrenwänden deutlich häufiger als im Vulkan sonst: der Grund, hinunterzugehen.
- Ab und zu Seitenkammern (Ausbuchtungen 15–20 Blöcke) und Verzweigungen, in denen sich Kreaturen sammeln.
- Technisch: Teil der Geländeberechnung (wie die Schächte, `MarsTerrain`, JUnit), keine Vanilla-Struktur; daher
  beliebig lang und ohne 8-Chunk-Grenze.

## Kreaturen (Vorschläge zur Auswahl)

Alle mit GeckoLib-Modell und eigenen Texturen im Stil von `spacers-style`, eigene KI aus Vanilla-Zielen.

### Feinde

| Kreatur | Wo | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|
| **Rostkriecher** | Höhlen | flacher, gepanzerter Käfer in Gruppen zu 2–4; frisst Hämatit (man sieht angefressene Erze) | 12 Leben, 3 Schaden; Panzer: Pfeile halber Schaden | Eisenklumpen, selten Roh-Hämatit |
| **Röhrenwurm** | Lavaröhren | dreigliedriger Wurm, lauert im Röhrenboden (nur Sandwölbung sichtbar), schießt hervor, packt und zieht den Spieler kurz mit; taucht nach dem Angriff wieder ab | 40 Leben, 6 Schaden | Olivin, Basalt |
| **Staubweber** | Höhlen, Lavaröhren | sechsbeiniger Lauerer an der Decke; spinnt **Staubnetze** (neuer Block, bremst wie Spinnennetz, zerfällt nach 1 min); lässt sich auf Spieler fallen | 18 Leben, 4 Schaden | Faden, selten Perchlorat |
| **Reifschweber** | Eishöhlen | quallenartiger Schweber, treibt langsam; Berührung lässt erfrieren (Vanilla-Frieren wie Pulverschnee, 5 s) | 14 Leben, 2 Schaden + Frieren | Eis, Polareis |

### Friedlich

| Kreatur | Wo | Verhalten | Werte | Nutzen |
|---|---|---|---|---|
| **Luftmolch** | Lavaröhren, an Perchlorat | kleines, langsames Tier; frisst Perchlorat-Sand, lässt sich damit füttern, vermehren und an der Leine führen | 8 Leben | Rechtsklick mit Sauerstoffflasche: +60 s Sauerstoff, dann 5 min Pause (gibt Sauerstoff ab wie die Kerze) |

### Boss: der Magmakammer-Koloss (im großen Vulkan)

Nur **einer**, im ersten und größten Vulkan nahe am Nullpunkt (Olympus-Mons-Vorbild, Mitte x 3.500, z 3.500, Gipfel
y ≈ 283).

- **Ort:** unter der tiefsten Gipfelcaldera eine **Magmakammer** (Kuppel Ø ≈ 41, Höhe ≈ 25, Boden ≈ 100 Blöcke unter
  dem Calderaboden). Sie hat die einzige flüssige Lava des Mars: ein Ring aus Lava um eine Basaltplattform in der
  Mitte, dazu einige Basaltsäulen als Inseln. Zugang: ein **Schlot** vom Calderaboden hinab, mit einer Wendelrampe an
  der Wand (wer springt, nimmt Mars-Fallschaden).
- **Der Koloss:** ≈ 5 Blöcke hoher Golem aus Marsgestein mit glühenden Rissen, aus denen Licht scheint; schwer und
  langsam, die Risse glühen stärker, je weiter der Kampf ist. 300 Leben, Bossleiste in Rot.
- **Phase 1 – Grollen (100 % → 60 %):** wirft glühende Gesteinsbrocken (Geschoss, setzt kurz in Brand), stampft
  (Druckwelle mit Rückstoß, gefährlich am Lavaring).
- **Phase 2 – Steigende Lava (60 % → 30 %):** die Lava in der Kammer steigt in Stufen bis kurz unter die
  Säulenköpfe; man kämpft von Säule zu Säule (Mars-Sprung hilft). Am Ende der Phase sinkt sie wieder.
- **Phase 3 – Ausbruch (30 % → 0 %):** an markierten Stellen (2 s Vorwarnung: Rauch, Glut) schießen Lavafontänen
  aus dem Boden, von der Decke fallen Magmabrocken; der Koloss nimmt doppelten Schaden, setzt bei Berührung in Brand.
- **Gegen Ausnutzen** (wie beim Kern): verlässt die Kammer nie, Treffer von außerhalb zählen nicht, heilt sich ohne
  Spieler, Schaden je Treffer höchstens 20, immun gegen Lava, Feuer, Fallschaden, Ersticken. Kammerwände
  unzerstörbar, solange er lebt; gesetzte Lava entfernt er selbst wieder.
- **Rufen:** erscheint beim ersten Betreten der Kammer. Danach ruft man ihn am **Magma-Altar** in der Mitte erneut:
  Rechtsklick mit Olivin (wird verbraucht), auch für weitere Spieler. Nicht auf „Friedlich“.
- **Beute:** **Magmakern** (Item, einmal je Sieg; Bauteil für später, Rezept mit dem nächsten Planeten wie beim
  Olivin), viel Olivin, Trophäe (kleine Koloss-Büste zum Aufstellen), Erfolg „Ausbruch“. Kein Fortschritts-Schloss.

## Spielregeln

- Spawnen wie Vanilla-Höhlenmonster: nur im Dunkeln (Licht 0), nicht auf „Friedlich“ (außer dem Luftmolch), Obergrenze
  je Spieler wie Vanilla. Fackeln schützen eine Basis.
- Alle sind gegen Kälte und Vakuum immun, der Röhrenwurm auch gegen Ersticken in Blöcken.
- Mars-Schwerkraft (0,38 g) wirkt auch auf sie: Staubweber fallen langsamer, Würmer springen weiter.

## Neue Inhalte (Liste)

| Art | Inhalt |
|---|---|
| Gegner/Tiere | Rostkriecher, Röhrenwurm, Staubweber, Reifschweber, Luftmolch, Magmakammer-Koloss (Boss) |
| Blöcke | Staubnetz, Magma-Altar, Kammergestein (unzerstörbar bis zum Sieg), Trophäe |
| Items | Magmakern, Gesteinsbrocken (nur als Geschoss) |
| Gelände | Lavaröhren unter den Grubenketten, mehr Olivin an Röhrenwänden, Eishöhlen in den Kappen, Schlot und Magmakammer im großen Vulkan |
| Sonstiges | Spawn-Eier, Beutetabellen, Klänge, Spawn-Regeln in den Mars-Biomen |

## Technische Umsetzung

- Gegner nach dem Muster von `mob/DungeonMob` (Monster + GeoEntity, Werte in `attributes()`), Modelle und Texturen mit
  dem bestehenden Generator; Spawn über `spawners` in den Mars-Biom-JSONs plus `RegisterSpawnPlacementsEvent` (kein
  Himmel, dunkel).
- Lavaröhren als zusätzliche Dichtefunktion neben `spacers:mars_height` (aus derselben Rechnung wie `pitChains`),
  Olivin über eine eigene Erz-Platzierung nur im Vulkanbiom unter der Flanke.
- Boss nach dem Muster des Kerns (`mob/Core`, `world/CoreSummonerBlock`, Kammerbasalt): Phase aus Lebenspunkten,
  `ServerBossEvent`, Heimbereich = Kammer. Schlot und Kammer im Gelände (feste Lage, eine Rechnung wie die Röhren).
- Gebaut in Schritten: (1) Lavaröhren, Eishöhlen, Schlot und Kammer im Gelände, (2) Feinde, (3) Luftmolch,
  (4) Koloss mit Phasen und Belohnung.

## Entscheidungen (Nutzer, 05.12.2026)

1. Alle vier Feinde: Rostkriecher, Röhrenwurm, Staubweber, Reifschweber (Werte wie oben vorgeschlagen).
2. Luftmolch als friedliches, nützliches Tier.
3. Boss: nur einer, im großen Vulkan, der dem echten Olympus Mons nachgebaut ist: **Magmakammer-Koloss**.
   Neu rufbar.
4. Spawnen natürlich im Dunkeln unter der Erde, die Oberfläche bleibt leer.
5. **Lebendiger (Nutzer, 05.12.2026, nach Recherche zu Minecraft Dungeons):** Animationen (versetzte Bewegungen,
   Atmen, Kopf folgt dem Spieler, seltene Leerlauf-Varianten, Ausholen und Zuschnappen, Treffer-Zucken, Auftauchen),
   Texturen neu malen (gleiche Auflösung: Verläufe, helle Oberkanten, Konturen, Schatten an Gelenken, leuchtende
   Akzente) sowie Partikel und Licht (Atem/Staub, Frostatem, glühende Augen und Kerne). Mond-Gegner später.
