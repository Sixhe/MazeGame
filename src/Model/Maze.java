package Model;

import java.util.*;
import java.util.stream.Collectors;

public class Maze {
    private final int COLUMN = 20;
    private final int ROW = 15;
    private final Cell[][] cells;

    public Maze() {
        cells = new Cell[ROW][COLUMN];
        initializeMaze();
        generateMazePath();
        addCyclesPath();
    }

    private void initializeMaze() {
        for (int row = 0; row < ROW; row++) {
            for (int column = 0; column < COLUMN; column++) {
                cells[row][column] = new Cell();
                cells[row][column].setContent(CellContent.WALL); // Initially, all cells are walls
                if (column == 0 || column == COLUMN - 1 || row == 0 || row == ROW - 1) {
                    cells[row][column].reveal(); // Outer boundary walls are always revealed
                }
            }
        }
    }

    private void generateMazePath() {
        // Use DFS to generate a maze with no cycles first
        Stack<Position> stack = new Stack<>();
        Position start = new Position(1, 1);
        cells[start.getRow()][start.getColumn()].setContent(CellContent.EMPTY);
        stack.push(start);

        while (!stack.isEmpty()) {
            Position current = stack.peek();
            List<Position> neighbors = getUnvisitedNeighbors(current);

            if (!neighbors.isEmpty()) {
                Position next = neighbors.get(new Random().nextInt(neighbors.size()));
                removeWallBetween(current, next);
                cells[next.getRow()][next.getColumn()].setContent(CellContent.EMPTY);  // Make next cell an open path
                stack.push(next);
            } else {
                stack.pop();
            }
        }
    }

    private List<Position> getUnvisitedNeighbors(Position pos) {
        int[][] directions = {{-2, 0}, {2, 0}, {0, -2}, {0, 2}};

        return Arrays.stream(directions)
                .map(dir -> new Position(pos.getRow() + dir[0], pos.getColumn() + dir[1]))
                .filter(p -> isInBounds(p.getRow(), p.getColumn()) && cells[p.getRow()][p.getColumn()].isWall())
                .collect(Collectors.toList());
    }

    private boolean creates2x2OpenArea(int row, int col) {
        // Temporarily set the cell to EMPTY
        CellContent originalContent = cells[row][col].getContent();
        cells[row][col].setContent(CellContent.EMPTY);

        boolean result = false;
        for (int dr = -1; dr <= 0; dr++) {
            for (int dc = -1; dc <= 0; dc++) {
                int r = row + dr;
                int c = col + dc;
                if (r >= 0 && c >= 0 && r + 1 < ROW && c + 1 < COLUMN) {
                    if (!cells[r][c].isWall() && !cells[r][c + 1].isWall() && !cells[r + 1][c].isWall() && !cells[r + 1][c + 1].isWall()) {
                        result = true;
                        break;
                    }
                }
            }
            if (result) break;
        }

        // Restore the original content
        cells[row][col].setContent(originalContent);
        return result;
    }

    private void removeWallBetween(Position a, Position b) {
        int row = (a.getRow() + b.getRow()) / 2;
        int col = (a.getColumn() + b.getColumn()) / 2;

        // Only remove the wall if doing so does not create a 2x2 open area
        if (!creates2x2OpenArea(row, col)) {
            cells[row][col].setContent(CellContent.EMPTY);
        }
    }

    private void addCyclesPath() {
        Random rand = new Random();

        // Create a list of all inner cell positions to stream over
        List<Position> innerCells = new ArrayList<>();
        for (int r = 1; r < ROW - 1; r++) {
            for (int c = 1; c < COLUMN - 1; c++) {
                innerCells.add(new Position(r, c));
            }
        }

        innerCells.stream()
                .filter(p -> cells[p.getRow()][p.getColumn()].isWall())  // Only consider walls
                .filter(_ -> rand.nextDouble() < 0.2)                     // 20% chance to remove wall
                .filter(p -> !creates2x2OpenArea(p.getRow(), p.getColumn())) // Check 2x2 open area constraint
                .forEach(p -> cells[p.getRow()][p.getColumn()].setContent(CellContent.EMPTY)); // Remove wall
    }

    private boolean isInBounds(int row, int col) {
        return row > 0 && col > 0 && row < ROW - 1 && col < COLUMN - 1;
    }

    public Cell getCell(int row, int column) {
        return cells[row][column];
    }


    public void revealAdjacentCells(int row, int column) {
        List<Position> adjacentPositions = new ArrayList<>();
        for (int drow = -1; drow <= 1; drow++) {
            for (int dcol = -1; dcol <= 1; dcol++) {
                adjacentPositions.add(new Position(row + drow, column + dcol));
            }
        }

        adjacentPositions.stream()
                .filter(p -> p.getRow() >= 0 && p.getRow() < ROW
                        && p.getColumn() >= 0 && p.getColumn() < COLUMN)
                .forEach(p -> cells[p.getRow()][p.getColumn()].setRevealed(true));
    }


    public int getCOLUMN() {
        return COLUMN;
    }

    public int getROW() {
        return ROW;
    }

    public void swapWithPosition(Position p1, Position p2) {
        swapTwoCells(this.cells[p1.getRow()][p1.getColumn()], this.cells[p2.getRow()][p2.getColumn()]);
    }

    public void swapTwoCells(Cell a, Cell b) {
        CellContent tempContent = a.getContent();
        a.setContent(b.getContent());
        b.setContent(tempContent);
    }
}
