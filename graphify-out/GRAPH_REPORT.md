# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 202 files · ~137,128 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3433 nodes · 11191 edges · 110 communities (44 shown, 66 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 364 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `796a85a3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Nav
- GantryBlockEntity
- Override
- DustParticles.java
- Kind
- SpaceRS.java
- LivelyRenderer.java
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- MarsDensity
- Core
- net.minecraft.world.level.levelgen.structure.BoundingBox
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
- MothTests.java
- org.junit.jupiter.api.Test
- Override
- Art
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- Kind
- .postProcess
- net.minecraft.core.Direction
- ShieldFx
- net.minecraft.server.level.ServerPlayer
- .postProcess
- net.minecraft.world.item.ItemStack
- MarsTerrain
- CleopatraGuardian
- .of
- Art
- Override
- .SpaceRS
- Colossus
- FuelTankBlockEntity
- ShipyardData
- GantryBlockEntity.java
- AcidVentBlock.java
- MercuryTerrain
- Lurker
- IrisMixin.java
- net.minecraft.world.level.Level
- .sampleVolume
- ShipHud.java
- BlockItemMixin.java
- EntityMixin.java
- VenusTerrain
- net.minecraft.resources.Identifier
- net.minecraft.core.BlockPos
- RigBlockEntity.java
- net.minecraft.world.entity.LivingEntity
- SuitSlot
- net.minecraft.server.level.ServerLevel
- .SpaceRSClient
- TankScreen.java
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.network.chat.Component
- RigBlockEntity
- PlayerListMixin.java
- Ship
- NavScreen
- LowGravity
- net.minecraft.util.RandomSource
- .useItemOn
- net.minecraft.world.entity.EntityType
- .postProcess
- Shard
- .toSphere
- Reentry
- Override
- ShipRenderer.java
- Override
- .place
- .postProcess
- VenusSkyFx
- OxygenGeneratorBlockEntity
- GantryRenderer.java
- PhobosTerrain
- org.joml.Vector3d
- Shipyard.java
- JumpDriveBlockEntity
- RigidBody
- SulfurMineLayout
- SystemRenderer
- CloudStationLayout
- Seat
- ClientShips.java
- .axis
- EngineSound
- org.spongepowered.asm.mixin.Mixin
- IceStationLayout
- .storm
- .piece
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.client.multiplayer.ClientLevel
- SulfurMineLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 182 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Core` - 46 edges
10. `Kind` - 43 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (110 total, 66 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): Brood, FrostEater, Jelly, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, WaterAvoidingRandomFlyingGoal (+4 more)

### Community 4 - "DustParticles.java"
Cohesion: 0.05
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "SpaceRS.java"
Cohesion: 0.09
Nodes (4): SpaceRS, CraterDensity, INSTANCE, Sampler

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.08
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "MarsDensity"
Cohesion: 0.06
Nodes (19): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION (+11 more)

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.07
Nodes (11): Open, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+3 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (11): Temperature, ApproachTest, JumpTest, NavTest, TemperatureTest, CratersTest, FreighterWreckLayoutTest, IceStationLayoutTest (+3 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.11
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 27 - "Content.java"
Cohesion: 0.03
Nodes (3): Content, AcidGeyserFeature, MagmaChamberFeature

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.17
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (4): CableBlock, Net, Multiblock, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.16
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 52 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (13): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock (+5 more)

### Community 57 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 58 - "net.minecraft.resources.Identifier"
Cohesion: 0.14
Nodes (3): NavComputerBlockEntity, NavMenu, ContainerData

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (13): OilSlickBlock, RigBlock, CasingBlock, SolarPanelBlock, BlockEntity, CockpitBlock, Entity, GantryRailBlock (+5 more)

### Community 60 - "RigBlockEntity.java"
Cohesion: 0.05
Nodes (5): BatteryBlockEntity, ElectrolyzerBlockEntity, EngineBlock, HeatShieldBlockEntity, Engine

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.16
Nodes (3): ShipPhysics, Body, Parts

### Community 64 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 65 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.05
Nodes (11): OilField, CloudStation, FreighterWreck, HollowSnailFeature, IceStation, LavaTube, MonolithFeature, NearTubeFilter (+3 more)

### Community 79 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 89 - "PhobosTerrain"
Cohesion: 0.14
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 90 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (5): Approach, Autopilot, CelestialBody, JumpCost, Space

### Community 91 - "Shipyard.java"
Cohesion: 0.16
Nodes (3): ContainerOpenersCounterMixin, ServerLevelMixin, Shipyard

### Community 98 - "ClientShips.java"
Cohesion: 0.17
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 103 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (6): EnvironmentAttributeSystemMixin, LevelExtractorMixin, PlayerMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 111 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.15
Nodes (3): SurveyScreen, TankMenu, Slot

### Community 113 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.18
Nodes (3): ClientLevelMixin, InventoryMenuMixin, ParticleMixin

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 526 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **66 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `DustParticles.java`, `SpaceRS.java`, `LivelyRenderer.java`, `net.minecraft.sounds.SoundEvent`, `Core`, `MercuryMob.java`, `TankSlots.java`, `MothTests.java`, `Override`, `ShieldFx.java`, `CleopatraGuardian`, `Override`, `GantryBlockEntity.java`, `AcidVentBlock.java`, `Lurker`, `net.minecraft.world.level.Level`, `BlockItemMixin.java`, `net.minecraft.resources.Identifier`, `net.minecraft.core.BlockPos`, `RigBlockEntity.java`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.network.chat.Component`, `net.minecraft.util.RandomSource`, `net.minecraft.world.entity.EntityType`, `Override`, `GantryRenderer.java`, `net.neoforged.neoforge.network.handling.IPayloadContext`?**
  _High betweenness centrality (0.117) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `CloudStationLayout`, `net.minecraft.util.RandomSource`, `.postProcess`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10460992907801418 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `ShieldFx.java`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.03236030025020851 - nodes in this community are weakly interconnected._