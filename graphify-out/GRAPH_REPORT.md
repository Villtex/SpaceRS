# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 204 files · ~138,519 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3460 nodes · 11325 edges · 117 communities (38 shown, 79 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 383 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `56e1a071`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Nav
- GantryBlockEntity
- Override
- DustParticles.java
- Kind
- org.spongepowered.asm.mixin.injection.Inject
- LivelyRenderer.java
- .postProcess
- DungeonMob
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.sounds.SoundEvent
- Kind
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- Override
- Art
- SpaceSuitItem.java
- Content.java
- Ship
- Kind
- ShipHud.java
- Eater
- .postProcess
- CableBlock
- ShieldFx
- Burrower
- net.minecraft.world.level.levelgen.structure.BoundingBox
- NavMenu.java
- MarsTerrain
- CleopatraGuardian
- net.minecraft.world.item.ItemStack
- Art
- Override
- .SpaceRS
- Colossus
- FuelTankBlockEntity
- Shipyard.java
- AcidVentBlock.java
- MercuryTerrain
- Lurker
- Strider
- net.minecraft.world.level.block.Block
- .height
- ShipHud
- BlockItemMixin.java
- MultiPlayerGameModeMixin.java
- VenusTerrain
- net.minecraft.resources.Identifier
- net.minecraft.core.BlockPos
- RigBlockEntity.java
- Shard
- TankScreen.java
- Body
- .SpaceRSClient
- SuitPanel.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.network.chat.Component
- RigBlockEntity
- Pose
- .get
- NavScreen
- LowGravity.java
- net.minecraft.util.RandomSource
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.world.entity.EntityType
- GeneratorBlockEntity
- Ray
- net.minecraft.server.level.ServerLevel
- Reentry
- Override
- ShipRenderer.java
- Roller
- Slinger
- .postProcess
- CloudStationLayout
- OxygenGeneratorBlockEntity
- GantryRenderer.java
- PhobosTerrain
- org.joml.Vector3d
- NoiseBasedChunkGeneratorMixin.java
- Open
- Hopper
- SulfurMineLayout
- .toSphere
- PolarFilter.java
- Seat
- ClientShips.java
- IrisMixin.java
- Leaper
- EngineSound.java
- .axis
- IceStationLayout
- PlayerListMixin.java
- EntityMixin.java
- AshClump
- LightGoal
- net.minecraft.world.entity.LivingEntity
- SurveyScreen.java
- Temperature
- WaterAvoidingRandomStrollGoal
- SulfurMineLayoutTest
- net.minecraft.world.level.material.Fluid

## God Nodes (most connected - your core abstractions)
1. `Content` - 181 edges
2. `Ship` - 72 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Core` - 46 edges
10. `Shipyard` - 45 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Engine` --references--> `EngineBlock`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/EngineBlock.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java
- `ShipyardData` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Pose.java

## Import Cycles
- None detected.

## Communities (117 total, 79 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.04
Nodes (7): Brood, FrostEater, Jelly, WaterAvoidingRandomStrollGoal, Runner, VentGoal, WaterAvoidingRandomStrollGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (13): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+5 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.15
Nodes (5): PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 12 - "DungeonMob"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 17 - "MercuryMob.java"
Cohesion: 0.06
Nodes (5): CrudeOilBlock, Entity, JumpDriveBlockEntity, Entity, SealBlock

### Community 20 - "SpaceRS.java"
Cohesion: 0.06
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (8): LeapTest, ApproachTest, JumpTest, CloudStationLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest, WindTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (21): Piece, VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE (+13 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.21
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "Lurker"
Cohesion: 0.14
Nodes (3): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 52 - "net.minecraft.world.level.block.Block"
Cohesion: 0.04
Nodes (17): OxygenGeneratorBlock, OilSlickBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, CockpitBlock (+9 more)

### Community 57 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (10): GeneratorBlock, RigBlock, Multiblock, PortBlock, GantryBlock, CleopatraAltarBlock, CoreSummonerBlock, DustWebBlock (+2 more)

### Community 60 - "RigBlockEntity.java"
Cohesion: 0.06
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 62 - "TankScreen.java"
Cohesion: 0.14
Nodes (4): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin

### Community 63 - "Body"
Cohesion: 0.12
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Parts, RigidBodyTest

### Community 64 - ".SpaceRSClient"
Cohesion: 0.12
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 65 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 66 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.10
Nodes (7): ChunkGeneratorMixin, ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, InventoryMenuMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.05
Nodes (14): OilField, AcidGeyserFeature, CleopatraFeature, CloudStation, FreighterWreck, Piece, HollowSnailFeature, IceStation (+6 more)

### Community 82 - "ShipRenderer.java"
Cohesion: 0.16
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 89 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 90 - "org.joml.Vector3d"
Cohesion: 0.11
Nodes (4): Approach, Autopilot, CelestialBody, JumpCost

### Community 92 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

### Community 95 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 98 - "ClientShips.java"
Cohesion: 0.12
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 529 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **79 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `DustParticles.java`, `LivelyRenderer.java`, `DungeonMob`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.sounds.SoundEvent`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `ShipHud.java`, `Eater`, `Burrower`, `NavMenu.java`, `CleopatraGuardian`, `Override`, `AcidVentBlock.java`, `Lurker`, `Strider`, `net.minecraft.world.level.block.Block`, `BlockItemMixin.java`, `net.minecraft.core.BlockPos`, `RigBlockEntity.java`, `net.minecraft.util.RandomSource`, `net.minecraft.world.entity.EntityType`, `Ray`, `Override`, `Roller`, `Slinger`, `GantryRenderer.java`, `Open`, `Hopper`, `net.minecraft.world.level.material.Fluid`?**
  _High betweenness centrality (0.103) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `.postProcess`, `net.minecraft.util.RandomSource`, `IceStationLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.044) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10460992907801418 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `net.minecraft.util.RandomSource`, `net.minecraft.world.level.levelgen.structure.BoundingBox`, `CloudStationLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.04316780266147355 - nodes in this community are weakly interconnected._