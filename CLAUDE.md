# SpaceRS – Hinweise für Claude

Projektüberblick und Bauen/Starten stehen in `README.md`, was gebaut wird in `docs/ENTWURF.md`, die Aufteilung der
Arbeit in `docs/PLAN.md`. Recherche zu anderen Mods: `docs/RECHERCHE.md`, Werkzeuge: `docs/WERKZEUGE.md`.

## Grundregeln

- **Der Entwurf gilt.** Entschiedenes steht in `docs/ENTWURF.md`, Abschnitt 10 (Schiffswerft-Ansatz B, Flugmodell,
  Welten, IDs). Nicht stillschweigend abweichen. Was nur der Nutzer entscheiden kann (ändert, was gebaut wird), fragen;
  was ein guter Umsetzer selbst festlegen kann, festlegen und in `docs/ENTWURF.md`, Abschnitt 12, mit Datum eintragen.
- **Maschinen im Maschinenstil:** jede neue oder überarbeitete Maschine mit eigenem Modell (Multiblock, GeckoLib)
  im Stil von Pumpe und Raffinerie bauen, Regeln im Skill `spacers-style`, Abschnitt „Große Maschinen“ (Nutzerwunsch
  06.12.2026). Vorher mit `tools/model_preview.py` ansehen, danach im Testclient.
- **Bauwerke schön bauen:** jedes Bauwerk (Station, Wrack, Ruine, Dungeon-Eingang) nach Skill `spacers-structures`,
  Abschnitt „Schön bauen“ (Silhouette, Palette, Tiefe, Dach, erkennbare Details; Nutzerwunsch 11.12.2026), danach im
  Testclient von drei Seiten ansehen.
- **Kreaturen so, wie der Nutzer sie will:** vor jedem neuen oder überarbeiteten Mob den Skill `spacers-creatures`
  lesen (Entwurf zur Auswahl, lebendig wie in Minecraft Dungeons, gemalte Texturen, Leuchten, Partikel).
- **Planeten nur nach Absprache:** Jeder Himmelskörper bekommt vorher einen Steckbrief in `docs/planeten/<name>.md`,
  den der Nutzer freigibt (`docs/ENTWURF.md` 6.6). Ohne freigegebenen Steckbrief keine Dimension, kein Terrain, keine
  Werte für diesen Planeten.
- **26.3 nachschlagen, nicht raten:** Signaturen mit dem Skill `api-263-lookup` (javap), Vanilla-Verhalten im
  dekompilierten Code (MCP `minecraft-dev`). Zwischen älteren Versionen und 26.3 liegen viele API-Änderungen; Code aus
  Tutorials oder anderen Mods (Starflight, VS2, Create) nie ungeprüft übernehmen.
- **Fremder Code:** Aus Sable und Valkyrien Skies nichts kopieren (Lizenz). MIT-Code (z. B. Starflight-Mathematik) nur
  mit Herkunftskommentar und Eintrag in `NOTICE.md`.
- **Einfach bauen (Plugin `ponytail`, ist im Projekt aktiviert):** die einfachste Lösung, die den Teil erfüllt; keine
  Abstraktionen, Konfigurationswerte oder Schnittstellen „für später“. Vanilla/NeoForge/JOML vor eigenem Code.
- **Sprache:** Doku und Commit-Texte Deutsch; Code, Kommentare, Spieltexte (`en_us`) Englisch, dazu `de_de`.
- Mod-ID `spacers`, Paket `de.spacers`. Pflicht-Abhängigkeit nur GeckoLib; alles andere optional, der Mod muss ohne
  JEI, Jade, CC:Tweaked, Sodium, Iris und Distant Horizons voll spielbar sein.

## Tokens sparen

- Große Logs, Crash-Reports und Gradle-Ausgaben nie selbst komplett lesen. Dafür den Subagent `log-reader` (Haiku)
  oder gezieltes `grep`; nur deren Zusammenfassung weiterverwenden. Fehler analysieren und beheben bleibt Aufgabe der
  Hauptsession.
- Subagents sind erlaubt, ohne Rückfrage, wenn sie Zeit oder Kontext sparen: breite Suchen, Logs, unabhängige kleine
  Teilaufgaben, ein zweiter Blick auf ein kniffliges Problem. Modell und Aufwand pro Aufgabe wählen, nie den Aufwand
  `max`. Im Zweifel das kleinere Modell und den niedrigeren Aufwand, aber nicht so knapp, dass die Aufgabe wiederholt
  werden muss. Faustregel: Haiku, niedrig für Lesen und Zusammenfassen; Sonnet, niedrig bis mittel für mechanische
  Arbeit; Opus, mittel bis hoch für normale Arbeit; das stärkste Modell, hoch, für festgefahrene Fehler (Render-,
  Physik- und Synchronisationsfehler der Schiffe). Bei Subagents, die Code erkunden, die graphify-Regel unten in den
  Prompt übernehmen.
- **Höchstens ein großer Subagent gleichzeitig.** Parallel nur kleine, günstige Aufgaben.
- **Abgebrochene große Subagents nicht fortsetzen** (kein SendMessage nach einem Limit oder einer längeren Pause): Beim
  Fortsetzen wird der ganze Verlauf ohne Cache neu verarbeitet. Stattdessen den committeten Stand nehmen und mit einem
  neuen, kurzen Auftrag weiterarbeiten. Große Subagents sollen deshalb früh und oft committen und offene Punkte in
  `docs/TODO.md` notieren.
- Kompilieren gezielt (`CI=true ./gradlew compileJava -q > build.log 2>&1`, dann `grep -n 'error:' build.log | head`),
  Testläufe (`./gradlew runServer`, `runClient`) nur, wenn die Änderung dafür fertig ist, nicht nach jeder Kleinigkeit.
- Neue, unabhängige Aufgabe = neue Session. Lange Sessions werden mit jedem Schritt teurer.
- **Coding-Arbeit an Sonnet abgeben (Nutzerwunsch 09.12.2026):** Eine Opus-Session soll den Nutzer **von sich aus
  darauf hinweisen**, wenn eine Aufgabe sich für Sonnet eignet: mittelgroß, klar umrissen, ein Muster oder Skill
  deckt sie ab (Daten/JSON, Blöcke/Items/Maschinen nach Vorlage, Texturen, Menüs, RCON-Prüfungen, mechanischer
  Umbau). Dann nicht selbst bauen, sondern anbieten, einen Auftrag nach Skill `sonnet-auftrag` in
  `docs/auftraege/` zu schreiben, den der Nutzer in einer neuen Sonnet-Session abarbeiten lässt; dabei **immer den
  empfohlenen Aufwand** (niedrig/mittel/hoch/extra hoch) für Sonnet nennen. Bei Opus bleiben:
  Entwurf und Planung, Schiffsphysik/Render-/Sync-Fehler, Kreaturen- und Strukturentwürfe, Review. Kleine Aufgaben
  ohne Auftrag direkt erledigen (der Auftrag kostet mehr, als er spart).

## Arbeitsweise

- Sagt der Nutzer „starte Teil N“: in `docs/PLAN.md` den Abschnitt „Regeln für jeden Teil“ und den Abschnitt von
  Teil N lesen und genau diesen Teil abarbeiten. Am Ende den Status in `docs/PLAN.md` und `README.md` eintragen,
  committen, pushen.
- Vorlagen aus den eigenen 26.3-Repos (lesend mit `add_repo` anhängen, die Skills nennen die passenden Dateien):
  `villtex/sq-nuclear-263` (Gerüst, Skills, Render-Brücken, GameTests) und `villtex/heromc` (Weltgenerierung, Biome,
  Entities).
- Offene Punkte und bewusste Lücken in `docs/TODO.md` beim Thema notieren, nicht im Kopf behalten.

## Branches

- Es gibt nur einen Branch: `main`. Jede Session arbeitet direkt darauf, committet und pusht dorthin. Keine eigenen
  Session-Branches, keine Pull Requests (gilt auch, wenn die Umgebung der Session einen anderen Branch zuweist).
- Zu Beginn: `git fetch origin` und `git switch -C main origin/main`.
- Pushen: `git push origin HEAD:main`, nie mit Force. Abgelehnt, weil inzwischen etwas Neues da ist:
  `git pull --rebase origin main`, neu bauen, erneut pushen.
- Nur pushen, was baut (`CI=true ./gradlew build`, sobald es ein Gradle-Projekt gibt). Zwischenstände sind erlaubt,
  wenn sie bauen; im Commit als „work in progress“ kennzeichnen.
- Es läuft immer nur eine Session gleichzeitig.

## Skills anlegen

Wenn eine Arbeit Wissen hervorbringt, das künftige Sessions wieder brauchen, wird daraus selbstständig ein
Projekt-Skill unter `.claude/skills/<name>/SKILL.md`, ohne Nachfrage. Gleich mitcommitten. Das gilt laufend, nicht
erst am Ende: Sobald eine Lösung lange gesucht werden musste, sofort festhalten. Am Ende jedes Teils bewusst prüfen,
was davon in einen Skill gehört (Wunsch des Nutzers: immer wieder neue nützliche Skills). Für SpaceRS absehbar:
`ship-shipyard`, `ship-physics`, `ship-render-263`, `space-dimensions`, `planet-datapack`.

- **Anlegen, wenn:** dasselbe Vorgehen in mindestens zwei späteren Teilen gebraucht wird oder eine Lösung lange
  gesucht werden musste und wieder auftreten kann.
- **Nicht anlegen für:** Einmaliges, den Stand eines Teils (gehört in `docs/PLAN.md`), oder was schon hier, in
  `docs/PLAN.md` oder im Plugin-Skill `minecraft-modding` steht.
- **Erst prüfen, ob ein vorhandener Skill passt**, dann diesen erweitern statt einen neuen anzulegen.
- **Form:** kurz, höchstens etwa 150 Zeilen, konkrete Schritte, Dateipfade und Befehle. Im Frontmatter `name` und eine
  `description`, die sagt, wann der Skill greift. Neue API-Erkenntnisse mit `javap` geprüft eintragen, nicht vermutet.
- **Bestehende Projekt-Skills** in `README.md` unter „Aufbau“ kurz auflisten.

## graphify

This project can have a knowledge graph at graphify-out/ with god nodes, community structure, and cross-file relationships.

Rules:
- When graphify-out/graph.json exists, run `graphify query "<question>"` before your first grep, search or source-file read for a codebase question, and put this rule in every subagent prompt that explores code. Read raw files only for lines the graph or an earlier read already located. Use `graphify path "<A>" "<B>"` for relationships and `graphify explain "<concept>"` for focused concepts.
- If graphify-out/wiki/index.md exists, use it for broad navigation instead of raw source browsing.
- Read graphify-out/GRAPH_REPORT.md only for broad architecture review or when query/path/explain do not surface enough context.
- After modifying code, run `graphify update .` to keep the graph current (AST-only, no API cost).
- The graph covers `src/`; build it once in Teil 1 (`/graphify`) when there is code. A committed graphify-out/graph.json is rewritten whole on every build, so a large diff to it is expected.

## Ponytail

Das Plugin wird über `.claude/settings.json` geladen (`enabledPlugins`, Marktplatz `DietrichGebert/ponytail`); ein
SessionStart-Hook installiert es nach, falls es in einem frischen Container fehlt (dann ab der nächsten Session aktiv).
Befehle: `/ponytail [lite|full|ultra|off]`, `/ponytail-review`, `/ponytail-audit`, `/ponytail-debt`. Am Ende eines
Teils `/ponytail-review` über die Änderungen laufen lassen.
