---
name: spacers-creatures
description: "Vor jedem neuen oder überarbeiteten Mob lesen: Nutzerwünsche an Kreaturen, Ablauf Entwurf→Auswahl, Texturen, LivelyRenderer, Spawns."
---

# Kreaturen für SpaceRS

Vorlagen: `de.spacers.mob.MarsMob` (fünf Mars-Kreaturen), `de.spacers.client.LivelyRenderer`, Entwurf
`docs/planeten/mars-kreaturen.md` (Abschnitt „Entscheidungen“), Generator `tools/textures.py` (`MOBS`, `MOB_ANIMS`).

## Wünsche des Nutzers (Teil 12b und 13c, 04./05.12.2026)

- **Erst Entwurf, dann bauen.** Kreaturen eines Körpers kommen in `docs/planeten/<körper>-kreaturen.md` (Lebensraum,
  Verhalten, Werte, Beute). Arten, Boss und Spawnart zur Auswahl stellen (AskUserQuestion, Mehrfachauswahl, mit
  Empfehlung), nicht selbst festlegen. Der Nutzer nimmt gern **alle** vorgeschlagenen Gegner.
- **Mehrere Arten je Lebensraum**, jede mit eigener Mechanik (z. B. abtauchen und packen, Netze werfen, einfrieren,
  Erz fressen), dazu **ein friedliches, nützliches Tier** (Luftmolch: Sauerstoff für die Flasche).
- **Bosse an echte Orte binden:** Der Mars-Boss sitzt im großen Vulkan, der dem echten Olympus Mons nachgebaut ist
  (Nutzer: „den es auch in reallife gibt“). Ein Boss je Ort, **neu rufbar** (Altar mit Opfergabe).
- **Natürlich im Dunkeln spawnen**, unter der Erde (Höhlen, Lavaröhren, Eishöhlen); die Oberfläche bleibt leer.
- **Monster spawnen generell auch am Tag (im Hellen), aber viel seltener, nicht in Höhlen** (Nutzer, 11.12.2026; dort
  nur im Dunkeln, `rareByDay` verlangt freien Himmel): jede Spawnregel für
  Monster mit `dark || DungeonMob.rareByDay(type, level, pos, random)` (1 von 10 Versuchen und nur, wenn keiner der Art
  in 48 Blöcken ist – die Chance allein füllt die Monstergrenze trotzdem). Vanillas Lichtsperre
  (`PathfinderMob.checkSpawnRules` über `getWalkTargetValue`) ist für natürliche Spawns in `DungeonMob` aufgehoben; eigene
  Spinnen-Unterklassen brauchen dieselbe Überschreibung. Gemessen am Merkur: Mittag 9, Mitternacht 70 Gegner.
- **Eigene Modelle (GeckoLib), keine Vanilla-Mobs** in Dungeons und Höhlen.
- **Modelle immer kreativ und einfallsreich, mit viel Mühe** (Nutzer, 11.12.2026): nie nur Kästen mit Stöckchenbeinen.
  Silhouette zuerst (Buckel, abgewinkelte Glieder, Überstände, Gelenke als eigene Würfel, Glieder ragen über den Rumpf
  hinaus), Merkmale, die zum Lebensraum passen (Glutschlote, Kehlsack, Panzer aus dem Gestein des Ortes), Augen und
  Leuchten gut sichtbar. Vor dem Spiel mit `tools/model_preview.py` von drei Seiten ansehen und nachbessern, bis es nach
  einem Lebewesen aussieht (Teil 13o: Spaltenlauerer und Lavaschlinger erst nach Nutzerkritik so überarbeitet).
- **Jede neue Art bekommt einen neuen Körperbau** (Nutzer, 22.12.2026: „langsam sehen unsere Models gleich aufgebaut aus, mit
  den Krabbenfüßen“). Keine sechs Beine `leg_l0..r2` mehr (haben schon zehn Arten), keine Glocke mit acht Fäden (zwei Arten).
  Vor dem Entwurf die Bone-Namen in `MOBS` durchsehen und die Form nennen, die es noch nicht gibt; die Fortbewegung aus der
  Form ableiten (Krücken, Falten, Schirm, Kette, Kolonie). Umriss schwarz ausgefüllt neben die vorhandenen halten.
- **Lebendig wie in Minecraft Dungeons** (Recherche 05.12.2026; Nutzer wählte alle drei Punkte):
  - **Animationen:** versetzte, nachschwingende Bewegungen (Segmente, Schwanz, Tentakel, Fühler), sichtbares
    Atmen, Kopf folgt dem Spieler, seltene Leerlauf-Gesten (Fühler zucken, Beine tippen, Maul aufreißen, Kopf schief),
    Ausholen vor dem Zuschnappen, Zucken bei Treffern, deutliches Auftauchen.
  - **Texturen neu malen, gleiche Auflösung** (höhere Auflösung wollte er nicht): Verläufe hell oben → dunkel unten,
    helle Oberkanten, dunkle Konturen, Schatten an Gelenken/Boden, wenig Korn.
  - **Partikel und Licht:** leuchtende Augen, Kerne, Kiemen, Glut im Schlund; Staub beim Laufen, Atem/Frostatem,
    Rauch. Partikel dürfen etwas bedeuten (Molch-Blasen = kann gerade Sauerstoff geben).
- **Nicht an Kallisto orientieren** (Nutzer, 23.12.2026, schon beim Europa-Gelände): `CallistoMob` weder für Gestalt noch als Code-Vorlage
  nehmen. Als gelungen gelten die Europa-Modelle (13zi, „sehr gute Models“): Umriss und Bewegung aus einer Idee (Lichterkette, Schornstein auf
  Krücken, Schirm und Speer, Springteufel, Orgelpfeifen, lebendes Schlotfeld).
- Mond-Gegner und Kern sind seit 17l (13.12.2026) ebenso überarbeitet (`MOON_MOBS` in `tools/textures.py`).
- **Stufen am Modell** (Kristalle, Panzerplatten): Bones `c1`–`c3`, Animationen `crystals_0..3` mit Skalierung 0,001/1,
  Controller in `MercuryMob.Eater` (Reiffresser erbt ihn). Platten seitlich um z gekippt abstehen lassen, sonst sieht man
  sie neben dem gleichfarbigen Rumpf nicht.
- **Verhalten an Gelände binden** (Klippenschreiter lauert an Kanten): ein `Goal` mit `Flag.MOVE`/`LOOK`, das in `canUse`
  zufällige Punkte in Reichweite prüft (fester Boden, Nachbarspalte ≥ 4 Blöcke Luft), hingeht und wartet; Ziel bricht ab.
- Fernkämpfer, die Abstand halten: in `customServerAiStep` (läuft nach den Goals) `getMoveControl().setWantedPosition`
  vom Ziel weg; Vanillas `RangedAttackGoal` hält nur an (`DungeonMob.Wisp`).

## So wird es gebaut

1. **Modell und Textur** in `tools/textures.py`: Eintrag in `MOBS` (Bones mit Pivot, Eltern, Würfeln
   `(origin, size, (grund, hell, dunkel), detail)`); bewegliche Teile als **eigene Bones** (Fühler, Kiefer, Kiemen,
   Hinterleib, Herz), sonst können sie nicht nachschwingen. Name in `MARS_MOBS` aufnehmen → gemalter Stil.
   Leuchtende Details mit `glow(x, y, c)` (z. B. `beetle_eyes`, `spider_eyes`, `gills`, `maw`, `ice_heart`).
   `python3 tools/textures.py` schreibt Modell, Animation, Textur und `<id>_glowmask.png`.
2. **Animationen** als Kurven: `_anim(länge, {bone: {"rotation"|"position"|"scale": lambda t: [x, y, z]}}, n)`;
   `_s` Welle, `_b` Atemzug 0..1..0, `_bump(t, wann, breite)` seltene Geste, `_tripod` sechs Beine. Leerlauf 4–6 s
   lang, damit Gesten selten wirken; Phasen je Glied etwas später (Nachschwingen). Namen `misc.idle`/`move.walk`
   für `DefaultAnimations.genericWalkIdleController()`.
3. **Renderer:** `new LivelyRenderer<>(ctx, TYPE, "head", "body", durchsichtig)` in `SpaceRSClient` – Kopf folgt,
   Zuschnappen, Treffer-Zucken, Leuchtschicht. Greift der Mob nicht über `MeleeAttackGoal` an:
   `swingForAttack(InteractionHand.MAIN_HAND)` vor `doHurtTarget`. Technik: Skill `geckolib-entities-263`.
4. **Partikel:** clientseitig in `tick()` (`level().isClientSide()`), z. B. `spawnSprintParticle()` beim Laufen;
   was vom Serverzustand abhängt, mit `sendParticles` am Server.
5. **Spawnen:** Biom-Attribut `minecraft:gameplay/natural_mob_spawns`, Platzierung in `Content.spawns`
   mit `MarsMob.caveSpawn` (kein Himmel, fester Boden, für Monster dunkel). Luft und Kälte: Tag
   `can_breathe_under_water` (Skill `life-support`).
6. **Prüfen am Testclient** (Skill `headless-client`): Bühne mit `NoAI`-Mobs bei Nacht, Screenshot von vorn und von
   der Seite; Kopfneigung mit `Rotation:[yaw,-40f]` prüfen (Kopf muss sich heben). Angriff im Überlebensmodus mit
   Resistenz als Bildserie. Nach `kill` liegt Beute herum – die ist kein Darstellungsfehler.

## Fliegende Kreaturen und Oberflächen-Spawns (Leuchtfalter, Teil 13f)

- Vorlage `mob/PhobosMob.Moth`: `Animal` mit `FlyingMoveControl(this, 20, true)`, `FlyingPathNavigation`, `setNoGravity(true)`,
  `WaterAvoidingRandomFlyingGoal`; Höhe halten in `customServerAiStep` (Luftspalt zum Boden zählen, bei < 1 anheben,
  bei > 6 absenken); eigene Ziele per `Goal` (Landen, Lichtquelle umkreisen mit `getMoveControl().setWantedPosition`).
- Sitzen/Fliegen aus `onGround()`: `new AnimationController<Moth>(…, test -> test.setAndContinue(…))` (mit explizitem
  Typ, sonst findet javac `onGround` nicht); Animationen `misc.idle` und `move.fly`.
- Zweite Textur je Zustand (Flügel glimmen schwach, Glutgräber abgekühlt, Koloss je Phase): synchronisiertes Feld am
  Entity, dann `new LivelyRenderer<>(ctx, TYPE, "head", "body", false, mob -> mob.isSpent() ? "_dim" : "")` – das Suffix
  wählt `<id><suffix>.png`, die Leuchtmaske `<id><suffix>_glowmask.png` findet `AutoGlowingGeoLayer` selbst. Dim-Texturen
  erzeugt `tools/textures.py` aus der Leuchtmaske (`glow_moth`, `glow_burrower`), Koloss-Phasen `_cool`/`_hot` ebenso.
- Spawnen an der Oberfläche: eigene Regel (fester Block darunter, Licht egal) in `PhobosMob.mothSpawn`, `ON_GROUND` in
  `Content.spawns`; Kategorie `creature` im Biom. Natürliches Spawnen gibt es **nur mit Spieler in der Nähe**
  (Skill `server-tests-263`).
- Flügel als flache Würfel mit Box-UV: abgerundete Form per transparenten Pixeln auf Ober- und Unterseite (z-symmetrisch,
  sonst passt die Unterseite nicht), Adern fächerförmig als Leuchtpixel.

## Bosse (Koloss, Teil 13c)

- Muster `mob/Colossus` (wie `mob/Core`): Phase aus Lebenspunkten, `ServerBossEvent`, Heimat = Altar-Block, `inArena`
  aus der Rechnung der Kammer, Treffer von außen und ohne Angreifer zählen nicht, höchstens 20 je Treffer, heilt ohne
  Spieler; Rufen über einen Altar-Block (frisch: ruft beim Betreten per geplantem Tick; danach Opfergabe).
- **Arena auf die Bewegung abstimmen:** Mars-Sprung 1,6 Blöcke (Säulen höchstens 1–2 über dem Boden), Stufenhöhe des
  Bosses (`Attributes.STEP_HEIGHT` 1,1) – ein zwei Blöcke tiefer Lavaring hielt ihn gefangen. Lava-feste Bosse:
  `fireImmune()` im Typ und `setPathfindingMalus(PathType.LAVA, 0)`.
- Phasen am Testclient: Spieler in die Kammer (Kreativ zählt als anwesend, wird aber nicht angegriffen), Phase mit
  `data merge entity … {Health:…}` wechseln, Tod mit `damage … minecraft:player_attack by Dev`.

## Sprünge bei niedriger Schwerkraft (Phobos/Deimos, Teil 13f)

- Muster `mob/PhobosMob` (`Leaper`): Schwerkraft kommt aus `getGravity()` (0,004 durch `world/LowGravity`), nie ein
  fester Wert. `leapSpeed(dist, dy, vy, g)` rechnet die Flugzeit vertikal wie `LivingEntity#travel` (move, dann
  v = (v − g) · 0,98); die Horizontalgeschwindigkeit = Strecke / Zeit wird jeden Tick neu gesetzt, weil 26.3 sonst
  Luftwiderstand (0,91) abzieht und der Sprung zu kurz bleibt. Landung = `onGround()` nach den ersten 3 Ticks.
- Spieler wegstoßen: `setDeltaMovement(...)` und `syncVelocity = true` (sonst merkt es der Client nicht).
- Zustand für Animationen als `SynchedEntityData` (Roller: `OPEN`, Springer: `PHASE`); Einmal-Animationen
  (Aufklappen) über `triggerableAnim` und `triggerAnim("action", …)` mit einem zweiten Controller, der `STOP` liefert.
- **Natürliche Spawns:** Die Dimensionstypen setzen das Monster-Spawnlicht auf 0, die Zeitleiste lässt nachts ≈ 4
  Himmelslicht – Vanillas `Monster.checkMonsterSpawnRules` greift im Freien nie. Eigene Regel (`surfaceSpawn`):
  Licht ≤ 7, kein Blocklicht. Test: `time set midnight`, Spieler in der Dimension, `tick sprint 2000`, dann
  `execute in spacers:phobos if entity @e[type=…]`; `summon` per RCON läuft im Overworld, immer `execute in …`.
- **Test mit Spieler:** im Vakuum stirbt er ohne Anzug (`effect give Dev minecraft:resistance infinite 4 true`,
  `regeneration infinite 5 true`). Positionen am Serverlog messen, der Headless-Client meldet verzögert. Ohne
  Blindheit-Bild: Spieler mitten im Sprung auf Kreativ schalten, dann landet der Springer ohne Treffer.

## Merkur (Teil 13j): Muster und Prüfen am Server ohne Spieler

- Muster `mob/MercuryMob`: Abtauchen und unter der Beute hervorbrechen (`Burrower`, Zustand `BURIED` wie `MarsMob.Worm`,
  beim Treffer durch ein Lebewesen abtauchen – `source.getEntity()`, das Ziel setzt `HurtByTargetGoal` erst einen Tick
  später), Anspringen von oben auf Spinnenbasis (`Strider extends Spider`, eigene Ziele statt der Spinnen-Ziele, die nur
  im Dunkeln jagen; Sprung mit `Leap.speed`), Fernkampf mit Bogengeschoss (`Spitter` + `AshClump`, Wolke beim Aufprall),
  Erz fressen mit sichtbarem Wachstum (`Eater`: Kristall-Bones per Animation `crystals_<n>` mit Skalierung 0,001/1 in
  einem zweiten Controller, Rüstung als `AttributeModifier`, Zusatzbeute in `dropCustomDeathLoot`), Abbau-Ereignis über
  `platform/Hooks.breakBlock` (NeoForge: `BreakBlockEvent`), Spielwirkung eines Tiers über `life/Heat` (`Snail.cools`).
- Spawnregel „nachts, am Tag seltener“: `MercuryMob.spawn` (wie `PhobosMob.surfaceSpawn`, am Tag `DungeonMob.rareByDay`).
- **Ziel ohne Spieler:** Zombie mit `{NoAI:1b,attributes:[{id:"minecraft:max_health",base:1000}],Health:1000f}`, dann
  `damage <mob> 1 minecraft:mob_attack by <zombie>` → `HurtByTargetGoal` setzt ihn als Ziel. Prüfen mit
  `execute in … as <mob> on target run data get entity @s Pos`. NoAI-Zombies bewegen sich nach einem Stoß nicht, aber
  `Motion` zeigt den Stoß (z. B. `0.9d` nach oben). Spielerziele (`NearestAttackableTargetGoal<Player>`) gehen so nicht.
- **forceload-Rand:** Ein Mob, der über den Rand der geladenen Chunks rutscht, hängt in der Luft und tickt nicht
  (wirkt wie „KI läuft nicht“). Den geladenen Bereich ein Stück größer als die Plattform wählen.
- Abläufe in Schritten ansehen: `tick freeze`, dann je Aufruf `tick step 5` und Werte lesen; ein Wert direkt nach
  `tick sprint` im selben Aufruf ist noch alt.
- Hitze testen: `time set 18000` (Merkur-Mittag), Schwein ohne Anzug, `Fire` lesen.
- **Kleine Biome (Mulden, ein paar Blöcke breit):** Vanillas Spawner trifft sie praktisch nie (Tiere nur alle 400 Ticks,
  Höhe zufällig; Chunk-Spawns prüfen das Biom an der Chunk-Ecke). Dann ein Feature setzen wie `world/HollowSnailFeature`
  (`create(level.getLevel(), CHUNK_GENERATION)`, `finalizeSpawn`, `addFreshEntityWithPassengers`) plus Biom-Modifier.
- Wut auf Spieler aus einem Ereignis: `setLastHurtByMob(player)` statt `setTarget` – sonst räumt kein Goal das Ziel auf.

## Venus (Teil 13o): Dauer-Dämmerlicht, Wolkenschicht, Lava

- Muster `mob/VenusMob`: kein Tag/Nacht-Wechsel, also keine Lichtregel; ohne Nacht füllt die Monstergrenze die
  Ebenen: Dichte begrenzen (`crowded`, höchstens 2 je Art in 64 Blöcken).
- Über der Bauhöhe (Wolkenschicht y 400–750) spawnt Vanilla nichts und `level.isLoaded(pos)` ist falsch: eigener Spawner
  im `LevelTickEvent` mit `getChunkSource().hasChunk(x >> 4, z >> 4)` (`tickJellies`).
- Spawn in Lava: `SpawnPlacementTypes.IN_LAVA` und `checkSpawnObstruction` überschreiben (wie der Strider).
- Packen/Festhalten: Spieler heranziehen über `setDeltaMovement` + `syncVelocity`; festhalten über Attribut-Modifier
  (Geschwindigkeit und Sprung −1 `ADD_MULTIPLIED_TOTAL`), beim Treffer/Entfernen loslassen. Gestreckter Bone (Zunge):
  Länge als `DataTicket` im Renderer, Bone-Skalierung (`client/SlingerRenderer`).
- Testen: Venus ist nicht atembar (Resistenz 4 reicht), `allow-flight=true` gegen Flug-Kicks; Spawn-Test siehe Skill
  `server-tests-263` (`spawn_monsters` neu setzen).

## Venus (Teil 13p): Schwarm, Mobs mit einem Feature, Geschosse abprallen

- **Schwarm um einen Spieler** (Rissbrut): eigener Spawner in `Hooks.levelTick` (`VenusMob.tickBrood`), Biom am Spieler
  prüfen (`level.getBiome(pos).is(key)`), nur wenn keiner der Art in der Nähe ist. **Höhenkarten der Venus-Chunks sind
  unbrauchbar** (`getHeightmapPos` gibt y ≈ −61): Boden selbst suchen (`VenusMob.ground`, ±4 um die Spielerhöhe).
- **Mobs an seltenen Punkten** (Säureläufer an Geysir-Schloten): im Feature mit erzeugen (wie `HollowSnailFeature`), bei
  Monstern `setPersistenceRequired()`, sonst entfernt die erste Despawn-Prüfung sie und der Ort bleibt leer.
- **Geschosse abprallen lassen:** `deflection(Projectile)` → `ProjectileDeflection.REVERSE`, dazu in `hurtServer`
  `DamageTypeTags.IS_PROJECTILE` ablehnen. Test: `summon minecraft:arrow … {Motion:[…],damage:4d}` auf ein `NoAI`-Ziel.
- **Schwert-Schwung** trifft mit derselben Quelle `player_attack` (1 Schaden): „Flächenschaden räumt ab“ = Spielertreffer
  mehrfach zählen. Verwandte Fresser: `MercuryMob.Eater` mit `eats`/`leftover`/`meal` unterklassen (`VenusMob.FrostEater`).
- Neue lange Gliedmaßen in `tools/textures.py`: `_strut(a, b, breite, z, farben)` (ein um seine Mitte gedrehter Würfel
  von Punkt a nach b), Vorschau mit `tools/model_preview.py`.
- **Beine mindestens 1 Pixel dick und sichtbar am Rumpf ansetzen** (Nutzer, 11.12.2026: „Beine nicht richtig dran“):
  Bei der Rissbrut lag ein 0,75 px dünner Oberschenkel flach unter dem Rumpfrand – in der Vorschau sah es noch
  verbunden aus, im Spiel blieben nur die Füße als lose Klötzchen. Krabbenbein: Hüfte unter dem Panzer → Knie über dem
  Rumpfrand → Schienbein schräg zum Boden (zwei `_strut`, Kniewürfel dazwischen). Immer auch im Spiel aus der Entfernung ansehen.

## Venus (Teil 13q): Boss im Krater, Modell aus Streben

- Nutzerwunsch: ein neuer Boss darf **nicht wie ein vorhandener aussehen** (Metallreif-Golem abgelehnt, „sieht aus wie
  der Koloss“). Vor dem Modell zwei, drei Gestalten zur Wahl stellen.
- Schlafender Boss: `setNoAi(true)` + `hurtServer` lehnt ab; Feature legt ihn in seine Chunk-Dekoration, Altar weckt ihn
  (`CleopatraGuardian.call`). Arena im Gelände selbst einebnen (`VenusTerrain`, JUnit auf Spanne des Bodens).
- Lava im Kampf: nur Blöcke, die seitlich und unten eingeschlossen sind, sonst fließt sie über die Arena; jede gesetzte
  Lava merken und beim Tod/Entfernen/Phasenwechsel abkühlen (Liste gespeichert per `BlockPos.CODEC.listOf()`).
- `readAdditionalSaveData` setzt die Phase auf 1, damit `data merge` (= Laden) den Wechsel im Tick über `enterPhase` geht.
- **GeckoLib-Keyframes addieren sich zur Grundrotation** des Bones: Grund-Gieren nicht wiederholen (sonst doppelt).
  Reihenfolge X, dann Y, dann Z: ein gegiertes Bein mit Z-Rollen kippt schief; liegende Beine mit X falten (±75).
  Würfel um x gedreht: GeckoLib dreht andersherum als `atan2` (`_strut_yz` in `tools/textures.py`, negatives Vorzeichen).
- Vorschau aus mehreren Richtungen: `python3 tools/model_preview.py <mob> --yaws=-60,30` (mit `=`, sonst liest argparse
  den negativen Wert als Option). Schlafpose immer auch im Client ansehen: Beine ragten durch den Körper.
- Altar-Rechtsklick im Testclient: im Kreativmodus kam er nicht an, im Überleben ja.


## Jupiter (Teil 13z1): ohne Boden, Riesen zum Draufstehen

- Muster `mob/JupiterMob`: alle Wesen fliegen; Spawner `JupiterMob.tick` (wie `tickJellies`) je Spieler und Schicht,
  Platz mit `level.noCollision(mob)` prüfen. Ohne Spieler in der Dimension spawnt nichts.
- **Fliegende Mobs: `isNoGravity()` überschreiben**, nicht `setNoGravity(true)` im Konstruktor – `summon … {…}` lädt
  `NoGravity:0` darüber, der Mob fällt (beim Wolkenjäger gemessen).
- **Begehbares Wesen** (Floater): `canBeCollidedWith(Entity)` → `isAlive()` (wie Shulker/Boot), `isPushable` false,
  `pushEntities()` leer. Spieler stehen darauf (Server und Client). Bewegt es sich, rutscht der Spieler weg: still
  halten, solange jemand oben steht (`carrying()`: Lebewesen in einem flachen Kasten über `maxY`).
- **Riesenmodell:** in `tools/textures.py` klein bauen (Floater 40 × 20 px) und im Renderer `.withScale(4f)`; runde
  Rümpfe aus gekreuzten Kästen je Schicht (`_layer`), sonst sieht es aus wie ein Haus.
- Ziel ohne Spieler: Der `damage … by <zombie>` im selben RCON-Aufruf wie `summon` setzt kein Ziel (Mob hat noch nicht
  getickt): erst `tick sprint 5`, dann `damage`.
- Kreisen um die Beute: Winkelschritt so klein, dass der Punkt auf dem Kreis langsamer ist als der Mob (0,02 rad/Tick bei
  12 Blöcken), sonst kreist er eng innen. Nach dem Treffer in Flugrichtung weiter (`getDeltaMovement`), nicht vom Ziel weg
  (sonst dreht er über das Ziel zurück).

## Jupiter (Teil 13z2): an Schiffen fressen, Blitze, Frost, Sauerstoff

- Gemeinsame Flieger-Basis `JupiterMob.Flier` (`chase`: anfliegen, Biss bei Berührung mit Pause; `keepIn`: in der Schicht
  halten). Bissreichweite `inflate(0.9)`: mit 0,5 kam der langsame Polarlichtgeist nie heran (blieb 0,8 Blöcke davor).
- **An Schiffen hängen:** `JupiterMob.Hull.nearest(level, mob, range, test)` sucht den nächsten Werftblock (Mob-Position mit
  `ship.toYard` umrechnen, Abstand in der Werft = Abstand in der Welt), `cling` fliegt vor dessen Fläche. Blöcke mit
  Block-Entity nie fressen. Akkus: `BatteryBlockEntity.charge(-n)` mit `n ≤ stored()`.
- Blitze: `thunderHit` überschreiben (sonst Feuer und Schaden); Blitz in der Nähe über `getEntitiesOfClass(LightningBolt…)`.
- Frost: `setTicksFrozen` (Vanilla taut 2 je Tick ab, Schaden erst ab `getTicksRequiredToFreeze()`).
- Sauerstoff nehmen: Komponente `Content.OXYGEN` am Brustteil, sonst `Air.bottle(e, true)`; danach `TankSlots.of(p).setChanged()`.
- Testen: Ziel im Anzug als Zombie mit `equipment:{chest:{id:"spacers:space_suit"}}`; Schiff mit `tick freeze` bauen und
  sofort `spacers ship hold`, sonst sinkt es unter die Druckgrenze. Jupiter-Nacht: `time set 9000`. Die Spawnsperre zählt
  beschworene Wesen mit: vor Spawn-Tests alte Testwesen entfernen.

## Jupiter (Teil 13z3): Gasegel an der Raffinerie

- `JupiterMob.GasLeech` (Bodenläufer auf dem Deck, `DungeonMob`): Ziel-Goal `NearestAttackableTargetGoal` mit überschriebenem `canUse()` (`burning && super`), Zustand des Brenners (`RefineryBurnerBlock.LIT` bei 0/416/9200) alle 20 Ticks lesen; Ziel löschen, wenn der Brenner aus ist und es nicht der Angreifer ist (`getLastHurtByMob`).
- Platzen: `die(DamageSource)` überschreiben, `igniteForSeconds`, Partikel mit `sendParticles`, nie Blöcke.
- **Durchscheinende Mobs:** innere Würfel mit Glanzmaske bleiben unsichtbar (Tiefentest gegen die Haut): Leuchtendes als Flecken auf die Außenhaut malen (`leech_skin` in `tools/textures.py`).
- Testen mit Spieler: Testclient `Dev` auf Display :97, `setblock 0 416 9200 spacers:refinery_burner[fuel=15,lit=true]` zündet, `fuel=0,lit=false` löscht; `execute as @e[type=spacers:gas_leech] on target run data get entity @s Health` zeigt die Ziele. Deckplätze frei wählen (Tanks/Haus).


## Jupiter (Teil 13z4): Riesenboss, der fliegt

- Riesenflieger (`StormLeviathan`): `noPhysics` + `isNoGravity`, `travel` überschreiben und Position selbst setzen
  (keine Reibung, keine Kollision), `isPushable` false, `pushEntities` leer. Gierwinkel mit `Mth.wrapDegrees` halten.
- Modell × 6 im Renderer (`withScale`): `getBoundingBoxForCulling` um die Spannweite aufblasen, sonst verschwindet er
  am Bildrand; `clientTrackingRange` hoch.
- Phasen nach Leben in synchronisierten Daten, Leuchten nur in Phase 3 über die `_dim`-Textur (Suffix im Renderer).
- Boss darf nicht von weit weg beschossen oder ausgesessen werden: Treffer nur von Angreifern in der Arena, Obergrenze je
  Treffer; ohne Spieler heilen und nach einer Minute abziehen.
- Wind auf Schiffe: statische Funktion im Boss (`gale`), `ShipPhysics.wind` addiert sie als Beschleunigung × Masse.
- Testen: ein toter Spieler zählt als abwesend (Boss heilt/zieht ab) – erst Respawn. Kreative greift er nicht an:
  Überleben + Resistenz. Bilder vom Herabstoßen mit einem Fangskript (RCON-Position, `tp … facing entity`, `import`),
  F1 gegen den Frostrand. Fremde Xvfb nie mit `pkill Xvfb` beenden, nur die eigene Nummer.

## Kallisto (Teil 13zc): Tarnung, Festhalten am Spieler, Reittier

- Muster `mob/CallistoMob`. **Tarnen** (Zackenhocker): synchronisiertes `FOLDED`, Goal mit `MOVE`/`LOOK`/`JUMP` hält ihn still,
  Animation `folded` im Haupt-Controller mit Übergang 8 Ticks (klappt weich auf/zu), `_dim`-Textur macht die Augen dunkel.
  Zuhause erst setzen, wenn `onGround()` (in der Luft gerufen merkt er sich sonst einen Punkt, den er nie erreicht).
  Beine zum Einklappen: Oberschenkel `leg_*` und Schienbein `shin_*` als eigene Bones (`_leg` in `tools/textures.py`).
- **Nichts kann auf einem Spieler reiten** (`startRiding` lehnt nicht speicherbare Typen ab, also Spieler): Wirt als
  synchronisierte Entity-ID, Server und Client setzen die Position jeden Tick (`FrostTick.sitOn`), solange er sitzt
  `isPushable`/`pushEntities` aus und nicht mehr beißen (Rückstoß schiebt den Spieler). Haltung per Animation (Körper −90° um x).
- **Reittier ohne Sattel:** `AbstractHorse` erben, `isSaddled()` → `isTamed()`, `canUseSlot` ohne `SADDLE`/`BODY`,
  `openCustomInventoryScreen` leer; Futter über `mobInteract` → `fedFood` und `handleEating`. Sprung in `executeRidersJump`,
  Weite halten in `tickRidden` (läuft beim lenkenden Client). Sprungkraft an einer festen Schwerkraft rechnen, sonst springt
  das Tier auf der Erde genauso hoch.
- Spawner einer Struktur füllen: nach `setBlock` `SpawnerBlockEntity#setEntityId` (wie `IceStation`); Spawner-Mobs, die auch
  im Hellen kommen sollen, `checkSpawnRules` → `true`. Testen: Spawner per RCON-Schleife `execute if block … minecraft:spawner run say …` finden.
- Kallisto-Zeit: `time set` stellt die Overworld-Uhr, Kallisto folgt (18000 Mittag, 54000 Mitternacht wie Merkur).

## Europa (Teil 13zi): Ozean, Ketten, Boss mit berechneten Armen

- Muster `mob/EuropaMob`: Schwimmer ohne Wegsuche (`Swimmer`): `travel` = nur `move`, Geschwindigkeit über `steer`, `isNoGravity` im Wasser,
  eigener `LookControl` ohne `tick` (Vanilla setzt die Neigung sonst jeden Tick auf 0). Liegende Schwimmer: Modell aufrecht bauen, in der Animation
  +90° um x kippen, im Renderer `.pitching("body")`; Hitbox je Zustand über `getDefaultDimensions` + `refreshDimensions` in `onSyncedDataUpdated`.
- **Läufer am Meeresgrund:** `setPathfindingMalus(PathType.WATER, 0)`, kein `FloatGoal`, `WATER_MOVEMENT_EFFICIENCY` 1, `RandomStrollGoal` (nicht die
  `WaterAvoiding`-Variante).
- **Lichterkette als Spirale oder Ring:** `_coil(theta, alpha, länge)` in `tools/textures.py` rechnet die Drehung je Glied und den Versatz zur Achse.
- **Posen vorab ansehen:** `tools/model_preview.py … --anim <datei> <name> <sekunde>`. Verkettete Posen (Schild auf den Schlot) ausrechnen statt raten.
- **Spieler ziehen/halten:** `EuropaMob.drag` (`setDeltaMovement` + `syncVelocity`) jeden Tick; loslassen in `hurtServer`.
- **Boss mit Trefferzonen:** `PartEntity` (Vorlage `VentKraken.Part`): `isMultipartEntity`, `getParts`, Teile in `tick` auf Server **und** Client setzen,
  Haupt-Entity `isPickable` false. IDs nur in `recreateFromPacket` vergeben: `getId()` im Konstruktor wirft am Client („before ID assignment“) und
  trennt die Verbindung. `/damage` trifft keine Teile: am Testclient mit echten Klicks prüfen.
- **Glieder, die einen Punkt erreichen sollen:** Pose aus dem Zielpunkt rechnen (`KrakenArm`, JUnit), Punkte als `EntityDataSerializers.VECTOR3`
  synchronisieren, Bones im Renderer setzen (`KrakenRenderer`; Laufzeit-Drehung = rechtshändig, x/y gegenüber Keyframes negiert).
- Hohe, geknickte Arme sehen nach Spinne aus: am Boden schlängeln lassen (S-Kurve um 65° gerollt), nur zum Schlag wölben.
- `summon` lädt `PersistenceRequired:0` über den Konstruktor: Bosse mit `requiresCustomPersistence()` → `true` halten.
- Testen: eigener Spawner vermischt sich mit Testwesen → `gamerule spawn_mobs false`. Taucher im vollen Anzug mit
  `spacers:space_suit[spacers:oxygen=100000]`, sonst ertrinkt er. Bilder: `gamerule send_command_feedback false`.

## Io (Teil 13zl): Tarnung als Gelände, Reittier auf Lava, Trefferzonen am Dreibein

- Muster `mob/IoMob`. **Reiten ohne Sattel und ohne `AbstractHorse`:** `getControllingPassenger`, `getRiddenInput`, `tickRidden` (läuft beim Client des Reiters).
  Solange ein Spieler lenkt, läuft `customServerAiStep` **nicht**: Hunger und Zustände in `tick()`. GameTests zeigen das nicht (`makeMockPlayer` gilt nicht als Client).
  Stehender Reiter: `shouldRiderSit()` → `false`, Sitzpunkt um `getVehicleAttachmentPoint().y` anheben; Füttern beim Reiten: `canRiderInteract()` → `true`.
- **Auf Lava schwimmen:** eigenes `travel` knapp über der Blockkante statt `canStandOnFluid`; dann zählt das Tier nie als „in Lava“ und gleitet über Kruste gleicher Höhe.
- **Rückstoß bei kleiner Schwerkraft:** Vanillas 0,4 nach oben ergibt auf Io über 5 Blöcke. `IoMob.strike` = `hurtServer`, danach eigener Stoß mit `EuropaMob.drag`.
- **Glied trifft einen Punkt:** Bahn als reine Funktion der Zeit (`stroke`), Ziel als `VECTOR3`; Trefferzone und Renderer (`NeedleRenderer`) nutzen dieselbe Methode.
  `BoneSnapshot.setTranslation` zählt in Modellkoordinaten (wie im Generator), nicht gespiegelt.
- **Umkippen um eine Kante:** Drehung um eine Achse neben dem Pivot = Drehung + Verschiebung, ausgerechnet in `_fall` (`tools/textures.py`).
- **Sechseck** aus drei um 60° gedrehten Kästen (`_hexagon`), Deckflächen um 0,06 px versetzt gegen Flackern. **Münze:** drei verschachtelte Bones (Umlauf, Neigung, Gegendrehung).
  Rollen nach Strecke: `LivelyRenderer.rolling(bone, winkel)`.
- **Seitenansicht filmen:** Ziel = Zombie `{NoAI:1b,…max_health 1000}`, `damage <mob> 1 minecraft:mob_attack by <zombie>`, Kamera im Zuschauermodus. Blick des Reiters: `/rotate Dev <yaw> <pitch>`.

## Saturnringe (Teil 13zp): schwerelos, Schiffswände, Spieler ziehen

- Muster `mob/RingMob`: Basis `Drifter` (Zustand als Byte, Uhr auf beiden Seiten, `steer` mit begrenzter Kraft, `Pilot` um Brocken herum). **Kein Vanilla-Rückstoß** in der Schwerelosigkeit (`strike`), sonst treibt der Spieler endlos ab.
- **Sicht durch Schiffe:** `hasLineOfSight` und `RingMob.sees` (Mitte zu Mitte) kennen Schiffswände, ein eigenes `level.clip` nicht: dann `RingMob.open` nehmen (GameTest `hull_hides`).
- Glieder, die sich in der Mitte treffen: zwei Ketten mit gespiegelter Welle statt einer (`_wave`), dann kann die Sehne auch reißen. Runde Fläche: Ecken in der Textur durchsichtig malen (`moon_eye`).
- Drehung vom Server im Renderer: `BolasRenderer` (Weltwinkel → `setRotY`). Drehrichtung mit den Trefferzonen im Client vergleichen.
- **GameTests:** erst `whenLoaded` (Ecken der `arena` ticken), dann starten, und reichlich Ticks geben: Die Chunks laden im Hintergrund, während der Server über 100 Ticks weiterläuft. Einzeltests nach Änderungen 5–8 Mal laufen lassen.
- Angriff filmen: Plattform, `gamemode survival`, F5, alle 0,3 s `import`, als Raster zusammenlegen. Rucksack anlegen: Inventar, Symbol oben links am Spielerbild (526/220), Rucksack in den fünften Slot (440/371).

## Ganymed (Teil 13zf): begehbares Band, Schwarm in Posen, Segel am Faden

- Muster `mob/GanymedeMob`. **Trefferzonen zum Draufstehen:** gemeinsame Klasse `Part` (Schnittstelle `Parted`: `pickable`, `solid`, `hurtPart`); `canBeCollidedWith` der Teile trägt Spieler wirklich, auf Server und Client. Zustandszähler, von denen
  `solid` abhängt, müssen nach dem Laden „tragend“ beginnen, sonst fällt durch, wer darauf ausgeloggt hat.
- **Sturz abfangen:** in `tick()` auf beiden Seiten `resetFallDistance`, die Geschwindigkeit nur bei `canSimulateMovement()` (eigener Spieler am Client) bremsen. Beim Abschuss die Fahrgäste merken, **bevor** das Band zurückschnellt, und es kurz durchlässig machen.
- **Würfe:** Die Luft nimmt je Tick 9 %: waagrecht `Strecke × 0,1` (langer Flug) bis `× 0,17` (≈ 14 Ticks), Höhe mit `LowGravity.jumpStrength`.
- **Schwarm ohne Körper:** ein Bone je Splitter mit Drehpunkt in der Mitte, Posen als Funktion `place(i, t)` → Ort und Richtung, `_aim` rechnet die Keyframe-Drehung; der Controller blendet zwischen den Posen (6 Ticks).
- **Band oder Faden strecken:** Bones im Renderer auf eine Kurve legen (`SpannerRenderer`), Richtung mit `setRotX(asin z)`, `setRotZ(atan2(x, y))` (`KiteRenderer`). **Würfel unter 1 px Dicke flimmern** (GeckoLib rundet die Texturbreite auf 0): 1 px bauen und den Bone dünner skalieren.
- **Vorschau schnell:** nur einzelne Mobs erzeugen: `import textures as T; T.MOBS = {…}; T.mobs()` (2 s statt 25).
- **GameTests:** `makeMockPlayer` steht nicht in `level.players()` und löst solche Fallen nicht aus. Weit fliegende Mobs in einen Barrieren-Schacht setzen: Fremde Tests geben erzwungene Chunks wieder frei.

## Titan (Teil 13zt): Segeln, Sturzflug, Kette zum Grund, Luftstoß, Zug aus Gliedern

- Muster `mob/TitanMob`. **Gleiten auf dem Boden:** eigenes `travel` (Schwerkraft + `move`), Geschwindigkeit nur in Blickrichtung (`drive`); bei kleiner Schwerkraft mit ≥ 0,4 nach unten drücken, solange Boden
  unter 1,3 Blöcken ist, sonst schwebt das Tier über jede Stufe. Reiter lenkt über `tickRidden` am Client.
- **Ausweichen möglich machen:** Angriffe im Flug ab einem festen Abstand nicht mehr nachlenken (merken, nicht jeden Tick neu prüfen). Kampf immer am Testclient im Anzug messen: Der erste Drehling tötete in 10 s.
- **Glieder, die einem Weg folgen** (`SparkTrain.arch`, `TrainRenderer`): beide Seiten sammeln die Orte des Kopfes, jedes Glied steht `i × Abstand` weiter hinten; Trefferzonen und Bild nutzen dieselbe Methode.
- **Kette wechselnder Länge** (`IslandRenderer`): Perlen und Zwischenstücke als eigene Bones, Länge synchronisiert; das Tier nie drehen, dann stimmen Ort am Server und im Bild ohne Rechnung.
- **Begehbares, das sich bewegt:** Mitfahrer in `tick()` um die eigene Bewegung verschieben, nur wo `canSimulateMovement()` gilt (Spieler am eigenen Client): kein Rutschen, keine Fahrgäste nötig.
- **Bauteile je Mob schnell bauen:** `T.MOBS = {…}; T.mobs()` und mehrere Posen parallel mit `model_preview.py --anim` in ein Bild (`convert -append`): 3 s je Runde. Flügel-/Beinwinkel um z: Vorzeichen in der Vorschau prüfen (x ist gespiegelt).

## Saturn (Teil 13zw): dunkle Gestalt, Arme als Uhrzeiger

- Nutzerwunsch: „unheimliche dunkle Gestalt, nicht Schneeflocken“. Fast schwarz auf schwarz trägt nur mit hellen Händen und einem leuchtenden Auge; der Umhang besteht aus 14 Streifen zu drei Gliedern, unten durchsichtig ausgefranst (`tatter` in `tools/textures.py`).
- **Zwei-Knochen-Arm aus dem Ort der Hand** (`OrganistArm`): Kosinussatz, dazu eine Rolle um die Linie Schulter–Hand (0 Ellbogen oben, π unten). Hand waagrecht halten: Gegen-Quaternion mit `getEulerAnglesZYX` in die Bone-Drehung.
- **Trefferzonen entlang eines Glieds lückenlos** (Abstand ≤ Breite), sonst gehen zwei Drittel der Schläge ins Leere. Am Testclient mit echten Klicks prüfen: `attribute Dev minecraft:attack_speed base set 40`, `attack_damage base set 60`.
- **Ausweichen messen:** Winkel aus `Rotation` lesen, Sprung mit `xdotool keydown space`, 0,12 s, `keyup` (ein kurzes `key space` kommt nicht an).
- Jeder Mob mit `LivelyRenderer` braucht leuchtende Pixel, sonst fehlt die `_glowmask.png` und er wird lila.
- GameTest: Tote bleiben 20 Ticks in der Welt, beim Zählen `LivingEntity::isAlive` filtern; ohne Spieler heilt ein Boss.
- `MobEffects.DARKNESS` kennt eigene Himmel nicht: `SystemRenderer.sight()`.

## Uranus (Teile 13zz3, 13zz4): Sitzplätze am Schiff, Spiegelbild, Boss als klare Figur

- **Ein Boss muss auf den ersten Blick etwas darstellen** (Nutzer, 25.12.2026: „zu undefiniert und komisch, man kann kaum erkennen was er darstellen soll“ zu zwölf rauen Brocken um eine Kugel). Immer eine Figur mit
  Namen (Widder, Hand, Gesicht), klare Flächen mit hellen Kanten statt Rauschtextur, Leuchten nur an Augen, Gelenken und der Schwachstelle. Vor dem Ausarbeiten zwei, drei grobe Gestalten als Bild zeigen (ein Skript
  mit eigenem `T.MOBS`, 5 s) und wählen lassen; das spart den Umbau.
- **Schwachstelle zeigen, nicht erklären:** Rippen klappen auf, das Herz glüht. Trefferzone des Herzens breiter als die übrigen, dann trifft man es nur von der Seite. Mit echten Klicks prüfen (`click 1` alle 0,7 s, Leben lesen).
- Muster `mob/Toppler`: Zustand als Enum mit Animation und `open`, alles in `customServerAiStep`; `travel` leer → `isMoving()` von GeckoLib bleibt falsch, eigene Abfrage aus `xo`/`zo`. Keyframes: **+x senkt die Nase**, ein Bein schwingt mit −x nach vorn.
- **Tiere am Schiff festsetzen** (`UranusMob.Rivetling`, `ship/Rivets`): Platz (Werftblock und Fläche) synchronisieren, Lage in `Ship.carry` und in `tick` aus der Schiffslage setzen, sonst laufen sie einen Tick hinterher. Vergabe zentral je Schiff.
- **Etwas, das einem Spieler genau folgt** (`MirrorImage`): Wirt als Entity-ID, Ort in `tick` auf beiden Seiten setzen. Treffer auf Festgehaltene mit `RingMob.strike` (ohne Rückstoß), sonst reißt der Griff auf Eis ab.
- **Flache Dreiecke** (Origami): dünner Würfel, Detail `fold:`/`fin:` mit Eckpunkten in `tools/textures.py`; der Rest ist durchsichtig, die Kante leuchtet.
- GameTests mit Schiffen oder weit fliegenden Wesen: Chunks selbst mit `setChunkForced` halten und auf `isPositionEntityTicking` warten; allein lief der Test, im ganzen Lauf nicht.

## Neptun (Teil 13zz9): Bug, Umwickeln, Bohren, Reiten unter Wasser

- **Auf Schiffen sitzen:** von `mob/HullSitter` erben (Nietling, Wellenreiter), nicht neu bauen. Beim Wechsel der Dimension bekommt das Schiff einen neuen Werftplatz, `Space.move` setzt den Sitz um; wer Werftblöcke anders merkt, muss das selbst tun.
- **An einem Opfer hängen:** `NeptuneMob.Clinger` (Wirt synchronisiert, Griff als Attribut, `taken`: höchstens einer je Opfer). Ohne `taken` halten zwei Tiere denselben Spieler doppelt.
- **Mobs an oder in Schiffsblöcken:** `noPhysics = true`, solange sie hängen, sonst schiebt `Ship.pushOut` sie oben auf das Schiff.
- **Echte Löcher ins Gelände:** nur wo die Geländerechnung selbst Eis setzt (`NeptuneIce` nach Ort fragen, nicht nur den Block), sonst fressen sie Gebautes an.
- **Lauern statt jagen:** ein stilles Tier mit dunkler Textur, solange es hängt (`_dim` als Variante), ist viel unheimlicher als eines mit leuchtenden Augen.
- **Tuch und Haar:** Streifen aus drei bis vier Gliedern mit versetzter Phase je Streifen, Rand durchsichtig ausgefranst; ein einzelnes Brett sieht immer nach Brett aus.
- GameTests mit Haltegriff: Abstände der Schläge zählen ab dem Griff, `thenIdle` etwas länger als ein Schlag, kürzer als zwei.

## Neptun-Boss (Teil 13zz10): menschliche Riesenfigur, die immer da ist

- Muster `mob/SeaGod` (nach `Toppler`), Modell `sea_god` in `tools/textures.py`. **Mehrere Controller mit getrennten Bones:** Beine (`sit`/`stand`/`walk`, Übergang 40 Ticks = aufstehen ohne eigene Animation), Rumpf und Arme je Akt, Bart/Haar/Umhang
  dauernd. Der Rumpf dreht sich im Renderer nach dem Ziel (`spine`, `chest`, `head` je ein Drittel).
- **Gegenstand in der Hand zeigt immer in eine Richtung:** `_god_hold` rechnet die Gegendrehung über die Armkette; der Bart hängt durch dieselbe Idee immer nach unten (`_god_pose`).
- **Licht läuft über den Körper:** Adern beim Malen mit ihrem Weg nach außen merken (`veins`), daraus vier Texturen `_run0..3`, die der Renderer durchschaltet; `_dim` für den Schlaf.
- **Boss wohnt an einem Ort:** kein Rufen und Verschwinden, sondern `sits` (fehlt er in der Nähe eines Spielers, wird er gesetzt; `areEntitiesLoaded` prüfen, sonst doppelt), schlafen, wecken, heimgehen. Er stirbt nicht: `wound` fängt den letzten Treffer ab,
  Beute mit `dropFromLootTable`, Erfolg über `CriteriaTriggers.PLAYER_KILLED_ENTITY.trigger`.
- **Waffe, die der Spieler aufhebt und wirft, ohne Item** (`SeaTrident`): gehaltene Entity liegt mit ihrer Box um die Augen des Trägers, dann trifft jeder Klick sie (`interact`, `skipAttackInteraction`); `isPickable` am Client nur für ihn. Box großzügig: Man klickt den Schaft an, nicht die Spitze.
- **In Neptuns Meer fällt nichts:** `FallingBlockEntity` braucht eine Anfangsgeschwindigkeit nach unten. Geschosse quer durch eine Halle fliegen zum Tor hinaus: hinter dem Ziel die Bahn senken.
- **Wechselnde Angriffsfolgen testen** („zweimal werfen, der zweite bleibt stecken“): Ein Zähler machte Phase 3 unbesiegbar, und erst eine Messung (Leben vorher = nachher) fiel auf. Der GameTest zählt jetzt, wie lange der Dreizack steckt.
- **Prüfen:** Schaden je Phase messen, indem man mit 1.000 Leben stehen bleibt und die Sprünge mitschreibt; Schnelles mit `tick rate 7` filmen; ein toter Spieler meldet 0 Schaden (Leben vorher prüfen). Sieg immer einmal **echt** herbeiführen, nicht nur per Befehl.

## Triton (Teil 13zz14): Menschen mit Tagesablauf

- **Gesichter mittig** (Nutzer, 27.12.2026: „rechtsverschoben, nicht mittig“): GeckoLib rundet Würfelmaße für die Textur **ab** (`Mth.floor`), `mobs()` malt für alle älteren Modelle aufgerundet. Gesichter, Knöpfe, Reißverschlüsse nur auf Würfel mit ganzen Maßen und jedes Merkmal mit seinem Spiegelbild malen
  (`both` in `_paint_crew`); neue Modelle in die Abrundung aufnehmen (`if name in CREW_MOBS`). Leuchtendes mindestens 1 × 1 × 1 Pixel, sonst fehlt die `_glowmask` und die Figur wird lila. `model_preview.py` rundet seit 13zz14 wie das Spiel: Gesicht immer auch mit `--yaws=0` ansehen.
- **Menschen** (`_person`, `_hairdo` in `tools/textures.py`): ein Knochengerüst, gemeinsame Animationen, je Figur Statur, Farben und ein Gegenstand, an dem man sie erkennt. Augen zu = `_dim`-Textur.
- **Tagesablauf** (`mob/Crew`, `WinterCampLayout.spot`): Platz und Tätigkeit je Tagesabschnitt aus dem Plan, hinlaufen mit `createPath(pos, 0)`, nach 25 s einfach da sein. Beim Sitzen und Liegen (`noPhysics`) jeden Tick Ort und Geschwindigkeit setzen, sonst treiben sie davon.

## Triton (Teil 13zz15): lebende Insel, Tier im Eis, Gesicht des Spielers

- **Tier, auf dem man wohnt** (`mob/Akupara`, `ship/AkuparaGarden`): Der Rücken ist ein `held`-Schiff aus Blöcken (`GhostShip.raise` ohne Ballast), das Tier steuert es über `withMotion` (Drift und Drehung) und sitzt als `HullSitter` darauf. So laufen beide nie auseinander, und Bauen, Pflanzen, Mitfahren gibt es geschenkt.
- **Im Boden liegen:** `noPhysics`, Ort jeden Tick setzen, `IN_WALL`-Schaden ablehnen. Unter klarem Eis sieht man das ganze Tier.
- **Kopf eines Spielers auf einem GeckoLib-Knochen:** `BlockAndItemGeoLayer` mit `PLAYER_HEAD` und `DataComponents.PROFILE` (`client/WornFace`). `addRenderData` muss auch die **leere** Liste setzen, sonst bleibt das alte Bild; der Kopf sitzt 8 Pixel unter dem Drehpunkt und schaut nach hinten (180° drehen).
- **Goals laufen nur jeden zweiten Tick** und bei ungerader Entity-Nummer nie bei `tickCount % 10 == 0`: in `canUse` mit `random.nextInt` drosseln.
- Zuschauer zählen für Spawner und Ziele nicht: zum Prüfen Kreativmodus. `tools/textures.py`: vor neuen Hilfsfunktionen prüfen, ob es den Namen schon gibt (`_coil`, `_ramp` waren vergeben); danach das ganze Skript laufen lassen, `git status` darf keine alten Texturen zeigen.

## Triton (Teil 13zz16): Boss, dessen Boden die Waffe ist

- **Erst den Himmel rechnen, dann den Ort wählen** (`SphereMap.planetInSky`): Auf der Rückseite eines gebundenen Mondes steht der Planet unter dem Horizont. Soll am Ende jemand hinaufsehen, gehört die Arena knapp hinter den Rand.
- **Umgebungsregel statt eigener Suche:** Das Eis meldet Wärme ohnehin (`Triton.thaw`), der Boss hängt sich dort ein (`SeaSon.givesWay`). Kein Absuchen des Platzes nach Fackeln, und es gilt für jede Wärmequelle.
- **Endlosschleifen prüfen:** Hieb, solange jemand nah ist = er tut nie etwas anderes (Zähler `swings`); Falle, die sofort wieder zuschnappt = er steht nie mehr auf (`steady`).
- **Etwas hinhalten:** Das Teil, das man anklicken soll, braucht eine eigene Trefferzone in Reichweite vom Boden (`HELD_OUT`), sonst klickt man ins Leere.
- **Kopfüber gebeugte Figuren:** Verschiebungen (`_p`) gelten im gedrehten Elternknochen; Ziel im Raum erst um die Summe der Beugungen zurückdrehen. Von der Seite ansehen (`--yaws=-90`).
- **Filmen:** Kamera als Überlebensspieler auf einen Barrierenblock, F1, alle 0,35 s `import`; kommt er unter die Kamera, beim Aufstieg auf die Gegenseite setzen. `facing ^ ^ ^` zählt ab dem **neuen** Ort. Einzelner GameTest in 25 s: `:runGameTestServer -Ptests=spacers:<name>`.

## Trefferzonen auf beiden Loadern

- **Trefferzonen:** Kreatur `implements Multipart` (oder `GanymedeMob.Parted`), Teile `extends BodyPart`. `BodyPart` gibt es zweimal (`src/main`, `fabric/src/main`),
  Änderungen in beiden. Vanillas `dragonParts()` nimmt nur `EnderDragonPart` (ClassCastException), darum `PartLevel`. Die Suche läuft über drei Methoden in
  `Level`: `getEntities` mit `Entity`, `getEntities` mit `EntityTypeTest`, `hasEntities`. Speere (`KineticWeapon`) und `ChunkMap` brauchen nichts, wie auf NeoForge.
