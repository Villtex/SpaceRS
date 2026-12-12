# Teil 17h – Kollision mit Entities und Schiffen – Plan

**Goal:** Schiffe stoßen sich nach ihrer Masse ab, Entities werden aus einem fahrenden Schiff geschoben, Geschosse
treffen Schiffsblöcke (stecken, fahren mit), Blöcke unter den Füßen wirken wie am Boden.

**Spec:** `docs/PLAN.md` Teil 17 → 17h; `docs/TODO.md` Teil 4, 5, 8; Skills `ship-physics`, `ship-riding`.

**Nutzer (12.12.2026):** Schiff gegen Schiff = Stoß mit Masse; Schiff gegen Mob/Spieler = wegschieben (nach oben aufs
Deck oder seitlich), ohne Schaden; Geschosse stecken und fahren mit, Blockreaktionen wie in Vanilla.

## Tasks

1. **Stoß zweier Massen** (neu `Impulse`, reine Rechnung, JUnit): `bump(ma, va, mb, vb)` → neue Geschwindigkeiten
   entlang einer Achse; gehaltenes Schiff = unendliche Masse; Stoßzahl 0,3 erst ab Relativgeschwindigkeit 0,1
   Blöcke/Tick, darunter 0 (sonst hüpft ein Schiff auf einem anderen jeden Tick → Sync-Pakete, Zittern).
2. **Schiff gegen Schiff** (`ShipPhysics.step`/`collide`/`overlaps`, `ShipyardData.tickMotion`): die Hüllen der anderen
   Schiffe (`worldBoxes`, nach jedem Schritt neu) sind Hindernisse wie Gelände (Sweep, Drehung, Bodenprobe). Hält auf
   einer Achse ein anderes Schiff an, meldet `step` einen Kontakt (Schiff, Achse, Geschwindigkeit, Masse);
   `tickMotion` gibt beiden die Geschwindigkeiten aus `Impulse`. Ohne Drehimpuls (shortcut).
3. **Entities aus dem Schiff schieben** (`Ship.pushOut`, Server `ShipSync.tick` für Nicht-Spieler, Client
   `ClientShips.tick` für den eigenen Spieler): steckt die Hitbox (in der Werft) in Schiffsblöcken, erst um die
   Bewegung des Schiffs an dieser Stelle schieben (`Entity.move`, Gelände hält auf), sonst in der Werft nach oben auf
   die Blöcke setzen. Jeden Tick, nicht nur bei Bewegung → Mobs nach einem Sprung (Teil 8) kommen auch frei.
4. **Geschosse** (Mixin auf Vanillas Strahl der Geschosse, danach „steckt fest/fällt“-Prüfung des Pfeils): Treffer auf
   Schiffsblöcke als `BlockHitResult` mit Werft-Block und Weltpunkt; steckender Pfeil fällt nicht, solange er im
   Schiffsblock steckt; Mitfahren übernimmt `ShipSync.carry`.
5. **Block unter den Füßen** (Mixin `Entity.getOnPos(float)`, dazu `Player.canFallAtLeast` für Schleichen an der
   Kante): ist der Weltblock Luft und steht die Entity auf einem Schiff, der Werft-Block darunter → Eis, Seelensand,
   Schleim, Heuballen, Schrittgeräusche.
6. **Prüfen (RCON, Flachwelt):** Schiff fällt auf Schiff / fährt seitlich gegen Schiff (Drift beider vorher/nachher);
   Schiff landet auf Schwein (Schwein danach auf dem Deck, lebt); Sprung `move` mit Schwein an Deck; Pfeil per
   `summon` gegen die Bordwand, dann `drift` (Pfeil fährt mit); Item gleitet auf Eis- gegen Holzdeck; Mob fällt auf
   Heuballen-/Schleimdeck.

Abschluss: Entwurf 12, PLAN-Status, README, TODO, Skills `ship-physics`/`ship-riding`, Review, `graphify update .`,
Commit, Push.
