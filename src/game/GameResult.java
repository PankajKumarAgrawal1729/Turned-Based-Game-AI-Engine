package game;

public class GameResult {
    // V2 centralizes the result type in the game package, but these fields are still
    // package-visible and use a string sentinel instead of a typed outcome.
    boolean isOver;
    String winner;

    public GameResult(boolean isOver, String winner) {
        this.isOver = isOver;
        this.winner = winner;
    }
}
