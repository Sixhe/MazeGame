package Model;

/**
 * The {@code Direction} enum represents the four possible movement directions
 * in the maze: up, down, left, and right.
 *
 * <p>Each direction corresponds to a player's or cat's movement choice within
 * the maze, based on input commands or movement logic. This enum includes a
 * utility method to convert character input into a {@code Direction}.
 *
 * <ul>
 *     <li>{@code UP} - Moves up in the maze.</li>
 *     <li>{@code DOWN} - Moves down in the maze.</li>
 *     <li>{@code LEFT} - Moves left in the maze.</li>
 *     <li>{@code RIGHT} - Moves right in the maze.</li>
 * </ul>
 *
 * <p>The {@code fromChar} method translates character commands (e.g., 'W', 'A',
 * 'S', 'D') into corresponding directions, facilitating player input handling
 * within the game.
 */
public enum Direction {
    UP, DOWN, LEFT, RIGHT;

    public static Direction fromChar(char c) {
        return switch (Character.toUpperCase(c)) {
            case 'W' -> UP;
            case 'S' -> DOWN;
            case 'A' -> LEFT;
            case 'D' -> RIGHT;
            default -> throw new IllegalArgumentException("Invalid direction character: " + c);
        };
    }
}
