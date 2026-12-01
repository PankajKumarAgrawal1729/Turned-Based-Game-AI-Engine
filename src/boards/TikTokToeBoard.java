package boards;

import game.Board;

public class TikTokToeBoard extends Board {
    // V2 places this game-specific board in its own package, but its state still
    // has no public accessors or encapsulated operations for the engine to use.
    String[][] cells = new String[3][3];
}
