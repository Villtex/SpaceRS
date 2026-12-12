# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 212 files · ~144,494 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3563 nodes · 11729 edges · 139 communities (40 shown, 99 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 400 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ec90d6f6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.world.phys.Vec3
- GantryBlockEntity
- Override
- ShipHud.java
- Kind
- org.jspecify.annotations.Nullable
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
- HeatShieldBlock
- net.minecraft.world.damagesource.DamageSource
- Art
- SpaceSuitItem.java
- Content.java
- net.minecraft.server.level.ServerPlayer
- Kind
- list
- .postProcess
- net.minecraft.core.Direction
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
- Burrower
- NavScreen
- ServerTests
- AcidVentBlock.java
- MercuryTerrain
- .jump
- Override
- net.minecraft.world.level.storage.ValueInput
- ElectrolyzerMenu
- ShipHud
- OxygenTankItem
- net.minecraft.world.level.block.Block
- VenusTerrain
- BlockItemMixin.java
- net.minecraft.core.BlockPos
- net.minecraft.world.item.Item
- SuitSlot
- net.minecraft.server.level.ServerLevel
- Ray
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.client.gui.GuiGraphicsExtractor
- ApproachTest
- Pose
- .get
- LowGravity
- SulfurMine.java
- Strider
- net.minecraft.world.entity.EntityType
- .postProcess
- SuitPanel.java
- .tick
- .piece
- Eater
- ShipRenderer.java
- NoiseBasedChunkGeneratorMixin.java
- Snail
- net.minecraft.core.Direction
- CloudStationLayout
- OxygenGeneratorBlockEntity.java
- net.minecraft.world.level.WorldGenLevel
- PhobosTerrain
- DustParticles.java
- IrisMixin.java
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- SolarPanelBlock
- SulfurMineLayout
- org.joml.Vector3d
- .height
- Seat
- ClientShips.java
- Reentry
- PlayerListMixin.java
- EngineSound
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- ModernGui
- VenusSkyFx
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- net.minecraft.resources.Identifier
- net.neoforged.neoforge.network.handling.IPayloadContext
- CrudeOilBlock.java
- GeneratorBlock
- Temperature
- net.minecraft.world.level.material.Fluid
- Nav
- MagmaAltarBlock
- org.spongepowered.asm.mixin.Mixin
- GantryRenderer.java
- SulfurMineLayoutTest
- Shipyard
- .height
- .axis
- JumpCost
- .profile
- OilSlickBlock.java
- GantryHologram
- NavComputerBlock
- .getGeoArmorRenderer

## God Nodes (most connected - your core abstractions)
1. `Content` - 185 edges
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

## Communities (139 total, 99 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (11): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Runner (+3 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.14
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (6): CratersTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest

### Community 24 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.14
Nodes (3): ShipSync, ShipyardData, Space

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.16
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - "ServerTests"
Cohesion: 0.18
Nodes (3): MothTests, ServerTests, Test

### Community 52 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.04
Nodes (9): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler (+1 more)

### Community 53 - "ElectrolyzerMenu"
Cohesion: 0.11
Nodes (5): TankMenu, Open, ElectrolyzerMenu, NavMenu, ContainerData

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (10): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, GantryBlock, GantryRailBlock, Emitter, JumpDriveBlock, BustBlock (+2 more)

### Community 57 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (5): RigBlock, CockpitBlock, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 61 - "net.minecraft.world.item.Item"
Cohesion: 0.11
Nodes (3): AshClump, Ember, Shard

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Parts, RigidBodyTest

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, ItemMixin, ServerGamePacketListenerImplMixin, WorldBorderMixin

### Community 74 - "SulfurMine.java"
Cohesion: 0.14
Nodes (5): CloudStation, FreighterWreck, LavaTube, SulfurMine, VenusProbe

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 79 - ".tick"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 90 - "DustParticles.java"
Cohesion: 0.06
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 93 - "SolarPanelBlock"
Cohesion: 0.18
Nodes (3): SolarPanelBlock, BlockEntity, Mars

### Community 98 - "ClientShips.java"
Cohesion: 0.14
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (6): OxygenCandleItem, Slot, Slot, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 108 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.21
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 111 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.15
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 119 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (6): ContainerOpenersCounterMixin, MultiPlayerGameModeMixin, ServerLevelMixin, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 526 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **99 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `OilSlickBlock.java`, `GantryBlockEntity`, `Override`, `ShipHud.java`, `org.jspecify.annotations.Nullable`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `net.minecraft.world.damagesource.DamageSource`, `list`, `net.minecraft.core.Direction`, `GeneratorBlockEntity`, `CleopatraGuardian`, `Override`, `Burrower`, `AcidVentBlock.java`, `Override`, `net.minecraft.world.level.storage.ValueInput`, `ElectrolyzerMenu`, `net.minecraft.world.level.block.Block`, `net.minecraft.core.BlockPos`, `ElectrolyzerRenderer.java`, `net.minecraft.world.item.Item`, `SpaceRSClient.java`, `Ray`, `SulfurMine.java`, `Strider`, `net.minecraft.world.entity.EntityType`, `Eater`, `Snail`, `OxygenGeneratorBlockEntity.java`, `DustParticles.java`, `net.minecraft.world.level.Level`, `CrudeOilBlock.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.material.Fluid`, `GantryRenderer.java`?**
  _High betweenness centrality (0.120) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `SulfurMine.java`, `.postProcess`, `CloudStationLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMine.java`, `.inside`, `net.minecraft.core.Direction`, `org.junit.jupiter.api.Test`, `SulfurMineLayoutTest`, `SulfurMineLayout`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.0343980343980344 - nodes in this community are weakly interconnected._