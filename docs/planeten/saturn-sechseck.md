# Entwurf: Das Gerippe im Auge des Sechsecks und die Cassini-Boje (Saturn, Teil 13zv)

Status: **gebaut 25.12.2026** (Umsetzung: `docs/ENTWURF.md` Abschnitt 12), freigegeben (Nutzer, 25.12.2026: „was Creepies“, daraus **Gerippe**; von den Vorschlägen zum Anwerfen **nur die Windorgel**; Cassini-Boje
ja). Grundlage: Steckbrief [saturn.md](saturn.md), Entscheidung 5A. Gebaut wird nach „Schön bauen“ (Skill `spacers-structures`).

**Der Ort:** Das Auge ist ein runder, stiller Schacht von 700 Blöcken Durchmesser mitten im Sechseck. Es gibt keinen Boden, kein Licht und
keinen Strom, auch nicht zum Anschalten. Man hört nur Töne.

## Das Gerippe

Das Skelett eines Wesens, 120 Blöcke lang, das niemand kennt. Es hat keine Beine, dafür **sechs Arme** und sechs Augenhöhlen. Es hängt
unterhalb des Schachtrands; man sieht es erst, wenn man über dem Auge steht: etwas Bleiches auf schwarzem Grund.

1. **Die offene Hand:** Fünf Arme hängen schlaff in die Tiefe. Der sechste ist ausgestreckt, **die Hand liegt offen da, Handfläche nach oben**.
   Sie ist der Landeplatz. Über die Unterarmknochen geht man hinein.
2. **Der Brustkorb:** acht Rippenpaare wölben sich wie ein Kirchenschiff über einem Boden aus **getrockneter Haut**, straff wie ein
   Trommelfell (54 × 42). Hier wird gekämpft; zwischen den Rippen steht die Haut als Kante hoch, damit niemand abrutscht.
3. **Der Schädel** hängt an einem Hals, der sich zurückbiegt: Er **schaut in seinen eigenen Brustkorb hinein**. Wohin man dort auch geht, sechs
   leere Augenhöhlen sehen einen an.
4. **Die Windorgel** steht dazwischen: sechs hohle Knochen, verschieden lang, jeder mit einer Öffnung und 1 bis 6 Kerben. Der Wind spielt
   von selbst darauf.
5. **Die Kabine:** ein kleiner Kasten der Expedition, hinten im Brustkorb festgemacht. Die Tür ist **von außen verriegelt**.

**Windorgel:** Jede Pfeife klingt, wenn man sie anbläst (Rechtsklick), und nennt ihre Kerben. In der Reihenfolge aus dem Logbuch (drei, sechs, eins,
fünf, zwei, vier) antwortet jemand: der [Organist](saturn-boss.md). Beliebig oft.

**Geschichte:** Ein Einzelner kam vor Jahren, um herauszufinden, warum ein Sturm sechs Ecken hat. Sein Logbuch zählt Arme. Die letzte Seite
ist von anderer Hand: Die Sechs vom [Hafen](titan-hafen.md) kamen auf dem Weg nach Triton vorbei und flogen sofort weiter.

**Beute** (nur vorhandene Items): Logbuch, viel Helium-3, Titan, Kohlefaser, Akku, Sauerstoffflaschen, selten ein Düsenrucksack.

## Die Cassini-Boje

**Cassini** verglühte am 15. September 2017 hier in den Wolken, nach dreizehn Jahren am Saturn. An der echten Eintrittsstelle (9° Nord, 53°
West; x −19.832, z −3.512) schwebt über den Wolken eine kleine Gedenkboje: ein Ballon, darunter ein Nachbau der Sonde mit ihrer großen weißen
Antenne, ein Steg mit einer Tafel mit den echten Daten und eine Kiste mit einem Kompass zum Gerippe.

## Technik

- Beide sind weitere Arten von `jupiter_build` (`world/JupiterBuild`) an festen Orten, mit `/locate`. Das Gerippe ist in jeder Welt gleich: Knochen als
  dicke Linien, einmal in ein Gitter gerechnet (`SkeletonLayout`). JUnit: Weg von der Hand bis zur Kabine zu Fuß, Kampfboden ohne Loch.
- Pfeifen sind unzerstörbar, damit man den Boss immer rufen kann.
