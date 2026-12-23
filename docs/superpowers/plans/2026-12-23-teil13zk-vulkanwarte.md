# Teil 13zk: Vulkanwarte und Erdwärme-Generator (Detailplan, 23.12.2026)

Entwurf: `docs/planeten/io-vulkanwarte.md` (freigegeben: 1A, 2abc, 3A). Ort: Bucht am Ostrand von Loki, Anker x 3.806, z −920
(erster Block der Ebene), Lava ≈ 23 Blöcke tiefer. `IoTerrain` hält den Bauplatz eben (Muster `EuropaTerrain.CLEAR`).

1. **Generator** `geothermal_generator`: Unterklasse von `RigBlockEntity` (3 × 3 × 4, nur Energieanschluss). Zählt Lavaquellen in 3 × 3
   unter sich (bis 4 Blöcke tiefer, dazwischen Luft), 60 FE/t bei neun auf Io, sonst die Hälfte; schiebt Strom aus dem Anschluss.
   Modell in `tools/textures.py`, Vorschau mit `model_preview.py`, Bauplan, Rezept, JEI. GameTest: formt sich, liefert Strom.
2. **Seismograf** `seismograph`: Block mit Strom wie das Sonar, nennt die drei nächsten Ausbrüche (Io: `Patera.next`, Venus:
   `VenusVolcanoes.next`). JUnit für `next`.
3. **Pult** `crane_console`: Unterklasse von `StationConsoleBlock` (Licht), dazu der Ausleger: Sonde Block für Block zur Lava und
   zurück, dann Probe in die Kiste daneben.
4. **Bauwerk** `IoObservatoryLayout` (rein) + `IoObservatory` (Struktur): Ebene mit Landeplatz, Brücke mit 8er-Lücke, Messraum,
   Wohngeschoss, Schacht, Maschinengeschoss unter Lava, Schirm, Ausleger. JUnit: dicht, erreichbar, Lücke springbar, Kabel, Reichweite.
   Isometrie-Vorschau im Scratchpad, dann Testclient von drei Seiten.
5. Beute, Logbuch, Sprache, Doku, Skills, Review, Push.
