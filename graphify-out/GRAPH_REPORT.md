# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 166 files · ~94,914 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2542 nodes · 8314 edges · 98 communities (29 shown, 69 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 275 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `067ab2f2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.Level
- GantryBlockEntity
- ShipPhysics
- Grain
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- Core
- LowGravity.java
- .SpaceRS
- TankSlots.java
- SpaceRS.java
- Shipyard.java
- org.junit.jupiter.api.Test
- Writer
- Override
- .register
- SpaceSuitItem.java
- Content.java
- .toWorld
- Ship
- net.minecraft.resources.Identifier
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.world.level.block.Block
- CableBlock
- ShieldFx
- RigidBody
- TankScreen.java
- MarsTerrain
- net.minecraft.server.level.ServerPlayer
- net.minecraft.core.BlockPos
- Art
- Override
- LivelyRenderer.java
- Colossus
- JumpCost
- GeneratorBlockEntity
- .SpaceRSClient
- net.minecraft.world.level.block.entity.BlockEntity
- Kind
- Reentry
- SystemRenderer
- .of
- OxygenGeneratorBlockEntity
- MothTests.java
- Roller
- .postProcess
- com.geckolib.animation.RawAnimation
- EngineSound
- net.minecraft.world.entity.LivingEntity
- BlockItemMixin.java
- .toSphere
- net.minecraft.server.level.ServerLevel
- TankScreen
- .height
- org.spongepowered.asm.mixin.injection.Inject
- Air
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.client.gui.GuiGraphicsExtractor
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- net.minecraft.world.level.material.Fluid
- net.minecraft.world.level.storage.ValueInput
- PlayerListMixin.java
- Leaper
- .axis
- Shard.java
- LightGoal
- ShipRenderer.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- ClientShips.java
- ShipyardData
- Temperature
- net.minecraft.world.item.ItemStack
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .temperature
- org.jspecify.annotations.Nullable
- ShieldFx.java
- Seat
- MarsCaves
- .height

## God Nodes (most connected - your core abstractions)
1. `Content` - 158 edges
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
- `Leaper` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/PhobosMob.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Roller`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/PhobosMob.java
- `Content` --references--> `Hopper`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/PhobosMob.java
- `MothRenderer` --references--> `Moth`  [EXTRACTED]
  src/main/java/de/spacers/client/MothRenderer.java → src/main/java/de/spacers/mob/PhobosMob.java

## Import Cycles
- None detected.

## Communities (98 total, 69 thin omitted)

### Community 1 - "net.minecraft.world.level.Level"
Cohesion: 0.07
Nodes (7): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock

### Community 4 - "Grain"
Cohesion: 0.07
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+1 more)

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.07
Nodes (7): OilField, FreighterWreck, LavaTube, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.16
Nodes (7): LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

### Community 14 - "CraterDensity.java"
Cohesion: 0.09
Nodes (15): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+7 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 21 - "Shipyard.java"
Cohesion: 0.18
Nodes (3): PlayerMixin, ServerLevelMixin, Shipyard

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (10): Nav, LeapTest, ApproachTest, JumpTest, NavTest, FreighterWreckLayoutTest, LavaTubeLayoutTest, LowGravityTest (+2 more)

### Community 23 - "Writer"
Cohesion: 0.20
Nodes (4): Writer, Fill, Room, Tube

### Community 24 - "Override"
Cohesion: 0.08
Nodes (5): MarsMob, Crawler, Drifter, Newt, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Ship"
Cohesion: 0.20
Nodes (3): Pose, Ship, Move

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (12): OilSlickBlock, CasingBlock, CockpitBlock, Entity, GantryRailBlock, HeatShieldBlock, Emitter, NavComputerBlock (+4 more)

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "TankScreen.java"
Cohesion: 0.08
Nodes (5): TankMenu, Open, Slot, NavMenu, ContainerData

### Community 40 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (7): RigBlock, SolarPanelBlock, BlockEntity, JumpDriveBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 47 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.06
Nodes (3): BatteryBlockEntity, HeatShieldBlockEntity, SealBlock

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 62 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.12
Nodes (6): Approach, Autopilot, CelestialBody, Body, Engine, Space

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.12
Nodes (5): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

### Community 75 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.05
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips.java"
Cohesion: 0.14
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 92 - "org.jspecify.annotations.Nullable"
Cohesion: 0.12
Nodes (3): ElectrolyzerBlockEntity, FluidStacksResourceHandler, Multiblock

## Knowledge Gaps
- **39 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+34 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 359 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **69 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.Level`, `GantryBlockEntity`, `Grain`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `Core`, `PhobosMob.java`, `.SpaceRS`, `TankSlots.java`, `SpaceRS.java`, `Override`, `SpaceSuitItem.java`, `net.minecraft.resources.Identifier`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.level.block.Block`, `TankScreen.java`, `Override`, `LivelyRenderer.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `MothTests.java`, `Roller`, `net.minecraft.world.entity.LivingEntity`, `BlockItemMixin.java`, `SpaceRSClient.java`, `net.minecraft.world.level.material.Fluid`, `Shard.java`, `net.minecraft.world.item.ItemStack`, `org.jspecify.annotations.Nullable`, `ShieldFx.java`?**
  _High betweenness centrality (0.124) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _39 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.Level` be split into smaller, more focused modules?**
  _Cohesion score 0.06867088607594937 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.Level`, `net.minecraft.core.BlockPos`, `net.minecraft.nbt.CompoundTag`, `ShipHud.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `com.geckolib.animation.RawAnimation`, `Content.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `ShieldFx.java`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `Seat`, `ShipPhysics`, `net.minecraft.world.phys.Vec3`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.core.BlockPos`, `.collect`, `ShipRenderer.java`, `Reentry`, `ClientShips.java`, `ShipyardData`, `SpaceRS.java`, `Shipyard.java`, `.register`, `BlockItemMixin.java`, `net.minecraft.server.level.ServerLevel`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `Grain` be split into smaller, more focused modules?**
  _Cohesion score 0.07080200501253132 - nodes in this community are weakly interconnected._