# Entwurf: Kreaturen auf Phobos und Deimos

Status: **freigegeben** (Nutzer, 09.12.2026): **Brockenroller, Staubspringer und Leuchtfalter**; Gegner spawnen
an der Oberfläche im Dunkeln (A), der Leuchtfalter auch bei Tag. Rillenlauerer und Lebensräume B/C abgelehnt. Ergänzt die Steckbriefe von Phobos und [Deimos](deimos.md).

Gebaut wie die Mars-Kreaturen (Skill `spacers-creatures`): GeckoLib-Modell, gemalte Textur in gleicher Auflösung,
Leuchten und Partikel, Kopf folgt dem Spieler, versetzte Bewegungen, seltene Leerlauf-Gesten. Beute nur aus
vorhandenen Items (keine neue Stufe). Jede Art nutzt die geringe Schwerkraft (1/20 g) auf eigene Weise.

## Wo sie leben kann

Phobos hat keine Höhlen; die Mars-Regel „spawnen im Dunkeln unter der Erde“ geht hier nicht ohne Weiteres. Zur Wahl:

- **A – Oberfläche im Dunkeln:** nachts und in tiefem Schatten (Stickney, Rillen), Lichtstufe 0 wie Vanilla-Monster.
  Die Rückseite (ohne Marslicht) ist nachts der gefährlichste Ort. Einzige Ausnahme zu „Oberfläche bleibt leer“.
- **B – Hohlräume im Geröll:** neue kleine Höhlen. Phobos ist echt ein poröser Geröllhaufen (≈ 30 % Hohlraum):
  flache, verwinkelte Spalten zwischen großen Felsblöcken, 5–30 Blöcke unter der Oberfläche, Eingänge in Rillen und
  Kraterwänden. Mehr Bauaufwand (Teil der Geländeberechnung, JUnit), dafür bleibt die Oberfläche leer.
- **C – nur an den Bauwerken:** einige um den Monolithen und in Sondenwracks. Sehr selten zu sehen.

## Kandidaten

| Kreatur | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|
| **Brockenroller** | Sieht aus wie einer der verstreuten Phobos-Felsbrocken (Felsbrocken gibt es echt überall). Kommt ein Spieler auf 6 Blöcke heran, klappt der Panzer auf (Glut in den Fugen, zwei Augen), Beine fahren aus; rollt in langsamen, weiten Sätzen heran und rammt: starker Rückstoß, bei 1/20 g fliegt man 10–15 Blöcke weit. Danach rollt er sich wieder ein und liegt still. Panzer zu: Pfeile prallen ab | 24 Leben, 5 Schaden, starker Rückstoß | Phobosgestein, Kohle |
| **Staubspringer** | Langbeiniges Sprungtier (Floh/Känguru), Gruppen zu 2–3. Nutzt die Schwerkraft: Sätze von 10–15 Blöcken in hohem Bogen, landet auf dem Spieler (Stampfer und Staubwolke, die kurz die Sicht nimmt), springt sofort weg. In der Luft schwer zu treffen; am Boden kurz verwundbar | 16 Leben, 4 Schaden, Blindheit 2 s | Faden, Phobos-Staub |
| **Rillenlauerer** | Langes, flaches Gliedertier, liegt längs in einer Rille unter Staub; nachts nur eine Reihe glimmender Punkte zu sehen. Schießt seitlich hervor, packt und zieht den Spieler ein Stück die Rille entlang, gräbt sich danach ein Stück weiter wieder ein. Ähnlich dem Röhrenwurm vom Mars | 30 Leben, 5 Schaden | Phobosgestein, Kohle |
| **Leuchtfalter** (friedlich) | Großer Falter, gleitet langsam in weiten Bögen (fast schwebend), Flügel mit leuchtenden Adern; sammelt sich nachts um Lichtquellen. Lässt sich mit Kohle füttern und vermehren. Nutzen: Rechtsklick mit Glasflasche gibt Glowstone-Staub, dann 5 min Pause (Flügel glimmen schwächer, solange er „leer“ ist) | 6 Leben | Glowstone-Staub (beim Rechtsklick) |

## Entschieden (Nutzer, 09.12.2026)

1. **Drei Arten:** Brockenroller und Staubspringer (Gegner), Leuchtfalter (friedlich). Nicht gebaut: Rillenlauerer.
2. **Spawnen:** Gegner an der Oberfläche im Dunkeln (Lichtstufe 0: nachts, in Stickney und den Rillen, Rückseite
   ohne Marslicht); keine Höhlen. Leuchtfalter tags und nachts an der Oberfläche, nachts bei Licht.
3. **Deimos:** dieselben Arten; Brockenroller seltener (kaum Felsbrocken).
4. Kein Boss: Monolith und Sondenwrack bleiben Bauwerke ohne Kampf.
