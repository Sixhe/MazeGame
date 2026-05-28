package Model;

/**
 * The {@code GameState} enum represents the possible states of the game.
 *
 * <p>This enum is used to track the current state of the game, guiding
 * game flow and determining when the game is ongoing, has ended, or
 * requires specific feedback for the player.
 *
 * <ul>
 *     <li>{@code ONGOING} - The game is active, and the player can continue making moves.</li>
 *     <li>{@code INVALID_MOVE} - The player has attempted an invalid move, prompting a retry.</li>
 *     <li>{@code GAME_OVER} - The player has lost the game (e.g., caught by a cat).</li>
 *     <li>{@code GAME_WON} - The player has successfully won the game by collecting all required cheese.</li>
 *     <li>{@code QUIT} - The player has chosen to exit the game.</li>
 * </ul>
 */
public enum GameState {
    ONGOING,
    INVALID_MOVE,
    GAME_OVER,
    GAME_WON,
    QUIT
}