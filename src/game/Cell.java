package game;

public class Cell {
    // V4 moves carry this coordinate object instead of passing row and column
    // separately, though the object still does not validate board-specific bounds.
    int row, col;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
