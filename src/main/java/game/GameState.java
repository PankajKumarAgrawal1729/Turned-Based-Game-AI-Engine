package main.java.game;

public class GameState {
    // RuleEngine returns this snapshot to the application and tests. The simple
    // model is still mutable and uses "-" to represent a draw or no winner.
    boolean isOver;
    String winner;

    public GameState(boolean isOver, String winner) {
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
