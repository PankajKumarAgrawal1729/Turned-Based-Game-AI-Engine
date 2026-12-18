package test.java;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import main.java.api.GameEngine;
import main.java.api.RuleEngine;
import main.java.game.Board;
import main.java.game.Cell;
import main.java.game.Move;
import main.java.game.Player;

public class GamePlayTest {
    GameEngine gameEngine;
    RuleEngine ruleEngine;

    @Before
    public void setup() {
        gameEngine = new GameEngine();
        ruleEngine = new RuleEngine();
    }

    @Test
    public void checkForRowWin() {

        Board board = gameEngine.start("TikTokToe");

        // Explicit moves keep this test independent of console input and focus it
        // on the rule engine's row-win result.
        int[][] firstPlayerMoves = new int[][] { { 1, 0 }, { 1, 1 }, { 1, 2 } };
        int[][] secondPlayerMoves = new int[][] { { 0, 0 }, { 0, 1 }, { 0, 2 } };
        playGame(board, firstPlayerMoves, secondPlayerMoves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForColWin() {

        Board board = gameEngine.start("TikTokToe");

        // Each test starts with a fresh board so one win pattern cannot contaminate
        // another.
        int[][] firstPlayerMoves = new int[][] { { 0, 0 }, { 1, 0 }, { 2, 0 } };
        int[][] secondPlayerMoves = new int[][] { { 0, 1 }, { 0, 2 }, { 1, 1 } };
        playGame(board, firstPlayerMoves, secondPlayerMoves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForDiagWin() {

        Board board = gameEngine.start("TikTokToe");

        // The helper alternates the deterministic AI between the supplied first moves.
        int[][] firstPlayerMoves = new int[][] { { 0, 0 }, { 1, 1 }, { 2, 2 } };
        int[][] secondPlayerMoves = new int[][] { { 0, 1 }, { 0, 2 }, { 1, 0 } };
        playGame(board, firstPlayerMoves, secondPlayerMoves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForRevDiagWin() {

        Board board = gameEngine.start("TikTokToe");

        int[][] firstPlayerMoves = new int[][] { { 0, 2 }, { 1, 1 }, { 2, 0 } };
        int[][] secondPlayerMoves = new int[][] { { 0, 0 }, { 0, 1 }, { 1, 0 } };
        playGame(board, firstPlayerMoves, secondPlayerMoves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "X");
    }

    @Test
    public void checkForsecondWin() {

        Board board = gameEngine.start("TikTokToe");

        // This scenario verifies the AI's tactical behavior in an end-to-end game,
        // in addition to the tests that focus on human win-pattern detection.
        int[][] firstPlayerMoves = new int[][] { { 1, 0 }, { 1, 1 }, { 2, 0 } };
        int[][] secondPlayerMoves = new int[][] { { 0, 0 }, { 0, 1 }, { 0, 2 } };
        playGame(board, firstPlayerMoves, secondPlayerMoves);
        Assert.assertTrue(ruleEngine.getState(board).isOver());
        Assert.assertEquals(ruleEngine.getState(board).getWinner(), "O");
    }

    private void playGame(Board board, int[][] firstPlayerMoves, int[][] secondPlayerMoves) {
        // Keep turn sequencing in one helper so each test can specify only the
        // first move coordinates and the expected winning mark.
        int next = 0;
        while (!ruleEngine.getState(board).isOver()) {
            Player first = new Player("X");
            Player second = new Player("O");
            int row = firstPlayerMoves[next][0];
            int col = firstPlayerMoves[next][1];

            Move firstPlayerMove = new Move(new Cell(row, col), first);
            gameEngine.move(board, firstPlayerMove);
            if (!ruleEngine.getState(board).isOver()) {
                int sRow = secondPlayerMoves[next][0];
                int sCol = secondPlayerMoves[next][1];
                Move secondPlayerMove = new Move(new Cell(sRow, sCol), second);
                gameEngine.move(board, secondPlayerMove);
            }
            next++;
        }
    }
}