# Auftrag: Teil 17n – Spielwerte und kleine Regeln

Für: Sonnet, Aufwand mittel (drei kleine, getrennte Änderungen mit etwas eigener Logik und einem GameTest), neue
Session. Erstellt: 12.12.2026 von Opus.

## Ziel
Auf Phobos und Deimos sind nachts nur noch etwa ein Drittel so viele Gegner unterwegs. Die Rissbrut der Venus kommt zu
jedem Spieler höchstens alle 90 s. Der Pilot sieht im HUD, wenn der Navigationscomputer seines Schiffs verloren ging.

## Zuerst lesen
- `docs/PLAN.md`: „Regeln für jeden Teil“ und Paket 17n; `docs/TODO.md`, Abschnitte „Phobos-Gegner (Teil 13f)“ und
  „Navigationscomputer (Teil 14a)“
- Skills: `server-tests-263` (GameTests in `de.spacers.ServerTests`), `menu-gui-263` (Payloads), `client-render-263`
  (HUD). Jede unbekannte 26.3-Signatur mit `api-263-lookup` prüfen, nie raten.
- Code: `mob/PhobosMob.java` (`surfaceSpawn`), `mob/VenusMob.java` (`tickBrood`), `ship/PilotPayload.java`,
  `ship/ShipSync.java` (sendet `PilotPayload`), `ship/ShipPhysics.java` (`Body.navs`), `client/ShipHud.java`

## Entscheidungen des Nutzers (17a, nicht ändern)
- Phobos-Gegner (Staubspringer `spacers:dust_hopper`, Brockenroller `spacers:boulder_roller`): Dichte deutlich senken,
  auf etwa ein Drittel. Gilt für Phobos **und** Deimos (gleiche Gegner; 17d zählte auf Deimos 72 Springer).
- Rissbrut: Abklingzeit **je Spieler** nach einem Schwarm (1–2 min).
- Navigationscomputer verbrennt weiter beim Wiedereintritt; dafür **ein HUD-Hinweis**, wenn er verloren ging.

## Schritte
1. **Weniger Phobos-Gegner.** Gewichte allein helfen nicht: Das Monster-Limit wird nachts ganz gefüllt (61 Springer).
   a) In `phobos_plains.json`, `phobos_stickney.json`, `deimos_plains.json` und `deimos_streaks.json`
   (`src/main/resources/data/spacers/worldgen/biome/`) beim Springer `count` von 2–3 auf 1–2 setzen.
   b) In `PhobosMob` eine Methode `static boolean crowded(LevelAccessor level, BlockPos pos)`: wahr, wenn im Umkreis
   von `CROWD_RANGE = 48` Blöcken (Kasten) schon `CROWD_MAX = 8` oder mehr Springer und Roller zusammen leben
   (`level.getEntitiesOfClass(...)` über beide Klassen bzw. `Mob` mit Typ-Prüfung). `surfaceSpawn` gibt bei
   `EntitySpawnReason.NATURAL` und `crowded(...)` false zurück. Spawner, Befehle und Eier bleiben unberührt.
   c) GameTest `phobos_crowd` in `ServerTests` (wie die vorhandenen registrieren): 8 Springer per
   `helper.spawn` beschwören → `PhobosMob.crowded(level, pos)` ist wahr; einen töten/entfernen → falsch.
2. **Rissbrut-Abklingzeit je Spieler** in `VenusMob.tickBrood`: `static final int SWARM_COOLDOWN = 1800` (90 s) und
   eine `Map<UUID, Long>` mit der Spielzeit des letzten Schwarms je Spieler (nicht gespeichert, reicht für eine
   Sitzung). Spieler, deren letzter Schwarm weniger als `SWARM_COOLDOWN` Ticks her ist, überspringen; nach einem
   Schwarm die Zeit eintragen. Abgemeldete Spieler aus der Map entfernen (z. B. Einträge älter als die Abklingzeit
   beim Durchlauf löschen). Die bisherige Bedingung „keine Brut im Umkreis“ bleibt.
3. **HUD-Hinweis Navigationscomputer.**
   a) `PilotPayload` bekommt `boolean nav` (das Schiff hat mindestens einen Navigationscomputer, `!body.navs().isEmpty()`),
   im `StreamCodec` und in `ShipSync` mitgeben; Startwert in `ShipHud.last` anpassen.
   b) `ShipHud.receive`: hatte das vorige Paket `nav` und das neue nicht → `navLost = true`; wieder `nav` → false.
   Steigt der Pilot aus (kein Paket mehr / HUD aus), zurücksetzen – genauso, wie `ShipHud` sonst den Zustand
   zurücksetzt.
   c) Bei `navLost` eine rote Zeile im HUD-Kasten, Text `hud.spacers.nav_lost`: en_us „NAV COMPUTER LOST“, de_de
   „NAVIGATIONSCOMPUTER VERLOREN“. Farbe wie die vorhandenen Warnungen in `ShipHud` (keine neue Farbe erfinden);
   Kastenhöhe um eine Zeile vergrößern, solange die Zeile zu sehen ist.

## Nicht anfassen
- Keine weiteren Spawn-Gewichte oder Gegner ändern, keine anderen Biome.
- Wiedereintritt und Verbrennen (`Reentry`) bleiben, wie sie sind.
- Keine Entwurfsentscheidungen: Ist etwas unklar, in `docs/TODO.md` notieren und den Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch.
- `./gradlew runGameTestServer`: alle GameTests grün, auch `phobos_crowd`.
- `runServer` startet ohne Datenfehler (`grep -E "ERROR|Exception" run/server/logs/latest.log`).
- Die Rissbrut und der HUD-Hinweis brauchen einen echten Spieler: nicht im Client prüfen, sondern in `docs/PLAN.md`
  bei 17m eintragen („17n: Rissbrut-Abklingzeit, HUD-Hinweis Navigationscomputer“).
- Status: in `docs/PLAN.md` bei 17n „**Erledigt (Datum)**, siehe Statusliste“ und ein Absatz in der Statusliste wie bei
  17g/17h; Satz in `README.md` („Stand“); erledigte Punkte in `docs/TODO.md` löschen (Dichte-Zeilen bei
  „Phobos-Gegner“, HUD-Hinweis bei „Navigationscomputer“); Eintrag in `docs/ENTWURF.md` Abschnitt 12 mit Datum
  (Werte: Gruppen 1–2, höchstens 8 in 48 Blöcken, Abklingzeit 90 s).

## Commit
`Teil 17n: weniger Phobos-Gegner, Rissbrut-Abklingzeit je Spieler, HUD-Hinweis Navigationscomputer`; auf `main`
pushen (Regeln in CLAUDE.md, Abschnitt „Branches“).
