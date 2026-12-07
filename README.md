# Dungeon Crawl

Dungeon Crawl is a team project: a Java game with a JavaFX interface and text-based levels. The player can explore the map, collect items, fight enemies, and save or load the game on designated tiles.

## Technologies

- Java and JavaFX for the game and its graphical interface
- Maven for dependencies and builds
- H2 for local game saves
- JUnit 5 for unit tests

The `pom.xml` contains two `maven-compiler-plugin` entries with different Java versions (11 and 16). Use at least Java 16; consolidating these build settings remains a follow-up task.

## Getting started

You need a JDK and Maven available on your command line. The repository does not include a Maven wrapper.

```bash
git clone https://github.com/CodecoolGlobal/dungeon-crawl-java-java-knights-2152.git
cd dungeon-crawl-java-java-knights-2152
git switch development
mvn javafx:run
```

The JavaFX entry point configured in Maven is `com.codecool.dungeoncrawl.logic.Game`. Running the game requires a desktop environment. The command above could not be verified during this review; see [Verification and known limitations](#verification-and-known-limitations).

## Gameplay and controls

| Keys | Action |
| --- | --- |
| Arrow keys or W, A, S, D | Move in four directions |

The levels are loaded from text files (`src/main/resources/map1.txt` and `map2.txt`). The interface shows the player's health, damage and inventory, along with the health of nearby characters. Stepping on a save (`m`) or load (`l`) tile triggers a save or load. Arrow tiles are used for level transitions. Saves use a local H2 database (`game_db`) in the working directory.

## Project structure

| Package / class | Responsibility |
| --- | --- |
| `logic/Game`, `ui/UI` | Start JavaFX, render the game and handle keyboard input |
| `logic/GameLogic` | Coordinate the current level and saving/loading |
| `logic/MapLoader` | Parse a text map into a `GameMap` |
| `data/GameMap`, `data/Cell` | Represent the map and its cells |
| `data/actors`, `data/items`, `data/TerrainObjects` | Define characters, items and terrain objects |
| `logic/GameDatabaseManager` | Save and load game state using H2 |

## Tests

With Maven installed, run:

```bash
mvn test
```

The repository includes tests for movement, neighboring cells and map parsing (`ActorTest`, `CellTest` and `MapLoaderTest`). The `CellTest.cellOnEdgeHasNoNeighbor` test expects `null` for a neighbor beyond the edge of the map, but the current `GameMap.getCell` returns the `(0,0)` cell for an invalid coordinate. This is a known mismatch between the test and the implementation; a passing test suite has not been verified.

## Verification and known limitations

This documentation is based on the source at commit `61faf96` on the `development` branch. Java 21 was available in the local review environment, but the `mvn` command was not. Neither the application nor the tests could therefore be run there. This execution blocker is an environment issue; the test mismatch described above is visible in the repository source.

Other improvements identified from the source:

- The `i` case in `MapLoader` has no `break`, so parsing a villager also places a baseball bat on the same cell.
- `Player.calculateAbilities` adds armor values again on each attack, which can increase defense over time.
- `GameLogic.setCurrentLevel` silently catches runtime exceptions, making a missing or invalid level difficult to diagnose.
- An automated save/load round-trip test would help verify that the complete game state is preserved.

## Team contributions

This project was developed by multiple contributors. Based on the Git history:

- **Zsófia Verbényi-Timár** worked on creating and collecting items, displaying the inventory, save/load behavior, map updates, and parts of the interface. She also added map parsing tests and arrow tiles.
- **Bence Szabolcsi** worked on enemies and NPCs, combat-related changes, player damage display, terrain and map content, and opening doors with a key.
- **Márton László** worked on movement restrictions, combat, moving enemies, the nearby-enemy health display, WASD controls, and transitions between levels. He also refactored parts of the game logic.

These are summaries of changes recorded under each contributor's name in the Git history; several features were developed across multiple commits and contributors.
