# Entwurf: Kreaturen auf Io (Teil 13zl)

Status: **freigegeben 23.12.2026** (Nutzer: **alle vier Arten**, auch der Rollreif; Glutstern im Spawner der Vulkanwarte). Grundlage: Steckbrief [io.md](io.md), Entscheidung 2A (**drei Lava- und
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
