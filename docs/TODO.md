# Offene Punkte

Nur, was wirklich zu tun ist; Erledigtes sofort löschen. Anmerkungen, bekannte Grenzen, Messwerte, Beobachtungen und
kleine Festlegungen stehen in `docs/NOTIZEN.md`, Entwurfsentscheidungen in `docs/ENTWURF.md` Abschnitt 12. Die Pakete
(„Starte Teil 17i“) beschreibt `docs/PLAN.md`, Teil 17.

## Frage an den Nutzer

- Phobos-Dichte (17n): gewünscht war etwa ein Drittel, gemessen sind −40 % (71 → 42 Gegner, Werte in `docs/NOTIZEN.md`).
  Für ≈ 24 die Grenze auf 2 senken oder nur Einzeltiere spawnen lassen?

## Fehler

- Flachwelt: `FlatLevelSource` erzeugt Werft-Chunks mit Gelände (17b fängt nur den Noise-Generator ab). Der
  Schiffskasten wächst in die Grasschicht hinein, Zerlegen scheitert dann mit „Blocked“ eine Reihe unter dem Deck
  (gefunden in 17r). Auch die Geländeerzeugung des Flachgenerators für Werft-Chunks abfangen.

## 17i Schiffe zeichnen

- Abbau-Riss auf Schiffsblöcken: Vanilla zeichnet ihn in der Werft; im Schiffs-Renderer mit `crumbling`-Rendertyp
  nachziehen.
- Partikel aus der Werft: Geschwindigkeit mitdrehen (gerichtete Partikel wie Triebwerksflammen).
- Licht der Umgebung aufs Schiff (heute nur Licht aus der Werft).

## 17j Himmel und Körper

- Körper: Texturen statt einfarbiger Kugeln, Eigendrehung, Atmosphären-Leuchtkante, Sonnen-Glühen, Ringschatten.
- Körper mit Tiefe zeichnen: ein Schiff weit hinter einem nahen Planeten wird heute von ihm verdeckt.
- Andere Körper am Overworld-Himmel (heute nur Sterne über der Bauhöhe, Sonne/Mond von Vanilla).
- Erde am Mondhimmel nach Länge/Breite, mit Textur und echter Phase (Lage von Sonne, Erde, Mond im Systemraum).
- Mars-Finsternis (Phobos im Marsschatten) und Marslicht auf der Nachtseite; `SystemRenderer.LOCKED_WIDTH` ins
  Datenformat (Codec in zwei Teile teilen, er hat 16 Felder).
- Planetenpunkte mit Phase und Helligkeit nach Abstand.
- Übergang in den Systemraum mit Wolken (heute nur weißes bzw. oranges Ausblenden).

## 17k Leistung (vorher messen, nur was stört)

- Culling der Schiffe (Frustum, Entfernung); heute wird jedes Schiff mit geladenen Werft-Chunks gezeichnet.
- Schiffs-Mesh je Abschnitt neu bauen statt ganz (Floß 3–6 ms).
- Lage-Payload auf Nähe beschränken und kompakter kodieren (heute NBT, jeden Tick an alle Spieler der Dimension).
- Ruhende Schiffe schlafen lassen (≈ 0,2 ms je 1.000 Blöcke und Tick; 10 Schiffe à 5.000 ≈ 10 ms).
- Bodenprobe des Flugassistenten beim Schweben nur nach einer Landung.
- `rideArea` genauer (gedrehte Hülle statt Würfel); `SteerPayload` nur bei Änderung senden.
- Raumsuche der Sauerstofferzeuger nur bei Blockänderung; zwei Erzeuger im selben Raum rechnen doppelt.
- Kabelnetz je Netz zwischenspeichern (heute bei jedem Einspeisen neu gesucht, ≤ 512 Kabel).
- Leuchtfalter: Würfelscan nach Licht (33 × 17 × 33) durch eine Chunk-Abfrage ersetzen.

## 17l Kreaturen und Bauwerke

Kreaturen:
- Mond-Gegner (Milbe, Wächter, Irrlicht, Schemen, Splitter) und Kern lebendiger machen wie die Mars-Kreaturen
  (`LivelyRenderer`, gemalte Texturen, Partikel).
- Koloss: Risse glühen je Phase stärker (Textur mit Maske je Phase, `getRenderType` plus
  `AutoGlowingGeoLayer#getTextureResource`).
- Glutgräber kühlt nachts ab; Klippenschreiter lauert an Kanten von Steilstufen.
- Irrlicht hält Abstand nach hinten (Vanillas `RangedAttackGoal` bleibt stehen); Staubgeist nimmt auch den Sauerstoff
  der Flaschen im Inventar.
- Reiffresser: sichtbare Panzerstufen am Modell.

Gelände und Bauwerke:
- Monddungeon unter einem großen Krater: Kuppel hält 7 Blöcke Abstand nur über ihrer Mitte, auch am Rand halten.
- Mars: Hellas-großes Einschlagbecken, Rinnen an Kraterwänden (Gullies), Barchane (Sicheldünen), Polkappen-Temperatur
  (−120 °C laut Steckbrief; `Heat` kennt je Körper nur Tag/Nacht).
- Mond: Polgebiet (|z| > 7.500) mit eigener Form; Mondeis-Platzierung nach Körper statt festem Polwert.
- Eisstation: Förderarm in 8 Richtungen statt 4.
- Venus: Kapsel und Schwefelmine an Hängen (die Kapsel folgt dem Boden nicht, die Ausmauerung ragt als Sockel heraus).

## 17m Prüfen am echten Client (Nutzer spielt)

- Alle Sounds anhören: Lautstärken, Triebwerk folgt dem Schiff, Umgebung und Musik auf Mond und Mars.
- Bosskämpfe im Überleben ohne Befehle: Kern (Rückstoß der Trabanten-Geschosse bewerten, ggf. `Shard` abschwächen;
  Dauer, Splitterschaden, Sog; Verfolgung in Phase 3, Fortsetzen nach Neuladen in Phase 2), Koloss (300 Leben,
  Fontänen 8, Stampfen 5), Cleopatra.
- Mondflug im Überleben: Treibstoffbedarf (geschätzt 8–10 Eimer), Schub mit vollem Tank (ein Triebwerk trägt ≈ 20 t
  Rumpf); Anflug auf den Mars mit einem Schiff.
- Zweiter echter Spieler: als Passagier, Mitfahren im Netz (17g).
- Kollision 17h am eigenen Spieler: landendes Schiff schiebt ihn aufs Deck, Schleichen am Deckrand, Eis an Deck.
- Schwimmen und Strömung in Wasser auf dem Schiff.
- Leuchtfalter im Client: Größe der Jungtiere, Flackern beim Streifen über den Boden, Ton, Tick-Zeit mit vielen.
- Pfeile und Bisse echter Spieler: Pfeil am geschlossenen Roller (Prall, halber Nahkampfschaden), Pfeil gegen den
  Reiffresser, Ätzbiss gegen die Rüstung eines Spielers.
- 17n: Rissbrut-Abklingzeit, HUD-Hinweis „NAVIGATIONSCOMPUTER VERLOREN“.
- Volle Tanks/Akkus setzen (Inhalt bleibt erhalten).
- Wiedereintritt auf Mars und Venus; Teilschutz des Hitzeschilds bei zu wenig gespeichertem Strom.
- Spawns: Merkur-Höhlen (`MercuryMob.spawn`), Lavaschlinger beim Vulkanausbruch (`Slinger.comeWithLava`), Glutgräber
  aus dem Spawner im Eisschacht im Kampf, Phobos-Gegner mit mehreren Spielern.

## Später (vom Nutzer zurückgestellt)

- Rezept für Sprungantrieb und Sprungkristall; der Antrieb braucht dann einen Mondkern (Nutzer 17a, erneut 11.12.2026).
- Helium-3 als Zutat für Maschinen (17a).
- Schwefelsäure verbessert Akkus (Steckbrief Venus, Entscheidung 5A): eigener Teil, Entwurf mit dem Nutzer (17a).
- Raumanzug schützt wenig: Basaltwächter (8 Schaden) tötet im vollen Anzug in drei Schlägen, Koloss-Schlag in zwei
  (Nutzer 04.12. und 11.12.2026).
- Wegfindung von Mobs auf Schiffen (Entwurf 12).
