---
name: menu-gui-263
description: Beim Schreiben von Menüs (AbstractContainerMenu), Container-Bildschirmen, Payloads zwischen Client und Server, Konfiguration (ModConfigSpec) und Spielerdaten (Attachments) für 26.3 benutzen. Greift bei Schiffskonsole, Werft-, Treibstoff- und Maschinen-GUIs von SpaceRS, Steuerpaketen für Schiffe und eigenen Rezepttypen mit Vorschau. Vorlage in HeroMC: mods/enchantingplus (eplus), mods/harkenscythe (Altar).
---

# Menü, Screen und Pakete in 26.3

Zeichnen im Screen (GuiGraphicsExtractor, Tooltips, Textfarben): Skill `client-render-263`. Hier: Logik und Daten.

## Menü

- `DeferredRegister.create(Registries.MENU, MODID)`, Typ mit Zusatzdaten:
  `IMenuTypeExtension.create((id, inv, buf) -> new MyMenu(id, inv, buf.readBlockPos()))`.
- Öffnen (Server): `serverPlayer.openMenu(new SimpleMenuProvider((id, inv, p) -> new MyMenu(id, inv, pos), title), buf -> buf.writeBlockPos(pos))`.
- `stillValid(ContainerLevelAccess.create(level, pos), player, block)`; `removed()` → `clearContainer(player, inv)`.
- `quickMoveStack` wird in einer Schleife aufgerufen, solange dasselbe Item zurückkommt.
- Kleine Knöpfe ohne Daten: Client `minecraft.gameMode.handleInventoryButtonClick(menu.containerId, id)`, Server
  `clickMenuButton(player, id)` (nur bei `player instanceof ServerPlayer` handeln).
- Zahlenwerte an den Screen (Energie, Temperatur, Fortschritt): `ContainerData` (`addDataSlots`) – nur 16 Bit je Slot;
  `long`/große Werte auf mehrere Slots verteilen oder eigene Payload.
- Inventar der Block-Entity im Menü: Slots auf einem `Container`; Transfer-API-Handler über
  `ResourceHandlerSlot` (NeoForge) – javap prüfen (Skill `transfer-capabilities-263`).

## Screen

- `AbstractContainerScreen`: Größe im Konstruktor `super(menu, inv, title, w, h)` (`imageWidth/Height` sind final).
- Registrieren: Mod-Bus `RegisterMenuScreensEvent` → `event.register(MENU.get(), MyScreen::new)` (nur im Client).
- `containerTick()` für zeitgesteuerte Updates; `init()` mit `addRenderableWidget(Button.builder(...).bounds(...).build())`.
- Ziehen/Regler: `mouseClicked` startet (gibt `true` zurück), `mouseDragged` bewegt, `mouseReleased` beendet. Zustand,
  den `containerTick` aus Menüdaten neu aufbaut, nach **Inhalt** vergleichen (`equals`, `ItemStack.matches`), sonst
  bricht jedes Slot-Update ein laufendes Ziehen ab.
- Knopf in eine Vanilla-GUI: `ScreenEvent.Init.Post` → `event.addListener(button)`.

## Payloads

- `record X(...) implements CustomPacketPayload` mit `Type` und `StreamCodec` (`StreamCodec.composite`,
  `ByteBufCodecs.*`, `StreamCodec.unit(INSTANCE)`).
- Mod-Bus `RegisterPayloadHandlersEvent`: `event.registrar("1").playToServer(TYPE, CODEC, handler)`; Server→Client
  ohne Handler (`playToClient(TYPE, CODEC)`), Handler im Client über `RegisterClientPayloadHandlersEvent.register(TYPE, handler)`.
- Senden: `ClientPacketDistributor.sendToServer(p)`, `PacketDistributor.sendToPlayer(serverPlayer, p)`,
  `sendToPlayersTrackingChunk`, `sendToPlayersNear`.
- **Server prüft alles neu** (Menü offen und gültig, Reichweite, Rechte am Gerät, Werte im erlaubten Bereich).
  Jede Payload, die ein Schiff oder Gerät steuert (Schub, Lenken, Docken), prüft, ob der Spieler es steuern darf und in Reichweite ist.
- Paketgrößen: große Daten (z. B. ganze Schiffs-Blockmuster) in Stücken senden.

## Konfiguration

- `ModConfigSpec` + `container.registerConfig(ModConfig.Type.X, SPEC[, "spacers-server.toml"])`.
- Es gibt in 26.3 **kein `SERVER`/`COMMON`**: `STARTUP` (beim Start gelesen, für alle gleich) oder `SYNCED`
  (Server-Werte, beim Login an Clients geschickt; Schubfaktoren, Treibstoffverbrauch, Flugmodell-Werte).
  `CLIENT` bleibt. Vor dem Laden wirft `.get()`: mit `spec.isLoaded()` auf Standardwerte ausweichen.

## Spielerdaten und Weltdaten

- Entity-/Spielerdaten (Sauerstoff, Fortschritt, Schiffs-Besitz): Attachment
  `AttachmentType.builder(() -> def).serialize(CODEC.fieldOf("value")).copyOnDeath()`, Register
  `NeoForgeRegistries.Keys.ATTACHMENT_TYPES`; Sync an den Client: `.sync(StreamCodec)` (javap prüfen) oder Payload.
- Weltweite Daten (Schiffsregister, Teams): `SavedData` mit `SavedDataType(id, ctor, CODEC)` und
  `level.getDataStorage().computeIfAbsent(TYPE)` – in 26.3 mit Codec statt `save(CompoundTag)`.
- Item-Daten: eigene Datenkomponente (`persistent(CODEC)` + `networkSynchronized(STREAM_CODEC)`, wenn der Client sie liest).

## Eigener Rezepttyp mit Vorschau

- Typ + Serializer (Record aus `MapCodec` + `StreamCodec`), Rezepte als JSON. `placementInfo()` →
  `PlacementInfo.create(ingredient)` oder `NOT_PLACEABLE`, sonst warnt der Server „can't be placed“.
- Rezepte zum Client: `OnDatapackSyncEvent` → `event.sendRecipes(TYPE)`; Client: `RecipesReceivedEvent`
  (Priorität HIGHEST, vor JEI) zwischenspeichern. JEI-Kategorie mit `IRecipeHolderType`.
- Vom Server berechnete Werte über `ContainerData`, Knopf über `clickMenuButton` – oft keine eigenen Pakete nötig.

## Bildschirm ohne Menü, per Paket geöffnet (Seismik-Station, 06.12.2026)

- Reine Anzeige ohne Slots: Server schickt ein Paket (`playToClient`), Client-Handler öffnet `Screen` mit
  `Minecraft.getInstance().gui.setScreen(...)` (in 26.3 nicht mehr `mc.setScreen`; der offene ist `gui.screen()`).
  Aktualisieren: dasselbe Paket mit `open=false` an Spieler in der Nähe, der Handler ersetzt die Daten, wenn der
  offene Bildschirm zur selben Position gehört. Vorlage `client/SurveyScreen`, `oil/SurveyPayload`.
- Zeichnen in `extractRenderState(GuiGraphicsExtractor, mx, my, partial)` nach `super`; `isPauseScreen()` → false.
