# Changelog

## Unreleased – in development, not published yet (Minecraft 26.3, NeoForge 26.3.0.119, GeckoLib 5.5.7)

### Ships
- Build a ship from any blocks with a Cockpit between two rows of Gantry Rails and start the **Shipyard Gantry**: its
  bridge rises over the ship and travels along it slice by slice while the trolley welds (sparks, 25 FE per block;
  without power it waits). The first click checks the ship: a hologram shows what comes along, and the chat lists
  mass, thrust against weight, fuel and warnings. Everything attached to the Cockpit becomes a flying ship (the ground it stands on stays
  behind). Right-click the Cockpit to take the helm. In creative mode Shift + right-click on the Cockpit assembles at once.
- Rigid-body physics: mass and centre of mass from the blocks, gravity and drag per world, collisions with terrain,
  six degrees of freedom. Players, mobs and items ride along and can walk, build and open chests on board.
- Rocket Engine (200 kN, kerosene) and Titanium Rocket Engine (500 kN, hydrogen), Fuel Tanks, gyroscope and flight
  assist in the Cockpit, travel drive for open space.
- Navigation Computer with a target list and a system map, autopilot (N) and jump drive (J, no recipe yet).
- Heat shield multiblock against re-entry burn; unprotected front blocks burn up when entering an atmosphere.

### Space
- Fly up past the space border into the solar system: the Sun, eight planets and nine moons orbit in real time.
- Landable worlds: the **Moon** (highlands, maria, craters, 1/6 gravity, lava tube dungeon with the Moon Core boss) and
  **Mars** (lowlands, canyons, shield volcanoes, polar caps, dust storms, Phobos and Deimos, cave creatures and the
  Magma Chamber Colossus).
- Vacuum and temperature: you suffocate without air and freeze or burn without protection. Space Suit with oxygen,
  Oxygen Bottles, Oxygen Generator for sealed rooms (also on ships), oxygen candles.

### Industry
- Oil fields with tar pits and oil sand, Pumpjack, Refinery, Seismic Station and oil field maps from cartographers.
- Combustion Generator, Solar Panel, Battery, Power Cable, Electrolyzer (water → hydrogen).
- Lunar and Martian ores: lunar iron, ilmenite (titanium), helium-3, lunar ice, hematite, olivine, perchlorate.

### Compatibility
- Tested with Sodium 0.9.4, Iris 1.12.3 and Distant Horizons 3.4.0 (client and server). Shaders are turned off on the
  Moon and in space (packs would draw an Overworld sky there) unless the pack maps those dimensions itself.
- JEI and Jade are supported when installed on both client and server.
