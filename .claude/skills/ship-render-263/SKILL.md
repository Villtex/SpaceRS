---
name: ship-render-263
description: "Schiffe darstellen, synchronisieren, anklicken: ShipsPayload, Werft-Chunks an Clients, Schiffs-Mesh/Renderer, Klicks auf Schiffsblöcke."
---

# Schiffe darstellen und übertragen (Stand Teil 2)

Entities auf Schiffen (Kollision, Mitfahren): Skill `ship-riding`.

## Wo was liegt

| Datei | Inhalt |
|---|---|
| `ship/ShipsPayload` | alle Schiffe der Dimension (Codec von `Ship`), Server → Client |
| `ship/ShipSync` | je Server-Tick: `tickSpin`, Payload bei Änderung (`ShipyardData.changed`), Werft-Chunks je Spieler nachführen; `onJoin` bei Login/Dimensionswechsel/Respawn |
| `mixin/ChunkMapMixin` | `isChunkTracked` für Werft-Chunks = „von `ShipSync` geschickt“ → Block-Updates, Block-Events, BE-Daten erreichen die Spieler nahe am Schiff |
| `mixin/ClientChunkCacheMixin` | Werft-Chunks in eigener Map statt im Ring um die Sichtmitte (`replaceWithPacketData`, `getChunk`, `drop`) |
| `mixin/LevelExtractorMixin` | `setSectionDirty(IIIZ)` in der Werft → `ClientShips.markDirty` statt Vanilla-Abschnitt |
| `client/ClientShips` | Schiffe des Client-Levels, Lage der letzten zwei Ticks (`pose(partialTick)`), `dirty` |
| `client/ShipRenderer` | Mesh bauen, je Frame Quads + Block-Entities in Schiffslage abgeben |

Werft-Bereich: `Shipyard.isYardChunk(cx, cz)` (x ab Werft − 1 Platz, z ± 8 Chunks).

## Server: Chunks an Spieler nahe am Schiff

- Vanilla schickt nur Chunks im `ChunkTrackingView` um den Spieler. Selbst schicken:
  `player.connection.chunkSender.markChunkPendingToSend(levelChunk)` (Chunk aus `level.getChunkSource().getChunkNow`),
  abmelden `chunkSender.dropChunk(player, chunkPos)` (schickt `ClientboundForgetLevelChunkPacket`).
- Ohne den `isChunkTracked`-Mixin kämen Block-Änderungen nicht an (`ChunkMap.getPlayers(pos, false)` fragt ihn).
- Gesendet und geladen werden `Ship.minChunk()..maxChunk()` (Ausdehnung ± 1 Block): reicht das Schiff bis an eine
  Chunk-Grenze, braucht der Client den Nachbar-Chunk für Licht und Flächen-Culling, sonst sind die Außenflächen dort
  schwarz (Licht 0).
- Reichweite: Server-Sichtweite · 16 + Schiffsradius um die Lage. Pro Spieler `WeakHashMap<ServerPlayer, LongSet>`.
- Werft-Chunks sind forceloaded (Teil 1), also sofort sendbar. Der Sender schickt nach Nähe zum Spieler sortiert:
  Werft-Chunks kommen bei vielen offenen Chunks zuletzt.

## Client: Chunks ablegen

- `ClientChunkCache.Storage` nimmt nur Chunks im Radius um die Sichtmitte („Ignoring chunk since it's not in the view
  range“). Der Mixin legt Werft-Chunks in eine `ConcurrentHashMap<Long, LevelChunk>`, ruft `level.onChunkLoaded`;
  `drop` ruft `level.unload(chunk)`. Licht kommt mit dem Paket und läuft über `getChunk` → Mixin.
- Vanilla zeichnet sie nie (nicht im `ViewArea`), `ClientLevel.getBlockState/getBlockEntity` funktionieren normal.
- `getChunk`-Ziel braucht die volle Signatur:
  `getChunk(IILnet/minecraft/world/level/chunk/status/ChunkStatus;Z)Lnet/minecraft/world/level/chunk/LevelChunk;`.

## Renderer (Submit-Pipeline, Sodium-neutral)

- Mesh: `new ModelBlockRenderer(ao, cull=true, mc.getBlockColors()).tesselateBlock(output, x, y, z, clientLevel,
  yardPos, state, mc.getModelManager().getBlockStateModelSet().get(state), state.getSeed(pos))` – mit dem Client-Level
  als `BlockAndTintGetter` gibt es Flächen-Culling, AO, Licht und Biomfarben aus der Werft. `output` bekommt
  `(x, y, z, BakedQuad, QuadInstance)`; die `QuadInstance` wird wiederverwendet → kopieren (4 Farben, 4 Licht, Overlay).
  Ebene `quad.materialInfo().layer()`, Blätter ggf. `ModelBlockRenderer.forceOpaque(cutoutLeaves, state)` → SOLID.
  Nur `RenderShape.MODEL` tesselieren (Kisten sind `INVISIBLE`, zeichnet ihr BE-Renderer).
- Flüssigkeiten (`LiquidBlock` ist `INVISIBLE`, auch Wasser in Blöcken mit `waterlogged`): `new FluidRenderer(mc.getModelManager()
  .getFluidStateModelSet()).tesselate(level, pos, layer -> vc, state, fluidState)` schreibt Ecken über
  `addVertex(x,y,z,color,u,v,overlay,light,nx,ny,nz)` **relativ zum Abschnitt** (`pos & 15`) → eigener `VertexConsumer`
  (`ShipRenderer.LiquidCapture`), Versatz `(pos & ~15) − anker − 0.5`; abspielen mit `addVertex(pose,…).setColor.setUv
  .setOverlay.setLight.setNormal(pose,0,1,0)` in `translucentMovingBlock`.
- Selbst zielende Items (Eimer usw.) zielen mit `Item.getPlayerPOVHitResult`, nicht mit dem Fadenkreuz: `ItemMixin`
  wirft denselben Strahl durch die Schiffe (wie `ClientShips.pick`).
- Zeichnen: `ExtractLevelRenderStateEvent` (Mesh bauen, BE-States, Lage) → `SubmitCustomGeometryEvent`:
  PoseStack kamerarelativ, `translate(lage − kamera)`, `ps.rotate(new Quaternionf(pose.rot()))` (= `Pose.toWorld`; `PoseStack.mulPose` nimmt in 26.3 nur `Matrix4fc`/`Transformation`), dann je
  Ebene `collector.submitCustomGeometry(ps, RenderTypes.solid/cutout/translucentMovingBlock(), (pose, vc) -> …)`, je Quad
  `at.pose().set(pose.pose()).translate(x, y, z); vc.putBakedQuad(at, quad, instance)`.
- Block-Entities: `dispatcher = mc.levelRenderer.blockEntityRenderDispatcher()`; `tryExtractRenderState(be, pt, null,
  renderer.shouldRenderOffScreen())` prüft den Abstand zur Kamera → vorher `dispatcher.prepare(kamera in Werft-Koordinaten)`,
  danach `prepare(kamera)`. Im Submit `translate(blockPos − anker − 0.5)` in Schiffslage, `dispatcher.submit(state, ps,
  collector, levelState.cameraRenderState)`.
- Licht (17i): Quads tragen das Werftlicht; je Tick `LightCoordsUtil.getLightCoords(level, weltpos)` je Block
  (`Mesh.blocks`/`worldLight`), beim Abspielen `lit(werft, welt)`: untere 16 Bit (Block) max, obere (Himmel) min, in
  eine wiederverwendete `QuadInstance`; BE-States: `state.lightCoords` nach `tryExtractRenderState` genauso.
- Abbau-Riss (17i): Vanilla (`LevelExtractor.extractBlockDestroyAnimation`) nimmt `ClientLevel.destructionProgress()`
  nur bis 32 Blöcke um die Kamera (an der Werft-Position gemessen). Selbst sammeln und wie
  `LevelRenderer.submitBlockDestroyAnimation` zeichnen: `model.collectParts(BlockAndTintGetter.EMPTY, BlockPos.ZERO,
  state, random(seed), parts)`, `collector.submitBreakingBlockModel(ps, parts, progress, model.hasMaterialFlag(EMPTY,
  ZERO, state, BakedQuad.FLAG_TRANSLUCENT))`. Server: `ServerLevel.destroyBlockProgress` misst ebenso an der Werft →
  `ServerLevelMixin`.
- Messung (Floß 30×30, 2.700 Quads, llvmpipe): Mesh 3–6 ms (einmalig je Änderung), je Bild ≈ 0,3 ms Quads + 0,04 ms
  Extract.

## Prüfen

Szene wie in `ship-shipyard` (Floß bei y −50 in der Flachwelt, `assemble`, `move`, `rotate`, `spin`), Client per
`headless-client` (Server-Whitelist aus: `whitelist off`), Spieler `gamemode spectator Dev`, `tp Dev 104.5 -32 78 0 35`.
Blockänderung: `setblock <werft-pos> …` → Mesh wird neu gebaut. Weg und zurück: `tp Dev 3000 -40 3000`, zurück.

## Klicks auf Schiffe (Stand Teil 3)

Grundsatz: Treffer bleiben in **Werft-Koordinaten** (`BlockHitResult` mit Werft-Position). Dann laufen Abbauen,
Setzen, Benutzen, Block-Auswahl und alle Pakete unverändert; nur Stellen mit Weltabständen/-positionen werden per
Mixin umgerechnet. Umrechnung: `Ship.toWorld/toYard(pose, Vec3)`, Server `Shipyard.shipAt/toWorld/toYard(level, …)`,
Client `ClientShips.at/toWorld/poseAt`. Zwischen zwei Ticks: Position linear, Drehung `slerp` (`Entry.pose(partialTick)`).

| Stelle | Mixin/Event | Warum |
|---|---|---|
| Blickstrahl | `MinecraftMixin` → `ClientShips.pick` (TAIL von `Minecraft.pick(F)V`) | `level.clip` von Auge/Ziel in Werft-Koordinaten je Schiff, näherer Treffer ersetzt `mc.hitResult` |
| Umrandung | `ExtractBlockOutlineRenderStateEvent.addCustomRenderer` (`ShipRenderer.outline`) | Renderer gibt `true` zurück = keine Vanilla-Umrandung in der Werft |
| Reichweite, `stillValid` | `PlayerMixin` (`isWithinBlockInteractionRange`, nur `ServerLevel`) | einzige Server-Prüfung für Klicks, Abbauen, Block-Auswahl und Menüs (`Container.stillValidBlockEntity`, `AbstractContainerMenu.stillValid`) |
| Sounds/Level-Events senden | `PlayerListMixin` (`broadcast`) | Abstand zu den Spielern ab Weltposition |
| Sounds abspielen | `ClientLevelMixin` (privates `playSound(DDD…J)`), `SoundEngineMixin` | sonst Verzögerung `Abstand/40` s und Ton 27 Mio. Blöcke weit weg |
| Partikel | `ClientLevelMixin` (`doAddParticle`), `ParticleMixin` (TAIL `<init>(ClientLevel,DDD)`) | `doAddParticle` verwirft Partikel > 32 Blöcke von der Kamera (an der Werft-Position gemessen!) → vorher umleiten; `ParticleMixin` für direkt erzeugte (Abbau-Partikel, Risse) |
| Fackelflammen, Rauch, Tropfen | `ClientShips.animate` (je Client-Tick) | Vanilla ruft `level.animateTick` nur um den Spieler: pro Schiff in Reichweite mit der Spielerposition in Werft-Koordinaten aufrufen |
| Drops, XP | `ServerLevelMixin` (`addFreshEntity`) | Entity an die Weltposition |
| Partikel-Geschwindigkeit | `ClientLevelMixin` (`doAddParticle`) | mit `pose.rot()` drehen (Rauch, Flammen); direkt erzeugte Partikel (Blockstücke) nicht |
| Riss an andere Spieler | `ServerLevelMixin` (`destroyBlockProgress`) | Abstand ab Weltposition |
| Kistendeckel | `ContainerOpenersCounterMixin` | `recheckOpeners` sucht Spieler um die Werft-Position, zählt 0 → Deckel klemmt |
| Ausrichtung beim Setzen | `ServerPlayerGameModeMixin`, `MultiPlayerGameModeMixin` (`useItemOn`) | `yRot − Schiffsgierwinkel` während des Aufrufs, danach zurück |

26.3-Fallen (javap-geprüft):
- NeoForge verlegt den Körper von `SoundEngine.play` nach `playWithoutEvent` (`play` feuert nur das Event): Mixins
  auf `playWithoutEvent`; einziger `Vec3`-Local ist die Position (`@ModifyVariable(at = STORE, ordinal = 0)`).
- `LocalPlayer.raycastHitResult` → `Entity.pick` für Blöcke; nur `Minecraft.pick` setzt `hitResult`.
- `@ModifyVariable`-Handler bekommen nach der Variable die Parameter der Zielmethode (`(AABB box, Level, BlockPos)`).

Prüfen: Szene wie oben, Spieler auf Barriere **unter** dem Deck oder neben dem Floß (Barriere auf Deckhöhe gewinnt
den Blickstrahl bei gleichem Abstand). Server-Stand lesen: `execute unless block <werft-pos> minecraft:oak_planks run
say …` (Ausgabe im Server-Log). Zweiter Spieler: Skill `headless-client`.

