# Auftrag: Fabric F2a – Naht, Ereignisse, Netzwerk

Für: Sonnet, Aufwand hoch (viele zusammenhängende Dateien, aber jede Änderung ist vorgegeben), neue Session.
Erstellt: 25.12.2026 von Opus.

## Ziel
Der gemeinsame Code kennt NeoForges Ereignisse, Netzwerk, Konfiguration und Anhänge nicht mehr. Auf NeoForge ändert sich
im Spiel nichts, alte Spielstände laden wie bisher. `Content.java` bleibt bis auf den Anhang `TANKS` für F2b liegen.

## Branch
`claude/fabric-modloader-port-plan-8akaeg`, nicht `main` (`docs/FABRIC.md` Abschnitt 4). Start:
`git fetch origin && git switch claude/fabric-modloader-port-plan-8akaeg && git pull && git merge origin/main`.
**F3 kann gleichzeitig in einer anderen Session laufen.** Vor jedem Push `git pull` (merge, nie Force), und **nur
Stände pushen, bei denen NeoForge-Build und GameTests grün sind**: Die andere Session bekommt sie sofort. Tabu, weil F3 sie
umbaut: alle Dateien mit `net.neoforged.neoforge.transfer`, `capabilities` oder `fluids.FluidStack`. Ausnahme: in
`GantryBlockEntity` nur die zwei `PacketDistributor`-Zeilen ändern, in `OxygenGeneratorBlockEntity` nur `Tags`, in
`ShipPhysics` nur die eine `PacketDistributor`-Zeile.

## Zuerst lesen
- `docs/FABRIC.md` Abschnitte 4 und 5, Skill `fabric-port-263` (Zuordnung, Fallen), `server-tests-263` (GameTests)
- Jede unbekannte Signatur mit `api-263-lookup` prüfen, nie raten
- Code: `neoforge/SpaceRSNeoForge.java` (alle Anmeldungen), `life/Air.java`, `life/TankSlots.java`, `ship/ShipSync.java`

## Grundsatz
NeoForge-Verhalten **nicht verändern**. Was in Spielständen steht (Anhang `spacers:tanks`, `getPersistentData()`,
Tickets des `TicketController`), bleibt auf NeoForge genau so gespeichert; es wandert nur hinter die Naht.

## Schritte
1. **Naht** `de.spacers.platform.Platform` (Interface, kein `ServiceLoader`):
   - `static Platform get()` und `static void set(Platform p)`; `get()` vor `set` wirft `IllegalStateException`.
   - `CompoundTag savedData(ServerPlayer p)`, `TankSlots tanks(Player p)`, `void syncTanks(ServerPlayer p)`,
     `void forceChunk(ServerLevel level, BlockPos owner, int cx, int cz, boolean add)`, `double reentryDamage()`,
     `ServerPlayer fakePlayer(ServerLevel level)` (nur für `ServerTests`).
   - `neoforge/NeoPlatform`: bisheriges Verhalten, in derselben Reihenfolge: `getPersistentData()`, `getData`/`syncData`,
     `TicketController` (Id `spacers:shipyard`, letzter Parameter `true` wie bisher), `ModConfigSpec` aus `Reentry` samt
     Kommentar, Name und Grenzen (nicht geladen → 1), `FakePlayerFactory.getMinecraft`.
   - `Platform.set(new NeoPlatform())` ist die **erste Zeile** im Konstruktor von `SpaceRSNeoForge`.
2. **Anhang `TANKS`**: Registrierung aus `Content` nach `NeoPlatform` (eigenes `DeferredRegister`, Id `tanks`,
   `copyOnDeath`, `sync` wie bisher). `TankSlots`: `holder` wird `@Nullable Player`, der `SERIALIZER` zieht nach
   `neoforge/`, Schlüssel `"items"` und Codec bleiben. `of(player)` ruft `Platform.get().tanks(player)`, `setChanged()`
   ruft `syncTanks`. `onDrops` wird `static List<ItemEntity> takeDrops(ServerPlayer p)` (leer bei keepInventory); der
   NeoForge-Zuhörer hängt die Liste an `e.getDrops()`.
3. **`de.spacers.platform.Hooks`**: eine gemeinsame Stelle, die beide Loader aufrufen.
   - `levelTick(ServerLevel)`, genau in dieser Reihenfolge: `ShipSync`, `VenusVolcanoes`, `IoVolcanoes`,
     `VenusMob.tickJellies`, `VenusMob.tickBrood`, `JupiterMob`, `EuropaMob`, `IoMob`, `TitanMob`, `UranusMob`,
     `HarbourLight`, `GanymedeMob`, `RingMob`. Alle diese Methoden nehmen jetzt `ServerLevel` statt `LevelTickEvent.Post`;
     die `instanceof ServerLevel`-Prüfung macht der Zuhörer.
   - `Breath`: Klasse mit `final LivingEntity entity`, `boolean canBreathe`, `int airLoss`. `breathe(Breath)` ruft `Air`,
     `Heat`, `Jupiter`, `Uranus`, `Titan` in dieser Reihenfolge. Zuhörer: aus `LivingBreatheEvent` füllen
     (`canBreathe()`, `getConsumeAirAmount()`), danach beide Werte zurückschreiben.
   - `breakBlock(ServerLevel, BlockPos, BlockState, Player)` → `MercuryMob.Eater.onBreak`, `CallistoMob.onBreak`.
   - `payloads(Payloads sink)`: Interface mit `toClient(type, codec)` und `toServer(type, codec, BiConsumer<T, Player>)`;
     alle 9 + 5 Pakete aus `SpaceRSNeoForge`. Die fünf Server-Handler nehmen `(payload, Player)` statt `IPayloadContext`.
4. **Weitere Ereignis-Methoden** mit einfachen Parametern:
   - `Air.onDrown(LivingEntity living, float damage)` → `boolean` (übernommen). Zuhörer prüft `isDrowning()`, setzt bei
     `true` Schaden und Blasen auf 0.
   - `LowGravity.onJoin(Entity, Level)`; `CockpitBlock.onChunkLoad(LevelChunk)`, `isNewChunk()` prüft der Zuhörer
     (`ServerTests` Zeile 546 anpassen).
   - `Mars.pourWater(Player, Level, InteractionHand)` → `InteractionResult` (`PASS` oder `SUCCESS`). Zuhörer: nur bei
     `SUCCESS` abbrechen und das Ergebnis setzen.
   - `Weightless.tick(ServerPlayer)` und `Europa.thinIce(ServerPlayer)`: aufgerufen aus dem vorhandenen `PlayerMixin`,
     `@Inject(method = "tick", at = @At("TAIL"))`, wenn `this` ein `ServerPlayer` ist. Die NeoForge-Zuhörer entfallen.
5. **Senden**: `PacketDistributor` im gemeinsamen Code durch `de.spacers.platform.Net` ersetzen, reines Vanilla:
   `send(ServerPlayer, payload)` = `player.connection.send(new ClientboundCustomPayloadPacket(payload))`;
   `sendAll(ServerLevel, payload)` = `getPlayerList().broadcastAll(packet, level.dimension())`.
   `client/` bleibt, wie es ist (F5).
6. **Nur Vanilla**: `SavedDataType` in `ShipyardData` und `HarbourLight` mit viertem Parameter `null` (NeoForges kurzer
   Konstruktor tut dasselbe); `BlueprintItem` Zeile 67 `getSoundType()` ohne Argumente; `Tags.BlockItems.GLASS_PANES`
   durch eigene Konstante `TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", "glass_panes"))`.
7. **Fabric-Seite** in `fabric/src/main/java/de/spacers/fabric/`: `FabricPlatform` und die Anmeldungen in
   `SpaceRSFabric`, soweit der Skill ein Gegenstück nennt: Pakete, Befehle, Datapack-Registry (`registerSynced`),
   `END_LEVEL_TICK`, `JOIN` (erst `onLogin`, dann `onJoin`), `LEAVE`, `AFTER_RESPAWN`, Dimensionswechsel, `LOAD` der Welt
   (`Space.border`), `CHUNK_LOAD`, `ENTITY_LOAD`, Blockabbau, `UseItemCallback`. Anhänge über `AttachmentRegistry`,
   Tickets über einen eigenen `TicketType`, Konfiguration als `config/spacers.properties` (fehlt sie: mit Kommentar
   anlegen; ungültig oder außerhalb 0–10: Warnung ins Log und 1).
   Atmen, Ertrinken und Beute beim Tod: nur `// F4` an der Stelle, kein Mixin.

## Nicht anfassen
- `Content.java` außer `TANKS`; `client/` außer nötigen Aufrufanpassungen; `PartEntity`; alles aus „Tabu“ oben.
- Keine neue Abhängigkeit, nichts aus NeoForge kopieren.
- Unklares als Frage in `docs/TODO.md`, Anmerkungen nach `docs/NOTIZEN.md`, Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` grün (237 JUnit-Tests, Stand F3).
- `./gradlew runGameTestServer`: „All 58 required tests passed“ (dauert unter 2 min).
- `python3 tools/mixin_check.py`: 52 Stellen, nur `SoundEngineMixin` fehlt.
- `grep -rlE '^import net\.neoforged' src/main/java/de/spacers | grep -vE '/(client|neoforge|compat)/'` nennt nur noch
  `Content`, `ServerTests`, `MothTests`, `world/Titan` (Methan) sowie Dateien mit Transfer, Capabilities oder `PartEntity`.
- **Alter Spielstand:** vor Schritt 1 mit dem Testserver eine Welt anlegen, ein Schiff bauen
  (`/spacers ship assemble`), stoppen, `run/server/world` kopieren. Danach mit dem neuen Stand starten: Schiff da, keine
  Fehler im Log (`server-tests-263`).
- Fabric: Befehl aus dem Skill („Stand messen“). In `de/spacers/fabric/` und `de/spacers/platform/` darf kein Fehler
  liegen, der nicht von einer noch nicht umgebauten Klasse kommt. Neue Fehlerzahl notieren (vorher 1210 in 99 Dateien).
- Status in `docs/FABRIC.md` bei F2a, neue Erkenntnisse in den Skill `fabric-port-263`, `graphify update .`.

## Commit
`Fabric F2a: Naht, Ereignisse und Netzwerk ohne NeoForge im gemeinsamen Code`; auf den Branch oben pushen. Ist NeoForge
komplett grün: `git fetch origin`, `origin/main` hineinführen, dann `git push origin HEAD:main`.
