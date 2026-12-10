# Auftrag: Teil 13f (2/2) – Leuchtfalter auf Phobos und Deimos

Für: Sonnet, Aufwand **hoch** (eine fliegende GeckoLib-Kreatur mit Füttern, Vermehren und Rechtsklick-Nutzen;
mehrere zusammenhängende Teile), neue Session. Erstellt: 09.12.2026 von Opus. Erst nach
`teil13f-phobos-gegner.md` abarbeiten (nutzt dessen `mob/PhobosMob.java`).

## Ziel
Ein friedlicher **Leuchtfalter** gleitet tags und nachts über Phobos und Deimos, sammelt sich nachts um Lichtquellen,
lässt sich mit Kohle füttern und vermehren und gibt mit einer Glasflasche Glowstone-Staub.

## Zuerst lesen
- Entwurf `docs/planeten/phobos-kreaturen.md` (Zeile „Leuchtfalter“ und „Entschieden“ 2).
- Skill `spacers-creatures`, `geckolib-entities-263`, `life-support`, `server-tests-263`, `headless-client`. Jede
  unbekannte 26.3-Signatur mit `api-263-lookup` prüfen, nie raten.
- Vorlagen: friedliches, nützliches Tier `MarsMob.Newt` (Luftmolch: Füttern, Vermehren, Rechtsklick mit Abklingzeit,
  Partikel zeigen „bereit“); fliegende Bewegung im Vanilla-Code von Biene/Allay nachsehen (MCP `minecraft-dev`);
  `mob/PhobosMob.java` aus dem ersten Auftrag (Spawnregel).

## Schritte
1. **Leuchtfalter** `spacers:glow_moth` (Klasse `PhobosMob.Moth`, ein Tier/`Animal`, ≈ 0,9 × 0,6):
   - Fliegt in langsamen, weiten Bögen knapp über dem Boden (1–6 Blöcke), landet gelegentlich und klappt die
     Flügel. Flugsteuerung wie Biene/Allay (Fliegen-Navigation), keine Fallschäden.
   - Nachts (Himmelslicht dunkel) sucht er Blöcke mit Blocklicht ≥ 10 im Umkreis von 16 Blöcken und umkreist sie.
   - Kohle (`minecraft:coal`) füttert und vermehrt (wie Vanilla-Tiere, Jungtiere kleiner).
   - Rechtsklick mit `minecraft:glass_bottle`: verbraucht die Flasche nicht, sondern gibt
     `minecraft:glowstone_dust` (1) ins Inventar und startet 5 min Pause (gespeichert, synchronisiert). In der Pause
     glimmen die Flügel schwächer (zweite Leuchtmaske oder schwächere Farbe der Leuchtschicht) und es gibt keine
     Funkenpartikel; bereit = gelegentlich kleine leuchtende Funken (`minecraft:glow` o. ä.) unter den Flügeln.
   - 6 Leben, Tempo im Flug ≈ 0,4. Atmet im Vakuum (Tag `can_breathe_under_water`), hält die Kälte aus.
2. **Modell und Animation** in `tools/textures.py` (Liste `PHOBOS_MOBS`): großer Falter, zwei Flügelpaare als eigene
   Bones mit versetztem Schlag (Vorderflügel zuerst), Fühler nachschwingend, Körper atmet; Flügel mit leuchtenden
   Adern (Leuchtmaske, blassblau-grün), Körper dunkel pelzig (Phobos-Palette). Animationen `misc.idle` (sitzend,
   Flügel langsam auf/zu, selten Fühlerputzen), `move.fly` (Gleiten mit seltenen Schlägen). Spawn-Ei, Sprachdateien
   `en_us`/`de_de` („Glow Moth“/„Leuchtfalter“).
3. **Spawns:** Kategorie `creature` in allen vier Phobos/Deimos-Biomen, Gewicht 10, 1–3 Stück, tags und nachts
   (Spawnregel in `PhobosMob`: fester Block darunter, Licht egal; nicht `Animal.checkAnimalSpawnRules`, das verlangt
   Gras).
4. `docs/TODO.md`, Abschnitt „Phobos und Deimos (Teil 13d)“: Stand der Kreaturen eintragen, Offenes notieren.

## Nicht anfassen
- Gelände, Dimensionen, Himmel, die Gegner aus Teil 1/2 außer der gemeinsamen Spawnregel, Mars-Mobs, `LowGravity`.
- Keine Entwurfsentscheidungen: Ist etwas unklar, in `docs/TODO.md` notieren und den Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch, Serverstart ohne Fehler.
- Am Server: Falter spawnen tags und nachts in `spacers:phobos` (nach `tick sprint`), `data get entity` zeigt nach
  einem Rechtsklick (FakePlayer-Befehl aus `server-tests-263`, nicht committen) die Pause; zwei gefütterte Falter
  bekommen ein Junges.
- Am Testclient: Bild von Faltern nachts um eine Fackel (Leuchten sichtbar) nach `docs/bilder/teil13f-leuchtfalter.png`;
  Rechtsklick mit Glasflasche gibt Glowstone-Staub.
- Teil 13f in `docs/PLAN.md` (Statuszeile 13, Abschnitt 13d–f) und `README.md` als erledigt eingetragen,
  `graphify update .`; am Ende von Teil 13 laut CLAUDE.md prüfen, ob ein Skill ergänzt werden muss
  (`spacers-creatures`: fliegende Kreaturen, Oberflächen-Spawns).

## Commit
`Teil 13f: Leuchtfalter auf Phobos und Deimos`; auf `main` pushen (Regeln in CLAUDE.md, „Branches“).

## Ergebnis (10.12.2026, Sonnet)
Gebaut: `mob/PhobosMob.java` (Falter und Spawnregel `mothSpawn`; die Gegner aus Auftrag 1/2 gab es noch nicht, also nur
der Falter), `client/MothRenderer`, `LivelyRenderer` mit Modell-Konstruktor, Modell/Textur/Animationen/Dim-Textur und
Spawn-Ei in `tools/textures.py` (`PHOBOS_MOBS`), Sprachdateien, Tag `can_breathe_under_water`, Spawns in allen vier
Biomen (Gewicht 10, 1–3). Geprüft am Server mit Spieler und am Testclient (Bilder `docs/bilder/teil13f-leuchtfalter*.png`),
Zahlen in `docs/PLAN.md`. Offen: siehe `docs/TODO.md` (Phobos und Deimos); Brockenroller und Staubspringer fehlen noch,
beim Gegner-Auftrag `PhobosMob` und `PHOBOS_MOBS` erweitern.
