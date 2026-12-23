# Entwurf: Kreaturen auf Io (Teil 13zl)

Status: **gebaut 23.12.2026** (Teil 13zl), freigegeben 23.12.2026 (Nutzer: **alle vier Arten**, auch der Rollreif; Glutstern im Spawner der Vulkanwarte). Grundlage: Steckbrief [io.md](io.md), Entscheidung 2A (**drei Lava- und
Schwefelarten**, kein Boss). Gebaut nach Skill `spacers-creatures`: GeckoLib-Modell, gemalte Textur, Leuchten, Partikel. Beute
nur aus vorhandenen Items.

**Leitidee:** Auf Io ist der Boden selbst lebendig. **Jede Art sieht zuerst aus wie ein Stück Landschaft**: eine Scholle auf
dem See, drei Felsnadeln in der Ebene, ein Brocken aus dem Ausbruch. Keine hat einen Körperbau, den es im Mod schon gibt
(keine sechs Beine, keine Glocke, kein Wurm, kein Vierbeiner).

## Kandidaten

| Kreatur | Lebensraum | Körper | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|---|
| **Krustenfloß** (friedlich, nützlich) | Lavaseen, treibt zwischen den Platten | **Lebendes Mosaik:** sieben sechseckige Basaltplatten, durch glühende Nähte verbunden. Läuft als Welle durch den ganzen Körper, kein Kopf, an den Rändern öffnen sich Augenschlitze | Mit Schwefel gefüttert kommt es ans Ufer und **trägt den Reiter über die Lava**, gesteuert mit der Blickrichtung. Hungert es, taucht es langsam ab und warnt vorher durch Glühen | 40 Leben, wehrt sich nicht | Basalt, Magmacreme |
| **Nadelgänger** (Hauptgegner) | Schwefelebenen, einzeln, nachts häufiger | **Dreibein:** drei fünf Blöcke hohe Steinnadeln, dazwischen hängt an Sehnen ein kleiner glühender Kern wie ein Pendel | Steht reglos wie eine Felsgruppe. Geht man hindurch, **stößt er die Nadeln wie Speere** herab. Der Kern hängt zu hoch: erst ein Bein wegschlagen, dann **kippt er um** und der Kern liegt frei | 45 Leben, 8 Schaden; nur der Kern nimmt vollen Schaden | Schwefel, Olivin, selten Tellur |
| **Glutstern** | kommt **mit den Ausbrüchen** vom Himmel | **Vierarmiger Stern**, zusammengeklappt ein Magmabrocken. Offen schlägt er Räder über seine Arme, das Maul sitzt in der Mitte | Landet zwischen den Brocken und sieht aus wie einer. Nähert man sich, klappt er auf, **wirbelt heran und klammert sich fest** (brennt). Kühlt er aus, erstarrt er zu Stein und zerbricht beim ersten Treffer | 18 Leben, 4 Schaden + Feuer | Magmacreme, Lohenstaub |
| **Rollreif** | erstarrte Lavazungen | **Reifen** aus zwölf Gliedern mit Glut auf der Innenseite, ohne vorn und hinten | Rollt auf Ziele zu und überfährt sie. Verfehlt er, **kreiselt er aus wie eine Münze** und liegt drei Sekunden flach | 28 Leben, 6 Schaden + Stoß | Graphit, Basalt |

**Spawnen:** eigener Spawner um die Spieler wie auf Europa (Lavaseen und Lavazungen trifft Vanillas Spawner kaum). Der
Glutstern spawnt nur bei einem Ausbruch: jeder etwa zwanzigste Brocken ist einer.

## Entscheidungen (Nutzer, 23.12.2026)

1. **Arten:** Krustenfloß, Nadelgänger, Glutstern **und Rollreif** (eine mehr als im Steckbrief). Kein Boss.
2. **In der Vulkanwarte** ([io-vulkanwarte.md](io-vulkanwarte.md)) sitzt der Glutstern im Spawner.

## Wie gebaut (Teil 13zl)

- **Krustenfloß** (`crust_raft`): 40 Leben, Rüstung 6. Der Reiter steht (im Sitzen hinge er in der Lava). Absteigen: Man steht danach auf dem Floß, es hält still.
  Kruste auf Höhe des Sees überquert es, an Land kriecht es nur. Es gehört niemandem; satt kommt es zu dem, der es gefüttert hat.
- **Nadelgänger** (`needle_walker`): 45 Leben, Stich 8, Umkippen 4. Eine Nadel bricht nach 12 Schaden und gibt 15 % davon weiter. Der Kern hängt außer
  Reichweite; wer springt (auf Io 2 Blöcke hoch) oder schießt, trifft ihn trotzdem. Ohne Ziel erstarrt er nach 5 s wieder.
- **Glutstern** (`ember_star`): 18 Leben, 4 Schaden beim Anklammern, danach brennt das Opfer. Höchstens 8 im Umkreis von 96 Blöcken um einen Schlot. Wach kühlt er
  in einer Minute aus, als Brocken in vier; versteinert zerfällt er nach einer weiteren Minute.
- **Rollreif** (`cinder_hoop`): 28 Leben, 6 Schaden und ein Stoß zur Seite.
- **Häufigkeit:** Flöße bis 3 im Umkreis von 64 Blöcken; Nadelgänger höchstens einer in 96, Rollreifen zwei in 80, beide am Tag fünfmal seltener.
