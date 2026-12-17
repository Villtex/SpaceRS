# Entwurf: Großer Roter Fleck (Teil 13w)

Status: **freigegeben** (Nutzer, 17.12.2026: 1A, 2A, 3A). Grundlage: Steckbrief `jupiter.md`, Abschnitt „Später“ und Entscheidung 4A
(eigener zweiter Teil nach dem Kern).

Der Große Rote Fleck ist ein Hochdruckwirbel südlich des Äquators, seit mindestens 150 Jahren beobachtet. Echt ist er
≈ 16.000 km breit (schrumpft) und ≈ 11.000 km hoch, am Rand wehen 100–150 m/s, innen ist es fast still. Er dreht auf der
Südhalbkugel gegen den Uhrzeigersinn (von oben gesehen), reicht Hunderte Kilometer tief und ragt mit seinen roten
Wolken über die Umgebung hinaus (NASA/Juno). Im Spiel ist er das einzige feste Ziel auf einem Planeten ohne Boden:
ein Wirbel, durch dessen Rand man sich kämpfen muss, um in die ruhige Mitte zu kommen.

## Vorschlag

- **Lage:** einmal, Mitte x 0, z +9.200 (22° Süd). Ein Oval (Frage 1), in x breiter als in z.
- **Wind:** im Fleck ersetzt ein Wirbel die Bänder. Er trägt Schiffe im Kreis gegen den Uhrzeigersinn; am stärksten im
  äußeren Ring (ab ⅗ des Radius), nach innen abnehmend, in der Mitte still; außen geht er über ⅓ Radius in die Bänder
  über. Die Böen wachsen mit dem Wind, am Ring also am stärksten. Stärke und Druck nach außen: Frage 2. Wie der Bandwind schwach im Dunst, voll in den Wolken.
- **Aussehen:** ziegel- bis lachsroter Nebel in Ammoniak- und braunen Wolken, zur Mitte heller, am Rand dunkler; die
  Wolkenoberkante liegt im Fleck höher (bis y 780 in der Mitte statt 730), man taucht früher in den roten Nebel. Auf der
  Jupiterkugel im Systemraum ist der Fleck als rotes Oval zu sehen, damit man ihn beim Anflug ansteuern kann (die
  Eintrittsstelle bestimmt x/z in der Dimension).
- **Mitte:** Frage 3.
- **Prüfen:** Wind und Lage als reine Rechnung in `JupiterAir` mit JUnit (still in der Mitte, Kreis gegen den
  Uhrzeigersinn, nahtloser Übergang am Rand); am Server Schiff im Ring per RCON treiben lassen; am Client Nebel und
  Kugel ansehen.

## Fragen

1. **Größe:** (A, empfohlen) maßstäblich wie die übrigen Längen: 5.400 × 3.600 Blöcke (Halbachsen 2.700 × 1.800);
   Durchqueren des Rings dauert spürbar. (B) kleiner, 2.400 × 1.600, schneller zu finden und zu durchqueren.
2. **Wind:** (A, empfohlen) Ring 1,5-mal so stark wie der Äquatorstrom, dazu ein Druck nach außen (⅓ davon): wer in die
   Mitte will, muss gegensteuern. (B) nur im Kreis, so stark wie der Äquatorstrom.
3. **Mitte (innerstes Viertel):** (A, empfohlen) ruhiges Auge: kein Wind, klare Sicht (Nebel ≈ 64 Blöcke), der
   Gasschöpfer fängt hier dreimal so viel Helium-3 wie in den Wasserwolken; die verlassene Gasraffinerie kommt später
   mit den Bauwerken hinein. (B) gleich die Raffinerie mitbauen (größerer Teil, Entwurf nach „Schön bauen“). (C) nur
   still, sonst nichts.

Quellen: [Großer Roter Fleck wird höher (NASA)](https://science.nasa.gov/missions/juno/jupiters-great-red-spot-getting-taller-as-it-shrinks/).
