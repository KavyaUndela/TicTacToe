import java.util.Scanner;

/**
 * Command Line Tic Tac Toe Game
 * Players: Arjun (X) and Riya (O)
 */
public class TicTacToe {

    private static final int SIZE = 3;
    private static char[][] board = new char[SIZE][SIZE];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("🎮 WELCOME TO TIC TAC TOE 🎮");
        System.out.println("=================================");
        System.out.println("Player 1: Arjun (X)");
        System.out.println("Player 2: Riya  (O)");
        System.out.println("\n👉 Enter moves as: row column (0-2)");
        System.out.println();

        boolean playAgain;
        do {
            startGame();
            playAgain = askReplay();
        } while (playAgain);

        System.out.println("\nThanks for playing! 😊");
        scanner.close();
    }

    /**
     * Starts a single game
     */
    private static void startGame() {
        initializeBoard();
        char currentPlayer = 'X';
        boolean gameOver = false;

        while (!gameOver) {
            printBoard();
            handleMove(currentPlayer);

            if (checkWinner(currentPlayer)) {
                printBoard();
                System.out.println("\n🎉 Player " + getPlayerName(currentPlayer)
                        + " (" + currentPlayer + ") wins!");
                gameOver = true;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("\n🤝 It's a DRAW!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    /**
     * Initializes the board with empty cells
     */
    private static void initializeBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Prints the current game board
     */
    private static void printBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("  0   1   2");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < SIZE; j++) {
                System.out.print(board[i][j]);
                if (j < SIZE - 1) System.out.print(" | ");
            }
            System.out.println();
            if (i < SIZE - 1) {
                System.out.println("  ---------");
            }
        }
    }

    /**
     * Handles a player's move with validation
     */
    private static void handleMove(char player) {
        int row, col;
        while (true) {
            try {
                System.out.print("\n" + getPlayerName(player)
                        + " (" + player + "), enter row and column: ");
                row = scanner.nextInt();
                col = scanner.nextInt();

                if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
                    System.out.println("❌ Invalid position! Enter values between 0 and 2.");
                } else if (board[row][col] != ' ') {
                    System.out.println("❌ Cell already occupied! Choose another.");
                } else {
                    board[row][col] = player;
                    break;
                }
            } catch (Exception e) {
                System.out.println("❌ Invalid input! Please enter numbers only.");
                scanner.nextLine(); // clear buffer
            }
        }
    }

    /**
     * Checks if the given player has won
     */
    private static boolean checkWinner(char player) {
        // Rows & Columns
        for (int i = 0; i < SIZE; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }

        // Diagonals
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
               (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    /**
     * Checks if the board is completely filled
     */
    private static boolean isBoardFull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Asks players if they want to replay
     */
    private static boolean askReplay() {
        System.out.print("\nDo you want to play again? (y/n): ");
        char choice = scanner.next().toLowerCase().charAt(0);
        return choice == 'y';
    }

    /**
     * Returns player name based on symbol
     */
    private static String getPlayerName(char player) {
        return (player == 'X') ? "Arjun" : "Riya";
    }
}
