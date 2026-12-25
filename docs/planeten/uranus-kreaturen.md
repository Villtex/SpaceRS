# Entwurf: Kreaturen auf dem Uranus (Teil 13zz3)

Status: **gebaut 25.12.2026** (freigegeben vom Nutzer am selben Tag): Nietling, Faltkranich und Gegenbild; der Zirkler entfällt. Grundlage: Steckbrief [uranus.md](uranus.md), Entscheidung 3A (vier Arten: Wolken, Diamantregen,
Schwarzeis, Glutrisse; der Boss hat einen eigenen Entwurf, [uranus-boss.md](uranus-boss.md)). Gebaut wird nach Skill `spacers-creatures`:
GeckoLib-Modell, gemalte Textur, Leuchten, Partikel. Beute nur aus vorhandenen Items.

**Leitidee:** Hier unten sieht man fast nichts. Darum erkennt man jede Art zuerst an **einem einzigen Zeichen**: einem Klacken am Rumpf, einem
Funkeln, das nicht fällt, einem Spiegelbild, das nicht mitgeht, einem glühenden Strich am Boden. Keine hat einen Körperbau, den es im Mod
schon gibt.

## Kandidaten

| Kreatur | Lebensraum | Körper | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|---|
| **Nietling** (friedlich, nützlich) | Methan- und Schwefelwolken, Schwärme zu 6–10 | **Ein lebender Niet:** breiter, runder Metallkopf mit zwei Augen am Rand, darunter ein kurzer Stiel, der sich spreizt. Treibt mit dem Kopf voran | Sucht Schiffe mit **ungeschützter Hülle** und setzt sich mit einem Klacken in Reihen darauf. Jeder sitzende Nietling hält den Druck von **acht Außenblöcken** ab, so viel wie ein Titanbarren. Wer mit dem Tauchen wartet, bis genug sitzen, kommt ohne Werft hinunter. Oben in der Wärme der Sonne lassen sie wieder los | 6 Leben, wehrt sich nicht | Eisenklumpen |
| **Faltkranich** | Diamantregen, zu 2–3; ruht an Kristallbergen | **Origami:** ein Vogel nur aus flachen, dreieckigen Kristallflächen, die sich falten. Zusammengelegt ist er ein Diamant unter tausenden | Fällt als Funkeln mit dem Regen herab. **Das eine Funkeln, das nicht fällt, ist er.** Er entfaltet sich, schneidet im Sturzflug und legt sich wieder zusammen. Gefaltet prallt alles ab, getroffen wird er nur entfaltet | 24 Leben, 7 Schaden | Diamantsplitter 2–5, Papier |
| **Gegenbild** | unter dem Schwarzeis der Ebenen | **Kein Körper, nur ein Umriss:** eine flache, dunkle Gestalt im Eis, mit Funken in den Fugen, so groß wie du und mit deinen Bewegungen | Das Eis ist ein Spiegel, und irgendwann geht dein **Spiegelbild nicht mehr mit**. Solange du läufst, folgt es nur. Bleibst du drei Sekunden stehen, packt es deine Füße, hält dich fest und schickt Strom durch das Eis. Es kann das Eis nicht verlassen: Lock es an den Rand oder schlag die Scholle über ihm weg, dann zappelt es wie ein Fisch auf dem Trockenen | 30 Leben, 4 Schaden je Sekunde | Echoscherbe, Redstone |
| **Zirkler** | Ränder der Glutrisse, einzeln | **Ein Zirkel:** zwei sechs Blöcke lange Beine mit einem Gelenk oben, eins endet in einer Nadel, das andere glüht wie ein Schürhaken. Kein Rumpf, ein Auge im Gelenk | Steigt mit einem Schritt über Lavarisse. Er sticht die Nadel ein und **zieht einen glühenden Kreis um dich**. Schließt sich der Kreis, bricht die Scheibe darin glühend auf. Wer vorher hinausspringt oder gegen das Standbein schlägt, wirft ihn um | 45 Leben, 9 Schaden | Lohenstaub, Magmacreme, Eisen |

**Spawnen:** eigener Spawner um die Spieler wie auf Titan, der `UranusAir` nach der Schicht und `UranusTerrain` nach Eis, Dünen oder Riss fragt.
Nichts spawnt in der Mitte der Einschlagsnarbe. Druck, Kälte und Hitze machen keiner Art etwas aus.

## Entscheidungen (Nutzer, 25.12.2026)

1. **Arten:** Nietling, Faltkranich, Gegenbild. Den **Zirkler nicht** bauen; an den Glutrissen lebt nichts.
2. **Nietling als Hüllenschutz:** ja, acht Außenblöcke je Tier.
