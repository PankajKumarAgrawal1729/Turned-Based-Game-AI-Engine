package game;

public class GameResult {
    // V4 uses GameResult in the main loop and for rendering, but it is still mutable
    // and uses a string as the winner; a draw is represented by the "-" sentinel.
    boolean isOver;
    String winner;

    public GameResult(boolean isOver, String winner) {
        this.isOver = isOver;
        this.winner = winner;
    }

    public boolean isOver() {
        return isOver;
    }

    public String getWinner() {
        return winner;
    }

    @Override
    public String toString() {
        return "GameResult [isOver=" + isOver + ", winner=" + winner + "]";
    }
}
