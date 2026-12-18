package main.java.game;

public interface Board {
    // The interface lets callers submit moves without depending on board storage,
    // and lets AI code request an isolated copy for hypothetical move evaluation.
    void move(Move move);

    // A copy gives search code a separate state to experiment on. Each implementation
    // must copy mutable board contents rather than return or share the live instance.
    Board copy();
}
