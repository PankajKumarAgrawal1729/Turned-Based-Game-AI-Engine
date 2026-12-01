package game;

public class Cell {
    // V3 gives a move a coordinate object instead of passing row and column
    // separately, though the object does not validate the board-specific bounds.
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
