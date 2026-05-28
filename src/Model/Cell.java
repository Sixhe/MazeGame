package Model;

/**
 * The {@code Cell} class represents an individual cell within the maze grid.
 * Each cell can contain different content (e.g., wall, empty, cat, cheese)
 * and may be either revealed or hidden from the player's view.
 *
 * <p>Cells are essential components of the maze, with properties indicating
 * their content and visibility. The content of each cell is managed through
 * {@link CellContent}, which defines the type of item or obstacle in the cell.
 *
 * <p>Cells can be toggled between revealed and hidden states. The player's
 * movement progressively reveals cells within the maze.
 */
public class Cell {
    private CellContent content = CellContent.EMPTY;
    private boolean isRevealed = false;

    public CellContent getContent() {
        return content;
    }

    public void setContent(CellContent content) {
        this.content = content;
    }

    public void setRevealed(boolean revealed) {
        isRevealed = revealed;
    }

    public boolean isRevealed() {
        return isRevealed;
    }

    public void reveal(){
        isRevealed = !isRevealed;
    }

    public boolean isWall() {
        return content == CellContent.WALL;
    }
}