# PhaseCraft

A Fabric mod for Minecraft Java Edition 26.3. It adds a hidden layer of blocks at exactly the same
coordinates as the world you play in. Redstone, pistons and whole machines can live in that layer, out of
sight, and still act on the visible world: doors with no pistons around them, walls that open when you click a
bookshelf, a tower that takes itself apart block by block, a hole in the sea.

The hidden layer is ordinary Minecraft running in a second dimension, so hidden redstone follows vanilla rules.
Nothing of it shows in the visible world unless you ask to see it.

| What everyone sees | The same view with the hidden layer shown (H) |
| --- | --- |
| ![A plain stone wall](docs/images/overlay-door-off.png) | ![The same wall with the hidden pistons, wiring and repeaters behind it drawn see-through](docs/images/overlay-door.png) |

**Experimental.** This is a first release. Try it on a copy of a world, or a new one, and read
[Removing PhaseCraft](#removing-phasecraft) before you rely on it.

## Install

You need:

- Minecraft Java Edition **26.3**
- [Fabric Loader](https://fabricmc.net/use/) 0.20.1 or later for 26.3
- [Fabric API](https://modrinth.com/mod/fabric-api) for 26.3

Then:

1. Download `phasecraft-<version>.jar` from the [latest release](https://github.com/trapperl/phasecraft/releases/latest).
2. Put it in your `mods` folder, next to Fabric API.
3. Start Minecraft with your Fabric profile.

**On a server,** install it on the server and on every player's game.

PhaseCraft works with **Sodium**, **Lithium** and **Iris** with shader packs. Iris 1.11.7 needs Sodium 0.9.2;
newer Sodium versions refuse to start with it. With Lithium installed, PhaseCraft turns off Lithium's hopper and
redstone wire speed-ups, because hidden machines need vanilla's behaviour there.

## Playing

| Key | What it does |
| --- | --- |
| **H** | Show or hide the hidden layer, drawn see-through over the world |
| **[** and **]** | Make the hidden layer more or less see-through |
| **J** | Editing mode: your clicks place, use and break blocks in the hidden layer instead of the visible world |
| **;** | Step into the hidden layer, with the visible world drawn faintly around you (Creative and Spectator) |

You can change the keys under Options > Controls > PhaseCraft.

The blocks (all in the Redstone tab):

| Block | What it does |
| --- | --- |
| Phase Port | Carries redstone power between the layers, both ways, at its own spot |
| Phase Piston, Sticky Phase Piston | A hidden piston that pushes (and pulls) visible blocks, with no visible arm |
| Phase Block | A button, lever, pressure plate, light, observer, comparator, tripwire hook, hopper or dropper on it works with the visible world at its spot: click a visible brick to press the hidden button behind it |
| Phase Shifter | Powered, it takes the visible block at its spot out of the world, with anything inside; unpowered, it puts it back |
| Shifter Piston | Does the same for a whole row or column, one block at a time, by piston rules. Click it to set the speed |
| Area Shifter | Two at opposite corners take a whole box of the world away and build it back. Off unless a world turns on the game rule `phasecraft:area_shifters` |

Each item's tooltip says what it does. In editing mode the screen names the hidden block you are aiming at.

**Survival.** Everything can be crafted:

| Item | Recipe |
| --- | --- |
| Phase Block x4 | an amethyst shard in the middle, redstone dust on the four sides, cobblestone in the corners |
| Phase Port | Phase Block + redstone torch |
| Phase Piston | piston + Phase Block |
| Sticky Phase Piston | Phase Piston + slime ball, or sticky piston + Phase Block |
| Phase Shifter x2 | Phase Block + ender pearl + piston |
| Shifter Piston | Phase Shifter + piston |
| Area Shifter x2 | Shifter Piston + diamond block |

Survival players see and edit the hidden layer by Survival rules: placing uses up the item, and breaking takes
mining time and the right tool. Stepping into the hidden layer (;) is for Creative and Spectator only.

### On a server

The game rule `phasecraft:survival_access` decides whether Survival players may see and edit the hidden layer.
It is on in single player and on LAN. **A dedicated server turns it off** the first time it starts a world;
after that it is the admin's choice (`/gamerule phasecraft:survival_access true`). With it on, every Survival
player sees the hidden builds near them and can open other people's hidden chests. That's fine among friends,
not on a public server.

Hidden edits and hidden machines respect the visible world's protection: spawn protection, the world border,
and claims from Open Parties and Claims, Flan, Get Off My Lawn, FTB Chunks (with FTB XMod Compat) and ItsOurs.
A machine acts with the rights of the player who placed it. Other claim mods are not covered yet; with one of
those, keep `phasecraft:survival_access` off. Details in
[Survival play](docs/GETTING_STARTED.md#survival-play).

## Removing PhaseCraft

Back up the world first. Then, **before you remove the mod, turn off every Phase Shifter, Shifter Piston and
Area Shifter** so that each puts its blocks back.

Without PhaseCraft the world still opens, but:

- a block a shifter is still holding is missing from the world, along with anything that was in it
  (a chest's contents, for example);
- PhaseCraft items are deleted for good, from chests too;
- the hidden layer is not loaded: hidden machines stop, hidden lights go out, and secret doors stay as they
  were left, open or shut.

The hidden layer's files stay in the world folder. Install PhaseCraft again and the hidden layer comes back,
with every block the shifters were holding.

We checked this with Minecraft 26.3 and no mods on 2026-12-07: a shifter's chest of diamonds was missing
without the mod and came back, full, once the mod was installed again.

## Things to know

- Commands (`/phasecraft ...`) need operator rights. See [Getting started](docs/GETTING_STARTED.md).
- Hidden blocks make no sound in the visible world.
- No mob spawns in the hidden layer.
- Hidden beds and respawn anchors are for show: you can't sleep in them, set your respawn point with them or
  charge them.
- Found a bug? [Open an issue](https://github.com/trapperl/phasecraft/issues).

## Some builds

Each of these is a GameTest in this repository, so every build checks it still works.

**A 3x3 flush door,** famously hard in vanilla, because the centre block has to move twice. Here all the
machinery is hidden:

| Closed | Hidden layer shown (H) | Open |
| --- | --- | --- |
| ![A tunnel ending in a flush 3x3 wall](docs/images/door3-closed.png) | ![The same view with the hidden pistons and wiring around the door showing through](docs/images/door3-closed-overlay.png) | ![The door has gone and the tunnel opens to daylight](docs/images/door3-open.png) |

**A floor that becomes stairs.** One lever turns flat floor into stairs down to a cellar:

| Closed | Hidden layer shown (H) | Open |
| --- | --- | --- |
| ![Flat stone floor](docs/images/stairs-closed.png) | ![The same floor with the hidden pistons and wiring underneath showing through](docs/images/stairs-closed-overlay.png) | ![The floor has opened into stairs down to a cellar with a chest and a lantern](docs/images/stairs-open.png) |

**A secret room behind a bookshelf wall.** Click the right bookshelf and two others slide into the wall. There
is no button or lever anywhere, only bookshelves:

| What everyone sees | Hidden layer shown (H) |
| --- | --- |
| ![A plain wall of bookshelves](docs/images/secret-room-wall.png) | ![The same wall with the hidden pistons, wiring and a copper bulb showing through](docs/images/secret-room-wall-overlay.png) |

**A trapdoor corridor.** Step on the wrong tile and the floor ahead drops into a pit. The trigger is a hidden
pressure plate:

| What everyone sees | Hidden layer shown (H) |
| --- | --- |
| ![A narrow corridor with a plain stone floor](docs/images/trap-corridor.png) | ![The same corridor with the hidden pressure plate and pistons under the floor showing through](docs/images/trap-corridor-overlay.png) |

Also built and tested: a round iris door, a castle tower that takes itself apart, a hole in the sea, a bridge
that appears under your feet, a track laid ahead of a minecart, a combination lock, a pixel wall, a sorting machine, a skeleton farm and a flying machine with a hidden engine.

## For developers

PhaseCraft is built with coding agents: a person picks the features and plays the results, and agents write the
code. Nothing counts as done until it passes automated tests in a running game (Minecraft's GameTest
framework). Every build runs hundreds of them, with and without Lithium, across a server restart, and on the
client with OpenGL, Vulkan, Sodium, and Iris with a shader pack.

- [Getting started](docs/GETTING_STARTED.md): building from source, tests, the local dev server
- [Architecture](docs/ARCHITECTURE.md): how the hidden layer works, and the decisions behind it
- [Build rules](docs/BUILD_RULES.md): how contraptions are designed and checked

## License

MIT: see [LICENSE](LICENSE). PhaseCraft bundles the
[Common Protection API](https://github.com/Patbox/common-protection-api) (MIT).
