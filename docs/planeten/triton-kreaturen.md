# Entwurf: Kreaturen auf Triton (Teil 13zz15)

Status: **gebaut 27.12.2026** (Einzelheiten `docs/ENTWURF.md` Abschnitt 12): Namazu, Akupara, Vodyanoy und Ilomba (Auswahl unten). Grundlage: Steckbrief [triton.md](triton.md), Entscheidung 5A (vier Arten nach echten Wassergeistern; der Boss hat einen eigenen Entwurf,
[triton-boss.md](triton-boss.md)). Gebaut wird nach Skill `spacers-creatures`: GeckoLib-Modell, gemalte Textur, Leuchten, Partikel. Beute nur aus vorhandenen Items.

**Leitidee:** Die Astronomen haben Triton nach Wassergeistern aus aller Welt benannt. Was, wenn sie nicht gewusst haben, dass die Namen stimmen? Jeder Geist lebt **an dem Ort, der wirklich
nach ihm heißt**, und tut, was die Sage von ihm erzählt. Keiner hat einen Körperbau, den es im Mod schon gibt.

## Kandidaten (vier von sechs)

| Kreatur | Woher | Lebensraum | Körper | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|---|---|
| **Namazu** (neutral, nützlich; empfohlen) | Japan: der Riesenwels unter der Erde, dessen Zappeln die Beben macht. Ein Gott hält ihn mit einem Stein nieder | Südkappe, bei den Geysirfeldern | **Ein Maul mit Schwanz:** breiter, flacher Kopf, so groß wie ein Boot, zwei lange Barteln, dahinter verjüngt er sich schnell. Meist liegt er im Eis, und nur die **Barteln ragen heraus** wie zwei schwarze Halme | Die Barteln zucken zehn Sekunden, **bevor** ein kleiner Geysir losgeht: Wer sie lesen kann, hat einen Fahrplan. Tritt man darauf, schlägt er um sich, der Boden bebt, und unter dir bricht ein Geysir auf. **Leg ihm einen schweren Stein auf den Kopf**, und er hält still, solange der Stein liegt | 60 Leben, 7 Schaden | Kabeljau, Leuchttinte, Sprungkristallsplitter |
| **Akupara** (friedlich, nützlich; empfohlen) | Indien: die Schildkröte, die die Welt auf dem Rücken trägt | Ostrand der Kappe, sehr selten, immer allein | **Eine wandernde Insel:** 9 Blöcke lang, vier Säulenbeine, auf dem Panzer eine Kuppel aus klarem Eis | Unter der Kuppel ist es **warm, hell und voller Luft**: Gras, ein Teich, ein Baum. Man klettert hinein, nimmt den Helm ab, pflanzt, schläft, während sie langsam über das Eis zieht. Mit Seegras lockt man sie in eine Richtung. Der einzige Garten auf Triton, und er geht spazieren | 200 Leben, wehrt sich nicht, zieht den Kopf ein | keine |
| **Kikimora** (Gegner; empfohlen) | Russland: der Hausgeist mit dem Hühnerschnabel, der nachts spinnt | Melonenland, in den Kesseln | **Eine Spindel:** ein Kreisel aus aufgewickeltem Faden, der auf einer Spitze tanzt, oben ein Schnabelgesicht mit zerzaustem Haar | Sie sucht Wärme. Sie **bläst Fackeln und Öfen aus** und wickelt den Rest zu Faden. Dir zieht sie einen Faden aus dem Anzug: Solange er gespannt ist, läuft dein Sauerstoff hinüber. Einmal schnell um sie herum, und sie verheddert sich. Wer Ordnung hält (keine Items am Boden), den lässt sie in Ruhe | 28 Leben, 3 Schaden | Faden, Wolle, Feder |
| **Ilomba** (Gegner; empfohlen) | Sambia: eine Schlange, die ein Zauberer aus seinem eigenen Blut macht. Sie trägt sein Gesicht. Was man ihr antut, spürt er | Ungesehene Seite, zwischen den Eisklingen | **Ein aufgerichteter Knoten** aus Eis, zwei Mann hoch, und oben **dein eigenes Gesicht** (dein Skin) | Sie steht zwischen den Klingen und sieht aus, als stünde da jemand. Solange sie dein Gesicht trägt, trifft dich **die Hälfte von allem, was du ihr tust**. Wärme lässt das Gesicht schmelzen: eine Fackel daneben, und sie ist nur noch eine Schlange. Zu zweit trägt sie das Gesicht des einen, und der andere muss sich überlegen, ob er zuschlägt | 40 Leben, 6 Schaden | Echoscherbe, Sprungkristallsplitter |
| **Viviane** (friedlich, nützlich) | Britannien: die Dame vom See, deren Arm das Schwert aus dem Wasser hält | Ruach und Tuonela, die zugefrorenen Seen | **Nur ein Arm:** schmal, in einem langen, nassen Ärmel, der aus dem glatten Eis ragt | Wirf ihr eine abgenutzte Waffe oder ein Werkzeug hin: Sie fängt es, zieht es hinab, und eine Tageslänge später hält sie es **repariert** wieder heraus. Wer danach greift, ohne ihr etwas gegeben zu haben, wird ans Eis gefroren | unverwundbar, zieht sich zurück | keine |
| **Vodyanoy** (neutral) | Russland: der alte Wassermann mit grünem Bart | auf dem Grund der tiefsten Kessel | **Ein dicker Topf:** kugeliger Bauch, kurze Beine, Froschgesicht, auf dem Rücken ein Gestell voller Tassen mit Deckeln | Er sammelt, was auf Triton liegen bleibt, und stellt es in Tassen. Wer hier stirbt, **verliert nichts**: Seine Sachen stehen beim Vodyanoy. Für einen Eimer Wasser gibt er sie zurück, wer eine Tasse zerschlägt, macht ihn wütend | 70 Leben, 9 Schaden | was in den Tassen war |

**Spawnen:** eigener Spawner um die Spieler wie auf Neptun, der `TritonTerrain` nach dem Ort fragt. Kälte macht keiner Art etwas aus. Im Umkreis des
[Winterlagers](triton-winterlager.md) spawnt nichts Feindliches.

## Entscheidungen (Nutzer, 27.12.2026)

1. **Arten:** **Namazu, Akupara, Vodyanoy und Ilomba.** Kikimora und Viviane nicht.

## Quellen

[Orte auf Triton](https://en.wikipedia.org/wiki/List_of_geological_features_on_Triton) (alle sechs sind dort nach ihrer Herkunft verzeichnet: Akupara, Kikimora, Namazu und Viviane als dunkle Flecken,
Ilomba und Vodyanoy als Krater), [Namazu](https://en.wikipedia.org/wiki/Namazu), [Weltschildkröte](https://en.wikipedia.org/wiki/World_Turtle), [Kikimora](https://en.wikipedia.org/wiki/Kikimora),
[Ilomba](https://en.wikipedia.org/wiki/Ilomba) (stirbt sie, stirbt ihr Besitzer), [Vodyanoy](https://en.wikipedia.org/wiki/Vodyanoy), [Dame vom See](https://en.wikipedia.org/wiki/Lady_of_the_Lake).
Selbst erfunden: alles, was sie auf Triton tun; bei der Akupara auch der Garten, beim Vodyanoy die Tassen (in den Sagen hält er darin Seelen, in der gelesenen Quelle steht das nicht).
