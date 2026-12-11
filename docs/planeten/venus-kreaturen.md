# Entwurf: Kreaturen auf der Venus

Status: **freigegeben** (Nutzer, 11.12.2026): **alle sieben Arten** und Boss **B (Cleopatra-Wächter)**. Ergänzt den [Steckbrief](venus.md)
(„Kreaturen: eigener Entwurf später“, Ideen Wolkenquallen, Wesen an den Lavaströmen, Lauerer in den Tesserae).

Gebaut wie die Mars-, Phobos- und Merkur-Kreaturen (Skill `spacers-creatures`): GeckoLib-Modell, gemalte Textur in
gleicher Auflösung, Leuchten und Partikel, Kopf folgt dem Spieler, versetzte Bewegungen, seltene Leerlauf-Gesten.
Beute nur aus vorhandenen Items (Schwefel, Tellur, Venusbasalt, Kieselgestein, Magmacreme …). Alle Venus-Wesen sind
hitzefest (`fireImmune`), lavafeste zusätzlich ohne Lava-Malus. Jede Art hängt an einem Merkmal der Venus: dichte
Luft, Wolkenschicht, Lavaströme und Ausbrüche, Tesserae, Pfannkuchenkuppeln, Säuregeysire, Metallreif.

## Wo sie leben

Die Venus hat kein Tag und Nacht (dauerndes Dämmerlicht) und kaum Höhlen. Deshalb spawnen die Wesen **an der
Oberfläche in ihrem Gelände** (Biom), unabhängig von der Zeit, mit eigener Regel wie `PhobosMob.surfaceSpawn` ohne
Lichtgrenze. Die Dichte bleibt niedrig, damit die Ebenen nicht überlaufen.

## Kandidaten

| Kreatur | Lebensraum | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|
| **Wolkenqualle** (friedlich) | Wolkenschicht y 400–750 | Große, durchscheinende Qualle mit leuchtenden Tentakeln, treibt langsam mit Pulsieren; leuchtet bei jedem Blitz auf. Nutzen: mit einer leeren Flasche „melken“ → **Schwefelsäure** (alle 5 min, Blasen zeigen: bereit), ohne Eimer-Rezept. Sinkt, angeleint, mit dem Schiff nach unten und dient als Laterne | 16 Leben | Schleimball, Schwefel |
| **Glutrochen** | Lavaebenen, Lavaströme | Flacher Rochen, der in der **dichten Luft gleitet** wie im Wasser, 2–5 Blöcke über dem Boden, in Gruppen zu 2–3. Kreist um den Spieler, stößt dann im Sturzflug herab (Rückstoß, Feuer 2 s) und steigt wieder auf. Zeigt, wie dick die Luft ist | 20 Leben, 4 Schaden | Venusbasalt, Magmacreme (selten) |
| **Lavaschlinger** | Lavasee Maat Mons, frische Lava bei Ausbrüchen | Krötenartiges Wesen, nur Augen und Rücken über der Lava. **Schießt die Zunge** bis 10 Blöcke, packt den Spieler und **zieht ihn zur Lava**; lösen durch Treffer oder Wegrennen gegen den Zug. Bei Ausbrüchen kommen mehrere mit der Lava die Flanke herunter | 30 Leben, 3 Schaden, Zug | Magmacreme, Schwefel |
| **Spaltenlauerer** | Tesserae | Flaches Panzerwesen, **getarnt als Basaltplatte** in den Gräben (sieht aus wie ein Block, nur ein Glimmen in den Fugen). Klappt auf, wenn man darübergeht, **hält fest** (keine Bewegung, 3 s oder bis zum Treffer) und beißt | 28 Leben, 5 Schaden | Venusbasalt-Platten, Tellur (selten) |
| **Säureläufer** | Säuregeysire | Langbeiniger, gelb gefleckter Läufer, badet in den Fontänen. Sein Biss **zerfrisst Rüstung** (+10 Abnutzung am getroffenen Teil) statt viel Schaden zu machen; flieht unter Treffern zum nächsten Schlot und heilt dort | 18 Leben, 2 Schaden, Ätzen | Schwefel, Schwefelkruste |
| **Rissbrut** | Pfannkuchenkuppeln | Schwarm kleiner Krabbler in den radialen Rissen der Kuppeln: harmlos einzeln, kommt aber zu **8–12** heraus, wenn man auf der Kuppel steht, und überrennt. Ein Treffer mit Flächenschaden (Schwert-Schwung) räumt viele ab | je 4 Leben, 1 Schaden | Kieselgestein, Feuerstein |
| **Reiffresser** | Maxwell Montes über dem Metallreif | Silbrig glänzender Wurm, frisst Metallreif und Tellur-Erz (wie der Graphitfresser) und **spiegelt**: Pfeile und Geschosse prallen ab, nur Nahkampf trifft. Greift an, wenn man sein Erz abbaut | 24 Leben, 5 Schaden | Tellur (1 + gefressene Erze) |

## Boss (zur Wahl)

- **A – Kein Boss** (wie Merkur).
- **B – Cleopatra-Wächter** (empfohlen, an einen echten Ort gebunden): Im Krater **Cleopatra** auf der Flanke der
  Maxwell Montes (echt: doppelter Ring, aus dem ein Lavakanal läuft) liegt im inneren Ring ein riesiger
  **Metallreif-Golem** halb versunken. Rufbar mit Tellur an einem Altar. Drei Phasen: Stampfen und Reif-Splitter
  (Langsamkeit), dann Spiegelpanzer (nur Nahkampf, wie der Reiffresser), zuletzt bricht der Kraterboden auf und Lava
  steigt über den Kanal. Beute: Trophäe, viel Tellur, Erfolg.
- **C – Herz des Maat Mons:** Lavawesen im Lavasee des größten Vulkans, löst beim Kampf einen Ausbruch aus. Ähnelt aber
  dem Mars-Koloss (auch Vulkan).

## Entschieden (Nutzer, 11.12.2026)

1. **Sieben Arten:** Wolkenqualle (friedlich), Glutrochen, Lavaschlinger, Spaltenlauerer, Säureläufer, Rissbrut,
   Reiffresser.
2. **Boss:** B, Cleopatra-Wächter im Krater Cleopatra, rufbar mit Tellur.
3. **Teilung:** 13o Wolkenqualle, Glutrochen, Lavaschlinger, Spaltenlauerer; 13p Säureläufer, Rissbrut, Reiffresser;
   13q Cleopatra-Wächter.
4. **Gestalt des Wächters** (Nutzer, 11.12.2026, nach dem ersten Golem-Entwurf: „zu sehr wie der Koloss“): eine
   riesige **Reif-Gottesanbeterin** aus Metallreif, hoch und schlank, zusammengefaltet im Krater liegend. Phase 1
   Sensenhiebe mit Druckwelle und Splitter aus den Flügeln, Phase 2 klappen Spiegelflügel als Schilde vor den Körper,
   Phase 3 wie geplant.
