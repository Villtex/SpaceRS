# Steckbrief: Kallisto

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9). Als landbarer Körper **freigegeben
18.12.2026** (Entscheidungen unten: 1B, 2A, 3A, 4A, 5A; Strahlung gibt es nicht).

Kallisto ist der **ruhige Stützpunkt im Jupitersystem**: weit draußen, mit wenig
Schwerkraft und Eis im Boden. Er ist der am dichtesten verkraterte Körper des Sonnensystems und sieht auf den ersten
Blick aus wie ein dunkler Mond. Dreierlei soll man im Spiel sehen, was der Mond nicht hat: **Jupiter riesig und
feststehend am Himmel**, das **Ringbecken Valhalla** (helle Mitte, Ringe aus Steilstufen über Tausende Blöcke) und
**Felder heller Eiszacken**, die übrig bleiben, wenn das Eis um sie herum verdampft.

| | |
|---|---|
| Dimension | `spacers:callisto`, Höhe −64…320 wie Mond und Merkur |
| Schwerkraft | **1,24 m/s²** für Schiffe (0,13 g, etwas weniger als der Mond); Lebewesen wie auf dem Mond (Variante B: echt, Sprung gedämpft) |
| Atmosphäre | keine (echt nur eine Spur CO₂; Dichte 0, nicht atembar); kein Wiedereintritt, kein Hitzeschild nötig |
| Temperatur | Tag **−110 °C**, Nacht **−190 °C** (echt 165 K bzw. 80 K). Der Anzug hält bis −200 °C: er reicht, ohne Anzug ist es tödlich |
| Tag und Nacht | **60 Minuten** (30 Tag, 30 Nacht; echt gebunden an den Umlauf: 16,7 Erdtage) |
| Himmel | schwarz, Sterne auch am Tag. **Jupiter steht fest** am Himmel, ≈ 23° breit (Abstand 15.000 : Radius 3.000) mit seinen Bändern und Phasen; Zenit bei x = 0, auf der Rückseite hinter dem Horizont (wie der Mars über Phobos). Sonne **0,45×** so groß wie auf der Erde (Abstand 110.000 : 50.000), die anderen Monde als kleine Scheiben |
| Sonnenstrom | ein Viertel (wie beim Jupiter; Tellur-Panel gleicht teilweise aus) |
| Weltraumgrenze | y = 600 → Systemraum (wie Mond und Merkur) |
| Anflug | ohne Atmosphäre wie beim Mond: Übergang in der Kugel 60 Blöcke über der Oberfläche (Radius 760), kein Plasma |
| Umfang | 35.000 Blöcke (Radius 700, Verhältnis wie bei den anderen Körpern): x −17.500…17.500 ↔ Länge, z −8.750…8.750 ↔ Breite; Weltgrenze 35.000 × 35.000; über ±7.700 in z Polgebiet |
| Im Systemraum | wie freigegeben: Abstand 15.000 zu Jupiter, Radius 700, Umlauf 4,4 h, Startwinkel 270°, Farbe `#5E564E` |

## Gelände

Nach Recherche zum echten Kallisto (Quellen unten). Höhenfeld in Java (`world/CallistoTerrain`, rein rechnerisch,
JUnit), Krater mit dem vorhandenen Krater-Code des Mondes. Maßstab echt ≈ 2,3 Blöcke je km.

- **Kraterebene** überall (echt gesättigt: kein Krater passt mehr dazwischen, ohne einen alten zu löschen): flach um
  y 64–90, Krater dicht an dicht, aber **flacher als auf dem Mond** (Tiefe ≈ ein Zehntel des Durchmessers, die
  Eiskruste gibt nach). Wenige **kleine** Krater (echt durch Verdampfen und Schutt verwischt); große Krater mit
  **Zentralgrube** statt Zentralberg.
- **Valhalla** (einmal, an der echten Stelle 14° N, 56° W): **helle, flache Mitte** (echt 600 km → Ø ≈ 1.400 Blöcke)
  aus hellem Eis, darum **Ringe aus Steilstufen und Gräben** bis ≈ 4.000 Blöcke vom Mittelpunkt, nach außen weiter
  auseinander. Von oben und aus dem All als helles Auge mit Ringen zu sehen. Größe → Entscheidung 3.
- **Asgard** (einmal, 32° N, 140° W): das zweite Ringbecken, kleiner (echt Ø 1.600 km → ≈ 3.700 Blöcke mit den Ringen).
- **Palimpseste:** helle, flache, runde Flecken ohne Kraterrand (alte Krater, die das Eis eingeebnet hat), Ø 100–400.
- **Kraterketten** (Catenae, echt aus zerbrochenen Kometen wie Gipul Catena): vier bis sechs gerade Reihen aus 10–25
  gleich großen Kratern (Ø 30–80), 600–1.400 Blöcke lang.
- **Eiszacken** (echt 80–100 m hohe „Knobs“): Felder spitzer Zacken, 8–25 Blöcke hoch, Ø 4–10, unten von dunklem
  Schutt umgeben, oben mit hellem **Reif**. Dicht in den alten Gebieten zwischen den großen Becken, selten in Valhalla.
- **Reif** auf Kraterrändern und Zacken (echt: Eis schlägt sich auf den kalten Höhen nieder, die Senken bleiben dunkel):
  so entsteht das typische Bild aus dunklem Boden mit weißen Rändern.
- **Polgebiet** (|z| > 7.700): wie die Kraterebene, aber mehr Reif, auch in den Senken.
- Oberste 1–3 Blöcke **dunkler Kallisto-Staub** (Schaufel), darunter **Eisgestein** (Fels und Eis gemischt,
  Hauptgestein), unten Grundgestein. Der Ozean liegt echt über 100 km tief: im Spiel keiner. Keine Höhlen (wie der Mond).
- Neue Blöcke: Kallisto-Staub, Eisgestein, Reif (dünne Schicht wie Schnee), helles Becken-Eis (Valhalla-Mitte,
  Palimpseste); Texturen im Stil des Mods (`spacers-style`).

## Regeln der Dimension

- Wasser gefriert beim Ausgießen sofort zu Eis (−110 °C auch am Tag), Lava fließt.
- Betten wie auf dem Mond. Kein Wetter.

## Werte für den Fortschritt

| | |
|---|---|
| Rohstoffe | **Eisgestein + Eimer → Wassereimer** (wie Mondeis, überall statt nur am Pol): Wasser für Elektrolyseur und Sauerstofferzeuger ohne Rückflug. Kein neuer Rohstoff (Entscheidung 2A) |
| Gefahren | Kälte (Anzug nötig, aber genug), schwacher Sonnenstrom (Nachtstrom aus Akkus), lange Stürze bei geringer Schwerkraft fühlen sich harmlos an. Bewusst ruhig: Kallisto ist der Ort zum Bauen |
| Kreaturen | eigener Entwurf mit zwei bis drei ruhigen Arten im Eis (Entscheidung 4A, Skill `spacers-creatures`) |
| Bauwerke | verlassene Forschungsbasis, eigener Entwurf (Entscheidung 5A, Skill `spacers-structures`) |
| Rolle im Fortschritt | **siebtes Ziel**, nach dem Jupiter (Entscheidung 6A dort). Mit dem Hochleistungstriebwerk leicht zu erreichen (Start bei 0,13 g kostet wenig); Wasserstoff holt man am Jupiter. Kallisto ist der **Stützpunkt** für die inneren Monde: Wasser aus dem Boden, Platz für eine Basis |

## Entscheidungen (Nutzer, 18.12.2026: 1B, 2A, 3A, 4A, 5A)

1. **Länge von Tag und Nacht:** (A) wie die Overworld, 20 Minuten. (B, empfohlen) **60 Minuten** wie auf dem Merkur:
   mit schwachem Sonnenstrom plant man den Strom um die Nacht herum. (C) noch länger.
2. **Neuer Rohstoff:** (A, empfohlen) kein neuer Rohstoff, nur Wasser aus dem Eisgestein: Kallisto ist der
   Stützpunkt, nicht die nächste Stufe. (B) **Tholin** (dunkle, kohlenstoffreiche Ablagerung im Staub der Senken,
   Schaufel); die Verwendung wird dann mit dem Nutzer festgelegt.
3. **Valhalla:** (A, empfohlen) **echt groß** (Mitte Ø 1.400, Ringe bis 4.000) und dazu Asgard. (B) nur Valhalla.
   (C) beide auf die Hälfte verkleinert.
4. **Kreaturen:** (A) eigener Entwurf mit zwei bis drei Arten (ruhig, im Eis). (B, empfohlen) **keine**: Kallisto ist
   der tote, stille Mond und damit der sichere Stützpunkt; Leben gibt es am Jupiter, auf Europa und Io.
5. **Bauwerke:** (A, empfohlen) eigener Entwurf: eine **verlassene Forschungsbasis** (Wohnmodul, Reaktor,
   Treibstoffanlage, Landeplatz), die man wieder anwerfen kann, nach dem Vorbild der NASA-Studie HOPE. (B) keine.

## Teile

- **13za Kallisto-Gelände:** Dimension, Körper im Datapack, Himmel mit feststehendem Jupiter, Blöcke, Höhenfeld mit
  Kraterebene, Kraterketten, Eiszacken, Reif, Valhalla und Asgard; Eisgestein → Wasser.
- **13zb Forschungsbasis:** Entwurf `kallisto-forschungsbasis.md`, gebaut 18.12.2026.
- **13zc Kallisto-Kreaturen:** erst Entwurf `docs/planeten/kallisto-kreaturen.md` zur Auswahl, dann bauen; eine Art kommt in den leeren Spawner im aufgerissenen Labor der Forschungsbasis (13zb).

Quellen: [Callisto Facts (NASA)](https://science.nasa.gov/jupiter/jupiter-moons/callisto/facts/),
[Callisto (Space.com)](https://www.space.com/16448-callisto-facts-about-jupiters-dead-moon.html),
[Callisto (HyperPhysics)](https://hyperphysics.gsu.edu/hbase/Solar/callisto.html),
[HOPE-Studie (NASA NTRS)](https://ntrs.nasa.gov/citations/20040005901).
