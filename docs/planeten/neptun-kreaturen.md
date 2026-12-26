# Entwurf: Kreaturen auf dem Neptun (Teil 13zz9)

Status: **Vorschlag vom 26.12.2026, wartet auf Auswahl** (Nutzer). Grundlage: Steckbrief [neptun.md](neptun.md), Entscheidung 5A (vier Arten; der Boss hat einen eigenen
Entwurf, [neptun-boss.md](neptun-boss.md)). Gebaut wird nach Skill `spacers-creatures`: GeckoLib-Modell, gemalte Textur, Leuchten, Partikel. Beute nur aus
vorhandenen Items.

**Leitidee:** Im Meer gilt eine Regel: **Was sich bewegt, leuchtet.** Die Tiere kennen sie besser als du. Oben gilt eine andere: Der Wind kommt immer
wieder. Keine Art hat einen Körperbau, den es im Mod schon gibt.

| Kreatur | Lebensraum | Körper | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|---|
| **Wellenreiter** (friedlich, nützlich) | Methan- und Schwefelwolken im Weststrom, Schwärme zu 5–8 | **Ein lebendes Surfbrett:** flacher, spitzer Leib mit einer Finne, die Augen vorn an der Kante | Reitet auf den **Stoßfronten**: Der Schwarm kommt etwa zehn Sekunden vor der weißen Wand durch die Wolken geschossen. Mit Helium-3 gefüttert setzt sich einer vorn aufs Schiff und **zeigt fortan immer dorthin, wo die nächste Front herkommt** | 10 Leben, wehrt sich nicht | Tintenbeutel, Helium-3 (selten) |
| **Laken** | Rand des Dunklen Flecks; hängt als zerrissenes Segel am Geisterschiff | **Ein Tuch:** drei mal vier Blöcke Stoff mit Fransen, kein Körper darunter, zwei Löcher als Augen | Hängt still zwischen den echten Segeln. Löst sich, treibt mit dem Wind heran und **wickelt sich um dich**: dunkel, kein Springen, Schaden durch Zuziehen. Losreißen durch schnelles Drehen, oder jemand schlägt es herunter. An einem Schiff legt es sich über das Fenster des Piloten | 20 Leben, 3 Schaden je Sekunde | Faden, Wolle, Phantomhaut |
| **Reuse** (Hauptgegner) | freies Meer, einzeln, dunkel | **Ein lebender Fischkorb:** zehn lange Rippen, unten zusammengewachsen, oben offen, in der Mitte ein kleines Licht als Köder | Treibt unsichtbar und still. Sie sieht nur, was leuchtet, also **nur, was sich bewegt**. Schwimmt man hindurch oder zu nah vorbei, schließen sich die Rippen, und sie **sinkt mit dir in die Tiefe**, dem Druck entgegen. Zwei Rippen zerschlagen, dann ist man frei. Wer stillhält, an dem treibt sie vorbei | 40 Leben, je Rippe 6; der Druck macht den Schaden | Knochen, Leuchttinte, Prismarinkristalle |
| **Bohrling** (neutral, nützlich) | Eisberge, 1–2 je großem Berg | **Eine lebende Schraube:** ein kegelförmiger, gewundener Leib mit dem Gesicht am dicken Ende | Dreht sich langsam durch das Eis und lässt **Gänge** zurück. Er frisst nur Heißes Eis und **spart das Schwere aus**: Seine Gänge führen zu den Adern, und hinter ihm liegen Krümel davon. Geschlagen kommt er auf dem kürzesten Weg heraus, durch das Eis unter deinen Füßen | 50 Leben, 8 Schaden | Schweres Eis 2–5, Nautilusgehäuse |

**Spawnen:** eigener Spawner um die Spieler wie auf dem Uranus (`UranusMob.tick`), der nach Schicht, Fleck und Eis fragt. Druck und Kälte machen keiner Art etwas aus.

## Fragen

1. Welche Arten (alle vier empfohlen)?
2. **Darf der Bohrling das Eis wirklich verändern?** (A, empfohlen) ja, echte Gänge, aber nur in natürlichem Heißem Eis. (B) nein, nur Optik.
