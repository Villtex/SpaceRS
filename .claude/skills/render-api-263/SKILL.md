---
name: render-api-263
description: "Nachschlagetabelle Render-API 26.3, wenn MultiBufferSource, RenderStateShard, BakedModel, Tesselator usw. aus Tutorials fehlen. Ergänzt client-render-263."
---

# Render-API 26.3: was Tutorials noch anders machen

Ergänzt `client-render-263` (Grundmuster Render-State/Submit, Welt-Overlays). Alles mit javap gegen
NeoForge 26.3.0.102 geprüft. Linke Spalte: was Tutorials und ältere Mods noch nutzen; rechte Spalte: 26.3.

## Grundregeln

- Beim Zeichnen nie direkt aus Block-Entity/Welt/Entity lesen: alles in `extractRenderState` in den State kopieren,
  `submit` zeichnet nur aus dem State (gezeichnet wird verzögert).
- Kein `MultiBufferSource`: Vertices über `collector.submitCustomGeometry(pose, renderType, (p, vc) -> …)` schreiben.
  26.3 duldet keine fehlenden Vertex-Attribute – alle Elemente des Formats setzen.
- Entity-Modelle: Werte, die früher vor `render` am Modell gesetzt wurden, gehören in den State und werden in
  `Model.setupAnim(state)` gelesen (sonst zeigen alle Entities die letzte Pose).
- Eigene Render-Typen (Textur-Hintergrund, Linien durch Wände, additiv, Rauch ohne Tiefenschreiben) als `RenderType`
  mit eigener Pipeline (Abschnitt „Eigene Pipeline“) in einer Klasse des Mods sammeln.

## Tabelle

| älter (Tutorials) | 26.3 |
|---|---|
| `LightTexture.FULL_BRIGHT/pack` | `net.minecraft.util.LightCoordsUtil.FULL_BRIGHT/pack` |
| `LevelRenderer.getLightColor(level, pos)` | `LightCoordsUtil.getLightCoords(level, pos)` |
| `camera.getPosition()` | `camera.position()`; im Render-State `cameraRenderState.pos` |
| `Direction.getNormal()` | `getUnitVec3i()` |
| `pose.mulPose(Axis.YP.rotationDegrees(a))` | `pose.rotateDegrees(Axis.YP, a)`; `rotate(Axis, rad)`, `rotate(Quaternionfc)` (`mulPose` nur noch `Matrix4fc`/`Transformation`) |
| `RenderType.lines()/text()/eyes()/entityTranslucentEmissive()` | `RenderTypes.*` (Paket `client.renderer.rendertype`); `entityCutoutNoCull` → `entityCutout` |
| `RenderType.textBackground()` | weg → eigene Pipeline oder `collector.submitTextBackground(pose, x0, y0, x1, y1, color, displayMode, light)` |
| `RenderType.create(.., CompositeState)` | `RenderType.create(name, RenderSetup.builder(pipeline).setLayeringTransform(..).sortOnUpload().createRenderSetup())` |
| `RenderSystem.enableBlend/depthMask`, `Tesselator`, `BufferUploader`, `VertexBuffer`, `ShaderInstance` | weg; Zustand in der Pipeline, Zeichnen über den Collector |
| `putBulkData(pose, quad, …)` | `vc.putBakedQuad(pose, quad, QuadInstance)` (`setColor`, `setLightCoords`, `setOverlayCoords`) |
| `BakedQuad.getVertices()` | Record: `position(i)`, `packedUV(i)` + `UVPair.unpackU/V`; Schatten `level.cardinalLighting().byFace(dir)` |
| `BakedModel` aus `ModelResourceLocation` | `StandaloneModelKey<BlockStateModelPart>`: `ModelEvent.RegisterStandalone.register(new StandaloneModelKey<>(id::toString), SimpleUnbakedStandaloneModel.simpleModelWrapper(id))`, `ModelManager.getStandaloneModel(key)` → `getQuads(dir|null)` |
| `BlockRenderDispatcher.renderSingleBlock` | `collector.submitBlockModel(pose, RenderTypes.cutoutMovingBlock(), parts, new int[0], light, overlay, 0)`; Teile: `getBlockStateModelSet().get(state).collectParts(rand, list)` |
| `RenderHighlightEvent.Block` | `ExtractBlockOutlineRenderStateEvent` (abbrechbar) |
| `levelRenderer.getFrustum()` | `ExtractLevelRenderStateEvent.getFrustum()` |
| `new DynamicTexture(w, h, calloc)` + `setFilter` | `new DynamicTexture(Supplier<String> name, w, h, calloc)` (schon NEAREST); `TextureManager.register(Identifier, tex)` mit fester ID |
| `NativeImage.setPixelRGBA/getPixelRGBA` | `setPixelABGR` / `getPixel` (ARGB) |
| `IClientFluidTypeExtensions` (Texturen) | `RegisterFluidModelsEvent.register(new FluidModel.Unbaked(new Material(still,false), new Material(flow,false), null, (FluidTintSource) s -> 0xFFFFFFFF), source, flowing)` |
| `TextureSheetParticle` | `SingleQuadParticle(level, x, y, z, sprite)` mit `getLayer()` (`SingleQuadParticle.Layer.TRANSLUCENT` …) |
| `ParticleProvider.createParticle(type, level, x..zd)` | `+ RandomSource` am Ende; Sprite `SpriteSet.get(RandomSource)`; `ParticleStatus` in `net.minecraft.server.level` |
| `player.swing(hand)` nach `InteractionResult` | `InteractionResult.Success.shouldSwing()`, `player.swing(hand, SwingAnimation.DEFAULT, true)` |
| `Blocks.GRAY_CONCRETE_POWDER`, `Items.RED_DYE` (Farbvarianten) | `Blocks.CONCRETE_POWDER.gray()`, `Items.DYE.red()` (`ColorCollection`; `TERRACOTTA`→`DYED_TERRACOTTA`, `SHULKER_BOX`→`DYED_SHULKER_BOX`, `CANDLE`→`DYED_CANDLE`) |
| `level.getSkyDarken(pt)` (float) | `level.environmentAttributes().getValue(EnvironmentAttributes.SKY_LIGHT_FACTOR, pos)` |
| `RenderSystem.getShaderFogColor/Start/End` | `levelRenderState.cameraRenderState.fogData` (`color`, `environmentalStart/End`, `renderDistanceStart/End`) |
| eigener `ParticleRenderType` | `new SingleQuadParticle.Layer(translucent, TextureAtlas.LOCATION_PARTICLES, pipeline, RenderPipelines.OIT_PARTICLE)` in `getLayer()` (eigener Shader: Abschnitt „Eigene Partikel-Pipeline“) |
| `IGeometryLoader`/`IDynamicBakedModel` (Modell je ModelData) | Blockstate-Modell: `RegisterBlockStateModels.registerModel(id, MapCodec)`, `CustomUnbakedBlockStateModel` (`resolveDependencies`, `bake(ModelBaker)` mit `SimpleModelWrapper.bake(baker, id, modelState)`), Ergebnis `DynamicBlockStateModel.collectParts(level, pos, state, rand, parts)`, Daten über `level.getModelData(pos)`; Vorlage HeroMC `mods/secretrooms/client/CamoModel` |
| `RegisterColorHandlersEvent.Block` (`BlockColor`) | `RegisterColorHandlersEvent.BlockTintSources.register(List<BlockTintSource>, blocks)` – Listenindex = Tint-Index, `colorInWorld(state, level, pos)` |
| `FallingBlockRenderer.render` | State `FallingBlockRenderState.movingBlockRenderState`, `collector.submitMovingBlock(pose, state, outlineColor)` |
| `Entity.noCulling` | Renderer: `affectedByCulling(entity) → false` |
| `in.forwardImpulse = 0; in.up = false …` | `in.keyPresses = Input.EMPTY` + `moveVector` (geschützt) |
| `Direction.getNearest(double, double, double)` / `getNormal()` | `getApproximateNearest(…)` / `getUnitVec3i()` |
| `LevelRenderer.addChainedFilledBoxVertices` | weg – sechs Vierecke selbst über `RenderTypes.debugQuads()` |

## GUI ohne Tiefenpuffer

Das 26.3-GUI sortiert die Elemente einer Ebene nach Scheren-Rechteck, Pipeline und Textur (stabil). Wer eine
Reihenfolge braucht (selbst projizierte 3D-Vorschau, z. B. Schiffsbauplan): hinten nach vorn sortieren und bei
jedem Pipeline-/Texturwechsel `g.nextStratum()`. Echte Tiefe gibt es nur in einem `PictureInPictureRenderer`
(`renderToTexture(state, PoseStack, SubmitNodeCollector)`, Ortho mit invertiertem Y, Pose: Mitte unten, Maß
`guiScale·scale`, z negiert; aus javap, noch nicht im Client erprobt) – registriert über `RegisterPictureInPictureRenderersEvent`.

## Himmel einfärben ohne `AFTER_SKY`-Puffer

Box um die Kamera mit halber `cameraRenderState.depthFar` (= 2× Sichtweite): liegt hinter allem Gelände und vor der
Fernebene; mit Tiefentest (ohne Schreiben) färbt sie nur den Himmel.

## Eigene Pipeline

```java
RenderPipeline P = RenderPipeline.builder(RenderPipelines.X_SNIPPET).withLocation(id)
    .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))     // ADDITIVE: BlendFunction.LIGHTNING
    .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, writeDepth)) // Optional.empty() = durch Wände
    .withCull(false).build();
// registrieren: RegisterRenderPipelinesEvent#registerPipeline(P)  (Mod-Bus)
```
- **Tiefentest ist umgekehrt** (Reverse-Z): altes `LEQUAL` → `GREATER_THAN_OR_EQUAL`.
- Paket der Pipeline-Klassen: `com.mojang.renderpearl.api.pipeline`.
- `RenderTypes.debugQuads()` = Position+Farbe, durchscheinend, ohne Culling, ohne Tiefe schreiben.

## Texturierte eigene Geometrie in der Welt (Position+Textur+Farbe; Teil 17j, `client/SystemRenderer`)

- Vanillas `RenderPipelines.CELESTIAL` passt nicht (nur `POSITION_TEX`, Matrizen der Himmelsbox). Stattdessen wie
  `DEBUG_QUADS` aufgebaut, mit Vanillas Shader `core/position_tex_color`:
  `RenderPipeline.builder(GLOBALS_SNIPPET).withBindGroupLayout(BindGroupLayouts.PROJECTION).withBindGroupLayout(DYNAMIC_TRANSFORMS)
  .withVertexShader("core/position_tex_color").withFragmentShader(…).withBindGroupLayout(SAMPLER0)
  .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR).withPrimitiveTopology(QUADS)…buildSnippet()`, daraus
  Pipelines mit verschiedenem `DepthStencilState` (registrieren). Textur am Render-Typ:
  `RenderSetup.builder(p).withTexture("Sampler0", id, () -> RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR))`.
- Reihenfolge auf dem Schirm bleibt nur **innerhalb eines Puffers** (ein Render-Typ, ohne `sortOnUpload`) sicher: mehrere
  Texturen deshalb als Atlas, Glühen/Halos als durchscheinende Flächen im selben Typ statt additiv in einem zweiten.

## Eigene Partikel-Pipeline (weiche, große Partikel; Teil 13b, `client/DustParticles`)

- Vanillas `shaders/core/particle.fsh` verwirft Pixel mit Alpha < 0,1: Große, weich auslaufende Partikel (Staubwolken)
  bekommen einen harten, gezackten Rand. Abhilfe: Kopie als `assets/<modid>/shaders/core/<name>.fsh` mit kleinerer
  Schwelle, dazu eigene Pipeline und **eigenes OIT-Set** (im Modus „Verbesserte Transparenz“ wirft
  `QuadParticleFeatureRenderer` sonst eine Exception, wenn `oitPipelineSet` null ist):
  ```java
  PIPELINE = RenderPipeline.builder(RenderPipelines.PARTICLE_SNIPPET).withLocation(id("pipeline/dust"))
      .withFragmentShader(id("core/dust")).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).build();
  OIT = OitPipelineSet.builder(id("dust"), RenderPipeline.builder(RenderPipelines.OIT_PARTICLE_SNIPPET)
      .withFragmentShader(id("core/dust"))).build();
  LAYER = new SingleQuadParticle.Layer(true, TextureAtlas.LOCATION_PARTICLES, PIPELINE, OIT);
  // Mod-Bus: RegisterRenderPipelinesEvent → registerPipeline(PIPELINE); registerOitPipelineSet(OIT)
  ```
- Fehler beim Shader landen nicht sichtbar im Log; zeichnet die eigene Ebene nichts, zuerst gegen
  `SingleQuadParticle.Layer.TRANSLUCENT` tauschen (zeigt, ob es an der Pipeline liegt) und einen veralteten Build
  ausschließen (Client neu starten).
- Der Partikel-Atlas filtert nächstgelegen: Stark vergrößerte Partikel brauchen große, glatte Texturen (128 px,
  Gauß-Abfall, siehe `tools/textures.py`, `dust()`), sonst sieht man Pixeltreppen.
- `level.addParticle` verwirft Partikel weiter als 32 Blöcke von der Kamera; `addAlwaysVisibleParticle` bzw.
  `new SimpleParticleType(true)` umgeht das (für Staubteufel in der Ferne).
- Strich-Partikel entlang der Flugbahn (Sandkörner): `extract(state, camera, partial)` überschreiben, Rotation von
  `getFacingCameraMode().setRotation(...)` holen, Position p und Geschwindigkeit v mit `rotation.transformInverse`
  in den Kamerarahmen, dann `rotation.rotateZ(atan2(v.y·d − p.y·v_d, v.x·d − p.x·v_d))` mit `d = |p.z|`,
  `v_d = sign(p.z)·v.z` und `extractRotatedQuad(...)` – so fliegen Körner auf die Kamera zu aus der Bildmitte heraus.
- Kamera am Client: `mc.gameRenderer.mainCamera()` (nicht `getMainCamera()`), Position `camera.position()`.

## Leuchtende Hüllen um etwas (Schildblase, Plasma; `client/ShieldFx`)

- Pipeline: `RenderPipeline.builder(RenderPipelines.LIGHTNING_SNIPPET)` (POSITION_COLOR, Quads) mit
  `new ColorTargetState(BlendFunction.LIGHTNING)` (additiv, Alpha = Stärke), `new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)`
  (Welt verdeckt, schreibt keine Tiefe) und `withCull(false)` (von innen sichtbar); `RenderType.create(name,
  RenderSetup.builder(P).sortOnUpload().createRenderSetup())`, Pipeline in `RegisterRenderPipelinesEvent` registrieren.
  Vanillas `RenderPipelines.LIGHTNING` schreibt Tiefe und cullt – nicht direkt nehmen.
- Gezeichnet im `SubmitCustomGeometryEvent` mit `submitCustomGeometry`, Fläche als Gitter (Ringe × Segmente) in einem
  eigenen Rahmen (Flugrichtung + zwei Seiten); Bewegung über `sin(k·s − ω·t)` in der Vertexfarbe.
- **Additiv sättigt vor hellem Himmel:** alle Ebenen (Vorder- und Rückseite zählen doppelt) addieren sich. Alpha
  klein halten (Grundwert ≈ 0,02–0,05, Spitzen ≈ 0,2–0,4) und mit `x³` für Kontrast; tags und nachts ansehen.

## Vertices

- Linien: Format `POSITION_COLOR_NORMAL_LINE_WIDTH`, Breite je Vertex `setLineWidth(f)` (Standard früher ≈ 2.5).
- Eigene `VertexConsumer`-Implementierungen brauchen zusätzlich `setColor(int)`, `setUv3`, `setLineWidth`.
- `SubmitCustomGeometryEvent` feuert nach allen Entity-/BE-Submits desselben Frames (`LevelRenderer.submitFeatures`);
  seine Pose ist kamerarelativ ohne Blickrichtung (keine view-Matrix mehr anwenden).
