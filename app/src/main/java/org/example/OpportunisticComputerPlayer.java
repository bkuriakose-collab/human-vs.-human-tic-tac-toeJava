package org.example;

import java.util.Random;

public class OpportunisticComputerPlayer extends Player {
    private Random random;

    public OpportunisticComputerPlayer(String symbol) {
        super(symbol);
        random = new Random();
    }

    public int chooseMove(Board board, String opponentSymbol) {


        if (board.isEmpty()) {
            int[] corners = {1, 3, 7, 9};
            int randomIndex = random.nextInt(corners.length);

            return corners[randomIndex];
        }


        if (board.getMoveCount() == 1 && board.isValidMove(5)) {
            return 5;
        }


        for (int position = 1; position <= 9; position++) {
            if (board.wouldWin(position, getSymbol())) {
                return position;
            }
        }

        .
        for (int position = 1; position <= 9; position++) {
            if (board.wouldWin(position, opponentSymbol)) {
                return position;
            }
        }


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