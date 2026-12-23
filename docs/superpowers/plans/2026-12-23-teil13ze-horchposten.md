# Teil 13ze: Horchposten in der Kluft (Detailplan, 23.12.2026)

Entwurf: `docs/planeten/ganymed-station.md` (freigegeben: 1A, 2 alle drei, 3A). Ort: Kluft in Arbela Sulcus, Anker x 1.509, z 3.024 (Mitte der
Kluft, 17 breit, 48 tief, in jeder Welt gleich). `GanymedeTerrain` hält Krater fern und den Rand eben (Muster `IoTerrain.CLEAR`).

1. **Bauwerk** `ListeningPostLayout` (rein) + `ListeningPost` (Struktur): zwölf Masten mit Drähten, Landeplatz, Solarfeld mit gerissenem Kabel;
   Portalkran und Deck quer über der Kluft; Schacht 3 × 3 mit Führungsketten, Leiter und drei Plattformen; Wohnen (−11), Messraum (−18), Funkraum (−31),
   Lager schräg, die Tür unten; am Boden Modul im blauen Eis mit Spawner. JUnit: drei Räume dicht, Kisten erreichbar, Schacht frei, ein Kabelnetz, Gelände passt.
2. **Winde** `winch` (Block mit Strom) und Rufposten `winch_call`, dazu die Entity `winch_cage`: Mitfahren im Stehen, W hinauf, S hinab, hält an den Plattformen.
3. **Peilanlage** `direction_finder` (Unterklasse von `StationConsoleBlock`, schaltet auch das Licht): leere Hand wählt den Posten, Kompass bekommt den
   Leitstein-Tracker. Instrumentenwand `radio_rack` leuchtet immer (das eine Licht).
4. Isometrie-Vorschau im Scratchpad, dann Testclient von drei Seiten; Fahrt, Luft, Licht und Kompass im Spiel prüfen.
5. Beute, Funkprotokoll, Sprache, Doku, Skills, Review, Push.
