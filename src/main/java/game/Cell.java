package main.java.game;

public class Cell {
    // A coordinate object keeps row and column together when constructing a Move.
    // Bounds are board-specific, so this value currently does not validate them.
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
