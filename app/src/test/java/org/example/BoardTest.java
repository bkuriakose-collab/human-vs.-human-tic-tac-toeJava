package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class BoardTest {
    @Test
    public void testBoardStartsWithNumbers() {
        Board board = new Board();


        assertEquals("1", board.getSpace(1));
        assertEquals("5", board.getSpace(5));
        assertEquals("9", board.getSpace(9));
    }


    @Test
    public void testValidMove() {
        Board board = new Board();


        assertTrue(board.isValidMove(1));
    }


    @Test
    public void testInvalidMoveTooLow() {
        Board board = new Board();


        assertFalse(board.isValidMove(0));
    }


    @Test
    public void testInvalidMoveTooHigh() {
        Board board = new Board();


        assertFalse(board.isValidMove(10));
    }


    @Test
    public void testMakeMove() {
        Board board = new Board();


        board.makeMove(1, "X");


        assertEquals("X", board.getSpace(1));
    }


    @Test
    public void testCannotTakeSameSpaceTwice() {
        Board board = new Board();


        board.makeMove(1, "X");


        assertFalse(board.makeMove(1, "O"));
        assertEquals("X", board.getSpace(1));
    }


    @Test
    public void testResetBoard() {
        Board board = new Board();


        board.makeMove(1, "X");
        board.reset();


        assertEquals("1", board.getSpace(1));
    }
    @Test
    public void testXWinsTopRow() {
        Board board = new Board();


        board.makeMove(1, "X");
        board.makeMove(2, "X");
        board.makeMove(3, "X");


        assertTrue(board.hasWinner("X"));
    }


    @Test
    public void testOWinsFirstColumn() {
        Board board = new Board();


        board.makeMove(1, "O");
        board.makeMove(4, "O");
        board.makeMove(7, "O");


        assertTrue(board.hasWinner("O"));
    }


    @Test
    public void testXWinsDiagonal() {
        Board board = new Board();


        board.makeMove(1, "X");
        board.makeMove(5, "X");
        board.makeMove(9, "X");


        assertTrue(board.hasWinner("X"));
    }


    @Test
    public void testBoardIsFull() {
        Board board = new Board();


        board.makeMove(1, "X");
        board.makeMove(2, "O");
        board.makeMove(3, "X");
        board.makeMove(4, "X");
        board.makeMove(5, "O");
        board.makeMove(6, "X");
        board.makeMove(7, "O");
        board.makeMove(8, "X");
        board.makeMove(9, "O");


        assertTrue(board.isFull());
    }


    @Test
    public void testTieGame() {
        Board board = new Board();


        board.makeMove(1, "X");
        board.makeMove(2, "O");
        board.makeMove(3, "X");
        board.makeMove(4, "X");
        board.makeMove(5, "O");
        board.makeMove(6, "O");
        board.makeMove(7, "O");
        board.makeMove(8, "X");
        board.makeMove(9, "X");


        assertTrue(board.isTie());
    }

    @Test
    public void testBoardStartsEmpty() {
        Board board = new Board();

        assertTrue(board.isEmpty());
    }

    @Test
    public void testBoardIsNotEmptyAfterMove() {
        Board board = new Board();

        board.makeMove(1, "X");

        assertFalse(board.isEmpty());
    }

    @Test
    public void testMoveCount() {
        Board board = new Board();

        board.makeMove(1, "X");
        board.makeMove(5, "O");

        assertEquals(2, board.getMoveCount());
    }

    @Test
    public void testMoveWouldWin() {
        Board board = new Board();

        board.makeMove(1, "X");
        board.makeMove(2, "X");

        assertTrue(board.wouldWin(3, "X"));
    }

    @Test
    public void testMoveWouldNotWin() {
        Board board = new Board();

        board.makeMove(1, "X");

        assertFalse(board.wouldWin(2, "X"));
    }
}
