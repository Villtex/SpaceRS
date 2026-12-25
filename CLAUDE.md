# SpaceRS – Hinweise für Claude

Überblick/Bauen: `README.md`; was gebaut wird: `docs/ENTWURF.md`; Teile: `docs/PLAN.md`; offene Punkte: `docs/TODO.md`;
Anmerkungen, Grenzen, Messwerte, kleine Festlegungen: `docs/NOTIZEN.md`; NeoForge und Fabric: `docs/FABRIC.md`.
Details zu Subagents, Sonnet-Aufträgen, Skills anlegen, graphify, Ponytail: `docs/ARBEITSWEISE.md` (bei Bedarf lesen).

## Grundregeln

- **Der Entwurf gilt** (`docs/ENTWURF.md` Abschnitt 10). Nicht stillschweigend abweichen. Was ändert, was gebaut wird,
  den Nutzer fragen; Umsetzungsdetails selbst festlegen und in `docs/ENTWURF.md` Abschnitt 12 mit Datum eintragen.
- **Planeten nur nach Absprache:** ohne vom Nutzer freigegebenen Steckbrief `docs/planeten/<name>.md` keine Dimension,
  kein Terrain, keine Werte (`docs/ENTWURF.md` 6.6).
- **Nutzerwünsche je Bereich stehen in Skills, vorher lesen:** Maschinen mit eigenem Modell → `spacers-style`
  („Große Maschinen“, vorher `tools/model_preview.py`, danach Testclient); Bauwerke → `spacers-structures`
  („Schön bauen“, danach im Testclient von drei Seiten ansehen); Mobs → `spacers-creatures`.
- **26.3 nachschlagen, nicht raten:** Signaturen mit Skill `api-263-lookup` (javap), Vanilla-Code über MCP
  `minecraft-dev`. Code aus Tutorials/anderen Mods (Starflight, VS2, Create) nie ungeprüft übernehmen.
- **Zwei Loader, ein Code** (NeoForge und Fabric): kein Loader-Import im gemeinsamen Code, jede Änderung auf beiden prüfen
  (`docs/FABRIC.md`, „Regeln für neuen Code“, vor neuen Anmeldungen, Ereignissen und Mixins lesen).
- **Fremder Code:** aus Sable und Valkyrien Skies nichts kopieren (Lizenz). MIT-Code nur mit Herkunftskommentar und
  Eintrag in `NOTICE.md`.
- **Einfach bauen** (Plugin `ponytail`): einfachste Lösung, nichts „für später“; Vanilla/NeoForge/JOML vor eigenem Code.
- **Sprache:** Doku und Commits Deutsch; Code, Kommentare, `en_us` Englisch, dazu `de_de`.
- Mod-ID `spacers`, Paket `de.spacers`. Pflicht-Abhängigkeit nur GeckoLib (auf Fabric dazu Fabric API); ohne JEI, Jade,
  CC:Tweaked, Sodium, Iris, Distant Horizons voll spielbar.

## Sparsam arbeiten

- Große Logs/Gradle-Ausgaben nie selbst ganz lesen: Subagent `log-reader` oder `grep`. Kompilieren:
  `CI=true ./gradlew compileJava -q > build.log 2>&1; grep -n 'error:' build.log | head`. runServer/runClient erst,
  wenn die Änderung fertig ist.
- Subagents ohne Rückfrage, wenn sie sparen; höchstens ein großer gleichzeitig; abgebrochene große nie fortsetzen.
- Opus weist den Nutzer von sich aus hin, wenn eine mittelgroße, klar umrissene Aufgabe zu Sonnet passt (Skill
  `sonnet-auftrag`, mit empfohlenem Aufwand). Neue, unabhängige Aufgabe = neue Session.
- Code-Fragen: erst `graphify query "<frage>"` (falls `graphify-out/graph.json` existiert), nach Codeänderungen
  `graphify update .`.

## Arbeitsweise

- **Zwischenstände im Chat** (Nutzer, 11.12.2026): nach jedem größeren Schritt kurz schreiben, was erledigt ist, was
  dabei herauskam (Messwerte, Probleme) und was als Nächstes kommt.
- „Starte Teil N“: in `docs/PLAN.md` „Regeln für jeden Teil“ und Teil N lesen, genau diesen abarbeiten, am Ende Status
  in `docs/PLAN.md` und `README.md`, committen, pushen, `/ponytail-review`.
- Vorlagen (lesend mit `add_repo`): `villtex/sq-nuclear-263` (Gerüst, Render, GameTests), `villtex/heromc`
  (Weltgenerierung, Biome, Entities).
- **TODO nur für echte Aufgaben** (Nutzer, 12.12.2026): in `docs/TODO.md` nur, was wirklich zu tun ist; Erledigtes
  sofort löschen. Anmerkungen, Aufgefallenes, bekannte Grenzen, Messwerte und Festlegungen nach `docs/NOTIZEN.md`.
- Wiederverwendbares Wissen selbstständig als Projekt-Skill festhalten (Regeln: `docs/ARBEITSWEISE.md`), Skill-
  Beschreibungen kurz halten (ein Satz).

## Branches

- Nur `main`, auch wenn die Umgebung einen anderen Branch zuweist; keine Session-Branches, keine Pull Requests.
- Start: `git fetch origin && git switch -C main origin/main`. Push: `git push origin HEAD:main`, nie Force; bei
  Ablehnung `git pull --rebase origin main`, neu bauen, erneut pushen.
- Nur pushen, was baut (`CI=true ./gradlew build`); Zwischenstände als „work in progress“ kennzeichnen.
