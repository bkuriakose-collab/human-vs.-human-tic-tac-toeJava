package org.example;


public class Board {
    private String[] spaces;


    public Board() {
        spaces = new String[9];


        for (int i = 0; i < spaces.length; i++) {
            spaces[i] = String.valueOf(i + 1);
        }
    }


    public String getSpace(int position) {
        return spaces[position - 1];
    }


    public boolean isValidMove(int position) {
        if (position < 1 || position > 9) {
            return false;
        }


        String space = spaces[position - 1];


        return !space.equals("X") && !space.equals("O");
    }


    public boolean makeMove(int position, String symbol) {
        if (!isValidMove(position)) {
            return false;
        }


        spaces[position - 1] = symbol;
        return true;
    }


    public boolean hasWinner(String symbol) {
        return spaces[0].equals(symbol) && spaces[1].equals(symbol) && spaces[2].equals(symbol)
                || spaces[3].equals(symbol) && spaces[4].equals(symbol) && spaces[5].equals(symbol)
                || spaces[6].equals(symbol) && spaces[7].equals(symbol) && spaces[8].equals(symbol)
                || spaces[0].equals(symbol) && spaces[3].equals(symbol) && spaces[6].equals(symbol)
                || spaces[1].equals(symbol) && spaces[4].equals(symbol) && spaces[7].equals(symbol)
                || spaces[2].equals(symbol) && spaces[5].equals(symbol) && spaces[8].equals(symbol)
                || spaces[0].equals(symbol) && spaces[4].equals(symbol) && spaces[8].equals(symbol)
                || spaces[2].equals(symbol) && spaces[4].equals(symbol) && spaces[6].equals(symbol);
    }


    public boolean isFull() {
        for (int i = 0; i < spaces.length; i++) {
            if (!spaces[i].equals("X") && !spaces[i].equals("O")) {
                return false;
            }
        }


        return true;
    }


    public boolean isTie() {
        return isFull() && !hasWinner("X") && !hasWinner("O");
    }

    public boolean isEmpty() {
        return getMoveCount() == 0;
    }

    public int getMoveCount() {
        int count = 0;

        for (int i = 0; i < spaces.length; i++) {
            if (spaces[i].equals("X") || spaces[i].equals("O")) {
                count++;
            }
        }

        return count;
    }

    public boolean wouldWin(int position, String symbol) {
        if (!isValidMove(position)) {
            return false;
        }

        String originalValue = spaces[position - 1];

        spaces[position - 1] = symbol;
        boolean winner = hasWinner(symbol);
        spaces[position - 1] = originalValue;

        return winner;
    }




    public void reset() {
        for (int i = 0; i < spaces.length; i++) {
            spaces[i] = String.valueOf(i + 1);
        }
    }
    public void display() {
        System.out.println();
        System.out.println("  " + spaces[0] + "  |  " + spaces[1] + "  |  " + spaces[2]);
        System.out.println("-----+-----+-----");
        System.out.println("  " + spaces[3] + "  |  " + spaces[4] + "  |  " + spaces[5]);
        System.out.println("-----+-----+-----");
        System.out.println("  " + spaces[6] + "  |  " + spaces[7] + "  |  " + spaces[8]);
        System.out.println();
    }
}
