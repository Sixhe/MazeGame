# Maze Model Assignment Summary

## Model Concept
- Create a maze exploration game where the player controls a mouse searching for cheese.
- The maze contains blind cats that can eat the mouse.
- The game is viewed from a top-down perspective.
- The maze is initially hidden and reveals as the player explores.

## Model Elements
- Mouse (player): Starts in the top-left corner.
- Cats: Start in the other three corners, move pseudo-randomly.
- Cheese: Randomly placed in the maze.

## Maze Requirements
- Size: 20 cells wide, 15 cells tall.
- Outer wall surrounding the maze.
- Randomly generated using a maze generation algorithm.
- No 2x2 squares of open cells or inner walls.
- All open cells must be connected.

## Gameplay
- Player moves using WASD keys.
- Cats move pseudo-randomly, avoiding immediate backtracking.
- Player collects cheese; new cheese appears after collection.
- Win condition: Collect 5 pieces of cheese.
- Lose condition: Player and cat occupy the same square.

## User Interface
- Text-based interface.
- Shows current game state, revealed maze portions, player position, cat positions, and cheese location.
- Displays cheese collected count.

## Special Features
- '?' key: Displays help information.
- 'm' key (cheat): Reveals entire map.
- 'c' key (cheat): Sets winning condition to 1 cheese.

## Technical Requirements
- Two packages: one for UI, one for game logic (model).
- Good object-oriented design with proper encapsulation.
- At least 3 streams used in the code.
- Adherence to provided style guide.

## Implementation Notes
- Model should not directly output to console; UI handles all display.
- Design should allow for potential future UI changes (e.g., web version).

## Design Tasks
1. CRC Cards
   - Create and document CRC cards for initial object-oriented design.
   - Submit as CRC.TXT, CRC.PDF, or CRC.JPG in the docs/ folder.

2. UML Class Diagram
   - Create an electronic UML class diagram for the OO design.
   - Include major classes, relationships, and key methods/fields.
   - Use a computer tool (e.g., Violet UML Editor, Draw.io, Visio).
   - Submit as CLASSDIAGRAM.PDF (or .PNG, .JPG) in the docs/ folder.

3. OOD Explanation
   - Explain how the OOD supports two interesting, non-trivial game actions/steps.
   - Submit as OODEXPLAINED.TXT or OODEXPLAINED.PDF in the docs/ folder.

## Implementation Requirements
- Implement the game in Java based on the OOD.
- Modifications to the initial design are allowed without updating design documents.
- Optional: Use SFU's GitLab for source control (keep project private during the course).

## Submission
- Submit a ZIP file of the IntelliJ project to CourSys, including:
  1. docs/CRC.TXT (or .PDF, .JPG)
  2. docs/CLASSDIAGRAM.PDF (or .PNG, .JPG)
  3. docs/OODEXPLAINED.TXT (or .PDF)
  4. All source code files
  5. IntelliJ project files
