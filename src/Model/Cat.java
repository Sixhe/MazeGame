package Model;

/**
 * The {@code Cat} class represents a cat character within the maze game.
 * Cats are blind, moving pseudo-randomly within the maze, and cannot detect
 * the player directly.
 *
 * <p>Each cat has a current {@link Position} and a {@link Direction} indicating
 * the last move direction, which helps prevent immediate backtracking.
 *
 * <p>The cat interacts with the maze via its {@code position} and moves
 * independently of the player's actions, governed by game logic.
 *
 */
public class Cat {
    private Position position;
    private Direction lastDirection;

    public Cat(int row, int column) {
        this.position = new Position(row,column);
        this.lastDirection = null;
    }

    public Position getPosition() {
        return position;
    }

    public Direction getLastDirection() {
        return lastDirection;
    }

    public void setPosition(Position position, Direction moveDirection) {
        this.position = position;
        this.lastDirection = moveDirection;
    }

}