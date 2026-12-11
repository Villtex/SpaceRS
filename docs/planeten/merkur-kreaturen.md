# Entwurf: Kreaturen auf dem Merkur

Status: **freigegeben** (Nutzer, 11.12.2026): **alle fünf Arten** – Glutgräber, Klippenschreiter, Aschespucker,
Graphitfresser (Gegner) und Muldenschnecke mit Kühlung (friedlich); Spawnen an der Oberfläche, nachts häufig, am Tag
seltener, später auch in Höhlen; kein Boss. Ergänzt den [Steckbrief](merkur.md) (Entscheidung 4A: zwei bis drei
Arten).

Gebaut wie die Mars- und Phobos-Kreaturen (Skill `spacers-creatures`): GeckoLib-Modell, gemalte Textur in gleicher
Auflösung, Leuchten und Partikel, Kopf folgt dem Spieler, versetzte Bewegungen, seltene Leerlauf-Gesten. Beute nur aus
vorhandenen Items (Graphit, Merkurgestein, Muldenstaub, helle Asche, Kohle …). Jede Art hängt an einem Merkmal des
Merkurs: Tag-und-Nacht-Wechsel (30 min heiß, 30 min kalt), Steilstufen, Mulden, Graphitgestein, Schlote.

## Wo sie leben kann

Der Merkur hat keine Höhlen (Teil 13h). Zur Wahl:

- **A – Oberfläche bei Nacht** (empfohlen): wie auf Phobos, Licht ≤ 7 ohne Blocklicht. Bei Sonnenaufgang graben sich
  die Gegner ein (sichtbar: Staubfontäne, nur ein Hügel mit Hitzeflimmern bleibt) und kommen bei Sonnenuntergang
  wieder heraus. Der Tag gehört der Hitze, die Nacht den Kreaturen.
- **B – flache Höhlen:** neue Höhlen unter Steilstufen und Kratern (im Steckbrief „wenige flache Höhlen“, in 13h
  ausgelassen). Mehr Bauaufwand (Teil des Höhenfelds, JUnit), dafür auch am Tag Gegner unter der Erde.

## Kandidaten

| Kreatur | Lebensraum | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|
| **Glutgräber** | überall, Ebenen | Gepanzertes, flaches Grabtier (Gürteltier/Asselkäfer). Speichert die Tageshitze: kommt bei Sonnenuntergang glühend heraus (orange Fugen, Hitzeflimmern), kühlt über die Nacht ab. Taucht bei Treffern ab, wühlt sich unter dem Staub zum Spieler (Staubspur) und bricht unter ihm hervor: wirft ihn hoch und setzt ihn in Brand. Bei Sonnenaufgang gräbt er sich ein | 26 Leben, 5 Schaden, Feuer 3 s | Merkurgestein, Graphit (selten) |
| **Klippenschreiter** | Steilstufen, Kraterwände | Langbeiniger Kletterer (Weberknecht mit Panzerkopf). Klettert Wände hoch wie eine Spinne, lauert an der Kante einer Steilstufe und springt von oben auf den Spieler; sein Stoß drückt **vom Hang weg** – an einer 40 Blöcke hohen Stufe gefährlich. Gruppen zu 2 | 18 Leben, 4 Schaden, starker Rückstoß | Faden, Merkurbruchstein |
| **Aschespucker** | Schlote, Aschehöfe | Plumpes, sitzendes Wesen mit Schlund voller Glut, halb in der hellen Asche eingegraben. Spuckt aus 12 Blöcken Ascheklumpen im Bogen (Fernkampf, neu auf SpaceRS): Einschlag gibt eine Aschewolke (Langsamkeit, kurz Blindheit). Bewegt sich kaum; kommt man nah, schlägt er mit dem Kopf | 30 Leben, 3 Schaden (Klumpen), 6 (Kopf) | helle Asche, Kohle |
| **Graphitfresser** | dunkles Gestein, große Krater | Schwarzer, kristallener Wurm-Käfer, frisst Graphit-Erz (Block verschwindet, Kristalle auf dem Rücken wachsen sichtbar, Panzer +2 je Erz bis +6). Greift erst an, wenn man ihn stört oder an „seinem“ Erz abbaut. Konkurrent um die neue Stufe | 22 Leben, 5 Schaden | Graphit (1 + gefressene Erze) |
| **Muldenschnecke** (friedlich) | Mulden (helle Senken) | Große, langsame Schnecke mit bläulich-weißem, schwach leuchtendem Gehäuse; weidet den Muldenstaub ab (aus Muldenstaub wird Merkurstaub, wächst langsam nach). Nutzen: ihr Gehäuse **kühlt**: Wer im Umkreis von 3 Blöcken steht, ist vor der Tageshitze geschützt wie im Schatten (Temperatur der Nacht/Schatten statt 430 °C) – ein Weg, am Tag ohne Hitzeschutz kurz zu überleben, wenn man bei ihr bleibt. Mit Muldenstaub füttern und vermehren | 20 Leben | Muldenstaub |

## Entschieden (Nutzer, 11.12.2026)

1. **Fünf Arten:** Glutgräber, Klippenschreiter, Aschespucker, Graphitfresser (Gegner), Muldenschnecke mit Kühlung
   (friedlich).
2. **Spawnen:** an der Oberfläche, nachts (Licht ≤ 7) häufig, am Tag seltener (Vorschlag: ¼ der Nachtrate). Höhlen
   gibt es noch keine; kommen später welche dazu, spawnen die Gegner dort auch. Der Glutgräber liegt am Tag
   eingegraben (Hügel mit Hitzeflimmern) und kommt heraus, wenn ein Spieler nah ist; die anderen bleiben oben.
   Muldenschnecke tags und nachts in den Mulden.
3. **Kein Boss.**
