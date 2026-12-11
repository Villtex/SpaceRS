# Steckbrief: Merkur

Status: **freigegeben** (Nutzer, 11.12.2026; Entscheidungen unten: 1A, 2B, 3A, 4A). Kreaturen: eigener Entwurf
folgt (`merkur-kreaturen.md`, zur Auswahl).

Der Merkur ist der sonnennächste Körper: luftlos, glühend heiß am Tag, eisig in der Nacht, und doch Eis in den
Polkratern. Er sieht auf den ersten Blick aus wie der Mond, unterscheidet sich aber in drei Dingen, die man im Spiel
sehen soll: **riesige Steilstufen**, weil der Planet beim Abkühlen geschrumpft ist; **helle Mulden** („Hollows“), in
denen der Boden verdampft; und **dunkles Graphitgestein** aus der ältesten Kruste. Er bringt **Graphit**, damit die
nächste Triebwerksstufe (Olivin + Titan, `mars.md`).

| | |
|---|---|
| Dimension | `spacers:mercury`, Höhe −64…320 wie Mond und Mars |
| Schwerkraft | 3,70 m/s² für Schiffe (0,38 g, fast genau wie der Mars); Lebewesen wie auf dem Mars (`gravity` × 0,38, Sprung 1,6) |
| Atmosphäre | keine (Dichte 0, nicht atembar); kein Wiedereintritt, kein Hitzeschild nötig |
| Temperatur | Tag **+430 °C**, Nacht **−180 °C** (echt; Wirkung nach Teil 11b). Am Tag selbst im Anzug tödlich (Anzug hält bis 150 °C) → Entscheidung 1 |
| Tag und Nacht | Entscheidung 2 (echt dauert ein Sonnentag 176 Erdtage) |
| Himmel | schwarz, Sterne auch am Tag; Sonne **2,5× so groß** wie auf der Erde (Abstand 20.000 : 50.000); Venus und Erde als helle Punkte |
| Weltraumgrenze | y = 600 → Systemraum (wie der Mond) |
| Anflug | ohne Atmosphäre wie beim Mond: Übergang am Rand der Kugel, kein Plasma |
| Umfang | 50.000 Blöcke (Radius 1.000 : 2.000 zur Erde): x −25.000…25.000 ↔ Länge, z −12.500…12.500 ↔ Breite; Weltgrenze 50.000 × 50.000; über ±11.000 in z Polgebiet |
| Im Systemraum | wie freigegeben: Abstand 20.000 zur Sonne, Radius 1.000, Umlauf 3 h, Startwinkel 200°, Farbe `#9C9590` |
| Sonnenstrom | Solarpanels liefern **6,25×** so viel wie auf der Erde (1/Abstand², Entwurf 7) – aber nur am Tag |

## Gelände

Nach Recherche zum echten Merkur (Quellen unten), Höhen gestaucht wie beim Mars. Höhenfeld in Java
(`world/MercuryTerrain`, rein rechnerisch, JUnit), Krater mit dem vorhandenen Krater-Code des Mondes.

- **Zwischenkraterebenen** (echt: der größte Teil der Oberfläche): Grundgelände um y 70–100, sanft wellig. Anders als
  auf dem Mond liegen zwischen den großen Kratern **weite Ebenen** statt Krater an Krater; darauf viele kleine,
  flache Krater und **Ketten von Sekundärkratern** (Einschläge von Auswurfbrocken großer Krater).
- **Glatte Nordebene** (echt: Borealis Planitia, alte Lavaflut): z < −7.000 sehr flaches Tiefland um y 60 aus
  dunklerem Lavagestein, mit niedrigen, gewundenen **Faltenrücken** (3–5 Blöcke) und **Geisterkratern**: von Lava
  zugeschüttete Krater, von denen nur der Ring als flacher Rücken herausschaut.
- **Caloris-Becken** (echt: 1.550 km, das größte Becken; Ring aus Bergblöcken, Boden mit Lava gefüllt, in der Mitte
  „die Spinne“ Pantheon Fossae): **einmal**, Mitte bei (6.000, 3.000), Durchmesser ≈ 5.000 Blöcke. Ring aus einzelnen
  steilen Bergblöcken bis ≈ 60 Blöcke hoch (**Caloris Montes**), der Boden ist eine gefüllte Lavaebene mit
  Faltenrücken. In der Mitte strahlen **Hunderte schmale Gräben** (2–4 breit, bis 10 tief, 200–600 lang) von einem
  Krater aus.
- **Wirres Gelände** (echt: „Weird Terrain“, genau gegenüber von Caloris): auf der Gegenseite (x + 25.000) ein Feld
  ≈ 3.000 Blöcke weit aus zerbrochenen Hügeln. Kraterränder sind dort in Hügelketten zerfallen, Böden aufgerissen.
- **Steilstufen** (echt: Lobate Scarps wie Beagle und Discovery Rupes, bis 3 km hoch und Hunderte km lang; Merkur
  ist um bis zu 7 km geschrumpft): das Kennzeichen des Merkurs. Je Zelle 6.000 × 6.000 eine bis zwei lange,
  gewundene Klippen, **1.000–3.000 Blöcke lang, bis 40 Blöcke hoch**, auf einer Seite steil, auf der anderen flach
  auslaufend. Sie schneiden Krater mitten durch: die eine Kraterhälfte liegt höher als die andere.
- **Krater:** frisch und scharf wie auf dem Mond, große mit Zentralberg. Sehr große (≈ 1.000 Blöcke) haben einen
  **Gipfelring** statt Zentralberg (echt: Rachmaninoff). Einige junge **Strahlenkrater** mit hellen Strahlen über
  das dunkle Gelände.
- **Mulden** (echt: Hollows, flache, randlose Senken mit hellem, bläulichem Boden, entstanden durch verdampfende
  Stoffe; die jüngsten Formen des Merkurs): Felder aus flachen, scharfkantigen Senken (2–4 Blöcke tief, 5–30 breit) in
  Kraterböden, an Zentralbergen und Kraterwänden, gefüllt mit **Muldenstaub** (hell, bläulich-weiß, leuchtet nicht).
- **Dunkles Gestein** (echt: „Low Reflectance Material“, Graphit aus der ältesten Kruste, von großen Einschlägen
  hochgeholt): in großen Kratern, an ihren Zentralbergen und im Auswurf **dunkles Graphitgestein** mit Graphit-Erz.
- **Vulkanschlote** (echt: Nathair Facula, ein 25 km breiter Schlot mit hellem, rötlichem Aschehof): selten eine
  unregelmäßige, tiefe Grube (≈ 60 Blöcke breit, 30 tief) mit einem weiten Hof aus **heller Asche** (rötlich-beige).
- **Polgebiet** (echt: Wassereis in dauerhaft schattigen Kraterböden, darüber eine dunkle Kruste): |z| > 11.000
  Kraterböden mit **Eis unter 1–2 Blöcken dunkler Kruste**. Das ist das einzige Wasser auf dem Merkur.
- **Farben und Schichten:** oben 1–3 Blöcke **Merkurstaub** (dunkelgrau mit braunem Stich, fällt wie Sand), darunter
  **Merkurgestein** (grau, mit Bruchstein und Ziegeln); Nordebene aus dunklerem Lavagestein. Wenige flache Höhlen.
- Neue Blöcke: Merkurstaub, Merkurgestein, Graphitgestein, Graphit-Erz, Muldenstaub, helle Asche (fällt). Eis: das
  vorhandene Polareis vom Mars.

Quellen: [Geologie des Merkurs](https://www.wikiwand.com/en/articles/Geology_of_Mercury),
[Krater und Caloris (Britannica)](https://www.britannica.com/place/Mercury-planet/Impact-craters),
[Wirres Gelände (Sci. Rep.)](https://link.springer.com/10.1038/s41598-020-59885-5),
[Chaotisches Gelände und Mulden (PMC)](https://www.ncbi.nlm.nih.gov/pmc/articles/PMC7075900/),
[Dunkles Material ist Kohlenstoff (JHU APL)](https://hub.jhu.edu/2016/03/10/carbon-explains-mercury-darkness-apl-study/),
[Graphitkruste (Carnegie)](https://carnegiescience.edu/news/mercurys-mysterious-darkness-revealed),
[Vulkanismus (NASA, Klima)](https://ntrs.nasa.gov/api/citations/20205005166/downloads/KlimaRachelL_Final.pdf),
[Temperatur und Sonnentag (ESA)](https://www.esa.int/Science_Exploration/Space_Science/BepiColombo/Meet_Mercury),
[Fakten (NASA)](https://science.nasa.gov/mercury/facts).

## Regeln der Dimension

- Wasser verdampft beim Ausgießen (wie auf dem Mond: Vakuum).
- Betten gehen, kein Spawnen von Vanilla-Kreaturen.
- Kein Wetter.

| | |
|---|---|
| Rohstoffe | **Graphit** aus Graphit-Erz (Spitzhacke) → **Kohlefaser** (leicht, fest) → mit Olivin und Titan das **Hochleistungstriebwerk** (Entscheidung 3); **Eis** in Polkratern → Wasser (Tanken für den Rückweg); sonst Bausteine. Echt ist die Oberfläche arm an Eisen, deshalb kein Eisenerz |
| Gefahren | Tageshitze (tödlich ohne Hitzeschutz), Nachtkälte, Absturz an Steilstufen, lange Nächte ohne Sonnenstrom, keine Luft |
| Kreaturen | eigener Entwurf später (Skill `spacers-creatures`). Ideen: Wesen, die sich vor Sonnenaufgang eingraben und nachts herauskommen; etwas, das in den Mulden lebt und den hellen Staub frisst |
| Bauwerke | eigener Entwurf später. Idee: eine verlassene Station in einem Polkrater, die das Eis abbaute |
| Rolle im Fortschritt | **viertes Ziel**, nach Mars und Phobos (mit der Titan-Stufe erreichbar; Tanken am Pol). Bringt Graphit → Kohlefaser → **Hochleistungstriebwerk** (Olivin + Titan + Kohlefaser): damit sind die Venus (Rückstart aus dichter Luft bei 0,9 g) und später das Jupitersystem machbar. Der **Hitzeschutz** aus dem Magmakern (Entscheidung 1) wird hier zum ersten Mal gebraucht |

## Entscheidungen (Nutzer, 11.12.2026: 1A, 2B, 3A, 4A)

1. **Hitze am Tag:** (A, empfohlen) echt 430 °C. Tagsüber hilft nur ein **Hitzeschutz** für den Anzug, neu aus dem
   **Magmakern** (Mars-Boss; das Item wartet seit Teil 13c auf ein Rezept). Er hebt die Grenze des Anzugs auf 500 °C
   und gilt auch für die Venus. Bis dahin sind Nacht, Schiff und dichte Räume sicher. (B) Merkur am Tag auf 140 °C
   gesenkt, der normale Anzug reicht, Hitzeschutz erst mit der Venus.
2. **Länge von Tag und Nacht:** (A) wie die Overworld, 20 Minuten. (B, empfohlen) **60 Minuten** (30 heiß,
   30 kalt): Man plant um die Sonne herum, ohne dass eine Seite langweilig wird. (C) noch länger, z. B. 2 Stunden.
3. **Neue Stufe:** (A, empfohlen) Merkur bringt Graphit → Kohlefaser → Hochleistungstriebwerk (Olivin + Titan +
   Kohlefaser; Werte festgelegt beim Bau, Richtung: doppelter Schub des Titan-Triebwerks bei gleichem Verbrauch).
   (B) keine neue Stufe; Merkur ist ein Ausflugsziel wie Phobos.
4. **Kreaturen:** (A) eigener Entwurf mit zwei bis drei Arten, (B) keine Kreaturen (die Hitze ist der Gegner).
