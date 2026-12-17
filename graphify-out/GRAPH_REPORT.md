# Graph Report - SpaceRS  (2026-12-17)

## Corpus Check
- 241 files · ~174,684 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4019 nodes · 13209 edges · 140 communities (56 shown, 84 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 474 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `63d10299`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.injection.Inject
- Colossus
- Override
- HeatShieldBlockEntity.java
- Kind
- JupiterArt
- SolarPanelBlock
- .SpaceRSClient
- Override
- Writer
- identifier
- net.minecraft.sounds.SoundEvent
- org.junit.jupiter.api.Test
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- net.minecraft.world.phys.Vec3
- Temperature
- Ship
- Override
- Art
- ServerTests.java
- Content.java
- GantryBlockEntity
- Kind
- .toWorld
- com.mojang.serialization.MapCodec
- PhobosTerrain
- Lurker
- ShieldFx
- RigBlockEntity
- net.minecraft.world.level.WorldGenLevel
- Ray
- MarsTerrain
- CleopatraGuardian
- DustParticles.java
- Art
- Override
- GantryRenderer.java
- net.minecraft.world.entity.LivingEntity
- Kind
- SpaceSuitItem.java
- net.minecraft.world.level.block.state.properties.BooleanProperty
- MercuryTerrain
- VenusTerrain
- ElectrolyzerScreen.java
- SphereMap
- .get
- ShipHud
- SpaceRSJei.java
- .block
- MachinePayload
- net.minecraft.world.level.block.state.BlockState
- Nav
- ClientShips.java
- net.minecraft.world.entity.EntityType
- .registerGoals
- net.minecraft.server.level.ServerLevel
- Plan
- net.minecraft.world.entity.Entity
- Shipyard.java
- GantryScreen
- net.minecraft.client.gui.GuiGraphicsExtractor
- ShipSync.java
- .register
- OxygenGeneratorBlockEntity
- ShipyardData
- org.joml.Vector3d
- ElectrolyzerBlockEntity
- CableBlock.java
- SpaceRS.java
- TankScreen.java
- GeneratorBlockEntity.java
- Override
- ShipRenderer.java
- CelestialBody.java
- EngineSound.java
- Slinger
- FrostEater
- BatteryBlockEntity
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- FuelTankBlockEntity
- SulfurMineLayout
- .postProcess
- .height
- ServerGamePacketListenerAccessor.java
- .postProcess
- EnvironmentAttributeSystemMixin.java
- .postProcess
- com.geckolib.animatable.instance.AnimatableInstanceCache
- com.mojang.blaze3d.vertex.VertexConsumer
- GantryRenderer
- Hopper
- .tick
- RefineryLayout
- MagmaAltarBlock
- net.minecraft.world.level.block.Block
- .bump
- org.joml.Vector3d
- NoiseBasedChunkGeneratorMixin.java
- Seat
- Plan
- net.minecraft.world.item.ItemStack
- SulfurMineLayoutTest
- net.neoforged.neoforge.network.handling.IPayloadContext
- GeneratorBlock
- net.minecraft.world.level.block.LiquidBlock
- net.minecraft.world.entity.player.Inventory
- VenusSkyFx
- SuitSlot.java
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.world.item.Item
- .tick
- org.jspecify.annotations.Nullable
- .axis
- SeismicBlockEntity
- net.minecraft.core.BlockPos
- GantryBlock
- HeatShieldBlock

## God Nodes (most connected - your core abstractions)
1. `Content` - 186 edges
2. `JupiterArt` - 85 edges
3. `Ship` - 77 edges
4. `NavScreen` - 64 edges
5. `Kind` - 58 edges
6. `GantryBlockEntity` - 57 edges
7. `CleopatraGuardian` - 55 edges
8. `Shipyard` - 50 edges
9. `Art` - 48 edges
10. `Colossus` - 47 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Kind` --references--> `Plan`  [EXTRACTED]
  src/main/java/de/spacers/world/JupiterBuild.java → src/main/java/de/spacers/world/JupiterArt.java
- `Piece` --references--> `Plan`  [EXTRACTED]
  src/main/java/de/spacers/world/JupiterBuild.java → src/main/java/de/spacers/world/JupiterArt.java
- `JupiterProbeLayout` --implements--> `Plan`  [EXTRACTED]
  src/main/java/de/spacers/world/JupiterProbeLayout.java → src/main/java/de/spacers/world/JupiterArt.java
- `LightningStationLayout` --implements--> `Plan`  [EXTRACTED]
  src/main/java/de/spacers/world/LightningStationLayout.java → src/main/java/de/spacers/world/JupiterArt.java

## Import Cycles
- None detected.

## Communities (140 total, 84 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (4): ClientChunkCacheMixin, IrisMixin, MultiPlayerGameModeMixin, PlayerMixin

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Override"
Cohesion: 0.06
Nodes (5): Brood, Jelly, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, Runner, VentGoal

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (58): JupiterArt, ACCENT, AIR, BAND, BARREL, BARS, BATTERY_NEG, BATTERY_POS (+50 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 12 - "Override"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "identifier"
Cohesion: 0.07
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (6): Approach, ApproachTest, MagmaChamberTest, MarsCavesTest, MarsTerrainTest, VenusTerrainTest

### Community 19 - "TankSlots.java"
Cohesion: 0.09
Nodes (3): SuitSlot, Container, TankSlots

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (5): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "ServerTests.java"
Cohesion: 0.05
Nodes (5): MothTests, ServerTests, Test, LowGravity, LowGravityTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "com.mojang.serialization.MapCodec"
Cohesion: 0.08
Nodes (9): OilField, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, Mars, SulfurMine (+1 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.09
Nodes (5): Piece, Frame, Piece, Piece, Piece

### Community 38 - "MarsTerrain"
Cohesion: 0.14
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "DustParticles.java"
Cohesion: 0.05
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.08
Nodes (4): Moth, LightGoal, RestGoal, Roller

### Community 43 - "GantryRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 46 - "Kind"
Cohesion: 0.17
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 47 - "SpaceSuitItem.java"
Cohesion: 0.18
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 48 - "net.minecraft.world.level.block.state.properties.BooleanProperty"
Cohesion: 0.13
Nodes (3): OxygenGeneratorBlock, ElectrolyzerBlock, SeleniteBlock

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 52 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 53 - ".get"
Cohesion: 0.13
Nodes (5): GasScoop, JupiterHazards, ShipSync, Ride, Move

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 58 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.07
Nodes (5): RigBlock, CasingBlock, CockpitBlock, RefineryBurnerBlock, AcidVentBlock

### Community 60 - "ClientShips.java"
Cohesion: 0.16
Nodes (3): ClientShips, MinecraftMixin, SoundEngineMixin

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.09
Nodes (3): DungeonMob, PhobosMob, VenusMob

### Community 62 - ".registerGoals"
Cohesion: 0.17
Nodes (5): LookAtPlayerGoal, MeleeAttackGoal, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.13
Nodes (6): ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.14
Nodes (5): AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "Shipyard.java"
Cohesion: 0.10
Nodes (10): ChunkGeneratorMixin, ChunkMapMixin, ContainerOpenersCounterMixin, ItemMixin, LevelExtractorMixin, PlayerChunkSenderMixin, PlayerListMixin, ServerPlayerGameModeMixin (+2 more)

### Community 67 - "GantryScreen"
Cohesion: 0.16
Nodes (3): GantryScreen, Cube, ModernGui

### Community 76 - "CableBlock.java"
Cohesion: 0.15
Nodes (3): CableBlock, Face, Net

### Community 77 - "SpaceRS.java"
Cohesion: 0.05
Nodes (16): Air, Open, SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload (+8 more)

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.04
Nodes (9): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+1 more)

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, Heat, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 101 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.06
Nodes (4): FluidStacksResourceHandler, Entity, JumpDriveBlockEntity, Entity

### Community 104 - "Hopper"
Cohesion: 0.11
Nodes (4): Leap, Hopper, Leaper, LeapTest

### Community 110 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (6): OilSlickBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 113 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (8): SystemRenderer, Body, Autopilot, CelestialBody, Look, JumpCost, Space, JumpTest

### Community 119 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.12
Nodes (4): OxygenCandleItem, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 125 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.09
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 131 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.17
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

### Community 139 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (4): LightningCollectorBlock, Multiblock, CoreSummonerBlock, DustWebBlock

## Knowledge Gaps
- **236 isolated node(s):** `NONE`, `AIR`, `HULL`, `FLOOR`, `GLASS` (+231 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 624 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **84 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `Override`, `net.minecraft.world.item.Item`, `HeatShieldBlockEntity.java`, `org.jspecify.annotations.Nullable`, `net.minecraft.core.BlockPos`, `Override`, `GantryBlock`, `identifier`, `net.minecraft.sounds.SoundEvent`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `net.minecraft.world.phys.Vec3`, `Override`, `ServerTests.java`, `GantryBlockEntity`, `com.mojang.serialization.MapCodec`, `Lurker`, `RigBlockEntity`, `Ray`, `CleopatraGuardian`, `DustParticles.java`, `Override`, `GantryRenderer.java`, `net.minecraft.world.entity.LivingEntity`, `SpaceRSClient.java`, `ElectrolyzerScreen.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.EntityType`, `ShipSync.java`, `SpaceRS.java`, `Override`, `Slinger`, `FrostEater`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Hopper`, `net.minecraft.world.level.block.Block`, `net.minecraft.util.RandomSource`, `NavScreen.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.item.ItemStack`, `net.minecraft.world.level.block.LiquidBlock`, `net.minecraft.world.entity.player.Inventory`?**
  _High betweenness centrality (0.101) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _236 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Plan`, `TankerWreckLayout`, `RefineryLayout`, `Kind`, `Plan`, `.block`, `.hash`, `JupiterAir`?**
  _High betweenness centrality (0.049) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.injection.Inject` be split into smaller, more focused modules?**
  _Cohesion score 0.09435707678075855 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `assertequals`, `SulfurMineLayout`, `net.minecraft.util.RandomSource`, `.postProcess`, `SulfurMineLayoutTest`, `SulfurMineLayout`, `com.mojang.serialization.MapCodec`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.05706760316066725 - nodes in this community are weakly interconnected._