package UI;

import Model.*;

import java.util.Scanner;

/**
 * The {@code GameUI} class provides a text-based interface for interacting with
 * the maze game. It displays the maze, captures user inputs, and manages game
 * progression based on user actions.
 *
 * <p>This class controls the game loop, updates the maze display, and processes
 * player actions such as movement, cheats, and quitting the game. It also
 * displays game messages and instructions for the player.
 *
 * <p>{@code GameUI} interacts with the core {@code Game} model, handling UI
 * feedback and managing the display of various game states (e.g., game over,
 * game won, ongoing play).
 */
public class GameUI {
    private final Scanner scanner;

    public GameUI() {
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        displayWelcomeMessage();
        displayInstructions();
        runGameLoop();
    }

    private void runGameLoop() {
        Game mazeGame = new Game();
        GameState gameState = GameState.ONGOING;

        while (gameState == GameState.ONGOING) {
            displayMaze(mazeGame);
            displayCheeseStatus(mazeGame);
            gameState = handleUserAction(mazeGame);
        }
        if (gameState == GameState.GAME_OVER) {
            displayMaze(mazeGame);
            revealMaze(mazeGame);
            displayMaze(mazeGame);
        }


        displayEndMessage(gameState);
    }

    private GameState handleUserAction(Game mazeGame) {
        char input = readUserInput();
        if (input == 'M') {
            revealMaze(mazeGame);
            return GameState.ONGOING;
        } else if (input == 'C') {
            activateCheeseCheat(mazeGame);
            return GameState.ONGOING;
        } else if (input == 'Q') {
            return GameState.QUIT;
        }

        GameState state = mazeGame.userMove(input);
        if (state == GameState.INVALID_MOVE) {
            System.out.println("Invalid move: You cannot move through walls!");
            return GameState.ONGOING;
        }

        return state;
    }

    private char readUserInput() {
        while (true) {
            System.out.print("Enter your move [WASD?]: ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() == 1 && isValidInput(input.charAt(0))) {
                return input.charAt(0);
            } else if (input.equals("?")) {
                displayInstructions();
            } else {
                System.out.println("Invalid input. Enter one of W (up), A (left), S (down), D (right), ? for help, M or C for cheats.");
            }
        }
    }

    private boolean isValidInput(char input) {
        return "WASDMCQ".indexOf(input) != -1;
    }

    private void activateCheeseCheat(Game mazeGame) {
        mazeGame.cheat();
        System.out.println("Cheat activated: You only need 1 cheese to win!");
    }

    private void revealMaze(Game mazeGame) {
        mazeGame.showMap();
    }

    private void displayCheeseStatus(Game mazeGame) {
        System.out.printf("Cheese collected: %d of %d%n",
                mazeGame.getPlayer().getCollectedCheeseCount(),
                mazeGame.getCHEESE_AMOUNT_TO_WIN());
    }

    private void displayWelcomeMessage() {
        System.out.println("----------------------------------------");
        System.out.println("Welcome to Cat and Mouse Maze Adventure!");
        System.out.println("by Tianxi Huang and Tran quang ngoc Cao");
        System.out.println("----------------------------------------");
    }

    private void displayInstructions() {
        System.out.print("""
                DIRECTIONS:
                    Find all the cheese before a cat eats you!
                LEGEND:
                    #: Wall
                    @: You (a mouse)
                    !: Cat
                    $: Cheese
                    .: Unexplored space
                MOVES:
                    Use W (up), A (left), S (down), and D (right) to move.
                    (You must press enter after each move).
                """);
    }

    private void displayMaze(Game mazeGame) {
        System.out.println();
        System.out.println("Maze:");
        Maze currentMaze = mazeGame.getMaze();

        for (int row = 0; row < currentMaze.getROW(); row++) {
            for (int column = 0; column < currentMaze.getCOLUMN(); column++) {
                Cell cell = currentMaze.getCell(row, column);
                System.out.print(getCellSymbol(cell, mazeGame.isMapShowed()));
            }
            System.out.println();
        }
    }

    private char getCellSymbol(Cell cell, boolean showMap) {
        if (!cell.isRevealed() && !showMap) {
            return '.';
        }

        return switch (cell.getContent()) {
            case EMPTY -> ' ';
            case WALL -> '#';
            case PLAYER -> '@';
            case CAT -> '!';
            case CHEESE -> '$';
            case DEAD_PLAYER -> 'X';
        };
    }

    private void displayEndMessage(GameState state) {
        switch (state) {
            case GAME_OVER -> System.out.println("Game Over: You've been caught by a cat!");
            case GAME_WON -> System.out.println("Congratulations! You've collected all the cheese!");
            case QUIT -> System.out.println("Canceling the game...");
            default -> System.out.println("Game ended unexpectedly.");
        }
    }
}
