# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 220 files · ~146,934 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3636 nodes · 11982 edges · 127 communities (52 shown, 75 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 403 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b9c147bc`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.Mixin
- GantryBlockEntity
- Override
- list
- Kind
- Eater
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- net.minecraft.world.level.levelgen.structure.BoundingBox
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- org.junit.jupiter.api.Test
- HeatShieldBlockEntity
- Override
- Art
- SpaceSuitItem.java
- Content.java
- net.minecraft.server.level.ServerPlayer
- Kind
- GantryHologram.java
- net.minecraft.world.entity.LivingEntity
- net.minecraft.core.BlockPos
- .SpaceRSClient
- Kind
- .postProcess
- GeneratorBlockEntity
- MarsTerrain
- CleopatraGuardian
- CockpitBlock
- Art
- Override
- net.minecraft.server.level.ServerLevel
- Colossus
- SystemRenderer
- NavScreen
- ServerTests
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .height
- VenusTerrainTest
- Slinger
- RigBlockEntity
- TankMenu.java
- ShipHud.java
- net.minecraft.world.item.Item
- net.minecraft.world.level.block.Block
- SurveyScreen.java
- Mars.java
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- BatteryBlock
- AshClump.java
- .speed
- net.minecraft.server.level.ServerLevel
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.network.chat.Component
- net.minecraft.network.codec.StreamCodec
- Ship
- .register
- VenusSkyFx
- OilSlickBlock.java
- LowGravity.java
- SulfurMine.java
- Lurker
- net.minecraft.world.entity.EntityType
- MagmaAltarBlock
- SuitPanel.java
- .tick
- .tick
- Override
- ShipRenderer.java
- Temperature
- net.minecraft.core.Direction
- CloudStationLayout
- JumpDriveBlockEntity
- net.minecraft.world.level.WorldGenLevel
- AssistPayload
- net.minecraft.core.particles.SimpleParticleType
- IrisMixin.java
- CableBlock.java
- SeismicBlockEntity
- .toSphere
- net.minecraft.sounds.SoundEvent
- DustParticles.java
- ClientShips.java
- OxygenGeneratorBlockEntity
- DustStormFx.java
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- net.minecraft.client.multiplayer.ClientLevel
- NavScreen.java
- .x
- SulfurMineLayout
- net.minecraft.core.Registry
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.world.level.block.LiquidBlock
- GantryRenderer
- net.minecraft.core.particles.SimpleParticleType
- net.minecraft.world.level.material.Fluid
- io.netty.buffer.ByteBuf
- net.minecraft.world.level.block.state.BlockState
- .SpaceRSClient
- SulfurMineLayoutTest
- net.neoforged.neoforge.network.handling.IPayloadContext
- assertequals
- .axis
- org.joml.Vector3d
- net.minecraft.world.phys.Vec3
- GantryBlockEntity.java
- Reentry
- SurveyPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 187 edges
2. `Ship` - 71 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Core` - 44 edges
10. `Kind` - 43 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Entry` --references--> `Mesh`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/client/ShipRenderer.java
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipsPayload` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipsPayload.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (127 total, 75 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.12
Nodes (6): ContainerOpenersCounterMixin, ItemMixin, LevelExtractorMixin, PlayerListMixin, SkyRendererMixin, SoundEngineMixin

### Community 3 - "Override"
Cohesion: 0.05
Nodes (5): Jelly, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal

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
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.08
Nodes (4): SuitSlot, Container, TankSlots, InventoryMenuMixin

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (5): ApproachTest, NavTest, CratersTest, IceStationLayoutTest, LavaTubeLayoutTest

### Community 23 - "HeatShieldBlockEntity"
Cohesion: 0.13
Nodes (3): HeatShieldBlock, Emitter, HeatShieldBlockEntity

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.09
Nodes (4): Seat, ShipSync, ShipyardData, Control

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 33 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (6): GeneratorBlock, Multiblock, SolarPanelBlock, BlockEntity, DustWebBlock, Mars

### Community 34 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.05
Nodes (12): Craters, MarsCaves, MarsTerrain, Volcano, MercuryTerrain, Spots, PhobosTerrain, VenusTerrain (+4 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.08
Nodes (4): Moth, LightGoal, RestGoal, Roller

### Community 47 - "ServerTests"
Cohesion: 0.12
Nodes (3): MothTests, ServerTests, Test

### Community 48 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.19
Nodes (3): Piece, Piece, Piece

### Community 52 - "RigBlockEntity"
Cohesion: 0.04
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, ElectrolyzerBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 53 - "TankMenu.java"
Cohesion: 0.12
Nodes (4): TankMenu, Open, Slot, ElectrolyzerMenu

### Community 56 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): CasingBlock, ElectrolyzerBlock, FuelTankBlock, GantryRailBlock, BustBlock, CoreTrophyBlock, Entity, SeleniteBlock

### Community 61 - "AshClump.java"
Cohesion: 0.11
Nodes (3): AshClump, Ember, Shard

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.09
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Parts, RigidBodyTest

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.15
Nodes (3): ClientPacketListenerMixin, GeoArmorRendererMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.06
Nodes (10): BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, EnvironmentAttributeSystemMixin, NoiseBasedChunkGeneratorMixin, PlayerChunkSenderMixin, PlayerMixin (+2 more)

### Community 69 - "Ship"
Cohesion: 0.09
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 74 - "SulfurMine.java"
Cohesion: 0.07
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 75 - "Lurker"
Cohesion: 0.13
Nodes (4): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 76 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.13
Nodes (3): MarsMob, PhobosMob, VenusMob

### Community 78 - "SuitPanel.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.06
Nodes (6): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 90 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.16
Nodes (4): Blob, Fountain, Plume, Puff

### Community 95 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 98 - "ClientShips.java"
Cohesion: 0.16
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (7): OxygenCandleItem, OxygenTankItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, Slot, PortBlock, CleopatraAltarBlock

### Community 105 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.16
Nodes (3): ClientLevelMixin, EntityMixin, ParticleMixin

### Community 108 - ".x"
Cohesion: 0.18
Nodes (4): DustStormFx, Devil, Wind, WindTest

### Community 111 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.22
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 115 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.33
Nodes (3): Cloud, Grain, Swirl

### Community 118 - "io.netty.buffer.ByteBuf"
Cohesion: 0.16
Nodes (4): GantryPreviewPayload, PilotPayload, SteerPayload, TransitionPayload

### Community 119 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.08
Nodes (4): RigBlock, GantryBlock, NavComputerBlock, AcidVentBlock

### Community 120 - ".SpaceRSClient"
Cohesion: 0.23
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 126 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (5): Approach, Autopilot, CelestialBody, JumpCost, Space

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.07
Nodes (5): Air, AbstractInterpolationHandlerMixin, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor, RidingInterpolation

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 530 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **75 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.phys.Vec3`, `GantryBlockEntity.java`, `Override`, `list`, `GantryBlockEntity`, `Eater`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `net.minecraft.world.phys.Vec3`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `HeatShieldBlockEntity`, `Override`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `Override`, `ServerTests`, `Slinger`, `RigBlockEntity`, `TankMenu.java`, `net.minecraft.world.item.Item`, `net.minecraft.world.level.block.Block`, `Mars.java`, `AshClump.java`, `SpaceRSClient.java`, `OilSlickBlock.java`, `SulfurMine.java`, `Lurker`, `net.minecraft.world.entity.EntityType`, `Override`, `SeismicBlockEntity`, `net.minecraft.sounds.SoundEvent`, `DustStormFx.java`, `net.minecraft.world.level.Level`, `NavScreen.java`, `net.minecraft.world.level.block.LiquidBlock`, `net.minecraft.core.particles.SimpleParticleType`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.level.block.state.BlockState`?**
  _High betweenness centrality (0.106) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `assertequals`, `SulfurMine.java`, `.postProcess`, `CloudStationLayout`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.12315270935960591 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMine.java`, `SulfurMineLayout`, `net.minecraft.core.Direction`, `SulfurMineLayoutTest`, `assertequals`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.11014492753623188 - nodes in this community are weakly interconnected._