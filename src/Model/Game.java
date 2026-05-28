package Model;

import java.util.*;
import java.util.stream.Collectors;

/**
 * The {@code Game} class manages the overall state and logic of the maze game,
 * including player movements, cat movements, and interactions with cheese and
 * game boundaries. It tracks the player's progress, enforces rules, and handles
 * game events like collecting cheese, encountering cats, and revealing parts of
 * the maze.
 *
 * <p>This class is responsible for initializing the maze, placing the player and
 * cats, generating cheese positions, and processing player inputs and actions.
 * It also manages the state transitions between different game outcomes such as
 * winning, losing, or continuing the game.
 */
public class Game {
    private final Maze maze = new Maze();
    private final Player player = new Player();
    private final List<Cat> cats = new ArrayList<>();
    private final Set<Position> cheesePositions = new HashSet<>();
    private int CHEESE_AMOUNT_TO_WIN = 5;
    private boolean isMapShowed = false;

    // -------------------- Constructor & Others --------------------
    public Game() {
        maze.getCell(1, 1).setContent(CellContent.PLAYER);
        maze.revealAdjacentCells(1,1); // Reveal the player's starting cell

        addCat(1, maze.getCOLUMN() - 2);
        addCat(maze.getROW() - 2, 1);
        addCat(maze.getROW() - 2, maze.getCOLUMN() - 2);

        addNewCheese();
    }

    public Player getPlayer() {
        return player;
    }

    public Maze getMaze() {
        return maze;
    }

    public int getCHEESE_AMOUNT_TO_WIN() {
        return CHEESE_AMOUNT_TO_WIN;
    }

    public boolean isMapShowed() {
        return isMapShowed;
    }

    public void cheat() {
        this.CHEESE_AMOUNT_TO_WIN = 1;
    }

    public void showMap() {
        isMapShowed = true;
        for (int row = 0; row < maze.getROW(); row++) {
            for (int column = 0; column < maze.getCOLUMN(); column++) {
                if (!maze.getCell(row, column).isRevealed()) {
                    maze.getCell(row, column).reveal();
                }
            }
        }
    }

    // -------------------- Cheese Methods --------------------
    private void addNewCheese() {
        Random rand = new Random();
        int row, column;
        Cell cell;

        do {
            row = rand.nextInt(maze.getROW());
            column = rand.nextInt(maze.getCOLUMN());
            cell = maze.getCell(row, column);
        } while (cell.isWall() ||
                cell.getContent() == CellContent.PLAYER ||
                cheesePositions.contains(new Position(row, column)));

        // Add cheese to the cell and track its position
        cheesePositions.add(new Position(row, column));
        cell.setContent(CellContent.CHEESE);
        cell.reveal();
    }

    private void collectCheese(Position from, Position to) {
        player.collectCheese();
        player.setPosition(to);

        // Remove this cheese position from tracking
        cheesePositions.remove(to);

        maze.getCell(to.getRow(), to.getColumn()).setContent(CellContent.EMPTY);
        maze.swapWithPosition(from, to);

        // Add new cheese if we haven't won yet
        if (player.getCollectedCheeseCount() < CHEESE_AMOUNT_TO_WIN) {
            addNewCheese();
        }
    }

    // -------------------- Cat Movement Methods --------------------
    private void addCat(int row, int column) {
        cats.add(new Cat(row, column));
        maze.getCell(row, column).setContent(CellContent.CAT);
        maze.getCell(row, column).reveal();
    }

    public void catMove() {
        cats.forEach(this::moveOneCat);
    }

    private void moveOneCat(Cat cat) {
        List<Direction> possibleDirections = getValidDirectionsForCat(cat);
        if (possibleDirections.isEmpty()) return;

        // Select a random direction and calculate the new position
        Direction moveDirection = selectRandomDirection(possibleDirections);
        Position currentPosition = cat.getPosition();
        Position newPosition = calculateNewPosition(currentPosition, moveDirection);

        // Check if cat is moving into player's position
        if (maze.getCell(newPosition.getRow(), newPosition.getColumn()).getContent() == CellContent.PLAYER) {
            maze.getCell(newPosition.getRow(), newPosition.getColumn()).setContent(CellContent.DEAD_PLAYER);
            cat.setPosition(newPosition, moveDirection);
        }

        // Update cell content based on whether cheese was present (preserve the cheese)
        updateCurrentCellContent(currentPosition);

        // Move the cat to the new position and update the cell contents
        cat.setPosition(newPosition, moveDirection);
        updateNewcellContent(newPosition);
    }

    private List<Direction> getValidDirectionsForCat(Cat cat) {
        Direction oppositeDirection = getOppositeDirection(cat.getLastDirection());

        // Checking all 4 directions
        List<Direction> validDirections = Arrays.stream(Direction.values())
                .filter(dir -> dir != oppositeDirection) // Skip backtracking unless no other options (handle below)
                .filter(dir -> isDirectionValidForCat(cat.getPosition(), dir)) // Check move validity
                .collect(Collectors.toList());

        // Allow backtracking if no other valid moves are available
        if (validDirections.isEmpty() && isDirectionValidForCat(cat.getPosition(), oppositeDirection)) {
            validDirections.add(oppositeDirection);
        }

        return validDirections;
    }

    private Direction getOppositeDirection(Direction dir) {
        if (dir == null) return null;
        return switch (dir) {
            case UP -> Direction.DOWN;
            case DOWN -> Direction.UP;
            case LEFT -> Direction.RIGHT;
            case RIGHT -> Direction.LEFT;
        };
    }

    private boolean isDirectionValidForCat(Position currentPosition, Direction dir) {
        Position newPosition = calculateNewPosition(currentPosition, dir);

        Cell targetCell = maze.getCell(newPosition.getRow(), newPosition.getColumn());
        return !targetCell.isWall() && targetCell.getContent() != CellContent.CAT;
    }

    private Direction selectRandomDirection(List<Direction> possibleDirections) {
        return possibleDirections.stream()
                .skip(new Random().nextInt(possibleDirections.size()))
                .findFirst()
                .orElse(null);
    }

    private void updateCurrentCellContent(Position currentPosition) {
        boolean hadCheese = cheesePositions.contains(currentPosition);
        maze.getCell(currentPosition.getRow(), currentPosition.getColumn())
                .setContent(hadCheese ? CellContent.CHEESE : CellContent.EMPTY);
        if (!hadCheese) {
            maze.getCell(currentPosition.getRow(), currentPosition.getColumn()).reveal();
        }
    }

    private void updateNewcellContent(Position newPosition) {
        Cell newCell = maze.getCell(newPosition.getRow(), newPosition.getColumn());
        newCell.setContent(CellContent.CAT);
        newCell.setRevealed(true);
    }

    // -------------------- User Move --------------------
    public GameState userMove(char input) {
        Direction direction = Direction.fromChar(input);
        Position currentPosition = player.getPosition();
        Position newPosition = calculateNewPosition(currentPosition, direction);

        GameState state = handlePlayerMove(currentPosition, newPosition);
        if (state != GameState.ONGOING) {
            return state;
        }

        maze.revealAdjacentCells(newPosition.getRow(), newPosition.getColumn());

        catMove();

        if (isPlayerCaught()) {
            maze.getCell(currentPosition.getRow(), currentPosition.getColumn()).setContent(CellContent.EMPTY);
            maze.getCell(newPosition.getRow(), newPosition.getColumn()).setContent(CellContent.DEAD_PLAYER);
            return GameState.GAME_OVER;
        }

        return GameState.ONGOING;
    }

    private GameState handlePlayerMove(Position from, Position to) {
        Cell newCell = maze.getCell(to.getRow(), to.getColumn());

        if (newCell.isWall()) {
            return GameState.INVALID_MOVE;
        }

        switch (newCell.getContent()) {
            case EMPTY -> movePlayer(from, to);
            case CHEESE -> {
                collectCheese(from, to);
                if (player.getCollectedCheeseCount() >= CHEESE_AMOUNT_TO_WIN) {
                    return GameState.GAME_WON;
                }
            }
            case CAT -> {
                maze.getCell(from.getRow(), from.getColumn()).setContent(CellContent.EMPTY);
                maze.getCell(to.getRow(), to.getColumn()).setContent(CellContent.DEAD_PLAYER);
                player.setPosition(to);
                return GameState.GAME_OVER;
            }
        }
        return GameState.ONGOING;
    }

    private boolean isPlayerCaught() {
        Position playerPos = player.getPosition();
        Cell currentCell = maze.getCell(playerPos.getRow(), playerPos.getColumn());
        return currentCell.getContent() == CellContent.CAT ||
                currentCell.getContent() == CellContent.DEAD_PLAYER;
    }

    private Position calculateNewPosition(Position current, Direction direction) {
        int newRow = current.getRow();
        int newColumn = current.getColumn();
        switch (direction) {
            case UP -> newRow--;
            case DOWN -> newRow++;
            case LEFT -> newColumn--;
            case RIGHT -> newColumn++;
        }
        return new Position(newRow, newColumn);
    }

    private void movePlayer(Position from, Position to) {
        player.setPosition(to);
        maze.swapWithPosition(from, to);
    }
}
