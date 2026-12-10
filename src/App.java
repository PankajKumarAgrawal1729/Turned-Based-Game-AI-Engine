import java.util.Scanner;

import api.GameEngine;
import game.Board;
import game.Cell;
import game.Move;
import game.Player;

public class App {
    public static void main(String[] args) {
        // V4 adds a first complete console flow: start a game, accept human input,
        // ask the engine for a computer move, and stop when the result is complete.
        GameEngine gameEngine = new GameEngine();

        Board board = gameEngine.start("TikTokToe");

        // Move coordinates are read directly from standard input. V4 does not yet
        // validate ranges or input types, so invalid console data can fail here.
        int row, col;
        Scanner scanner = new Scanner(System.in);
        while (!gameEngine.isComplete(board).isOver()) {
            Player human = new Player("X");
            Player computer = new Player("O");
            System.out.println(board);
            System.out.println("Make your move: ");
            row = scanner.nextInt();
            col = scanner.nextInt();

            Move oppMove = new Move(new Cell(row, col));
            gameEngine.move(board, human, oppMove);
            System.out.println(board);
            if (!gameEngine.isComplete(board).isOver()) {
                Move computerMove = gameEngine.suggestMove(computer, board);
                gameEngine.move(board, computer, computerMove);
            }
        }
        System.out.println("Game Result: " + gameEngine.isComplete(board));
        System.out.println(board);
        // gameEngine.start("Chess");
    }
}
