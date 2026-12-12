# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 208 files · ~142,140 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3522 nodes · 11608 edges · 128 communities (50 shown, 78 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 397 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `619639e0`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.world.entity.Entity
- GantryBlockEntity
- Override
- net.minecraft.client.multiplayer.ClientLevel
- Kind
- ShipPhysics.java
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- .postProcess
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.damagesource.DamageSource
- Art
- SpaceSuitItem.java
- Content.java
- .x
- Kind
- net.minecraft.resources.ResourceKey
- .postProcess
- CableBlock.java
- ShieldFx
- Kind
- .postProcess
- GeneratorBlockEntity
- MarsTerrain
- CleopatraGuardian
- .of
- Art
- Override
- Ship
- Colossus
- Satellite
- NavScreen
- ServerTests
- AcidVentBlock.java
- MercuryTerrain
- Lurker
- RefineryBlockEntity
- org.jspecify.annotations.Nullable
- net.minecraft.resources.Identifier
- ShipHud
- net.minecraft.world.item.Item
- net.minecraft.world.level.block.Block
- VenusTerrain
- Shipyard.java
- net.minecraft.core.BlockPos
- FuelTankBlockEntity
- Shard
- net.minecraft.world.entity.EquipmentSlot
- net.minecraft.server.level.ServerLevel
- ElectrolyzerBlockEntity
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.client.gui.GuiGraphicsExtractor
- RigBlockEntity
- Pose
- .get
- LowGravity
- SeismicBlockEntity
- net.minecraft.world.level.Level
- .postProcess
- SuitPanel.java
- .tick
- .piece
- Override
- ShipRenderer.java
- NoiseBasedChunkGeneratorMixin.java
- Slinger
- net.minecraft.core.Direction
- CloudStationLayout
- OxygenGeneratorBlockEntity
- net.minecraft.world.level.WorldGenLevel
- PhobosTerrain
- DustParticles.java
- IrisMixin.java
- PumpjackBlockEntity
- SolarPanelBlock
- SulfurMineLayout
- org.joml.Vector3d
- .height
- Seat
- ClientShips.java
- Swirl
- PlayerListMixin.java
- EngineSound
- com.mojang.blaze3d.vertex.VertexConsumer
- MothTests
- IceStationLayout
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- DustStormFx
- VenusSkyFx
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- net.minecraft.world.phys.Vec3
- .SpaceRSClient
- CrudeOilBlock.java
- Ember
- Temperature
- net.minecraft.world.level.material.Fluid
- .orbit
- org.spongepowered.asm.mixin.Mixin
- GantryRenderer.java
- SulfurMineLayoutTest
- Shipyard
- .axis
- Jump.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 182 edges
2. `Ship` - 70 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Shipyard` - 46 edges
10. `Core` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CleopatraGuardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CleopatraGuardian.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (128 total, 78 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "net.minecraft.world.entity.Entity"
Cohesion: 0.18
Nodes (3): EntityMixin, ItemMixin, ServerGamePacketListenerImplMixin

### Community 3 - "Override"
Cohesion: 0.05
Nodes (5): FrostEater, Jelly, Ray, Runner, VentGoal

### Community 4 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.17
Nodes (4): Blob, Fountain, Plume, Puff

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (8): Guardian, Mite, Shade, Wisp, Wraith, Brood, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 17 - "MercuryMob.java"
Cohesion: 0.06
Nodes (3): DungeonMob, MercuryMob, Strider

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (13): SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+5 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (8): Nav, LeapTest, ApproachTest, NavTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest

### Community 23 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.05
Nodes (11): OilSlickBlock, RigBlock, CasingBlock, CockpitBlock, GantryRailBlock, HeatShieldBlock, Emitter, NavComputerBlock (+3 more)

### Community 24 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.06
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.09
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 34 - "ShieldFx"
Cohesion: 0.26
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (7): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "Ship"
Cohesion: 0.11
Nodes (3): Reentry, Ship, ShipyardData

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "Lurker"
Cohesion: 0.13
Nodes (4): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 52 - "org.jspecify.annotations.Nullable"
Cohesion: 0.05
Nodes (5): BatteryBlockEntity, BlockEntity, Entity, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 53 - "net.minecraft.resources.Identifier"
Cohesion: 0.06
Nodes (7): SuitSlot, TankMenu, Open, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (11): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock (+3 more)

### Community 57 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 58 - "Shipyard.java"
Cohesion: 0.13
Nodes (3): BlockItemMixin, PlayerMixin, ServerPlayerGameModeMixin

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (5): Multiblock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock, SealBlock

### Community 62 - "net.minecraft.world.entity.EquipmentSlot"
Cohesion: 0.24
Nodes (3): GeoRenderProvider, DefaultedGeoModel<>, GeoArmorRendererMixin

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.16
Nodes (4): ShipPhysics, Body, Engine, Parts

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.14
Nodes (4): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ServerLevelMixin

### Community 69 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 76 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (3): MarsMob, PhobosMob, VenusMob

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 79 - ".tick"
Cohesion: 0.22
Nodes (3): Space, SphereMap, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.06
Nodes (6): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 89 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 90 - "DustParticles.java"
Cohesion: 0.21
Nodes (4): DustParticles, Cloud, Grain, LavaParticles

### Community 95 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (7): SystemRenderer, Body, Approach, Autopilot, CelestialBody, JumpCost, JumpTest

### Community 98 - "ClientShips.java"
Cohesion: 0.13
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 105 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.18
Nodes (3): ClientLevelMixin, InventoryMenuMixin, ParticleMixin

### Community 106 - "DustStormFx"
Cohesion: 0.15
Nodes (4): DustStormFx, Devil, Howl, Mars

### Community 108 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 111 - ".SpaceRSClient"
Cohesion: 0.07
Nodes (4): GantryHologram, Holo, MachineScreen, SurveyScreen

### Community 119 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (6): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 527 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **78 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.damagesource.DamageSource`, `list`, `net.minecraft.resources.ResourceKey`, `CleopatraGuardian`, `Override`, `Satellite`, `AcidVentBlock.java`, `Lurker`, `RefineryBlockEntity`, `org.jspecify.annotations.Nullable`, `net.minecraft.resources.Identifier`, `net.minecraft.world.item.Item`, `net.minecraft.world.level.block.Block`, `net.minecraft.core.BlockPos`, `SpaceRSClient.java`, `ElectrolyzerBlockEntity`, `SulfurMine.java`, `SeismicBlockEntity`, `net.minecraft.world.level.Level`, `Override`, `Slinger`, `DustParticles.java`, `PumpjackBlockEntity`, `MothTests`, `CrudeOilBlock.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.material.Fluid`, `GantryRenderer.java`, `de.spacers.life.SpaceSuitItem`, `Jump.java`?**
  _High betweenness centrality (0.127) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMine.java`, `.inside`, `net.minecraft.core.Direction`, `org.junit.jupiter.api.Test`, `SulfurMineLayoutTest`, `SulfurMineLayout`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10606060606060606 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `.postProcess`, `SulfurMine.java`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.0487062404870624 - nodes in this community are weakly interconnected._