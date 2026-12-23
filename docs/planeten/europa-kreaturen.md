# Entwurf: Kreaturen und Boss auf Europa (Teil 13zi)

Status: **gebaut** (Teile 13zi1 und 13zi2, 23.12.2026), **freigegeben** (Nutzer, 22.12.2026): alle fünf Arten, Boss **Schlotkrake**, zwei Teile. Auflage: **neue
Körperformen** (Abschnitt „Gestalt“). Grundlage: Steckbrief [europa.md](europa.md), Entscheidung 3A (**vier
Meeresarten und ein Boss** in der Tiefe). Gebaut nach Skill `spacers-creatures`: GeckoLib-Modell, gemalte Textur, Leuchten,
Partikel, versetzte Bewegungen. Beute nur aus vorhandenen Items (Entscheidung 2A: kein neuer Rohstoff).

**Leitidee:** Es ist stockdunkel. Alles Leben hängt an den **Schloten**, an den **Spalten** oder macht sein **eigenes
Licht**. Man sieht die Tiere zuerst als Lichtpunkte. Die Oberfläche bleibt leer.

## Kandidaten

| Kreatur | Lebensraum | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|
| **Laternenqualle** (friedlich, nützlich) | freies Wasser unter dem Eis, Gruppen zu 3–5 | Große Glocke mit pulsierendem blaugrünem Licht und langen Fäden. Mit Leuchttintenbeutel oder Glowstone-Staub gefüttert **folgt sie dem Taucher und leuchtet ihm** (echtes Licht um sie herum), einige Minuten lang | 16 Leben, wehrt sich nicht | Glowstone-Staub, Schleimball |
| **Schlotkrabbe** (wehrhaft) | auf und um die Schornsteine | Breite Panzerkrabbe mit Kruste aus Schlotgestein und glühenden Ritzen, grast an den Mündungen. Kommt man ihrem Schlot zu nahe, **stößt sie heißes Wasser** aus den Scheren (Schaden, Rückstoß nach oben) | 30 Leben, 5 Schaden, Rüstung 8 | Eisenklumpen, Kupfer, Redstone |
| **Echojäger** | Tiefe, einzeln, der Hauptgegner | Blinder, stromlinienförmiger Räuber. Schickt alle paar Sekunden einen **hörbaren Klick**, der als Lichtring durchs Wasser läuft. **Wer sich bewegt, wird gefunden; wer stillhält, nicht.** Danach schneller Rammstoß | 36 Leben, 7 Schaden | Prismarinscherben, Kohlefaser (selten) |
| **Spaltenaal** | offene Spalten und dünnes Eis der Chaosgebiete | Lauert unter dünnem Eis, man sieht seinen Schatten darunter. Steht man zu lange darauf, **bricht er durch, packt zu und zieht hinab**. Loskommen durch Treffer. Die Gefahr, die Oberfläche und Ozean verbindet | 24 Leben, 4 Schaden + Ziehen | Leder, Kabeljau |
| **Röhrenwurmfeld** (Ersatzkandidat) | Meeresgrund an Schloten | Festsitzende Kolonie roter Fächer, die sich bei Annäherung in den Schlick zurückzieht und nach Tauchern schnappt, die darüber schwimmen | 10 Leben, 3 Schaden + Festhalten | roter Farbstoff, Faden |

## Boss (zur Wahl)

- **A – Schlotkrake** (empfohlen): haust in einem riesigen Schlotfeld unter der Mitte von Conamara Chaos, in jeder Welt am
  selben Ort. Acht Arme, die einzeln angegriffen werden. Phase 1: Arme schlagen und packen aus dem Dunkel. Phase 2:
  **Tintenwolke**, alle Lichter gehen aus, nur die Schlote glühen. Phase 3: er flieht nach oben, **bricht das Eis von Conamara
  auf**, und der Kampf endet zwischen den Schollen an der Oberfläche. Ruf am Altar im Schlotfeld.
- **B – Eiswurm:** ein ≈ 40 Blöcke langer Wurm, der sich durch die Eisschale frisst und abwechselnd oben und unten
  angreift. Eindrucksvoll, aber viel Rechnerei am Gelände und dauerhafte Löcher im Eis.
- **C – Die Lichtmutter:** eine haushohe Qualle, ruhig, bis man sie stört; Kampf mit Licht und Dunkelheit statt mit
  Schlägen. Ruhiger, ungewöhnlicher Boss.

Beute des Bosses: Trophäe, viel Helium-3, Erfolg. Gerufen mit einem Gegenstand aus der Unterwasserbasis (13zh).

## Entschieden (Nutzer, 22.12.2026)

1. **Arten:** Laternenqualle, Schlotkrabbe, Echojäger, Spaltenaal **und** Röhrenwurmfeld.
2. **Boss:** A, Schlotkrake.
3. **Teilung:** 13zi1 die fünf Arten, 13zi2 der Boss mit seinem Schlotfeld.
4. **Gestalt:** „Sei kreativ bei den Designs, weil langsam sehen unsere Models gleich aufgebaut aus, mit den Krabbenfüßen
   zum Beispiel.“ Zehn vorhandene Arten haben dasselbe Gerüst mit sechs Beinen, zwei Quallen dieselbe Glocke mit acht Fäden.

## Gestalt: fünf neue Körperbauten

Keine Art übernimmt ein vorhandenes Gerüst. Jede erkennt man schon am Umriss, und ihre Bewegung kommt aus der Form.

- **Laternenqualle – eine Lichterkette statt einer Glocke.** Vorbild Staatsqualle: rund zwölf kleine Leuchtlaternen an einer
  gewundenen Schnur, die als Spirale durchs Wasser zieht, das Licht läuft als Welle hindurch. Gefüttert **legt sie sich als
  Lichtring um den Taucher**.
- **Schlotkrabbe – ein wandelnder Schornstein ohne Krabbenbeine.** Der Körper steckt senkrecht in einem abgebrochenen Schlot,
  aus dessen Öffnung Glut und Rauch kommen. Sie geht wie auf Krücken auf **zwei ungleichen, riesigen Scheren**: eine breite
  Schildschere, die den Schlot verschließt, und eine Düsenschere, aus der das heiße Wasser kommt.
- **Echojäger – Schirm und Speer.** Augenlos, hängt senkrecht im Wasser. Zum Klicken **spannt er acht Rippenplatten zu einer
  Schüssel auf** und schickt den Lichtring los. Hat er etwas gehört, klappt er zu einem glatten Speer zusammen und schießt
  waagrecht los. Der Umriss verrät also immer, was gleich passiert.
- **Spaltenaal – ein Springteufel.** Flacher, breiter Bandkörper, unter dem Eis im Zickzack **wie eine Ziehharmonika
  gefaltet**. Vorn ein Maul wie eine Bärenfalle, das nach oben zeigt. Bricht das Eis, entfaltet er sich mit einem Ruck.
- **Röhrenwurmfeld – ein Wesen, viele Röhren.** Sieben bis neun Röhren verschiedener Höhe wie Orgelpfeifen, mit roten
  Federfächern. Sie ziehen sich als Welle von der Seite her zurück, von der man kommt. Der Kranz in der Mitte klappt zu.
- **Boss Schlotkrake – ein lebendes Schlotfeld.** Der Mantel trägt fünf rauchende Schornsteine, **ein einziges riesiges
  Schlitzauge** hinter einem Panzerlid öffnet sich nur, wenn er verwundbar ist. Die acht Arme sind verschieden: Greifer,
  Schaufel, Keule, Köderlaterne.

Vor dem Einbau kommen Vorschaubilder aus `tools/model_preview.py` an den Nutzer.
