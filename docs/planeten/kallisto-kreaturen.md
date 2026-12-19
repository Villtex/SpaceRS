# Entwurf: Kreaturen auf Kallisto

Status: **freigegeben** (Nutzer, 19.12.2026): Zackenhocker, Spiegelkäfer, Kraterspringer; Reifzecke nur aus dem
Spawner der Forschungsbasis; kein Boss. Ergänzt den [Steckbrief](kallisto.md) (Entscheidung 4A: zwei bis drei
ruhige Arten im Eis) und die [Forschungsbasis](kallisto-forschungsbasis.md) (leerer Spawner im aufgerissenen Ende des
Wohnmoduls).

Gebaut wie die Kreaturen von Merkur, Venus und Jupiter (Skill `spacers-creatures`): GeckoLib-Modell, gemalte Textur in
gleicher Auflösung, Leuchten und Partikel (Frostatem, Reifstaub), Kopf folgt dem Spieler, versetzte Bewegungen, seltene
Leerlauf-Gesten. Beute nur aus vorhandenen Items (Kallisto-Staub, Eisgestein, Reif, Becken-Eis, Eis, Faden …), kein
neuer Rohstoff (Entscheidung 2A). Kallisto bleibt **ruhig**: keine Art jagt den Spieler von weitem; jede wird erst
gefährlich, wenn man ihr zu nahe kommt, sie stört oder sie angreift. Jede Art hängt an einem Merkmal des Mondes:
Eiszacken, helles Becken-Eis von Valhalla, die Kälte der Nacht, die geringe Schwerkraft, die Forschungsbasis.

## Wo sie leben

Kallisto hat keine Höhlen (Teil 13za). Darum wie auf dem Merkur **an der Oberfläche**: Gegner nachts (Licht ≤ 7, ohne
Blocklicht) in ihren Biomen, am Tag nach der Regel des Mods selten (`DungeonMob.rareByDay`). Die Nacht dauert 30
Minuten. Das friedliche Tier tags und nachts.

## Kandidaten

| Kreatur | Lebensraum | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|
| **Zackenhocker** | Eiszacken-Felder (`callisto_knobs`) | Sitzt still zwischen den Zacken und sieht aus wie ein kleiner Zacken: dunkler Schuttfuß, Kegel aus Eis, oben weißer Reif. Kommt ein Spieler auf 4 Blöcke heran oder baut neben ihm, **klappt er auf**: vier lange, abgewinkelte Beine schieben sich unter dem Kegel hervor, zwei Eisaugen leuchten. Sein Stich **friert ein** (Frost wie Puderschnee: langsamer, ab voll Schaden). Verliert er den Spieler, geht er zurück, klappt zusammen und wird wieder ein Zacken. Mit Eisatem-Partikeln beim Aufklappen | 24 Leben, 4 Schaden, Frost 6 s, Rüstung 4 (zusammengeklappt 10) | Eis, Reif, Eisgestein |
| **Spiegelkäfer** | helles Becken-Eis (Valhalla, Asgard, Palimpseste: `callisto_bright`) | Breiter Käfer mit glatt gewölbtem, **spiegelndem Panzer**, in kleinen Gruppen (2–4), weidet langsam den Reif ab. Friedlich, bis man einen angreift. Dann wehrt sich die Gruppe mit dem Licht: **am Tag** richten sie die Panzer aus und bündeln die Sonne wie ein Brennglas auf den Angreifer (heller Strahl, ab 2 Sekunden Zielen **Brand**, trotz −110 °C); **nachts** bleibt nur ein kurzer Blendblitz (Blindheit 2 s). Danach rennen sie weg | 20 Leben, Brennstrahl 3 Schaden + Feuer 3 s, Blitz | Becken-Eis, Glasscherben (Glas), selten Glowstone-Staub |
| **Reifzecke** | Forschungsbasis (Spawner im aufgerissenen Modul), nachts auch in der Kraterebene | Kleine, flache Zecke mit Panzer aus Reif, zu 2–4. Kälte zieht sie zur Wärme: Sie krabbelt auf den Spieler und **hängt sich an den Raumanzug** (sitzt sichtbar auf dem Rücken) und zapft ihm **Sauerstoff** aus dem Tank (1 Füllung je 2 s). Abschütteln durch Schleichen (zwei Mal) oder Hineinspringen in Wasser/Lava; einzeln harmlos, zu viert gefährlich weit draußen. Sucht auch laufende Maschinen (Sauerstofferzeuger, Reaktor) und setzt sich daneben | 8 Leben, 1 Schaden, Sauerstoff saugen | Faden, Reif |
| **Kraterspringer** (friedlich, nützlich) | Kraterebene, überall (`callisto_plains`, `callisto_polar`) | Großes, ruhiges Weidetier mit langen, kräftigen Hinterbeinen (Känguru-Hirsch mit Eiskrusten-Fell), in Herden zu 2–3, leckt Reif von den Kraterrändern. **Reitbar:** mit Reif zähmen (wie ein Pferd), ohne Sattel lenken. Bei 0,13 g springt er **weit**: aufgeladener Sprung (Leertaste halten) bis ≈ 25 Blöcke weit und 8 hoch, ohne Fallschaden. Nutzen: Kallisto ist riesig (Valhalla hat Ringe bis 4.000 Blöcke), so kommt man ohne Schiff über die Kraterränder | 30 Leben | Leder |

## Zur Wahl

1. **Welche Arten?** (Mehrfachauswahl; empfohlen: alle vier). Der Steckbrief nannte zwei bis drei; der Kraterspringer
   wäre die vierte, das friedliche Tier.
2. **Spawner in der Forschungsbasis:** (A, empfohlen) **Reifzecke** (sie zieht es zur Wärme der Basis). (B)
   Zackenhocker. (C) keiner bleibt leer.
3. **Boss:** (A, empfohlen) **keiner**: Kallisto ist der ruhige Stützpunkt. (B) ein Boss in der Mitte von Valhalla
   (eigener Entwurf, später).

## Entschieden (Nutzer, 19.12.2026)

1. **Arten:** Zackenhocker, Spiegelkäfer (Gegner bzw. wehrhaft), Kraterspringer (friedlich, reitbar).
2. **Reifzecke** wird gebaut, kommt aber **nur aus dem Spawner** im aufgerissenen Modul der Forschungsbasis, nicht frei
   in der Kraterebene.
3. **Kein Boss.**
