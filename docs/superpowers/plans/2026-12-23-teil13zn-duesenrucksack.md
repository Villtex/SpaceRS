# Teil 13zn: Düsenrucksack und Ring-Gefahren (Detailplan, 23.12.2026)

Steckbrief: `docs/planeten/saturn.md`, Ziel 1 (freigegeben, 2A). Nicht in diesem Teil: Eismine (13zo), Kreaturen (13zp).

**Grundidee:** Eine Regel für alles Schweben (`life/Weightless`): je Tick nähert sich die Geschwindigkeit der gewünschten, höchstens um
die Kraft, die gerade da ist. Kraft kommt von den Händen (ein Block in Reichweite, kostenlos, langsam) oder vom Rucksack (Wasserstoff).
Ohne beides treibt man mit gleicher Geschwindigkeit weiter.

1. **Schweben** `life/Push` (rein, JUnit), `life/Weightless`: Ringe ganz, Systemraum außerhalb der Schiffe (an Bord bleibt die
   Schwerkraft). `PlayerMixin.travel`. Neben einem Planeten treibt man mit ihm wie die Schiffe; beim Verlassen eines Schiffs behält man
   dessen Geschwindigkeit.
2. **Rucksack** `life/JetpackItem`: Slot „Rücken“ (`TankSlots`), 2.000 mB Wasserstoff über die Fluid-Capability (Rechtsklick auf Tank oder
   Elektrolyseur), Verbrauch und Wölkchen am Server aus `getLastClientInput`, Bremse mit V. Auf Körpern mit wenig Schwerkraft schiebt er,
   solange die Leertaste in der Luft gehalten wird. Modell auf dem Rücken, Anzeige, Rezept, Ton.
3. **Rammen** `ship/RingHazards`: Schiff schneller als 8 m/s gegen Ringeis → Außenblöcke und Eis brechen. `world/DriftRock`: Brocken, die
   schräg durch die Ringebene treiben, stoßen Spieler und Schiffe.
4. **Speichen** `world/Spokes` (rein, JUnit: Ort und Zeit → Dichte), Staub, Nebel und dunkle Finger auf dem fernen Ring, Blitze ins Schiff.
5. Prüfen: JUnit, GameTests, Testclient-Bilder. Doku, Skills, Review, Push.
