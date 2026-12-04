# SpaceRS

Weltraum-Mod für **Minecraft 26.3 / NeoForge**: Raumschiffe aus echten Blöcken bauen und damit ohne Auswahlmenü direkt
ins All und zu anderen Planeten fliegen.

**Stand:** Teil 5 (Physik) erledigt, Ansatz B (Schiffswerft) bestätigt: Schiffe werden per Befehl (`/spacers ship …`)
in eine Werft kopiert, ticken dort weiter und werden an ihrer Lage gezeichnet; man steht darauf, fährt mit, baut und
benutzt Kisten, ein zweiter Spieler sieht es. Losgelassene Schiffe fallen (Masse aus einer Dichtetabelle,
Schwerkraft, Luftwiderstand), landen auf dem Gelände und bleiben liegen, Mitfahrer landen mit
([Bild](docs/bilder/teil5-fall.png)). Offen aus Teil 2: die Sodium-Prüfung.

- [`docs/ENTWURF.md`](docs/ENTWURF.md) – grober Entwurf: Idee, Ziele, Ansätze für das Schiffssystem, Weltraum/Planeten,
  Inhalte, Technik, Meilensteine, offene Fragen
- [`docs/RECHERCHE.md`](docs/RECHERCHE.md) – andere Weltraum- und Schiffsbau-Mods, was es für 26.3 gibt, Quellen
- [`docs/WERKZEUGE.md`](docs/WERKZEUGE.md) – Skills aus SQ-Nuclear-263/HeroMC, Plugins, MCP-Server, Build-Umgebung
- [`docs/PLAN.md`](docs/PLAN.md) – Arbeitsplan in Teilen 0–15 mit Regeln und Status (Start: „starte Teil N“)
- [`CLAUDE.md`](CLAUDE.md) – Arbeitsweise für Claude (Regeln, Tokens sparen, Branch `main`, Skills anlegen)

Claude-Plugin **Ponytail** (einfachste Lösung, keine ungefragten Abstraktionen) ist in `.claude/settings.json`
für dieses Repo aktiviert und wird bei Bedarf beim Sessionstart nachinstalliert.

## Bauen und Starten

Java 25 lädt Gradle selbst (Foojay). Minecraft 26.3, NeoForge 26.3.0.119.

```bash
CI=true ./gradlew build        # Jar nach build/libs, JUnit-Tests (src/test)
./gradlew runServer            # Testserver in run/server (eula.txt mit eula=true anlegen)
./gradlew runClient            # Testclient in run/client; im Container ohne Bildschirm: Skill headless-client
./gradlew runGameTestServer    # GameTests (Namespace spacers), Bericht run/gametest/report.xml
```

## Aufbau

- `src/main/java/de/spacers/SpaceRS.java` – Hauptklasse (Mod-ID `spacers`); `src/test/java` – JUnit für reine Rechnungen
- `src/main/java/de/spacers/ship/` – Schiffe: Lage (`Pose`), Schiffsdaten je Dimension (`Ship`, `ShipyardData`),
  Werft (`Shipyard`), Befehle `/spacers ship …` (`ShipCommands`), Übertragung an Clients (`ShipSync`, `ShipsPayload`)
- `src/main/java/de/spacers/client/` – Client: Schiffe des Levels (`ClientShips`), Schiffs-Renderer (`ShipRenderer`)
- `src/main/java/de/spacers/mixin/` – Mixins (Werft-Chunks, Klicks, Kollision und Mitfahren), Konfiguration `spacers.mixins.json`
- `graphify-out/` – Wissensgraph des Codes (`graphify query "<frage>"`)
- `src/main/templates/META-INF/neoforge.mods.toml` – Vorlage, Werte aus `gradle.properties`
- `tools/rcon.py` – Befehle an einen laufenden Testserver senden
- `.mcp.json` – MCP-Server `minecraft-dev` (Minecraft-Quellcode dekompilieren und durchsuchen)
- `.claude/agents/log-reader.md` – Subagent (Haiku), der große Logs filtert

Projekt-Skills (`.claude/skills/`):

| Skill | Wofür |
|---|---|
| `api-263-lookup` | 26.3-Signaturen mit javap nachschlagen, Umbenennungen gegenüber älteren Versionen |
| `client-render-263` | Client-Code: Renderer, Bildschirme, HUD, Tasten |
| `render-api-263` | Render-API von 26.3: Submit-Pipeline, Render-States, eigene Pipelines |
| `geckolib-entities-263` | GeckoLib 5.5.x und Entities |
| `menu-gui-263` | Menüs, Payloads Client↔Server, ModConfigSpec, Attachments |
| `transfer-capabilities-263` | Energie, Flüssigkeiten, Items über die NeoForge-Transfer-API |
| `data-263` | JSON-Formate von 26.3 (Rezepte, Beute, Modelle, Weltgenerierung), Serverstart als Datentest |
| `headless-client` | Testclient im Container ohne Bildschirm, Screenshots, Eingaben mit xdotool |
| `server-tests-263` | Testserver per RCON, GameTests |
| `graphify` | Wissensgraph des Codes (`graphify-out/`) |
| `ship-shipyard` | Werft, Lage-Umrechnung, Zusammensetzen/Zerlegen, Werft-Chunks, Befehle `/spacers ship` |
| `ship-render-263` | Lage-Sync, Werft-Chunks an Spieler nahe am Schiff, Schiffs-Renderer (Mesh, Block-Entities), Klicks auf Schiffe |
| `ship-riding` | Entities auf Schiffen: Kollision, Mitfahren, Bewegungsprüfung, Ein-/Ausloggen, Zittern messen |
| `ship-physics` | Starrkörper (Masse, Schwerpunkt, Trägheit, Kräfte), Schwerkraft, Schiff gegen Gelände, Fall messen |
