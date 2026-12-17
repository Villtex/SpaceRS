# Graph Report - SpaceRS  (2026-12-17)

## Corpus Check
- 231 files · ~161,357 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3837 nodes · 12706 edges · 139 communities (49 shown, 90 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 452 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a9de6361`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.world.item.Item
- GantryBlockEntity
- Override
- Kind
- org.jspecify.annotations.Nullable
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- org.junit.jupiter.api.Test
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- ServerTests.java
- .height
- .SpaceRSClient
- Override
- Art
- SpaceSuitItem.java
- Content.java
- org.joml.Vector3d
- Kind
- Pose
- PhobosTerrain
- CableBlock.java
- ShieldFx
- org.spongepowered.asm.mixin.Mixin
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- net.minecraft.resources.ResourceKey
- Art
- Override
- Colossus
- .tick
- NavScreen
- SuitSlot
- Override
- .smooth
- VenusTerrain
- net.minecraft.network.chat.Component
- RigidBody
- net.minecraft.world.entity.player.Inventory
- ShipHud
- ServerTests
- JumpCost
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.world.phys.Vec3
- net.minecraft.core.Registry
- org.spongepowered.asm.mixin.injection.Inject
- VenusVolcanoes.java
- net.minecraft.server.level.ServerLevel
- SpaceRSJei.java
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- GantryScreen
- net.minecraft.core.BlockPos
- .register
- OxygenGeneratorBlockEntity.java
- ShipSync.java
- LowGravity.java
- Burrower
- net.minecraft.world.level.storage.ValueInput
- Slinger
- Ray
- TankScreen.java
- GeneratorBlockEntity.java
- Eater
- ShipRenderer.java
- Strider
- net.minecraft.world.entity.Entity
- com.mojang.serialization.MapCodec
- CloudStationLayout
- LurkGoal
- net.minecraft.world.level.levelgen.structure.BoundingBox
- EngineSound
- .ships
- Layer
- FrostEater
- Air.java
- SulfurMineLayout
- .postProcess
- ApproachTest
- Temperature
- .postProcess
- VenusSkyFx
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- JumpDriveBlockEntity
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.item.ItemStack
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- Ship
- ModernGui
- net.minecraft.client.multiplayer.ClientLevel
- CockpitBlock
- IrisMixin.java
- .bump
- net.minecraft.world.level.material.Fluid
- .of
- Mars.java
- .height
- Seat
- Shard
- net.minecraft.world.level.block.state.BlockState
- GantryRenderer
- SulfurMineLayoutTest
- net.minecraft.world.entity.EntityType
- .axis
- .targets
- MultiPlayerGameModeMixin.java
- org.joml.Quaterniondc
- PlayerListMixin.java
- Shipyard.java
- AshClump
- JupiterAirTest
- .SpaceRS
- MercuryMob
- MarsCavesTest.java
- .stillValid

## God Nodes (most connected - your core abstractions)
1. `Content` - 184 edges
2. `Ship` - 78 edges
3. `NavScreen` - 64 edges
4. `Kind` - 58 edges
5. `GantryBlockEntity` - 57 edges
6. `CleopatraGuardian` - 55 edges
7. `Shipyard` - 51 edges
8. `Art` - 48 edges
9. `Colossus` - 47 edges
10. `Kind` - 45 edges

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

## Communities (139 total, 90 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.05
Nodes (7): Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, Runner, VentGoal, WaterAvoidingRandomStrollGoal

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "org.jspecify.annotations.Nullable"
Cohesion: 0.06
Nodes (8): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, GantryBlock, JumpDriveBlock, NavComputerBlockEntity, SeleniteBlock

### Community 10 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (6): Piece, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (9): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Brood, MeleeAttackGoal (+1 more)

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (4): NavTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (11): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 23 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (12): SystemRenderer, Body, EnvironmentAttributeSystemMixin, Autopilot, CelestialBody, Look, Engine, Space (+4 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 32 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - "CableBlock.java"
Cohesion: 0.17
Nodes (3): CableBlock, Face, Net

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (5): ServerGamePacketListenerAccessor, SkyRendererMixin, SoundEngineMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 37 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.16
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.10
Nodes (6): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, VenusProbe

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.14
Nodes (4): TankMenu, Slot, ElectrolyzerMenu, NavMenu

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.15
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 58 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.11
Nodes (5): Frame, GasScoop, ShipSync, Ride, Move

### Community 60 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (6): ClientLevelMixin, InventoryMenuMixin, LevelExtractorMixin, ParticleMixin, PlayerMixin, ServerLevelMixin

### Community 61 - "VenusVolcanoes.java"
Cohesion: 0.09
Nodes (3): Heat, Jupiter, JupiterAir

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (6): Jump, ShipPhysics, Body, Contact, Hull, Parts

### Community 64 - "SpaceRSJei.java"
Cohesion: 0.05
Nodes (7): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, PumpjackBlockEntity, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.18
Nodes (4): AbstractArrowMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.17
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 69 - "net.minecraft.core.BlockPos"
Cohesion: 0.09
Nodes (5): CrudeOilBlock, Multiblock, SolarPanelBlock, BlockEntity, DustWebBlock

### Community 75 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.04
Nodes (6): RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 84 - "net.minecraft.world.entity.Entity"
Cohesion: 0.15
Nodes (3): ClientShips, ClientPacketListenerMixin, MinecraftMixin

### Community 88 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.19
Nodes (3): Piece, Piece, Piece

### Community 91 - "Layer"
Cohesion: 0.33
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

### Community 103 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.09
Nodes (5): OxygenCandleItem, PortBlock, FuelTankBlock, CleopatraAltarBlock, MagmaAltarBlock

### Community 106 - "Ship"
Cohesion: 0.07
Nodes (4): JupiterHazards, Reentry, Ship, ShipyardData

### Community 108 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (15): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, JupiterSkyFx (+7 more)

### Community 119 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.04
Nodes (11): OilSlickBlock, RigBlock, CasingBlock, GantryRailBlock, HeatShieldBlock, Emitter, NavComputerBlock, AcidVentBlock (+3 more)

### Community 131 - "Shipyard.java"
Cohesion: 0.13
Nodes (3): ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, Shipyard

### Community 135 - ".SpaceRS"
Cohesion: 0.11
Nodes (3): Open, GantryStartPayload, RidePayload

## Knowledge Gaps
- **174 isolated node(s):** `HAZE`, `AMMONIA`, `BROWN`, `WATER`, `FLOOR` (+169 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 553 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **90 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.item.Item`, `de.spacers.life.SpaceSuitItem`, `Override`, `list`, `net.neoforged.neoforge.registries.DeferredHolder`, `org.jspecify.annotations.Nullable`, `GantryBlockEntity`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `Override`, `SulfurMine.java`, `CleopatraGuardian`, `net.minecraft.resources.ResourceKey`, `Override`, `SpaceRSClient.java`, `Override`, `net.minecraft.network.chat.Component`, `net.minecraft.world.entity.player.Inventory`, `VenusVolcanoes.java`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.core.BlockPos`, `OxygenGeneratorBlockEntity.java`, `Burrower`, `net.minecraft.world.level.storage.ValueInput`, `Slinger`, `Ray`, `GeneratorBlockEntity.java`, `Eater`, `Strider`, `com.mojang.serialization.MapCodec`, `FrostEater`, `net.minecraft.world.item.ItemStack`, `net.minecraft.client.multiplayer.ClientLevel`, `net.minecraft.world.level.material.Fluid`, `Mars.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.122) - this node is a cross-community bridge._
- **What connects `HAZE`, `AMMONIA`, `BROWN` to the rest of the system?**
  _174 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `org.junit.jupiter.api.Test`, `IceStationLayout`, `SulfurMine.java`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `net.minecraft.world.item.Item` be split into smaller, more focused modules?**
  _Cohesion score 0.1422924901185771 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `org.junit.jupiter.api.Test`, `CloudStationLayout`, `SulfurMine.java`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10509803921568628 - nodes in this community are weakly interconnected._