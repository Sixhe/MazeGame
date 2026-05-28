package Model;

/**
 * The {@code Position} class represents a coordinate within the maze,
 * defined by its row and column. It is used to track the locations of
 * various game elements, such as the player, cats, and cheese.
 */
public class Position {
    private int row;
    private int column;

    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    // We save cheesePosition in a hashset, a set does not allow duplicate value, and Position is not a primitive type.
    // So we need hashCode to store the Position into a right 'bucket', and .equals to compare the actual in that bucket.
    // I use GPT to help me to explain this in order to use the HashSet (our idea to use the HashSet)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return row == position.row && column == position.column;
    }

    @Override
    public int hashCode() {
        return 31 * row + column;
    }
}
