# Arbeitsweise für Claude-Sessions (Details)

Ausgelagert aus `CLAUDE.md`, damit neue Sessions weniger Kontext laden. Die Kurzfassung steht in `CLAUDE.md`.

## Tokens sparen

- Große Logs, Crash-Reports und Gradle-Ausgaben nie selbst komplett lesen. Dafür den Subagent `log-reader` (Haiku)
  oder gezieltes `grep`; nur deren Zusammenfassung weiterverwenden. Fehler analysieren und beheben bleibt Aufgabe der
  Hauptsession.
- Subagents sind erlaubt, ohne Rückfrage, wenn sie Zeit oder Kontext sparen: breite Suchen, Logs, unabhängige kleine
  Teilaufgaben, ein zweiter Blick auf ein kniffliges Problem. Modell und Aufwand pro Aufgabe wählen, nie den Aufwand
  `max`. Im Zweifel das kleinere Modell und den niedrigeren Aufwand, aber nicht so knapp, dass die Aufgabe wiederholt
  werden muss. Faustregel: Haiku, niedrig für Lesen und Zusammenfassen; Sonnet, niedrig bis mittel für mechanische
  Arbeit; Opus, mittel bis hoch für normale Arbeit; das stärkste Modell, hoch, für festgefahrene Fehler (Render-,
  Physik- und Synchronisationsfehler der Schiffe). Bei Subagents, die Code erkunden, die graphify-Regel in den Prompt
  übernehmen.
- **Höchstens ein großer Subagent gleichzeitig.** Parallel nur kleine, günstige Aufgaben.
- **Abgebrochene große Subagents nicht fortsetzen** (kein SendMessage nach einem Limit oder einer längeren Pause): Beim
  Fortsetzen wird der ganze Verlauf ohne Cache neu verarbeitet. Stattdessen den committeten Stand nehmen und mit einem
  neuen, kurzen Auftrag weiterarbeiten. Große Subagents sollen deshalb früh und oft committen und offene Aufgaben in
  `docs/TODO.md` notieren (Anmerkungen in `docs/NOTIZEN.md`).
- Kompilieren gezielt (`CI=true ./gradlew compileJava -q > build.log 2>&1`, dann `grep -n 'error:' build.log | head`),
  Testläufe (`./gradlew :runServer`, `runClient`) nur, wenn die Änderung dafür fertig ist, nicht nach jeder Kleinigkeit.
- Neue, unabhängige Aufgabe = neue Session. Lange Sessions werden mit jedem Schritt teurer.
- **Coding-Arbeit an Sonnet abgeben (Nutzerwunsch 09.12.2026):** Eine Opus-Session weist den Nutzer **von sich aus**
  darauf hin, wenn eine Aufgabe sich für Sonnet eignet: mittelgroß, klar umrissen, ein Muster oder Skill deckt sie ab
  (Daten/JSON, Blöcke/Items/Maschinen nach Vorlage, Texturen, Menüs, RCON-Prüfungen, mechanischer Umbau). Dann nicht
  selbst bauen, sondern anbieten, einen Auftrag nach Skill `sonnet-auftrag` in `docs/auftraege/` zu schreiben; dabei
  **immer den empfohlenen Aufwand** (niedrig/mittel/hoch/extra hoch) für Sonnet nennen. Bei Opus bleiben: Entwurf und
  Planung, Schiffsphysik/Render-/Sync-Fehler, Kreaturen- und Strukturentwürfe, Review. Kleine Aufgaben ohne Auftrag
  direkt erledigen (der Auftrag kostet mehr, als er spart).

## Skills anlegen

Wenn eine Arbeit Wissen hervorbringt, das künftige Sessions wieder brauchen, wird daraus selbstständig ein
Projekt-Skill unter `.claude/skills/<name>/SKILL.md`, ohne Nachfrage, gleich mitcommitten. Das gilt laufend: Sobald eine
Lösung lange gesucht werden musste, sofort festhalten. Am Ende jedes Teils prüfen, was davon in einen Skill gehört
(Wunsch des Nutzers: immer wieder neue nützliche Skills).

- **Anlegen, wenn:** dasselbe Vorgehen in mindestens zwei späteren Teilen gebraucht wird oder eine Lösung lange
  gesucht werden musste und wieder auftreten kann.
- **Nicht anlegen für:** Einmaliges, den Stand eines Teils (gehört in `docs/PLAN.md`), oder was schon in `CLAUDE.md`,
  `docs/PLAN.md` oder im Plugin-Skill `minecraft-modding` steht.
- **Erst prüfen, ob ein vorhandener Skill passt**, dann diesen erweitern statt einen neuen anzulegen.
- **Form:** kurz, höchstens etwa 150 Zeilen, konkrete Schritte, Dateipfade und Befehle. Im Frontmatter `name` und eine
  **kurze** `description` (ein Satz, höchstens etwa 160 Zeichen: Thema und Stichworte, wann er greift). Die
  Beschreibungen aller Skills werden bei jedem Sessionstart geladen; Details gehören in den Skill-Text.
  Neue API-Erkenntnisse mit `javap` geprüft eintragen, nicht vermutet.
- **Bestehende Projekt-Skills** in `README.md` unter „Aufbau“ kurz auflisten.

## graphify

Der Knowledge-Graph liegt in `graphify-out/` (deckt `src/` ab).

- Wenn `graphify-out/graph.json` existiert: vor dem ersten grep/Lesen für eine Code-Frage `graphify query "<frage>"`;
  diese Regel in jeden Subagent-Prompt übernehmen, der Code erkundet. Rohdateien nur für Zeilen lesen, die Graph oder
  ein früheres Lesen schon gefunden haben. `graphify path "<A>" "<B>"` für Beziehungen, `graphify explain "<begriff>"`.
- `graphify-out/wiki/index.md` (falls vorhanden) für breite Navigation; `graphify-out/GRAPH_REPORT.md` nur für
  Architektur-Überblick.
- Nach Codeänderungen `graphify update .` (nur AST, kostenlos). Ein committetes `graph.json` wird ganz neu geschrieben;
  großer Diff ist normal.

## Ponytail

Das Plugin wird über `.claude/settings.json` geladen (`enabledPlugins`, Marktplatz `DietrichGebert/ponytail`); ein
SessionStart-Hook installiert es nach, falls es in einem frischen Container fehlt (dann ab der nächsten Session aktiv).
Befehle: `/ponytail [lite|full|ultra|off]`, `/ponytail-review`, `/ponytail-audit`, `/ponytail-debt`. Am Ende eines
Teils `/ponytail-review` über die Änderungen laufen lassen.
