# SpaceRS – grober Entwurf

Stand: 03.12.2026 · Status: **Entwurf. Grundansatz entschieden: B (Schiffswerft)**, weitere Fragen offen (Abschnitt 10)
Recherche mit Quellen: [`RECHERCHE.md`](RECHERCHE.md) · Werkzeuge, Skills, Plugins: [`WERKZEUGE.md`](WERKZEUGE.md)

## 1. Idee

Raumschiffe aus **echten Blöcken** frei bauen und damit **ohne Ladebildschirm und ohne Planeten-Auswahlmenü** vom Boden
durch die Atmosphäre in den Weltraum und weiter zu anderen Planeten fliegen. Minecraft **26.3**, **NeoForge**.

Vorbild für das Gefühl: Create Aeronautics (Schiffe aus Blöcken, auf denen man herumläuft) plus die Weltraum-Addons
dafür (VS Genesis, Create Universal, Star Wars Worlds), die Schiffe per Höhe in den Weltraum und per Einflug auf Planeten
bringen.

## 2. Warum es den Mod braucht

- Für 26.3 gibt es **weder Create, Create Aeronautics, Sable noch Valkyrien Skies** offiziell (Stand Ende Nov. 2026;
  nur inoffizielle Ports, VS2 höchstens bis 26.2). Alle Mods, die heute „Schiff aus Blöcken fliegt ins All“ können,
  hängen an diesen Bibliotheken und bleiben auf 1.21.1.
- Die Weltraum-Mods, die es für 26.3 gibt (**Nerospace**, **NTM NEXT: Space**), arbeiten mit Raketen-Items bzw.
  vorgefertigten Raketen und Zielauswahl – nicht mit frei gebauten Schiffen.
- → Auf 26.3 ist die Lücke offen. SpaceRS bringt Schiffsbau, Physik und Weltraum in **einem** Mod ohne Create.

## 3. Ziele, Nicht-Ziele, Anti-Ziele

**Ziele**
- Schiff = frei gebaute Blöcke beliebiger Form. Masse, Schub, Treibstoff, Wendigkeit ergeben sich aus den verbauten Blöcken.
- Durchgehender Flug Boden → Atmosphäre → All → anderer Planet → Landung. Dimensionswechsel werden versteckt
  (Atmosphärengrenze, Wiedereintritt), nie als Menü.
- Mehrere Spieler an Bord, mehrere Schiffe gleichzeitig, Server-tauglich.
- Planeten und Sternsysteme datengetrieben (Datapacks), damit Modpacks eigene Welten ergänzen können.

**Nicht-Ziele (vorerst)**
- Echte Bahnmechanik wie KSP (Umlaufbahnen, Hohmann-Transfers) und Delta-v-Planung. Flug ist arcadig mit echter
  Trägheit (entschieden, Frage 10.2).
- Create-Kompatibilität – erst, wenn Create für 26.x erscheint.
- Fabric/Forge. Nur NeoForge.

**Anti-Ziele (wäre ein Fehlschlag, auch wenn es technisch läuft)**
- Planetenwahl per Menü als einziger Weg zu reisen.
- Ein Mod, der nur mit einem Dutzend Pflichtabhängigkeiten startet.
- Übergänge, die sich wie Ladebildschirme anfühlen.

## 4. Spielablauf (Kernschleife)

1. Rohstoffe abbauen → Raumfahrt-Bauteile herstellen (Steuerstand, Triebwerke, Tanks, Hitzeschild, Lebenserhaltung).
2. Schiff frei auf dem Boden bauen, Steuerstand aktivieren → das Schiff wird zu einem beweglichen Objekt.
3. Abheben: Schub muss das Gewicht übersteigen. Flug durch die Atmosphäre (Luftwiderstand, Wind/Wetter).
4. Über der Bauhöhe wird die Luft dünner, der Himmel schwarz, Sterne erscheinen, unten die Planetenkrümmung.
   Ab der Weltraumgrenze → Übergang in den Weltraum des Sternsystems.
5. Im All: Planeten, Monde und die Sonne sind sichtbar und direkt anfliegbar. Asteroiden zum Abbauen, Stationen.
6. In die Atmosphäre eines Planeten einfliegen → Wiedereintritt (Hitze, Plasma-Effekt) → Ankunft in der Planeten-Dimension
   hoch über **genau der Stelle, die man angeflogen hat**.
7. Landen, erkunden, neue Rohstoffe → bessere Triebwerke/Treibstoffe → weiter entfernte Ziele.

Optional, nie Pflicht: Navigationscomputer mit Kursmarkern im HUD, Autopilot, Sprungantrieb als Endgame-Abkürzung.

## 5. Kernstück: Schiffe aus echten Blöcken – Ansätze

Das ist die wichtigste und teuerste Entscheidung. Alles andere (Planeten, Lebenserhaltung, Inhalte) baut darauf auf.

### A) Kontraption: Blöcke werden beim Start zum Objekt, beim Landen wieder zu Blöcken

So machen es Create-Kontraptionen, Starflight Innovation (MIT, Code lesbar) und früher Archimedes' Ships.
Beim Aktivieren werden die Blöcke per Flood-Fill eingesammelt, aus der Welt entfernt und in einer Entity gespeichert,
die sie zeichnet und mit der man kollidiert. Beim Landen/Abkoppeln werden sie wieder gesetzt.

- \+ Wenige Eingriffe in Vanilla (wenige Mixins), robust, verträglich mit Sodium und anderen Mods.
- \+ Dimensionswechsel einfach: Entity samt Passagieren teleportieren.
- − Während des Flugs sind es keine echten Blöcke: Maschinen laufen nicht (höchstens nachgebildet), Kisten nur über
  Umwege, Bauen/Abbauen am fliegenden Schiff geht nicht.
- − Lange Reisen fühlen sich „tot“ an; eine Station ist ein „abgestelltes“ Schiff, das man erst wieder zu Blöcken macht.
- Aufwand: **mittel**.

### B) Schiffswerft („Sub-Level“): Blöcke bleiben immer echte Blöcke und werden verschoben dargestellt

So machen es Valkyrien Skies 2 und Sable (Basis von Create Aeronautics). Die Blöcke eines Schiffs liegen als ganz
normale Blöcke in reservierten Chunks weit draußen in derselben Welt („Werft“). Eine Lage (Position + Drehung) sagt, wo
das Schiff gerade ist; Darstellung, Klicks, Kollision und Physik rechnen zwischen Werft und Welt um.

- \+ Alles funktioniert an Bord: Maschinen, Redstone, Kisten, Farmen, Bauen und Abbauen **während** des Flugs.
  Eine Station ist einfach ein Schiff ohne Triebwerke.
- \+ Genau das Gefühl von Create Aeronautics.
- − Viele Eingriffe: Darstellung, Treffer-/Klickberechnung, Reichweitenprüfung des Servers, Kollision und Mitbewegen
  von Spielern, Chunk-Übertragung an Spieler in Schiffsnähe, Licht, Sounds/Partikel.
- − Mehr Konfliktpotenzial mit anderen Mods (Sodium, Iris). Dimensionswechsel = Werft-Chunks in die andere Welt umziehen.
- Aufwand: **hoch bis sehr hoch**.

### Verworfen: auf VS2, Sable oder Create Aeronautics aufbauen

Für 26.3 nicht vorhanden. VS2 gibt es nur inoffiziell bis 26.2 (LGPL-3.0). Sable gibt es nur für 1.21.1 und steht unter
der **PolyForm Shield**-Lizenz mit Konkurrenzverbot – ein eigener Schiffsmod darf von dort keinen Code übernehmen.

### Entscheidung (03.12.2026): B

**B, in Stufen, mit drei Vereinfachungen für den Anfang** (Vereinfachungen sind Vorschlag):

1. **Eigener Schiffs-Renderer:** Das Schiff wird von uns selbst zu einem Mesh gebaut und mit seiner Lage gezeichnet
   (neu gebaut nur bei Blockänderungen), statt den Vanilla-Chunk-Renderer zu verbiegen. Weniger Konflikte mit Sodium.
2. **Eigene, einfache Physik in Java:** Starrkörper (Masse, Trägheit, Kräfte an Positionen – wie Starflight) und
   Voxel-Kollision gegen Gelände. Keine native Bibliothek; **Jolt** über jolt-jni (MIT) bleibt Option, falls nötig.
3. **Erster Meilenstein nur mit Gieren** (Drehung um die Hochachse) plus optischer Neigung; volle sechs Freiheitsgrade
   danach. Die Kollision gedrehter Schiffe ist dadurch anfangs deutlich einfacher.

Begründung: Bei direktem Flug zwischen Planeten verbringt man Minuten an Bord. Ein lebendes Schiff (Sauerstoff, Energie,
Farmen, Werkbank, Bauen im Flug) ist genau das, was SpaceRS von Nerospace und NTM unterscheidet.
Ehrlich zum Aufwand: Schon „ein Floß bewegt sich, man steht darauf und kann Blöcke setzen“ ist ein großer Brocken.
Deshalb vor der Festlegung ein **Wegwerf-Prototyp (Spike)** für das riskanteste Stück von B (Meilenstein M1).

## 6. Weltraum und Planeten (Vorschlag)

**Ebenen:** Planeten-Dimension (Oberfläche) ⇄ Sternsystem-Raum (eine leere Dimension je System) ⇄ (Sprung, Endgame)
anderes System. Es gibt keine eigene „Orbit-Dimension“ je Planet – der Orbit liegt im Systemraum direkt am Planeten.

**Aufsteigen:** Schiffe können über die Bauhöhe hinaus fliegen (die Lage des Schiffs ist frei, nur die Werft-Blöcke
liegen innerhalb der Bauhöhe). Ab einer pro Planet einstellbaren Höhe (Vorschlag Overworld y ≈ 1000) Übergang in den
Systemraum, direkt über dem Punkt der Planetenkugel, der der x/z-Position entspricht.

**Systemraum:** leere Welt. Planeten und Sonne werden als Kugeln gezeichnet (Textur aus dem Datapack oder aus der
Biomkarte des Planeten erzeugt), Monde umkreisen langsam. Maßstab stilisiert (z. B. Planetenradius 1.000–3.000 Blöcke,
Abstände 20.000–200.000 Blöcke). Asteroidengürtel als echte schwebende Felsen zum Abbauen.

**Landen:** In die Atmosphärenkugel einfliegen → Wiedereintritt → Planeten-Dimension. Eintrittspunkt (Breite/Länge)
↔ x/z auf dem Planeten; der Planet hat eine Weltgrenze passend zu seinem Umfang. Man landet also dort, wo man hinzielt,
und startet man von x/z, kommt man an der passenden Stelle der Kugel heraus.

**Übergänge verstecken:** Ziel-Chunks vor dem Wechsel laden lassen; der Wechsel passiert hinter dem Wolken-/Plasma-Effekt.

**Geschwindigkeit im All:** Schnelle Schiffe würden viele leere Chunks laden. Vorschlag: leerer Generator ohne
Speichern leerer Chunks, begrenzte Reisegeschwindigkeit, Reiseantrieb für große Strecken. Später evtl. „Blasen“-System
(Schiffe weit weg voneinander leben in eigenen Bereichen). Offene technische Frage.

**Daten (Datapack), Entwurf einer Planetendatei:** Name, Dimension, Elternkörper und Umlauf (Abstand, Periode),
Darstellungsradius, Textur, Schwerkraft, Atmosphäre (Dichte, atembar, Temperatur), Weltraumgrenze, Himmelsfarben,
Gefahren. Schwerkraft für Lebewesen über das Vanilla-Attribut `gravity`, für Schiffe in der eigenen Physik.

## 7. Inhalte (Ideensammlung, grob nach Priorität)

**Schiffsbau**
- Steuerstand: definiert das Schiff, Sitz, Steuerung (WASD, hoch/runter, rollen, Maus), Flugassistent
  (Trägheitsdämpfer an/aus wie in Space Engineers).
- Triebwerke: chemisch (Raketentreibstoff) → Ionen (Strom, schwach, effizient) → später Fusion. Schub in Blickrichtung,
  Flammen/Partikel, ggf. GeckoLib-Animation.
- Treibstofftanks (Kapazität je Block, alle Tanks eines Schiffs bilden einen gemeinsamen Vorrat).
- Gyroskop / Reaktionsrad (Drehmoment), Steuerdüsen.
- Hitzeschild (Wiedereintritt), Landestützen, Andockport (Schiffe koppeln, Stationen).
- Masse aus Blöcken (Dichte über Block-Tags; Wolle leicht, Metall schwer, sinnvoller Standardwert).

**Lebenserhaltung**
- Sauerstoff in abgeschlossenen Räumen (Flood-Fill wie Ad Astra/Galacticraft), Sauerstofferzeuger, Lecks bei Löchern.
- Raumanzug (GeckoLib-Rüstung), Sauerstoffflaschen, Jetpack für Außeneinsätze.
- Temperatur je Planet, künstliche Schwerkraft an Bord.

**Energie** – Solarpaneele (Leistung ~ 1/Abstand² zur Sonne, wie Starflight), Batterien, Generatoren, später Reaktor.
Über die NeoForge-Transfer-API, damit andere Mods andocken können.

**Navigation** – HUD (Geschwindigkeit, Höhe, Schub/Gewicht, Treibstoff), Planetenmarker im All, optional
Navigationscomputer mit Kursanzeige/Autopilot, Sprungantrieb im Endgame, Teleskop zum Entdecken von Planeten.

**Welten (Startvorschlag)** – Mond (geringe Schwerkraft, keine Luft, Krater), Mars (dünne Luft, Staubstürme, Polareis),
Venus (dichte heiße Atmosphäre, hoher Luftwiderstand), Asteroidengürtel; später Gasriese mit Eismond, zweites System.
Terrain per Datapack (Noise-Einstellungen, Biome), TerraBlender gibt es für 26.3.

**Stationen** – Schiff ohne Triebwerke plus Ankerblock.

## 8. Technik

| Thema | Wahl |
|---|---|
| Plattform | Minecraft 26.3, NeoForge 26.3.0.11x (noch Beta-Kennzeichnung), Java 25 |
| Build | ModDevGradle 2.0.148, mojmap, ein Loader (wie SQ-Nuclear-263) |
| Bibliotheken | GeckoLib 5.5.7 (Anzüge, Triebwerke, Kreaturen); JOML (in MC) für die Mathematik; keine native Bibliothek in Stufe 1 |
| Optional (gibt es für 26.3) | JEI, Jade, CC:Tweaked (Schiffscomputer/Autopilot in Lua), Sodium (Kompatibilitätstest), Distant Horizons (Planeten aus großer Höhe) |
| Mixins | nötig für Ansatz B; alle in einem Paket, jeder mit kurzem Kommentar, wofür |
| Mod-ID / Paket | Vorschlag `spacers` / `de.spacers` (Frage 10.4) |

**Größte technische Risiken bei B**
1. Verschobene Blöcke in 26.3 zeichnen (Retained-Mode, Submit-Pipeline, GPU-Puffer) und mit Sodium/Iris vertragen.
2. Klicks und Treffer auf dem Schiff (Strahl in Schiffskoordinaten umrechnen, Reichweitenprüfung am Server).
3. Spieler auf einem gedrehten, bewegten Schiff: Kollision und Mitbewegen ohne Zittern.
4. Werft-Chunks an Spieler in der Nähe des Schiffs schicken (nicht in der Nähe der Werft).
5. Dimensionswechsel mit Schiff und Passagieren ohne Ruckeln.
6. Hohe Geschwindigkeit im All (Chunk-Last am Server).

## 9. Meilensteine (grob)

| | Inhalt | Fertig, wenn |
|---|---|---|
| M0 | Projektgerüst: Gradle, leerer Mod, Skills übernommen | Server und Client starten mit dem Mod |
| M1 | **Spike** Schiffswerft: ein Floß aus Blöcken bewegt sich per Befehl | man steht darauf, fährt mit, setzt/baut Blöcke ab |
| M2 | Steuerbares Schiff: Steuerstand, Triebwerke, Masse/Schub, Schwerkraft, Gelände-Kollision, Speichern | Start, Flug, Landung in der Overworld |
| M3 | Ins All: Weltraumgrenze, Systemraum, Himmel/Planeten-Darstellung, Rückkehr | Overworld → All → zurück ohne Menü |
| M4 | Zweiter Himmelskörper: Mond, Anflug, Wiedereintritt, Landung am Zielpunkt | Overworld → Mond → Overworld |
| M5 | Überleben: Sauerstoff, Anzug, Schwerkraft, Temperatur | Mond ohne Anzug tödlich, mit Anzug/Station machbar |
| M6 | Fortschritt: Rohstoffe, Rezepte, Treibstoffkette, Energie, Mars/Venus, Asteroiden | durchspielbar bis Mars |
| M7 | Optionales: Navigationscomputer, Autopilot, Sprungantrieb, CC:Tweaked, JEI | – |
| M8 | Feinschliff: Modelle, Texturen, Sounds, Balance, Kompatibilität (Sodium, DH) | – |

## 10. Offene Fragen

1. ~~Ansatz A oder B?~~ → **B** (03.12.2026). Der Spike M1 bleibt als Machbarkeitsbeweis vorne im Plan.
2. ~~Realismus?~~ → **Arcade mit echter Trägheit** (03.12.2026): Schub, Schwerkraft, Trägheit, Luftwiderstand echt;
   Flugassistent dämpft das Schiff. Drei harte Regeln: Schub > Gewicht zum Abheben, Treibstoff begrenzt die Reichweite,
   dichte Atmosphären brauchen einen Hitzeschild. Delta-v höchstens als Info im HUD.
3. **Welten:** echtes Sonnensystem (Mond, Mars, …), erfundene Planeten, oder beides?
4. **Mod-ID und Paket** (`spacers` / `de.spacers`?), **Lizenz** (MIT, All Rights Reserved, …)?
5. **Zielgruppe:** eigene Welt/kleiner Server oder großes Modpack (wie bei HighCraft)? Bestimmt das Leistungsbudget.
6. **Sprache:** Doku auf Deutsch (wie SQ-Nuclear/HeroMC), Code, Kommentare und Spieltexte auf Englisch?
