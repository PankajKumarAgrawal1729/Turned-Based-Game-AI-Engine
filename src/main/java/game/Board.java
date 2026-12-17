package main.java.game;

public interface Board {
    // The interface lets callers submit moves without depending on board storage.
    void move(Move move);

    // A copy gives search code a separate state to experiment on. Each implementation
    // must copy mutable board contents rather than return or share the live instance.
    Board copy();
}
