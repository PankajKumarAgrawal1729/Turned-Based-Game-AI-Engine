package game;

public class GameInfoBuilder {
    // The builder groups optional GameInfo fields behind named fluent steps. It
    // improves construction readability; validation and typed result fields can
    // be added once the result model is stabilized.
    private boolean isOver;
    private String winner;
    private boolean hasFork;
    private Player player;
    private int numberOfMoves;

    public GameInfoBuilder isOver(boolean isOver) {
        this.isOver = isOver;
        return this;
    }

    public GameInfoBuilder winner(String winner) {
        this.winner = winner;
        return this;
    }

    public GameInfoBuilder hasFork(boolean hasFork) {
        this.hasFork = hasFork;
        return this;
    }

    public GameInfoBuilder player(Player player) {
        this.player = player;
        return this;
    }

    public GameInfoBuilder numberOfMoves(int numberOfMoves) {
        this.numberOfMoves = numberOfMoves;
        return this;
    }

    public GameInfo build() {
        return new GameInfo(isOver, winner, hasFork, player, numberOfMoves);
    }
}
