package org.example;
import java.util.Scanner;
public class Game {
    private Board board;
    private Player playerOne;
    private Player playerTwo;
    private Player currentPlayer;
    private Scanner scanner;
    private int previousMove;


    public Game() {
        board = new Board();
        scanner = new Scanner(System.in);
        setGameMode(1);
    }


    public void start() {
        boolean playAgain = true;


        System.out.println("Welcome to Tic-Tac-Toe!");

        int gameMode = getGameMode();
        setGameMode(gameMode);


        while (playAgain) {
            playOneGame();
            playAgain = askPlayAgain();
        }


        System.out.println("Goodbye!");
    }


    public void playOneGame() {
        board.reset();
        currentPlayer = playerOne;
        previousMove = 0;
        boolean gameOver = false;


        while (!gameOver) {
            board.display();

            int move;

            if (currentPlayer instanceof AdjacentComputerPlayer) {
                AdjacentComputerPlayer computer =
                        (AdjacentComputerPlayer) currentPlayer;

                move = computer.chooseMove(board, previousMove);

                System.out.println(
                        "Adjacent computer " + currentPlayer.getSymbol()
                                + " chooses space " + move + "."
                );
            } else if (currentPlayer instanceof OpportunisticComputerPlayer) {
                OpportunisticComputerPlayer computer =
                        (OpportunisticComputerPlayer) currentPlayer;

                move = computer.chooseMove(board, getOpponentSymbol());

                System.out.println(
                        "Opportunistic computer " + currentPlayer.getSymbol()
                                + " chooses space " + move + "."
                );
            } else {
                System.out.println("Player " + currentPlayer.getSymbol() + "'s turn.");
                move = getMove();
            }

            boolean moveMade = board.makeMove(move, currentPlayer.getSymbol());


            if (moveMade) {
                previousMove = move;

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

    public int getGameMode() {
        while (true) {
            System.out.println();
            System.out.println("Choose a game mode:");
            System.out.println("1. Human vs Human");
            System.out.println("2. Human vs Opportunistic Computer");
            System.out.println("3. Opportunistic Computer vs Human");
            System.out.println("4. Human vs Adjacent Computer");
            System.out.println("5. Adjacent Computer vs Human");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine();
            input = input.trim();

            try {
                int gameMode = Integer.parseInt(input);

                if (gameMode >= 1 && gameMode <= 5) {
                    return gameMode;
                }

                System.out.println("That is not a valid choice!");
            } catch (NumberFormatException e) {
                System.out.println("That is not a valid choice!");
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

    public void setGameMode(int gameMode) {
        if (gameMode == 2) {
            playerOne = new Player("X");
            playerTwo = new OpportunisticComputerPlayer("O");
        } else if (gameMode == 3) {
            playerOne = new OpportunisticComputerPlayer("X");
            playerTwo = new Player("O");

    } else if (gameMode == 4) {
        playerOne = new Player("X");
        playerTwo = new AdjacentComputerPlayer("O");
    } else if (gameMode == 5) {
            playerOne = new AdjacentComputerPlayer("X");
            playerTwo = new Player("O");


        } else {
            playerOne = new Player("X");
            playerTwo = new Player("O");
        }

        currentPlayer = playerOne;
    }


    public boolean isCurrentPlayerComputer() {
        return currentPlayer instanceof OpportunisticComputerPlayer  || currentPlayer instanceof AdjacentComputerPlayer;
    }
    public boolean isCurrentPlayerAdjacentComputer() {
        return currentPlayer instanceof AdjacentComputerPlayer;
    }

    public String getOpponentSymbol() {
        if (currentPlayer == playerOne) {
            return playerTwo.getSymbol();
        } else {
            return playerOne.getSymbol();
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
