# Graph Report - SpaceRS  (2026-12-13)

## Corpus Check
- 224 files · ~158,489 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3765 nodes · 12505 edges · 124 communities (54 shown, 70 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 445 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `fd483cde`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.world.item.Item
- GantryBlockEntity
- Override
- list
- Kind
- RigidBody
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- Override
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- ServerTests.java
- org.junit.jupiter.api.Test
- .SpaceRSClient
- Override
- Art
- SpaceSuitItem.java
- Content.java
- SphereMap
- Kind
- Pose
- net.minecraft.resources.ResourceKey
- PhobosTerrain
- net.minecraft.world.level.Level
- ShieldFx
- org.spongepowered.asm.mixin.Mixin
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- DustStormFx
- Art
- Override
- Colossus
- net.minecraft.core.BlockPos
- NavScreen
- SuitSlot.java
- Burrower
- MercuryTerrain
- VenusTerrain
- ElectrolyzerScreen.java
- ElectrolyzerBlockEntity
- net.minecraft.world.entity.player.Inventory
- ShipHud
- org.joml.Vector3d
- .jump
- net.neoforged.neoforge.network.handling.IPayloadContext
- ServerTests
- Nav
- org.spongepowered.asm.mixin.injection.Inject
- .piece
- net.minecraft.nbt.CompoundTag
- net.minecraft.world.phys.AABB
- Slinger
- net.minecraft.world.entity.Entity
- ClientChunkCacheMixin.java
- net.minecraft.network.chat.Component
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- .register
- OxygenGeneratorBlockEntity
- net.minecraft.world.phys.Vec3
- LowGravity.java
- Strider
- Snail
- ServerGamePacketListenerAccessor.java
- SuitPanel.java
- GeneratorBlockEntity.java
- Eater
- ShipRenderer.java
- ClientShips
- FrostEater
- CloudStationLayout
- ApproachTest
- net.minecraft.world.level.levelgen.structure.BoundingBox
- EngineSound.java
- .height
- Ray
- EntityMixin.java
- .speed
- SulfurMineLayout
- .postProcess
- Temperature
- VenusSkyFx
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- net.minecraft.world.level.storage.ValueInput
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.item.ItemStack
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- Ship
- ModernGui
- net.minecraft.client.multiplayer.ClientLevel
- .bump
- IrisMixin.java
- CrudeOilBlock.java
- EngineBlock.java
- AshClump
- LookAtPlayerGoal
- Entity
- Entity
- net.minecraft.world.level.block.Block
- SulfurMineLayoutTest
- net.minecraft.world.entity.EntityType
- org.joml.Quaterniondc
- Shipyard.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 186 edges
2. `Ship` - 75 edges
3. `NavScreen` - 64 edges
4. `Kind` - 58 edges
5. `GantryBlockEntity` - 57 edges
6. `CleopatraGuardian` - 55 edges
7. `Shipyard` - 51 edges
8. `Art` - 48 edges
9. `Colossus` - 47 edges
10. `Core` - 46 edges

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

## Communities (124 total, 70 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.04
Nodes (8): Brood, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Runner, VentGoal, WaterAvoidingRandomStrollGoal

### Community 4 - "list"
Cohesion: 0.05
Nodes (3): GantryHologram, Holo, GantryPreviewPayload

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (9): Piece, Look, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter (+1 more)

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.07
Nodes (4): Air, SuitSlot, Container, TankSlots

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryStartPayload, HeatShieldPayload, PilotPayload, RidePayload, ShipsPayload (+3 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (7): Thrust, MoonSkyTest, ThrustTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest

### Community 23 - ".SpaceRSClient"
Cohesion: 0.23
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.11
Nodes (3): SpaceSuitItem, DefaultedGeoModel<>, Jump

### Community 28 - "SphereMap"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.12
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 32 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - "net.minecraft.world.level.Level"
Cohesion: 0.07
Nodes (4): CableBlock, Face, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.15
Nodes (6): ChunkGeneratorMixin, ContainerOpenersCounterMixin, PlayerListMixin, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin

### Community 37 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "DustStormFx"
Cohesion: 0.11
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 45 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (9): GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, AcidVentBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock (+1 more)

### Community 47 - "SuitSlot.java"
Cohesion: 0.27
Nodes (3): GeoRenderProvider, GeoArmorRendererMixin, InventoryMenuMixin

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "ElectrolyzerBlockEntity"
Cohesion: 0.06
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.09
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 54 - "ShipHud"
Cohesion: 0.14
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 55 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (4): SystemRenderer, Body, EnvironmentAttributeSystemMixin, CelestialBody

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.11
Nodes (5): MachineScreen, SurveyScreen, Open, MachinePayload, Bar

### Community 60 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.13
Nodes (5): ShipPhysics, Body, Contact, Hull, Parts

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.15
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "ClientChunkCacheMixin.java"
Cohesion: 0.14
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 69 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.12
Nodes (4): BlockItemMixin, ItemMixin, PlayerMixin, WorldBorderMixin

### Community 72 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.08
Nodes (6): Seat, ShipSync, Ride, Control, Space, Move

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 88 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.12
Nodes (3): Piece, Piece, Piece

### Community 100 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.13
Nodes (3): ElectrolyzerRenderer, GantryRenderer, Frame

### Community 101 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.04
Nodes (7): RigBlockEntity, BatteryBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity, NavComputerBlockEntity

### Community 103 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.11
Nodes (4): OxygenCandleItem, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 106 - "Ship"
Cohesion: 0.08
Nodes (3): Reentry, Ship, ShipyardData

### Community 108 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 119 - "net.minecraft.world.level.block.Block"
Cohesion: 0.04
Nodes (15): OxygenGeneratorBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, CockpitBlock, GantryBlock, GantryRailBlock (+7 more)

## Knowledge Gaps
- **169 isolated node(s):** `NONE`, `AIR`, `HULL`, `FLOOR`, `GLASS` (+164 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 540 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **70 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.item.Item`, `GantryBlockEntity`, `Override`, `list`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `Override`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `Override`, `SpaceSuitItem.java`, `net.minecraft.resources.ResourceKey`, `CleopatraGuardian`, `Override`, `net.minecraft.core.BlockPos`, `Burrower`, `ElectrolyzerScreen.java`, `net.minecraft.world.entity.player.Inventory`, `Slinger`, `net.minecraft.network.chat.Component`, `SulfurMine.java`, `Strider`, `Snail`, `GeneratorBlockEntity.java`, `Eater`, `FrostEater`, `Ray`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.world.item.ItemStack`, `net.minecraft.client.multiplayer.ClientLevel`, `CrudeOilBlock.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.105) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _169 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMine.java`, `.inside`, `.roomAt`, `org.junit.jupiter.api.Test`, `SulfurMineLayoutTest`, `net.minecraft.resources.ResourceKey`, `SulfurMineLayout`, `.postProcess`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `net.minecraft.world.item.Item` be split into smaller, more focused modules?**
  _Cohesion score 0.13405797101449277 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `Writer` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `list`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10530612244897959 - nodes in this community are weakly interconnected._