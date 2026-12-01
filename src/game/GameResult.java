package game;

public class GameResult {
    // V2 put the result in the shared game model; V3 has not yet made its outcome
    // immutable or strongly typed, so callers cannot safely distinguish a draw.
    boolean isOver;
    String winner;

    public GameResult(boolean isOver, String winner) {
        this.isOver = isOver;
        this.winner = winner;
    }
}
