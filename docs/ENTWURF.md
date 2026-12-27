# SpaceRS – Entwurf

Stand: 03.12.2026 · Status: **freigegeben** (03.12.2026) (Entscheidungen in Abschnitt 10, Festlegungen in Abschnitt 12,
Arbeitsplan in [`PLAN.md`](PLAN.md))
Recherche mit Quellen: [`RECHERCHE.md`](RECHERCHE.md) · Werkzeuge, Skills, Plugins: [`WERKZEUGE.md`](WERKZEUGE.md)

## 1. Idee

Raumschiffe aus **echten Blöcken** frei bauen und damit **ohne Ladebildschirm und ohne Planeten-Auswahlmenü** vom Boden
durch die Atmosphäre in den Weltraum und weiter zu anderen Planeten fliegen. Minecraft **26.3**, **NeoForge**.

Vorbild für das Gefühl: Create Aeronautics (Schiffe aus Blöcken, auf denen man herumläuft) plus die Weltraum-Addons
dafür (VS Genesis, Create Universal, Star Wars Worlds), die Schiffe per Höhe in den Weltraum und per Einflug auf Planeten
bringen.

## 2. Warum es den Mod braucht

- Für 26.3 gibt es **weder Create, Create Aeronautics, Sable noch Valkyrien Skies** (per Modrinth-API geprüft am
  03.12.2026; nur inoffizielle Ports, VS2 höchstens bis 26.2). Alle Mods, die heute „Schiff aus Blöcken fliegt ins
  All“ können, hängen an diesen Bibliotheken und bleiben auf 1.21.1.
- Die Weltraum-Mods, die es für 26.3 gibt (**Nerospace**, **NTM NEXT: Space**), arbeiten mit Raketen-Items bzw.
  vorgefertigten Raketen und Zielauswahl – nicht mit frei gebauten Schiffen.
- → Auf 26.3 ist die Lücke offen. SpaceRS bringt Schiffsbau, Physik und Weltraum in **einem** Mod ohne Create.

## 3. Ziele, Nicht-Ziele, Anti-Ziele, Randbedingungen

**Ziele**
- Schiff = frei gebaute Blöcke beliebiger Form. Masse, Schub, Treibstoff, Wendigkeit ergeben sich aus den verbauten Blöcken.
- Das Schiff lebt während des Flugs: Maschinen, Redstone, Kisten, Bauen und Abbauen funktionieren an Bord.
- Durchgehender Flug Boden → Atmosphäre → All → anderer Planet → Landung. Dimensionswechsel werden versteckt
  (Atmosphärengrenze, Wiedereintritt), nie als Menü.
- Mehrere Spieler an Bord, mehrere Schiffe gleichzeitig, Server-tauglich.
- Planeten und Sternsysteme datengetrieben (Datapacks), damit Modpacks eigene Welten ergänzen können.

**Nicht-Ziele (vorerst)**
- Echte Bahnmechanik wie KSP (Umlaufbahnen, Hohmann-Transfers) und Delta-v-Planung.
- Ein zweites, erfundenes Sternsystem – kommt später (Sprungantrieb), nicht im ersten Ausbau.
- Create-Kompatibilität – erst, wenn Create für 26.x erscheint.
- Forge. Nur NeoForge und Fabric (Fabric seit 25.12.2026, Entscheidung 10; Plan `FABRIC.md`).

**Anti-Ziele (wäre ein Fehlschlag, auch wenn es technisch läuft)**
- Planetenwahl per Menü als einziger Weg zu reisen.
- Ein Mod, der nur mit einem Dutzend Pflichtabhängigkeiten startet.
- Übergänge, die sich wie Ladebildschirme anfühlen.
- Ein Planet, der gebaut wird, ohne vorher mit dem Nutzer abgesprochen zu sein (Abschnitt 6.6).

**Randbedingungen**
- Minecraft 26.3, NeoForge 26.3 (aktuell 26.3.0.119, noch mit Beta-Kennzeichnung), Java 25.
- Pflichtabhängigkeit höchstens GeckoLib, auf Fabric dazu Fabric API; alles andere optional.
- Läuft auch in großen Modpacks mit Sodium und Distant Horizons; Leistung entsprechend auslegen.
- Kein Code aus Sable (PolyForm Shield, Konkurrenzverbot). Code aus Starflight Innovation (MIT) darf mit Lizenzhinweis
  übernommen werden.

## 4. Spielablauf (Kernschleife)

1. Rohstoffe abbauen → Raumfahrt-Bauteile herstellen (Steuerstand, Triebwerke, Tanks, Hitzeschild, Lebenserhaltung).
2. Schiff frei auf dem Boden bauen, Steuerstand aktivieren → das Schiff wird zu einem beweglichen Objekt.
3. Abheben: Schub muss das Gewicht übersteigen. Flug durch die Atmosphäre (Luftwiderstand, Wind/Wetter).
4. Über der Bauhöhe wird die Luft dünner, der Himmel schwarz, Sterne erscheinen, unten die Planetenkrümmung.
   Ab der Weltraumgrenze → Übergang in den Weltraum des Sonnensystems.
5. Im All: Planeten, Monde und die Sonne sind sichtbar und direkt anfliegbar. Asteroiden zum Abbauen, Stationen.
6. In die Atmosphäre eines Planeten einfliegen → Wiedereintritt (Hitze, Plasma-Effekt) → Ankunft in der Planeten-Dimension
   hoch über **genau der Stelle, die man angeflogen hat**.
7. Landen, erkunden, neue Rohstoffe → bessere Triebwerke/Treibstoffe → weiter entfernte Ziele.

Optional, nie Pflicht: Navigationscomputer mit Kursmarkern im HUD, Autopilot, Sprungantrieb als Endgame-Abkürzung.

## 5. Kernstück: Schiffe aus echten Blöcken

### Ansätze

**A) Kontraption** – Blöcke werden beim Start per Flood-Fill eingesammelt, aus der Welt entfernt und in einer Entity
gespeichert, die sie zeichnet und mit der man kollidiert; beim Landen werden sie wieder gesetzt (Create-Kontraptionen,
Starflight Innovation, Archimedes' Ships).
\+ wenige Mixins, robust, verträglich mit Sodium; Dimensionswechsel einfach.
− während des Flugs keine echten Blöcke: Maschinen laufen nicht, Kisten nur über Umwege, kein Bauen im Flug; lange
Reisen fühlen sich „tot“ an. Aufwand mittel.

**B) Schiffswerft („Sub-Level“)** – die Blöcke eines Schiffs liegen immer als normale Blöcke in reservierten Chunks weit
draußen in derselben Welt („Werft“). Eine Lage (Position + Drehung) sagt, wo das Schiff gerade ist; Darstellung, Klicks,
Kollision und Physik rechnen zwischen Werft und Welt um (Valkyrien Skies 2, Sable).
\+ alles funktioniert an Bord, eine Station ist ein Schiff ohne Triebwerke; das Gefühl von Create Aeronautics.
− viele Eingriffe (Darstellung, Treffer, Reichweitenprüfung, Kollision/Mitbewegen, Chunk-Übertragung, Licht,
Sounds/Partikel), mehr Konfliktpotenzial, Dimensionswechsel = Werft-Chunks umziehen. Aufwand hoch bis sehr hoch.

**Verworfen: auf VS2, Sable oder Create Aeronautics aufbauen** – für 26.3 nicht vorhanden; Sable zudem mit
Konkurrenzverbot in der Lizenz.

### Entscheidung: B (03.12.2026)

Grund: Bei direktem Flug zwischen Planeten verbringt man Minuten an Bord. Ein lebendes Schiff (Sauerstoff, Energie,
Farmen, Werkbank, Bauen im Flug) unterscheidet SpaceRS von Nerospace und NTM.

Umsetzung in Stufen, mit drei Vereinfachungen für den Anfang (Vorschlag, vom Umsetzer anpassbar, wenn M1 etwas
anderes zeigt):

1. **Eigener Schiffs-Renderer:** Das Schiff wird von uns selbst zu einem Mesh gebaut und mit seiner Lage gezeichnet
   (neu gebaut nur bei Blockänderungen), statt den Vanilla-Chunk-Renderer zu verbiegen. Block-Entity-Renderer werden mit
   der Schiffslage aufgerufen. Werft-Chunks werden vom normalen Weltrenderer nicht gezeichnet.
2. **Eigene, einfache Physik in Java:** Starrkörper (Masse, Trägheitstensor, Kräfte an Positionen, Quaternion-Lage –
   Mathematik wie in Starflight) und Voxel-Kollision gegen Gelände. Keine native Bibliothek; Jolt über jolt-jni (MIT)
   bleibt Option.
3. **Erst nur Gieren** (Drehung um die Hochachse) plus optischer Neigung; volle sechs Freiheitsgrade ab M3 (im All
   unverzichtbar).

**M1 ist der Machbarkeitsbeweis.** Zeigt er, dass B auf 26.3 nicht tragfähig ist (z. B. Darstellung oder Kollision
nicht in den Griff zu bekommen), wird angehalten und mit dem Nutzer neu entschieden (A als Rückfallebene).

### Flugmodell (entschieden 03.12.2026)

Arcade mit echter Trägheit: Schub, Schwerkraft, Trägheit und Luftwiderstand sind echt; ein **Flugassistent**
(Trägheitsdämpfer, an/aus wie in Space Engineers) hält das Schiff ruhig, wenn man nichts drückt. Drei harte Regeln:

1. **Schub > Gewicht** zum Abheben (Gewicht = Masse × Schwerkraft des Planeten).
2. **Treibstoff begrenzt die Reichweite** (Triebwerke verbrauchen; leer = kein Schub).
3. **Dichte Atmosphären brauchen einen Hitzeschild** beim Wiedereintritt; ohne ihn nehmen ungeschützte Außenblöcke
   Schaden (Ausmaß konfigurierbar).

Delta-v höchstens als Info im HUD, nie als Planungspflicht.

## 6. Weltraum und Planeten

### 6.1 Ebenen
Planeten-Dimension (Oberfläche) ⇄ **Systemraum** (eine leere Dimension für das Sonnensystem). Es gibt keine eigene
„Orbit-Dimension“ je Planet – der Orbit liegt im Systemraum direkt am Planeten. Später: Sprung in ein zweites System.

### 6.2 Aufsteigen
Schiffe können über die Bauhöhe hinaus fliegen (die Lage des Schiffs ist frei, nur die Werft-Blöcke liegen innerhalb
der Bauhöhe). Oberhalb der Bauhöhe wird die Luft dünner (weniger Luftwiderstand, dunklerer Himmel). Ab einer pro Planet
einstellbaren **Weltraumgrenze** (Overworld-Vorschlag y ≈ 1000) Übergang in den Systemraum, direkt über dem Punkt der
Planetenkugel, der der x/z-Position entspricht.

### 6.3 Systemraum
Leere Welt. Planeten und Sonne werden als Kugeln gezeichnet, Monde umkreisen ihre Planeten langsam. Maßstab stilisiert
(Größenordnung: Planetenradius 1.000–3.000 Blöcke, Abstände 20.000–200.000 Blöcke; genaue Werte legt der Umsetzer
fest). Asteroidengürtel als echte schwebende Felsen zum Abbauen. Alle Körper des Sonnensystems sind von Anfang an
**sichtbar**; **landbar** werden sie einzeln (6.6).

### 6.4 Landen
In die Atmosphärenkugel einfliegen → Wiedereintritt → Planeten-Dimension. Eintrittspunkt (Breite/Länge) ↔ x/z auf dem
Planeten; der Planet hat eine Weltgrenze passend zu seinem Umfang. Man landet dort, wo man hinzielt; startet man von
x/z, kommt man an der passenden Stelle der Kugel heraus. Die Overworld ist die Erde.

### 6.5 Übergänge und Geschwindigkeit
- Ziel-Chunks vor dem Wechsel laden; der Wechsel passiert hinter dem Wolken-/Plasma-Effekt.
- Schnelle Schiffe im All würden viele leere Chunks laden. Vorgabe: leerer Generator, leere Chunks nicht speichern,
  begrenzte Reisegeschwindigkeit, Reiseantrieb für große Strecken. Wie genau (Schrittweise verschieben, „Blasen“ je
  Schiffsgruppe …), entscheidet der Umsetzer nach Messung in M3.

### 6.6 Planeten werden einzeln mit dem Nutzer festgelegt (entschieden 03.12.2026)
Zuerst nur **unser Sonnensystem**. Das Planeten-System (Datapack-Format, Übergänge, Darstellung) ist allgemein; **jeder
landbare Himmelskörper** wird aber erst gebaut, nachdem er mit dem Nutzer besprochen ist: ein kurzer **Steckbrief**
(Schwerkraft, Atmosphäre, Temperatur, Gelände/Biome, Rohstoffe, Gefahren, Kreaturen, Bauwerke, Rolle im Fortschritt),
den der Nutzer freigibt. Ablage: `docs/planeten/<name>.md`. Reihenfolge nach Fortschritt; erster ist der Mond (M4).

### 6.7 Planetendaten (Datapack)
Je Himmelskörper eine Datei: Name, Dimension (oder „nur sichtbar“), Elternkörper und Umlauf (Abstand, Periode),
Darstellungsradius, Textur, Schwerkraft, Atmosphäre (Dichte, atembar, Temperatur), Weltraumgrenze, Himmelsfarben,
Gefahren. Schwerkraft für Lebewesen über das Vanilla-Attribut `gravity`, für Schiffe in der eigenen Physik.

## 7. Inhalte (Ideensammlung, grob nach Priorität)

**Schiffsbau**
- Steuerstand: definiert das Schiff, Sitz, Steuerung (WASD, hoch/runter, rollen, Maus), Flugassistent an/aus.
- Triebwerke: chemisch (Raketentreibstoff) → Ionen (Strom, schwach, effizient) → später Fusion. Schub in Blickrichtung,
  Flammen/Partikel, ggf. GeckoLib-Animation.
- Treibstofftanks (Kapazität je Block, alle Tanks eines Schiffs bilden einen gemeinsamen Vorrat).
- Gyroskop / Reaktionsrad (Drehmoment), Steuerdüsen.
- Hitzeschild, Landestützen, Andockport (Schiffe koppeln, Stationen).
- Masse aus Blöcken (Dichte über Block-Tags; Wolle leicht, Metall schwer, sinnvoller Standardwert).

**Lebenserhaltung**
- Sauerstoff in abgeschlossenen Räumen (Flood-Fill wie Ad Astra/Galacticraft), Sauerstofferzeuger, Lecks bei Löchern.
- Raumanzug (GeckoLib-Rüstung), Sauerstoffflaschen, Jetpack für Außeneinsätze.
- Temperatur je Planet, künstliche Schwerkraft an Bord.

**Energie** – Solarpaneele (Leistung ~ 1/Abstand² zur Sonne), Batterien, Generatoren, später Reaktor. Über die
Transfer-API des Loaders (Fabric: mit Team Reborn Energy), damit andere Mods andocken können.

**Navigation** – HUD (Geschwindigkeit, Höhe, Schub/Gewicht, Treibstoff), Planetenmarker im All; optional
Navigationscomputer mit Kursanzeige/Autopilot, Sprungantrieb im Endgame, Teleskop zum Entdecken von Planeten.

**Welten** – siehe 6.6; Inhalte je Planet kommen aus den Steckbriefen.

**Stationen** – Schiff ohne Triebwerke plus Ankerblock.

**Fremde Völker** – Händlergilde (Kethra) und Aschenclan (Vorr) mit Ruf, Stationen, Wracks und Nest: Entwurf
[`planeten/aliens-kethra.md`](planeten/aliens-kethra.md) (freigegeben 10.12.2026), `PLAN.md` Teil 16.

## 8. Technik

| Thema | Wahl |
|---|---|
| Plattform | Minecraft 26.3, NeoForge 26.3.0.119 (oder neuer), Java 25 |
| Build | ModDevGradle 2.0.148, mojmap, ein Loader (Gerüst wie SQ-Nuclear-263) |
| Bibliotheken | GeckoLib 5.5.7 (Anzüge, Triebwerke, Kreaturen); JOML (in MC) für die Mathematik; keine native Bibliothek |
| Optional (gibt es für 26.3) | JEI, Jade, CC:Tweaked (Schiffscomputer/Autopilot in Lua), Sodium (Kompatibilitätstest), Distant Horizons |
| Mixins | nötig für B; alle in einem Paket, jeder mit kurzem Kommentar, wofür |
| Mod-ID / Paket | `spacers` / `de.spacers` |
| Lizenz | All Rights Reserved, Modpacks erlaubt (Nutzer, 03.12.2026; später änderbar); übernommener MIT-Code mit Lizenzhinweis in `NOTICE.md` |
| Sprache | Doku Deutsch; Code, Kommentare, Spieltexte Englisch, dazu `de_de`-Übersetzung |

**Größte technische Risiken bei B** (in M1/M2 zuerst angehen)
1. Verschobene Blöcke in 26.3 zeichnen (Retained-Mode, Submit-Pipeline, GPU-Puffer) und mit Sodium/Iris vertragen.
2. Klicks und Treffer auf dem Schiff (Strahl in Schiffskoordinaten umrechnen, Reichweitenprüfung am Server).
3. Spieler auf einem gedrehten, bewegten Schiff: Kollision und Mitbewegen ohne Zittern.
4. Werft-Chunks an Spieler in der Nähe des Schiffs schicken (nicht in der Nähe der Werft).
5. Dimensionswechsel mit Schiff und Passagieren ohne Ruckeln.
6. Hohe Geschwindigkeit im All (Chunk-Last am Server).

## 9. Meilensteine

| | Inhalt | Fertig, wenn |
|---|---|---|
| M0 | Projektgerüst: Gradle, leerer Mod, Skills/CLAUDE.md übernommen | Server und Client starten mit dem Mod |
| M1 | **Machbarkeitsbeweis** Schiffswerft: ein Floß aus Blöcken bewegt sich per Befehl (nur Gieren) | man steht darauf, fährt mit, setzt/baut Blöcke ab, öffnet eine Kiste; Mehrspieler sieht dasselbe |
| M2 | Steuerbares Schiff: Steuerstand, Triebwerke, Tanks, Masse/Schub, Schwerkraft, Flugassistent, Gelände-Kollision, Speichern/Laden | Start, Flug, Landung in der Overworld |
| M3 | Ins All: sechs Freiheitsgrade, Weltraumgrenze, Systemraum, Sonne/Planeten-Darstellung, Rückkehr | Overworld → All → zurück ohne Menü |
| M4 | Mond (nach freigegebenem Steckbrief): Anflug, Wiedereintritt, Landung am Zielpunkt | Overworld → Mond → Overworld |
| M5 | Überleben: Sauerstoff, Anzug, Schwerkraft, Temperatur, Hitzeschild | Mond ohne Anzug tödlich, mit Anzug/Station machbar |
| M6 | Fortschritt: Rohstoffe, Rezepte, Treibstoffkette, Energie, weitere Planeten (je mit Steckbrief), Asteroiden | durchspielbar bis zum zweiten Planeten |
| M7 | Optionales: Navigationscomputer, Autopilot, Sprungantrieb, CC:Tweaked, JEI | – |
| M8 | Feinschliff: Modelle, Texturen, Sounds, Balance, Kompatibilität (Sodium, DH) | – |

## 10. Entscheidungen

| # | Frage | Entscheidung (03.12.2026) |
|---|---|---|
| 1 | Schiffssystem | **B – Schiffswerft**, M1 als Machbarkeitsbeweis |
| 2 | Flugmodell | **Arcade mit echter Trägheit** + drei harte Regeln (5) |
| 3 | Welten | **Erst unser Sonnensystem**, erfundenes System später; **jeder Planet einzeln mit Steckbrief abgesprochen** (6.6) |
| 4 | Mod-ID / Paket / Lizenz | `spacers` / `de.spacers` / All Rights Reserved (Standard, vom Nutzer nicht beanstandet) |
| 5 | Zielgruppe | auch große Modpacks mit Sodium und Distant Horizons |
| 6 | Sprache | Doku Deutsch; Code und Spieltexte Englisch + deutsche Übersetzung |
| 7 | Schiffsgröße | Typisch bis ~5.000 Blöcke, Obergrenze ~20.000 je Schiff, ~10 Schiffe gleichzeitig aktiv je Server |
| 8 | Sodium | Ab Teil 2 mitprüfen („läuft und sieht richtig aus“); Iris-Shader und DH-LODs erst in M8 |
| 9 | Pause beim Dimensionswechsel | Kurze Pause (≈ 1 s) hinter dem Wiedereintritts-Effekt ist in Ordnung; völlig nahtlos ist kein Ziel |
| 10 | Loader (Nutzer, 25.12.2026) | **NeoForge und Fabric** aus einem Code, zwei Jars; Fabric API ist auf Fabric Pflicht (`FABRIC.md`) |

## 11. Dem Umsetzer überlassen

- Paket- und Klassenaufbau, Mixin-Ziele, Netzwerk-Pakete, Speicherformat der Schiffe.
- Zahlenwerte: Maßstab des Systemraums, Weltraumgrenzen, Schub/Verbrauch der Triebwerke, Dichtetabelle der Blöcke,
  Höchstgeschwindigkeiten – mit Konfigurationswerten, wo es sich anbietet.
- Wie Planeten-Texturen entstehen (von Hand, aus der Biomkarte erzeugt, gemischt).
- Aufbau von HUD und Steuerstand-Oberfläche, Tastenbelegung (frei belegbar).
- Rezepte und Fortschritt im Detail, solange sie die Reihenfolge der freigegebenen Planeten-Steckbriefe einhalten.
- Ob für die Kollision später doch Jolt nötig ist (Messung, nicht Vermutung).

## 12. Festlegungen des Umsetzers

Aus der Prüfung des Entwurfs durch einen zweiten Leser (03.12.2026). Vom Umsetzer festgelegt, ändern nicht, was
gebaut wird; korrigierbar.

- **Werft-Lage:** je Dimension ein Werftbereich weit draußen, innerhalb der gültigen Koordinaten (Größenordnung
  25–29 Mio. Blöcke), außerhalb der Weltgrenze jedes Planeten; darin je Schiff ein fester Platz (Raster, Platzgröße =
  größtes Schiff + Rand). Werft-Chunks werden nur über ihr Schiff geladen und übertragen.
- **M1-Kriterien (Machbarkeit):** ein Floß von ~1.000 Blöcken wird gedreht und bewegt ohne sichtbares Flackern
  gezeichnet; Setzen, Abbauen und Kiste öffnen auf dem drehenden Floß klappen zuverlässig; ein Spieler steht beim
  Drehen in Gehgeschwindigkeit darauf, ohne durchzufallen oder sichtbar zu zittern; ein zweiter Spieler sieht dasselbe.
  Scheitert ein Kriterium nach seinem Teil und **einer** zusätzlichen Session nur dafür: anhalten, mit dem Nutzer neu
  entscheiden (Rückfall A).
- **Vanilla-Mechaniken in M1:** Blöcke, Block-Entities (Kiste, Ofen, Trichter), einfacher Redstone innerhalb des
  Schiffs. Fließende Flüssigkeiten, Mobs an Bord, Licht von außen aufs Schiff: später, in `docs/TODO.md`.
- **Breite/Länge ↔ x/z:** Abstandstreue Zylinderabbildung (x ↔ Länge mit Umlauf, z ↔ Breite, Pole abgeschnitten).
  Die Overworld behält ihre Weltgrenze (Modpacks); für sie gilt ein eingestellter Umfang, x/z werden darauf
  umgerechnet. Planeten-Dimensionen bekommen eine Weltgrenze passend zum Umfang.
- **Starflight:** nur die Physik-Mathematik (Starrkörper, Trägheit, Integration) als Vorbild, nicht Renderer oder
  Kontraption-Code.
- **Werft im Detail (Teil 1, 03.12.2026):** Platz i liegt bei x = 27.000.000 + i·512, z = 27.000.000; ein Schiff reicht
  höchstens 120 Blöcke waagerecht um seinen Anker (Mitte der Ausdehnung), Werft-y = Welt-y beim Zusammensetzen.
  Schiffs-ID = Platznummer je Dimension. Werft-Chunks hält ein NeoForge-`TicketController` (tickend, gespeichert).
  Gierwinkel positiv = im Uhrzeigersinn von oben (wie Vanilla-`Rotation` und Entity-Gierwinkel). Zerlegen rundet auf
  Vierteldrehungen und bricht ab, wenn ein Ziel belegt oder außerhalb der Welt ist.
- **Schiffs-Renderer (03.12.2026, Teil 2):** Das Mesh wird auf der CPU gehalten (fertig beleuchtete `BakedQuad`s je
  Ebene) und jedes Bild über die Submit-Pipeline (`submitCustomGeometry` mit den Moving-Block-Render-Typen)
  abgegeben, statt eigener GPU-Puffer mit eigener Terrain-Pipeline. Grund: kein Eingriff in den Terrain-Renderer, den
  Sodium ersetzt; Kosten für ~1.000 Blöcke ≈ 0,3 ms je Bild. Eigene GPU-Puffer erst, wenn große Schiffe (20.000
  Blöcke) es messbar brauchen.
- **Übertragung (03.12.2026, Teil 2):** Werft-Chunks sind echte Chunks im Client-Level (eigene Ablage im
  `ClientChunkCache`), damit Block-Entities, Licht und spätere Klicks (Teil 3) normal funktionieren. Die Lage geht
  jeden Tick an alle Spieler der Dimension, solange sich ein Schiff bewegt.
- **Klicks (04.12.2026, Teil 3):** Treffer auf Schiffsblöcke bleiben in Werft-Koordinaten (`BlockHitResult` mit
  Werft-Position), damit Vanilla-Pakete und -Logik unverändert laufen; nur die Stellen, die Abstände oder Positionen
  in der Welt brauchen (Reichweite, Sound-/Event-Versand, Sounds, Partikel, neue Entities, Kisten-Öffner,
  Blickrichtung beim Setzen), rechnen per Mixin mit der Schiffslage um. Neue Entities aus der Werft (Drops, XP)
  landen vorerst in der Welt am Schiff; wie Entities auf Schiffen leben, entscheidet Teil 4.
- **Mitfahren und Kollision (04.12.2026, Teil 4):** Entities (Spieler, Mobs, Items) bleiben in der Welt. Kollision mit
  Schiffsblöcken: Hitbox und Bewegung werden je Schiff in die Werft gedreht und dort mit der Vanilla-Kollision
  gerechnet (Stufen, Landen wie am Boden). Mitfahren: alles im Kasten des Schiffs (+ 3 Blöcke darüber) wird je Tick um
  die Lageänderung verschoben und mitgedreht – am Server alle Nicht-Spieler, im Client der eigene Spieler und die
  fremden Entities (für ruhige Darstellung); Sprünge der Lage (Befehle `move`/`rotate`) teleportiert der Server.
  Der Server prüft Spieler vorerst nicht gegen Schiffsblöcke (sonst „moved wrongly“ durch Lageversatz); die Position
  auf dem Schiff übersteht Aus- und Einloggen. Zum Testen `/spacers ship drift` (Gleiten).
- **Machbarkeit (04.12.2026):** Nach M1 hat der Nutzer entschieden: Ansatz B (Schiffswerft) wird weitergebaut.
- **Physik (04.12.2026, Teil 5):** Einheiten 1 Block = 1 m, Masse in kg; Dichte je Block über seinen `SoundType`
  (Tabelle in `ShipPhysics`, sonst 1.500 kg), jeder Block zählt als voller Block. `Ship.drift`/`spin` sind die
  Geschwindigkeiten eines freien Schiffs; `held` hält ein Schiff fest (nur Befehle bewegen es, wie in Teil 1–4).
  Neue Schiffe sind frei. Gedreht wird um den Schwerpunkt. Kollision gegen Gelände: Kollisionskästen der Außenblöcke,
  gedreht als achsenparallele Hülle (bei 45° bis 0,2 Blöcke zu breit), Vanilla-Sweep je Achse (Y, X, Z). Luftwiderstand
  vorerst Vanilla-artig ×0,98 je Tick (echte Luftdichte je Planet in Teil 8). Über ungeladenen Chunks bleibt ein Schiff
  stehen. **Optische Neigung** kommt mit dem Schub in Teil 6: ohne Triebwerke gibt es nichts, wonach sich das Schiff
  neigen könnte.
- **Stil (Nutzer, 04.12.2026):** Texturen und GUI/HUD im „Modern“-Stil von SQ-Nuclear (flache graublaue Metallplatten,
  helle Kante oben links, dunkle unten rechts, kleine farbige LEDs; GUI wie `TermKit` modern). Texturen erzeugt
  `tools/textures.py`; Palette im Skill `spacers-style`.
- **Steuerung (04.12.2026, Teil 6):** Steuerstand = Sitz mit Konsole; Blickrichtung beim Setzen = vorn des Schiffs für
  seinen Piloten. Sitzen über eine unsichtbare Sitz-Entity, die wie andere Entities mitfährt. Eingabe = Vanillas
  Eingabepaket (W/S vor/zurück, A/D gieren, Springen hoch, Sprinten runter, Schleichen aussteigen; frei belegbar),
  dazu Taste V für den Flugassistenten. Triebwerk: Schub 200 kN entgegen seiner Düse (Düse zeigt beim Setzen in
  Blickrichtung), Verbrauch 2 mB/Tick bei vollem Schub; Tank 16.000 mB, alle Tanks eines Schiffs sind ein Vorrat.
  Schubverteilung je Achse des Schiffs: Taste → alle Triebwerke dieser Richtung voll; sonst mit Assistent die Kraft,
  die die Bewegung in einem Tick aufhebt (hoch: plus Gewicht), begrenzt auf den verfügbaren Schub; am Boden schwebt
  der Assistent nicht. Fehlt Treibstoff, werden alle Drosseln anteilig gekürzt. Drehen über einen Kreisel im
  Steuerstand (200 kN·m, Ziel 2°/Tick; Gyroskop-Block später). Der Assistent ist am Schiff gespeichert (Standard an)
  und wirkt auch ohne Pilot. Höchstgeschwindigkeit vorerst 1,5 Blöcke/Tick (30 m/s), Drehung höchstens 6°/Tick, damit
  Mitfahrer mitgenommen statt teleportiert werden. Optische Neigung bis 4° in Richtung der waagerechten
  Beschleunigung, nur in der Darstellung.
- **Sechs Freiheitsgrade (04.12.2026, Teil 7):** Die Lage eines Schiffs ist eine Quaternion (gespeichert als
  `qx…qw`; Gieren/Nicken/Rollen nur für Anzeige und `/spacers ship rotate <id> <gieren> [<nicken> <rollen>]`).
  `spin` ist ein Drehvektor in Grad/Tick um die Weltachsen (rechte Hand; Gieren im Uhrzeigersinn = −y), Befehl
  `/spacers ship spin <id> <x y z>`. Drehung um den Schwerpunkt mit dem in die Welt gedrehten Trägheitstensor
  (ohne Kreiselterm). Gegen Gelände: erst die volle Drehung, sonst nur der Gieranteil, sonst keine. Tasten (frei
  belegbar): Pfeil runter/hoch = Nase hoch/runter, Pfeil links/rechts = rollen; A/D gieren wie bisher. Der Kreisel
  regelt je Schiffsachse auf ±2°/Tick bei Taste, sonst mit Assistent auf 0 (Gieren) bzw. zurück in die Waagerechte
  (Nicken, Rollen: 10 % der Neigung je Tick, am Boden nicht) und gleicht das Drehmoment der Triebwerke im selben Tick
  aus. Der Assistent trägt auf jeder Schiffsachse deren Anteil des Gewichts. Entities auf gekipptem Deck: Weltschwerkraft;
  steht ein Entity auf dem Deck, behält es seine waagerechte Bewegung, nur die Höhe folgt dem Deck (kein Rutschen) –
  bis 60° Neigung, steiler rutscht es ab. Entities übernehmen nur den Gieranteil einer Drehung (Kamera bleibt
  waagerecht). Zerlegen setzt ein Schiff aufrecht ab (Gieren auf Vierteldrehung gerundet, Nicken/Rollen fallen weg).
  Die optische Neigung aus Teil 6 entfällt. Spielstände von vor Teil 7 laden ohne Gierwinkel (0°).
- **Weltraumgrenze und Systemraum (04.12.2026, Teil 8):** Systemraum = Dimension `spacers:system` mit Höhe wie die
  Overworld (−64…320, damit jede Werft-Höhe passt); Schiffe und Körper liegen frei darüber und darunter. Himmelskörper
  als Datapack-Registry `spacers:celestial_body` (`data/<ns>/spacers/celestial_body/<id>.json`); Lage = Elternkörper +
  `distance` auf +x, bis Teil 9 Umläufe bringt. Abbildung x/z ↔ Kugel: Länge = x, Breite = −z, Norden = +y im
  Systemraum. Beim Wechsel behält ein Schiff Ausrichtung und Geschwindigkeit (Welt-oben bleibt oben, damit Spieler
  aufrecht auf dem Deck stehen); Austritt 30 Blöcke außerhalb der Atmosphärenkugel, Rückkehr 30 Blöcke unter der
  Weltraumgrenze (kein Hin-und-her). Ziel-Chunks werden im selben Tick geladen (kurze Pause erlaubt, 10 #9).
  Luft: über der Bauhöhe linear dünner bis zur Grenze; im Systemraum keine Schwerkraft und keine Luft.
- **Sonnensystem (04.12.2026, Teil 9):** 18 Körper nach den freigegebenen Steckbriefen; alle außer Erde nur sichtbar.
  Umlauf = reine Funktion der Spielzeit (`gameTime`), Kreisbahn in der x/z-Ebene, von oben gegen den Uhrzeigersinn
  (Datapack-Felder `period` in Ticks, `phase` in Grad, `color`, `ring`); Server und Client rechnen gleich, die Registry
  geht an den Client. Keine Eigendrehung der Körper (Breite/Länge bleiben fest). Schiffe im Systemraum werden vom
  innersten Körper mitgenommen, in dessen doppeltem Atmosphären- (sonst Körper-)Radius sie liegen; außerhalb fällt die
  Mitnahme ohne Ausgleich weg. Darstellung wie ein Himmel: jeder Körper wird zur Kamera hin verkleinert (gleiche
  Winkelgröße), bis seine sichtbare Seite vor der Fernebene liegt, ohne Tiefe zu schreiben, von fern nach nah gezeichnet;
  Platzhalter = Farbe mit Sonnenlicht, Sterne als feste Punkte. Overworld-Himmel und -Nebel werden über der Bauhöhe
  bis zur Weltraumgrenze linear schwarz, die Sterne heller (Positions-Ebene der Vanilla-Umgebungsattribute).
- **Mond (04.12.2026, Teil 10):** Gelände über Vanillas Rauschgenerator (`noise_settings`) mit eigener
  Dichtefunktion `spacers:craters` (Höhenversatz in Blöcken aus drei Zellrastern 48/160/640 mit je höchstens einem
  Krater, Radius ≤ halbe Zelle; Salz aus dem Welt-Seed) und Mehrfach-Rauschen-Biomquelle (`continents` < −0,15 = Mare).
  Lebewesen-Schwerkraft als flüchtige Attribut-Modifikatoren `spacers:body_gravity`, gesetzt bei jedem Betreten einer
  Dimension: `gravity` und `fall_damage_multiplier` × g/9,81, `safe_fall_distance` × 9,81/g (Fallschaden wie aus der
  entsprechend kürzeren Höhe auf der Erde), `jump_strength` so, dass der Sprung `jump_height` (neues Datapack-Feld)
  erreicht. Items, Pfeile und fallende Blöcke behalten Vanilla-Schwerkraft. Tag/Nacht über eine eigene Zeitleiste an der
  Overworld-Uhr (nur Sonnen-/Sternwinkel und Tageslicht; kein blauer Himmel, keine Dämmerung, keine Wolken); Vanillas
  Mond als Neumond unter dem Horizont. Der Elternkörper eines Mondes steht als feste Kugel am Himmel (55° über Süd,
  20°), beleuchtet aus Vanillas Sonnenwinkel (Phasen). Eine Planeten-Dimension bekommt beim Laden einmal die Weltgrenze
  = Umfang, solange sie noch Vanillas Standardgrenze hat; die Werft liegt außerhalb und zählt per Mixin für jede
  Weltgrenze als innen. Ausblenden beim Wechsel schwarz statt weiß, wenn der Körper keine Luft hat. Freie Schiffe
  bewegen sich nur in Chunks, deren Entities schon ticken (sonst bleiben Sitz und Mitfahrer zurück).
- **Grundkette (04.12.2026, Teil 12a):** Teil 12 geteilt in 12a (bis zum Mondflug) und 12c (Mondrohstoffe, Titan, vor
  12b). Strom in FE über die NeoForge-Transfer-API. Solarpanel (stehendes Modell mit geneigtem Zellenfeld, zum Setzenden ausgerichtet; Nutzerwunsch): bis 20 FE/Tick nach Himmelslicht (wie der
  Tageslichtsensor: nachts 0, Regen weniger), gibt direkt an angrenzende Maschinen ab; Abstand zur Sonne zählt erst ab
  Mars. Treibstoff = Elektrolyse von Wasser (dieselbe Kette später mit Mondeis): 1 mB Wasser + 40 FE → 1 mB.
  Elektrolyseur als Multiblock wie die großen Maschinen in SQ-Nuclear (Nutzerwunsch 04.12.2026): 3×3×3 aus
  Steuerung (Blickrichtung = vorn), Maschinengehäuse, Glas und je einem Energie-, Wasser- und Treibstoffanschluss;
  die Steuerung prüft jede Sekunde das Layout in ihrer Blickrichtung; Anschlüsse reichen Speicher der Steuerung nur
  durch, solange sie vollständig ist. Vorerst ohne GeckoLib-Modell und Bausatz (Blöcke bleiben sichtbar).
  Sauerstofferzeuger braucht 100 FE/s. Rezepte nur aus Vanilla-Material; das erste Eisen schaltet alle Rezepte frei.
- **Reiseantrieb (04.12.2026, Teil 9):** Taste B schaltet ihn je Schiff um (gespeichert). Wirkt nur im Systemraum
  außerhalb aller Mitnahme-Bereiche: Schub der Triebwerke und Kreisel × 10 bei gleichem Verbrauch, Höchstgeschwindigkeit
  10 Blöcke/Tick (200 m/s) statt 1,5. Grenze nach Messung: bei 10 Blöcken/Tick ≈ 5.070 geladene Chunks und 6,5–10 ms je
  Tick (Ruhe: ≈ 3.445 Chunks, ≈ 3 ms), Pilot und Mitfahrer bleiben auf dem Schiff. Dafür erkennt die Sprung-Erkennung
  (Teleport statt Mitfahren) Sprünge nach der Schiffsgeschwindigkeit (2 + 3 × Drift Blöcke), und Spieler nahe einem
  Schiff mit > 1 Block/Tick sind von Vanillas Bewegungsprüfung („moved too quickly“) ausgenommen.
- **Texturen 32×32 (Nutzer, 04.12.2026):** Alle Block-, Item- und Flüssigkeitstexturen in doppelter Vanilla-Auflösung
  (32×32, Fließtextur 64×64); Modell-UVs bleiben 0–16. Rüstungstexturen doppelt (128×128 bei `texture_width` 64 im
  Geo-Modell).
- **Sauerstoff (04.12.2026, Teil 11a):** Teil 11 geteilt in 11a (Sauerstoff, Anzug, Luft in Räumen) und 11b
  (Temperatur, Hitzeschild). Atembar: Körper mit `breathable` (Datapack, Erde) bei mindestens halber Luftdichte
  (Overworld bis y ≈ 660), Dimensionen ohne Körper; Systemraum und Mond nicht. Im Vakuum verliert ein Lebewesen 3 Luft
  je Tick (Vanilla-Luftvorrat, 5 s) und erstickt dann (Schaden wie Ertrinken, eigener Schadenstyp `spacers:vacuum` mit
  Meldung „erstickte im Vakuum“; NeoForge `LivingBreatheEvent`/`LivingDrownEvent`); ausgenommen
  Wasseratmer und Kreativ/Zuschauer. Raumanzug = Helm, Anzug, Hose, Stiefel (GeckoLib-Rüstung), schützt nur vollständig;
  der Anzug trägt 600 s Sauerstoff (Komponente `spacers:oxygen`), −1 je Sekunde im Vakuum, +10 je Sekunde in Luft
  (auch in einem dichten Raum). Sauerstofferzeuger füllt jede Sekunde den Raum an seinen Seiten (alles außer vollen
  Kollisionsblöcken, Treppen und Glasscheiben – Nutzerwunsch 04.12.2026 –, höchstens 2.000 Blöcke, sonst undicht), LED grün/rot; braucht Strom (Teil 12a). Auf
  Schiffen liegt der Raum in der Werft, Positionen werden umgerechnet – Station = Raum auf dem Boden oder an Bord.
- **Mondrohstoffe (04.12.2026, Teil 12c):** Erze per Biom-Modifier (`neoforge:add_features`, Schritt
  `underground_ores`) in beiden Mond-Biomen: Mond-Eisenerz im Mondgestein (gibt Roheisen), Ilmenit im Mare-Basalt
  (Roh-Ilmenit → Titanbarren im Ofen/Hochofen), Helium-3-Regolith in den obersten Regolith-Schichten (Schaufel, gibt
  Helium-3-Proben; Verwendung ab 12b), Mondeis nur im Polgebiet (|z| > 7.500, Platzierungsfilter `spacers:polar`,
  seit 17l in den Böden der Polkrater). Mondeis + Eimer → Wassereimer (Rezept; keine eigene Schmelzmaschine). Titan-Stufe: Titan-Triebwerk
  500 kN bei 4 mB/Tick (Raketentriebwerk 200 kN bei 2), Titan-Tank 64.000 mB (Tank 16.000); Triebwerke und Tanks
  tragen ihre Werte selbst (Block-Parameter). Sauerstoffflasche: 600 s, wird genutzt, wenn der Anzug leer ist, füllt
  sich in Luft, wenn der Anzug voll ist; die Anzeige zählt Anzug und Flaschen zusammen. Akku: 200.000 FE, nimmt an
  allen Seiten außer vorn (je ≤ 200 FE/Tick), gibt vorn ab; nimmt nichts an, während er abgibt (Kabelschleifen).
  Kabel ohne Speicher und Block-Entity: Strom, der in ein Kabel geht, sucht im Netz (≤ 512 Kabel) die angrenzenden
  Energie-Blöcke und verteilt der Reihe nach. Alle festen SpaceRS-Blöcke stehen im Tag
  `minecraft:blocks_motion_in_heightmap` (26.3 baut daraus die Höhenkarten `OCEAN_FLOOR`; ohne fehlten Erze).
- **Temperatur und Wiedereintritt (05.12.2026, Teil 11b):** Körper tragen `temperature` (°C bei Tag/Nacht, Mond
  +120/−170), dazwischen nach Vanillas Himmelsverdunklung; Systemraum nach Sonnenabstand (278 K bei 50.000 Blöcken,
  ∝ 1/√Abstand: Venus-Abstand 59 °C, Merkur-Abstand 166 °C); Overworld und Dimensionen ohne Wert: keine Wirkung.
  Ohne Anzug erträgt man −20…+50 °C, im vollen Anzug −200…+150 °C, im dichten Raum alles; zu kalt = Vanilla-Frost
  (Schaden bei vollem Frost), zu heiß = Brennen. Vakuum-Kreaturen (`can_breathe_under_water`) ausgenommen. Anzeige „T“
  über der Sauerstoffanzeige. **Wiedereintritt** = Einflug aus dem Systemraum in einen Körper mit Luft, immer
  (unabhängig von der Geschwindigkeit, weil der Flugassistent jeden Sinkflug ohnehin bremst; harte Regel 3 „brauchen“):
  5 s lang verbrennt je Tick der vorderste Block jeder Spalte in Flugrichtung (Schiffsachse am nächsten an der Drift,
  ohne Drift unten) mit 1 % × Luftdichte × `reentryDamage` (Startkonfiguration `spacers-startup.toml`, 0–10, Standard 1;
  Erde: ≈ ein Block je Spalte), außer das Schiff trägt einen geladenen Hitzeschild-Multiblock (siehe Eintrag
  „Hitzeschild als Multiblock“ unten; ersetzt den Tag `spacers:heat_shield`).
  Flammen an der Front, orangefarbenes Glühen am Bildrand der Mitfahrer. Aufstieg und luftlose Körper: kein Wiedereintritt.
- **Review-Fixes Teil 12 (05.12.2026):** Tanks, Akku, Sauerstofferzeuger und Elektrolyseur behalten beim Abbauen
  ihren Inhalt (Komponenten `spacers:stored_fuel`, `stored_water`, `stored_energy`, Beutefunktion `copy_components`).
  Der Kern verfolgt in Phase 3 den nächsten Spieler in der Kuppel und setzt nach dem Neuladen die Zeit in Phase 2/3
  fort; Spalten für den Mondsprung nur auf dem Weg zur Kuppel bis zur jeweiligen Abzweigung; Lavaröhren der
  Zufallsverteilung halten 15 Chunks Abstand zu den drei ersten; Trabanten nehmen nur Treffer aus der Kuppel; der
  Bossraum ist die Halbellipse der Kuppelwand.
- **Monddungeon, Schritt 1 (04.12.2026, Teil 12b):** Die Lavaröhre ist ein eigener Strukturtyp mit **einem** Bauteil,
  das den ganzen Plan aus Seed und Startchunk je Chunk schreibt (`LavaTube`, `LavaTubeLayout`). Weil Vanilla Bauteile nur
  8 Chunks um den Startchunk verweist, bleibt alles ≤ 116 Blöcke um das Loch: Die Röhre (120–180 Blöcke) ist ein Bogen
  mit 200–260° Gesamtdrehung, die letzten 20 Blöcke achsparallel in die Kuppel. Abstand der Dungeons: `random_spread`
  88 Chunks statt 156, weil nur ≈ 30 % der Startpunkte im Mare liegen (ergibt etwa einen je 2.500² wie gewünscht);
  dazu drei Versuche per `concentric_rings` 700–1.350 Blöcke vom Nullpunkt mit Biomsuche nach Mare (erster Dungeon im
  Test 780 Blöcke entfernt). Spalten 6 Blöcke lang und 7 tief (Erdsprung ≤ 4, Mondsprung ≈ 10). Gezeitenkammer:
  Holz-Druckplatte → Redstone → Eisentür vor einer Nische mit Kiste; die Tür bleibt nur offen, solange etwas auf der
  Platte liegt (Item fallen lassen). Eisgrotte bei |z| > 4.500. Siegelwand: ein Block der Wand prüft jede halbe
  Sekunde, ob ein Spieler ≤ 6 Blöcke entfernt ist, dann fällt die ganze Wand. Kuppel und Siegel liegen in einer
  Hülle aus Kammerbasalt (unzerstörbar), die Röhre selbst bleibt abbaubar.
- **Monddungeon als Röhrennetz (04.12.2026, Teil 12b, Nutzerwunsch umgesetzt):** Röhren wachsen als Baum vom Loch,
  je ein Zufallsweg, dessen Krümmung alle 10–30 Blöcke wechselt (nahe am Rand der Reichweite nach innen gelenkt); große
  (9 breit) und kleine (7 breit) Röhren. Etwa 30 % der Abzweigungen sind Verbindungsröhren, die auf einen Punkt einer
  anderen Röhre zulaufen (Kreuzungen, Schleifen). Kuppel am Ende einer Röhre mit ≥ 80 Blöcken Weg vom Loch: die Röhre
  dreht auf die nächste Achse und läuft 12 Blöcke gerade, dann folgt die Kuppel. 2–4 Durchgangshallen (11×11, Spawner,
  Vorrat oder Erz), dann Räume an Röhrenenden (Spawner-Hallen 11×11, kleine Räume 7×7); passt kein Raum, bleibt eine
  Sackgasse. Spalten nur auf dem Weg zur Kuppel.
- **Kern, Phase 1 (04.12.2026, Teil 12b Schritt 2):** Der Kern schwebt 7 Blöcke über der Kuppelmitte; geöffnet sinkt
  er auf 2,5 Blöcke ab, damit man ihn mit dem Schwert erreicht. Die Trabanten kreisen in Radius 5 knapp über dem Boden
  (in Schwertreichweite), nicht auf Höhe des Kerns. Trabanten je Runde 4, 4, 3, danach 2; offen 8 s. Das
  Regolith-Geschoss ist der Splitter der Irrlichter (`Shard`, 3 Schaden + 2 s Blindheit) mit Regolith-Aussehen, kein
  eigenes Item. Trabanten-Splitter verletzen weder andere Trabanten noch den Kern. Heilung ohne Spieler in der Kuppel:
  nach 5 s 1 Leben je Sekunde. Der Beschwörer ruft den Kern, sobald ein Spieler höchstens 13 Blöcke von der
  Kuppelmitte entfernt ist (auch im Kreativmodus, nicht als Zuschauer, nie auf „Friedlich“).
- **Kern-Modell (Nutzerwunsch 04.12.2026):** größer und plastischer – ≈ 5,5 Blöcke (Trefferbox 5 × 5), mit Ringen ≈ 7,5:
  gestufte Platten (Grundplatte mit leuchtenden Fugen, erhöhte Panzerplatte, leuchtender Runenknopf), Selenit-Stacheln
  an den 12 Ecken, drei geneigte, unsichtbare Umlaufbahnen, auf denen Kometen mit hellem Kopf und auslaufendem Schweif kreisen (3 türkis, 2 lila, 2 weiß; Nutzerwunsch: Ringe sollen sich sichtbar bewegen, ohne gestrichelte Bahn), Herz **lila** aus zwei gekreuzten Würfeln.
  Offen fahren Platten und Stacheln weit aus, das Herz pulsiert. Kern und Trabanten leuchten selbst (Blocklicht 15 wie
  die Lohe), damit man die Platten in der dunklen Kuppel sieht. Trabanten kreisen jetzt in Radius 7 (außerhalb der Ringe).
- **Kern Phase 2 und 3 (05.12.2026):** Phase 2 ab 60 %, Phase 3 ab 25 % Leben. Gezeiten: Sog alle 10 s für 2 s
  (0,06 Blöcke/Tick² zur Mitte, unter 4,5 Blöcken Stoß nach außen), Schwerkraft-Umkehr als Vanilla-Schwebe (3 s, Stufe 2)
  nach 2 s Warnung (Glocke, glimmende Ringe), zweimal je Phase-2-Durchgang (11 s, 41 s). Finsternis: Dunkelheit wird
  alle 2 s erneuert, Schattensplitter alle 15 s, höchstens 6 gleichzeitig; doppelter Schaden nach der 20er-Kappe
  (also bis 40 je Treffer); der Kern folgt dem nächsten Spieler, bleibt aber 9 Blöcke um die Mitte. Beute: Mondkern,
  Trophäe (Block, GeckoLib), 4–8 Selenit. Nach dem Sieg wird nur Kammerbasalt der Kuppel zu Mare-Basalt.
- **05.12.2026, Teil 13a Mars-Gelände:** Das Mars-Gelände ist ein Höhenfeld in Java (`world/MarsTerrain`) statt
  Vanillas Rauschfunktionen, weil Vulkane, Gräben, Tafelberge und Polkappen feste Formen brauchen; zwei
  Dichtefunktionen liefern Höhe (`spacers:mars_height`) und Gebiet (`spacers:mars_region`, als `continents` an die
  Biomquelle). Höhen gestaucht: Tiefland y 62, Hochland y 100, Olympus-artiger Vulkan bis y ≈ 285 (Radius 2.800,
  bei 3.500/3.500), weitere Vulkane in 35 % der 10.000er-Zellen, Gräben nur in einer Reihe um den Äquator
  (14.000er-Zellen, 85 %), 6.000–10.000 lang, bis 85 tief. Oberfläche: Fels an Steilhängen (`minecraft:steep`),
  Gesteinsflecken und dunkle Sandstreifen über Vanillas `minecraft:surface`-Rauschen. Perchlorat liegt an der
  Oberfläche (Platzierung per Höhenkarte), Bodeneis über `spacers:polar` mit `min_z` 10.000.
  Nachtrag: Chaos (Oval 1.600 × 1.200 am Ostende von 65 % der Gräben, Voronoi-Blöcke) mit Abflusskanal nach Norden,
  Windrücken in Feldern bei |z| < 7.000, Schuttfächer um Tafelberge in 30 % der 1.100er-Zellen der mittleren Breiten,
  eine Chasma Boreale je Welt; Gebiete 7 und 8 als eigene Biome.
- **05.12.2026, Teil 13b Mars-Wetter:** Der Staubsturm ist Vanillas Regen: 26.3 hat ein Wetter für den ganzen Server
  (`MinecraftServer.getWeatherData`), jede Dimension mit Himmelslicht blendet daraus ihr eigenes `rainLevel` – auf dem
  Mars stürmt es also, wenn es auf der Erde regnet (die Mars-Biome haben keinen Niederschlag, Vanilla dunkelt aber
  Himmel und Licht ab). Wind: Ostwind (nach −x) mit Böen aus der Spielzeit (`world/Wind`, gleich auf Server und
  Client); Schiffe in der Luft spüren bis 0,9 m/s² × Böe, am Boden liegende nicht. Solarpanel: Vanillas Regen nimmt
  schon ¼ der Leistung (gemessen), der Sturm dazu ×⅓ (zusammen ¼); außerdem jetzt 1/d² zur Sonne (Mars ≈ 0,51).
  Wasser: die Dimension lässt Wasser wie der Mond verdampfen (`water_evaporates`), nur der Wassereimer setzt Eis –
  sonst würde zerbrochenes Eis wieder zu Wasser und sofort wieder zu Eis. Sauerstoffkerze: 4 Perchlorat + Eisenbarren
  → 2 Kerzen, Rechtsklick füllt die erste nicht volle Flasche ganz (ab 10.12.2026 zuerst in den Flaschen-Slots, dann im Inventar). Phobos und Deimos: Scheiben 3° bzw. 2,3° breit,
  Bahnen 15°/25° nach Süden geneigt, laufen mit ihrer Umlaufzeit gegen den Tageslauf, im Sturm (> 0,3) unsichtbar.
- **05.12.2026, Teil 13c (Mars-Höhlen):** Lavaröhren als 3D-Dichtefunktion `spacers:mars_caves` (`world/MarsCaves`,
  im Router `min(Gelände, Höhlen)`), nicht als Vanilla-Struktur: beliebig lang, 36 Blöcke unter der Flanke, die
  Grubenschächte sind dafür 30–36 tief. Boden kommt aus den Oberflächenregeln (Mars- und Basaltsand), nicht Basalt.
  Eishöhlen nur in der Nordkappe (dicke Eiskuppel, y ≈ 74–92); in den mittleren Breiten liegt das Eis nur als Erz im
  Gestein, eine Höhle hätte dort Gesteinswände. Die erste Caldera des großen Vulkans liegt genau auf seiner Mitte
  (3.500, 3.500), darunter kommt der Schlot zur Magmakammer. Olivin an den Röhrenwänden über den Filter
  `spacers:near_lava_tube` (liest die Dichtefunktion über `RandomState.sampleBlockValueUncached`, weil nur sie das Salz kennt).
- **05.12.2026, Teil 13c (Magmakammer und Koloss):** Kammer und Schlot sind ein Feature `spacers:magma_chamber`
  (`world/MagmaChamber` als Rechnung mit JUnit, `MagmaChamberFeature` schreibt den Teil des eigenen Chunks), nicht Teil
  der Dichtefunktion: Lava, Säulen, Rampe und Altar brauchen ohnehin Blöcke. Kammerboden 100 unter dem Calderaboden
  (am Server y 169 unter 269). Lavaring nur **einen** Block tief (zwei tief kam der Koloss mit Stufenhöhe 1,1 nicht
  heraus). Säulen 1 und 2 Blöcke über dem Boden, weil der Mars-Sprung nur 1,6 hoch ist; die Lava steigt in Phase 2 in
  zwei Stufen (Boden, dann +1), so dass am Ende nur die vier hohen Säulen trocken sind. Kammergestein wird nach dem
  Sieg zu Glattem Basalt. Der Altar ruft beim ersten Betreten selbst (wie der Kern-Rufer), danach mit Olivin. Die
  Risse glühen in allen Phasen gleich hell (eine Leuchtmaske); die Phase zeigen Partikel (Rauch → Flammen → Lava).
- **05.12.2026, Teil 14a Navigationscomputer:** Das Ziel liegt im Block-Entity des Navigationscomputers (geht beim
  Dimensionswechsel mit); hat ein Schiff mehrere, gilt der erste mit Ziel. Zielwahl über ein Menü ohne Slots
  (`clickMenuButton`: 0 = kein Ziel, i+1 = Ziel i). Reihenfolge der Ziele: Sonne, Planeten nach Abstand, jeder gefolgt
  von seinen Monden. Entfernung bis zur Atmosphärenkugel (ohne Atmosphäre bis zur Oberfläche); von einem anderen Körper
  aus von Mittelpunkt zu Mittelpunkt. Ankunftszeit aus der Annäherungsgeschwindigkeit, „–“ unter 0,1 m/s; die eigene
  Bahnbewegung des Ziels zählt nicht mit (≤ 12 m/s). Marker nur im Systemraum. Die Karte folgt Galacticraft nur im
  Aussehen (schräger Blick 45°/55°, Ringe, Gitter), Code und Bilder sind eigen; Abstände wurzelskaliert, damit innere
  Bahnen nicht zusammenfallen.
- **05.12.2026, Teil 14b Autopilot:** Taste N im Steuerstand; nur im Systemraum mit Ziel am Navigationscomputer. Der
  Autopilot rechnet jeden Tick eine Soll-Geschwindigkeit (gerade auf den Haltepunkt zu, so schnell, dass die halbe
  Bremskraft der stärkeren Längsseite und eine Wende von 180° noch reichen) und lässt die Triebwerke wie den
  Flugassistenten darauf regeln; dieselben Triebwerke, derselbe Treibstoff, Reiseantrieb inklusive. Haltepunkt
  `reach + min(100, reach/2)` vom Mittelpunkt (`ship/Approach`), immer innerhalb des Mitnahme-Bereichs. **Kein Vorhalt**
  auf die Bahn (weicht vom Entwurf ab, Wirkung gleich): Der Haltepunkt wird jeden Tick aus der aktuellen Lage des Körpers
  bestimmt, im Mitnahme-Bereich ist die Geschwindigkeit ohnehin relativ zum Körper. **Nur Gieren**, das Schiff bleibt
  waagrecht; Höhe fliegen die Hoch/Runter-Triebwerke. Die stärkere Längsseite wird in die fehlende Schubrichtung gedreht
  (Wende zum Bremsen), sie schiebt erst, wenn sie auf 45° ausgerichtet ist; Abweichungen unter 0,05 Blöcke/Tick lösen
  keine Wende aus. **Andere Körper werden umflogen** (nötig schon beim Abflug: Ankunft im Systemraum nur 30 über der
  Atmosphäre, die gerade Linie zum Mond schneidet oft die Erde): Innerhalb des Haltepunkt-Abstands eines anderen Körpers
  wird der einwärts gerichtete Anteil durch 0,2 Blöcke/Tick auswärts ersetzt, der Rest behält die volle Geschwindigkeit.
  Die Soll-Geschwindigkeit ist auf die Grenze der Physik an der Stelle gekappt (sonst Vollschub ohne Wirkung). Der
  Autopilot fliegt weiter, wenn der Pilot aufsteht (vorwärts dann aus dem ersten Steuerstand). Aus bei Ankunft (≤ 5
  Blöcke, < 0,05 Blöcke/Tick, dann Flugassistent an), Flug-/Drehtaste, Treibstoff leer, kein Ziel/Navigationscomputer,
  außerhalb des Systemraums; der Pilot liest den Grund in der Aktionsleiste.
- **05.12.2026, Teil 14c Sprungantrieb** (Nutzer: neuer Gegenstand Sprungkristall, Ankunft im Orbit, nur aus dem
  Systemraum; Antrieb und Kristall vorerst ohne Rezept): Taste J im Steuerstand. Ziel ist das des Navigationscomputers,
  Ankunft am Haltepunkt des Autopiloten (auf der Seite, von der das Schiff kommt), still, Flugassistent an, Autopilot aus.
  Kosten nur aus der geraden Strecke, nicht aus der Masse: 5 FE je Block, 1 Kristall je angefangene 10.000 Blöcke
  (mindestens 1); unter 50 Blöcken vor dem Haltepunkt kein Sprung. Ein Antrieb speichert 2 MFE (reicht für den weitesten Sprung im System), mehrere zählen zusammen.
  Kristalle zahlt der Pilot aus seinem Inventar (kein Slot, kein Menü am Antrieb); Kreativ frei, der Testbefehl ohne
  Spieler zahlt nur Strom. Sofortiger Sprung mit schwarzer Abblende und Teleport-Ton, ohne Aufladezeit. Der Sprung
  nutzt `Space.move` im selben Level (Schiff wird in einen neuen Werftplatz kopiert).
- **05.12.2026, Hitzeschild als Multiblock** (Nutzer: Hitzeschild als Multiblock mit passendem Modell, beim Eintritt
  Strom verbrauchen und eine Animation ums Schiff zeichnen): Die Kacheln (`spacers:heat_shield`, Rezept unverändert)
  schützen nicht mehr allein, sie sind das Gehäuse. Multiblock 3×3×2 wie der Elektrolyseur: unten 3×3 Kacheln mit
  Steuerung `heat_shield_controller` vorn in der Mitte und Energieanschluss links davon (von vorn gesehen), oben in der
  Mitte der Emitter `heat_shield_emitter` (Keramikteller auf Kupferspulen-Mast mit Kristall, leuchtet, solange der
  Multiblock vollständig ist). Speicher 100.000 FE, Eingang 1.000 FE/Tick. Beim Wiedereintritt nimmt ein vollständiger
  Hitzeschild irgendwo auf dem Schiff 20 FE je Tick und frontaler Spalte (5×5-Front, 5 s: 50.000 FE) und schützt dann
  das **ganze** Schiff; reicht der Strom nicht, verbrennt die Front wie ohne Schild. Mehrere Schilde: der erste mit
  genug Strom zahlt. **Nutzer 06.12.2026:** bleibt so – der Schild schützt das ganze Schiff, egal wo er steht
  (Kraftfeld; begrenzt nur durch Strom und Frontgröße), keine Reichweite, keine Pflicht zur Lage an der Front.
  Darstellung am Client (`client/ShieldFx`, Paket `HeatShieldPayload` je Tick): bläuliche
  Schildblase um das Schiff (vorn hell, Wellen nach hinten), davor eine Bugstoßwelle aus Plasma (weiß-gelb → orange →
  rot), die am Schiff vorbei nach hinten strömt, Funken; additiv gezeichnet, ein- und ausgeblendet; dazu ein Summen.
  Gemeinsame Multiblock-Hilfe `power/Multiblock` (Layout, Prüfung, Anschlüsse) für Elektrolyseur und Hitzeschild.
  Bilder: [Multiblock](bilder/hitzeschild-multiblock.png), [Plasma](bilder/hitzeschild-plasma.png).
- **06.12.2026, Ölkette als erster Schritt ins All** (Nutzer: realistischer Weg zum Treibstoff, Öl in der Welt;
  Auswahl: Ölfelder mit Teertümpel und Ölsand, Kerosin aus der Raffinerie, Wasserstoff für Titan-Triebwerke,
  Verbrennungsgenerator, Maschinen mit GeckoLib-Modell und Animation). Rohöl `spacers:crude_oil` (zäh, dunkel) in
  Ölfeldern unter der Oberwelt (Ellipsoid 10–18 Blöcke breit, y −40…30, im Mittel ≈ 1 je 40–50 Chunks, nur in dichtem
  Gestein) mit Teertümpel an Land darüber; Ölsand in Wüsten, Tafelbergen, Stränden und am Meeresgrund (Ader 16, eine
  je Chunk, y 40–90; **Nutzer 06.12.2026: seltener**). Pumpe (3×3, 3 hoch): sucht Rohöl bis 8 Blöcke seitlich, beliebig tief darunter, 4 mB/Tick
  für 30 FE, ein Ölblock = 1.000 mB. Raffinerie (3×3, 4 hoch, Säule hinten): 2 mB Rohöl + 40 FE → 1 mB Kerosin
  (= der bisherige Raketentreibstoff `spacers:fuel`); Ölsand per Rechtsklick → 125 mB Rohöl. Generator: verbrennt
  Brennstoffe wie ein Ofen oder 1 mB Rohöl je Tick, 60 FE/Tick. Der Elektrolyseur macht jetzt Wasserstoff
  (`spacers:hydrogen`); das Titan-Triebwerk verbrennt nur Wasserstoff, das Raketentriebwerk nur Kerosin; Tanks nehmen
  beides (je Tank eine Sorte). Modelle im neuen Maschinenstil (Nutzer: aus SQ-Nuclear und Immersive Engineering
  abgeleitet, Skill `spacers-style`). Steckbrief Erde entsprechend ergänzt.
- **06.12.2026, Ölfelder finden** (Nutzer: „etwas, dass man Ölfelder finden kann“; Auswahl: Spuren an der Oberfläche,
  Seismik-Station, Karte vom Kartografen; nachgeschoben: „manche unter dem Ozean, darauf ein Ölleck“). Ein Ölfeld ist
  jetzt eine Struktur `spacers:oil_field` (ein Chunk, Abstand 7/3 Chunks), damit `/locate` und Karten es finden. An
  Land: Teertümpel, der raucht und blubbert, ölgetränkte Erde bis 6 Blöcke darum, tote Büsche. Unter Wasser: ein
  Ölteppich `spacers:oil_slick` auf dem Wasser oder Meereis (Mitte geschlossen, Rand zerfranst, Gasblasen; **Nutzer: seltener**, nur jedes vierte Feld unter Wasser bleibt), der Meeresgrund
  getränkt. Seismik-Station (3×3-Multiblock mit Fallgewicht-Turm, Maschinenstil): 20 FE/Tick, vermisst je Tick einen
  Chunk im Umkreis von 8 Chunks (17×17) und zeigt eine Karte mit Rohöl je Chunk in mB (Rechtsklick auf die
  Steuerung; ohne Strom steht dort „Kein Strom“); nur geladene Chunks, nicht gespeichert. Kartograf (Stufe 2): Ölfeldkarte für 8 Smaragde und einen
  Kompass, führt wie die Erkundungskarten zum nächsten noch nicht erkundeten Ölfeld (Ölfelder unter Wasser
  eingeschlossen). Selbst festgelegt: Rezept der Station (Eisen, Kolben, Beobachter, Kompass, Gehäuse).
- **06.12.2026, Maschinenstil** (Nutzer: „Merke dir diesen Style für Maschinen“): Der Stil von Pumpe und Raffinerie
  (aus SQ-Nuclear und Immersive Engineering abgeleitet: dunkle Stahlplatten mit Nieten ohne Körnung, Gelb nur an
  bewegten Teilen, Geländern und Warnkanten, Rundes als gestuftes Kreuz, Stahlrohre mit Kupferflanschen,
  Gitterroste, Licht nur aus Bildschirmen, LEDs und Feuer, Gelenke gerechnet) gilt für alle Maschinen mit eigenem
  Modell. Regeln im Skill `spacers-style`.
- **07.12.2026, Teil 15 aufgeteilt** (Nutzer): 15a Kompatibilität und Release zuerst, dann 15b Feinschliff mit Sounds,
  Schiffsblöcken im Maschinenstil und Balance (Bosskämpfe durchspielen). Rezept für Sprungantrieb/-kristall bleibt offen.
- **07.12.2026, Schiff im Überleben zusammensetzen** (Nutzer, Teil 15a): Shift + Rechtsklick auf einen Steuerstand,
  der auf keinem Schiff steht, setzt alle daran hängenden Blöcke zum Schiff zusammen; Blöcke im Tag
  `spacers:terrain` (Erde/Gras, Stein, Sand, Eis, Schnee, Erze, Pflanzen, Planetengestein von Mond und Mars) bleiben
  liegen, so darf das Schiff auf dem Boden gebaut sein. Fehler (zu viele/zu weit verteilte Blöcke) als Meldung über der
  Hotbar. Normaler Rechtsklick = Hinsetzen wie bisher. Selbst festgelegt: jeder mitgenommene Block muss `mayInteract`
  bestehen (Spawnschutz), sonst bleibt alles stehen; der Befehl `/spacers ship assemble` nimmt weiter alles mit.
- **07.12.2026, Iris-Shaderpacks** (Nutzer, Auswahl C aus drei Bildern): Packs kennen nur Overworld, Nether und End
  und zeichnen in fremden Dimensionen ihren Overworld-Himmel (Wolken, Dämmerung, Dunst); der End-Teil gibt lila
  Strahlen und Nebel. Deshalb schaltet SpaceRS in Welten ohne Luft (Mond, Systemraum: `air_density` 0) die Shader ab
  (`mixin/IrisMixin`, nur wenn Iris geladen ist), außer das Pack ordnet die Dimension in seiner `dimension.properties`
  selbst zu. Mars (dünne Luft) behält den Overworld-Teil des Packs.
- **07.12.2026, Werftportal statt Shift-Klick** (Nutzer, Teil 15c): Im Überleben setzt ein **Werftportal** das Schiff
  zusammen: zwei parallele Reihen Portalschienen beliebiger Länge, an einem Schienenanfang die Portalsteuerung. Eine
  Kranbrücke mit Laufkatze fährt das Schiff Scheibe für Scheibe ab (Schweißfunken, Geräusche), Dauer nach Blockzahl,
  Strom je Block über das FE-System; ohne Strom bleibt sie stehen. Am Ende wird das Schiff in einem Tick umgesetzt
  wie bisher. Shift + Rechtsklick auf den Steuerstand nur noch im Kreativmodus, der Befehl bleibt.
- **07.12.2026, Werftportal prüft vor dem Start** (Nutzer: „was von Punkt 1 dazupasst“, Montagekonsole mit Hologramm):
  Erster Rechtsklick auf die Steuerung prüft das Schiff, ein zweiter innerhalb von 30 s startet. Die Prüfung zeigt dem
  Spieler ein Hologramm (mitkommende Blöcke blau mit hochlaufender Scanlinie, liegen bleibender Boden orange, über die
  Schienen ragende Blöcke rot) und im Chat Blöcke, Masse, Schub nach oben gegen Gewicht in dieser Welt, Treibstoff,
  Strombedarf und Warnungen. Selbst festgelegt: Hologramm 30 s, kein eigener Bildschirm (Chat reicht).
- **07.12.2026, Prüfbildschirm statt Chat** (Nutzer: „GUI mit ungefährem Hologramm und den Kennzahlen“): Der
  Rechtsklick öffnet einen Bildschirm mit kleinem isometrischem Hologramm (Würfel in den Farben der Weltansicht, Klick
  dreht um 90°), den Kennzahlen und Warnungen (neu: zu wenig Strom gespeichert) und den Knöpfen „Schweißen starten“ und
  „Schließen“; der zweite Rechtsklick startet nicht mehr. Selbst festgelegt: Das Hologramm in der Welt bleibt dazu, der
  Start gilt nur für den Spieler, der zuletzt geprüft hat, in Reichweite, ohne Zeitgrenze (das Schiff wird beim Start
  ohnehin neu gesammelt). Nutzer danach: weniger ganze Sätze → Zeilen mit Bezeichnung links und Wert rechts, Balken für
  Schub/Gewicht (Strich bei 1) und Strom, kurze Warnungen als rote Plaketten (wenig Strom gelb, sonst grün „Bereit“),
  Farblegende unter dem Hologramm.
- **Sauerstoff-Reiter im Inventar (08.12.2026, Nutzerwunsch „wie Galacticraft“):** Über dem Überlebens-Inventar zwei
  Reiter (Inventar, Sauerstoff). Der Sauerstoff-Reiter zeigt den Spieler, zwei Flaschen-Slots mit Füllanzeige und den
  Sauerstoff von Anzug und Flaschen, darunter das normale Inventar. Selbst festgelegt: Die Flaschen liegen in einem
  Spieler-Attachment (`spacers:tanks`, an den Spieler synchronisiert); `Air` nutzt und füllt **nur noch Flaschen in
  diesen Slots**, nicht mehr im ganzen Inventar (wie Galacticraft). Beim Tod fallen sie wie das Inventar
  (`keepInventory` behält sie). Anzug: siehe „Anzug über der Rüstung“ (11.12.2026); im Kreativ-Inventar kein Reiter. Nutzer 10.12.2026: im **Vanilla-Stil** (graue Fläche, Vanilla-Slots, Reiter-Sprites des
  Kreativ-Inventars oben links), nicht im dunklen SpaceRS-Stil – er sitzt direkt neben dem Vanilla-Inventar.
- **Phobos und Deimos (09.12.2026, Teil 13d):** Schiffe haben dort dieselbe Schwerkraft wie Lebewesen (0,49 m/s²,
  1/20 g) statt der im Steckbrief genannten 0,05 m/s²: Der Körper-Datensatz hat nur einen Wert `gravity`, und ein
  abgestelltes Schiff setzt so noch schneller auf. Gelände als Höhenfeld in Java (`world/PhobosTerrain`), beide Monde
  in einer Klasse. Mars steht je nach Ort am Himmel (Zenit bei x = 0, z = 0); die Breite (40°/16°) steht seit 17j
  im Körperdatensatz als `locked_width` (Codec-Teil `CelestialBody.Look` mit `color`, `ring`; Felder bleiben flach in der Datei). Die Schwestermonde erscheinen
  als kleine Punkte (0,6°). Felsbrocken als Vanilla-`block_blob` aus Phobosgestein. Chondrit-Erz ≈ 100 je Chunk auf
  Phobos, ≈ 40 auf Deimos.
- **Sauerstoff-Anzeige wie Galacticraft (10.12.2026, Nutzerwunsch):** statt der Leiste neben der Hotbar oben rechts zwei
  senkrechte Balken (Flasche 1, Flasche 2; Anzug-Balken auf Nutzerwunsch weg, sein Sauerstoff zählt nur in die Zeit), darunter Restzeit und Temperatur; unter 60 s rote, blinkende Warnung
  in der Bildmitte. Selbst festgelegt: Platz unter den Vanilla-Effekt-Symbolen, damit nichts überdeckt wird.
- **Phobos-Gegner (10.12.2026, Teil 13f):** Brockenroller und Staubspringer spawnen nicht mit Vanillas
  Monster-Regel, sondern mit `PhobosMob.surfaceSpawn`: fester Boden, kein Blocklicht und Licht ≤ 7. Grund: Die
  Dimensionstypen setzen das Monster-Spawnlicht auf 0, die Zeitleiste lässt nachts aber ≈ 4 Himmelslicht (15 × 0,2667),
  also spawnte im Freien nie etwas. Die Dimensionstypen bleiben unverändert (sie gelten auch für Mond und Mars). Der
  Steckbrief sagt „im Dunkeln“; das ist die Nacht, nicht Licht 0.
- **Merkur-Gelände (11.12.2026, Teil 13h):** Die Nordebene und der Caloris-Boden sind aus dem vorhandenen
  **Mare-Basalt** des Mondes (kein eigener Lavablock). Die Polkrater sind nie zugeschüttet (junge Krater, Kältefallen),
  auch wo die Nordebene bis an den Pol reicht. Strahlen der jungen Krater sind Merkurgestein (heller als der Staub).
  Graphit-Erz liegt nur im Graphitgestein an der Oberfläche (Platzierung nach Höhenkarte, wie Perchlorat). Noch keine
  Höhlen. Das Item **Graphit** gibt es schon jetzt (Drop des Erzes); Kohlefaser und Triebwerk folgen in 13i.
- **Solarstrom nach Planetenabstand (11.12.2026, Teil 13h):** Solarpanels rechnen mit dem Sonnenabstand des Planeten
  (ein Mond mit dem seines Planeten) und ohne Deckel bei 1: Merkur 6,25×, Erde und Mond 1×, Mars und seine Monde 0,51×.
  Vorher deckelte der Code bei 1 und nahm den schwankenden Abstand des Mondes.
- **Keine Hitze für Schiffe (Nutzer, 11.12.2026):** Schiffsblöcke nehmen weder nahe der Sonne noch am Merkur- oder
  Venus-Tag Hitzeschaden; Temperatur wirkt nur auf Lebewesen. Schaden an Schiffen gibt es nur beim Wiedereintritt
  (Hitzeschild, Teil 11b).
- **Graphit-Stufe (11.12.2026, Teil 13i):** Kohlefaser: 4 Graphit + 1 Faden → 2 Kohlefaser (formlos). Hochleistungstriebwerk
  (`carbon_engine`, 1 000 000 Schub, 4 mB/Tick Wasserstoff) aus Kohlefaser, Olivin, Titan und dem Titan-Triebwerk, als
  JSON-Blockmodell statt GeckoLib (Maschinenstil für Schiffsblöcke gemeinsam in Teil 15b). Hitzeschutz: Datenkomponente
  `spacers:heat_protected` auf dem Brustteil des Anzugs (Schmiedetisch: Vorlage Hitzeschutz, Anzug, Kohlefaser); mit
  vollem Anzug gilt dann bis 500 °C statt 150 °C (`Heat.PROTECTED_MAX`).
- **Merkur-Kreaturen, Vereinfachungen (11.12.2026, Teil 13j):** Die Muldenschnecke frisst den Muldenstaub nur sichtbar
  (Kopf senken, Staubwolke), der Block bleibt – so verarmen die Mulden nicht und nichts muss nachwachsen. Ihr Schatten
  wirkt als Würfel ±3 Blöcke um den Spieler und hebt nur die Hitze auf (nicht die Kälte, nicht das Vakuum). Der
  Klippenschreiter spawnt in allen Merkur-Biomen (Steilstufen sind kein eigenes Biom) und springt von jedem Vorsprung
  ≥ 2,5 Blöcke über der Beute. Der Glutgräber glüht die ganze Nacht gleich stark (kein Abkühlen über die Nacht).
  Muldenschnecken setzt ein Weltgenerierungs-Feature (`spacers:hollow_snails`, 1–2 Tiere auf Muldenstaub, etwa jede
  zweite Mulde) zusätzlich zum Biom-Eintrag; Vanillas Spawner allein reicht nicht: Er wählt die Höhe zufällig und prüft Tierspawns nur alle 400 Ticks, so trifft er
  die kleinen Mulden praktisch nie. Die Schnecken despawnen nicht.
- **11.12.2026 – Kühle Höhlen und Schatten (Nutzer: „Höhlen und Schatten sollen kühl sein“):** Ohne offenen Himmel
  über den Augen (`Level.canSeeSky`) gilt auf jedem Körper das Mittel aus Tag- und Nachttemperatur, zu jeder Uhrzeit:
  Merkur 125 °C (der normale Anzug reicht), Mond −25 °C, Mars −45 °C. Schon ein Block über dem Kopf ist Schatten.
- **11.12.2026 – Eisstation (Teil 13k):** Geschlossene Türen dichten Räume ab (`OxygenGeneratorBlockEntity.seals`), sonst
  wäre keine Luftschleuse möglich. Der Förderarm folgt dem steilsten Anstieg in einer der 4 Achsrichtungen (Türen,
  Betten, Knöpfe brauchen Achsen); Modulboden höchstens 12 Blöcke über dem Schacht, darüber steckt es im Hang.
- **11.12.2026 – Venus-Gelände (Teil 13l):** Dauer-Dämmerlicht als feste Zeit (`has_fixed_time`, Himmelslicht 9) und
  `skybox: none`: kein Himmelskörper zu sehen, nur gelb-oranger Nebel (Sicht 96). Solarpanele liefern auf der Venus fest
  ein Zehntel (2 FE/t), solange Himmel über ihnen ist, statt aus Licht und Abstand gerechnet. Metallreif ist ein ganzer
  Block an der Oberfläche (keine Schicht wie Schnee) und gibt mit 30 % Tellur. Lava liegt als Oberflächenblock im
  Gipfelkrater des Maat Mons (bei 20.000/6.000) und manchmal am Ursprung eines Kanals. Wenige Höhlen: die flachen
  Merkur-Höhlen nur in Ebenen und Lavaströmen.
- **11.12.2026 – Venus-Ausbrüche (Teil 13m):** Ausbrüche speichern nichts: Zyklus, Ausbruch ja/nein und Randpunkte
  folgen aus Spielzeit und Vulkan-Seed; sie laufen nur bei Vulkanen im Umkreis von 400 Blöcken um einen Spieler. Nach
  dem Ausbruch prüft der Server bis zum nächsten Zyklus, ob die Randquellen noch da sind, und lässt sie samt ihrer
  fließenden Lava (höchstens 3.000 Blöcke je Quelle) erstarren. Lavabrocken sind fallende Magmablöcke, die beim
  Aufprall liegen bleiben. Säuregeysire liegen nach dem Weltseed, nicht nach dem Geländesalz. Nachtrag (Review): Ein Vulkan in Spielernähe prüft auch die
  Randquellen der Ausbrüche der letzten 8 Zyklen (4 h), damit Lava erstarrt, deren Chunks vor dem Ende entladen wurden.
- **11.12.2026 – Venus-Ausbrüche spektakulärer (Wunsch des Nutzers):** Auftakt mit drei Explosionen ohne Blockschaden,
  danach Aschesäule, Lava-/Flammenfontäne, Lavaregen, Ascheregen bei Spielern bis 200 Blöcke, Vulkanblitze (nur Licht
  und Donner), 10 Austrittsstellen bei Schildvulkanen (4 bei Kegeln, die zusätzlich ihren Krater füllen). Je Sekunde 3–7
  Lavabomben, die brennen, im Flug Flammen ziehen und beim Aufprall platzen (Explosion 1,5 ohne Blockschaden, Brand im
  Umkreis 3); drei von vier zerfallen, der Rest bleibt als Magmablock liegen. Partikel werden weit gesendet, damit der
  Ausbruch trotz Nebel auch aus der Ferne zu sehen ist.
- **11.12.2026 – Fliegende Lava (Wunsch des Nutzers):** Die Lavafontäne besteht aus eigenen Partikeln
  (`client/LavaParticles`): Der Server schickt je Sekunde nur einen Fontänen-Partikel (Radius und Kraft als
  Geschwindigkeit), der Client wirft daraus 20 Ticks lang Lavaklumpen hoch. Sie fallen unter Schwerkraft zurück,
  ziehen eine Tropfspur (wirkt wie ein Lavastrang), zerplatzen beim Aufprall und kühlen von weißgelb nach dunkelrot ab.
  Sie leuchten voll und durchdringen den Nebel stärker (eigener Shader, Nebel wie auf ein Drittel der Entfernung).
  An den Austrittsstellen am Rand quillt Lava mit kleinen Fontänen. Austrittsstellen laden keine Chunks mehr.
- **11.12.2026 – Mehr Explosionen (Wunsch des Nutzers):** Auftakt mit sechs Explosionen und einer hohen Fontäne;
  während des Ausbruchs alle paar Sekunden (35 % je Sekunde) eine Gastasche im Krater: Explosion 4,5–6 ohne
  Blockschaden, Rauchpilz, Fontänenstoß und vier zusätzliche Bomben. Bomben platzen mit Stärke 2,2.
- **11.12.2026 – Rauchpilz (Wunsch des Nutzers):** Eigener Partikel `ash_plume` (`client/LavaParticles.Plume/Puff`):
  ein Paket je Pilz, der Client lässt 25 Ticks lang weiche Aschewolken aufsteigen (Stamm), die oben nach außen
  getrieben werden (Hut) und am Rand absinken; glühend am Schlot, dann dunkelgrau. Partikel statt Modell-Animation:
  weicher Rauch sieht mit Wolken echter aus; damit es nicht ruckelt, wenige große Wolken (≈ 100 beim Auftakt, 30–50
  bei Gastaschen, nur jede zweite Gastasche bildet einen Pilz), Größe auf 9–13 Blöcke begrenzt. Eigener Shader
  (Nebel wie auf ein Viertel der Entfernung), sonst verschwände der Hut im Venusnebel.
- **11.12.2026 – Venus-Wolkenschicht und Blitze (Teil 13m):** nur auf dem Client (`client/VenusSkyFx`), da die Blitze
  nichts treffen: Nebel und Nebelfarbe hängen an der Kamerahöhe (Übergang über 30 Blöcke an Unter- und Oberseite).
  Über der Wolkendecke (y > 750) heller, cremefarbener Dunst statt der dunklen Grundfarbe. Blitze sind ein Aufleuchten
  der Nebelfarbe (klingt über ~0,5 s ab, oft ein zweites Aufflackern) und Vanilla-Donner ohne Abschwächung, um die
  Laufzeit des Schalls verzögert. Jeder Spieler sieht eigene Blitze (kein Netzwerk).
- **11.12.2026, Teil 15b – Sounds:** Alle eigenen Geräusche werden mit `tools/sounds.py` erzeugt (numpy + ffmpeg, keine
  fremden Aufnahmen). Triebwerk als Schleife, die dem Schiff folgt (`EnginePayload` je Tick mit Schubanteil und
  Schubschwerpunkt), Lautstärke und Tonhöhe nach Schub. Maschinen spielen ihren Ton nur im Betrieb in festen Abständen.
  Musik (Wunsch des Nutzers): Vanilla-Stücke je Himmelskörper als `event`-Einträge in `sounds.json` (Mond: End, Deep
  Dark, Kreativ; Mars: Badlands, Wüste, Basaltdelta; Raum: End, Kreativ), dazu eigene Umgebungsschleifen und
  Zufallsgeräusche auf Mond und Mars über die Attribute `audio/ambient_sounds` der Dimensionstypen.
- **11.12.2026, Teil 15b – Schiffsblöcke (Nutzer: „Mischung“):** Triebwerke, Tanks und Kabel als Blockmodelle mit
  Elementen (Teil des Schiffs-Meshes, Sodium-freundlich), erzeugt in `tools/textures.py` `ship_blocks()`. Sprungantrieb
  und Steuerstand haben einen festen Blockmodell-Teil und nur das Bewegte in GeckoLib (Ringe um den leuchtenden Kern,
  Kugel im Kardanring auf dem Pult).
- **11.12.2026, Teil 15b – Balance Schiffe:** Schiffsteile wiegen eigene Werte statt 7,8 t „Metall“: Triebwerk 1 t,
  Titantriebwerk 1,5 t, Tank 1,5 t, Titantank 2,5 t, Steuerstand 0,8 t, Navigationscomputer 0,3 t, Sprungantrieb 3 t,
  Kabel 50 kg. Ein Holzschiff mit Steuerstand, 2 Tanks und 4 Triebwerken (32 t) hat Schub/Gewicht 2,5 und erreicht den
  Raum in ~32 s mit ~5.200 mB; Eisenhüllen bleiben absichtlich schwer. Verbrauch je Tick wird nicht mehr auf ganze mB
  aufgerundet, der Bruchteil wird je Schiff auf den nächsten Tick übertragen (nicht gespeichert; Schweben gemessen
  3,15 statt 4,0 mB/Tick). Die Masse des Treibstoffs zählt weiterhin nicht. Bosswerte (Kern, Koloss) bleiben,
  bis ein Kampf im Überleben gespielt ist (gerechnet je 2–3 min mit Diamantschwert).
- **11.12.2026 – Hochleistungs-Solarpanel, Schießpulver, Schwefelsäure (Teil 13n):** Das Hochleistungs-Panel ist keine
  eigene Klasse, sondern `SolarPanelBlock` mit Faktor 2 (`output` bleibt, der Faktor wird in `tick` multipliziert), eigener
  Block, gemeinsame Block-Entity-Art. Schwefelsäure ist vorerst nur ein Item (Flasche, stapelbar bis 16) ohne Nutzen;
  der Nutzen (bessere Akkus, Steckbrief Venus, Entscheidung 5A) kommt in einem eigenen Teil.
- **11.12.2026 – Venus-Kreaturen (Teil 13o):** Die Laterne der Wolkenqualle leuchtet nur über die Leuchtmaske (kein
  wanderndes Licht). Die Wolkenschicht liegt über der Bauhöhe (320), dort spawnt Vanilla nichts: eigener Spawner
  (`VenusMob.tickJellies`, alle 5 s höchstens 4 Quallen in 64 Blöcken um Spieler in y 400–750, Chunk-Prüfung mit
  `hasChunk`, weil `isLoaded` über der Bauhöhe falsch liefert). Die Venus hat Dauer-Dämmerlicht: Gegner spawnen ohne
  Lichtregel (siehe nächster Eintrag) und höchstens 2 je Art in 64 Blöcken, sonst
  füllt die Monstergrenze die Ebenen (71 Rochen in 128 Blöcken). Der Schlinger überschreibt `checkSpawnObstruction`
  (spawnt in Lava). Die Zunge ist ein Bone, den `client/SlingerRenderer` auf die Entfernung zum Gepackten streckt.
- **11.12.2026 – Monster auch am Tag, viel seltener (Nutzerwunsch):** Wo es unter freiem Himmel zu hell ist, besteht ein
  Spawnversuch nur mit 1 : 10 und nur ohne ein Tier derselben Art in 48 Blöcken (`DungeonMob.rareByDay`, genutzt von
  Phobos/Deimos und Merkur). Nicht in Höhlen (Nutzer): dort, auch in den Mars-Höhlen, nur im Dunkeln. Vanillas Lichtsperre über `getWalkTargetValue` gilt für natürliche Spawns von `DungeonMob` und
  den eigenen Spinnen nicht mehr; Spawner in Dungeons bleiben an Vanillas Licht gebunden. Merkur gemessen nach
  `tick sprint 2000`: Mittag 4 Gräber, 5 Schreiter; Mitternacht 46 und 24.
- **11.12.2026 – Venus-Kreaturen 13p, Umsetzung:** Säureläufer entstehen mit den Geysiren (`AcidGeyserFeature`, 1–2
  je Schlot, dauerhaft, sonst wären die Schlote nach der ersten Despawn-Prüfung leer) und sind gegen den Säureschaden
  fest. Die Rissbrut spawnt nicht über Vanilla, sondern als Schwarm um Spieler auf einer Kuppel (`VenusMob.tickBrood`,
  alle 2 s mit 1 : 4, wenn keine in 24 Blöcken ist); „Flächenschaden räumt ab“ als vierfacher Schaden durch
  Spielertreffer (der Schwertschwung macht 1 Schaden, mit derselben Schadensquelle). Der Reiffresser ist eine
  Unterart des Graphitfressers (gemeinsame Fress- und Zorn-Logik), Geschosse über `ProjectileDeflection.REVERSE`.
- **11.12.2026 – Cleopatra-Wächter 13q, Umsetzung:** Gestalt eine Reif-Gottesanbeterin (Nutzerwahl, der Golem ähnelte
  dem Koloss zu sehr); das Modell wird 1,6-fach gezeichnet, die Hitbox ist 3 × 5. Der innere Ring des Kraters
  Cleopatra wird in `VenusTerrain` auf die Höhe der Hochebene ohne Krater eingeebnet (Arena, Radius 33 um die Mitte).
  Schlafend heißt `NoAI` und unverwundbar; der Altar steht 14 Blöcke östlich der Mitte und ruft bzw. weckt den Wächter
  nur, wenn keiner wach ist. Splitter sind die Reiffresser-Splitter mit Langsamkeit II statt Blindheit. Der Schlag mit
  Druckwelle gilt in allen Phasen. Phase 3: Risse laufen von der Kanalmündung im Osten zum Spieler; nur Bodenblöcke,
  die ringsum und unten eingeschlossen sind, werden Lava (sonst flösse sie über die Arena), höchstens 400; beim Tod,
  Abbruch oder Phasenwechsel kühlt die Lava zu Venusbasalt. Beute 20–32 Tellur und Trophäe.
- **11.12.2026 – Beutetabellen auf 26.3 umgestellt:** 35 Tabellen standen im alten Format (`functions`, `conditions`),
  das 26.3 still ignoriert: Mengen, Plünderung und „nur vom Spieler getötet“ wirkten nicht. Umgestellt mit
  `tools/loot_263.py`; damit fallen seltene Drops (z. B. Schwefelkruste des Säureläufers, Magmacreme des Glutrochens)
  wieder nur bei Spielertötung und mit der vorgesehenen Chance, Mengen stimmen (Koloss 13 Olivin statt 1).
- **11.12.2026 – Landekapseln 13r, Umsetzung:** Der Landering ist aus poliertem Tuff statt Tiefenschiefer (der dunkle
  Ring wirkte schwer), nur der Hals ist Tiefenschiefer; Hülle gewachstes angelaufenes Kupfer (ändert sich nicht), um
  die Mitte ein ziselierter Ring. Das eine Licht ist eine leuchtende Kupferlampe in der Hülle über der Luke (sitzt in
  jeder Lage, eine Laterne bräuchte Halt). Die Schüssel ist aus vollen Blöcken und der Mast 1,4 breit: dünnere Teile
  zerfielen gekippt in schwebende Stücke. Platzierung `random_spread` 40/20 Chunks (≈ eine je 640² im passenden Biom).
- **11.12.2026 – Schwefelmine 13s, Umsetzung:** Das Stollennetz liegt auf einem Raster (Knoten alle 12 Blöcke, 6 × 7)
  statt als freier Zufallsweg wie die Lavaröhre: Minen sind gerade aufgefahren, und Stützen und Schienen gehen
  einfach. Ein zufälliger Baum aus 13–18 Knoten mit 1–2 Schleifen und 2–3 eingestürzten Stummeln gibt jedem Seed ein
  anderes Netz. Der Säureläufer-Spawner steht in zwei Kammern; die Geysirkammer liegt an einem Stollenende mindestens
  vier Abschnitte vom Eingang, ist 10 hoch (die Säule des Schlots ist 8). Die Seilscheibe ist ein Schleifstein. Das
  Maschinenhaus bekommt seine eigene Bodenhöhe (mit Stelzen auf Eingangshöhe stand es neben dem Eingang bis 20 Blöcke
  hoch). Häufigkeit `random_spread` 32/12 Chunks: Vulkan- und Schwefelgrund ist nur wenige Prozent der Venus, damit
  etwa eine je 3.000² insgesamt, auf einem großen Schildvulkan also mehrere. Förderturm nach Rückmeldung des Nutzers
  neu: nicht mehr „schief“ (ein Versatz um einen Block wirkte abgebrochen, auch mit verbundenen Beinen), sondern ein
  gerades Strebengerüst mit Strebe zum Eingang und großer Seilscheibe; Eisengitter-Ringe ergaben ein unruhiges Muster
  und sind Querriegel aus Stufen. „Verlassen“ erzählen Halde, Lore und das tote Maschinenhaus.
- **11.12.2026 – Wolkenstation 13t, Umsetzung:** Die Laborröhre ist das Modul der Eisstation (`IceStationLayout.module`,
  gleiche Form, Schleuse, Einrichtung), gedreht mit der Schleuse zur Deckmitte; ihr gelber Türrahmen ist hier dunkel,
  damit der Rand des Landefelds der eine Akzent bleibt. Deck aus gewachstem verwittertem Kupfer (wie die Landekapseln:
  dieselbe Expedition). Die Hülle des geplatzten Ballons hängt nur nach außen in einzelnen Woll-Fetzen (ein geschlossener
  Vorhang wirkte wie eine Wand). Die Quallen um die Station entstehen beim Bauen (4 Stück, dauerhaft) mit Heimat
  (`setHomeTo`, 20 Blöcke) und halten ±6 Blöcke um deren Höhe, statt in die Decke zu steigen. Platzierung
  `random_spread` 240/120 Chunks in Ebenen, Lavaströmen, Dünen, Coronae; nur wo der Boden unter dem Anker tief genug liegt.
- **Anzug über der Rüstung (11.12.2026, Nutzerwunsch):** Der Raumanzug wird über der Rüstung getragen, in vier
  eigenen Anzug-Slots (Helm, Anzug, Hose, Stiefel) in einem aufklappbaren Feld links neben den Rüstungsslots des
  Überlebens-Inventars (kleiner Helm oben links im schwarzen Spielerfeld, Nutzer 11.12.2026; bleibt offen, bis man es zuklappt). Selbst festgelegt: Die Slots
  liegen im selben Spieler-Attachment wie die Flaschen (`spacers:tanks`, Index 2–5, jetzt an alle synchronisiert, die
  den Spieler sehen) und hängen per Mixin am `InventoryMenu` (Indizes 46–49). Lebenserhaltung (Luft, Temperatur,
  Hitzeschutz, Staubgeist) liest je Teil zuerst den Anzug-Slot, sonst den Rüstungsslot (Mobs, alte Spielstände). Die
  Rüstung darunter behält ihren Schutz; gezeichnet wird statt ihr der Anzug. Beim Tod fällt der Anzug mit den
  Flaschen. Offen gelassen: Shift-Klick und Rechtsklick legen den Anzug weiter in die Rüstungsslots (wirkt dort auch);
  im Kreativ-Inventar und bei offenem Rezeptbuch ist das Feld verborgen.
- **11.12.2026 – Entscheidungen 17a (Nutzer):** Mond-Maria bekommen dunklen Mare-Regolith an der Oberfläche (Steckbrief
  Mond geändert). Sprungantrieb und -kristall bleiben ohne Rezept; der Antrieb braucht später einen Mondkern. Helium-3
  wird später in Maschinen verwendet (kein Fusionsreaktor geplant), Schwefelsäure-Akkus später. Magmakern wird Zutat
  eines Hitzeschutz-Upgrades für die Raumanzug-Teile. Hitzeschild: Kosten nach Luftdichte, Teilschutz, gespeicherter
  Wiedereintritt; Mitfahrer an der Front nehmen keinen Schaden. Höhlen dämpfen die Temperatur, Wetter nicht. Titan:
  nur Block und leichte Hüllenplatte, keine Werkzeuge/Rüstung. Dichte Tür für Luftschleusen. Flood-Fill nimmt keine
  natürlichen Blöcke. Das Werftportal zerlegt Schiffe im Überleben. Kein Mondeis-Schmelzer, kein Abschöpfen des
  Ölteppichs, kein Rezept für die Ölfeldkarte. Umsetzung in den Paketen 17b, 17m–17r (`docs/PLAN.md`).
- **11.12.2026 – Schiff wächst 17b, Umsetzung:** Wird in der Werft ein Block (keine Flüssigkeit) außerhalb von
  `min..max` gesetzt, wächst der Kasten bis dorthin, höchstens 120 Blöcke waagerecht vom Anker (`BlockItemMixin`
  verweigert das Setzen weiter draußen); er schrumpft nie. Werft-Chunks entstehen leer (Mixins auf `buildTerrain` und
  `applyBiomeDecoration`). Geplante Ticks ziehen mit 1 Tick Verzögerung mit; nach dem Umsetzen bekommen die Weltpositionen
  Form- und Nachbar-Updates, die Werft nicht. Zerlegen rundet auf die nächste der 24 achsparallelen Lagen; liegt das
  Schiff nicht aufrecht, drehen Richtungs-/Achsen-Eigenschaften mit, oben/unten (Stufe, Treppe, Tür, Hebel) tauscht beim
  Kopfstand. Der Flood-Fill lässt `spacers:terrain` auch beim Befehl liegen (Nutzer 17a).
- **11.12.2026 – Feld auf dem Schiff (Nutzerwunsch), Umsetzung:** Wasser- und Lavaquellen, die auf einem Schiffsblock
  stehen (auch übereinander), kommen beim Zusammensetzen mit; ein See neben dem Rumpf bleibt. Eine solche Quelle lässt das
  Schiff auch wachsen, fließendes Wasser nicht. Gezeichnet werden Flüssigkeiten mit Vanillas `FluidRenderer` beim
  Mesh-Bau (Ecken abgefangen, durchscheinend). Selbst zielende Items (Eimer, Flasche, Seerose, Boot) treffen Schiffsblöcke
  über `ItemMixin` auf `Item.getPlayerPOVHitResult`. Ackerboden wird in der Werft feucht und Weizen wächst dort mit den
  Zufallsticks der Werft-Chunks ([Bild](bilder/schiff-feld.png), [Eimer](bilder/schiff-feld-eimer.png)).
- **12.12.2026 – Anzeigen und Komfort 17e (Nutzer: eigenes Fenster, Stapeln wie bisher), Umsetzung:** Das Fenster von
  Elektrolyseur und Hitzeschild ist ein Bildschirm ohne Menü wie bei der Seismik-Station (`MachinePayload` öffnet ihn
  und hält ihn jede Sekunde für Spieler im Umkreis von 8 Blöcken aktuell); die Textzeile beim Klick entfällt. Volle
  Items: Tooltip aus den `stored_*`-Komponenten, gleich volle stapeln, volle nicht mit leeren. Eine zweite Steuerung
  derselben Form, deren Zellen schon zu einer fertigen Maschine gehören, wird nicht fertig (zwei Steuerungen
  verschiedener Formen auf gemeinsamen Blöcken prüft niemand). Ölsand nimmt die Raffinerie-Steuerung über die
  Item-Capability an (auch unfertig, wie die Tanks). Versteckte Gehäuse: Höhe je Zelle (`HEIGHT`, 2 px) = Median der
  Modelloberkante in der Zelle, beim Verstecken gesetzt; Zellen mit dünnen Teilen (Pumpenturm) kollidieren gar nicht.
- **12.12.2026 – Elektrolyseur 17f (Nutzer: Sauerstoff über Anschluss und Slot, kein Bausatz), Umsetzung:** Der
  Elektrolyseur ist jetzt eine `RigBlock`-Maschine wie die Ölanlagen (Steuerung unsichtbar, Gehäuse und Anschlüsse
  versteckt, `lit` = läuft); die vier Glasblöcke bleiben echte Blöcke, das Modell zeichnet Wasser dahinter durchscheinend
  (`entityTranslucent`), Höhe = Wasserstand, Blasen nur im Betrieb. Je mB Wasser 1 mB Wasserstoff und ½ mB
  Flüssigsauerstoff (eigenes Fluid `spacers:oxygen`, Tank 4000 mB); Sauerstoffanschluss (neuer Block) hinten unten in der
  Mitte – bestehende Elektrolyseure sind ohne ihn unvollständig. Der Slot im Fenster füllt Flasche oder Anzug mit 5 s
  Luft je Tick, 1 mB = 1 s. Das Fenster ist jetzt ein echtes Menü (wegen des Slots), Werte über `ContainerData`; das
  Hitzeschild-Fenster bleibt ohne Menü, im selben Stil (`ModernGui`).
- **12.12.2026 – Baupläne (Nutzer: ja zu einem Item zum Aufstellen, als Bauplan):** Je Maschine mit Modell
  (Elektrolyseur, Pumpe, Raffinerie, Seismik) ein Bauplan aus Papier, blauem Farbstoff und einem Hinweis-Item
  (Glasscheibe, Eisengitter, Ofen, Notenblock). Rechtsklick baut die Maschine zum Spieler gewandt, ihre Front auf dem
  angeklickten Block, und nimmt die Blöcke aus dem Inventar (Kreativ: gratis); der Plan bleibt. Ein Bausatz aus den
  Blöcken passt nicht in die Werkbank (bis 26 Blöcke, 9 Felder). Ist ein Feld belegt oder fehlt etwas, sagt eine
  Meldung was; Abbauen gibt die Einzelblöcke zurück, Bauen von Hand geht weiter.
- **12.12.2026 – Mitfahren im Netz 17g, Umsetzung:** Bewegungspakete eines Spielers auf dem Schiff werden umgerechnet,
  statt die Prüfung abzuschalten. Jede Lage-Nachricht (`ShipsPayload`) trägt eine laufende Nummer; der Server merkt sich
  die Lagen der letzten 100 Nachrichten je Dimension, der Client meldet nach jedem Tick per `RidePayload`, welche er
  zuletzt angewandt hat. Eine Paketposition, die in dieser Lage im Mitfahr-Volumen eines Schiffs liegt, wird in die
  aktuelle Lage gerechnet (auch beim Teleport-Bestätigen); danach laufen Vanillas „moved wrongly“/„too quickly“
  unverändert, und der Server prüft Spieler wie alle Entities gegen Schiffsblöcke und führt sie jeden Tick mit. Der
  Client rechnet Server-Positionen fremder Entities auf dem Schiff in seine eigene Lage um (jeden Pfadschritt aus der Lage seines
  Server-Ticks) und bewegt und dreht deren Interpolationsziele beim Mitfahren sofort mit. Festgehaltene Schiffe mit `drift` warten wie freie auf geladene Chunks
  (ein Pilot bei Drift 20 bleibt sitzen, das Schiff fährt dann so schnell, wie Chunks laden). Werft-Chunks gehen beim
  Login vor allen anderen raus. Wer in einen Werft-Chunk gerät (`tp`), kommt an die Weltstelle des Schiffs dieses
  Platzes oder sonst an den Spawn der Overworld; eine Weltgrenze vor der Werft war nicht nötig.
- **12.12.2026 – Kollision 17h (Nutzer + Umsetzung):** Nutzer: Schiffe stoßen sich nach ihrer Masse ab; ein Schiff
  schiebt Mobs/Spieler ohne Schaden aus seinem Rumpf; Geschosse stecken in Schiffsblöcken und fahren mit. Umsetzung:
  Die Hüllen der anderen Schiffe (achsenparallele Kästen der Außenblöcke wie gegen Gelände) sind im Sweep, in der
  Drehprobe und in der Bodenprobe Hindernisse; hält ein Schiff ein anderes auf einer Achse an, bekommen beide die
  Geschwindigkeit eines Stoßes entlang dieser Achse (`Impulse`, Masse mit Treibstoff, gehaltene Schiffe unendlich
  schwer, Stoßzahl 0,3 ab 0,1 Blöcken/Tick Annäherung, darunter 0, damit aufeinander liegende Schiffe ruhig bleiben);
  kein Drehimpuls. Steckt eine Entity in Schiffsblöcken (jeden Tick am Server für Nicht-Spieler, im Client für den
  eigenen Spieler), schiebt sie die Bewegung des Schiffs an ihrer Stelle (Gelände hält auf), sonst kommt sie in der
  Werft senkrecht auf die Blöcke. Geschosse sehen Schiffsblöcke im Strahl (Treffer mit Werft-Block, Weltpunkt);
  ein Pfeil fällt nicht, solange er in einem Schiffsblock steckt. Der Block unter den Füßen (`Entity.getOnPos`) kommt
  vom Schiff, wenn die Welt dort Luft hat (Eis, Schleim, Heuballen, Seelensand, Schritte); Schleichen hält am Deckrand.

- **12.12.2026 – Hitze 17q (Nutzer + Umsetzung):** Nutzer: Anzug-Upgrade bleibt wie seit 13i; unter Tage geht die
  Temperatur mit der Tiefe gegen 20 °C. Umsetzung: ohne freien Himmel Mittel aus Tag und Nacht, linear zu 20 °C bis
  32 Blöcke unter der Höhenkarte (`MOTION_BLOCKING`, `CelestialBody.Temperature.underground`). Hitzeschild: 20 FE je
  Spalte, Tick und Einheit Luftdichte; ein Schild deckt den Anteil seiner stehenden Zellen (von 10) und davon so viel,
  wie sein Strom reicht, und zahlt anteilig; Schilde eines Schiffs addieren sich bis 1; der Rest brennt mit
  `Chance × (1 − Anteil)`. Restticks des Wiedereintritts im `shipyard`-SavedData (alte Saves: nur Schiffsliste).
- **12.12.2026 – Werftportal zerlegt 17r (Nutzer + Umsetzung):** Nutzer: Start über den Prüfbildschirm (Knopf
  „Zerlegen“), das Schiff wird erst am Ende in einem Tick zu Blöcken, nur aufrecht (Gierwinkel wird auf 90° gerundet),
  halbe Kosten. Umsetzung: Ein Schiff gilt als „im Portal“, wenn der Mittelpunkt seiner Lage zwischen den Schienen
  liegt; es muss gelandet sein (ein Block steht auf festem Grund; Schweben hat auch keine Drift) und ruhen (Drift und
  Drehung < 0,05), höchstens 15° geneigt sein, und alle Blöcke müssen nach dem Runden
  zwischen den Schienen auf freien Plätzen landen (sonst Meldung, Überstehendes rot im Hologramm). Zum Start wird es
  festgehalten (`held`, Bewegung 0, kein Pilot hebt ab); die Brücke läuft von der letzten zur ersten Scheibe, 12 FE je
  Block, Scheibe 10 + Blöcke/8 Ticks (Schweißen 20 + Blöcke/4); am Ende `Shipyard.disassemble`. Wird die Steuerung
  abgebaut, kommt das Schiff frei; ist am Ende etwas im Weg, bleibt es ein Schiff und kommt frei. Der Brenner setzt auch
  auf Schiffsblöcken auf (`Shipyard.clip` nimmt dafür einen `CollisionContext` statt einer Entity).

- **Spielwerte 17n (12.12.2026):** Springer und Roller spawnen in Gruppen von 1–2 und nicht mehr, wenn im Umkreis von 48 Blöcken schon 2 leben (`PhobosMob.crowded`; Nutzer 12.12.2026, vorher 3); die Rissbrut der Venus kommt zu jedem Spieler höchstens alle 90 s (`VenusMob.SWARM_COOLDOWN`); der Pilot sieht „NAVIGATIONSCOMPUTER VERLOREN“ im HUD, wenn sein Schiff keinen Navigationscomputer mehr hat.

- **Mond 17o (12.12.2026):** Mare-Regolith (`spacers:mare_regolith`) liegt als oberste Schicht (2 Blöcke, wie Regolith) im Biom `spacers:mare`; Helium-3 bleibt im hellen Regolith (Erzflecken im dunklen Mare sahen wie Fehler aus), Mondeis ersetzt beide. Die Kern-Arena bekommt hellen Kammerbasalt und Seelaternen in der Kuppelwand (12 unten je 3 hoch, 6 oben); sie gehen in der Finsternisphase nicht aus, dort sorgt der Effekt „Dunkelheit“ für das Dunkel. Um jede Laterne wird fester Boden zu Kammerbasalt (die Laterne ist abbaubar, die Wand nur 1,5 dick).

- **Titan 17p (12.12.2026):** Titanblock (9 Barren, zurück in 9; 4,5 t), Titan-Hüllenplatte (4 Barren → 4 Platten,
  fest wie ein Eisenblock, 2 t statt 7,8 t) und Drucktür (5 Barren + Glasscheibe → 3 Türen, 0,5 t je Hälfte; öffnet
  von Hand wie eine Holztür, Wind-Charges öffnen sie nicht). Nutzer 12.12.2026: **nur die geschlossene Drucktür dichtet**
  Räume ab, Vanilla-Türen lassen wieder Luft durch (seit 13k dichteten alle geschlossenen Türen). Eisstation,
  Wolkenstation und Schwefelmine haben deshalb Drucktüren statt Eisentüren (dort stehen Sauerstofferzeuger); die
  Lavaröhre behält ihre Eisentür (Rätsel mit Druckplatte).
- **Himmelskörper zeichnen (12.12.2026, Teil 17j):** Oberflächen aus einem Atlas (eine 256×128-Zeile je Körper, Liste
  `SystemRenderer.ATLAS` = `CELESTIAL_ATLAS` in `tools/textures.py`); Körper anderer Datenpakete nehmen die weiße Zeile
  in ihrer Farbe. Eigendrehung fest: Planeten einmal je Minecraft-Tag, Sonne in 25 Tagen, Monde gebunden (Länge 0 zum
  Planeten bzw. zum Betrachter). Luftkante nur bei `air_density` > 0, Dicke aus `atmosphere`/`radius` (3–10 %).
  Tiefe: nur Körper in echter Größe (vor der Fernebene) schreiben Tiefe, verkleinerte bleiben reine Maler-Reihenfolge.
- **Himmel von den Oberflächen (13.12.2026, Teil 17j2):** Jeder gebundene Mond stellt seinen Planeten nach Länge/Breite
  (`locked_width`, neues Feld `locked_latitude` = Breite des Punkts mit dem Planeten im Zenit); der Mond hat −35°, damit
  die Erde am Startpunkt wie in Teil 10 55° über Süd steht und nie auf dem Sonnenweg liegt. Phase aus dem Systemraum,
  helle Seite zur Vanilla-Sonne gedreht (wie die Planetenpunkte). Finsternis nach dem Systemraum (Mond im Planetenschatten;
  eine geneigte Bahn = `locked_latitude` ≠ 0 verfehlt ihn), Wirkung nur fürs Auge: schwarze Scheibe über der Sonne,
  `sky_light_factor` auf Nachtniveau; Marslicht ebenso nur über `sky_light_factor`/`sky_light_color` (Spawns,
  Solarstrom und Tageslichtsensoren unverändert). Overworld: Planetenpunkte nur mit den Sternen. Übergang: Vanillas
  `clouds.png` als zwei bildschirmfüllende Ebenen statt eigener Wolkengeometrie.
- **17l Gelände und Bauwerke (13.12.2026):** Hellas, Gullies und Barchane sind Teil des Mars-Höhenfelds (`MarsTerrain`),
  Barchane in Kraterböden nur in Kratern ab Radius 40. Polkappen-Temperatur als `polar`/`polar_z` in `temperature` des
  Körpers (fester Wert unter offenem Himmel, Tag und Nacht). Mond-Polgebiet: neue Dichtefunktion `spacers:moon_pole`
  (0 → 1 über z 7.500–8.000) hebt die Maria auf; Krater dort (nach dem Mittelpunkt) 80 % häufiger, 1,3-mal tiefer, auf
  40 % der großen ein Massiv (0,45 r hoch). Mondeis: `heightmap`, `offset` y −3…−1, `spacers:polar` mit `max_y` 76;
  `spacers:polar` ohne `min_z` = ¼ des Umfangs des Körpers. Eisstation: diagonaler Arm durch Scherung (`Shear` im Stück).
  Venus-Kapsel: Anker = tiefster Boden in 4 Blöcken, Steigung > 4 → keine. Monddungeon: Kuppelboden aus 17 Proben über
  Mitte, 8 und 13 Blöcke vom Mittelpunkt.
- 13.12.2026 JEI-Seiten für Maschinen (`de.spacers.compat.SpaceRSJei`, JEI nur `compileOnly`): je eine Kategorie für
  Elektrolyseur, Raffinerie (Öl → Kerosin, Ölsand → Öl), Pumpe und Verbrennungsgenerator (Rohöl → Strom); Mengen je
  Sekunde aus den Konstanten der Maschinen, Strom als Text. Generator mit Brennstoffen (Ofen) zeigt JEI ohnehin.
- **16.12.2026, Teil 13u – Jupiter ohne Boden:** Die Dimension ist leer (`noise_settings` mit Dichte −1, Luft als
  Grundblock, ein Biom); die Schichten liegen wie die Venus-Wolken über der Bauhöhe (bis zur Weltraumgrenze 1.000).
  Luft nach Tiefe über das neue Körperfeld `scale_height` (exponentiell, `air_density` gilt an der Bauhöhe), Temperatur
  nur nach Höhe (`JupiterAir.temperature`, Tag und Nacht gleich). Sonnenstrom folgt der allgemeinen Formel 1/d²
  (0,21 statt „ein Viertel“ im Steckbrief). Der Wind schiebt nur Schiffe (sonst ist dort nichts, was nicht ohnehin
  fällt). Hagel bricht nur Blöcke mit Explosionsresistenz unter 6 (Holz, Glas; Stein und Eisen schützen), ein Blitz
  den getroffenen Oberblock jeder Art. Ein ganz zerdrücktes Schiff wird entfernt. Ammoniak aus Hagel kommt mit 13v.
- **Jupiter 13v Gasschöpfer (17.12.2026):** einfacher Schiffsblock ohne Block-Entity; das Schiff zählt seine Schöpfer
  wie Tanks (`ShipPhysics.Body.scoops`), `ship/GasScoop` prüft auf Jupiter alle 20 Ticks. Wasserstoff je Schöpfer
  = 5 mB je geflogenem Block × Luftdichte (`JupiterAir.scooped`), erst ab 0,1 Blöcke/Tick; „fliegen“ heißt Geschwindigkeit
  gegen die Welt (wie der Luftwiderstand im Spiel), Treiben im Wind zählt mit. Er füllt nur Tanks mit Wasserstoff oder
  leere. Helium-3 und Ammoniak legt er in einen Behälter direkt daneben (Kiste, Fass, Trichter; ohne Behälter gehen sie
  verloren), statt eines eigenen Inventars mit Menü: Helium-3 je Prüfung 1/15 in den Wasserwolken, sonst 1/150;
  Ammoniakeis 1/10 in den Ammoniakwolken und im Hagel der Wasserwolken. Ammoniakeis ist ein Vanilla-`BoneMealItem`
  (düngt wie Knochenmehl, ohne Spender-Verhalten). Rezept: Titantank, 2 Trichter, 6 Titan; freigeschaltet mit Titan.
- **Eintrittsstelle folgt der Drehung (17.12.2026, Teil 13w):** Die Kugeln im Systemraum drehen sich (Planeten einmal
  am Tag, Monde halten Länge 0 zum Planeten). Bisher rechnete der Übergang Systemraum ⇄ Oberfläche ohne diese Drehung,
  sodass ein Fleck auf der Karte nicht dort lag, wo man ankam. Jetzt nehmen Renderer und `Space` dieselbe Drehung
  (`CelestialBody.spin`): wer auf den Großen Roten Fleck zufliegt, kommt in ihm an; wer einen Mond von seinem Planeten
  her anfliegt, kommt nahe x 0 an.
- **Polare Zyklone auf Karte und Kugel (17.12.2026, Teil 13x):** In der Welt sind die Wirbel rund in Blöcken (Radius
  750 bzw. 1.100) und liegen in einer Reihe entlang x; der Wirbel auf dem Pol ist ein Streifen am Kartenrand, jenseits
  des Pols gespiegelt. Auf der Kugel sind sie als Spiralstürme gezeichnet, rund und so groß, dass sie sich berühren
  (wie auf den Juno-Bildern), also größer als die Stelle in der Welt: wer auf die Mitte eines Sturms zielt, kommt in
  ihm an, am Rand des gezeichneten Sturms nicht. Der Himmelsatlas hat dafür 1024 × 512 Pixel je Körper (`MAP_W`/`MAP_H` in `tools/textures.py`).
- **Systemraum mit tiefem Boden (17.12.2026, Nutzerwunsch):** Im Systemraum fällt man erst unter y −10.000 aus der
  Welt (`EntityMixin`, ersetzt Vanillas Grenze y −128). Bis dahin reicht man unter jeden Körper (Jupiter, Radius 3.000);
  Lebewesen ohne Anzug ersticken dort wie überall im Vakuum.
- **Jupiter-Bauwerke 13y1 (17.12.2026):** Die Jupiter-Dimension reicht bis y 1.023 (Höhe 1.088); Luftdichte und Himmelsaufhellung rechnen weiter ab y 319 (`CelestialBody.airTop`), sonst wäre die Luft dort 30-mal dichter. Die drei verstreuten Bauwerke sind eine Struktur `spacers:jupiter_build` mit `kind` (probe, lightning, observatory) und festem Höhenband je Art; die Sonde dreht sich stufenlos selbst, die anderen in 4 Richtungen mit Spiegelung. Der Blitzfänger ist ein eigener Block mit geplantem Tick (alle 40–120 Ticks) und wirkt nur in Jupiters Wasserwolken; je Blitz 20.000 FE für alle Akkus darunter zusammen (≈ 250 FE/t), damit viele Akkus unter einem Fänger nichts bringen. Ohne Rezept, nur im Kraftwerk und selten als Beute. Das Observatorium nimmt das Wohnmodul der Eisstation; die „Karte zur Raffinerie“ kommt mit der Raffinerie (13y2).
- **Jupiter-Bauwerke 13y2 (17.12.2026):** Raffinerie und Zyklonwracks sind weitere Arten von `jupiter_build` statt Features, damit `/locate` und die Karte (`exploration_map`) sie finden. Feste Orte über `random_spread` mit `separation` = `spacing` − 1 (kein Zufallsversatz): Raster 575 Chunks, auf dem der Chunk der Fleckmitte (0, 575) liegt; die Wracks auf einem Raster von 8 Chunks, je Ringzyklon der Rasterchunk am nächsten zum Auge (≤ 4 Chunks daneben, im Rahmen der 8-Chunk-Grenze); auf dem Pol-Wirbel keins. Wieder anwerfen: ein eigener, unzerbrechlicher Brennerblock ohne Block-Entity (Stufe 0–15 im Blockzustand, Treibstoffeimer = 4 Stufen, je Sekunde 1/30 Chance, eine Stufe zu verbrennen); „angedockt“ heißt: Schiff innerhalb von 40 Blöcken um den Brenner (50 mB Wasserstoff je Sekunde, weniger als der Gasschöpfer im Flug); Helium-3 geht in das Fass neben dem Brenner. Die Raffinerie hat nur das eine Licht des Brenners (Glut 6, Feuer 15); das Wrack hat ein Logbuch statt Triebwerksteilen als Blöcke (Titantriebwerk selten in der Kiste).
- **Ketten und Tanker 13y2, nachgebessert (17.12.2026, Rückmeldung des Nutzers „Ketten nicht verbunden, Tanker sieht schlecht aus“):** Ein Kettenblock verbindet sich nur nach oben und unten; schräg gesetzt zerfällt er in lose Stücke. Ketten daher nur senkrecht (Raffineriedeck und Brennergitter hängen gerade am Ballon, der Andockplatz liegt auf zwei Trägern). Schräge Leinen (Schirm der Sonde, Abspannungen des Blitzkraftwerks) sind Eisengitter entlang einer Linie, deren Zellen Fläche an Fläche liegen (`JupiterArt.crosses`); ebenso Ausleger und Kielstreben aus vollen Blöcken. Der Tanker wird nur noch um die Querachse geneigt (8–16°) und in 4 Richtungen gedreht: Um drei Achsen gedreht wurden alle Flächen zackig. Kugeltanks statt Zylindern, weil Kugeln in jeder Lage sauber bleiben.

- **Jupiter-Kreaturen 13z1 (18.12.2026):** Der Floater trägt niemanden mit: Er hält still, solange ein Lebewesen auf seinem Rücken steht (eine fahrende Kollisionsbox rutscht unter den Füßen weg, Mitfahren wie auf Schiffen wäre eigener Code); nur wenn er getroffen wurde, sinkt er trotzdem (der Spieler fällt mit). Wolkenjäger kreisen in 12 Blöcken statt außer Sicht (im Nebel 24–32 Blöcke Sicht), sonst wirkt der Sturz zu lang. Fliegende Jupiter-Wesen überschreiben `isNoGravity()`, weil `summon` mit NBT `NoGravity:0` über ein im Konstruktor gesetztes Flag lädt.
- **Jupiter-Kreaturen 13z2 (18.12.2026):** Der Tiefenfresser greift Spieler nur an, wenn er getroffen wird (er ist hinter dem Schiff her), frisst keine Blöcke mit Block-Entity (kein Verlust von Kisteninhalt oder Maschinen) und kommt nach der Flucht unter die Druckgrenze nicht zurück (er verschwindet ohne Beute). Der Blitzaal lädt sich an jedem echten Blitz in 16 Blöcken auf; abseits von Kraftwerk und Schiffen ruft er selten einen eigenen, harmlosen Blitz. Der Eisschwärmer friert über Vanillas Pulverschnee-Frost (`TicksFrozen`, Schaden erst voll gefroren); Hagel beim Tod sind nur Partikel. Der Polarlichtgeist spawnt ab Polar-Anteil 0,5 (rund 64° Breite) über y 785 und nimmt je Berührung 30 s Sauerstoff aus dem Anzug, ist der leer, aus der ersten Flasche.
- **Jupiter-Kreaturen 13z3 (18.12.2026):** Gasegel laufen auf dem Deck (keine Flieger, Jupiter-Schwerkraft), Brennerzustand wird alle 20 Ticks am festen Brennerblock (0, 416, 9200) gelesen. Angriff auf Spieler nur bei brennendem Brenner; getroffen wehren sie sich immer, aber nur gegen den Angreifer. Stichflamme: 4 s Feuer auf Wesen in 2 Blöcken (nicht auf Gasegel), keine Blockschäden. Spawner: höchstens 6 in 40 Blöcken um den Brenner, ein Versuch alle 5 s mit Spieler in 90 Blöcken, Platz auf dem Deck in ±10 Blöcken, Tag und Nacht. Beute: Wasserstoffeimer 30 % (einziges Wasserstoff-Item), Helium-3 10 % nur durch Spieler.
- **Sturmleviathan 13z4 (18.12.2026, Form vom Nutzer gewählt: Sturmrochen):** Der Sturmaltar steht neben dem Steigrohr (Raffinerie u = −1, auf dem Deck) und verbraucht 1 Helium-3; neu gerufen werden kann erst, wenn kein Leviathan in 128 Blöcken ist, auf Friedlich gar nicht. Der Boss fliegt ohne Kollision (`noPhysics`, eigene Steuerung in `travel`) auf einem Ring von 48 Blöcken, 14 über dem Altar; Arena 64 Blöcke waagrecht, 24 nach unten, 48 nach oben. Treffer zählen nur von Angreifern in der Arena und höchstens 20; Blitz, Feuer, Sturz und eigener Schaden prallen ab. Phasen nach Leben (60 %, 30 %) statt nach Zeit. „Festhalten“ heißt: Leiter oder höchstens 0,7 Blöcke an einer Eisenkette; Kreative und Spieler auf Schiffen werden nicht geschoben, das Schiff selbst bekommt die Böe als Beschleunigung (8 m/s² nach außen, 4 im Kreis). Der Blitzatem ist ein reiner Effektblitz (kein Feuer, keine Blockschäden), Schaden und Langsamkeit setzt der Boss selbst. Ohne Spieler in der Arena: nach 5 s Heilung 4 Leben/s, nach 60 s Abzug (kein Despawn sonst). Beute Trophäe (Büste wie bei den anderen Bossen) und 24–40 Helium-3; Fortschritt nach dem der Cleopatra.
- **Kallisto-Gelände 13za (18.12.2026):** Reif ist ein voller Block (wie Schnee, Schaufel), kein Schichtblock: Oberflächenregeln setzen nur ganze Blöcke, und Biome (4×4-Raster) sind für Kraterränder und Zackenspitzen zu grob; deshalb setzt ein Feature (`world/HoarfrostFeature`, Schritt `top_layer_modification`, je Chunk alle Säulen) den obersten Block auf Reif. Auf Zacken entscheidet die echte Blockhöhe über dem Boden (≥ 6), nicht die gerechnete Form, weil das Dichteraster (4 Blöcke) schmale Zacken verschmiert. Eisgestein heißt allgemein `ice_rock` (auch für spätere Eismonde), gibt sich selbst und bleibt ohne Bruchstein/Ziegel; Becken-Eis ist nicht rutschig. Valhalla liegt bei x −5.450, z −1.350, Asgard bei x −13.600, z −3.100 (echte Lage, Norden = −z, Westen = −x). Gießen ergibt Eis wie auf dem Mars (`Mars.pourWater`).
- **Forschungsbasis 13zb (18.12.2026):** Die Basis steht ungedreht an einem festen Ort (Strukturraster 8 Chunks ohne Versatz, Zielchunk −304/−88); Außenposten sind dieselbe Strukturart mit `kind`, gedreht in 4 Richtungen, nicht näher als 400 Blöcke an der Basis. Der Reaktor ist kein Block-Entity: geplanter Tick je Sekunde wie der Raffineriebrenner, gibt eine Sekunde Strom auf einmal ab und fragt Abnehmer mit Grenze je Aufruf (Akku 200) wiederholt. Strom in den dichten Raum über einen Akku im Boden, der waagrecht in den Sauerstofferzeuger daneben (ebenfalls im Boden) schiebt: ein Kabel durch Wand oder Boden ließe die Luft entweichen (Kabel dichten nicht). Die Tankstelle ist Teil des Reaktors (Wasserstoff in Schiffe im Umkreis 40 auf Kallisto); Elektrolyseur, Tanks und Rohr sind Kulisse. Die Lampen sind Kupferlampen, die der Reaktor beim An- und Abschalten im Umkreis 64 umschaltet (auch eigene des Spielers). Logbuch nennt die Lage der Raffinerie, weil eine Entdeckerkarte nur in der eigenen Dimension sucht.
- **Kallisto-Kreaturen 13zc (19.12.2026):** Die Reifzecke reitet nicht auf dem Spieler (in 26.3 nicht möglich), sie hält sich selbst am Rücken; solange sie festsitzt, beißt sie nicht mehr (der Rückstoß schob den Spieler sonst weg), sie trinkt nur. Das im Entwurf genannte „sucht laufende Maschinen“ entfällt (sie kommt nur aus dem Spawner der Basis). Der Kraterspringer erbt Vanillas `AbstractHorse` (Zähmen durch Reiten, Temperament), ein gezähmter gilt als gesattelt; Inventar, Sattel und Rüstung gibt es nicht; Weitsprung rechnet Höhe und Weite aus der echten Schwerkraft (`LowGravity.jumpStrength`, `Leap.speed`). Der Zackenhocker nutzt dieselbe Spawnregel wie die Merkur-Gegner (`MercuryMob.spawn`). Die Spiegelkäfer bündeln das Licht nur am Tag unter freiem Himmel.
- **Ganymed-Gelände 13zd (22.12.2026):** Höhenfeld `world/GanymedeTerrain`: Mosaik (Zellen 1.600, 45 % Furchenland) plus 60 lange Bänder; Furchen 8–18 Blöcke tief im Abstand 24–44, Furchenland 3 Blöcke tiefer als das dunkle Land; junge Krater löschen die Furchen unter sich. Krater, Strahlen und Kappen tragen den Reif-Block; Becken-Eis (im Steckbrief mitgenannt) wird nicht gebraucht, weil es sich vom hellen Staub kaum abhebt. Polarlicht ab 50° mit den Vorhängen des Jupiters.
- **Ganymed komplett neu 13zd2 (23.12.2026, ersetzt 13zd):** Schollen als Zellen von 2.800 (60 % dunkel), Bänder an ihren Grenzen (220–1.200 breit, 42 % der Grenzen ohne), 14 lange Bänder quer darüber, dazu Uruk und Arbela Sulcus; helle Schollen als Mosaik aus Feldern (1.100). Vier Arten Furchenland: gekippte Schollen, flache Rücken, glattes Eis mit Klüften, feine Furchen. Großstruktur aus festem Salz, damit die Kugel im All stimmt. Blöcke je Säule über `spacers:ganymede` (Materialregel), Biome behalten ihre IDs (`ganymede_ice` ist jetzt das Eisband). Neue Blöcke Ganymed-Eis (Hauptgestein, + Eimer → Wasser), glattes Ganymed-Eis (nicht rutschig), Ganymed-Gestein; Eisgestein kommt auf Ganymed nicht mehr vor. Polarlicht rot bis violett statt der Jupiterfarben, Stärke 0,35 am Äquator bis 1 ab 50°.
- **Europa-Gelände 13zg (22.12.2026):** Eigenes Gelände, nicht von Kallisto abgeleitet (Nutzer, 22.12.2026). Je Säule rechnet `EuropaTerrain` Eisdecke, Unterseite und Meeresgrund; eine eigene Materialregel (`spacers:europa`) setzt die Blöcke aus derselben Rechnung, ohne nachträgliche Features. Die 70 großen Doppelgrate hängen nicht am Weltseed, damit die Himmelskugel sie an der richtigen Stelle zeigt; kleine Grate, Chaosgebiete (außer Conamara), Eisklingen und Schlote schon. Europa-Eis ist nicht rutschig, weil die ganze Oberfläche daraus besteht. Die weißen Strahlen von Pwyll sind Vanilla-Schneeblöcke, dünnes Eis ist Vanilla-Eis über Wasser: Unter einem stehenden Spieler knackt es alle 10 Ticks und bricht mit 1/3 Chance (3 × 3). Offene Spalten frieren nicht zu. Der Ozean ist ein eigenes Biom unter y 88 (`water_evaporates` aus), dort liegt auch die Grenze, ab der Gießen gefriert. Der Anzug gibt auf jedem Körper ohne atembare Luft auch unter Wasser Sauerstoff (1 je Sekunde), auf der Erde nicht; leer gilt Vanillas Ertrinken. Unter Wasser verdeckt der Ozean Sonne, Jupiter und Sterne.
- **Europa-Bohrstation 13zh (22.12.2026):** Druckkugeln statt Röhren (Wasserdruck, und die Basis soll anders aussehen als Merkur- und Kallisto-Station). Die Station steht fest bei x 5.128, z −1.016, statt z −1.000 wie im Entwurf (Strukturraster 8 Chunks); im Umkreis von 60 Blöcken lässt `EuropaTerrain` kleine Grate, Krater, Eisklingen und Chaosgebiete weg. Eisdicke und Tiefe kommen aus derselben Geländerechnung, Beine wachsen nach unten zum Boden, Streben nach oben ans Eis. Strom: 12 Solarpanele, das Kabel zum Deck ist zwei Blöcke weit gerissen. Das Pult ist unzerstörbar (es kennt seinen Schacht), das Sonar lässt sich mitnehmen und wirkt überall auf Europa. **Tauchbecken:** Der Sauerstofferzeuger behandelt Wasser als dicht, wenn die Suche nach unten hineinläuft, seitlich und oben nicht; gilt überall. **Kabel:** Ein Netz beginnt jeden Tick beim nächsten Abnehmer, sonst hätte der erste Akku (200.000 FE) alles dahinter über eine Stunde lang ausgehungert; Solarpanele zählen nicht als Abnehmer. Der Spawner im gefluteten Modul bleibt leer bis 13zi1; Bosspeilung und Rufgegenstand kommen mit 13zi2 (die Kiste der Glocke füllt sich erst beim Öffnen).
- **Europa-Kreaturen 13zi1 (23.12.2026):** Alle fünf Arten kommen aus einem eigenen Spawner (`EuropaMob.tick`, alle 5 s je Spieler), weil Vanillas Spawner Meeresgrund und dünnes Eis fast nie trifft; er beachtet `spawn_mobs` und `spawn_monsters`. Die Schwimmer steuern ihre Geschwindigkeit selbst, ohne Wegsuche (offenes Wasser). Die Laternenqualle setzt echtes Licht als wassergefüllten Licht-Block, der mitwandert; sie merkt sich seine Stelle im Spielstand, damit keiner übrig bleibt. Als Ring ist sie weder anklickbar noch schiebbar. Der Echojäger vergleicht die Position beim Klick mit der beim Eintreffen des Rings (0,3 Blöcke Spielraum, langsames Sinken zählt nicht). Beute wie im Entwurf.
- **Schlotkrake 13zi2 (23.12.2026):** Das Schlotfeld liegt fest unter Conamara (`EuropaTerrain.LAIR_*`, ebene Arena Ø 68, 14 Schlote), der Altar 27 Blöcke südlich der Mitte. Die Arme sind nicht animiert, sondern aus dem Punkt ihres Werkzeugs berechnet (`mob/KrakenArm`, reine Rechnung mit JUnit): Der Server bewegt die Punkte, der Client zeichnet daraus denselben Arm, und die Trefferzonen (`PartEntity`) liegen auf dem Bild. In Ruhe schlängeln sich die Arme am Boden, zum Zuschlagen wölben sie sich. Je zwei Greifer (packen), Keulen (schlagen), Schaufeln (werfen weit) und Köderlaternen (ziehen heran). Der Panzer lässt nichts durch; ein gekappter Arm kostet 8 Leben und öffnet das Auge 6,5 s, Arme wachsen nach 35 s oder beim Phasenwechsel nach. Rufgegenstand **Köderlaterne**: sicher in der Taucherglocke, nachbaubar aus Prismarinscherben, Glowstone-Staub und Schleimball (Beute der neuen Arten).
- **Io-Gelände 13zj (23.12.2026):** Eigenes Gelände: zwei Stufen im Schwefel mit ausgefransten Abbruchkanten, Paterae mit ausgebuchtetem Umriss (Hauptkessel und zwei kleinere), Lavasee je nach Hitze offen, mit Krustenplatten oder erstarrt. Berge sind gekippte Schollen: eine sanfte, bereifte Seite, eine senkrechte, schräge Adern im Fels. Die Blöcke setzt wie auf Europa eine Materialregel (`spacers:io`) je Säule. Loki, Pele und Boösaule liegen in jeder Welt gleich, der Rest hängt am Weltseed. Loki selbst bricht nicht aus (Platz für die Vulkanwarte, 13zk). Schwefelboden fällt nicht wie Sand, sonst liefe er in die Lavaseen; er gibt 1 Schwefel, mit Behutsamkeit sich selbst. **Ausbrüche:** Zyklus 10 Minuten, 60 % der Zyklen; die Schlote liegen in den Lavaseen, darum muss keine Lava gesetzt werden. Ohne Luft steigt das Gas auf Wurfbahnen und bildet einen Schirm (eigene, addierende Partikel-Pipeline ohne Nebel). Die Brocken nutzen die Logik der Venus, zerfallen auf Io aber immer. Auf Venus und Io verschwinden Brocken, die aus den tickenden Chunks fliegen; vorher blieben sie in der Luft stehen.
- **Vulkanwarte 13zk (23.12.2026):** Das mittlere Geschoss liegt auf Höhe der Ebene, weil der Kraterrand 22 Blöcke über der Lava steht; ein Schacht verbindet es mit dem Maschinenraum unter dem Lavaspiegel. `IoTerrain` hält den Bauplatz im Umkreis von 34 Blöcken eben. Hülle aus oxidiertem Kupfer (Schwefel greift Kupfer an, und Türkis hebt sich von Gelb und Lava ab), Rot nur an Ausleger und Landeplatz, Truhen aus Kupfer statt Holz. Das Kranpult ist unzerstörbar (es kennt Ausleger und Kiste), der Seismograf nicht; er braucht 500 FE je Abfrage und schaut 2.500 Blöcke weit. **Erdwärme-Generator:** 60 FE/t bei neun Lavaquellen direkt unter der Maschine, je Quelle ein Neuntel; außerhalb von Io die Hälfte. Rezept: Titan, Kupferblöcke, Tellur, Akku, Gehäuse. **Kein JEI-Eintrag:** Lava als Zutat sähe aus, als würde sie verbraucht.
- **Io-Kreaturen 13zl (23.12.2026):** Vier Arten aus einem eigenen Spawner (`IoMob.tick`, alle 5 s je Spieler, fragt `IoTerrain` nach See, Ebene oder Lavazunge). Das Krustenfloß schwimmt 0,02 Blöcke über der Oberkante der Lavablöcke, damit es über Krustenplatten gleicher Höhe gleitet; gelenkt wird es vom Client des Reiters, Hunger und Abtauchen laufen im Tick, weil der KI-Schritt beim Reiten ruht. Gefüttert wird mit Schwefel (1 Minute je Stück), wilde Flöße tragen niemanden. Der Nadelgänger hat vier Trefferzonen (`PartEntity`); die zustoßende Nadel folgt einem synchronisierten Punkt, Server und Client rechnen dieselbe Bahn (`stroke`), der Renderer spannt die Sehnen nach. Schaden ohne Verursacher (Ausbrüche) trifft ihn einmal ganz, ein Schwertschwung an den Nadeln vorbei zählt nicht. Glutsterne fliegen wie die anderen Brocken und zergehen, wenn sie in die Lava zurückfallen. Damit sie sich verstecken können, bleibt auf Io jeder dritte gelandete Brocken zwei bis vier Minuten liegen; auf der Venus bleibt jetzt wirklich jeder vierte (vorher keiner, `disableDrop` verhindert auch das Setzen). Treffer stoßen mit eigenem, flachem Stoß: Vanillas Rückstoß wirft bei Ios Schwerkraft über 5 Blöcke hoch.
- **Horchposten 13ze (23.12.2026):** Fester Ort in der Kluft bei x 1.509, z 3.024 statt z 2.900 (dort ist sie gerade, 17 breit und überall 48 tief). `GanymedeTerrain` hält im Umkreis von 60 Blöcken Krater fern und den Rand eben; die Kluft selbst ist in jeder Welt gleich, der Plan hängt darum nicht am Seed. Hülle aus blankem Kupfer (ohne Luft läuft nichts an, und Orange hebt sich vom blauen Eis ab), Weiß nur am Kran. Die Röhren hängen an senkrechten Ketten von Querträgern, der Funkraum an waagrechten Ketten im Eis; schräge Gitterseile sahen ausgefranst aus. **Winde:** eine Entity, deren Kollisionskasten nur ihr Boden ist; Mitfahrende stehen darauf als Passagiere, gelenkt wird mit vorwärts und rückwärts am Server (10 FE je Tick Fahrt). Fehlt der Korb, hängt die Winde einen neuen ein. **Peilanlage:** Leitstein-Komponente ohne Leitstein (`tracked` aus), 1.000 FE je Kompass; vier Posten, auch der eigene. Winde, Rufposten und Peilanlage sind unzerstörbar (sie kennen ihren Schacht), der Funkschrank ist nur Zierde ohne Item.
- **Ganymed-Kreaturen 13zf (23.12.2026):** Eigener Spawner (`GanymedeMob.tick`, alle 5 s je Spieler, fragt `GanymedeTerrain`): Feilspan in den Talböden, Kippscholle auf den hellen Rücken, Lichtdrachen im dunklen Land (zum Pol häufiger), Kluftspanner höchstens einer im Umkreis von 96 Blöcken und nie näher als 50 am Horchposten (er hinge sonst im Schacht). **Kluftspanner:** Das Band sind neun Trefferzonen (`PartEntity`), auf denen man wirklich steht; der Renderer legt die Streifen auf dieselbe Kurve. Breite 5–24 statt 10–20, damit er auch in engen Enden hängt; nach dem Abschuss ruht er 2 s. **Feilspan:** „Eisen“ ist jeder Gegenstand mit „iron“ im Namen, auch aus anderen Mods; hart ist ein Treffer ab 5 Schaden. **Kippscholle:** liegt immer im Blockraster, damit ihre drei Stufen dort sind, wo man sie sieht; zusätzlich schlägt sie zu, wenn man vor ihrem Maul steht. Rüstung 12 mit Härte 8, auf dem Rücken und beim Aufbäumen von vorn 0. **Lichtdrachen:** Der letzte Schlag eines Spielers in der Nähe tötet ihn nicht, sondern reißt ihn los (ab 9 Leben); aus der Ferne stirbt er normal. Beute fällt nach dem Flug am Landeplatz.
- **Saturnringe 13zm (23.12.2026):** Die Dimension ist die Ringscheibe selbst im Maßstab 8,142: Saturns Mitte bei x/z 0, Ringebene y 128. So folgen Saturns Breite am Himmel und die Nacht (Schatten des Planeten, innen länger als außen) aus dem Ort. **Körper:** `saturn_rings` ist ein Himmelskörper im Abstand 0 von Saturn (`CelestialBody.isRing`); in der Navigation zählt er zu Saturn, dessen Reichweite jetzt der Ringrand ist. **Übergang** (`ship/RingMap`): näher als 40 Blöcke an der Scheibe; Ankunft 60–170 Blöcke über oder unter der Ebene, Austritt ab 200 Blöcken Abstand oder 600 Blöcke jenseits der Ränder. **Sonne** 15° über der Ebene (Saturns Neigung erlaubt bis 27°, dann läge der äußere Ring nie im Schatten). **Breite Lücken:** Encke 240 und Keeler 90 Blöcke (echt 120 und 15), sonst passten Pan und Daphnis nicht hinein. Dichte je Radius ist in jeder Welt gleich, damit Ring aus dem All und Ring vor Ort übereinstimmen; die Brocken folgen dem Weltseed. **Schwerelos** gilt für alles (`Entity.getGravity` 0), der Luftwiderstand von Vanilla bleibt bis zum Düsenrucksack (13zn). **Betten** setzen den Einstiegspunkt, schlafen geht nicht (die Nacht hängt am Ort, nicht an der Uhr). **Kein Wetter** in den Ringen. Die im Steckbrief genannten langen Schatten der Zinnen gibt es nicht: Minecraft wirft keine gerichteten Schatten. Der feine Staub der Cassini-Teilung sind einzelne kleine Brocken.
- **Düsenrucksack und Ring-Gefahren 13zn (23.12.2026):** **Schweben** (`life/Weightless`): eine Regel für Hände und Rucksack, je Tick nähert sich die Geschwindigkeit der gewünschten um höchstens die verfügbare Kraft (`life/Push`). Hände: ein Block (auch eines Schiffs) näher als 1 Block, 5 m/s, kostenlos; dicht über einem Block sinkt man auf ihn und steht (gehen, normal schnell abbauen). Schwerelos sind die Ringe ganz (auch an Bord, wie 13zm) und der Systemraum **außerhalb** der Schiffe; an Bord bleibt dort die Schwerkraft, sonst könnte man im All auf keinem Deck stehen. Bisher fiel man im Systemraum neben dem Schiff ins Leere. Neben einem Planeten treibt man mit ihm um die Sonne wie geparkte Schiffe, und wer ein Schiff verlässt, behält dessen Geschwindigkeit. **Rucksack:** eigener Slot „Rücken“ unter den vier Anzug-Slots, also zusammen mit Anzug und Rüstung; Schub 4 m/s², Spitze 10 m/s, 1 mB je Tick bei vollem Schub (Anfahren und Bremsen zusammen 100 mB, gleichmäßiges Treiben nichts). Die Bremse (Flugassistent wie beim Schiff, dieselbe Taste V) ist an, abschaltbar für echtes Treiben. Der Schub ist fest, darum ergibt sich von selbst, wo er trägt: Phobos und Deimos ja, große Monde nur zur Hälfte, Planeten nicht (dort zündet er gar nicht erst). **Rammen:** ab 0,4 Blöcken/Tick; je Block, der auf Eis trifft, bis 80 % Verlust bei Höchsttempo, das Eis bricht, das Schiff behält 80 % seiner Geschwindigkeit und pflügt weiter; nur in den Ringen. **Brocken** (`world/DriftRock`) kommen schräg von oben oder unten, nicht in der Ringebene (dort läge nach wenigen Blöcken ein anderer Brocken im Weg); im B-Ring etwa alle 14 s einer je Spieler, die meisten gehen vorbei. **Speichen** (`world/Spokes`) folgen allein aus Ort und Spielzeit, Server und Client brauchen kein Paket; sie bedecken 3,5 % des B-Rings und reichen 50 Blöcke über und unter die Ebene. Blitz im Mittel alle 15 s in ihrer Mitte, wie auf dem Jupiter (oberster Block verbrennt).
- **Eisminen 13zo (23.12.2026):** Plätze und Dockrichtung (`RingTerrain.mine`, eine von vier Achsen, möglichst nach außen) sind in jeder Welt gleich, das Aussehen folgt dem Weltseed. Der Ring lässt je Mine eine Bucht mit Radius ≈ 42 frei; die Zinne ist eine eigene, aufrechtere (`RingTerrain.pinnacle`), die Scheiben sind Schnitte derselben Zinne, nach oben auseinandergezogen. **Speichen:** Über jede Mine zieht alle 12.000 Ticks eine eigene (≈ 2–3 min); damit Schiffe am Dock nicht verbrennen, schützt der Mast die ganze Bucht vor Blitzen auf Schiffe. **Kabel:** läuft offen auf dem Sägering vom Mast zu den Akkus in der Knotenwand, drei Stück in einer Reihe fehlen (immer genug in der Logbuch-Kiste). **Sägepult** (`saw_console`, unzerstörbar): 100 FE/s Licht, 100 FE/s Säge, alle 180 s 8 Ringeis in den Behälter daneben, Schiffe im Umkreis 45 bekommen 50 mB/s. Der **Blitzfänger** gibt seine 20.000 FE je Blitz jetzt zuerst an Kabel und Maschinen direkt neben sich, erst dann an Akkus unter sich (gilt auch auf dem Jupiter). Das einzige Licht ohne Strom ist eine rote Fackel am Dock. Höhe mit Mast 76–105 statt 60–90 Blöcke.
- **Ring-Kreaturen 13zp (23.12.2026):** Eigener Spawner (`RingMob.tick`, alle 5 s je Spieler, nur wo der Ring dicht genug ist): Hirtenmond höchstens einer in 96 Blöcken, je höchstens zwei Schleuderpaare (an den Zinnen häufiger) und Speichenfächer in 64 Blöcken; nichts in den Buchten der Eisminen und nichts an Schiffen. **Ohne Rückstoß:** Treffer der Ringarten stoßen nicht, sonst triebe man nach jedem Schlag endlos ab. **Fesseln** ist Vanillas Langsamkeit; in der Schwerelosigkeit halbiert jede Langsamkeit die Kraft von Händen und Rucksack (`Weightless.push`). **Sicht:** Vanillas Sichtlinie geht durch Schiffe hindurch (ihre Blöcke liegen in der Werft); die Ringarten prüfen mit `Shipyard.clip`, hinter einer Schiffswand ist man sicher. **Hirtenmond:** hilft nur, wer nichts zum Festhalten in Reichweite und keinen Wasserstoff hat (`Weightless.adrift`), nach 3 s; der Zug endet, sobald man sich festhalten kann. **Speichenfächer** vergeht 10 s, nachdem seine Speiche weg ist. **Helmling** saugt erst nach einem Biss, der trifft.
- **Titan-Gelände 13zq (24.12.2026):** `world/TitanTerrain` rechnet je Säule Boden, Deckschicht und Methanstand; die Materialregel `spacers:titan` setzt alles, auch das Methan (kein `sea_level`, sonst liefe die Grube Sotra Patera voll und jeder See stünde gleich hoch). Meere, Schluchten, Berge, Krater und die großen Dünenmeere sind in jeder Welt gleich; kleine Seen, Eisberge, Flussbetten und Sandflecken folgen dem Weltseed. Weil niemand schwimmen kann, hat **jeder kleine See einen flachen Strand** und die Grube keine zu steile Wand. **Methan** ist nicht „wasserartig“: eigene Bewegung (`Titan.Methane.move`), Restgewicht 55 %, Hüpfer bis zwei Blöcke, kein Sturzschaden, es löscht Brände; an jeder Tiefe so kalt wie das Ufer. **Fallbremse** über Vanillas Attribut `air_drag_modifier` statt eigener Bewegung, Sturzschaden ganz aus. **Regen** folgt allein aus Ort und Spielzeit (`TitanAir.rain`: Zellen von 4.000 Blöcken, 10-Minuten-Takt, 4 Minuten lang, im Schnitt 1 % der Zeit am Äquator, 9 % an den Polen), Vanilla-Wetter gibt es auf Titan nicht. **Feuer** erlischt beim Setzen, brennt aber in dichten Räumen. **Himmel:** Sonne, Sterne und Saturn blenden zwischen y 600 und 700 ein. Von Titan aus sähe man Saturns Ring genau von der Kante (nur einen Strich); er ist deshalb 5° gekippt gezeichnet. Saturns Licht erhellt die Nacht am Boden nicht (Dunst). Eisströme an Doom Mons sind Vanilla-Packeis (rutschig). Kiesel und heller Boden fallen nicht, nur der Sand.
- **Methan 13zr (24.12.2026):** Kein neues Gerät: Der Ölanschluss der Raffinerie nimmt Rohöl **oder** Methan, der Treibstoffanschluss gibt Kerosin oder Wasserstoff; ein Tank hält immer nur eine Sorte, und mit dem falschen Treibstoff im Ausgang wartet die Maschine. 2 mB Methan geben 3 mB Wasserstoff (so viel ergibt flüssiges Methan wirklich) bei 40 FE, also ein Drittel des Stroms der Elektrolyse. Graphit sammelt sich in der Steuerung bis 64 Stück, dann steht sie still; leere Hand oder Trichter darunter holt ihn heraus. Im Generator zählt Methan wie Rohöl (60 FE je mB). „Tank am See füllen“ (Steckbrief) macht der vorhandene **Gasschöpfer**: Liegt er in Methan, pumpt er auch im Stand 500 mB je Sekunde in Tanks, die leer sind oder schon Methan halten. Triebwerke verbrennen kein Methan. Der Generator braucht wie überall keinen Sauerstoff.
- **Titan-Kreaturen 13zt (24.12.2026):** Eigener Spawner (`TitanMob.tick`, alle 5 s je Spieler): Jollen und Funkenzüge in den Dünen, Zauberinseln über mindestens 6 Blöcken Methan, ein Pfeifer je Schluchtabschnitt, Drehlinge überall; Drehling und Funkenzug am Tag fünf- bis siebenmal seltener. **Dünenjolle:** Der Wind gibt längs der Dünen (Ost–West) 0,8 Blöcke je Tick, quer 35 % davon, auf anderen Körpern 35 %; jeder Block bergauf kostet 5 % Fahrt. Sie behält ihre Fahrt ohne Taste, die Rückwärtstaste bremst. Ohne Reiter schläft eine zahme mit gefaltetem Segel, wilde schlafen nachts. **Drehling:** ab 5 Blöcken Abstand kann er nicht mehr lenken (Zeit zum Ausweichen), es stürzt immer nur einer zugleich; unter einem Dach hängt er sich zum Schlafen auf (Hafen 13zs). **Zauberinsel:** dreht sich nie, damit die Ketten auf Server und Client am selben Ort hängen; beladen steuert sie das nächste Ufer im Umkreis von 150 Blöcken an; nach 14 Schaden kurz hintereinander zerplatzt sie für 8 s. **Schluchtpfeifer:** trägt bis 4 Blöcke über den Rand und dann zum nächsten festen Boden, möglichst in Blickrichtung. **Funkenzug:** Server und Client merken sich den Weg des ersten Bogens, die anderen laufen ihm nach; jeder Bogen hat 8 Leben, ein einzelner flieht nur noch.
- **Hafenstation 13zs (24.12.2026):** `TitanTerrain.harbour` schneidet in jeder Welt gleich eine Terrasse (64 × 80, 4 Blöcke über dem Meer) in das Kliff nördlich der Mündung von Vid Flumina, stellt den Felssockel des Leuchtturms daneben und lässt das Meer davor auf 32 Blöcke abfallen (Entwurf: 28). Eine Slipanlage führt aus dem Meer auf den Kai, sonst käme niemand mehr heraus. **Hafenpult** (unzerstörbar, kennt den Plan): 100 FE/s Licht, 100 FE/s Pumpe; die Pumpe gibt dem Generator 60 mB/s (er verbrennt 20) und der Raffinerie 60, die Raffinerie bekommt höchstens 600 FE/s und erst ab 4.000 FE Vorrat, damit Licht und Glocke Vorrang haben. Ihr Wasserstoff geht an Schiffe im Umkreis von 14 Blöcken, sonst in die Kugeltanks (Zierde). **Tauchglocke** (`DivingBell`) erbt den Förderkorb; mit Strom hat man darin Luft und Wärme, und der Anzug füllt sich. **Leuchtfeuer:** Ob es brennt, merkt sich die Welt (`HarbourLight`), alle zwei Sekunden geht ein Bit an jeden Spieler auf Titan, weil der Turm weit außerhalb der geladenen Chunks liegt; gezeichnet wird es ohne Nebel und maßstäblich herangeholt. Boote aus Holz (Blasseiche, rote Wasserlinie, Mangrove), damit man sie sofort als Boote erkennt. **Huygens** (`HuygensProbe`): Tafel als Lesepult, Kompass ohne Leitstein. **Dunstdecke:** Über y 600 zeichnet `TitanSkyFx` die Oberseite des Dunsts; vorher sah man dort Sterne unter dem Horizont. Der letzte Satz des Ring-Logbuchs nennt jetzt die Lage des Hafens; das Hafen-Logbuch weist weiter nach Triton.
- **Saturn, der Planet 13zu (25.12.2026):** Leere Dimension mit den Noise-Settings des Jupiters. `world/GasGiant` sagt für Jupiter und Saturn, was die Luft an einem Ort tut (Temperatur, Wind, Blitze, Helium-3, Druckgrenze); Gefahren, Gasschöpfer und Blitzfänger fragen nur noch dort. **Höhen:** Dunst ab y 850, Ammoniakwolken ab 650, braune ab 480, Wasserwolken ab 320, Heliumregen ab 190, Druckgrenze 70. **Wind:** 9 m/s² am Äquator (dreimal Jupiter), ab 30° nur noch ein Siebtel davon. **Umrunden:** Wer auf Jupiter oder Saturn über den Ost- oder Westrand der Karte fliegt, kommt auf der anderen Seite herein; der Wind trüge Schiffe sonst über die Weltgrenze. **Sechseck:** liegt als echtes Sechseck in der Welt (Mitte x 0, z −31.500, Wände 1.500 von der Mitte, Auge 700 breit), denn genau auf dem Pol wäre es auf der Karte nur ein Streifen am Rand. Auf der Kugel im All sitzt es auf dem Pol, und wer dort hineinfliegt, kommt an derselben Stelle im Sechseck an (`SaturnAir.arrival`, bis 20° um den Pol). Die Wolken liegen darin tiefer (Boden y 520, im Auge y 330) und türmen sich am Rand 60 Blöcke auf, sonst sähe man die Wände aus der Ferne nicht. Keine blockige Wolkendecke: Von oben zeichnet der Client die Wolkenoberseite, die Wände und den Ring als Himmelsbild (`client/SaturnSkyFx`), alles hinter Schiffen und Bauwerken. **Ring:** steht je nach Breite richtig am Himmel (am Äquator ein Strich, ab 64° unter dem Horizont, also nicht vom Sechseck aus); die Sonne steht wie in den Ringen 15° nördlich der Ringebene, sein Schatten fällt darum auf 4° bis 22° Süd. Kein Hagel (nicht im Steckbrief). Im Heliumregen fängt ein Gasschöpfer so viel Helium-3 wie im Auge des Roten Flecks.
- **Das Gerippe und die Cassini-Boje 13zv (25.12.2026):** Zwei weitere Arten von `jupiter_build`, immer gleich ausgerichtet und in jeder Welt gleich. `SkeletonLayout` legt Knochen als dicke Kurven einmal in ein Gitter (≈ 24.000 Blöcke, 60 ms). Boden y 440, unter dem Schachtrand (y 520), damit man es erst vom Auge aus sieht. Knochen aus Knochenblock und Kalzit, Haut aus dunkler Keramik, Fäden aus Vanillas bleichem Hängemoos. Kein Strom, kein Licht, keine Luft (Nutzer: nur die Windorgel). **Windorgel** (`organ_pipe`, unzerstörbar, 1 bis 6 Kerben): Fortschritt des Lieds im Speicher statt in der Welt, nach 10 s Pause von vorn; wer sich nach mindestens zwei richtigen Tönen vertut, steht 3 s im Dunkeln. **Cassini:** Goldfolie aus Wabenblöcken (kein wertvoller Block). Neue dritte Seite auf der Huygens-Tafel nennt den Ort; schon gebaute Tafeln bleiben bei zwei. **Wetter:** Regen in der Oberwelt färbt das Licht auf Saturn und Jupiter nicht mehr (`LevelMixin`).
- **Der Organist 13zw (25.12.2026):** Arme aus zwei Knochen, gerechnet aus dem Ort der Hand (`mob/OrganistArm`, JUnit): Mit dem Ellbogen nach unten liegt der ganze Unterarm am Boden und fegt, mit dem Ellbogen nach oben steht er hoch und schlägt. Treffen kann der Unterarm nur, wer mit den Füßen unter 0,6 Blöcken ist: Springen genügt. Die Leiste hat zehn Teile zu 30 Leben: sechs Arme, vier Stücke im Dunkeln. Körpertreffer prallen ab, solange er Arme hat; nach 30 Leben in einem Auftritt verschwindet er, sonst wäre der letzte Akt in zwölf Sekunden vorbei. Die abgetrennte Hand ist ein eigenes Wesen (`organist_hand`) mit einem Auge auf dem Handrücken; verschwindet sie anders als durch Tod oder Heimkehr, wächst der Arm nach. Sein Schrei stößt zur Mitte, das Fegen leicht nach innen, damit niemand über die Kante fliegt. Blindheit und Dunkelheit verdecken jetzt auch die selbst gezeichneten Himmel (Saturn, Planeten und Monde überall).
- **Uranus-Hülle 13zx (25.12.2026):** Neues Körperfeld `tilt` (Grad): Die Achse kippt **immer zur Sonne hin**, nicht wie in echt fest im Raum, sonst wechselte mit dem Umlauf (75 h) die Tagseite; so stimmt „Norden immer Tag“ auf der Kugel und in der Dimension. Ringe und Mondbahnen kippen mit, die Karte im Navigationscomputer zeigt die Bahnen flach. **Himmel aus der wahren Lage** (Sonne nahe dem Pol, Monde, Nachbarplaneten, Ringe) statt Vanillas Tagesbogen, Dämmerung zwischen 15° Nord und Süd. **Monde** (Abstand/Radius): Miranda 5.400/130, Ariel 6.700/230, Umbriel 8.300/235, Titania 10.700/300, Oberon 13.200/290; Umlauf 1 Tag echt = 1 Stunde. **Ringe:** neun Linien an echten Abständen, breiter als in echt. **Wind** höchstens 4 m/s² bei 50°, am Äquator 40 % davon nach Westen. **Sonnenstrom** fest ein Sechzehntel mal Tageslicht des Orts. **Gasschöpfer** nur in den Methanwolken, nur Wasserstoff. **Diamantbrocken** brechen oben liegende weiche Blöcke, doppelt so oft wie Jupiters Hagel, nur an unverstärkten Teilen der Hülle. **Magnetpole** bei x ±27.500, z ±9.470.
- **Uranus-Kern 13zy (25.12.2026):** Höhenfeld mit schiefen Körpern: Kristalle und Eisentrümmer sind konvexe Körper aus Ebenen, jede Säule schneidet daraus eine Spanne. Lava steht überall auf y 22 (Meeresspiegel der Dimension). **Einschlagsnarbe** in jeder Welt bei x 12.000, z 6.100 (Streifen ohne Wind), in der Mitte 180 Blöcke eben für den Boss. Gesteinsbänder sind Vanillas glatter Basalt, Eisentrümmer Vanillas Roheisenblöcke. **Diamantsplitt** gibt 0–1 Splitter, Rohdiamant-Kristall 2–4 (Eisenspitzhacke), Behutsamkeit den Block. Ganz finster ist es nicht: 22 % Himmelslicht nur fürs Auge, sonst sähe man die Berge nicht. **Druck** ab y 440: Je Sekunde bricht ein Außenblock mit 1 % (oben) bis 4 % (ab y 280) mal dem Anteil ohne Titan. Das Schiff merkt sich nur die **Zahl** verstärkter Außenblöcke (`plated`), nicht welche; wer anbaut, dessen Anteil sinkt. **Hülle verstärken** am Werftportal: gelandetes Schiff, 1 Titanbarren je 8 fehlende Außenblöcke aus dem Inventar, 25 FE je Block, kein Rezept; bricht es ab, fällt das Titan heraus. Zerlegen nimmt die Verstärkung weg. **Druckschutz** (Vorlage aus 4 Titanbarren, 4 Kohlefaser, 1 Titanblock; Schmiedetisch mit Titanbarren) lässt sich mit dem Hitzeschutz verbinden. Ohne ihn 4 Schaden je Sekunde, dichte Räume schützen. Die Todesmeldung „zerquetscht“ nennt nicht mehr Jupiter.
- **Festkörperakku 13zz1 (25.12.2026):** 800.000 FE (vierfach, Steckbrief), sonst wie der Akku: gleiche Abgabe von 200 FE je Tick, behält die Ladung beim Abbauen. Eine Ladung des Akkus im Rezept geht verloren, wie bei den anderen Maschinen. **Tagmonde** über dem Uranus zeigen nur ihre helle Seite, die Nachtseite wäre am hellen Himmel ein schwarzer Klumpen.
- **Uranus-Bauwerke 13zz2 (25.12.2026):** Zwei weitere Arten von `jupiter_build` (`CatcherLayout`, `DiverLayout`), auf dem Boden statt schwebend: Die Struktur sucht im Umkreis von 24 Blöcken die ebenste Stelle (Fänger: Dünen mit höchstens 12 Blöcken Höhenunterschied und Schwarzeis in höchstens 260 Blöcken, dorthin dreht er sich; Schiff: Eis mit höchstens 2). **Kelche:** Haut aus hellblauem Glas, Rippen aus Titan, innen ein leuchtender Stempel. Mit Strom gehen sie in 12 s nacheinander auf (das Pult tauscht je Sekunde die Blöcke einer Stufe, nie durch Selbstgebautes), ohne Strom wieder zu. **Eisstrom:** 800 FE/s, solange der Hebel neben dem Pult an ist und unter beiden Elektroden Schwarzeis liegt; ohne Hebel ist der Strom sofort weg. Davon 100 Licht, 200 Luft, 20 Fangen, bis 500 für das Werftportal ab 2.000 FE Vorrat. **Fang:** 1 Splitter je 10 s, nur bei ganz offenen Kelchen und wenn jemand in der Nähe ist. Die Stiele sind mit Diamantsplitt gefüllt. **Werftportal:** 17 Blöcke zwischen den Schienen, 19 lang; im Fass daneben 30 bis 45 Titanbarren. **Tauchschiff:** Die Engstelle ist 1,5 bis 2 Blöcke hoch (ducken); im Heck in jedem vierten Wrack ein Druckschutz.
- **Uranus-Kreaturen 13zz3 (25.12.2026):** Eigener Spawner (`UranusMob.tick`, alle 5 s je Spieler) nach Luftschicht, am Kern nach Gelände; in der ganzen Einschlagsnarbe spawnt nichts. **Nietling:** Schwarm zu 6–10 in den Methan- und Schwefelwolken; ist ein Schiff in der Nähe, kommen so viele, wie es braucht (höchstens 64). Plätze vergibt `ship/Rivets` je Sekunde, Reihe für Reihe, Seiten zuerst; nur so viele setzen sich, wie Außenblöcke ungeschützt sind (acht je Tier). Sie gehen über y 800, nach dem Verstärken, wenn man sie schlägt oder ihr Block fehlt. Der Druckhinweis zählt sie mit. **Faltkranich:** 40 Blöcke Sicht, hängt 3 s still 10 Blöcke über der Beute, kreist gut 2 s, ab 5 Blöcken kann er im Sturz nicht mehr lenken; gefaltet unverwundbar, Geschosse prallen ab. Am Kern seltener und nur über Dünen. **Gegenbild:** geht 8 bis 16 s als Spiegelbild mit und bleibt dann zurück, während man läuft. Im Eis ist es unverwundbar; hält es die Füße, zählen Treffer auf seine Hände (6 Schaden lösen den Griff, sonst höchstens 8 s). Schlägt man das Eis weg oder rutscht es mit Schwung über den Rand, zappelt es mindestens 5 s an Land, verliert dort 1 Leben je Sekunde und kriecht zum nächsten Eis.
- **Der Umwerfer 13zz4 (25.12.2026):** Ein Eisenwidder (Nutzer) statt zwölf loser Brocken; Kampf wie im Entwurf, nur rammt er, statt mit einer Faust zu schlagen, und stampft, statt die Schwerkraft zu drehen. Er bewegt sich selbst (keine Wegsuche), klettert über Felsen und bleibt im Umkreis von 54 Blöcken. Vier Trefferzonen (Herz, Brust, Hinterteil, Kopf); das Herz ragt an den Flanken heraus, darum trifft man es nur von der Seite. **Rutschen:** Der Server gibt den Spielern jeden Tick 0,05 Blöcke in Kipprichtung dazu; ein Sprung wird dabei verschluckt. Die Richtung sucht `UranusTerrain.slide` (bis 67° neben „weg von ihm“), möglichst gegen einen Felsen. Hinter einem Felsen erreicht das Rad niemanden. **Einschlag** setzt das Leben auf 2, auch durch Rüstung und Schild, tötet aber nie. **Rufen** mit einem Diamantblock, beliebig oft; er erscheint 10 Blöcke nördlich des Altars, geht nach einer Minute allein und heilt nach 5 s ohne Gegner. Beute wie im Entwurf, dazu 4–8 Eisenblöcke und 6–12 Schwarzeis.
- **Fabric F1 (25.12.2026):** `fabric/` ist ein Gradle-Modul neben dem NeoForge-Build im Hauptverzeichnis und kompiliert `src/main` direkt mit, statt den Code nach `common/` zu verschieben. NeoForges Start liegt in `de.spacers.neoforge`; `SpaceRS` behält nur Mod-ID und Log. Bis F5 kommt das Modul nur mit `-Pfabric` dazu.
- **Fabric F2a (25.12.2026):** Die Ereignisse, die beide Loader haben, laufen über `platform/Hooks`, Loader-Dienste über `platform/Platform`; der Spieler-Tick (Schwerelosigkeit, dünnes Eis) kommt auf beiden aus `PlayerMixin`. Fabric speichert Spielerdaten und Flaschen als Anhänge `spacers:data`/`spacers:tanks`, hält Werft-Chunks mit dem Tickettyp `spacers:shipyard` und liest `config/spacers.properties`.
- **Fabric F3 (25.12.2026):** Maschinen speichern Strom und Flüssigkeiten in eigenen kleinen Klassen (`platform/EnergyStore`, `FluidStore`), im selben Format wie bisher; Transaktionen kennt nur die Sicht des jeweiligen Loaders. Intern gilt überall mB, auf Fabric gehen nur ganze mB über die Grenze, der Rest bleibt beim Geber. 1 E (Team Reborn Energy) = 1 FE. Flüssigkeiten mit eigenen Komponenten (gibt es bei uns nicht) nehmen die Tanks nicht mehr an, sie verlören sie darin.
- **Fabric F2b (25.12.2026):** Alles, was wir anmelden, merkt ein eigener `platform/Registrar` vor und liefert einen `Reg<T>` (kein `Holder`, den versiegelt Vanilla); NeoForge legt die Einträge an `RegisterEvent` an, Fabric in fester Reihenfolge beim Start. Flüssigkeiten sind ein `FluidSpec`, aus dem jeder Loader die eigene Klasse baut. Was bisher nach dem NeoForge-`FluidType` des Methans fragte, fragt jetzt den Tag `spacers:methane`.
- **Fabric F4 (25.12.2026):** Trefferzonen großer Kreaturen erben von `platform/BodyPart`, der einzigen Klasse mit einer Fassung je Loader: auf NeoForge bleibt es dessen `PartEntity` (andere Mods erkennen sie), auf Fabric eine eigene Entity mit eigener Liste je Welt, weil Vanilla nur Drachenteile kennt. Atmen, Ertrinken und Items in Flüssigkeiten laufen auf Fabric über Mixins in `de.spacers.fabric.mixin`; stimmen unsere Regeln mit denen des Spiels überein, bleibt Vanillas Ablauf unberührt. Methan bewegt sich auf beiden Loadern nach `world/Methane`. Die Biom-Modifier gibt es nur einmal, das Fabric-Modul benennt sie beim Bauen um.
- **Fabric F5 (25.12.2026):** Der Client meldet alles über `client/SpaceRSClient` an, je Loader ruft eine Einstiegsklasse dessen Methoden auf. Nebel, Anzug und Jetpack hängen auf beiden Loadern an gemeinsamen Mixins statt an NeoForge-Ereignissen; das Jetpack-Modell liegt im Render-State von GeckoLib. `./gradlew build` baut immer beide Jars.
- **Rohöl (25.12.2026):** Lebewesen sinken darin langsam (≈ 0,6 Blöcke/s), waten langsam und kommen mit der Sprungtaste wieder hoch und über den Rand; auf beiden Loadern dieselbe Rechnung (`world/CrudeOil`). Niemand treibt von selbst oben, man ertrinkt darin wie bisher.
- **Wetter (25.12.2026):** Vanillas Wetter (eines für den ganzen Server) gibt es nur auf Erde und Mars (Staubsturm); alle anderen Körper und der Systemraum bleiben hell, Solarpanele liefern dort immer voll (`LevelMixin`). Ein neuer Planet mit Vanilla-Wetter muss dort eingetragen werden.
- **Sicht der Mobs (25.12.2026):** Schiffswände verdecken die Sicht aller Mobs, auch der von Vanilla (`LivingEntityMixin` in `hasLineOfSight`). Glas zählt wie an Land als Wand: Durch ein Fenster greift niemand an.
- **Fabric F6 (25.12.2026):** Der Port ist fertig, beide Loader sind gleichwertig und jede Änderung wird auf beiden geprüft (`FABRIC.md`, „Regeln für neuen Code“). Wer am Steuerstand sitzend ausloggt oder den Server stoppt, sitzt danach wieder dort, auch wenn das Schiff sich weiterbewegt hat.
- **Neptun-Hülle 13zz5 (26.12.2026):** `GasGiant.NEPTUNE` neben Jupiter und Saturn (Blitze, Druckgrenze, Umrunden, Wind), dazu der Druck des Uranus ab y 460 (`Uranus.pressure` gilt für beide). **Dunkler Fleck** (`NeptuneAir.spot`) allein aus der Spielzeit gerechnet, Server und Client brauchen kein Paket; der erste einer Welt liegt im Süden, dann abwechselnd. Er wächst zwei Stunden und schrumpft in den letzten vier; dazwischen misst er 8.800 × 4.400. Die Wolken fallen darin als Trichter bis zum Meer ab, in seine Mitte scheint die Sonne. **Stoßfronten:** zwölf rund um den Planeten, sie laufen mit 50 Blöcken/s nach Westen (ein treibendes Schiff schafft 30, sonst käme die Front nie vorbei), etwa alle drei Minuten eine. Volle Stärke haben sie bis etwa 23° Breite, ab 35° und beim Fleck gibt es keine. Schub 10 m/s; quer getroffen kippt und dreht sich das Schiff, und das Reaktionsrad hält es erst wieder, wenn die Front vorbei ist. Blöcke gehen nicht verloren. **Gasschöpfer:** Wasserstoff in allen Wolken, nichts im Meer, kein Helium-3 (steht nicht im Steckbrief). **Navigationscomputer:** Mit Ziel Neptun zeigt das HUD dort Entfernung und Richtung zum Fleck, vom Blick aus. **Himmel:** Triton läuft mit negativer Umlaufzeit rückwärts; die Ringe stehen nach Breite am Himmel. Kugel, Ringe und Triton sind um 28° zur Sonne gekippt wie beim Uranus, der Tagesbogen am Himmel nicht. Die Schatten der Federwolken fallen bei tiefer Sonne höchstens 250 Blöcke weit.
- **Neptuns Meer 13zz6 (26.12.2026):** Kein Wasser aus Blöcken, nur Nebel, der trägt. **Schiffe:** Der Auftrieb wächst von y 300 (nichts) bis y 200 (das ganze Gewicht) und darunter weiter (`NeptuneAir.lift`); der Flugassistent rechnet ihn mit. **Schwimmen:** außerhalb des Schiffs ohne Gewicht wie in den Saturnringen (`life/Weightless`), aber mit Zügen in Blickrichtung (3 m/s, im Sprint 5), Leertaste hoch, Schleichen runter; ohne Taste bleibt man stehen. Wer von oben hineinfällt, wird auf etwa 40 Blöcken abgebremst, ohne Schaden. Der Düsenrucksack bleibt dort aus. An Bord gilt normales Gewicht. Gegenstände schweben. **Meeresleuchten:** Leuchtpunkte entstehen nur beim Client an allem, was sich schneller als 0,8 m/s bewegt; ein paar schwache treiben immer um die Kamera, sonst sähe man die eigene Bewegung nicht. **Treibeis** (`world/NeptuneIce`): höchstens ein Berg je 88 × 88 Blöcke, in Feldern mit offenem Meer dazwischen, 18 bis 80 Blöcke groß, oben flach, mit Spitzen und Kiel; ab 40 Blöcken Größe mit einer Höhle und zwei Tunneln. Neue Blöcke **Heißes Eis** und **Schweres Eis** (leuchtet mit Stufe 7, Eisenspitzhacke); das schwere steckt in Adern und an den Höhlenwänden. Verwendung ab 13zz7. **Druckschaden** stößt nicht mehr weg, auch nicht auf Uranus, Jupiter und Saturn (Tag `no_knockback`).
- **Deuterium und Fusionstriebwerk 13zz7 (26.12.2026):** Der Elektrolyseur bekommt einen Eingang für **Schweres Eis** und einen Ausgang für die **Deuterium-Probe**: 400 Ticks und 16.000 FE je Stück, ohne Wasser; liegt Eis darin, hat es Vorrang vor dem Wasser. **Fusionstreibstoff** ist eine eigene Flüssigkeit in den normalen Tanks (0,2 kg/mB), ein Eimer aus 4 Deuterium und 4 Helium-3. **Fusionstriebwerk:** 3.000.000 N (dreimal das Hochleistungstriebwerk) bei 0,25 mB je Tick (ein Sechzehntel davon), 2 t; Rezept aus Hochleistungstriebwerk, zwei Helium-3, zwei Schwerem Eis und drei Titanblöcken. Erfolg „Sternenfeuer“. Kein Fusionsreaktor (Nutzer 11.12.2026). Trichter erreichen die neuen Slots nicht, wie schon den Flaschenslot.
- **Neptun-Bauwerke 13zz8 (26.12.2026):** **Station:** ein fester Eisberg (x 4.808, z 2.408, in jeder Welt derselbe) in einem dichten Eisfeld, ohne Höhle; Landeplatz auf dem Dach, Schleuse, Treppenhaus, Halle, Schlafraum und Ofenraum im Eis, darunter eine Röhre und sechs Kugeln. In der Station gilt Gewicht wie an Land. **Eisofen:** drei Schweres Eis starten ihn, jedes brennt 20 Minuten, höchstens neun auf einmal; geht er aus, gehen die Lichter von unten nach oben wieder aus. Er versorgt Luft, Aufzug (Halt in jeder Kugel), Horchgerät und Lautsprecher. **Horchgerät:** nennt bis zu vier Lebewesen in 200 Blöcken mit Richtung und Entfernung, die Nadel zeigt auf das nächste. **Lautsprecher:** spielt den Atem, nach acht Sekunden antwortet es von unten; daran hängt 13zz10 den Boss. **Atem:** alle 40 Minuten für jeden im Meer hörbar. **Geisterschiff:** ein echtes Schiff im stillen Kern des Flecks, halb im Meer (y 302), mit vollen Tanks und verstärkter Hülle; es entsteht erst, wenn jemand näher als 480 Blöcke kommt, und verschwindet mit seinem Sturm, sobald niemand in der Nähe ist. Wer das Steuer nimmt oder es zerlegt, behält es für immer. Seine Laterne sieht man 2.400 Blöcke weit. **Voyager-Boje:** y 880 über den Wolken auf 86° Nord (x 3.208, z −24.952), mit den echten Daten und einem Kompass zur Station.
- **Neptun-Kreaturen 13zz9 (26.12.2026):** Werte und Beute wie im Entwurf. **Wellenreiter:** fünf bis acht, zehn Sekunden vor der Front; einer auf dem Bug warnt 15 s vorher mit aufgestellter Finne und bleibt auch beim Dimensionswechsel sitzen. **Laken:** drei hängen am Geisterschiff, weitere treiben am Rand des Flecks. Losreißen nach knapp zwei Umdrehungen in schneller Folge oder ab 5 Schaden; über einem Piloten verdeckt es nur die Sicht und schadet nicht. **Bohrling:** gräbt nur in Eis, das dort von Natur aus gewachsen ist, nie in der Station und nie in Gebautem; an einer Ader lässt er höchstens einen Krümel Schweres Eis je Minute fallen. **Hippokamp:** jede dritte Leuchttinte zähmt im Schnitt, höchstens 9 m/s, hoch und runter mit dem Blick. **Sirene:** packt unter 4,5 Blöcken, zieht nach unten und lässt nach 9 Schaden oder zehn Sekunden los. In der trockenen Station greift niemand an. Im Frieden erscheinen Laken und Sirene nicht.
- **Der Gott Neptun 13zz10 (26.12.2026):** Kampf, Werte und Beute wie im Entwurf. **Halle:** in jeder Welt dieselbe, gut 150 Blöcke nördlich der Station (x 4.808, z 2.255), ein einziges Tor nach Süden unter einer Eiskrone; Hallenboden y 136 statt 130, damit der Berg ganz über der Druckgrenze liegt. **Er ist immer da** und schläft, statt gerufen zu erscheinen: Der Lautsprecher nennt jetzt Richtung und Entfernung und weckt ihn für 20 Minuten; er hebt den Kopf erst, wenn jemand die Halle betritt. Dann gehen von Reihe zu Reihe die Lichter an. „Versinken“ heißt darum: Er geht heim, setzt sich und schläft wieder ein, gebrochene Säulen frieren nach. **Dreizack:** kein Gegenstand; ein Klick auf den Schaft zieht ihn heraus, er wird klein und fliegt neben einem mit, der nächste Klick (links oder rechts) wirft ihn. Hinter dem Ziel senkt sich seine Bahn, damit er in der Halle stecken bleibt. In Phase 3 kommt der erste von zwei Würfen sofort zurück, erst der zweite bleibt stecken. **Ringe:** drei je Stoß, 8,4 Blöcke/s, von einer Lücke zur nächsten schwimmt man im Sprint rechtzeitig; geworfen wird erst, wenn der letzte unterwegs ist. **Phase 3:** Er schreitet in die Mitte der Halle, die Strömung dreht sich dort um ihn und zieht zu ihm hin. **Neu gegenüber dem Entwurf:** Wer ihm zu nahe kommt, den fegt er mit der freien Hand weg (8 Schaden), sonst hätte der Sog keine Folge. Gezähmte Hippokampe werfen ihren Reiter ab, solange er wach ist. Im Frieden wacht er nicht auf.
- **Triton-Gelände 13zz11 (27.12.2026):** Alles Benannte und alle Geysire sind in jeder Welt gleich, am Weltseed hängen nur die kleinen Unebenheiten und die Fenster aus klarem Eis. Richtung und Länge der Doppelgrate und Gräben sind gewählt (das Verzeichnis nennt nur Mittelpunkte). **Rückseite und Nordkappe** nach dem Vorbild des Pluto: Eisklingen (Tartarus Dorsa) und Vielecke (Sputnik Planitia). Blöcke: Stickstoffeis, klares Stickstoffeis (glatt), Triton-Wassereis (mit Eimer → Wasser), erstarrte Eislava, Tholinstaub; keine Erze. **Anzug:** `Heat.SUIT_MIN` −250 °C, überall. Der Dunst am Horizont ist gezeichnet, die Luft hat Dichte 0. Umgebungsgeräusch und Musik wie auf dem Mond.
- **Wärme und Geysire 13zz12 (27.12.2026):** **Wärme** ist Blocklicht ab 12 am Eis (eine Fackel wirkt zwei Blöcke weit) oder ein Block im Zustand „an“ (laufende Maschinen, auch wenn sie kaum leuchten). Das Eis direkt neben einer neuen Wärmequelle geht nach 3 s auf, der Rest nach und nach. Gilt in allen Dimensionen. **Eigener Geysir:** geschlossener Hohlraum bis 40 Blöcke, darüber höchstens 9 Blöcke Eis, das unterste davon klar; bricht nach 3 s, bläst eine Minute, 60 Blöcke hoch. Er wird nicht gespeichert. **Naturgeysire** rechnen Server und Client getrennt aus Ort, Tageslicht und Zeit, ohne Paket. Im Gas ist man schwerelos und nimmt keinen Sturzschaden; an Bord eines Schiffs wirkt es nicht. **Schiffe** schiebt es mit höchstens 4 m/s². Die Säulen sind graubraun statt schwarz gezeichnet, sonst sähe man sie vor dem schwarzen Himmel nicht. Die **Triebwerksflamme** wirkt nur auf Triton, 4 bis 9 Blöcke weit; ein Fenster aus klarem Eis sprengt sie mit einer Chance von einem Viertel je Treffer.
- **Sprungkristalle 13zz13 (27.12.2026):** Drusen am Grund und an den unteren Wänden der **erloschenen** Schlote (an den Spitzen der schwarzen Fächer), in jeder Welt an denselben Stellen, nie in lebenden Geysiren. Sie leuchten mit Stufe 7, das Stickstoffeis
  verträgt das. Eine Druse gibt 2 bis 4 **Splitter** (Glück wirkt, Behutsamkeit gibt die Druse), vier Splitter einen Sprungkristall. **Sprungantrieb:** Mondkern, drei Sprungkristalle, Festkörperakku, vier Titanblöcke. Der Sprung nach Hause kostet 15 bis 25 Kristalle, also gut
  zwei Schlote. Drusen wachsen nicht nach.
- **Winterlager 13zz14 (27.12.2026):** In jeder Welt am selben Ort (x 328, z 2.380), das Gelände darunter ist eben. Form nach der britischen Antarktisstation Halley VI: drei Module auf Skiern, das mittlere rot. **Geysirrad:** Jede Sekunde im Gas gibt 200 FE, eine Kammer kostet 10.000, also
  einen Geysir von einer Minute; im Fass daneben liegen Eis und Fackeln. Nach der ersten Umdrehung laufen Licht, Luft und Tankstelle für immer. Jeder andere Geysir unter dem Rad zählt auch. **Die Sechs** sind eigene Figuren (kein Spielermodell), unverwundbar, jede genau einmal da; ihr Tag hat vier Teile zu je
  2,5 Minuten (Arbeit, Fenster, Tisch, Bett). Klicken: erzählen; Schleichen und Klicken: helfen. Aurel, Kofi und Pavel helfen auch ungefragt, wenn man verletzt oder hungrig ist oder etwas Kaputtes hält. **Jana** zeichnet die erste von sieben alten Stationen ein, deren Chunk es noch nicht gibt, **Ines** nennt den nächsten
  Schlot, in dem noch niemand war. **Schiff:** Es ist von Anfang an ein echtes Schiff, festgehalten im Eis. Sind alle wach und brennen acht Wärmequellen auf dem klaren Eis, steigt es in 45 Sekunden auf, das Loch friert mit Wassereis zu, und wer sich ans Steuer setzt, behält es.
- **Wassergeister 13zz15 (27.12.2026):** Werte und Beute wie im Entwurf. **Namazu:** einer in der Mitte jedes der acht Geysirfelder, unter klarem Eis sieht man ihn liegen. Er reagiert nur auf Spieler im Überleben; als schwerer Stein zählt jeder volle Block ab Härte 1,5, der nicht Stickstoffeis ist. **Akupara:** eine je Welt,
  sie erscheint bei ihren Flecken (x 3.655, z 1.120), sobald jemand auf 160 Blöcke herankommt, und bleibt im Umkreis von 420. Ihr Panzer ist ein **echtes Schiff** aus Blöcken ohne Triebwerk, darum kann man darauf bauen und pflanzen. Unter der Kuppel ist immer Luft und Wärme, auch wenn jemand Eis herausbricht. Stirbt sie, bleibt der Panzer
  liegen, und es kommt keine zweite. Ein Bett steht nicht darin. **Vodyanoy:** Es gibt mehrere, aber alle haben dieselben Tassen. Was drei Minuten auf Triton liegt, ist bei ihm, überall auf dem Mond, höchstens 400 Stapel; sieht er etwas liegen, holt er es selbst. Ein Schlag kostet ein Sechstel der Tassen (fällt heraus) und macht ihn 30 Sekunden
  wütend. **Ilomba:** höchstens zwei in 64 Blöcken, nur auf der ungesehenen Seite; das Gesicht ist der nächste Spieler in 48 Blöcken. Im Umkreis von 140 Blöcken um das Winterlager erscheint keine von beiden.
- **Boss Triton 13zz16 (27.12.2026):** Werte und Beute wie im Entwurf. **Ort:** x −4.900, z 300, knapp hinter dem Rand der Rückseite. Weiter hinten stünde Neptun tief unter dem Horizont, und Triton könnte am Ende gar nicht zu ihm hinaufsehen; hier liegt Neptuns Mitte 5° darunter und sein Rand 8° darüber,
  verdeckt von den Klingen. Darum **reitet er nach der Antwort einen Geysir hinauf** und sieht ihn von dort zum ersten Mal; drei Geysire daneben nehmen Spieler mit. **Ruf:** drei Ringe im Abstand von 36 Ticks (ein Sprung dauert 56), sie treffen nur, wer auf dem Boden steht. **Eis:** Jede Wärme auf dem Platz bricht nach
  3 Sekunden ein Loch; steht er höchstens 7 Blöcke daneben, klemmt er 8 Sekunden fest, danach 5 Sekunden lang nicht wieder. Höchstens 10 Löcher, dann friert das älteste zu, in dem nichts liegt. Je Treffer höchstens 40 Schaden, aus mehr als 6 Blöcken Fall dreifach, auch auf die Schuppen. **Fackeln** bläst er ab Phase 2 höchstens
  alle 12 Sekunden aus und nur vor sich; Laternen und feste Blöcke nicht. **Sturz:** Ein roter Ring am Boden zieht sich bis zum Aufschlag zusammen, danach klemmt er 4,5 Sekunden. **Ende:** Er reicht das Mundstück, ein Klick bläst hinein; tut es niemand, macht er es nach 30 Sekunden selbst. Danach steht er friedlich da und schaut nach Osten.
  Der **Seismograf** nennt auf Triton ohne Strom die Stelle des Horns, Ines und Noor sagen etwas dazu, wenn man ihn gehört hat.
- **Hochleistungstriebwerk wiegt 1,75 t (Nutzer, 27.12.2026)** statt 7,8 t: Es fehlte in `ShipPhysics.Parts.MASS` und zählte als massives Metall. Neue Geister- und Lagerschiffe trimmen sich beim Entstehen selbst; am Lagerschiff sitzen die Schubdüsen dafür einen Block höher. Schiffe, die es schon gibt, werden je
  Triebwerk rund 6 t leichter; sitzen die Triebwerke nicht gleichmäßig um die Mitte, verschiebt sich der Schwerpunkt.
