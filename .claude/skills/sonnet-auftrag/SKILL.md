---
name: sonnet-auftrag
description: Einen Auftrag für eine Sonnet-Session schreiben (Opus plant, Sonnet baut) und ihn als Sonnet-Session abarbeiten. Greift, wenn eine Aufgabe mittelgroß und klar umrissen ist und ein Skill oder Muster sie abdeckt, und wenn der Nutzer sagt „Arbeite docs/auftraege/<datei>.md ab“.
---

# Aufträge für Sonnet

Ziel: Tokens sparen. Opus schreibt einen genauen Auftrag, eine **neue Session mit Sonnet** baut ihn, Opus prüft
bei Bedarf mit `/ponytail-review`. Der Nutzer will von Opus darauf hingewiesen werden, wann das passt (CLAUDE.md,
„Tokens sparen“).

## Wann ja, wann nein

- **Ja:** Daten/JSON (`data-263`), Blöcke/Items/Maschinen nach vorhandener Vorlage (`spacers-machines`), Menüs und
  Payloads (`menu-gui-263`), Texturen (`spacers-style`), RCON-Prüfungen (`server-tests-263`), mechanischer Umbau,
  Doku- und Statuspflege.
- **Nein (bleibt bei Opus):** Entwurfsentscheidungen, Planung eines Teils, Schiffsphysik, Render- und Sync-Fehler,
  Kreaturen- und Strukturentwürfe (Auswahl durch den Nutzer), Review.
- **Zu klein:** Was Opus in wenigen Schritten selbst erledigt, braucht keinen Auftrag.
- Lieber mehrere kleine Aufträge als einen großen. Ein ungenauer Auftrag kostet doppelt (Fehlversuch und Reparatur).

## Auftrag schreiben (Opus)

Datei `docs/auftraege/<teil-oder-thema>.md`, committen und pushen, dann dem Nutzer sagen:
„Neue Session mit Sonnet, Aufwand **<niedrig|mittel|hoch|extra hoch>** (beides über `/model` einstellen), Eingabe:
`Arbeite docs/auftraege/<datei>.md ab`.“ Den Aufwand **immer** nennen, mit einem halben Satz Begründung.

Aufwand wählen: **niedrig** für Daten/JSON, Texturen, Doku, rein mechanischen Umbau nach Vorlage; **mittel** für
neue Blöcke/Items/Maschinen/Menüs nach Vorlage mit etwas eigener Logik (Normalfall); **hoch** bei mehreren
zusammenhängenden Klassen oder kniffliger Logik; **extra hoch** (xhigh) bei großen Aufträgen mit viel
zusammenhängender Logik, die trotzdem klar beschrieben sind. Nie `max`. Braucht es mehr als extra hoch, ist es kein
Sonnet-Auftrag.

Vorlage:

```markdown
# Auftrag: <kurzer Titel>

Für: Sonnet, Aufwand <niedrig|mittel|hoch|extra hoch> (<warum>), neue Session. Erstellt: <Datum> von Opus.

## Ziel
<1–3 Sätze: was danach im Spiel geht>

## Zuerst lesen
- Skills: `<skill>`, `<skill>` (jede unbekannte 26.3-Signatur mit `api-263-lookup` prüfen, nie raten)
- Vorlage im Code: `<Datei>` (genauso aufbauen)
- Entwurf: `docs/ENTWURF.md` Abschnitt <n>

## Schritte
1. <konkret: Datei, Klasse, was hinein>
2. ...

## Nicht anfassen
- <Dateien/Systeme, die tabu sind>
- Keine Entwurfsentscheidungen: Ist etwas unklar, in `docs/TODO.md` notieren und den Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch
- <Prüfung: RCON-Befehl und erwartetes Ergebnis / Serverstart ohne Datenfehler>
- Status in `docs/PLAN.md`/`README.md` eingetragen (falls ein Teil fertig ist)

## Commit
`<deutscher Commit-Text>`; auf `main` pushen (Regeln in CLAUDE.md, Abschnitt „Branches“).
```

Genau sein bei: Dateipfaden, Namen (IDs, Klassen), Werten, der Prüfung. Was Sonnet nicht wissen kann
(Entscheidungen aus dem Gespräch mit dem Nutzer), muss im Auftrag stehen.

## Auftrag abarbeiten (Sonnet)

1. Auftragsdatei und die genannten Skills lesen, dann genau die Schritte. Nichts darüber hinaus.
2. Früh kompilieren (`CI=true ./gradlew compileJava -q > build.log 2>&1; grep -n 'error:' build.log | head`).
3. Hängt etwas fest (dreimal derselbe Fehler, Physik/Render-Problem): aufhören, den Stand committen, wenn er baut,
   und das Problem in `docs/TODO.md` beschreiben. Dem Nutzer sagen, dass Opus übernehmen soll.
4. Am Ende in der Auftragsdatei unten `## Ergebnis` ergänzen: was gebaut wurde, was offen ist. Committen, pushen.
