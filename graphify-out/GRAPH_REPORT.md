# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 164 files · ~94,649 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2534 nodes · 8301 edges · 109 communities (33 shown, 76 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 275 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `171eeb67`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- PhobosTerrain
- Worm
- Worm
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- Core
- net.minecraft.world.entity.LivingEntity
- PhobosMob.java
- SpaceRSClient.java
- net.minecraft.network.codec.StreamCodec
- Shipyard.java
- org.junit.jupiter.api.Test
- ElectrolyzerBlockEntity
- Override
- .get
- SpaceSuitItem.java
- Content.java
- Pose
- Worm
- net.minecraft.resources.Identifier
- Nav
- net.minecraft.world.level.block.Block
- CableBlock.java
- ShieldFx
- GantryRenderer.java
- GeneratorBlockEntity.java
- MarsTerrain
- net.minecraft.server.level.ServerPlayer
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.level.storage.ValueInput
- Override
- Ship
- Colossus
- MarsDensity
- MarsDensity
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- HeatShieldBlockEntity
- Kind
- HeatShieldBlock
- net.minecraft.world.entity.EntityType
- GeneratorBlock
- OxygenGeneratorBlockEntity
- PumpjackBlockEntity
- com.mojang.serialization.MapCodec
- RigBlockEntity
- TankMenu
- EngineSound.java
- MagmaAltarBlock
- BlockItemMixin.java
- .tick
- .jump
- .height
- .height
- MultiPlayerGameModeMixin.java
- Air.java
- Shipyard.java
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.WorldGenLevel
- MarsCaves
- LavaTubeLayoutTest.java
- .register
- RefineryBlockEntity
- MarsCavesTest.java
- .tick
- net.minecraft.util.RandomSource
- Shard
- net.neoforged.neoforge.network.handling.IPayloadContext
- ShipRenderer
- EngineSound.java
- ClientShips.java
- Ship
- net.minecraft.world.item.Item
- Seat
- PumpjackBlockEntity
- net.minecraft.world.level.material.Fluid
- net.minecraft.core.BlockPos
- net.minecraft.world.damagesource.DamageSource
- GantryPreviewPayload
- SeismicBlockEntity
- Seat
- BatteryBlockEntity
- MarsCaves
- .height
- EnvironmentAttributeSystemMixin.java
- MultiPlayerGameModeMixin.java
- Space

## God Nodes (most connected - your core abstractions)
1. `Content` - 159 edges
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
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (109 total, 76 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, GantryBlock, JumpDriveBlock, SeleniteBlock

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.15
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 11 - "LavaTube.java"
Cohesion: 0.12
Nodes (3): OilField, FreighterWreck, LavaTube

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.09
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (9): CraterDensity, INSTANCE, Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION (+1 more)

### Community 17 - "PhobosMob.java"
Cohesion: 0.04
Nodes (6): DungeonMob, MarsMob, PhobosMob, Entity, JumpDriveBlockEntity, Entity

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.20
Nodes (7): SurveyPayload, AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (9): Temperature, Thrust, ApproachTest, TemperatureTest, ThrustTest, CratersTest, FreighterWreckLayoutTest, LavaTubeLayoutTest (+1 more)

### Community 23 - "ElectrolyzerBlockEntity"
Cohesion: 0.16
Nodes (3): FluidStacksResourceHandler, ElectrolyzerBlockEntity, FluidStacksResourceHandler

### Community 24 - "Override"
Cohesion: 0.09
Nodes (3): Drifter, Newt, Weaver

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (7): OilSlickBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 34 - "ShieldFx"
Cohesion: 0.16
Nodes (5): ShieldFx, Draw, Shade, Surface, Approach

### Community 37 - "GeneratorBlockEntity.java"
Cohesion: 0.08
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 40 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (5): GeneratorBlock, RigBlock, CasingBlock, HeatShieldBlock, CoreSummonerBlock

### Community 41 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "Ship"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 46 - "MarsDensity"
Cohesion: 0.20
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 47 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 58 - "TankMenu"
Cohesion: 0.22
Nodes (3): TankMenu, Open, Slot

### Community 62 - ".tick"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 67 - "MultiPlayerGameModeMixin.java"
Cohesion: 0.13
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, PlayerMixin, ServerGamePacketListenerImplMixin

### Community 69 - "Shipyard.java"
Cohesion: 0.27
Nodes (3): LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

### Community 70 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.15
Nodes (3): EntityMixin, ServerLevelMixin, ServerPlayerGameModeMixin

### Community 82 - "ShipRenderer"
Cohesion: 0.16
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 85 - "Ship"
Cohesion: 0.14
Nodes (3): Ship, ShipyardData, Move

### Community 92 - "net.minecraft.core.BlockPos"
Cohesion: 0.09
Nodes (3): Multiblock, DustWebBlock, MagmaAltarBlock

### Community 94 - "GantryPreviewPayload"
Cohesion: 0.27
Nodes (3): GantryHologram, Holo, GantryPreviewPayload

## Knowledge Gaps
- **39 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+34 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 358 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **76 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `DustParticles.java`, `Worm`, `Worm`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `Core`, `PhobosMob.java`, `SpaceRSClient.java`, `net.minecraft.network.codec.StreamCodec`, `Override`, `SpaceSuitItem.java`, `Worm`, `net.minecraft.world.level.block.Block`, `GeneratorBlockEntity.java`, `Override`, `Ship`, `ShipPhysics.java`, `HeatShieldBlockEntity`, `PumpjackBlockEntity`, `com.mojang.serialization.MapCodec`, `TankMenu`, `EngineSound.java`, `BlockItemMixin.java`, `SeismicBlockEntity`, `.height`, `Air.java`, `MarsCaves`, `.register`, `net.minecraft.util.RandomSource`, `net.minecraft.world.item.Item`, `net.minecraft.core.BlockPos`, `net.minecraft.world.damagesource.DamageSource`, `ShieldFx.java`, `.suit`?**
  _High betweenness centrality (0.104) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _39 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.06955736224028906 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.world.level.block.Block`, `MarsCaves`, `net.minecraft.world.level.block.state.BlockState`, `Override`, `PhobosMob.java`, `Content.java`, `ShieldFx.java`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.14509246088193456 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `Seat`, `ShipPhysics.java`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06393442622950819 - nodes in this community are weakly interconnected._