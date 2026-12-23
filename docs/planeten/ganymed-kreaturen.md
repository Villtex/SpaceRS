# Entwurf: Kreaturen auf Ganymed (Teil 13zf)

Status: **freigegeben** (Nutzer, 23.12.2026: **alle vier Arten**, auch der Lichtdrachen), **gebaut 23.12.2026** (Umsetzung: `docs/ENTWURF.md` Abschnitt 12). Grundlage: Steckbrief [ganymed.md](ganymed.md), Entscheidung 2A (**zwei bis drei
Arten** um das Magnetfeld, kein Boss), nach dem Neubau des Geländes neu entworfen. Gebaut wird nach Skill `spacers-creatures`:
GeckoLib-Modell, gemalte Textur, Leuchten, Partikel. Beute nur aus vorhandenen Items.

**Leitidee:** Auf Ganymed gibt es zwei Kräfte, die sonst kein Mond hat: das **Magnetfeld** und den **zerbrochenen Boden**. Jede
Art lebt von einer davon und gehört zu genau einer Landschaft. Keine hat einen Körperbau, den es im Mod schon gibt.

## Kandidaten

| Kreatur | Lebensraum | Körper | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|---|
| **Kluftspanner** (friedlich, nützlich) | Klüfte der Eisbänder | **Lebende Hängematte:** ein breites, durchscheinendes Band zwischen zwei Ankerfüßen, die links und rechts in den Eiswänden sitzen. In der Mitte ein leuchtender Knoten als Herz | Spannt sich quer über die Kluft. Wer hineinstürzt, wird **weich aufgefangen**. Mit Schleimball gefüttert, spannt es sich und **schleudert den Spieler über den Rand hinauf** | 30 Leben, wehrt sich nicht | Faden, Schleimball |
| **Feilspan** (Hauptgegner) | Furchenland, Talböden; in der Station | **Schwarm aus Eisensplittern** ohne festen Körper, nur vom Magnetfeld gehalten. Drei Formen: liegender Igel, fliegender Speer, stehende Wand | Liegt als dunkles Häufchen im Staub. **Eisen zieht ihn an:** Wer Eisen trägt, wird doppelt so weit bemerkt; ein hingeworfener Eisenbarren lenkt ihn ab. Angriff als Speer. Harte Treffer zerstreuen ihn, dann liegt 3 s der Kern frei | 32 Leben, 6 Schaden; zerstreut doppelter Schaden | Eisenklumpen, Redstone |
| **Kippscholle** | Rücken der gekippten Schollen | **Eine Falltür aus Eis:** eine große, schräge Platte, darunter ein flacher Leib mit breitem Maul. Geht, indem sie abwechselnd über ihre Ecken kippt, wie ein Schrank, den man rückt | Sieht aus wie eine kleine Scholle. Läuft man ihren Rücken hinauf, **klappt sie hoch und wirft einen ab**, dann fällt sie mit der Platte nach unten auf ihn. Von oben gepanzert, verwundbar von der offenen Seite | 50 Leben, Rüstung 12, 9 Schaden | Ganymed-Eis, Leder, selten Titan |
| **Lichtdrachen** (Ersatzkandidat) | dunkles Hochland, zum Pol häufiger | **Ein Drachen an der Schnur:** ein rautenförmiges Segel hoch im Polarlicht, an einem 20 Blöcke langen Faden, unten ein Ankerstein mit Maul | Das Segel leuchtet und lockt. Wer zum Stein geht, um den peitscht sich die Schnur. **Schlägt man den Stein los**, steigt das Segel auf und trägt den, der die Schnur hält, ein Stück davon | 24 Leben, 5 Schaden + Festhalten | Phantomhaut, Glowstone-Staub |

**Spawnen:** eigener Spawner um die Spieler wie auf Io. Kluftspanner nur in Klüften (höchstens einer je Kluft), die anderen einzeln,
am Tag viel seltener als nachts.

## Entscheidungen (Nutzer, 23.12.2026)

1. **Arten:** Kluftspanner, Feilspan, Kippscholle **und Lichtdrachen** (eine mehr als im Steckbrief). Kein Boss.
2. **In der Station** ([ganymed-station.md](ganymed-station.md)) sitzt der Feilspan im Spawner.

## Technik

- Feilspan: ein Modell mit ≈ 40 Splittern als eigenen Bones, drei Posen, dazwischen überblendet; kein echtes Teilchensystem.
- Kluftspanner: Breite der Kluft beim Spawnen messen (10–20) und das Band darauf strecken; Fallschaden aufheben, solange man es berührt.
