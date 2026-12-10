# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 161 files · ~89,504 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2423 nodes · 7972 edges · 88 communities (32 shown, 56 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 256 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f4138d8a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- .tick
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- net.minecraft.util.RandomSource
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- net.minecraft.server.level.ServerLevel
- Shard.java
- MarsMob.java
- Moth
- TankSlots.java
- SpaceRS
- OxygenGeneratorBlockEntity.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- Override
- Ship
- net.minecraft.world.item.ItemStack
- net.minecraft.world.entity.EntityType
- Pose
- BatteryBlock
- CockpitBlock
- IrisMixin.java
- net.minecraft.world.level.Level
- net.minecraft.core.Direction
- DustStormFx
- RigidBody
- net.minecraft.resources.Identifier
- MarsTerrain
- BlockItemMixin.java
- net.minecraft.core.BlockPos
- ShieldFx.java
- GantryRenderer.java
- .height
- .jump
- ClientShips.java
- LivelyRenderer
- net.minecraft.world.level.material.Fluid
- ShieldFx
- Kind
- RigBlockEntity.java
- SystemRenderer
- .SpaceRSClient
- net.minecraft.server.level.ServerPlayer
- GantryHologram
- org.joml.Vector3d
- ShipPhysics.java
- .axis
- net.minecraft.world.phys.Vec3
- .extractRenderState
- MultiPlayerGameModeMixin.java
- .toSphere
- Ship
- SpaceRS.java
- TankScreen.java
- CrudeOilBlock.java
- org.spongepowered.asm.mixin.injection.Inject
- Temperature
- Shipyard.java
- .orbit
- SystemRenderer
- net.minecraft.network.chat.Component
- JumpDriveBlockEntity
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.level.block.state.properties.BooleanProperty
- OilSlickBlock.java
- ShipPhysics.java
- Shard.java
- ShipRenderer.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- Reentry
- net.minecraft.world.item.ItemStack
- LavaTubeLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 157 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Shipyard` - 39 edges
8. `Pose` - 38 edges
9. `MarsTerrain` - 36 edges
10. `RigBlockEntity` - 33 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `Content` --references--> `Crawler`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/MarsMob.java

## Import Cycles
- None detected.

## Communities (88 total, 56 thin omitted)

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.12
Nodes (3): Autopilot, ShipPhysics, Body

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.06
Nodes (9): OilField, LavaTube, Piece, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter, ProbeWreckFeature (+1 more)

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.08
Nodes (16): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+8 more)

### Community 18 - "Moth"
Cohesion: 0.12
Nodes (3): TankMenu, Open, Slot

### Community 20 - "SpaceRS"
Cohesion: 0.11
Nodes (9): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+1 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (5): ApproachTest, JumpTest, CratersTest, LavaTubeLayoutTest, MarsCavesTest

### Community 23 - "org.joml.Vector3d"
Cohesion: 0.14
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 24 - "Override"
Cohesion: 0.05
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 32 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (10): ElectrolyzerBlock, SolarPanelBlock, BlockEntity, GantryRailBlock, HeatShieldBlock, Emitter, JumpDriveBlock, NavComputerBlock (+2 more)

### Community 34 - "DustStormFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "net.minecraft.resources.Identifier"
Cohesion: 0.12
Nodes (3): NavComputerBlockEntity, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (7): GeneratorBlock, RigBlock, Multiblock, PortBlock, FuelTankBlock, DustWebBlock, MagmaAltarBlock

### Community 42 - "ShieldFx.java"
Cohesion: 0.11
Nodes (3): Moth, LightGoal, RestGoal

### Community 43 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 46 - "ClientShips.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 47 - "LivelyRenderer"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 51 - "RigBlockEntity.java"
Cohesion: 0.07
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 56 - "org.joml.Vector3d"
Cohesion: 0.17
Nodes (4): Approach, CelestialBody, Engine, Space

### Community 62 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 67 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (4): EntityMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (4): ContainerOpenersCounterMixin, PlayerListMixin, PlayerMixin, SoundEngineMixin

### Community 77 - "net.minecraft.world.level.block.state.properties.BooleanProperty"
Cohesion: 0.11
Nodes (3): OxygenGeneratorBlock, CasingBlock, SeleniteBlock

### Community 82 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.14
Nodes (3): SurveyScreen, GantryStartPayload, HeatShieldPayload

### Community 85 - "Reentry"
Cohesion: 0.11
Nodes (3): Reentry, Ship, Move

## Knowledge Gaps
- **22 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+17 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 328 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **56 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `net.minecraft.world.entity.EntityType` to `GantryBlockEntity`, `DustParticles.java`, `SpaceRSClient.java`, `net.minecraft.util.RandomSource`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `net.minecraft.server.level.ServerLevel`, `MarsMob.java`, `Moth`, `TankSlots.java`, `SpaceRS`, `Override`, `net.minecraft.world.item.ItemStack`, `net.minecraft.world.level.Level`, `net.minecraft.resources.Identifier`, `net.minecraft.core.BlockPos`, `ShieldFx.java`, `GantryRenderer.java`, `net.minecraft.world.level.material.Fluid`, `RigBlockEntity.java`, `ShipPhysics.java`, `SpaceRS.java`, `CrudeOilBlock.java`, `SystemRenderer`, `OilSlickBlock.java`, `ShipPhysics.java`, `Shard.java`, `net.minecraft.world.item.ItemStack`, `ShieldFx.java`?**
  _High betweenness centrality (0.103) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _22 weakly-connected nodes found - possible missing edges._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.07111501316944688 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `GantryBlockEntity`, `net.minecraft.util.RandomSource`, `org.junit.jupiter.api.Test`, `ShieldFx.java`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.12070874861572536 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Reentry` to `net.minecraft.server.level.ServerLevel`, `org.spongepowered.asm.mixin.injection.Inject`, `Seat`, `Shipyard.java`, `BlockItemMixin.java`, `net.minecraft.core.BlockPos`, `.jump`, `ClientShips.java`, `ShipRenderer.java`, `SpaceRS`, `org.joml.Vector3d`, `Ship`, `Pose`, `Ship`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06298076923076923 - nodes in this community are weakly interconnected._