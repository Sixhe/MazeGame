package Model;

/**
 * The {@code Player} class represents the player-controlled mouse character
 * within the maze game. The player navigates the maze, collecting cheese
 * pieces while avoiding cats.
 *
 * <p>This class tracks the player's current position in the maze, as well as
 * the number of cheese pieces collected. The player moves based on directional
 * input, and each cheese collection increases the count in {@code collectedCheeseCount}.
 *
 * <p>The player's objective is to collect the required number of cheese pieces
 * to win the game while avoiding collision with cats.
 */
public class Player {
    private Position position = new Position(1,1);

    private int collectedCheeseCount = 0;

    public void setPosition(Position position) {
        this.position = position;
    }

    public void collectCheese() {
        collectedCheeseCount++;
    }

    public Position getPosition() {
        return position;
    }

    public int getCollectedCheeseCount() {
        return collectedCheeseCount;
    }

}
