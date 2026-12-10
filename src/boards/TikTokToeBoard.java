package boards;

import java.util.Arrays;

import game.Board;
import game.Cell;

public class TikTokToeBoard extends Board {
    // V4 makes this concrete board printable and reusable through basic access
    // methods, but it remains a mutable, fixed-size string array.
    String[][] cells = new String[3][3];

    public String getCell(int i, int j) {
        // Centralizing reads is a step toward encapsulation, but coordinates are not
        // checked and callers still need to understand this board's grid.
        return cells[i][j];
    }

    public void setCell(Cell cell, String symbol) {
        // V4 can update a named coordinate, but this operation still does not
        // check bounds, occupancy, or whether the symbol belongs to a valid player.
        cells[cell.getRow()][cell.getCol()] = symbol;
    }

    @Override
    public String toString() {
        // V4 makes the board visible in the console loop. This simple rendering
        // exposes the underlying fixed grid and does not yet normalize null cells.
        String result = "";

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result += cells[i][j] + " |";
            }
            result += "\n";
        }

        return result;
    }

}
