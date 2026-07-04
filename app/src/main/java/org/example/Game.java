package org.example;
import java.util.Scanner;
public class Game {
    private Board board;
    private Player playerOne;
    private Player playerTwo;
    private Player currentPlayer;
    private Scanner scanner;


    public Game() {
        board = new Board();
        playerOne = new Player("X");
        playerTwo = new Player("O");
        currentPlayer = playerOne;
        scanner = new Scanner(System.in);
    }


    public void start() {
        boolean playAgain = true;


        System.out.println("Welcome to Tic-Tac-Toe!");


        while (playAgain) {
            playOneGame();
            playAgain = askPlayAgain();
        }


        System.out.println("Goodbye!");
    }


    public void playOneGame() {
        board.reset();
        currentPlayer = playerOne;
        boolean gameOver = false;


        while (!gameOver) {
            board.display();
            int move = getMove();


            boolean moveMade = board.makeMove(move, currentPlayer.getSymbol());


            if (moveMade) {
                if (board.hasWinner(currentPlayer.getSymbol())) {
                    board.display();
                    System.out.println("Player " + currentPlayer.getSymbol() + " wins!");
                    gameOver = true;
                } else if (board.isTie()) {
                    board.display();
                    System.out.println("The game ended in a draw!");
                    gameOver = true;
                } else {
                    switchPlayer();
                }
            } else {
                System.out.println("That is not a valid move! Try again.");
            }
        }
    }


    public int getMove() {
        while (true) {
            System.out.print("What is your move? ");
            String input = scanner.nextLine();
            input = input.trim();


            try {
                int move = Integer.parseInt(input);
                return move;
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid move! Try again.");
            }
        }
    }


    public boolean askPlayAgain() {
        while (true) {
            System.out.print("Would you like to play again (yes/no)? ");
            String input = scanner.nextLine();
            input = input.trim();


            if (input.equalsIgnoreCase("yes")) {
                return true;
            } else if (input.equalsIgnoreCase("no")) {
                return false;
            } else {
                System.out.println("That is not a valid entry!");
            }
        }
    }


    public void switchPlayer() {
        if (currentPlayer == playerOne) {
            currentPlayer = playerTwo;
        } else {
            currentPlayer = playerOne;
        }
    }


    public String getCurrentPlayerSymbol() {
        return currentPlayer.getSymbol();
    }
}
