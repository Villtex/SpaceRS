# Werkzeuge, Skills und Plugins für SpaceRS

Stand: 03.12.2026. Noch nichts davon ist ins Repo übernommen – das passiert in Meilenstein M0, sobald der Entwurf
steht (`ENTWURF.md`).

## 1. Aus eigenen Repos übernehmen (größter Gewinn)

SQ-Nuclear-263 und HeroMC laufen auf **26.3 mit denselben Werkzeugen** und haben schon geprüftes 26.3-Wissen als
Projekt-Skills. Für SpaceRS passen (Quelle in Klammern; „anpassen“ = Port-spezifische Teile entfernen):

| Skill / Datei | Wofür in SpaceRS | Quelle |
|---|---|---|
| `api-263-lookup` | Signaturen und Vanilla-Daten von 26.3 nachschlagen statt raten | SQ (neuer) |
| `client-render-263` + `render-api-263` | Submit-Pipeline, Render-States, GUI-Extraktion, Partikel – Grundlage für Schiffs- und Planeten-Renderer | SQ |
| `geckolib-entities-263` | GeckoLib 5.5.7: Anzüge, Triebwerke, Kreaturen, Entities, ValueInput/ValueOutput | SQ |
| `menu-gui-263` | Menüs, Payloads Client↔Server, ModConfigSpec, Attachments (Sauerstoff, Anzugdaten) | SQ |
| `transfer-capabilities-263` | Energie, Flüssigkeiten (Treibstoff!), Items über die NeoForge-Transfer-API | SQ |
| `data-263` (anpassen) | JSON-Formate von 26.3, Serverstart als Datentest | SQ |
| `integrated-263` (anpassen) | Biome über TerraBlender, Oberflächenregeln, Strukturen – für Planeten-Welten | HeroMC |
| `headless-client` | Testclient im Cloud-Container ohne Bildschirm, Screenshots von Renderer/HUD | SQ |
| `server-tests-263` + `tools/rcon.py` | Verhalten am Testserver per RCON, FakePlayer, GameTests | SQ |
| `tools/terrain_map.py` | Höhenbild gespeicherten Geländes von oben, Block markieren (17l) | – |
| `tools/VoxelView.java`, `tools/junit_quick.sh` | Bauplan ohne Spiel ansehen, reine JUnit-Klassen in Sekunden (13zz10) | – |
| `graphify` + Hooks in `.claude/settings.json` | Wissensgraph des Codes, spart Tokens bei Code-Fragen | SQ/HeroMC |
| Agent `log-reader` (Haiku) | Logs/Crash-Reports filtern | SQ/HeroMC |
| `.mcp.json` → `@mcdxai/minecraft-dev-mcp` | Minecraft-Quellcode dekompilieren/durchsuchen, Mod-Jars analysieren | SQ/HeroMC |
| `build.gradle`, `settings.gradle`, `gradle.properties` | ModDevGradle-2.0.148-Gerüst für 26.3 (ohne wip-Teil) | SQ |
| CLAUDE.md-Abschnitte „Tokens sparen“, „Branches“, „Skills anlegen“ | Arbeitsweise wie in den anderen Repos | SQ/HeroMC |

Nicht übernehmen: `port-1211-263`, `port-rules-263`, Port-Skripte (`neo_to_263.py`, `fix_by_errors.py` …) – SpaceRS ist
kein Port.

**Neue Skills, die beim Bauen entstehen sollten** (Regel „Skills anlegen“ wie in SQ/HeroMC): z. B. `ship-shipyard`
(Werft, Lage, Chunk-Übertragung), `ship-physics` (Starrkörper, Kollision), `ship-render-263`, `space-dimensions`
(Höhengrenze, Systemraum, Einflug), `planet-datapack` (Planetendateien, Terrain).

## 2. Plugins und Dokumentation (schon verfügbar)

- **Plugin „Minecraft Modding“** (Anthropic-Verzeichnis) – ist in dieser Umgebung aktiv: 26.x-Versionstabelle
  (Java 25, Pack-Formate 26.3: Ressourcen 97 / Daten 121), javap-Methode, Validierungsreihenfolge, typische Abstürze.
- **Context7** (verbunden): NeoForge-Doku `/neoforged/documentation`, GeckoLib 5 `/websites/wiki_geckolib_geckolib5`.
- **Plugin „Ponytail“** (DietrichGebert/ponytail, MIT, v5.3.3) – „lazy senior dev“: einfachste Lösung, YAGNI,
  Standardbibliothek zuerst. Projektweit aktiviert in `.claude/settings.json` (`extraKnownMarketplaces` +
  `enabledPlugins`), dazu ein SessionStart-Hook, der es in frischen Containern nachinstalliert. Hooks brauchen `node`
  (in der Cloud-Umgebung vorhanden). Befehle: `/ponytail`, `/ponytail-review`, `/ponytail-audit`, `/ponytail-debt`.
- **Plugin „Meta Discipline Physics“** (Anthropic-Verzeichnis, nicht installiert) – Skills zu klassischer Mechanik;
  höchstens hilfreich für Starrkörper-/Bahn-Mathematik. Optional.

## 3. Online gefunden (optional)

- **Blockbench-MCP** (z. B. jasonjgardner/blockbench-mcp-plugin, „Stonecut“ für GeckoLib-Modelle) – Claude baut und
  animiert Modelle direkt in Blockbench. Braucht die **Blockbench-Desktop-App auf deinem Rechner**, geht also nur in
  einer lokalen Claude-Code-Sitzung, nicht in der Cloud. Lohnt sich für Anzüge, Triebwerke, Kreaturen.
- **mcdev-mcp** (weikengchen) – Alternative zu minecraft-dev-mcp (Vineflower, Mojang-Namen).
- **Jahrome907/minecraft-codex-skills** (MIT) – allgemeine NeoForge/Fabric-Skills. Unsere eigenen 26.3-Skills sind
  spezifischer; höchstens als Ideenquelle.
- **jolt-jni** (MIT) – Java-Anbindung an die Jolt-Physik, falls die eigene Physik nicht reicht.

## 4. Umgebung für die Umsetzung

Seit 03.12.2026 erreicht auch die Umgebung „Default“ maven.neoforged.net, Modrinth (API und Maven), Mojang, Gradle,
Foojay und maven.blamejared.com (geprüft). CurseForge-Webseiten antworten mit 403 (Bot-Schutz), das stört den Build
nicht. Alternativ bleibt die Umgebung „HeroMC“ (unbeschränktes Netz).
Antwortet Maven Central mit 429 (gemeinsame Adresse der Cloud, 27.12.2026), hilft Googles offizieller Spiegel, nur im Container: in
`~/.gradle/init.d/central-mirror.gradle` alle Repositorys mit `https://repo.maven.apache.org/maven2` auf
`https://maven-central.storage-download.googleapis.com/maven2/` umstellen (`settingsEvaluated` und `allprojects`, je `buildscript` und `repositories`).
