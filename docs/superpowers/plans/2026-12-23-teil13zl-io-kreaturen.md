# Teil 13zl: Io-Kreaturen (Detailplan, 23.12.2026)

Entwurf: `docs/planeten/io-kreaturen.md` (freigegeben: alle vier Arten; Glutstern im Spawner der Vulkanwarte). Code in `mob/IoMob` nach dem
Muster von `mob/EuropaMob` (eigener Spawner, eigene Bewegung), Modelle in `tools/textures.py` (`IO_MOBS`).

1. **Modelle** (Vorschau mit `model_preview.py`, auch in den Posen):
   - `crust_raft` Krustenfloß: sieben Sechsecke aus je drei gekreuzten Kästen, Nähte als Glut darunter, Augenschlitze am Rand.
   - `needle_walker` Nadelgänger: drei Nadeln (5,5 Blöcke) im Dreieck, Kern hängt oben an drei Sehnen; Umkippen je fehlendem Bein.
   - `ember_star` Glutstern: Magmawürfel, dessen vier Seiten mit Deckelspitzen die Arme sind; aufgeklappt Stern mit Maul, rollt hochkant.
   - `cinder_hoop` Rollreif: zwölf Glieder im Ring, Glut innen; rollt, kreiselt aus, liegt flach.
2. **Krustenfloß:** schwimmt knapp über der Lava (eigenes `travel`), kriecht an Land. Schwefel in der Hand lockt, Füttern macht satt
   (Reiten nur satt), Reiter steht; Hunger: 15 s Glühen, dann sinkt es. Begehbar wie der Floater.
3. **Nadelgänger:** Trefferzonen (`PartEntity` wie `VentKraken.Part`): drei Beine, Kern. Reglos, bis jemand hindurchgeht; dann Stich auf
   den Punkt des Ziels (synchronisiert, Renderer setzt die Nadel). Bein weg → kippt um, Kern 5 s am Boden.
4. **Glutstern:** Zustände Brocken, offen, Rad, geklammert, erstarrt. `VenusVolcanoes.bomb`: auf Io jeder 20. Brocken; damit er sich
   verstecken kann, bleibt auf Io jeder sechste Brocken ein bis zwei Minuten liegen.
5. **Rollreif:** Anlauf in gerader Linie, überfährt; Fehlschlag oder Wand → kreiselt, 3 s flach.
6. **Spawner** `IoMob.tick`: Floß auf Lava, Nadelgänger auf den Ebenen (nachts häufiger), Rollreif auf Lavazungen. Spawner der Warte füllen.
7. Anmeldung, Beute, Sprache, Eier, Tag; GameTests (Bein weg → umgekippt, Stern klammert, Floß trägt und sinkt); Testserver, Testclient.
8. Doku, Skills, Review, Push.
