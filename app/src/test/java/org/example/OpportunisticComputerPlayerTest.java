package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OpportunisticComputerPlayerTest {

    @Test
    public void testFirstMoveIsCorner() {
        Board board = new Board();
        OpportunisticComputerPlayer computer =
                new OpportunisticComputerPlayer("X");

        int move = computer.chooseMove(board, "O");

        assertTrue(move == 1 || move == 3 || move == 7 || move == 9);
    }

    @Test
    public void testSecondMoveTakesCenter() {
        Board board = new Board();
        OpportunisticComputerPlayer computer =
                new OpportunisticComputerPlayer("O");

        board.makeMove(1, "X");

        int move = computer.chooseMove(board, "X");

        assertEquals(5, move);
    }

    @Test
    public void testComputerTakesWinningMove() {
        Board board = new Board();
        OpportunisticComputerPlayer computer =
                new OpportunisticComputerPlayer("X");

        board.makeMove(1, "X");
        board.makeMove(2, "X");
        board.makeMove(5, "O");

        int move = computer.chooseMove(board, "O");

        assertEquals(3, move);
    }

    @Test
    public void testComputerBlocksOpponent() {
        Board board = new Board();
        OpportunisticComputerPlayer computer =
                new OpportunisticComputerPlayer("X");

        board.makeMove(1, "O");
        board.makeMove(2, "O");
        board.makeMove(5, "X");

        int move = computer.chooseMove(board, "O");

        assertEquals(3, move);
    }

    @Test
    public void testWinningMoveComesBeforeBlockingMove() {
        Board board = new Board();
        OpportunisticComputerPlayer computer =
                new OpportunisticComputerPlayer("X");

        board.makeMove(1, "X");
        board.makeMove(2, "X");
        board.makeMove(4, "O");
        board.makeMove(5, "O");

        int move = computer.chooseMove(board, "O");

        assertEquals(3, move);
    }

    @Test
    public void testRandomMoveIsValid() {
        Board board = new Board();
        OpportunisticComputerPlayer computer =
                new OpportunisticComputerPlayer("X");

        board.makeMove(1, "X");
        board.makeMove(5, "O");

        int move = computer.chooseMove(board, "O");

        assertTrue(board.isValidMove(move));
    }
}