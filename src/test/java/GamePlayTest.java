package test.java;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import main.java.api.AIEngine;
import main.java.api.GameEngine;
import main.java.api.RuleEngine;
import main.java.game.Board;
import main.java.game.Cell;
import main.java.game.Move;
import main.java.game.Player;

public class GamePlayTest {
    GameEngine gameEngine;
    AIEngine aiEngine;
    RuleEngine ruleEngine;

    @Before
    public void setup() {
        gameEngine = new GameEngine();
        aiEngine = new AIEngine();
        ruleEngine = new RuleEngine();
    }

    @Test
    public void checkForRowWin() {

        Board board = gameEngine.start("TikTokToe");

        // Explicit moves keep this test independent of console input and focus it
        // on the rule engine's row-win result.
        int[][] moves = new int[][]{{1, 0}, {1, 1}, {1, 2}};
        playGame(board, moves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForColWin() {

        Board board = gameEngine.start("TikTokToe");

        // Each test starts with a fresh board so one win pattern cannot contaminate another.
        int[][] moves = new int[][]{{0, 0}, {1, 0}, {2, 0}};
        playGame(board, moves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForDiagWin() {

        Board board = gameEngine.start("TikTokToe");

        // The helper alternates the deterministic AI between the supplied human moves.
        int[][] moves = new int[][]{{0, 0}, {1, 1}, {2, 2}};
        playGame(board, moves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForRevDiagWin() {

        Board board = gameEngine.start("TikTokToe");

        int[][] moves = new int[][]{{0, 2}, {1, 1}, {2, 0}};
        playGame(board, moves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForComputerWin() {

        Board board = gameEngine.start("TikTokToe");

        // This scenario verifies that the AI's first-empty-cell policy can produce
        // a terminal win, not just that human win patterns are detected.
        int[][] moves = new int[][]{{1, 0}, {1, 1}, {2, 0}};
        playGame(board, moves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "O");
    }

    private void playGame(Board board, int[][] moves) {
        // Keep turn sequencing in one helper so each test can specify only the
        // human move coordinates and the expected winning mark.
        int row, col;
        int next = 0;
        while (!ruleEngine.getState(board).isOver()) {
            Player human = new Player("X");
            Player computer = new Player("O");
            row = moves[next][0];
            col = moves[next][1];
            next++;

            Move oppMove = new Move(new Cell(row, col), human);
            gameEngine.move(board, oppMove);
            if (!ruleEngine.getState(board).isOver()) {
                Move computerMove = aiEngine.suggestMove(computer, board);
                gameEngine.move(board, computerMove);
            }
        }
    }
}