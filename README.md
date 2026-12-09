# ICoop — Fire & Water

[![CI](https://github.com/rublell/ICoop-Fire-and-Water/actions/workflows/ci.yml/badge.svg)](https://github.com/rublell/ICoop-Fire-and-Water/actions/workflows/ci.yml)
![Java 21](https://img.shields.io/badge/Java-21-orange)

A local two-player cooperative adventure game in Java. Two elemental characters, **Fire** and **Water**, explore several maps, solve elemental puzzles, collect items and team up to defeat a final boss.

Team project (2 students) for EPFL's CS-107 *Introduction to programming*, built on the course's educational 2D engine.

![ICoop: the starting area](docs/screenshot.png)

## Gameplay

- Two players on the same keyboard, with complementary elemental abilities
- Elemental walls and damage types that only one of the two characters can cross or survive
- Enemies (bomb foes, hell skulls) and a final boss, the Dark Lord, with a state machine (idle, attack, fire) and ranged attacks
- Items: keys, hearts, coins, orbs, bombs, sword, elemental staffs and a bow
- Pressure plates, doors and portals linking the areas

| Action | Red player (Fire) | Blue player (Water) |
|---|---|---|
| Move | `Z` `Q` `S` `D` | `I` `J` `K` `L` |
| Use item | `A` | `O` |
| Switch item | `E` | `U` |

`Space` skips a dialogue, `R` restarts the game, `T` restarts the current area.

## Technical design

- **Double dispatch (visitor pattern).** [`ICoopInteractionVisitor`](icoop/src/main/java/icoop/handler/ICoopInteractionVisitor.java) resolves interactions between any two entity types without `instanceof` chains: each entity accepts a visitor and each interactor provides a handler.
- **Entity hierarchy.** Players, foes, projectiles, walls and collectables share common abstractions (`ElementalEntity`, `Foe`, `Projectile`, `ICoopCollectable`).
- **Cell-based world.** [`ICoopBehavior`](icoop/src/main/java/icoop/area/ICoopBehavior.java) reads each map's behaviour image and assigns per-cell rules (walkable, flyable, elemental constraints).
- **State.** Health, invulnerability frames, inventory and active element per player; enemies driven by small state machines.
- **Maven multi-module build.** The game (`icoop/`) depends on the engine module (`game-engine/`).

## Run it

Requirements: JDK 21+ and Maven.

```bash
git clone https://github.com/rublell/ICoop-Fire-and-Water.git
cd ICoop-Fire-and-Water
mvn package
java -jar icoop/target/ICoop-jar-with-dependencies.jar
```

Or open the project in IntelliJ IDEA and run `icoop.Play`.

## Project structure

```text
icoop/src/main/java/icoop/
├── actor/        # Players, foes, boss, projectiles, items, walls
├── area/         # Areas and per-cell behaviour
│   └── maps/     # Individual maps
├── handler/      # Interaction visitor, inventory, HUD
├── ICoop.java    # Game logic and area transitions
└── Play.java     # Entry point
game-engine/      # Educational 2D engine provided by the course (rendering, input, areas, actors)
```

## Credits

Rendering, windowing, input and the base area/actor framework come from the PlayEngine engine provided by the CS-107 teaching team (`game-engine/`). The game itself lives in `icoop/`.
