# SpaceRS auf NeoForge und Fabric

**Der Port ist fertig (25.12.2026):** ein Code, zwei Jars, beide in frischer Installation geprüft. Für neue Arbeit zählt nur der nächste
Abschnitt; der Plan darunter (Abschnitte 1 bis 7) bleibt als Verlauf stehen.

## Regeln für neuen Code

- **Kein NeoForge- und kein Fabric-Import im gemeinsamen Code** (`src/main` ohne `de/spacers/neoforge/`); der Fabric-Compiler merkt NeoForge,
  `CI=true ./gradlew build` baut beide.
- **Beide Loader prüfen:** GameTests auf beiden (Skill `server-tests-263`, „Beide Loader prüfen“), nach Mixin-Änderungen `tools/mixin_check.py`,
  Bilder nur bei Client-Änderungen (`tools/duo.py`, Skill `headless-client`).
- Entsprechungen NeoForge↔Fabric und Fallen: Skill `api-263-lookup`; Speicher: `transfer-capabilities-263`; Client: `client-render-263`;
  Trefferzonen: `spacers-creatures`; Atmen und Flüssigkeiten: `life-support`.

Braucht etwas den Loader, in dieser Reihenfolge:

1. Geht es mit Vanilla auf beiden Loadern? Dann so, ohne Naht.
2. Greift ein gemeinsames Mixin auf beiden? Dann eines in `de.spacers.mixin`.
3. Sonst `Platform` (Interface im gemeinsamen Code, je Loader eine Klasse, `Platform.set(…)` als erste Zeile im Start).
   Kein `ServiceLoader`: Seine Datei in `src/main/resources` läge auch im Fabric-Jar.

Ereignisse, die beide Loader haben, ruft jeder aus seiner Einstiegsklasse in `platform/Hooks`
(`levelTick`, `breathe`, `breakBlock`, `payloads`); neue Ticks, Pakete und Atem-Regeln dort eintragen. Pakete senden mit
`platform/Net` (reines Vanilla). Loader-Dienste (Spielerdaten, Flaschen-Anhang, Tickets, Konfig, FakePlayer):
`platform/Platform`. `Player.tick` auf dem Server: `PlayerMixin` (`Weightless`, `Europa`).

Was NeoForge in Spielstände schreibt (Anhänge, `getPersistentData`, Tickets), nie durch etwas anderes ersetzen (alte Welten verlören Daten).

Nichts aus NeoForge kopieren (LGPL), auch keine nachgebauten Klassen unter `net.neoforged.*`.

Anmelden:

- Neues kommt in `Content` über `platform/Registrar` (Blöcke `Registrar.Blocks`, Items `Registrar.Items`), Attribute in
  `Content.attributes`, Spawn-Regeln in `Content.spawns`, Test-Funktionen über einen `Registrar` in der Testklasse. Nie
  `DeferredRegister` im gemeinsamen Code. `Reg<T>` ist kein `Holder`: `state.is(X.get())`.
- Fabric ordnet nichts selbst: neue Registry-Art in `SpaceRSFabric.ORDER` eintragen, wenn ein anderer Eintrag sie beim
  Erzeugen braucht.
- Blockzustände, Flüssigkeitszustände und `Item.BY_BLOCK` trägt Fabric API nach (`registry-sync`, `BootstrapMixin`).
- Flüssigkeiten: `FluidSpec` in `Content`, Werte nur dort; `FluidType` nur in `neoforge/NeoFluids`, im gemeinsamen Code
  nach Tag fragen.

Versionen auf Fabric: Loom-Plugin `net.fabricmc.fabric-loom` 1.17.21 (nicht `fabric-loom`, nicht `…-remap`), Loader 0.20.1, Fabric API
0.170.0+26.3, GeckoLib `maven.modrinth:geckolib:kSxHvs99`, JEI `maven.modrinth:jei:E9rh5OqA`, Iris
`maven.modrinth:iris:fvZhQOqk`, Energie `teamreborn:energy:5.0.0` (`maven.fabricmc.net`; **nicht** Modrinth `energy`).
Mojang-Namen, kein `mappings`, kein `remapJar`, `implementation` statt `modImplementation`.

# Verlauf: Plan und Teile

Vom Nutzer am 25.12.2026 freigegeben (Entscheidungen: Abschnitt 6).

## 1. Kurzfassung

- **Machbar und überschaubar.** Fabric und NeoForge nutzen auf 26.3 dieselben Mojang-Namen. Es ist kein Versionssprung,
  nur die Loader-Schicht wird getauscht. Terrain, Bauwerke, Schiffsphysik, Kreaturen, Texturen und Daten bleiben gleich.
- **Ein Code, zwei Jars**, keine Fabric-Kopie: Eine Kopie müsste jeden neuen Teil doppelt bekommen.
- **Eigener Branch ja, aber nur für den Umbau.** Nach jedem Teil zurück nach `main`, am Ende löschen (Abschnitt 4).
- Vier echte Brocken: Boss-Trefferzonen, Atmen/Ertrinken, Nebel, Energie/Flüssigkeiten. Der Rest ist Fleißarbeit.

## 2. Was gemessen wurde

Der ganze Quellcode wurde probeweise gegen Vanilla 26.3 + Fabric API 0.170.0 + GeckoLib-Fabric 5.5.7 kompiliert.

| Messung | Ergebnis |
|---|---|
| Java-Dateien gesamt / mit NeoForge-Import | 370 / 89 |
| Versteckte Abhängigkeiten (NeoForge-API daneben gelegt, nur Vanilla ungepatcht) | 123 Fehler in 41 Dateien |
| davon Zugriffsrechte und Konstruktoren in `Content`/`SpaceRSClient` | 43, je eine Zeile |
| Mixin-Einsprungpunkte in Vanilla (`tools/mixin_check.py`) | 51 geprüft, 1 fehlt (`SoundEngineMixin`) |
| Gemeinsamer Code, der Client-Klassen von SpaceRS nennt | keiner; der Server lässt sich zuerst portieren |
| Daten mit Loader-Bezug | 17 Biom-Modifier (nur Ordner und Typname ändern), sonst nichts |
| ModDevGradle 2.0.148 und Loom 1.17.21 in einem Gradle-Build (9.9.0) | wird konfiguriert, Trockenlauf grün |

**Nicht** geprüft: Start im Spiel, Verhalten, Darstellung. „Kompiliert“ sagt darüber nichts.

### Aufwand je Thema

| Thema | Umfang heute | Auf Fabric |
|---|---|---|
| Registrierung | 369 Zeilen, fast alle in `Content` | kleine eigene Hülle mit gleichen Methodennamen, Aufrufe bleiben |
| Energie, Flüssigkeiten, Items | 144 Zeilen, 24 Dateien | Fabric Transfer API (gleiches Transaktionsprinzip) + Team Reborn Energy |
| Netzwerk | 36 Zeilen | direkte Entsprechung |
| Ticks, Login, Chunks, Befehle | rund 30 Zeilen | direkte Entsprechung |
| Rendern im Level | 23 Zeilen, 11 Dateien | `LevelExtractionEvents.END_EXTRACTION`, `LevelRenderEvents.COLLECT_SUBMITS` |
| **Nebel** (`ViewportEvent`) | 15 Zeilen, 8 Dateien | **kein Ereignis**, Mixin in `FogRenderer` |
| **Atmen, Ertrinken** | 5 Dateien | **kein Ereignis**, Mixin in `LivingEntity.baseTick` |
| **Trefferzonen** (`PartEntity`) | 8 Kreaturen in 7 Dateien | **gibt es nicht**, Vanilla kennt nur Drachenteile; mehrere Mixins |
| Methan und Öl (`FluidType`) | 6 Flüssigkeiten | `FluidBehavior` je Tag; Items in Methan per Mixin |

## 3. Was den Port erleichtert

| Fund | Nutzen | Entscheidung |
|---|---|---|
| GeckoLib 5.5.7, JEI, Jade, Iris, Sodium, CC:Tweaked, Distant Horizons für Fabric 26.3 | keine Abhängigkeit fehlt | gleiche Rollen wie bisher |
| Fabric API 0.170.0+26.3 (Apache-2.0) | deckt fast alle genutzten Ereignisse ab, auch Biom-Modifier als JSON | **Pflicht-Abhängigkeit** (Frage 2) |
| Team Reborn Energy 5.0.0 (MIT, `maven.fabricmc.net`) | Energie-Standard auf Fabric | einbetten (`include`), Eintrag in `NOTICE.md`. Achtung: Modrinth-Projekt `energy` ist ein Essens-Mod |
| MultiLoader-Template (CC0) | zeigt Loom + ModDevGradle in einem Repo | nur als Vorlage für den Build; steht schon auf 26.4.1 |
| Fabric Client-GameTests (`takeScreenshot`) | Bildschirmfotos ohne xdotool | nicht gebraucht, `tools/duo.py` fotografiert beide Loader |
| `tools/mixin_check.py` (neu) | findet Mixins, die nur mit NeoForge greifen, in 10 s | vor jedem Fabric-Start |
| Plugin-Skill `minecraft-modding` | Porting-Tabelle, Prüfreihenfolge | ergänzend zu `fabric-port-263` |
| Forge Config API Port 26.3.1 (MPL-2.0) | `ModConfigSpec` auf Fabric | nein, wir haben genau **einen** Konfigurationswert |
| Architectury API | gemeinsame Ereignisse | nein, weitere Pflicht-Abhängigkeit |
| Porting Lib | NeoForge-API auf Fabric | nein, kein Build für 26.3 |
| Kilt, Sinytra Connector | Mods ohne Port laden | nein: Kilt endet bei 1.21.1, Connector geht nur in die andere Richtung |

## 4. Aufbau und Branch

```
build.gradle, src/main/…             bleibt: gemeinsamer Code und NeoForge-Build
src/main/java/de/spacers/neoforge/   neu: alles mit net.neoforged-Import
fabric/build.gradle                  neu: Loom; nimmt src/main ohne neoforge/ und NeoForge-Metadaten dazu
fabric/src/main/…                    neu: net.fabricmc-Code, fabric.mod.json, Class Tweaker, Mixins nur für Fabric
```

- **Keine Datei wandert nach `common/`.** Pfade in Skills, Doku und Wissensgraph bleiben gültig, offene Arbeit an `main`
  lässt sich zusammenführen. Der Fabric-Compiler überwacht, dass gemeinsamer Code NeoForge nicht nennt.
- Reihenfolge beim Ersetzen: **erst Vanilla** für beide, dann ein gemeinsames Mixin, erst zuletzt die Naht
  `de.spacers.platform.Platform` (ein Interface, je Loader eine Klasse, gesetzt in der ersten Zeile des Mod-Starts).
- **Branch** (seit F6 überholt, ganz in `main` enthalten, kann gelöscht werden): `claude/fabric-modloader-port-plan-8akaeg`, Ausnahme von „nur `main`“ (Nutzer, 25.12.2026). Grund: Ein halb
  umgebauter Teil darf `main` nicht blockieren, dort entstehen fast täglich Planeten-Teile.
  - Beginn jedes Teils: `git fetch origin && git merge origin/main`.
  - Ende jedes Teils: NeoForge-Build und alle GameTests grün → nach `main` zusammenführen. `Content.java` ändert sich
    ständig, ein langer Branch wäre bald nicht mehr zusammenzuführen.
- **Erst portieren, dann Version heben.** 26.4.1 ist erschienen; beides zugleich macht Fehler unauffindbar.

## 5. Teile

Aufruf in einer neuen Session: „Branch `claude/fabric-modloader-port-plan-8akaeg`: Starte Fabric Teil F1“.
Maßstab für NeoForge ist immer: alle GameTests und JUnit-Tests laufen wie vorher (Stand nach F5: 61 und 237).

### F1 – Gerüst: erledigt (25.12.2026)
- Nicht-Ziel „Fabric/Forge. Nur NeoForge.“ in `docs/ENTWURF.md` 3 ersetzen, Entscheidung in 10 eintragen.
- `fabric/` mit Loom, `fabric.mod.json`, Class Tweaker; Schalter `-Pfabric`; Einstiegsklassen nach `de.spacers.neoforge`.
- **Fertig:** NeoForge unverändert grün; `:fabric:compileJava -Pfabric` läuft durch bis zu den erwarteten Fehlern, Zahl
  notiert.
- **Ergebnis:** NeoForge grün (234 JUnit, 57 GameTests, Client bis zum Startbild mit allen SpaceRS-Tasten); das Jar hat nur
  die zwei neuen Einstiegsklassen mehr. Fabric: Modul, Metadaten und Class Tweaker stehen, **1210 Fehler in 99 Dateien** als
  Ausgangswert. `SpaceRSClient` bleibt bis F5 in `client/` und wird von `SpaceRSNeoForgeClient` aufgerufen.

**Gleichzeitig arbeiten:** Nur F2a und F3 gehen parallel, in zwei Sessions auf demselben Branch (Dateien getrennt, siehe
Auftrag F2a). Gepusht wird dabei nur, was auf NeoForge baut und alle GameTests besteht, denn jede Zusammenführung nach
`main` nimmt auch den Stand der anderen Session mit. Danach nacheinander: F2b, F4, F5, F6.

### F2a – Naht, Ereignisse, Netzwerk: erledigt (25.12.2026)
- Auftrag: `docs/auftraege/fabric-f2a-naht.md`.
- Auf NeoForge bleibt alles, was in Spielständen steht (Anhang der Flaschen, Spielerdaten, Tickets), wie es ist und kommt
  nur hinter die Naht. Der erste Plan wollte es durch Vanilla ersetzen; alte Welten hätten dabei Daten verloren.
- **Ergebnis:** NeoForge grün (234 JUnit, 57 GameTests); ein Spielstand von vorher lädt mit Schiff, Werft-Tickets, Flasche
  im Slot und Platz auf dem Schiff; am Testclient Flaschen-Reiter, Wassereimer, Ersticken, Beute beim Tod, dünnes Eis.
  Fabric: **1089 Fehler in 67 Dateien**, keiner in `fabric/` oder `platform/` (zusammen mit F3: 804 in 49, die übrigen dort kommen von `Content`);
  auf Fabric noch nichts gestartet.

### F2b – Registrierung: erledigt (25.12.2026)
- Auftrag (mit Ergebnis): `docs/auftraege/fabric-f2b-registrierung.md`.
- Eigene `Registrar`/`Reg` in `de.spacers.platform`; `Content` und die Test-Funktionen melden sich darüber an, NeoForge an
  `RegisterEvent`, Fabric in fester Reihenfolge in `SpaceRSFabric`. Flüssigkeiten: `FluidSpec`, `neoforge/NeoFluids`,
  `fabric/SpaceRSFluid`, Tag `spacers:methane`.
- **Ergebnis:** NeoForge grün (237 JUnit, 58 GameTests); Ids, Eigenschaften, Attribute, Spawn-Regeln und Tab-Reihenfolge
  wie vorher; ein Spielstand von vorher lädt; am Testclient Tab, Öl, Methan, Kerosin. Im gemeinsamen Code nur noch
  `PartEntity` aus NeoForge. Fabric: **300 Fehler in 42 Dateien** (vorher 804 in 49), keiner in `Content`, `fabric/`,
  `platform/`; auf Fabric noch nichts gestartet.

### F3 – Energie, Flüssigkeiten, Items: erledigt (25.12.2026)
- Eigene kleine Speicher für Energie und Flüssigkeit im gemeinsamen Code, je Loader ein Adapter nach außen.
  Eigene Naht `de.spacers.platform.Stores` (gesetzt wie `Platform`), damit F2a parallel laufen kann.
- Dateien: alle mit `transfer`, `capabilities` oder `fluids.FluidStack`, dazu `RigBlockEntity.name` ohne `getFluidType()`
  und `GeneratorBlockEntity.getLootContext`. In `Content` nur den Block mit `RegisterCapabilitiesEvent`.
- Intern bleibt mB. An der Fabric-Grenze umrechnen: 1 mB = 81 Droplets, Reste nie stillschweigend verlieren.
- Alte Spielstände auf NeoForge müssen laden: Speicherformat der Tanks und Akkus nicht ändern.
- **Fertig:** Maschinen-GameTests grün; JUnit für die Umrechnung; ein Spielstand von vorher behält Tank- und Akkustände.
- **Ergebnis:** `EnergyStore`, `FluidStore`, `Stores`, `Ports`, `Droplets` in `de.spacers.platform`, dazu `neoforge/NeoStores` und
  `fabric/FabricStores`. NeoForge grün: 237 JUnit, 58 GameTests (neu `store_transactions`: Abbruch lässt Akku, Tank und Raffinerie,
  wie sie waren). Welt vom alten Stand: alle 14 Maschinen mit ihren Ständen geladen. Fabric: 925 Fehler in 82 Dateien.
- F2b ruft in `SpaceRSFabric` die Anmeldung von `Content` **vor** `FabricStores.register()` auf.

### F4 – Server auf Fabric: erledigt (25.12.2026)
- Trefferzonen: `platform/BodyPart` ist die einzige Klasse, von der jeder Loader seine eigene Fassung hat (NeoForge erbt von `PartEntity`), die
  Kreaturen tragen `platform/Multipart`. Auf Fabric hält `PartLevel` die Teile je Welt, gefüllt aus `ServerEntityEvents`; Mixins in
  `de.spacers.fabric.mixin`: `Level` (Suche), `ServerLevel` (Ids), `Player` (Waffe), `ServerPlayer` (Zuschauer).
- Atmen und Ertrinken: `LivingEntityMixin` in `baseTick`. Flüssigkeiten: `FabricFluids` (`FluidBehavior`) und `ItemEntityMixin`; die Methan-Rechnung
  steht jetzt für beide in `world/Methane`. Biom-Modifier erzeugt `processResources` aus den NeoForge-Dateien.
- Client-Paket, `compat` und Client-Mixins sind in `fabric/build.gradle` bis F5 ausgeschlossen.
- **Ergebnis:** Fabric kompiliert ohne Fehler (vorher 300), der Server startet ohne Mixin- und Datenfehler. GameTests: 60 auf NeoForge, dieselben 60 und
  `suit_drops` auf Fabric; 237 JUnit. Zwei Server mit gleichem Weltseed nebeneinander: in zehn Dimensionen je 25 Chunks mit gleicher Anzahl jedes Blocks;
  Vakuum, Anzug, Tauchen auf Europa, Methan und Ertrinken auf den Tick gleich, gleiche Todesmeldungen; Schiff, Werft-Tickets und dichter Raum überstehen
  Neustart und Entladen. Nicht geprüft: alles mit einem echten Spieler (F5, F6).

### F5 – Client auf Fabric: erledigt (25.12.2026)
- Der gemeinsame Client-Code nennt keinen Loader mehr: `client/SpaceRSClient` hat je Anmeldung und Ereignis eine Methode, `SpaceRSNeoForgeClient` und
  `SpaceRSFabricClient` rufen sie auf. Nebel, Anzug und Jetpack kommen auf beiden aus gemeinsamen Mixins (`FogRendererMixin`, `AvatarRendererMixin`).
- Stehen auf Winde, Krustenfloß und Lichtdrache: `platform/Ride` mit `HumanoidMobRendererMixin`; Füttern des Floßes im Reiten: `ProjectileUtilMixin`
  (beide nur Fabric). Der Schalter `-Pfabric` ist weg, `./gradlew build` baut beide Jars.
- **Ergebnis:** Zwei Server und zwei Clients nebeneinander, gleicher Weltseed, rund 40 Bildpaare (`tools/duo.py`): Himmel und Nebel von Venus, Mars, Jupiter,
  Saturn, Uranus, Titan, Io, Ganymed, Europa, Ringen und Systemraum, Staubsturm, Anzug und Jetpack, Reiter, Schiff mit Wasser, gedrehter Umriss,
  Abbau-Risse, Piloten-HUD, Tasten, alle Maschinen, sechs Fenster, Partikel, vier Bosse: gleich. Trefferzonen am Client: gleiche Standhöhe auf der
  Kippscholle (201,9), gleicher Schaden (50 → 44,51). GameTests: 61 auf NeoForge, 62 auf Fabric; 237 JUnit.
- Nicht geprüft: Ton (im Container kein Gerät; `SoundEngineMixin` greift, gehört hat es niemand), Mitfahren und Dimensionswechsel mit Spieler, Winde, Hitzeschild-Plasma.

### F6 – Zusammenspiel und Abschluss: erledigt (25.12.2026)
- Echter Server mit Client: fliegen, mitfahren, Dimensionswechsel, neu einloggen. JEI, Jade, Sodium, Iris, DH.
- README; Regel für neue Teile in `CLAUDE.md`: kein NeoForge-Import im
  gemeinsamen Code, beide Loader prüfen. Letzte Zusammenführung, Branch löschen.
- **Fertig:** beide Release-Jars starten in frischer Installation.
- **Ergebnis:** `tools/fresh_install.py` legt je Loader Server und Client mit dem Release-Jar an; alles Folgende lief damit, auf beiden gleich:
  - Mit Tastatur von der Erde ins All und zurück (Pilot im Sitz), im Stehen Mond → All → Mond; der Mitfahrer behält seinen Platz auf 0,01 Blöcke genau,
    auch auf dem drehenden Schiff und nach Aus- und Einloggen (2,56 Blöcke zur Mitte vorher und nachher).
  - JEI 31.25 (Maschinenseiten, Rezepte, Suche), Jade 26.3.5 (Tank mit Inhalt, Schiffsblöcke), Sodium 0.9.4, Iris 1.12.3 mit Complementary r5.10.1 (Oberwelt,
    Mars; auf dem Mond aus), Distant Horizons 3.5.0 auf Server und Client: keine Mixin- und Ladefehler von uns ([Bild](bilder/fabric-f6-shader.png), links NeoForge).
  - Dabei gefunden und behoben: Der Pilot saß nach dem Einloggen auf keinem Loader wieder (Vanilla setzte ihn nach unserem Ereignis auf den mitgespeicherten
    alten Sitz), und auf Fabric fehlte das Ausloggen beim Stoppen des Servers. GameTest `pilot_returns`.
  - GameTests: 62 auf NeoForge, 63 auf Fabric; JUnit grün.
- **Nachgeprüft (25.12.2026), wieder mit den Release-Jars und auf beiden gleich:**
  - Ton: alle 19 Geräusche außer der Musik einzeln, dazu Triebwerk, Abbauen am Schiff, Winde, Umgebung auf Mond und Mars, als WAV aufgenommen und Pegel und Klangfarbe
    verglichen. Angehört hat sie niemand.
  - Winde: einsteigen, fahren, rufen, aussteigen, zu zweit; die Fahrer stehen. Hitzeschild: 38.000 FE je Eintritt, kein Block verbrannt, Plasma
    ([Bild](bilder/fabric-f6-plasma.png), links NeoForge).
  - Zwei Spieler: Pilot und stehender Mitfahrer im Flug und (nur Fabric) ins All, Abbau-Riss beim anderen sichtbar, Pilot loggt aus und wieder ein, während der andere
    weiterfliegt; sitzt inzwischen jemand am Steuer, steht er daneben (nur Fabric geprüft).
- CC:Tweaked wird nicht geprüft (Nutzer, 25.12.2026).

### Skills
`fabric-port-263` ist nach F6 aufgeteilt und gelöscht; wo was steht: „Regeln für neuen Code“ oben.

## 6. Entscheidungen (Nutzer, 25.12.2026)

1. **Beide Loader bleiben:** ein Code, zwei Jars.
2. **Fabric API** ist auf Fabric Pflicht, neben GeckoLib.
3. **Beginn sofort**, zwischen Uranus und dem nächsten Planeten.

## 7. Risiken

| Risiko | Gegenmittel |
|---|---|
| Trefferzonen verhalten sich anders (Treffer, Pfeile, Ids am Client) | früh in F4, GameTests der Bosse, am Client nachsehen |
| Mixins greifen, wirken aber anders, weil NeoForge die Stelle gepatcht hatte | GameTests auf beiden Loadern, Bildvergleich |
| Umrechnung mB/Droplets verliert oder verdoppelt Treibstoff | JUnit, abgelehnte Restmengen testen |
| Doppelter Prüfaufwand für jeden späteren Teil | GameTests auf beiden Loadern; Bildschirmfotos nur bei Client-Änderungen |
| Andere Fabric-Mods ändern dieselben Stellen | Mixins mit `@Inject`/`@WrapOperation`, kein `@Overwrite` |
