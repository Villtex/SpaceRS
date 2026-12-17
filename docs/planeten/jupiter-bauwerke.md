# Entwurf: Jupiter-Bauwerke (Teil 13y1 und 13y2)

Status: **freigegeben** (Nutzer, 17.12.2026). Auswahl: Versunkene Sonde, Gasraffinerie, Blitzkraftwerk, Wrack im
Zyklonauge, Polarlicht-Observatorium; Kometenbrocken und Messbojen entfallen. Bauhöhe bis 1.000 (Frage 2B),
Raffinerie wieder anwerfbar und später mit Gegnern (3B und 3C), Raffinerie in den braunen Wolken bei y 400.
Grundlage: Steckbrief `jupiter.md`, Abschnitt „Später“; Entwurf `jupiter-fleck.md` Frage 3A.

Jupiter hat keinen Boden. Alles, was hier steht, schwebt. Eine frühere Expedition (wie auf der Venus) hat eine Sonde
hinabgeschickt, im stillen Auge des Roten Flecks eine Raffinerie an einen Heißgasballon gehängt, Blitze geerntet, über
den Polen das Polarlicht beobachtet und einen Tanker an einen Zyklon verloren. Gebaut wird nach „Schön bauen“ (Skill
`spacers-structures`), jeweils mit nur einem Licht und deutlich anders als die Wolkenstation der Venus (dort mehrere
Traggasballons über einem Deck).

## Bauhöhe

Die Dimension reicht bisher wie die Oberwelt von y −64 bis 320 (Teil 13u). Sie wird bis zur Weltraumgrenze angehoben
(oberste Blockebene ≥ 1.000), damit Bauwerke in allen Schichten stehen können. Leere Abschnitte kosten wenig; vorhandene
Jupiter-Chunks sind leer. Prüfen: Schiffe, Nebel, Schwerkraft und Weltraumgrenze bei y 1.000 unverändert; Blöcke über
y 320 lassen sich setzen.

## 1. Versunkene Sonde (klein, verstreut)

Vorbild: die Galileo-Sonde (1995): Hitzeschild abgeworfen, am Fallschirm durch die Wolken, nach 58 Minuten bei 22 bar
und über 150 °C verstummt.
- **Lage:** y 85–110, knapp über der Druckgrenze, darunter glüht der rote Nebel. Wer sie erreichen will, muss tief
  tauchen (Hagel, Blitze, Hitze) und bei 2,4 g wieder herauskommen.
- **Gestalt (≈ 5 × 9 × 5 mit Schirm):** Kegelstumpf aus Titan-Hüllenplatten mit Hitzeschild-Kacheln unten, Antenne,
  darüber der Fallschirm als offene Kuppel aus einzelnen weißen und orangen Bahnen mit Leinen (Ketten). Die Unterseite
  ist angeschmolzen (Magma, schwarzer Stein), ein Teil abgerissen. Das eine Licht: ein schwach glimmendes Signal an
  der Antenne.
- **Abwechslung:** gekippt in 8 Richtungen, Schirm ganz oder zerrissen, Trümmer darunter.
- **Beute** (`chests/jupiter_probe`): Helium-3-Proben, Titan, Hitzeschild-Kacheln, Kohlefaser, Flüssigwasserstoff-
  eimer; selten Hitzeschutz.
- **Häufigkeit:** etwa eine je 2.000 × 2.000 Blöcke (die Welt ist 150.000 × 75.000).

## 2. Verlassene Gasraffinerie im Auge des Roten Flecks (groß, einmal)

Vorbild: Pläne für Heißluftballons auf Riesenplaneten: In Wasserstoff-Helium-Luft trägt nur erhitzter Wasserstoff,
also eine einzige, sehr große, unten offene Hülle über einem Brenner.
- **Lage:** einmal, Mitte des Flecks (x 0, z 9.200), Deck bei **y ≈ 400** in den braunen Wolken (roter Nebel, im Auge
  still, Sicht 64).
- **Gestalt (≈ 50 × 60 × 50):** oben die Ballonhülle als riesige, unten offene Kuppel aus weißem und orangem Beton
  mit Gurtnähten; darunter am Hüllenmund der Brenner (Gitter, Magmablöcke, erloschene Feuer, eine letzte Glut als
  einziges Licht). An Ketten hängt das Raffineriedeck: Tankreihe aus Titan-Treibstofftanks, Verdichter (Maschinen-
  gehäuse), Rohre, darunter **Schöpfertrichter** (Gasschöpfer an langen Auslegern), Steuerhaus (dicht, Schleuse,
  Kiste), Andockplatz mit gelbem Rand für ein Schiff. Verlassen: ein Tank geplatzt, ein Ausleger abgebrochen, Fässer.
- **Beute** (`chests/jupiter_refinery`): viel Helium-3, Flüssigwasserstoff, Titan, Gasschöpfer, Kohlefaser.
- **Wieder anwerfen (3B):** Brenner mit Treibstoff anzünden; solange er brennt, füllt die Raffinerie die Tanks eines
  angedockten Schiffs langsam mit Wasserstoff und eine Kiste mit Helium-3: eine Tankstelle ohne Fliegen. Die Glut wird
  zum hellen Feuer.
- **Gegner (3C):** kommen später mit den Jupiter-Kreaturen dazu (eigener Entwurf).

## 3. Blitzkraftwerk (Wasserwolken, selten)

- **Lage:** y 150–240 in den Wasserwolken, etwa eines je 4.000 × 4.000 Blöcke.
- **Gestalt:** senkrechter Mast (≈ 40 hoch) mit Blitzableiter-Kronen oben und unten, Isolatoren aus Glas, Ketten nach
  außen; in der Mitte ein dichtes Haus mit Akkureihen. Blitze schlagen alle paar Sekunden in die Krone ein, das ist das
  Licht, das man im dunklen Nebel von weitem sieht.
- **Beute:** die Akkus im Haus laden sich bei Einschlägen auf; dazu Kiste mit Kabeln, Redstone, Kupfer.

## 4. Wrack im Zyklonauge (Polgebiet)

- **Lage:** im Auge polarer Zyklone (13x), y 400–600; je Wirbel höchstens eins (nicht auf dem Pol-Streifen).
- **Gestalt:** großer Tanker der Expedition, schief, Triebwerke abgerissen, Tankreihe aufgeplatzt. Der Aufwind im Auge
  hält ihn seither in der Schwebe; man erreicht ihn am leichtesten, wenn man sich vom Sog hineinziehen lässt.
- **Beute:** Treibstoff, Titan-Triebwerksteile, Logbuch.

## 5. Polarlicht-Observatorium (über den Wolken, Polgebiet, wenige)

- **Lage:** y 850–950 ab 70° (|z| ≥ 29.000), unter dem Polarlicht.
- **Gestalt:** kleine Kuppel auf einem Gerüst mit Fernrohr (Kupfer, Fernrohr-Blöcke) und Solarpanelen; dicht mit
  Schleuse, Bett und Vorräten: ein Rastplatz über den Wolken.
- **Beute:** Sauerstoffflaschen, Bauplan, Karte zur Raffinerie.

## Finden

Im Nebel sieht man 24–64 Blöcke weit. Jedes Bauwerk hat ein Licht; Raffinerie und Zyklonwracks liegen an bekannten
Stellen (auf der Kugel sichtbar). Ein Peilsignal im Schiffs-HUD ist nicht vorgesehen.

## Entfallen

Kometenbrocken (Kette nach Shoemaker-Levy 9) und Messbojen mit Logbüchern: vom Nutzer nicht gewählt.

Quellen: [Galileo-Sonde (JPL)](https://www.jpl.nasa.gov/news/galileo-probe-suggests-planetary-science-reappraisal/),
[Shoemaker-Levy 9 (NASA)](https://science.nasa.gov/solar-system/comets/p-shoemaker-levy-9/).
