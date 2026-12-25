---
name: ship-riding
description: "Entities auf Schiffen: Kollision, Mitfahren/Mitdrehen, „moved wrongly“/Flug-Kick, Ein-/Ausloggen auf dem Schiff, Zittern."
---

# Entities auf Schiffen (Stand Teil 17h)

Grundsatz: Entities leben in der **Welt**, nur die Blöcke in der Werft. Schiffsblöcke werden je Bewegung in
Schiffskoordinaten gegen die Entity gerechnet; Mitfahren verschiebt die Entity um die Lageänderung eines Ticks.

## Wo was liegt

| Stelle | Datei | Was |
|---|---|---|
| Kollision | `mixin/EntityMixin` (`collide` RETURN) | nach der Welt-Kollision: Hitbox (gleich groß, dreht mit) und Bewegung in die Werft drehen, privates `collide` dort noch einmal (Stufen, Halbstufen, Landen wie Vanilla), Ergebnis zurückdrehen |
| Schiffe eines Levels | `Shipyard.ships(level)` | Server: `ShipyardData`; Client: `Shipyard.clientShips` (Lage des aktuellen Client-Ticks, gesetzt in `ClientShips.tick`) |
| Mitfahren, Volumen | `Ship.carries(yardPos)`, `Ship.rideArea(pose)`, `Ship.carry(entity, from, to)` | Kasten des Schiffs + 3 Blöcke darüber; Position und Geschwindigkeit voll mitdrehen, vom Blick nur der Gieranteil (`Pose.yawChange`) |
| Server | `ShipSync.tick` → `carry` | alle Entities im Volumen je Tick (auch Spieler und deren offenes `awaitingPositionFromClient`); bei Sprüngen (`Ship.isJump`) Spieler per `connection.teleport` |
| Bewegungspakete | `ShipSync.ride` + `ServerGamePacketListenerImplMixin` (`@WrapOperation` von `handlePlayerPositionChange` in `handleMovePlayer` und `handleAcceptTeleportPacket`) | Position aus der Lage, die der Client sah (Stempel), in die aktuelle Lage rechnen; Vanilla-Prüfungen bleiben |
| Lage-Stempel | `ShipsPayload.stamp`, `ShipyardData.sentPoses` (100 je Level), `RidePayload` (Client nach jedem `ClientShips.tick`), `ShipSync.onJoin` | globale laufende Nummer, nicht Spielzeit (Dimensionswechsel!) |
| Server→Client | `ClientPacketListenerMixin` → `ClientShips.fromServer` | Server-Positionen fremder Entities in die Client-Lage; Interpolation auf dem Schiff nur zum Pfad-Ende |
| Werft | `PlayerChunkSenderMixin` (Werft-Chunks zuerst), `ShipSync.leaveYard` (Spieler in Werft-Chunk → Schiff oder Spawn) | |
| Client | `ClientShips.tick` (`ClientTickEvent.Post`) → `carry` | eigener Spieler **und** fremde Entities |
| Flug-Kick | `mixin/ServerGamePacketListenerImplMixin` (`noBlocksAround`) | Schiffsblöcke unter dem Spieler zählen als Boden |
| Setzen | `mixin/BlockItemMixin` (`canPlace` RETURN) | Entities an der Weltposition gegen die Kollisionsform in der Werft |
| Ein-/Ausloggen | `ShipSync.onLogout/onLogin` | Schiff, Werft-Position, Gierwinkel relativ in `Platform.savedData` (NeoForge: `getPersistentData()`, `spacers:on_ship`), beim Piloten der Steuerstand; sein Sitz wird beim Ausloggen entfernt (siehe Fallen) |

## Kollision mit Entities, Geschosse, Block unter den Füßen (17h)

| Was | Wo |
|---|---|
| Aus dem Rumpf schieben | `Ship.pushOut(e, from, to)`: steckt die Hitbox (Werft, auf den Füßen) in Blöcken → `e.move(SHULKER_BOX, Schiffsbewegung an der Stelle)`, sonst in der Werft auf die Oberkante; Server `ShipSync.tick` jeden Tick (ohne Spieler, Passagiere, Geschosse), Client `ClientShips.tick` für den eigenen Spieler |
| Geschosse | `ProjectileUtilMixin`, `AbstractArrowMixin` (`@WrapOperation` von `Level.clipIncludingBorder`) → `Shipyard.clip`: Werft-Block + Fläche, **Weltpunkt** (der Pfeil steht dort); `shouldFall` false, solange `Shipyard.hitsShip` |
| Block unter den Füßen | `EntityMixin` `getOnPos(F)` RETURN: Weltblock Luft → `Shipyard.below` (Werft-Block) – Reibung, Tempo, Schleim, Heuballen, Schritte; `PlayerMixin` `canFallAtLeast` (Schleichen am Rand) |

- `ClipContext` braucht ein Entity (`CollisionContext.of` → NPE bei null): das Geschoss durchreichen (`@Local(argsOnly = true) Entity source`).
- Mobs mit `NoAI:1b` fallen in 26.3 nicht – für Fall-Tests normale Mobs nehmen (ohne Spieler laufen sie nicht weg).

## Warum so (gemessen, nicht vermutet)

- **Mitfahren im Client nach dem Tick** (`Post`): `xo` (Beginn des Ticks) liegt dann in der alten Lage, `x` in der
  neuen; zwischen zwei Ticks interpoliert Vanilla Spieler und `ShipRenderer` das Schiff gleich. In `Pre` wäre `xo`
  schon verschoben und der Spieler einen Tick vor dem Schiff. Laufanimation stimmt so auch (`x − xo` = eigener Schritt).
- **Fremde Entities im Client mitführen:** sonst kommen sie über Server-Pakete + 3-Schritt-Interpolation zu spät,
  wirken ¼ Block versetzt und „laufen“. `AbstractInterpolationHandler.adjustInterpolationTargetFromDeltas` verschiebt
  das Ziel automatisch mit, wenn man die Position von außen ändert.
- **Server prüft Spieler gegen Schiffsblöcke** (seit 17g): die Paketposition wird von der gestempelten in die aktuelle
  Lage gerechnet, sonst wäre der Server um die Latenz voraus („moved wrongly“ an Wänden). Stempel erst übernehmen, wenn
  er in `sentPoses` des Spieler-Levels liegt (ein später Stempel aus der alten Dimension überschreibt sonst den von
  `onJoin`). Auch `handleAcceptTeleportPacket` umrechnen und `awaitingPositionFromClient` mitführen, sonst schnappt der
  Spieler nach Dimensionswechsel/Sprung auf eine alte Stelle und fällt.
- **Client kennt neue Schiffe sofort:** `ClientShips.receive` setzt `Shipyard.clientShips` gleich, sonst fällt der
  Spieler nach dem Wechsel einen Tick ins Deck.
- **Interpolation fremder Entities:** ein neues Paket setzt das Ziel neu und verliert die träge Verschiebung von
  `adjustInterpolationTargetFromDeltas` (nur Verschiebung, ohne Drehung) → `Ship.carry` bewegt und dreht alle Ziele
  sofort (`RidingInterpolation`, `AbstractInterpolationHandlerMixin`, Schritte über `SteppedInterpolationDataAccessor`).
  Schritte eines `PositionPath.Stepped` liegen in der Schiffslage ihres Server-Ticks: `ClientShips.fromServer(path)`
  rechnet jeden mit den letzten 20 empfangenen Lagen (`Entry.sent`, eine je Tick) in die neueste. Gemessen: laufendes
  Schwein bei 2°/Tick + Drift 1,5 höchstens 0,145 Blöcke/Tick in Werft-Koordinaten, keine Sprünge.
- **Teile unverändert lassen:** `Entity.move` vergleicht `delta.y != movement.y` exakt (Landen) und x/z mit
  `Mth.equal`; Bewegung daher als Vektor drehen (`rot.transformInverse`), nicht über Punkte bei 27 Mio. (Rundung),
  und Unverändertes exakt übernehmen. **Vanilla setzt Bewegungen unter 1e-7 auf 0** (`Shapes.collide`): eine gedrehte
  Bewegung hat solche Krümel (1e-17) → „unverändert“ mit Toleranz 1e-7 prüfen, sonst gilt jeder Schritt als
  Wandkontakt (Geschwindigkeit je Tick auf 0, Gehen am Hang ⅓ so schnell).
- **Gekipptes Deck (Teil 7):** Hitbox in der Werft auf die **Füße** stellen (der Punkt, den `carry` festhält), nicht
  um die Mitte: sonst liegt die Unterkante bei Neigung um h/2·(1−cos θ) im Deck, und Vanilla ignoriert Blöcke, in denen
  ein Kasten schon steckt → fällt durch. Hat nur das Deck (Werft-y) gestoppt: Welt-x/z behalten, Höhe so wählen, dass
  der Abstand entlang der Deck-Normalen stimmt (`(result.y − up.x·mx − up.z·mz)/up.y`), mit einem zweiten `collide`
  prüfen → Vanilla sieht eine normale Landung, kein Rutschen; ab 60° Neigung rutscht es.
- **Sprung oder Mitfahren** (`Ship.isJump(from, to, ticks)`, Server `ShipSync` und Client `ClientShips`): Sprung, wenn
  die Lage mehr als `2 + 3·ticks·|drift|` Blöcke bzw. `10° + 3·ticks·|spin|` springt (Client: Ticks zwischen zwei
  empfangenen Lagen, z. B. Ladepause beim Dimensionswechsel). Fest 2 Blöcke reichte nicht: der Client bekommt
  bei 1,5 Blöcken/Tick oft zwei Ticks in einem Paket → galt als Sprung → Mitfahrer fielen herunter.
- **„moved too quickly“** bleibt Vanilla (17g): dank Umrechnung sieht der Server nur den eigenen Schritt.
- **Warten, bis die Werft-Chunks da sind:** `PlayerChunkSenderMixin` schickt sie zuerst (sonst zuletzt, 27 Mio. weit);
  festgehaltene Schiffe mit `drift` warten wie freie auf geladene Chunks (`ShipPhysics.loaded`).

## 26.3-Fallen (javap/dekompiliert geprüft)

- `ClientLevel.hasChunk(int, int)` liefert **immer `true`** → `level.getChunkSource().hasChunk(cx, cz)` fragen.
- `Entity.collide(Vec3)` ist privat → `@Shadow private Vec3 collide(Vec3)`; rekursiver Aufruf mit Flag gegen Schleife,
  Hitbox vorübergehend per `setBoundingBox` in die Werft.
- `ServerGamePacketListenerImpl.handlePlayerPositionChange`: „moved wrongly“ prüft nur waagerecht (y wird auf 0
  gesetzt), > 0,0625² → Zurücksetzen, wenn die alte Hitbox frei ist; Flug-Kick nach 80 Ticks über `noBlocksAround`.
- `PlayerList.remove` feuert `PlayerLoggedOutEvent` **vor** `save(player)` → Daten im Ereignis landen in der Datei.
- **Vanilla speichert das Fahrzeug mit dem Spieler** (`RootVehicle`) und setzt ihn **nach** dem Login-Ereignis darauf (`PrepareSpawnTask`): was `onLogin` ihn
  besteigen lässt, verliert er wieder. Eigene Sitze darum beim Ausloggen `discard()`.
- **Server-Stopp:** NeoForge meldet dabei jeden Spieler ab, Fabric (wie Vanilla) nicht → `ServerLifecycleEvents.SERVER_STOPPING` in `SpaceRSFabric`.
- GameTest mit Spieler auf einem Sitz: `FakePlayer` kann nicht reiten; `makeMockServerPlayer` nehmen und ihm die `connection` eines FakePlayers geben (`RamTest.pilotReturns`).
- Vanilla-Quelltext gezielt: Klassen aus `applyDevTransforms_*_output.jar` entpacken und mit Vineflower aus dem
  Gradle-Cache dekompilieren (`java -jar …/vineflower-1.12.0.jar -log=ERROR <class-dateien> <ausgabe>`), schneller als
  der MCP-Server für eine ganze Version.

## Prüfen

Szene (Flachwelt, `server-tests-263`): `fill 90 -50 90 119 -50 119 minecraft:oak_planks`, Kiste, Mauer
(`fill 96 -49 96 100 -48 96 minecraft:stone_bricks`), Treppe/Halbstufe, `spacers ship assemble 104 -50 104`.
Client per `headless-client`, Spieler im **Überlebensmodus** (`allow-flight=false` testet den Flug-Kick), dann
`spacers ship spin 0 1` (Rand ≈ Gehgeschwindigkeit) bzw. `spacers ship drift 0 <dx dy dz>`.

- **Zittern messen:** vorübergehend in `ShipRenderer.extract` je Bild die Kamera in Werft-Koordinaten loggen
  (`ship.ship.toYard(ship.pose(partialTick), cam)`, dazu `onGround`, `pose.yaw/pitch/roll`), nie committen; Spannweite
  über 100–300 Bilder. Teil 4: ≤ 1,5 mm bei 1°/Tick, ≤ 3 mm bei 2°/Tick, Höhe exakt konstant. **Bei Nicken/Rollen**
  bleibt der Spieler weltaufrecht: Augenhöhe herausrechnen, Fußpunkt = Kamera − R⁻¹·(0, h, 0) (h = 1,62 stehend; im
  Sitz aus dem ungekippten Wert bestimmen). Teil 7: Füße/Sitz ≤ 0,3 mm. Ab dem Wechsel in F5 sind die Werte ungültig.
- Gehaltene Schiffe behalten ihre `drift` aus der Physik (ein Fall-Tick vor `hold` ≈ −0,025/Tick → sinkt langsam):
  nach `hold` immer `drift <id> 0 0 0`. Beschwören im selben Tick wie `rotate`/`move` verschiebt das Entity mit.
- **Gehen:** `xdotool keydown w … keyup w`, Bewegung aus demselben Log (Wand: Mitte bei Wandfläche ± 0,3).
- **Server-Werte hinken** der Client-Lage um die Latenz nach (`data get entity Dev Pos` gegen `ship list`); für
  genaue Werte den Client-Log nehmen.
- RCON-`tp Dev ~ ~ ~` ist relativ zum **Weltursprung** → `execute as Dev at Dev run tp @s ~ ~ ~ ~ 90`.
- `rotate`/`move` direkt vor einem `tp` nimmt den Spieler im Volumen mit (Sprung): zwischen Befehlen 1 s warten.
- Aus-/Einloggen: Client-Prozess beenden und neu starten (Skript im Scratchpad mit `--quickPlayMultiplayer`).
- Fallschaden: Lebenspunkte vorher/nachher mit `data get entity Dev Health`; Stürze vom Rand kosten echte Punkte.
