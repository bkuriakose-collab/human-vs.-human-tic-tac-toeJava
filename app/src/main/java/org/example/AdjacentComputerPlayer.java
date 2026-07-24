package org.example;

import java.util.Random;

public class AdjacentComputerPlayer extends Player {
    private Random random;

    public AdjacentComputerPlayer(String symbol) {
        super(symbol);
        random = new Random();
    }

    public int chooseMove(Board board, int previousMove) {
        if (board.isEmpty()) {
            return chooseRandomMove(board);
        }

        if (previousMove != 3
                && previousMove != 6
                && previousMove != 9
                && board.isValidMove(previousMove + 1)) {
            return previousMove + 1;
        }

        if (previousMove != 1
                && previousMove != 4
                && previousMove != 7
                && board.isValidMove(previousMove - 1)) {
            return previousMove - 1;
        }

        if (previousMove - 3 >= 1
                && board.isValidMove(previousMove - 3)) {
            return previousMove - 3;
        }

        if (previousMove + 3 <= 9
                && board.isValidMove(previousMove + 3)) {
            return previousMove + 3;
        }

        return chooseRandomMove(board);
    }

    private int chooseRandomMove(Board board) {
        int[] validMoves = new int[9];
        int validMoveCount = 0;

        for (int position = 1; position <= 9; position++) {
            if (board.isValidMove(position)) {
                validMoves[validMoveCount] = position;
                validMoveCount++;
            }
        }

        if (validMoveCount > 0) {
            int randomIndex = random.nextInt(validMoveCount);
            return validMoves[randomIndex];
        }

        return -1;
    }
}