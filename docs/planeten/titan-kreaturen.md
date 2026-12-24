# Entwurf: Kreaturen auf Titan (Teil 13zt)

Status: **gebaut 24.12.2026** (Teil 13zt, Umsetzung: `docs/ENTWURF.md` Abschnitt 12), freigegeben 24.12.2026 (Nutzer: **alle fünf Arten**). Grundlage: Steckbrief [titan.md](titan.md), Entscheidung 3B (vier Arten:
Dünen, Luft, Seen, Schluchten; kein Boss), dazu der Funkenzug als fünfte. Gebaut wird nach Skill `spacers-creatures`: GeckoLib-Modell, gemalte Textur, Leuchten, Partikel. Beute nur aus vorhandenen Items.

**Leitidee:** Titans Luft ist viermal so dicht wie die der Erde, und alles wiegt ein Siebtel. Hier **trägt die Luft und das Meer nicht**.
Jede Art macht sich genau das zunutze, was dem Spieler auf Titan zu schaffen macht: weite Wege, der Dunst über ihm, Seen, aus denen man
nicht herausschwimmt, Schluchten, aus denen man nicht herauskommt. Keine hat einen Körperbau, den es im Mod schon gibt.

## Kandidaten

| Kreatur | Lebensraum | Körper | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|---|---|
| **Dünenjolle** (friedlich, nützlich) | Dünenmeere, Rudel zu 3–5 | **Ein lebendes Segelboot:** schmaler Rumpf auf einer Kufe, zwei Ausleger, ein vier Blöcke hohes, durchscheinendes Segel mit leuchtenden Adern. Keine Beine | Gleitet im Wind die Dünentäler entlang und springt über Kämme. Mit Zucker zahm, dann **reitet man sie**: längs der Dünen schneller als ein Pferd, quer dazu langsam, bergauf verliert sie Fahrt. Klappt das Segel zum Schlafen ein | 30 Leben, wehrt sich nicht | Leder, Faden |
| **Drehling** (Hauptgegner) | Luft über dem ganzen Mond, zu 2–4 | **Ein Ahornsamen:** ein einziger langer Flügel an einem schweren Kopf mit einem Auge. Der erste Körper im Mod, der nicht symmetrisch ist | Trudelt surrend aus dem Dunst herab, die Flügelkante **schneidet** beim Vorbeidrehen. Verfehlt er, **steckt er mit dem Kopf im Boden** und ist drei Sekunden wehrlos, dann schraubt er sich wieder hinauf. Man hört ihn, bevor man ihn sieht | 20 Leben, 6 Schaden | Phantomhaut, Feder, Graphit |
| **Zauberinsel** | große Seen und Meere, einzeln | **Ein Schaumfloß:** Kuppel aus großen Stickstoffblasen, in jeder ein Lichtpunkt, darunter hängen vier Blasenketten bis zum Grund. Vorbild sind die echten „magischen Inseln“ im Ligeia Mare, die auftauchen und verschwinden | Das Einzige, was auf Methan schwimmt; oben kann man **darauf stehen** und treibt mit. Wer unten am Grund in eine Kette läuft, wird gepackt und **nach oben gezogen**, wo das Maul wartet. Wer das weiß, lässt sich fangen und schlägt sich oben frei: der schnellste Weg aus einem tiefen See | 50 Leben, 4 Schaden je Sekunde im Maul | Schleimball, Glowstone-Staub, selten Sauerstoffflasche |
| **Schluchtpfeifer** (neutral, nützlich) | am Grund der Schluchten, einer je Abschnitt | **Ein Dudelsack:** praller Balg mit vier verschieden langen Hörnern, sitzt breit wie eine Kröte im Bach | Atmet im Takt: Beim Einatmen schwillt er an und **zieht alles heran**, beim Ausatmen bläst er einen tiefen Akkord und einen Luftstoß, der **einen Spieler 40 Blöcke hoch aus der Schlucht trägt**. Geschlagen bläst er zur Seite, gegen die Wand | 60 Leben, 5 Schaden | Leder, Kupfer |
| **Funkenzug** | Dünen, nachts | **Sechs Bögen im Gänsemarsch** wie die Buckel einer Seeschlange, dazwischen nichts als Sand | Titans Sand lädt sich wirklich elektrisch auf. Der Zug umkreist sein Opfer, und zwischen zwei Bögen **springt ein Funke** auf alles, was dazwischen steht. Schlägt man einen Bogen heraus, zerfällt er in zwei kürzere Züge | 6 × 8 Leben, 5 Schaden | Redstone, Glowstone-Staub |

**Spawnen:** eigener Spawner um die Spieler wie auf Io, der `TitanTerrain` nach Düne, See oder Schlucht fragt; Drehlinge am Tag seltener.
Nichts spawnt am Hafen außer aus seinem Spawner.

**Kein Fliegen aus eigener Kraft** (Entscheidung 2C) bleibt: Der Schluchtpfeifer wirft nur hoch, die Dünenjolle bleibt am Boden.

## Entscheidungen (Nutzer, 24.12.2026)

1. **Arten:** alle fünf, auch der Funkenzug (eine mehr als im Steckbrief). Kein Boss.
2. **Bewohner des Hafens** ([titan-hafen.md](titan-hafen.md)): Drehlinge im aufgerissenen Lagerrumpf.
