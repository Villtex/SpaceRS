# Graph Report - SpaceRS  (2026-12-08)

## Corpus Check
- 154 files · ~84,938 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2310 nodes · 7602 edges · 100 communities (30 shown, 70 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 225 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `269b1ba6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- CelestialBody.java
- Content.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- Core
- net.minecraft.world.entity.EntityType
- MarsMob.java
- org.jspecify.annotations.Nullable
- net.minecraft.network.protocol.common.custom.CustomPacketPayload
- OxygenGeneratorBlockEntity.java
- net.minecraft.world.item.ItemStack
- GantryBlockEntity.java
- Override
- .get
- SpaceSuitItem.java
- DustStormFx
- Pose
- RigidBody
- BatteryBlock
- Nav
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- GantryRenderer
- GantryRenderer.java
- NavMenu.java
- MarsTerrain
- org.junit.jupiter.api.Test
- RigBlockEntity.java
- Ship
- Colossus
- MarsDensity
- ClientShips.java
- .SpaceRSClient
- net.minecraft.world.level.Level
- com.mojang.serialization.MapCodec
- Kind
- TankSlots.java
- net.minecraft.world.level.WorldGenLevel
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- Approach
- SpaceRS.java
- .axis
- MarsCaves
- .x
- FuelTankBlockEntity
- .toSphere
- ShipSync
- net.minecraft.client.gui.GuiGraphicsExtractor
- TankScreen.java
- io.netty.buffer.ByteBuf
- net.minecraft.world.entity.Entity
- ShipHud
- Shipyard.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- GeneratorBlockEntity.java
- org.junit.jupiter.api.Test
- LowGravity.java
- RigBlockEntity
- mth
- net.minecraft.network.codec.StreamCodec
- SystemRenderer
- ShipRenderer.java
- EnginePayload
- SurveyScreen.java
- Reentry
- SolarPanelBlock
- .temperature
- net.minecraft.world.level.material.Fluid
- ClientShips.java
- .height
- net.minecraft.client.renderer.rendertype.RenderType
- AssistPayload
- HeatShieldPayload.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 153 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 56 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Shipyard` - 39 edges
8. `Pose` - 38 edges
9. `MarsTerrain` - 36 edges
10. `RigBlockEntity` - 35 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (100 total, 70 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (7): RigBlock, CockpitBlock, NavComputerBlockEntity, CoreSummonerBlock, CoreTrophyBlock, DustWebBlock, MagmaAltarBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.13
Nodes (5): Autopilot, CelestialBody, ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.15
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 11 - "LavaTube.java"
Cohesion: 0.08
Nodes (3): OilField, LavaTube, Piece

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.22
Nodes (3): CraterDensity, INSTANCE, Sampler

### Community 18 - "org.jspecify.annotations.Nullable"
Cohesion: 0.08
Nodes (7): OxygenGeneratorBlock, ElectrolyzerBlock, FuelTankBlock, GantryBlock, HeatShieldBlock, JumpDriveBlock, SeleniteBlock

### Community 22 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.08
Nodes (6): OxygenCandleItem, OxygenTankItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, CasingBlock, PortBlock

### Community 23 - "GantryBlockEntity.java"
Cohesion: 0.10
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 24 - "Override"
Cohesion: 0.08
Nodes (4): MarsMob, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 27 - "DustStormFx"
Cohesion: 0.13
Nodes (4): DustStormFx, Devil, Howl, Mars

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.10
Nodes (5): OilSlickBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 39 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (7): Temperature, ApproachTest, TemperatureTest, CratersTest, LavaTubeLayoutTest, LowGravityTest, WindTest

### Community 41 - "RigBlockEntity.java"
Cohesion: 0.07
Nodes (5): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, SealBlock

### Community 45 - "MarsDensity"
Cohesion: 0.19
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 46 - "ClientShips.java"
Cohesion: 0.14
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "com.mojang.serialization.MapCodec"
Cohesion: 0.22
Nodes (3): MagmaChamberFeature, NearTubeFilter, PolarFilter

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 56 - "Approach"
Cohesion: 0.15
Nodes (3): Approach, JumpCost, JumpTest

### Community 62 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 65 - "TankScreen.java"
Cohesion: 0.09
Nodes (5): TankScreen, Tab, TankMenu, Open, Slot

### Community 66 - "io.netty.buffer.ByteBuf"
Cohesion: 0.26
Nodes (3): ShipsPayload, SteerPayload, TransitionPayload

### Community 69 - "Shipyard.java"
Cohesion: 0.12
Nodes (7): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerLevelMixin, SoundEngineMixin, WorldBorderMixin, Shipyard

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 82 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 323 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **70 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Seat`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `Core`, `net.minecraft.world.entity.EntityType`, `MarsMob.java`, `org.jspecify.annotations.Nullable`, `SpaceRSClient.java`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.world.item.ItemStack`, `GantryBlockEntity.java`, `Override`, `SpaceSuitItem.java`, `net.minecraft.world.level.block.Block`, `NavMenu.java`, `RigBlockEntity.java`, `ShieldFx.java`, `com.mojang.serialization.MapCodec`, `TankSlots.java`, `PlayerListMixin.java`, `TankScreen.java`, `net.minecraft.world.entity.Entity`, `ShipHud`, `GeneratorBlockEntity.java`, `.register`, `RigBlockEntity`, `ShipPhysics.java`, `Mars.java`, `net.minecraft.world.level.material.Fluid`, `DustStormFx.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `de.spacers.life.SpaceSuitItem`?**
  _High betweenness centrality (0.118) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.13535353535353536 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `io.netty.buffer.ByteBuf`, `net.minecraft.world.entity.Entity`, `net.minecraft.server.level.ServerLevel`, `Shipyard.java`, `Seat`, `ClientShips.java`, `ShipRenderer.java`, `Reentry`, `net.minecraft.world.phys.Vec3`, `org.spongepowered.asm.mixin.injection.Inject`, `.get`, `ClientShips.java`, `Pose`, `ShipSync`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.05664556962025316 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `LavaTubeLayout` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `LavaTube.java`, `net.minecraft.world.level.WorldGenLevel`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.11008325624421832 - nodes in this community are weakly interconnected._