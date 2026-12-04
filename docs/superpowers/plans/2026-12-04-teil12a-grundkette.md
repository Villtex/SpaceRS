# Teil 12a – Grundkette (bis zum Mondflug)

Ziel: vom Neustart bis zum Mondflug ohne Befehle. Teil 12 geteilt in 12a (dies) und 12c (Mondrohstoffe, Titan).

1. Strom: `power/SolarPanelBlock` (flach, bis 20 FE/Tick nach Himmelslicht, gibt an Nachbarn ab, Block-Entity nur
   zum Ticken).
2. Treibstoff: Elektrolyseur als 3×3×3-Multiblock wie in SQ-Nuclear (Nutzerwunsch): `power/ElectrolyzerBlock`
   (Steuerung, FACING, FORMED), `ElectrolyzerBlockEntity` (Layout, Prüfung je Sekunde, Energie, Wasser- und
   Treibstofftank, 1 mB/Tick für 40 FE), `PortBlock` (Energie-, Wasser-, Treibstoffanschluss; Capability per
   `registerBlock`, sucht die Steuerung aus dem Layout), Maschinengehäuse.
3. Sauerstofferzeuger braucht 100 FE/s (Energie-Capability).
4. Rezepte für alle Blöcke und den Anzug (nur Vanilla-Material); Fortschritte `spacers:main/*`, das erste Eisen
   schaltet alle Rezepte frei.
5. Texturen (`tools/textures.py`), Modelle, Beute, Abbau-Tag, Sprache.
6. Prüfen: RCON (Aufbau, Produktion, Nacht, Unterbrechung, Erzeuger, Crafter), Client (Eimer an Anschlüssen,
   Fortschritte, Aussehen).

Ergebnis: `docs/PLAN.md`, Status 12a.
