package main.java.boards;

import main.java.game.Board;
import main.java.game.Cell;
import main.java.game.Move;

public class TikTokToeBoard extends Board {
    // The board owns its game state and implements the shared move operation.
    // Its fixed-size string array is simple, but moves are not validated.
    String[][] cells = new String[3][3];

    public String getCell(int i, int j) {
        // Centralizing reads is a step toward encapsulation, but coordinates are not
        // checked and callers still need to understand this board's grid.
        return cells[i][j];
    }

    public void setCell(Cell cell, String symbol) {
        // A named coordinate makes the update explicit, but this operation does not
        // check bounds, occupancy, or whether the symbol belongs to a valid player.
        cells[cell.getRow()][cell.getCol()] = symbol;
    }

    @Override
    public String toString() {
        // Rendering makes the state visible to the console and tests, though empty
        // cells currently appear as the string "null".
        String result = "";

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result += cells[i][j] + " |";
            }
            result += "\n";
        }

        return result;
    }

    @Override
    public void move(Move move) {
        // The board translates a complete move into its own storage representation.
        setCell(move.getCell(), move.getPlayer().symbol());
    }
}
