# Entwurf: Vulkanwarte und Erdwärme-Generator (Io, Teil 13zk)

Status: **gebaut 23.12.2026** (Teil 13zk), freigegeben 23.12.2026 (Nutzer: 1A, 2 alle drei, 3A). Grundlage: Steckbrief [io.md](io.md), Entscheidungen 1A
(**Erdwärme-Generator**) und 3A (**Vulkanwarte** am Rand von Loki, halb in der Lava versunken). Gebaut wird nach „Schön
bauen“ (Skill `spacers-structures`).

**Geschichte:** Der letzte Posten der Expedition. Während die anderen auf [Europa](europa-bohrstation.md) tauchten, saßen
auf Io zwei Leute und zählten Ausbrüche. Als der Funk von Europa verstummte, blieben sie. Dann gab der Seeboden nach. Ihr
Logbuch schließt die Geschichte des Jupitersystems ab.

## Lage

**Einmal**, am Ostrand von Loki bei x ≈ 3.806, z ≈ −940. Der Rand liegt in jeder Welt gleich (acht geprüft): davor offene
Lava (y ≈ 44–50), dahinter die Schwefelebene, ≈ 20 Blöcke höher. Loki bricht nicht aus, die Warte bleibt also heil.
Auffindbar mit `/locate structure spacers:io_observatory`; das Europa-Logbuch nennt den Ort noch nicht, das Pult der
Kallisto-Basis könnte ihn nennen.

## Gestalt (≈ 45 × 35, vom Seegrund bis über die Ebene)

1. **Der Schirm:** ein flacher, runder Hitzeschild aus Keramik (Ø ≈ 23) auf einem Mast über allem, gegen fallendes Gestein
   gebaut, an zwei Stellen durchschlagen. Er ist die Silhouette: von der Ebene sieht man zuerst einen riesigen Pilz am Abgrund.
2. **Der Turm** aus drei runden Geschossen. Er stand auf Beinen im See und ist **weggesackt**: jedes Geschoss sitzt ein
   Stück tiefer und weiter draußen als das darüber. Oben Messraum mit Rundumfenster, in der Mitte Wohnen, unten Maschinen.
3. **Das unterste Geschoss liegt unter dem Lavaspiegel.** Eine Hälfte ist trocken, mit einem Fenster, hinter dem die Lava
   steht. In der anderen ist sie eingebrochen und zu Basalt erstarrt.
4. **Die Brücke** vom Kraterrand zum mittleren Geschoss ist abgerissen, die Lücke schafft man mit Ios Sprungkraft gerade so.
   Am Rand Landeplatz, Messgeräte, ein Rover.
5. **Der Ausleger:** ein Gitterarm, der weit über den See reicht, mit einer Messsonde am Seil.

Das eine Licht: der Widerschein der Lava im untersten Fenster.

## Erdwärme-Generator

Macht Strom aus Lava, die ihn berührt, ohne sie zu verbrauchen. Zum Vergleich: Solarpanel auf der Erde 20 FE/t, auf Io ≈ 4;
Ölgenerator 60 FE/t. Vorschlag: **bis 60 FE/t** auf Io, überall sonst (auch Venus, Erde, Nether) die Hälfte. Damit ist er
auf Io die natürliche Wahl, ersetzt den Ölgenerator aber nicht. Rezept aus Titan, Kupfer, Tellur und Akku.

Er läuft in der Warte schon (kaputt) und lässt sich nachbauen.

## Beute (nur vorhandene Items)

Logbuch, Schwefel, Tellur, Titan, Akku, Hitzeschutz-Vorlage (selten), Helium-3 (selten).

## Entscheidungen (Nutzer, 23.12.2026)

Gewählt: **große Maschine** (1A), wieder anwerfen **alles** (2a Generator, 2b Seismograf, 2c Ausleger), **Spawner** mit
Glutstern (3A).

**Frage 1 – Bauform des Generators:** (A, empfohlen) **große Maschine** (≈ 3 × 3 × 4, eigenes bewegtes Modell): eine
Wärmesonde hängt in die Lava, oben dreht sich die Turbine. (B) **ein Block**, der an Lava gestellt wird: schlicht, billig,
gut zum Stapeln.

**Frage 2 – Wieder anwerfen** (Mehrfachauswahl, empfohlen: alle):
(a) **Generator reparieren:** bringt Licht und Luft zurück, die Räume werden atembar.
(b) **Seismograf:** zeigt den nächsten Ausbruch in der Umgebung mit Richtung, Entfernung und Countdown. Danach
lässt er sich mitnehmen und wirkt überall auf Io und Venus.
(c) **Ausleger:** holt mit Strom alle paar Minuten eine Probe aus dem See (Schwefel, Olivin, selten Tellur).

**Frage 3 – Bewohner:** (A, empfohlen) ein Spawner einer der Io-Arten (13zl) im eingebrochenen Geschoss; bleibt leer, bis
13zl gebaut ist. (B) unbewohnt, nur das Gelände ist gefährlich.

## Technik

- Ein Bauteil auf festem Raster, Plan als reine Rechnung (`IoObservatoryLayout`, JUnit: Räume dicht, Brückenlücke
  springbar, jede Kiste erreichbar). Lavaspiegel und Rand direkt aus `IoTerrain`.
- Der Countdown kommt aus `IoTerrain.Patera.erupting`, für die Venus aus `VenusVolcanoes.phase`: nichts zu speichern.
- Trockene Räume unter dem Lavaspiegel brauchen eine Hülle, die Lava abhält (kein Holz, nichts Brennbares).
