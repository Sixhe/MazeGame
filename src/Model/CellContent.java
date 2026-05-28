package Model;

/**
 * The {@code CellContent} enum defines the types of content that a cell
 * in the maze can contain.
 *
 * <p>Each enum constant represents a different possible state for a cell,
 * such as whether it is empty, contains a wall, the player, a cat, cheese,
 * or the marker for the player's death location. These contents are used
 * to control game interactions and display appropriate symbols on the game
 * interface.
 *
 * <ul>
 *     <li>{@code EMPTY} - Represents an empty cell.</li>
 *     <li>{@code WALL} - Represents a cell with a wall that players and cats cannot pass through.</li>
 *     <li>{@code PLAYER} - Indicates the cell currently occupied by the player.</li>
 *     <li>{@code CAT} - Indicates the cell currently occupied by a cat.</li>
 *     <li>{@code CHEESE} - Represents a cell containing a piece of cheese.</li>
 *     <li>{@code DEAD_PLAYER} - Marks the location where the player died (e.g., after colliding with a cat).</li>
 * </ul>
 */
public enum CellContent {
    EMPTY, WALL, PLAYER, CAT, CHEESE, DEAD_PLAYER
}
