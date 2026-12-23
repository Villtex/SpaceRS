# Entwurf: Kreaturen in den Saturnringen (Teil 13zp)

Status: **freigegeben** (Nutzer, 23.12.2026: alle vier Arten, der Helmling nur in den Eisminen), **gebaut 23.12.2026** (Umsetzung:
`docs/ENTWURF.md` Abschnitt 12). Grundlage: Steckbrief
[saturn.md](saturn.md), Entscheidung 4A (drei bis vier Arten in den Ringen; der Boss kommt später im Sechseck). Gebaut wird nach Skill `spacers-creatures`: GeckoLib-Modell, gemalte Textur, Leuchten, Partikel. Beute
nur aus vorhandenen Items.

**Leitidee:** In den Ringen gibt es kein Oben, keinen Boden und keine Reibung. Keine Art läuft; jede bewegt sich so, wie es nur schwerelos
geht, und gehört zu genau einer Sache, die einem hier passieren kann: abtreiben, getroffen werden, in eine Speiche geraten, eine Mine
betreten. Keine hat einen Körperbau, den es im Mod schon gibt.

## Kandidaten

| Kreatur | Lebensraum | Körper | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|---|
| **Hirtenmond** (friedlich, nützlich) | B- und A-Ring, einzeln | **Ein Saturn im Kleinen:** eine kraterige Eiskugel mit einem Auge, um die ein eigener Ring aus zwölf Brocken kreist | Zieht an wie ein echter Hirtenmond: Wer in seiner Nähe **abtreibt, den holt er zurück** und setzt ihn am nächsten Brocken ab. Mit Schneebällen gefüttert folgt er zehn Minuten; sein Ring **fängt treibende Brocken und Geschosse ab** | 40 Leben, wehrt sich nicht | Ringeis, Schneebälle |
| **Schleuderpaar** (Hauptgegner) | B-Ring, an den Zinnen häufiger | **Bola:** zwei ungleiche Eisköpfe an einer Sehne, die umeinander wirbeln. Der große beißt, der kleine ist das Gegengewicht | Kommt wirbelnd geradeaus geflogen und **wickelt sich um den Spieler** (drei Sekunden gefesselt, der Rucksack schiebt nur halb). Verfehlt es, wickelt es sich um den nächsten Brocken und hängt dort kurz fest. Ein Treffer auf die Sehne trennt die Köpfe | 28 Leben, 5 Schaden + Fesseln | Faden, Schleimball, Ringeis |
| **Speichenfächer** | nur in Speichen | **Ein Fächer** aus neun dunklen Rippen mit Haut dazwischen, zusammengeklappt ein dünner Stab, offen vier Blöcke breit | Klappt langsam auf, dabei springt ein **Funke von Rippe zu Rippe**: das ist der Countdown. Ist er am Ende, schlägt der Blitz auf den Spieler. Wer vorher trifft oder hinter einen Brocken fliegt, entgeht ihm. Danach zugeklappt und wehrlos | 24 Leben, 8 Schaden | Redstone, Glowstone-Staub, selten Kabel |
| **Helmling** | nur Eisminen (Spawner) | **Einsiedler im Raumhelm:** Er wohnt in einem Helm aus dem Lager der Minen, im Visier leuchten zwei Augen, unten hängt ein Bart aus Greifbändern | Kommt zu zweit oder dritt und **zapft Wasserstoff aus dem Düsenrucksack**. Mit vollem Bauch getroffen, **zischt er davon wie ein losgelassener Luftballon**, prallt von den Wänden ab und bleibt benommen hängen | 16 Leben, 3 Schaden + 100 mB Wasserstoff | Glasscherben (Glasscheibe), Eisenklumpen, selten Sauerstoffflasche |

**Spawnen:** eigener Spawner um die Spieler wie auf Ganymed, Speichenfächer nur, solange eine Speiche über den Ort zieht. In den Ringen
ist fast immer Tag, darum begrenzt die Dichte (höchstens zwei Gegner je 64 Blöcke), nicht das Licht. Nichts spawnt an Bord von Schiffen.

## Entscheidungen (Nutzer, 23.12.2026)

1. **Arten:** Hirtenmond, Schleuderpaar und Speichenfächer frei in den Ringen.
2. **Spawner in der aufgerissenen Röhre der Eisminen:** Helmling. Er kommt nur von dort.
