package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AdjacentComputerPlayerTest {

    @Test
    void testEmptyBoardChoosesValidMove() {
        Board board = new Board();
        AdjacentComputerPlayer computer =
                new AdjacentComputerPlayer("X");

        int move = computer.chooseMove(board, 0);

        assertTrue(move >= 1 && move <= 9);
        assertTrue(board.isValidMove(move));
    }

    @Test
    void testChoosesSpaceToRight() {
        Board board = new Board();
        AdjacentComputerPlayer computer =
                new AdjacentComputerPlayer("O");

        board.makeMove(1, "X");

        int move = computer.chooseMove(board, 1);

        assertEquals(2, move);
    }

    @Test
    void testChoosesSpaceToLeftWhenRightIsUnavailable() {
        Board board = new Board();
        AdjacentComputerPlayer computer =
                new AdjacentComputerPlayer("O");

        board.makeMove(2, "X");
        board.makeMove(3, "O");

        int move = computer.chooseMove(board, 2);

        assertEquals(1, move);
    }

    @Test
    void testChoosesSpaceAboveWhenRightAndLeftAreUnavailable() {
        Board board = new Board();
        AdjacentComputerPlayer computer =
                new AdjacentComputerPlayer("O");

        board.makeMove(5, "X");
        board.makeMove(6, "O");
        board.makeMove(4, "O");

        int move = computer.chooseMove(board, 5);

        assertEquals(2, move);
    }

    @Test
    void testChoosesSpaceBelowWhenOtherDirectionsAreUnavailable() {
        Board board = new Board();
        AdjacentComputerPlayer computer =
                new AdjacentComputerPlayer("O");

        board.makeMove(2, "X");
        board.makeMove(3, "O");
        board.makeMove(1, "O");

        int move = computer.chooseMove(board, 2);

        assertEquals(5, move);
    }

    @Test
    void testRightMoveDoesNotWrapToNextRow() {
        Board board = new Board();
        AdjacentComputerPlayer computer =
                new AdjacentComputerPlayer("O");

        board.makeMove(3, "X");

        int move = computer.chooseMove(board, 3);

        assertEquals(2, move);
    }

    @Test
    void testChoosesRandomValidMoveWhenAdjacentSpacesAreUnavailable() {
        Board board = new Board();
        AdjacentComputerPlayer computer =
                new AdjacentComputerPlayer("O");

        board.makeMove(5, "X");
        board.makeMove(6, "O");
        board.makeMove(4, "O");
        board.makeMove(2, "O");
        board.makeMove(8, "O");

        int move = computer.chooseMove(board, 5);

        assertTrue(board.isValidMove(move));
        assertTrue(move == 1 || move == 3 || move == 7 || move == 9);
    }
}