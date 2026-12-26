# Entwurf: Kreaturen auf dem Neptun (Teil 13zz9)

Status: **drei Arten freigegeben 26.12.2026**, die vierte ist offen. Grundlage: Steckbrief [neptun.md](neptun.md), Entscheidung 5A (vier Arten; der Boss hat einen eigenen
Entwurf, [neptun-boss.md](neptun-boss.md)). Gebaut wird nach Skill `spacers-creatures`: GeckoLib-Modell, gemalte Textur, Leuchten, Partikel. Beute nur aus
vorhandenen Items.

**Leitidee:** Im Meer gilt eine Regel: **Was sich bewegt, leuchtet.** Die Tiere kennen sie besser als du. Oben gilt eine andere: Der Wind kommt immer
wieder. Keine Art hat einen Körperbau, den es im Mod schon gibt.

| Kreatur | Lebensraum | Körper | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|---|
| **Wellenreiter** (friedlich, nützlich) | Methan- und Schwefelwolken im Weststrom, Schwärme zu 5–8 | **Ein lebendes Surfbrett:** flacher, spitzer Leib mit einer Finne, die Augen vorn an der Kante | Reitet auf den **Stoßfronten**: Der Schwarm kommt etwa zehn Sekunden vor der weißen Wand durch die Wolken geschossen. Mit Helium-3 gefüttert setzt sich einer vorn aufs Schiff und **zeigt fortan immer dorthin, wo die nächste Front herkommt** | 10 Leben, wehrt sich nicht | Tintenbeutel, Helium-3 (selten) |
| **Laken** | Rand des Dunklen Flecks; hängt als zerrissenes Segel am Geisterschiff | **Ein Tuch:** drei mal vier Blöcke Stoff mit Fransen, kein Körper darunter, zwei Löcher als Augen | Hängt still zwischen den echten Segeln. Löst sich, treibt mit dem Wind heran und **wickelt sich um dich**: dunkel, kein Springen, Schaden durch Zuziehen. Losreißen durch schnelles Drehen, oder jemand schlägt es herunter. An einem Schiff legt es sich über das Fenster des Piloten | 20 Leben, 3 Schaden je Sekunde | Faden, Wolle, Phantomhaut |
| **Bohrling** (neutral, nützlich) | Eisberge, 1–2 je großem Berg | **Eine lebende Schraube:** ein kegelförmiger, gewundener Leib mit dem Gesicht am dicken Ende | Dreht sich langsam durch das Eis und lässt **Gänge** zurück. Er frisst nur Heißes Eis und **spart das Schwere aus**: Seine Gänge führen zu den Adern, und hinter ihm liegen Krümel davon. Geschlagen kommt er auf dem kürzesten Weg heraus, durch das Eis unter deinen Füßen | 50 Leben, 8 Schaden | Schweres Eis 2–5, Nautilusgehäuse |

**Spawnen:** eigener Spawner um die Spieler wie auf dem Uranus (`UranusMob.tick`), der nach Schicht, Fleck und Eis fragt. Druck und Kälte machen keiner Art etwas aus.

## Die vierte Art (Frage)

Der Nutzer wollte statt der Reuse „noch was“ (26.12.2026). Weil der Boss der Gott Neptun ist, kommen die Vorschläge aus seinem Gefolge:

- **Hippokamp** (empfohlen; friedlich, nützlich): das **Seepferd der Sagen**, vorn Pferd, hinten ein langer, eingerollter Fischschwanz, die Mähne ein Kamm aus Licht. Lebt in kleinen
  Herden im freien Meer. Mit Leuchttinte gezähmt, **reitet** man darauf dreimal so schnell, wie man schwimmt, und er zieht eine leuchtende Spur. Im Kampf gegen Neptun hört er auf
  seinen alten Herrn. 30 Leben; Beute Leder, Prismarinsplitter.
- **Sirene** (Gegner): kein Gesicht, nur **ein langer Schleier aus Haar**, der im Dunkeln treibt. Sie ahmt nach, was sie gehört hat: Schritte, eine Tür, ein Triebwerk. Dazu ein Licht wie das
  der Station. Wer hinschwimmt, den wickelt das Haar ein und zieht ihn hinab. 35 Leben, 5 Schaden; Beute Faden, Echoscherbe.
- **Hornbläser** (Gegner): ein **Schneckenhaus wie eine Trompete**, drei Blöcke lang, mit vier Stummelflossen. Er bläst Druckringe, die einen wegschleudern, am liebsten gegen einen
  Eisberg. Von hinten kann man ihn verstopfen. 40 Leben, 6 Schaden; Beute Nautilusgehäuse.

## Entscheidungen (Nutzer, 26.12.2026)

1. **Arten:** Wellenreiter, Laken, Bohrling und eine vierte (offen). Die Reuse nicht.
2. **Der Bohrling** bohrt echte Gänge, aber nur in natürlichem Heißem Eis (steht so in der Auswahl).
