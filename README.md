# MazeGame

Cat and mouse maze adventure. Explore a randomly generated maze, collect cheese, and avoid blind cats.

## Game Rules
- Maze size is 20 columns by 15 rows with a solid outer wall.
- The player starts near the top-left; cats start in the other corners.
- Each turn: the player moves, then cats move.
- Win by collecting 5 pieces of cheese.
- Lose if a cat reaches the player.
- Fog-of-war: only nearby cells are revealed unless the map is shown.

## Controls
- W / A / S / D: move up / left / down / right
- ?: show help
- M: reveal the full map (cheat)
- C: set win condition to 1 cheese (cheat)
- Q: quit

## Legend
- #: wall
- @: player (mouse)
- !: cat
- $: cheese
- .: unexplored space
- X: dead player

## Build and Run
From the project root:

```bash
javac -d out src/Main.java src/Model/*.java src/UI/*.java
java -cp out Main
```

## Project Structure
- src/Main.java: program entry point
- src/UI/GameUI.java: console UI and game loop
- src/Model/*: core game logic and maze generation

## Implementation Notes
- Maze generation uses DFS to carve a perfect maze, then adds a few cycles while avoiding 2x2 open areas.
- Cats move pseudo-randomly and avoid immediate backtracking when possible.
- Cheese spawns randomly and a new piece appears after each collection until the win condition is met.
