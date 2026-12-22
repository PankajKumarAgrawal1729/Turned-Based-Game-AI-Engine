import java.util.Scanner;

import api.AIEngine;
import api.GameEngine;
import api.RuleEngine;
import game.Board;
import game.Cell;
import game.Move;
import game.Player;

public class App {
    public static void main(String[] args) {
        // App is the composition point: it wires game creation, rules, and AI
        // together without implementing those responsibilities itself.
        GameEngine gameEngine = new GameEngine();
        AIEngine aiEngine = new AIEngine();
        RuleEngine ruleEngine = new RuleEngine();

        Board board = gameEngine.start("TikTokToe");

        // Console input is still read directly here. The automated tests bypass this
        // UI and exercise the game engines with explicit move coordinates.
        int row, col;
        try (Scanner scanner = new Scanner(System.in)) {
            while (!ruleEngine.getState(board).isOver()) {
                Player human = new Player("X");
                Player computer = new Player("O");
                System.out.println(board);
                System.out.println("Make your move: ");
                row = scanner.nextInt();
                col = scanner.nextInt();

                Move oppMove = new Move(new Cell(row, col), human);
                gameEngine.move(board, oppMove);
                System.out.println(board);
                if (!ruleEngine.getState(board).isOver()) {
                    Move computerMove = aiEngine.suggestMove(computer, board);
                    gameEngine.move(board, computerMove);
                }
            }
        }
        System.out.println("Game Result: " + ruleEngine.getState(board));
        System.out.println(board);
    }
}
