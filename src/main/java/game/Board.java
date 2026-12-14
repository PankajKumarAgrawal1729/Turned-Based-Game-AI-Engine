package main.java.game;

public abstract class Board {
    // This shared move contract lets the engine delegate placement without knowing
    // each board's internal representation. State and rule contracts remain separate
    // design questions.

    public abstract void move(Move move);
}
